package com.example.instagramclone.fragment

import android.media.Image
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.StaggeredGridLayoutManager
import com.example.instagramclone.GridData
import com.example.instagramclone.R
import com.example.instagramclone.databinding.FragmentGridiconBinding
import gridAdapter


class GridIconFragment : Fragment() {
    private lateinit var binding: FragmentGridiconBinding
    private var gridList: List<GridData> = ArrayList()


    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        binding = FragmentGridiconBinding.inflate(inflater, container, false)
        fetchGridData()
        initRecycleView()
        return binding.root
    }

    private fun initRecycleView() {
        binding.recyclegrid.apply {
            layoutManager = StaggeredGridLayoutManager(3, StaggeredGridLayoutManager.VERTICAL)
            adapter = gridAdapter(gridList)
        }
    }

    private fun fetchGridData() {
        gridList = listOf(
            GridData(
                image = R.drawable.abbashoyab
            ),
            GridData(
                image = R.drawable.post1
            ),
            GridData(
                image = R.drawable.post2
            ),
            GridData(
                image = R.drawable.post6
            ),
            GridData(
                image = R.drawable.post4
            ),
            GridData(
                image = R.drawable.post5
            ),

            GridData(
                image = R.drawable.post13
            ),
            GridData(
                image = R.drawable.post9
            ),
            GridData(
                image = R.drawable.post7
            ),
            GridData(
                image = R.drawable.post12
            ),
            GridData(
                image = R.drawable.post11
            ),
            GridData(
                image = R.drawable.post18
            ),
            GridData(
                image = R.drawable.post10
            ),
            GridData(
                image = R.drawable.post15
            ),
            GridData(
                image = R.drawable.post14
            ),
            GridData(
                image = R.drawable.post13
            ),
            GridData(
                image = R.drawable.post16
            ),
            GridData(
                image = R.drawable.post8
            ),
            GridData(
                image = R.drawable.post17
            ),
            GridData(
                image = R.drawable.post20
            ),
            GridData(
                image = R.drawable.post19
            ),




            )
    }
}




