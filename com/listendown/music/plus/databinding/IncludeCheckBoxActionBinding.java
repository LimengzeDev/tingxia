package com.listendown.music.plus.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import com.nmmedit.protect.NativeUtil;

public final class IncludeCheckBoxActionBinding implements ViewBinding {
   public final ImageButton ivIcon;
   private final LinearLayout rootView;
   public final TextView tvActionName;

   static {
      NativeUtil.classes2Init0(954);
   }

   private IncludeCheckBoxActionBinding(LinearLayout var1, ImageButton var2, TextView var3) {
      this.rootView = var1;
      this.ivIcon = var2;
      this.tvActionName = var3;
   }

   public static native IncludeCheckBoxActionBinding bind(View var0);

   public static native IncludeCheckBoxActionBinding inflate(LayoutInflater var0);

   public static native IncludeCheckBoxActionBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2);

   public native LinearLayout getRoot();
}
