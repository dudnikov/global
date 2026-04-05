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
import ru.bitec.app.btk.Btk_CommonOperLib


trait Lbr_BookDvi extends ReferenceAvi with Btk_ObjectAttrLib {
  
  override def thisApi()(implicit session: Session): Lbr_BookApi = Lbr_BookApi()(session)
  
  trait Default extends super.Default {
  
    override def thisRop() = thisApi().load(getSelfVar("id").asJLong)
    
    override protected def selectStatement: String = {
      s"""SELECT
    t.id  
    ,t.idClass  
    ,t.gid  
    ,t.sISBN  
    ,t.sCaption  
    ,t.idPublisher  
    ,t1.sHeadLine_dz as idPublisherHL  
    ,t.idAuthor  
    ,t2.sHeadLine_dz as idAuthorHL  
    ,t.idCatalog  
    ,t3.sHeadLine_dz as idCatalogHL  
    ,t.nYear  
    ,t.nColPage  
    ,t.sDesc  
    ,t.bNotActive  
    ,t.dExpiryDate  
    FROM Lbr_Book t
      LEFT JOIN  Lbr_Publisher t1 on t.idPublisher = t1.id
      LEFT JOIN  Lbr_Author1 t2 on t.idAuthor = t2.id
      LEFT JOIN  Lbr_Catalog t3 on t.idCatalog = t3.id
    """
    }
    
        @Oper
        override protected def onRefresh: Recs = {
          prepareSelectStatement("&DefFltReferenceMacro")
        }
    
    override protected def onRefreshItem: Recs = {
      Lbr_BookApi().load(getVar(getPKFieldName).asNLong)
    }
           
    override protected def onRefreshExt: String = {
      s"""with t as ( select 
       :id as id
      ,:idClass as idClass
      ,:idPublisher as idPublisher
      ,:idAuthor as idAuthor
      ,:idCatalog as idCatalog
    )
    SELECT
       t.id
      ,t1.sHeadLine_dz as idPublisherHL
      ,t2.sHeadLine_dz as idAuthorHL
      ,t3.sHeadLine_dz as idCatalogHL
    FROM t
      LEFT JOIN  Lbr_Publisher t1 on t.idPublisher = t1.id
      LEFT JOIN  Lbr_Author1 t2 on t.idAuthor = t2.id
      LEFT JOIN  Lbr_Catalog t3 on t.idCatalog = t3.id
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
    def setsISBN(event: SetterEvent):Unit = {
      processBasicEvent(event, {
        thisApi().setsISBN(thisRop(), event.attr.asString)
      })
    }
                  
    @Setter
    def setsCaption(event: SetterEvent):Unit = {
      processBasicEvent(event, {
        thisApi().setsCaption(thisRop(), event.attr.asString)
      })
    }
                  
    @Setter
    def setidPublisher(event: SetterEvent):Unit = {
      thisApi().setidPublisher(thisRop(), event.attr.asJLong)
    }
                  
    @Setter(refreshAfter = true)
    def setidPublisherHL(event: SetterEvent): Unit = {
      Lbr_PublisherAvi.processIdHLEvent(
        event,
        {A.idPublisher.asNLong},
        {id =>thisApi().setidPublisher(editRef(), id)}
      )
    }
                 
    @Setter
    def setidAuthor(event: SetterEvent):Unit = {
      thisApi().setidAuthor(thisRop(), event.attr.asJLong)
    }
                  
    @Setter(refreshAfter = true)
    def setidAuthorHL(event: SetterEvent): Unit = {
      Lbr_Author1Avi.processIdHLEvent(
        event,
        {A.idAuthor.asNLong},
        {id =>thisApi().setidAuthor(editRef(), id)}
      )
    }
                 
    @Setter
    def setidCatalog(event: SetterEvent):Unit = {
      thisApi().setidCatalog(thisRop(), event.attr.asJLong)
    }
                  
    @Setter(refreshAfter = true)
    def setidCatalogHL(event: SetterEvent): Unit = {
      Lbr_CatalogAvi.processIdHLEvent(
        event,
        {A.idCatalog.asNLong},
        {id =>thisApi().setidCatalog(editRef(), id)}
      )
    }
                 
    @Setter
    def setnYear(event: SetterEvent):Unit = {
      processBasicEvent(event, {
        thisApi().setnYear(thisRop(), event.attr.asJBigDecimal)
      })
    }
                  
    @Setter
    def setnColPage(event: SetterEvent):Unit = {
      processBasicEvent(event, {
        thisApi().setnColPage(thisRop(), event.attr.asJBigDecimal)
      })
    }
                  
    @Setter
    def setsDesc(event: SetterEvent):Unit = {
      processBasicEvent(event, {
        thisApi().setsDesc(thisRop(), event.attr.asString)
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
      def sISBN: Attr = attrs("sISBN")
      def sCaption: Attr = attrs("sCaption")
      def idPublisher: Attr = attrs("idPublisher")
      def idAuthor: Attr = attrs("idAuthor")
      def idCatalog: Attr = attrs("idCatalog")
      def nYear: Attr = attrs("nYear")
      def nColPage: Attr = attrs("nColPage")
      def sDesc: Attr = attrs("sDesc")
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
      Lbr_BookApi().refresh(getVar(CardRep.IdItemSharp).asNLong)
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
      from Lbr_Book t
      where coalesce(t.bNotActive, 0) = 0
     order by upper(t.sHeadLine_dz)
     """
    }
            
  }
  
