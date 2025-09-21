package com.luck.picture.lib.basic;

import android.app.Activity;
import android.content.Intent;
import android.text.TextUtils;
import androidx.activity.result.ActivityResultLauncher;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.luck.picture.lib.PictureSelectorFragment;
import com.luck.picture.lib.R;
import com.luck.picture.lib.config.PictureSelectionConfig;
import com.luck.picture.lib.config.SelectMimeType;
import com.luck.picture.lib.engine.CompressEngine;
import com.luck.picture.lib.engine.CompressFileEngine;
import com.luck.picture.lib.engine.CropEngine;
import com.luck.picture.lib.engine.CropFileEngine;
import com.luck.picture.lib.engine.ExtendLoaderEngine;
import com.luck.picture.lib.engine.ImageEngine;
import com.luck.picture.lib.engine.SandboxFileEngine;
import com.luck.picture.lib.engine.UriToFileTransformEngine;
import com.luck.picture.lib.entity.LocalMedia;
import com.luck.picture.lib.interfaces.OnBitmapWatermarkEventListener;
import com.luck.picture.lib.interfaces.OnCameraInterceptListener;
import com.luck.picture.lib.interfaces.OnInjectLayoutResourceListener;
import com.luck.picture.lib.interfaces.OnMediaEditInterceptListener;
import com.luck.picture.lib.interfaces.OnPermissionDeniedListener;
import com.luck.picture.lib.interfaces.OnPermissionDescriptionListener;
import com.luck.picture.lib.interfaces.OnPermissionsInterceptListener;
import com.luck.picture.lib.interfaces.OnPreviewInterceptListener;
import com.luck.picture.lib.interfaces.OnQueryFilterListener;
import com.luck.picture.lib.interfaces.OnRecordAudioInterceptListener;
import com.luck.picture.lib.interfaces.OnResultCallbackListener;
import com.luck.picture.lib.interfaces.OnSelectFilterListener;
import com.luck.picture.lib.interfaces.OnSelectLimitTipsListener;
import com.luck.picture.lib.interfaces.OnVideoThumbnailEventListener;
import com.luck.picture.lib.manager.SelectedManager;
import com.luck.picture.lib.style.PictureSelectorStyle;
import com.luck.picture.lib.utils.DoubleUtils;
import com.luck.picture.lib.utils.SdkVersionUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;

public final class PictureSelectionModel {
   private final PictureSelectionConfig selectionConfig;
   private final PictureSelector selector;

   public PictureSelectionModel(PictureSelector var1, int var2) {
      this.selector = var1;
      PictureSelectionConfig var3 = PictureSelectionConfig.getCleanInstance();
      this.selectionConfig = var3;
      var3.chooseMode = var2;
      this.setMaxVideoSelectNum(var3.maxVideoSelectNum);
   }

   public PictureSelectorFragment build() {
      Activity var1 = this.selector.getActivity();
      Objects.requireNonNull(var1, "Activity cannot be null");
      if (var1 instanceof IBridgePictureBehavior) {
         this.selectionConfig.isResultListenerBack = false;
         this.selectionConfig.isActivityResultBack = true;
         PictureSelectionConfig.onResultCallListener = null;
         return new PictureSelectorFragment();
      } else {
         StringBuilder var2 = new StringBuilder();
         var2.append("Use only build PictureSelectorFragment,Activity or Fragment interface needs to be implemented ");
         var2.append(IBridgePictureBehavior.class);
         throw new NullPointerException(var2.toString());
      }
   }

   public PictureSelectorFragment buildLaunch(int var1, OnResultCallbackListener<LocalMedia> var2) {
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
      PictureSelectorFragment var6 = new PictureSelectorFragment();
      Fragment var4 = var5.findFragmentByTag(var6.getFragmentTag());
      if (var4 != null) {
         var5.beginTransaction().remove(var4).commitAllowingStateLoss();
      }

      var5.beginTransaction().add(var1, var6, var6.getFragmentTag()).addToBackStack(var6.getFragmentTag()).commitAllowingStateLoss();
      return var6;
   }

