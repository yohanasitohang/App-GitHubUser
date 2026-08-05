package com.example.app_github_user.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.app_github_user.data.User
import com.example.app_github_user.databinding.ItemRowUserBinding

class ListUserAdapter(private val listUser: ArrayList<User>, private val onClick: (User) -> Unit) :
    RecyclerView.Adapter<ListUserAdapter.ListViewHolder>() {
    private lateinit var binding: ItemRowUserBinding

    inner class ListViewHolder(var binding: ItemRowUserBinding) : RecyclerView.ViewHolder(binding.root) {
        fun bind(user: User) {
            binding.root.setOnClickListener() {
                onClick(user)
            }
        }
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ListUserAdapter.ListViewHolder {
        binding = ItemRowUserBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ListViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ListUserAdapter.ListViewHolder, position: Int) {
        var user = listUser[position]

        Glide.with(holder.itemView)
            .load(user.avatarUrl)
            .placeholder(com.example.app_github_user.R.drawable.ic_launcher_foreground)
            .error(com.example.app_github_user.R.drawable.ic_launcher_foreground)
            .fallback(com.example.app_github_user.R.drawable.ic_launcher_foreground)
            .into(holder.binding.profileImage)

        holder.binding.username.text = user.login
        holder.binding.numberId.text = "${user.type} - ${user.id}"

        holder.bind(user)
    }

    override fun getItemCount(): Int = listUser.size
}