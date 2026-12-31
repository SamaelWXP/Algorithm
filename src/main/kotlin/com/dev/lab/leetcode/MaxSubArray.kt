package com.dev.lab.leetcode

fun maxSubArray(nums: IntArray): Int {
    var ans = nums[0]
    var pre = nums[0]
    for (i in 1 until nums.size) {
        pre = nums[i].coerceAtLeast(pre + nums[i])
        ans = ans.coerceAtLeast(pre)
    }
    return ans
}