package com.listendown.music.plus.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import com.nmmedit.protect.NativeUtil;

public final class ItemSongTop2Binding implements ViewBinding {
   public final ImageView imgCover;
   private final LinearLayout rootView;
   public final TextView tvSong1;
   public final TextView tvSong2;
   public final TextView tvSong3;
   public final TextView tvTitle;

   static {
      NativeUtil.classes2Init0(869);
   }

   private ItemSongTop2Binding(LinearLayout var1, ImageView var2, TextView var3, TextView var4, TextView var5, TextView var6) {
      this.rootView = var1;
      this.imgCover = var2;
      this.tvSong1 = var3;
      this.tvSong2 = var4;
      this.tvSong3 = var5;
      this.tvTitle = var6;
   }

   public static native ItemSongTop2Binding bind(View var0);

   public static native ItemSongTop2Binding inflate(LayoutInflater var0);

   public static native ItemSongTop2Binding inflate(LayoutInflater var0, ViewGroup var1, boolean var2);

   public native LinearLayout getRoot();
}
