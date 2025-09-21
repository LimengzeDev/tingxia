package com.listendown.music.plus.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import com.nmmedit.protect.NativeUtil;
import me.qinc.lib.edgetranslucent.EdgeTransparentView;

public final class DialogAddToSongListBinding implements ViewBinding {
   public final EdgeTransparentView edgeTransparentView;
   public final RecyclerView recyclerView;
   private final LinearLayout rootView;

   static {
      NativeUtil.classes2Init0(248);
   }

   private DialogAddToSongListBinding(LinearLayout var1, EdgeTransparentView var2, RecyclerView var3) {
      this.rootView = var1;
      this.edgeTransparentView = var2;
      this.recyclerView = var3;
   }

   public static native DialogAddToSongListBinding bind(View var0);

   public static native DialogAddToSongListBinding inflate(LayoutInflater var0);

   public static native DialogAddToSongListBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2);

   public native LinearLayout getRoot();
}
