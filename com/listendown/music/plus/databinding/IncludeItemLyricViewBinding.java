package com.listendown.music.plus.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import com.listendown.music.widget.MarqueeTextView;
import com.listendown.music.widget.PlayPauseView;
import com.listendown.music.widget.lyricView.LrcView;
import com.nmmedit.protect.NativeUtil;
import me.qinc.lib.edgetranslucent.EdgeTransparentView;

public final class IncludeItemLyricViewBinding implements ViewBinding {
   public final CardView cardView5;
   public final EdgeTransparentView edgeTransparentView;
   public final ImageView ivCover2;
   public final PlayPauseView ivStartOrPause2;
   public final LinearLayout linearLayout4;
   public final LrcView lrcViewFull;
   public final ConstraintLayout lyricConstraintLayout;
   public final MarqueeTextView mtvSinger2;
   public final MarqueeTextView mtvSongName2;
   private final ConstraintLayout rootView;
   public final View view;

   static {
      NativeUtil.classes2Init0(912);
   }

   private IncludeItemLyricViewBinding(
      ConstraintLayout var1,
      CardView var2,
      EdgeTransparentView var3,
      ImageView var4,
      PlayPauseView var5,
      LinearLayout var6,
      LrcView var7,
      ConstraintLayout var8,
      MarqueeTextView var9,
      MarqueeTextView var10,
      View var11
   ) {
      this.rootView = var1;
      this.cardView5 = var2;
      this.edgeTransparentView = var3;
      this.ivCover2 = var4;
      this.ivStartOrPause2 = var5;
      this.linearLayout4 = var6;
      this.lrcViewFull = var7;
      this.lyricConstraintLayout = var8;
      this.mtvSinger2 = var9;
      this.mtvSongName2 = var10;
      this.view = var11;
   }

   public static native IncludeItemLyricViewBinding bind(View var0);

   public static native IncludeItemLyricViewBinding inflate(LayoutInflater var0);

   public static native IncludeItemLyricViewBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2);

   public native ConstraintLayout getRoot();
}
