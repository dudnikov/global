package ru.bitec.app.lbr

import ru.bitec.app.gtk.eclipse.api.ApiFactory
import ru.bitec.app.gtk.Lang._


class Lbr_Author1Api extends Lbr_Author1Dpi[Lbr_Author1Aro, Lbr_Author1Api, Lbr_Author1Ata] {
  override protected def entityAta: Lbr_Author1Ata = Lbr_Author1Ata
}


object Lbr_Author1Api extends ApiFactory[java.lang.Long, Lbr_Author1Aro, Lbr_Author1Api]

class Lbr_Author1Aro extends Lbr_Author1Dro

class Lbr_Author1Ata extends Lbr_Author1Dta[Lbr_Author1Aro, Lbr_Author1Api, Lbr_Author1Ata]

object Lbr_Author1Ata extends Lbr_Author1Ata
