package ru.bitec.app.demo.lesson6

import ru.bitec.app.gtk.gl._
import ru.bitec.gtk.core.AvmFile
import ru.bitec.app.gtk.gl.Recs
import ru.bitec.app.gtk.gl.avi.{Oper, Setter}

object Demo_Lesson6_liveAvi extends Demo_Lesson6_liveAvi

@AvmFile(name = "Demo_Lesson6_live.avm.xml")
class Demo_Lesson6_liveAvi extends Demo_Lesson6_liveDvi {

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
    //noDel
    @Oper(caption = "Сгенерировать записи", order = 10, imageIndex = 23, headOperation = "insert")
    def generateData(): Unit = {
      val data = List(
        ("001", "Понедельник"),
        ("002", "Вторник"),
        ("003", "Среда"),
        ("004", "Четверг"),
        ("005", "Пятница"),
        ("006", "Суббота"),
        ("007", "Воскресение"),
      )

      data.foreach { case (code, caption) =>
        //регистрация записи
        val rop = thisApi().getByMnemoCode(code).getOrElse {
          val rop = thisApi().insert()
          thisApi().setsCode(rop, code)
          rop
        }

        thisApi().setsCaption(rop, caption)
      }

      selection.refresh()
    }
  }

  trait Card extends Default with super.Card

  trait Lookup extends Default with super.Lookup

  trait Card_ObjectAttr extends super.Default with super.Card_ObjectAttr

}