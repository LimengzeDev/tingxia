package com.youth.banner.adapter;

import android.view.ViewGroup;
import android.view.ViewGroup.LayoutParams;
import android.widget.ImageView;
import android.widget.ImageView.ScaleType;
import com.youth.banner.holder.BannerImageHolder;
import java.util.List;

public abstract class BannerImageAdapter<T> extends BannerAdapter<T, BannerImageHolder> {
   public BannerImageAdapter(List<T> var1) {
      super(var1);
   }

   public BannerImageHolder onCreateHolder(ViewGroup var1, int var2) {
      ImageView var3 = new ImageView(var1.getContext());
      var3.setLayoutParams(new LayoutParams(-1, -1));
      var3.setScaleType(ScaleType.CENTER_CROP);
      return new BannerImageHolder(var3);
   }
}
