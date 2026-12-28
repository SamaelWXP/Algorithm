package com.dev.lab.leetcode

import java.util.Arrays

fun threeSum(nums: IntArray): List<List<Int>> {
    val res = mutableListOf<List<Int>>()
    Arrays.sort(nums)
    for (i in nums.indices) {
        if (nums[i] > 0) break // 最小值 > 0提前结束
        if (i > 0 && nums[i] == nums[i - 1]) continue // 去重
        var j = i + 1
        var k = nums.size - 1
        val t = -nums[i]
        while (j < k) {
            val sum = nums[j] + nums[k]
            when {
                sum > t -> k--
                sum < t -> j++
                else -> {
                    res.add(listOf(nums[i], nums[j], nums[k]))
                    while (j < k && nums[j] == nums[j+1]) j++ // 去重
                    while (j < k && nums[k] == nums[k-1]) k-- // 去重
                    j++
                    k--
                }
            }
        }
    }
    return res
}