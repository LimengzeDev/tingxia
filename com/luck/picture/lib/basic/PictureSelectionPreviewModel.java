package com.luck.picture.lib.basic;

import android.app.Activity;
import android.content.Intent;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.luck.picture.lib.PictureSelectorPreviewFragment;
import com.luck.picture.lib.R;
import com.luck.picture.lib.config.PictureSelectionConfig;
import com.luck.picture.lib.config.SelectMimeType;
import com.luck.picture.lib.engine.ImageEngine;
import com.luck.picture.lib.entity.LocalMedia;
import com.luck.picture.lib.interfaces.OnExternalPreviewEventListener;
import com.luck.picture.lib.interfaces.OnInjectLayoutResourceListener;
import com.luck.picture.lib.manager.SelectedManager;
import com.luck.picture.lib.style.PictureSelectorStyle;
import com.luck.picture.lib.utils.ActivityCompatHelper;
import com.luck.picture.lib.utils.DoubleUtils;
import java.util.ArrayList;
import java.util.Objects;

public final class PictureSelectionPreviewModel {
   private final PictureSelectionConfig selectionConfig;
   private final PictureSelector selector;

   public PictureSelectionPreviewModel(PictureSelector var1) {
      this.selector = var1;
      PictureSelectionConfig var2 = PictureSelectionConfig.getCleanInstance();
      this.selectionConfig = var2;
      var2.isPreviewZoomEffect = false;
   }

   public PictureSelectionPreviewModel isAutoVideoPlay(boolean var1) {
      this.selectionConfig.isAutoVideoPlay = var1;
      return this;
   }

   public PictureSelectionPreviewModel isHidePreviewDownload(boolean var1) {
      this.selectionConfig.isHidePreviewDownload = var1;
      return this;
   }

   public PictureSelectionPreviewModel isLoopAutoVideoPlay(boolean var1) {
      this.selectionConfig.isLoopAutoPlay = var1;
      return this;
   }

   public PictureSelectionPreviewModel isPreviewFullScreenMode(boolean var1) {
      this.selectionConfig.isPreviewFullScreenMode = var1;
      return this;
   }

   public PictureSelectionPreviewModel setAttachViewLifecycle(IBridgeViewLifecycle var1) {
      PictureSelectionConfig.viewLifecycle = var1;
      return this;
   }

   public PictureSelectionPreviewModel setExternalPreviewEventListener(OnExternalPreviewEventListener var1) {
      PictureSelectionConfig.onExternalPreviewEventListener = var1;
      return this;
   }

   public PictureSelectionPreviewModel setImageEngine(ImageEngine var1) {
      if (PictureSelectionConfig.imageEngine != var1) {
         PictureSelectionConfig.imageEngine = var1;
      }

      return this;
   }

   public PictureSelectionPreviewModel setInjectLayoutResourceListener(OnInjectLayoutResourceListener var1) {
      PictureSelectionConfig var3 = this.selectionConfig;
      boolean var2;
      if (var1 != null) {
         var2 = true;
      } else {
         var2 = false;
      }

      var3.isInjectLayoutResource = var2;
      PictureSelectionConfig.onLayoutResourceListener = var1;
      return this;
   }

   public PictureSelectionPreviewModel setLanguage(int var1) {
      this.selectionConfig.language = var1;
      return this;
   }

   public PictureSelectionPreviewModel setSelectorUIStyle(PictureSelectorStyle var1) {
      if (var1 != null) {
         PictureSelectionConfig.selectorStyle = var1;
      }

      return this;
   }

   public void startActivityPreview(int var1, boolean var2, ArrayList<LocalMedia> var3) {
      if (!DoubleUtils.isFastDoubleClick()) {
         Activity var4 = this.selector.getActivity();
         Objects.requireNonNull(var4, "Activity cannot be null");
         if (PictureSelectionConfig.imageEngine == null && this.selectionConfig.chooseMode != SelectMimeType.ofAudio()) {
            throw new NullPointerException("imageEngine is null,Please implement ImageEngine");
         }

         if (var3 == null || var3.size() == 0) {
            throw new NullPointerException("preview data is null");
         }

         Intent var5 = new Intent(var4, PictureSelectorSupporterActivity.class);
         SelectedManager.addSelectedPreviewResult(var3);
         var5.putExtra("com.luck.picture.lib.external_preview", true);
         var5.putExtra("com.luck.picture.lib.current_preview_position", var1);
         var5.putExtra("com.luck.picture.lib.external_preview_display_delete", var2);
         Fragment var6 = this.selector.getFragment();
         if (var6 != null) {
            var6.startActivity(var5);
         } else {
            var4.startActivity(var5);
         }

         var4.overridePendingTransition(PictureSelectionConfig.selectorStyle.getWindowAnimationStyle().activityEnterAnimation, R.anim.ps_anim_fade_in);
      }
   }

   public void startFragmentPreview(int var1, boolean var2, ArrayList<LocalMedia> var3) {
      if (!DoubleUtils.isFastDoubleClick()) {
         Activity var5 = this.selector.getActivity();
         Objects.requireNonNull(var5, "Activity cannot be null");
         if (PictureSelectionConfig.imageEngine == null && this.selectionConfig.chooseMode != SelectMimeType.ofAudio()) {
            throw new NullPointerException("imageEngine is null,Please implement ImageEngine");
         }

         if (var3 == null || var3.size() == 0) {
            throw new NullPointerException("preview data is null");
         }

         FragmentManager var4 = null;
         if (var5 instanceof AppCompatActivity) {
            var4 = ((AppCompatActivity)var5).getSupportFragmentManager();
         } else if (var5 instanceof FragmentActivity) {
            var4 = ((FragmentActivity)var5).getSupportFragmentManager();
         }

         Objects.requireNonNull(var4, "FragmentManager cannot be null");
         if (ActivityCompatHelper.checkFragmentNonExits((FragmentActivity)var5, PictureSelectorPreviewFragment.TAG)) {
            PictureSelectorPreviewFragment var7 = PictureSelectorPreviewFragment.newInstance();
            var3 = new ArrayList(var3);
            var7.setExternalPreviewData(var1, var3.size(), var3, var2);
            FragmentInjectManager.injectSystemRoomFragment(var4, PictureSelectorPreviewFragment.TAG, var7);
         }
      }
   }
}
