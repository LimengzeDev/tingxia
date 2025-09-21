package com.listendown.music.plus.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import com.nmmedit.protect.NativeUtil;

public final class ActivityNewMainBinding implements ViewBinding {
   public final FrameLayout frameLayout;
   public final ImageButton ivAiMusic;
   public final ImageButton ivHome;
   public final LinearLayout llAiMusic;
   public final LinearLayout llHome;
   public final ConstraintLayout main;
   public final LinearLayout nav;
   private final ConstraintLayout rootView;
   public final TextView tvAiMusic;
   public final TextView tvHome;

   static {
      NativeUtil.classes2Init0(927);
   }

   private ActivityNewMainBinding(
      ConstraintLayout var1,
      FrameLayout var2,
      ImageButton var3,
      ImageButton var4,
      LinearLayout var5,
      LinearLayout var6,
      ConstraintLayout var7,
      LinearLayout var8,
      TextView var9,
      TextView var10
   ) {
      this.rootView = var1;
      this.frameLayout = var2;
      this.ivAiMusic = var3;
      this.ivHome = var4;
      this.llAiMusic = var5;
      this.llHome = var6;
      this.main = var7;
      this.nav = var8;
      this.tvAiMusic = var9;
      this.tvHome = var10;
   }

   public static native ActivityNewMainBinding bind(View var0);

   public static native ActivityNewMainBinding inflate(LayoutInflater var0);

   public static native ActivityNewMainBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2);

   public native ConstraintLayout getRoot();
}
