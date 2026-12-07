package com.aoc.day3

import java.io.File
import kotlin.math.min

fun main() {
    part1("src/main/kotlin/com/aoc/day3/test-input.txt")
    part1("src/main/kotlin/com/aoc/day3/input.txt")

    part2("src/main/kotlin/com/aoc/day3/input.txt")
}

fun part1(inputFile: String) {
    val input = File(inputFile).readLines()
    val n = input.size
    val m = input[0].length
    val maxSquare = min(n,m)
    var result = 0
    for (dist in 1..maxSquare) {
        for (i in 0..<n - dist) {
            for (j in 0..<m - dist) {
                if (input[i][j] == '#') {
                    if (input[i][j + dist] == '#') {
                        if (input[i + dist][j] == '#') {
                            if (input[i + dist][j + dist] == '#') {
                                result += 1
                            }
                        }
                    }
                }
            }
        }
    }
    println(result)
}

fun part2(inputFile: String) {
    val input = File(inputFile).readLines()
    val n = input.size
    val m = input[0].length
    val maxSquare = min(n,m)
    var result = 0
    for (dist in 1..maxSquare) {
        for (i in 0..<n - dist) {
            for (j in 0..<m - dist) {
                for (offset in 0..<dist) {
                    if (input[i][j + offset] == '#') {
                        if (input[i + offset][j + dist] == '#') {
                            if (input[i + dist - offset][j] == '#') {
                                if (input[i + dist][j + dist - offset] == '#') {
                                    result += 1
                                }
                            }
                        }
                    }
                }
            }
        }
    }
    println(result)
}