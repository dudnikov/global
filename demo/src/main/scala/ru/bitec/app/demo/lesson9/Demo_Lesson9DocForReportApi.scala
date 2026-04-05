package ru.bitec.app.demo.lesson9

import ru.bitec.app.btk.{Btk_ClassStateApi, Btk_ObjectTypeApi, Btk_ObjectTypeTabApi, Btk_Pkg, Btk_StateChangeApi, Btk_TabApi}
import ru.bitec.app.gtk.eclipse.api.ApiFactory
import ru.bitec.app.gtk.exception.AppException
import ru.bitec.app.gtk.lang.{NLong, NString}

import scala.collection.mutable.ListBuffer

class Demo_Lesson9DocForReportApi extends Demo_Lesson9DocForReportDpi[Demo_Lesson9DocForReportAro, Demo_Lesson9DocForReportApi, Demo_Lesson9DocForReportAta] {
  override protected def entityAta: Demo_Lesson9DocForReportAta = Demo_Lesson9DocForReportAta

  lazy val idotAdd = Btk_ObjectTypeApi().findByMnemoCode("Demo_Lesson9DocForReport_Add", bpMustFind = true)
  lazy val idCreateState: NLong = Btk_ClassStateApi().findByNameAndIdClass("Create", idClass)
  lazy val idExecutedState: NLong = Btk_ClassStateApi().findByNameAndIdClass("Executed", idClass)

  override def insert(): ApiRop = {
    super.insert :/ { rop =>
      setidObjectType(rop, Btk_ObjectTypeApi().getDefaultObjType(idClass))
      rop
    }
  }

  override def delete(rop: ApiRop): Unit = {
    if (rop.get(_.idStateMC).isDistinct(100.nn))
      throw AppException("Нельзя удалять документ, так как он находится не в состоянии оформляется!")
    super.delete(rop)
  }

  //регистрация типов объектов
  def regObjectType(): Unit = {
    session.commit()
    Btk_Pkg().setRWSharedUOWEditType()

    Btk_ObjectTypeApi().register(
      spCode = "Demo_Lesson9DocForReport_Add",
      spCaption = "Тестовый документ",
      spShortCaption = "Тестовый документ",
      idpRefClass = idClass,
      bpIsDefault = 1.nn
    )
  }

  //регистрация состояний
  def regState(): Unit = {
    Btk_Pkg().setRWSharedUOWEditType()

    //Регистрация состояний
    Btk_ClassStateApi().register(
      idpMasterClass = idClass,
      spSystemName = "Create",
      spCaption = "Оформляется",
      bpStartState = 1.nn,
      npOrer = 100.nn
    )
    session.flush()
    Btk_ClassStateApi().register(
      idpMasterClass = idClass,
      spSystemName = "Executed",
      spCaption = "Выполнен",
      bpStartState = 0.nn,
      npOrer = 300.nn
    )

    session.flush()

    Btk_StateChangeApi().registerForObjectType(idotAdd, List(
      "Create" -> "Executed",
      "Executed" -> "Create"
    ))
  }

  override def calcHeadLine(idp: NLong): NString = {
    get(idp) match {
      case Some(rop) =>
        val svObjectType = Btk_ObjectTypeApi().getShortCaption(rop.get(_.idObjectType))
        s"$svObjectType №${rop.get(_.sNumDoc)} от ${rop.get(_.dDoc).toString("dd.MM.yyyy")}".ns
      case None =>
        None.ns
    }
  }

  //регистрация закладок
  def regTab(): Unit = {
    session.commit()
    Btk_Pkg().setRWSharedUOWEditType()
    val idvTabDet = Btk_TabApi().register(
      spCaption = "Демонстрационная коллекция",
      spSel = "gtk-Demo_Lesson9DocForReportDetAvi",
      spRep = "List_idDoc",
      idprefClass = idClass
    )
    Btk_ObjectTypeTabApi().registerTab(
      idpObjectType = idotAdd,
      idpTab = idvTabDet,
      npOrder = 10.nn
    )
  }

}


object Demo_Lesson9DocForReportApi extends ApiFactory[java.lang.Long, Demo_Lesson9DocForReportAro, Demo_Lesson9DocForReportApi]

class Demo_Lesson9DocForReportAro extends Demo_Lesson9DocForReportDro

class Demo_Lesson9DocForReportAta extends Demo_Lesson9DocForReportDta[Demo_Lesson9DocForReportAro, Demo_Lesson9DocForReportApi, Demo_Lesson9DocForReportAta]

object Demo_Lesson9DocForReportAta extends Demo_Lesson9DocForReportAta
