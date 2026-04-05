package ru.bitec.app.demo.lesson4

import ru.bitec.app.gtk.eclipse.api.ApiFactory

class Demo_Lesson4ANApi extends Demo_Lesson4ANDpi[Demo_Lesson4ANAro, Demo_Lesson4ANApi, Demo_Lesson4ANAta] {
  override protected def entityAta: Demo_Lesson4ANAta = Demo_Lesson4ANAta
}


object Demo_Lesson4ANApi extends ApiFactory[java.lang.Long, Demo_Lesson4ANAro, Demo_Lesson4ANApi]

class Demo_Lesson4ANAro extends Demo_Lesson4ANDro

class Demo_Lesson4ANAta extends Demo_Lesson4ANDta[Demo_Lesson4ANAro, Demo_Lesson4ANApi, Demo_Lesson4ANAta]

object Demo_Lesson4ANAta extends Demo_Lesson4ANAta
