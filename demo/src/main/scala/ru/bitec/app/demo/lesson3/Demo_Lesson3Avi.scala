package ru.bitec.app.demo.lesson3

import ru.bitec.app.btk.gl.EntityAvi
import ru.bitec.app.gtk.gl.Recs
import ru.bitec.gtk.core.AvmFile

object Demo_Lesson3Avi extends Demo_Lesson3Avi

@AvmFile(name = "Demo_Lesson3.avm.xml")
class Demo_Lesson3Avi extends EntityAvi with Demo_Lesson3AbsAvi{

  override def list(): List = {
    new List {
      override def meta = this
    }
  }

  trait List extends super.List with List_RO  {

    override protected def onRefresh: Recs = {
      s"""
         |select
         |  t.sCode
         |  ,t.sCaption
         |from Demo_Lesson3Reference t
         |union all
         |select
         |  t.sCode
         |  ,t.sCaption
         |from Demo_Lesson3Tree t
         |""".stripMargin
    }

    @Oper(active = false)
    override def cardEdit(): Unit = super.cardEdit()

  }

}
