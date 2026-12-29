package com.dev.lab.leetcode

import java.util.Deque
import java.util.LinkedList

fun maxSlidingWindow(nums: IntArray, k: Int): IntArray {
    val queue: Deque<Int> = LinkedList<Int>()
    val array = IntArray(nums.size - k + 1) { -1 }
    for (i in nums.indices) {
        if (queue.isEmpty()) {
            queue.add(i)
        } else {
            while (queue.isNotEmpty() && queue.first < i - k + 1) {
                queue.pollFirst()
            }
            while (queue.isNotEmpty() && nums[queue.last] < nums[i]) {
                queue.pollLast()
            }
            queue.offerLast(i)
        }
        if (i >= k - 1) {
            array[i - k + 1] = nums[queue.first]
        }
    }
    return array
}
