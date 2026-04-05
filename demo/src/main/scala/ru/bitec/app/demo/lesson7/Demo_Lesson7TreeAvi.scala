package ru.bitec.app.demo.lesson7

import ru.bitec.app.btk.Btk_CommonOperLib
import ru.bitec.app.gtk.gl._
import ru.bitec.gtk.core.AvmFile
import ru.bitec.app.gtk.gl.Recs
import ru.bitec.app.gtk.gl.avi.{Oper, Setter}
import ru.bitec.app.gtk.gl.selection.editingtype.EditingType

object Demo_Lesson7TreeAvi extends Demo_Lesson7TreeAvi

@AvmFile(name = "Demo_Lesson7Tree.avm.xml")
class Demo_Lesson7TreeAvi extends Demo_Lesson7TreeDvi {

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
         
  trait Default extends super.Default {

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
              join #${Demo_Lesson7ReferenceApi().tableName} r on r.idTree = t.id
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
            from #${Demo_Lesson7TreeDenormApi().tableName} t
            join #${Demo_Lesson7ReferenceApi().tableName} r on r.idTree = t.idChild
            where t.idParent = $idv
          """.as(nNumber(1).singleOpt).nn
      dialogs.showMessage(s"В ветке $nvCount спраочников")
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
                  from ${Demo_Lesson7TreeDenormApi().tableName} d
                  join ${Demo_Lesson7ReferenceApi().tableName} r on r.idTree = d.idChild
                  where d.idParent = t.id) as nCount
            FROM Demo_Lesson7Tree t
            LEFT JOIN  Demo_Lesson7Tree t1 on t.idParent = t1.id
            """
    }

    override protected def onRefreshExt: JClob = {
      s"""with t as ( select
             :id as id
            ,:idParent as idParent
          )
          SELECT
             t.id
            ,t1.sHeadLine_dz as idParentHL
            ,(select
                  count(*)
                  from ${Demo_Lesson7TreeDenormApi().tableName} d
                  join ${Demo_Lesson7ReferenceApi().tableName} r on r.idTree = d.idChild
                  where d.idParent = t.id) as nCount
          FROM t
            LEFT JOIN  Demo_Lesson7Tree t1 on t.idParent = t1.id
    """
    }

  }

  trait List extends Default with super.List

  trait Card extends Default with super.Card {

    @Oper(caption = "Добавить справочник",
          order = 30,
          imageIndex = 37)
    def addRef(): Unit = {
      Btk_CommonOperLib().cardEdit(
        gid = None.ng,
        defRep = Demo_Lesson7ReferenceAvi.defCard,
        params = Map(
          CardRep.EditingType -> EditingType.insert,
          Demo_Lesson7ReferenceAvi.sTreeAttr -> A.id.asNLong
        )
      )
    }

  }

  trait Lookup extends Default with super.Lookup

  trait Card_ObjectAttr extends super.Default with super.Card_ObjectAttr

  trait Tree extends Default with super.Tree

}