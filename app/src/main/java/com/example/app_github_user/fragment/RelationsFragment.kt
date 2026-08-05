package com.example.app_github_user.fragment

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.DividerItemDecoration
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.app_github_user.R
import com.example.app_github_user.activity.DetailUserActivity
import com.example.app_github_user.activity.DetailUserViewModel
import com.example.app_github_user.adapter.ListUserAdapter
import com.example.app_github_user.data.User
import com.example.app_github_user.databinding.FragmentRelationsBinding
import java.util.ArrayList

class RelationsFragment : Fragment() {
    private var _binding: FragmentRelationsBinding? = null
    private val binding get() = _binding!!
    private lateinit var fragmentViewModel: DetailUserViewModel
    private var index: Int = 0
    private var dataEmpty: Boolean = true

    companion object {
        val ARG_SECTION_NUMBER = "arg_section_number"
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentRelationsBinding.inflate(inflater, container, false)
        val view = binding.root
        return view
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        arguments?.let {
            index = it.getInt(ARG_SECTION_NUMBER, 0)
            if (index == 0) {
                binding.contact.text = getString(R.string.information, getString(R.string.followers))
            } else if (index == 1) {
                binding.contact.text = getString(R.string.information, getString(R.string.following))
            }
        }

        fragmentViewModel = activity?.let { ViewModelProvider(it)[DetailUserViewModel::class.java] }!!


        val layoutManager = LinearLayoutManager(activity)
        binding.rvUsers.layoutManager = layoutManager
        val itemDecoration = DividerItemDecoration(activity, layoutManager.orientation)
        binding.rvUsers.addItemDecoration(itemDecoration)

        fragmentViewModel.followers.observe(viewLifecycleOwner) {
            setDataForItemCard(it)
        }

        fragmentViewModel.following.observe(viewLifecycleOwner) {
            setDataForItemCard(it)
        }

        fragmentViewModel.isLoadingContact.observe(viewLifecycleOwner) {
            showLoading(it)
        }
    }

    private fun setDataForItemCard (data: List<User>) {
        var dataUser = data as ArrayList<User>
        if (dataUser.isEmpty()) dataEmpty = true
        else if (dataUser.isNotEmpty()) {
            dataEmpty = false
            val listUserAdapter = ListUserAdapter(dataUser) { user: User ->
                val intentToDetail = Intent(activity, DetailUserActivity::class.java)
                intentToDetail.putExtra(DetailUserActivity.EXTRA_USER, user)
                startActivity(intentToDetail)
            }
            binding.rvUsers.adapter = listUserAdapter
        }

    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    private fun showLoading(isLoading: Boolean) {
        if (isLoading) {
            binding.progressBar.visibility = View.VISIBLE
            binding.rvUsers.alpha = 0.0F
            binding.contact.alpha = 0.0F
        } else {
            binding.progressBar.visibility = View.GONE
            if (dataEmpty == true) {
                binding.contact.alpha = 1F
            }
            else {
                binding.rvUsers.alpha = 1F
                binding.contact.alpha = 0.0F
            }
        }
    }
}