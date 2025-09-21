package com.listendown.music.plus.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import com.nmmedit.protect.NativeUtil;

public final class IncludeSongListHeadBinding implements ViewBinding {
   public final ImageView imageView4;
   public final ImageView ivCover;
   private final ConstraintLayout rootView;
   public final TextView tvTitle;

   static {
      NativeUtil.classes2Init0(391);
   }

   private IncludeSongListHeadBinding(ConstraintLayout var1, ImageView var2, ImageView var3, TextView var4) {
      this.rootView = var1;
      this.imageView4 = var2;
      this.ivCover = var3;
      this.tvTitle = var4;
   }

   public static native IncludeSongListHeadBinding bind(View var0);

   public static native IncludeSongListHeadBinding inflate(LayoutInflater var0);

   public static native IncludeSongListHeadBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2);

   public native ConstraintLayout getRoot();
}
