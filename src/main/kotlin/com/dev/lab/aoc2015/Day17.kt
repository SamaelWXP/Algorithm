package com.dev.lab.aoc2015

import com.dev.lab.algorithm.getCombinations
import java.io.Reader

fun day17(reader: Reader) {
    val input = reader.readLines().map(String::toInt)
    println(getCombinations(input, 150))
    val count = getCombinations(input, 150, 0)
    println(getCombinations(input, 150, 0, count))
}