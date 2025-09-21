package com.luck.picture.lib.config;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.Parcelable.Creator;
import com.luck.picture.lib.basic.IBridgeLoaderFactory;
import com.luck.picture.lib.basic.IBridgeViewLifecycle;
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
import com.luck.picture.lib.interfaces.OnExternalPreviewEventListener;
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
import com.luck.picture.lib.magical.BuildRecycleItemViewParams;
import com.luck.picture.lib.manager.SelectedManager;
import com.luck.picture.lib.style.PictureSelectorStyle;
import com.luck.picture.lib.thread.PictureThreadUtils;
import com.luck.picture.lib.utils.SdkVersionUtils;
import java.util.ArrayList;
import java.util.List;

public final class PictureSelectionConfig implements Parcelable {
   public static final Creator<PictureSelectionConfig> CREATOR = new Creator<PictureSelectionConfig>() {
      public PictureSelectionConfig createFromParcel(Parcel var1) {
         return new PictureSelectionConfig(var1);
      }

      public PictureSelectionConfig[] newArray(int var1) {
         return new PictureSelectionConfig[var1];
      }
   };
   public static CompressEngine compressEngine;
   public static CompressFileEngine compressFileEngine;
   public static CropEngine cropEngine;
   public static CropFileEngine cropFileEngine;
   public static ImageEngine imageEngine;
   public static ExtendLoaderEngine loaderDataEngine;
   public static IBridgeLoaderFactory loaderFactory;
   private static volatile PictureSelectionConfig mInstance;
   public static OnBitmapWatermarkEventListener onBitmapWatermarkListener;
   public static OnCameraInterceptListener onCameraInterceptListener;
   public static OnMediaEditInterceptListener onEditMediaEventListener;
   public static OnExternalPreviewEventListener onExternalPreviewEventListener;
   public static OnInjectLayoutResourceListener onLayoutResourceListener;
   public static OnPermissionDeniedListener onPermissionDeniedListener;
   public static OnPermissionDescriptionListener onPermissionDescriptionListener;
   public static OnPermissionsInterceptListener onPermissionsEventListener;
   public static OnPreviewInterceptListener onPreviewInterceptListener;
   public static OnQueryFilterListener onQueryFilterListener;
   public static OnRecordAudioInterceptListener onRecordAudioListener;
   public static OnResultCallbackListener<LocalMedia> onResultCallListener;
   public static OnSelectFilterListener onSelectFilterListener;
   public static OnSelectLimitTipsListener onSelectLimitTipsListener;
   public static OnVideoThumbnailEventListener onVideoThumbnailEventListener;
   public static SandboxFileEngine sandboxFileEngine;
   public static PictureSelectorStyle selectorStyle;
   public static UriToFileTransformEngine uriToFileTransformEngine;
   public static IBridgeViewLifecycle viewLifecycle;
   public int animationMode;
   public String cameraImageFormat;
   public String cameraImageFormatForQ;
   public String cameraPath;
   public String cameraVideoFormat;
   public String cameraVideoFormatForQ;
   public int chooseMode;
   public String defaultAlbumName;
   public long filterMaxFileSize;
   public long filterMinFileSize;
   public int filterVideoMaxSecond;
   public int filterVideoMinSecond;
   public int imageSpanCount;
   public boolean isActivityResultBack;
   public boolean isAutoRotating;
   public boolean isAutoVideoPlay;
   public boolean isAutomaticTitleRecyclerTop;
   public boolean isBmp;
   public boolean isCameraAroundState;
   public boolean isCameraForegroundService;
   public boolean isCameraRotateImage;
   public boolean isCheckOriginalImage;
   public boolean isCompressEngine;
   public boolean isDirectReturnSingle;
   public boolean isDisplayCamera;
   public boolean isDisplayTimeAxis;
   public boolean isEmptyResultReturn;
   public boolean isEnablePreviewAudio;
   public boolean isEnablePreviewImage;
   public boolean isEnablePreviewVideo;
   public boolean isFastSlidingSelect;
   public boolean isFilterInvalidFile;
   public boolean isFilterSizeDuration;
   public boolean isGif;
   public boolean isHidePreviewDownload;
   public boolean isInjectLayoutResource;
   public boolean isLoaderDataEngine;
   public boolean isLoaderFactoryEngine;
   public boolean isLoopAutoPlay;
   public boolean isMaxSelectEnabledMask;
   public boolean isOnlyCamera;
   public boolean isOnlySandboxDir;
   public boolean isOpenClickSound;
   public boolean isOriginalControl;
   public boolean isPageStrategy;
   public boolean isPreviewFullScreenMode;
   public boolean isPreviewZoomEffect;
   public boolean isQuickCapture;
   public boolean isResultListenerBack;
   public boolean isSandboxFileEngine;
   public boolean isSelectZoomAnim;
   public boolean isSyncCover;
   public boolean isWebp;
   public boolean isWithVideoImage;
   public int language;
   public int maxSelectNum;
   public int maxVideoSelectNum;
   public int minAudioSelectNum;
   public int minSelectNum;
   public int minVideoSelectNum;
   public int ofAllCameraType;
   public String originalPath;
   public String outPutAudioDir;
   public String outPutAudioFileName;
   public String outPutCameraDir;
   public String outPutCameraImageFileName;
   public String outPutCameraVideoFileName;
   public int pageSize;
   public List<String> queryOnlyList;
   public int recordVideoMaxSecond;
   public int recordVideoMinSecond;
   public int requestedOrientation;
   public String sandboxDir;
   public int selectMaxDurationSecond;
   public long selectMaxFileSize;
   public int selectMinDurationSecond;
   public long selectMinFileSize;
   public int selectionMode;
   public List<String> skipCropList;
   public String sortOrder;
   public int videoQuality;

