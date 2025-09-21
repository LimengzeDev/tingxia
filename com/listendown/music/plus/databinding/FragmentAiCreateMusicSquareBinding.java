package com.listendown.music.plus.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import com.nmmedit.protect.NativeUtil;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;

public final class FragmentAiCreateMusicSquareBinding implements ViewBinding {
   private final LinearLayout rootView;
   public final RecyclerView rv;
   public final SmartRefreshLayout srl;

   static {
      NativeUtil.classes2Init0(936);
   }

   private FragmentAiCreateMusicSquareBinding(LinearLayout var1, RecyclerView var2, SmartRefreshLayout var3) {
      this.rootView = var1;
      this.rv = var2;
      this.srl = var3;
   }

   public static native FragmentAiCreateMusicSquareBinding bind(View var0);

   public static native FragmentAiCreateMusicSquareBinding inflate(LayoutInflater var0);

   public static native FragmentAiCreateMusicSquareBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2);

   public native LinearLayout getRoot();
}
