package com.example.warehouse.viewmodel

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.warehouse.model.Bikes
import com.example.warehouse.model.Documents
import com.example.warehouse.model.Model
import com.example.warehouse.model.Users
import com.example.warehouse.repository.RepositoryServer
import com.example.warehouse.network.NetworkResult
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject


@HiltViewModel
class ViewModelServer @Inject constructor
    (
    private val repositoryServer: RepositoryServer,
) : ViewModel() {


    private val _responseBikesAll: MutableLiveData<NetworkResult<List<Bikes>>> = MutableLiveData()
    val responseBikesAll: MutableLiveData<NetworkResult<List<Bikes>>> = _responseBikesAll
    fun findDataBikesAll() = viewModelScope.launch {
        repositoryServer.findBikesAll().collect { values -> _responseBikesAll.value = values }
    }

    private val _responseNationalCodeByUsers: MutableLiveData<NetworkResult<List<Users>>> =
        MutableLiveData()
    val responseNationalCodeByUsers: MutableLiveData<NetworkResult<List<Users>>> =
        _responseNationalCodeByUsers

    fun findNationalCodeByUsers(NationalCode: String) = viewModelScope.launch {
        repositoryServer.findNationalCodeByUsers(NationalCode)
            .collect { values -> responseNationalCodeByUsers.value = values }
    }

    private val _responseNumberBikes: MutableLiveData<NetworkResult<List<Bikes>>> =
        MutableLiveData()
    val responseNumberBikes: MutableLiveData<NetworkResult<List<Bikes>>> = _responseNumberBikes
    fun fetchResponseNumberBikes(numberBikes: Long) = viewModelScope.launch {
        repositoryServer.fetchResponseNumberBikes(numberBikes)
            .collect { values -> responseNumberBikes.value = values }
    }

    fun createBikes(bikes: Bikes) = viewModelScope.launch {
        repositoryServer.createBikes(bikes)
    }

    fun createDocuments(documents: Documents) = viewModelScope.launch {
        repositoryServer.createDocuments(documents)
    }

    private val _responsebUserAll: MutableLiveData<NetworkResult<List<Users>>> = MutableLiveData()
    val responseUserAll: MutableLiveData<NetworkResult<List<Users>>> = _responsebUserAll
    fun findDataUserAll() = viewModelScope.launch {
        repositoryServer.findDataUserAll().collect { values -> _responsebUserAll.value = values }
    }

    fun createBody(model: Model) = viewModelScope.launch {
        repositoryServer.createBody(model)
    }


    fun createCommand(model: Model) = viewModelScope.launch {
        repositoryServer.createCommand(model)
    }

    fun createBackWheel(model: Model) = viewModelScope.launch {
        repositoryServer.createBackWheel(model)
    }

    fun createFrontWheel(model: Model) = viewModelScope.launch {
        repositoryServer.createFrontWheel(model)
    }

    fun createLock(model: Model) = viewModelScope.launch {
        repositoryServer.createLock(model)
    }

    fun createStirrup(model: Model) = viewModelScope.launch {
        repositoryServer.createStirrup(model)
    }

    fun createTheSaddle(model: Model) = viewModelScope.launch {
        repositoryServer.createTheSaddle(model)
    }

    fun createUser(users: Users) = viewModelScope.launch {
        repositoryServer.createUser(users)
    }

    fun updateUser(users: Users, nationalCode: String) = viewModelScope.launch {
        repositoryServer.updateUser(users, nationalCode)
    }

    fun batchCreateCommand(model: List<Model>) = viewModelScope.launch {
        repositoryServer.batchCreateCommand(model)
    }

    fun batchCreateBackWheel(model: List<Model>) = viewModelScope.launch {
        repositoryServer.batchCreateBackWheel(model)
    }

    fun batchCreateFrontWheel(model: List<Model>) = viewModelScope.launch {
        repositoryServer.batchCreateFrontWheel(model)

    }

    fun batchCreateLock(model: List<Model>) = viewModelScope.launch {
        repositoryServer.batchCreateLock(model)

    }

    fun batchCreateStirrup(model: List<Model>) = viewModelScope.launch {
        repositoryServer.batchCreateStirrup(model)

    }

    fun batchCreateSaddle(model: List<Model>) = viewModelScope.launch {
        repositoryServer.batchCreateSaddle(model)
    }

    fun batchCreateBody(model: Array<List<Model>?>) = viewModelScope.launch {
        repositoryServer.batchCreateBody(model)
    }

}