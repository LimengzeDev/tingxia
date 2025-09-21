package com.listendown.music.plus.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.viewbinding.ViewBinding;
import com.nmmedit.protect.NativeUtil;
import de.hdodenhof.circleimageview.CircleImageView;

public final class ActivityAppPromotionBinding implements ViewBinding {
   public final TextView btnDownload;
   public final CircleImageView circleImageView;
   public final ImageView ivContent;
   private final LinearLayout rootView;
   public final Toolbar toolbar;
   public final TextView tvAppInfo;
   public final TextView tvAppName;
   public final TextView tvContent;

   static {
      NativeUtil.classes2Init0(48);
   }

   private ActivityAppPromotionBinding(
      LinearLayout var1, TextView var2, CircleImageView var3, ImageView var4, Toolbar var5, TextView var6, TextView var7, TextView var8
   ) {
      this.rootView = var1;
      this.btnDownload = var2;
      this.circleImageView = var3;
      this.ivContent = var4;
      this.toolbar = var5;
      this.tvAppInfo = var6;
      this.tvAppName = var7;
      this.tvContent = var8;
   }

   public static native ActivityAppPromotionBinding bind(View var0);

   public static native ActivityAppPromotionBinding inflate(LayoutInflater var0);

   public static native ActivityAppPromotionBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2);

   public native LinearLayout getRoot();
}
