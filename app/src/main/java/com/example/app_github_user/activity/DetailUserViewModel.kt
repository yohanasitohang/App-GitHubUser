package com.example.app_github_user.activity

import android.app.Application
import android.util.Log
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.app_github_user.data.DetailUsers
import com.example.app_github_user.data.User
import com.example.app_github_user.db.UserRepository
import com.example.app_github_user.retrofit.ApiConfig
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class DetailUserViewModel (application: Application) : ViewModel() {
    private val _detailUser = MutableLiveData<DetailUsers>()
    val detailUser: LiveData<DetailUsers> = _detailUser

    private val _followers = MutableLiveData<List<User>>()
    val followers: LiveData<List<User>> = _followers

    private val _following = MutableLiveData<List<User>>()
    val following: LiveData<List<User>> = _following

    private val _isLoading = MutableLiveData<Boolean>()
    val isLoading: LiveData<Boolean> = _isLoading

    private val _isLoadingContact = MutableLiveData<Boolean>()
    val isLoadingContact: LiveData<Boolean> = _isLoadingContact

    private val mUserRepository: UserRepository = UserRepository(application)
    fun getAllUsers(): LiveData<List<User>> = mUserRepository.getAllUsers()
    fun insert(user: User) {
        mUserRepository.insert(user)
    }

    fun delete(user: User) {
        mUserRepository.delete(user)
    }

    companion object {
        private const val TAG = "DetailUserViewModel"
    }

    var username: String? = ""
        set(value) {
            field = value
            if (value != null) {
                getDetailUser(value)
                getFollowersUser(value)
                getFollowingUser(value)
            }
        }

    private fun getDetailUser(username: String) {
        _isLoading.value = true
        val client = ApiConfig.getApiService().getDetailUser(username)
        Log.w("CHECK", username)
        client.enqueue(object: Callback<DetailUsers> {
            override fun onResponse(
                call: Call<DetailUsers>,
                response: Response<DetailUsers>
            ) {
                _isLoading.value = false
                if (response.isSuccessful) {
                    _detailUser.value = response.body()
                } else {
                    Log.e(TAG, "onFailure: ${response.message()}")
                }
            }

            override fun onFailure(call: Call<DetailUsers>, t: Throwable) {
                _isLoading.value = false
                Log.e(TAG, "onFailure: ${t.message.toString()}")
            }
        })
    }

    private fun getFollowersUser(username: String) {
        _isLoadingContact.value = true
        val client = ApiConfig.getApiService().getFollowersUserList(username)
        client.enqueue(object: Callback<List<User>> {
            override fun onResponse(
                call: Call<List<User>>,
                response: Response<List<User>>) {
                _isLoadingContact.value = false
                if (response.isSuccessful) {
                    _followers.value = response.body()
                } else {
                    Log.e(TAG, "onFailure: ${response.message()}")
                }
            }

            override fun onFailure(call: Call<List<User>>, t: Throwable) {
                Log.e(TAG, "onFailure: ${t.message.toString()}")
            }
        })
    }

    private fun getFollowingUser(username: String) {
        _isLoadingContact.value = true
        val client = ApiConfig.getApiService().getFollowingUserList(username)
        client.enqueue(object: Callback<List<User>> {
            override fun onResponse(
                call: Call<List<User>>,
                response: Response<List<User>>) {
                _isLoadingContact.value = false
                if (response.isSuccessful) {
                    _following.value = response.body()
                } else {
                    Log.e(TAG, "onFailure: ${response.message()}")
                }
            }

            override fun onFailure(call: Call<List<User>>, t: Throwable) {
                Log.e(TAG, "onFailure: ${t.message.toString()}")
            }
        })
    }
}