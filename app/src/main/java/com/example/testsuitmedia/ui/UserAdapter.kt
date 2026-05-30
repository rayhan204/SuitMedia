package com.example.testsuitmedia.ui

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.testsuitmedia.data.remote.response.DataItem
import com.example.testsuitmedia.databinding.ItemUserBinding

class UserAdapter(
    private val onClick: (DataItem) -> Unit
) : ListAdapter<DataItem, UserAdapter.ViewHolder>(DIFF_CALLBACK) {

    inner class ViewHolder(
        private val binding: ItemUserBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(user: DataItem) {

            binding.tvName.text =
                "${user.firstName} ${user.lastName}"

            binding.tvEmail.text =
                user.email

            Glide.with(binding.root.context)
                .load(user.avatar)
                .into(binding.ivAvatar)

            binding.root.setOnClickListener {
                onClick(user)
            }
        }
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ViewHolder {

        return ViewHolder(
            ItemUserBinding.inflate(
                LayoutInflater.from(parent.context),
                parent,
                false
            )
        )
    }

    override fun onBindViewHolder(
        holder: ViewHolder,
        position: Int
    ) {
        holder.bind(getItem(position))
    }

    companion object {

        private val DIFF_CALLBACK =
            object : DiffUtil.ItemCallback<DataItem>() {

                override fun areItemsTheSame(
                    oldItem: DataItem,
                    newItem: DataItem
                ): Boolean {
                    return oldItem.id == newItem.id
                }

                override fun areContentsTheSame(
                    oldItem: DataItem,
                    newItem: DataItem
                ): Boolean {
                    return oldItem == newItem
                }
            }
    }
}