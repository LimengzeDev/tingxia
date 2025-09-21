package com.listendown.music.plus.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import com.nmmedit.protect.NativeUtil;

public final class LayoutCommonEmptyBinding implements ViewBinding {
   private final LinearLayout rootView;
   public final TextView text;

   static {
      NativeUtil.classes2Init0(738);
   }

   private LayoutCommonEmptyBinding(LinearLayout var1, TextView var2) {
      this.rootView = var1;
      this.text = var2;
   }

   public static native LayoutCommonEmptyBinding bind(View var0);

   public static native LayoutCommonEmptyBinding inflate(LayoutInflater var0);

   public static native LayoutCommonEmptyBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2);

   public native LinearLayout getRoot();
}
