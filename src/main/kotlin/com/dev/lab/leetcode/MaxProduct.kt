package com.dev.lab.leetcode

fun maxProduct(nums: IntArray): Int {
    if (nums.isEmpty()) return 0
    var ans = 0
    val dp = Array(nums.size) { IntArray(2) }
    for (i in nums.indices) {
        val n = nums[i]
        if (i == 0) {
            dp[0][0] = n
            dp[0][1] = n
            ans = n
            continue
        }
        val x = dp[i - 1][0] * n
        val y = dp[i - 1][1] * n
        dp[i][0] = x.coerceAtMost(y).coerceAtMost(n)
        dp[i][1] = x.coerceAtLeast(y).coerceAtLeast(n)
        ans = ans.coerceAtLeast(dp[i][0]).coerceAtLeast(dp[i][1])
    }
    return ans
}