package com.listendown.music.plus.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import com.github.gzuliyujiang.wheelview.widget.WheelView;
import com.listendown.music.ui.timerView.RippleWrapper;
import com.listendown.music.ui.timerView.TickProgressBar;
import com.nmmedit.protect.NativeUtil;

public final class DialogTimerBinding implements ViewBinding {
   public final LinearLayout llSetTimer;
   public final RippleWrapper rippleWrapper;
   public final RelativeLayout rlTimer;
   private final LinearLayout rootView;
   public final TextView textCountDown;
   public final TextView textTimeTitle;
   public final TickProgressBar tickProgressBar;
   public final TextView tvStart;
   public final TextView tvStop;
   public final WheelView wheelView;
   public final WheelView wheelView2;

   static {
      NativeUtil.classes2Init0(792);
   }

   private DialogTimerBinding(
      LinearLayout var1,
      LinearLayout var2,
      RippleWrapper var3,
      RelativeLayout var4,
      TextView var5,
      TextView var6,
      TickProgressBar var7,
      TextView var8,
      TextView var9,
      WheelView var10,
      WheelView var11
   ) {
      this.rootView = var1;
      this.llSetTimer = var2;
      this.rippleWrapper = var3;
      this.rlTimer = var4;
      this.textCountDown = var5;
      this.textTimeTitle = var6;
      this.tickProgressBar = var7;
      this.tvStart = var8;
      this.tvStop = var9;
      this.wheelView = var10;
      this.wheelView2 = var11;
   }

   public static native DialogTimerBinding bind(View var0);

   public static native DialogTimerBinding inflate(LayoutInflater var0);

   public static native DialogTimerBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2);

   public native LinearLayout getRoot();
}
