package com.example.testsuitmedia.ui

import androidx.lifecycle.*
import com.example.testsuitmedia.data.remote.UserRepository
import com.example.testsuitmedia.data.remote.response.DataItem
import kotlinx.coroutines.launch

class UserViewModel(
    private val repository: UserRepository
) : ViewModel() {

    private val _users = MutableLiveData<List<DataItem>>()
    val users: LiveData<List<DataItem>> = _users

    private val _isLoading = MutableLiveData<Boolean>()
    val isLoading: LiveData<Boolean> = _isLoading

    private val _totalPages = MutableLiveData<Int>()
    val totalPages: LiveData<Int> = _totalPages

    private val allUsers = mutableListOf<DataItem>()

    fun getUsers(
        page: Int,
        perPage: Int
    ) {

        _isLoading.value = true

        viewModelScope.launch {

            try {

                val response =
                    repository.getUsers(page, perPage)

                if (page == 1) {
                    allUsers.clear()
                }

                allUsers.addAll(response.data)

                _users.value = allUsers.toList()

                _totalPages.value =
                    response.totalPages

            } catch (e: Exception) {

                if (page == 1) {
                    _users.value = emptyList()
                }

            } finally {

                _isLoading.value = false
            }
        }
    }
}