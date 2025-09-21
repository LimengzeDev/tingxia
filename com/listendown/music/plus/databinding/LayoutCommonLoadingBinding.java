package com.listendown.music.plus.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import com.nmmedit.protect.NativeUtil;

public final class LayoutCommonLoadingBinding implements ViewBinding {
   public final ProgressBar progressBar;
   private final LinearLayout rootView;
   public final TextView text;

   static {
      NativeUtil.classes2Init0(875);
   }

   private LayoutCommonLoadingBinding(LinearLayout var1, ProgressBar var2, TextView var3) {
      this.rootView = var1;
      this.progressBar = var2;
      this.text = var3;
   }

   public static native LayoutCommonLoadingBinding bind(View var0);

   public static native LayoutCommonLoadingBinding inflate(LayoutInflater var0);

   public static native LayoutCommonLoadingBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2);

   public native LinearLayout getRoot();
}
