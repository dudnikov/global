package ru.bitec.app.demo.lesson3

import ru.bitec.app.gtk.eclipse.query.OQuery
import ru.bitec.app.gtk.eclipse.rdb.index.TxIndex
import ru.bitec.app.gtk.exception.AppException
import ru.bitec.app.gtk.gl._
import ru.bitec.gtk.core.AvmFile
import ru.bitec.app.gtk.gl.Recs
import ru.bitec.app.gtk.gl.avi.{Oper, Setter, Visibilities}
import ru.bitec.app.gtk.gl.selection.SetterEvent

object Demo_Lesson3ReferenceAvi extends Demo_Lesson3ReferenceAvi

@AvmFile(name = "Demo_Lesson3Reference.avm.xml")
class Demo_Lesson3ReferenceAvi
  extends Demo_Lesson3ReferenceDvi
  with Demo_Lesson3AbsAvi {

  override def list(): List = {
    new List {
      override def meta = this
    }
  }

  override def card(): Card = {
    new Card {
      override def meta = this
    }
  }

  override def lookup(): Lookup = {
    new Lookup {
      override def meta = this
    }
  }

  def card_ObjectAttr(): Card_ObjectAttr = {
    new Card_ObjectAttr {
      override def meta = this
    }
  }

  def list_ByRef(): List_ByRef = {
    new List_ByRef {
      override def meta = this
    }
  }

  trait Default extends super.Default {

    override protected def selectStatement: JClob = {
      s"""SELECT
        t.id
        ,t.idClass
        ,t.gid
        ,t.sCode
        ,t.sCaption
        ,t.sDescription
        ,t.nAttr
        ,t.bAttr
        ,t.dAttr
        ,t.idRefAttr
        ,t1.sHeadLine_dz as idRefAttrHL
        ,t1.sMnemoCode_dz as idRefAttrMC
        ,t.bNotActive
        ,t.dExpiryDate
        ,case when coalesce(t.bAttr, 0) = 1
        then t.sCaption
        else t.sDescription
        end as sText
        FROM Demo_Lesson3Reference t
          LEFT JOIN  Demo_Lesson3RefClass t1 on t.idRefAttr = t1.id
        """
    }

    override protected def onRefreshExt: JClob = {
      s"""with t as ( select
           :id as id
          ,:idRefAttr as idRefAttr
          ,:bAttr/*@Number*/ as bAttr
          ,:sCaption/*@NString*/ as sCaption
          ,:sDescription/*@NString*/ as sDescription
        )
        SELECT
           t.id
          ,t1.sHeadLine_dz as idRefAttrHL
          ,t1.sMnemoCode_dz as idRefAttrMC
          ,case when coalesce(t.bAttr, 0) = 1
          then t.sCaption
          else t.sDescription
          end as sText
        FROM t
          LEFT JOIN  Demo_Lesson3RefClass t1 on t.idRefAttr = t1.id
        """
    }

  }

  trait List extends Default with super.List {

    @Oper(caption = "Hello, world!",
      order = 20,
      imageIndex = 23,
      visibleOnMainMenu = Visibilities.Invisible,
      visibleOnContextMenu = Visibilities.Visible,
      visibleOnToolbar = Visibilities.Visible)
    def helloWorld(): Unit = {
      throw AppException(s"Hello, ${getVar("sCaption").asNString}!")
    }

    @Oper(
      caption = "Сгенерировать данные",
      order = 10,
      imageIndex = 35,
      headOperation = "helloWorld"
    )
    def registerData(): Unit = {
      thisApi().registerData()
      selection.refresh()
    }

    @Oper(active = true)
    override def extraOperations(): Unit = super.extraOperations()

    @Oper(caption = "mergeItems",
          order = 10,
          imageIndex = 21,
      headOperation = "extraOperations"
    )
    def mergeItems(): Unit = {
      val ropav = new OQuery(Demo_Lesson3ReferenceAta.Type)
        .toList
      ropav.foreach(rop => {
        thisApi().setnAttr(rop, rop.get(_.nAttr) + 10.nn)
      })
      val ropavToMerge = ropav
        .filter(r => {
          r.get(_.nAttr).nvl(0.nn).get.intValue() % 2 == 0
        })
      selection.mergeItems(ropavToMerge, refreshExt = true)
    }

    @Oper(caption = "hello from ref",
      order = 100,
      imageIndex = 23,
      headOperation = "extraOperations")
    def hello(): Unit = {
      Demo_Lesson3Lib().throwHello()
    }

  }

  trait Card extends Default with super.Card with Hello{

    @Setter(refreshAfter = true)
    override def setnAttr(event: SetterEvent): Unit = {
      super.setnAttr(event)
      thisApi().setbAttr(thisRop(), 1.nn)
    }

    @Setter(refreshAfter = true)
    override def setbAttr(event: SetterEvent): Unit = super.setbAttr(event)

    @Setter(refreshAfter = true)
    override def setidRefAttr(event: SetterEvent): Unit = super.setidRefAttr(event)

    @Setter(refreshAfter = true)
    def setsText(event: SetterEvent): Unit = {
      val svText = event.attr.asNString
      val bvAttr = A.bAttr.asNNumber
      if(bvAttr.toBoolean){
        thisApi().setsCaption(thisRop(), svText)
      } else {
        thisApi().setsDescription(thisRop(), svText)
      }

    }

  }

  trait Lookup extends Default with super.Lookup

  trait Card_ObjectAttr extends super.Default with super.Card_ObjectAttr

  trait List_ByRef extends Default with List_RO {

    override protected def onRefresh: Recs = {
      val idvRefAttr = getVar("super$id").asNLong //selection.master.getVar("id").asNLong
      if(idvRefAttr.isNotNull){
        thisApi().idxidRefAttr.refreshByKey(idvRefAttr)
      } else
        Traversable[Demo_Lesson3ReferenceApi#ApiRop]()
    }

  }

}