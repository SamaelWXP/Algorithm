package com.dev.lab.leetcode

import kotlin.math.min

fun coinChange(coins: IntArray, amount: Int): Int {
    val dp = IntArray(amount + 1) { amount + 1 }
    dp[0] = 0
    for (i in 1..amount) {
        for (n in coins) {
            if (i >= n) {
                dp[i] = min(dp[i - n] + 1, dp[i])
            }
        }
    }
    return if (dp[amount] > amount) -1 else dp[amount]
}

