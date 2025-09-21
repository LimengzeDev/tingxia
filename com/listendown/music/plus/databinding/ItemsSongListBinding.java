package com.listendown.music.plus.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import com.nmmedit.protect.NativeUtil;

public final class ItemsSongListBinding implements ViewBinding {
   public final ImageButton ivAdd;
   public final ImageButton ivMenu;
   public final ImageButton ivMv;
   public final LinearLayout root;
   private final LinearLayout rootView;
   public final TextView tvSinger;
   public final TextView tvSongName;

   static {
      NativeUtil.classes2Init0(821);
   }

   private ItemsSongListBinding(LinearLayout var1, ImageButton var2, ImageButton var3, ImageButton var4, LinearLayout var5, TextView var6, TextView var7) {
      this.rootView = var1;
      this.ivAdd = var2;
      this.ivMenu = var3;
      this.ivMv = var4;
      this.root = var5;
      this.tvSinger = var6;
      this.tvSongName = var7;
   }

   public static native ItemsSongListBinding bind(View var0);

   public static native ItemsSongListBinding inflate(LayoutInflater var0);

   public static native ItemsSongListBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2);

   public native LinearLayout getRoot();
}
