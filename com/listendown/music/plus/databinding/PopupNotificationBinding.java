package com.listendown.music.plus.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import com.nmmedit.protect.NativeUtil;

public final class PopupNotificationBinding implements ViewBinding {
   public final ImageButton ivClose;
   private final FrameLayout rootView;
   public final TextView tvNotification;
   public final TextView tvOk;
   public final TextView tvTitle;

   static {
      NativeUtil.classes2Init0(721);
   }

   private PopupNotificationBinding(FrameLayout var1, ImageButton var2, TextView var3, TextView var4, TextView var5) {
      this.rootView = var1;
      this.ivClose = var2;
      this.tvNotification = var3;
      this.tvOk = var4;
      this.tvTitle = var5;
   }

   public static native PopupNotificationBinding bind(View var0);

   public static native PopupNotificationBinding inflate(LayoutInflater var0);

   public static native PopupNotificationBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2);

   public native FrameLayout getRoot();
}
