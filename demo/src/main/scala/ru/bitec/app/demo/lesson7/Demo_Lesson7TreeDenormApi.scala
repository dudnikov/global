package ru.bitec.app.demo.lesson7

import ru.bitec.app.btk.denormalization.TreeDenormApi
import ru.bitec.app.gtk.eclipse.api.ApiFactory
import ru.bitec.app.gtk.lang.NString
import ru.bitec.gtk.core.jpa.EntityAbst

class Demo_Lesson7TreeDenormApi extends Demo_Lesson7TreeDenormDpi[Demo_Lesson7TreeDenormAro, Demo_Lesson7TreeDenormApi, Demo_Lesson7TreeDenormAta]
with TreeDenormApi [
    EntityAbst,java.lang.Long,
    Demo_Lesson7TreeDenormAro
  ]{

  override def masterTableName: NString = "Demo_Lesson7Tree"

  override protected def entityAta: Demo_Lesson7TreeDenormAta = Demo_Lesson7TreeDenormAta
}


object Demo_Lesson7TreeDenormApi extends ApiFactory[java.lang.Long, Demo_Lesson7TreeDenormAro, Demo_Lesson7TreeDenormApi]

class Demo_Lesson7TreeDenormAro extends Demo_Lesson7TreeDenormDro

class Demo_Lesson7TreeDenormAta extends Demo_Lesson7TreeDenormDta[Demo_Lesson7TreeDenormAro, Demo_Lesson7TreeDenormApi, Demo_Lesson7TreeDenormAta]

object Demo_Lesson7TreeDenormAta extends Demo_Lesson7TreeDenormAta
