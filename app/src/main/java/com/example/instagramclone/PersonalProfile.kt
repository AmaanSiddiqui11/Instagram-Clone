package com.example.instagramclone

import ViewPagetrAdapter
import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import androidx.viewpager2.widget.ViewPager2
import com.example.instagramclone.databinding.FragmentPersonalProfileBinding
import com.google.android.material.tabs.TabLayout
import com.google.android.material.tabs.TabLayoutMediator

class PersonalProfile : Fragment() {
    private lateinit var binding: FragmentPersonalProfileBinding
    private var hightList: List<HighlightData> = ArrayList()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        // Initialize ViewBinding
        binding = FragmentPersonalProfileBinding.inflate(inflater, container, false)

        // Fetch data and initialize RecyclerView
        fetchHighlightData()
        initRecyclerView()

        // Set up ViewPager2 and TabLayout
        setupViewPagerAndTabLayout()

        return binding.root
    }

    private fun fetchHighlightData() {
        Log.d("PersonalProfile", "Fetching Instagram data")
        hightList = listOf(
            HighlightData(
                text = "Khass",
                ImageHiglight = R.drawable.khass
            ),
            HighlightData(
                text = "Us",
                ImageHiglight = R.drawable.uss
            ),
            HighlightData(
                text = "Sis wedding",
                ImageHiglight = R.drawable.wedding
            ),
            HighlightData(
                text = "\uD83C\uDF82",
                ImageHiglight = R.drawable.birthday
            ),
            HighlightData(
                text = "chairmanShahb",
                R.drawable.chairman
            ),


            )


    }

    private fun initRecyclerView() {
        binding.HiglightRecyclerView.apply {
            layoutManager = LinearLayoutManager(
                requireContext(),
                RecyclerView.HORIZONTAL,
                false
            )
            setHasFixedSize(true)
            adapter = highlightAdapter(hightList)
        }
    }

    private fun setupViewPagerAndTabLayout() {
        val adapter = ViewPagetrAdapter(this@PersonalProfile)
        binding.viewPager.adapter = adapter

        TabLayoutMediator(binding.tabLayout, binding.viewPager) { tab, position ->
            when (position) {
                0 -> tab.setIcon(R.drawable.pixels)
                1 -> tab.setIcon(R.drawable.reel)
                2 -> tab.setIcon(R.drawable.tags)
            }
        }.attach()
    }
}
