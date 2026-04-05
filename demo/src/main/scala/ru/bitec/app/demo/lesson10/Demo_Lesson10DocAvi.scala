package ru.bitec.app.demo.lesson10

import ru.bitec.app.btk.Btk_AdminPkg
import ru.bitec.app.demo.lesson10.fireworks.Demo_Lesson10FireworksAvi
import ru.bitec.app.gtk.exception.AppException
import ru.bitec.app.gtk.gl._
import ru.bitec.gtk.core.AvmFile
import ru.bitec.app.gtk.gl.Recs
import ru.bitec.app.gtk.gl.avi.{Oper, Setter}
import ru.bitec.gtk.core.gl.meta.pojo.opers.PrivilegeTypes

object Demo_Lesson10DocAvi extends Demo_Lesson10DocAvi

@AvmFile(name = "Demo_Lesson10Doc.avm.xml")
class Demo_Lesson10DocAvi extends Demo_Lesson10DocDvi {

  override def list(): List = {
    new List {
      override def meta = this
    }
  }

  override def card(): Card = {
    new Card {
      override def meta = this
    }
  }

  override def lookup(): Lookup = {
    new Lookup {
      override def meta = this
    }
  }

  def card_ObjectAttr(): Card_ObjectAttr = {
    new Card_ObjectAttr {
      override def meta = this
    }
  }

  trait Default extends super.Default {
    @AcPrivilegeType(PrivilegeTypes.Read)
    override def extraOperations(): Unit = super.extraOperations()
  }

  trait List extends Default with super.List {
    @Oper(active = true)
    override def extraOperations(): Unit = super.extraOperations()

    @Oper(caption = "Интерактивная операция", order = 10, headOperation = "extraOperations")
    def operInter(): Unit = {

    }

    @Oper(caption = "Операция в группе чтения", order = 20, headOperation = "extraOperations")
    @AcPrivilegeType(PrivilegeTypes.Read)
    def operRead(): Unit = {

    }

    @Oper(caption = "Операция в отдельном элементе", order = 30, headOperation = "extraOperations")
    @AcPrivilegeType(PrivilegeTypes.Read)
    @AcItemRep(name = "Separate")
    def operItem(): Unit = {
      Demo_Lesson10VCollectionAvi.list_ForChoose().newForm().params(Map("gid_dz" -> thisRop().gid)).openModal()
    }

    @Oper(caption = "Операция с объектной привилегией", order = 40, headOperation = "extraOperations")
    @AcPrivilegeType(PrivilegeTypes.Read)
    def operObjPriv(): Unit = {
      if (session.user().isSuperUser) {
        Demo_Lesson10FireworksAvi.html().newForm().openModal()
      } else {
        if (Btk_AdminPkg().hasObjPriv("Demo_Lesson10Doc", "demoPriv")) {
          dialogs.showMessage("Права есть")
        } else {
          throw AppException("У вас не хватает прав")
        }
      }
    }
  }

  trait Card extends Default with super.Card

  trait Lookup extends Default with super.Lookup

  trait Card_ObjectAttr extends super.Default with super.Card_ObjectAttr

}