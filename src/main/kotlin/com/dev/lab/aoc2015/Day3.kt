package com.dev.lab.aoc2015

import java.io.Reader

private fun move(point: Pair<Int, Int>, direction: Char): Pair<Int, Int> {
    var point = point
    when (direction) {
        '<' -> {
            point = point.first - 1 to point.second
        }

        '>' -> {
            point = point.first + 1 to point.second
        }

        'v' -> {
            point = point.first to point.second - 1
        }

        '^' -> {
            point = point.first to point.second + 1
        }
    }
    return point
}

private fun part1(line: String) {
    val points = mutableSetOf<Pair<Int, Int>>()
    var point = 0 to 0
    points.add(point)
    for (i in line.indices) {
        point = move(point, line[i])
        points.add(point)
    }
    println(points.size)
}

private fun part2(line: String) {
    val points = mutableSetOf<Pair<Int, Int>>()
    var point1 = 0 to 0
    points.add(point1)
    var point2 = 0 to 0
    for (i in line.indices) {
        if (i % 2 == 0) {
            point1 = move(point1, line[i])
            points.add(point1)
        } else {
            point2 = move(point2, line[i])
            points.add(point2)
        }
    }
    println(points.size)
}

fun day3(reader: Reader) {
    val line = reader.readText()
    part1(line)
    part2(line)
}
