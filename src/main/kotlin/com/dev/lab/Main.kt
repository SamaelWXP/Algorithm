package com.dev.lab

import com.dev.lab.aoc2015.day17
import com.dev.lab.aoc2015.day18
import com.dev.lab.aoc2015.day19
import com.dev.lab.aoc2015.day20
import com.dev.lab.leetcode.maxSlidingWindow
import kotlin.text.indexOf
import kotlin.text.substring

fun main() {
//     val input = Thread.currentThread().contextClassLoader.getResourceAsStream("aoc2015/day20.txt").reader()
//     day20(input)
     println(maxSlidingWindow(intArrayOf(1, 2, 4, 2, 5, 6, 2, 3, 5, 7, 9), 1).contentToString())
}
