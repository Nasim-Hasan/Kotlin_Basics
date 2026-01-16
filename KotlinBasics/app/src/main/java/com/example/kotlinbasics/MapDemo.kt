package com.example.kotlinbasics
fun main() {
    val daysoftheWeekI = mapOf(1 to "Monday", 2 to "Tuesday", 3 to "Wednesday"); //..Immutable Map: can't be modified/changed...//
    val daysoftheWeekM = mutableMapOf(1 to "Monday", 2 to "Tuesday", 3 to "Wednesday"); //..Mutable Map: can be modified/changed...//
    daysoftheWeekM.put (4,"Thursday");
    println(daysoftheWeekI[2]);
    for (key in  daysoftheWeekI.keys){
        println("For Immutable Map:$key is to ${daysoftheWeekI[key]}");
    }
    for (key in  daysoftheWeekM.keys){
        println("For Mutable Map:$key is to ${daysoftheWeekM[key]}");
    }
}