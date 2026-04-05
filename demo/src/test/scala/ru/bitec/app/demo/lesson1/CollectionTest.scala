package ru.bitec.app.demo.lesson1

import ru.bitec.app.gtk.exception.AppException
import ru.bitec.app.gtk.lang.LangFunSuite

class CollectionTest extends LangFunSuite {

  /**
   * Массивы
   */
  test("Array") {
    val v = Array(1, 2, 3, 4)
    println(s"Array:${v.mkString(",")}")
  }

  /**
   * Наборы
   */
  test("Set") {
    val v = Set(1, 1, 2)
    println(s"Set:${v.mkString(",")}")
  }

  /**
   * Кортежи
   */
  test("Tuples") {
    //Создание кортежа
    val ingredient = ("Sugar", 25)
    //Распаковка кортежа
    val (name, quantity) = ingredient

    val ingredients = Array(ingredient)
    //Распаковка в анонимной функции
    ingredients.foreach{case (name, quantity) =>
      println(s"Из анонимной функции: $name:$quantity")
    }
    //Распаковка из опции
    ingredients.headOption match {
      case Some((name3, quantity3))=>
        println(s"Из опции: $name3:$quantity3")
      case _ =>
    }
  }

  /**
   * Карты
   */
  test("Map"){
    val map = Map("foo" -> "bar")
    println(s"Set:${map.toString()}")
  }

  /**
   * Опции
   */
  test("Option"){
    val numbers = Map("one" -> 1, "two" -> 2)
    //Пример взятия опционального значения
    numbers.get("two") match {
      case Some(v) =>
        println(s"Опциональное значение для two: $v")
      case _ => AppException("Ошибка в коде".ns).raise()
    }
  }

  /**
   * Комбинаторы
   */
  test("Combinators"){
    //Объявление массива номеров
    val numbers = Array(1.nn, 2.nn, 3.nn, 4.nn)
    //Преобразования массива номеров в массив строк
    val strings = numbers.map(_.toString())
    // Объявление карты
    val map = Map("steve" -> 100.nn, "bob" -> 101.nn, "joe" -> 201.nn)
    // Печать элементов массива
    strings.foreach { v =>
      println(s"Элемент массива: $v")
    }
    //Печать элементов карты
    //Выражение case ( k,v ) преобразовывает входящий кортеж
    //в переменные k,v
    map.foreach { case (k, v) =>
      println(s"Элемент карты: $k->$v")
    }
    //Фильтрация номеров
    val someNumbers = numbers.filter(_ >= 3.nn)
    //Группировка номеров по 2 элемента в группу
    val groupedNumbers = numbers.grouped(2).toArray
    //Поиск номера
    val num = numbers.find(_ === 2.nn).getOrElse(None.nn)
    //Сортировка номеров по убыванию
    val sortedNumbers = numbers.sortBy(_.desc)
    //Суммирование номеров с лева на право
    //Первый аргумент задает начальное значение
    val sum = numbers.foldLeft(0.nn)(_ + _)
    //Преобразование коллекции в строку через запятую и вывод на экран
    println(s"Отсортированная коллекция: ${sortedNumbers.mkString(",")}")
  }
}