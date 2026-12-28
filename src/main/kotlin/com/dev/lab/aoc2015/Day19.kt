package com.dev.lab.aoc2015

import java.io.Reader
import kotlin.to

fun day19(input: Reader) {
    val lines = input.readLines()
    val rules = mutableListOf<Pair<String, String>>()
    val s = lines.last()
    for (line in lines) {
        if (line.contains("=>")) {
            val splits = line.split(" => ")
            rules.add(splits[0] to splits[1])
        }
    }
    val set = mutableSetOf<String>()
    for ((key, value) in rules) {
        var i = 0
        while (i in s.indices) {
            val index = s.indexOf(key, i)
            if (index == -1) {
                break
            }
            set.add(s.substring(0, index) + value + s.substring(index + key.length))
            i = index + 1
        }
    }
    println(set.size)
}