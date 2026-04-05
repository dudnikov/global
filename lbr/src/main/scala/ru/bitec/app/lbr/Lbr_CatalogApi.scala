package ru.bitec.app.lbr

import ru.bitec.app.gtk.eclipse.api.ApiFactory
import ru.bitec.app.gtk.Lang._


class Lbr_CatalogApi extends Lbr_CatalogDpi[Lbr_CatalogAro, Lbr_CatalogApi, Lbr_CatalogAta] {
  override protected def entityAta: Lbr_CatalogAta = Lbr_CatalogAta
}


object Lbr_CatalogApi extends ApiFactory[java.lang.Long, Lbr_CatalogAro, Lbr_CatalogApi]

class Lbr_CatalogAro extends Lbr_CatalogDro

class Lbr_CatalogAta extends Lbr_CatalogDta[Lbr_CatalogAro, Lbr_CatalogApi, Lbr_CatalogAta]

object Lbr_CatalogAta extends Lbr_CatalogAta
