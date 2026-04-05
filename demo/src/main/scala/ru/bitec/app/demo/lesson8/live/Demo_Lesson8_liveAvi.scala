package ru.bitec.app.demo.lesson8.live

import ru.bitec.gtk.core.AvmFile

object Demo_Lesson8_liveAvi extends Demo_Lesson8_liveAvi

@AvmFile(name = "Demo_Lesson8_live.avm.xml")
class Demo_Lesson8_liveAvi extends Demo_Lesson8_liveDvi {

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
        ("00520272079", "СТАЛЬ ЛИСТ.Г/КАТ.УГЛЕР.ОБРЕЗ.КРОМКА 5.0Х1600Х6000", "Т.Т.ГОСТ14637-89"),
        ("00556367469", "СТАЛЬ ЛИСТ.Г/КАТ.УГЛЕР.ОБРЕЗ.КРОМКА 1.8Х1000Х2000", "Т.Т.ГОСТ16523-97"),
        ("00698610119", "СТАЛЬ ТОЛСТОЛИСТ.ЖАРОСТ.ОБР.КРОМ.ГР.М2Б. 12Х1600Х6000 КОРРОЗИОННОСТОЙК.", "Т.Т.ГОСТ7350-77"),
        ("9565102108", "Болт стальной М14 L=80", "956-510.00-021-08"),
        ("9565102110", "Болт стальной М14 L=88", "956-510.00-021-10"),
        ("9565102129", "Болт стальной М20 L=105", "956-510.00-021-29"),
        ("9565102126", "Болт стальной М20 L=95", "956-510.00-021-26")
      )

      data.foreach { case (code, caption, description) =>
        //регистрация записи
        val rop = thisApi().getByMnemoCode(code).getOrElse {
          val rop = thisApi().insert()
          thisApi().setsCode(rop, code)
          rop
        }

        thisApi().setsCaption(rop, caption)
        thisApi().setsDescription(rop, description)
      }

      selection.refresh()
    }

    @Oper(active = true)
    override def extraOperations(): Unit = super.extraOperations()
  }

  trait Card extends Default with super.Card

  trait Lookup extends Default with super.Lookup

  trait Card_ObjectAttr extends super.Default with super.Card_ObjectAttr

}