package com.listendown.music.plus.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import com.nmmedit.protect.NativeUtil;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;

public final class ActivitySearchListSmartrefreshLayoutBinding implements ViewBinding {
   public final RecyclerView recyclerView;
   public final SmartRefreshLayout refreshLayout;
   private final RelativeLayout rootView;

   static {
      NativeUtil.classes2Init0(625);
   }

   private ActivitySearchListSmartrefreshLayoutBinding(RelativeLayout var1, RecyclerView var2, SmartRefreshLayout var3) {
      this.rootView = var1;
      this.recyclerView = var2;
      this.refreshLayout = var3;
   }

   public static native ActivitySearchListSmartrefreshLayoutBinding bind(View var0);

   public static native ActivitySearchListSmartrefreshLayoutBinding inflate(LayoutInflater var0);

   public static native ActivitySearchListSmartrefreshLayoutBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2);

   public native RelativeLayout getRoot();
}
