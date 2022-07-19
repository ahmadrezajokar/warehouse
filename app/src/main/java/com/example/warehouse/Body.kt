package com.example.warehouse


import com.squareup.moshi.Json


data class Body(
    @Json(name = "id")
    val id:Long? = 0,
    @Json(name = "name")
    val name: String? = null,
    @Json(name = "aboolean")
    val aboolean: Boolean? = null,
    @Json(name= "bikesId"  )
    var bikesId:Int?= null,
    @Json(name = "users")
    var users: Bikes? = Bikes()
)
