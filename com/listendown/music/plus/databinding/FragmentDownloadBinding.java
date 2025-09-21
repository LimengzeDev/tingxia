package com.listendown.music.plus.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import com.listendown.music.widget.RecyclerViewEmptySupport;
import com.nmmedit.protect.NativeUtil;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;

public final class FragmentDownloadBinding implements ViewBinding {
   public final ImageView imgDx;
   public final ImageView imgDx2;
   public final ImageView imgSettings;
   public final ImageButton ivDelete;
   public final ImageButton ivPlay;
   public final LinearLayout linLayout;
   public final LinearLayout llAllPlay;
   public final LinearLayout llAllSelect;
   public final RadioButton radioButton;
   public final RecyclerViewEmptySupport recyclerView;
   public final RecyclerViewEmptySupport recyclerView2;
   public final SmartRefreshLayout refreshLayout;
   public final RelativeLayout rlTop;
   private final LinearLayout rootView;
   public final Button test;
   public final TextView tvDelete;
   public final TextView tvPlay;
   public final TextView tvTitle;

   static {
      NativeUtil.classes2Init0(319);
   }

   private FragmentDownloadBinding(
      LinearLayout var1,
      ImageView var2,
      ImageView var3,
      ImageView var4,
      ImageButton var5,
      ImageButton var6,
      LinearLayout var7,
      LinearLayout var8,
      LinearLayout var9,
      RadioButton var10,
      RecyclerViewEmptySupport var11,
      RecyclerViewEmptySupport var12,
      SmartRefreshLayout var13,
      RelativeLayout var14,
      Button var15,
      TextView var16,
      TextView var17,
      TextView var18
   ) {
      this.rootView = var1;
      this.imgDx = var2;
      this.imgDx2 = var3;
      this.imgSettings = var4;
      this.ivDelete = var5;
      this.ivPlay = var6;
      this.linLayout = var7;
      this.llAllPlay = var8;
      this.llAllSelect = var9;
      this.radioButton = var10;
      this.recyclerView = var11;
      this.recyclerView2 = var12;
      this.refreshLayout = var13;
      this.rlTop = var14;
      this.test = var15;
      this.tvDelete = var16;
      this.tvPlay = var17;
      this.tvTitle = var18;
   }

   public static native FragmentDownloadBinding bind(View var0);

   public static native FragmentDownloadBinding inflate(LayoutInflater var0);

   public static native FragmentDownloadBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2);

   public native LinearLayout getRoot();
}
