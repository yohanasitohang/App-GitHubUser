package com.example.app_github_user.activity

import android.app.SearchManager
import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.view.Menu
import android.view.MenuItem
import android.view.View
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.SearchView
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.DividerItemDecoration
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.app_github_user.R
import com.example.app_github_user.adapter.ListUserAdapter
import com.example.app_github_user.data.User
import com.example.app_github_user.databinding.ActivityHomeBinding
import com.example.app_github_user.favorite.FavoriteActivity
import com.example.app_github_user.setting.Setting
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import java.util.ArrayList

class HomeActivity : AppCompatActivity() {
    private lateinit var binding: ActivityHomeBinding
    private val homeViewModel: HomeViewModel by viewModels()
    private var preliminaryData = listOf<User>()
    private var priorQuery: String? = null
    private var searchJob: Job? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityHomeBinding.inflate(layoutInflater)
        setContentView(binding.root)

        homeViewModel.listUser.observe(this) { userdata ->
            preliminaryData = userdata
            if (homeViewModel.newText.isEmpty()) setDataForItemCard(preliminaryData)
        }
        homeViewModel.isLoading.observe(this) {
            showLoading(it)
        }
        homeViewModel.searchUser.observe(this) { userdata ->
            if (homeViewModel.newText.isNotEmpty()) setDataForItemCard(userdata)
        }

        val layoutManager = LinearLayoutManager(this)
        binding.rvUsers.layoutManager = layoutManager
        val itemDecoration = DividerItemDecoration(this, layoutManager.orientation)
        binding.rvUsers.addItemDecoration(itemDecoration)
    }

    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        val inflater = menuInflater
        inflater.inflate(R.menu.option_menu, menu)

        val searchManager = getSystemService(Context.SEARCH_SERVICE) as SearchManager
        val searchItem = menu?.findItem(R.id.search)
        val searchView = searchItem?.actionView as SearchView
        searchView.setSearchableInfo(searchManager.getSearchableInfo(componentName))
        searchView.queryHint = resources.getString(R.string.placeholder)

        priorQuery = homeViewModel.newText
        if (priorQuery != "") {
            searchItem.expandActionView()
            searchView.setQuery(priorQuery, false)
        }

        searchView.setOnQueryTextListener(object : SearchView.OnQueryTextListener {
            override fun onQueryTextSubmit(query: String): Boolean {
                search(query, priorQuery)
                return true
            }
            override fun onQueryTextChange(newText: String): Boolean {
                Log.w("NewText", "$newText + $priorQuery")
                if (newText.isEmpty()) {
                    setDataForItemCard(preliminaryData)
                    homeViewModel.newText = ""
                } else {
                    searchJob?.cancel()
                    searchJob = lifecycleScope.launch {
                        delay(500)
                        search(newText, priorQuery)
                    }
                }
                return false
            }
        })
        return super.onCreateOptionsMenu(menu)
    }

    fun search(newText: String, priorQuery: String?) {
        if (newText != priorQuery) {
            homeViewModel.newText = newText.trim()
            this.priorQuery = null
            homeViewModel.searchDataByUsername(newText,true)
        }
    }

    private fun setDataForItemCard (data: List<User>) {
        var dataUser = data as ArrayList<User>
        val listUserAdapter = ListUserAdapter(dataUser) { user: User ->
            val intentToDetail = Intent(this@HomeActivity, DetailUserActivity::class.java)
            intentToDetail.putExtra(DetailUserActivity.EXTRA_USER, user)
            startActivity(intentToDetail)
        }
        binding.rvUsers.adapter = listUserAdapter
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        val id = item.itemId
        if (id == R.id.setting_menu) {
            startActivity(Intent(this@HomeActivity, Setting::class.java))
            return true
        } else if (id == R.id.favorit_menu) {
            startActivity(Intent(this@HomeActivity, FavoriteActivity::class.java))
            return true
        }
        return super.onOptionsItemSelected(item)
    }

    private fun showLoading(isLoading: Boolean) {
        if (isLoading) {
            binding.progressBar.visibility = View.VISIBLE
            binding.rvUsers.alpha = 0.0F
        } else {
            binding.progressBar.visibility = View.GONE
            binding.rvUsers.alpha = 1F
        }
    }

    override fun onBackPressed() {
        super.getOnBackPressedDispatcher()
        finishAffinity()
        finish()
    }
}