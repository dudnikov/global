package ru.bitec.app.demo.lesson3.live

import ru.bitec.gtk.core.jpa.EntityAbst
import ru.bitec.app.btk.Btk_ClassApi
import ru.bitec.app.btk.eclipse.rdb._
import ru.bitec.app.gtk.eclipse.{BaseAtaImpl, BaseAta}
import ru.bitec.app.gtk.eclipse.api.{Api, Aro}
import ru.bitec.app.gtk.eclipse.navigation.Rop
import ru.bitec.app.gtk.eclipse.rdb._
import ru.bitec.app.gtk.eclipse.query.OQuery
import ru.bitec.app.gtk.lang._
import ru.bitec.app.btk.Btk_ObjectApi
import ru.bitec.app.gtk.eclipse.json.{JESegment, JEmbeddedDoc}
import ru.bitec.app.btk.class_.jidext.JIdExtApi
import ru.bitec.app.gtk.lang.json.{JValue, JObject}
import ru.bitec.app.btk.{Btk_DpiInjectionPkg, Btk_CopyObjectParam, Btk_UniversalTabPkg, Btk_AttributeApi, Btk_Pkg}
import ru.bitec.app.btk.class_.service.Btk_AutoCalcColumnApi
import ru.bitec.app.gtk.exception.AppException
import ru.bitec.app.btk.class_.attr.AttrApi
import ru.bitec.app.btk.class_.service.audit.Btk_AuditPkg

trait Demo_Lesson3Reference_liveDpi[ARO <: Demo_Lesson3Reference_liveDro, API <: Demo_Lesson3Reference_liveDpi[ARO, API, ATA], ATA <: Demo_Lesson3Reference_liveDta[ARO, API, ATA]] extends RootApi[java.lang.Long, ARO, API]  with JIdExtApi[EntityAbst,java.lang.Long, ARO] with AttrApi[java.lang.Long, ARO] {
  
  protected def entityAta: ATA
  
  type DpiRop = Rop[java.lang.Long, Demo_Lesson3Reference_liveDro]
  
  override def entityClass: Class[_ <: EntityAbst] = classOf[Demo_Lesson3Reference_live]
  
  private var _idClass: NLong = None.nl
  
  override def idClass: NLong = {
    if (_idClass.isNull)
      _idClass = Btk_ClassApi().findByMnemoCode(entityClass.getSimpleName.ns)
    _idClass
  }
  
  private lazy val thisDpi = this
  
  childrenBuilder += "ru.bitec.app.btk.Btk_ObjectApi" -> ChildField.List("btk_Object", "gidRef")
  
  def getByMnemoCode(spMnemoCode: NString): Option[ApiRop] = {
    new OQuery(entityAta.Type) {
      where(t.sCode === spMnemoCode)
    }.headOption
  }
  
  def findByMnemoCode(spMnemoCode: NString): NLong = {
    findByMnemoCode(spMnemoCode, false)
  }
  
  override def findByMnemoCode(spMnemoCode: NString, bpMustFind: Boolean): NLong = {
    val idv = getByMnemoCode(spMnemoCode).map(_.get(_.id)).nl
    if (bpMustFind && idv.isNull.isTrue) {
      throw AppException(NString(s"В классе ${Btk_ClassApi().getMnemoCode(idClass)} не найден объект с мнемокодом $spMnemoCode"))
    }
    idv
  }
  
