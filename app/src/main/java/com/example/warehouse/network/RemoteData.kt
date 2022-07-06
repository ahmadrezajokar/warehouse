package com.example.warehouse.network

import com.example.warehouse.network.Api
import javax.inject.Inject

class RemoteData @Inject constructor(private val api: Api) {

    fun getBody() = api.getBody()
}