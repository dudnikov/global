package ru.bitec.app.demo.lesson3

import ru.bitec.app.gtk.eclipse.api.ApiFactory

class Demo_Lesson3RefClassApi extends Demo_Lesson3RefClassDpi[Demo_Lesson3RefClassAro, Demo_Lesson3RefClassApi, Demo_Lesson3RefClassAta] {
  override protected def entityAta: Demo_Lesson3RefClassAta = Demo_Lesson3RefClassAta
}


object Demo_Lesson3RefClassApi extends ApiFactory[java.lang.Long, Demo_Lesson3RefClassAro, Demo_Lesson3RefClassApi]

class Demo_Lesson3RefClassAro extends Demo_Lesson3RefClassDro

class Demo_Lesson3RefClassAta extends Demo_Lesson3RefClassDta[Demo_Lesson3RefClassAro, Demo_Lesson3RefClassApi, Demo_Lesson3RefClassAta]

object Demo_Lesson3RefClassAta extends Demo_Lesson3RefClassAta
