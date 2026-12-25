package com.dev.lab.aoc2015

import java.io.Reader

/*
*/
fun day16(reader: Reader) {
    val lines = reader.readLines()
    val s = """children: 3
cats: 7
samoyeds: 2
pomeranians: 3
akitas: 0
vizslas: 0
goldfish: 5
trees: 3
cars: 2
perfumes: 1"""
    val target = s.split('\n').associate {
        val splits = it.split(": ")
        splits[0] to splits[1].toInt()
    }
    val aunts = mutableListOf<Map<String, Int>>()
    for (line in lines) {
        val subStart = line.indexOf(": ") + 2
        val aunt = line.substring(subStart).split(", ").associate {
            val splits = it.split(": ")
            splits[0] to splits[1].toInt()
        }.toMutableMap()
        aunt["no"] = line.substring(4, subStart - 2).toInt()
        aunts.add(aunt)
    }
    aunts.filter {
        var include = true
        for (key in it.keys) {
            if (listOf("cats", "trees").contains(key)) {
                include = it[key]!! > target[key]!!
            } else if (listOf("pomeranians", "goldfish").contains(key)) {
                include = it[key]!! < target[key]!!
            } else if (key != "no" && it[key] != target[key]) {
                include = false
            }
            if (!include) {
                break
            }
        }

        include
    }.forEach(::println)
}
