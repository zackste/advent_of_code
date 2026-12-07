package org.aoc.puzzles.solutions.mine

import utilities.Resources.{readExample, readInput, readPartNumberExample}

import org.scalactic.NameUtil.{parseSimpleName, stripDollars}
import org.scalatest.flatspec.AnyFlatSpec
import org.scalatest.matchers.should.Matchers

abstract class AocFlatTestBase[T](year: Int, day: Int, val testClass: T)
  extends AnyFlatSpec with Matchers:
  val inputData: Array[String] = readInput(year, day)

  def exampleData(number: Int): Array[String] = readExample(year, day, number)

  def exampleData(partNumber: PartNumber, exampleNumber: Int): Array[String] =
    readPartNumberExample(year, day, partNumber, exampleNumber)

  "Input data" should "be valid" in {
    inputData should not be null
    inputData.length should be >= 1
    inputData.exists(_.trim.nonEmpty) should equal(true)
  }

  override def suiteName: String = f"${stripDollars(parseSimpleName(this.getClass.getPackageName))}.${super.suiteName}"