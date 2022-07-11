package com.example.warehouse


import com.squareup.moshi.Json


data class Products(
    @Json(name =
    "id")
    val id: Int = 0 ,
    @Json(name = "name")
    val name: String,
    @Json (name = "aboolean")
    var aboolean: Boolean,
)
