package ru.bitec.app.demo.lesson8.live

import ru.bitec.app.gtk.eclipse.api.ApiFactory

class Demo_Lesson8_liveApi extends Demo_Lesson8_liveDpi[Demo_Lesson8_liveAro, Demo_Lesson8_liveApi, Demo_Lesson8_liveAta] {
  override protected def entityAta: Demo_Lesson8_liveAta = Demo_Lesson8_liveAta
}


object Demo_Lesson8_liveApi extends ApiFactory[java.lang.Long, Demo_Lesson8_liveAro, Demo_Lesson8_liveApi]

class Demo_Lesson8_liveAro extends Demo_Lesson8_liveDro

class Demo_Lesson8_liveAta extends Demo_Lesson8_liveDta[Demo_Lesson8_liveAro, Demo_Lesson8_liveApi, Demo_Lesson8_liveAta]

object Demo_Lesson8_liveAta extends Demo_Lesson8_liveAta
