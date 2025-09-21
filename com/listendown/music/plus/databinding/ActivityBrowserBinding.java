package com.listendown.music.plus.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import androidx.appcompat.widget.Toolbar;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.viewbinding.ViewBinding;
import com.nmmedit.protect.NativeUtil;

public final class ActivityBrowserBinding implements ViewBinding {
   public final FrameLayout closeTips;
   public final ImageButton ivOpenWeChat;
   public final LinearLayout root;
   private final CoordinatorLayout rootView;
   public final LinearLayout tipsLayout;
   public final Toolbar toolbar;

   static {
      NativeUtil.classes2Init0(1006);
   }

   private ActivityBrowserBinding(CoordinatorLayout var1, FrameLayout var2, ImageButton var3, LinearLayout var4, LinearLayout var5, Toolbar var6) {
      this.rootView = var1;
      this.closeTips = var2;
      this.ivOpenWeChat = var3;
      this.root = var4;
      this.tipsLayout = var5;
      this.toolbar = var6;
   }

   public static native ActivityBrowserBinding bind(View var0);

   public static native ActivityBrowserBinding inflate(LayoutInflater var0);

   public static native ActivityBrowserBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2);

   public native CoordinatorLayout getRoot();
}
