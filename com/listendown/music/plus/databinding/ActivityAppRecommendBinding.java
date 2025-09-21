package com.listendown.music.plus.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import com.nmmedit.protect.NativeUtil;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import de.hdodenhof.circleimageview.CircleImageView;

public final class ActivityAppRecommendBinding implements ViewBinding {
   public final TextView btnDownload;
   public final CircleImageView circleImageView;
   public final RecyclerView recyclerView;
   public final SmartRefreshLayout refreshLayout;
   private final LinearLayout rootView;
   public final Toolbar toolBar;
   public final TextView tvAppInfo;
   public final TextView tvAppName;
   public final TextView tvInfo2;

   static {
      NativeUtil.classes2Init0(362);
   }

   private ActivityAppRecommendBinding(
      LinearLayout var1,
      TextView var2,
      CircleImageView var3,
      RecyclerView var4,
      SmartRefreshLayout var5,
      Toolbar var6,
      TextView var7,
      TextView var8,
      TextView var9
   ) {
      this.rootView = var1;
      this.btnDownload = var2;
      this.circleImageView = var3;
      this.recyclerView = var4;
      this.refreshLayout = var5;
      this.toolBar = var6;
      this.tvAppInfo = var7;
      this.tvAppName = var8;
      this.tvInfo2 = var9;
   }

   public static native ActivityAppRecommendBinding bind(View var0);

   public static native ActivityAppRecommendBinding inflate(LayoutInflater var0);

   public static native ActivityAppRecommendBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2);

   public native LinearLayout getRoot();
}
