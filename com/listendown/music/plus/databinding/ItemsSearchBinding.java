package com.listendown.music.plus.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import com.nmmedit.protect.NativeUtil;

public final class ItemsSearchBinding implements ViewBinding {
   public final ImageButton ivAdd;
   public final ImageView ivCover;
   public final ImageButton ivMenu;
   public final ImageButton ivMv;
   public final LinearLayout root;
   private final LinearLayout rootView;
   public final TextView tvSinger;
   public final TextView tvSongName;

   static {
      NativeUtil.classes2Init0(516);
   }

   private ItemsSearchBinding(
      LinearLayout var1, ImageButton var2, ImageView var3, ImageButton var4, ImageButton var5, LinearLayout var6, TextView var7, TextView var8
   ) {
      this.rootView = var1;
      this.ivAdd = var2;
      this.ivCover = var3;
      this.ivMenu = var4;
      this.ivMv = var5;
      this.root = var6;
      this.tvSinger = var7;
      this.tvSongName = var8;
   }

   public static native ItemsSearchBinding bind(View var0);

   public static native ItemsSearchBinding inflate(LayoutInflater var0);

   public static native ItemsSearchBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2);

   public native LinearLayout getRoot();
}
