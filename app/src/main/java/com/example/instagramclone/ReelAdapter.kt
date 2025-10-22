
package com.example.instagramclone

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup

import androidx.recyclerview.widget.RecyclerView
import com.example.instagramclone.databinding.ItemReelBinding
import com.google.android.exoplayer2.ExoPlayer
import com.google.android.exoplayer2.MediaItem
import com.google.android.exoplayer2.Player

class ReelAdapter(private val reelList: List<ReelData>) :
    RecyclerView.Adapter<ReelAdapter.ReelViewHolder>() {
    private val exoPlayer: HashMap<Int, ExoPlayer> = HashMap()


    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ReelViewHolder {
        val binding = ItemReelBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ReelViewHolder(binding)
    }

    override fun getItemCount(): Int {
        return reelList.size
    }

    override fun onBindViewHolder(holder: ReelViewHolder, position: Int) {
        holder.bind(reelList[position])

        val currentPosition = holder.adapterPosition
        if (currentPosition != RecyclerView.NO_POSITION) {
            exoPlayer[currentPosition]?.pause()
            exoPlayer[currentPosition] = holder.getExoPlayer()!!
        }


    }

    fun releaseAllPlayers() {
        exoPlayer.forEach() {
            it.value.release()
        }
        exoPlayer.clear()
    }

    fun onPageChanged(position: Int) {
        if (position != RecyclerView.NO_POSITION) {
            exoPlayer[position]?.play()
        }

    }


    override fun onViewDetachedFromWindow(holder: ReelViewHolder) {
        super.onViewDetachedFromWindow(holder)
        holder.pausePlayer() // Pause the player when the view is detached
    }

    override fun onViewRecycled(holder: ReelViewHolder) {
        super.onViewRecycled(holder)
        holder.releasePlayer() // Release the player when the view is recycled
        val position = holder.adapterPosition
        if (position != RecyclerView.NO_POSITION) {
            exoPlayer.remove(position) // Remove the player from the map
        }

    }

    inner class ReelViewHolder(private val binding: ItemReelBinding) :
        RecyclerView.ViewHolder(binding.root) {

        private var exoPlayer: ExoPlayer? = null

        fun getExoPlayer(): ExoPlayer? {
            return exoPlayer
        }

        fun bind(reelData: ReelData) {
            // Initialize ExoPlayer
            exoPlayer = ExoPlayer.Builder(binding.root.context).build().apply {
                // Set the media item to play
                val mediaItem = MediaItem.fromUri(reelData.videoUrl)
                setMediaItem(mediaItem)

                // Set the PlayerView
                binding.reelview.player = this

                // Adding listener to handle playback state changes
                addListener(object : Player.Listener {
                    override fun onPlaybackStateChanged(state: Int) {
                        if (state == Player.STATE_BUFFERING) {
                            binding.progressBar.visibility = View.VISIBLE
                        } else {
                            binding.progressBar.visibility = View.GONE
                        }
                    }
                })

                // Prepare player
                prepare()

                // Start playback
                playWhenReady = true
                repeatMode = ExoPlayer.REPEAT_MODE_ONE
            }
        }


        fun startPlayer() {
            exoPlayer?.play()
        }

        fun pausePlayer() {
            exoPlayer?.pause()
        }

        // Release player resources
        fun releasePlayer() {
            exoPlayer?.release()
            exoPlayer = null

        }
    }
}
