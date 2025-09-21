package com.listendown.music.plus.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.viewbinding.ViewBinding;
import com.nmmedit.protect.NativeUtil;

public final class ItemPileLayoutBinding implements ViewBinding {
   public final ImageView imageView;
   private final RelativeLayout rootView;

   static {
      NativeUtil.classes2Init0(764);
   }

   private ItemPileLayoutBinding(RelativeLayout var1, ImageView var2) {
      this.rootView = var1;
      this.imageView = var2;
   }

   public static native ItemPileLayoutBinding bind(View var0);

   public static native ItemPileLayoutBinding inflate(LayoutInflater var0);

   public static native ItemPileLayoutBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2);

   public native RelativeLayout getRoot();
}
