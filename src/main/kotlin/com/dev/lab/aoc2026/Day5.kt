package com.dev.lab.aoc2026

fun day5(input: String): Int {
    val commands = input.split(' ')
        .map { it.substring(1, it.length - 1) }
        .map { parseCommand(it) }
    val queue = ArrayDeque<Int>()
    queue.add(0)
    val visited = mutableSetOf<Int>()
    visited.add(0)
    var sum = 0
    while (queue.isNotEmpty()) {
        val num = queue.removeFirst()
        for (command in commands) {
            val t = command(num)
            if (t !in 0..9999) {
                continue
            }
            if (visited.add(t)) {
                queue.add(t)
                sum += t
            }
        }
    }
    return sum
}

fun parseCommand(command: String): (Int) -> Int {
    return when {
        command.startsWith('o') -> {
            { input -> Integer.toOctalString(input).toInt() }
        }

        command.startsWith('/') -> {
            { input -> (input / command.substring(1).toInt()) }
        }

        command.startsWith('*') -> {
            { input -> (input * command.substring(1).toInt()) }
        }

        command.startsWith('b') -> {
            { input -> input / 10 }
        }

        command.contains("->") -> {
            { input ->
                val splits = command.split("->")
                input.toString().replace(splits[0], splits[1]).toInt()
            }
        }

        else -> {
            { input -> if (input == 0) command.toInt() else  ("" + input + command).toInt() }
        }

    }
}