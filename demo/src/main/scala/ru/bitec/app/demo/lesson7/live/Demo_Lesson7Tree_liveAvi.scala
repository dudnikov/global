package ru.bitec.app.demo.lesson7.live

import ru.bitec.app.gtk.gl._
import ru.bitec.gtk.core.AvmFile
import ru.bitec.app.gtk.gl.Recs
import ru.bitec.app.gtk.gl.avi.{Oper, Setter}

object Demo_Lesson7Tree_liveAvi extends Demo_Lesson7Tree_liveAvi

@AvmFile(name = "Demo_Lesson7Tree_live.avm.xml")
class Demo_Lesson7Tree_liveAvi extends Demo_Lesson7Tree_liveDvi {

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

  trait Tree extends Default with super.Tree {


    @Oper(caption = "Показать кол-во справочников (рекурсия)",
      order = 20,
      imageIndex = 23
    )
    def showRefRecursion(): Unit = {
      val idv = A.id.asNLong
      val nvCount =
        ASQL"""
              with recursive tree as (
                select
                t.id
                from #${thisApi().tableName} t
                where t.id = $idv
                union
                select
                t.id
                from #${thisApi().tableName} t
                join tree tt on t.idParent = tt.id
              )
              select
              count(*) as nCount
              from tree t
              join #${Demo_Lesson7Reference_liveApi().tableName} r on r.idTree = t.id
            """.as(nNumber(1).singleOpt).nn
      dialogs.showMessage(s"В ветке $nvCount спраочников")
    }

    @Oper(caption = "Показать кол-во справочников (денормализация)",
      order = 30,
      imageIndex = 31
    )
    def showRefDenorm(): Unit = {
      val idv = A.id.asNLong
      val nvCount =
        ASQL"""
            select
            count(*)
            from Demo_Lesson7TreeDenorm_live t
            join #${Demo_Lesson7Reference_liveApi().tableName} r on r.idTree = t.idChild
            where t.idParent = $idv
          """.as(nNumber(1).singleOpt).nn
      dialogs.showMessage(s"В ветке $nvCount справочников")
    }

    override protected def selectStatement: JClob = {
      s"""SELECT
          t.id
          ,t.idClass
          ,t.gid
          ,t.sCode
          ,t.sCaption
          ,t.sDescription
          ,t.idParent
          ,t1.sHeadLine_dz as idParentHL
          ,t.bNotActive
          ,t.dExpiryDate
          ,(select
                  count(*)
                  from ${Demo_Lesson7TreeDenorm_liveApi().tableName} d
                  join ${Demo_Lesson7Reference_liveApi().tableName} r on r.idTree = d.idChild
                  where d.idParent = t.id) as nRef
          FROM Demo_Lesson7Tree_live t
            LEFT JOIN  Demo_Lesson7Tree_live t1 on t.idParent = t1.id
          """
    }

  }

}