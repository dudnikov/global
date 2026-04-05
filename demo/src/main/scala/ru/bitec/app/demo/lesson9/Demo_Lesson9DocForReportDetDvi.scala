package ru.bitec.app.demo.lesson9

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
import ru.bitec.app.btk.Btk_CommonOperLib


trait Demo_Lesson9DocForReportDetDvi extends CollectionAvi with Btk_ObjectAttrLib {
  
  override def thisApi()(implicit session: Session): Demo_Lesson9DocForReportDetApi = Demo_Lesson9DocForReportDetApi()(session)
  
  trait Default extends super.Default {
  
    override def thisRop() = thisApi().load(getSelfVar("id").asJLong)
    
    override protected def selectStatement: String = {
      s"""SELECT
    t.id  
    ,t.idClass  
    ,t.gid  
    ,t.idDoc  
    ,t1.sHeadLine_dz as idDocHL  
    ,t.sNumber  
    ,t.sBook  
    ,t.nQty  
    ,t.nPrice  
    ,t.nSum  
    ,t.sNumber_dz  
    ,t.sNumberBMs_dz  
    ,t.sNumberidVer_dz  
    FROM Demo_Lesson9DocForReportDet t
      LEFT JOIN  Demo_Lesson9DocForReport t1 on t.idDoc = t1.id
    """
    }
    
    override protected def onRefreshItem: Recs = {
      Demo_Lesson9DocForReportDetApi().load(getVar(getPKFieldName).asNLong)
    }
           
    override protected def onRefreshExt: String = {
      s"""with t as ( select 
       :id as id
      ,:idDoc as idDoc
    )
    SELECT
       t.id
      ,t1.sHeadLine_dz as idDocHL
    FROM t
      LEFT JOIN  Demo_Lesson9DocForReport t1 on t.idDoc = t1.id
    """
    }
    
