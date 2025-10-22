//package com.example.instagramclone
//
//import android.util.Log
//
//import android.view.LayoutInflater
//import android.view.ViewGroup
//
//import androidx.recyclerview.widget.RecyclerView
//import com.bumptech.glide.Glide
//import com.example.instagramclone.databinding.EachitemBinding
//
//class InstaAdapter(private val itemList: List<InstagramItem>) :
//    RecyclerView.Adapter<InstaAdapter.InstagramItemViewHolder>() {
//
//    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): InstagramItemViewHolder {
//        // Corrected the extra comma and type mismatch
//        val binding = EachitemBinding.inflate(LayoutInflater.from(parent.context), parent, false)
//        return InstagramItemViewHolder(binding)
//    }
//
//    override fun onBindViewHolder(holder: InstagramItemViewHolder, position: Int) {
//        // Pass the item to the ViewHolder's bind method
//        holder.bind(itemList[position])
//    }
//
//    override fun getItemCount(): Int {
//        // Proper return of the list size
//        return itemList.size
//    }
//
//    // ViewHolder class to manage individual items
//    inner class InstagramItemViewHolder(private val binding: EachitemBinding) :
//        RecyclerView.ViewHolder(binding.root) {
//
//        fun bind(item: InstagramItem) {
////             Bind data to views using data binding
//            binding.apply {
//                profileName.text = item.name
//
//
////image load
//                Log.d("HEllo", "bind: ${item.instagramItemImageURL}")
//                Glide.with(binding.root).load(item.instagramItemImageURL)
//                    .centerCrop()
//                    .into(binding.postImage)
//
//
//            }
//        }
//    }
//
//}
package com.example.instagramclone

import android.content.Context
import android.util.Log
import android.view.LayoutInflater
import android.view.ViewGroup
import android.widget.ImageView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.instagramclone.databinding.EachitemBinding

class InstaAdapter(private val context: Context, private val itemList: List<InstagramItem>) :
    RecyclerView.Adapter<InstaAdapter.InstagramItemViewHolder>() {

    private val sharedPreferences = context.getSharedPreferences("LikePrefs", Context.MODE_PRIVATE)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): InstagramItemViewHolder {
        val binding = EachitemBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return InstagramItemViewHolder(binding)
    }

    override fun onBindViewHolder(holder: InstagramItemViewHolder, position: Int) {
        holder.bind(itemList[position])
    }

    override fun getItemCount(): Int = itemList.size

    inner class InstagramItemViewHolder(private val binding: EachitemBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(item: InstagramItem) {
            binding.profileName.text = item.name

            // Load Image
            Log.d("HEllo", "bind: ${item.instagramItemImageURL}")
            Glide.with(binding.root).load(item.instagramItemImageURL)
                .centerCrop()
                .into(binding.postImage)

            // Like Button Logic
            val isLiked = sharedPreferences.getBoolean("liked_${item.name}", false)
            updateLikeButton(binding.heartlikeable, isLiked)

            binding.heartlikeable.setOnClickListener {
                val newLikeState = !sharedPreferences.getBoolean("liked_${item.name}", false)
                sharedPreferences.edit().putBoolean("liked_${item.name}", newLikeState).apply()
                updateLikeButton(binding.heartlikeable, newLikeState)
            }
        }

        private fun updateLikeButton(likeButton: ImageView, isLiked: Boolean) {
            if (isLiked) {
                likeButton.setImageResource(R.drawable.filled)
            } else {
                likeButton.setImageResource(R.drawable.unfilled)
            }
        }



}
    }

