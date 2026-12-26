package com.dev.lab.aoc2015

import java.io.Reader
import java.security.MessageDigest

private val digest = MessageDigest.getInstance("MD5")

private fun md5(message: String): String {
    return digest.digest(message.toByteArray()).toHexString()
}

private fun part(input: String, zeros: Int) {
    for (i in 1..Int.MAX_VALUE) {
        if (md5("$input$i").startsWith("0".repeat(zeros))) {
            println(i)
            break
        }
    }
}

fun day4(reader: Reader) {
    val input = "iwrupvqb"
    part(input, 5)
    part(input, 6)
}