package com.example.kotlinbasics

fun main() {
    val fruitsI = setOf("Apple", "Banana", "Orange", "Grape", "Apple", "Mango");//..Immutable Set: can't be modified/changed..//
    val fruitsM = mutableSetOf("Apple", "Banana", "Orange", "Grape");//..Mutable Set: can be modified/changed..//
    fruitsM.add("Apple");
    fruitsM.add("Mango");
    println(fruitsI); //..Removes the Duplicate Entry from the Immutable Set....//
    println(fruitsM); //..Removes the Duplicate Entry from the Mutable Set....//
}