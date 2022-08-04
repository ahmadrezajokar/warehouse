package com.example.warehouse.model


import androidx.annotation.Keep
import com.squareup.moshi.Json

@Keep
data class User(
    @Json(name = "id")
    val id: Long? = 0,
    @Json(name = "name")
    val name: String? = "",
    @Json(name = "lastName")
    val lastName: String? = "",
    @Json(name = "codeMili")
    val codeMili: String? = "",
    @Json(name = "iemi")
    val IEMI: String? = "",
    @Json(name = "phone")
    val phone: String? = "",
    @Json(name = "password")
    val password: String? = "",
    @Json(name = "numberSaveBikes")
    val numberSaveBikes: Int? = 0,
    @Json(name = "create")
    val create: String? = "",
    @Json(name = "update")
    val update: String? = "",
    @Json(name = "bikes")
    val bikes:Bikes = Bikes()
)




