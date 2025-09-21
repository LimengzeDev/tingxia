package com.listendown.music.plus.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import com.nmmedit.protect.NativeUtil;

public final class ItemFileSelectBinding implements ViewBinding {
   public final CheckBox checkBox;
   public final LinearLayout root;
   private final LinearLayout rootView;
   public final ImageView songImage2;
   public final TextView tvPath;

   static {
      NativeUtil.classes2Init0(762);
   }

   private ItemFileSelectBinding(LinearLayout var1, CheckBox var2, LinearLayout var3, ImageView var4, TextView var5) {
      this.rootView = var1;
      this.checkBox = var2;
      this.root = var3;
      this.songImage2 = var4;
      this.tvPath = var5;
   }

   public static native ItemFileSelectBinding bind(View var0);

   public static native ItemFileSelectBinding inflate(LayoutInflater var0);

   public static native ItemFileSelectBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2);

   public native LinearLayout getRoot();
}
