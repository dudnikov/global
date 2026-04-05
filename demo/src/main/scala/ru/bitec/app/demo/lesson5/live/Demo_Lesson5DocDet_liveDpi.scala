package ru.bitec.app.demo.lesson5.live

import ru.bitec.gtk.core.jpa.EntityAbst
import ru.bitec.app.btk.Btk_ClassApi
import ru.bitec.app.btk.eclipse.rdb._
import ru.bitec.app.gtk.eclipse.{BaseAtaImpl, BaseAta}
import ru.bitec.app.gtk.eclipse.api.{Api, Aro}
import ru.bitec.app.gtk.eclipse.navigation.Rop
import ru.bitec.app.gtk.eclipse.rdb._
import ru.bitec.app.gtk.eclipse.query.OQuery
import ru.bitec.app.gtk.lang._
import ru.bitec.app.gtk.eclipse.json.{JESegment, JEmbeddedDoc}
import ru.bitec.app.btk.class_.jidext.JIdExtApi
import ru.bitec.app.gtk.lang.json.{JValue, JObject}
import ru.bitec.app.btk.{Btk_DpiInjectionPkg, Btk_CopyObjectParam, Btk_UniversalTabPkg, Btk_AttributeApi, Btk_Pkg}
import ru.bitec.app.gtk.exception.AppException
import ru.bitec.app.btk.class_.attr.AttrApi
import ru.bitec.app.btk.class_.service.audit.Btk_AuditPkg

trait Demo_Lesson5DocDet_liveDpi[ARO <: Demo_Lesson5DocDet_liveDro, API <: Demo_Lesson5DocDet_liveDpi[ARO, API, ATA], ATA <: Demo_Lesson5DocDet_liveDta[ARO, API, ATA]] extends ChildApi[java.lang.Long, ARO, API]  with JIdExtApi[EntityAbst,java.lang.Long, ARO] with AttrApi[java.lang.Long, ARO] {
  
  protected def entityAta: ATA
  
  type DpiRop = Rop[java.lang.Long, Demo_Lesson5DocDet_liveDro]
  
  override def entityClass: Class[_ <: EntityAbst] = classOf[Demo_Lesson5DocDet_live]
  
  private var _idClass: NLong = None.nl
  
  override def idClass: NLong = {
    if (_idClass.isNull)
      _idClass = Btk_ClassApi().findByMnemoCode(entityClass.getSimpleName.ns)
    _idClass
  }
  
  private lazy val thisDpi = this
  
  override def parentEntityName: String = "Demo_Lesson5Doc_live"

  
  def findByMnemoCode(spMnemoCode: NString): NLong = {
    throw new UnsupportedOperationException
  }
             
  
  def getMnemoCode(idp: NLong): NString = {
    var svMnemoCode = NString()
    if (idp.isNotNull) {
      load(idp) :> { aro =>
        if (aro != null) {
          svMnemoCode = nLongToNString(aro.id)
        }
      }
    }
    svMnemoCode
  }
  
  def getHeadLine(idp: NLong): NString = {
    var svHeadLine = NString()
    if (idp.isNotNull) {
      load(idp) :/ { rop =>
        svHeadLine = rop.getByAttrName("sHeadLine_dz").asNs
      }
    }
    svHeadLine
  }
  
  override def calcHeadLine(idp: NLong): NString = {
    idp.ns
  }
  