   public void forResult(int var1) {
      if (!DoubleUtils.isFastDoubleClick()) {
         Activity var3 = this.selector.getActivity();
         Objects.requireNonNull(var3, "Activity cannot be null");
         this.selectionConfig.isResultListenerBack = false;
         this.selectionConfig.isActivityResultBack = true;
         if (PictureSelectionConfig.imageEngine == null && this.selectionConfig.chooseMode != SelectMimeType.ofAudio()) {
            throw new NullPointerException("imageEngine is null,Please implement ImageEngine");
         }

         Intent var2 = new Intent(var3, PictureSelectorSupporterActivity.class);
         Fragment var4 = this.selector.getFragment();
         if (var4 != null) {
            var4.startActivityForResult(var2, var1);
         } else {
            var3.startActivityForResult(var2, var1);
         }

         var3.overridePendingTransition(PictureSelectionConfig.selectorStyle.getWindowAnimationStyle().activityEnterAnimation, R.anim.ps_anim_fade_in);
      }
   }

   public void forResult(ActivityResultLauncher<Intent> var1) {
      if (!DoubleUtils.isFastDoubleClick()) {
         Activity var2 = this.selector.getActivity();
         Objects.requireNonNull(var2, "Activity cannot be null");
         Objects.requireNonNull(var1, "ActivityResultLauncher cannot be null");
         this.selectionConfig.isResultListenerBack = false;
         this.selectionConfig.isActivityResultBack = true;
         if (PictureSelectionConfig.imageEngine == null && this.selectionConfig.chooseMode != SelectMimeType.ofAudio()) {
            throw new NullPointerException("imageEngine is null,Please implement ImageEngine");
         }

         var1.launch(new Intent(var2, PictureSelectorSupporterActivity.class));
         var2.overridePendingTransition(PictureSelectionConfig.selectorStyle.getWindowAnimationStyle().activityEnterAnimation, R.anim.ps_anim_fade_in);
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
         if (PictureSelectionConfig.imageEngine == null && this.selectionConfig.chooseMode != SelectMimeType.ofAudio()) {
            throw new NullPointerException("imageEngine is null,Please implement ImageEngine");
         }

         var2.startActivity(new Intent(var2, PictureSelectorSupporterActivity.class));
         var2.overridePendingTransition(PictureSelectionConfig.selectorStyle.getWindowAnimationStyle().activityEnterAnimation, R.anim.ps_anim_fade_in);
      }
   }

   public PictureSelectionModel isAutoVideoPlay(boolean var1) {
      this.selectionConfig.isAutoVideoPlay = var1;
      return this;
   }

   public PictureSelectionModel isAutomaticTitleRecyclerTop(boolean var1) {
      this.selectionConfig.isAutomaticTitleRecyclerTop = var1;
      return this;
   }

   public PictureSelectionModel isBmp(boolean var1) {
      this.selectionConfig.isBmp = var1;
      return this;
   }

   public PictureSelectionModel isCameraAroundState(boolean var1) {
      this.selectionConfig.isCameraAroundState = var1;
      return this;
   }

   public PictureSelectionModel isCameraForegroundService(boolean var1) {
      this.selectionConfig.isCameraForegroundService = var1;
      return this;
   }

   public PictureSelectionModel isCameraRotateImage(boolean var1) {
      this.selectionConfig.isCameraRotateImage = var1;
      return this;
   }

   public PictureSelectionModel isDirectReturnSingle(boolean var1) {
      boolean var3 = false;
      if (var1) {
         this.selectionConfig.isFastSlidingSelect = false;
      }

      PictureSelectionConfig var4 = this.selectionConfig;
      boolean var2 = var3;
      if (var4.selectionMode == 1) {
         var2 = var3;
         if (var1) {
            var2 = true;
         }
      }

      var4.isDirectReturnSingle = var2;
      return this;
   }

   public PictureSelectionModel isDisplayCamera(boolean var1) {
      this.selectionConfig.isDisplayCamera = var1;
      return this;
   }

   public PictureSelectionModel isDisplayTimeAxis(boolean var1) {
      this.selectionConfig.isDisplayTimeAxis = var1;
      return this;
   }

   public PictureSelectionModel isEmptyResultReturn(boolean var1) {
      this.selectionConfig.isEmptyResultReturn = var1;
      return this;
   }

   public PictureSelectionModel isFastSlidingSelect(boolean var1) {
      if (this.selectionConfig.isDirectReturnSingle) {
         this.selectionConfig.isFastSlidingSelect = false;
      } else {
         this.selectionConfig.isFastSlidingSelect = var1;
      }

      return this;
   }

