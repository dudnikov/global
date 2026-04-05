package ru.bitec.app.demo.lesson7.live

import ru.bitec.app.gtk.gl._
import ru.bitec.gtk.core.AvmFile
import ru.bitec.app.gtk.gl.Recs
import ru.bitec.app.gtk.gl.avi.{Oper, Setter}

object Demo_Lesson7Reference_liveAvi extends Demo_Lesson7Reference_liveAvi

@AvmFile(name = "Demo_Lesson7Reference_live.avm.xml")
class Demo_Lesson7Reference_liveAvi extends Demo_Lesson7Reference_liveDvi {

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

    override def allowEdit(): Unit = super.allowEdit()

  }

  trait Card extends Default with super.Card

  trait Lookup extends Default with super.Lookup

  trait Card_ObjectAttr extends super.Default with super.Card_ObjectAttr

}