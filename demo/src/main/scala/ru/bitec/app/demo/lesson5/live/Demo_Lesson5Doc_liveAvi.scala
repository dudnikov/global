package ru.bitec.app.demo.lesson5.live

import ru.bitec.gtk.core.AvmFile

object Demo_Lesson5Doc_liveAvi extends Demo_Lesson5Doc_liveAvi

@AvmFile(name = "Demo_Lesson5Doc_live.avm.xml")
class Demo_Lesson5Doc_liveAvi extends Demo_Lesson5Doc_liveDvi {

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

  trait List extends Default with super.List

  trait Card extends Default with super.Card {
    override def saveForm(): Unit = {
      super.saveForm()
      selection.refreshItem()
    }
  }

  trait Lookup extends Default with super.Lookup

  trait Card_ObjectAttr extends super.Default with super.Card_ObjectAttr

}