package com.listendown.music.plus.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import com.nmmedit.protect.NativeUtil;

public final class IncludeNullSearchViewBinding implements ViewBinding {
   public final ImageView imageView2;
   private final ConstraintLayout rootView;
   public final TextView textView6;

   static {
      NativeUtil.classes2Init0(482);
   }

   private IncludeNullSearchViewBinding(ConstraintLayout var1, ImageView var2, TextView var3) {
      this.rootView = var1;
      this.imageView2 = var2;
      this.textView6 = var3;
   }

   public static native IncludeNullSearchViewBinding bind(View var0);

   public static native IncludeNullSearchViewBinding inflate(LayoutInflater var0);

   public static native IncludeNullSearchViewBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2);

   public native ConstraintLayout getRoot();
}
