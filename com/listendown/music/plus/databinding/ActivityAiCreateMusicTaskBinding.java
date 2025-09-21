package com.listendown.music.plus.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.appbar.MaterialToolbar;
import com.hjq.shape.layout.ShapeLinearLayout;
import com.listendown.music.widget.CustomLoadingView;
import com.nmmedit.protect.NativeUtil;

public final class ActivityAiCreateMusicTaskBinding implements ViewBinding {
   public final AppBarLayout appbar;
   public final LinearLayout dataLayout;
   public final LinearLayout errorLayout;
   public final AppCompatTextView errorMsg;
   public final FrameLayout fl;
   public final LinearLayout loadingLayout;
   public final CustomLoadingView loadingView;
   private final ShapeLinearLayout rootView;
   public final RecyclerView rv;
   public final AppCompatTextView state;
   public final MaterialToolbar toolbar;

   static {
      NativeUtil.classes2Init0(274);
   }

   private ActivityAiCreateMusicTaskBinding(
      ShapeLinearLayout var1,
      AppBarLayout var2,
      LinearLayout var3,
      LinearLayout var4,
      AppCompatTextView var5,
      FrameLayout var6,
      LinearLayout var7,
      CustomLoadingView var8,
      RecyclerView var9,
      AppCompatTextView var10,
      MaterialToolbar var11
   ) {
      this.rootView = var1;
      this.appbar = var2;
      this.dataLayout = var3;
      this.errorLayout = var4;
      this.errorMsg = var5;
      this.fl = var6;
      this.loadingLayout = var7;
      this.loadingView = var8;
      this.rv = var9;
      this.state = var10;
      this.toolbar = var11;
   }

   public static native ActivityAiCreateMusicTaskBinding bind(View var0);

   public static native ActivityAiCreateMusicTaskBinding inflate(LayoutInflater var0);

   public static native ActivityAiCreateMusicTaskBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2);

   public native ShapeLinearLayout getRoot();
}
