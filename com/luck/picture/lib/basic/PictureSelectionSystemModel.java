package com.luck.picture.lib.basic;

import android.app.Activity;
import android.content.Intent;
import androidx.activity.result.ActivityResultLauncher;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.luck.picture.lib.PictureSelectorSystemFragment;
import com.luck.picture.lib.R;
import com.luck.picture.lib.config.PictureSelectionConfig;
import com.luck.picture.lib.config.SelectMimeType;
import com.luck.picture.lib.engine.CompressEngine;
import com.luck.picture.lib.engine.CompressFileEngine;
import com.luck.picture.lib.engine.CropEngine;
import com.luck.picture.lib.engine.CropFileEngine;
import com.luck.picture.lib.engine.SandboxFileEngine;
import com.luck.picture.lib.engine.UriToFileTransformEngine;
import com.luck.picture.lib.entity.LocalMedia;
import com.luck.picture.lib.interfaces.OnBitmapWatermarkEventListener;
import com.luck.picture.lib.interfaces.OnPermissionDeniedListener;
import com.luck.picture.lib.interfaces.OnPermissionDescriptionListener;
import com.luck.picture.lib.interfaces.OnPermissionsInterceptListener;
import com.luck.picture.lib.interfaces.OnResultCallbackListener;
import com.luck.picture.lib.interfaces.OnSelectFilterListener;
import com.luck.picture.lib.interfaces.OnSelectLimitTipsListener;
import com.luck.picture.lib.interfaces.OnVideoThumbnailEventListener;
import com.luck.picture.lib.utils.DoubleUtils;
import com.luck.picture.lib.utils.SdkVersionUtils;
import java.util.Arrays;
import java.util.Objects;

public final class PictureSelectionSystemModel {
   private final PictureSelectionConfig selectionConfig;
   private final PictureSelector selector;

   public PictureSelectionSystemModel(PictureSelector var1, int var2) {
      this.selector = var1;
      PictureSelectionConfig var3 = PictureSelectionConfig.getCleanInstance();
      this.selectionConfig = var3;
      var3.chooseMode = var2;
      var3.isPreviewFullScreenMode = false;
      var3.isPreviewZoomEffect = false;
   }

   public void forSystemResult() {
      if (!DoubleUtils.isFastDoubleClick()) {
         Activity var2 = this.selector.getActivity();
         Objects.requireNonNull(var2, "Activity cannot be null");
         if (!(var2 instanceof IBridgePictureBehavior)) {
            StringBuilder var3 = new StringBuilder();
            var3.append("Use only forSystemResult();,Activity or Fragment interface needs to be implemented ");
            var3.append(IBridgePictureBehavior.class);
            throw new NullPointerException(var3.toString());
         }

         this.selectionConfig.isActivityResultBack = true;
         FragmentManager var1 = null;
         PictureSelectionConfig.onResultCallListener = null;
         this.selectionConfig.isResultListenerBack = false;
         if (var2 instanceof AppCompatActivity) {
            var1 = ((AppCompatActivity)var2).getSupportFragmentManager();
         } else if (var2 instanceof FragmentActivity) {
            var1 = ((FragmentActivity)var2).getSupportFragmentManager();
         }

         Objects.requireNonNull(var1, "FragmentManager cannot be null");
         Fragment var4 = var1.findFragmentByTag(PictureSelectorSystemFragment.TAG);
         if (var4 != null) {
            var1.beginTransaction().remove(var4).commitAllowingStateLoss();
         }

         FragmentInjectManager.injectSystemRoomFragment(var1, PictureSelectorSystemFragment.TAG, PictureSelectorSystemFragment.newInstance());
      }
   }

