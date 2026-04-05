package ru.bitec.app.demo.lesson8

import ru.bitec.gtk.core.jpa.EntityAbst
import ru.bitec.app.btk.Btk_ClassApi
import ru.bitec.app.btk.eclipse.rdb._
import ru.bitec.app.gtk.eclipse.{BaseAtaImpl, BaseAta}
import ru.bitec.app.gtk.eclipse.api.{Api, Aro}
import ru.bitec.app.gtk.eclipse.navigation.Rop
import ru.bitec.app.gtk.eclipse.rdb._
import ru.bitec.app.gtk.eclipse.query.OQuery
import ru.bitec.app.gtk.lang._
import ru.bitec.app.btk.Btk_AttachItemApi
import ru.bitec.app.gtk.eclipse.json.{JESegment, JEmbeddedDoc}
import ru.bitec.app.btk.class_.jidext.JIdExtApi
import ru.bitec.app.gtk.lang.json.{JValue, JObject}
import ru.bitec.app.btk.{Btk_DpiInjectionPkg, Btk_CopyObjectParam, Btk_UniversalTabPkg, Btk_AttributeApi, Btk_Pkg}
import ru.bitec.app.gtk.exception.AppException
import ru.bitec.app.btk.class_.attr.AttrApi
import ru.bitec.app.btk.class_.service.audit.Btk_AuditPkg

trait Demo_Lesson8RefDpi[ARO <: Demo_Lesson8RefDro, API <: Demo_Lesson8RefDpi[ARO, API, ATA], ATA <: Demo_Lesson8RefDta[ARO, API, ATA]] extends RootApi[java.lang.Long, ARO, API]  with JIdExtApi[EntityAbst,java.lang.Long, ARO] with AttrApi[java.lang.Long, ARO] {
  
  protected def entityAta: ATA
  
  type DpiRop = Rop[java.lang.Long, Demo_Lesson8RefDro]
  
  override def entityClass: Class[_ <: EntityAbst] = classOf[Demo_Lesson8Ref]
  
  private var _idClass: NLong = None.nl
  
  override def idClass: NLong = {
    if (_idClass.isNull)
      _idClass = Btk_ClassApi().findByMnemoCode(entityClass.getSimpleName.ns)
    _idClass
  }
  
  private lazy val thisDpi = this
  
  childrenBuilder += "ru.bitec.app.btk.Btk_AttachItemApi" -> ChildField.List("btk_AttachItem", "gidSrc")
  
  def getByMnemoCode(spMnemoCode: NString): Option[ApiRop] = {
    new OQuery(entityAta.Type) {
      where(t.id === spMnemoCode)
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
    val ropTo = if (idTo.isNull) this.insert() else this.load(idTo)
    val ropFrom = this.load(idFrom)
    val rvFrom = ropFrom.copyAro()
    ropTo :/ { r => 
      dpi.setidLesson8(r,rvFrom.idLesson8)
    }
    ropTo :> {aro =>
      EntityAroAccessor.set(aro, "jObjAttrs_dz", EntityAroAccessor.get(rvFrom, "jObjAttrs_dz"))
    }
    if (params.withCollections) {
      def isCopyCollection(apiColl: Api[_, _]): Boolean = {
        (
          params.includeCollectionsSeq == null ||
            params.includeCollectionsSeq.isEmpty ||
            params.includeCollectionsSeq.contains(apiColl)
        ) && (
          params.excludeCollectionsSeq == null || (
            params.excludeCollectionsSeq.isEmpty ||
              !params.excludeCollectionsSeq.contains(apiColl)
          )
        )
      }
      if (isCopyCollection(Btk_AttachItemApi())) {
        for (det <- Btk_AttachItemApi().byParent(ropFrom)){
          val idNew = Btk_AttachItemApi().copyObject(det.get(_.id),None.nl,ropTo.get(_.gid))
        }
      }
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
  override def insert(): ApiRop = {
    dpi.insert()
  }
  
  private def superInsert(): ApiRop = {
    super.insert()
  }
  
  trait Demo_Lesson8RefDpiSetter {
  
  
  def delete(rop: ApiRop): Unit = {

    Btk_DpiInjectionPkg().beforeDelete(rop)
    for (crop <- Btk_AttachItemApi().byParent(rop)) {
      Btk_AttachItemApi().delete(crop)
    }
    for (det <- Btk_AttachItemApi().byParent(rop))  {
      Btk_AttachItemApi().delete(det)
    }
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
    def setidLesson8(rop: ApiRop, value: NLong): Unit = {
      val oldValue = rop.get(_.idLesson8)
      beforeSetter(rop, "idLesson8")
      Btk_DpiInjectionPkg().beforeSetter(rop, value, oldValue, "setidLesson8")
      rop :> (r => r.idLesson8 = value)
      Btk_DpiInjectionPkg().afterSetter(rop, value, oldValue, "setidLesson8")
      afterSetter(rop, "idLesson8")
    }
  }
  
  object Demo_Lesson8RefDpiSetter extends Demo_Lesson8RefDpiSetter
  
  def dpi: Demo_Lesson8RefDpiSetter = Demo_Lesson8RefDpiSetter
  
  def setidClass(rop: ApiRop, value: NLong): Unit = dpi.setidClass(rop, value)
  def setgid(rop: ApiRop, value: NGid): Unit = dpi.setgid(rop, value)
  def setidLesson8(rop: ApiRop, value: NLong): Unit = dpi.setidLesson8(rop, value)
  
  protected def beforeSetter(rop: ApiRop, attrName: String): Unit = {
  }
  protected def afterSetter(rop: ApiRop, attrName: String): Unit = {
    session.registerAutoCalcAttrManager.postRequest(this, rop.idJ)
  }
}

trait Demo_Lesson8RefDro extends SEntityAro[java.lang.Long]{
  def id: NLong = NLong(key.asInstanceOf[java.lang.Long])
  def id_=(value: NLong): Unit = key = value.get
  def idClass: NLong = NLong(get("idClass"))
  def idClass_=(value: NLong):Unit = set("idClass",value.get)
  def gid: NGid = NGid(get("gid"))
  def gid_=(value: NGid): Unit = set("gid",value.get)
  def idLesson8: NLong = NLong(get("idLesson8"))
  def idLesson8_=(value: NLong):Unit = set("idLesson8",value.get)
}

trait Demo_Lesson8RefDta[ARO <: Aro[java.lang.Long], API <: Api[java.lang.Long, ARO], ATA <: BaseAtaImpl[java.lang.Long, ARO, API]] extends BaseAta[java.lang.Long, ARO, API, ATA]{
  val id = longColumn("id")
  val idClass = longColumn("idClass")
  val gid = gidColumn("gid")
  val idLesson8 = longColumn("idLesson8")
}
