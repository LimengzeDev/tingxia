package com.listendown.music.plus.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import com.nmmedit.protect.NativeUtil;

public final class ActivityEqBinding implements ViewBinding {
   public final FrameLayout eqFrame;
   private final ConstraintLayout rootView;

   static {
      NativeUtil.classes2Init0(658);
   }

   private ActivityEqBinding(ConstraintLayout var1, FrameLayout var2) {
      this.rootView = var1;
      this.eqFrame = var2;
   }

   public static native ActivityEqBinding bind(View var0);

   public static native ActivityEqBinding inflate(LayoutInflater var0);

   public static native ActivityEqBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2);

   public native ConstraintLayout getRoot();
}
