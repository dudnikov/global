package ru.bitec.app.demo.lesson4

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


trait Demo_Lesson4MixinDvi extends AppMixinAvi {
  
  override def thisApi()(implicit session: Session): Demo_Lesson4MixinApi = Demo_Lesson4MixinApi()(session)
  
  trait Default extends super.Default {
  
    override def thisRop() = thisApi().loadByGid(getSelfVar(DEntityAro.GidRef).asNGid)
    
    override protected def selectStatement: String = {
      s"""SELECT
    t.gidRef  
    ,t.sNumDoc  
    ,t.dDoc  
    ,t.idClass  
    FROM Demo_Lesson4Mixin t
    """
    }
    
    override protected def onRefreshItem: Recs = {
      Demo_Lesson4MixinApi().loadByGid(getVar(getGPKFieldName).asNGid)
    }
           
    override protected def onRefreshExt: String = {
      s"""with t as ( select 
       :gidRef/*@NString*/ as gidRef
    )
    SELECT
       t.gidRef
    FROM t
    """
    }
    
    override protected def afterEdit(): Unit = {
      thisApi().afterEdit(thisRop())
      super.afterEdit()
    }
             
    @Setter
    def setsNumDoc(event: SetterEvent):Unit = {
      processBasicEvent(event, {
        thisApi().setsNumDoc(thisRop(), event.attr.asString)
      })
    }
                  
    @Setter
    def setdDoc(event: SetterEvent):Unit = {
      processBasicEvent(event, {
        thisApi().setdDoc(thisRop(), event.attr.asJDate)
      })
    }
                  
    @Setter
    def setidClass(event: SetterEvent):Unit = {
      processBasicEvent(event, {
        thisApi().setidClass(thisRop(), event.attr.asJLong)
      })
    }
                  
    object A extends super.A {
      def gidRef: Attr = attrs("gidRef")
      def sNumDoc: Attr = attrs("sNumDoc")
      def dDoc: Attr = attrs("dDoc")
      def idClass: Attr = attrs("idClass")
    }
    
  }
  
  trait List extends Default with super.List {
  }
  
  trait Card extends Default with super.Card {
    
    override protected def onRefresh: Recs = {
      Demo_Lesson4MixinApi().loadByGid(getVar(CardRep.IdItemSharp).asNGid)
    }
           
  }
  
  trait Lookup extends Default with super.Lookup {
    
    import ru.bitec.app.gtk.gl.{FlushBefore, FlushBeforeMode}
    
    @FlushBefore(mode = FlushBeforeMode.Disabled)
    override protected def onRefresh: Recs = {
      s"""SELECT
        t.gidRef
        ,t.sHeadLine_dz as sHeadLine
        ,t.sMnemoCode_dz as sMnemoCode
        ,coalesce(t.sMnemoCode_dz, '') || ' ' || coalesce(t.sHeadLine_dz, '') as sMnemoCodeHeadLine
      from Demo_Lesson4Mixin t
     order by upper(t.sHeadLine_dz)
     """
    }
            
  }
  
}



/*<attributes>
  <attr name="gidRef" caption="" isVisible="false"/>
  <attr name="sNumDoc" caption="№" isVisible="true"/>
  <attr name="dDoc" caption="Дата документа" isVisible="true"/>
  <attr name="idClass" caption="Идентификатор класса" isVisible="false"/>
</attributes>*/
