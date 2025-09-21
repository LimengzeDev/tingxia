package com.listendown.music.plus.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.appcompat.widget.AppCompatSpinner;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.viewbinding.ViewBinding;
import com.google.android.material.chip.ChipGroup;
import com.hjq.shape.layout.ShapeLinearLayout;
import com.kyleduo.switchbutton.SwitchButton;
import com.nmmedit.protect.NativeUtil;

public final class FragmentAiCreateMusicBinding implements ViewBinding {
   public final SwitchButton advancedModel;
   public final ShapeLinearLayout create;
   public final AppCompatEditText descriptionEdit;
   public final ChipGroup flowLayout;
   public final ImageView ivRefresh;
   public final AppCompatTextView moreStyle;
   public final ShapeLinearLayout nameEditLayout;
   public final AppCompatTextView nameText;
   public final SwitchButton pureMusicModel;
   private final LinearLayout rootView;
   public final AppCompatSpinner spinner;
   public final LinearLayout styleLayout;
   public final AppCompatEditText titleEdit;

   static {
      NativeUtil.classes2Init0(717);
   }

   private FragmentAiCreateMusicBinding(
      LinearLayout var1,
      SwitchButton var2,
      ShapeLinearLayout var3,
      AppCompatEditText var4,
      ChipGroup var5,
      ImageView var6,
      AppCompatTextView var7,
      ShapeLinearLayout var8,
      AppCompatTextView var9,
      SwitchButton var10,
      AppCompatSpinner var11,
      LinearLayout var12,
      AppCompatEditText var13
   ) {
      this.rootView = var1;
      this.advancedModel = var2;
      this.create = var3;
      this.descriptionEdit = var4;
      this.flowLayout = var5;
      this.ivRefresh = var6;
      this.moreStyle = var7;
      this.nameEditLayout = var8;
      this.nameText = var9;
      this.pureMusicModel = var10;
      this.spinner = var11;
      this.styleLayout = var12;
      this.titleEdit = var13;
   }

   public static native FragmentAiCreateMusicBinding bind(View var0);

   public static native FragmentAiCreateMusicBinding inflate(LayoutInflater var0);

   public static native FragmentAiCreateMusicBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2);

   public native LinearLayout getRoot();
}
