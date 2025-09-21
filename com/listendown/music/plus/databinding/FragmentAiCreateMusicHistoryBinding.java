package com.listendown.music.plus.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import com.nmmedit.protect.NativeUtil;

public final class FragmentAiCreateMusicHistoryBinding implements ViewBinding {
   private final LinearLayout rootView;
   public final RecyclerView rv;

   static {
      NativeUtil.classes2Init0(403);
   }

   private FragmentAiCreateMusicHistoryBinding(LinearLayout var1, RecyclerView var2) {
      this.rootView = var1;
      this.rv = var2;
   }

   public static native FragmentAiCreateMusicHistoryBinding bind(View var0);

   public static native FragmentAiCreateMusicHistoryBinding inflate(LayoutInflater var0);

   public static native FragmentAiCreateMusicHistoryBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2);

   public native LinearLayout getRoot();
}
