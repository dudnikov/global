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
import ru.bitec.app.gtk.exception.AppException
import ru.bitec.app.btk.class_.attr.AttrApi
import ru.bitec.app.btk.class_.service.audit.Btk_AuditPkg

trait Lbr_BookDpi[ARO <: Lbr_BookDro, API <: Lbr_BookDpi[ARO, API, ATA], ATA <: Lbr_BookDta[ARO, API, ATA]] extends RootApi[java.lang.Long, ARO, API]  with JIdExtApi[EntityAbst,java.lang.Long, ARO] with AttrApi[java.lang.Long, ARO] {
  
  protected def entityAta: ATA
  
  type DpiRop = Rop[java.lang.Long, Lbr_BookDro]
  
  override def entityClass: Class[_ <: EntityAbst] = classOf[Lbr_Book]
  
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
      where(t.sISBN === spMnemoCode)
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
          svMnemoCode = aro.sISBN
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
      dpi.setidPublisher(r,rvFrom.idPublisher)
      dpi.setidAuthor(r,rvFrom.idAuthor)
      dpi.setidCatalog(r,rvFrom.idCatalog)
      dpi.setnYear(r,rvFrom.nYear)
      dpi.setnColPage(r,rvFrom.nColPage)
      dpi.setsDesc(r,rvFrom.sDesc)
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
  
