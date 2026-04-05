package ru.bitec.app.lbr

import ru.bitec.app.gtk.gl._
import ru.bitec.gtk.core.AvmFile
import ru.bitec.app.gtk.gl.Recs
import ru.bitec.app.gtk.gl.avi.{Oper, Setter}
import ru.bitec.app.gtk.Lang._

object Lbr_BookAvi extends Lbr_BookAvi

@AvmFile(name = "Lbr_Book.avm.xml")
class Lbr_BookAvi extends Lbr_BookDvi {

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

  def ListByCatalog(): ListByCatalog = {
    new ListByCatalog {
      override def meta = this
    }
  }

  trait Default extends super.Default

  trait List extends Default with super.List

  trait Card extends Default with super.Card

  trait Lookup extends Default with super.Lookup

  trait Card_ObjectAttr extends super.Default with super.Card_ObjectAttr

  trait ListByCatalog extends Default {
    override protected def onRefresh: Recs = {
      selection.addDependency(name="super$id")
      val idvCatalog = getVar(name = "super$id").asNLong
      thisApi().refreshByCatalog(idpCatalog = idvCatalog)
    }

    @Oper(active = false)
    override def insert(): Unit = super.insert()

    @Oper(active = false)
    override def delete(): Unit = super.delete()

    @Oper(active = false)
    override def uniFilter(): Unit = super.uniFilter()
  }

}