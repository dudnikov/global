package ru.bitec.app.lbr

import ru.bitec.app.btk.Btk_TabApi
import ru.bitec.app.gtk.eclipse.api.ApiFactory
import ru.bitec.app.gtk.Lang._
import ru.bitec.app.gtk.eclipse.RWSharedUOWET


class Lbr_PublisherApi extends Lbr_PublisherDpi[Lbr_PublisherAro, Lbr_PublisherApi, Lbr_PublisherAta] {
  override protected def entityAta: Lbr_PublisherAta = Lbr_PublisherAta

  def regTab(): Unit = {
    session.commit()
    session.setDefaultUOWEditType(RWSharedUOWET)

    Btk_TabApi().register(
      spCaption = "Основные данные"
      , spSel = "gtk-Lbr_PublisherAvi"
      , spRep = "Card"
      , idprefClass = idClass
    )

    Btk_TabApi().register(
      spCaption = "Позиции"
      , spSel = "gtk-Lbr_PublisherAvi"
      , spRep = "List"
      , idprefClass = idClass
    )

    Btk_TabApi().register(
      spCaption = "Характеристики",
      spSel = "gtk-Lbr_PublisherAvi",
      spRep = "Card_ObjectAttr",
      idprefClass = idClass
    )
  }
}

object Lbr_PublisherApi extends ApiFactory[java.lang.Long, Lbr_PublisherAro, Lbr_PublisherApi]

class Lbr_PublisherAro extends Lbr_PublisherDro

class Lbr_PublisherAta extends Lbr_PublisherDta[Lbr_PublisherAro, Lbr_PublisherApi, Lbr_PublisherAta]

object Lbr_PublisherAta extends Lbr_PublisherAta
