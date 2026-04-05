package ru.bitec.app.demo.lesson3.live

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
import ru.bitec.app.btk.Btk_ObjectAttrLib
import ru.bitec.app.gtk.eclipse.navigation.SRop
import ru.bitec.app.btk.Btk_AttributeApi
import ru.bitec.app.btk.Btk_ObjectPkg
import ru.bitec.app.btk.Btk_CommonOperLib


trait Demo_Lesson3Reference_liveDvi extends ReferenceAvi with Btk_ObjectAttrLib {
  
  override def thisApi()(implicit session: Session): Demo_Lesson3Reference_liveApi = Demo_Lesson3Reference_liveApi()(session)
  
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
    ,t.nAttr  
    ,t.bAttr  
    ,t.dAttr  
    ,t.idRefAttr  
    ,t1.sHeadLine_dz as idRefAttrHL  
    ,t1.sMnemoCode_dz as idRefAttrMC  
    ,t.bNotActive  
    ,t.dExpiryDate  
    FROM Demo_Lesson3Reference_live t
      LEFT JOIN  Demo_Lesson3RefClass_live t1 on t.idRefAttr = t1.id
    """
    }
    
        @Oper
        override protected def onRefresh: Recs = {
          prepareSelectStatement("&DefFltReferenceMacro")
        }
    
    override protected def onRefreshItem: Recs = {
      Demo_Lesson3Reference_liveApi().load(getVar(getPKFieldName).asNLong)
    }
           
    override protected def onRefreshExt: String = {
      s"""with t as ( select 
       :id as id
      ,:idRefAttr as idRefAttr
    )
    SELECT
       t.id
      ,t1.sHeadLine_dz as idRefAttrHL
      ,t1.sMnemoCode_dz as idRefAttrMC
    FROM t
      LEFT JOIN  Demo_Lesson3RefClass_live t1 on t.idRefAttr = t1.id
    """
    }
    
    override protected def afterEdit(): Unit = {
      thisApi().afterEdit(thisRop())
      super.afterEdit()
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
      processBasicEvent(event, {
        thisApi().setsCode(thisRop(), event.attr.asString)
      })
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
    def setnAttr(event: SetterEvent):Unit = {
      processBasicEvent(event, {
        thisApi().setnAttr(thisRop(), event.attr.asJBigDecimal)
      })
    }
                  
    @Setter
    def setbAttr(event: SetterEvent):Unit = {
      processBasicEvent(event, {
        thisApi().setbAttr(thisRop(), event.attr.asJBigDecimal)
      })
    }
                  
    @Setter
    def setdAttr(event: SetterEvent):Unit = {
      processBasicEvent(event, {
        thisApi().setdAttr(thisRop(), event.attr.asJDate)
      })
    }
                  
    @Setter
    def setidRefAttr(event: SetterEvent):Unit = {
      thisApi().setidRefAttr(thisRop(), event.attr.asJLong)
    }
                  
    @Setter(refreshAfter = true)
    def setidRefAttrHL(event: SetterEvent): Unit = {
      Demo_Lesson3RefClass_liveAvi.processIdHLEvent(
        event,
        {A.idRefAttr.asNLong},
        {id =>thisApi().setidRefAttr(editRef(), id)}
      )
    }
                 
    @Setter(refreshAfter = true)
    def setidRefAttrMC(event: SetterEvent): Unit = {
      Demo_Lesson3RefClass_liveAvi.processIdMCEvent(
        event,
        {id =>thisApi().setidRefAttr(editRef(), id)}
      )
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
                  
    object A extends super.A {
      def id: Attr = attrs("id")
      def idClass: Attr = attrs("idClass")
      def gid: Attr = attrs("gid")
      def sCode: Attr = attrs("sCode")
      def sCaption: Attr = attrs("sCaption")
      def sDescription: Attr = attrs("sDescription")
      def nAttr: Attr = attrs("nAttr")
      def bAttr: Attr = attrs("bAttr")
      def dAttr: Attr = attrs("dAttr")
      def idRefAttr: Attr = attrs("idRefAttr")
      def bNotActive: Attr = attrs("bNotActive")
      def dExpiryDate: Attr = attrs("dExpiryDate")
    }
    
  }
  
  trait List extends Default with super.List {
    @Oper(active = true)
    override def copyObject(): Unit = { super.copyObject() }
            
  }
  
  trait Card extends Default with super.Card {
    
    override protected def onRefresh: Recs = {
      Demo_Lesson3Reference_liveApi().refresh(getVar(CardRep.IdItemSharp).asNLong)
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
      from Demo_Lesson3Reference_live t
      where coalesce(t.bNotActive, 0) = 0
     order by upper(t.sHeadLine_dz)
     """
    }
            
  }
  
  trait Card_ObjectAttr extends Default with super.Card_ObjectAttr {
    
    override def thisRop(): SRop[JLong, Demo_Lesson3Reference_liveAro] = {
      thisApi().load(getCurId)
    }
           
    override protected def onRefresh: Recs = {
      val res = Recs(thisApi().get(getCurId).toSeq)
      val dynMetaBuilder = getObjAttrDynMetaBuilder
      dynMetaBuilder.add("idRefAttrHL", classOf[String], """Ссылочный атрибут""")
      onRefreshExtendMeta(dynMetaBuilder)
      val headlineTypeMap = getObjectAttrSetting.map(kv => kv._1 -> kv._2.idHeadlineType)
      res.extend(dynMetaBuilder.build()).foreach((rop, builder) => {
        val dynamicInfo = getDynamicObjAttr(rop, builder)
        dynamicInfo.set("idRefAttrHL", getRefHeadline(Demo_Lesson3RefClass_liveApi(), rop.get(_.idRefAttr), headlineTypeMap.getOrElse("idRefAttr", None.nl)).get)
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
  <attr name="nAttr" caption="Числовой атрибут" isVisible="true"/>
  <attr name="bAttr" caption="Логический атрибут" isVisible="true"/>
  <attr name="dAttr" caption="Дата" isVisible="true"/>
  <attr name="idRefAttr" caption="Ссылочный атрибут" isVisible="true"/>
  <attr name="bNotActive" caption="Не используется" isVisible="true"/>
  <attr name="dExpiryDate" caption="Дата окончания использования" isVisible="true"/>
</attributes>*/
