package ru.bitec.app.lbr

import ru.bitec.app.gtk.eclipse.api.ApiFactory
import ru.bitec.app.gtk.Lang._
import ru.bitec.app.gtk.eclipse.rdb.index.TxIndex
import ru.bitec.app.gtk.lang.NLong

class Lbr_BookApi extends Lbr_BookDpi[Lbr_BookAro, Lbr_BookApi, Lbr_BookAta] {
  override protected def entityAta: Lbr_BookAta = Lbr_BookAta

  lazy val idxidCatalog = TxIndex(entityAta.Type)(_.idCatalog)

  def refreshByCatalog(idpCatalog: NLong): Traversable[ApiRop] = {
    if (idpCatalog.isNotNull)
      idxidCatalog.refreshByKey(idpCatalog)
        .map(_.asInstanceOf[ApiRop])
    else
      Traversable()
  }

}


object Lbr_BookApi extends ApiFactory[java.lang.Long, Lbr_BookAro, Lbr_BookApi]

class Lbr_BookAro extends Lbr_BookDro

class Lbr_BookAta extends Lbr_BookDta[Lbr_BookAro, Lbr_BookApi, Lbr_BookAta]

object Lbr_BookAta extends Lbr_BookAta
