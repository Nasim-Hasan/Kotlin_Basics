package com.example.kotlinbasics
fun validate(age:Int){
    if(age<=18){
        throw Exception("");
    }
    else{
        println("Valid Age");
    }

}

fun main(){
    //..Throwing Exception Demo...//
    val age = 15;
    try{
        validate(age);
    }
    catch(e:Exception){
        println("Invalid Age");
    }

}