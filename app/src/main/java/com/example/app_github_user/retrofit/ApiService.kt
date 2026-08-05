package com.example.app_github_user.retrofit

import com.example.app_github_user.data.DetailUsers
import com.example.app_github_user.data.ResponseSearchUsers
import com.example.app_github_user.data.User
import retrofit2.Call
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface ApiService {
    @GET("users")
    fun getAllUser(): Call<List<User>>

    @GET("search/users")
    fun searchListUser(
        @Query("q") q : String
    ): Call<ResponseSearchUsers>

    @GET("users/{username}")
    fun getDetailUser(
        @Path("username") username: String
    ): Call<DetailUsers>

    @GET("users/{username}/followers")
    fun getFollowersUserList(
        @Path("username") username: String
    ): Call<List<User>>

    @GET("users/{username}/following")
    fun getFollowingUserList(
        @Path("username") username: String
    ): Call<List<User>>
}