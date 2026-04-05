package ru.bitec.app.demo.lesson4

import ru.bitec.gtk.core.jpa.EntityAbst
import ru.bitec.app.btk.Btk_ClassApi
import ru.bitec.app.btk.eclipse.rdb._
import ru.bitec.app.gtk.eclipse.{BaseAtaImpl, BaseAta}
import ru.bitec.app.gtk.eclipse.api.{Api, Aro}
import ru.bitec.app.gtk.eclipse.navigation.Rop
import ru.bitec.app.gtk.eclipse.rdb._
import ru.bitec.app.gtk.eclipse.query.OQuery
import ru.bitec.app.gtk.lang._
import ru.bitec.app.gtk.eclipse.json.{JESegment, JEmbeddedDoc}
import ru.bitec.app.btk.class_.jidext.JIdExtApi
import ru.bitec.app.gtk.lang.json.JValue
import ru.bitec.app.btk.{Btk_DpiInjectionPkg, Btk_AttributeApi}
import ru.bitec.app.btk.class_.attr.AttrApi

trait Demo_Lesson4MixinDpi[ARO <: Demo_Lesson4MixinDro, API <: Demo_Lesson4MixinDpi[ARO, API, ATA], ATA <: Demo_Lesson4MixinDta[ARO, API, ATA]] extends MixinApi[java.lang.Long, ARO, API]  with JIdExtApi[EntityAbst,java.lang.Long, ARO] with AttrApi[java.lang.Long, ARO] {
  
  protected def entityAta: ATA
  
  type DpiRop = Rop[java.lang.Long, Demo_Lesson4MixinDro]
  
  override def entityClass: Class[_ <: EntityAbst] = classOf[Demo_Lesson4Mixin]
  
  private var _idClass: NLong = None.nl
  
  override def idClass: NLong = {
    if (_idClass.isNull)
      _idClass = Btk_ClassApi().findByMnemoCode(entityClass.getSimpleName.ns)
    _idClass
  }
  
  private lazy val thisDpi = this
  override def insertByParent(ropParent: AnyRop): ApiRop = {
    dpi.insertByParent(ropParent)
  }
  
  private def superInsertByParent(ropParent: AnyRop): ApiRop = {
    super.insertByParent(ropParent)
  }
  
  trait Demo_Lesson4MixinDpiSetter {
  
  
  private lazy val defaultValuesOnInsert = Btk_AttributeApi().dpiGetDefaultValues(idClass, false)
  
   def insertByParent(ropParent: AnyRop): ApiRop = {
    Btk_DpiInjectionPkg().beforeInsert(idClass)
    superInsertByParent(ropParent) :/ { rop =>
      
      if (defaultValuesOnInsert.jexlValueMap.nonEmpty) {
        val valueMap = scala.collection.mutable.HashMap[String, Any]()
        for ((attrName, valueFunc) <- defaultValuesOnInsert.jexlValueMap) {
          valueMap(attrName.get) = valueFunc().get
        }
      
        valueMap("rop") = rop
        valueMap("dpi") = dpi
      
        defaultValuesOnInsert.jexlCompiledScript.eval(valueMap)
      }
      
      if (defaultValuesOnInsert.jsonValueMap.nonEmpty) {
        val jObj = parseObjAttrs(rop).asJEObject
        for ((attrName, valueFunc) <- defaultValuesOnInsert.jsonValueMap) {
          jObj.set(attrName, JValue(valueFunc().get))
        }
      }
                 
      Btk_DpiInjectionPkg().afterInsert(rop)
      rop
    }
  }
             
    def setgidRef(rop: ApiRop, value: NGid): Unit = {
      val oldValue = rop.get(_.gidRef)
      beforeSetter(rop, "gidRef")
      Btk_DpiInjectionPkg().beforeSetter(rop, value, oldValue, "setgidRef")
      rop :> (r => r.gidRef = value)
      Btk_DpiInjectionPkg().afterSetter(rop, value, oldValue, "setgidRef")
      afterSetter(rop, "gidRef")
    }
    def setsNumDoc(rop: ApiRop, value: NString): Unit = {
      val oldValue = rop.get(_.sNumDoc)
      beforeSetter(rop, "sNumDoc")
      Btk_DpiInjectionPkg().beforeSetter(rop, value, oldValue, "setsNumDoc")
      rop :> (r => r.sNumDoc = value)
      Btk_DpiInjectionPkg().afterSetter(rop, value, oldValue, "setsNumDoc")
      afterSetter(rop, "sNumDoc")
    }
    def setdDoc(rop: ApiRop, value: NDate): Unit = {
      val oldValue = rop.get(_.dDoc)
      beforeSetter(rop, "dDoc")
      Btk_DpiInjectionPkg().beforeSetter(rop, value, oldValue, "setdDoc")
      rop :> (r => r.dDoc = value)
      Btk_DpiInjectionPkg().afterSetter(rop, value, oldValue, "setdDoc")
      afterSetter(rop, "dDoc")
    }
    def setidClass(rop: ApiRop, value: NLong): Unit = {
      val oldValue = rop.get(_.idClass)
      beforeSetter(rop, "idClass")
      Btk_DpiInjectionPkg().beforeSetter(rop, value, oldValue, "setidClass")
      rop :> (r => r.idClass = value)
      Btk_DpiInjectionPkg().afterSetter(rop, value, oldValue, "setidClass")
      afterSetter(rop, "idClass")
    }
  }
  
  object Demo_Lesson4MixinDpiSetter extends Demo_Lesson4MixinDpiSetter
  
  def dpi: Demo_Lesson4MixinDpiSetter = Demo_Lesson4MixinDpiSetter
  
  def setgidRef(rop: ApiRop, value: NGid): Unit = dpi.setgidRef(rop, value)
  def setsNumDoc(rop: ApiRop, value: NString): Unit = dpi.setsNumDoc(rop, value)
  def setdDoc(rop: ApiRop, value: NDate): Unit = dpi.setdDoc(rop, value)
  def setidClass(rop: ApiRop, value: NLong): Unit = dpi.setidClass(rop, value)
  
  protected def beforeSetter(rop: ApiRop, attrName: String): Unit = {
  }
  protected def afterSetter(rop: ApiRop, attrName: String): Unit = {
  }
}

trait Demo_Lesson4MixinDro extends DEntityAro[java.lang.Long]{
  def gidRef: NGid = NGid(key.asInstanceOf[String])
  def gidRef_=(value: NGid): Unit = key = value.get
  def sNumDoc: NString = NString(get("sNumDoc"))
  def sNumDoc_=(value: NString):Unit = set("sNumDoc",value.get)
  def dDoc: NDate = NDate(get("dDoc"))
  def dDoc_=(value: NDate):Unit = set("dDoc",value.get)
  def idClass: NLong = NLong(get("idClass"))
  def idClass_=(value: NLong):Unit = set("idClass",value.get)
}

trait Demo_Lesson4MixinDta[ARO <: Aro[java.lang.Long], API <: Api[java.lang.Long, ARO], ATA <: BaseAtaImpl[java.lang.Long, ARO, API]] extends BaseAta[java.lang.Long, ARO, API, ATA]{
  val gidRef = gidColumn("gidRef")
  val sNumDoc = stringColumn("sNumDoc")
  val dDoc = dateColumn("dDoc")
  val idClass = longColumn("idClass")
}
