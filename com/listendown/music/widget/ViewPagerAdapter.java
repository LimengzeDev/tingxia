package com.listendown.music.widget;

import android.view.View;
import android.view.ViewGroup;
import androidx.viewpager.widget.PagerAdapter;
import com.nmmedit.protect.NativeUtil;
import java.util.ArrayList;
import java.util.List;

public class ViewPagerAdapter extends PagerAdapter {
   private final List<View> mListViews;

   static {
      NativeUtil.classes2Init0(144);
   }

   public ViewPagerAdapter() {
      this.mListViews = new ArrayList<>();
   }

   public ViewPagerAdapter(List<View> var1) {
      this.mListViews = var1;
   }

   public native void addView(View var1);

   public native void destroyItem(ViewGroup var1, int var2, Object var3);

   public native int getCount();

   public native Object instantiateItem(ViewGroup var1, int var2);

   public native boolean isViewFromObject(View var1, Object var2);
}
