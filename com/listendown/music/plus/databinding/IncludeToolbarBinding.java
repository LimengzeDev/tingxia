package com.listendown.music.plus.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import androidx.viewbinding.ViewBinding;
import com.listendown.music.widget.MarqueeTextView;
import com.nmmedit.protect.NativeUtil;

public final class IncludeToolbarBinding implements ViewBinding {
   public final ImageButton ivBack;
   private final LinearLayout rootView;
   public final MarqueeTextView tvTitle;

   static {
      NativeUtil.classes2Init0(1020);
   }

   private IncludeToolbarBinding(LinearLayout var1, ImageButton var2, MarqueeTextView var3) {
      this.rootView = var1;
      this.ivBack = var2;
      this.tvTitle = var3;
   }

   public static native IncludeToolbarBinding bind(View var0);

   public static native IncludeToolbarBinding inflate(LayoutInflater var0);

   public static native IncludeToolbarBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2);

   public native LinearLayout getRoot();
}
