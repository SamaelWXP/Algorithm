package com.dev.lab.algorithm

import kotlin.random.Random
import kotlin.test.Test
import kotlin.test.assertContentEquals
import kotlin.test.assertFailsWith

class QuickSortTest {

    /** 对输入做一次排序，并与标准排序结果对照 */
    private fun check(sort: (IntArray, Int, Int) -> Unit, input: IntArray, label: String) {
        val actual = input.copyOf()
        val expected = input.sortedArray()
        sort(actual, 0, actual.size - 1)
        assertContentEquals(expected, actual, label)
    }

    /** hoare 与 lomuto 共用的正确性用例 */
    private fun commonCases(sort: (IntArray, Int, Int) -> Unit, name: String) {
        // 边界规模
        check(sort, intArrayOf(), "$name: empty")
        check(sort, intArrayOf(1), "$name: single")
        check(sort, intArrayOf(1, 2), "$name: two sorted")
        check(sort, intArrayOf(2, 1), "$name: two reversed")
        check(sort, intArrayOf(5, 5), "$name: two equal")

        // 小规模
        check(sort, intArrayOf(1, 2, 3), "$name: three sorted")
        check(sort, intArrayOf(3, 2, 1), "$name: three reversed")
        check(sort, intArrayOf(2, 1, 3), "$name: three pivot-middle")
        check(sort, intArrayOf(1, 3, 2), "$name: three pivot-max-mid")
        check(sort, intArrayOf(3, 1, 2), "$name: three pivot-min-mid")

        // 重复元素
        check(sort, intArrayOf(2, 2, 2), "$name: all equal x3")
        check(sort, intArrayOf(1, 2, 1, 2, 1), "$name: alternating dup")
        check(sort, intArrayOf(5, 5, 1, 5, 5), "$name: dup around one")
        check(sort, intArrayOf(7, 7, 7, 7, 7, 7, 7), "$name: all equal x7")

        // 负数 / 零 / 混合
        check(sort, intArrayOf(-3, -1, -2, 0, 2, 1), "$name: mixed signs")
        check(sort, intArrayOf(-1, -1, -1), "$name: negative equal")
        check(sort, intArrayOf(-5, -1, -9, -3), "$name: all negative")
        check(sort, intArrayOf(0, 0, 0), "$name: all zero")
        check(sort, intArrayOf(-1, 0, 1), "$name: -1 0 1")

        // 极值
        check(sort, intArrayOf(Int.MAX_VALUE, Int.MIN_VALUE, 0, -1, 1), "$name: extremes")
        check(sort, intArrayOf(Int.MIN_VALUE, Int.MIN_VALUE, Int.MAX_VALUE, Int.MAX_VALUE), "$name: extreme dups")
        check(sort, intArrayOf(Int.MIN_VALUE, Int.MAX_VALUE), "$name: min max")

        // 已排序 / 逆序
        check(sort, IntArray(1000) { it }, "$name: sorted 1000")
        check(sort, IntArray(1000) { 1000 - it }, "$name: reversed 1000")

        // 全相等（规模对两个函数都安全）
        check(sort, IntArray(1000) { 7 }, "$name: all equal 1000")

        // 锯齿
        check(sort, IntArray(1000) { if (it % 2 == 0) it else -it }, "$name: zigzag")

        // 随机（固定种子，可复现）
        val rng = Random(42)
        repeat(300) {
            val size = rng.nextInt(0, 300)
            val arr = IntArray(size) { rng.nextInt(-100, 101) }
            check(sort, arr, "$name: random size=$size")
        }
        // 小取值范围 -> 大量重复
        repeat(100) {
            val size = rng.nextInt(0, 200)
            val arr = IntArray(size) { rng.nextInt(0, 3) }
            check(sort, arr, "$name: dup-heavy random size=$size")
        }
    }

    @Test
    fun hoareCommonCases() = commonCases(::hoare, "hoare")

    @Test
    fun lomutoCommonCases() = commonCases(::lomuto, "lomuto")

    // ---------- hoare 大规模（中间 pivot，天然平衡，不会栈溢出） ----------

    @Test
    fun hoareLargeSorted() {
        val n = 200_000
        val arr = IntArray(n) { it }
        hoare(arr, 0, n - 1)
        assertContentEquals(IntArray(n) { it }, arr)
    }

    @Test
    fun hoareLargeReversed() {
        val n = 200_000
        val arr = IntArray(n) { n - it }
        hoare(arr, 0, n - 1)
        assertContentEquals(IntArray(n) { 1 + it }, arr)
    }

    @Test
    fun hoareLargeAllEqual() {
        val n = 200_000
        val arr = IntArray(n) { 42 }
        hoare(arr, 0, n - 1)
        assertContentEquals(IntArray(n) { 42 }, arr)
    }

    @Test
    fun hoareLargeRandom() {
        val n = 200_000
        val rng = Random(7)
        val arr = IntArray(n) { rng.nextInt() }
        val expected = arr.sortedArray()
        hoare(arr, 0, n - 1)
        assertContentEquals(expected, arr)
    }

    // ---------- lomuto 大规模（随机 pivot，有序/逆序也能扛住） ----------

    @Test
    fun lomutoLargeSorted() {
        val n = 100_000
        val arr = IntArray(n) { it }
        lomuto(arr, 0, n - 1)
        assertContentEquals(IntArray(n) { it }, arr)
    }

    @Test
    fun lomutoLargeReversed() {
        val n = 100_000
        val arr = IntArray(n) { n - it }
        lomuto(arr, 0, n - 1)
        assertContentEquals(IntArray(n) { 1 + it }, arr)
    }

    // ---------- 已知局限：两路 Lomuto 全相等输入会栈溢出 ----------
    // `<=` 把所有等于 pivot 的元素塞进左半区，全相等时递归深度为 O(n)。
    // 随机 pivot 也救不了，只有三路划分能解决。这里显式断言会抛 StackOverflowError。
    @Test
    fun lomutoAllEqualStackOverflow() {
        val n = 100_000
        val arr = IntArray(n) { 7 }
        assertFailsWith<StackOverflowError> {
            lomuto(arr, 0, n - 1)
        }
    }
}
