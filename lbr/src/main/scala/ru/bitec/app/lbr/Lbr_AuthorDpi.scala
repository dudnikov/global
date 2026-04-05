package ru.bitec.app.lbr

import ru.bitec.gtk.core.jpa.EntityAbst
import ru.bitec.app.btk.Btk_ClassApi
import ru.bitec.app.btk.eclipse.rdb._
import ru.bitec.app.gtk.eclipse.{BaseAtaImpl, BaseAta}
import ru.bitec.app.gtk.eclipse.api.{Api, Aro}
import ru.bitec.app.gtk.eclipse.navigation.Rop
import ru.bitec.app.gtk.eclipse.rdb._
import ru.bitec.app.gtk.eclipse.query.OQuery
import ru.bitec.app.gtk.lang._
import ru.bitec.app.gtk.Lang._
import ru.bitec.app.btk.Btk_ObjectApi
import ru.bitec.app.gtk.eclipse.json.{JESegment, JEmbeddedDoc}
import ru.bitec.app.btk.class_.jidext.JIdExtApi
import ru.bitec.app.gtk.lang.json.{JValue, JObject}
import ru.bitec.app.btk.{Btk_DpiInjectionPkg, Btk_CopyObjectParam, Btk_UniversalTabPkg, Btk_AttributeApi, Btk_Pkg}
import ru.bitec.app.btk.class_.service.Btk_AutoCalcColumnApi
import ru.bitec.app.btk.objectType.Btk_ObjectTypePkg
import ru.bitec.app.gtk.exception.AppException
import ru.bitec.app.btk.class_.attr.AttrApi
import ru.bitec.app.btk.class_.service.audit.Btk_AuditPkg

trait Lbr_AuthorDpi[ARO <: Lbr_AuthorDro, API <: Lbr_AuthorDpi[ARO, API, ATA], ATA <: Lbr_AuthorDta[ARO, API, ATA]] extends RootApi[java.lang.Long, ARO, API]  with JIdExtApi[EntityAbst,java.lang.Long, ARO] with AttrApi[java.lang.Long, ARO] {
  
  protected def entityAta: ATA
  
  type DpiRop = Rop[java.lang.Long, Lbr_AuthorDro]
  
  override def entityClass: Class[_ <: EntityAbst] = classOf[Lbr_Author]
  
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
          svHeadLine = aro.sFIO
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
      dpi.setsLastName(r,rvFrom.sLastName)
      dpi.setsFirstName(r,rvFrom.sFirstName)
      dpi.setsMiddleName(r,rvFrom.sMiddleName)
      dpi.setsFIO(r,rvFrom.sFIO)
      dpi.setidObjectType(r,rvFrom.idObjectType)
      dpi.setgidSrc(r,rvFrom.gidSrc)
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
    if (rop.get(_.sLastName).isNullOrEmpty && !Btk_AutoCalcColumnApi().isAutoCalcAttr(rop, "sLastName")) throw ApiException("Необходимо заполнить обязательное поле \"Фамилия\"")
    if (rop.get(_.sFirstName).isNullOrEmpty && !Btk_AutoCalcColumnApi().isAutoCalcAttr(rop, "sFirstName")) throw ApiException("Необходимо заполнить обязательное поле \"Имя\"")
    if (rop.get(_.sMiddleName).isNullOrEmpty && !Btk_AutoCalcColumnApi().isAutoCalcAttr(rop, "sMiddleName")) throw ApiException("Необходимо заполнить обязательное поле \"Отчество\"")
    Btk_ObjectTypePkg().validateObjectTypeRequired(rop)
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
  
  trait Lbr_AuthorDpiSetter {
  
  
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
    def setsLastName(rop: ApiRop, value: NString): Unit = {
      val oldValue = rop.get(_.sLastName)
      beforeSetter(rop, "sLastName")
      Btk_DpiInjectionPkg().beforeSetter(rop, value, oldValue, "setsLastName")
      rop :> (r => r.sLastName = value)
      Btk_DpiInjectionPkg().afterSetter(rop, value, oldValue, "setsLastName")
      afterSetter(rop, "sLastName")
    }
    def setsFirstName(rop: ApiRop, value: NString): Unit = {
      val oldValue = rop.get(_.sFirstName)
      beforeSetter(rop, "sFirstName")
      Btk_DpiInjectionPkg().beforeSetter(rop, value, oldValue, "setsFirstName")
      rop :> (r => r.sFirstName = value)
      Btk_DpiInjectionPkg().afterSetter(rop, value, oldValue, "setsFirstName")
      afterSetter(rop, "sFirstName")
    }
    def setsMiddleName(rop: ApiRop, value: NString): Unit = {
      val oldValue = rop.get(_.sMiddleName)
      beforeSetter(rop, "sMiddleName")
      Btk_DpiInjectionPkg().beforeSetter(rop, value, oldValue, "setsMiddleName")
      rop :> (r => r.sMiddleName = value)
      Btk_DpiInjectionPkg().afterSetter(rop, value, oldValue, "setsMiddleName")
      afterSetter(rop, "sMiddleName")
    }
    def setsFIO(rop: ApiRop, value: NString): Unit = {
      val oldValue = rop.get(_.sFIO)
      beforeSetter(rop, "sFIO")
      Btk_DpiInjectionPkg().beforeSetter(rop, value, oldValue, "setsFIO")
      rop :> (r => r.sFIO = value)
      Btk_DpiInjectionPkg().afterSetter(rop, value, oldValue, "setsFIO")
      afterSetter(rop, "sFIO")
    }
    def setidObjectType(rop: ApiRop, value: NLong): Unit = {
      val oldValue = rop.get(_.idObjectType)
      beforeSetter(rop, "idObjectType")
      Btk_DpiInjectionPkg().beforeSetter(rop, value, oldValue, "setidObjectType")
      rop :> (r => r.idObjectType = value)
      
      Btk_ObjectTypePkg().getDefAttrValues(value)
        .foreach { case (idAttr, defValue) =>
          setAttrValue(rop, idAttr, defValue)
      }
      Btk_DpiInjectionPkg().afterSetter(rop, value, oldValue, "setidObjectType")
      afterSetter(rop, "idObjectType")
      Btk_DpiInjectionPkg().afterSetIdObjectType(rop, oldValue)
    }
    def setgidSrc(rop: ApiRop, value: NGid): Unit = {
      val oldValue = rop.get(_.gidSrc)
      beforeSetter(rop, "gidSrc")
      Btk_DpiInjectionPkg().beforeSetter(rop, value, oldValue, "setgidSrc")
      rop :> (r => r.gidSrc = value)
      Btk_DpiInjectionPkg().afterSetter(rop, value, oldValue, "setgidSrc")
      afterSetter(rop, "gidSrc")
    }
  }
  
