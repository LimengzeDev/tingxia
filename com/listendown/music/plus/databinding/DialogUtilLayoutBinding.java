package com.listendown.music.plus.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import com.nmmedit.protect.NativeUtil;

public final class DialogUtilLayoutBinding implements ViewBinding {
   public final RelativeLayout bottomoll;
   public final TextView btnCancel;
   public final TextView btnOk;
   public final RelativeLayout layoutTitle;
   private final RelativeLayout rootView;
   public final TextView title;
   public final TextView tvContent;

   static {
      NativeUtil.classes2Init0(342);
   }

   private DialogUtilLayoutBinding(RelativeLayout var1, RelativeLayout var2, TextView var3, TextView var4, RelativeLayout var5, TextView var6, TextView var7) {
      this.rootView = var1;
      this.bottomoll = var2;
      this.btnCancel = var3;
      this.btnOk = var4;
      this.layoutTitle = var5;
      this.title = var6;
      this.tvContent = var7;
   }

   public static native DialogUtilLayoutBinding bind(View var0);

   public static native DialogUtilLayoutBinding inflate(LayoutInflater var0);

   public static native DialogUtilLayoutBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2);

   public native RelativeLayout getRoot();
}
