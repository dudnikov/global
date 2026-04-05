package ru.bitec.app.demo.lesson5

import ru.bitec.app.gtk.gl.Recs
import ru.bitec.app.gtk.gl.selection.SetterEvent
import ru.bitec.gtk.core.AvmFile

object Demo_Lesson5DocDetAvi extends Demo_Lesson5DocDetAvi

@AvmFile(name = "Demo_Lesson5DocDet.avm.xml")
class Demo_Lesson5DocDetAvi extends Demo_Lesson5DocDetDvi {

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

  def list_Master(): List_Master = {
    new List_Master {
      override def meta = this
    }
  }

  def list_idDoc(): List_idDoc = {
    new List_idDoc {
      override def meta = this
    }
  }

  def card_ObjectAttr(): Card_ObjectAttr = {
    new Card_ObjectAttr {
      override def meta = this
    }
  }

  trait Default extends super.Default

  trait List extends Default with super.List

  trait Card extends Default with super.Card

  trait Lookup extends Default with super.Lookup

  trait List_Master extends Default with super.List_Master

  trait List_idDoc extends Default with super.List_idDoc {
    //noDel
    @Setter(refreshAfter = true)
    override def setnMass(event: SetterEvent): Unit = {
      super.setnMass(event)
      selection.master.refreshItem()
    }

    //noDel
    override def setnQty(event: SetterEvent): Unit = {
      super.setnQty(event)
      selection.refreshItem()
      selection.master.refreshItem()
    }

    //noDel
    override def setnWeight(event: SetterEvent): Unit = {
      super.setnWeight(event)
      selection.refreshItem()
      selection.master.refreshItem()
    }
    //noDel
    override def delete(): Unit = {
      super.delete()
      selection.master.refreshItem()
    }
    //noDel
    override def onRefresh: Recs = {
      thisApi().refreshByParent(getIdMaster).toList.sortBy(_.get(_.nRow))
    }

    override def checkWorkability(): Unit = {
      super.checkWorkability()
      val bvRO = getVar("super$idStateMC").asNNumber.isDistinct(100.nn)
      selection.attrs().foreach(_.isReadOnly = bvRO)
      selection.opers().setEnabled("Insert", getIdMaster.isNotNull && !bvRO)
      selection.opers("delete").isEnabled = !bvRO && getVar("id").asNLong.isNotNull
    }
  }

  trait Card_ObjectAttr extends super.Default with super.Card_ObjectAttr

}