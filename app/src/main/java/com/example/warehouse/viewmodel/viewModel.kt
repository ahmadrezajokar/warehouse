package com.example.warehouse.viewmodel

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.warehouse.model.Bikes
import com.example.warehouse.model.Documents
import com.example.warehouse.model.Model
import com.example.warehouse.model.User
import com.example.warehouse.repository.Repository
import com.example.warehouse.network.NetworkResult
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject


@HiltViewModel
class viewModel @Inject constructor
    (
    private val repository: Repository,
) : ViewModel() {


    private val _response: MutableLiveData<NetworkResult<List<Bikes>>> = MutableLiveData()
    val response: MutableLiveData<NetworkResult<List<Bikes>>> = _response
    fun fetchResponseData() = viewModelScope.launch {
        repository.getData().collect { values -> _response.value = values }
    }

    private val _responseUser: MutableLiveData<NetworkResult<List<User>>> = MutableLiveData()
    val responseUser: MutableLiveData<NetworkResult<List<User>>> = _responseUser
    fun fetchResponseUserCodMli(codeMli: String) = viewModelScope.launch {
        repository.getUserCodMli(codeMli).collect { values -> responseUser.value = values }
    }

    private val _responseNumberBikes: MutableLiveData<NetworkResult<List<Bikes>>> =
        MutableLiveData()
    val responseNumberBikes: MutableLiveData<NetworkResult<List<Bikes>>> = _responseNumberBikes
    fun fetchResponseNumberBikes(numberBikes: Long) = viewModelScope.launch {
        repository.getNumberBikes(numberBikes)
            .collect { values -> responseNumberBikes.value = values }
    }

    fun create(bikes: Bikes) = viewModelScope.launch {
        repository.create(bikes)
    }
    fun createDocuments(model: Documents) = viewModelScope.launch {
        repository.createDocuments(model)
    }

    private val _responseb: MutableLiveData<NetworkResult<List<User>>> = MutableLiveData()
    val responseb: MutableLiveData<NetworkResult<List<User>>> = _responseb
    fun fetchUser() = viewModelScope.launch {
        repository.getUser().collect { values -> _responseb.value = values }
    }

    fun createBody(model: Model) = viewModelScope.launch {
        repository.createBody(model)
    }

    fun batchCreateBody(model: Array<List<Model>?>) = viewModelScope.launch {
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

    fun createUser(user: User) = viewModelScope.launch {
        repository.createUser(user)
    }

    fun updateUser(user: User, codeMli: String) = viewModelScope.launch {
        repository.updateUser(user, codeMli)
    }

    fun batchCreateCommand(model: List<Model>) = viewModelScope.launch {
        repository.batchCreateCommand(model)
    }

    fun batchCreateBackWheel(model: List<Model>) = viewModelScope.launch {
        repository.batchCreateBackWheel(model)
    }

    fun batchCreateFrontWheel(model: List<Model>) = viewModelScope.launch {
        repository.batchCreateFrontWheel(model)

    }

    fun batchCreateLock(model: List<Model>) = viewModelScope.launch {
        repository.batchCreateLock(model)

    }

    fun batchCreateStirrup(model: List<Model>) = viewModelScope.launch {
        repository.batchCreateStirrup(model)

    }

    fun batchCreateSaddle(model: List<Model>) = viewModelScope.launch {
        repository.batchCreateSaddle(model)
    }

}