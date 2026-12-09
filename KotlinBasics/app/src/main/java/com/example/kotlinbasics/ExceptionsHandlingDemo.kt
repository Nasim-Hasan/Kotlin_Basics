package com.example.kotlinbasics
fun main(){
    //..Exception Handling Demo...//
    val a = IntArray(5);
    try{
        val b = 10/0;
    }
    catch(e:ArithmeticException){
        println("Arithmetic Exception Occurred");
        a[5] = 3;
    }
    catch(e:ArrayIndexOutOfBoundsException){
        println("Array Index Out Of Bounds Exception Occurred");
    }
    catch(e:Exception){
        println("An Exception Occurred");
    }
    finally{
        println("Exception Handling Ends");
    }
}