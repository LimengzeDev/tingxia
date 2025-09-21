package com.listendown.music.plus.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.appcompat.widget.SwitchCompat;
import androidx.appcompat.widget.Toolbar;
import androidx.viewbinding.ViewBinding;
import com.nmmedit.protect.NativeUtil;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;

public final class ActivitySettingsBinding implements ViewBinding {
   public final LinearLayout llNotification;
   public final SmartRefreshLayout refreshLayout;
   private final LinearLayout rootView;
   public final SwitchCompat switchNewUi;
   public final SwitchCompat switchSp;
   public final Toolbar toolBar;

   static {
      NativeUtil.classes2Init0(670);
   }

   private ActivitySettingsBinding(LinearLayout var1, LinearLayout var2, SmartRefreshLayout var3, SwitchCompat var4, SwitchCompat var5, Toolbar var6) {
      this.rootView = var1;
      this.llNotification = var2;
      this.refreshLayout = var3;
      this.switchNewUi = var4;
      this.switchSp = var5;
      this.toolBar = var6;
   }

   public static native ActivitySettingsBinding bind(View var0);

   public static native ActivitySettingsBinding inflate(LayoutInflater var0);

   public static native ActivitySettingsBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2);

   public native LinearLayout getRoot();
}
