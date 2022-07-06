package com.example.warehouse.body

import kotlinx.serialization.ExperimentalSerializationApi
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonNames


data class Body(
    @SerialName("id")
    val id: Long,
    @SerialName("twoFrontBranches")
    val twoFrontBranches: Boolean,
    @SerialName("Basket")
    val Basket: Boolean,
    @SerialName("theFrontBright")
    val theFrontBright: Boolean,
    @SerialName("fullSaddle")
    val fullSaddle: Boolean,
    @SerialName("create")
    val create: String,
    @SerialName("update")
    val update: String
)