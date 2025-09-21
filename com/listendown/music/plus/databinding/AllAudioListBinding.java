package com.listendown.music.plus.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import com.nmmedit.protect.NativeUtil;

public final class AllAudioListBinding implements ViewBinding {
   public final RecyclerView recyclerView;
   private final LinearLayout rootView;
   public final TextView tvTitle;

   static {
      NativeUtil.classes2Init0(719);
   }

   private AllAudioListBinding(LinearLayout var1, RecyclerView var2, TextView var3) {
      this.rootView = var1;
      this.recyclerView = var2;
      this.tvTitle = var3;
   }

   public static native AllAudioListBinding bind(View var0);

   public static native AllAudioListBinding inflate(LayoutInflater var0);

   public static native AllAudioListBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2);

   public native LinearLayout getRoot();
}