  trait Card_ObjectAttr extends Default with super.Card_ObjectAttr {
    
    override def thisRop(): SRop[JLong, Lbr_BookAro] = {
      thisApi().load(getCurId)
    }
           
    override protected def onRefresh: Recs = {
      val res = Recs(thisApi().get(getCurId).toSeq)
      val dynMetaBuilder = getObjAttrDynMetaBuilder
      dynMetaBuilder.add("idPublisherHL", classOf[String], """Издатель""")
      dynMetaBuilder.add("idAuthorHL", classOf[String], """Автор""")
      dynMetaBuilder.add("idCatalogHL", classOf[String], """Каталог""")
      onRefreshExtendMeta(dynMetaBuilder)
      val headlineTypeMap = getObjectAttrSetting.map(kv => kv._1 -> kv._2.idHeadlineType)
      res.extend(dynMetaBuilder.build()).foreach((rop, builder) => {
        val dynamicInfo = getDynamicObjAttr(rop, builder)
        dynamicInfo.set("idPublisherHL", getRefHeadline(Lbr_PublisherApi(), rop.get(_.idPublisher), headlineTypeMap.getOrElse("idPublisher", None.nl)).get)
        dynamicInfo.set("idAuthorHL", getRefHeadline(Lbr_Author1Api(), rop.get(_.idAuthor), headlineTypeMap.getOrElse("idAuthor", None.nl)).get)
        dynamicInfo.set("idCatalogHL", getRefHeadline(Lbr_CatalogApi(), rop.get(_.idCatalog), headlineTypeMap.getOrElse("idCatalog", None.nl)).get)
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
  <attr name="sISBN" caption="ISBN" isVisible="true"/>
  <attr name="sCaption" caption="Наименование" isVisible="true"/>
  <attr name="idPublisher" caption="Издатель" isVisible="true"/>
  <attr name="idAuthor" caption="Автор" isVisible="true"/>
  <attr name="idCatalog" caption="Каталог" isVisible="true"/>
  <attr name="nYear" caption="Год издания" isVisible="true"/>
  <attr name="nColPage" caption="Кол-во страниц" isVisible="true"/>
  <attr name="sDesc" caption="Описание" isVisible="true"/>
  <attr name="bNotActive" caption="Не используется" isVisible="true"/>
  <attr name="dExpiryDate" caption="Дата окончания использования" isVisible="true"/>
</attributes>*/
