package com.dev.lab.aoc.year2026

internal fun sumReachableValues(input: String): Int {
    val buttons = Regex("""\[([^\]]+)\]""").findAll(input)
        .map { parseButton(it.groupValues[1]) }
        .toList()

    val visited = mutableSetOf(0)
    val queue = ArrayDeque<Int>()
    queue.addLast(0)

    repeat(3) {
        val layerSize = queue.size
        repeat(layerSize) {
            val value = queue.removeFirst()
            for (press in buttons) {
                val next = press(value)
                if (visited.add(next)) {
                    queue.addLast(next)
                }
            }
        }
    }
    return visited.sum()
}

private fun parseButton(command: String): (Int) -> Int = when {
    command == "oct" -> { value -> value.toString(8).toInt() }
    command == "bksp" -> { value -> value / 10 }
    command.startsWith('*') -> {
        val factor = command.drop(1).toInt()
        val press: (Int) -> Int = { value -> value * factor }
        press
    }
    command.startsWith('/') -> {
        val divisor = command.drop(1).toInt()
        val press: (Int) -> Int = { value -> value / divisor }
        press
    }
    "->" in command -> {
        val (from, to) = command.split("->", limit = 2)
        val press: (Int) -> Int = { value -> value.toString().replace(from, to).toInt() }
        press
    }
    else -> { value ->
        val digits = if (value == 0) command else "$value$command"
        digits.toInt()
    }
}
