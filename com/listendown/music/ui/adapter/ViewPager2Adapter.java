package com.listendown.music.ui.adapter

import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentActivity
import androidx.viewpager2.adapter.FragmentStateAdapter
import com.nmmedit.protect.NativeUtil

class ViewPager2Adapter(fragmentActivity: FragmentActivity, fragmentList: List<Fragment>) : FragmentStateAdapter(var1) {
   public final var fragmentList: List<Fragment>
      internal set

   @JvmStatic
   fun {
      NativeUtil.classes2Init0(671);
   }

   init {
      this.fragmentList = var2;
   }

   public open fun createFragment(position: Int): Fragment {
   }

   public open fun getItemCount(): Int {
   }
}