  def copyObject(idFrom: NLong, idTo: NLong, idParent: NLong, params: Btk_CopyObjectParam): NLong = {
    if (idFrom.isNull) throw AppException("Не передан идентификатор копируемого объекта.")
    if (idParent.isNull) throw AppException("Не передан идентификатор предка.")
    val parentApi = Btk_ClassApi().getSApiByIdClass(Btk_ClassApi().findByMnemoCode(parentEntityName))
    val parentRop = parentApi.lazyLoad(idParent)
    val ropTo = if (idTo.isNull) this.insertByParent(parentRop) else this.load(idTo)
    val ropFrom = this.load(idFrom)
    val rvFrom = ropFrom.copyAro()
    ropTo :/ { r => 
      dpi.setnRow(r,rvFrom.nRow)
      dpi.setsCaption(r,rvFrom.sCaption)
      dpi.setnQty(r,rvFrom.nQty)
      dpi.setnWeight(r,rvFrom.nWeight)
      dpi.setnMass(r,rvFrom.nMass)
    }
    ropTo :> {aro =>
      EntityAroAccessor.set(aro, "jObjAttrs_dz", EntityAroAccessor.get(rvFrom, "jObjAttrs_dz"))
    }
    
    def logAuditError(e: AppException): Unit = {
      _logger.error(
        s"""Ошибка аудита копирования объекта:
           |${e.toString}
           |${e.getStackTrace.mkString(System.lineSeparator())}""".stripMargin)
    }
    
    try app {
      if (Btk_AuditPkg().isEnabledAudit && Btk_AuditPkg().isClassAuditable(idClass)) {
        val gidRoot = ropTo.getByAttrName("gidRoot_dz").asNGid
        gidRoot.optionMap { gidRoot =>
          val idRootClass = gidRoot.parseIdClass()
          if (Btk_AuditPkg().isClassAuditable(idRootClass) && Btk_AuditPkg().isAudTableValid(idRootClass)) {
            val sRemark = s"Объект скопирован от объекта с gid = \"${ropFrom.gid}\""
            val copyObjectDate = NDate.now()
            val sRootObjHl = Btk_Pkg().getHeadLineByGid(gidp = gidRoot, bThrowNoObjectToLoadEx = false)
            val idClass = ropTo.get(_.idClass)
            val gidObj = ropTo.gid
            val sObjHl = calcHeadLine(ropTo.idJ)
            session.scheduleAfterFlush {
              try app {
                Btk_AuditPkg().insertRow(
                  idRootClass = idRootClass,
                  gidRootObj = gidRoot,
                  sRootObjHl = sRootObjHl,
                  idClass = idClass,
                  gidObj = gidObj,
                  sObjHl = sObjHl,
                  sAction = "Insert",
                  sJsonOldValue = JObject().toNString,
                  sJsonNewValue = JObject().toNString,
                  sJsonOldValueHl = JObject().toNString,
                  sJsonNewValueHl = JObject().toNString,
                  sOperInfo = JObject().toNString,
                  sRemark = sRemark,
                  dDate = copyObjectDate)
              } catch {
                case e: AppException => logAuditError(e)
              }
            }
          }
        }
      }
    }
    catch {
      case e: AppException => logAuditError(e)
    }
    ropTo.get(_.id)
  }
  
  def copyObject(idFrom: NLong, idTo: NLong, idParent: NLong): NLong = {
    copyObject(idFrom, idTo, idParent, Btk_CopyObjectParam())
  }
  override def delete(rop: ApiRop): Unit = {
    dpi.delete(rop)
  }
  
  private def superDelete(rop: ApiRop): Unit = {
    super.delete(rop)
  }
  override def insertByParent(ropParent: AnyRop): ApiRop = {
    dpi.insertByParent(ropParent)
  }
  
  private def superInsertByParent(ropParent: AnyRop): ApiRop = {
    super.insertByParent(ropParent)
  }
  
  trait Demo_Lesson5DocDet_liveDpiSetter {
  
  
  def delete(rop: ApiRop): Unit = {

    Btk_DpiInjectionPkg().beforeDelete(rop)
    Btk_UniversalTabPkg().deleteManualCollections(rop.gid)
    session.registerAutoCalcAttrManager.removeObjectsFromRequest(thisDpi, rop.idJ)
    session.registerAutoCalcAttrManager.removeObjectsFromHlRequest(thisDpi, rop.idJ)
    val idvDeleted = rop.idJ
    superDelete(rop)

    Btk_DpiInjectionPkg().afterDelete(idClass, idvDeleted)
  }
  
  private lazy val defaultValuesOnInsert = Btk_AttributeApi().dpiGetDefaultValues(idClass, false)
  
