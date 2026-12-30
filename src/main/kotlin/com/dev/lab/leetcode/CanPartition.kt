package com.dev.lab.leetcode

fun canPartition(nums: IntArray): Boolean {
    val sum = nums.sum()
    if (sum % 2 != 0 || nums.size <= 1) return false
    val h = sum / 2
    val dp = Array(nums.size + 1) { BooleanArray(h + 1) }
    for (i in 0..nums.size) {
        dp[i][0] = true
    }
    for (i in 1..nums.size) {
        val n = nums[i - 1]
        for (j in 1..h) {
            dp[i][j] = dp[i - 1][j]
            if (j >= n) {
                dp[i][j] = dp[i][j] || dp[i - 1][j - n]
            }
        }
    }
    return dp[nums.size][h]
}
