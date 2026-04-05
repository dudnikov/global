package ru.bitec.app.demo.lesson8

import ru.bitec.app.btk.flt.condition.FltCondition
import ru.bitec.app.btk.flt.selected.attribute.FltAttributeCompareKind
import ru.bitec.app.btk.{Btk_ClassAvi, Btk_FileLib, Btk_FileStorageApi, Btk_LogApi}
import ru.bitec.app.gtk.exception.AppException
import ru.bitec.gtk.core.AvmFile

import java.nio.charset.Charset
import java.nio.file.Files

object Demo_Lesson8Avi extends Demo_Lesson8Avi

@AvmFile(name = "Demo_Lesson8.avm.xml")
class Demo_Lesson8Avi extends Demo_Lesson8Dvi {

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

    @Oper(caption = "Открыть инфо-панель", order = 10, headOperation = "extraOperations")
    def infoPanel(): Unit = {

      application.infoLog.clear()
      application.infoLog.info("Текст информации")
      application.infoLog.warn("Текст предупреждения")
      application.infoLog.error("Текст ошибки")

      showInfoLogPanel()
    }

    @Oper(caption = "Открыть инфо-панель с действиями в api", order = 15, headOperation = "extraOperations")
    def infoPanelApi(): Unit = {
      application.infoLog.clear()

      thisApi().infoPanel()

      showInfoLogPanel()
    }

    @Oper(caption = "Записать в Btk_Log", order = 20, headOperation = "extraOperations")
    def insToBtkLog(): Unit = {
      val rop = thisRop()
      Btk_LogApi().insertMsg("INFO", rop, s"Информаця по объекту gid = ${rop.gid}", "")
      Btk_LogApi().insertMsg("ERROR", rop, s"Ошибка по объекту gid = ${rop.gid}", "")
      Btk_LogApi().insertMsg("WARNING", rop, s"Предупреждение по объекту gid = ${rop.gid}", "")
    }

    @Oper(caption = "Записать в Btk_Log в автономной транзакции", order = 25, headOperation = "extraOperations")
    def insATToBtkLog(): Unit = {
      val rop = thisRop()
      Btk_LogApi().atInsertMsg("INFO", rop, s"Информаця по объекту gid = ${rop.gid}", "")
      Btk_LogApi().atInsertMsg("ERROR", rop, s"Ошибка по объекту gid = ${rop.gid}", "")
      Btk_LogApi().atInsertMsg("WARNING", rop, s"Предупреждение по объекту gid = ${rop.gid}", "")
    }

    @Oper(caption = "Вывод информации в консоль", order = 27, headOperation = "extraOperations")
    def addToLogger(): Unit = {
      _logger.info("Иформация передана в консоль")
      _logger.warn("Предупреждение передано в консоль")
      _logger.error("Ошибка передана в консоль")
    }

    @Oper(caption = "Открыть список классов с передачей параметров УФ", order = 30, headOperation = "extraOperations")
    def unifltParams(): Unit = {
      val fltCondition = FltCondition()
      fltCondition.withMainGroup { gr =>
        //классы, которые содержат в своем имени строку "bs"
        gr.addAttr("sName", "bs")

        //добавлем ограничение по коллекции состояний класса
        gr.withCollection("Btk_ClassState") { col =>
          //содержит состояние с наименованием "Формируется"
          col.addAttr("sCaption", "Формируется", FltAttributeCompareKind.equal)
        }
      }

      //открываем список классов с передачей условия
      Btk_ClassAvi.defList.newForm().params(Map("uniFilterCondition_dz" -> fltCondition)).openModal()
    }

    @Oper(caption = "Загрузить файл в хранилище", order = 40, headOperation = "extraOperations")
    def upLoadFile(): Unit = {
      val rop = thisRop()
      if (rop.get(_.idFile).isNotNull) {
        throw AppException("Файл уже загружен")
      }
      val idvFile = Btk_FileLib().uploadFile(Btk_FileStorageApi().idDefault, rop.gid)
      thisApi().setidFile(rop, idvFile)
      selection.refreshItem()
    }

    @Oper(caption = "Сохранить файл из хранилища", order = 50, headOperation = "extraOperations")
    def downLoadFile(): Unit = {
      val idvFile = thisRop().get(_.idFile)
      if (idvFile.isNull) {
        throw AppException("Нет загруженного файла")
      }
      Btk_FileLib().downloadFile(idvFile)
    }

    @Oper(caption = "Загрузить данные из файла", order = 60, headOperation = "extraOperations")
    def saveDataFromFile(): Unit = {
      files.uploadFilesToTemp(ur => {
        val svText = new String(Files.readAllBytes(ur.file.toPath), Charset.forName("windows-1251"))

        thisApi().setsDescription(thisRop(), svText)
        true
      })
      selection.refreshItem()
    }

    @Oper(caption = "Сохранить данные в файл", order = 70, headOperation = "extraOperations")
    def saveDataToFile(): Unit = {
      val svText = thisRop().get(_.sCaption)
      files.downloadBytes(svText.toString.getBytes("Windows-1251"), "Новый файл.txt")
    }
  }

  trait Card extends Default with super.Card

  trait Lookup extends Default with super.Lookup

  trait Card_ObjectAttr extends super.Default with super.Card_ObjectAttr

}