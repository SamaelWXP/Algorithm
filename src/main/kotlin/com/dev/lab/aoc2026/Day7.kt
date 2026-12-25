package com.dev.lab.aoc2026

import java.io.Reader
import kotlin.collections.iterator

fun parse(map: Map<String, String>, target: String): String {
    val temp = map[target]

    if (temp == null) {
        for ((k, v) in map) {
            val splits = v.split(' ')
            if (splits.contains("from") && splits.last() == target) {
                val point = parse(map, k).split(',').map(String::toInt)
                val offset = splits[1].split(',').map(String::toInt)
                return "${point[0] - offset[0]},${point[1] - offset[1]}"
            }
            if (splits.contains("between")) {
                if (splits[2] == target) {
                    val point1 = parse(map, k).split(',').map(String::toInt)
                    val point2 = parse(map, splits[4]).split(',').map(String::toInt)
                    return "${point1[0] * 2 - point2[0]},${point1[1] * 2 - point2[1]}"
                }
                if (splits[4] == target) {
                    val point1 = parse(map, k).split(',').map(String::toInt)
                    val point2 = parse(map, splits[2]).split(',').map(String::toInt)
                    return "${point1[0] * 2 - point2[0]},${point1[1] * 2 - point2[1]}"
                }
            }
        }
        return "Unknown"
    }

    val splits = map[target]!!.split(' ')
    if (splits.contains("at")) {
        return splits.last()
    }

    if (splits.contains("from")) {
        val m = parse(map, splits.last())
        val point = m.split(',').map(String::toInt)
        val offset = splits[1].split(',').map(String::toInt)
        return "${point[0]+offset[0]},${point[1]+offset[1]}"
    }

    val point1 = parse(map, splits[2]).split(',').map(String::toInt)
    val point2 = parse(map, splits[4]).split(',').map(String::toInt)
    return "${(point1[0]+point2[0])/2},${(point1[1]+point2[1])/2}"
}

fun day7(input: Reader) {
    val lines = input.readLines()
    val map = mutableMapOf<String, String>()
    for (line in lines) {
        var s = ""
        var i = 0
        while (line[i] != ' ') {
            s += line[i]
            i++
        }
        map[s] = line.substring(i + 1)
    }
    println(parse(map, "X"))
}
