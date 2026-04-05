package ru.bitec.app.demo.lesson5

import ru.bitec.app.btk.gl._
import ru.bitec.app.gtk.gl.selection.SetterEvent
import ru.bitec.app.gtk.gl.selection.Attr
import ru.bitec.app.gtk.gl.avi.{Oper, Setter}
import ru.bitec.app.gtk.eclipse.navigation.Rop
import ru.bitec.app.gtk.eclipse.rdb.DEntityAro
import ru.bitec.app.gtk.lang._
import ru.bitec.app.gtk.gl.{CardRep, Recs}
import ru.bitec.app.gtk.gl.fieldtype.FieldType
import ru.bitec.app.gtk.eclipse.Session
import ru.bitec.app.gtk.meta.entity.pojo.OpenCardTypes
import ru.bitec.app.gtk.gl.selection.editingtype.EditingType
import ru.bitec.app.gtk.gl.msgdlg.MsgDlg
import ru.bitec.app.gtk.gl.msgdlgbutton.MsgDlgButton
import ru.bitec.app.btk.Btk_ObjectAttrLib
import ru.bitec.app.gtk.eclipse.navigation.SRop
import ru.bitec.app.btk.Btk_AttributeApi
import ru.bitec.app.btk.Btk_ObjectPkg
import ru.bitec.app.btk.objectType.Btk_ObjectTypeLib
import ru.bitec.app.btk.Btk_CommonOperLib
import ru.bitec.app.bs.Bs_PersonAvi
import ru.bitec.app.btk.Btk_ClassStateAvi
import ru.bitec.app.btk.Btk_ObjectTypeAvi
import ru.bitec.app.btk.Btk_ObjectTypeApi
import ru.bitec.app.bs.Bs_PersonApi
import ru.bitec.app.btk.Btk_ClassStateApi


trait Demo_Lesson5DocDvi extends DocumentAvi with Btk_ObjectAttrLib {
  
  override def thisApi()(implicit session: Session): Demo_Lesson5DocApi = Demo_Lesson5DocApi()(session)
  
  trait Default extends super.Default {
  
    override def thisRop() = thisApi().load(getSelfVar("id").asJLong)
    
    override protected def selectStatement: String = {
      s"""SELECT
    t.id  
    ,t.idClass  
    ,t.gid  
    ,t.sNumDoc  
    ,t.dDoc  
    ,t.idPerson  
    ,t1.sHeadLine_dz as idPersonHL  
    ,t.nMass  
    ,t.bTrans  
    ,t.idObjectType  
    ,t2.sHeadLine_dz as idObjectTypeHL  
    ,t.idState  
    ,t3.sHeadLine_dz as idStateHL  
    ,t.idStateMC  
    ,t.gidSrc  
    ,t.sNumDoc_dz  
    ,t.sNumDocBMs_dz  
    ,t.sNumDocidVer_dz  
    FROM Demo_Lesson5Doc t
      LEFT JOIN  Bs_Person t1 on t.idPerson = t1.id
      LEFT JOIN  Btk_ObjectType t2 on t.idObjectType = t2.id
      LEFT JOIN  Btk_ClassState t3 on t.idState = t3.id
    """
    }
    
    override protected def onRefreshItem: Recs = {
      Demo_Lesson5DocApi().load(getVar(getPKFieldName).asNLong)
    }
           
    override protected def onRefreshExt: String = {
      s"""with t as ( select 
       :id as id
      ,:idPerson as idPerson
      ,:idObjectType as idObjectType
      ,:idState as idState
    )
    SELECT
       t.id
      ,t1.sHeadLine_dz as idPersonHL
      ,t2.sHeadLine_dz as idObjectTypeHL
      ,t3.sHeadLine_dz as idStateHL
    FROM t
      LEFT JOIN  Bs_Person t1 on t.idPerson = t1.id
      LEFT JOIN  Btk_ObjectType t2 on t.idObjectType = t2.id
      LEFT JOIN  Btk_ClassState t3 on t.idState = t3.id
    """
    }
    
