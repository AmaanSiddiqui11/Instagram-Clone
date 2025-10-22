import androidx.fragment.app.Fragment
import androidx.viewpager2.adapter.FragmentStateAdapter
import com.example.instagramclone.PersonalProfile
import com.example.instagramclone.fragment.GridIconFragment
import com.example.instagramclone.fragment.reeliconFragment
import com.example.instagramclone.fragment.tagiconFragment

class ViewPagetrAdapter(fa: PersonalProfile) : FragmentStateAdapter(fa) {
    override fun getItemCount(): Int {
        return 3
    }

    override fun createFragment(position: Int): Fragment {
        return when (position) {
            0 -> GridIconFragment()
            1 -> reeliconFragment()
            2 -> tagiconFragment()
            else -> GridIconFragment()
        }
    }
}
