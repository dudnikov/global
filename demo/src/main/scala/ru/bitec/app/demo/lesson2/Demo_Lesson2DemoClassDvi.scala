package ru.bitec.app.demo.lesson2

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
import ru.bitec.app.btk.Btk_ClassAvi
import ru.bitec.app.btk.Btk_ClassApi


trait Demo_Lesson2DemoClassDvi extends ReferenceAvi with Btk_ObjectAttrLib {
  
  override def thisApi()(implicit session: Session): Demo_Lesson2DemoClassApi = Demo_Lesson2DemoClassApi()(session)
  
  trait Default extends super.Default {
  
    override def thisRop() = thisApi().load(getSelfVar("id").asJLong)
    
    override protected def selectStatement: String = {
      s"""SELECT
    t.id  
    ,t.idClass  
    ,t.gid  
    ,t.sCode  
    ,t.sTestString  
    ,t.nTestNumber  
    ,t.idTestLink  
    ,t1.sHeadLine_dz as idTestLinkHL  
    ,t.dTestDate  
    ,t.bTestCheckBox  
    ,t.bNotActive  
    ,t.dExpiryDate  
    FROM Demo_Lesson2DemoClass t
      LEFT JOIN  Btk_Class t1 on t.idTestLink = t1.id
    """
    }
    
        @Oper
        override protected def onRefresh: Recs = {
          prepareSelectStatement("&DefFltReferenceMacro")
        }
    
    override protected def onRefreshItem: Recs = {
      Demo_Lesson2DemoClassApi().load(getVar(getPKFieldName).asNLong)
    }
           
    override protected def onRefreshExt: String = {
      s"""with t as ( select 
       :id as id
      ,:idTestLink as idTestLink
    )
    SELECT
       t.id
      ,t1.sHeadLine_dz as idTestLinkHL
    FROM t
      LEFT JOIN  Btk_Class t1 on t.idTestLink = t1.id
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
    def setsTestString(event: SetterEvent):Unit = {
      processBasicEvent(event, {
        thisApi().setsTestString(thisRop(), event.attr.asString)
      })
    }
                  
    @Setter
    def setnTestNumber(event: SetterEvent):Unit = {
      processBasicEvent(event, {
        thisApi().setnTestNumber(thisRop(), event.attr.asJBigDecimal)
      })
    }
                  
    @Setter
    def setidTestLink(event: SetterEvent):Unit = {
      thisApi().setidTestLink(thisRop(), event.attr.asJLong)
    }
                  
    @Setter(refreshAfter = true)
    def setidTestLinkHL(event: SetterEvent): Unit = {
      Btk_ClassAvi.processIdHLEvent(
        event,
        {A.idTestLink.asNLong},
        {id =>thisApi().setidTestLink(editRef(), id)}
      )
    }
                 
    @Setter
    def setdTestDate(event: SetterEvent):Unit = {
      processBasicEvent(event, {
        thisApi().setdTestDate(thisRop(), event.attr.asJDate)
      })
    }
                  
    @Setter
    def setbTestCheckBox(event: SetterEvent):Unit = {
      processBasicEvent(event, {
        thisApi().setbTestCheckBox(thisRop(), event.attr.asJBigDecimal)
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
                  
    object A extends super.A {
      def id: Attr = attrs("id")
      def idClass: Attr = attrs("idClass")
      def gid: Attr = attrs("gid")
      def sCode: Attr = attrs("sCode")
      def sTestString: Attr = attrs("sTestString")
      def nTestNumber: Attr = attrs("nTestNumber")
      def idTestLink: Attr = attrs("idTestLink")
      def dTestDate: Attr = attrs("dTestDate")
      def bTestCheckBox: Attr = attrs("bTestCheckBox")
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
      Demo_Lesson2DemoClassApi().refresh(getVar(CardRep.IdItemSharp).asNLong)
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
      from Demo_Lesson2DemoClass t
      where coalesce(t.bNotActive, 0) = 0
     order by upper(t.sHeadLine_dz)
     """
    }
            
  }
  
  trait Card_ObjectAttr extends Default with super.Card_ObjectAttr {
    
    override def thisRop(): SRop[JLong, Demo_Lesson2DemoClassAro] = {
      thisApi().load(getCurId)
    }
           
    override protected def onRefresh: Recs = {
      val res = Recs(thisApi().get(getCurId).toSeq)
      val dynMetaBuilder = getObjAttrDynMetaBuilder
      dynMetaBuilder.add("idTestLinkHL", classOf[String], """Ссылка""")
      onRefreshExtendMeta(dynMetaBuilder)
      val headlineTypeMap = getObjectAttrSetting.map(kv => kv._1 -> kv._2.idHeadlineType)
      res.extend(dynMetaBuilder.build()).foreach((rop, builder) => {
        val dynamicInfo = getDynamicObjAttr(rop, builder)
        dynamicInfo.set("idTestLinkHL", getRefHeadline(Btk_ClassApi(), rop.get(_.idTestLink), headlineTypeMap.getOrElse("idTestLink", None.nl)).get)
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
  <attr name="sTestString" caption="Текстовое поле" isVisible="true"/>
  <attr name="nTestNumber" caption="Числовое значение" isVisible="true"/>
  <attr name="idTestLink" caption="Ссылка" isVisible="true"/>
  <attr name="dTestDate" caption="Дата" isVisible="true"/>
  <attr name="bTestCheckBox" caption="CheckBox" isVisible="true"/>
  <attr name="bNotActive" caption="Не используется" isVisible="true"/>
  <attr name="dExpiryDate" caption="Дата окончания использования" isVisible="true"/>
</attributes>*/
