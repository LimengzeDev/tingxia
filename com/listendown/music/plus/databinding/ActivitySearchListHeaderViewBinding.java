package com.listendown.music.plus.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import com.nmmedit.protect.NativeUtil;

public final class ActivitySearchListHeaderViewBinding implements ViewBinding {
   public final ImageButton ivPlay;
   private final LinearLayout rootView;
   public final TextView tvPlay;

   static {
      NativeUtil.classes2Init0(892);
   }

   private ActivitySearchListHeaderViewBinding(LinearLayout var1, ImageButton var2, TextView var3) {
      this.rootView = var1;
      this.ivPlay = var2;
      this.tvPlay = var3;
   }

   public static native ActivitySearchListHeaderViewBinding bind(View var0);

   public static native ActivitySearchListHeaderViewBinding inflate(LayoutInflater var0);

   public static native ActivitySearchListHeaderViewBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2);

   public native LinearLayout getRoot();
}