    override protected def afterEdit(): Unit = {
      thisApi().afterEdit(thisRop())
      super.afterEdit()
    }
             
    @Oper(active = true)
    override def showTab(): Unit = { super.showTab() }
            

    //по флагам ручной установки значений автонумерации определяет, какой диалог показывать
    def autoNumManualSetHandler(bpAttrIsNull: Boolean, bpIsManSet: NNumber): Map[String, Boolean] = {
      var bvSet = true
      var bvSetManualAfter = false
      var bvSetManualBefore = false
      if (bpIsManSet === 0.nn){
        val dlgRes = dialogs.showMsgDialog(MsgDlg.confirmation,"Значение присваивается автоматически в момент сохранения, ввод данных отключит автонумерацию. Продолжить?",List(MsgDlgButton.yes,MsgDlgButton.no))
        if (dlgRes eq MsgDlgButton.yes) bvSetManualBefore = true
        else bvSet = false
      }
      if (bpAttrIsNull && bpIsManSet === 1.nn){
        val dlgRes = dialogs.showMsgDialog(MsgDlg.confirmation,"Включить автонумерацию?",List(MsgDlgButton.yes,MsgDlgButton.no))
        if (dlgRes eq MsgDlgButton.no)
          bvSetManualAfter = true
      }
      Map("setValue" -> bvSet, "setManualBefore" -> bvSetManualBefore, "setManualAfter" -> bvSetManualAfter)
    }
             @Oper
    override def copyObject(): Unit = {
      if (!selection.isEditable) {
        Btk_CommonOperLib().cardEdit(
          thisRop().gid,
          defRep = baseAvi.defCard,
          cardType = getOpenCardType,
          params = Map(CardRep.IdItemSharp -> getVar(A.id).get, CardRep.EditingType -> EditingType.copy )
        )
      } else {
        val vFrom = getVar(getPKFieldName).asNLong
        selection.insert()
        thisApi().copyObject(vFrom, thisRop().get(_.id), None.nl)
        selection.refreshItem()
      }
    }
    
            
    @Setter
    def setidClass(event: SetterEvent):Unit = {
      processBasicEvent(event, {
        thisApi().setidClass(thisRop(), event.attr.asJLong)
      })
    }
                  
    @Setter
    def setgid(event: SetterEvent):Unit = {
      processBasicEvent(event, {
        thisApi().setgid(thisRop(), event.attr.asNGid)
      })
    }
                  
    @Setter
    def setsNumDoc(event: SetterEvent):Unit = {
      val bvIsManualSet = thisRop().get(_.sNumDocBMs_dz).nvl(0.nn)
      val bvValueIsNull = event.attr.asString.isNullOrEmpty.isTrue
      val manualSetMap = autoNumManualSetHandler(bvValueIsNull, bvIsManualSet)
      if (manualSetMap("setManualBefore"))
        thisApi().setsNumDocBMs_dz(thisRop(),1.nn)
      if (manualSetMap("setValue"))
        thisApi().setsNumDoc(thisRop(), event.attr.asString)
      else
        selection.clientSetSelfVar(A.sNumDoc, thisRop().get(_.sNumDoc).get)
      if (manualSetMap("setManualAfter"))
        thisApi().setsNumDocBMs_dz(thisRop(),1.nn)
    }
                  
    @Setter
    def setdDoc(event: SetterEvent):Unit = {
      processBasicEvent(event, {
        thisApi().setdDoc(thisRop(), event.attr.asJDate)
      })
    }
                  
    @Setter
    def setidPerson(event: SetterEvent):Unit = {
      thisApi().setidPerson(thisRop(), event.attr.asJLong)
    }
                  
    @Setter(refreshAfter = true)
    def setidPersonHL(event: SetterEvent): Unit = {
      Bs_PersonAvi.processIdHLEvent(
        event,
        {A.idPerson.asNLong},
        {id =>thisApi().setidPerson(editRef(), id)}
      )
    }
                 
    @Setter
    def setnMass(event: SetterEvent):Unit = {
      processBasicEvent(event, {
        thisApi().setnMass(thisRop(), event.attr.asJBigDecimal)
      })
    }
                  
