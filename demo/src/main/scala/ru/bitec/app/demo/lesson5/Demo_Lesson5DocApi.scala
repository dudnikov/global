package ru.bitec.app.demo.lesson5

import ru.bitec.app.btk._
import ru.bitec.app.gtk.eclipse.api.ApiFactory
import ru.bitec.app.gtk.exception.AppException
import ru.bitec.app.gtk.lang.{NLong, NString}

import scala.collection.mutable.ArrayBuffer

class Demo_Lesson5DocApi extends Demo_Lesson5DocDpi[Demo_Lesson5DocAro, Demo_Lesson5DocApi, Demo_Lesson5DocAta] {
  override protected def entityAta: Demo_Lesson5DocAta = Demo_Lesson5DocAta

  //регистрация типов
  def regObjectType(): Unit = {
    session.commit()
    Btk_Pkg().setRWSharedUOWEditType()

    var idvOT = Btk_ObjectTypeApi().register(spCode = "Demo_Lesson5DocA"
      , spCaption = "Тип А"
      , spShortCaption = "Документ А"
      , idpRefClass = idClass
      , bpIsDefault = 1.nn)
    Btk_ObjectTypeTabApi().registerTab(
      idpObjectType = idvOT,
      idpTab = Btk_TabApi().findByMnemoCode("Demo_Lesson5DocDetAvi.List_idDoc"),
      npOrder = 10.nn
    )

    Btk_ObjectTypeTabApi().registerTab(
      idpObjectType = idvOT,
      idpTab = Btk_TabApi().findByMnemoCode("Demo_Lesson5DocAvi.Card_ObjectAttr"),
      npOrder = 20.nn
    )

    Btk_ObjectTypeTabApi().registerTab(
      idpObjectType = idvOT,
      idpTab = Btk_TabApi().findByMnemoCode("Btk_ObjectStateHistoryAvi.List_GidObj"),
      npOrder = 30.nn
    )

    Btk_StateChangeApi().registerForObjectType(idvOT, List(
      "Create" -> "Agreed",
      "Agreed" -> "Executed",
      "Agreed" -> "Create",
      "Executed" -> "Create",
      "Executed" -> "Agreed"
    ))

    idvOT = Btk_ObjectTypeApi().register(spCode = "Demo_Lesson5DocB"
      , spCaption = "Тип Б"
      , spShortCaption = "Документ Б"
      , idpRefClass = idClass
      , bpIsDefault = 0.nn)

    Btk_ObjectTypeTabApi().registerTab(
      idpObjectType = idvOT,
      idpTab = Btk_TabApi().findByMnemoCode("Demo_Lesson5DocDetAvi.List_idDoc"),
      npOrder = 10.nn
    )

    Btk_ObjectTypeTabApi().registerTab(
      idpObjectType = idvOT,
      idpTab = Btk_TabApi().findByMnemoCode("Demo_Lesson5DocAvi.Card_ObjectAttr"),
      npOrder = 20.nn
    )

    Btk_ObjectTypeTabApi().registerTab(
      idpObjectType = idvOT,
      idpTab = Btk_TabApi().findByMnemoCode("Btk_ObjectStateHistoryAvi.List_GidObj"),
      npOrder = 30.nn
    )

    Btk_StateChangeApi().registerForObjectType(idvOT, List(
      "Create" -> "Agreed",
      "Agreed" -> "Executed",
      "Agreed" -> "Create",
      "Executed" -> "Create",
      "Executed" -> "Agreed"
    ))
  }

  //регистрация состояний
  def regState(): Unit = {
    session.commit()
    Btk_Pkg().setRWSharedUOWEditType()
    //первоначальное состояние
    Btk_ClassStateApi().register(
      idpMasterClass = idClass,
      spSystemName = "Create",
      spCaption = "Оформляется",
      bpStartState = 1.nn,
      npOrer = 100.nn
    )
    session.flush()
    Btk_ClassStateApi().register(
      idpMasterClass = idClass,
      spSystemName = "Agreed",
      spCaption = "Согласуется",
      bpStartState = 0.nn,
      npOrer = 200.nn)
    Btk_ClassStateApi().register(
      idpMasterClass = idClass,
      spSystemName = "Executed",
      spCaption = "Выполнен",
      bpStartState = 0.nn,
      npOrer = 300.nn
    )
  }

