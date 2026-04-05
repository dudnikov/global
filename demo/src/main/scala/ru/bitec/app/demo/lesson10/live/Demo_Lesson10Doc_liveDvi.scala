package ru.bitec.app.demo.lesson10.live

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
import ru.bitec.app.btk.objectType.Btk_ObjectTypeLib
import ru.bitec.app.btk.Btk_CommonOperLib
import ru.bitec.app.btk.Btk_ClassStateAvi
import ru.bitec.app.btk.Btk_ObjectTypeAvi
import ru.bitec.app.btk.Btk_ObjectTypeApi
import ru.bitec.app.btk.Btk_ClassStateApi


trait Demo_Lesson10Doc_liveDvi extends DocumentAvi with Btk_ObjectAttrLib {
  
  override def thisApi()(implicit session: Session): Demo_Lesson10Doc_liveApi = Demo_Lesson10Doc_liveApi()(session)
  
  trait Default extends super.Default {
  
    override def thisRop() = thisApi().load(getSelfVar("id").asJLong)
    
    override protected def selectStatement: String = {
      s"""SELECT
    t.id  
    ,t.idClass  
    ,t.gid  
    ,t.sCode  
    ,t.idObjectType  
    ,t1.sHeadLine_dz as idObjectTypeHL  
    ,t.idState  
    ,t2.sHeadLine_dz as idStateHL  
    ,t.sCaption  
    ,t.gidSrc  
    FROM Demo_Lesson10Doc_live t
      LEFT JOIN  Btk_ObjectType t1 on t.idObjectType = t1.id
      LEFT JOIN  Btk_ClassState t2 on t.idState = t2.id
    """
    }
    
    override protected def onRefreshItem: Recs = {
      Demo_Lesson10Doc_liveApi().load(getVar(getPKFieldName).asNLong)
    }
           
    override protected def onRefreshExt: String = {
      s"""with t as ( select 
       :id as id
      ,:idObjectType as idObjectType
      ,:idState as idState
    )
    SELECT
       t.id
      ,t1.sHeadLine_dz as idObjectTypeHL
      ,t2.sHeadLine_dz as idStateHL
    FROM t
      LEFT JOIN  Btk_ObjectType t1 on t.idObjectType = t1.id
      LEFT JOIN  Btk_ClassState t2 on t.idState = t2.id
    """
    }
    
    override protected def afterEdit(): Unit = {
      thisApi().afterEdit(thisRop())
      super.afterEdit()
    }
             
    @Oper(active = true)
    override def showTab(): Unit = { super.showTab() }
            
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
    def setsCaption(event: SetterEvent):Unit = {
      processBasicEvent(event, {
        thisApi().setsCaption(thisRop(), event.attr.asString)
      })
    }
                  
    @Setter
    def setgidSrc(event: SetterEvent):Unit = {
      thisApi().setgidSrc(thisRop(), event.attr.asNGid)
    }
                  
    object A extends super.A {
      def id: Attr = attrs("id")
      def idClass: Attr = attrs("idClass")
      def gid: Attr = attrs("gid")
      def sCode: Attr = attrs("sCode")
      def idObjectType: Attr = attrs("idObjectType")
      def idState: Attr = attrs("idState")
      def sCaption: Attr = attrs("sCaption")
      def gidSrc: Attr = attrs("gidSrc")
    }
    
  }
  
  trait List extends Default with super.List {
    @Oper(active = true)
    override def copyObject(): Unit = { super.copyObject() }
            
  }
  
  trait Card extends Default with super.Card {
    
    override protected def onRefresh: Recs = {
      Demo_Lesson10Doc_liveApi().refresh(getVar(CardRep.IdItemSharp).asNLong)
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
      from Demo_Lesson10Doc_live t
     order by upper(t.sHeadLine_dz)
     """
    }
            
  }
  
  trait Card_ObjectAttr extends Default with super.Card_ObjectAttr {
    
    override def thisRop(): SRop[JLong, Demo_Lesson10Doc_liveAro] = {
      thisApi().load(getCurId)
    }
           
    override protected def onRefresh: Recs = {
      val res = Recs(thisApi().get(getCurId).toSeq)
      val dynMetaBuilder = getObjAttrDynMetaBuilder
      dynMetaBuilder.add("idObjectTypeHL", classOf[String], """Тип""")
      dynMetaBuilder.add("idStateHL", classOf[String], """Состояние""")
      dynMetaBuilder.add("gidSrcHL", classOf[String], """Источник""")
      onRefreshExtendMeta(dynMetaBuilder)
      val headlineTypeMap = getObjectAttrSetting.map(kv => kv._1 -> kv._2.idHeadlineType)
      res.extend(dynMetaBuilder.build()).foreach((rop, builder) => {
        val dynamicInfo = getDynamicObjAttr(rop, builder)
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
  <attr name="sCode" caption="Код" isVisible="true"/>
  <attr name="idObjectType" caption="Тип" isVisible="true"/>
  <attr name="idState" caption="Состояние" isVisible="true"/>
  <attr name="sCaption" caption="Наименование" isVisible="true"/>
  <attr name="gidSrc" caption="Источник" isVisible="true"/>
</attributes>*/
