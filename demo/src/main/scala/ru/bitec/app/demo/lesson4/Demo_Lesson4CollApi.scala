package ru.bitec.app.demo.lesson4

import ru.bitec.app.gtk.eclipse.api.ApiFactory
import ru.bitec.app.gtk.exception.AppException
import ru.bitec.app.gtk.lang.NNumber

class Demo_Lesson4CollApi extends Demo_Lesson4CollDpi[Demo_Lesson4CollAro, Demo_Lesson4CollApi, Demo_Lesson4CollAta] {
  override protected def entityAta: Demo_Lesson4CollAta = Demo_Lesson4CollAta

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
    val ropDoc = Demo_Lesson4DocApi().load(rop.get(_.idDoc))
    Demo_Lesson4DocApi().calcMassByColl(ropDoc)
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
    val ropDoc = Demo_Lesson4DocApi().load(rop.get(_.idDoc))
    Demo_Lesson4DocApi().calcMassByColl(ropDoc)
  }

  override def delete(rop: ApiRop): Unit = {
    val ropDoc = Demo_Lesson4DocApi().load(rop.get(_.idDoc))
    super.delete(rop)
    Demo_Lesson4DocApi().calcMassByColl(ropDoc)
  }

  override def insertByParent(ropParent: AnyRop): ApiRop = {
    val nvRow = byParent(ropParent).map(_ :> (_.nRow)).reduceOption(_ max _).getOrElse(0.nn) + 1.nn
    super.insertByParent(ropParent) :/ { rop =>
      setnRow(rop, nvRow)
      rop
    }
  }
}


object Demo_Lesson4CollApi extends ApiFactory[java.lang.Long, Demo_Lesson4CollAro, Demo_Lesson4CollApi]

class Demo_Lesson4CollAro extends Demo_Lesson4CollDro

class Demo_Lesson4CollAta extends Demo_Lesson4CollDta[Demo_Lesson4CollAro, Demo_Lesson4CollApi, Demo_Lesson4CollAta]

object Demo_Lesson4CollAta extends Demo_Lesson4CollAta
