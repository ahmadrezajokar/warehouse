package com.example.warehouse


import com.squareup.moshi.Json


data class Bikes(
    @Json(name = "id")
    val id:Long = 0,
    @Json(name = "numberBikes")
    val numberBikes: Long
)