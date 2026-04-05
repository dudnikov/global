package ru.bitec.app.demo.lesson7.live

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


trait Demo_Lesson7TreeDenorm_liveDvi extends JournalAvi with Btk_ObjectAttrLib {
  
  override def thisApi()(implicit session: Session): Demo_Lesson7TreeDenorm_liveApi = Demo_Lesson7TreeDenorm_liveApi()(session)
  
  trait Default extends super.Default {
  
    override def thisRop() = thisApi().load(getSelfVar("id").asJLong)
    
    override protected def selectStatement: String = {
      s"""SELECT
    t.id  
    ,t.idClass  
    ,t.idParent  
    ,t1.sHeadLine_dz as idParentHL  
    ,t.idChild  
    ,t2.sHeadLine_dz as idChildHL  
    ,t.nParentLevel  
    FROM Demo_Lesson7TreeDenorm_live t
      LEFT JOIN  Demo_Lesson7Tree_live t1 on t.idParent = t1.id
      LEFT JOIN  Demo_Lesson7Tree_live t2 on t.idChild = t2.id
    """
    }
    
    override protected def onRefreshItem: Recs = {
      Demo_Lesson7TreeDenorm_liveApi().load(getVar(getPKFieldName).asNLong)
    }
           
    override protected def onRefreshExt: String = {
      s"""with t as ( select 
       :id as id
      ,:idParent as idParent
      ,:idChild as idChild
    )
    SELECT
       t.id
      ,t1.sHeadLine_dz as idParentHL
      ,t2.sHeadLine_dz as idChildHL
    FROM t
      LEFT JOIN  Demo_Lesson7Tree_live t1 on t.idParent = t1.id
      LEFT JOIN  Demo_Lesson7Tree_live t2 on t.idChild = t2.id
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
    def setidParent(event: SetterEvent):Unit = {
      thisApi().setidParent(thisRop(), event.attr.asJLong)
    }
                  
    @Setter(refreshAfter = true)
    def setidParentHL(event: SetterEvent): Unit = {
      Demo_Lesson7Tree_liveAvi.processIdHLEvent(
        event,
        {A.idParent.asNLong},
        {id =>thisApi().setidParent(editRef(), id)}
      )
    }
                 
    @Setter
    def setidChild(event: SetterEvent):Unit = {
      thisApi().setidChild(thisRop(), event.attr.asJLong)
    }
                  
    @Setter(refreshAfter = true)
    def setidChildHL(event: SetterEvent): Unit = {
      Demo_Lesson7Tree_liveAvi.processIdHLEvent(
        event,
        {A.idChild.asNLong},
        {id =>thisApi().setidChild(editRef(), id)}
      )
    }
                 
    @Setter
    def setnParentLevel(event: SetterEvent):Unit = {
      processBasicEvent(event, {
        thisApi().setnParentLevel(thisRop(), event.attr.asJBigDecimal)
      })
    }
                  
    object A extends super.A {
      def id: Attr = attrs("id")
      def idClass: Attr = attrs("idClass")
      def idParent: Attr = attrs("idParent")
      def idChild: Attr = attrs("idChild")
      def nParentLevel: Attr = attrs("nParentLevel")
    }
    
  }
  
  trait List extends Default with super.List {
    @Oper(active = true)
    override def copyObject(): Unit = { super.copyObject() }
            
  }
  
  trait Card extends Default with super.Card {
    
    override protected def onRefresh: Recs = {
      Demo_Lesson7TreeDenorm_liveApi().refresh(getVar(CardRep.IdItemSharp).asNLong)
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
      from Demo_Lesson7TreeDenorm_live t
     order by upper(t.sHeadLine_dz)
     """
    }
            
  }
  
  trait Card_ObjectAttr extends Default with super.Card_ObjectAttr {
    
    override def thisRop(): SRop[JLong, Demo_Lesson7TreeDenorm_liveAro] = {
      thisApi().load(getCurId)
    }
           
    override protected def onRefresh: Recs = {
      val res = Recs(thisApi().get(getCurId).toSeq)
      val dynMetaBuilder = getObjAttrDynMetaBuilder
      dynMetaBuilder.add("idParentHL", classOf[String], """Предок""")
      dynMetaBuilder.add("idChildHL", classOf[String], """Потомок""")
      onRefreshExtendMeta(dynMetaBuilder)
      val headlineTypeMap = getObjectAttrSetting.map(kv => kv._1 -> kv._2.idHeadlineType)
      res.extend(dynMetaBuilder.build()).foreach((rop, builder) => {
        val dynamicInfo = getDynamicObjAttr(rop, builder)
        dynamicInfo.set("idParentHL", getRefHeadline(Demo_Lesson7Tree_liveApi(), rop.get(_.idParent), headlineTypeMap.getOrElse("idParent", None.nl)).get)
        dynamicInfo.set("idChildHL", getRefHeadline(Demo_Lesson7Tree_liveApi(), rop.get(_.idChild), headlineTypeMap.getOrElse("idChild", None.nl)).get)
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
  <attr name="idParent" caption="Предок" isVisible="true"/>
  <attr name="idChild" caption="Потомок" isVisible="true"/>
  <attr name="nParentLevel" caption="Уровень предка" isVisible="true"/>
</attributes>*/
