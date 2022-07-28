package com.example.warehouse.viewmodel

import android.content.Context
import android.net.ConnectivityManager
import android.net.NetworkCapabilities
import androidx.core.content.ContextCompat.getSystemService
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.warehouse.model.Bikes
import com.example.warehouse.model.Model
import com.example.warehouse.repository.Repository
import com.example.warehouse.network.NetworkResult
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import javax.inject.Inject


@HiltViewModel
class viewModel @Inject constructor
    (
    private val repository: Repository,
) : ViewModel() {


    private val _response: MutableLiveData<NetworkResult<List<Bikes>>> = MutableLiveData()
    val response: MutableLiveData<NetworkResult<List<Bikes>>> = _response
    fun fetchResponse() = viewModelScope.launch {
        repository.getData().collect { values -> _response.value = values }
    }

    fun create(bikes: Bikes) = viewModelScope.launch {
        repository.create(bikes)
    }

    private val _responseb: MutableLiveData<NetworkResult<List<Model>>> = MutableLiveData()
    val responseb: MutableLiveData<NetworkResult<List<Model>>> = _responseb
    fun fetchBody() = viewModelScope.launch {
        repository.getBody().collect { values -> _responseb.value = values }
    }

    fun createBody(model: Model) = viewModelScope.launch {
        repository.createBody(model)
    }

    fun batchCreateBody(model: List<Model>) = viewModelScope.launch {
        repository.batchCreateBody(model)
    }

    fun createCommand(model: Model) = viewModelScope.launch {
        repository.createCommand(model)
    }

    fun createBackWheel(model: Model) = viewModelScope.launch {
        repository.createBackWheel(model)
    }

    fun createFrontWheel(model: Model) = viewModelScope.launch {
        repository.createFrontWheel(model)
    }

    fun createLock(model: Model) = viewModelScope.launch {
        repository.createLock(model)
    }

    fun createStirrup(model: Model) = viewModelScope.launch {
        repository.createStirrup(model)
    }

    fun createTheSaddle(model: Model) = viewModelScope.launch {
        repository.createTheSaddle(model)
    }

}