package ru.bitec.app.demo.lesson3

import ru.bitec.app.gtk.gl._
import ru.bitec.gtk.core.AvmFile
import ru.bitec.app.gtk.gl.Recs
import ru.bitec.app.gtk.gl.avi.{Oper, Setter}

object Demo_Lesson3TreeAvi extends Demo_Lesson3TreeAvi

@AvmFile(name = "Demo_Lesson3Tree.avm.xml")
class Demo_Lesson3TreeAvi extends Demo_Lesson3TreeDvi with Demo_Lesson3AbsAvi {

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

  trait Card extends Default with super.Card with Hello

  trait Lookup extends Default with super.Lookup

  trait Card_ObjectAttr extends super.Default with super.Card_ObjectAttr

  trait Tree extends Default with super.Tree {

    @Oper(caption = "hello from tree",
          order = 100,
          imageIndex = 23)
    def hello(): Unit = {
      Demo_Lesson3Lib().throwHello()
    }

  }

}