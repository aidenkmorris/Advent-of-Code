// Aiden K Morris
// Advent of Code
// Day 1 Part 1
package day01

import java.io.File

fun main() {
    val lines = File("src/main/kotlin/day01/Day01Input.txt").readLines()
    val ids = lines.map { it.toInt() }

    val idFrequency = ids.groupingBy { it }.eachCount()
    val idFrequencyList = idFrequency.toList().sortedByDescending { it.second }

    val answer = idFrequencyList[0].first * idFrequencyList[1].first * idFrequencyList[2].first
    println(answer)
}