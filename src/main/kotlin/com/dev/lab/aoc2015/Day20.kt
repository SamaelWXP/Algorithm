package com.dev.lab.aoc2015

import java.io.Reader

fun part1(count: Int) {
    val target = (count + 9) / 10
    val presents = IntArray(target + 1)
    for (i in 1..target) {
        var t = i
        while (t <= target) {
            presents[t] += i
            t += i
        }
    }
    for (i in 1..target) {
        if (presents[i] >= target) {
            println(i)
            break
        }
    }
}
fun part2(count: Int) {
    val target = (count + 10) / 11
    val presents = IntArray(target + 1)
    for (i in 1..target) {
        var t = i
        var times = 0
        while (t <= target && times < 50) {
            presents[t] += i
            t += i
            times++
        }
    }
    for (i in 1..target) {
        if (presents[i] >= target) {
            println(i)
            break
        }
    }
}
fun day20(reader: Reader) {
    val count = reader.readText().toInt()
    part1(count)
    part2(count)
}