package com.listendown.music.plus.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import com.nmmedit.protect.NativeUtil;

public final class DialogWeChatBinding implements ViewBinding {
   public final ImageView imageView4;
   private final LinearLayout rootView;
   public final TextView tvOpen;
   public final TextView tvSaveWeChat;

   static {
      NativeUtil.classes2Init0(55);
   }

   private DialogWeChatBinding(LinearLayout var1, ImageView var2, TextView var3, TextView var4) {
      this.rootView = var1;
      this.imageView4 = var2;
      this.tvOpen = var3;
      this.tvSaveWeChat = var4;
   }

   public static native DialogWeChatBinding bind(View var0);

   public static native DialogWeChatBinding inflate(LayoutInflater var0);

   public static native DialogWeChatBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2);

   public native LinearLayout getRoot();
}
