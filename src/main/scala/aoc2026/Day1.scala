package org.aoc.puzzles.solutions.mine
package aoc2026

import math._

object Day1 extends AocBase[Int, Int]:
  override def doPart1(inputLines: Array[String]): Int = {
    val ordered = inputLines
      .groupBy(v => v)
      .map(kvp => (kvp._1.toInt, kvp._2.length))
      .toSeq.sortBy(_._2)(Ordering.Int.reverse)

    System.out.println(ordered.take(10).mkString(","))

    ordered
      .take(3)
      .toMap.keys
      .product
  }

  override def doPart2(inputLines: Array[String]): Int = {
    val ordered = inputLines
      .groupBy(v => v)
      .map(kvp => (kvp._1.toInt, kvp._2.length))
      .toSeq.sortBy(_._2)

    System.out.println(ordered.take(10).mkString(","))

    ordered
      .take(3)
      .toMap.keys
      .product
  }