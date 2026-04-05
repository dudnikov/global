package ru.bitec.app.lbr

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
import ru.bitec.app.gtk.Lang._
import ru.bitec.app.gtk.meta.entity.pojo.OpenCardTypes
import ru.bitec.app.gtk.gl.selection.editingtype.EditingType
import ru.bitec.app.btk.Btk_ObjectAttrLib
import ru.bitec.app.gtk.eclipse.navigation.SRop
import ru.bitec.app.btk.Btk_AttributeApi
import ru.bitec.app.btk.Btk_ObjectPkg
import ru.bitec.app.btk.objectType.Btk_ObjectTypeLib
import ru.bitec.app.btk.Btk_CommonOperLib
import ru.bitec.app.btk.Btk_ObjectTypeAvi
import ru.bitec.app.btk.Btk_ObjectTypeApi


trait Lbr_AuthorDvi extends DocumentAvi with Btk_ObjectAttrLib {
  
  override def thisApi()(implicit session: Session): Lbr_AuthorApi = Lbr_AuthorApi()(session)
  
  trait Default extends super.Default {
  
    override def thisRop() = thisApi().load(getSelfVar("id").asJLong)
    
    override protected def selectStatement: String = {
      s"""SELECT
    t.id  
    ,t.idClass  
    ,t.gid  
    ,t.sCode  
    ,t.sLastName  
    ,t.sFirstName  
    ,t.sMiddleName  
    ,t.sFIO  
    ,t.idObjectType  
    ,t1.sHeadLine_dz as idObjectTypeHL  
    ,t.gidSrc  
    FROM Lbr_Author t
      LEFT JOIN  Btk_ObjectType t1 on t.idObjectType = t1.id
    """
    }
    
    override protected def onRefreshItem: Recs = {
      Lbr_AuthorApi().load(getVar(getPKFieldName).asNLong)
    }
           
    override protected def onRefreshExt: String = {
      s"""with t as ( select 
       :id as id
      ,:idClass as idClass
      ,:idObjectType as idObjectType
    )
    SELECT
       t.id
      ,t1.sHeadLine_dz as idObjectTypeHL
    FROM t
      LEFT JOIN  Btk_ObjectType t1 on t.idObjectType = t1.id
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
    def setsLastName(event: SetterEvent):Unit = {
      processBasicEvent(event, {
        thisApi().setsLastName(thisRop(), event.attr.asString)
      })
    }
                  
    @Setter
    def setsFirstName(event: SetterEvent):Unit = {
      processBasicEvent(event, {
        thisApi().setsFirstName(thisRop(), event.attr.asString)
      })
    }
                  
    @Setter
    def setsMiddleName(event: SetterEvent):Unit = {
      processBasicEvent(event, {
        thisApi().setsMiddleName(thisRop(), event.attr.asString)
      })
    }
                  
    @Setter
    def setsFIO(event: SetterEvent):Unit = {
      processBasicEvent(event, {
        thisApi().setsFIO(thisRop(), event.attr.asString)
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
    def setgidSrc(event: SetterEvent):Unit = {
      thisApi().setgidSrc(thisRop(), event.attr.asNGid)
    }
                  
    object A extends super.A {
      def id: Attr = attrs("id")
      def idClass: Attr = attrs("idClass")
      def gid: Attr = attrs("gid")
      def sCode: Attr = attrs("sCode")
      def sLastName: Attr = attrs("sLastName")
      def sFirstName: Attr = attrs("sFirstName")
      def sMiddleName: Attr = attrs("sMiddleName")
      def sFIO: Attr = attrs("sFIO")
      def idObjectType: Attr = attrs("idObjectType")
      def gidSrc: Attr = attrs("gidSrc")
    }
    
  }
  
  trait List extends Default with super.List {
    @Oper(active = true)
    override def copyObject(): Unit = { super.copyObject() }
            
  }
  
  trait Card extends Default with super.Card {
    
    override protected def onRefresh: Recs = {
      Lbr_AuthorApi().refresh(getVar(CardRep.IdItemSharp).asNLong)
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
      from Lbr_Author t
     order by upper(t.sHeadLine_dz)
     """
    }
            
  }
  
  trait Card_ObjectAttr extends Default with super.Card_ObjectAttr {
    
    override def thisRop(): SRop[JLong, Lbr_AuthorAro] = {
      thisApi().load(getCurId)
    }
           
    override protected def onRefresh: Recs = {
      val res = Recs(thisApi().get(getCurId).toSeq)
      val dynMetaBuilder = getObjAttrDynMetaBuilder
      dynMetaBuilder.add("idObjectTypeHL", classOf[String], """Тип Объекта""")
      dynMetaBuilder.add("gidSrcHL", classOf[String], """Источник""")
      onRefreshExtendMeta(dynMetaBuilder)
      val headlineTypeMap = getObjectAttrSetting.map(kv => kv._1 -> kv._2.idHeadlineType)
      res.extend(dynMetaBuilder.build()).foreach((rop, builder) => {
        val dynamicInfo = getDynamicObjAttr(rop, builder)
        dynamicInfo.set("idObjectTypeHL", getRefHeadline(Btk_ObjectTypeApi(), rop.get(_.idObjectType), headlineTypeMap.getOrElse("idObjectType", None.nl)).get)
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
  <attr name="gid" caption="gid" isVisible="true"/>
  <attr name="sCode" caption="Код" isVisible="true"/>
  <attr name="sLastName" caption="Фамилия" isVisible="true"/>
  <attr name="sFirstName" caption="Имя" isVisible="true"/>
  <attr name="sMiddleName" caption="Отчество" isVisible="true"/>
  <attr name="sFIO" caption="ФИО" isVisible="true"/>
  <attr name="idObjectType" caption="Тип Объекта" isVisible="true"/>
  <attr name="gidSrc" caption="Источник" isVisible="true"/>
</attributes>*/
