package ru.bitec.app.demo.lesson3.live

import ru.bitec.app.gtk.eclipse.api.ApiFactory

class Demo_Lesson3Tree_liveApi extends Demo_Lesson3Tree_liveDpi[Demo_Lesson3Tree_liveAro, Demo_Lesson3Tree_liveApi, Demo_Lesson3Tree_liveAta] {
  override protected def entityAta: Demo_Lesson3Tree_liveAta = Demo_Lesson3Tree_liveAta
}


object Demo_Lesson3Tree_liveApi extends ApiFactory[java.lang.Long, Demo_Lesson3Tree_liveAro, Demo_Lesson3Tree_liveApi]

class Demo_Lesson3Tree_liveAro extends Demo_Lesson3Tree_liveDro

class Demo_Lesson3Tree_liveAta extends Demo_Lesson3Tree_liveDta[Demo_Lesson3Tree_liveAro, Demo_Lesson3Tree_liveApi, Demo_Lesson3Tree_liveAta]

object Demo_Lesson3Tree_liveAta extends Demo_Lesson3Tree_liveAta