   def insertByParent(ropParent: AnyRop): ApiRop = {
    Btk_DpiInjectionPkg().beforeInsert(idClass)
    superInsertByParent(ropParent) :/ { rop =>
      
      if (defaultValuesOnInsert.jexlValueMap.nonEmpty) {
        val valueMap = scala.collection.mutable.HashMap[String, Any]()
        for ((attrName, valueFunc) <- defaultValuesOnInsert.jexlValueMap) {
          valueMap(attrName.get) = valueFunc().get
        }
      
        valueMap("rop") = rop
        valueMap("dpi") = dpi
      
        defaultValuesOnInsert.jexlCompiledScript.eval(valueMap)
      }
      
      if (defaultValuesOnInsert.jsonValueMap.nonEmpty) {
        val jObj = parseObjAttrs(rop).asJEObject
        for ((attrName, valueFunc) <- defaultValuesOnInsert.jsonValueMap) {
          jObj.set(attrName, JValue(valueFunc().get))
        }
      }
                 
      Btk_DpiInjectionPkg().afterInsert(rop)
      session.registerAutoCalcAttrManager.postRequest(thisDpi, rop.idJ)
      rop
    }
  }
             
    def setidClass(rop: ApiRop, value: NLong): Unit = {
      val oldValue = rop.get(_.idClass)
      beforeSetter(rop, "idClass")
      Btk_DpiInjectionPkg().beforeSetter(rop, value, oldValue, "setidClass")
      rop :> (r => r.idClass = value)
      Btk_DpiInjectionPkg().afterSetter(rop, value, oldValue, "setidClass")
      afterSetter(rop, "idClass")
    }
    def setgid(rop: ApiRop, value: NGid): Unit = {
      val oldValue = rop.get(_.gid)
      beforeSetter(rop, "gid")
      Btk_DpiInjectionPkg().beforeSetter(rop, value, oldValue, "setgid")
      rop :> (r => r.gid = value)
      Btk_DpiInjectionPkg().afterSetter(rop, value, oldValue, "setgid")
      afterSetter(rop, "gid")
    }
    def setidDoc(rop: ApiRop, value: NLong): Unit = {
      val oldValue = rop.get(_.idDoc)
      beforeSetter(rop, "idDoc")
      Btk_DpiInjectionPkg().beforeSetter(rop, value, oldValue, "setidDoc")
      rop :> (r => r.idDoc = value)
      Btk_DpiInjectionPkg().afterSetter(rop, value, oldValue, "setidDoc")
      afterSetter(rop, "idDoc")
    }
    def setnRow(rop: ApiRop, value: NNumber): Unit = {
      val oldValue = rop.get(_.nRow)
      beforeSetter(rop, "nRow")
      Btk_DpiInjectionPkg().beforeSetter(rop, value, oldValue, "setnRow")
      rop :> (r => r.nRow = value)
      Btk_DpiInjectionPkg().afterSetter(rop, value, oldValue, "setnRow")
      afterSetter(rop, "nRow")
    }
    def setsCaption(rop: ApiRop, value: NString): Unit = {
      val oldValue = rop.get(_.sCaption)
      beforeSetter(rop, "sCaption")
      Btk_DpiInjectionPkg().beforeSetter(rop, value, oldValue, "setsCaption")
      rop :> (r => r.sCaption = value)
      Btk_DpiInjectionPkg().afterSetter(rop, value, oldValue, "setsCaption")
      afterSetter(rop, "sCaption")
    }
    def setnQty(rop: ApiRop, value: NNumber): Unit = {
      val oldValue = rop.get(_.nQty)
      beforeSetter(rop, "nQty")
      Btk_DpiInjectionPkg().beforeSetter(rop, value, oldValue, "setnQty")
      rop :> (r => r.nQty = value)
      Btk_DpiInjectionPkg().afterSetter(rop, value, oldValue, "setnQty")
      afterSetter(rop, "nQty")
    }
    def setnWeight(rop: ApiRop, value: NNumber): Unit = {
      val oldValue = rop.get(_.nWeight)
      beforeSetter(rop, "nWeight")
      Btk_DpiInjectionPkg().beforeSetter(rop, value, oldValue, "setnWeight")
      rop :> (r => r.nWeight = value)
      Btk_DpiInjectionPkg().afterSetter(rop, value, oldValue, "setnWeight")
      afterSetter(rop, "nWeight")
    }
    def setnMass(rop: ApiRop, value: NNumber): Unit = {
      val oldValue = rop.get(_.nMass)
      beforeSetter(rop, "nMass")
      Btk_DpiInjectionPkg().beforeSetter(rop, value, oldValue, "setnMass")
      rop :> (r => r.nMass = value)
      Btk_DpiInjectionPkg().afterSetter(rop, value, oldValue, "setnMass")
      afterSetter(rop, "nMass")
    }
  }
  
