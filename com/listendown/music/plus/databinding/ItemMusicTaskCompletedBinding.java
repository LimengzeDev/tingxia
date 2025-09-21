package com.listendown.music.plus.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.viewbinding.ViewBinding;
import com.nmmedit.protect.NativeUtil;

public final class ItemMusicTaskCompletedBinding implements ViewBinding {
   public final LinearLayout delete;
   public final LinearLayout down;
   public final AppCompatImageView image;
   public final AppCompatImageView player;
   private final LinearLayout rootView;
   public final LinearLayout share;
   public final AppCompatTextView subtitle;
   public final AppCompatTextView title;

   static {
      NativeUtil.classes2Init0(16);
   }

   private ItemMusicTaskCompletedBinding(
      LinearLayout var1,
      LinearLayout var2,
      LinearLayout var3,
      AppCompatImageView var4,
      AppCompatImageView var5,
      LinearLayout var6,
      AppCompatTextView var7,
      AppCompatTextView var8
   ) {
      this.rootView = var1;
      this.delete = var2;
      this.down = var3;
      this.image = var4;
      this.player = var5;
      this.share = var6;
      this.subtitle = var7;
      this.title = var8;
   }

   public static native ItemMusicTaskCompletedBinding bind(View var0);

   public static native ItemMusicTaskCompletedBinding inflate(LayoutInflater var0);

   public static native ItemMusicTaskCompletedBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2);

   public native LinearLayout getRoot();
}
