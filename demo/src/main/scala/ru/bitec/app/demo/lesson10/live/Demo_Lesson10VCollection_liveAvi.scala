package ru.bitec.app.demo.lesson10.live

import ru.bitec.app.gtk.gl._
import ru.bitec.gtk.core.AvmFile
import ru.bitec.app.gtk.gl.Recs
import ru.bitec.app.gtk.gl.avi.{Oper, Setter}

object Demo_Lesson10VCollection_liveAvi extends Demo_Lesson10VCollection_liveAvi

@AvmFile(name = "Demo_Lesson10VCollection_live.avm.xml")
class Demo_Lesson10VCollection_liveAvi extends Demo_Lesson10VCollection_liveDvi {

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

  def list_gidSrc(): List_gidSrc = {
    new List_gidSrc {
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

  trait List_gidSrc extends Default with super.List_gidSrc

  trait Card_ObjectAttr extends super.Default with super.Card_ObjectAttr

}