package ru.bitec.app.lbr

import ru.bitec.app.gtk.gl._
import ru.bitec.gtk.core.AvmFile
import ru.bitec.app.gtk.gl.Recs
import ru.bitec.app.gtk.gl.avi.{Oper, Setter}
import ru.bitec.app.gtk.Lang._

object Lbr_CatalogAvi extends Lbr_CatalogAvi

@AvmFile(name = "Lbr_Catalog.avm.xml")
class Lbr_CatalogAvi extends Lbr_CatalogDvi {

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

  def tree(): Tree = {
    new Tree {
      override def meta = this
    }
  }

  override def defList: DefaultRep = tree()
         
  trait Default extends super.Default

  trait List extends Default with super.List

  trait Card extends Default with super.Card

  trait Lookup extends Default with super.Lookup

  trait Card_ObjectAttr extends super.Default with super.Card_ObjectAttr

  trait Tree extends Default with super.Tree

}