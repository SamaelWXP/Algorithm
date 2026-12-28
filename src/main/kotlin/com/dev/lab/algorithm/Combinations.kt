package com.dev.lab.algorithm

/**
 * [items]里选n个，n个的和为[target]
 * @return 返回组合数
 */
fun getCombinations(items: List<Int>, target: Int): Int {
    if (items.isEmpty() && target > 0) return 0
    if (target < 0) return 0
    if (target == 0) return 1
    var ans = 0
    for (i in items.indices) {
        val x = items[i]
        ans += getCombinations(items.subList(i + 1, items.size), target - x)
    }
    return ans
}

/**
 * [items]里选n个，n个的和为[target]
 * @return 返回n的最小值
 */
fun getCombinations(items: List<Int>, target: Int, count: Int): Int {
    if (items.isEmpty() && target > 0) return Int.MAX_VALUE
    if (target < 0) return Int.MAX_VALUE
    if (target == 0) return count
    var ans = Int.MAX_VALUE
    for (i in items.indices) {
        val x = items[i]
        ans = ans.coerceAtMost(getCombinations(items.subList(i + 1, items.size), target - x, count + 1))
    }
    return ans
}

/**
 * [items]里选n个，n个的和为[target]
 * @return n == targetCount时，不同的组合数
 */
fun getCombinations(items: List<Int>, target: Int, count: Int, targetCount: Int): Int {
    if (items.isEmpty() && target > 0) return 0
    if (target < 0) return 0
    if (target == 0) return if (targetCount == count) 1 else 0
    var ans = 0
    for (i in items.indices) {
        val x = items[i]
        ans += getCombinations(items.subList(i + 1, items.size), target - x, count + 1, targetCount)
    }
    return ans
}