  def getMnemoCode(idp: NLong): NString = {
    var svMnemoCode = NString()
    if (idp.isNotNull) {
      load(idp) :> { aro =>
        if (aro != null) {
          svMnemoCode = aro.sCode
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
  
  def copyObject(idFrom: NLong, idTo: NLong, idParent: NLong, params: Btk_CopyObjectParam): NLong = {
    if (idFrom.isNull) throw AppException("Не передан идентификатор копируемого объекта.")
    val ropTo = if (idTo.isNull) this.insert() else this.load(idTo)
    val ropFrom = this.load(idFrom)
    val rvFrom = ropFrom.copyAro()
    ropTo :/ { r => 
      dpi.setsCaption(r,rvFrom.sCaption)
      dpi.setsDescription(r,rvFrom.sDescription)
      dpi.setnAttr(r,rvFrom.nAttr)
      dpi.setbAttr(r,rvFrom.bAttr)
      dpi.setdAttr(r,rvFrom.dAttr)
      dpi.setidRefAttr(r,rvFrom.idRefAttr)
      dpi.setbNotActive(r,rvFrom.bNotActive)
      dpi.setdExpiryDate(r,rvFrom.dExpiryDate)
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
  
  override def validateRequired(rop: ApiRop): Unit = {
    import ru.bitec.app.gtk.eclipse.exception.ApiException
    if (rop.get(_.sCode).isNullOrEmpty && !Btk_AutoCalcColumnApi().isAutoCalcAttr(rop, "sCode")) throw ApiException("Необходимо заполнить обязательное поле \"Код\"")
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
  override def insert(): ApiRop = {
    dpi.insert()
  }
  
  private def superInsert(): ApiRop = {
    super.insert()
  }
  
  trait Demo_Lesson3Reference_liveDpiSetter {
  
  
  def delete(rop: ApiRop): Unit = {

    Btk_DpiInjectionPkg().beforeDelete(rop)
    Btk_ObjectApi().deleteByKey(rop.gid.get)
    Btk_UniversalTabPkg().deleteManualCollections(rop.gid)
    session.registerAutoCalcAttrManager.removeObjectsFromRequest(thisDpi, rop.idJ)
    session.registerAutoCalcAttrManager.removeObjectsFromHlRequest(thisDpi, rop.idJ)
    val idvDeleted = rop.idJ
    superDelete(rop)

    Btk_DpiInjectionPkg().afterDelete(idClass, idvDeleted)
  }
  
  private lazy val defaultValuesOnInsert = Btk_AttributeApi().dpiGetDefaultValues(idClass, false)
  
   def insert(): ApiRop = {
    Btk_DpiInjectionPkg().beforeInsert(idClass)
    superInsert() :/ { rop =>
      Btk_ObjectApi().insertByParent(rop)
      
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
    def setsCode(rop: ApiRop, value: NString): Unit = {
      val oldValue = rop.get(_.sCode)
      beforeSetter(rop, "sCode")
      Btk_DpiInjectionPkg().beforeSetter(rop, value, oldValue, "setsCode")
      rop :> (r => r.sCode = value)
      var mc = getMnemoCode(rop.idJ)
      if (mc.length > 512) {
        mc = mc.substr(0, 512)
      }
      rop :> (r => EntityAroAccessor.set(r, "sMnemoCode_dz", mc.get))
      Btk_ObjectApi().loadByGid(rop.gid) :> { r => r.sMnemoCode = mc }
      Btk_DpiInjectionPkg().afterSetter(rop, value, oldValue, "setsCode")
      afterSetter(rop, "sCode")
    }
    def setsCaption(rop: ApiRop, value: NString): Unit = {
      val oldValue = rop.get(_.sCaption)
      beforeSetter(rop, "sCaption")
      Btk_DpiInjectionPkg().beforeSetter(rop, value, oldValue, "setsCaption")
      rop :> (r => r.sCaption = value)
      Btk_DpiInjectionPkg().afterSetter(rop, value, oldValue, "setsCaption")
      afterSetter(rop, "sCaption")
    }
    def setsDescription(rop: ApiRop, value: NString): Unit = {
      val oldValue = rop.get(_.sDescription)
      beforeSetter(rop, "sDescription")
      Btk_DpiInjectionPkg().beforeSetter(rop, value, oldValue, "setsDescription")
      rop :> (r => r.sDescription = value)
      Btk_DpiInjectionPkg().afterSetter(rop, value, oldValue, "setsDescription")
      afterSetter(rop, "sDescription")
    }
    def setnAttr(rop: ApiRop, value: NNumber): Unit = {
      val oldValue = rop.get(_.nAttr)
      beforeSetter(rop, "nAttr")
      Btk_DpiInjectionPkg().beforeSetter(rop, value, oldValue, "setnAttr")
      rop :> (r => r.nAttr = value)
      Btk_DpiInjectionPkg().afterSetter(rop, value, oldValue, "setnAttr")
      afterSetter(rop, "nAttr")
    }
    def setbAttr(rop: ApiRop, value: NNumber): Unit = {
      val oldValue = rop.get(_.bAttr)
      beforeSetter(rop, "bAttr")
      Btk_DpiInjectionPkg().beforeSetter(rop, value, oldValue, "setbAttr")
      rop :> (r => r.bAttr = value)
      Btk_DpiInjectionPkg().afterSetter(rop, value, oldValue, "setbAttr")
      afterSetter(rop, "bAttr")
    }
    def setdAttr(rop: ApiRop, value: NDate): Unit = {
      val oldValue = rop.get(_.dAttr)
      beforeSetter(rop, "dAttr")
      Btk_DpiInjectionPkg().beforeSetter(rop, value, oldValue, "setdAttr")
      rop :> (r => r.dAttr = value)
      Btk_DpiInjectionPkg().afterSetter(rop, value, oldValue, "setdAttr")
      afterSetter(rop, "dAttr")
    }
    def setidRefAttr(rop: ApiRop, value: NLong): Unit = {
      val oldValue = rop.get(_.idRefAttr)
      beforeSetter(rop, "idRefAttr")
      Btk_DpiInjectionPkg().beforeSetter(rop, value, oldValue, "setidRefAttr")
      rop :> (r => r.idRefAttr = value)
      Btk_DpiInjectionPkg().afterSetter(rop, value, oldValue, "setidRefAttr")
      afterSetter(rop, "idRefAttr")
    }
    def setbNotActive(rop: ApiRop, value: NNumber): Unit = {
      val oldValue = rop.get(_.bNotActive)
      beforeSetter(rop, "bNotActive")
      Btk_DpiInjectionPkg().beforeSetter(rop, value, oldValue, "setbNotActive")
      rop :> (r => r.bNotActive = value)
      Btk_DpiInjectionPkg().afterSetter(rop, value, oldValue, "setbNotActive")
      afterSetter(rop, "bNotActive")
    }
    def setdExpiryDate(rop: ApiRop, value: NDate): Unit = {
      val oldValue = rop.get(_.dExpiryDate)
      beforeSetter(rop, "dExpiryDate")
      Btk_DpiInjectionPkg().beforeSetter(rop, value, oldValue, "setdExpiryDate")
      rop :> (r => r.dExpiryDate = value)
      Btk_DpiInjectionPkg().afterSetter(rop, value, oldValue, "setdExpiryDate")
      afterSetter(rop, "dExpiryDate")
    }
  }
  
  object Demo_Lesson3Reference_liveDpiSetter extends Demo_Lesson3Reference_liveDpiSetter
  
  def dpi: Demo_Lesson3Reference_liveDpiSetter = Demo_Lesson3Reference_liveDpiSetter
  
  def setidClass(rop: ApiRop, value: NLong): Unit = dpi.setidClass(rop, value)
  def setgid(rop: ApiRop, value: NGid): Unit = dpi.setgid(rop, value)
  def setsCode(rop: ApiRop, value: NString): Unit = dpi.setsCode(rop, value)
  def setsCaption(rop: ApiRop, value: NString): Unit = dpi.setsCaption(rop, value)
  def setsDescription(rop: ApiRop, value: NString): Unit = dpi.setsDescription(rop, value)
  def setnAttr(rop: ApiRop, value: NNumber): Unit = dpi.setnAttr(rop, value)
  def setbAttr(rop: ApiRop, value: NNumber): Unit = dpi.setbAttr(rop, value)
  def setdAttr(rop: ApiRop, value: NDate): Unit = dpi.setdAttr(rop, value)
  def setidRefAttr(rop: ApiRop, value: NLong): Unit = dpi.setidRefAttr(rop, value)
  def setbNotActive(rop: ApiRop, value: NNumber): Unit = dpi.setbNotActive(rop, value)
  def setdExpiryDate(rop: ApiRop, value: NDate): Unit = dpi.setdExpiryDate(rop, value)
  
  protected def beforeSetter(rop: ApiRop, attrName: String): Unit = {
  }
  protected def afterSetter(rop: ApiRop, attrName: String): Unit = {
    session.registerAutoCalcAttrManager.postRequest(this, rop.idJ)
    if (attrName == "sCaption") {
      session.registerAutoCalcAttrManager.postRequestCalcHl(this, rop.idJ)
    }
  }
}

trait Demo_Lesson3Reference_liveDro extends SEntityAro[java.lang.Long]{
  def id: NLong = NLong(key.asInstanceOf[java.lang.Long])
  def id_=(value: NLong): Unit = key = value.get
  def idClass: NLong = NLong(get("idClass"))
  def idClass_=(value: NLong):Unit = set("idClass",value.get)
  def gid: NGid = NGid(get("gid"))
  def gid_=(value: NGid): Unit = set("gid",value.get)
  def sCode: NString = NString(get("sCode"))
  def sCode_=(value: NString):Unit = set("sCode",value.get)
  def sCaption: NString = NString(get("sCaption"))
  def sCaption_=(value: NString):Unit = set("sCaption",value.get)
  def sDescription: NString = NString(get("sDescription"))
  def sDescription_=(value: NString):Unit = set("sDescription",value.get)
  def nAttr: NNumber = NNumber(get("nAttr"))
  def nAttr_=(value: NNumber):Unit = set("nAttr",value.get)
  def bAttr: NNumber = NNumber(get("bAttr"))
  def bAttr_=(value: NNumber):Unit = set("bAttr",value.get)
  def dAttr: NDate = NDate(get("dAttr"))
  def dAttr_=(value: NDate):Unit = set("dAttr",value.get)
  def idRefAttr: NLong = NLong(get("idRefAttr"))
  def idRefAttr_=(value: NLong):Unit = set("idRefAttr",value.get)
  def bNotActive: NNumber = NNumber(get("bNotActive"))
  def bNotActive_=(value: NNumber):Unit = set("bNotActive",value.get)
  def dExpiryDate: NDate = NDate(get("dExpiryDate"))
  def dExpiryDate_=(value: NDate):Unit = set("dExpiryDate",value.get)
}

trait Demo_Lesson3Reference_liveDta[ARO <: Aro[java.lang.Long], API <: Api[java.lang.Long, ARO], ATA <: BaseAtaImpl[java.lang.Long, ARO, API]] extends BaseAta[java.lang.Long, ARO, API, ATA]{
  val id = longColumn("id")
  val idClass = longColumn("idClass")
  val gid = gidColumn("gid")
  val sCode = stringColumn("sCode")
  val sCaption = stringColumn("sCaption")
  val sDescription = stringColumn("sDescription")
  val nAttr = numberColumn("nAttr")
  val bAttr = numberColumn("bAttr")
  val dAttr = dateColumn("dAttr")
  val idRefAttr = longColumn("idRefAttr")
  val bNotActive = numberColumn("bNotActive")
  val dExpiryDate = dateColumn("dExpiryDate")
}
