package com.example.warehouse

import com.example.warehouse.model.Model


interface Event {
    fun sendData(data: ArrayList<Model> = ArrayList<Model>(), posi: Int)
}
