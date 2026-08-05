package com.example.app_github_user.adapter

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import androidx.viewpager2.adapter.FragmentStateAdapter
import com.example.app_github_user.fragment.RelationsFragment

class SectionsPagerAdapter(activity: AppCompatActivity) : FragmentStateAdapter(activity) {
    override fun getItemCount(): Int = 2

    override fun createFragment(position: Int): Fragment {
        val fragment = RelationsFragment()
        fragment.arguments = Bundle().apply {
            putInt(RelationsFragment.ARG_SECTION_NUMBER, position)
        }
        return fragment
    }
}