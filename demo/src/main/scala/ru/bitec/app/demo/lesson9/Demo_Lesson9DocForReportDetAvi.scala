package ru.bitec.app.demo.lesson9

import ru.bitec.app.gtk.gl._
import ru.bitec.gtk.core.AvmFile
import ru.bitec.app.gtk.gl.Recs
import ru.bitec.app.gtk.gl.avi.{Oper, Setter}

object Demo_Lesson9DocForReportDetAvi extends Demo_Lesson9DocForReportDetAvi

@AvmFile(name = "Demo_Lesson9DocForReportDet.avm.xml")
class Demo_Lesson9DocForReportDetAvi extends Demo_Lesson9DocForReportDetDvi {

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

  trait List_idDoc extends Default with super.List_idDoc

  trait Card_ObjectAttr extends super.Default with super.Card_ObjectAttr

}