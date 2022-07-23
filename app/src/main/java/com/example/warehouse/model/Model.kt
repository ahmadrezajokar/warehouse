package com.example.warehouse.model


import com.squareup.moshi.Json


data class Model(
    @Json(name = "id")
    val id:Long? = 0,
    @Json(name = "name")
    val name: String? = null,
    @Json(name = "anInt")
    val anInt: Int? = null,
    @Json(name = "users")
    var users: Bikes? = Bikes()
)

