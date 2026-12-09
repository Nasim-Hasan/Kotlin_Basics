package com.example.kotlinbasics

open class Base(){
    private val a = 1;
    public val b=2;
    protected open val c=3;
    internal open val d=4;

    protected open fun getPrivate():Int{
        return a;
    }
}

class Derived: Base(){

    public override val c=5;
    public override val d=6;
    public fun getShow():Int{
        return getPrivate();
    }
}

fun main(){
    val base = Base();
    val derived = Derived();
    //...Base Class's Variables...//
    println ("Base Class's Variables:");
    //println ("Private Variable: ${base.a}");
    println ("Public Variable: ${base.b}");
    // println ("Protected Variable: ${base.c}");
    println ("Internal Variable: ${base.d}");
    //...Derived Class's Variables...//
    println ("Derived Class's Variables:");
    println ("Private Variable: ${derived.getShow()}");
    println ("Public Variable: ${derived.b}");
    println ("Overridden Protected Variable: ${derived.c}");
    println ("Overridden Internal Variable: ${derived.d}");

}