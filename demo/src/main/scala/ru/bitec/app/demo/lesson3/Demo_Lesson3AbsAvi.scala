package ru.bitec.app.demo.lesson3

import ru.bitec.app.btk.gl.EntityAvi
import ru.bitec.app.gtk.exception.AppException

trait Demo_Lesson3AbsAvi extends EntityAvi{

  trait Hello extends super.Default {

    @Oper(
      caption = "Привет из абстрактной Avi",
          order = 200,
          imageIndex = 31
    )
    def helloFromAbsAvi(): Unit = {
      val svCaption =
        if (selection.selfVarExists("idParent")) {
          "from tree"
        } else
          "from reference"
      throw AppException(s"Hello, $svCaption!")
    }

  }

  trait List_RO extends super.List {

    @Oper(active = false)
    override def insert(): Unit = super.insert()

    @Oper(active = false)
    override def delete(): Unit = super.delete()

    @Oper(active = false)
    override def uniFilter(): Unit = super.uniFilter()
  }

}