   public PictureSelectionConfig() {
   }

   protected PictureSelectionConfig(Parcel var1) {
      this.chooseMode = var1.readInt();
      byte var2 = var1.readByte();
      boolean var4 = true;
      boolean var3;
      if (var2 != 0) {
         var3 = true;
      } else {
         var3 = false;
      }

      this.isOnlyCamera = var3;
      if (var1.readByte() != 0) {
         var3 = true;
      } else {
         var3 = false;
      }

      this.isDirectReturnSingle = var3;
      this.cameraImageFormat = var1.readString();
      this.cameraVideoFormat = var1.readString();
      this.cameraImageFormatForQ = var1.readString();
      this.cameraVideoFormatForQ = var1.readString();
      this.requestedOrientation = var1.readInt();
      if (var1.readByte() != 0) {
         var3 = true;
      } else {
         var3 = false;
      }

      this.isCameraAroundState = var3;
      this.selectionMode = var1.readInt();
      this.maxSelectNum = var1.readInt();
      this.minSelectNum = var1.readInt();
      this.maxVideoSelectNum = var1.readInt();
      this.minVideoSelectNum = var1.readInt();
      this.minAudioSelectNum = var1.readInt();
      this.videoQuality = var1.readInt();
      this.filterVideoMaxSecond = var1.readInt();
      this.filterVideoMinSecond = var1.readInt();
      this.selectMaxDurationSecond = var1.readInt();
      this.selectMinDurationSecond = var1.readInt();
      this.recordVideoMaxSecond = var1.readInt();
      this.recordVideoMinSecond = var1.readInt();
      this.imageSpanCount = var1.readInt();
      this.filterMaxFileSize = var1.readLong();
      this.filterMinFileSize = var1.readLong();
      this.selectMaxFileSize = var1.readLong();
      this.selectMinFileSize = var1.readLong();
      this.language = var1.readInt();
      if (var1.readByte() != 0) {
         var3 = true;
      } else {
         var3 = false;
      }

      this.isDisplayCamera = var3;
      if (var1.readByte() != 0) {
         var3 = true;
      } else {
         var3 = false;
      }

      this.isGif = var3;
      if (var1.readByte() != 0) {
         var3 = true;
      } else {
         var3 = false;
      }

      this.isWebp = var3;
      if (var1.readByte() != 0) {
         var3 = true;
      } else {
         var3 = false;
      }

      this.isBmp = var3;
      if (var1.readByte() != 0) {
         var3 = true;
      } else {
         var3 = false;
      }

      this.isEnablePreviewImage = var3;
      if (var1.readByte() != 0) {
         var3 = true;
      } else {
         var3 = false;
      }

      this.isEnablePreviewVideo = var3;
      if (var1.readByte() != 0) {
         var3 = true;
      } else {
         var3 = false;
      }

      this.isEnablePreviewAudio = var3;
      if (var1.readByte() != 0) {
         var3 = true;
      } else {
         var3 = false;
      }

      this.isPreviewFullScreenMode = var3;
      if (var1.readByte() != 0) {
         var3 = true;
      } else {
         var3 = false;
      }

      this.isPreviewZoomEffect = var3;
      if (var1.readByte() != 0) {
         var3 = true;
      } else {
         var3 = false;
      }

      this.isOpenClickSound = var3;
      if (var1.readByte() != 0) {
         var3 = true;
      } else {
         var3 = false;
      }

      this.isEmptyResultReturn = var3;
      if (var1.readByte() != 0) {
         var3 = true;
      } else {
         var3 = false;
      }

      this.isHidePreviewDownload = var3;
      if (var1.readByte() != 0) {
         var3 = true;
      } else {
         var3 = false;
      }

      this.isWithVideoImage = var3;
      this.queryOnlyList = var1.createStringArrayList();
      this.skipCropList = var1.createStringArrayList();
      if (var1.readByte() != 0) {
         var3 = true;
      } else {
         var3 = false;
      }

      this.isCheckOriginalImage = var3;
      this.outPutCameraImageFileName = var1.readString();
      this.outPutCameraVideoFileName = var1.readString();
      this.outPutAudioFileName = var1.readString();
      this.outPutCameraDir = var1.readString();
      this.outPutAudioDir = var1.readString();
      this.sandboxDir = var1.readString();
      this.originalPath = var1.readString();
      this.cameraPath = var1.readString();
      this.sortOrder = var1.readString();
      this.defaultAlbumName = var1.readString();
      this.pageSize = var1.readInt();
      if (var1.readByte() != 0) {
         var3 = true;
      } else {
         var3 = false;
      }

      this.isPageStrategy = var3;
      if (var1.readByte() != 0) {
         var3 = true;
      } else {
         var3 = false;
      }

      this.isFilterInvalidFile = var3;
      if (var1.readByte() != 0) {
         var3 = true;
      } else {
         var3 = false;
      }

      this.isMaxSelectEnabledMask = var3;
      this.animationMode = var1.readInt();
      if (var1.readByte() != 0) {
         var3 = true;
      } else {
         var3 = false;
      }

      this.isAutomaticTitleRecyclerTop = var3;
      if (var1.readByte() != 0) {
         var3 = true;
      } else {
         var3 = false;
      }

      this.isQuickCapture = var3;
      if (var1.readByte() != 0) {
         var3 = true;
      } else {
         var3 = false;
      }

      this.isCameraRotateImage = var3;
      if (var1.readByte() != 0) {
         var3 = true;
      } else {
         var3 = false;
      }

      this.isAutoRotating = var3;
      if (var1.readByte() != 0) {
         var3 = true;
      } else {
         var3 = false;
      }

      this.isSyncCover = var3;
      this.ofAllCameraType = var1.readInt();
      if (var1.readByte() != 0) {
         var3 = true;
      } else {
         var3 = false;
      }

      this.isOnlySandboxDir = var3;
      if (var1.readByte() != 0) {
         var3 = true;
      } else {
         var3 = false;
      }

      this.isCameraForegroundService = var3;
      if (var1.readByte() != 0) {
         var3 = true;
      } else {
         var3 = false;
      }

      this.isResultListenerBack = var3;
      if (var1.readByte() != 0) {
         var3 = true;
      } else {
         var3 = false;
      }

      this.isInjectLayoutResource = var3;
      if (var1.readByte() != 0) {
         var3 = true;
      } else {
         var3 = false;
      }

      this.isActivityResultBack = var3;
      if (var1.readByte() != 0) {
         var3 = true;
      } else {
         var3 = false;
      }

      this.isCompressEngine = var3;
      if (var1.readByte() != 0) {
         var3 = true;
      } else {
         var3 = false;
      }

      this.isLoaderDataEngine = var3;
      if (var1.readByte() != 0) {
         var3 = true;
      } else {
         var3 = false;
      }

      this.isLoaderFactoryEngine = var3;
      if (var1.readByte() != 0) {
         var3 = true;
      } else {
         var3 = false;
      }

      this.isSandboxFileEngine = var3;
      if (var1.readByte() != 0) {
         var3 = true;
      } else {
         var3 = false;
      }

      this.isOriginalControl = var3;
      if (var1.readByte() != 0) {
         var3 = true;
      } else {
         var3 = false;
      }

      this.isDisplayTimeAxis = var3;
      if (var1.readByte() != 0) {
         var3 = true;
      } else {
         var3 = false;
      }

      this.isFastSlidingSelect = var3;
      if (var1.readByte() != 0) {
         var3 = true;
      } else {
         var3 = false;
      }

      this.isSelectZoomAnim = var3;
      if (var1.readByte() != 0) {
         var3 = true;
      } else {
         var3 = false;
      }

      this.isAutoVideoPlay = var3;
      if (var1.readByte() != 0) {
         var3 = true;
      } else {
         var3 = false;
      }

      this.isLoopAutoPlay = var3;
      if (var1.readByte() != 0) {
         var3 = var4;
      } else {
         var3 = false;
      }

      this.isFilterSizeDuration = var3;
   }

