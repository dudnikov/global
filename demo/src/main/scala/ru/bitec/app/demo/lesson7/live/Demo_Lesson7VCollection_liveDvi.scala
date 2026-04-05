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


trait Demo_Lesson7VCollection_liveDvi extends VCollectionAvi with Btk_ObjectAttrLib {
  
  override def thisApi()(implicit session: Session): Demo_Lesson7VCollection_liveApi = Demo_Lesson7VCollection_liveApi()(session)
  
  trait Default extends super.Default {
  
    override def thisRop() = thisApi().load(getSelfVar("id").asJLong)
    
    override protected def selectStatement: String = {
      s"""SELECT
    t.id  
    ,t.idClass  
    ,t.gidSrc  
    ,t.idReference  
    ,t1.sHeadLine_dz as idReferenceHL  
    ,t.sComment  
    FROM Demo_Lesson7VCollection_live t
      LEFT JOIN  Demo_Lesson7Reference_live t1 on t.idReference = t1.id
    """
    }
    
    override protected def onRefreshItem: Recs = {
      Demo_Lesson7VCollection_liveApi().load(getVar(getPKFieldName).asNLong)
    }
           
    override protected def onRefreshExt: String = {
      s"""with t as ( select 
       :id as id
      ,:idReference as idReference
    )
    SELECT
       t.id
      ,t1.sHeadLine_dz as idReferenceHL
    FROM t
      LEFT JOIN  Demo_Lesson7Reference_live t1 on t.idReference = t1.id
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
        thisApi().copyObject(vFrom, thisRop().get(_.id), NGid(null))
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
    def setgidSrc(event: SetterEvent):Unit = {
      thisApi().setgidSrc(thisRop(), event.attr.asNGid)
    }
                  
    @Setter
    def setidReference(event: SetterEvent):Unit = {
      thisApi().setidReference(thisRop(), event.attr.asJLong)
    }
                  
    @Setter(refreshAfter = true)
    def setidReferenceHL(event: SetterEvent): Unit = {
      Demo_Lesson7Reference_liveAvi.processIdHLEvent(
        event,
        {A.idReference.asNLong},
        {id =>thisApi().setidReference(editRef(), id)}
      )
    }
                 
    @Setter
    def setsComment(event: SetterEvent):Unit = {
      processBasicEvent(event, {
        thisApi().setsComment(thisRop(), event.attr.asString)
      })
    }
                  
    object A extends super.A {
      def id: Attr = attrs("id")
      def idClass: Attr = attrs("idClass")
      def gidSrc: Attr = attrs("gidSrc")
      def idReference: Attr = attrs("idReference")
      def sComment: Attr = attrs("sComment")
    }
    
  }
  
  trait List extends Default with super.List {
    @Oper(active = true)
    override def copyObject(): Unit = { super.copyObject() }
            
  }
  
  trait Card extends Default with super.Card {
    
    override protected def onRefresh: Recs = {
      Demo_Lesson7VCollection_liveApi().refresh(getVar(CardRep.IdItemSharp).asNLong)
    }
           
    @Oper(active = true)
    override def copyObjectCard(): Unit = {
      val vFrom = getVar(CardRep.IdItemSharp).asNLong
      opers().exec("onInsertItem")
      thisApi().copyObject(vFrom, thisRop().get(_.id), NGid(null))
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
      from Demo_Lesson7VCollection_live t
     order by upper(t.sHeadLine_dz)
     """
    }
            
  }
  
  trait List_gidSrc extends Default with super.List_Master {
    
    override protected def onRefresh: Recs = {
      Demo_Lesson7VCollection_liveApi().refreshByParent(getGidMaster)
    }
    
    override def checkWorkability(): Unit = {
      super.checkWorkability()
      selection.opers().setEnabled("Insert", getGidMaster.isNotNull && selection.canInsert)
    }
  
  }
  
  trait Card_ObjectAttr extends Default with super.Card_ObjectAttr {
    
    override def thisRop(): SRop[JLong, Demo_Lesson7VCollection_liveAro] = {
      thisApi().load(getCurId)
    }
           
    override protected def onRefresh: Recs = {
      val res = Recs(thisApi().get(getCurId).toSeq)
      val dynMetaBuilder = getObjAttrDynMetaBuilder
      dynMetaBuilder.add("gidSrcHL", classOf[String], """Мастер""")
      dynMetaBuilder.add("idReferenceHL", classOf[String], """Справочник""")
      onRefreshExtendMeta(dynMetaBuilder)
      val headlineTypeMap = getObjectAttrSetting.map(kv => kv._1 -> kv._2.idHeadlineType)
      res.extend(dynMetaBuilder.build()).foreach((rop, builder) => {
        val dynamicInfo = getDynamicObjAttr(rop, builder)
        dynamicInfo.set("gidSrcHL", getRefHeadlineByGid(rop.get(_.gidSrc), headlineTypeMap.getOrElse("gidSrc", None.nl)).get)
        dynamicInfo.set("idReferenceHL", getRefHeadline(Demo_Lesson7Reference_liveApi(), rop.get(_.idReference), headlineTypeMap.getOrElse("idReference", None.nl)).get)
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
  <attr name="gidSrc" caption="Мастер" isVisible="false"/>
  <attr name="idReference" caption="Справочник" isVisible="true"/>
  <attr name="sComment" caption="Комментарий" isVisible="true"/>
</attributes>*/
