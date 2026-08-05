package com.example.app_github_user.activity

import android.util.Log
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.app_github_user.data.ResponseSearchUsers
import com.example.app_github_user.data.User
import com.example.app_github_user.retrofit.ApiConfig
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class HomeViewModel : ViewModel() {
    private  lateinit var clientSearch: Call<ResponseSearchUsers>

    private val _listUser = MutableLiveData<List<User>>()
    val listUser: LiveData<List<User>> = _listUser

    private val _searchUser = MutableLiveData<List<User>>()
    val searchUser: LiveData<List<User>> = _searchUser

    private val _isLoading = MutableLiveData<Boolean>()
    val isLoading: LiveData<Boolean> = _isLoading

    companion object {
        private const val TAG = "HomeViewModel"
    }

    init {
        getDataUserForCard()
    }

    var newText = ""
        set(value) {
            field = value
            if (value != "") {
                if (isLoading.value == true) {
                    searchDataByUsername(value, true)
                } else {
                    searchDataByUsername(value, false)
                }

            }
        }

    private fun getDataUserForCard() {
        _isLoading.value = true
        val client = ApiConfig.getApiService().getAllUser()
        client.enqueue(object : Callback<List<User>> {
            override fun onResponse(
                call: Call<List<User>>,
                response: Response<List<User>>
            ) {
                _isLoading.value = false
                if (response.isSuccessful) {
                    _listUser.value = response.body()
                } else {
                    Log.e(TAG, "onFailure: ${response.message()}")
                }
            }
            override fun onFailure(call: Call<List<User>>, t: Throwable) {
                _isLoading.value = false
                Log.e(TAG, "onFailure: ${t.message.toString()}")
            }
        })
    }

    fun searchDataByUsername (username: String, cancelAction: Boolean) {
        if(cancelAction) {
            clientSearch.cancel()
        }
        _isLoading.value = true
        clientSearch = ApiConfig.getApiService().searchListUser(username)
        clientSearch.enqueue( object : Callback<ResponseSearchUsers> {
            override fun onResponse(
                call: Call<ResponseSearchUsers>,
                response: Response<ResponseSearchUsers>
            ) {
                _isLoading.value = false
                if (response.isSuccessful) {
                    _searchUser.value = response.body()?.items
                } else {
                    Log.e(TAG, "onFailure: ${response.message()}")
                }
            }

            override fun onFailure(call: Call<ResponseSearchUsers>, t: Throwable) {
                Log.e(TAG, "onFailure: ${t.message.toString()}")
            }
        })
    }
}