  //регистрация закладок
  def regTab(): Unit = {
    session.commit()
    Btk_Pkg().setRWSharedUOWEditType()

    Btk_TabApi().register(
      spCaption = "Позиции",
      spSel = "gtk-Demo_Lesson5DocDetAvi",
      spRep = "List_idDoc",
      idprefClass = idClass
    )

    Btk_TabApi().register(
      spCaption = "Объектные характеристики",
      spSel = "gtk-Demo_Lesson5DocAvi",
      spRep = "Card_ObjectAttr",
      idprefClass = idClass
    )

    Btk_TabApi().register(
      spCaption = "История состояний",
      spSel = "gtk-Btk_ObjectStateHistoryAvi",
      spRep = "List_GidObj",
      idprefClass = idClass
    )
  }

  override def calcHeadLine(idp: NLong): NString = {
    var svHeadLine = NString()
    if (idp.isNotNull) {
      load(idp) :> { aro =>
        if (aro != null) {
          svHeadLine = s"${Btk_ObjectTypeApi().getShortCaption(aro.idObjectType).nvl(Btk_ClassApi().getHeadLine(aro.idClass))} №" ++ aro.sNumDoc.nvl("") ++ " от " ++ aro.dDoc.toString("dd.MM.yyyy").nvl("")
        }
      }
    }
    svHeadLine
  }

  //noDel

  /**
   * пересчет общей массы от позиций
   *
   * @param rop
   */
  def calcMassByColl(rop: ApiRop): Unit = {
    val nvValue = Demo_Lesson5DocDetApi().refreshByParent(rop).map(_.get(_.nMass).nvl(0.nn)).reduceLeftOption(_ + _).getOrElse(0.nn)
    setnMass(rop, nvValue)
  }


  override def insert(): ApiRop = {
    super.insert :/ { rop =>
      setidObjectType(rop, Btk_ObjectTypeApi().getDefaultObjType(idClass))
      rop
    }
  }

  override def delete(rop: ApiRop): Unit = {
    if (rop.get(_.idStateMC).isDistinct(100.nn))
      throw AppException("Нельзя удалять документ, так как он находится не в состоянии оформляется!")
    super.delete(rop)
  }

  override def setidState(rop: ApiRop, value: NLong): Unit = {
    val nvStateFrom = rop.get(_.idStateMC)
    val nvStateTo = Btk_ClassStateApi().getOrder(value)
    if (nvStateTo >= 200.nn && nvStateFrom < 200.nn) {
      validateDoc(rop)
    }

    if (nvStateTo >= 300.nn && nvStateFrom < 300.nn) {
      setbTrans(rop, 1.nn)
    } else if (nvStateTo < 300.nn && nvStateFrom >= 300.nn) {
      setbTrans(rop, 0.nn)
    }

    super.setidState(rop, value)

  }

  def validateDoc(rop: ApiRop): Unit = {
    val avError = ArrayBuffer[NString]()
    val avAttr = ArrayBuffer[NString]()
    if (rop.get(_.dDoc).isNull)
      avAttr += "дата"
    if (rop.get(_.idPerson).isNull)
      avAttr += "физ. лицо"
    if (avAttr.nonEmpty) {
      avError += s"не заполнены атрибуты: ${avAttr.mkString(",")}"
      avAttr.clear()
    }

    if (Demo_Lesson5DocDetApi().refreshByParent(rop).isEmpty)
      avError += s"не заполнены позиции"


    Demo_Lesson5DocDetApi().refreshByParent(rop).foreach { ropDet =>
      val avAttrDet = ArrayBuffer[NString]()
      if (ropDet.get(_.sCaption).isNull)
        avAttrDet += "наименование"
      if (ropDet.get(_.nWeight).isNull)
        avAttrDet += "вес"
      if (!(ropDet.get(_.nQty) > 0.nn))
        avAttrDet += "количество"

      if (avAttrDet.nonEmpty) {
        avAttr += s"позиция №${ropDet.get(_.nRow)} - ${avAttrDet.mkString(",")}"
      }
    }

    if (avAttr.nonEmpty)
      avError += s"в позициях не заполнены атрибуты: ${avAttr.mkString(",")}"

    if (avError.nonEmpty) {
      throw AppException(s"В документе ${getHeadLine(rop.get(_.id))} при проверке произошли следующие ошибки:\n${avError.mkString("\n")}")
    }
  }
}


object Demo_Lesson5DocApi extends ApiFactory[java.lang.Long, Demo_Lesson5DocAro, Demo_Lesson5DocApi]

class Demo_Lesson5DocAro extends Demo_Lesson5DocDro

class Demo_Lesson5DocAta extends Demo_Lesson5DocDta[Demo_Lesson5DocAro, Demo_Lesson5DocApi, Demo_Lesson5DocAta]

object Demo_Lesson5DocAta extends Demo_Lesson5DocAta