   public PictureSelectionModel isFilterSizeDuration(boolean var1) {
      this.selectionConfig.isFilterSizeDuration = var1;
      return this;
   }

   public PictureSelectionModel isGif(boolean var1) {
      this.selectionConfig.isGif = var1;
      return this;
   }

   public PictureSelectionModel isLoopAutoVideoPlay(boolean var1) {
      this.selectionConfig.isLoopAutoPlay = var1;
      return this;
   }

   public PictureSelectionModel isMaxSelectEnabledMask(boolean var1) {
      this.selectionConfig.isMaxSelectEnabledMask = var1;
      return this;
   }

   public PictureSelectionModel isOnlyObtainSandboxDir(boolean var1) {
      this.selectionConfig.isOnlySandboxDir = var1;
      return this;
   }

   public PictureSelectionModel isOpenClickSound(boolean var1) {
      this.selectionConfig.isOpenClickSound = var1;
      return this;
   }

   public PictureSelectionModel isOriginalControl(boolean var1) {
      this.selectionConfig.isOriginalControl = var1;
      return this;
   }

   public PictureSelectionModel isPageStrategy(boolean var1) {
      this.selectionConfig.isPageStrategy = var1;
      return this;
   }

   public PictureSelectionModel isPageStrategy(boolean var1, int var2) {
      this.selectionConfig.isPageStrategy = var1;
      PictureSelectionConfig var4 = this.selectionConfig;
      int var3 = var2;
      if (var2 < 10) {
         var3 = 60;
      }

      var4.pageSize = var3;
      return this;
   }

   public PictureSelectionModel isPageStrategy(boolean var1, int var2, boolean var3) {
      this.selectionConfig.isPageStrategy = var1;
      PictureSelectionConfig var5 = this.selectionConfig;
      int var4 = var2;
      if (var2 < 10) {
         var4 = 60;
      }

      var5.pageSize = var4;
      this.selectionConfig.isFilterInvalidFile = var3;
      return this;
   }

   public PictureSelectionModel isPageStrategy(boolean var1, boolean var2) {
      this.selectionConfig.isPageStrategy = var1;
      this.selectionConfig.isFilterInvalidFile = var2;
      return this;
   }

   public PictureSelectionModel isPreviewAudio(boolean var1) {
      this.selectionConfig.isEnablePreviewAudio = var1;
      return this;
   }

   public PictureSelectionModel isPreviewFullScreenMode(boolean var1) {
      this.selectionConfig.isPreviewFullScreenMode = var1;
      return this;
   }

   public PictureSelectionModel isPreviewImage(boolean var1) {
      this.selectionConfig.isEnablePreviewImage = var1;
      return this;
   }

   public PictureSelectionModel isPreviewVideo(boolean var1) {
      this.selectionConfig.isEnablePreviewVideo = var1;
      return this;
   }

   public PictureSelectionModel isPreviewZoomEffect(boolean var1) {
      if (this.selectionConfig.chooseMode == SelectMimeType.ofAudio()) {
         this.selectionConfig.isPreviewZoomEffect = false;
      } else {
         this.selectionConfig.isPreviewZoomEffect = var1;
      }

      return this;
   }

   public PictureSelectionModel isQuickCapture(boolean var1) {
      this.selectionConfig.isQuickCapture = var1;
      return this;
   }

   public PictureSelectionModel isSelectZoomAnim(boolean var1) {
      this.selectionConfig.isSelectZoomAnim = var1;
      return this;
   }

   public PictureSelectionModel isSyncCover(boolean var1) {
      this.selectionConfig.isSyncCover = var1;
      return this;
   }

   public PictureSelectionModel isWebp(boolean var1) {
      this.selectionConfig.isWebp = var1;
      return this;
   }

   public PictureSelectionModel isWithSelectVideoImage(boolean var1) {
      PictureSelectionConfig var2 = this.selectionConfig;
      if (var2.chooseMode == SelectMimeType.ofAll() && var1) {
         var1 = true;
      } else {
         var1 = false;
      }

      var2.isWithVideoImage = var1;
      return this;
   }

