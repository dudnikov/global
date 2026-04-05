package ru.bitec.app.demo.lesson10

import ru.bitec.app.gtk.eclipse.api.ApiFactory

class Demo_Lesson10ReferenceApi extends Demo_Lesson10ReferenceDpi[Demo_Lesson10ReferenceAro, Demo_Lesson10ReferenceApi, Demo_Lesson10ReferenceAta] {
  override protected def entityAta: Demo_Lesson10ReferenceAta = Demo_Lesson10ReferenceAta
}


object Demo_Lesson10ReferenceApi extends ApiFactory[java.lang.Long, Demo_Lesson10ReferenceAro, Demo_Lesson10ReferenceApi]

class Demo_Lesson10ReferenceAro extends Demo_Lesson10ReferenceDro

class Demo_Lesson10ReferenceAta extends Demo_Lesson10ReferenceDta[Demo_Lesson10ReferenceAro, Demo_Lesson10ReferenceApi, Demo_Lesson10ReferenceAta]

object Demo_Lesson10ReferenceAta extends Demo_Lesson10ReferenceAta
