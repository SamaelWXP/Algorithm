package com.dev.lab

import com.dev.lab.aoc2015.day3

fun main() {
     val input = Thread.currentThread().contextClassLoader.getResourceAsStream("aoc2015/day3.txt").reader()
     day3(input)
}
