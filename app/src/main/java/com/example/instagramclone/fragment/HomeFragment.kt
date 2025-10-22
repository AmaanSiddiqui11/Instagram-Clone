package com.example.instagramclone.fragment

import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.instagramclone.InstaAdapter
import com.example.instagramclone.InstagramItem
import com.example.instagramclone.InstagramItem2
import com.example.instagramclone.databinding.FragmentHomeBinding
import com.example.instagramclone.storyAdapter


class HomeFragment : Fragment() {
    private lateinit var binding: FragmentHomeBinding
    private var instagramList: List<InstagramItem> = ArrayList()
    private var instagramstory: List<InstagramItem2> = ArrayList()


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        binding = FragmentHomeBinding.inflate(inflater, container, false)
        fetchInstaStoryData()
        fetchInstagramData()
        initRecycleView()

        return binding.root

    }

    private fun fetchInstaStoryData() {
        Log.d("MainActivity", "Fetching Instagram data")
        instagramstory = listOf(
            InstagramItem2(
                storyName = "abdulAzeem",
                instagramStoryImageURL = "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcQBJ7Tcn0yWy2-ZADJJzOzhoCNjutwA0JjwEQ&s"
            ),

            InstagramItem2(
                storyName = "qaziAmaanSiddi..",
                instagramStoryImageURL = "https://static.toiimg.com/photo/74716183.cms"
            ),

            InstagramItem2(
                storyName = "mirza_001_",
                instagramStoryImageURL = "https://i.pinimg.com/236x/5d/c5/ff/5dc5ffbad0d623c3196bf4b55291992d.jpg"
            ),
            InstagramItem2(
                storyName = "quressabir",
                instagramStoryImageURL = "https://d2py10ayqu2jji.cloudfront.net/sudhir-chaudhari.webp"
            ),
            InstagramItem2(
                storyName = "shez_sidd786",
                instagramStoryImageURL = "https://photosbulk.com/wp-content/uploads/2024/08/whatsapp-dp-for-boys-download_12.webp"
            ),
            InstagramItem2(
                storyName = "adnan_shaik..",
                instagramStoryImageURL = "https://yt3.googleusercontent.com/SYkozZrOpn3-xgN0JISI_CwklVGQMzGt2Hs-r7v1wMUXMZkBbM8d264FqCN_Ppnsg4AQeTBdmA=s900-c-k-c0x00ffffff-no-rj"
            ),
            InstagramItem2(
                storyName = "abdulAzeem",
                instagramStoryImageURL = "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcQBJ7Tcn0yWy2-ZADJJzOzhoCNjutwA0JjwEQ&s"
            ),

            InstagramItem2(
                storyName = "qaziAmaanSiddi..",
                instagramStoryImageURL = "https://static.toiimg.com/photo/74716183.cms"
            ),

            InstagramItem2(
                storyName = "mirza_001_",
                instagramStoryImageURL = "https://i.pinimg.com/236x/5d/c5/ff/5dc5ffbad0d623c3196bf4b55291992d.jpg"
            ),
            InstagramItem2(
                storyName = "quressabir",
                instagramStoryImageURL = "https://d2py10ayqu2jji.cloudfront.net/sudhir-chaudhari.webp"
            ),
            InstagramItem2(
                storyName = "shez_sidd786",
                instagramStoryImageURL = "https://photosbulk.com/wp-content/uploads/2024/08/whatsapp-dp-for-boys-download_12.webp"
            ),
            InstagramItem2(
                storyName = "adnan_shaik..",
                instagramStoryImageURL = "https://yt3.googleusercontent.com/SYkozZrOpn3-xgN0JISI_CwklVGQMzGt2Hs-r7v1wMUXMZkBbM8d264FqCN_Ppnsg4AQeTBdmA=s900-c-k-c0x00ffffff-no-rj"
            ),
        )
    }

    private fun fetchInstagramData() {
        Log.d("MainActivity", "Fetching Instagram data")
        instagramList = listOf(
            InstagramItem(
                name = "abdulAzeem_Siddiqui",
                instagramItemImageURL = "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcQ9O9UFfruVkLowmbHb2_y3XSsCot5iw2oVUQ&s"

                ),

            InstagramItem(
                name = "enginAltan07",
                instagramItemImageURL = "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcRE-6fMeq5_QkQmeF1Rs7_l-LAWzcFFGrBs0w&s"
            ),

            InstagramItem(
                name = "narendra_Modi",
                instagramItemImageURL = "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcRMdX0o3kjvg6ScGnVl_vNxRuKJoeiUsmXwNA&s"

            ),
            InstagramItem(
                name = "virat.kohli",
                instagramItemImageURL = "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcR5z8X0gwxceB3YG4ECULy5g-YHoP24aKQX9g&s"

            ),
            InstagramItem(
                name = "shia_quotes",
                instagramItemImageURL = "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcSeZPljIygOV7zxePWrGdGJSulWX5U0ubfWmQ&s"

            ),
            InstagramItem(
                name = "daily03_transform",
                instagramItemImageURL = "https://i.ytimg.com/vi/pwGpEWposdM/sddefault.jpg"

            ),
            InstagramItem(
                name = "abdulAzeem_Siddiqui",
                instagramItemImageURL = "https://images.unsplash.com/photo-1730818203797-897b2838105a"
            ),
            InstagramItem(
                name = "shahrukhan02",
                instagramItemImageURL = "https://i.tribune.com.pk/media/images/1735038-zero_cover-1528967204/1735038-zero_cover-1528967204.jpg"

            ),
            InstagramItem(
                name = "narendra_Modi",
                instagramItemImageURL = "https://static.toiimg.com/photo/74716183.cms"

            ),
            InstagramItem(
                name = "enginAltan07",
                instagramItemImageURL = "https://d2py10ayqu2jji.cloudfront.net/sudhir-chaudhari.webp"

            ),
            InstagramItem(
                name = "enginAltan07",
                instagramItemImageURL = "https://hamariweb.com/profiles/images/profile/7862-891.jpg"
            ),
            InstagramItem(
                name = "abdulAzeem_Siddiqui",
                instagramItemImageURL = "https://yt3.googleusercontent.com/SYkozZrOpn3-xgN0JISI_CwklVGQMzGt2Hs-r7v1wMUXMZkBbM8d264FqCN_Ppnsg4AQeTBdmA=s900-c-k-c0x00ffffff-no-rj"
            ),
            InstagramItem(
                name = "shahrukhan02",
                instagramItemImageURL = "https://i.tribune.com.pk/media/images/1735038-zero_cover-1528967204/1735038-zero_cover-1528967204.jpg"

            ),
            InstagramItem(
                name = "enginAltan07",
                instagramItemImageURL = "https://hamariweb.com/profiles/images/profile/7862-891.jpg"

            ),
            InstagramItem(
                name = "abdulAzeem_Siddiqui",
                instagramItemImageURL = "https://images.unsplash.com/photo-1730818203797-897b2838105a"
            ),
            InstagramItem(
                name = "enginAltan07",
                instagramItemImageURL = "https://hamariweb.com/profiles/images/profile/7862-891.jpg"

            ),
            InstagramItem(
                name = "abdulAzeem_Siddiqui",
                instagramItemImageURL = "https://images.unsplash.com/photo-1730818203797-897b2838105a"
            ),
            InstagramItem(
                name = "shahrukhan02",
                instagramItemImageURL = "https://i.tribune.com.pk/media/images/1735038-zero_cover-1528967204/1735038-zero_cover-1528967204.jpg"

            ),

            )

    }

    private fun initRecycleView() {
        Log.d("MainActivity", "Fetching Instagram data")

        // Initialize the first RecyclerView
        binding.recycle1.apply {
            layoutManager = LinearLayoutManager(
                requireContext(),
                RecyclerView.HORIZONTAL,
                false
            ) // Use requireContext()
            setHasFixedSize(true)
            adapter = storyAdapter(instagramstory)
        }

        // Initialize the second RecyclerView
        binding.recycle2.apply {
            layoutManager = LinearLayoutManager(
                requireContext(),
                RecyclerView.VERTICAL,
                false
            )
            setHasFixedSize(true)
            adapter = InstaAdapter(requireContext(),(instagramList))
        }
    }
}





