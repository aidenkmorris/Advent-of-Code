// Aiden K Morris
// Advent of Code
// Day 3 Part 1
package day03

import java.io.File
import kotlin.math.min

fun main() {
    val lines = File("src/main/kotlin/day03/Day03Input.txt").readLines()

    var count = 0

    for(i in 0 until lines.size) {
        for(j in 0 until lines[i].length) {
            if(lines[i][j] != '#') continue

            val maxSize = min(lines.size - i, lines[i].length - j)

            for(size in 1 until maxSize) {
                if(lines[i][j] == '#' && lines[i + size][j] == '#' &&
                    lines[i][j + size] == '#' && lines[i + size][j + size] == '#') {

                    count++
                }
            }
        }
    }

    println(count)
}