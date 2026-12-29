package com.dev.lab.leetcode

fun wordBreak(target: String, wordDict: List<String>): Boolean {
    val dp = BooleanArray(target.length + 1)
    dp[0] = true
    for (i in 1..target.length) {
        for (word in wordDict) {
            if (word.length <= i && word == target.substring(i - word.length, i)) {
                dp[i] = i == word.length || dp[i - word.length]
                if (dp[i]) {
                    break
                }
            }
        }
    }
    return dp[target.length]
}
