package com.listendown.music.plus.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.viewbinding.ViewBinding;
import com.nmmedit.protect.NativeUtil;

public final class AdapterEmptyViewBinding implements ViewBinding {
   public final ImageView imgBg;
   private final RelativeLayout rootView;

   static {
      NativeUtil.classes2Init0(185);
   }

   private AdapterEmptyViewBinding(RelativeLayout var1, ImageView var2) {
      this.rootView = var1;
      this.imgBg = var2;
   }

   public static native AdapterEmptyViewBinding bind(View var0);

   public static native AdapterEmptyViewBinding inflate(LayoutInflater var0);

   public static native AdapterEmptyViewBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2);

   public native RelativeLayout getRoot();
}
