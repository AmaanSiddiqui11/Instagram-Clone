import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.instagramclone.GridData
import com.example.instagramclone.R
import com.example.instagramclone.databinding.GridiTemBinding




class gridAdapter(private val gridListDetails: List<GridData>) :
    RecyclerView.Adapter<gridAdapter.ViewHolder>() {


    inner class ViewHolder(private val binding: GridiTemBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(item: GridData) {
            binding.apply {
gridimage1st.setImageResource(item.image)




            }
        }}


    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): gridAdapter.ViewHolder {
        val binding = GridiTemBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ViewHolder(binding)
    }


    override fun onBindViewHolder(holder: gridAdapter.ViewHolder, position: Int) {
      holder.bind(gridListDetails[position])
    }

    override fun getItemCount(): Int {
        return gridListDetails.size
    }


}