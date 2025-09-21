package com.listendown.music.plus.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import com.nmmedit.protect.NativeUtil;

public final class ItemAppRecommendBinding implements ViewBinding {
   public final ImageView ivIcon;
   public final FrameLayout root;
   private final FrameLayout rootView;
   public final TextView tvDownload;
   public final TextView tvInfo;
   public final TextView tvInfo2;
   public final TextView tvTitle;

   static {
      NativeUtil.classes2Init0(502);
   }

   private ItemAppRecommendBinding(FrameLayout var1, ImageView var2, FrameLayout var3, TextView var4, TextView var5, TextView var6, TextView var7) {
      this.rootView = var1;
      this.ivIcon = var2;
      this.root = var3;
      this.tvDownload = var4;
      this.tvInfo = var5;
      this.tvInfo2 = var6;
      this.tvTitle = var7;
   }

   public static native ItemAppRecommendBinding bind(View var0);

   public static native ItemAppRecommendBinding inflate(LayoutInflater var0);

   public static native ItemAppRecommendBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2);

   public native FrameLayout getRoot();
}
