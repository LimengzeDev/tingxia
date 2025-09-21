package com.listendown.music.plus.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import com.nmmedit.protect.NativeUtil;

public final class ItemSingerTopBinding implements ViewBinding {
   public final ImageView imgCover;
   private final LinearLayout rootView;
   public final TextView tvName;
   public final TextView tvTitle;

   static {
      NativeUtil.classes2Init0(234);
   }

   private ItemSingerTopBinding(LinearLayout var1, ImageView var2, TextView var3, TextView var4) {
      this.rootView = var1;
      this.imgCover = var2;
      this.tvName = var3;
      this.tvTitle = var4;
   }

   public static native ItemSingerTopBinding bind(View var0);

   public static native ItemSingerTopBinding inflate(LayoutInflater var0);

   public static native ItemSingerTopBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2);

   public native LinearLayout getRoot();
}
