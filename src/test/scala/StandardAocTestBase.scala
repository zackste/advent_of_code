package org.aoc.puzzles.solutions.mine

import org.scalatest.Inspectors._

abstract class StandardAocTestBase[T <: AocBase[TPart1, TPart2], TPart1, TPart2]
(year: Int, day: Int, testClass: T)
(part1ExpectedResult: TPart1, part1Examples: (Int, TPart1)*)
(part2ExpectedResult: TPart2, part2Examples: (Int, TPart2)*)
  extends AocFlatTestBase[T](year, day, testClass):

  behavior of "Part 1"
  forEvery(part1Examples) { data =>
    it should f"pass example ${data._1}" in {
      testClass doPart1 exampleData(PartNumber.Part1, data._1) should equal(data._2)
    }
  }
  it should "pass input" in {
    testClass doPart1 inputData should equal(part1ExpectedResult)
  }

  behavior of "Part 2"
  forEvery(part2Examples) { data =>
    it should f"pass example ${data._1}" in {
      testClass doPart2 exampleData(PartNumber.Part2, data._1) should equal(data._2)
    }
  }
  it should "pass input" in {
    testClass doPart2 inputData should equal(part2ExpectedResult)
  }
