package ru.bitec.app.demo.lesson7

import ru.bitec.app.gtk.gl._
import ru.bitec.gtk.core.AvmFile
import ru.bitec.app.gtk.gl.Recs
import ru.bitec.app.gtk.gl.avi.{Oper, Setter}
import ru.bitec.app.gtk.gl.selection.SetterEvent

object Demo_Lesson7ReferenceAvi extends Demo_Lesson7ReferenceAvi

@AvmFile(name = "Demo_Lesson7Reference.avm.xml")
class Demo_Lesson7ReferenceAvi extends Demo_Lesson7ReferenceDvi {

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

  val sTreeAttr: String = "idTree#"

  trait Default extends super.Default {

    @Setter
    def setFlt_idTreeHL(event: SetterEvent): Unit = {
      Demo_Lesson7TreeAvi.processIdHLEvent(
        event = event,
        getter = None.nl,
        setter = { id =>
          val svHL = Demo_Lesson7TreeApi().getHeadLine(id)
          setVar("flt_idTree", id)
          setVar("flt_idTreeHL", svHL)
        }
      )
      selection.refresh()
    }

  }

  trait List extends Default with super.List {

    override def insert_Params(): Map[String, Any] = {
      super.insert_Params() + (sTreeAttr -> thisApi().findByMnemoCode("1"))
    }

    @Oper(caption = "Корень клонируемой операции 1",
          order = 40,
          imageIndex = 139
    )
    def cloneRoot1(): Unit = {}

    @Oper(
      headOperation = "cloneRoot1",
      cloneQuery =
        """
          select
           t.sCaption as sCaption
           ,139 as nImageIndex
           ,'clone' || t.sCode as sName
           ,t.id as idTree
          from Demo_Lesson7Tree t
          where t.idParent is null
          order by t.sCode desc
          """
    )
    def сlone1(): Unit = {
      val idvTree = getVar("idTree").asNLong
      val idvCurRefId = selection.master.getVar("id").asNLong
      dialogs.showMessage(
        s"""Была выбрана операция с кодом дерева ${Demo_Lesson7TreeApi().getHeadLine(idvTree)}
           |Для записи справочника ${thisApi().getHeadLine(idvCurRefId)}
           |""".stripMargin)
    }

    def clone2(): Unit = {
      val idvTree = getVar("idTree").asNLong
      val idvCurRefId = selection.master.getVar("id").asNLong
      dialogs.showMessage(
        s"""Была выбрана операция с кодом дерева ${Demo_Lesson7TreeApi().getHeadLine(idvTree)}
           |Для записи справочника ${thisApi().getHeadLine(idvCurRefId)}
           |""".stripMargin)
    }

  }

  trait Card extends Default with super.Card {

    override protected def onInsertItem(): Unit = {
      super.onInsertItem()
      val idvTree = getSelfVar(sTreeAttr).asNLong
      if(idvTree.isNotNull){
        thisApi().setidTree(thisRop(), idvTree)
      }
    }

  }

  trait Lookup extends Default with super.Lookup

  trait Card_ObjectAttr extends super.Default with super.Card_ObjectAttr

}