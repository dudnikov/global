package ru.bitec.app.demo.lesson7

import ru.bitec.app.btk.Btk_ObjectPkg
import ru.bitec.app.gtk.eclipse.api.ApiFactory
import ru.bitec.app.gtk.eclipse.exception.ApiException
import ru.bitec.app.gtk.lang.{NGid, NLong}

class Demo_Lesson7VCollectionApi extends Demo_Lesson7VCollectionDpi[Demo_Lesson7VCollectionAro, Demo_Lesson7VCollectionApi, Demo_Lesson7VCollectionAta] {
  override protected def entityAta: Demo_Lesson7VCollectionAta = Demo_Lesson7VCollectionAta

  //регистрация записи по справочнику
  def register(gidpSrc: NGid, idpRefernce: NLong): ApiRop = {
    if(gidpSrc.isNotNull){
      val ropMaster = Btk_ObjectPkg().loadAnyObject(gidpSrc)
      byParent(ropMaster)
        .find(_.get(_.idReference) === idpRefernce)
        .getOrElse{
          val rop = insertByParent(ropMaster)
          setidReference(rop, idpRefernce)
          rop
        }
    } else
      throw ApiException(s"Для регистрации необходимо передать gid мастера")
  }

}


object Demo_Lesson7VCollectionApi extends ApiFactory[java.lang.Long, Demo_Lesson7VCollectionAro, Demo_Lesson7VCollectionApi]

class Demo_Lesson7VCollectionAro extends Demo_Lesson7VCollectionDro

class Demo_Lesson7VCollectionAta extends Demo_Lesson7VCollectionDta[Demo_Lesson7VCollectionAro, Demo_Lesson7VCollectionApi, Demo_Lesson7VCollectionAta]

object Demo_Lesson7VCollectionAta extends Demo_Lesson7VCollectionAta
