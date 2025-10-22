package com.example.instagramclone

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.instagramclone.databinding.Eachitem2Binding

class storyAdapter(private val instagramStory: List<InstagramItem2>) :
    RecyclerView.Adapter<storyAdapter.InstagramItem2ViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): InstagramItem2ViewHolder {
        // Corrected the extra comma and type mismatch
        val binding = Eachitem2Binding.inflate(LayoutInflater.from(parent.context), parent, false)
        return InstagramItem2ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: InstagramItem2ViewHolder, position: Int) {
        // Pass the item to the ViewHolder's bind method
        holder.bind(instagramStory[position])
    }

    override fun getItemCount(): Int {
        // Proper return of the list si
        return instagramStory.size
    }

    // ViewHolder class to manage individual items
    inner class InstagramItem2ViewHolder(private val binding: Eachitem2Binding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(item: InstagramItem2) {
//             Bind data to views using data binding
            binding.apply {
                textprofile.text = item.storyName

//image load
                // Log.d("HEllo", "bind: ${item.instagramItemImageURL}")
                Glide.with(binding.root).load(item.instagramStoryImageURL)
                    .centerCrop()
                    .into(binding.postImageStory)


            }
        }
    }
    }
