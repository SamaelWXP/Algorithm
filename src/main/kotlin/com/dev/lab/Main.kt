package com.dev.lab

import com.dev.lab.aoc2015.day1

fun main() {
     val input = Thread.currentThread().contextClassLoader.getResourceAsStream("aoc2015/day1.txt").reader()
     day1(input)
}
