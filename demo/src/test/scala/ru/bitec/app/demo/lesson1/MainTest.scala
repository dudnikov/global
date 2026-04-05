package ru.bitec.app.demo.lesson1

import ru.bitec.app.gtk.lang.LangFunSuite

class MainTest extends LangFunSuite {
  /**
   * Объявление null типов
   */
  test("NullTypes") {
    val nvNumber = "1.3".nn
    val nvNullNumber = None.nn
    val nvDate = "21.11.2003 00:00:00".nd
    val nvNullString = None.nn
    val nvEmptyString = "".ns
    assert(nvNullString != nvEmptyString)
    assert((nvNumber + 1.nn) === "2.3".nn)
    assert((nvNullNumber + 1.nn).isNull)
    assert((nvDate + 1.day).asNDate() === "22.11.2003".nd)
  }
}