   public PictureSelectionModel setAddBitmapWatermarkListener(OnBitmapWatermarkEventListener var1) {
      if (this.selectionConfig.chooseMode != SelectMimeType.ofAudio()) {
         PictureSelectionConfig.onBitmapWatermarkListener = var1;
      }

      return this;
   }

   public PictureSelectionModel setAttachViewLifecycle(IBridgeViewLifecycle var1) {
      PictureSelectionConfig.viewLifecycle = var1;
      return this;
   }

   public PictureSelectionModel setCameraImageFormat(String var1) {
      this.selectionConfig.cameraImageFormat = var1;
      return this;
   }

   public PictureSelectionModel setCameraImageFormatForQ(String var1) {
      this.selectionConfig.cameraImageFormatForQ = var1;
      return this;
   }

   public PictureSelectionModel setCameraInterceptListener(OnCameraInterceptListener var1) {
      PictureSelectionConfig.onCameraInterceptListener = var1;
      return this;
   }

   public PictureSelectionModel setCameraVideoFormat(String var1) {
      this.selectionConfig.cameraVideoFormat = var1;
      return this;
   }

   public PictureSelectionModel setCameraVideoFormatForQ(String var1) {
      this.selectionConfig.cameraVideoFormatForQ = var1;
      return this;
   }

   @Deprecated
   public PictureSelectionModel setCompressEngine(CompressEngine var1) {
      if (PictureSelectionConfig.compressEngine != var1) {
         PictureSelectionConfig.compressEngine = var1;
         this.selectionConfig.isCompressEngine = true;
      } else {
         this.selectionConfig.isCompressEngine = false;
      }

      return this;
   }

   public PictureSelectionModel setCompressEngine(CompressFileEngine var1) {
      if (PictureSelectionConfig.compressFileEngine != var1) {
         PictureSelectionConfig.compressFileEngine = var1;
         this.selectionConfig.isCompressEngine = true;
      } else {
         this.selectionConfig.isCompressEngine = false;
      }

      return this;
   }

   @Deprecated
   public PictureSelectionModel setCropEngine(CropEngine var1) {
      if (PictureSelectionConfig.cropEngine != var1) {
         PictureSelectionConfig.cropEngine = var1;
      }

      return this;
   }

   public PictureSelectionModel setCropEngine(CropFileEngine var1) {
      if (PictureSelectionConfig.cropFileEngine != var1) {
         PictureSelectionConfig.cropFileEngine = var1;
      }

      return this;
   }

   public PictureSelectionModel setDefaultAlbumName(String var1) {
      this.selectionConfig.defaultAlbumName = var1;
      return this;
   }

   public PictureSelectionModel setEditMediaInterceptListener(OnMediaEditInterceptListener var1) {
      PictureSelectionConfig.onEditMediaEventListener = var1;
      return this;
   }

   @Deprecated
   public PictureSelectionModel setExtendLoaderEngine(ExtendLoaderEngine var1) {
      if (PictureSelectionConfig.loaderDataEngine != var1) {
         PictureSelectionConfig.loaderDataEngine = var1;
         this.selectionConfig.isLoaderDataEngine = true;
      } else {
         this.selectionConfig.isLoaderDataEngine = false;
      }

      return this;
   }

   public PictureSelectionModel setFilterMaxFileSize(long var1) {
      if (var1 >= 1048576L) {
         this.selectionConfig.filterMaxFileSize = var1;
      } else {
         this.selectionConfig.filterMaxFileSize = var1 * 1024L;
      }

      return this;
   }

   public PictureSelectionModel setFilterMinFileSize(long var1) {
      if (var1 >= 1048576L) {
         this.selectionConfig.filterMinFileSize = var1;
      } else {
         this.selectionConfig.filterMinFileSize = var1 * 1024L;
      }

      return this;
   }

   public PictureSelectionModel setFilterVideoMaxSecond(int var1) {
      this.selectionConfig.filterVideoMaxSecond = var1 * 1000;
      return this;
   }

   public PictureSelectionModel setFilterVideoMinSecond(int var1) {
      this.selectionConfig.filterVideoMinSecond = var1 * 1000;
      return this;
   }

   public PictureSelectionModel setImageEngine(ImageEngine var1) {
      if (PictureSelectionConfig.imageEngine != var1) {
         PictureSelectionConfig.imageEngine = var1;
      }

      return this;
   }

