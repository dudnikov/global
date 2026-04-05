package ru.bitec.app.demo.lesson4

import ru.bitec.app.gtk.eclipse.api.ApiFactory

class Demo_Lesson4MixinApi extends Demo_Lesson4MixinDpi[Demo_Lesson4MixinAro, Demo_Lesson4MixinApi, Demo_Lesson4MixinAta] {
  override protected def entityAta: Demo_Lesson4MixinAta = Demo_Lesson4MixinAta
}


object Demo_Lesson4MixinApi extends ApiFactory[java.lang.Long, Demo_Lesson4MixinAro, Demo_Lesson4MixinApi]

class Demo_Lesson4MixinAro extends Demo_Lesson4MixinDro

class Demo_Lesson4MixinAta extends Demo_Lesson4MixinDta[Demo_Lesson4MixinAro, Demo_Lesson4MixinApi, Demo_Lesson4MixinAta]

object Demo_Lesson4MixinAta extends Demo_Lesson4MixinAta