   public void forSystemResult(OnResultCallbackListener<LocalMedia> var1) {
      if (!DoubleUtils.isFastDoubleClick()) {
         Activity var2 = this.selector.getActivity();
         Objects.requireNonNull(var2, "Activity cannot be null");
         Objects.requireNonNull(var1, "OnResultCallbackListener cannot be null");
         PictureSelectionConfig.onResultCallListener = var1;
         this.selectionConfig.isResultListenerBack = true;
         this.selectionConfig.isActivityResultBack = false;
         FragmentManager var3 = null;
         if (var2 instanceof AppCompatActivity) {
            var3 = ((AppCompatActivity)var2).getSupportFragmentManager();
         } else if (var2 instanceof FragmentActivity) {
            var3 = ((FragmentActivity)var2).getSupportFragmentManager();
         }

         Objects.requireNonNull(var3, "FragmentManager cannot be null");
         Fragment var4 = var3.findFragmentByTag(PictureSelectorSystemFragment.TAG);
         if (var4 != null) {
            var3.beginTransaction().remove(var4).commitAllowingStateLoss();
         }

         FragmentInjectManager.injectSystemRoomFragment(var3, PictureSelectorSystemFragment.TAG, PictureSelectorSystemFragment.newInstance());
      }
   }

   public void forSystemResultActivity(int var1) {
      if (!DoubleUtils.isFastDoubleClick()) {
         Activity var3 = this.selector.getActivity();
         Objects.requireNonNull(var3, "Activity cannot be null");
         this.selectionConfig.isResultListenerBack = false;
         this.selectionConfig.isActivityResultBack = true;
         Intent var4 = new Intent(var3, PictureSelectorTransparentActivity.class);
         var4.putExtra("com.luck.picture.lib.mode_type_source", 1);
         Fragment var2 = this.selector.getFragment();
         if (var2 != null) {
            var2.startActivityForResult(var4, var1);
         } else {
            var3.startActivityForResult(var4, var1);
         }

         var3.overridePendingTransition(R.anim.ps_anim_fade_in, 0);
      }
   }

   public void forSystemResultActivity(ActivityResultLauncher<Intent> var1) {
      if (!DoubleUtils.isFastDoubleClick()) {
         Activity var2 = this.selector.getActivity();
         Objects.requireNonNull(var2, "Activity cannot be null");
         Objects.requireNonNull(var1, "ActivityResultLauncher cannot be null");
         this.selectionConfig.isResultListenerBack = false;
         this.selectionConfig.isActivityResultBack = true;
         Intent var3 = new Intent(var2, PictureSelectorTransparentActivity.class);
         var3.putExtra("com.luck.picture.lib.mode_type_source", 1);
         var1.launch(var3);
         var2.overridePendingTransition(R.anim.ps_anim_fade_in, 0);
      }
   }

   public void forSystemResultActivity(OnResultCallbackListener<LocalMedia> var1) {
      if (!DoubleUtils.isFastDoubleClick()) {
         Activity var2 = this.selector.getActivity();
         Objects.requireNonNull(var2, "Activity cannot be null");
         Objects.requireNonNull(var1, "OnResultCallbackListener cannot be null");
         this.selectionConfig.isResultListenerBack = true;
         this.selectionConfig.isActivityResultBack = false;
         PictureSelectionConfig.onResultCallListener = var1;
         Intent var3 = new Intent(var2, PictureSelectorTransparentActivity.class);
         var3.putExtra("com.luck.picture.lib.mode_type_source", 1);
         var2.startActivity(var3);
         var2.overridePendingTransition(R.anim.ps_anim_fade_in, 0);
      }
   }

   public PictureSelectionSystemModel isOriginalControl(boolean var1) {
      this.selectionConfig.isCheckOriginalImage = var1;
      return this;
   }

   public PictureSelectionSystemModel setAddBitmapWatermarkListener(OnBitmapWatermarkEventListener var1) {
      if (this.selectionConfig.chooseMode != SelectMimeType.ofAudio()) {
         PictureSelectionConfig.onBitmapWatermarkListener = var1;
      }

      return this;
   }

   @Deprecated
   public PictureSelectionSystemModel setCompressEngine(CompressEngine var1) {
      if (PictureSelectionConfig.compressEngine != var1) {
         PictureSelectionConfig.compressEngine = var1;
         this.selectionConfig.isCompressEngine = true;
      } else {
         this.selectionConfig.isCompressEngine = false;
      }

      return this;
   }

   public PictureSelectionSystemModel setCompressEngine(CompressFileEngine var1) {
      if (PictureSelectionConfig.compressFileEngine != var1) {
         PictureSelectionConfig.compressFileEngine = var1;
         this.selectionConfig.isCompressEngine = true;
      } else {
         this.selectionConfig.isCompressEngine = false;
      }

      return this;
   }

