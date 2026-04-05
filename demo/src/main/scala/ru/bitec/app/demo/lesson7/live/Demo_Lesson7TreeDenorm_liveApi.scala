package ru.bitec.app.demo.lesson7.live

import ru.bitec.app.btk.denormalization.TreeDenormApi
import ru.bitec.app.gtk.eclipse.api.ApiFactory
import ru.bitec.app.gtk.lang.NString
import ru.bitec.gtk.core.jpa.EntityAbst

class Demo_Lesson7TreeDenorm_liveApi extends Demo_Lesson7TreeDenorm_liveDpi[Demo_Lesson7TreeDenorm_liveAro, Demo_Lesson7TreeDenorm_liveApi, Demo_Lesson7TreeDenorm_liveAta]
with TreeDenormApi[
    EntityAbst,java.lang.Long,
    Demo_Lesson7TreeDenorm_liveAro
  ] {

  override def masterTableName: NString = Demo_Lesson7Tree_liveApi().tableName
  override protected def entityAta: Demo_Lesson7TreeDenorm_liveAta = Demo_Lesson7TreeDenorm_liveAta
}


object Demo_Lesson7TreeDenorm_liveApi extends ApiFactory[java.lang.Long, Demo_Lesson7TreeDenorm_liveAro, Demo_Lesson7TreeDenorm_liveApi]

class Demo_Lesson7TreeDenorm_liveAro extends Demo_Lesson7TreeDenorm_liveDro

class Demo_Lesson7TreeDenorm_liveAta extends Demo_Lesson7TreeDenorm_liveDta[Demo_Lesson7TreeDenorm_liveAro, Demo_Lesson7TreeDenorm_liveApi, Demo_Lesson7TreeDenorm_liveAta]

object Demo_Lesson7TreeDenorm_liveAta extends Demo_Lesson7TreeDenorm_liveAta
