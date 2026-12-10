package org.aoc.puzzles.solutions.mine
package aoc2026

object Day3 extends AocBase[Int, Int]:
  override def doPart1(inputLines: Array[String]): Int = {
//    println(inputLines.mkString("\n"))

    val maxSquareSize = Math.min(inputLines.length, inputLines(0).length)
    var count = 0
    for
      size <- 1 until maxSquareSize
      row <- 0 until inputLines.length - size
      col <- 0 until inputLines(0).length - size
    do {
//      if col == 0 && row == 0 then println(f"For size $size")
//      if col == 0 then print(f"$row: ")
      val isTreeGrid = Seq(
        inputLines(row)(col),
        inputLines(row)(col + size),
        inputLines(row + size)(col),
        inputLines(row + size)(col + size)
      ).forall(c => c == '#')
      if isTreeGrid then count += 1
//      printf(if isTreeGrid then "T" else "F")
//      if col == inputLines(0).length - size - 1 then println()
    }

    count
  }

  override def doPart2(inputLines: Array[String]): Int = {
    println(inputLines.mkString("\n"))

    val maxSquareSize = Math.min(inputLines.length, inputLines(0).length)
    var count = 0
    for
      size <- 1 until maxSquareSize
      row <- 0 until inputLines.length - size
      col <- 0 until inputLines(0).length - size
      rot <- 0 until size
    do {
//      if col == 0 && row == 0 then println(f"For size $size")
//      if col == 0 then print(f"$row: ")
      val isTreeGrid = Seq(
        inputLines(row)(col + rot),
        inputLines(row + rot)(col + size),
        inputLines(row + size - rot)(col),
        inputLines(row + size)(col + size - rot)
      ).forall(c => c == '#')
      if isTreeGrid then count += 1
//      printf(if isTreeGrid then "T" else "F")
//      if col == inputLines(0).length - size - 1 then println()
    }

    count
  }
