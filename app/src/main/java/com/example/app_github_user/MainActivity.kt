package com.example.app_github_user

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import androidx.appcompat.app.AppCompatDelegate
import androidx.lifecycle.ViewModelProvider
import com.example.app_github_user.setting.SettingPreferences
import com.example.app_github_user.setting.SettingViewModel
import com.example.app_github_user.setting.SettingViewModelBuilder
import com.example.app_github_user.setting.dataStore

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val pref = SettingPreferences.getInstance(dataStore)
        val viewModel = ViewModelProvider(this, SettingViewModelBuilder(pref))[SettingViewModel::class.java]

        viewModel.getThemeSettings().observe(this) {
            viewModel.getAllDataSchema()
            if (it) {
                AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_YES)
            } else {
                AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO)
            }
        }
    }
}