package ru.bitec.app.demo.lesson3

import ru.bitec.app.gtk.exception.AppException
import ru.bitec.app.gtk.gl.{AviLibFactory, Lib}

class Demo_Lesson3Lib extends Lib {

  /**
   * Выброс ошибки
   *
   */
  def throwHello(): Unit = {
    val svCaption =
      if (selection.selfVarExists("idParent")) {
        "from tree"
      } else
        "from reference"
    throw AppException(s"Hello, $svCaption!")
  }

}

object Demo_Lesson3Lib extends AviLibFactory[Demo_Lesson3Lib]