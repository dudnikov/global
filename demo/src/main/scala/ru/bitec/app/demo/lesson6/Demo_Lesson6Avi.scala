package ru.bitec.app.demo.lesson6

import ru.bitec.app.btk.{Btk_ClassApi, Btk_ClassAvi, Btk_ObjectGroupApi, Btk_ObjectTypeApi, Btk_ObjectTypeAvi}
import ru.bitec.app.gtk.exception.AppException
import ru.bitec.app.gtk.gl._
import ru.bitec.gtk.core.AvmFile
import ru.bitec.app.gtk.gl.Recs
import ru.bitec.app.gtk.gl.avi.{Oper, Setter}
import ru.bitec.app.gtk.gl.lookupresult.LookupResult
import ru.bitec.app.gtk.gl.msgdlg.MsgDlg
import ru.bitec.app.gtk.gl.msgdlgbutton.MsgDlgButton
import ru.bitec.app.gtk.lang.{NLong, NString}
import ru.bitec.app.gtk.lang.json.JObject
import ru.bitec.app.gtk.lang.json.JValue.JArray

object Demo_Lesson6Avi extends Demo_Lesson6Avi

@AvmFile(name = "Demo_Lesson6.avm.xml")
class Demo_Lesson6Avi extends Demo_Lesson6Dvi {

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

      data.foreach{case (code, caption) =>
        //регистрация записи
        val rop = thisApi().getByMnemoCode(code).getOrElse{
          val rop = thisApi().insert()
          thisApi().setsCode(rop, code)
          rop
        }

        thisApi().setsCaption(rop, caption)
      }

