package ru.bitec.app.demo.lesson1

import org.apache.commons.jexl3.{JexlBuilder, JexlEngine, MapContext}
import ru.bitec.app.gtk.lang.LangFunSuite

class JexlTest extends LangFunSuite {
  val jexl: JexlEngine = new JexlBuilder().create()
  /**
   * Выполнение jexl выражения
   * @param jexlString строка с jexl выражением
   * @param jexlContext контекст jexl,
           где контекст это набор переменных и функций, доступных в выражении.
   * @return результат выполнения jexl
   */
  def evaluateJexl(jexlString: String, jexlContext: MapContext): AnyRef = {
    val e = jexl.createExpression(jexlString)
    val o = e.evaluate(jexlContext)
    o
  }
  test("eval_jexl") {
    //Контекст выполнения содержит переменные доступные jexl выражению
    //в момент выполнения
    val jc = new MapContext()
    //Задает переменную a в контексте выполнения
    jc.set("a",1)
    //Задает переменную b в контексте выполнения
    jc.set("b",2)
    assert(evaluateJexl("a + b", jc) == 3)
  }
}