   public PictureSelectionModel setImageSpanCount(int var1) {
      this.selectionConfig.imageSpanCount = var1;
      return this;
   }

   public PictureSelectionModel setInjectLayoutResourceListener(OnInjectLayoutResourceListener var1) {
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

   public PictureSelectionModel setLanguage(int var1) {
      this.selectionConfig.language = var1;
      return this;
   }

   public PictureSelectionModel setLoaderFactoryEngine(IBridgeLoaderFactory var1) {
      if (PictureSelectionConfig.loaderFactory != var1) {
         PictureSelectionConfig.loaderFactory = var1;
         this.selectionConfig.isLoaderFactoryEngine = true;
      } else {
         this.selectionConfig.isLoaderFactoryEngine = false;
      }

      return this;
   }

   public PictureSelectionModel setMaxSelectNum(int var1) {
      PictureSelectionConfig var2 = this.selectionConfig;
      if (var2.selectionMode == 1) {
         var1 = 1;
      }

      var2.maxSelectNum = var1;
      return this;
   }

   public PictureSelectionModel setMaxVideoSelectNum(int var1) {
      PictureSelectionConfig var2 = this.selectionConfig;
      if (var2.chooseMode == SelectMimeType.ofVideo()) {
         var1 = 0;
      }

      var2.maxVideoSelectNum = var1;
      return this;
   }

   public PictureSelectionModel setMinAudioSelectNum(int var1) {
      this.selectionConfig.minAudioSelectNum = var1;
      return this;
   }

   public PictureSelectionModel setMinSelectNum(int var1) {
      this.selectionConfig.minSelectNum = var1;
      return this;
   }

   public PictureSelectionModel setMinVideoSelectNum(int var1) {
      this.selectionConfig.minVideoSelectNum = var1;
      return this;
   }

   public PictureSelectionModel setOfAllCameraType(int var1) {
      this.selectionConfig.ofAllCameraType = var1;
      return this;
   }

   public PictureSelectionModel setOutputAudioDir(String var1) {
      this.selectionConfig.outPutAudioDir = var1;
      return this;
   }

   public PictureSelectionModel setOutputAudioFileName(String var1) {
      this.selectionConfig.outPutAudioFileName = var1;
      return this;
   }

   public PictureSelectionModel setOutputCameraDir(String var1) {
      this.selectionConfig.outPutCameraDir = var1;
      return this;
   }

   public PictureSelectionModel setOutputCameraImageFileName(String var1) {
      this.selectionConfig.outPutCameraImageFileName = var1;
      return this;
   }

   public PictureSelectionModel setOutputCameraVideoFileName(String var1) {
      this.selectionConfig.outPutCameraVideoFileName = var1;
      return this;
   }

   public PictureSelectionModel setPermissionDeniedListener(OnPermissionDeniedListener var1) {
      PictureSelectionConfig.onPermissionDeniedListener = var1;
      return this;
   }

   public PictureSelectionModel setPermissionDescriptionListener(OnPermissionDescriptionListener var1) {
      PictureSelectionConfig.onPermissionDescriptionListener = var1;
      return this;
   }

   public PictureSelectionModel setPermissionsInterceptListener(OnPermissionsInterceptListener var1) {
      PictureSelectionConfig.onPermissionsEventListener = var1;
      return this;
   }

   public PictureSelectionModel setPreviewInterceptListener(OnPreviewInterceptListener var1) {
      PictureSelectionConfig.onPreviewInterceptListener = var1;
      return this;
   }

   public PictureSelectionModel setQueryFilterListener(OnQueryFilterListener var1) {
      PictureSelectionConfig.onQueryFilterListener = var1;
      return this;
   }

   public PictureSelectionModel setQueryOnlyMimeType(String... var1) {
      if (var1 != null && var1.length > 0) {
         this.selectionConfig.queryOnlyList.addAll(Arrays.asList(var1));
      }

      return this;
   }

   public PictureSelectionModel setQuerySandboxDir(String var1) {
      this.selectionConfig.sandboxDir = var1;
      return this;
   }

   public PictureSelectionModel setQuerySortOrder(String var1) {
      if (!TextUtils.isEmpty(var1)) {
         this.selectionConfig.sortOrder = var1;
      }

      return this;
   }

   public PictureSelectionModel setRecordAudioInterceptListener(OnRecordAudioInterceptListener var1) {
      PictureSelectionConfig.onRecordAudioListener = var1;
      return this;
   }

   public PictureSelectionModel setRecordVideoMaxSecond(int var1) {
      this.selectionConfig.recordVideoMaxSecond = var1;
      return this;
   }

   public PictureSelectionModel setRecordVideoMinSecond(int var1) {
      this.selectionConfig.recordVideoMinSecond = var1;
      return this;
   }

   public PictureSelectionModel setRecyclerAnimationMode(int var1) {
      this.selectionConfig.animationMode = var1;
      return this;
   }

   public PictureSelectionModel setRequestedOrientation(int var1) {
      this.selectionConfig.requestedOrientation = var1;
      return this;
   }

   @Deprecated
   public PictureSelectionModel setSandboxFileEngine(SandboxFileEngine var1) {
      if (SdkVersionUtils.isQ() && PictureSelectionConfig.sandboxFileEngine != var1) {
         PictureSelectionConfig.sandboxFileEngine = var1;
         this.selectionConfig.isSandboxFileEngine = true;
      } else {
         this.selectionConfig.isSandboxFileEngine = false;
      }

      return this;
   }

   public PictureSelectionModel setSandboxFileEngine(UriToFileTransformEngine var1) {
      if (SdkVersionUtils.isQ() && PictureSelectionConfig.uriToFileTransformEngine != var1) {
         PictureSelectionConfig.uriToFileTransformEngine = var1;
         this.selectionConfig.isSandboxFileEngine = true;
      } else {
         this.selectionConfig.isSandboxFileEngine = false;
      }

      return this;
   }

   public PictureSelectionModel setSelectFilterListener(OnSelectFilterListener var1) {
      PictureSelectionConfig.onSelectFilterListener = var1;
      return this;
   }

   public PictureSelectionModel setSelectLimitTipsListener(OnSelectLimitTipsListener var1) {
      PictureSelectionConfig.onSelectLimitTipsListener = var1;
      return this;
   }

   public PictureSelectionModel setSelectMaxDurationSecond(int var1) {
      this.selectionConfig.selectMaxDurationSecond = var1 * 1000;
      return this;
   }

   public PictureSelectionModel setSelectMaxFileSize(long var1) {
      if (var1 >= 1048576L) {
         this.selectionConfig.selectMaxFileSize = var1;
      } else {
         this.selectionConfig.selectMaxFileSize = var1 * 1024L;
      }

      return this;
   }

   public PictureSelectionModel setSelectMinDurationSecond(int var1) {
      this.selectionConfig.selectMinDurationSecond = var1 * 1000;
      return this;
   }

   public PictureSelectionModel setSelectMinFileSize(long var1) {
      if (var1 >= 1048576L) {
         this.selectionConfig.selectMinFileSize = var1;
      } else {
         this.selectionConfig.selectMinFileSize = var1 * 1024L;
      }

      return this;
   }

   public PictureSelectionModel setSelectedData(List<LocalMedia> var1) {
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

   public PictureSelectionModel setSelectionMode(int var1) {
      this.selectionConfig.selectionMode = var1;
      PictureSelectionConfig var3 = this.selectionConfig;
      int var2 = var3.selectionMode;
      var1 = 1;
      if (var2 != 1) {
         var1 = this.selectionConfig.maxSelectNum;
      }

      var3.maxSelectNum = var1;
      return this;
   }

   public PictureSelectionModel setSelectorUIStyle(PictureSelectorStyle var1) {
      if (var1 != null) {
         PictureSelectionConfig.selectorStyle = var1;
      }

      return this;
   }

   public PictureSelectionModel setSkipCropMimeType(String... var1) {
      if (var1 != null && var1.length > 0) {
         this.selectionConfig.skipCropList.addAll(Arrays.asList(var1));
      }

      return this;
   }

   @Deprecated
   public PictureSelectionModel setVideoQuality(int var1) {
      this.selectionConfig.videoQuality = var1;
      return this;
   }

   public PictureSelectionModel setVideoThumbnailListener(OnVideoThumbnailEventListener var1) {
      if (this.selectionConfig.chooseMode != SelectMimeType.ofAudio()) {
         PictureSelectionConfig.onVideoThumbnailEventListener = var1;
      }

      return this;
   }
}