  object Demo_Lesson5DocDet_liveDpiSetter extends Demo_Lesson5DocDet_liveDpiSetter
  
  def dpi: Demo_Lesson5DocDet_liveDpiSetter = Demo_Lesson5DocDet_liveDpiSetter
  
  def setidClass(rop: ApiRop, value: NLong): Unit = dpi.setidClass(rop, value)
  def setgid(rop: ApiRop, value: NGid): Unit = dpi.setgid(rop, value)
  def setidDoc(rop: ApiRop, value: NLong): Unit = dpi.setidDoc(rop, value)
  def setnRow(rop: ApiRop, value: NNumber): Unit = dpi.setnRow(rop, value)
  def setsCaption(rop: ApiRop, value: NString): Unit = dpi.setsCaption(rop, value)
  def setnQty(rop: ApiRop, value: NNumber): Unit = dpi.setnQty(rop, value)
  def setnWeight(rop: ApiRop, value: NNumber): Unit = dpi.setnWeight(rop, value)
  def setnMass(rop: ApiRop, value: NNumber): Unit = dpi.setnMass(rop, value)
  
  protected def beforeSetter(rop: ApiRop, attrName: String): Unit = {
  }
  protected def afterSetter(rop: ApiRop, attrName: String): Unit = {
    session.registerAutoCalcAttrManager.postRequest(this, rop.idJ)
  }
}

trait Demo_Lesson5DocDet_liveDro extends SEntityAro[java.lang.Long]{
  def id: NLong = NLong(key.asInstanceOf[java.lang.Long])
  def id_=(value: NLong): Unit = key = value.get
  def idClass: NLong = NLong(get("idClass"))
  def idClass_=(value: NLong):Unit = set("idClass",value.get)
  def gid: NGid = NGid(get("gid"))
  def gid_=(value: NGid): Unit = set("gid",value.get)
  def idDoc: NLong = NLong(get("idDoc"))
  def idDoc_=(value: NLong):Unit = set("idDoc",value.get)
  def nRow: NNumber = NNumber(get("nRow"))
  def nRow_=(value: NNumber):Unit = set("nRow",value.get)
  def sCaption: NString = NString(get("sCaption"))
  def sCaption_=(value: NString):Unit = set("sCaption",value.get)
  def nQty: NNumber = NNumber(get("nQty"))
  def nQty_=(value: NNumber):Unit = set("nQty",value.get)
  def nWeight: NNumber = NNumber(get("nWeight"))
  def nWeight_=(value: NNumber):Unit = set("nWeight",value.get)
  def nMass: NNumber = NNumber(get("nMass"))
  def nMass_=(value: NNumber):Unit = set("nMass",value.get)
}

trait Demo_Lesson5DocDet_liveDta[ARO <: Aro[java.lang.Long], API <: Api[java.lang.Long, ARO], ATA <: BaseAtaImpl[java.lang.Long, ARO, API]] extends BaseAta[java.lang.Long, ARO, API, ATA]{
  val id = longColumn("id")
  val idClass = longColumn("idClass")
  val gid = gidColumn("gid")
  val idDoc = longColumn("idDoc")
  val nRow = numberColumn("nRow")
  val sCaption = stringColumn("sCaption")
  val nQty = numberColumn("nQty")
  val nWeight = numberColumn("nWeight")
  val nMass = numberColumn("nMass")
}
