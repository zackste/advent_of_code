package org.aoc.puzzles.solutions.mine
package utilities

import scala.io.Source

object Resources:
  def readExample(year: Int, day: Int, number: Int): Array[String] =
    readPuzzleResource(buildPath(year, day, s"example$number"))

  def readExample(year: Int, day: Int, subfolder: String, number: Int): Array[String] =
    readPuzzleResource(buildPath(year, day, s"$subfolder/example$number"))

  /**
   * Reads an example file in a "Part#" subfolder". If the file doesn't exist in the subfolder, it falls back to
   * `readExample` logic and searches the default folder, ignoring the "Part#" folder.
   *
   * @param year          The year folder in which the example exists. This will be turned into "aoc#".
   * @param day           The day folder in which the example exists. This will be turned into "Day#".
   * @param partNumber    The part number folder in which the example may exist. This will be turned into text directly.
   *                      If the example doesn't exist in this folder or the folder doesn't exist, this piece is ignored
   *                      as if `readExample` was called instead.
   * @param exampleNumber The number of the example file. This will be turned into "example#.txt".
   * @return The full contents of the file parsed as an array of strings using the default encoding scheme.
   */
  def readPartNumberExample(year: Int, day: Int, partNumber: PartNumber, exampleNumber: Int): Array[String] = {
    try {
      readExample(year, day, partNumber.toString, exampleNumber)
    }
    catch {
      case _: java.io.FileNotFoundException =>
        readExample(year, day, exampleNumber)
    }
  }

  def readInput(year: Int, day: Int): Array[String] =
    readPuzzleResource(buildPath(year, day, "input"))

  private def buildPath(year: Int, day: Int, fileName: String): String =
    s"aoc$year/Day$day/$fileName.txt"

  private def readPuzzleResource(resourcePath: String): Array[String] = {
    val buffer = Source fromResource resourcePath
    try {
      val result = buffer.getLines.toArray
      if result.nonEmpty && result(result.length - 1).isEmpty
      then result.dropRight(1)
      else result
    }
    finally buffer.close
  }