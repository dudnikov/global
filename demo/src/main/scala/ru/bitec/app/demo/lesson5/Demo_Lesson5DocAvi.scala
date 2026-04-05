package ru.bitec.app.demo.lesson5

import ru.bitec.app.btk.Btk_FormSessionApi
import ru.bitec.app.gtk.gl.selection.SetterEvent
import ru.bitec.gtk.core.AvmFile

object Demo_Lesson5DocAvi extends Demo_Lesson5DocAvi

@AvmFile(name = "Demo_Lesson5Doc.avm.xml")
class Demo_Lesson5DocAvi extends Demo_Lesson5DocDvi {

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

  trait Default extends super.Default

  trait List extends Default with super.List {
    override def checkWorkability(): Unit = {
      super.checkWorkability()
      val bvRO = getVar("idStateMC").asNNumber.isDistinct(100.nn)
      selection.opers().setEnabled("Delete", selection.canDelete && !getVar("ID").isNull && !bvRO)
    }
  }

  trait Card extends Default with super.Card {

    //noDel
    override def saveForm(): Unit = {
      super.saveForm()
      selection.refreshItem()
    }

    override def setidState(event: SetterEvent): Unit = {
      super.setidState(event)
      //завершение транзакции
      session.commit()
      //снятие блокировки
      Btk_FormSessionApi().closeLockUnit()

      //необходимые действия
      //обновление карточки
      selection.refreshItem()
      //вызов checkWorkability в карточке
      selection.checkWorkability()
      //вызов checkWorkability в деталях
      selection.cwaDetails()
    }

    override def checkWorkability(): Unit = {
      super.checkWorkability()
      val avAttrsNotApply = List("NMASS", "IDSTATE", "IDSTATEHL", "BTRANS")
      val bvRO = thisRop().get(_.idStateMC).isDistinct(100.nn)
      selection.attrs().filterNot(f => avAttrsNotApply.contains(f.name.toUpperCase))
        .foreach(_.isReadOnly = bvRO)
    }
  }

  trait Lookup extends Default with super.Lookup

  trait Card_ObjectAttr extends super.Default with super.Card_ObjectAttr

}