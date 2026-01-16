package com.example.kotlinbasics

fun main() {
    val numbers:IntArray = intArrayOf(1,2,5,7,9)
    println(numbers.contentToString())
    for (element in numbers){
        println(element)
    }
}