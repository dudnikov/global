package ru.bitec.app.demo.lesson8

import ru.bitec.app.btk.{Btk_ClassApi, Btk_ObjectTypeApi}
import ru.bitec.app.gtk.eclipse.api.Extension
import ru.bitec.app.gtk.extension.SuperFunc
import ru.bitec.app.gtk.lang.NLong

class Demo_BtkExt extends Extension {
  subFunc("setidRefClassOTAfter") { (sf: SuperFunc[NLong], idpObjectType: NLong, idpRefClassOld: NLong) =>
    if (idpObjectType.isNotNull) {
      val rop = Btk_ObjectTypeApi().load(idpObjectType)
      if (rop.get(_.idRefClass) === Demo_Lesson8Api().idClass) {
        val ropCl = Btk_ClassApi().load(rop.get(_.idRefClass))
        Btk_ObjectTypeApi().setsCode(rop, ropCl.get(_.sName))
        Btk_ObjectTypeApi().setsCaption(rop, ropCl.get(_.sCaption))
        Btk_ObjectTypeApi().setsShortCaption(rop, ropCl.get(_.sCaption))
      }
    }
    sf(idpObjectType, idpRefClassOld).nl
  }
}