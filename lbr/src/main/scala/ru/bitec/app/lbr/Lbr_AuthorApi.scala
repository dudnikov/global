package ru.bitec.app.lbr

import ru.bitec.app.gtk.eclipse.api.ApiFactory
import ru.bitec.app.gtk.Lang._


class Lbr_AuthorApi extends Lbr_AuthorDpi[Lbr_AuthorAro, Lbr_AuthorApi, Lbr_AuthorAta] {
  override protected def entityAta: Lbr_AuthorAta = Lbr_AuthorAta
}


object Lbr_AuthorApi extends ApiFactory[java.lang.Long, Lbr_AuthorAro, Lbr_AuthorApi]

class Lbr_AuthorAro extends Lbr_AuthorDro

class Lbr_AuthorAta extends Lbr_AuthorDta[Lbr_AuthorAro, Lbr_AuthorApi, Lbr_AuthorAta]

object Lbr_AuthorAta extends Lbr_AuthorAta
