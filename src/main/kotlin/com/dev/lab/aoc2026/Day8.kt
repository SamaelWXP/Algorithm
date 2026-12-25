package com.dev.lab.aoc2026

//Seed: gncqthjs
//Password start: 1391
//Password length: 16
fun day8() {
    println(solve("abcde", 60, 8))
    println(solve("gncqthjs", 1391, 16))
}

fun solve(seed: String, start: Int, length: Int): String {
    var s = seed
    var step = 0
    var count = seed.length
    while (count < length) {
        val d = count - s.length
        s += s.substring(step - d, step + 1 + step - d).reversed()

        step++
    }

    return s.substring(start - 1 - (count - s.length), start + length - 1 - (count - s.length))
}
