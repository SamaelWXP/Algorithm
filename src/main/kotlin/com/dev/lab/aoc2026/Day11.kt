package com.dev.lab.aoc2026

import java.io.Reader

fun day11(reader: Reader) {
    var acc = 412L
    val lines = reader.readLines()
    for (line in lines) {
        val splits = line.split(' ')
        if (splits.size > 5 && (splits[5] == "if" && splits[7] == "<" && acc >= splits[8].toLong()
            || splits[7] == ">" && acc <= splits[8].toLong())) {
            continue
        }
        val first = if (splits[2] == "acc") acc else splits[2].toLong()
        val second = if (splits[4] == "acc") acc else splits[4].toLong()
        acc = if (splits[3] == "+") {
            first + second
        } else {
            first - second
        }
    }
    println(acc)
}