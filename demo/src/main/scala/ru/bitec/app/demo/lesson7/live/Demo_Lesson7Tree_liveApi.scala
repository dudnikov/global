package ru.bitec.app.demo.lesson7.live

import ru.bitec.app.gtk.eclipse.api.ApiFactory
import ru.bitec.app.gtk.lang.NLong

class Demo_Lesson7Tree_liveApi extends Demo_Lesson7Tree_liveDpi[Demo_Lesson7Tree_liveAro, Demo_Lesson7Tree_liveApi, Demo_Lesson7Tree_liveAta] {
  override protected def entityAta: Demo_Lesson7Tree_liveAta = Demo_Lesson7Tree_liveAta

  override def insert(): ApiRop = {
    val rop = super.insert()
    Demo_Lesson7TreeDenorm_liveApi().updateDenormAfterFlush(rop.idJ)
    rop
  }

  override def setidParent(rop: ApiRop, value: NLong): Unit = {
    super.setidParent(rop, value)
    Demo_Lesson7TreeDenorm_liveApi().updateDenormAfterFlush(rop.idJ)
  }

  override def delete(rop: ApiRop): Unit = {
    Demo_Lesson7TreeDenorm_liveApi().deleteDenormBeforeFlush(rop.idJ)
    super.delete(rop)
  }

}


object Demo_Lesson7Tree_liveApi extends ApiFactory[java.lang.Long, Demo_Lesson7Tree_liveAro, Demo_Lesson7Tree_liveApi]

class Demo_Lesson7Tree_liveAro extends Demo_Lesson7Tree_liveDro

class Demo_Lesson7Tree_liveAta extends Demo_Lesson7Tree_liveDta[Demo_Lesson7Tree_liveAro, Demo_Lesson7Tree_liveApi, Demo_Lesson7Tree_liveAta]

object Demo_Lesson7Tree_liveAta extends Demo_Lesson7Tree_liveAta
