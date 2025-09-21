package com.luck.picture.lib;

import android.content.ClipData;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore.Video.Media;
import android.text.TextUtils;
import android.view.View;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContract;
import com.luck.picture.lib.basic.PictureCommonFragment;
import com.luck.picture.lib.config.PictureSelectionConfig;
import com.luck.picture.lib.config.SelectMimeType;
import com.luck.picture.lib.entity.LocalMedia;
import com.luck.picture.lib.interfaces.OnRequestPermissionListener;
import com.luck.picture.lib.manager.SelectedManager;
import com.luck.picture.lib.permissions.PermissionChecker;
import com.luck.picture.lib.permissions.PermissionConfig;
import com.luck.picture.lib.permissions.PermissionResultCallback;
import com.luck.picture.lib.utils.SdkVersionUtils;
import com.luck.picture.lib.utils.ToastUtils;
import java.util.ArrayList;
import java.util.List;

public class PictureSelectorSystemFragment extends PictureCommonFragment {
   public static final String TAG = "PictureSelectorSystemFragment";
   private ActivityResultLauncher<String> mContentLauncher;
   private ActivityResultLauncher<String> mContentsLauncher;
   private ActivityResultLauncher<String> mDocMultipleLauncher;
   private ActivityResultLauncher<String> mDocSingleLauncher;

