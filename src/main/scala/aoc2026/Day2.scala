package org.aoc.puzzles.solutions.mine
package aoc2026

object Day2 extends AocBase[Int, Int]:
  override def doPart1(inputLines: Array[String]): Int = {
    val line = inputLines(0)
    val path = "roygbv"

    val initial = if (line(0) == path(0)) path.length else 0

    //    println(line.map(a => f"$a\n").mkString)
    initial + line.map(path indexOf _).reduce((a, b) => {
      val distance = (b + path.length - (a % path.length)) % path.length
      val result = a + (if (distance == 0) path.length else distance)
      //      println(f"$line: ($a, $b) -> distance ---> $result")
      result
    })
  }

  override def doPart2(inputLines: Array[String]): Int = {
    val line = inputLines(0)
    val path = "roygbv"
    val pathByDistanceFromStart = path.tail + path.head

    println(line)

    val instructionValues = pathByDistanceFromStart.reverse map { location =>
      (location, line count (_ == location))
    } filter (_._2 > 0)
    // Use a dummy tuple as the accumulator so we can track the previous instruction type.
    val finalValue = instructionValues.fold('r', 0) {
      case (left, right) =>
        // Calculate the difference in positions from the last instruction type.
        // patternLength - (lastIndex - nextIndex + patternLength) % patternLength
        val instructionDistance = path.length - (
          (pathByDistanceFromStart.indexOf(left._1) - pathByDistanceFromStart.indexOf(right._1) + path.length)
            % path.length
          )
        // Now add the standard 6 * the count minus 1 since we just accounted for the 1 position we're skipping.
        // (commandCount - 1) * patternLength + instructionDistance
        println(f"(${left._2}, ${right._1}): (${right._1}, (${(right._2 - 1) * 6} + $instructionDistance))")
        (right._1, left._2 + (right._2 - 1) * 6 + instructionDistance)
    }

    println(finalValue._2)
    finalValue._2
  }