      selection.refresh()
    }


    @Oper(active = true)
    override def extraOperations(): Unit = super.extraOperations()

    @Oper(caption = "Диалоги", order = 10, headOperation = "extraOperations")
    def dialog(): Unit = {

    }

    /**
     * Формирование информации о строке
     * @param sCode Код
     * @param sCaption Наименование
     */
    def buildRowInfo(sCode: NString, sCaption: NString): NString = {
      s"Код: $sCode Наименование: $sCaption"
    }

    @Oper(caption = "Вывести сообщение", order = 10, headOperation = "dialog")
    def showMsg(): Unit = {
      val sCode = getSelfVar("sCode").asNString
      val sCaption = A.sCaption.asNString

      val str = buildRowInfo(sCode, sCaption)

      dialogs.showMessage(str.get)
    }

    @Oper(caption = "Вывести сообщение с подтверждением", order = 20, headOperation = "dialog")
    def showMsgWithConfirm(): Unit = {
      dialogs.withConfirmation("Показать сообщение?") {
        showMsg()
      }
    }

    @Oper(caption = "Отобразить инфо", order = 30, headOperation = "dialog")
    def infoForm(): Unit = {
      dialogs.withInfoForm("Часики тикают") {
        Thread.sleep(5000)
      }
    }

    @Oper(caption = "Отобразить диалог с кнопками", order = 40, headOperation = "dialog")
    def buttonsDialog(): Unit = {
      dialogs.showMsgDialog(
        MsgDlg.error,
        "Великая ошибка! Что делать?",
        List(MsgDlgButton.yes, MsgDlgButton.no, MsgDlgButton.cancel, MsgDlgButton.restart),
        MsgDlgButton.restart
      ) match {
        case MsgDlgButton.yes =>
          dialogs.showMessage("Да")
        case MsgDlgButton.no =>
          dialogs.showMessage("Нет")
        case MsgDlgButton.cancel =>
          dialogs.showMessage("Отмена")
        case MsgDlgButton.restart =>
          throw AppException("Рестарт не возможен!")
      }


    }

    @Oper(caption = "Произвольные кнопки", order = 50, headOperation = "dialog")
    def customButtons(): Unit = {
      dialogs.showButtonsDialog(
        caption = "Диалог",
        text = "Снова ошибка, но не великая. Что делать?",
        colCount = 2,
        buttons = List(
          List("Добавить"), List("Создать новую"),
          List("Открыть список"), List("Отмена"),
          List("Сделать красиво", 24, false), List("Сделать прекрасно", 24, true)
        ),
        imageCollectionName = "ToolBarPrimary",
        focusButtonNumber = 2L
      ) match {
        case 0L =>
          dialogs.showMessage("Добавить")
        case 1L =>
          dialogs.showMessage("Создать новую")
        case 2L =>
          dialogs.showMessage("Открыть список")
        case 3L =>
          dialogs.showMessage("Отмена")
        case 4L =>
          dialogs.showMessage("Сделать красиво")
        case 5L =>
          application.close()
        case _ =>
      }
    }

    @Oper(caption = "Формы в режиме выбора", order = 20, headOperation = "extraOperations")
    def openLookup(): Unit = {

    }

    @Oper(caption = "Единичный выбор", order = 10, headOperation = "openLookup")
    def openLookupSingle(): Unit = {
      val res = Btk_ClassAvi.listForChoose().newForm().results(List("id", "sCaption")).openLookup()

      if (res.getLookupResult == LookupResult.ok) {
        val id = res.getData(1, 0).asNLong
        val sCaption = res.getData(1, 1).asNString

        dialogs.showMessage(s"""ИД "$id" Наименование "$sCaption"""")

      } else {
        dialogs.showMessage("Отмена выбора")
      }
    }

    @Oper(caption = "Множественный выбор", order = 20, headOperation = "openLookup")
    def openLookupMulti(): Unit = {
      val res = Btk_ObjectTypeAvi.listForChoose().newForm().results(List("id")).useMultiSelect.openLookup()

      if (res.getLookupResult == LookupResult.ok) {
        val stringBuilder = StringBuilder.newBuilder

        stringBuilder.append(s"Строк выборано: ${res.size}\n")


        for (i <- 1 to res.size) {
          val id = res.getData(i, 0).asNLong

          val ropOt = Btk_ObjectTypeApi().load(id)

          stringBuilder.append(s"""ИД "$id" Наименование "${ropOt.get(_.sCaption)}"\n""")
        }

        dialogs.showMessage(stringBuilder.result())

      } else {
        dialogs.showMessage("Отмена выбора")
      }
    }

    @Oper(caption = "Мультиселект", order = 30, headOperation = "extraOperations")
    def mSel(): Unit = {
      //цикл по выделенным строкам

      val builder = StringBuilder.newBuilder


      for (i <- 0 until selection.selectedRecordsCount()) {
        val sCode = selection.selectedValueByName("sCode", i).asInstanceOf[String].ns
        val sCaption = selection.selectedValueByName("sCaption", i).asInstanceOf[String].ns

        builder.append(buildRowInfo(sCode, sCaption))
        builder.append("\n")
      }

      dialogs.showMessage(builder.result())
    }


    @Oper(caption = "Зарегистрировать объект в корневой группе", order = 40, headOperation = "extraOperations")
    def regObjInRootGroup(): Unit = {
      for (i <- 0 until selection.selectedRecordsCount()) {
        val id = NLong.fromAny(selection.selectedValueByName("id", i).asInstanceOf[JLong])

        Btk_ObjectGroupApi().register(
          thisApi().load(id),
          Btk_ClassApi().load(thisApi().idClass).get(_.idGroupRoot),
          1.nn,
          1.nn
        )
      }
    }

    @Oper(caption = "Об. характеристики", order = 50, headOperation = "extraOperations")
    def objAttrs(): Unit = {
      val rop = thisRop()

      dialogs.showMessage(s"Класс через метод: ${thisApi().getAttrValue(rop, "idRefClass").asNLong}")


      val jObj = thisApi().parseObjAttrs(rop).asJObject

      jObj.foreach{jk =>
        dialogs.showMessage(s"${jk()}: ${jk.getJValue.toNString}")
      }
    }
  }

  trait Card extends Default with super.Card

  trait Lookup extends Default with super.Lookup

  trait Card_ObjectAttr extends super.Default with super.Card_ObjectAttr

}