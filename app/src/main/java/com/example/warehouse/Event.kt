package com.example.warehouse


interface Event {
    fun sendData(anInt: Int = 0, name: String = "", id: Int = 0)
}
interface EventD {
    fun send() : Boolean
}