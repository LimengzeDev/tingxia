package com.listendown.music.plus.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import com.nmmedit.protect.NativeUtil;

public final class ItemWhiteNoiseBinding implements ViewBinding {
   public final ConstraintLayout clPlaylist;
   public final ImageView imgCover;
   public final CardView rl;
   private final ConstraintLayout rootView;
   public final TextView tvTitle;

   static {
      NativeUtil.classes2Init0(1025);
   }

   private ItemWhiteNoiseBinding(ConstraintLayout var1, ConstraintLayout var2, ImageView var3, CardView var4, TextView var5) {
      this.rootView = var1;
      this.clPlaylist = var2;
      this.imgCover = var3;
      this.rl = var4;
      this.tvTitle = var5;
   }

   public static native ItemWhiteNoiseBinding bind(View var0);

   public static native ItemWhiteNoiseBinding inflate(LayoutInflater var0);

   public static native ItemWhiteNoiseBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2);

   public native ConstraintLayout getRoot();
}
