package com.aoc.day1

import java.io.File

fun main() {
    part1("src/main/kotlin/com/aoc/day1/test-input.txt")
    part1("src/main/kotlin/com/aoc/day1/input.txt")
    println()
    part2("src/main/kotlin/com/aoc/day1/test-input.txt")
    part2("src/main/kotlin/com/aoc/day1/input.txt")
}

fun part1(inputFile: String) {
    val input = File(inputFile).readLines()
    val idList = input.groupBy { it }.map { it.key to it.value.size }.sortedBy { -it.second }

    println(idList[0].first.toInt() * idList[1].first.toInt() * idList[2].first.toInt())

}

fun part2(inputFile: String) {
    val input = File(inputFile).readLines()
    val idList = input.groupBy { it }.map { it.key to it.value.size }.sortedBy { it.second }

    println(idList[0].first.toInt() * idList[1].first.toInt() * idList[2].first.toInt())

}
