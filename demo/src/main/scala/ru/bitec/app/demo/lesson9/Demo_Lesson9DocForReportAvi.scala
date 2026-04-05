package ru.bitec.app.demo.lesson9

import ru.bitec.app.gtk.gl._
import ru.bitec.gtk.core.AvmFile
import ru.bitec.app.gtk.gl.Recs
import ru.bitec.app.gtk.gl.avi.{Oper, Setter}
import ru.bitec.app.gtk.gl.msgdlg.MsgDlg
import ru.bitec.app.gtk.gl.msgdlgbutton.MsgDlgButton
import ru.bitec.app.gtk.gl.selection.SetterEvent

object Demo_Lesson9DocForReportAvi extends Demo_Lesson9DocForReportAvi

@AvmFile(name = "Demo_Lesson9DocForReport.avm.xml")
class Demo_Lesson9DocForReportAvi extends Demo_Lesson9DocForReportDvi {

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

  trait Default extends super.Default {

    @Oper(active = true)
    override def eSign(): Unit = {
      super.eSign()
    }

    @Setter(refreshAfter = true)
    override def setidState(event: SetterEvent): Unit = {
      val needProceed =
        if (event.attr.asNLong === thisApi().idExecutedState && thisRop().get(_.nSum).isNull) {
          //если переводим в выполнено, а сумма не заполнена - уточняем у пользователя, стоит ли продолжать
          val svText = "Для документа не заполнена сумма, вы уверены, что хотите выполнить накладную?"
          dialogs.showMsgDialog(MsgDlg.confirmation, svText, List(MsgDlgButton.yes, MsgDlgButton.no)) match {
            case MsgDlgButton.yes => true
            case _ => false
          }
        } else
          true
      if (needProceed) {
        super.setidState(event)
        //т.к. редактируемость закладок завязана на состояние, то надо их обновлять
        session.commit()
        saveForm()
        selection.refreshItem()
        selection.cwaDetails()
      }
    }
  }

  trait List extends Default with super.List

  trait Card extends Default with super.Card

  trait Lookup extends Default with super.Lookup

  trait Card_ObjectAttr extends super.Default with super.Card_ObjectAttr

}