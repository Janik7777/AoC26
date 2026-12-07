package com.aoc.day1

import java.io.File

fun main() {
    readInput("src/main/kotlin/com/aoc/day1/test-input.txt")
    readInput("src/main/kotlin/com/aoc/day1/input.txt")
}

fun readInput(name: String) {
    val input = File(name).readLines()
    val idList = input.groupBy { it }.map { it.key to it.value.size }.sortedBy { -it.second }

    println(idList[0].first.toInt() * idList[1].first.toInt() * idList[2].first.toInt())

}