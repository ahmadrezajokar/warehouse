package com.example.warehouse.model


import android.os.Parcel
import android.os.Parcelable
import androidx.annotation.Keep
import com.squareup.moshi.Json
import com.squareup.moshi.JsonClass

@Keep
data class Model(
    @Json(name = "id")
    val id: Long? = 0,
    @Json(name = "name")
    var name: String? = "",
    @Json(name = "anInt")
    var anInt: Int? = 0,
    @field:Json(name = "bikes")
    var numberBikes: Bikes? = null,
    @Json(name = "click")
    var click:Boolean = false
)
