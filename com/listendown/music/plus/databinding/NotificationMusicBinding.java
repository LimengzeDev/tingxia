package com.listendown.music.plus.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import com.nmmedit.protect.NativeUtil;

public final class NotificationMusicBinding implements ViewBinding {
   public final ImageView close;
   public final ImageView image;
   public final ImageView imgLike;
   public final ImageView imgLyric;
   public final ImageView imgNext;
   public final ImageView imgPlayOrPause;
   public final ImageView imgPrev;
   public final LinearLayout notice;
   public final RelativeLayout root;
   private final LinearLayout rootView;
   public final TextView tvName;
   public final TextView tvTitle;

   static {
      NativeUtil.classes2Init0(478);
   }

   private NotificationMusicBinding(
      LinearLayout var1,
      ImageView var2,
      ImageView var3,
      ImageView var4,
      ImageView var5,
      ImageView var6,
      ImageView var7,
      ImageView var8,
      LinearLayout var9,
      RelativeLayout var10,
      TextView var11,
      TextView var12
   ) {
      this.rootView = var1;
      this.close = var2;
      this.image = var3;
      this.imgLike = var4;
      this.imgLyric = var5;
      this.imgNext = var6;
      this.imgPlayOrPause = var7;
      this.imgPrev = var8;
      this.notice = var9;
      this.root = var10;
      this.tvName = var11;
      this.tvTitle = var12;
   }

   public static native NotificationMusicBinding bind(View var0);

   public static native NotificationMusicBinding inflate(LayoutInflater var0);

   public static native NotificationMusicBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2);

   public native LinearLayout getRoot();
}
