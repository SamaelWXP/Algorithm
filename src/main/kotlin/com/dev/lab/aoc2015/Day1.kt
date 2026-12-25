package com.dev.lab.aoc2015

import java.io.Reader

fun day1(reader: Reader) {
    val input = reader.readText()
    var sum = 0
    var find = false
    for (i in input.indices) {
        sum += if ('(' == input[i]) 1 else -1
        if (!find && sum == -1) {
            println(i + 1)
            find = true
        }
    }
    println(sum)
}