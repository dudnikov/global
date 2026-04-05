package ru.bitec.app.demo.lesson6

import ru.bitec.app.gtk.eclipse.api.ApiFactory

class Demo_Lesson6Api extends Demo_Lesson6Dpi[Demo_Lesson6Aro, Demo_Lesson6Api, Demo_Lesson6Ata] {
  override protected def entityAta: Demo_Lesson6Ata = Demo_Lesson6Ata
}


object Demo_Lesson6Api extends ApiFactory[java.lang.Long, Demo_Lesson6Aro, Demo_Lesson6Api]

class Demo_Lesson6Aro extends Demo_Lesson6Dro

class Demo_Lesson6Ata extends Demo_Lesson6Dta[Demo_Lesson6Aro, Demo_Lesson6Api, Demo_Lesson6Ata]

object Demo_Lesson6Ata extends Demo_Lesson6Ata
