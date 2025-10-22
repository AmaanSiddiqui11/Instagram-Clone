package com.example.instagramclone.fragment

import android.os.Bundle
import android.renderscript.ScriptGroup.Binding
import android.util.Log
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.MediaController
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import androidx.viewpager2.widget.ViewPager2
import com.example.instagramclone.InstagramItem
import com.example.instagramclone.R
import com.example.instagramclone.ReelAdapter
import com.example.instagramclone.ReelData
import com.example.instagramclone.databinding.FragmentHomeBinding
import com.example.instagramclone.databinding.PersonalreelBinding
import com.example.instagramclone.storyAdapter


class reelFragment : Fragment() {
    private lateinit var binding: PersonalreelBinding
    private lateinit var reelAdapter:ReelAdapter
    private var reelList: List<ReelData> = ArrayList()
//    private var reelAdapter: ReelAdapter? = null



    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        binding = PersonalreelBinding.inflate(inflater, container, false)


viewPager()
        return binding.root



}


    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val videoPlayer=view.findViewById<ViewPager2>(R.id.reelpager)

     val    reelList = listOf(
            ReelData(
                title = "Qazi",
                videoUrl = "https://drive.google.com/uc?export=download&id=1a01LvBjcTinw6r4z1LpzHu9yu2k-xf3l"
            ),
            ReelData(
                title = "Qazi",
                videoUrl = "https://drive.google.com/uc?export=download&id=1a0NfS7NkjcZtHULCotZmZx4jONB_-gqt"

            ),
            ReelData(
                title = "Qazi",
                videoUrl = "https://drive.google.com/uc?export=download&id=1a0SzBKhd87iSo0mK-Q9xcaPPvwluYxXu"
            ),
         ReelData(
             title = "Qazi",
             videoUrl = "https://drive.google.com/uc?export=download&id=1a0YI6U9zztRbFnKuj4JX_FqZhpH_CG2p"
         ),


            )

        val videoAdapter= ReelAdapter(reelList)
        videoPlayer.adapter=videoAdapter
        videoPlayer.registerOnPageChangeCallback(object : ViewPager2.OnPageChangeCallback() {
            override fun onPageSelected(position: Int) {
                super.onPageSelected(position)
                Log.d("ReelFragment", "Page selected: $position")
                // Perform actions when a new page is selected
            }
        })



    }


    private fun viewPager() {
        binding.reelpager.apply {
            orientation = ViewPager2.ORIENTATION_VERTICAL // Set orientation for ViewPager2
            adapter = ReelAdapter(reelList)


            // Add OnPageChangeCallback
            registerOnPageChangeCallback(object : ViewPager2.OnPageChangeCallback() {
                override fun onPageSelected(position: Int) {
                    super.onPageSelected(position)
                    Log.d("ReelFragment", "Page selected: $position")
                    // Perform actions when a new page is selected
                }
            })
        }


    }




    override fun onDestroyView() {
        super.onDestroyView()
        // Release all ExoPlayer instances
    reelAdapter.releaseAllPlayers()
    }


    }

