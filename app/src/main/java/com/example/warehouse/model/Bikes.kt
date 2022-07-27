package com.example.warehouse.model


import androidx.annotation.Keep
import com.squareup.moshi.Json

@Keep
data class Bikes(
    @Json(name = "id")
    var id: Int? = null,
    @Json(name = "numberBikes")
    val numberBikes: Long? = 0,
    @Json(name = "chassisNumber")
    val chassisNumber: String? = "",
    @Json(name = "create")
    val create: String? = null,
    @Json(name = "update")
    val update: String? = null,
)




