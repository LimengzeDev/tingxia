package com.listendown.music.plus.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import com.listendown.music.widget.MarqueeTextView;
import com.listendown.music.widget.PlayPauseView;
import com.listendown.music.widget.lyricView.LrcView;
import com.nmmedit.protect.NativeUtil;
import me.qinc.lib.edgetranslucent.EdgeTransparentView;

public final class ActivityPlayerBinding implements ViewBinding {
   public final CardView cardView4;
   public final ConstraintLayout clPlayView;
   public final EdgeTransparentView edgeTransparentView;
   public final IncludeItemLyricViewBinding fullLrcView;
   public final ImageView imgLike;
   public final ImageView ivBg;
   public final ImageView ivCover;
   public final ImageButton ivDownload;
   public final ImageButton ivEq;
   public final ImageButton ivPlayList;
   public final ImageButton ivPlayMode;
   public final PlayPauseView ivStartOrPause;
   public final ImageButton ivTime;
   public final LinearLayout linearLayout;
   public final LinearLayout linearLayout3;
   public final LinearLayout llAction;
   public final LrcView lrcView;
   public final MarqueeTextView mtvSinger;
   public final MarqueeTextView mtvSongName;
   public final ImageButton playerFanhui;
   private final ConstraintLayout rootView;
   public final SeekBar seekBar;
   public final ImageButton startNext;
   public final ImageButton startShangyiqu;
   public final TextView tvCurrentTime;
   public final TextView tvDuration;
   public final View view;

   static {
      NativeUtil.classes2Init0(405);
   }

   private ActivityPlayerBinding(
      ConstraintLayout var1,
      CardView var2,
      ConstraintLayout var3,
      EdgeTransparentView var4,
      IncludeItemLyricViewBinding var5,
      ImageView var6,
      ImageView var7,
      ImageView var8,
      ImageButton var9,
      ImageButton var10,
      ImageButton var11,
      ImageButton var12,
      PlayPauseView var13,
      ImageButton var14,
      LinearLayout var15,
      LinearLayout var16,
      LinearLayout var17,
      LrcView var18,
      MarqueeTextView var19,
      MarqueeTextView var20,
      ImageButton var21,
      SeekBar var22,
      ImageButton var23,
      ImageButton var24,
      TextView var25,
      TextView var26,
      View var27
   ) {
      this.rootView = var1;
      this.cardView4 = var2;
      this.clPlayView = var3;
      this.edgeTransparentView = var4;
      this.fullLrcView = var5;
      this.imgLike = var6;
      this.ivBg = var7;
      this.ivCover = var8;
      this.ivDownload = var9;
      this.ivEq = var10;
      this.ivPlayList = var11;
      this.ivPlayMode = var12;
      this.ivStartOrPause = var13;
      this.ivTime = var14;
      this.linearLayout = var15;
      this.linearLayout3 = var16;
      this.llAction = var17;
      this.lrcView = var18;
      this.mtvSinger = var19;
      this.mtvSongName = var20;
      this.playerFanhui = var21;
      this.seekBar = var22;
      this.startNext = var23;
      this.startShangyiqu = var24;
      this.tvCurrentTime = var25;
      this.tvDuration = var26;
      this.view = var27;
   }

   public static native ActivityPlayerBinding bind(View var0);

   public static native ActivityPlayerBinding inflate(LayoutInflater var0);

   public static native ActivityPlayerBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2);

   public native ConstraintLayout getRoot();
}
