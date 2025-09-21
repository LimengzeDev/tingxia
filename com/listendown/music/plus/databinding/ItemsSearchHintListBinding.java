package com.listendown.music.plus.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import com.nmmedit.protect.NativeUtil;

public final class ItemsSearchHintListBinding implements ViewBinding {
   public final LinearLayout root;
   private final LinearLayout rootView;
   public final TextView tvTitle;

   static {
      NativeUtil.classes2Init0(141);
   }

   private ItemsSearchHintListBinding(LinearLayout var1, LinearLayout var2, TextView var3) {
      this.rootView = var1;
      this.root = var2;
      this.tvTitle = var3;
   }

   public static native ItemsSearchHintListBinding bind(View var0);

   public static native ItemsSearchHintListBinding inflate(LayoutInflater var0);

   public static native ItemsSearchHintListBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2);

   public native LinearLayout getRoot();
}
