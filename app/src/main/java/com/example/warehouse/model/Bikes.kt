package com.example.warehouse.model


import androidx.annotation.Keep
import com.squareup.moshi.Json
import com.squareup.moshi.JsonClass
import kotlinx.serialization.json.JsonNames

@Keep

data class Bikes(
    @Json(name = "id")
    var id: Long? = null,
    @Json(name = "numberBikes")
    val numberBikes: Long? = 0,
    @Json(name = "chassisNumber")
    val chassisNumber: String? = "",
    @field:Json(name = "users")
    var users: User? = null,
    @Json(name = "create")
    val create: String? = null,
    @Json(name = "update")
    val update: String? = null,
    )




