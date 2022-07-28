package com.example.warehouse

import com.example.warehouse.model.Model


interface Event {
    fun sendData(model: List<Model>, int:Int)
}
