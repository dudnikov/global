package ru.bitec.app.demo.lesson4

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


trait Demo_Lesson4ANDimDvi extends ReferenceAvi with Btk_ObjectAttrLib {
  
  override def thisApi()(implicit session: Session): Demo_Lesson4ANDimApi = Demo_Lesson4ANDimApi()(session)
  
  trait Default extends super.Default {
  
    override def thisRop() = thisApi().load(getSelfVar("id").asJLong)
    
    override protected def selectStatement: String = {
      s"""SELECT
    t.id  
    ,t.idClass  
    ,t.gid  
    ,t.sCode  
    ,t.sCaption  
    ,t.sDescription  
    ,t.dDate  
    ,t.bNotActive  
    ,t.dExpiryDate  
    ,t.sCode_dz  
    ,t.sCodeBMs_dz  
    ,t.sCodeidVer_dz  
    FROM Demo_Lesson4ANDim t
    """
    }
    
        @Oper
        override protected def onRefresh: Recs = {
          prepareSelectStatement("&DefFltReferenceMacro")
        }
    
    override protected def onRefreshItem: Recs = {
      Demo_Lesson4ANDimApi().load(getVar(getPKFieldName).asNLong)
    }
           
    override protected def onRefreshExt: String = {
      s"""with t as ( select 
       :id as id
    )
    SELECT
       t.id
    FROM t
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
    def setsCode(event: SetterEvent):Unit = {
      val bvIsManualSet = thisRop().get(_.sCodeBMs_dz).nvl(0.nn)
      val bvValueIsNull = event.attr.asString.isNullOrEmpty.isTrue
      val manualSetMap = autoNumManualSetHandler(bvValueIsNull, bvIsManualSet)
      if (manualSetMap("setManualBefore"))
        thisApi().setsCodeBMs_dz(thisRop(),1.nn)
      if (manualSetMap("setValue"))
        thisApi().setsCode(thisRop(), event.attr.asString)
      else
        selection.clientSetSelfVar(A.sCode, thisRop().get(_.sCode).get)
      if (manualSetMap("setManualAfter"))
        thisApi().setsCodeBMs_dz(thisRop(),1.nn)
    }
                  
    @Setter
    def setsCaption(event: SetterEvent):Unit = {
      processBasicEvent(event, {
        thisApi().setsCaption(thisRop(), event.attr.asString)
      })
    }
                  
    @Setter
    def setsDescription(event: SetterEvent):Unit = {
      processBasicEvent(event, {
        thisApi().setsDescription(thisRop(), event.attr.asString)
      })
    }
                  
    @Setter
    def setdDate(event: SetterEvent):Unit = {
      processBasicEvent(event, {
        thisApi().setdDate(thisRop(), event.attr.asJDate)
      })
    }
                  
    @Setter
    def setbNotActive(event: SetterEvent):Unit = {
      processBasicEvent(event, {
        thisApi().setbNotActive(thisRop(), event.attr.asJBigDecimal)
      })
    }
                  
    @Setter
    def setdExpiryDate(event: SetterEvent):Unit = {
      processBasicEvent(event, {
        thisApi().setdExpiryDate(thisRop(), event.attr.asJDate)
      })
    }
                  
    @Setter
    def setsCode_dz(event: SetterEvent):Unit = {
      processBasicEvent(event, {
        thisApi().setsCode_dz(thisRop(), event.attr.asString)
      })
    }
                  
    @Setter
    def setsCodeBMs_dz(event: SetterEvent):Unit = {
      processBasicEvent(event, {
        thisApi().setsCodeBMs_dz(thisRop(), event.attr.asJBigDecimal)
      })
    }
                  
    @Setter
    def setsCodeidVer_dz(event: SetterEvent):Unit = {
      processBasicEvent(event, {
        thisApi().setsCodeidVer_dz(thisRop(), event.attr.asJLong)
      })
    }
                  
    object A extends super.A {
      def id: Attr = attrs("id")
      def idClass: Attr = attrs("idClass")
      def gid: Attr = attrs("gid")
      def sCode: Attr = attrs("sCode")
      def sCaption: Attr = attrs("sCaption")
      def sDescription: Attr = attrs("sDescription")
      def dDate: Attr = attrs("dDate")
      def bNotActive: Attr = attrs("bNotActive")
      def dExpiryDate: Attr = attrs("dExpiryDate")
      def sCode_dz: Attr = attrs("sCode_dz")
      def sCodeBMs_dz: Attr = attrs("sCodeBMs_dz")
      def sCodeidVer_dz: Attr = attrs("sCodeidVer_dz")
    }
    
  }
  
  trait List extends Default with super.List {
    @Oper(active = true)
    override def copyObject(): Unit = { super.copyObject() }
            
  }
  
  trait Card extends Default with super.Card {
    
    override protected def onRefresh: Recs = {
      Demo_Lesson4ANDimApi().refresh(getVar(CardRep.IdItemSharp).asNLong)
    }
           
    @Oper(active = true)
    override def copyObjectCard(): Unit = {
      val vFrom = getVar(CardRep.IdItemSharp).asNLong
      opers().exec("onInsertItem")
      thisApi().copyObject(vFrom, thisRop().get(_.id), None.nl)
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
      from Demo_Lesson4ANDim t
      where coalesce(t.bNotActive, 0) = 0
     order by upper(t.sHeadLine_dz)
     """
    }
            
  }
  
  trait Card_ObjectAttr extends Default with super.Card_ObjectAttr {
    
    override def thisRop(): SRop[JLong, Demo_Lesson4ANDimAro] = {
      thisApi().load(getCurId)
    }
           
    override protected def onRefresh: Recs = {
      val res = Recs(thisApi().get(getCurId).toSeq)
      val dynMetaBuilder = getObjAttrDynMetaBuilder
      onRefreshExtendMeta(dynMetaBuilder)
      val headlineTypeMap = getObjectAttrSetting.map(kv => kv._1 -> kv._2.idHeadlineType)
      res.extend(dynMetaBuilder.build()).foreach((rop, builder) => {
        val dynamicInfo = getDynamicObjAttr(rop, builder)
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
  <attr name="sCode" caption="Код" isVisible="true"/>
  <attr name="sCaption" caption="Наименование" isVisible="true"/>
  <attr name="sDescription" caption="Описание" isVisible="true"/>
  <attr name="dDate" caption="Дата" isVisible="true"/>
  <attr name="bNotActive" caption="Не используется" isVisible="true"/>
  <attr name="dExpiryDate" caption="Дата окончания использования" isVisible="true"/>
  <attr name="sCode_dz" caption="" isVisible="false"/>
  <attr name="sCodeBMs_dz" caption="" isVisible="false"/>
  <attr name="sCodeidVer_dz" caption="" isVisible="false"/>
</attributes>*/
