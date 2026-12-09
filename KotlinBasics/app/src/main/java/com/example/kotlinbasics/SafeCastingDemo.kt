package com.example.kotlinbasics
fun main(){
    //..Safe Casting Demo...//
    val location:Any = "Bangladesh";
    val castingLocation:String? = location as?String;
    val castingIntLocation:Int? = location as?Int;
    println(castingLocation);
    println(castingIntLocation);
}