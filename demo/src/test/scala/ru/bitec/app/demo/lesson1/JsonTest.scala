package ru.bitec.app.demo.lesson1

import ru.bitec.app.gtk.lang.{LangFunSuite, NNumber}

class Rows{
  var id: NNumber = _
}
/*
*Класс предоставляющий модель данных.
*/
class Data{
  val values: Array[Rows] = Array.empty
}

class JsonTest extends LangFunSuite {
  /**
   * Загрузка json
   */
  test("Load") {
    val data ="""{
      "values":[
        {"id":1},
        {"id":2},
        {"id":1},
        {"id":3}
      ]
    }""".ns.jsonToValue(classOf[Data])
  }
}