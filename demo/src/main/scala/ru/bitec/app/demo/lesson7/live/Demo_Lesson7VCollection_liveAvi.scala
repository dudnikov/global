package ru.bitec.app.demo.lesson7.live

import ru.bitec.app.gtk.gl._
import ru.bitec.gtk.core.AvmFile
import ru.bitec.app.gtk.gl.Recs
import ru.bitec.app.gtk.gl.avi.{Oper, Setter}
import ru.bitec.app.gtk.gl.lookupresult.LookupResult

object Demo_Lesson7VCollection_liveAvi extends Demo_Lesson7VCollection_liveAvi

@AvmFile(name = "Demo_Lesson7VCollection_live.avm.xml")
class Demo_Lesson7VCollection_liveAvi extends Demo_Lesson7VCollection_liveDvi {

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

  trait Default extends super.Default

  trait List extends Default with super.List

  trait Card extends Default with super.Card

  trait Lookup extends Default with super.Lookup

  trait List_Master extends Default with super.List_Master

  trait List_gidSrc extends Default with super.List_gidSrc{

    override protected def onRefresh: Recs = {
      val svCommentFlt = getVar("flt_sComment").asNString.lower
      Demo_Lesson7VCollection_liveApi().refreshByParent(getGidMaster)
        .filter(r => {
          svCommentFlt.isNullOrEmpty || r.get(_.sComment).lower.contains(svCommentFlt)
        })
    }

    override def insert(): Unit = {
      val gidvMaster = getGidMaster
      val data = Demo_Lesson7Reference_liveAvi.defList.newForm()
        .params(Map("sTest" -> "Значение тестового параметра"))
        .results("id" :: Nil).useMultiSelect.openLookup()
      data.getLookupResult match {
        case LookupResult.ok =>
          for (i <- 1 to data.size) {
            val idvRef = data.getData(i, 0).asNLong
            thisApi().register(gidvMaster, idvRef)
          }
          selection.refresh()
        case _ =>
      }
    }

    @Oper(caption = "Редактировать/не редактировать",
          order = 30,
          imageIndex = 5)
    def switchEditMode(): Unit = {
      selection.isEditable = !selection.isEditable
    }

  }

  trait Card_ObjectAttr extends super.Default with super.Card_ObjectAttr

}