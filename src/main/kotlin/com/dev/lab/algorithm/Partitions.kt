package com.dev.lab.algorithm

fun getPartition(
    total: Int,
    share: Int,
    result: MutableList<Int>,
    action: (List<Int>) -> Unit
) {
    if (share == 0) {
        return
    }
    if (total == 0) {
        action(result + List(share) { 0 })
        return
    }
    if (share == 1) {
        result.add(total)
        action(result)
        result.removeLast()
        return
    }
    for (i in 0..total) {
        result.add(i)
        getPartition( total - i, share - 1, result, action)
        result.removeLast()
    }
}