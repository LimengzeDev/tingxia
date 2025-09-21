package com.listendown.music.plus.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import com.nmmedit.protect.NativeUtil;
import me.qinc.lib.edgetranslucent.EdgeTransparentView;

public final class DialogPlayQueueBinding implements ViewBinding {
   public final EdgeTransparentView edgeTransparentView;
   public final ImageButton ivPlayMode;
   public final RecyclerView recyclerView;
   private final ConstraintLayout rootView;
   public final TextView tvPlayMode;
   public final TextView tvTitle;

   static {
      NativeUtil.classes2Init0(546);
   }

   private DialogPlayQueueBinding(ConstraintLayout var1, EdgeTransparentView var2, ImageButton var3, RecyclerView var4, TextView var5, TextView var6) {
      this.rootView = var1;
      this.edgeTransparentView = var2;
      this.ivPlayMode = var3;
      this.recyclerView = var4;
      this.tvPlayMode = var5;
      this.tvTitle = var6;
   }

   public static native DialogPlayQueueBinding bind(View var0);

   public static native DialogPlayQueueBinding inflate(LayoutInflater var0);

   public static native DialogPlayQueueBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2);

   public native ConstraintLayout getRoot();
}
