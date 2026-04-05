package ru.bitec.app.demo.lesson5.live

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


trait Demo_Lesson5DocDet_liveDvi extends CollectionAvi with Btk_ObjectAttrLib {
  
  override def thisApi()(implicit session: Session): Demo_Lesson5DocDet_liveApi = Demo_Lesson5DocDet_liveApi()(session)
  
  trait Default extends super.Default {
  
    override def thisRop() = thisApi().load(getSelfVar("id").asJLong)
    
    override protected def selectStatement: String = {
      s"""SELECT
    t.id  
    ,t.idClass  
    ,t.gid  
    ,t.idDoc  
    ,t1.sHeadLine_dz as idDocHL  
    ,t.nRow  
    ,t.sCaption  
    ,t.nQty  
    ,t.nWeight  
    ,t.nMass  
    FROM Demo_Lesson5DocDet_live t
      LEFT JOIN  Demo_Lesson5Doc_live t1 on t.idDoc = t1.id
    """
    }
    
    override protected def onRefreshItem: Recs = {
      Demo_Lesson5DocDet_liveApi().load(getVar(getPKFieldName).asNLong)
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
      LEFT JOIN  Demo_Lesson5Doc_live t1 on t.idDoc = t1.id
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
      Demo_Lesson5Doc_liveAvi.processIdHLEvent(
        event,
        {A.idDoc.asNLong},
        {id =>thisApi().setidDoc(editRef(), id)}
      )
    }
                 
    @Setter
    def setnRow(event: SetterEvent):Unit = {
      processBasicEvent(event, {
        thisApi().setnRow(thisRop(), event.attr.asJBigDecimal)
      })
    }
                  
    @Setter
    def setsCaption(event: SetterEvent):Unit = {
      processBasicEvent(event, {
        thisApi().setsCaption(thisRop(), event.attr.asString)
      })
    }
                  
    @Setter
    def setnQty(event: SetterEvent):Unit = {
      processBasicEvent(event, {
        thisApi().setnQty(thisRop(), event.attr.asJBigDecimal)
      })
    }
                  
    @Setter
    def setnWeight(event: SetterEvent):Unit = {
      processBasicEvent(event, {
        thisApi().setnWeight(thisRop(), event.attr.asJBigDecimal)
      })
    }
                  
    @Setter
    def setnMass(event: SetterEvent):Unit = {
      processBasicEvent(event, {
        thisApi().setnMass(thisRop(), event.attr.asJBigDecimal)
      })
    }
                  
    object A extends super.A {
      def id: Attr = attrs("id")
      def idClass: Attr = attrs("idClass")
      def gid: Attr = attrs("gid")
      def idDoc: Attr = attrs("idDoc")
      def nRow: Attr = attrs("nRow")
      def sCaption: Attr = attrs("sCaption")
      def nQty: Attr = attrs("nQty")
      def nWeight: Attr = attrs("nWeight")
      def nMass: Attr = attrs("nMass")
    }
    
  }
  
  trait List extends Default with super.List {
    @Oper(active = true)
    override def copyObject(): Unit = { super.copyObject() }
            
  }
  
  trait Card extends Default with super.Card {
    
    override protected def onRefresh: Recs = {
      Demo_Lesson5DocDet_liveApi().refresh(getVar(CardRep.IdItemSharp).asNLong)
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
      from Demo_Lesson5DocDet_live t
     order by upper(t.sHeadLine_dz)
     """
    }
            
  }
  
  trait List_idDoc extends Default with super.List_Master {
    
    override protected def onRefresh: Recs = {
      Demo_Lesson5DocDet_liveApi().refreshByParent(getIdMaster)
    }
    
    override def checkWorkability(): Unit = {
      super.checkWorkability()
      selection.opers().setEnabled("Insert", getIdMaster.isNotNull && selection.canInsert)
    }
  
  }
  
  trait Card_ObjectAttr extends Default with super.Card_ObjectAttr {
    
    override def thisRop(): SRop[JLong, Demo_Lesson5DocDet_liveAro] = {
      thisApi().load(getCurId)
    }
           
    override protected def onRefresh: Recs = {
      val res = Recs(thisApi().get(getCurId).toSeq)
      val dynMetaBuilder = getObjAttrDynMetaBuilder
      dynMetaBuilder.add("idDocHL", classOf[String], """null""")
      onRefreshExtendMeta(dynMetaBuilder)
      val headlineTypeMap = getObjectAttrSetting.map(kv => kv._1 -> kv._2.idHeadlineType)
      res.extend(dynMetaBuilder.build()).foreach((rop, builder) => {
        val dynamicInfo = getDynamicObjAttr(rop, builder)
        dynamicInfo.set("idDocHL", getRefHeadline(Demo_Lesson5Doc_liveApi(), rop.get(_.idDoc), headlineTypeMap.getOrElse("idDoc", None.nl)).get)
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
  <attr name="idDoc" caption="" isVisible="false"/>
  <attr name="nRow" caption="№ п/п" isVisible="true"/>
  <attr name="sCaption" caption="Наименование" isVisible="true"/>
  <attr name="nQty" caption="Кол-во" isVisible="true"/>
  <attr name="nWeight" caption="Вес" isVisible="true"/>
  <attr name="nMass" caption="Общая масса" isVisible="true"/>
</attributes>*/
