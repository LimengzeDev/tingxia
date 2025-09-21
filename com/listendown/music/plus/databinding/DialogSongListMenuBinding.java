package com.listendown.music.plus.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import com.nmmedit.protect.NativeUtil;

public final class DialogSongListMenuBinding implements ViewBinding {
   public final LinearLayout line1;
   public final RecyclerView recyclerView;
   private final LinearLayout rootView;

   static {
      NativeUtil.classes2Init0(491);
   }

   private DialogSongListMenuBinding(LinearLayout var1, LinearLayout var2, RecyclerView var3) {
      this.rootView = var1;
      this.line1 = var2;
      this.recyclerView = var3;
   }

   public static native DialogSongListMenuBinding bind(View var0);

   public static native DialogSongListMenuBinding inflate(LayoutInflater var0);

   public static native DialogSongListMenuBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2);

   public native LinearLayout getRoot();
}
