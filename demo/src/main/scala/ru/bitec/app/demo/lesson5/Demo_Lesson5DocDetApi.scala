package ru.bitec.app.demo.lesson5

import ru.bitec.app.gtk.eclipse.api.ApiFactory
import ru.bitec.app.gtk.exception.AppException
import ru.bitec.app.gtk.lang.NNumber

class Demo_Lesson5DocDetApi extends Demo_Lesson5DocDetDpi[Demo_Lesson5DocDetAro, Demo_Lesson5DocDetApi, Demo_Lesson5DocDetAta] {
  override protected def entityAta: Demo_Lesson5DocDetAta = Demo_Lesson5DocDetAta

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
    val ropDoc = Demo_Lesson5DocApi().load(rop.get(_.idDoc))
    Demo_Lesson5DocApi().calcMassByColl(ropDoc)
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
    val ropDoc = Demo_Lesson5DocApi().load(rop.get(_.idDoc))
    Demo_Lesson5DocApi().calcMassByColl(ropDoc)
  }

  override def delete(rop: ApiRop): Unit = {
    val ropDoc = Demo_Lesson5DocApi().load(rop.get(_.idDoc))
    super.delete(rop)
    Demo_Lesson5DocApi().calcMassByColl(ropDoc)
  }

  override def insertByParent(ropParent: AnyRop): ApiRop = {
    val nvRow = byParent(ropParent).map(_.get(_.nRow).nvl(0.nn)).reduceOption(_ max _).getOrElse(0.nn) + 1.nn
    super.insertByParent(ropParent) :/ { rop =>
      setnRow(rop, nvRow)
      rop
    }
  }
}


object Demo_Lesson5DocDetApi extends ApiFactory[java.lang.Long, Demo_Lesson5DocDetAro, Demo_Lesson5DocDetApi]

class Demo_Lesson5DocDetAro extends Demo_Lesson5DocDetDro

class Demo_Lesson5DocDetAta extends Demo_Lesson5DocDetDta[Demo_Lesson5DocDetAro, Demo_Lesson5DocDetApi, Demo_Lesson5DocDetAta]

object Demo_Lesson5DocDetAta extends Demo_Lesson5DocDetAta
