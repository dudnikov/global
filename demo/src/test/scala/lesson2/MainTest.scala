package lesson2

import ru.bitec.app.demo.lesson2.Demo_Lesson2DemoClassApi
import ru.bitec.app.gtk.eclipse.api.ApiTest

class MainTest extends ApiTest {

  test("ormexamples"){
    val test = Demo_Lesson2DemoClassApi().ASelectExample()
    test
  }

}