    override protected def afterEdit(): Unit = {
      thisApi().afterEdit(thisRop())
      super.afterEdit()
    }
             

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
          params = Map(CardRep.IdItemSharp -> getVar(A.id).get, CardRep.EditingType -> EditingType.copy , "idBOParent#" -> getVar("idDoc").asNLong)
        )
      } else {
        val vFrom = getVar(getPKFieldName).asNLong
        selection.insert()
        thisApi().copyObject(vFrom, thisRop().get(_.id), getVar("idDoc").asNLong)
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
    def setidDoc(event: SetterEvent):Unit = {
      thisApi().setidDoc(thisRop(), event.attr.asJLong)
    }
                  
    @Setter(refreshAfter = true)
    def setidDocHL(event: SetterEvent): Unit = {
      Demo_Lesson9DocForReportAvi.processIdHLEvent(
        event,
        {A.idDoc.asNLong},
        {id =>thisApi().setidDoc(editRef(), id)}
      )
    }
                 
    @Setter
    def setsNumber(event: SetterEvent):Unit = {
      val bvIsManualSet = thisRop().get(_.sNumberBMs_dz).nvl(0.nn)
      val bvValueIsNull = event.attr.asString.isNullOrEmpty.isTrue
      val manualSetMap = autoNumManualSetHandler(bvValueIsNull, bvIsManualSet)
      if (manualSetMap("setManualBefore"))
        thisApi().setsNumberBMs_dz(thisRop(),1.nn)
      if (manualSetMap("setValue"))
        thisApi().setsNumber(thisRop(), event.attr.asString)
      else
        selection.clientSetSelfVar(A.sNumber, thisRop().get(_.sNumber).get)
      if (manualSetMap("setManualAfter"))
        thisApi().setsNumberBMs_dz(thisRop(),1.nn)
    }
                  
    @Setter
    def setsBook(event: SetterEvent):Unit = {
      processBasicEvent(event, {
        thisApi().setsBook(thisRop(), event.attr.asString)
      })
    }
                  
    @Setter
    def setnQty(event: SetterEvent):Unit = {
      processBasicEvent(event, {
        thisApi().setnQty(thisRop(), event.attr.asJBigDecimal)
      })
    }
                  
    @Setter
    def setnPrice(event: SetterEvent):Unit = {
      processBasicEvent(event, {
        thisApi().setnPrice(thisRop(), event.attr.asJBigDecimal)
      })
    }
                  
    @Setter
    def setnSum(event: SetterEvent):Unit = {
      processBasicEvent(event, {
        thisApi().setnSum(thisRop(), event.attr.asJBigDecimal)
      })
    }
                  
    @Setter
    def setsNumber_dz(event: SetterEvent):Unit = {
      processBasicEvent(event, {
        thisApi().setsNumber_dz(thisRop(), event.attr.asString)
      })
    }
                  
    @Setter
    def setsNumberBMs_dz(event: SetterEvent):Unit = {
      processBasicEvent(event, {
        thisApi().setsNumberBMs_dz(thisRop(), event.attr.asJBigDecimal)
      })
    }
                  
    @Setter
    def setsNumberidVer_dz(event: SetterEvent):Unit = {
      processBasicEvent(event, {
        thisApi().setsNumberidVer_dz(thisRop(), event.attr.asJLong)
      })
    }
                  
    object A extends super.A {
      def id: Attr = attrs("id")
      def idClass: Attr = attrs("idClass")
      def gid: Attr = attrs("gid")
      def idDoc: Attr = attrs("idDoc")
      def sNumber: Attr = attrs("sNumber")
      def sBook: Attr = attrs("sBook")
      def nQty: Attr = attrs("nQty")
      def nPrice: Attr = attrs("nPrice")
      def nSum: Attr = attrs("nSum")
      def sNumber_dz: Attr = attrs("sNumber_dz")
      def sNumberBMs_dz: Attr = attrs("sNumberBMs_dz")
      def sNumberidVer_dz: Attr = attrs("sNumberidVer_dz")
    }
    
  }
  
  trait List extends Default with super.List {
    @Oper(active = true)
    override def copyObject(): Unit = { super.copyObject() }
            
  }
  
  trait Card extends Default with super.Card {
    
    override protected def onRefresh: Recs = {
      Demo_Lesson9DocForReportDetApi().refresh(getVar(CardRep.IdItemSharp).asNLong)
    }
           
    @Oper(active = true)
    override def copyObjectCard(): Unit = {
      val vFrom = getVar(CardRep.IdItemSharp).asNLong
      opers().exec("onInsertItem")
      thisApi().copyObject(vFrom, thisRop().get(_.id), getVar("idBOParent#").asNLong)
      selection.refreshItem()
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
      from Demo_Lesson9DocForReportDet t
     order by upper(t.sHeadLine_dz)
     """
    }
            
  }
  
  trait List_idDoc extends Default with super.List_Master {
    
    override protected def onRefresh: Recs = {
      Demo_Lesson9DocForReportDetApi().refreshByParent(getIdMaster)
    }
    
    override def checkWorkability(): Unit = {
      super.checkWorkability()
      selection.opers().setEnabled("Insert", getIdMaster.isNotNull && selection.canInsert)
    }
  
  }
  
  trait Card_ObjectAttr extends Default with super.Card_ObjectAttr {
    
    override def thisRop(): SRop[JLong, Demo_Lesson9DocForReportDetAro] = {
      thisApi().load(getCurId)
    }
           
    override protected def onRefresh: Recs = {
      val res = Recs(thisApi().get(getCurId).toSeq)
      val dynMetaBuilder = getObjAttrDynMetaBuilder
      dynMetaBuilder.add("idDocHL", classOf[String], """Тестовый документ""")
      onRefreshExtendMeta(dynMetaBuilder)
      val headlineTypeMap = getObjectAttrSetting.map(kv => kv._1 -> kv._2.idHeadlineType)
      res.extend(dynMetaBuilder.build()).foreach((rop, builder) => {
        val dynamicInfo = getDynamicObjAttr(rop, builder)
        dynamicInfo.set("idDocHL", getRefHeadline(Demo_Lesson9DocForReportApi(), rop.get(_.idDoc), headlineTypeMap.getOrElse("idDoc", None.nl)).get)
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
  <attr name="idDoc" caption="Тестовый документ" isVisible="false"/>
  <attr name="sNumber" caption="Порядковый номер" isVisible="true"/>
  <attr name="sBook" caption="Книга" isVisible="true"/>
  <attr name="nQty" caption="Кол-во" isVisible="true"/>
  <attr name="nPrice" caption="Цена" isVisible="true"/>
  <attr name="nSum" caption="Сумма" isVisible="true"/>
  <attr name="sNumber_dz" caption="" isVisible="false"/>
  <attr name="sNumberBMs_dz" caption="" isVisible="false"/>
  <attr name="sNumberidVer_dz" caption="" isVisible="false"/>
</attributes>*/
