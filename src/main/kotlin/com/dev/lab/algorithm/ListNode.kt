package com.dev.lab.algorithm

class ListNode(var `val`: Int) {
    var next: ListNode? = null

    override fun toString(): String {
        var s = ""
        var n: ListNode? = this
        while (n != null) {
            s += n.`val`.toString() + ' '
            n = n.next
        }
        return s.substring(0, s.length - 1)
    }
}
