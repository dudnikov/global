package ru.bitec.app.demo.lesson7.live

import ru.bitec.app.btk.Btk_ObjectPkg
import ru.bitec.app.gtk.eclipse.api.ApiFactory
import ru.bitec.app.gtk.lang.{NGid, NLong}

class Demo_Lesson7VCollection_liveApi extends Demo_Lesson7VCollection_liveDpi[Demo_Lesson7VCollection_liveAro, Demo_Lesson7VCollection_liveApi, Demo_Lesson7VCollection_liveAta] {
  override protected def entityAta: Demo_Lesson7VCollection_liveAta = Demo_Lesson7VCollection_liveAta

  def foo(gidpMaster: NGid): Unit = {
    val ropav = byParent(gidpMaster)
    ropav
  }

  def register(gidpMaster: NGid, idpreference: NLong): ApiRop = {
    val ropMaster = Btk_ObjectPkg().loadAnyObject(gidpMaster)
    val rop = byParent(ropMaster)
      .find(_.get(_.idReference) === idpreference)
      .getOrElse{
        val r = insertByParent(ropMaster)
        setidReference(r, idpreference)
        r
      }
    rop
  }

}


object Demo_Lesson7VCollection_liveApi extends ApiFactory[java.lang.Long, Demo_Lesson7VCollection_liveAro, Demo_Lesson7VCollection_liveApi]

class Demo_Lesson7VCollection_liveAro extends Demo_Lesson7VCollection_liveDro

class Demo_Lesson7VCollection_liveAta extends Demo_Lesson7VCollection_liveDta[Demo_Lesson7VCollection_liveAro, Demo_Lesson7VCollection_liveApi, Demo_Lesson7VCollection_liveAta]

object Demo_Lesson7VCollection_liveAta extends Demo_Lesson7VCollection_liveAta