   public static void destroy() {
      imageEngine = null;
      compressEngine = null;
      compressFileEngine = null;
      cropEngine = null;
      cropFileEngine = null;
      sandboxFileEngine = null;
      uriToFileTransformEngine = null;
      loaderDataEngine = null;
      onResultCallListener = null;
      onCameraInterceptListener = null;
      onExternalPreviewEventListener = null;
      onEditMediaEventListener = null;
      onPermissionsEventListener = null;
      onLayoutResourceListener = null;
      onPreviewInterceptListener = null;
      onSelectLimitTipsListener = null;
      onSelectFilterListener = null;
      onPermissionDescriptionListener = null;
      onPermissionDeniedListener = null;
      onRecordAudioListener = null;
      onQueryFilterListener = null;
      onBitmapWatermarkListener = null;
      onVideoThumbnailEventListener = null;
      viewLifecycle = null;
      loaderFactory = null;
      PictureThreadUtils.cancel(PictureThreadUtils.getIoPool());
      SelectedManager.clearSelectResult();
      BuildRecycleItemViewParams.clear();
      SelectedManager.setCurrentLocalMediaFolder(null);
   }

   public static PictureSelectionConfig getCleanInstance() {
      PictureSelectionConfig var0 = getInstance();
      var0.initDefaultValue();
      return var0;
   }

