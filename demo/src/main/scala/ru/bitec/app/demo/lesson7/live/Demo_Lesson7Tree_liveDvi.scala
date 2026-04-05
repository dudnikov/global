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


trait Demo_Lesson7Tree_liveDvi extends ReferenceAvi with Btk_ObjectAttrLib {
  
  override def thisApi()(implicit session: Session): Demo_Lesson7Tree_liveApi = Demo_Lesson7Tree_liveApi()(session)
  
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
    ,t.idParent  
    ,t1.sHeadLine_dz as idParentHL  
    ,t.bNotActive  
    ,t.dExpiryDate  
    FROM Demo_Lesson7Tree_live t
      LEFT JOIN  Demo_Lesson7Tree_live t1 on t.idParent = t1.id
    """
    }
    
        @Oper
        override protected def onRefresh: Recs = {
          prepareSelectStatement("&DefFltReferenceMacro")
        }
    
    override protected def onRefreshItem: Recs = {
      Demo_Lesson7Tree_liveApi().load(getVar(getPKFieldName).asNLong)
    }
           
    override protected def onRefreshExt: String = {
      s"""with t as ( select 
       :id as id
      ,:idParent as idParent
    )
    SELECT
       t.id
      ,t1.sHeadLine_dz as idParentHL
    FROM t
      LEFT JOIN  Demo_Lesson7Tree_live t1 on t.idParent = t1.id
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
      def idParent: Attr = attrs("idParent")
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
      Demo_Lesson7Tree_liveApi().refresh(getVar(CardRep.IdItemSharp).asNLong)
    }
           
    @Oper
    override protected def onInsertItem(): Unit = {
      super.onInsertItem()
      if (selfVarExists("idParent#")) {
        thisApi().setidParent(thisRop(), getVar("idParent#").asNLong)
      }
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
      from Demo_Lesson7Tree_live t
      where coalesce(t.bNotActive, 0) = 0
     order by upper(t.sHeadLine_dz)
     """
    }
            
  }
  
  
  trait Tree extends Default with List {
  
    @Oper (caption = "Создать")
    override def insert(): Unit = {
      val idvParent = A.idParent.asNLong
      if (!selection.isEditable) {
        val form = baseAvi.defCard.newForm().params(Map( CardRep.EditingType -> EditingType.insert, "idParent#" -> idvParent))
        getOpenCardType match {
          case OpenCardTypes.Modal =>
            form.openModal()
          case OpenCardTypes.Mdi =>
            form.open()
        }
      } else {
        selection.insert()
        thisApi().setidParent(thisRop(), idvParent)
        selection.refreshItem()
      }
    }
  
    @Oper(caption = "Создать на уровень ниже",
      description = "Создать на уровень ниже",
      order = 0, imageIndex = 5, headOperation = "insert")
    def insertChild(): Unit = {
      val idvParent = A.id.asNLong
      if (!selection.isEditable) {
        val form = baseAvi.defCard.newForm().params(Map(CardRep.EditingType -> EditingType.insert, "idParent#" -> idvParent))
        getOpenCardType match {
          case OpenCardTypes.Modal =>
            form.openModal()
          case OpenCardTypes.Mdi =>
            form.open()
        }
      } else {
        selection.insert()
        thisApi().setidParent(thisRop(), idvParent)
        selection.refreshItem()
      }
    }
  
  }
         
  trait Card_ObjectAttr extends Default with super.Card_ObjectAttr {
    
    override def thisRop(): SRop[JLong, Demo_Lesson7Tree_liveAro] = {
      thisApi().load(getCurId)
    }
           
    override protected def onRefresh: Recs = {
      val res = Recs(thisApi().get(getCurId).toSeq)
      val dynMetaBuilder = getObjAttrDynMetaBuilder
      dynMetaBuilder.add("idParentHL", classOf[String], """Предок""")
      onRefreshExtendMeta(dynMetaBuilder)
      val headlineTypeMap = getObjectAttrSetting.map(kv => kv._1 -> kv._2.idHeadlineType)
      res.extend(dynMetaBuilder.build()).foreach((rop, builder) => {
        val dynamicInfo = getDynamicObjAttr(rop, builder)
        dynamicInfo.set("idParentHL", getRefHeadline(Demo_Lesson7Tree_liveApi(), rop.get(_.idParent), headlineTypeMap.getOrElse("idParent", None.nl)).get)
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
  <attr name="idParent" caption="Предок" isVisible="false"/>
  <attr name="bNotActive" caption="Не используется" isVisible="true"/>
  <attr name="dExpiryDate" caption="Дата окончания использования" isVisible="true"/>
</attributes>*/
