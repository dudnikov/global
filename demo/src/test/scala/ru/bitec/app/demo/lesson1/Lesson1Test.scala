package ru.bitec.app.demo.lesson1

import ru.bitec.app.gtk.lang.{LangFunSuite, NDate, NNumber, NString}
import org.apache.commons.jexl3.introspection.JexlPermissions
import org.apache.commons.jexl3.{JexlBuilder, MapContext}

class Member {
  var memid: NNumber = _
  var surname: NString = _
  var firstname: NString = _
  var address: NString = _
  var zipcode: NNumber = _
  var telephone: NString = _
  var recommendedby: NNumber = _
  var joindate: NDate = _
}

class MembersData {
  val members: Array[Member] = Array.empty
}

class Lesson1Test extends LangFunSuite{
  def addOneHour(date: NDate): NDate = {
    date + 1.hour
  }

  def isMemidLess(m1: Member, m2: Member): Boolean = {
    m1.memid < m2.memid
  }

  def compareMembersJexl(mem1: Member, mem2: Member): Boolean = {
    val jexl = new JexlBuilder().permissions(JexlPermissions.UNRESTRICTED).create()

    val jc = new MapContext()
    jc.set("m1", mem1)
    jc.set("m2", mem2)

    val jexlString = "m1.memid() > m2.memid()"

    val e = jexl.createExpression(jexlString)
    val o = e.evaluate(jc).asInstanceOf[Boolean]
    o
  }

  test("Json Serialization Test") {
    println("Json Serialization Test ...")

    val jsonSource =
      """{
        "members":[
           {"memid":0,"surname":"GUEST","firstname":"GUEST","address":"GUEST","zipcode":0,"telephone":"(000) 000-0000","recommendedby":null,"joindate":"01.07.2012 00:00:00"},
           {"memid":1,"surname":"Smith","firstname":"Darren","address":"8 Bloomsbury Close, Boston","zipcode":4321,"telephone":"555-555-5555","recommendedby":null,"joindate":"02.07.2012 12:02:05"},
           {"memid":2,"surname":"Smith","firstname":"Tracy","address":"8 Bloomsbury Close, New York","zipcode":4321,"telephone":"555-555-5555","recommendedby":null,"joindate":"02.07.2012 12:08:23"},
           {"memid":3,"surname":"Rownam","firstname":"Tim","address":"23 Highway Way, Boston","zipcode":23423,"telephone":"(844) 693-0723","recommendedby":null,"joindate":"03.07.2012 09:32:15"},
           {"memid":4,"surname":"Joplette","firstname":"Janice","address":"20 Crossing Road, New York","zipcode":234,"telephone":"(833) 942-4710","recommendedby":1,"joindate":"03.07.2012 10:25:05"}
        ]
    }"""

    val data = jsonSource.ns.jsonToValue(classOf[MembersData])

    /*
    val sortedMembers = data.members.sortWith(isMemidLess)

    sortedMembers.foreach { m =>
      println(s"id: ${m.memid}, фамилия: ${m.surname}")
    }
    */

    /*
    val firstMember = data.members(0)
    val thirdMember = data.members(2)

    val jexlResult = compareMembersJexl(firstMember, thirdMember)

    println(s"результат id ${firstMember.memid} < id ${thirdMember.memid}: $jexlResult")
    */

    // Сортировка при помощи jexl
    println("Сортировка при помощи jexl")

    val sortedMembers = data.members.sortWith(compareMembersJexl)
    sortedMembers.foreach { m =>
      println(s"id: ${m.memid}, фамилия: ${m.surname}")
    }

    println("Test success!")
  }
}
