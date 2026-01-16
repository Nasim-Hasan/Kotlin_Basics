package com.example.kotlinbasics
fun main() {
    val arrayList = ArrayList<Double>(5);
    var sum = 0.0;
    arrayList.add(0.50);
    arrayList.add(0.80);
    arrayList.add(0.95);
    arrayList.add(3.67);
    arrayList.add(4.50);
    for(number in arrayList){
        sum=sum+number
    }

    val average = sum/arrayList.size;
    println("Average: ${average}");
}