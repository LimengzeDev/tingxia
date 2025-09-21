package com.listendown.music.ui.adapter;

import android.view.View;
import android.view.ViewGroup;
import androidx.viewpager.widget.PagerAdapter;
import com.nmmedit.protect.NativeUtil;
import java.util.List;

public class TabAdapter extends PagerAdapter {
   private final List<View> listRecyclerView;

   static {
      NativeUtil.classes2Init0(197);
   }

   public TabAdapter(List<View> var1) {
      this.listRecyclerView = var1;
   }

   public native void destroyItem(ViewGroup var1, int var2, Object var3);

   public native int getCount();

   public native CharSequence getPageTitle(int var1);

   public native Object instantiateItem(ViewGroup var1, int var2);

   public native boolean isViewFromObject(View var1, Object var2);
}
