package com.listendown.music.plus.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import com.nmmedit.protect.NativeUtil;

public final class DialogToast2Binding implements ViewBinding {
   public final LinearLayout dialogLoadingView;
   private final LinearLayout rootView;
   public final TextView tText;

   static {
      NativeUtil.classes2Init0(388);
   }

   private DialogToast2Binding(LinearLayout var1, LinearLayout var2, TextView var3) {
      this.rootView = var1;
      this.dialogLoadingView = var2;
      this.tText = var3;
   }

   public static native DialogToast2Binding bind(View var0);

   public static native DialogToast2Binding inflate(LayoutInflater var0);

   public static native DialogToast2Binding inflate(LayoutInflater var0, ViewGroup var1, boolean var2);

   public native LinearLayout getRoot();
}