   public static PictureSelectionConfig getInstance() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 00: getstatic com/luck/picture/lib/config/PictureSelectionConfig.mInstance Lcom/luck/picture/lib/config/PictureSelectionConfig;
      // 03: ifnonnull 2d
      // 06: ldc com/luck/picture/lib/config/PictureSelectionConfig
      // 08: astore 0
      // 09: aload 0
      // 0a: monitorenter
      // 0b: getstatic com/luck/picture/lib/config/PictureSelectionConfig.mInstance Lcom/luck/picture/lib/config/PictureSelectionConfig;
      // 0e: ifnonnull 23
      // 11: new com/luck/picture/lib/config/PictureSelectionConfig
      // 14: astore 1
      // 15: aload 1
      // 16: invokespecial com/luck/picture/lib/config/PictureSelectionConfig.<init> ()V
      // 19: aload 1
      // 1a: putstatic com/luck/picture/lib/config/PictureSelectionConfig.mInstance Lcom/luck/picture/lib/config/PictureSelectionConfig;
      // 1d: getstatic com/luck/picture/lib/config/PictureSelectionConfig.mInstance Lcom/luck/picture/lib/config/PictureSelectionConfig;
      // 20: invokespecial com/luck/picture/lib/config/PictureSelectionConfig.initDefaultValue ()V
      // 23: aload 0
      // 24: monitorexit
      // 25: goto 2d
      // 28: astore 1
      // 29: aload 0
      // 2a: monitorexit
      // 2b: aload 1
      // 2c: athrow
      // 2d: getstatic com/luck/picture/lib/config/PictureSelectionConfig.mInstance Lcom/luck/picture/lib/config/PictureSelectionConfig;
      // 30: areturn
   }

   private void initDefaultValue() {
      this.chooseMode = SelectMimeType.ofImage();
      this.isOnlyCamera = false;
      this.selectionMode = 2;
      selectorStyle = new PictureSelectorStyle();
      this.maxSelectNum = 9;
      this.minSelectNum = 0;
      this.maxVideoSelectNum = 1;
      this.minVideoSelectNum = 0;
      this.minAudioSelectNum = 0;
      this.videoQuality = 1;
      this.language = -2;
      this.filterVideoMaxSecond = 0;
      this.filterVideoMinSecond = 0;
      this.selectMaxDurationSecond = 0;
      this.selectMinDurationSecond = 0;
      this.filterMaxFileSize = 0L;
      this.filterMinFileSize = 0L;
      this.selectMaxFileSize = 0L;
      this.selectMinFileSize = 0L;
      this.recordVideoMaxSecond = 60;
      this.recordVideoMinSecond = 0;
      this.imageSpanCount = 4;
      this.isCameraAroundState = false;
      this.isWithVideoImage = false;
      this.isDisplayCamera = true;
      this.isGif = false;
      this.isWebp = true;
      this.isBmp = true;
      this.isCheckOriginalImage = false;
      this.isDirectReturnSingle = false;
      this.isEnablePreviewImage = true;
      this.isEnablePreviewVideo = true;
      this.isEnablePreviewAudio = true;
      this.isHidePreviewDownload = false;
      this.isOpenClickSound = false;
      this.isEmptyResultReturn = false;
      this.cameraImageFormat = ".jpeg";
      this.cameraVideoFormat = ".mp4";
      this.cameraImageFormatForQ = "image/jpeg";
      this.cameraVideoFormatForQ = "video/mp4";
      this.outPutCameraImageFileName = "";
      this.outPutCameraVideoFileName = "";
      this.outPutAudioFileName = "";
      this.queryOnlyList = new ArrayList<>();
      this.outPutCameraDir = "";
      this.outPutAudioDir = "";
      this.sandboxDir = "";
      this.originalPath = "";
      this.cameraPath = "";
      this.pageSize = 60;
      this.isPageStrategy = true;
      this.isFilterInvalidFile = false;
      this.isMaxSelectEnabledMask = false;
      this.animationMode = -1;
      this.isAutomaticTitleRecyclerTop = true;
      this.isQuickCapture = true;
      this.isCameraRotateImage = true;
      this.isAutoRotating = true;
      this.isSyncCover = SdkVersionUtils.isQ() ^ true;
      this.ofAllCameraType = SelectMimeType.ofAll();
      this.isOnlySandboxDir = false;
      this.requestedOrientation = -1;
      this.isCameraForegroundService = false;
      this.isResultListenerBack = true;
      this.isActivityResultBack = false;
      this.isCompressEngine = false;
      this.isLoaderDataEngine = false;
      this.isLoaderFactoryEngine = false;
      this.isSandboxFileEngine = false;
      this.isPreviewFullScreenMode = true;
      boolean var1;
      if (this.chooseMode != SelectMimeType.ofAudio()) {
         var1 = true;
      } else {
         var1 = false;
      }

      this.isPreviewZoomEffect = var1;
      this.isOriginalControl = false;
      this.isInjectLayoutResource = false;
      this.isDisplayTimeAxis = true;
      this.isFastSlidingSelect = false;
      this.skipCropList = new ArrayList<>();
      this.sortOrder = "";
      this.isSelectZoomAnim = true;
      this.defaultAlbumName = "";
      this.isAutoVideoPlay = false;
      this.isLoopAutoPlay = false;
      this.isFilterSizeDuration = true;
   }

   public int describeContents() {
      return 0;
   }

   public void writeToParcel(Parcel var1, int var2) {
      var1.writeInt(this.chooseMode);
      var1.writeByte((byte)this.isOnlyCamera);
      var1.writeByte((byte)this.isDirectReturnSingle);
      var1.writeString(this.cameraImageFormat);
      var1.writeString(this.cameraVideoFormat);
      var1.writeString(this.cameraImageFormatForQ);
      var1.writeString(this.cameraVideoFormatForQ);
      var1.writeInt(this.requestedOrientation);
      var1.writeByte((byte)this.isCameraAroundState);
      var1.writeInt(this.selectionMode);
      var1.writeInt(this.maxSelectNum);
      var1.writeInt(this.minSelectNum);
      var1.writeInt(this.maxVideoSelectNum);
      var1.writeInt(this.minVideoSelectNum);
      var1.writeInt(this.minAudioSelectNum);
      var1.writeInt(this.videoQuality);
      var1.writeInt(this.filterVideoMaxSecond);
      var1.writeInt(this.filterVideoMinSecond);
      var1.writeInt(this.selectMaxDurationSecond);
      var1.writeInt(this.selectMinDurationSecond);
      var1.writeInt(this.recordVideoMaxSecond);
      var1.writeInt(this.recordVideoMinSecond);
      var1.writeInt(this.imageSpanCount);
      var1.writeLong(this.filterMaxFileSize);
      var1.writeLong(this.filterMinFileSize);
      var1.writeLong(this.selectMaxFileSize);
      var1.writeLong(this.selectMinFileSize);
      var1.writeInt(this.language);
      var1.writeByte((byte)this.isDisplayCamera);
      var1.writeByte((byte)this.isGif);
      var1.writeByte((byte)this.isWebp);
      var1.writeByte((byte)this.isBmp);
      var1.writeByte((byte)this.isEnablePreviewImage);
      var1.writeByte((byte)this.isEnablePreviewVideo);
      var1.writeByte((byte)this.isEnablePreviewAudio);
      var1.writeByte((byte)this.isPreviewFullScreenMode);
      var1.writeByte((byte)this.isPreviewZoomEffect);
      var1.writeByte((byte)this.isOpenClickSound);
      var1.writeByte((byte)this.isEmptyResultReturn);
      var1.writeByte((byte)this.isHidePreviewDownload);
      var1.writeByte((byte)this.isWithVideoImage);
      var1.writeStringList(this.queryOnlyList);
      var1.writeStringList(this.skipCropList);
      var1.writeByte((byte)this.isCheckOriginalImage);
      var1.writeString(this.outPutCameraImageFileName);
      var1.writeString(this.outPutCameraVideoFileName);
      var1.writeString(this.outPutAudioFileName);
      var1.writeString(this.outPutCameraDir);
      var1.writeString(this.outPutAudioDir);
      var1.writeString(this.sandboxDir);
      var1.writeString(this.originalPath);
      var1.writeString(this.cameraPath);
      var1.writeString(this.sortOrder);
      var1.writeString(this.defaultAlbumName);
      var1.writeInt(this.pageSize);
      var1.writeByte((byte)this.isPageStrategy);
      var1.writeByte((byte)this.isFilterInvalidFile);
      var1.writeByte((byte)this.isMaxSelectEnabledMask);
      var1.writeInt(this.animationMode);
      var1.writeByte((byte)this.isAutomaticTitleRecyclerTop);
      var1.writeByte((byte)this.isQuickCapture);
      var1.writeByte((byte)this.isCameraRotateImage);
      var1.writeByte((byte)this.isAutoRotating);
      var1.writeByte((byte)this.isSyncCover);
      var1.writeInt(this.ofAllCameraType);
      var1.writeByte((byte)this.isOnlySandboxDir);
      var1.writeByte((byte)this.isCameraForegroundService);
      var1.writeByte((byte)this.isResultListenerBack);
      var1.writeByte((byte)this.isInjectLayoutResource);
      var1.writeByte((byte)this.isActivityResultBack);
      var1.writeByte((byte)this.isCompressEngine);
      var1.writeByte((byte)this.isLoaderDataEngine);
      var1.writeByte((byte)this.isLoaderFactoryEngine);
      var1.writeByte((byte)this.isSandboxFileEngine);
      var1.writeByte((byte)this.isOriginalControl);
      var1.writeByte((byte)this.isDisplayTimeAxis);
      var1.writeByte((byte)this.isFastSlidingSelect);
      var1.writeByte((byte)this.isSelectZoomAnim);
      var1.writeByte((byte)this.isAutoVideoPlay);
      var1.writeByte((byte)this.isLoopAutoPlay);
      var1.writeByte((byte)this.isFilterSizeDuration);
   }
}
