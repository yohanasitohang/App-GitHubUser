package com.example.app_github_user.data

import com.google.gson.annotations.SerializedName

data class DetailUsers(

    @field:SerializedName("avatar_url")
    val avatarUrl: String,

    @field:SerializedName("followers")
    val followers: Int,

    @field:SerializedName("following")
    val following: Int,

    @field:SerializedName("name")
    val name: String,

    @field:SerializedName("twitter_username")
    val twitterUsername: String,

    @field:SerializedName("bio")
    val bio: Any,

    @field:SerializedName("company")
    val company: String,

    @field:SerializedName("location")
    val location: String,

    @field:SerializedName("public_repos")
    val publicRepos: Int,

    @field:SerializedName("login")
    val login: String,

    @field:SerializedName("public_gists")
    val publicGists: Int,

    @field:SerializedName("email")
    val email: Any
)