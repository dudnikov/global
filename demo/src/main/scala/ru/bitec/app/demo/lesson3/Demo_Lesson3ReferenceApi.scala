package ru.bitec.app.demo.lesson3

import ru.bitec.app.gtk.eclipse.api.ApiFactory
import ru.bitec.app.gtk.eclipse.rdb.index.TxIndex
import ru.bitec.app.gtk.lang.{NDate, NNumber}

class Demo_Lesson3ReferenceApi extends Demo_Lesson3ReferenceDpi[Demo_Lesson3ReferenceAro, Demo_Lesson3ReferenceApi, Demo_Lesson3ReferenceAta] {
  override protected def entityAta: Demo_Lesson3ReferenceAta = Demo_Lesson3ReferenceAta

  lazy val idxidRefAttr = TxIndex(entityAta.Type)(_.idRefAttr)

  /**
   * Регистрация данных
   *
   */
  def registerData(): Unit = {

    def add(i: Int): ApiRop = {
      val svCode = i.toString.ns
     val rop = insert()
      setsCode(rop, svCode)
      setsCaption(rop, s"Запись № $svCode")
      setsDescription(rop, s"Описание записи $svCode")
      setnAttr(rop, NNumber.fromAny(i))
      setbAttr(rop, NNumber.fromAny((i % 2) == 0))
      setdAttr(rop, NDate.now())
      rop
    }

    for (i <- 0 to 9){
      val svCode = i.toString.ns
      getByMnemoCode(svCode)
        .getOrElse(add(i))

    }
    session.flush()
  }

}


object Demo_Lesson3ReferenceApi extends ApiFactory[java.lang.Long, Demo_Lesson3ReferenceAro, Demo_Lesson3ReferenceApi]

class Demo_Lesson3ReferenceAro extends Demo_Lesson3ReferenceDro

class Demo_Lesson3ReferenceAta extends Demo_Lesson3ReferenceDta[Demo_Lesson3ReferenceAro, Demo_Lesson3ReferenceApi, Demo_Lesson3ReferenceAta]

object Demo_Lesson3ReferenceAta extends Demo_Lesson3ReferenceAta
