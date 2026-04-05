package ru.bitec.app.demo.lesson3

import ru.bitec.app.gtk.eclipse.api.ApiFactory

class Demo_Lesson3TreeApi extends Demo_Lesson3TreeDpi[Demo_Lesson3TreeAro, Demo_Lesson3TreeApi, Demo_Lesson3TreeAta] {
  override protected def entityAta: Demo_Lesson3TreeAta = Demo_Lesson3TreeAta
}


object Demo_Lesson3TreeApi extends ApiFactory[java.lang.Long, Demo_Lesson3TreeAro, Demo_Lesson3TreeApi]

class Demo_Lesson3TreeAro extends Demo_Lesson3TreeDro

class Demo_Lesson3TreeAta extends Demo_Lesson3TreeDta[Demo_Lesson3TreeAro, Demo_Lesson3TreeApi, Demo_Lesson3TreeAta]

object Demo_Lesson3TreeAta extends Demo_Lesson3TreeAta
