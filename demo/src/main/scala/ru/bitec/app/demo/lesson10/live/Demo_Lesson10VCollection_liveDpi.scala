package ru.bitec.app.demo.lesson10.live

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
import ru.bitec.app.btk.class_.service.Btk_AutoCalcColumnApi
import ru.bitec.app.gtk.exception.AppException
import ru.bitec.app.btk.class_.attr.AttrApi
import ru.bitec.app.btk.class_.service.audit.Btk_AuditPkg

trait Demo_Lesson10VCollection_liveDpi[ARO <: Demo_Lesson10VCollection_liveDro, API <: Demo_Lesson10VCollection_liveDpi[ARO, API, ATA], ATA <: Demo_Lesson10VCollection_liveDta[ARO, API, ATA]] extends VChildApi[java.lang.Long, ARO, API]  with JIdExtApi[EntityAbst,java.lang.Long, ARO] with AttrApi[java.lang.Long, ARO] {
  
  protected def entityAta: ATA
  
  type DpiRop = Rop[java.lang.Long, Demo_Lesson10VCollection_liveDro]
  
  override def entityClass: Class[_ <: EntityAbst] = classOf[Demo_Lesson10VCollection_live]
  
  private var _idClass: NLong = None.nl
  
  override def idClass: NLong = {
    if (_idClass.isNull)
      _idClass = Btk_ClassApi().findByMnemoCode(entityClass.getSimpleName.ns)
    _idClass
  }
  
  private lazy val thisDpi = this
  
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
    var svHeadLine = NString()
    if (idp.isNotNull) {
      load(idp) :> { aro =>
        if (aro != null) {
          svHeadLine = aro.sCaption
        }
      }
    }
    svHeadLine
  }
  
  def copyObject(idFrom: NLong, idTo: NLong, gidParent: NGid, params: Btk_CopyObjectParam): NLong = {
    if (idFrom.isNull) throw AppException("Не передан идентификатор копируемого объекта.")
    if (gidParent.isNull) throw AppException("Не передан идентификатор предка.")
    val parentApi = Btk_ClassApi().getSApiByIdClass(gidParent.parseIdClass())
    val parentRop = parentApi.lazyLoad(gidParent.parseIdNLong())
    val ropTo = if (idTo.isNull) this.insertByParent(parentRop) else this.load(idTo)
    val ropFrom = this.load(idFrom)
    val rvFrom = ropFrom.copyAro()
    ropTo :/ { r => 
      dpi.setsCaption(r,rvFrom.sCaption)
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
  
  def copyObject(idFrom: NLong, idTo: NLong, gidParent: NGid): NLong = {
    copyObject(idFrom, idTo, gidParent, Btk_CopyObjectParam())
  }
  
  override def validateRequired(rop: ApiRop): Unit = {
    import ru.bitec.app.gtk.eclipse.exception.ApiException
    if (rop.get(_.sCaption).isNullOrEmpty && !Btk_AutoCalcColumnApi().isAutoCalcAttr(rop, "sCaption")) throw ApiException("Необходимо заполнить обязательное поле \"Наименование\"")
    Btk_DpiInjectionPkg().beforeValidateRequired(rop)
    super.validateRequired(rop)
    Btk_DpiInjectionPkg().afterValidateRequired(rop)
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
  
  trait Demo_Lesson10VCollection_liveDpiSetter {
  
  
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
    def setgidSrc(rop: ApiRop, value: NGid): Unit = {
      val oldValue = rop.get(_.gidSrc)
      beforeSetter(rop, "gidSrc")
      Btk_DpiInjectionPkg().beforeSetter(rop, value, oldValue, "setgidSrc")
      rop :> (r => r.gidSrc = value)
      Btk_DpiInjectionPkg().afterSetter(rop, value, oldValue, "setgidSrc")
      afterSetter(rop, "gidSrc")
    }
    def setsCaption(rop: ApiRop, value: NString): Unit = {
      val oldValue = rop.get(_.sCaption)
      beforeSetter(rop, "sCaption")
      Btk_DpiInjectionPkg().beforeSetter(rop, value, oldValue, "setsCaption")
      rop :> (r => r.sCaption = value)
      Btk_DpiInjectionPkg().afterSetter(rop, value, oldValue, "setsCaption")
      afterSetter(rop, "sCaption")
    }
  }
  
  object Demo_Lesson10VCollection_liveDpiSetter extends Demo_Lesson10VCollection_liveDpiSetter
  
  def dpi: Demo_Lesson10VCollection_liveDpiSetter = Demo_Lesson10VCollection_liveDpiSetter
  
  def setidClass(rop: ApiRop, value: NLong): Unit = dpi.setidClass(rop, value)
  def setgidSrc(rop: ApiRop, value: NGid): Unit = dpi.setgidSrc(rop, value)
  def setsCaption(rop: ApiRop, value: NString): Unit = dpi.setsCaption(rop, value)
  
  protected def beforeSetter(rop: ApiRop, attrName: String): Unit = {
  }
  protected def afterSetter(rop: ApiRop, attrName: String): Unit = {
    session.registerAutoCalcAttrManager.postRequest(this, rop.idJ)
    if (attrName == "sCaption") {
      session.registerAutoCalcAttrManager.postRequestCalcHl(this, rop.idJ)
    }
  }
}

trait Demo_Lesson10VCollection_liveDro extends SEntityAro[java.lang.Long]{
  def id: NLong = NLong(key.asInstanceOf[java.lang.Long])
  def id_=(value: NLong): Unit = key = value.get
  def idClass: NLong = NLong(get("idClass"))
  def idClass_=(value: NLong):Unit = set("idClass",value.get)
  def gidSrc: NGid = NGid(get("gidSrc"))
  def gidSrc_=(value: NGid): Unit = set("gidSrc",value.get)
  def sCaption: NString = NString(get("sCaption"))
  def sCaption_=(value: NString):Unit = set("sCaption",value.get)
}

trait Demo_Lesson10VCollection_liveDta[ARO <: Aro[java.lang.Long], API <: Api[java.lang.Long, ARO], ATA <: BaseAtaImpl[java.lang.Long, ARO, API]] extends BaseAta[java.lang.Long, ARO, API, ATA]{
  val id = longColumn("id")
  val idClass = longColumn("idClass")
  val gidSrc = gidColumn("gidSrc")
  val sCaption = stringColumn("sCaption")
}
