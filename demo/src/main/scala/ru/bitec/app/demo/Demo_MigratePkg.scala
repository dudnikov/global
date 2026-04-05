package ru.bitec.app.demo

import ru.bitec.app.btk.database.migration.MigratePkg
import ru.bitec.app.gtk.eclipse.api.Pkg
import ru.bitec.app.gtk.eclipse.pkg.PkgFactory

class Demo_MigratePkg extends MigratePkg {
  override def onUpMigrate(): Unit = {
    upTask("abc", 5) {
      println("Hello world")
    }
  }
}

object Demo_MigratePkg extends PkgFactory[Demo_MigratePkg]