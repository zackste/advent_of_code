package org.aoc.puzzles.solutions.mine
package aoc2026

class Day1Test extends AocFlatTestBase(2026, 1, Day1):
  private val exampleData1 = exampleData(1)

  "Part 1" should "pass example 1" in {
    val result = testClass doPart1 exampleData1
    result should equal(186276)
  }
  it should "pass input" in {
    val result = testClass doPart1 inputData
    result should equal(11420235)
  }

  "Part 2" should "pass example 1" in {
    val result = testClass doPart2 exampleData1
    result should equal(193050)
  }
  it should "pass input" in {
    val result = testClass doPart2 inputData
    result should equal(54025476)
  }