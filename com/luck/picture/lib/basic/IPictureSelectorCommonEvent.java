package com.luck.picture.lib.basic;

import android.content.Intent;
import android.os.Bundle;
import com.luck.picture.lib.entity.LocalMedia;
import java.util.ArrayList;

public interface IPictureSelectorCommonEvent {
   boolean checkAddBitmapWatermark();

   boolean checkCompressValidity();

   boolean checkCropValidity();

   @Deprecated
   boolean checkOldCompressValidity();

   @Deprecated
   boolean checkOldCropValidity();

   @Deprecated
   boolean checkOldTransformSandboxFile();

   boolean checkOnlyMimeTypeValidity(boolean var1, String var2, String var3, long var4, long var6);

   boolean checkTransformSandboxFile();

   boolean checkVideoThumbnail();

   boolean checkWithMimeTypeValidity(boolean var1, String var2, int var3, long var4, long var6);

   int confirmSelect(LocalMedia var1, boolean var2);

   void dismissLoading();

   void dispatchCameraMediaResult(LocalMedia var1);

   int getResourceId();

   void handlePermissionDenied(String[] var1);

   void handlePermissionSettingResult(String[] var1);

   void initAppLanguage();

   void onApplyPermissionsEvent(int var1, String[] var2);

   void onCheckOriginalChange();

   void onCompress(ArrayList<LocalMedia> var1);

   void onCreateLoader();

   void onCrop(ArrayList<LocalMedia> var1);

   void onEditMedia(Intent var1);

   void onEnterFragment();

   void onExitFragment();

   void onFixedSelectedChange(LocalMedia var1);

   void onFragmentResume();

   void onInterceptCameraEvent(int var1);

   void onKeyBackFragmentFinish();

   @Deprecated
   void onOldCompress(ArrayList<LocalMedia> var1);

   void onOldCrop(ArrayList<LocalMedia> var1);

   void onPermissionExplainEvent(boolean var1, String[] var2);

   void onRecreateEngine();

   void onResultEvent(ArrayList<LocalMedia> var1);

   void onSelectedChange(boolean var1, LocalMedia var2);

   void onSelectedOnlyCamera();

   void openImageCamera();

   void openSelectedCamera();

   void openSoundRecording();

   void openVideoCamera();

   void reStartSavedInstance(Bundle var1);

   void sendChangeSubSelectPositionEvent(boolean var1);

   void sendFixedSelectedChangeEvent(LocalMedia var1);

   void sendSelectedChangeEvent(boolean var1, LocalMedia var2);

   void sendSelectedOriginalChangeEvent();

   void showLoading();
}
