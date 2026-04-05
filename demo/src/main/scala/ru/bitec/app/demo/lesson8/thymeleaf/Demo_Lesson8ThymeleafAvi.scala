package ru.bitec.app.demo.lesson8.thymeleaf

import ru.bitec.app.btk.Btk_CommonOperLib
import ru.bitec.gtk.core.AvmFile

object Demo_Lesson8ThymeleafAvi extends Demo_Lesson8ThymeleafAvi

@AvmFile(name = "Demo_Lesson8Thymeleaf.avm.xml")
class Demo_Lesson8ThymeleafAvi extends Demo_Lesson8ThymeleafDvi {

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

  def cardInclude(): CardInclude = {
    new CardInclude {
      override def meta = this
    }
  }

  def cardIncludeOther(): CardIncludeOther = {
    new CardIncludeOther {
      override def meta = this
    }
  }

  def cardIncludeBlock(): CardIncludeBlock = {
    new CardIncludeBlock {
      override def meta = this
    }
  }


  trait Default extends super.Default

  trait List extends Default with super.List {
    @Oper(caption = "Открыть в карточке (CardInclude)", order = 10, imageIndex = 18, headOperation = "cardEdit")
    def cardEditInclude(): Unit = {
      Btk_CommonOperLib().cardEdit(thisRop().gid, cardInclude())
    }

    @Oper(caption = "Открыть в карточке (CardIncludeOther)", order = 20, imageIndex = 18, headOperation = "cardEdit")
    def cardEditIncludeOther(): Unit = {
      Btk_CommonOperLib().cardEdit(thisRop().gid, cardIncludeOther())
    }

    @Oper(caption = "Открыть в карточке (CardIncludeBlock)", order = 30, imageIndex = 18, headOperation = "cardEdit")
    def cardEditIncludeBlock(): Unit = {
      Btk_CommonOperLib().cardEdit(thisRop().gid, cardIncludeBlock())
    }
  }

  trait Card extends Default with super.Card

  trait CardInclude extends Card

  trait CardIncludeOther extends Card

  trait CardIncludeBlock extends Card {
    override def onRefreshExt: JClob = {
      s"""with t as ( select
       :id as id
    )
    SELECT
       t.id
       ,1 as nNum
       ,1 as bBool
       ,'test' as sString
    FROM t
    """
    }
  }

  trait Lookup extends Default with super.Lookup

  trait Card_ObjectAttr extends super.Default with super.Card_ObjectAttr

}