package com.dev.lab.aoc2015

import java.io.Reader

fun dfs(total: Int, share: Int, result: MutableList<Int>, action: (result: List<Int>) -> Unit) {
    if (share == 0) {
        return
    }
    if (share == 1) {
        result.add(total)
        action(result)
        result.removeLast()
        return
    }
    if (total == 0) {
        action(result + List(share) { 0 })
        return
    }
    for (i in 0..total) {
        result.add(i)
        dfs(total - i, share - 1, result, action)
        result.removeLast()
    }
}

data class Ingredient(
    val capacity: Int,
    val durability: Int,
    val flavor: Int,
    val texture: Int,
    val calories: Int
)

/**
 *
 * Sprinkles: capacity 2, durability 0, flavor -2, texture 0, calories 3
 * Butterscotch: capacity 0, durability 5, flavor -3, texture 0, calories 3
 * Chocolate: capacity 0, durability 0, flavor 5, texture -1, calories 8
 * Candy: capacity 0, durability -1, flavor 0, texture 5, calories 8
 */
fun day15(reader: Reader) {
    val lines = reader.readLines()
    val share = lines.size
    val total = 100
    val ingredients = mutableListOf<Ingredient>()
    for (line in lines) {
        val splits = line.split(' ')
        ingredients.add(
            Ingredient(
                capacity = splits[2].substring(0, splits[2].length - 1).toInt(),
                durability = splits[4].substring(0, splits[4].length - 1).toInt(),
                flavor = splits[6].substring(0, splits[6].length - 1).toInt(),
                texture = splits[8].substring(0, splits[8].length - 1).toInt(),
                calories = splits[10].toInt()
            )
        )
    }

    var max = 0
    dfs(total, ingredients.size, mutableListOf()) {
        var capacity = 0
        var durability = 0
        var flavor = 0
        var texture = 0
        var calories = 0
        for (i in it.indices) {
            capacity += ingredients[i].capacity * it[i]
            durability += ingredients[i].durability * it[i]
            flavor += ingredients[i].flavor * it[i]
            texture += ingredients[i].texture * it[i]
            calories += ingredients[i].calories * it[i]
        }
        if (capacity > 0 && durability > 0 && flavor > 0 && texture > 0 && calories == 500) {
            max = max.coerceAtLeast(capacity * durability * flavor * texture)
        }
    }
    println(max)
}

