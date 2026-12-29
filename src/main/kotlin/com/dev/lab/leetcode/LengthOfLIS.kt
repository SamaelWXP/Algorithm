package com.dev.lab.leetcode

fun lengthOfLIS(nums: IntArray): Int {
    val dp = IntArray(nums.size) { 1 }
    var ans = 1
    for (i in 1 until nums.size) {
        val n = nums[i]
        for (j in 0 until i) {
            if (n > nums[j]) {
                dp[i] = dp[i].coerceAtLeast(dp[j] + 1)
            }
        }
        ans = ans.coerceAtLeast(dp[i])
    }
    return ans
}
