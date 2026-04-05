package ru.bitec.app.demo.lesson8.live

import ru.bitec.app.gtk.eclipse.api.ApiFactory

class Demo_Lesson8Ref_liveApi extends Demo_Lesson8Ref_liveDpi[Demo_Lesson8Ref_liveAro, Demo_Lesson8Ref_liveApi, Demo_Lesson8Ref_liveAta] {
  override protected def entityAta: Demo_Lesson8Ref_liveAta = Demo_Lesson8Ref_liveAta
}


object Demo_Lesson8Ref_liveApi extends ApiFactory[java.lang.Long, Demo_Lesson8Ref_liveAro, Demo_Lesson8Ref_liveApi]

class Demo_Lesson8Ref_liveAro extends Demo_Lesson8Ref_liveDro

class Demo_Lesson8Ref_liveAta extends Demo_Lesson8Ref_liveDta[Demo_Lesson8Ref_liveAro, Demo_Lesson8Ref_liveApi, Demo_Lesson8Ref_liveAta]

object Demo_Lesson8Ref_liveAta extends Demo_Lesson8Ref_liveAta
