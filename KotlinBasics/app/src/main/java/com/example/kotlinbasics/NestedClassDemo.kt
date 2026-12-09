package com.example.kotlinbasics

class OuterClass{
    private val name ="Nasim";
    private val age = 56;
    class NestedClass{
        private val location = "Bangladesh";
        public fun show_nested(){
            println("Location: ${location}");
        }

    }
    inner class NestedClass1{
        public fun show_inner_nested(){
            println("Name: ${name}");
            println("Age: ${age}");
        }
    }
}
fun main(){
    val objOuter = OuterClass();
    val objNested = OuterClass.NestedClass();//..Nested Class Instance: No Outer Instance Required...//
    val objInnerNested = objOuter.NestedClass1();//..Inner Nested Class Instance: Outer Instance Required...//
    //...Inner Class's Values...//
    println (objInnerNested.show_inner_nested());
    //....Nested Class's Values...//
    println (objNested.show_nested());
}