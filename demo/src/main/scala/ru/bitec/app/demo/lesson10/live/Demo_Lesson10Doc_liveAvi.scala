package ru.bitec.app.demo.lesson10.live

import ru.bitec.app.gtk.gl._
import ru.bitec.gtk.core.AvmFile
import ru.bitec.app.gtk.gl.Recs
import ru.bitec.app.gtk.gl.avi.{Oper, Setter}

object Demo_Lesson10Doc_liveAvi extends Demo_Lesson10Doc_liveAvi

@AvmFile(name = "Demo_Lesson10Doc_live.avm.xml")
class Demo_Lesson10Doc_liveAvi extends Demo_Lesson10Doc_liveDvi {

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
    @Oper(active = true)
    override def extraOperations(): Unit = super.extraOperations()

    @Oper(caption = "Интерактивная операция", order = 10, headOperation = "extraOperations")
    def operInter(): Unit = {

    }

    @Oper(caption = "Операция в группе чтения", order = 20, headOperation = "extraOperations")
    def operRead(): Unit = {

    }

    @Oper(caption = "Операция в отдельном элементе", order = 30, headOperation = "extraOperations")
    def operItem(): Unit = {

    }

    @Oper(caption = "Операция с объектной привилегией", order = 40, headOperation = "extraOperations")
    def operObjPriv(): Unit = {

    }
  }

  trait Card extends Default with super.Card

  trait Lookup extends Default with super.Lookup

  trait Card_ObjectAttr extends super.Default with super.Card_ObjectAttr

}