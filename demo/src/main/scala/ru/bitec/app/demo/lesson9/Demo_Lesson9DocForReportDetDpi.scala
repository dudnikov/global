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
import ru.bitec.app.gtk.eclipse.json.{JESegment, JEmbeddedDoc}
import ru.bitec.app.btk.class_.jidext.JIdExtApi
import ru.bitec.app.gtk.lang.json.{JValue, JObject}
import ru.bitec.app.gtk.eclipse.rdb.EntityAro
import ru.bitec.app.btk.{AutonumRow, AutonumApi, Btk_DpiInjectionPkg, Btk_CopyObjectParam, Btk_Autonum_Pkg, Btk_UniversalTabPkg, Btk_AttributeApi, AutonumDimQuery, Btk_Pkg}
import scala.collection.mutable.ListBuffer
import scala.collection.immutable.HashMap
import ru.bitec.app.gtk.jexl.JexlCompiledScript
import anorm.SqlParser.{flatten, int}
import ru.bitec.app.gtk.exception.AppException
import ru.bitec.app.gtk.jexl.session.Gtk_JexlPkg
import anorm.{NamedParameter, SqlParser, SQL}
import ru.bitec.app.btk.class_.attr.AttrApi
import ru.bitec.app.btk.class_.service.audit.Btk_AuditPkg
import scala.collection.mutable

trait Demo_Lesson9DocForReportDetDpi[ARO <: Demo_Lesson9DocForReportDetDro, API <: Demo_Lesson9DocForReportDetDpi[ARO, API, ATA], ATA <: Demo_Lesson9DocForReportDetDta[ARO, API, ATA]] extends ChildApi[java.lang.Long, ARO, API] with AutonumApi  with JIdExtApi[EntityAbst,java.lang.Long, ARO] with AttrApi[java.lang.Long, ARO] {
  
  protected def entityAta: ATA
  
  type DpiRop = Rop[java.lang.Long, Demo_Lesson9DocForReportDetDro]
  
  override def entityClass: Class[_ <: EntityAbst] = classOf[Demo_Lesson9DocForReportDet]
  
  private var _idClass: NLong = None.nl
  
  override def idClass: NLong = {
    if (_idClass.isNull)
      _idClass = Btk_ClassApi().findByMnemoCode(entityClass.getSimpleName.ns)
    _idClass
  }
  
  private lazy val thisDpi = this
  
  override def parentEntityName: String = "Demo_Lesson9DocForReport"

  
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
      
      jAunAttr = jBasic.createJObject("sNumber")
      jAunAttr.set(Btk_Autonum_Pkg.AttrMetaKeyId, 1.nn)
      jAunAttr.set(Btk_Autonum_Pkg.AttrMetaKeyHasDims, true)
      jAunAttr.set(Btk_Autonum_Pkg.AttrMetaKeyFillGap, true)
      jDims = jAunAttr.createJObject(Btk_Autonum_Pkg.AttrMetaKeyDims)
      
      jDim = jDims.createJObject("idDoc")
      jDim.set(Btk_Autonum_Pkg.AttrMetaKeyDimAttr, "idDoc")
      jDim.set(Btk_Autonum_Pkg.AttrMetaKeyDimDataType, "Long")
      jDim.set(Btk_Autonum_Pkg.AttrMetaKeyDimIsExpression, false)
      
      
      //проверка проектного переопределения
      val jOverride = Btk_Autonum_Pkg().getProjectOverride(idClass)
      
