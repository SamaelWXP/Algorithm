package com.dev.lab.leetcode

import kotlin.math.ceil
import kotlin.math.min
import kotlin.math.sqrt

fun numSquares(n: Int): Int {
    val dp = IntArray(n + 1) { Int.MAX_VALUE }
    dp[0] = 0
    for (i in 1..n) {
        var j = 1
        while (j * j <= i) {
            dp[i] = dp[i].coerceAtMost(dp[i - j * j] + 1)
            j++
        }
    }
    return dp[n]
}

