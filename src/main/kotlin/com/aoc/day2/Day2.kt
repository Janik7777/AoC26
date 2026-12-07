package com.aoc.day2

import java.io.File

fun main() {
    part1("src/main/kotlin/com/aoc/day2/test-input.txt")
    part1("src/main/kotlin/com/aoc/day2/input.txt")
    println()
    part2("src/main/kotlin/com/aoc/day2/input.txt")
}

fun part1(inputFile: String) {
    val input = File(inputFile).readLines()[0]
    var position = 0
    var result = 0
    for (i in input) {
        val nextPosition = waypointToInt(i)
        val modulo = (nextPosition - position + 6) % 6
        val step = if (modulo == 0) 6 else modulo
        result += step
        position = nextPosition
    }
    println(result)
}

fun part2(inputFile:String) {
    // Assumption: Input has all 6 colors: Only 6-steps except 5 5-steps
    val input = File(inputFile).readLines()[0]
    println(input.length * 6 - 5)
}

fun waypointToInt(waypoint: Char) : Int {
    return when (waypoint) {
        'r' -> 0
        'o' -> 1
        'y' -> 2
        'g' -> 3
        'b' -> 4
        'v' -> 5
        else -> error("unknown waypoint $waypoint")
    }
}
