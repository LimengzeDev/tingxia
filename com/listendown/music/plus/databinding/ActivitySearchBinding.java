package com.listendown.music.plus.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import com.nmmedit.protect.NativeUtil;

public final class ActivitySearchBinding implements ViewBinding {
   public final EditText etSearch;
   public final ImageView imageXx;
   public final ImageButton ivBack;
   public final LinearLayout llRoot;
   public final RecyclerView recyclerViewSearchHint;
   public final RecyclerView recyclerViewSearchLs;
   public final RelativeLayout relativeLayout;
   private final LinearLayout rootView;
   public final LinearLayout searchHint;
   public final LinearLayout searchLs;
   public final RelativeLayout tabAndListView;
   public final TextView tvQKlS;
   public final TextView tvSearch;
   public final TextView tvSearchLs;

   static {
      NativeUtil.classes2Init0(513);
   }

   private ActivitySearchBinding(
      LinearLayout var1,
      EditText var2,
      ImageView var3,
      ImageButton var4,
      LinearLayout var5,
      RecyclerView var6,
      RecyclerView var7,
      RelativeLayout var8,
      LinearLayout var9,
      LinearLayout var10,
      RelativeLayout var11,
      TextView var12,
      TextView var13,
      TextView var14
   ) {
      this.rootView = var1;
      this.etSearch = var2;
      this.imageXx = var3;
      this.ivBack = var4;
      this.llRoot = var5;
      this.recyclerViewSearchHint = var6;
      this.recyclerViewSearchLs = var7;
      this.relativeLayout = var8;
      this.searchHint = var9;
      this.searchLs = var10;
      this.tabAndListView = var11;
      this.tvQKlS = var12;
      this.tvSearch = var13;
      this.tvSearchLs = var14;
   }

   public static native ActivitySearchBinding bind(View var0);

   public static native ActivitySearchBinding inflate(LayoutInflater var0);

   public static native ActivitySearchBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2);

   public native LinearLayout getRoot();
}
