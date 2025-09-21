package com.listendown.music.plus.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.viewbinding.ViewBinding;
import com.nmmedit.protect.NativeUtil;

public final class IncludeFootView2Binding implements ViewBinding {
   public final ImageView ivCover;
   private final LinearLayout rootView;

   static {
      NativeUtil.classes2Init0(554);
   }

   private IncludeFootView2Binding(LinearLayout var1, ImageView var2) {
      this.rootView = var1;
      this.ivCover = var2;
   }

   public static native IncludeFootView2Binding bind(View var0);

   public static native IncludeFootView2Binding inflate(LayoutInflater var0);

   public static native IncludeFootView2Binding inflate(LayoutInflater var0, ViewGroup var1, boolean var2);

   public native LinearLayout getRoot();
}
