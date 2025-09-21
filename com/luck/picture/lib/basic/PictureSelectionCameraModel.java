package com.luck.picture.lib.basic;

import android.app.Activity;
import android.content.Intent;
import androidx.activity.result.ActivityResultLauncher;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.luck.picture.lib.PictureOnlyCameraFragment;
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
import com.luck.picture.lib.interfaces.OnCameraInterceptListener;
import com.luck.picture.lib.interfaces.OnPermissionDeniedListener;
import com.luck.picture.lib.interfaces.OnPermissionDescriptionListener;
import com.luck.picture.lib.interfaces.OnPermissionsInterceptListener;
import com.luck.picture.lib.interfaces.OnRecordAudioInterceptListener;
import com.luck.picture.lib.interfaces.OnResultCallbackListener;
import com.luck.picture.lib.interfaces.OnSelectLimitTipsListener;
import com.luck.picture.lib.interfaces.OnVideoThumbnailEventListener;
import com.luck.picture.lib.manager.SelectedManager;
import com.luck.picture.lib.utils.DoubleUtils;
import com.luck.picture.lib.utils.SdkVersionUtils;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public final class PictureSelectionCameraModel {
   private final PictureSelectionConfig selectionConfig;
   private final PictureSelector selector;

   public PictureSelectionCameraModel(PictureSelector var1, int var2) {
      this.selector = var1;
      PictureSelectionConfig var3 = PictureSelectionConfig.getCleanInstance();
      this.selectionConfig = var3;
      var3.chooseMode = var2;
      var3.isOnlyCamera = true;
      var3.isDisplayTimeAxis = false;
      var3.isPreviewFullScreenMode = false;
      var3.isPreviewZoomEffect = false;
      var3.isOpenClickSound = false;
   }

   public PictureOnlyCameraFragment build() {
      Activity var1 = this.selector.getActivity();
      Objects.requireNonNull(var1, "Activity cannot be null");
      if (var1 instanceof IBridgePictureBehavior) {
         this.selectionConfig.isResultListenerBack = false;
         this.selectionConfig.isActivityResultBack = true;
         PictureSelectionConfig.onResultCallListener = null;
         return new PictureOnlyCameraFragment();
      } else {
         StringBuilder var2 = new StringBuilder();
         var2.append("Use only build PictureOnlyCameraFragment,Activity or Fragment interface needs to be implemented ");
         var2.append(IBridgePictureBehavior.class);
         throw new NullPointerException(var2.toString());
      }
   }

   public PictureOnlyCameraFragment buildLaunch(int var1, OnResultCallbackListener<LocalMedia> var2) {
      Activity var3 = this.selector.getActivity();
      Objects.requireNonNull(var3, "Activity cannot be null");
      Objects.requireNonNull(var2, "OnResultCallbackListener cannot be null");
      this.selectionConfig.isResultListenerBack = true;
      this.selectionConfig.isActivityResultBack = false;
      PictureSelectionConfig.onResultCallListener = var2;
      FragmentManager var5 = null;
      if (var3 instanceof AppCompatActivity) {
         var5 = ((AppCompatActivity)var3).getSupportFragmentManager();
      } else if (var3 instanceof FragmentActivity) {
         var5 = ((FragmentActivity)var3).getSupportFragmentManager();
      }

      Objects.requireNonNull(var5, "FragmentManager cannot be null");
      PictureOnlyCameraFragment var6 = new PictureOnlyCameraFragment();
      Fragment var4 = var5.findFragmentByTag(var6.getFragmentTag());
      if (var4 != null) {
         var5.beginTransaction().remove(var4).commitAllowingStateLoss();
      }

      var5.beginTransaction().add(var1, var6, var6.getFragmentTag()).addToBackStack(var6.getFragmentTag()).commitAllowingStateLoss();
      return var6;
   }

   public void forResult() {
      if (!DoubleUtils.isFastDoubleClick()) {
         Activity var2 = this.selector.getActivity();
         Objects.requireNonNull(var2, "Activity cannot be null");
         this.selectionConfig.isResultListenerBack = false;
         this.selectionConfig.isActivityResultBack = true;
         FragmentManager var1 = null;
         if (var2 instanceof AppCompatActivity) {
            var1 = ((AppCompatActivity)var2).getSupportFragmentManager();
         } else if (var2 instanceof FragmentActivity) {
            var1 = ((FragmentActivity)var2).getSupportFragmentManager();
         }

         Objects.requireNonNull(var1, "FragmentManager cannot be null");
         if (!(var2 instanceof IBridgePictureBehavior)) {
            StringBuilder var3 = new StringBuilder();
            var3.append("Use only camera openCamera mode,Activity or Fragment interface needs to be implemented ");
            var3.append(IBridgePictureBehavior.class);
            throw new NullPointerException(var3.toString());
         }

         Fragment var4 = var1.findFragmentByTag(PictureOnlyCameraFragment.TAG);
         if (var4 != null) {
            var1.beginTransaction().remove(var4).commitAllowingStateLoss();
         }

         FragmentInjectManager.injectSystemRoomFragment(var1, PictureOnlyCameraFragment.TAG, PictureOnlyCameraFragment.newInstance());
      }
   }

   public void forResult(OnResultCallbackListener<LocalMedia> var1) {
      if (!DoubleUtils.isFastDoubleClick()) {
         Activity var2 = this.selector.getActivity();
         Objects.requireNonNull(var2, "Activity cannot be null");
         Objects.requireNonNull(var1, "OnResultCallbackListener cannot be null");
         this.selectionConfig.isResultListenerBack = true;
         this.selectionConfig.isActivityResultBack = false;
         PictureSelectionConfig.onResultCallListener = var1;
         FragmentManager var3 = null;
         if (var2 instanceof AppCompatActivity) {
            var3 = ((AppCompatActivity)var2).getSupportFragmentManager();
         } else if (var2 instanceof FragmentActivity) {
            var3 = ((FragmentActivity)var2).getSupportFragmentManager();
         }

         Objects.requireNonNull(var3, "FragmentManager cannot be null");
         Fragment var4 = var3.findFragmentByTag(PictureOnlyCameraFragment.TAG);
         if (var4 != null) {
            var3.beginTransaction().remove(var4).commitAllowingStateLoss();
         }

         FragmentInjectManager.injectSystemRoomFragment(var3, PictureOnlyCameraFragment.TAG, PictureOnlyCameraFragment.newInstance());
      }
   }

   public void forResultActivity(int var1) {
      if (!DoubleUtils.isFastDoubleClick()) {
         Activity var3 = this.selector.getActivity();
         Objects.requireNonNull(var3, "Activity cannot be null");
         this.selectionConfig.isResultListenerBack = false;
         this.selectionConfig.isActivityResultBack = true;
         Intent var4 = new Intent(var3, PictureSelectorTransparentActivity.class);
         Fragment var2 = this.selector.getFragment();
         if (var2 != null) {
            var2.startActivityForResult(var4, var1);
         } else {
            var3.startActivityForResult(var4, var1);
         }

         var3.overridePendingTransition(R.anim.ps_anim_fade_in, 0);
      }
   }

   public void forResultActivity(ActivityResultLauncher<Intent> var1) {
      if (!DoubleUtils.isFastDoubleClick()) {
         Activity var2 = this.selector.getActivity();
         Objects.requireNonNull(var2, "Activity cannot be null");
         Objects.requireNonNull(var1, "ActivityResultLauncher cannot be null");
         this.selectionConfig.isResultListenerBack = false;
         this.selectionConfig.isActivityResultBack = true;
         var1.launch(new Intent(var2, PictureSelectorTransparentActivity.class));
         var2.overridePendingTransition(R.anim.ps_anim_fade_in, 0);
      }
   }

   public void forResultActivity(OnResultCallbackListener<LocalMedia> var1) {
      if (!DoubleUtils.isFastDoubleClick()) {
         Activity var2 = this.selector.getActivity();
         Objects.requireNonNull(var2, "Activity cannot be null");
         Objects.requireNonNull(var1, "OnResultCallbackListener cannot be null");
         this.selectionConfig.isResultListenerBack = true;
         this.selectionConfig.isActivityResultBack = false;
         PictureSelectionConfig.onResultCallListener = var1;
         var2.startActivity(new Intent(var2, PictureSelectorTransparentActivity.class));
         var2.overridePendingTransition(R.anim.ps_anim_fade_in, 0);
      }
   }

   public PictureSelectionCameraModel isCameraAroundState(boolean var1) {
      this.selectionConfig.isCameraAroundState = var1;
      return this;
   }

   public PictureSelectionCameraModel isCameraForegroundService(boolean var1) {
      this.selectionConfig.isCameraForegroundService = var1;
      return this;
   }

   public PictureSelectionCameraModel isCameraRotateImage(boolean var1) {
      this.selectionConfig.isCameraRotateImage = var1;
      return this;
   }

   public PictureSelectionCameraModel isOriginalControl(boolean var1) {
      this.selectionConfig.isOriginalControl = var1;
      this.selectionConfig.isCheckOriginalImage = var1;
      return this;
   }

   public PictureSelectionCameraModel isQuickCapture(boolean var1) {
      this.selectionConfig.isQuickCapture = var1;
      return this;
   }

   public PictureSelectionCameraModel setAddBitmapWatermarkListener(OnBitmapWatermarkEventListener var1) {
      if (this.selectionConfig.chooseMode != SelectMimeType.ofAudio()) {
         PictureSelectionConfig.onBitmapWatermarkListener = var1;
      }

      return this;
   }

   public PictureSelectionCameraModel setCameraImageFormat(String var1) {
      this.selectionConfig.cameraImageFormat = var1;
      return this;
   }

   public PictureSelectionCameraModel setCameraImageFormatForQ(String var1) {
      this.selectionConfig.cameraImageFormatForQ = var1;
      return this;
   }

   public PictureSelectionCameraModel setCameraInterceptListener(OnCameraInterceptListener var1) {
      PictureSelectionConfig.onCameraInterceptListener = var1;
      return this;
   }

   public PictureSelectionCameraModel setCameraVideoFormat(String var1) {
      this.selectionConfig.cameraVideoFormat = var1;
      return this;
   }

   public PictureSelectionCameraModel setCameraVideoFormatForQ(String var1) {
      this.selectionConfig.cameraVideoFormatForQ = var1;
      return this;
   }

   @Deprecated
   public PictureSelectionCameraModel setCompressEngine(CompressEngine var1) {
      if (PictureSelectionConfig.compressEngine != var1) {
         PictureSelectionConfig.compressEngine = var1;
         this.selectionConfig.isCompressEngine = true;
      } else {
         this.selectionConfig.isCompressEngine = false;
      }

      return this;
   }

   public PictureSelectionCameraModel setCompressEngine(CompressFileEngine var1) {
      if (PictureSelectionConfig.compressFileEngine != var1) {
         PictureSelectionConfig.compressFileEngine = var1;
         this.selectionConfig.isCompressEngine = true;
      } else {
         this.selectionConfig.isCompressEngine = false;
      }

      return this;
   }

   @Deprecated
   public PictureSelectionCameraModel setCropEngine(CropEngine var1) {
      if (PictureSelectionConfig.cropEngine != var1) {
         PictureSelectionConfig.cropEngine = var1;
      }

      return this;
   }

   public PictureSelectionCameraModel setCropEngine(CropFileEngine var1) {
      if (PictureSelectionConfig.cropFileEngine != var1) {
         PictureSelectionConfig.cropFileEngine = var1;
      }

      return this;
   }

   public PictureSelectionCameraModel setLanguage(int var1) {
      this.selectionConfig.language = var1;
      return this;
   }

   public PictureSelectionCameraModel setOfAllCameraType(int var1) {
      this.selectionConfig.ofAllCameraType = var1;
      return this;
   }

   public PictureSelectionCameraModel setOutputAudioDir(String var1) {
      this.selectionConfig.outPutAudioDir = var1;
      return this;
   }

   public PictureSelectionCameraModel setOutputAudioFileName(String var1) {
      this.selectionConfig.outPutAudioFileName = var1;
      return this;
   }

   public PictureSelectionCameraModel setOutputCameraDir(String var1) {
      this.selectionConfig.outPutCameraDir = var1;
      return this;
   }

   public PictureSelectionCameraModel setOutputCameraImageFileName(String var1) {
      this.selectionConfig.outPutCameraImageFileName = var1;
      return this;
   }

   public PictureSelectionCameraModel setOutputCameraVideoFileName(String var1) {
      this.selectionConfig.outPutCameraVideoFileName = var1;
      return this;
   }

   public PictureSelectionCameraModel setPermissionDeniedListener(OnPermissionDeniedListener var1) {
      PictureSelectionConfig.onPermissionDeniedListener = var1;
      return this;
   }

   public PictureSelectionCameraModel setPermissionDescriptionListener(OnPermissionDescriptionListener var1) {
      PictureSelectionConfig.onPermissionDescriptionListener = var1;
      return this;
   }

   public PictureSelectionCameraModel setPermissionsInterceptListener(OnPermissionsInterceptListener var1) {
      PictureSelectionConfig.onPermissionsEventListener = var1;
      return this;
   }

   public PictureSelectionCameraModel setRecordAudioInterceptListener(OnRecordAudioInterceptListener var1) {
      PictureSelectionConfig.onRecordAudioListener = var1;
      return this;
   }

   public PictureSelectionCameraModel setRecordVideoMaxSecond(int var1) {
      this.selectionConfig.recordVideoMaxSecond = var1;
      return this;
   }

   public PictureSelectionCameraModel setRecordVideoMinSecond(int var1) {
      this.selectionConfig.recordVideoMinSecond = var1;
      return this;
   }

   @Deprecated
   public PictureSelectionCameraModel setSandboxFileEngine(SandboxFileEngine var1) {
      if (SdkVersionUtils.isQ() && PictureSelectionConfig.sandboxFileEngine != var1) {
         PictureSelectionConfig.sandboxFileEngine = var1;
         this.selectionConfig.isSandboxFileEngine = true;
      } else {
         this.selectionConfig.isSandboxFileEngine = false;
      }

      return this;
   }

   public PictureSelectionCameraModel setSandboxFileEngine(UriToFileTransformEngine var1) {
      if (SdkVersionUtils.isQ() && PictureSelectionConfig.uriToFileTransformEngine != var1) {
         PictureSelectionConfig.uriToFileTransformEngine = var1;
         this.selectionConfig.isSandboxFileEngine = true;
      } else {
         this.selectionConfig.isSandboxFileEngine = false;
      }

      return this;
   }

   public PictureSelectionCameraModel setSelectLimitTipsListener(OnSelectLimitTipsListener var1) {
      PictureSelectionConfig.onSelectLimitTipsListener = var1;
      return this;
   }

   public PictureSelectionCameraModel setSelectMaxDurationSecond(int var1) {
      this.selectionConfig.selectMaxDurationSecond = var1 * 1000;
      return this;
   }

   public PictureSelectionCameraModel setSelectMaxFileSize(long var1) {
      if (var1 >= 1048576L) {
         this.selectionConfig.selectMaxFileSize = var1;
      } else {
         this.selectionConfig.selectMaxFileSize = var1 * 1024L;
      }

      return this;
   }

   public PictureSelectionCameraModel setSelectMinDurationSecond(int var1) {
      this.selectionConfig.selectMinDurationSecond = var1 * 1000;
      return this;
   }

   public PictureSelectionCameraModel setSelectMinFileSize(long var1) {
      if (var1 >= 1048576L) {
         this.selectionConfig.selectMinFileSize = var1;
      } else {
         this.selectionConfig.selectMinFileSize = var1 * 1024L;
      }

      return this;
   }

   public PictureSelectionCameraModel setSelectedData(List<LocalMedia> var1) {
      if (var1 == null) {
         return this;
      } else {
         if (this.selectionConfig.selectionMode == 1 && this.selectionConfig.isDirectReturnSingle) {
            SelectedManager.clearSelectResult();
         } else {
            SelectedManager.addAllSelectResult(new ArrayList<>(var1));
         }

         return this;
      }
   }

   @Deprecated
   public PictureSelectionCameraModel setVideoQuality(int var1) {
      this.selectionConfig.videoQuality = var1;
      return this;
   }

   public PictureSelectionCameraModel setVideoThumbnailListener(OnVideoThumbnailEventListener var1) {
      if (this.selectionConfig.chooseMode != SelectMimeType.ofAudio()) {
         PictureSelectionConfig.onVideoThumbnailEventListener = var1;
      }

      return this;
   }
}
