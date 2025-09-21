package com.listendown.music.plus.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RadioButton;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import com.nmmedit.protect.NativeUtil;

public final class ItemsDownloadList2Binding implements ViewBinding {
   public final ImageView ivCover;
   public final LinearLayout liebiaoXianxingbuju1;
   public final RadioButton radioButton;
   public final LinearLayout root;
   private final LinearLayout rootView;
   public final TextView taskActionBtn;
   public final TextView taskNameTv;
   public final ProgressBar taskPb;
   public final TextView taskStatusTv;
   public final TextView tvSize;

   static {
      NativeUtil.classes2Init0(175);
   }

   private ItemsDownloadList2Binding(
      LinearLayout var1,
      ImageView var2,
      LinearLayout var3,
      RadioButton var4,
      LinearLayout var5,
      TextView var6,
      TextView var7,
      ProgressBar var8,
      TextView var9,
      TextView var10
   ) {
      this.rootView = var1;
      this.ivCover = var2;
      this.liebiaoXianxingbuju1 = var3;
      this.radioButton = var4;
      this.root = var5;
      this.taskActionBtn = var6;
      this.taskNameTv = var7;
      this.taskPb = var8;
      this.taskStatusTv = var9;
      this.tvSize = var10;
   }

   public static native ItemsDownloadList2Binding bind(View var0);

   public static native ItemsDownloadList2Binding inflate(LayoutInflater var0);

   public static native ItemsDownloadList2Binding inflate(LayoutInflater var0, ViewGroup var1, boolean var2);

   public native LinearLayout getRoot();
}