  trait Lbr_BookDpiSetter {
  
  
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
    def setsISBN(rop: ApiRop, value: NString): Unit = {
      val oldValue = rop.get(_.sISBN)
      beforeSetter(rop, "sISBN")
      Btk_DpiInjectionPkg().beforeSetter(rop, value, oldValue, "setsISBN")
      rop :> (r => r.sISBN = value)
      var mc = getMnemoCode(rop.idJ)
      if (mc.length > 512) {
        mc = mc.substr(0, 512)
      }
      rop :> (r => EntityAroAccessor.set(r, "sMnemoCode_dz", mc.get))
      Btk_ObjectApi().loadByGid(rop.gid) :> { r => r.sMnemoCode = mc }
      Btk_DpiInjectionPkg().afterSetter(rop, value, oldValue, "setsISBN")
      afterSetter(rop, "sISBN")
    }
    def setsCaption(rop: ApiRop, value: NString): Unit = {
      val oldValue = rop.get(_.sCaption)
      beforeSetter(rop, "sCaption")
      Btk_DpiInjectionPkg().beforeSetter(rop, value, oldValue, "setsCaption")
      rop :> (r => r.sCaption = value)
      Btk_DpiInjectionPkg().afterSetter(rop, value, oldValue, "setsCaption")
      afterSetter(rop, "sCaption")
    }
    def setidPublisher(rop: ApiRop, value: NLong): Unit = {
      val oldValue = rop.get(_.idPublisher)
      beforeSetter(rop, "idPublisher")
      Btk_DpiInjectionPkg().beforeSetter(rop, value, oldValue, "setidPublisher")
      rop :> (r => r.idPublisher = value)
      Btk_DpiInjectionPkg().afterSetter(rop, value, oldValue, "setidPublisher")
      afterSetter(rop, "idPublisher")
    }
    def setidAuthor(rop: ApiRop, value: NLong): Unit = {
      val oldValue = rop.get(_.idAuthor)
      beforeSetter(rop, "idAuthor")
      Btk_DpiInjectionPkg().beforeSetter(rop, value, oldValue, "setidAuthor")
      rop :> (r => r.idAuthor = value)
      Btk_DpiInjectionPkg().afterSetter(rop, value, oldValue, "setidAuthor")
      afterSetter(rop, "idAuthor")
    }
    def setidCatalog(rop: ApiRop, value: NLong): Unit = {
      val oldValue = rop.get(_.idCatalog)
      beforeSetter(rop, "idCatalog")
      Btk_DpiInjectionPkg().beforeSetter(rop, value, oldValue, "setidCatalog")
      rop :> (r => r.idCatalog = value)
      Btk_DpiInjectionPkg().afterSetter(rop, value, oldValue, "setidCatalog")
      afterSetter(rop, "idCatalog")
    }
    def setnYear(rop: ApiRop, value: NNumber): Unit = {
      val oldValue = rop.get(_.nYear)
      beforeSetter(rop, "nYear")
      Btk_DpiInjectionPkg().beforeSetter(rop, value, oldValue, "setnYear")
      rop :> (r => r.nYear = value)
      Btk_DpiInjectionPkg().afterSetter(rop, value, oldValue, "setnYear")
      afterSetter(rop, "nYear")
    }
    def setnColPage(rop: ApiRop, value: NNumber): Unit = {
      val oldValue = rop.get(_.nColPage)
      beforeSetter(rop, "nColPage")
      Btk_DpiInjectionPkg().beforeSetter(rop, value, oldValue, "setnColPage")
      rop :> (r => r.nColPage = value)
      Btk_DpiInjectionPkg().afterSetter(rop, value, oldValue, "setnColPage")
      afterSetter(rop, "nColPage")
    }
    def setsDesc(rop: ApiRop, value: NString): Unit = {
      val oldValue = rop.get(_.sDesc)
      beforeSetter(rop, "sDesc")
      Btk_DpiInjectionPkg().beforeSetter(rop, value, oldValue, "setsDesc")
      rop :> (r => r.sDesc = value)
      Btk_DpiInjectionPkg().afterSetter(rop, value, oldValue, "setsDesc")
      afterSetter(rop, "sDesc")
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
  
  object Lbr_BookDpiSetter extends Lbr_BookDpiSetter
  
  def dpi: Lbr_BookDpiSetter = Lbr_BookDpiSetter
  
  def setidClass(rop: ApiRop, value: NLong): Unit = dpi.setidClass(rop, value)
  def setgid(rop: ApiRop, value: NGid): Unit = dpi.setgid(rop, value)
  def setsISBN(rop: ApiRop, value: NString): Unit = dpi.setsISBN(rop, value)
  def setsCaption(rop: ApiRop, value: NString): Unit = dpi.setsCaption(rop, value)
  def setidPublisher(rop: ApiRop, value: NLong): Unit = dpi.setidPublisher(rop, value)
  def setidAuthor(rop: ApiRop, value: NLong): Unit = dpi.setidAuthor(rop, value)
  def setidCatalog(rop: ApiRop, value: NLong): Unit = dpi.setidCatalog(rop, value)
  def setnYear(rop: ApiRop, value: NNumber): Unit = dpi.setnYear(rop, value)
  def setnColPage(rop: ApiRop, value: NNumber): Unit = dpi.setnColPage(rop, value)
  def setsDesc(rop: ApiRop, value: NString): Unit = dpi.setsDesc(rop, value)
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

trait Lbr_BookDro extends SEntityAro[java.lang.Long]{
  def id: NLong = NLong(key.asInstanceOf[java.lang.Long])
  def id_=(value: NLong): Unit = key = value.get
  def idClass: NLong = NLong(get("idClass"))
  def idClass_=(value: NLong):Unit = set("idClass",value.get)
  def gid: NGid = NGid(get("gid"))
  def gid_=(value: NGid): Unit = set("gid",value.get)
  def sISBN: NString = NString(get("sISBN"))
  def sISBN_=(value: NString):Unit = set("sISBN",value.get)
  def sCaption: NString = NString(get("sCaption"))
  def sCaption_=(value: NString):Unit = set("sCaption",value.get)
  def idPublisher: NLong = NLong(get("idPublisher"))
  def idPublisher_=(value: NLong):Unit = set("idPublisher",value.get)
  def idAuthor: NLong = NLong(get("idAuthor"))
  def idAuthor_=(value: NLong):Unit = set("idAuthor",value.get)
  def idCatalog: NLong = NLong(get("idCatalog"))
  def idCatalog_=(value: NLong):Unit = set("idCatalog",value.get)
  def nYear: NNumber = NNumber(get("nYear"))
  def nYear_=(value: NNumber):Unit = set("nYear",value.get)
  def nColPage: NNumber = NNumber(get("nColPage"))
  def nColPage_=(value: NNumber):Unit = set("nColPage",value.get)
  def sDesc: NString = NString(get("sDesc"))
  def sDesc_=(value: NString):Unit = set("sDesc",value.get)
  def bNotActive: NNumber = NNumber(get("bNotActive"))
  def bNotActive_=(value: NNumber):Unit = set("bNotActive",value.get)
  def dExpiryDate: NDate = NDate(get("dExpiryDate"))
  def dExpiryDate_=(value: NDate):Unit = set("dExpiryDate",value.get)
}

trait Lbr_BookDta[ARO <: Aro[java.lang.Long], API <: Api[java.lang.Long, ARO], ATA <: BaseAtaImpl[java.lang.Long, ARO, API]] extends BaseAta[java.lang.Long, ARO, API, ATA]{
  val id = longColumn("id")
  val idClass = longColumn("idClass")
  val gid = gidColumn("gid")
  val sISBN = stringColumn("sISBN")
  val sCaption = stringColumn("sCaption")
  val idPublisher = longColumn("idPublisher")
  val idAuthor = longColumn("idAuthor")
  val idCatalog = longColumn("idCatalog")
  val nYear = numberColumn("nYear")
  val nColPage = numberColumn("nColPage")
  val sDesc = stringColumn("sDesc")
  val bNotActive = numberColumn("bNotActive")
  val dExpiryDate = dateColumn("dExpiryDate")
}