      for ((key, jValue) <- jOverride) {
        key.get match {
          case "sNumber" =>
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
    for (attrName <- List("sNumber")) {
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
      case "sNumber" =>
        autoNumGetAttrMetaMap.getOrElseUpdate(spAttr, {
          val jMeta = _autoNumGetAttrMeta.getJValue(spAttr).asJObject
          val id = jMeta.getNNumber(Btk_Autonum_Pkg.AttrMetaKeyId)
          val className = "Demo_Lesson9DocForReportDet"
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
    for (attrName <- List("sNumber")) {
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
      case "sNumber" => idvAutonumAttr = _autoNumGetAttrMeta.getJValue(attrName).asJObject.getNNumber(Btk_Autonum_Pkg.AttrMetaKeyId)
      case _ =>
    }
    for (id <- ids){
      val rop = load(id)
      attrName match {
        case "sNumber" => idvAutoNum = rop.get(_.sNumberidVer_dz)
        case _ =>
      }
      if (idvAutoNum.isNull){
        if (autoNumBtkId.contains(attrName))
          idvAutoNum = autoNumBtkId(attrName)
        else {
          idvAutoNum = ASQL"""SELECT max(t.id) as id from btk_autonum t where t.sClassName = 'Demo_Lesson9DocForReportDet' and t.idautonumattr = ${idvAutonumAttr};"""
             .as(SqlParser.long("id").?.single).map(a => a.nl).getOrElse(None.nl)
          autoNumBtkId.put(attrName,idvAutoNum)
        }
        rop :> { r =>
          attrName match {
            case "sNumber" => r.sNumberidVer_dz = idvAutoNum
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
      case "sNumber" =>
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
      case "sNumber" =>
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
        case "sNumber" =>
          val svMask = sMask.evl(if (autoNumGetAttrMeta(attrName).contains("mask")) autoNumGetAttrMeta(attrName)("mask") else None.ns)
          r.sNumber =
            if (counter.isNull) {
              counter.ns
            } else     
            if (svMask.isNotNullOrEmpty) {
              evaluateJexl(counter, svMask.get, attrName, rop)
            } else {
              counter.toString.ns
            }
        
            r.sNumber_dz = counter.ns
                       
                     
          session.registerAutoCalcAttrManager.postRequest(this, rop.idJ)
      }
    }
  }
  override def autoNumRefreshAttrValue(objId: java.lang.Long, attrName: String): Unit = {
    attrName match {
      case "sNumber" =>
        val rop = load(objId)
        if (!(rop.get(_.sNumberBMs_dz) === 1.nn) && rop.get(_.sNumber_dz).isNotNullOrEmpty) {
          autoNumCalcAndUpdateAttr(rop, attrName, rop.get(_.sNumber_dz).nn, "")
        }
                   
    }
  }
  protected def afterInsertAutoNum(rop: ApiRop, ropParent: AnyRop): Unit = {
  
    autoNumLazyInitMeta()
    val api = this
    val idv = rop.idJ
             
    //атрибуты без разреза
    for ((attrName, attrDimMap) <- autoNumAttrMap) {
      if (attrDimMap.isEmpty) {
        beforeAutoNumChange(rop, attrName)
      }
    }
  
    for (attrName <- List("idDoc")) {
      if (autoNumDimMap.contains(attrName)) {
        for (autoNumAttr <- autoNumDimMap(attrName)) {
          session.registerAutonumManager.postRequest(api, idv, autoNumAttr, autoNumAttrMap(autoNumAttr), true)
        }
      }
    }
             
  
  }
  
  protected def autoNumBeforeSetter(rop: ApiRop, changedAttr: String): Unit = {
    autoNumLazyInitMeta()
    if (autoNumDimMap.contains(changedAttr)) {
      for (autoNumAttr <- autoNumDimMap(changedAttr)) {
        val canChange =
          autoNumAttr match {
            case "sNumber" => (rop.get(_.sNumberBMs_dz).nvl(0.nn) === 0.nn).isTrue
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
    if (idParent.isNull) throw AppException("Не передан идентификатор предка.")
    val parentApi = Btk_ClassApi().getSApiByIdClass(Btk_ClassApi().findByMnemoCode(parentEntityName))
    val parentRop = parentApi.lazyLoad(idParent)
    val ropTo = if (idTo.isNull) this.insertByParent(parentRop) else this.load(idTo)
    val ropFrom = this.load(idFrom)
    val rvFrom = ropFrom.copyAro()
    ropTo :/ { r => 
      dpi.setsBook(r,rvFrom.sBook)
      dpi.setnQty(r,rvFrom.nQty)
      dpi.setnPrice(r,rvFrom.nPrice)
      dpi.setnSum(r,rvFrom.nSum)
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
  
  trait Demo_Lesson9DocForReportDetDpiSetter {
  
  
  def delete(rop: ApiRop): Unit = {

    Btk_DpiInjectionPkg().beforeDelete(rop)

    if (rop.get(_.sNumberBMs_dz).nvl(0.nn) === 0.nn)
      beforeAutoNumChange(rop, "sNumber")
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
                 
      afterInsertAutoNum(rop, ropParent)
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
    def setsNumber(rop: ApiRop, value: NString): Unit = {
      val oldValue = rop.get(_.sNumber)
      beforeSetter(rop, "sNumber")
      Btk_DpiInjectionPkg().beforeSetter(rop, value, oldValue, "setsNumber")
      rop :> { r =>
        r.sNumber = value
        if (r.sNumberBMs_dz === 1.nn){
          if (value.isNotNullOrEmpty)
            removeAutoNumChange(rop, "sNumber")
          else {
            r.sNumberBMs_dz = 0.nn
            r.sNumber_dz = None.ns
          }
          beforeAutoNumChange(rop, "sNumber")
        }
      }
      Btk_DpiInjectionPkg().afterSetter(rop, value, oldValue, "setsNumber")
      afterSetter(rop, "sNumber")
    }
    def setsBook(rop: ApiRop, value: NString): Unit = {
      val oldValue = rop.get(_.sBook)
      beforeSetter(rop, "sBook")
      Btk_DpiInjectionPkg().beforeSetter(rop, value, oldValue, "setsBook")
      rop :> (r => r.sBook = value)
      Btk_DpiInjectionPkg().afterSetter(rop, value, oldValue, "setsBook")
      afterSetter(rop, "sBook")
    }
    def setnQty(rop: ApiRop, value: NNumber): Unit = {
      val oldValue = rop.get(_.nQty)
      beforeSetter(rop, "nQty")
      Btk_DpiInjectionPkg().beforeSetter(rop, value, oldValue, "setnQty")
      rop :> (r => r.nQty = value)
      Btk_DpiInjectionPkg().afterSetter(rop, value, oldValue, "setnQty")
      afterSetter(rop, "nQty")
    }
    def setnPrice(rop: ApiRop, value: NNumber): Unit = {
      val oldValue = rop.get(_.nPrice)
      beforeSetter(rop, "nPrice")
      Btk_DpiInjectionPkg().beforeSetter(rop, value, oldValue, "setnPrice")
      rop :> (r => r.nPrice = value)
      Btk_DpiInjectionPkg().afterSetter(rop, value, oldValue, "setnPrice")
      afterSetter(rop, "nPrice")
    }
    def setnSum(rop: ApiRop, value: NNumber): Unit = {
      val oldValue = rop.get(_.nSum)
      beforeSetter(rop, "nSum")
      Btk_DpiInjectionPkg().beforeSetter(rop, value, oldValue, "setnSum")
      rop :> (r => r.nSum = value)
      Btk_DpiInjectionPkg().afterSetter(rop, value, oldValue, "setnSum")
      afterSetter(rop, "nSum")
    }
    def setsNumber_dz(rop: ApiRop, value: NString): Unit = {
      val oldValue = rop.get(_.sNumber_dz)
      beforeSetter(rop, "sNumber_dz")
      Btk_DpiInjectionPkg().beforeSetter(rop, value, oldValue, "setsNumber_dz")
      rop :> (r => r.sNumber_dz = value)
      Btk_DpiInjectionPkg().afterSetter(rop, value, oldValue, "setsNumber_dz")
      afterSetter(rop, "sNumber_dz")
    }
    def setsNumberBMs_dz(rop: ApiRop, value: NNumber): Unit = {
      val oldValue = rop.get(_.sNumberBMs_dz)
      beforeSetter(rop, "sNumberBMs_dz")
      Btk_DpiInjectionPkg().beforeSetter(rop, value, oldValue, "setsNumberBMs_dz")
      rop :> (r => r.sNumberBMs_dz = value)
      Btk_DpiInjectionPkg().afterSetter(rop, value, oldValue, "setsNumberBMs_dz")
      afterSetter(rop, "sNumberBMs_dz")
    }
    def setsNumberidVer_dz(rop: ApiRop, value: NLong): Unit = {
      val oldValue = rop.get(_.sNumberidVer_dz)
      beforeSetter(rop, "sNumberidVer_dz")
      Btk_DpiInjectionPkg().beforeSetter(rop, value, oldValue, "setsNumberidVer_dz")
      rop :> (r => r.sNumberidVer_dz = value)
      Btk_DpiInjectionPkg().afterSetter(rop, value, oldValue, "setsNumberidVer_dz")
      afterSetter(rop, "sNumberidVer_dz")
    }
  }
  
  object Demo_Lesson9DocForReportDetDpiSetter extends Demo_Lesson9DocForReportDetDpiSetter
  
  def dpi: Demo_Lesson9DocForReportDetDpiSetter = Demo_Lesson9DocForReportDetDpiSetter
  
  def setidClass(rop: ApiRop, value: NLong): Unit = dpi.setidClass(rop, value)
  def setgid(rop: ApiRop, value: NGid): Unit = dpi.setgid(rop, value)
  def setidDoc(rop: ApiRop, value: NLong): Unit = dpi.setidDoc(rop, value)
  def setsNumber(rop: ApiRop, value: NString): Unit = dpi.setsNumber(rop, value)
  def setsBook(rop: ApiRop, value: NString): Unit = dpi.setsBook(rop, value)
  def setnQty(rop: ApiRop, value: NNumber): Unit = dpi.setnQty(rop, value)
  def setnPrice(rop: ApiRop, value: NNumber): Unit = dpi.setnPrice(rop, value)
  def setnSum(rop: ApiRop, value: NNumber): Unit = dpi.setnSum(rop, value)
  def setsNumber_dz(rop: ApiRop, value: NString): Unit = dpi.setsNumber_dz(rop, value)
  def setsNumberBMs_dz(rop: ApiRop, value: NNumber): Unit = dpi.setsNumberBMs_dz(rop, value)
  def setsNumberidVer_dz(rop: ApiRop, value: NLong): Unit = dpi.setsNumberidVer_dz(rop, value)
  
  protected def beforeSetter(rop: ApiRop, attrName: String): Unit = {
    autoNumBeforeSetter(rop, attrName)
  }
  protected def afterSetter(rop: ApiRop, attrName: String): Unit = {
    autoNumAfterSetter(rop, attrName)
    session.registerAutoCalcAttrManager.postRequest(this, rop.idJ)
  }
}

trait Demo_Lesson9DocForReportDetDro extends SEntityAro[java.lang.Long]{
  def id: NLong = NLong(key.asInstanceOf[java.lang.Long])
  def id_=(value: NLong): Unit = key = value.get
  def idClass: NLong = NLong(get("idClass"))
  def idClass_=(value: NLong):Unit = set("idClass",value.get)
  def gid: NGid = NGid(get("gid"))
  def gid_=(value: NGid): Unit = set("gid",value.get)
  def idDoc: NLong = NLong(get("idDoc"))
  def idDoc_=(value: NLong):Unit = set("idDoc",value.get)
  def sNumber: NString = NString(get("sNumber"))
  def sNumber_=(value: NString):Unit = set("sNumber",value.get)
  def sBook: NString = NString(get("sBook"))
  def sBook_=(value: NString):Unit = set("sBook",value.get)
  def nQty: NNumber = NNumber(get("nQty"))
  def nQty_=(value: NNumber):Unit = set("nQty",value.get)
  def nPrice: NNumber = NNumber(get("nPrice"))
  def nPrice_=(value: NNumber):Unit = set("nPrice",value.get)
  def nSum: NNumber = NNumber(get("nSum"))
  def nSum_=(value: NNumber):Unit = set("nSum",value.get)
  def sNumber_dz: NString = NString(get("sNumber_dz"))
  def sNumber_dz_=(value: NString):Unit = set("sNumber_dz",value.get)
  def sNumberBMs_dz: NNumber = NNumber(get("sNumberBMs_dz"))
  def sNumberBMs_dz_=(value: NNumber):Unit = set("sNumberBMs_dz",value.get)
  def sNumberidVer_dz: NLong = NLong(get("sNumberidVer_dz"))
  def sNumberidVer_dz_=(value: NLong):Unit = set("sNumberidVer_dz",value.get)
}

trait Demo_Lesson9DocForReportDetDta[ARO <: Aro[java.lang.Long], API <: Api[java.lang.Long, ARO], ATA <: BaseAtaImpl[java.lang.Long, ARO, API]] extends BaseAta[java.lang.Long, ARO, API, ATA]{
  val id = longColumn("id")
  val idClass = longColumn("idClass")
  val gid = gidColumn("gid")
  val idDoc = longColumn("idDoc")
  val sNumber = stringColumn("sNumber")
  val sBook = stringColumn("sBook")
  val nQty = numberColumn("nQty")
  val nPrice = numberColumn("nPrice")
  val nSum = numberColumn("nSum")
  val sNumber_dz = stringColumn("sNumber_dz")
  val sNumberBMs_dz = numberColumn("sNumberBMs_dz")
  val sNumberidVer_dz = longColumn("sNumberidVer_dz")
}
