package com.dev.lab.algorithm

import java.util.Random

fun hoare(nums: IntArray, start: Int, end: Int) {
    if (start >= end) {
        return
    }

    var i = start - 1
    var j = end + 1
    val n = nums[(start + end) / 2]
    while (i < j) {
        do {
            i++
        } while (nums[i] < n)
        do {
            j--
        } while (nums[j] > n)

        if (i <= j) {
            val t = nums[i]
            nums[i] = nums[j]
            nums[j] = t
        }
    }
    hoare(nums, start, j)
    hoare(nums, j + 1, end)
}

private val random = Random()

fun lomuto(nums: IntArray, start: Int, end: Int) {
    if (start >= end) {
        return
    }
    val rand = random.nextInt(start, end + 1)
    val t = nums[end]
    nums[end] = nums[rand]
    nums[rand] = t
    val n = nums[end]
    var i = start - 1
    for (j in start until end) {
        if (nums[j] <= n) {
            i++
            val t = nums[j]
            nums[j] = nums[i]
            nums[i] = t
        }
    }
    i++
    nums[end] = nums[i]
    nums[i] = n
    lomuto(nums, start, i - 1)
    lomuto(nums, i + 1, end)
}