   @Deprecated
   public PictureSelectionSystemModel setCropEngine(CropEngine var1) {
      if (PictureSelectionConfig.cropEngine != var1) {
         PictureSelectionConfig.cropEngine = var1;
      }

      return this;
   }

   public PictureSelectionSystemModel setCropEngine(CropFileEngine var1) {
      if (PictureSelectionConfig.cropFileEngine != var1) {
         PictureSelectionConfig.cropFileEngine = var1;
      }

      return this;
   }

   public PictureSelectionSystemModel setPermissionDeniedListener(OnPermissionDeniedListener var1) {
      PictureSelectionConfig.onPermissionDeniedListener = var1;
      return this;
   }

   public PictureSelectionSystemModel setPermissionDescriptionListener(OnPermissionDescriptionListener var1) {
      PictureSelectionConfig.onPermissionDescriptionListener = var1;
      return this;
   }

   public PictureSelectionSystemModel setPermissionsInterceptListener(OnPermissionsInterceptListener var1) {
      PictureSelectionConfig.onPermissionsEventListener = var1;
      return this;
   }

   @Deprecated
   public PictureSelectionSystemModel setSandboxFileEngine(SandboxFileEngine var1) {
      if (SdkVersionUtils.isQ() && PictureSelectionConfig.sandboxFileEngine != var1) {
         PictureSelectionConfig.sandboxFileEngine = var1;
         this.selectionConfig.isSandboxFileEngine = true;
      } else {
         this.selectionConfig.isSandboxFileEngine = false;
      }

      return this;
   }

   public PictureSelectionSystemModel setSandboxFileEngine(UriToFileTransformEngine var1) {
      if (SdkVersionUtils.isQ() && PictureSelectionConfig.uriToFileTransformEngine != var1) {
         PictureSelectionConfig.uriToFileTransformEngine = var1;
         this.selectionConfig.isSandboxFileEngine = true;
      } else {
         this.selectionConfig.isSandboxFileEngine = false;
      }

      return this;
   }

   public PictureSelectionSystemModel setSelectFilterListener(OnSelectFilterListener var1) {
      PictureSelectionConfig.onSelectFilterListener = var1;
      return this;
   }

   public PictureSelectionSystemModel setSelectLimitTipsListener(OnSelectLimitTipsListener var1) {
      PictureSelectionConfig.onSelectLimitTipsListener = var1;
      return this;
   }

   public PictureSelectionSystemModel setSelectMaxDurationSecond(int var1) {
      this.selectionConfig.selectMaxDurationSecond = var1 * 1000;
      return this;
   }

   public PictureSelectionSystemModel setSelectMaxFileSize(long var1) {
      if (var1 >= 1048576L) {
         this.selectionConfig.selectMaxFileSize = var1;
      } else {
         this.selectionConfig.selectMaxFileSize = var1 * 1024L;
      }

      return this;
   }

   public PictureSelectionSystemModel setSelectMinDurationSecond(int var1) {
      this.selectionConfig.selectMinDurationSecond = var1 * 1000;
      return this;
   }

   public PictureSelectionSystemModel setSelectMinFileSize(long var1) {
      if (var1 >= 1048576L) {
         this.selectionConfig.selectMinFileSize = var1;
      } else {
         this.selectionConfig.selectMinFileSize = var1 * 1024L;
      }

      return this;
   }

   public PictureSelectionSystemModel setSelectionMode(int var1) {
      this.selectionConfig.selectionMode = var1;
      return this;
   }

   public PictureSelectionSystemModel setSkipCropMimeType(String... var1) {
      if (var1 != null && var1.length > 0) {
         this.selectionConfig.skipCropList.addAll(Arrays.asList(var1));
      }

      return this;
   }

   public PictureSelectionSystemModel setVideoThumbnailListener(OnVideoThumbnailEventListener var1) {
      if (this.selectionConfig.chooseMode != SelectMimeType.ofAudio()) {
         PictureSelectionConfig.onVideoThumbnailEventListener = var1;
      }

      return this;
   }
}
