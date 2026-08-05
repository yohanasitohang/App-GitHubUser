package com.example.app_github_user.activity

import android.content.Intent
import android.os.Build
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.activity.viewModels
import androidx.annotation.StringRes
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import androidx.lifecycle.ViewModelProvider
import androidx.viewpager2.widget.ViewPager2
import com.bumptech.glide.Glide
import com.example.app_github_user.R
import com.example.app_github_user.adapter.SectionsPagerAdapter
import com.example.app_github_user.data.DetailUsers
import com.example.app_github_user.data.User
import com.example.app_github_user.databinding.ActivityDetailUserBinding
import com.example.app_github_user.databinding.ItemDetailUserBinding
import com.example.app_github_user.favorite.FavoriteActivity
import com.example.app_github_user.favorite.FavoriteViewModelFactory
import com.google.android.material.snackbar.Snackbar
import com.google.android.material.tabs.TabLayout
import com.google.android.material.tabs.TabLayoutMediator

class DetailUserActivity : AppCompatActivity() {
    private lateinit var binding: ActivityDetailUserBinding
    private lateinit var bindingInclude: ItemDetailUserBinding
    private val detailViewModel: DetailUserViewModel by viewModels()
    private var isFav: Boolean = false

    companion object {
        const val EXTRA_USER = "extra_user"

        @StringRes
        private val TAB_TITLES = intArrayOf(
            R.string.tab_followers,
            R.string.tab_following
        )
    }

    private fun obtainViewModel(activity: AppCompatActivity): DetailUserViewModel {
        val factory = FavoriteViewModelFactory.getInstance(activity.application)
        return ViewModelProvider(activity, factory)[DetailUserViewModel::class.java]
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDetailUserBinding.inflate(layoutInflater)
        bindingInclude = ItemDetailUserBinding.bind(binding.includedLayout.root)
        val dataParcelable = if (Build.VERSION.SDK_INT >= 33) {
            intent.getParcelableExtra(EXTRA_USER, User::class.java)
        } else {
            @Suppress("DEPRECATION")
            intent.getParcelableExtra(EXTRA_USER)
        } as User
        val detailViewModel = obtainViewModel(this)
        val username = dataParcelable?.login
        detailViewModel.username = username
        setContentView(binding.root)

        val toolbar = findViewById<Toolbar>(R.id.toolbar_detail)
        toolbar?.title = "@$username"
        toolbar?.setTitleTextColor(resources.getColor(R.color.white, resources.newTheme()))
        supportActionBar?.elevation = 0f
        supportActionBar?.hide()

        detailViewModel.detailUser.observe(this) {
            setDataToPage(it)
        }

        detailViewModel.isLoading.observe(this) {
            showLoading(it)
        }

        detailViewModel.getAllUsers().observe(this) {
            isFav = it.contains(dataParcelable)
            if (isFav) {
                binding.iconFavorite.setImageDrawable(
                    resources.getDrawable(
                        R.drawable.fav_filled,
                        theme
                    )
                )
            } else {
                binding.iconFavorite.setImageDrawable(resources.getDrawable(R.drawable.fav_empty, theme))
            }
        }

        binding.iconFavorite.setOnClickListener {
            if (isFav) {
                detailViewModel.delete(dataParcelable)
                binding.iconFavorite.setImageDrawable(resources.getDrawable(R.drawable.fav_empty, theme))
                Snackbar.make(
                    binding.root,
                    StringBuilder(dataParcelable.login + " ").append(resources.getString(R.string.is_deleted_from_fav)),
                    Snackbar.LENGTH_LONG
                )
                    .setAction(
                        resources.getString(R.string.undo)
                    ) {
                        detailViewModel.insert(dataParcelable)
                        Toast.makeText(this, resources.getString(R.string.undo), Toast.LENGTH_SHORT)
                            .show()
                    }.show()
            } else {
                detailViewModel.insert(dataParcelable)
                binding.iconFavorite.setImageDrawable(
                    resources.getDrawable(
                        R.drawable.fav_filled,
                        theme
                    )
                )
                Snackbar.make(
                    binding.root,
                    StringBuilder(dataParcelable.login + " ").append(resources.getString(R.string.is_added_to_fav)),
                    Snackbar.LENGTH_LONG
                )
                    .setAction(
                        resources.getString(R.string.see_favorite)
                    ) { startActivity(Intent(this, FavoriteActivity::class.java)) }.show()
            }
        }

        val sectionsPagerAdapter = SectionsPagerAdapter(this)
        val viewPager: ViewPager2 = findViewById(R.id.view_pager)
        viewPager.adapter = sectionsPagerAdapter
        val tabs: TabLayout = findViewById(R.id.tabs)
        TabLayoutMediator(tabs, viewPager) { tab, position ->
            tab.text = resources.getString(TAB_TITLES[position])
        }.attach()

    }

    private fun setDataToPage (detail: DetailUsers) {
        binding.name.text = detail.name ?: "-"
        Glide.with(this)
            .load(detail.avatarUrl)
            .placeholder(R.drawable.ic_launcher_foreground)
            .error(R.drawable.ic_launcher_foreground)
            .fallback(R.drawable.ic_launcher_foreground)
            .into(binding.profileDetail)

        binding?.apply {
            bindingInclude.folsNum.text = detail.followers.toString()
            bindingInclude.folNum.text = detail.following.toString()
            bindingInclude.repoNum.text = detail.publicRepos.toString()
            bindingInclude.location.text = detail.location ?: "-"
            bindingInclude.company.text = detail.company ?: "-"
        }
    }
    private fun showLoading(isLoading: Boolean) {
        if (isLoading) {
            binding.progressBar.visibility = View.VISIBLE
            binding.mainInfo.alpha = 0.0F
            binding.viewPager.alpha = 0.0F
        } else {
            binding.progressBar.visibility = View.GONE
            binding.mainInfo.alpha = 1F
            binding.viewPager.alpha = 1F
        }
    }
}