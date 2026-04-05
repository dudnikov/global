package ru.bitec.app.demo.lesson4

import ru.bitec.app.btk.Btk_ClassApi
import ru.bitec.app.gtk.eclipse.api.ApiFactory
import ru.bitec.app.gtk.lang.{NLong, NString}

class Demo_Lesson4DocApi extends Demo_Lesson4DocDpi[Demo_Lesson4DocAro, Demo_Lesson4DocApi, Demo_Lesson4DocAta] {
  override protected def entityAta: Demo_Lesson4DocAta = Demo_Lesson4DocAta

  override def calcHeadLine(idp: NLong): NString = {
    var svHeadLine = NString()
    if (idp.isNotNull) {
      load(idp) :> { aro =>
        if (aro != null) {
          svHeadLine = s"${Btk_ClassApi().getHeadLine(aro.idClass)} №" ++ aro.sNumDoc ++ " от " ++ aro.dDoc.toString("dd.MM.yyyy")
        }
      }
    }
    svHeadLine
  }

  /**
   * пересчет общей массы от позиций
   *
   * @param rop
   */
  def calcMassByColl(rop: ApiRop): Unit = {
    val nvValue = Demo_Lesson4CollApi().refreshByParent(rop).map(_.get(_.nMass).nvl(0.nn)).reduceLeftOption(_ + _).getOrElse(0.nn)
    setnMass(rop, nvValue)
  }
}


object Demo_Lesson4DocApi extends ApiFactory[java.lang.Long, Demo_Lesson4DocAro, Demo_Lesson4DocApi]

class Demo_Lesson4DocAro extends Demo_Lesson4DocDro

class Demo_Lesson4DocAta extends Demo_Lesson4DocDta[Demo_Lesson4DocAro, Demo_Lesson4DocApi, Demo_Lesson4DocAta]

object Demo_Lesson4DocAta extends Demo_Lesson4DocAta
