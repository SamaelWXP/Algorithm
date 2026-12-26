package com.dev.lab.aoc2015

import java.io.Reader

fun day2(reader: Reader) {
    val lines = reader.readLines()
    var ans1 = 0
    var ans2 = 0
    for (line in lines) {
        val nums = line.split('x').map(String::toInt)
        val a = nums[0] * nums[1]
        val b = nums[0] * nums[2]
        val c = nums[1] * nums[2]
        ans1 += (a + b + c) * 2 + a.coerceAtMost(b).coerceAtMost(c)

        val x = nums[0] + nums[1]
        val y = nums[1] + nums[2]
        val z = nums[0] + nums[1]
        ans2 += x.coerceAtMost(y).coerceAtMost(z) * 2 + nums[0] * nums[1] * nums[2]
    }
    println(ans1)
    println(ans2)
}
