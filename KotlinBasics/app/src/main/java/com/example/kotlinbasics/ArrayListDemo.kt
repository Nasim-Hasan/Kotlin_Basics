package com.example.kotlinbasics

fun main() {
    val arrayList = ArrayList<String>(5);
    arrayList.add("Nasim");
    arrayList.add("Hasan");
    arrayList.add("Asif");
    arrayList.add("Iqbal");
    arrayList.add("Nasim");
    for(i in arrayList){
        println("Name: $i");
    }
}