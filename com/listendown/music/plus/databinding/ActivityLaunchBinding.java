package com.listendown.music.plus.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import com.nmmedit.protect.NativeUtil;

public final class ActivityLaunchBinding implements ViewBinding {
   public final ConstraintLayout main;
   private final ConstraintLayout rootView;

   static {
      NativeUtil.classes2Init0(1007);
   }

   private ActivityLaunchBinding(ConstraintLayout var1, ConstraintLayout var2) {
      this.rootView = var1;
      this.main = var2;
   }

   public static native ActivityLaunchBinding bind(View var0);

   public static native ActivityLaunchBinding inflate(LayoutInflater var0);

   public static native ActivityLaunchBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2);

   public native ConstraintLayout getRoot();
}
