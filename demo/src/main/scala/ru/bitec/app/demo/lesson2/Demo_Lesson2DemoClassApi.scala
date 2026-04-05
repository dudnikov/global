package ru.bitec.app.demo.lesson2

import ru.bitec.app.gtk.eclipse.api.ApiFactory
import ru.bitec.app.gtk.eclipse.rdb.index.TxIndex
import ru.bitec.app.gtk.lang.{NDate, NLong, NNumber, NString}

class Demo_Lesson2DemoClassApi extends Demo_Lesson2DemoClassDpi[Demo_Lesson2DemoClassAro, Demo_Lesson2DemoClassApi, Demo_Lesson2DemoClassAta] {
  override protected def entityAta: Demo_Lesson2DemoClassAta = Demo_Lesson2DemoClassAta

  lazy val txsCode = TxIndex(entityAta.Type)(_.sCode)

  def register(spCode:NString,
               spTestString:NString = NString(),
               npTestNumber:NNumber = NNumber(),
               idpTestLink:NLong = NLong(),
               dpTestDate:NDate = NDate(),
               bpTestCheckBox:NNumber = NNumber()
              ): Unit ={
    val rop = txsCode.byKey(spCode).headOption match {
      case Some(rop) => rop
      case None =>
        val rop = insert()
        setsCode(rop,spCode)
        rop
    }
    if(spTestString.isNotNullOrEmpty) setsTestString(rop,spTestString)
    if(npTestNumber.isNotNull) setnTestNumber(rop,npTestNumber)
    if(idpTestLink.isNotNull) setidTestLink(rop,idpTestLink)
    if(dpTestDate.isNotNull) setdTestDate(rop,dpTestDate)
    if(bpTestCheckBox.isNotNull) setbTestCheckBox(rop,bpTestCheckBox)
    rop.get(_.id)
  }

  def getRecordWithReferences(): List[NString] ={
    ASQL"""select t.sCode
           from Demo_Lesson2DemoClass t
           left join Btk_Class t2 on t.idTestLink = t2.id
           where t2.sSupertype = 'Reference'""".as(nStr("sCode").*)
  }

  case class TestData(var sTestString:NString,
                      var nTestNumber:NNumber,
                      var idTestLink:NLong,
                      var dTestDate:NDate,
                      var bTestCheckBox:Boolean
                     )

  def ASelectExample(): Unit ={
    val listTestData = collection.mutable.ListBuffer[TestData]()
    for (rv <- new ASelect {
      val sTestString = asNString("sTestString")
      val nTestNumber = asNNumber("nTestNumber")
      val idTestLink = asNLong("idTestLink")
      val dTestDate = asNDate("dTestDate")
      val bTestCheckBox = asNNumber("bTestCheckBox")
      SQL"""select t.sTestString,
                  t.nTestNumber,
                  t.idTestLink,
                  t.dTestDate,
                  t.bTestCheckBox
            from Demo_Lesson2DemoClass t
            left join Btk_Class t2 on t.idTestLink = t2.id
            where t2.sSupertype = 'Reference'
                  """
    }) {
      listTestData += TestData(rv.sTestString(),rv.nTestNumber(),rv.idTestLink(),rv.dTestDate(),rv.bTestCheckBox().toBoolean)
    }
    listTestData.toList
  }
}


object Demo_Lesson2DemoClassApi extends ApiFactory[java.lang.Long, Demo_Lesson2DemoClassAro, Demo_Lesson2DemoClassApi]

class Demo_Lesson2DemoClassAro extends Demo_Lesson2DemoClassDro

class Demo_Lesson2DemoClassAta extends Demo_Lesson2DemoClassDta[Demo_Lesson2DemoClassAro, Demo_Lesson2DemoClassApi, Demo_Lesson2DemoClassAta]

object Demo_Lesson2DemoClassAta extends Demo_Lesson2DemoClassAta
