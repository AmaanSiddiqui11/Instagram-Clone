package com.example.instagramclone

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.instagramclone.databinding.GridiTemBinding
import com.example.instagramclone.databinding.SearchbarBinding
import com.google.android.material.search.SearchBar

//
//class SearchAdapter {
//}

class SearchAdapter(private val searchlist: List<SearchData>) :
    RecyclerView.Adapter<SearchAdapter.ViewHolder>() {


    inner class ViewHolder(private val binding: SearchbarBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(item: SearchData) {
            binding.apply {
                Glide.with(binding.root).load(item.SearchImageUrl)
                    .centerCrop()
                    .into(binding.Searchimage)


            }
        }}


    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): SearchAdapter.ViewHolder {
        val binding = SearchbarBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ViewHolder(binding)
    }


    override fun onBindViewHolder(holder: SearchAdapter.ViewHolder, position: Int) {
        holder.bind(searchlist[position])
    }

    override fun getItemCount(): Int {
        return searchlist.size
    }


}