   private void createContent() {
      this.mContentLauncher = this.registerForActivityResult(new ActivityResultContract<String, Uri>(this) {
         final PictureSelectorSystemFragment this$0;

         {
            this.this$0 = var1;
         }

         public Intent createIntent(Context var1, String var2) {
            Intent var3;
            if (TextUtils.equals("video/*", var2)) {
               var3 = new Intent("android.intent.action.PICK", Media.EXTERNAL_CONTENT_URI);
            } else if (TextUtils.equals("audio/*", var2)) {
               var3 = new Intent("android.intent.action.PICK", android.provider.MediaStore.Audio.Media.EXTERNAL_CONTENT_URI);
            } else {
               var3 = new Intent("android.intent.action.PICK", android.provider.MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
            }

            return var3;
         }

         public Uri parseResult(int var1, Intent var2) {
            return var2 == null ? null : var2.getData();
         }
      }, new ActivityResultCallback<Uri>(this) {
         final PictureSelectorSystemFragment this$0;

         {
            this.this$0 = var1;
         }

         public void onActivityResult(Uri var1) {
            if (var1 == null) {
               this.this$0.onKeyBackFragmentFinish();
            } else {
               LocalMedia var2 = this.this$0.buildLocalMedia(var1.toString());
               String var3;
               if (SdkVersionUtils.isQ()) {
                  var3 = var2.getPath();
               } else {
                  var3 = var2.getRealPath();
               }

               var2.setPath(var3);
               if (this.this$0.confirmSelect(var2, false) == 0) {
                  this.this$0.dispatchTransformResult();
               } else {
                  this.this$0.onKeyBackFragmentFinish();
               }
            }
         }
      });
   }

   private void createMultipleContents() {
      this.mContentsLauncher = this.registerForActivityResult(new ActivityResultContract<String, List<Uri>>(this) {
         final PictureSelectorSystemFragment this$0;

         {
            this.this$0 = var1;
         }

         public Intent createIntent(Context var1, String var2) {
            Intent var3;
            if (TextUtils.equals("video/*", var2)) {
               var3 = new Intent("android.intent.action.PICK", Media.EXTERNAL_CONTENT_URI);
            } else if (TextUtils.equals("audio/*", var2)) {
               var3 = new Intent("android.intent.action.PICK", android.provider.MediaStore.Audio.Media.EXTERNAL_CONTENT_URI);
            } else {
               var3 = new Intent("android.intent.action.PICK", android.provider.MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
            }

            var3.putExtra("android.intent.extra.ALLOW_MULTIPLE", true);
            return var3;
         }

         public List<Uri> parseResult(int var1, Intent var2) {
            ArrayList var4 = new ArrayList();
            if (var2 == null) {
               return var4;
            } else {
               if (var2.getClipData() != null) {
                  ClipData var6 = var2.getClipData();
                  int var3 = var6.getItemCount();

                  for (int var5 = 0; var5 < var3; var5++) {
                     var4.add(var6.getItemAt(var5).getUri());
                  }
               } else if (var2.getData() != null) {
                  var4.add(var2.getData());
               }

               return var4;
            }
         }
      }, new ActivityResultCallback<List<Uri>>(this) {
         final PictureSelectorSystemFragment this$0;

         {
            this.this$0 = var1;
         }

         public void onActivityResult(List<Uri> var1) {
            if (var1 != null && var1.size() != 0) {
               for (int var2 = 0; var2 < var1.size(); var2++) {
                  LocalMedia var4 = this.this$0.buildLocalMedia(((Uri)var1.get(var2)).toString());
                  String var3;
                  if (SdkVersionUtils.isQ()) {
                     var3 = var4.getPath();
                  } else {
                     var3 = var4.getRealPath();
                  }

                  var4.setPath(var3);
                  SelectedManager.addSelectResult(var4);
               }

               this.this$0.dispatchTransformResult();
            } else {
               this.this$0.onKeyBackFragmentFinish();
            }
         }
      });
   }

   private void createMultipleDocuments() {
      this.mDocMultipleLauncher = this.registerForActivityResult(new ActivityResultContract<String, List<Uri>>(this) {
         final PictureSelectorSystemFragment this$0;

         {
            this.this$0 = var1;
         }

         public Intent createIntent(Context var1, String var2) {
            Intent var3 = new Intent("android.intent.action.PICK");
            var3.putExtra("android.intent.extra.ALLOW_MULTIPLE", true);
            var3.setType(var2);
            return var3;
         }

         public List<Uri> parseResult(int var1, Intent var2) {
            ArrayList var4 = new ArrayList();
            if (var2 == null) {
               return var4;
            } else {
               if (var2.getClipData() != null) {
                  ClipData var6 = var2.getClipData();
                  int var3 = var6.getItemCount();

                  for (int var5 = 0; var5 < var3; var5++) {
                     var4.add(var6.getItemAt(var5).getUri());
                  }
               } else if (var2.getData() != null) {
                  var4.add(var2.getData());
               }

               return var4;
            }
         }
      }, new ActivityResultCallback<List<Uri>>(this) {
         final PictureSelectorSystemFragment this$0;

         {
            this.this$0 = var1;
         }

         public void onActivityResult(List<Uri> var1) {
            if (var1 != null && var1.size() != 0) {
               for (int var2 = 0; var2 < var1.size(); var2++) {
                  LocalMedia var4 = this.this$0.buildLocalMedia(((Uri)var1.get(var2)).toString());
                  String var3;
                  if (SdkVersionUtils.isQ()) {
                     var3 = var4.getPath();
                  } else {
                     var3 = var4.getRealPath();
                  }

                  var4.setPath(var3);
                  SelectedManager.addSelectResult(var4);
               }

               this.this$0.dispatchTransformResult();
            } else {
               this.this$0.onKeyBackFragmentFinish();
            }
         }
      });
   }

   private void createSingleDocuments() {
      this.mDocSingleLauncher = this.registerForActivityResult(new ActivityResultContract<String, Uri>(this) {
         final PictureSelectorSystemFragment this$0;

         {
            this.this$0 = var1;
         }

         public Intent createIntent(Context var1, String var2) {
            Intent var3 = new Intent("android.intent.action.PICK");
            var3.setType(var2);
            return var3;
         }

         public Uri parseResult(int var1, Intent var2) {
            return var2 == null ? null : var2.getData();
         }
      }, new ActivityResultCallback<Uri>(this) {
         final PictureSelectorSystemFragment this$0;

         {
            this.this$0 = var1;
         }

         public void onActivityResult(Uri var1) {
            if (var1 == null) {
               this.this$0.onKeyBackFragmentFinish();
            } else {
               LocalMedia var2 = this.this$0.buildLocalMedia(var1.toString());
               String var3;
               if (SdkVersionUtils.isQ()) {
                  var3 = var2.getPath();
               } else {
                  var3 = var2.getRealPath();
               }

               var2.setPath(var3);
               if (this.this$0.confirmSelect(var2, false) == 0) {
                  this.this$0.dispatchTransformResult();
               } else {
                  this.this$0.onKeyBackFragmentFinish();
               }
            }
         }
      });
   }

   private void createSystemContracts() {
      if (this.config.selectionMode == 1) {
         if (this.config.chooseMode == SelectMimeType.ofAll()) {
            this.createSingleDocuments();
         } else {
            this.createContent();
         }
      } else if (this.config.chooseMode == SelectMimeType.ofAll()) {
         this.createMultipleDocuments();
      } else {
         this.createMultipleContents();
      }
   }

   private String getInput() {
      if (this.config.chooseMode == SelectMimeType.ofVideo()) {
         return "video/*";
      } else {
         return this.config.chooseMode == SelectMimeType.ofAudio() ? "audio/*" : "image/*";
      }
   }

   public static PictureSelectorSystemFragment newInstance() {
      return new PictureSelectorSystemFragment();
   }

   private void openSystemAlbum() {
      this.onPermissionExplainEvent(false, null);
      if (this.config.selectionMode == 1) {
         if (this.config.chooseMode == SelectMimeType.ofAll()) {
            this.mDocSingleLauncher.launch("image/*,video/*");
         } else {
            this.mContentLauncher.launch(this.getInput());
         }
      } else if (this.config.chooseMode == SelectMimeType.ofAll()) {
         this.mDocMultipleLauncher.launch("image/*,video/*");
      } else {
         this.mContentsLauncher.launch(this.getInput());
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
         var2 = PermissionChecker.isCheckReadStorage(this.getContext());
      }

      if (var2) {
         this.openSystemAlbum();
      } else {
         ToastUtils.showToast(this.getContext(), this.getString(R.string.ps_jurisdiction));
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
   public void onApplyPermissionsEvent(int var1, String[] var2) {
      if (var1 == -2) {
         PictureSelectionConfig.onPermissionsEventListener
            .requestPermission(this, PermissionConfig.READ_WRITE_EXTERNAL_STORAGE, new OnRequestPermissionListener(this) {
               final PictureSelectorSystemFragment this$0;

               {
                  this.this$0 = var1;
               }

               @Override
               public void onCall(String[] var1, boolean var2) {
                  if (var2) {
                     this.this$0.openSystemAlbum();
                  } else {
                     this.this$0.handlePermissionDenied(var1);
                  }
               }
            });
      }
   }

   @Override
   public void onDestroy() {
      super.onDestroy();
      ActivityResultLauncher var1 = this.mDocMultipleLauncher;
      if (var1 != null) {
         var1.unregister();
      }

      var1 = this.mDocSingleLauncher;
      if (var1 != null) {
         var1.unregister();
      }

      var1 = this.mContentsLauncher;
      if (var1 != null) {
         var1.unregister();
      }

      var1 = this.mContentLauncher;
      if (var1 != null) {
         var1.unregister();
      }
   }

   @Override
   public void onViewCreated(View var1, Bundle var2) {
      super.onViewCreated(var1, var2);
      this.createSystemContracts();
      if (PermissionChecker.isCheckReadStorage(this.getContext())) {
         this.openSystemAlbum();
      } else {
         this.onPermissionExplainEvent(true, PermissionConfig.READ_WRITE_EXTERNAL_STORAGE);
         if (PictureSelectionConfig.onPermissionsEventListener != null) {
            this.onApplyPermissionsEvent(-2, PermissionConfig.READ_WRITE_EXTERNAL_STORAGE);
         } else {
            PermissionChecker.getInstance().requestPermissions(this, PermissionConfig.READ_WRITE_EXTERNAL_STORAGE, new PermissionResultCallback(this) {
               final PictureSelectorSystemFragment this$0;

               {
                  this.this$0 = var1;
               }

               @Override
               public void onDenied() {
                  this.this$0.handlePermissionDenied(PermissionConfig.READ_WRITE_EXTERNAL_STORAGE);
               }

               @Override
               public void onGranted() {
                  this.this$0.openSystemAlbum();
               }
            });
         }
      }
   }
}
