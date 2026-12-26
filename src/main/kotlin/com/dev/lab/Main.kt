package com.dev.lab

import com.dev.lab.aoc2015.day2

fun main() {
     val input = Thread.currentThread().contextClassLoader.getResourceAsStream("aoc2015/day2.txt").reader()
     day2(input)
}
