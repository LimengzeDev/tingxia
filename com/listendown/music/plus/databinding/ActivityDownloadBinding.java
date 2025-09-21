package com.listendown.music.plus.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.viewbinding.ViewBinding;
import com.listendown.music.widget.RecyclerViewEmptySupport;
import com.nmmedit.protect.NativeUtil;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;

public final class ActivityDownloadBinding implements ViewBinding {
   public final ImageView imgDx;
   public final ImageView imgDx2;
   public final ImageView imgSettings;
   public final ImageButton ivDelete;
   public final ImageButton ivPlay;
   public final ImageButton ivShare;
   public final LinearLayout linLayout;
   public final LinearLayout llAllPlay;
   public final LinearLayout llAllSelect;
   public final RadioButton radioButton;
   public final RecyclerViewEmptySupport recyclerView;
   public final RecyclerViewEmptySupport recyclerView2;
   public final SmartRefreshLayout refreshLayout;
   public final RelativeLayout rlTop;
   private final LinearLayout rootView;
   public final Toolbar toolBar;
   public final TextView tvDelete;
   public final TextView tvPlay;
   public final TextView tvShare;

   static {
      NativeUtil.classes2Init0(517);
   }

   private ActivityDownloadBinding(
      LinearLayout var1,
      ImageView var2,
      ImageView var3,
      ImageView var4,
      ImageButton var5,
      ImageButton var6,
      ImageButton var7,
      LinearLayout var8,
      LinearLayout var9,
      LinearLayout var10,
      RadioButton var11,
      RecyclerViewEmptySupport var12,
      RecyclerViewEmptySupport var13,
      SmartRefreshLayout var14,
      RelativeLayout var15,
      Toolbar var16,
      TextView var17,
      TextView var18,
      TextView var19
   ) {
      this.rootView = var1;
      this.imgDx = var2;
      this.imgDx2 = var3;
      this.imgSettings = var4;
      this.ivDelete = var5;
      this.ivPlay = var6;
      this.ivShare = var7;
      this.linLayout = var8;
      this.llAllPlay = var9;
      this.llAllSelect = var10;
      this.radioButton = var11;
      this.recyclerView = var12;
      this.recyclerView2 = var13;
      this.refreshLayout = var14;
      this.rlTop = var15;
      this.toolBar = var16;
      this.tvDelete = var17;
      this.tvPlay = var18;
      this.tvShare = var19;
   }

   public static native ActivityDownloadBinding bind(View var0);

   public static native ActivityDownloadBinding inflate(LayoutInflater var0);

   public static native ActivityDownloadBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2);

   public native LinearLayout getRoot();
}
