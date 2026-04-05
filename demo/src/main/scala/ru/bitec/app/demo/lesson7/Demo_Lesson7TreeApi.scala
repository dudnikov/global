package ru.bitec.app.demo.lesson7

import ru.bitec.app.gtk.eclipse.api.ApiFactory
import ru.bitec.app.gtk.lang.NLong

class Demo_Lesson7TreeApi extends Demo_Lesson7TreeDpi[Demo_Lesson7TreeAro, Demo_Lesson7TreeApi, Demo_Lesson7TreeAta] {
  override protected def entityAta: Demo_Lesson7TreeAta = Demo_Lesson7TreeAta

  override def insert(): ApiRop = {
    val rop = super.insert()
    Demo_Lesson7TreeDenormApi().updateDenormAfterFlush(rop.idJ)
    rop
  }

  override def setidParent(rop: ApiRop, value: NLong): Unit = {
    super.setidParent(rop, value)
    Demo_Lesson7TreeDenormApi().updateDenormAfterFlush(rop.idJ)
  }

  override def delete(rop: ApiRop): Unit = {
    Demo_Lesson7TreeDenormApi().deleteDenormBeforeFlush(rop.idJ)
    super.delete(rop)
  }

}


object Demo_Lesson7TreeApi extends ApiFactory[java.lang.Long, Demo_Lesson7TreeAro, Demo_Lesson7TreeApi]

class Demo_Lesson7TreeAro extends Demo_Lesson7TreeDro

class Demo_Lesson7TreeAta extends Demo_Lesson7TreeDta[Demo_Lesson7TreeAro, Demo_Lesson7TreeApi, Demo_Lesson7TreeAta]

object Demo_Lesson7TreeAta extends Demo_Lesson7TreeAta
