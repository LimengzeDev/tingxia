package com.listendown.music.plus.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.viewbinding.ViewBinding;
import com.nmmedit.protect.NativeUtil;

public final class IncludeFootViewBinding implements ViewBinding {
   public final ImageView ivCover;
   private final LinearLayout rootView;

   static {
      NativeUtil.classes2Init0(279);
   }

   private IncludeFootViewBinding(LinearLayout var1, ImageView var2) {
      this.rootView = var1;
      this.ivCover = var2;
   }

   public static native IncludeFootViewBinding bind(View var0);

   public static native IncludeFootViewBinding inflate(LayoutInflater var0);

   public static native IncludeFootViewBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2);

   public native LinearLayout getRoot();
}
