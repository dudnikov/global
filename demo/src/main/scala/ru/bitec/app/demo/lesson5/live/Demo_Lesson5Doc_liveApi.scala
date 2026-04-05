package ru.bitec.app.demo.lesson5.live

import ru.bitec.app.btk.Btk_ClassApi
import ru.bitec.app.gtk.eclipse.api.ApiFactory
import ru.bitec.app.gtk.lang.{NLong, NString}

class Demo_Lesson5Doc_liveApi extends Demo_Lesson5Doc_liveDpi[Demo_Lesson5Doc_liveAro, Demo_Lesson5Doc_liveApi, Demo_Lesson5Doc_liveAta] {
  override protected def entityAta: Demo_Lesson5Doc_liveAta = Demo_Lesson5Doc_liveAta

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
    val nvValue = Demo_Lesson5DocDet_liveApi().refreshByParent(rop).map(_.get(_.nMass).nvl(0.nn)).reduceLeftOption(_ + _).getOrElse(0.nn)
    setnMass(rop, nvValue)
  }
}


object Demo_Lesson5Doc_liveApi extends ApiFactory[java.lang.Long, Demo_Lesson5Doc_liveAro, Demo_Lesson5Doc_liveApi]

class Demo_Lesson5Doc_liveAro extends Demo_Lesson5Doc_liveDro

class Demo_Lesson5Doc_liveAta extends Demo_Lesson5Doc_liveDta[Demo_Lesson5Doc_liveAro, Demo_Lesson5Doc_liveApi, Demo_Lesson5Doc_liveAta]

object Demo_Lesson5Doc_liveAta extends Demo_Lesson5Doc_liveAta
