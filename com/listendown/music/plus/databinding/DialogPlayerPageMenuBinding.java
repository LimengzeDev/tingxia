package com.listendown.music.plus.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import com.nmmedit.protect.NativeUtil;

public final class DialogPlayerPageMenuBinding implements ViewBinding {
   public final RecyclerView recyclerView;
   private final LinearLayout rootView;

   static {
      NativeUtil.classes2Init0(410);
   }

   private DialogPlayerPageMenuBinding(LinearLayout var1, RecyclerView var2) {
      this.rootView = var1;
      this.recyclerView = var2;
   }

   public static native DialogPlayerPageMenuBinding bind(View var0);

   public static native DialogPlayerPageMenuBinding inflate(LayoutInflater var0);

   public static native DialogPlayerPageMenuBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2);

   public native LinearLayout getRoot();
}
