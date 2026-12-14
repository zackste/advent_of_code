package org.aoc.puzzles.solutions.mine

import org.scalatest.Inspectors._

abstract class StandardAocTestBase[T <: AocBase[TPart1, TPart2], TPart1, TPart2]
(year: Int, day: Int, testClass: T)
(part1ExpectedResult: TPart1, part1Examples: (Int | String, TPart1)*)
(part2ExpectedResult: TPart2, part2Examples: (Int | String, TPart2)*)
  extends AocFlatTestBase[T](year, day, testClass):

  behavior of "Part 1"
  var inlineExampleCount = 0
  forEvery(part1Examples) { data =>
    val example = data._1 match
      case value: String => value split '\n'
      case value: Int => exampleData(PartNumber.Part1, value)
    val descriptor = data._1 match
      case value: String =>
        inlineExampleCount += 1
        f"inline $inlineExampleCount"
      case value: Int => value
    it should f"pass example $descriptor" in {
      withClue(f"Example data being used:\n${data._1}\n") {
        testClass doPart1 example should equal(data._2)
      }
    }
  }
  it should "pass input" in {
    testClass doPart1 inputData should equal(part1ExpectedResult)
  }

  behavior of "Part 2"
  inlineExampleCount = 0
  forEvery(part2Examples) { data =>
    val example = data._1 match
      case value: String => value split '\n'
      case value: Int => exampleData(PartNumber.Part2, value)
    val descriptor = data._1 match
      case value: String =>
        inlineExampleCount += 1
        f"inline $inlineExampleCount"
      case value: Int => value
    it should f"pass example $descriptor" in {
      withClue(f"Example data being used:\n${data._1}\n") {
        testClass doPart2 example should equal(data._2)
      }
    }
  }
  it should "pass input" in {
    testClass doPart2 inputData should equal(part2ExpectedResult)
  }
