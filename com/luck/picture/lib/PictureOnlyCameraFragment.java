package com.luck.picture.lib;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import com.luck.picture.lib.basic.PictureCommonFragment;
import com.luck.picture.lib.config.PictureSelectionConfig;
import com.luck.picture.lib.entity.LocalMedia;
import com.luck.picture.lib.permissions.PermissionChecker;
import com.luck.picture.lib.permissions.PermissionConfig;
import com.luck.picture.lib.permissions.PermissionResultCallback;
import com.luck.picture.lib.utils.SdkVersionUtils;
import com.luck.picture.lib.utils.ToastUtils;

public class PictureOnlyCameraFragment extends PictureCommonFragment {
   public static final String TAG = "PictureOnlyCameraFragment";

   public static PictureOnlyCameraFragment newInstance() {
      return new PictureOnlyCameraFragment();
   }

   @Override
   public void dispatchCameraMediaResult(LocalMedia var1) {
      if (this.confirmSelect(var1, false) == 0) {
         this.dispatchTransformResult();
      } else {
         this.onKeyBackFragmentFinish();
      }
   }

   @Override
   public String getFragmentTag() {
      return TAG;
   }

   @Override
   public int getResourceId() {
      return R.layout.ps_empty;
   }

   @Override
   public void handlePermissionSettingResult(String[] var1) {
      this.onPermissionExplainEvent(false, null);
      boolean var2;
      if (PictureSelectionConfig.onPermissionsEventListener != null) {
         var2 = PictureSelectionConfig.onPermissionsEventListener.hasPermissions(this, var1);
      } else {
         var2 = PermissionChecker.isCheckCamera(this.getContext());
         if (!SdkVersionUtils.isQ()) {
            var2 = PermissionChecker.isCheckWriteStorage(this.getContext());
         }
      }

      if (var2) {
         this.openSelectedCamera();
      } else {
         if (!PermissionChecker.isCheckCamera(this.getContext())) {
            ToastUtils.showToast(this.getContext(), this.getString(R.string.ps_camera));
         } else if (!PermissionChecker.isCheckWriteStorage(this.getContext())) {
            ToastUtils.showToast(this.getContext(), this.getString(R.string.ps_jurisdiction));
         }

         this.onKeyBackFragmentFinish();
      }
   }

   @Override
   public void onActivityResult(int var1, int var2, Intent var3) {
      super.onActivityResult(var1, var2, var3);
      if (var2 == 0) {
         this.onKeyBackFragmentFinish();
      }
   }

   @Override
   public void onViewCreated(View var1, Bundle var2) {
      super.onViewCreated(var1, var2);
      if (var2 == null) {
         if (SdkVersionUtils.isQ()) {
            this.openSelectedCamera();
         } else {
            PermissionChecker.getInstance().requestPermissions(this, PermissionConfig.WRITE_EXTERNAL_STORAGE, new PermissionResultCallback(this) {
               final PictureOnlyCameraFragment this$0;

               {
                  this.this$0 = var1;
               }

               @Override
               public void onDenied() {
                  this.this$0.handlePermissionDenied(PermissionConfig.WRITE_EXTERNAL_STORAGE);
               }

               @Override
               public void onGranted() {
                  this.this$0.openSelectedCamera();
               }
            });
         }
      }
   }
}
