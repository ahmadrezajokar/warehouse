package com.example.warehouse.model


import androidx.annotation.Keep
import com.squareup.moshi.Json

@Keep
data class Role(
    @Json(name = "id")
    var id: Int? = null,
    @Json(name = "name")
    val name: String? = "",
)




