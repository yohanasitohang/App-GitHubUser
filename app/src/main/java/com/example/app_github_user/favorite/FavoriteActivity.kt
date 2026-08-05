package com.example.app_github_user.favorite

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.app_github_user.R
import com.example.app_github_user.activity.DetailUserActivity
import com.example.app_github_user.adapter.ListUserAdapter
import com.example.app_github_user.data.User
import com.example.app_github_user.databinding.ActivityFavoriteBinding

class FavoriteActivity : AppCompatActivity() {
    private var _activityFavBinding: ActivityFavoriteBinding? = null
    private val binding get() = _activityFavBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_favorite)

        _activityFavBinding = ActivityFavoriteBinding.inflate(layoutInflater)
        setContentView(binding?.root)

        binding?.rvFavorite?.layoutManager = LinearLayoutManager(this)
        binding?.rvFavorite?.setHasFixedSize(true)

        val favoriteViewModel = obtainViewModel(this)

        favoriteViewModel.getAllUsers().observe(this) { userList ->
            if (userList != null) {
                setUserData(userList)
            }
        }
        supportActionBar?.hide()
    }

    private fun obtainViewModel(activity: AppCompatActivity): FavoriteViewModel {
        val factory = FavoriteViewModelFactory.getInstance(activity.application)
        return ViewModelProvider(activity, factory)[FavoriteViewModel::class.java]
    }

    private fun setUserData(user: List<User>) {
        val dataUser = ArrayList<User>(user)
        val listUserAdapter = ListUserAdapter(dataUser) { user ->
            sendSelectedUser(user)
        }
        binding?.rvFavorite?.adapter = listUserAdapter
    }

    private fun sendSelectedUser(user: User) {
        val intent = Intent(this, DetailUserActivity::class.java)
        intent.putExtra(DetailUserActivity.EXTRA_USER, user)
        startActivity(intent)
    }

    override fun onBackPressed() {
        finish()
        onBackPressedDispatcher.onBackPressed()
    }

    override fun onSupportNavigateUp(): Boolean {
        onBackPressed()
        return super.onSupportNavigateUp()
    }
}