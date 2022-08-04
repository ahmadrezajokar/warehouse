package com.example.warehouse.model


import androidx.annotation.Keep
import com.squareup.moshi.Json

@Keep
data class Model(
    @Json(name = "id")
    val id: Long? = 0,
    @Json(name = "name")
    var name: String? = null,
    @Json(name = "anInt")
    var anInt: Int? = null,
    @Json(name = "users")
    var bikes: Bikes? = Bikes(),
)
