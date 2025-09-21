package com.listendown.music.plus.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import com.nmmedit.protect.NativeUtil;

public final class ItemPlayerPageMenuBinding implements ViewBinding {
   public final ImageView ivIcon;
   public final LinearLayout root;
   private final LinearLayout rootView;
   public final TextView tvTitle;

   static {
      NativeUtil.classes2Init0(289);
   }

   private ItemPlayerPageMenuBinding(LinearLayout var1, ImageView var2, LinearLayout var3, TextView var4) {
      this.rootView = var1;
      this.ivIcon = var2;
      this.root = var3;
      this.tvTitle = var4;
   }

   public static native ItemPlayerPageMenuBinding bind(View var0);

   public static native ItemPlayerPageMenuBinding inflate(LayoutInflater var0);

   public static native ItemPlayerPageMenuBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2);

   public native LinearLayout getRoot();
}
