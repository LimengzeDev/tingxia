package com.listendown.music.plus.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import com.nmmedit.protect.NativeUtil;

public final class DialogFileSelectBinding implements ViewBinding {
   public final CheckBox checkBox;
   public final ImageView imgBack;
   public final RecyclerView recyclerView;
   private final LinearLayout rootView;
   public final TextView tvNowPath;
   public final TextView tvStartScan;

   static {
      NativeUtil.classes2Init0(154);
   }

   private DialogFileSelectBinding(LinearLayout var1, CheckBox var2, ImageView var3, RecyclerView var4, TextView var5, TextView var6) {
      this.rootView = var1;
      this.checkBox = var2;
      this.imgBack = var3;
      this.recyclerView = var4;
      this.tvNowPath = var5;
      this.tvStartScan = var6;
   }

   public static native DialogFileSelectBinding bind(View var0);

   public static native DialogFileSelectBinding inflate(LayoutInflater var0);

   public static native DialogFileSelectBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2);

   public native LinearLayout getRoot();
}