    @Setter
    def setbTrans(event: SetterEvent):Unit = {
      processBasicEvent(event, {
        thisApi().setbTrans(thisRop(), event.attr.asJBigDecimal)
      })
    }
                  
    @Setter
    def setidObjectType(event: SetterEvent):Unit = {
      thisApi().setidObjectType(thisRop(), event.attr.asJLong)
    }
                  
    @Setter(refreshAfter = true)
    def setidObjectTypeHL(event: SetterEvent): Unit = {
      Btk_ObjectTypeAvi.processIdHLEvent(
        event,
        {A.idObjectType.asNLong},
        {id =>thisApi().setidObjectType(editRef(), id)}
      )
    }
                 
    @Setter
    def setidState(event: SetterEvent):Unit = {
      thisApi().setidState(thisRop(), event.attr.asJLong)
    }
                  
    @Setter(refreshAfter = true)
    def setidStateHL(event: SetterEvent): Unit = {
      Btk_ClassStateAvi.processIdHLEvent(
        event,
        {A.idState.asNLong},
        {id =>thisApi().setidState(editRef(), id)}
      )
    }
                 
    @Setter
    def setidStateMC(event: SetterEvent):Unit = {
      processBasicEvent(event, {
        thisApi().setidStateMC(thisRop(), event.attr.asJBigDecimal)
      })
    }
                  
    @Setter
    def setgidSrc(event: SetterEvent):Unit = {
      thisApi().setgidSrc(thisRop(), event.attr.asNGid)
    }
                  
    @Setter
    def setsNumDoc_dz(event: SetterEvent):Unit = {
      processBasicEvent(event, {
        thisApi().setsNumDoc_dz(thisRop(), event.attr.asString)
      })
    }
                  
    @Setter
    def setsNumDocBMs_dz(event: SetterEvent):Unit = {
      processBasicEvent(event, {
        thisApi().setsNumDocBMs_dz(thisRop(), event.attr.asJBigDecimal)
      })
    }
                  
    @Setter
    def setsNumDocidVer_dz(event: SetterEvent):Unit = {
      processBasicEvent(event, {
        thisApi().setsNumDocidVer_dz(thisRop(), event.attr.asJLong)
      })
    }
                  
    object A extends super.A {
      def id: Attr = attrs("id")
      def idClass: Attr = attrs("idClass")
      def gid: Attr = attrs("gid")
      def sNumDoc: Attr = attrs("sNumDoc")
      def dDoc: Attr = attrs("dDoc")
      def idPerson: Attr = attrs("idPerson")
      def nMass: Attr = attrs("nMass")
      def bTrans: Attr = attrs("bTrans")
      def idObjectType: Attr = attrs("idObjectType")
      def idState: Attr = attrs("idState")
      def idStateMC: Attr = attrs("idStateMC")
      def gidSrc: Attr = attrs("gidSrc")
      def sNumDoc_dz: Attr = attrs("sNumDoc_dz")
      def sNumDocBMs_dz: Attr = attrs("sNumDocBMs_dz")
      def sNumDocidVer_dz: Attr = attrs("sNumDocidVer_dz")
    }
    
  }
  
  trait List extends Default with super.List {
    @Oper(active = true)
    override def copyObject(): Unit = { super.copyObject() }
            
  }
  
  trait Card extends Default with super.Card {
    
    override protected def onRefresh: Recs = {
      Demo_Lesson5DocApi().refresh(getVar(CardRep.IdItemSharp).asNLong)
    }
           
    @Oper(active = true)
    override def copyObjectCard(): Unit = {
      val vFrom = getVar(CardRep.IdItemSharp).asNLong
      opers().exec("onInsertItem")
      thisApi().copyObject(vFrom, thisRop().get(_.id), None.nl)
      selection.refreshItem()
    }
    
