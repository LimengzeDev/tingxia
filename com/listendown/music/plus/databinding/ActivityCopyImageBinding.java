package com.listendown.music.plus.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import com.nmmedit.protect.NativeUtil;

public final class ActivityCopyImageBinding implements ViewBinding {
   private final ConstraintLayout rootView;

   static {
      NativeUtil.classes2Init0(699);
   }

   private ActivityCopyImageBinding(ConstraintLayout var1) {
      this.rootView = var1;
   }

   public static native ActivityCopyImageBinding bind(View var0);

   public static native ActivityCopyImageBinding inflate(LayoutInflater var0);

   public static native ActivityCopyImageBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2);

   public native ConstraintLayout getRoot();
}
