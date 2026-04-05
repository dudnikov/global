package ru.bitec.app.demo.lesson4

import ru.bitec.app.gtk.eclipse.api.ApiFactory

class Demo_Lesson4ANDimApi extends Demo_Lesson4ANDimDpi[Demo_Lesson4ANDimAro, Demo_Lesson4ANDimApi, Demo_Lesson4ANDimAta] {
  override protected def entityAta: Demo_Lesson4ANDimAta = Demo_Lesson4ANDimAta
}


object Demo_Lesson4ANDimApi extends ApiFactory[java.lang.Long, Demo_Lesson4ANDimAro, Demo_Lesson4ANDimApi]

class Demo_Lesson4ANDimAro extends Demo_Lesson4ANDimDro

class Demo_Lesson4ANDimAta extends Demo_Lesson4ANDimDta[Demo_Lesson4ANDimAro, Demo_Lesson4ANDimApi, Demo_Lesson4ANDimAta]

object Demo_Lesson4ANDimAta extends Demo_Lesson4ANDimAta
