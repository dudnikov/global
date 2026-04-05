package ru.bitec.app.demo.lesson9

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
import ru.bitec.app.btk.Btk_AttachItemApi
import ru.bitec.app.gtk.eclipse.json.{JESegment, JEmbeddedDoc}
import ru.bitec.app.btk.class_.jidext.JIdExtApi
import ru.bitec.app.gtk.lang.json.{JValue, JObject}
import ru.bitec.app.gtk.eclipse.rdb.EntityAro
import ru.bitec.app.btk.{AutonumRow, AutonumApi, Btk_DpiInjectionPkg, Btk_CopyObjectParam, Btk_AttributeApi, Btk_ClassStateApi, AutonumDimQuery, Btk_Autonum_Pkg, Btk_UniversalTabPkg, Btk_ObjectTypeApi, Btk_Pkg}
import scala.collection.mutable.ListBuffer
import scala.collection.immutable.HashMap
import ru.bitec.app.gtk.jexl.JexlCompiledScript
import anorm.SqlParser.{flatten, int}
import ru.bitec.app.btk.class_.service.state.Btk_ObjectStateHistoryApi
import ru.bitec.app.btk.class_.service.Btk_AutoCalcColumnApi
import ru.bitec.app.btk.objectType.Btk_ObjectTypePkg
import ru.bitec.app.gtk.exception.AppException
import ru.bitec.app.gtk.jexl.session.Gtk_JexlPkg
import anorm.{NamedParameter, SqlParser, SQL}
import ru.bitec.app.btk.class_.attr.AttrApi
import ru.bitec.app.btk.class_.service.audit.Btk_AuditPkg
import scala.collection.mutable

trait Demo_Lesson9DocForReportDpi[ARO <: Demo_Lesson9DocForReportDro, API <: Demo_Lesson9DocForReportDpi[ARO, API, ATA], ATA <: Demo_Lesson9DocForReportDta[ARO, API, ATA]] extends RootApi[java.lang.Long, ARO, API] with AutonumApi  with JIdExtApi[EntityAbst,java.lang.Long, ARO] with AttrApi[java.lang.Long, ARO] {
  
  protected def entityAta: ATA
  
  type DpiRop = Rop[java.lang.Long, Demo_Lesson9DocForReportDro]
  
  override def entityClass: Class[_ <: EntityAbst] = classOf[Demo_Lesson9DocForReport]
  
  private var _idClass: NLong = None.nl
  
  override def idClass: NLong = {
    if (_idClass.isNull)
      _idClass = Btk_ClassApi().findByMnemoCode(entityClass.getSimpleName.ns)
    _idClass
  }
  
  private lazy val thisDpi = this
  
  childrenBuilder += "ru.bitec.app.demo.lesson9.Demo_Lesson9DocForReportDetApi" -> ChildField.List("demo_Lesson9DocForReportDet", "idDoc") += 
  "ru.bitec.app.btk.Btk_AttachItemApi" -> ChildField.List("btk_AttachItem", "gidSrc") +=
  "ru.bitec.app.btk.Btk_ObjectApi" -> ChildField.List("btk_Object", "gidRef")
  
