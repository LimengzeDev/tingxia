package com.listendown.music.plus.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import com.nmmedit.protect.NativeUtil;

public final class ItemSongListSquareBinding implements ViewBinding {
   public final ConstraintLayout clPlaylist;
   public final ImageView ivCover;
   private final ConstraintLayout rootView;
   public final TextView tvSub;
   public final TextView tvTitle;

   static {
      NativeUtil.classes2Init0(895);
   }

   private ItemSongListSquareBinding(ConstraintLayout var1, ConstraintLayout var2, ImageView var3, TextView var4, TextView var5) {
      this.rootView = var1;
      this.clPlaylist = var2;
      this.ivCover = var3;
      this.tvSub = var4;
      this.tvTitle = var5;
   }

   public static native ItemSongListSquareBinding bind(View var0);

   public static native ItemSongListSquareBinding inflate(LayoutInflater var0);

   public static native ItemSongListSquareBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2);

   public native ConstraintLayout getRoot();
}