    override protected def afterOpen(): Unit = {
      super.afterOpen()
    
      val idObjectType = getSelfVar("idObjectType").asNLong
    
      if (idObjectType.isNotNull) {
        Btk_ObjectTypeLib().highlightMandatoryAttrs(idObjectType)
      }
    }
             
  }
  
  trait Lookup extends Default with super.Lookup {
    
    import ru.bitec.app.gtk.gl.{FlushBefore, FlushBeforeMode}
    
    @FlushBefore(mode = FlushBeforeMode.Disabled)
    override protected def onRefresh: Recs = {
      s"""SELECT
        t.id
        ,t.sHeadLine_dz as sHeadLine
        ,t.sMnemoCode_dz as sMnemoCode
        ,coalesce(t.sMnemoCode_dz, '') || ' ' || coalesce(t.sHeadLine_dz, '') as sMnemoCodeHeadLine
      from Demo_Lesson5Doc t
     order by upper(t.sHeadLine_dz)
     """
    }
            
  }
  
  trait Card_ObjectAttr extends Default with super.Card_ObjectAttr {
    
    override def thisRop(): SRop[JLong, Demo_Lesson5DocAro] = {
      thisApi().load(getCurId)
    }
           
    override protected def onRefresh: Recs = {
      val res = Recs(thisApi().get(getCurId).toSeq)
      val dynMetaBuilder = getObjAttrDynMetaBuilder
      dynMetaBuilder.add("idPersonHL", classOf[String], """Физ. лицо""")
      dynMetaBuilder.add("idObjectTypeHL", classOf[String], """Тип""")
      dynMetaBuilder.add("idStateHL", classOf[String], """Состояние""")
      dynMetaBuilder.add("gidSrcHL", classOf[String], """Источник""")
      onRefreshExtendMeta(dynMetaBuilder)
      val headlineTypeMap = getObjectAttrSetting.map(kv => kv._1 -> kv._2.idHeadlineType)
      res.extend(dynMetaBuilder.build()).foreach((rop, builder) => {
        val dynamicInfo = getDynamicObjAttr(rop, builder)
        dynamicInfo.set("idPersonHL", getRefHeadline(Bs_PersonApi(), rop.get(_.idPerson), headlineTypeMap.getOrElse("idPerson", None.nl)).get)
        dynamicInfo.set("idObjectTypeHL", getRefHeadline(Btk_ObjectTypeApi(), rop.get(_.idObjectType), headlineTypeMap.getOrElse("idObjectType", None.nl)).get)
        dynamicInfo.set("idStateHL", getRefHeadline(Btk_ClassStateApi(), rop.get(_.idState), headlineTypeMap.getOrElse("idState", None.nl)).get)
        dynamicInfo.set("gidSrcHL", getRefHeadlineByGid(rop.get(_.gidSrc), headlineTypeMap.getOrElse("gidSrc", None.nl)).get)
        onRefreshExtendValues(dynamicInfo)
        (rop, dynamicInfo.build)
      })
    }
    override def onRefreshExt: String = ""
  }
}



/*<attributes>
  <attr name="id" caption="Идентификатор" isVisible="false"/>
  <attr name="idClass" caption="idClass" isVisible="false"/>
  <attr name="gid" caption="" isVisible="false"/>
  <attr name="sNumDoc" caption="№" isVisible="true"/>
  <attr name="dDoc" caption="Дата" isVisible="true"/>
  <attr name="idPerson" caption="Физ. лицо" isVisible="true"/>
  <attr name="nMass" caption="Общая масса" isVisible="true"/>
  <attr name="bTrans" caption="Проведен" isVisible="false"/>
  <attr name="idObjectType" caption="Тип" isVisible="true"/>
  <attr name="idState" caption="Состояние" isVisible="true"/>
  <attr name="idStateMC" caption="Номер состояния" isVisible="false"/>
  <attr name="gidSrc" caption="Источник" isVisible="true"/>
  <attr name="sNumDoc_dz" caption="" isVisible="false"/>
  <attr name="sNumDocBMs_dz" caption="" isVisible="false"/>
  <attr name="sNumDocidVer_dz" caption="" isVisible="false"/>
</attributes>*/
