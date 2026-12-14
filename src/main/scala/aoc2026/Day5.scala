package org.aoc.puzzles.solutions.mine
package aoc2026

import scala.collection.mutable

object Day5 extends AocBase[Int, Int]:
  private var numberPattern = "^(\\d+)$".r
  private var multiplyPattern = "^\\*(\\d+)$".r
  private var dividePattern = "^/(\\d+)$".r
  private var replacePattern = "^(\\d+)->(\\d+)$".r

  override def doPart1(inputLines: Array[String]): Int = {
    val results: mutable.Set[Int] = mutable.Set()

    val buttons = "\\[(?<key>[^]]+)]".r.findAllMatchIn(inputLines.head).map(_.group("key")).toSeq
    println(f"Buttons: ${buttons.mkString(",")}")

    for
      button1 <- buttons
      button2 <- buttons
      button3 <- buttons
    do {
      var localTotal = 0
      Seq(button1, button2, button3).foreach {
        case numberPattern(num: String) => localTotal = localTotal * 10 + num.toInt
        case multiplyPattern(num: String) => localTotal = localTotal * num.toInt
        case dividePattern(num: String) => localTotal = localTotal / num.toInt
        case replacePattern(numOld: String, numNew: String) =>
          localTotal = localTotal.toString.replace(numOld, numNew).toInt
        case "oct" => localTotal = localTotal.toOctalString.toInt
        case "bksp" =>
          val newValue = localTotal.toString.init
          localTotal = if newValue.isEmpty then 0 else newValue.toInt
        case unknown => throw new Exception(f"Unknown: ${unknown.map(_.toByte)}")
      }
      println(f"$button1,$button2,$button3: $localTotal")
      results += localTotal
    }

    results.sum
  }

  /**
   * Gets the result of running the given button operation against the specified value.
   *
   * @param currentValue The value being updated.
   * @param button       The button being pressed.
   * @return The result of the operation.
   */
  private def doButton(currentValue: Int, button: String): Int = {
    val newValue = button match {
      case numberPattern(num: String) => currentValue * 10 + num.toInt
      case multiplyPattern(num: String) => currentValue * num.toInt
      case dividePattern(num: String) => currentValue / num.toInt
      case replacePattern(numOld: String, numNew: String) =>
        currentValue.toString.replace(numOld, numNew).toInt
      case "oct" => currentValue.toOctalString.toInt
      case "bksp" =>
        val trimmed = currentValue.toString.init
        if trimmed.isEmpty then 0 else trimmed.toInt
      case unknown => throw new Exception(f"Unknown: ${unknown.map(_.toByte)}")
    }
    if newValue.toString.length <= 4 then newValue else currentValue
  }

  override def doPart2(inputLines: Array[String]): Int = {
    val buttons = ("\\[(?<key>[^]]+)]".r findAllMatchIn inputLines.head map (_.group("key"))).toSeq
    println(f"Buttons: ${buttons.mkString(",")}")

    // Initialize the set to just the number keys since that's the minimum
    val results: mutable.Set[Int] =
      mutable.Set(buttons filter (_ matches "^\\d+$") map (_.toInt): _*)

    // Function to get the next non-combined set of results
    def nextButtons(): mutable.Set[Int] =
      results flatMap (value => buttons map (doButton(value, _)))

    // While the set is growing, continue to combine the next set of results into the total set
    var previousSize: Int = 0
    while
      results.size > previousSize
    do
      previousSize = results.size
      results ++= nextButtons()
      println(f"Answer set grew from $previousSize to ${results.size}")

    results.sum
  }