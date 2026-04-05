package ru.bitec.app.demo.lesson6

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
import ru.bitec.app.btk.{Btk_GroupApi, Btk_GroupAvi, Btk_GroupLib, Btk_ObjectGroupApi, Btk_ClassApi}
import ru.bitec.app.gtk.meta.entity.pojo.GroupTypes
import ru.bitec.app.gtk.meta.entity.pojo.OpenCardTypes
import ru.bitec.app.gtk.gl.selection.editingtype.EditingType
import ru.bitec.app.btk.Btk_GroupObjectAttrLib
import ru.bitec.app.gtk.eclipse.navigation.SRop
import ru.bitec.app.btk.Btk_AttributeApi
import ru.bitec.app.btk.Btk_ObjectPkg
import ru.bitec.app.btk.Btk_CommonOperLib


trait Demo_Lesson6Dvi extends ReferenceAvi with Btk_GroupObjectAttrLib {
  
  override def thisApi()(implicit session: Session): Demo_Lesson6Api = Demo_Lesson6Api()(session)
  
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
    ,t.bNotActive  
    ,t.dExpiryDate  
    FROM Demo_Lesson6 t
    """
    }
    
        @Oper
        override protected def onRefresh: Recs = {
          prepareSelectStatement("&GroupMacros and &DefFltReferenceMacro")
        }
    
    override protected def onRefreshItem: Recs = {
      Demo_Lesson6Api().load(getVar(getPKFieldName).asNLong)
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
    
    @Oper
    override protected def onInsertItem(): Unit = {
      super.onInsertItem()
      if (getSelfVar(Btk_GroupAvi.isRegisterGroupOnInsert).asNNumber.nvl(1.nn) === 1.nn) {
        var idvGroupRoot = getVar(Btk_GroupAvi.IdRoot).asNLong
        val entityMeta = thisApi().entityMeta
        val bvMultiGroup = if (entityMeta.getGroupType eq GroupTypes.Multi) 1.nn else 0.nn
        var idvGroup = getVar(Btk_GroupAvi.IdGroup).asNLong
        if (idvGroup.nvl(0) === 0) {
          idvGroup = idvGroupRoot
        }
        Btk_ObjectGroupApi().register(thisRop(), idvGroup, bvMultiGroup, 1.nn)
      }
    }
    
    
    override protected def beforeFirstOpen(): Unit = {
      // Признак наличия группировки класса
      addVar("bEnableGrouping#", 1, FieldType.ftFloat)
    
      // Корень группировки может быть предан извне.
      if (!selfVarExists(Btk_GroupAvi.IdRoot)) {
        val idvRoot = Btk_ClassApi().load(thisApi().idClass).get(_.idGroupRoot)
        addVar(Btk_GroupAvi.IdRoot, idvRoot, FieldType.ftFloat)
      }
      if (!selfVarExists(Btk_GroupAvi.IdGroup) || (getSelfVar(Btk_GroupAvi.IdGroup).isNull)) {
        addVar(Btk_GroupAvi.IdGroup, 0, FieldType.ftFloat)
        addVar(Btk_GroupAvi.IsGroupingEnabled, 0, FieldType.ftFloat)
      } else if (nvl(getVar(Btk_GroupAvi.IdGroup).asNLong, 0.nl) !== 0) {
        addVar(Btk_GroupAvi.IsGroupingEnabled, 1, FieldType.ftFloat)
      }
    
      if (!selfVarExists(Btk_GroupAvi.IsRefreshByGroup)) {
        addVar(Btk_GroupAvi.IsRefreshByGroup, 0, FieldType.ftFloat)
      }
      super.beforeFirstOpen()
    }
    
    @Oper(active = true)
    override def showGroups(): Unit = {super.showGroups()}
    @Oper(active = true)
    override def groupsFavoritesDelim(): Unit = {super.groupsFavoritesDelim()}
    @Oper(active = true)
    override def groupsAddToFavorites(): Unit = {super.groupsAddToFavorites()}
    @Oper(active = true)
    override def groupsDeleteFromFavorites(): Unit = {super.groupsDeleteFromFavorites()}
    
    @Oper(active = true)
    override def editGroups(): Unit = {super.editGroups()}
    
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
      Demo_Lesson6Api().refresh(getVar(CardRep.IdItemSharp).asNLong)
    }
           
    @Oper(active = true)
    override def copyObjectCard(): Unit = {
      val vFrom = getVar(CardRep.IdItemSharp).asNLong
      Btk_GroupLib().forNoRegisterGroupOnInsert{
        opers().exec("onInsertItem")
      }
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
      from Demo_Lesson6 t
      where coalesce(t.bNotActive, 0) = 0
     order by upper(t.sHeadLine_dz)
     """
    }
            
  }
  
  trait Card_ObjectAttr extends Default with super.Card_GroupObjectAttr {
    
    override def thisRop(): SRop[JLong, Demo_Lesson6Aro] = {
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
  <attr name="bNotActive" caption="Не используется" isVisible="true"/>
  <attr name="dExpiryDate" caption="Дата окончания использования" isVisible="true"/>
</attributes>*/
