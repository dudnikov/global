package ru.bitec.app.demo.lesson10

import ru.bitec.app.btk.Btk_ClassApi
import ru.bitec.app.gtk.gl._
import ru.bitec.gtk.core.AvmFile
import ru.bitec.app.gtk.gl.Recs
import ru.bitec.app.gtk.gl.avi.{Oper, Setter}
import ru.bitec.app.gtk.lang.{NGid, NString}

object Demo_Lesson10VCollectionAvi extends Demo_Lesson10VCollectionAvi

@AvmFile(name = "Demo_Lesson10VCollection.avm.xml")
class Demo_Lesson10VCollectionAvi extends Demo_Lesson10VCollectionDvi {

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

  def list_ForChoose(): List_ForChoose = {
    new List_ForChoose {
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

  trait List_ForChoose extends List_gidSrc {
    override def getGidMaster: NGid = {
      getSelfVar("gid_dz").asNGid
    }

    override def acObject: NString = {
      Btk_ClassApi().getMnemoCode(getGidMaster.parseIdClass())
    }

    override def acObjectItem(isMaster: Boolean): NString = {
      s"$acObject\\Demo_Lesson10VCollectionAvi"
    }
  }

}