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

public final class ItemCustomSongListBinding implements ViewBinding {
   public final ImageView ivCover;
   public final ImageButton ivMenu;
   public final LinearLayout root;
   private final LinearLayout rootView;
   public final TextView tvSingerName;
   public final TextView tvSongListName;

   static {
      NativeUtil.classes2Init0(45);
   }

   private ItemCustomSongListBinding(LinearLayout var1, ImageView var2, ImageButton var3, LinearLayout var4, TextView var5, TextView var6) {
      this.rootView = var1;
      this.ivCover = var2;
      this.ivMenu = var3;
      this.root = var4;
      this.tvSingerName = var5;
      this.tvSongListName = var6;
   }

   public static native ItemCustomSongListBinding bind(View var0);

   public static native ItemCustomSongListBinding inflate(LayoutInflater var0);

   public static native ItemCustomSongListBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2);

   public native LinearLayout getRoot();
}
