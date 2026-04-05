package ru.bitec.app.demo.lesson8.thymeleaf

import ru.bitec.app.gtk.eclipse.api.ApiFactory

class Demo_Lesson8ThymeleafApi extends Demo_Lesson8ThymeleafDpi[Demo_Lesson8ThymeleafAro, Demo_Lesson8ThymeleafApi, Demo_Lesson8ThymeleafAta] {
  override protected def entityAta: Demo_Lesson8ThymeleafAta = Demo_Lesson8ThymeleafAta
}


object Demo_Lesson8ThymeleafApi extends ApiFactory[java.lang.Long, Demo_Lesson8ThymeleafAro, Demo_Lesson8ThymeleafApi]

class Demo_Lesson8ThymeleafAro extends Demo_Lesson8ThymeleafDro

class Demo_Lesson8ThymeleafAta extends Demo_Lesson8ThymeleafDta[Demo_Lesson8ThymeleafAro, Demo_Lesson8ThymeleafApi, Demo_Lesson8ThymeleafAta]

object Demo_Lesson8ThymeleafAta extends Demo_Lesson8ThymeleafAta
