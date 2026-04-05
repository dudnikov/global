package ru.bitec.app.demo.lesson8

import ru.bitec.app.btk.Btk_InfoLogPkg
import ru.bitec.app.gtk.eclipse.api.ApiFactory
import ru.bitec.app.gtk.eclipse.rdb.FindByPatternParams
import ru.bitec.app.gtk.lang.NLong

class Demo_Lesson8Api extends Demo_Lesson8Dpi[Demo_Lesson8Aro, Demo_Lesson8Api, Demo_Lesson8Ata] {
  override protected def entityAta: Demo_Lesson8Ata = Demo_Lesson8Ata

  override def findByPattern(params: FindByPatternParams): Array[NLong] = {
    val idav = super.findByPattern(params)
    if (idav.isEmpty) {
      val idav = ASQL"""
          select t.id
          from   Demo_Lesson8 t
          where  t.sCaption ~* ('^(?=.*'||replace(${params.pattern},' ',')(?=.*')||').+')
                """.as(nLong(1).*)

      idav.toArray
    } else
      idav
  }

  def infoPanel(): Unit ={
    Btk_InfoLogPkg().info("Текст информации api")
    Btk_InfoLogPkg().warn("Текст предупреждения api")
    Btk_InfoLogPkg().error("Текст ошибки api")
  }

}


object Demo_Lesson8Api extends ApiFactory[java.lang.Long, Demo_Lesson8Aro, Demo_Lesson8Api]

class Demo_Lesson8Aro extends Demo_Lesson8Dro

class Demo_Lesson8Ata extends Demo_Lesson8Dta[Demo_Lesson8Aro, Demo_Lesson8Api, Demo_Lesson8Ata]

object Demo_Lesson8Ata extends Demo_Lesson8Ata
