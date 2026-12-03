package com.example.gestiondeplusieurstypedexception

import java.text.NumberFormat

fun main(){
    try {
        val numbers = listOf(10, 20, 30)
        val numbers = numbers[5]
        println(number)
    }catch (e: NumberFormatException){
        println("Invalid number")
    }catch (e: IndexOutOfBoundsException){
        println("The index does not exist")
    }
}