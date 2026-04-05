package ru.bitec.app.demo.lesson7

import ru.bitec.app.gtk.eclipse.api.ApiFactory

class Demo_Lesson7ReferenceApi extends Demo_Lesson7ReferenceDpi[Demo_Lesson7ReferenceAro, Demo_Lesson7ReferenceApi, Demo_Lesson7ReferenceAta] {
  override protected def entityAta: Demo_Lesson7ReferenceAta = Demo_Lesson7ReferenceAta
}


object Demo_Lesson7ReferenceApi extends ApiFactory[java.lang.Long, Demo_Lesson7ReferenceAro, Demo_Lesson7ReferenceApi]

class Demo_Lesson7ReferenceAro extends Demo_Lesson7ReferenceDro

class Demo_Lesson7ReferenceAta extends Demo_Lesson7ReferenceDta[Demo_Lesson7ReferenceAro, Demo_Lesson7ReferenceApi, Demo_Lesson7ReferenceAta]

object Demo_Lesson7ReferenceAta extends Demo_Lesson7ReferenceAta
