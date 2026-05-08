package com.example.interviewproj

import java.util.PriorityQueue


fun main() {
    val numbers = listOf(1)
    val k = 1
    val result = topKElements(numbers, k)
    println(result)


}

fun topKElements(nums: List<Int>, k: Int): List<Int> {
    val freqMap = mutableMapOf<Int, Int>()
    for (n in nums){
        freqMap[n] = freqMap.getOrDefault(n, 0) + 1
    }

    val  pq = PriorityQueue<Int>(compareByDescending { it })

    for ((nums,count) in freqMap) {
        pq.add(nums)
        if (pq.size > k) {
            pq.poll()
        }
    }


    return pq.toList()
}



