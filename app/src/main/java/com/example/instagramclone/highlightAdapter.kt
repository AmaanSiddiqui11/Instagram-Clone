package com.example.instagramclone

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.instagramclone.databinding.GridiTemBinding
import com.example.instagramclone.databinding.HighlightBinding


class highlightAdapter(private val hightList : List<HighlightData>) :
    RecyclerView.Adapter<highlightAdapter.ViewHolder>() {


    inner class ViewHolder(private val binding: HighlightBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(item: HighlightData) {
            binding.apply {
                texthighlist.text=item.text
                shapehiglight.setImageResource(item.ImageHiglight)
//                Glide.with(binding.root).load(item.HighlightImageUrl)
//                    .centerCrop()
//                    .into(binding.shapehiglight)


            }
        }}


    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): highlightAdapter.ViewHolder {
        val binding = HighlightBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ViewHolder(binding)
    }


    override fun onBindViewHolder(holder: highlightAdapter.ViewHolder, position: Int) {
        holder.bind(hightList[position])
    }

    override fun getItemCount(): Int {
        return hightList.size
    }


}