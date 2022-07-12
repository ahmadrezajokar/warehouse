package com.example.warehouse


import com.squareup.moshi.Json


data class Body(
    @Json(name = "id")
    val id:Long = 0,
    @Json(name = "name")
    val name: String = "",
    @Json(name = "aboolean")
    val aboolean: Boolean = false,
    @Json(name = "users")
    val bikes: Int = 0
)