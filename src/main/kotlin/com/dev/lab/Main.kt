package com.dev.lab

import com.dev.lab.aoc2015.day17
import com.dev.lab.aoc2015.day18
import com.dev.lab.aoc2015.day19
import com.dev.lab.aoc2015.day20
import com.dev.lab.leetcode.lengthOfLIS
import com.dev.lab.leetcode.maxProduct
import com.dev.lab.leetcode.maxSlidingWindow
import com.dev.lab.leetcode.numSquares
import com.dev.lab.leetcode.wordBreak
import kotlin.text.indexOf
import kotlin.text.substring

fun main() {
//     val input = Thread.currentThread().contextClassLoader.getResourceAsStream("aoc2015/day20.txt").reader()
//     day20(input)
    println(maxProduct(intArrayOf(1, 2, -3, 0, 1, 2, 3)))
    println(maxProduct(intArrayOf(-1, 0, -2)))
}
