package ru.bitec.app.demo.lesson10.live

import ru.bitec.app.btk.{Btk_ClassApi, Btk_ClassStateApi, Btk_ObjectTypeApi, Btk_Pkg, Btk_StateChangeApi}
import ru.bitec.app.gtk.eclipse.api.ApiFactory

class Demo_Lesson10Doc_liveApi extends Demo_Lesson10Doc_liveDpi[Demo_Lesson10Doc_liveAro, Demo_Lesson10Doc_liveApi, Demo_Lesson10Doc_liveAta] {
  override protected def entityAta: Demo_Lesson10Doc_liveAta = Demo_Lesson10Doc_liveAta

  //nodel
  def dataInstall(): Unit = {
    session.commit()
    Btk_Pkg().setRWSharedUOWEditType()

    val ropClass = Btk_ClassApi().load(idClass)
    val idvOT = Btk_ObjectTypeApi().getRegisterBuilder()
      .setsCode(ropClass.get(_.sName))
      .setsCaption(ropClass.get(_.sCaption))
      .setsShortCaption(ropClass.get(_.sCaption))
      .setidRefClass(idClass)
      .setbIsDefault()
      .register()

    session.flush() //чтоб было начальное состояние

    Btk_ClassStateApi().register(
      idpMasterClass = idClass,
      spSystemName = "Forming",
      spCaption = "Формируется",
      bpStartState = 1.nn,
      npOrer = 100.nn)

    Btk_ClassStateApi().register(
      idpMasterClass = idClass,
      spSystemName = "Confirming",
      spCaption = "Согласуется",
      bpStartState = 0.nn,
      npOrer = 200.nn)

    Btk_ClassStateApi().register(
      idpMasterClass = idClass,
      spSystemName = "Confirmed",
      spCaption = "Утвержден",
      bpStartState = 0.nn,
      npOrer = 300.nn)

    session.flush()

    Btk_StateChangeApi().registerForObjectType(idvOT, List(
      "Forming" -> "Confirming",
      "Confirming" -> "Confirmed",
      "Confirmed" -> "Confirming",
      "Confirming" -> "Forming",
    ))
    session.commit()
  }

  /**
   * Регистрация первоначальных данных класса
   */
  def generatePrimaryData(): Unit = {
    val data = List(
      ("001", "Документ 001"),
      ("002", "Документ 002"),
      ("003", "Документ 003"),
      ("004", "Документ 004"),
      ("005", "Документ 005"),
      ("101", "Документ 101"),
      ("102", "Документ 102"),
      ("103", "Документ 103"),
      ("104", "Документ 104"),
      ("105", "Документ 105"),
    )

    val colData = Map(
      "001" -> 5,
      "002" -> 2,
      "003" -> 3,
      "102" -> 4,
      "105" -> 1,
    )

    var idx = 1

    data.foreach { case (code, caption) =>
      //регистрация записи
      val rop = getByMnemoCode(code).getOrElse {
        val rop = insert()
        setsCode(rop, code)
        rop
      }

      setsCaption(rop, caption)

      if (colData.contains(code)) {
        Demo_Lesson10VCollection_liveApi().byParent(rop).foreach(r => Demo_Lesson10VCollection_liveApi().delete(r))
        for (i <- 0 to colData(code)) {

          val ropCol = Demo_Lesson10VCollection_liveApi().insertByParent(rop)
          Demo_Lesson10VCollection_liveApi().setsCaption(ropCol, s"Позиция $idx")
          idx = idx + 1
        }
      }

    }

  }

  override def insert(): ApiRop = {
    val rop = super.insert()

    setidObjectType(rop, Btk_ObjectTypeApi().getDefaultObjType(idClass))

    rop
  }

}


object Demo_Lesson10Doc_liveApi extends ApiFactory[java.lang.Long, Demo_Lesson10Doc_liveAro, Demo_Lesson10Doc_liveApi]

class Demo_Lesson10Doc_liveAro extends Demo_Lesson10Doc_liveDro

class Demo_Lesson10Doc_liveAta extends Demo_Lesson10Doc_liveDta[Demo_Lesson10Doc_liveAro, Demo_Lesson10Doc_liveApi, Demo_Lesson10Doc_liveAta]

object Demo_Lesson10Doc_liveAta extends Demo_Lesson10Doc_liveAta
