package com.example.warehouse.viewmodel

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.warehouse.Bikes
import com.example.warehouse.Body
import com.example.warehouse.repository.Repository
import com.example.warehouse.network.NetworkResult
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject


@HiltViewModel
class viewModel @Inject constructor
    (
    private val repository: Repository
) : ViewModel(){
    private val _response: MutableLiveData<NetworkResult<List<Bikes>>> = MutableLiveData()
    val response: MutableLiveData<NetworkResult<List<Bikes>>> = _response
    fun fetchResponse() = viewModelScope.launch {
            repository.getData().collect{ values -> _response.value = values }
    }

    fun create(bikes: Bikes) = viewModelScope.launch {
        repository.create(bikes)
    }

    private val _responseb: MutableLiveData<NetworkResult<List<Body>>> = MutableLiveData()
    val responseb: MutableLiveData<NetworkResult<List<Body>>> = _responseb
    fun fetchBody() = viewModelScope.launch {
        repository.getBody().collect{ values -> _responseb.value = values }
    }

    fun createBody(body: Body) = viewModelScope.launch {
        repository.createBody(body)
    }

}