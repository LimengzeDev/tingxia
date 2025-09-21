package com.listendown.music.ui.adapter

import android.view.View
import android.view.ViewGroup
import androidx.viewpager.widget.PagerAdapter
import com.nmmedit.protect.NativeUtil

class ViewPageAdapter(listRecyclerView: List<View>?) : PagerAdapter {
   private final var listRecyclerView: List<View>?

   @JvmStatic
   fun {
      NativeUtil.classes2Init0(564);
   }

   init {
      this.listRecyclerView = var1;
   }

   public open fun destroyItem(container: ViewGroup, position: Int, `object`: Any) {
   }

   public open fun getCount(): Int {
   }

   public open fun getPageTitle(position: Int): CharSequence? {
   }

   public open fun instantiateItem(container: ViewGroup, position: Int): Any {
   }

   public open fun isViewFromObject(view: View, `object`: Any): Boolean {
   }
}
