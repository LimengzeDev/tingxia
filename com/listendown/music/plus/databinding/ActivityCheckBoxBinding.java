package com.listendown.music.plus.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import com.nmmedit.protect.NativeUtil;

public final class ActivityCheckBoxBinding implements ViewBinding {
   public final TextView ivAllSelect;
   public final LinearLayout llAction;
   public final RecyclerView recyclerView;
   public final LinearLayout rlTop;
   private final LinearLayout rootView;
   public final TextView tvFinish;
   public final TextView tvTitle;

   static {
      NativeUtil.classes2Init0(348);
   }

   private ActivityCheckBoxBinding(LinearLayout var1, TextView var2, LinearLayout var3, RecyclerView var4, LinearLayout var5, TextView var6, TextView var7) {
      this.rootView = var1;
      this.ivAllSelect = var2;
      this.llAction = var3;
      this.recyclerView = var4;
      this.rlTop = var5;
      this.tvFinish = var6;
      this.tvTitle = var7;
   }

   public static native ActivityCheckBoxBinding bind(View var0);

   public static native ActivityCheckBoxBinding inflate(LayoutInflater var0);

   public static native ActivityCheckBoxBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2);

   public native LinearLayout getRoot();
}
