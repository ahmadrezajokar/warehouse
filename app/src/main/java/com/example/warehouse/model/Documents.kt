package com.example.warehouse.model

import androidx.annotation.Keep
import com.squareup.moshi.Json

@Keep
data class Documents(
    @Json(name = "text")
    var text: String? = "",
    @field:Json(name = "bikes")
    var numberBikes: Bikes? = Bikes()
)
