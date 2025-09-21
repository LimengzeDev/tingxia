package com.listendown.music.plus.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import com.nmmedit.protect.NativeUtil;

public final class ItemsCheckBoxBinding implements ViewBinding {
   public final RadioButton radioButton;
   public final LinearLayout root;
   private final LinearLayout rootView;
   public final TextView tvSinger;
   public final TextView tvSongName;

   static {
      NativeUtil.classes2Init0(232);
   }

   private ItemsCheckBoxBinding(LinearLayout var1, RadioButton var2, LinearLayout var3, TextView var4, TextView var5) {
      this.rootView = var1;
      this.radioButton = var2;
      this.root = var3;
      this.tvSinger = var4;
      this.tvSongName = var5;
   }

   public static native ItemsCheckBoxBinding bind(View var0);

   public static native ItemsCheckBoxBinding inflate(LayoutInflater var0);

   public static native ItemsCheckBoxBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2);

   public native LinearLayout getRoot();
}
