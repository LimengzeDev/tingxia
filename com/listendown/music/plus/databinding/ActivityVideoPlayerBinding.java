package com.listendown.music.plus.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import com.nmmedit.protect.NativeUtil;

public final class ActivityVideoPlayerBinding implements ViewBinding {
   private final ConstraintLayout rootView;
   public final WebView webView;

   static {
      NativeUtil.classes2Init0(323);
   }

   private ActivityVideoPlayerBinding(ConstraintLayout var1, WebView var2) {
      this.rootView = var1;
      this.webView = var2;
   }

   public static native ActivityVideoPlayerBinding bind(View var0);

   public static native ActivityVideoPlayerBinding inflate(LayoutInflater var0);

   public static native ActivityVideoPlayerBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2);

   public native ConstraintLayout getRoot();
}
