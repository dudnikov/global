package ru.bitec.app.demo.lesson6

import ru.bitec.app.gtk.eclipse.api.ApiFactory

class Demo_Lesson6_liveApi extends Demo_Lesson6_liveDpi[Demo_Lesson6_liveAro, Demo_Lesson6_liveApi, Demo_Lesson6_liveAta] {
  override protected def entityAta: Demo_Lesson6_liveAta = Demo_Lesson6_liveAta
}


object Demo_Lesson6_liveApi extends ApiFactory[java.lang.Long, Demo_Lesson6_liveAro, Demo_Lesson6_liveApi]

class Demo_Lesson6_liveAro extends Demo_Lesson6_liveDro

class Demo_Lesson6_liveAta extends Demo_Lesson6_liveDta[Demo_Lesson6_liveAro, Demo_Lesson6_liveApi, Demo_Lesson6_liveAta]

object Demo_Lesson6_liveAta extends Demo_Lesson6_liveAta
