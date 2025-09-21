package com.listendown.music.plus.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import com.nmmedit.protect.NativeUtil;

public final class ItemsDownloadListBinding implements ViewBinding {
   public final ImageView imgSelect;
   public final ImageView ivCover;
   public final ImageButton ivMenu;
   public final LinearLayout liebiaoXianxingbuju1;
   public final LinearLayout root;
   private final LinearLayout rootView;
   public final TextView taskActionBtn;
   public final TextView taskNameTv;
   public final ProgressBar taskPb;
   public final TextView taskStatusTv;
   public final TextView tvSize;

   static {
      NativeUtil.classes2Init0(0);
   }

   private ItemsDownloadListBinding(
      LinearLayout var1,
      ImageView var2,
      ImageView var3,
      ImageButton var4,
      LinearLayout var5,
      LinearLayout var6,
      TextView var7,
      TextView var8,
      ProgressBar var9,
      TextView var10,
      TextView var11
   ) {
      this.rootView = var1;
      this.imgSelect = var2;
      this.ivCover = var3;
      this.ivMenu = var4;
      this.liebiaoXianxingbuju1 = var5;
      this.root = var6;
      this.taskActionBtn = var7;
      this.taskNameTv = var8;
      this.taskPb = var9;
      this.taskStatusTv = var10;
      this.tvSize = var11;
   }

   public static native ItemsDownloadListBinding bind(View var0);

   public static native ItemsDownloadListBinding inflate(LayoutInflater var0);

   public static native ItemsDownloadListBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2);

   public native LinearLayout getRoot();
}
