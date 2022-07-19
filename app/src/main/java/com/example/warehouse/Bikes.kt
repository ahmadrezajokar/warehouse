package com.example.warehouse


import com.squareup.moshi.Json

data class Bikes(
    @Json(name = "id" )
    var id: Int? = null,
    @Json(name = "numberBikes")
    val numberBikes: Long? = 0
)




