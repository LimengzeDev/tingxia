package com.listendown.music.plus.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import com.nmmedit.protect.NativeUtil;

public final class DialogToastBinding implements ViewBinding {
   public final LinearLayout dialogLoadingView;
   private final LinearLayout rootView;
   public final ImageView tImage;
   public final TextView tText;

   static {
      NativeUtil.classes2Init0(584);
   }

   private DialogToastBinding(LinearLayout var1, LinearLayout var2, ImageView var3, TextView var4) {
      this.rootView = var1;
      this.dialogLoadingView = var2;
      this.tImage = var3;
      this.tText = var4;
   }

   public static native DialogToastBinding bind(View var0);

   public static native DialogToastBinding inflate(LayoutInflater var0);

   public static native DialogToastBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2);

   public native LinearLayout getRoot();
}
