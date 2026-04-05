package ru.bitec.app.demo.lesson8

import ru.bitec.app.gtk.eclipse.api.ApiFactory

class Demo_Lesson8RefApi extends Demo_Lesson8RefDpi[Demo_Lesson8RefAro, Demo_Lesson8RefApi, Demo_Lesson8RefAta] {
  override protected def entityAta: Demo_Lesson8RefAta = Demo_Lesson8RefAta
}


object Demo_Lesson8RefApi extends ApiFactory[java.lang.Long, Demo_Lesson8RefAro, Demo_Lesson8RefApi]

class Demo_Lesson8RefAro extends Demo_Lesson8RefDro

class Demo_Lesson8RefAta extends Demo_Lesson8RefDta[Demo_Lesson8RefAro, Demo_Lesson8RefApi, Demo_Lesson8RefAta]

object Demo_Lesson8RefAta extends Demo_Lesson8RefAta
