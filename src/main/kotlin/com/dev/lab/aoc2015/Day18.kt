package com.dev.lab.aoc2015

import java.io.Reader

private fun switch(grid: Array<CharArray>, point: IntArray, cornerAlwaysOn: Boolean): Boolean {
    if (cornerAlwaysOn) {
        if (point[0] == 0 && point[1] == 0
            || point[0] == grid.lastIndex && point[1] == grid[0].lastIndex
            || point[0] == grid.lastIndex && point[1] == 0
            || point[0] == 0 && point[1] == grid[1].lastIndex) {
            return true
        }
    }

    val directions = arrayOf(
        intArrayOf(0, 1),
        intArrayOf(1, 0),
        intArrayOf(1, 1),
        intArrayOf(-1, -1),
        intArrayOf(0, -1),
        intArrayOf(-1, 0),
        intArrayOf(-1, 1),
        intArrayOf(1, -1)
    )

    val on = grid[point[0]][point[1]] == '#'
    var onSize = 0
    for (direction in directions) {
        val neighbor = intArrayOf(point[0] + direction[0], point[1] + direction[1])
        if (neighbor[0] in grid.indices && neighbor[1] in grid[0].indices) {
            if (grid[neighbor[0]][neighbor[1]] == '#') {
                onSize++
            }
        }
    }
    return if (on) {
        onSize == 2 || onSize == 3
    } else {
        onSize == 3
    }
}

private fun next(grid: Array<CharArray>, cornerAlwaysOn: Boolean): Array<CharArray> {
    val copy = Array(grid.size) { CharArray(grid[0].size) }
    for (row in grid.indices) {

        for (col in grid[0].indices) {
            copy[row][col] = if (switch(grid, intArrayOf(row, col), cornerAlwaysOn)) '#' else '.'
        }
    }

    return copy
}

private fun count(grid: Array<CharArray>): Int {
    var count = 0
    for (row in grid) {
        for (col in row) {
            if (col == '#') {
                count++
            }
        }
    }
    return count
}

fun day18(input: Reader) {
    val lines = input.readLines()
    var grid = lines.map { it.toCharArray() }.toTypedArray()
    repeat(100) {
        grid = next(grid, true)
    }
    println(count(grid))
}