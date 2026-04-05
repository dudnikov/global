package ru.bitec.app.demo.lesson8.thymeleaf

import ru.bitec.app.btk.Btk_CommonOperLib
import ru.bitec.app.btk.gl.CustomAvi
import ru.bitec.gtk.core.AvmFile

object Demo_Lesson8ThymeleafTemplateAvi extends Demo_Lesson8ThymeleafTemplateAvi

@AvmFile(name = "Demo_Lesson8ThymeleafTemplate.avm.xml")
class Demo_Lesson8ThymeleafTemplateAvi extends CustomAvi {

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


  trait Default extends super.Default

  trait List extends Default with super.List

  trait Card extends Default with super.Card

  trait Lookup extends Default with super.Lookup


}