  object Lbr_AuthorDpiSetter extends Lbr_AuthorDpiSetter
  
  def dpi: Lbr_AuthorDpiSetter = Lbr_AuthorDpiSetter
  
  def setidClass(rop: ApiRop, value: NLong): Unit = dpi.setidClass(rop, value)
  def setgid(rop: ApiRop, value: NGid): Unit = dpi.setgid(rop, value)
  def setsCode(rop: ApiRop, value: NString): Unit = dpi.setsCode(rop, value)
  def setsLastName(rop: ApiRop, value: NString): Unit = dpi.setsLastName(rop, value)
  def setsFirstName(rop: ApiRop, value: NString): Unit = dpi.setsFirstName(rop, value)
  def setsMiddleName(rop: ApiRop, value: NString): Unit = dpi.setsMiddleName(rop, value)
  def setsFIO(rop: ApiRop, value: NString): Unit = dpi.setsFIO(rop, value)
  def setidObjectType(rop: ApiRop, value: NLong): Unit = dpi.setidObjectType(rop, value)
  def setgidSrc(rop: ApiRop, value: NGid): Unit = dpi.setgidSrc(rop, value)
  
  protected def beforeSetter(rop: ApiRop, attrName: String): Unit = {
  }
  protected def afterSetter(rop: ApiRop, attrName: String): Unit = {
    session.registerAutoCalcAttrManager.postRequest(this, rop.idJ)
    if (attrName == "sFIO") {
      session.registerAutoCalcAttrManager.postRequestCalcHl(this, rop.idJ)
    }
  }
}

trait Lbr_AuthorDro extends SEntityAro[java.lang.Long]{
  def id: NLong = NLong(key.asInstanceOf[java.lang.Long])
  def id_=(value: NLong): Unit = key = value.get
  def idClass: NLong = NLong(get("idClass"))
  def idClass_=(value: NLong):Unit = set("idClass",value.get)
  def gid: NGid = NGid(get("gid"))
  def gid_=(value: NGid): Unit = set("gid",value.get)
  def sCode: NString = NString(get("sCode"))
  def sCode_=(value: NString):Unit = set("sCode",value.get)
  def sLastName: NString = NString(get("sLastName"))
  def sLastName_=(value: NString):Unit = set("sLastName",value.get)
  def sFirstName: NString = NString(get("sFirstName"))
  def sFirstName_=(value: NString):Unit = set("sFirstName",value.get)
  def sMiddleName: NString = NString(get("sMiddleName"))
  def sMiddleName_=(value: NString):Unit = set("sMiddleName",value.get)
  def sFIO: NString = NString(get("sFIO"))
  def sFIO_=(value: NString):Unit = set("sFIO",value.get)
  def idObjectType: NLong = NLong(get("idObjectType"))
  def idObjectType_=(value: NLong):Unit = set("idObjectType",value.get)
  def gidSrc: NGid = NGid(get("gidSrc"))
  def gidSrc_=(value: NGid): Unit = set("gidSrc",value.get)
}

trait Lbr_AuthorDta[ARO <: Aro[java.lang.Long], API <: Api[java.lang.Long, ARO], ATA <: BaseAtaImpl[java.lang.Long, ARO, API]] extends BaseAta[java.lang.Long, ARO, API, ATA]{
  val id = longColumn("id")
  val idClass = longColumn("idClass")
  val gid = gidColumn("gid")
  val sCode = stringColumn("sCode")
  val sLastName = stringColumn("sLastName")
  val sFirstName = stringColumn("sFirstName")
  val sMiddleName = stringColumn("sMiddleName")
  val sFIO = stringColumn("sFIO")
  val idObjectType = longColumn("idObjectType")
  val gidSrc = gidColumn("gidSrc")
}
