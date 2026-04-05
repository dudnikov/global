package ru.bitec.app.demo.lesson5.live

import ru.bitec.app.gtk.eclipse.api.ApiFactory
import ru.bitec.app.gtk.exception.AppException
import ru.bitec.app.gtk.lang.NNumber

class Demo_Lesson5DocDet_liveApi extends Demo_Lesson5DocDet_liveDpi[Demo_Lesson5DocDet_liveAro, Demo_Lesson5DocDet_liveApi, Demo_Lesson5DocDet_liveAta] {
  override protected def entityAta: Demo_Lesson5DocDet_liveAta = Demo_Lesson5DocDet_liveAta

  /**
   * метод проверки на отрицательный ввод
   *
   * @param value
   */
  def validateNegInput(value: NNumber): Unit = {
    if (value < 0.nn)
      throw AppException("Нельзя вводить отрицательные числа")
  }

  override def setnWeight(rop: ApiRop, value: NNumber): Unit = {
    validateNegInput(value)
    super.setnWeight(rop, value)
    calcMass(rop)
  }

  override def setnQty(rop: ApiRop, value: NNumber): Unit = {
    validateNegInput(value)
    super.setnQty(rop, value)
    calcMass(rop)
  }

  override def setnMass(rop: ApiRop, value: NNumber): Unit = {
    validateNegInput(value)
    super.setnMass(rop, value)
    val nvWeght = rop.get(_.nMass) / rop.get(_.nQty).nullif(0.nn)
    super.setnWeight(rop, nvWeght)
    val ropDoc = Demo_Lesson5Doc_liveApi().load(rop.get(_.idDoc))
    Demo_Lesson5Doc_liveApi().calcMassByColl(ropDoc)
  }

  /**
   * расчет массы
   *
   * @param rop
   * @param spAttr
   */
  def calcMass(rop: ApiRop): Unit = {
    val nvMass = (rop.get(_.nWeight) * rop.get(_.nQty)).round(5)
    super.setnMass(rop, nvMass)
    val ropDoc = Demo_Lesson5Doc_liveApi().load(rop.get(_.idDoc))
    Demo_Lesson5Doc_liveApi().calcMassByColl(ropDoc)
  }

  override def delete(rop: ApiRop): Unit = {
    val ropDoc = Demo_Lesson5Doc_liveApi().load(rop.get(_.idDoc))
    super.delete(rop)
    Demo_Lesson5Doc_liveApi().calcMassByColl(ropDoc)
  }

  override def insertByParent(ropParent: AnyRop): ApiRop = {
    val nvRow = byParent(ropParent).map(_ :> (_.nRow)).reduceOption(_ max _).getOrElse(0.nn) + 1.nn
    super.insertByParent(ropParent) :/ { rop =>
      setnRow(rop, nvRow)
      rop
    }
  }
}


object Demo_Lesson5DocDet_liveApi extends ApiFactory[java.lang.Long, Demo_Lesson5DocDet_liveAro, Demo_Lesson5DocDet_liveApi]

class Demo_Lesson5DocDet_liveAro extends Demo_Lesson5DocDet_liveDro

class Demo_Lesson5DocDet_liveAta extends Demo_Lesson5DocDet_liveDta[Demo_Lesson5DocDet_liveAro, Demo_Lesson5DocDet_liveApi, Demo_Lesson5DocDet_liveAta]

object Demo_Lesson5DocDet_liveAta extends Demo_Lesson5DocDet_liveAta
