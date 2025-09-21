package com.listendown.music.plus.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.LinearLayout;
import androidx.appcompat.widget.Toolbar;
import androidx.viewbinding.ViewBinding;
import com.nmmedit.protect.NativeUtil;

public final class ActivityXhsGiveLikeBinding implements ViewBinding {
   private final LinearLayout rootView;
   public final Toolbar toolbar;
   public final WebView webView;

   static {
      NativeUtil.classes2Init0(65);
   }

   private ActivityXhsGiveLikeBinding(LinearLayout var1, Toolbar var2, WebView var3) {
      this.rootView = var1;
      this.toolbar = var2;
      this.webView = var3;
   }

   public static native ActivityXhsGiveLikeBinding bind(View var0);

   public static native ActivityXhsGiveLikeBinding inflate(LayoutInflater var0);

   public static native ActivityXhsGiveLikeBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2);

   public native LinearLayout getRoot();
}
