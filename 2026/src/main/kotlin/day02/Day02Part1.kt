// Aiden K Morris
// Advent of Code
// Day 2 Part 1
package day02

import java.io.File

fun main() {
    val code = File("src/main/kotlin/day02/Day02Input.txt").readLines()[0]

    var distance = 0
    var currentCode = 0 // r

    val codeToInt = mapOf(
        'r' to 0,
        'o' to 1,
        'y' to 2,
        'g' to 3,
        'b' to 4,
        'v' to 5
    )

    for(c in code) {
        val incomingCode = codeToInt[c]!!

        if(incomingCode == currentCode) {
            distance += 6
        }
        else if(incomingCode > currentCode) {
            distance += incomingCode - currentCode
            currentCode = incomingCode
        }
        else { // c < currentCode
            distance += 6 - (currentCode - incomingCode)
            currentCode = incomingCode
        }
    }

    println(distance)
}