  def getByMnemoCode(spMnemoCode: NString): Option[ApiRop] = {
    new OQuery(entityAta.Type) {
      where(t.sNumDoc === spMnemoCode)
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
          svMnemoCode = aro.sNumDoc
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
          svHeadLine = aro.sNumDoc ++ " " ++ nDateToNString(aro.dDoc) ++ " " ++ Btk_ObjectTypeApi().calcHeadLine(aro.idObjectType)
        }
      }
    }
    svHeadLine
  }
  private var isAutoNumAttrMetaInited = false
  //полная информация о настройках автонумерующихся атрибутов
  private var _autoNumAttrMeta: JObject = _
  //информация о автонумерующихся атрибутах и их разрезах
  private var autoNumAttrMap: HashMap[String, Map[String, String]] = _
  //информация о разрезах, и какие атрибуты от них зависят
  private var autoNumDimMap: HashMap[String, List[String]] = _
  //информация о атрибутах, от которых зависит значение маски
  private var autoNumMaskAttrMap: HashMap[String, List[String]] = _
  
  //инициализация настроек автонумерации класса
  protected def autoNumLazyInitMeta(): Unit = {
    if (!isAutoNumAttrMetaInited) {
      val jBasic = JObject()
      var jAunAttr = JObject()
      var jDims = JObject()
      var jDim = JObject()
      
      jAunAttr = jBasic.createJObject("sNumDoc")
      jAunAttr.set(Btk_Autonum_Pkg.AttrMetaKeyId, 1.nn)
      jAunAttr.set(Btk_Autonum_Pkg.AttrMetaKeyHasDims, true)
      jAunAttr.set(Btk_Autonum_Pkg.AttrMetaKeyFillGap, true)
      jDims = jAunAttr.createJObject(Btk_Autonum_Pkg.AttrMetaKeyDims)
      
      jDim = jDims.createJObject("idDepOwner")
      jDim.set(Btk_Autonum_Pkg.AttrMetaKeyDimAttr, "idDepOwner")
      jDim.set(Btk_Autonum_Pkg.AttrMetaKeyDimDataType, "Long")
      jDim.set(Btk_Autonum_Pkg.AttrMetaKeyDimIsExpression, false)
      
      
      //проверка проектного переопределения
      val jOverride = Btk_Autonum_Pkg().getProjectOverride(idClass)
      
      for ((key, jValue) <- jOverride) {
        key.get match {
          case "sNumDoc" =>
             val id = jBasic.getJValue(key).asJObject.getNNumber(Btk_Autonum_Pkg.AttrMetaKeyId)
             jValue.asJObject.set(Btk_Autonum_Pkg.AttrMetaKeyId, id)
             jBasic.set(key, jValue)
          case _ =>
        }
      }
      autoNumAttrMap = Btk_Autonum_Pkg().buildAutoNumAttrMap(jBasic)
      autoNumDimMap = Btk_Autonum_Pkg().buildAutoNumDimMap(jBasic)
      autoNumMaskAttrMap = Btk_Autonum_Pkg().buildAutoNumMaskAttrMap(jBasic)
      _autoNumAttrMeta = jBasic
      isAutoNumAttrMetaInited = true
    }
  
    _autoNumAttrMeta
  }
  /**
    * Получение полной настройки атрибутов класса.
    * Может быть проектное переопределение
    * @return json-объект, где ключ - имя автонумерующегося атрибута.
    */
  private def _autoNumGetAttrMeta: JObject = {
    autoNumLazyInitMeta()
    _autoNumAttrMeta
  }
  
  //создание таблиц
  def autoNumCreateTable: Unit = {
    autoNumCreateTable()
  }
  
  //создание таблиц
  def autoNumCreateTableByAttr(attrName: String): Unit = {
    autoNumCreateTable(List(attrName))
  }
  
  def autoNumCreateTable(attrToRecreateList: List[String] = List()): Unit = {
    def checkDrop(attrName: String, newAttrMapParam: Map[String, String]): NLong = {
      val nvRes: NLong =
        if (attrToRecreateList.contains(attrName)) 1.nl
        else Btk_Autonum_Pkg().checkTableNeedDrop(this,attrName,newAttrMapParam)
      nvRes
    }
  
    var newAttrMap = Map[String, String]()
    for (attrName <- List("sNumDoc")) {
      val jMeta = _autoNumGetAttrMeta.getJValue(attrName).asJObject
  
      if (jMeta.getBoolean(Btk_Autonum_Pkg.AttrMetaKeyHasDims)) {
        val mapBuilder = HashMap.newBuilder[String, String]
        for ((dimName, dim) <- jMeta.getJValue(Btk_Autonum_Pkg.AttrMetaKeyDims).asJObject) {
          val jDim = dim.asJObject
          mapBuilder += dimName.get -> Btk_Autonum_Pkg().getAttrTypeForAunTable(jDim.getNString(Btk_Autonum_Pkg.AttrMetaKeyDimDataType))
        }
        newAttrMap = mapBuilder.result()
      } else {
        newAttrMap = Map()
      }
  
      val needDrop = checkDrop(attrName,newAttrMap) === 1.nl
      Btk_Autonum_Pkg().createEnvironment(entityName, attrName, jMeta, needDrop)
  
      if (attrToRecreateList.contains("sAutonumFillGap")) {
        val spaceTable = Btk_Autonum_Pkg().buildSpaceTableName(entityName, jMeta.getNNumber(Btk_Autonum_Pkg.AttrMetaKeyId))
        val sql = s"delete from $spaceTable"
        ATSQL(sql).execute()
      }
    }
    autoNumConfigDataInit()
  }
  
  
  private val autoNumGetAttrMetaMap = mutable.HashMap[String, HashMap[NString, NString]]()
  
  override def autoNumGetAttrMeta(spAttr: String): HashMap[NString, NString] = {
    spAttr match {
      case "sNumDoc" =>
        autoNumGetAttrMetaMap.getOrElseUpdate(spAttr, {
          val jMeta = _autoNumGetAttrMeta.getJValue(spAttr).asJObject
          val id = jMeta.getNNumber(Btk_Autonum_Pkg.AttrMetaKeyId)
          val className = "Demo_Lesson9DocForReport"
          val mapBuilder = HashMap.newBuilder[NString, NString]
          if (jMeta.getBoolean(Btk_Autonum_Pkg.AttrMetaKeyHasDims)) {
            mapBuilder += "maintable".ns -> Btk_Autonum_Pkg().buildMainTableName(className, id)
            mapBuilder += "spacetable".ns -> Btk_Autonum_Pkg().buildSpaceTableName(className, id)
            mapBuilder += "sequence".ns -> Btk_Autonum_Pkg().buildMainTableSeqName(className, id)
            mapBuilder += "seqspace".ns -> Btk_Autonum_Pkg().buildSpaceTableSeqName(className, id)
  
            for ((dimName, dim) <- jMeta.getJValue(Btk_Autonum_Pkg.AttrMetaKeyDims).asJObject) {
              val jDim = dim.asJObject
              if (jDim.getBoolean(Btk_Autonum_Pkg.AttrMetaKeyDimIsExpression)){
                mapBuilder += s"dimexpr_$dimName".ns -> jDim.getNString(Btk_Autonum_Pkg.AttrMetaKeyDimExpression)
              }
            }
          } else {
            mapBuilder += "simpleseq".ns -> Btk_Autonum_Pkg().buildSimpleSeqName(className, id)
          }
  
          val mask = jMeta.getNString("mask")
          if (mask.isNotNullOrEmpty) {
            mapBuilder += "mask".ns -> mask
          }
  
          mapBuilder.result()
        })
      case _ => HashMap.empty[NString, NString]
    }
  }
  
  //апдейт конфигурации автонумерации
  def autoNumConfigDataInit(): Unit = {
    for (attrName <- List("sNumDoc")) {
      val jMeta = _autoNumGetAttrMeta.getJValue(attrName).asJObject
      Btk_Autonum_Pkg().saveMeta(entityName, attrName, jMeta)
    }
  }
           
  
  private val autoNumBtkId = collection.mutable.Map[String, NLong]()
  
  //апдейт конфигурации автонумерации
  def autoNumConfigDataUpdate(ids: Array[java.lang.Long], attrName: String): Unit = {
    var idvAutonumAttr = 1.nn
    var idvAutoNum: NLong = None.nl
    attrName match {
      case "sNumDoc" => idvAutonumAttr = _autoNumGetAttrMeta.getJValue(attrName).asJObject.getNNumber(Btk_Autonum_Pkg.AttrMetaKeyId)
      case _ =>
    }
    for (id <- ids){
      val rop = load(id)
      attrName match {
        case "sNumDoc" => idvAutoNum = rop.get(_.sNumDocidVer_dz)
        case _ =>
      }
      if (idvAutoNum.isNull){
        if (autoNumBtkId.contains(attrName))
          idvAutoNum = autoNumBtkId(attrName)
        else {
          idvAutoNum = ASQL"""SELECT max(t.id) as id from btk_autonum t where t.sClassName = 'Demo_Lesson9DocForReport' and t.idautonumattr = ${idvAutonumAttr};"""
             .as(SqlParser.long("id").?.single).map(a => a.nl).getOrElse(None.nl)
          autoNumBtkId.put(attrName,idvAutoNum)
        }
        rop :> { r =>
          attrName match {
            case "sNumDoc" => r.sNumDocidVer_dz = idvAutoNum
            case _ =>
          }
        }
      }
    }
  }
  
           
  private val jexlCScriptMap = mutable.HashMap[String, JexlCompiledScript]()
  
  private def evaluateJexl(counter: NNumber, spMask: String, attrName: String, rop: ApiRop): NString = {
    val expr = jexlCScriptMap.getOrElseUpdate(attrName, Gtk_JexlPkg().jexlScript.compile(spMask))
    rop :> {
        aro =>
          val res = expr.eval(mutable.HashMap("counter" -> counter.toString, "self" -> aro))
          res.asInstanceOf[String].ns
      }
  }
           
  
  override def calculateDimensionValue(autonumAttrName: String, dimName: String, attrName: String, aro: EntityAro[_], attrValue: AnyRef): AnyRef = {
    val svExpr = if (autoNumGetAttrMeta(autonumAttrName).contains("dimexpr_"+dimName)) autoNumGetAttrMeta(autonumAttrName)("dimexpr_"+dimName).get else ""
    var res: AnyRef = attrValue
    if (svExpr.isNotNullOrEmpty) {
      val expr =
        if (jexlCScriptMap.contains(autonumAttrName+"_"+dimName))
          jexlCScriptMap(autonumAttrName+"_"+dimName)
        else
          Gtk_JexlPkg().jexlScript.compile(svExpr)
        jexlCScriptMap.put(autonumAttrName+"_"+dimName,expr)
        res = expr.eval(mutable.HashMap("dimValue" -> attrValue, "self" -> aro.asInstanceOf[ARO]))
    }
    res
  }
        
  
  //заполнение данных для простой автонумерации
  override def autoNumUpdateSimple(attrName: String,objIds: Array[java.lang.Long]): Unit = {
    val svMask = if (autoNumGetAttrMeta(attrName).contains("mask")) autoNumGetAttrMeta(attrName)("mask") else None.ns
    val sequence = autoNumGetAttrMeta(attrName)("simpleseq").get
    val navNum = (for(seq <- new ASelect{
      val nVal = asNNumber("nVal")
      SQL"""
         WITH RECURSIVE t(nOrder,nVal) AS (
             VALUES (1,nextval('#$sequence'))
             UNION ALL
             SELECT nOrder+1,
             	     nextval('#$sequence')
               FROM t
              WHERE nOrder < ${objIds.length}
         )
         SELECT t.nVal
           FROM t
      """
    }) yield (seq.nVal().get)).toList
  
    for (i <- 1 to objIds.length) {
      val rop = load(objIds.apply(i - 1))
      autoNumCalcAndUpdateAttr(rop, attrName, navNum.apply(i - 1), svMask.getOrElse(""))
    }
  }
         
  
  //заполнение данных
  override def autoNumPerformUpdateNew(naStartNum: List[NNumber], ids: List[List[java.lang.Long]], idaTableAn: List[NLong], attrName: String, naActionType: List[Int], savMask: List[String], bpFillGap: NNumber = 1.nn): Unit = {
    val svDefMask = if (autoNumGetAttrMeta(attrName).contains("mask")) autoNumGetAttrMeta(attrName)("mask") else None.ns
    val table = autoNumGetAttrMeta(attrName)("maintable").get
    var nvIdx = 0
    for (startNum <- naStartNum) {
      var maxNum = startNum
      val svMask = if (savMask.apply(nvIdx) == "Null") NString() else savMask.apply(nvIdx).evl(svDefMask).nvl("")
      for (elem <- ids.apply(nvIdx)) {
        maxNum += 1.nn
        val rop = load(elem)
        autoNumCalcAndUpdateAttr(rop, attrName, if (naActionType.apply(nvIdx) == 3) None.nn else maxNum, svMask.getOrElse(""))
      }
      //update таблицы пропусков
      if (idaTableAn.apply(nvIdx).isNotNull) {
        val svMaxNum = s"nMaxNum = ${maxNum.get}, sMask = '$svMask'"
        val svHasSpace = s"bHasSpace = 0"
        val svUpdate = naActionType.apply(nvIdx) match {
          case 1 => svMaxNum
          case 2 => svMaxNum + "," + svHasSpace
          case _ => svMaxNum
        }
        session.atConnectionAccessor.forIt{con =>
          val sql =
            s"""update $table
                  set $svUpdate
             where id = ${idaTableAn.apply(nvIdx)}"""
  
          for (stmt <- resource.managed(con.prepareStatement(sql))) {
            stmt.executeUpdate()
          }
        }
      }
      //следующий индекс
      nvIdx += 1
    }
  
  }
         
  
  // Карта сформированных запросов разрезов, индексированная по имени автонумерующегося атрибута
  private val dimQueryMap = mutable.HashMap[String, String]()
  
  //Карта функций преобразования значения разрезов в бидны, индексированная по имени автонумерующегося атрибута
  private val dimBindMap = mutable.HashMap[String, HashMap[String, (String, AnyRef) => NamedParameter]]()
  
  //получение строк запроса
  override def autoNumBuildQueryDimListByAttr(attrName: String, paramList: Map[String, AnyRef]): Option[AutonumDimQuery] = {
    attrName match {
      case "sNumDoc" =>
        val jMeta = _autoNumGetAttrMeta.getJValue(attrName).asJObject
        val query = dimQueryMap.getOrElseUpdate(attrName, Btk_Autonum_Pkg().buildDimQuery(entityName, attrName, jMeta))
        val bindFuncs = dimBindMap.getOrElseUpdate(attrName, Btk_Autonum_Pkg().buildDimBindFuncMap(entityName, attrName, jMeta))
        Option(AutonumDimQuery(query, bindFuncs))
      case _ => None
    }
  }
  
  override def autoNumQueryDimListByAttr(attrName: String, paramList: Map[String, AnyRef]): List[AutonumRow] = {
    autoNumBuildQueryDimListByAttr(attrName, paramList) match {
      case Some(query) => Btk_Autonum_Pkg().queryDimListByAttr(query.text, paramList, query.dimBindFuncMap)
      case None => List()
    }
  }
         
  
  //Карта сформированных insert-ов разрезов, индексированная по имени автонумерующегося атрибута
  private val dimInsertMap = mutable.HashMap[String, String]()
  
  //вставка данных при отсутствии записей
  override def autoNumBuildInsertRowByAttr(attrName: String, paramList: Map[String, AnyRef]): Option[AutonumDimQuery] = {
    attrName match {
      case "sNumDoc" =>
        val jMeta = _autoNumGetAttrMeta.getJValue(attrName).asJObject
        val query = dimInsertMap.getOrElseUpdate(attrName, Btk_Autonum_Pkg().buildDimInsert(entityName, attrName, jMeta))
        val bindFuncs = dimBindMap.getOrElseUpdate(attrName, Btk_Autonum_Pkg().buildDimBindFuncMap(entityName, attrName, jMeta))
        Option(AutonumDimQuery(query, bindFuncs))
      case _ => None
    }
  }
  override def autoNumInsertRow(attrName: String, paramList: Map[String, AnyRef], maxNum: NNumber): Option[Long] = {
    autoNumBuildInsertRowByAttr(attrName, paramList) match {
      case Some(query) => Btk_Autonum_Pkg().insertDimByAttr(query.text, maxNum, paramList, query.dimBindFuncMap)
      case None => None
    }
  }
         
  
  //Выдача и обновление значений автонумерующихся атрибутов.
  override def bulkRequestAutoNumBySlice(attrName: String, dimValueMap: Map[String, AnyRef], objIds: Array[java.lang.Long]): Unit = {
    val jMeta = _autoNumGetAttrMeta.getJValue(attrName).asJObject
    if (!jMeta.getBoolean(Btk_Autonum_Pkg.AttrMetaKeyHasDims)) {
      //без заполнения пропусков
      autoNumUpdateSimple(attrName, objIds)
    } else {
      //с заполнением пропусков
      Btk_Autonum_Pkg().bulkRequestAutoNumBySlice(this, attrName, dimValueMap, objIds, if (jMeta.getBoolean(Btk_Autonum_Pkg.AttrMetaKeyFillGap)) 1.nn else 0.nn)
    }
    autoNumConfigDataUpdate(objIds,attrName)
  }
         
  
  //удаление данных о занятых номерах
  override def bulkDeleteAutoNumBySlice(attrName: String, dimValueMap: Map[String, AnyRef], sliceIds: Array[AnyRef]): Unit = {
    autoNumLazyInitMeta()
    val jMeta = _autoNumGetAttrMeta.getJValue(attrName).asJObject
    if (jMeta.getBoolean(Btk_Autonum_Pkg.AttrMetaKeyFillGap)) {
      Btk_Autonum_Pkg().bulkDeleteAutoNumBySlice(this, attrName, dimValueMap, sliceIds)
    }
  }
         
  protected def autoNumCalcAndUpdateAttr(rop: ApiRop, attrName: String, counter: NNumber): Unit = {
    autoNumCalcAndUpdateAttr(rop, attrName, counter, "")
  }
  protected def autoNumCalcAndUpdateAttr(rop: ApiRop, attrName: String, counter: NNumber, sMask: String): Unit = {
    rop :> { r =>
      attrName match {
        case "sNumDoc" =>
          val svMask = sMask.evl(if (autoNumGetAttrMeta(attrName).contains("mask")) autoNumGetAttrMeta(attrName)("mask") else None.ns)
          r.sNumDoc =
            if (counter.isNull) {
              counter.ns
            } else     
            if (svMask.isNotNullOrEmpty) {
              evaluateJexl(counter, svMask.get, attrName, rop)
            } else {
              counter.toString.ns
            }
        
            r.sNumDoc_dz = counter.ns
                       
            var mc = getMnemoCode(rop.idJ)
            if (mc.length > 512) {
              mc = mc.substr(0, 512)
            }
            rop :> (r => EntityAroAccessor.set(r, "sMnemoCode_dz", mc.get))
            Btk_ObjectApi().loadByGid(rop.gid) :> { r => r.sMnemoCode = mc }
        
                     
          session.registerAutoCalcAttrManager.postRequest(this, rop.idJ)
          session.registerAutoCalcAttrManager.postRequestCalcHl(this, rop.idJ)
      }
    }
  }
  override def autoNumRefreshAttrValue(objId: java.lang.Long, attrName: String): Unit = {
    attrName match {
      case "sNumDoc" =>
        val rop = load(objId)
        if (!(rop.get(_.sNumDocBMs_dz) === 1.nn) && rop.get(_.sNumDoc_dz).isNotNullOrEmpty) {
          autoNumCalcAndUpdateAttr(rop, attrName, rop.get(_.sNumDoc_dz).nn, "")
        }
                   
    }
  }
  protected def afterInsertAutoNum(rop: ApiRop): Unit = {
  
    autoNumLazyInitMeta()
    val api = this
    val idv = rop.idJ
             
    //атрибуты без разреза
    for ((attrName, attrDimMap) <- autoNumAttrMap) {
      if (attrDimMap.isEmpty) {
        beforeAutoNumChange(rop, attrName)
      }
    }
  
  }
  
  protected def autoNumBeforeSetter(rop: ApiRop, changedAttr: String): Unit = {
    autoNumLazyInitMeta()
    if (autoNumDimMap.contains(changedAttr)) {
      for (autoNumAttr <- autoNumDimMap(changedAttr)) {
        val canChange =
          autoNumAttr match {
            case "sNumDoc" => (rop.get(_.sNumDocBMs_dz).nvl(0.nn) === 0.nn).isTrue
            case _ => false
          }
  
        if (canChange) {
          beforeAutoNumChange(rop, autoNumAttr)
        }
      }
    }
  }
         
  
  protected def autoNumAfterSetter(rop: ApiRop, changedAttr: String): Unit = {
      autoNumLazyInitMeta()
      if (autoNumMaskAttrMap.contains(changedAttr)) {
        for (autoNumAttr <- autoNumMaskAttrMap(changedAttr)) {
          autoNumRefreshAttrValue(rop.idJ, autoNumAttr)
        }
      }
    }
         
  
  protected def beforeAutoNumChange(rop: ApiRop, autoNumAttr: String): Unit = {
    autoNumLazyInitMeta()
    val api = this
    val idv = rop.idJ
               
    session.registerAutonumManager.postRequest(api, idv, autoNumAttr, autoNumAttrMap(autoNumAttr))
  }
           
  
  protected def removeAutoNumChange(rop: ApiRop, autoNumAttr: String): Unit = {
    val api = this
    val idv = rop.idJ
             
    session.registerAutonumManager.removeObjectsFromRequest(api, idv, autoNumAttr)
  }
         
  
  def copyObject(idFrom: NLong, idTo: NLong, idParent: NLong, params: Btk_CopyObjectParam): NLong = {
    if (idFrom.isNull) throw AppException("Не передан идентификатор копируемого объекта.")
    val ropTo = if (idTo.isNull) this.insert() else this.load(idTo)
    val ropFrom = this.load(idFrom)
    val rvFrom = ropFrom.copyAro()
    ropTo :/ { r => 
      dpi.setidObjectType(r,rvFrom.idObjectType)
      dpi.setidLibrarian(r,rvFrom.idLibrarian)
      dpi.setnSum(r,rvFrom.nSum)
      dpi.setidDepOwner(r,rvFrom.idDepOwner)
      dpi.setgidSrc(r,rvFrom.gidSrc)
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
      if (isCopyCollection(Demo_Lesson9DocForReportDetApi())) {
        for (det <- Demo_Lesson9DocForReportDetApi().byParent(ropFrom)){
          val idNew = Demo_Lesson9DocForReportDetApi().copyObject(det.get(_.id),None.nl,ropTo.get(_.id))
        }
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
  
  override def validateRequired(rop: ApiRop): Unit = {
    import ru.bitec.app.gtk.eclipse.exception.ApiException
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
  
  trait Demo_Lesson9DocForReportDpiSetter {
  
  
  def delete(rop: ApiRop): Unit = {

    Btk_DpiInjectionPkg().beforeDelete(rop)

    if (rop.get(_.sNumDocBMs_dz).nvl(0.nn) === 0.nn)
      beforeAutoNumChange(rop, "sNumDoc")
    for (crop <- Btk_AttachItemApi().byParent(rop)) {
      Btk_AttachItemApi().delete(crop)
    }
    for (det <- Demo_Lesson9DocForReportDetApi().byParent(rop))  {
      Demo_Lesson9DocForReportDetApi().delete(det)
    }
    for (det <- Btk_AttachItemApi().byParent(rop))  {
      Btk_AttachItemApi().delete(det)
    }
    Btk_ObjectApi().deleteByKey(rop.gid.get)
    Btk_ObjectStateHistoryApi().deleteByObj(rop)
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
                 
      if (!defaultValuesOnInsert.jexlValueMap.contains("dDoc")) {
        dpi.setdDoc(rop, NDate.now())
      }
                     
      afterInsertAutoNum(rop)
      dpi.setidState(rop, Btk_ClassStateApi().getClassStartState(idClass))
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
    def setsNumDoc(rop: ApiRop, value: NString): Unit = {
      val oldValue = rop.get(_.sNumDoc)
      beforeSetter(rop, "sNumDoc")
      Btk_DpiInjectionPkg().beforeSetter(rop, value, oldValue, "setsNumDoc")
      rop :> { r =>
        r.sNumDoc = value
        if (r.sNumDocBMs_dz === 1.nn){
          if (value.isNotNullOrEmpty)
            removeAutoNumChange(rop, "sNumDoc")
          else {
            r.sNumDocBMs_dz = 0.nn
            r.sNumDoc_dz = None.ns
          }
          beforeAutoNumChange(rop, "sNumDoc")
        }
      }
      var mc = getMnemoCode(rop.idJ)
      if (mc.length > 512) {
        mc = mc.substr(0, 512)
      }
      rop :> (r => EntityAroAccessor.set(r, "sMnemoCode_dz", mc.get))
      Btk_ObjectApi().loadByGid(rop.gid) :> { r => r.sMnemoCode = mc }
      Btk_DpiInjectionPkg().afterSetter(rop, value, oldValue, "setsNumDoc")
      afterSetter(rop, "sNumDoc")
    }
    def setdDoc(rop: ApiRop, value: NDate): Unit = {
      val oldValue = rop.get(_.dDoc)
      beforeSetter(rop, "dDoc")
      Btk_DpiInjectionPkg().beforeSetter(rop, value, oldValue, "setdDoc")
      rop :> (r => r.dDoc = value)
      Btk_DpiInjectionPkg().afterSetter(rop, value, oldValue, "setdDoc")
      afterSetter(rop, "dDoc")
    }
    def setidState(rop: ApiRop, value: NLong): Unit = {
      val oldValue = rop.get(_.idState)
      if (oldValue.isNotNull) {
        Btk_ObjectTypePkg().validateObjectTypeRequiredByState(rop, value)
      }
      beforeSetter(rop, "idState")
      Btk_DpiInjectionPkg().beforeSetter(rop, value, oldValue, "setidState")
      rop :> (r => r.idState = value)
      dpi.setidStateMC(rop, Btk_ClassStateApi().get(value).map(_.get(_.nOrder)).nn)
      Btk_ObjectStateHistoryApi().createItem(rop, oldValue, value)
      Btk_DpiInjectionPkg().afterSetter(rop, value, oldValue, "setidState")
      afterSetter(rop, "idState")
      Btk_DpiInjectionPkg().afterSetIdState(rop, oldValue)
    }
    def setidStateMC(rop: ApiRop, value: NNumber): Unit = {
      val oldValue = rop.get(_.idStateMC)
      beforeSetter(rop, "idStateMC")
      Btk_DpiInjectionPkg().beforeSetter(rop, value, oldValue, "setidStateMC")
      rop :> (r => r.idStateMC = value)
      Btk_DpiInjectionPkg().afterSetter(rop, value, oldValue, "setidStateMC")
      afterSetter(rop, "idStateMC")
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
    def setidLibrarian(rop: ApiRop, value: NLong): Unit = {
      val oldValue = rop.get(_.idLibrarian)
      beforeSetter(rop, "idLibrarian")
      Btk_DpiInjectionPkg().beforeSetter(rop, value, oldValue, "setidLibrarian")
      rop :> (r => r.idLibrarian = value)
      Btk_DpiInjectionPkg().afterSetter(rop, value, oldValue, "setidLibrarian")
      afterSetter(rop, "idLibrarian")
    }
    def setnSum(rop: ApiRop, value: NNumber): Unit = {
      val oldValue = rop.get(_.nSum)
      beforeSetter(rop, "nSum")
      Btk_DpiInjectionPkg().beforeSetter(rop, value, oldValue, "setnSum")
      rop :> (r => r.nSum = value)
      Btk_DpiInjectionPkg().afterSetter(rop, value, oldValue, "setnSum")
      afterSetter(rop, "nSum")
    }
    def setidDepOwner(rop: ApiRop, value: NLong): Unit = {
      val oldValue = rop.get(_.idDepOwner)
      beforeSetter(rop, "idDepOwner")
      Btk_DpiInjectionPkg().beforeSetter(rop, value, oldValue, "setidDepOwner")
      rop :> (r => r.idDepOwner = value)
      Btk_DpiInjectionPkg().afterSetter(rop, value, oldValue, "setidDepOwner")
      afterSetter(rop, "idDepOwner")
    }
    def setgidSrc(rop: ApiRop, value: NGid): Unit = {
      val oldValue = rop.get(_.gidSrc)
      beforeSetter(rop, "gidSrc")
      Btk_DpiInjectionPkg().beforeSetter(rop, value, oldValue, "setgidSrc")
      rop :> (r => r.gidSrc = value)
      Btk_DpiInjectionPkg().afterSetter(rop, value, oldValue, "setgidSrc")
      afterSetter(rop, "gidSrc")
    }
    def setsNumDoc_dz(rop: ApiRop, value: NString): Unit = {
      val oldValue = rop.get(_.sNumDoc_dz)
      beforeSetter(rop, "sNumDoc_dz")
      Btk_DpiInjectionPkg().beforeSetter(rop, value, oldValue, "setsNumDoc_dz")
      rop :> (r => r.sNumDoc_dz = value)
      Btk_DpiInjectionPkg().afterSetter(rop, value, oldValue, "setsNumDoc_dz")
      afterSetter(rop, "sNumDoc_dz")
    }
    def setsNumDocBMs_dz(rop: ApiRop, value: NNumber): Unit = {
      val oldValue = rop.get(_.sNumDocBMs_dz)
      beforeSetter(rop, "sNumDocBMs_dz")
      Btk_DpiInjectionPkg().beforeSetter(rop, value, oldValue, "setsNumDocBMs_dz")
      rop :> (r => r.sNumDocBMs_dz = value)
      Btk_DpiInjectionPkg().afterSetter(rop, value, oldValue, "setsNumDocBMs_dz")
      afterSetter(rop, "sNumDocBMs_dz")
    }
    def setsNumDocidVer_dz(rop: ApiRop, value: NLong): Unit = {
      val oldValue = rop.get(_.sNumDocidVer_dz)
      beforeSetter(rop, "sNumDocidVer_dz")
      Btk_DpiInjectionPkg().beforeSetter(rop, value, oldValue, "setsNumDocidVer_dz")
      rop :> (r => r.sNumDocidVer_dz = value)
      Btk_DpiInjectionPkg().afterSetter(rop, value, oldValue, "setsNumDocidVer_dz")
      afterSetter(rop, "sNumDocidVer_dz")
    }
  }
  
  object Demo_Lesson9DocForReportDpiSetter extends Demo_Lesson9DocForReportDpiSetter
  
  def dpi: Demo_Lesson9DocForReportDpiSetter = Demo_Lesson9DocForReportDpiSetter
  
  def setidClass(rop: ApiRop, value: NLong): Unit = dpi.setidClass(rop, value)
  def setgid(rop: ApiRop, value: NGid): Unit = dpi.setgid(rop, value)
  def setsNumDoc(rop: ApiRop, value: NString): Unit = dpi.setsNumDoc(rop, value)
  def setdDoc(rop: ApiRop, value: NDate): Unit = dpi.setdDoc(rop, value)
  def setidState(rop: ApiRop, value: NLong): Unit = dpi.setidState(rop, value)
  def setidStateMC(rop: ApiRop, value: NNumber): Unit = dpi.setidStateMC(rop, value)
  def setidObjectType(rop: ApiRop, value: NLong): Unit = dpi.setidObjectType(rop, value)
  def setidLibrarian(rop: ApiRop, value: NLong): Unit = dpi.setidLibrarian(rop, value)
  def setnSum(rop: ApiRop, value: NNumber): Unit = dpi.setnSum(rop, value)
  def setidDepOwner(rop: ApiRop, value: NLong): Unit = dpi.setidDepOwner(rop, value)
  def setgidSrc(rop: ApiRop, value: NGid): Unit = dpi.setgidSrc(rop, value)
  def setsNumDoc_dz(rop: ApiRop, value: NString): Unit = dpi.setsNumDoc_dz(rop, value)
  def setsNumDocBMs_dz(rop: ApiRop, value: NNumber): Unit = dpi.setsNumDocBMs_dz(rop, value)
  def setsNumDocidVer_dz(rop: ApiRop, value: NLong): Unit = dpi.setsNumDocidVer_dz(rop, value)
  
  protected def beforeSetter(rop: ApiRop, attrName: String): Unit = {
    autoNumBeforeSetter(rop, attrName)
  }
  protected def afterSetter(rop: ApiRop, attrName: String): Unit = {
    autoNumAfterSetter(rop, attrName)
    session.registerAutoCalcAttrManager.postRequest(this, rop.idJ)
    if (attrName == "sNumDoc" || attrName == "dDoc" || attrName == "idObjectType") {
      session.registerAutoCalcAttrManager.postRequestCalcHl(this, rop.idJ)
    }
  }
}

trait Demo_Lesson9DocForReportDro extends SEntityAro[java.lang.Long]{
  def id: NLong = NLong(key.asInstanceOf[java.lang.Long])
  def id_=(value: NLong): Unit = key = value.get
  def idClass: NLong = NLong(get("idClass"))
  def idClass_=(value: NLong):Unit = set("idClass",value.get)
  def gid: NGid = NGid(get("gid"))
  def gid_=(value: NGid): Unit = set("gid",value.get)
  def sNumDoc: NString = NString(get("sNumDoc"))
  def sNumDoc_=(value: NString):Unit = set("sNumDoc",value.get)
  def dDoc: NDate = NDate(get("dDoc"))
  def dDoc_=(value: NDate):Unit = set("dDoc",value.get)
  def idState: NLong = NLong(get("idState"))
  def idState_=(value: NLong):Unit = set("idState",value.get)
  def idStateMC: NNumber = NNumber(get("idStateMC"))
  def idStateMC_=(value: NNumber):Unit = set("idStateMC",value.get)
  def idObjectType: NLong = NLong(get("idObjectType"))
  def idObjectType_=(value: NLong):Unit = set("idObjectType",value.get)
  def idLibrarian: NLong = NLong(get("idLibrarian"))
  def idLibrarian_=(value: NLong):Unit = set("idLibrarian",value.get)
  def nSum: NNumber = NNumber(get("nSum"))
  def nSum_=(value: NNumber):Unit = set("nSum",value.get)
  def idDepOwner: NLong = NLong(get("idDepOwner"))
  def idDepOwner_=(value: NLong):Unit = set("idDepOwner",value.get)
  def gidSrc: NGid = NGid(get("gidSrc"))
  def gidSrc_=(value: NGid): Unit = set("gidSrc",value.get)
  def sNumDoc_dz: NString = NString(get("sNumDoc_dz"))
  def sNumDoc_dz_=(value: NString):Unit = set("sNumDoc_dz",value.get)
  def sNumDocBMs_dz: NNumber = NNumber(get("sNumDocBMs_dz"))
  def sNumDocBMs_dz_=(value: NNumber):Unit = set("sNumDocBMs_dz",value.get)
  def sNumDocidVer_dz: NLong = NLong(get("sNumDocidVer_dz"))
  def sNumDocidVer_dz_=(value: NLong):Unit = set("sNumDocidVer_dz",value.get)
}

trait Demo_Lesson9DocForReportDta[ARO <: Aro[java.lang.Long], API <: Api[java.lang.Long, ARO], ATA <: BaseAtaImpl[java.lang.Long, ARO, API]] extends BaseAta[java.lang.Long, ARO, API, ATA]{
  val id = longColumn("id")
  val idClass = longColumn("idClass")
  val gid = gidColumn("gid")
  val sNumDoc = stringColumn("sNumDoc")
  val dDoc = dateColumn("dDoc")
  val idState = longColumn("idState")
  val idStateMC = numberColumn("idStateMC")
  val idObjectType = longColumn("idObjectType")
  val idLibrarian = longColumn("idLibrarian")
  val nSum = numberColumn("nSum")
  val idDepOwner = longColumn("idDepOwner")
  val gidSrc = gidColumn("gidSrc")
  val sNumDoc_dz = stringColumn("sNumDoc_dz")
  val sNumDocBMs_dz = numberColumn("sNumDocBMs_dz")
  val sNumDocidVer_dz = longColumn("sNumDocidVer_dz")
}
