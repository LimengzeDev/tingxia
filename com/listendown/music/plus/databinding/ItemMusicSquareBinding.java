package com.listendown.music.plus.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.viewbinding.ViewBinding;
import com.nmmedit.protect.NativeUtil;

public final class ItemMusicSquareBinding implements ViewBinding {
   public final LinearLayout down;
   public final AppCompatTextView downText;
   public final AppCompatImageView image;
   public final LinearLayout player;
   public final AppCompatImageView playerImage;
   public final AppCompatTextView playerText;
   private final LinearLayout rootView;
   public final AppCompatTextView subtitle;
   public final AppCompatTextView title;
   public final LinearLayout zan;
   public final AppCompatTextView zanText;

   static {
      NativeUtil.classes2Init0(134);
   }

   private ItemMusicSquareBinding(
      LinearLayout var1,
      LinearLayout var2,
      AppCompatTextView var3,
      AppCompatImageView var4,
      LinearLayout var5,
      AppCompatImageView var6,
      AppCompatTextView var7,
      AppCompatTextView var8,
      AppCompatTextView var9,
      LinearLayout var10,
      AppCompatTextView var11
   ) {
      this.rootView = var1;
      this.down = var2;
      this.downText = var3;
      this.image = var4;
      this.player = var5;
      this.playerImage = var6;
      this.playerText = var7;
      this.subtitle = var8;
      this.title = var9;
      this.zan = var10;
      this.zanText = var11;
   }

   public static native ItemMusicSquareBinding bind(View var0);

   public static native ItemMusicSquareBinding inflate(LayoutInflater var0);

   public static native ItemMusicSquareBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2);

   public native LinearLayout getRoot();
}
