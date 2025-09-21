package com.luck.picture.lib.basic;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Configuration;
import android.media.SoundPool;
import android.net.Uri;
import android.os.Bundle;
import android.os.Environment;
import android.provider.DocumentsContract;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.View.OnKeyListener;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import androidx.fragment.app.Fragment;
import com.luck.picture.lib.R;
import com.luck.picture.lib.app.PictureAppMaster;
import com.luck.picture.lib.config.Crop;
import com.luck.picture.lib.config.PermissionEvent;
import com.luck.picture.lib.config.PictureMimeType;
import com.luck.picture.lib.config.PictureSelectionConfig;
import com.luck.picture.lib.config.SelectMimeType;
import com.luck.picture.lib.dialog.PhotoItemSelectedDialog;
import com.luck.picture.lib.dialog.PictureLoadingDialog;
import com.luck.picture.lib.dialog.RemindDialog;
import com.luck.picture.lib.engine.CropEngine;
import com.luck.picture.lib.engine.CropFileEngine;
import com.luck.picture.lib.engine.PictureSelectorEngine;
import com.luck.picture.lib.entity.LocalMedia;
import com.luck.picture.lib.entity.MediaExtraInfo;
import com.luck.picture.lib.immersive.ImmersiveManager;
import com.luck.picture.lib.interfaces.OnCallbackIndexListener;
import com.luck.picture.lib.interfaces.OnCallbackListener;
import com.luck.picture.lib.interfaces.OnItemClickListener;
import com.luck.picture.lib.interfaces.OnKeyValueResultCallbackListener;
import com.luck.picture.lib.interfaces.OnRequestPermissionListener;
import com.luck.picture.lib.interfaces.OnSelectFilterListener;
import com.luck.picture.lib.language.PictureLanguageUtils;
import com.luck.picture.lib.loader.IBridgeMediaLoader;
import com.luck.picture.lib.manager.SelectedManager;
import com.luck.picture.lib.permissions.PermissionChecker;
import com.luck.picture.lib.permissions.PermissionConfig;
import com.luck.picture.lib.permissions.PermissionResultCallback;
import com.luck.picture.lib.permissions.PermissionUtil;
import com.luck.picture.lib.service.ForegroundService;
import com.luck.picture.lib.style.PictureWindowAnimationStyle;
import com.luck.picture.lib.style.SelectMainStyle;
import com.luck.picture.lib.thread.PictureThreadUtils;
import com.luck.picture.lib.utils.ActivityCompatHelper;
import com.luck.picture.lib.utils.BitmapUtils;
import com.luck.picture.lib.utils.DateUtils;
import com.luck.picture.lib.utils.MediaStoreUtils;
import com.luck.picture.lib.utils.MediaUtils;
import com.luck.picture.lib.utils.PictureFileUtils;
import com.luck.picture.lib.utils.SdkVersionUtils;
import com.luck.picture.lib.utils.SpUtils;
import com.luck.picture.lib.utils.ToastUtils;
import com.luck.picture.lib.utils.ValueOf;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map.Entry;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONObject;

public abstract class PictureCommonFragment extends Fragment implements IPictureSelectorCommonEvent {
   public static final String TAG = "PictureCommonFragment";
   protected PictureSelectionConfig config;
   private long enterAnimDuration;
   protected IBridgePictureBehavior iBridgePictureBehavior;
   protected IBridgeMediaLoader mLoader;
   private PictureLoadingDialog mLoadingDialog;
   protected int mPage = 1;
   private PermissionResultCallback mPermissionResultCallback;
   private int soundID;
   private SoundPool soundPool;
   protected Dialog tipsDialog;

   private void addBitmapWatermark(ArrayList<LocalMedia> var1) {
      ConcurrentHashMap var3 = new ConcurrentHashMap();

      for (int var2 = 0; var2 < var1.size(); var2++) {
         LocalMedia var4 = (LocalMedia)var1.get(var2);
         if (!PictureMimeType.isHasAudio(var4.getMimeType())) {
            var3.put(var4.getAvailablePath(), var4);
         }
      }

      if (var3.size() == 0) {
         this.dispatchWatermarkResult(var1);
      } else {
         for (Entry var6 : var3.entrySet()) {
            String var7 = (String)var6.getKey();
            LocalMedia var8 = (LocalMedia)var6.getValue();
            PictureSelectionConfig.onBitmapWatermarkListener
               .onAddBitmapWatermark(this.getContext(), var7, var8.getMimeType(), new OnKeyValueResultCallbackListener(this, var1, var3) {
                  final PictureCommonFragment this$0;
                  final ConcurrentHashMap val$queue;
                  final ArrayList val$result;

                  {
                     this.this$0 = var1;
                     this.val$result = var2;
                     this.val$queue = var3;
                  }

                  @Override
                  public void onCallback(String var1, String var2) {
                     if (TextUtils.isEmpty(var1)) {
                        this.this$0.dispatchWatermarkResult(this.val$result);
                     } else {
                        LocalMedia var3 = (LocalMedia)this.val$queue.get(var1);
                        if (var3 != null) {
                           var3.setWatermarkPath(var2);
                           this.val$queue.remove(var1);
                        }

                        if (this.val$queue.size() == 0) {
                           this.this$0.dispatchWatermarkResult(this.val$result);
                        }
                     }
                  }
               });
         }
      }
   }

   private boolean checkCompleteSelectLimit() {
      if (this.config.selectionMode == 2 && !this.config.isOnlyCamera) {
         if (this.config.isWithVideoImage) {
            ArrayList var4 = SelectedManager.getSelectedResult();
            int var1 = 0;
            int var2 = 0;

            int var3;
            for (var3 = 0; var1 < var4.size(); var1++) {
               if (PictureMimeType.isHasVideo(((LocalMedia)var4.get(var1)).getMimeType())) {
                  var3++;
               } else {
                  var2++;
               }
            }

            if (this.config.minSelectNum > 0 && var2 < this.config.minSelectNum) {
               if (PictureSelectionConfig.onSelectLimitTipsListener.onSelectLimitTips(this.getContext(), this.config, 5)) {
                  return true;
               }

               this.showTipsDialog(this.getString(R.string.ps_min_img_num, new Object[]{String.valueOf(this.config.minSelectNum)}));
               return true;
            }

            if (this.config.minVideoSelectNum > 0 && var3 < this.config.minVideoSelectNum) {
               if (PictureSelectionConfig.onSelectLimitTipsListener.onSelectLimitTips(this.getContext(), this.config, 7)) {
                  return true;
               }

               this.showTipsDialog(this.getString(R.string.ps_min_video_num, new Object[]{String.valueOf(this.config.minVideoSelectNum)}));
               return true;
            }
         } else {
            String var5 = SelectedManager.getTopResultMimeType();
            if (PictureMimeType.isHasImage(var5) && this.config.minSelectNum > 0 && SelectedManager.getSelectCount() < this.config.minSelectNum) {
               if (PictureSelectionConfig.onSelectLimitTipsListener != null
                  && PictureSelectionConfig.onSelectLimitTipsListener.onSelectLimitTips(this.getContext(), this.config, 5)) {
                  return true;
               }

               this.showTipsDialog(this.getString(R.string.ps_min_img_num, new Object[]{String.valueOf(this.config.minSelectNum)}));
               return true;
            }

            if (PictureMimeType.isHasVideo(var5) && this.config.minVideoSelectNum > 0 && SelectedManager.getSelectCount() < this.config.minVideoSelectNum) {
               if (PictureSelectionConfig.onSelectLimitTipsListener != null
                  && PictureSelectionConfig.onSelectLimitTipsListener.onSelectLimitTips(this.getContext(), this.config, 7)) {
                  return true;
               }

               this.showTipsDialog(this.getString(R.string.ps_min_video_num, new Object[]{String.valueOf(this.config.minVideoSelectNum)}));
               return true;
            }

            if (PictureMimeType.isHasAudio(var5) && this.config.minAudioSelectNum > 0 && SelectedManager.getSelectCount() < this.config.minAudioSelectNum) {
               if (PictureSelectionConfig.onSelectLimitTipsListener != null
                  && PictureSelectionConfig.onSelectLimitTipsListener.onSelectLimitTips(this.getContext(), this.config, 12)) {
                  return true;
               }

               this.showTipsDialog(this.getString(R.string.ps_min_audio_num, new Object[]{String.valueOf(this.config.minAudioSelectNum)}));
               return true;
            }
         }
      }

      return false;
   }

   @Deprecated
   private void copyExternalPathToAppInDirFor29(ArrayList<LocalMedia> var1) {
      this.showLoading();
      PictureThreadUtils.executeByIo(
         new PictureThreadUtils.SimpleTask<ArrayList<LocalMedia>>(this, var1) {
            final PictureCommonFragment this$0;
            final ArrayList val$result;

            {
               this.this$0 = var1;
               this.val$result = var2;
            }

            public ArrayList<LocalMedia> doInBackground() {
               for (int var1 = 0; var1 < this.val$result.size(); var1++) {
                  LocalMedia var2 = (LocalMedia)this.val$result.get(var1);
                  PictureSelectionConfig.sandboxFileEngine
                     .onStartSandboxFileTransform(
                        this.this$0.getContext(), this.this$0.config.isCheckOriginalImage, var1, var2, new OnCallbackIndexListener<LocalMedia>(this) {
                           final <unrepresentable> this$1;

                           {
                              this.this$1 = var1;
                           }

                           public void onCall(LocalMedia var1, int var2) {
                              LocalMedia var3 = (LocalMedia)this.this$1.val$result.get(var2);
                              var3.setSandboxPath(var1.getSandboxPath());
                              if (this.this$1.this$0.config.isCheckOriginalImage) {
                                 var3.setOriginalPath(var1.getOriginalPath());
                                 var3.setOriginal(TextUtils.isEmpty(var1.getOriginalPath()) ^ true);
                              }
                           }
                        }
                     );
               }

               return this.val$result;
            }

            public void onSuccess(ArrayList<LocalMedia> var1) {
               PictureThreadUtils.cancel(this);
               this.this$0.dispatchUriToFileTransformResult(var1);
            }
         }
      );
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   private void copyOutputAudioToDir() {
      FileNotFoundException var10000;
      label52: {
         boolean var1;
         InputStream var3;
         try {
            if (TextUtils.isEmpty(this.config.outPutAudioDir) || !PictureMimeType.isContent(this.config.cameraPath)) {
               return;
            }

            var3 = PictureContentResolver.getContentResolverOpenInputStream(this.getContext(), Uri.parse(this.config.cameraPath));
            var1 = TextUtils.isEmpty(this.config.outPutAudioFileName);
         } catch (FileNotFoundException var8) {
            var10000 = var8;
            boolean var10001 = false;
            break label52;
         }

         String var2;
         if (var1) {
            var2 = "";
         } else {
            label43: {
               try {
                  if (this.config.isOnlyCamera) {
                     var2 = this.config.outPutAudioFileName;
                     break label43;
                  }
               } catch (FileNotFoundException var7) {
                  var10000 = var7;
                  boolean var12 = false;
                  break label52;
               }

               try {
                  StringBuilder var9 = new StringBuilder();
                  var9.append(System.currentTimeMillis());
                  var9.append("_");
                  var9.append(this.config.outPutAudioFileName);
                  var2 = var9.toString();
               } catch (FileNotFoundException var6) {
                  var10000 = var6;
                  boolean var13 = false;
                  break label52;
               }
            }
         }

         try {
            File var11 = PictureFileUtils.createCameraFile(this.getContext(), this.config.chooseMode, var2, "", this.config.outPutAudioDir);
            FileOutputStream var4 = new FileOutputStream(var11.getAbsolutePath());
            if (PictureFileUtils.writeFileFromIS(var3, var4)) {
               MediaUtils.deleteUri(this.getContext(), this.config.cameraPath);
               this.config.cameraPath = var11.getAbsolutePath();
            }

            return;
         } catch (FileNotFoundException var5) {
            var10000 = var5;
            boolean var14 = false;
         }
      }

      FileNotFoundException var10 = var10000;
      var10.printStackTrace();
   }

   private void createCompressEngine() {
      if (PictureSelectionConfig.getInstance().isCompressEngine) {
         if (PictureSelectionConfig.compressFileEngine == null) {
            PictureSelectorEngine var1 = PictureAppMaster.getInstance().getPictureSelectorEngine();
            if (var1 != null) {
               PictureSelectionConfig.compressFileEngine = var1.createCompressFileEngine();
            }
         }

         if (PictureSelectionConfig.compressEngine == null) {
            PictureSelectorEngine var2 = PictureAppMaster.getInstance().getPictureSelectorEngine();
            if (var2 != null) {
               PictureSelectionConfig.compressEngine = var2.createCompressEngine();
            }
         }
      }
   }

   private void createImageLoaderEngine() {
      if (PictureSelectionConfig.imageEngine == null) {
         PictureSelectorEngine var1 = PictureAppMaster.getInstance().getPictureSelectorEngine();
         if (var1 != null) {
            PictureSelectionConfig.imageEngine = var1.createImageLoaderEngine();
         }
      }
   }

   private void createLayoutResourceListener() {
      if (PictureSelectionConfig.getInstance().isInjectLayoutResource && PictureSelectionConfig.onLayoutResourceListener == null) {
         PictureSelectorEngine var1 = PictureAppMaster.getInstance().getPictureSelectorEngine();
         if (var1 != null) {
            PictureSelectionConfig.onLayoutResourceListener = var1.createLayoutResourceListener();
         }
      }
   }

   private void createLoaderDataEngine() {
      if (PictureSelectionConfig.getInstance().isLoaderDataEngine && PictureSelectionConfig.loaderDataEngine == null) {
         PictureSelectorEngine var1 = PictureAppMaster.getInstance().getPictureSelectorEngine();
         if (var1 != null) {
            PictureSelectionConfig.loaderDataEngine = var1.createLoaderDataEngine();
         }
      }

      if (PictureSelectionConfig.getInstance().isLoaderFactoryEngine && PictureSelectionConfig.loaderFactory == null) {
         PictureSelectorEngine var2 = PictureAppMaster.getInstance().getPictureSelectorEngine();
         if (var2 != null) {
            PictureSelectionConfig.loaderFactory = var2.onCreateLoader();
         }
      }
   }

   private void createResultCallbackListener() {
      if (PictureSelectionConfig.getInstance().isResultListenerBack && PictureSelectionConfig.onResultCallListener == null) {
         PictureSelectorEngine var1 = PictureAppMaster.getInstance().getPictureSelectorEngine();
         if (var1 != null) {
            PictureSelectionConfig.onResultCallListener = var1.getResultCallbackListener();
         }
      }
   }

   private void createSandboxFileEngine() {
      if (PictureSelectionConfig.getInstance().isSandboxFileEngine) {
         if (PictureSelectionConfig.uriToFileTransformEngine == null) {
            PictureSelectorEngine var1 = PictureAppMaster.getInstance().getPictureSelectorEngine();
            if (var1 != null) {
               PictureSelectionConfig.uriToFileTransformEngine = var1.createUriToFileTransformEngine();
            }
         }

         if (PictureSelectionConfig.sandboxFileEngine == null) {
            PictureSelectorEngine var2 = PictureAppMaster.getInstance().getPictureSelectorEngine();
            if (var2 != null) {
               PictureSelectionConfig.sandboxFileEngine = var2.createSandboxFileEngine();
            }
         }
      }
   }

   private void dispatchHandleCamera(Intent var1) {
      PictureThreadUtils.executeByIo(new PictureThreadUtils.SimpleTask<LocalMedia>(this, var1) {
         final PictureCommonFragment this$0;
         final Intent val$intent;

         {
            this.this$0 = var1;
            this.val$intent = var2;
         }

         public LocalMedia doInBackground() {
            String var1 = this.this$0.getOutputPath(this.val$intent);
            if (!TextUtils.isEmpty(var1)) {
               this.this$0.config.cameraPath = var1;
            }

            if (TextUtils.isEmpty(this.this$0.config.cameraPath)) {
               return null;
            } else {
               if (this.this$0.config.chooseMode == SelectMimeType.ofAudio()) {
                  this.this$0.copyOutputAudioToDir();
               }

               PictureCommonFragment var2 = this.this$0;
               return var2.buildLocalMedia(var2.config.cameraPath);
            }
         }

         public void onSuccess(LocalMedia var1) {
            PictureThreadUtils.cancel(this);
            if (var1 != null) {
               this.this$0.onScannerScanFile(var1);
               this.this$0.dispatchCameraMediaResult(var1);
            }
         }
      });
   }

   private void dispatchUriToFileTransformResult(ArrayList<LocalMedia> var1) {
      this.showLoading();
      if (this.checkAddBitmapWatermark()) {
         this.addBitmapWatermark(var1);
      } else if (this.checkVideoThumbnail()) {
         this.videoThumbnail(var1);
      } else {
         this.onCallBackResult(var1);
      }
   }

   private void dispatchWatermarkResult(ArrayList<LocalMedia> var1) {
      if (this.checkVideoThumbnail()) {
         this.videoThumbnail(var1);
      } else {
         this.onCallBackResult(var1);
      }
   }

   private static String getTipsMsg(Context var0, String var1, int var2) {
      if (PictureMimeType.isHasVideo(var1)) {
         return var0.getString(R.string.ps_message_video_max_num, new Object[]{String.valueOf(var2)});
      } else {
         return PictureMimeType.isHasAudio(var1)
            ? var0.getString(R.string.ps_message_audio_max_num, new Object[]{String.valueOf(var2)})
            : var0.getString(R.string.ps_message_max_num, new Object[]{String.valueOf(var2)});
      }
   }

   private void mergeOriginalImage(ArrayList<LocalMedia> var1) {
      if (this.config.isCheckOriginalImage) {
         for (int var2 = 0; var2 < var1.size(); var2++) {
            LocalMedia var3 = (LocalMedia)var1.get(var2);
            var3.setOriginal(true);
            var3.setOriginalPath(var3.getPath());
         }
      }
   }

   private void onCallBackResult(ArrayList<LocalMedia> var1) {
      if (!ActivityCompatHelper.isDestroy(this.getActivity())) {
         this.dismissLoading();
         if (this.config.isActivityResultBack) {
            this.getActivity().setResult(-1, PictureSelector.putIntentResult(var1));
            this.onSelectFinish(-1, var1);
         } else if (PictureSelectionConfig.onResultCallListener != null) {
            PictureSelectionConfig.onResultCallListener.onResult(var1);
         }

         this.onExitPictureSelector();
      }
   }

   private void onScannerScanFile(LocalMedia var1) {
      if (!ActivityCompatHelper.isDestroy(this.getActivity())) {
         if (SdkVersionUtils.isQ()) {
            if (PictureMimeType.isHasVideo(var1.getMimeType()) && PictureMimeType.isContent(this.config.cameraPath)) {
               new PictureMediaScannerConnection(this.getActivity(), var1.getRealPath());
            }
         } else {
            String var3;
            if (PictureMimeType.isContent(this.config.cameraPath)) {
               var3 = var1.getRealPath();
            } else {
               var3 = this.config.cameraPath;
            }

            new PictureMediaScannerConnection(this.getActivity(), var3);
            if (PictureMimeType.isHasImage(var1.getMimeType())) {
               File var4 = new File(var3);
               int var2 = MediaUtils.getDCIMLastImageId(this.getContext(), var4.getParent());
               if (var2 != -1) {
                  MediaUtils.removeMedia(this.getContext(), var2);
               }
            }
         }
      }
   }

   private void playClickEffect() {
      if (this.soundPool != null && this.config.isOpenClickSound) {
         this.soundPool.play(this.soundID, 0.1F, 0.5F, 0, 1, 1.0F);
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   private void releaseSoundPool() {
      Exception var10000;
      label25: {
         SoundPool var1;
         try {
            var1 = this.soundPool;
         } catch (Exception var3) {
            var10000 = var3;
            boolean var10001 = false;
            break label25;
         }

         if (var1 == null) {
            return;
         }

         try {
            var1.release();
            this.soundPool = null;
            return;
         } catch (Exception var2) {
            var10000 = var2;
            boolean var5 = false;
         }
      }

      Exception var4 = var10000;
      var4.printStackTrace();
   }

   private void setTranslucentStatusBar() {
      if (this.config.isPreviewFullScreenMode) {
         SelectMainStyle var1 = PictureSelectionConfig.selectorStyle.getSelectMainStyle();
         ImmersiveManager.translucentStatusBar(this.getActivity(), var1.isDarkStatusBarBlack());
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   private void showTipsDialog(String var1) {
      if (!ActivityCompatHelper.isDestroy(this.getActivity())) {
         Exception var10000;
         label37: {
            Dialog var2;
            try {
               var2 = this.tipsDialog;
            } catch (Exception var5) {
               var10000 = var5;
               boolean var10001 = false;
               break label37;
            }

            if (var2 != null) {
               try {
                  if (var2.isShowing()) {
                     return;
                  }
               } catch (Exception var4) {
                  var10000 = var4;
                  boolean var8 = false;
                  break label37;
               }
            }

            try {
               RemindDialog var7 = RemindDialog.buildDialog(this.getContext(), var1);
               this.tipsDialog = var7;
               var7.show();
               return;
            } catch (Exception var3) {
               var10000 = var3;
               boolean var9 = false;
            }
         }

         Exception var6 = var10000;
         var6.printStackTrace();
      }
   }

   private void uriToFileTransform29(ArrayList<LocalMedia> var1) {
      this.showLoading();
      ConcurrentHashMap var3 = new ConcurrentHashMap();

      for (int var2 = 0; var2 < var1.size(); var2++) {
         LocalMedia var4 = (LocalMedia)var1.get(var2);
         var3.put(var4.getPath(), var4);
      }

      if (var3.size() == 0) {
         this.dispatchUriToFileTransformResult(var1);
      } else {
         PictureThreadUtils.executeByIo(
            new PictureThreadUtils.SimpleTask<ArrayList<LocalMedia>>(this, var3, var1) {
               final PictureCommonFragment this$0;
               final ConcurrentHashMap val$queue;
               final ArrayList val$result;

               {
                  this.this$0 = var1;
                  this.val$queue = var2;
                  this.val$result = var3;
               }

               public ArrayList<LocalMedia> doInBackground() {
                  Iterator var1 = this.val$queue.entrySet().iterator();

                  while (var1.hasNext()) {
                     LocalMedia var2 = (LocalMedia)((Entry)var1.next()).getValue();
                     if (this.this$0.config.isCheckOriginalImage || TextUtils.isEmpty(var2.getSandboxPath())) {
                        PictureSelectionConfig.uriToFileTransformEngine
                           .onUriToFileAsyncTransform(
                              this.this$0.getContext(), var2.getPath(), var2.getMimeType(), new OnKeyValueResultCallbackListener(this) {
                                 final <unrepresentable> this$1;

                                 {
                                    this.this$1 = var1;
                                 }

                                 @Override
                                 public void onCallback(String var1, String var2) {
                                    if (!TextUtils.isEmpty(var1)) {
                                       LocalMedia var3 = (LocalMedia)this.this$1.val$queue.get(var1);
                                       if (var3 != null) {
                                          if (TextUtils.isEmpty(var3.getSandboxPath())) {
                                             var3.setSandboxPath(var2);
                                          }

                                          if (this.this$1.this$0.config.isCheckOriginalImage) {
                                             var3.setOriginalPath(var2);
                                             var3.setOriginal(TextUtils.isEmpty(var2) ^ true);
                                          }

                                          this.this$1.val$queue.remove(var1);
                                       }
                                    }
                                 }
                              }
                           );
                     }
                  }

                  return this.val$result;
               }

               public void onSuccess(ArrayList<LocalMedia> var1) {
                  PictureThreadUtils.cancel(this);
                  this.this$0.dispatchUriToFileTransformResult(var1);
               }
            }
         );
      }
   }

   private void videoThumbnail(ArrayList<LocalMedia> var1) {
      ConcurrentHashMap var3 = new ConcurrentHashMap();

      for (int var2 = 0; var2 < var1.size(); var2++) {
         LocalMedia var5 = (LocalMedia)var1.get(var2);
         String var4 = var5.getAvailablePath();
         if (PictureMimeType.isHasVideo(var5.getMimeType()) || PictureMimeType.isUrlHasVideo(var4)) {
            var3.put(var4, var5);
         }
      }

      if (var3.size() == 0) {
         this.onCallBackResult(var1);
      } else {
         for (Entry var7 : var3.entrySet()) {
            PictureSelectionConfig.onVideoThumbnailEventListener
               .onVideoThumbnail(this.getContext(), (String)var7.getKey(), new OnKeyValueResultCallbackListener(this, var3, var1) {
                  final PictureCommonFragment this$0;
                  final ConcurrentHashMap val$queue;
                  final ArrayList val$result;

                  {
                     this.this$0 = var1;
                     this.val$queue = var2;
                     this.val$result = var3;
                  }

                  @Override
                  public void onCallback(String var1, String var2) {
                     LocalMedia var3 = (LocalMedia)this.val$queue.get(var1);
                     if (var3 != null) {
                        var3.setVideoThumbnailPath(var2);
                        this.val$queue.remove(var1);
                     }

                     if (this.val$queue.size() == 0) {
                        this.this$0.onCallBackResult(this.val$result);
                     }
                  }
               });
         }
      }
   }

   protected LocalMedia buildLocalMedia(String var1) {
      if (ActivityCompatHelper.isDestroy(this.getActivity())) {
         return null;
      } else {
         long var5 = 0L;
         long var7;
         String var10;
         File var11;
         long var13;
         if (PictureMimeType.isContent(var1)) {
            Uri var9 = Uri.parse(var1);
            var11 = new File(PictureFileUtils.getPath(this.getActivity(), var9));
            var10 = MediaUtils.getMimeTypeFromMediaUrl(var11.getAbsolutePath());
            if (PictureFileUtils.isMediaDocument(var9)) {
               String var15 = DocumentsContract.getDocumentId(var9);
               var13 = var5;
               if (!TextUtils.isEmpty(var15)) {
                  String[] var16 = var15.split(":");
                  var13 = var5;
                  if (var16.length > 1) {
                     var13 = ValueOf.toLong(var16[1]);
                  }
               }
            } else if (PictureFileUtils.isDownloadsDocument(var9)) {
               var13 = ValueOf.toLong(DocumentsContract.getDocumentId(var9));
            } else {
               int var2 = var1.lastIndexOf("/") + 1;
               if (var2 > 0) {
                  var13 = ValueOf.toLong(var1.substring(var2));
               } else {
                  var13 = System.currentTimeMillis();
               }
            }

            if (PictureMimeType.isHasAudio(var10)) {
               var5 = MediaUtils.generateSoundsBucketId(this.getContext(), var11, "");
            } else {
               var5 = MediaUtils.generateCameraBucketId(this.getContext(), var11, "");
            }

            var7 = var13;
            var13 = var5;
         } else {
            var11 = new File(var1);
            var10 = MediaUtils.getMimeTypeFromMediaUrl(var11.getAbsolutePath());
            var7 = System.currentTimeMillis();
            if (PictureMimeType.isHasAudio(var10)) {
               var13 = MediaUtils.generateSoundsBucketId(this.getContext(), var11, this.config.outPutCameraDir);
            } else {
               var13 = MediaUtils.generateCameraBucketId(this.getContext(), var11, this.config.outPutCameraDir);
            }
         }

         if (PictureMimeType.isHasImage(var10) && this.config.isCameraRotateImage) {
            BitmapUtils.rotateImage(this.getContext(), var1);
         }

         MediaExtraInfo var17;
         if (PictureMimeType.isHasVideo(var10)) {
            var17 = MediaUtils.getVideoSize(this.getContext(), var1);
         } else if (PictureMimeType.isHasAudio(var10)) {
            var17 = MediaUtils.getAudioSize(this.getContext(), var1);
         } else {
            var17 = MediaUtils.getImageSize(this.getContext(), var1);
         }

         String var12 = MediaUtils.generateCameraFolderName(var11.getAbsolutePath());
         LocalMedia var18 = LocalMedia.parseLocalMedia(
            var7,
            var1,
            var11.getAbsolutePath(),
            var11.getName(),
            var12,
            var17.getDuration(),
            this.config.chooseMode,
            var10,
            var17.getWidth(),
            var17.getHeight(),
            var11.length(),
            var13,
            var11.lastModified() / 1000L
         );
         if (SdkVersionUtils.isQ()) {
            if (PictureMimeType.isContent(var1)) {
               var1 = null;
            }

            var18.setSandboxPath(var1);
         }

         return var18;
      }
   }

   @Override
   public boolean checkAddBitmapWatermark() {
      boolean var1;
      if (PictureSelectionConfig.onBitmapWatermarkListener != null) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   @Override
   public boolean checkCompressValidity() {
      if (PictureSelectionConfig.compressFileEngine != null) {
         for (int var1 = 0; var1 < SelectedManager.getSelectCount(); var1++) {
            if (PictureMimeType.isHasImage(SelectedManager.getSelectedResult().get(var1).getMimeType())) {
               return true;
            }
         }
      }

      return false;
   }

   @Override
   public boolean checkCropValidity() {
      CropFileEngine var6 = PictureSelectionConfig.cropFileEngine;
      boolean var5 = false;
      boolean var4 = var5;
      if (var6 != null) {
         HashSet var9 = new HashSet();
         List var7 = this.config.skipCropList;
         if (var7 != null && var7.size() > 0) {
            var9.addAll(var7);
         }

         if (SelectedManager.getSelectCount() == 1) {
            String var11 = SelectedManager.getTopResultMimeType();
            var4 = PictureMimeType.isHasImage(var11);
            if (var4 && var9.contains(var11)) {
               return false;
            }

            return var4;
         }

         int var3 = 0;
         int var1 = 0;

         while (var3 < SelectedManager.getSelectCount()) {
            LocalMedia var10 = SelectedManager.getSelectedResult().get(var3);
            int var2 = var1;
            if (PictureMimeType.isHasImage(var10.getMimeType())) {
               var2 = var1;
               if (var9.contains(var10.getMimeType())) {
                  var2 = var1 + 1;
               }
            }

            var3++;
            var1 = var2;
         }

         var4 = var5;
         if (var1 != SelectedManager.getSelectCount()) {
            var4 = true;
         }
      }

      return var4;
   }

   @Override
   public boolean checkOldCompressValidity() {
      if (PictureSelectionConfig.compressEngine != null) {
         for (int var1 = 0; var1 < SelectedManager.getSelectCount(); var1++) {
            if (PictureMimeType.isHasImage(SelectedManager.getSelectedResult().get(var1).getMimeType())) {
               return true;
            }
         }
      }

      return false;
   }

   @Override
   public boolean checkOldCropValidity() {
      CropEngine var6 = PictureSelectionConfig.cropEngine;
      boolean var5 = false;
      boolean var4 = var5;
      if (var6 != null) {
         HashSet var9 = new HashSet();
         List var7 = this.config.skipCropList;
         if (var7 != null && var7.size() > 0) {
            var9.addAll(var7);
         }

         if (SelectedManager.getSelectCount() == 1) {
            String var11 = SelectedManager.getTopResultMimeType();
            var4 = PictureMimeType.isHasImage(var11);
            if (var4 && var9.contains(var11)) {
               return false;
            }

            return var4;
         }

         int var2 = 0;
         int var3 = 0;

         while (var2 < SelectedManager.getSelectCount()) {
            LocalMedia var10 = SelectedManager.getSelectedResult().get(var2);
            int var1 = var3;
            if (PictureMimeType.isHasImage(var10.getMimeType())) {
               var1 = var3;
               if (var9.contains(var10.getMimeType())) {
                  var1 = var3 + 1;
               }
            }

            var2++;
            var3 = var1;
         }

         var4 = var5;
         if (var3 != SelectedManager.getSelectCount()) {
            var4 = true;
         }
      }

      return var4;
   }

   @Override
   public boolean checkOldTransformSandboxFile() {
      boolean var1;
      if (SdkVersionUtils.isQ() && PictureSelectionConfig.sandboxFileEngine != null) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   @Override
   public boolean checkOnlyMimeTypeValidity(boolean var1, String var2, String var3, long var4, long var6) {
      if (PictureMimeType.isMimeTypeSame(var3, var2)) {
         if (this.config.selectMaxFileSize > 0L && var4 > this.config.selectMaxFileSize) {
            if (PictureSelectionConfig.onSelectLimitTipsListener != null
               && PictureSelectionConfig.onSelectLimitTipsListener.onSelectLimitTips(this.getContext(), this.config, 1)) {
               return true;
            } else {
               var2 = PictureFileUtils.formatFileSize(this.config.selectMaxFileSize);
               this.showTipsDialog(this.getString(R.string.ps_select_max_size, new Object[]{var2}));
               return true;
            }
         } else if (this.config.selectMinFileSize > 0L && var4 < this.config.selectMinFileSize) {
            if (PictureSelectionConfig.onSelectLimitTipsListener != null
               && PictureSelectionConfig.onSelectLimitTipsListener.onSelectLimitTips(this.getContext(), this.config, 2)) {
               return true;
            } else {
               var2 = PictureFileUtils.formatFileSize(this.config.selectMinFileSize);
               this.showTipsDialog(this.getString(R.string.ps_select_min_size, new Object[]{var2}));
               return true;
            }
         } else {
            if (PictureMimeType.isHasVideo(var2)) {
               if (this.config.selectionMode == 2) {
                  PictureSelectionConfig var11 = this.config;
                  int var8;
                  if (var11.maxVideoSelectNum > 0) {
                     var8 = this.config.maxVideoSelectNum;
                  } else {
                     var8 = this.config.maxSelectNum;
                  }

                  var11.maxVideoSelectNum = var8;
                  if (!var1 && SelectedManager.getSelectCount() >= this.config.maxVideoSelectNum) {
                     if (PictureSelectionConfig.onSelectLimitTipsListener != null
                        && PictureSelectionConfig.onSelectLimitTipsListener.onSelectLimitTips(this.getContext(), this.config, 6)) {
                        return true;
                     }

                     this.showTipsDialog(getTipsMsg(this.getContext(), var2, this.config.maxVideoSelectNum));
                     return true;
                  }
               }

               if (!var1 && this.config.selectMinDurationSecond > 0 && DateUtils.millisecondToSecond(var6) < (long)this.config.selectMinDurationSecond) {
                  if (PictureSelectionConfig.onSelectLimitTipsListener != null
                     && PictureSelectionConfig.onSelectLimitTipsListener.onSelectLimitTips(this.getContext(), this.config, 9)) {
                     return true;
                  }

                  this.showTipsDialog(this.getString(R.string.ps_select_video_min_second, new Object[]{this.config.selectMinDurationSecond / 1000}));
                  return true;
               }

               if (!var1 && this.config.selectMaxDurationSecond > 0 && DateUtils.millisecondToSecond(var6) > (long)this.config.selectMaxDurationSecond) {
                  if (PictureSelectionConfig.onSelectLimitTipsListener != null
                     && PictureSelectionConfig.onSelectLimitTipsListener.onSelectLimitTips(this.getContext(), this.config, 8)) {
                     return true;
                  }

                  this.showTipsDialog(this.getString(R.string.ps_select_video_max_second, new Object[]{this.config.selectMaxDurationSecond / 1000}));
                  return true;
               }
            } else if (PictureMimeType.isHasAudio(var2)) {
               if (this.config.selectionMode == 2 && !var1 && SelectedManager.getSelectedResult().size() >= this.config.maxSelectNum) {
                  if (PictureSelectionConfig.onSelectLimitTipsListener != null
                     && PictureSelectionConfig.onSelectLimitTipsListener.onSelectLimitTips(this.getContext(), this.config, 4)) {
                     return true;
                  }

                  this.showTipsDialog(getTipsMsg(this.getContext(), var2, this.config.maxSelectNum));
                  return true;
               }

               if (!var1 && this.config.selectMinDurationSecond > 0 && DateUtils.millisecondToSecond(var6) < (long)this.config.selectMinDurationSecond) {
                  if (PictureSelectionConfig.onSelectLimitTipsListener != null
                     && PictureSelectionConfig.onSelectLimitTipsListener.onSelectLimitTips(this.getContext(), this.config, 11)) {
                     return true;
                  }

                  this.showTipsDialog(this.getString(R.string.ps_select_audio_min_second, new Object[]{this.config.selectMinDurationSecond / 1000}));
                  return true;
               }

               if (!var1 && this.config.selectMaxDurationSecond > 0 && DateUtils.millisecondToSecond(var6) > (long)this.config.selectMaxDurationSecond) {
                  if (PictureSelectionConfig.onSelectLimitTipsListener != null
                     && PictureSelectionConfig.onSelectLimitTipsListener.onSelectLimitTips(this.getContext(), this.config, 10)) {
                     return true;
                  }

                  this.showTipsDialog(this.getString(R.string.ps_select_audio_max_second, new Object[]{this.config.selectMaxDurationSecond / 1000}));
                  return true;
               }
            } else if (this.config.selectionMode == 2 && !var1 && SelectedManager.getSelectedResult().size() >= this.config.maxSelectNum) {
               if (PictureSelectionConfig.onSelectLimitTipsListener != null
                  && PictureSelectionConfig.onSelectLimitTipsListener.onSelectLimitTips(this.getContext(), this.config, 4)) {
                  return true;
               }

               this.showTipsDialog(getTipsMsg(this.getContext(), var2, this.config.maxSelectNum));
               return true;
            }

            return false;
         }
      } else if (PictureSelectionConfig.onSelectLimitTipsListener != null
         && PictureSelectionConfig.onSelectLimitTipsListener.onSelectLimitTips(this.getContext(), this.config, 3)) {
         return true;
      } else {
         this.showTipsDialog(this.getString(R.string.ps_rule));
         return true;
      }
   }

   @Override
   public boolean checkTransformSandboxFile() {
      boolean var1;
      if (SdkVersionUtils.isQ() && PictureSelectionConfig.uriToFileTransformEngine != null) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   @Override
   public boolean checkVideoThumbnail() {
      boolean var1;
      if (PictureSelectionConfig.onVideoThumbnailEventListener != null) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   @Override
   public boolean checkWithMimeTypeValidity(boolean var1, String var2, int var3, long var4, long var6) {
      if (this.config.selectMaxFileSize > 0L && var4 > this.config.selectMaxFileSize) {
         if (PictureSelectionConfig.onSelectLimitTipsListener != null
            && PictureSelectionConfig.onSelectLimitTipsListener.onSelectLimitTips(this.getContext(), this.config, 1)) {
            return true;
         } else {
            var2 = PictureFileUtils.formatFileSize(this.config.selectMaxFileSize);
            this.showTipsDialog(this.getString(R.string.ps_select_max_size, new Object[]{var2}));
            return true;
         }
      } else if (this.config.selectMinFileSize > 0L && var4 < this.config.selectMinFileSize) {
         if (PictureSelectionConfig.onSelectLimitTipsListener != null
            && PictureSelectionConfig.onSelectLimitTipsListener.onSelectLimitTips(this.getContext(), this.config, 2)) {
            return true;
         } else {
            var2 = PictureFileUtils.formatFileSize(this.config.selectMinFileSize);
            this.showTipsDialog(this.getString(R.string.ps_select_min_size, new Object[]{var2}));
            return true;
         }
      } else {
         if (PictureMimeType.isHasVideo(var2)) {
            if (this.config.selectionMode == 2) {
               if (this.config.maxVideoSelectNum <= 0) {
                  if (PictureSelectionConfig.onSelectLimitTipsListener != null
                     && PictureSelectionConfig.onSelectLimitTipsListener.onSelectLimitTips(this.getContext(), this.config, 3)) {
                     return true;
                  }

                  this.showTipsDialog(this.getString(R.string.ps_rule));
                  return true;
               }

               if (!var1 && SelectedManager.getSelectedResult().size() >= this.config.maxSelectNum) {
                  if (PictureSelectionConfig.onSelectLimitTipsListener != null
                     && PictureSelectionConfig.onSelectLimitTipsListener.onSelectLimitTips(this.getContext(), this.config, 4)) {
                     return true;
                  }

                  this.showTipsDialog(this.getString(R.string.ps_message_max_num, new Object[]{this.config.maxSelectNum}));
                  return true;
               }

               if (!var1 && var3 >= this.config.maxVideoSelectNum) {
                  if (PictureSelectionConfig.onSelectLimitTipsListener != null
                     && PictureSelectionConfig.onSelectLimitTipsListener.onSelectLimitTips(this.getContext(), this.config, 6)) {
                     return true;
                  }

                  this.showTipsDialog(getTipsMsg(this.getContext(), var2, this.config.maxVideoSelectNum));
                  return true;
               }
            }

            if (!var1 && this.config.selectMinDurationSecond > 0 && DateUtils.millisecondToSecond(var6) < (long)this.config.selectMinDurationSecond) {
               if (PictureSelectionConfig.onSelectLimitTipsListener != null
                  && PictureSelectionConfig.onSelectLimitTipsListener.onSelectLimitTips(this.getContext(), this.config, 9)) {
                  return true;
               }

               this.showTipsDialog(this.getString(R.string.ps_select_video_min_second, new Object[]{this.config.selectMinDurationSecond / 1000}));
               return true;
            }

            if (!var1 && this.config.selectMaxDurationSecond > 0 && DateUtils.millisecondToSecond(var6) > (long)this.config.selectMaxDurationSecond) {
               if (PictureSelectionConfig.onSelectLimitTipsListener != null
                  && PictureSelectionConfig.onSelectLimitTipsListener.onSelectLimitTips(this.getContext(), this.config, 8)) {
                  return true;
               }

               this.showTipsDialog(this.getString(R.string.ps_select_video_max_second, new Object[]{this.config.selectMaxDurationSecond / 1000}));
               return true;
            }
         } else if (this.config.selectionMode == 2 && !var1 && SelectedManager.getSelectedResult().size() >= this.config.maxSelectNum) {
            if (PictureSelectionConfig.onSelectLimitTipsListener != null
               && PictureSelectionConfig.onSelectLimitTipsListener.onSelectLimitTips(this.getContext(), this.config, 4)) {
               return true;
            }

            this.showTipsDialog(this.getString(R.string.ps_message_max_num, new Object[]{this.config.maxSelectNum}));
            return true;
         }

         return false;
      }
   }

   @Override
   public int confirmSelect(LocalMedia var1, boolean var2) {
      OnSelectFilterListener var5 = PictureSelectionConfig.onSelectFilterListener;
      byte var3 = 0;
      boolean var4 = false;
      if (var5 != null && PictureSelectionConfig.onSelectFilterListener.onSelectFilter(var1)) {
         var2 = var4;
         if (PictureSelectionConfig.onSelectLimitTipsListener != null) {
            var2 = PictureSelectionConfig.onSelectLimitTipsListener.onSelectLimitTips(this.getContext(), this.config, 13);
         }

         if (!var2) {
            ToastUtils.showToast(this.getContext(), this.getString(R.string.ps_select_no_support));
         }

         return -1;
      } else if (this.isCheckSelectValidity(var1, var2) != 200) {
         return -1;
      } else {
         ArrayList var7 = SelectedManager.getSelectedResult();
         if (var2) {
            var7.remove(var1);
            var3 = 1;
         } else {
            if (this.config.selectionMode == 1 && var7.size() > 0) {
               this.sendFixedSelectedChangeEvent((LocalMedia)var7.get(0));
               var7.clear();
            }

            var7.add(var1);
            var1.setNum(var7.size());
            this.playClickEffect();
         }

         this.sendSelectedChangeEvent((boolean)(var3 ^ 1), var1);
         return var3;
      }
   }

   @Override
   public void dismissLoading() {
      try {
         if (ActivityCompatHelper.isDestroy(this.getActivity())) {
            return;
         }

         if (this.mLoadingDialog.isShowing()) {
            this.mLoadingDialog.dismiss();
         }
      } catch (Exception var2) {
         var2.printStackTrace();
      }
   }

   @Override
   public void dispatchCameraMediaResult(LocalMedia var1) {
   }

   protected void dispatchTransformResult() {
      if (!this.checkCompleteSelectLimit()) {
         ArrayList var1 = new ArrayList<>(SelectedManager.getSelectedResult());
         if (this.checkCropValidity()) {
            this.onCrop(var1);
         } else if (this.checkOldCropValidity()) {
            this.onOldCrop(var1);
         } else if (this.checkCompressValidity()) {
            this.onCompress(var1);
         } else if (this.checkOldCompressValidity()) {
            this.onOldCompress(var1);
         } else {
            this.onResultEvent(var1);
         }
      }
   }

   public long getEnterAnimationDuration() {
      long var3 = this.enterAnimDuration;
      long var1 = var3;
      if (var3 > 50L) {
         var1 = var3 - 50L;
      }

      if (var1 < 0L) {
         var1 = 0L;
      }

      return var1;
   }

   public String getFragmentTag() {
      return TAG;
   }

   protected String getOutputPath(Intent var1) {
      if (var1 == null) {
         return null;
      } else {
         Uri var2 = (Uri)var1.getParcelableExtra("output");
         if (var2 == null) {
            return null;
         } else {
            String var3;
            if (PictureMimeType.isContent(var2.toString())) {
               var3 = var2.toString();
            } else {
               var3 = var2.getPath();
            }

            return var3;
         }
      }
   }

   @Override
   public int getResourceId() {
      return 0;
   }

   protected PictureCommonFragment.SelectorResult getResult(int var1, ArrayList<LocalMedia> var2) {
      Intent var3;
      if (var2 != null) {
         var3 = PictureSelector.putIntentResult(var2);
      } else {
         var3 = null;
      }

      return new PictureCommonFragment.SelectorResult(var1, var3);
   }

   @Override
   public void handlePermissionDenied(String[] var1) {
      PermissionConfig.CURRENT_REQUEST_PERMISSION = var1;
      boolean var5 = false;
      if (var1 != null && var1.length > 0) {
         SpUtils.putBoolean(this.getContext(), var1[0], true);
      }

      if (PictureSelectionConfig.onPermissionDeniedListener != null) {
         this.onPermissionExplainEvent(false, null);
         PictureSelectionConfig.onPermissionDeniedListener.onDenied(this, var1, 1102, new OnCallbackListener<Boolean>(this) {
            final PictureCommonFragment this$0;

            {
               this.this$0 = var1;
            }

            public void onCall(Boolean var1) {
               if (var1) {
                  this.this$0.handlePermissionSettingResult(PermissionConfig.CURRENT_REQUEST_PERMISSION);
                  PermissionConfig.CURRENT_REQUEST_PERMISSION = null;
               }
            }
         });
      } else {
         boolean var4 = var5;
         if (var1 != null) {
            var4 = var5;
            if (var1.length > 0) {
               int var3 = var1.length;
               int var2 = 0;

               for (var4 = false; var2 < var3; var2++) {
                  String var6 = var1[var2];
                  if (!TextUtils.equals(var6, "android.permission.READ_EXTERNAL_STORAGE")
                     && !TextUtils.equals(var6, "android.permission.WRITE_EXTERNAL_STORAGE")) {
                     var4 = false;
                  } else {
                     var4 = true;
                  }
               }
            }
         }

         PermissionUtil.goIntentSetting(this, var4, 1102);
      }
   }

   @Override
   public void handlePermissionSettingResult(String[] var1) {
   }

   @Override
   public void initAppLanguage() {
      PictureSelectionConfig var1 = PictureSelectionConfig.getInstance();
      if (var1.language != -2) {
         PictureLanguageUtils.setAppLanguage(this.getActivity(), var1.language);
      }
   }

   protected int isCheckSelectValidity(LocalMedia var1, boolean var2) {
      String var10 = var1.getMimeType();
      long var8 = var1.getDuration();
      long var6 = var1.getSize();
      ArrayList var11 = SelectedManager.getSelectedResult();
      if (this.config.isWithVideoImage) {
         int var4 = 0;
         int var3 = 0;

         while (var4 < var11.size()) {
            int var5 = var3;
            if (PictureMimeType.isHasVideo(((LocalMedia)var11.get(var4)).getMimeType())) {
               var5 = var3 + 1;
            }

            var4++;
            var3 = var5;
         }

         if (this.checkWithMimeTypeValidity(var2, var10, var3, var6, var8)) {
            return -1;
         }
      } else if (this.checkOnlyMimeTypeValidity(var2, var10, SelectedManager.getTopResultMimeType(), var6, var8)) {
         return -1;
      }

      return 200;
   }

   protected boolean isNormalDefaultEnter() {
      boolean var1;
      if (!(this.getActivity() instanceof PictureSelectorSupporterActivity) && !(this.getActivity() instanceof PictureSelectorTransparentActivity)) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   public void onActivityResult(int var1, int var2, Intent var3) {
      super.onActivityResult(var1, var2, var3);
      ForegroundService.stopService(this.getContext());
      if (var2 == -1) {
         if (var1 == 909) {
            this.dispatchHandleCamera(var3);
         } else if (var1 == 696) {
            this.onEditMedia(var3);
         } else if (var1 == 69) {
            ArrayList var6 = SelectedManager.getSelectedResult();

            label119: {
               Exception var10000;
               label118: {
                  try {
                     var1 = var6.size();
                  } catch (Exception var16) {
                     var10000 = var16;
                     boolean var10001 = false;
                     break label118;
                  }

                  boolean var4 = false;
                  label115:
                  if (var1 == 1) {
                     Uri var5;
                     LocalMedia var7;
                     try {
                        var7 = (LocalMedia)var6.get(0);
                        var5 = Crop.getOutput(var3);
                     } catch (Exception var12) {
                        var10000 = var12;
                        boolean var28 = false;
                        break label115;
                     }

                     String var24;
                     if (var5 != null) {
                        try {
                           var24 = var5.getPath();
                        } catch (Exception var11) {
                           var10000 = var11;
                           boolean var29 = false;
                           break label115;
                        }
                     } else {
                        var24 = "";
                     }

                     try {
                        var7.setCutPath(var24);
                     } catch (Exception var10) {
                        var10000 = var10;
                        boolean var30 = false;
                        break label115;
                     }

                     label86: {
                        try {
                           if (TextUtils.isEmpty(var7.getCutPath())) {
                              break label86;
                           }
                        } catch (Exception var9) {
                           var10000 = var9;
                           boolean var31 = false;
                           break label115;
                        }

                        var4 = true;
                     }

                     try {
                        var7.setCut(var4);
                        var7.setCropImageWidth(Crop.getOutputImageWidth(var3));
                        var7.setCropImageHeight(Crop.getOutputImageHeight(var3));
                        var7.setCropOffsetX(Crop.getOutputImageOffsetX(var3));
                        var7.setCropOffsetY(Crop.getOutputImageOffsetY(var3));
                        var7.setCropResultAspectRatio(Crop.getOutputCropAspectRatio(var3));
                        var7.setCustomData(Crop.getOutputCustomExtraData(var3));
                        var7.setSandboxPath(var7.getCutPath());
                        break label119;
                     } catch (Exception var8) {
                        var10000 = var8;
                        boolean var32 = false;
                     }
                  } else {
                     label129: {
                        try {
                           String var25 = var3.getStringExtra("output");
                           var19 = new JSONArray(var25);
                           if (var19.length() != var6.size()) {
                              break label119;
                           }
                        } catch (Exception var15) {
                           var10000 = var15;
                           boolean var33 = false;
                           break label129;
                        }

                        var1 = 0;

                        while (true) {
                           JSONObject var26;
                           LocalMedia var27;
                           label108: {
                              label107: {
                                 try {
                                    if (var1 >= var6.size()) {
                                       break label119;
                                    }

                                    var27 = (LocalMedia)var6.get(var1);
                                    var26 = var19.optJSONObject(var1);
                                    var27.setCutPath(var26.optString("outPutPath"));
                                    if (!TextUtils.isEmpty(var27.getCutPath())) {
                                       break label107;
                                    }
                                 } catch (Exception var14) {
                                    var10000 = var14;
                                    boolean var34 = false;
                                    break;
                                 }

                                 var4 = false;
                                 break label108;
                              }

                              var4 = true;
                           }

                           try {
                              var27.setCut(var4);
                              var27.setCropImageWidth(var26.optInt("imageWidth"));
                              var27.setCropImageHeight(var26.optInt("imageHeight"));
                              var27.setCropOffsetX(var26.optInt("offsetX"));
                              var27.setCropOffsetY(var26.optInt("offsetY"));
                              var27.setCropResultAspectRatio((float)var26.optDouble("aspectRatio"));
                              var27.setCustomData(var26.optString("customExtraData"));
                              var27.setSandboxPath(var27.getCutPath());
                           } catch (Exception var13) {
                              var10000 = var13;
                              boolean var35 = false;
                              break;
                           }

                           var1++;
                        }
                     }
                  }
               }

               Exception var20 = var10000;
               var20.printStackTrace();
               ToastUtils.showToast(this.getContext(), var20.getMessage());
            }

            ArrayList var21 = new ArrayList(var6);
            if (this.checkCompressValidity()) {
               this.onCompress(var21);
            } else if (this.checkOldCompressValidity()) {
               this.onOldCompress(var21);
            } else {
               this.onResultEvent(var21);
            }
         }
      } else if (var2 == 96) {
         Throwable var22;
         if (var3 != null) {
            var22 = Crop.getError(var3);
         } else {
            var22 = new Throwable("image crop error");
         }

         if (var22 != null) {
            ToastUtils.showToast(this.getContext(), var22.getMessage());
         }
      } else if (var2 == 0) {
         if (var1 == 909) {
            MediaUtils.deleteUri(this.getContext(), this.config.cameraPath);
         } else if (var1 == 1102) {
            this.handlePermissionSettingResult(PermissionConfig.CURRENT_REQUEST_PERMISSION);
            PermissionConfig.CURRENT_REQUEST_PERMISSION = null;
         }
      }
   }

   @Override
   public void onApplyPermissionsEvent(int var1, String[] var2) {
      PictureSelectionConfig.onPermissionsEventListener.requestPermission(this, var2, new OnRequestPermissionListener(this, var1) {
         final PictureCommonFragment this$0;
         final int val$event;

         {
            this.this$0 = var1;
            this.val$event = var2;
         }

         @Override
         public void onCall(String[] var1, boolean var2) {
            if (var2) {
               if (this.val$event == PermissionEvent.EVENT_VIDEO_CAMERA) {
                  this.this$0.startCameraVideoCapture();
               } else {
                  this.this$0.startCameraImageCapture();
               }
            } else {
               this.this$0.handlePermissionDenied(var1);
            }
         }
      });
   }

   public void onAttach(Context var1) {
      this.initAppLanguage();
      this.onRecreateEngine();
      super.onAttach(var1);
      if (this.getParentFragment() instanceof IBridgePictureBehavior) {
         this.iBridgePictureBehavior = (IBridgePictureBehavior)this.getParentFragment();
      } else if (var1 instanceof IBridgePictureBehavior) {
         this.iBridgePictureBehavior = (IBridgePictureBehavior)var1;
      }
   }

   protected void onBackCurrentFragment() {
      if (!ActivityCompatHelper.isDestroy(this.getActivity()) && !this.isStateSaved()) {
         if (PictureSelectionConfig.viewLifecycle != null) {
            PictureSelectionConfig.viewLifecycle.onDestroy(this);
         }

         this.getActivity().getSupportFragmentManager().popBackStack();
      }

      List var2 = this.getActivity().getSupportFragmentManager().getFragments();

      for (int var1 = 0; var1 < var2.size(); var1++) {
         Fragment var3 = (Fragment)var2.get(var1);
         if (var3 instanceof PictureCommonFragment) {
            ((PictureCommonFragment)var3).onFragmentResume();
         }
      }
   }

   @Override
   public void onCheckOriginalChange() {
   }

   @Override
   public void onCompress(ArrayList<LocalMedia> var1) {
      this.showLoading();
      ConcurrentHashMap var6 = new ConcurrentHashMap();
      ArrayList var7 = new ArrayList();

      for (int var2 = 0; var2 < var1.size(); var2++) {
         LocalMedia var5 = (LocalMedia)var1.get(var2);
         if (PictureMimeType.isHasImage(var5.getMimeType())) {
            String var4 = var5.getAvailablePath();
            Uri var3;
            if (PictureMimeType.isContent(var4)) {
               var3 = Uri.parse(var4);
            } else {
               var3 = Uri.fromFile(new File(var4));
            }

            var7.add(var3);
            var6.put(var4, var5);
         }
      }

      if (var6.size() == 0) {
         this.onResultEvent(var1);
      } else {
         PictureSelectionConfig.compressFileEngine.onStartCompress(this.getContext(), var7, new OnKeyValueResultCallbackListener(this, var1, var6) {
            final PictureCommonFragment this$0;
            final ConcurrentHashMap val$queue;
            final ArrayList val$result;

            {
               this.this$0 = var1;
               this.val$result = var2;
               this.val$queue = var3;
            }

            @Override
            public void onCallback(String var1, String var2) {
               if (TextUtils.isEmpty(var1)) {
                  this.this$0.onResultEvent(this.val$result);
               } else {
                  LocalMedia var3 = (LocalMedia)this.val$queue.get(var1);
                  if (var3 != null) {
                     var3.setCompressPath(var2);
                     var3.setCompressed(TextUtils.isEmpty(var2) ^ true);
                     if (SdkVersionUtils.isQ()) {
                        var2 = var3.getCompressPath();
                     } else {
                        var2 = null;
                     }

                     var3.setSandboxPath(var2);
                     this.val$queue.remove(var1);
                  }

                  if (this.val$queue.size() == 0) {
                     this.this$0.onResultEvent(this.val$result);
                  }
               }
            }
         });
      }
   }

   public void onConfigurationChanged(Configuration var1) {
      super.onConfigurationChanged(var1);
      this.initAppLanguage();
   }

   public Animation onCreateAnimation(int var1, boolean var2, int var3) {
      PictureWindowAnimationStyle var4 = PictureSelectionConfig.selectorStyle.getWindowAnimationStyle();
      Animation var5;
      if (var2) {
         if (var4.activityEnterAnimation != 0) {
            var5 = AnimationUtils.loadAnimation(this.getContext(), var4.activityEnterAnimation);
         } else {
            var5 = AnimationUtils.loadAnimation(this.getContext(), R.anim.ps_anim_alpha_enter);
         }

         this.setEnterAnimationDuration(var5.getDuration());
         this.onEnterFragment();
      } else {
         if (var4.activityExitAnimation != 0) {
            var5 = AnimationUtils.loadAnimation(this.getContext(), var4.activityExitAnimation);
         } else {
            var5 = AnimationUtils.loadAnimation(this.getContext(), R.anim.ps_anim_alpha_exit);
         }

         this.onExitFragment();
      }

      return var5;
   }

   @Override
   public void onCreateLoader() {
   }

   public View onCreateView(LayoutInflater var1, ViewGroup var2, Bundle var3) {
      return this.getResourceId() != 0 ? var1.inflate(this.getResourceId(), var2, false) : super.onCreateView(var1, var2, var3);
   }

   @Override
   public void onCrop(ArrayList<LocalMedia> var1) {
      ArrayList var7 = new ArrayList();
      int var2 = 0;
      Uri var5 = null;
      Uri var4 = null;

      while (var2 < var1.size()) {
         LocalMedia var8 = (LocalMedia)var1.get(var2);
         var7.add(var8.getAvailablePath());
         Uri var6 = var5;
         Uri var3 = var4;
         if (var5 == null) {
            var6 = var5;
            var3 = var4;
            if (PictureMimeType.isHasImage(var8.getMimeType())) {
               String var9 = var8.getAvailablePath();
               if (!PictureMimeType.isContent(var9) && !PictureMimeType.isHasHttp(var9)) {
                  var3 = Uri.fromFile(new File(var9));
               } else {
                  var3 = Uri.parse(var9);
               }

               StringBuilder var11 = new StringBuilder();
               var11.append(DateUtils.getCreateFileName("CROP_"));
               var11.append(".jpg");
               String var12 = var11.toString();
               var3 = Uri.fromFile(new File(this.requireContext().getExternalFilesDir(Environment.DIRECTORY_PICTURES).getAbsolutePath(), var12));
               var6 = var3;
            }
         }

         var2++;
         var5 = var6;
         var4 = var3;
      }

      PictureSelectionConfig.cropFileEngine.onStartCrop(this, var5, var4, var7, 69);
   }

   public void onDestroy() {
      this.releaseSoundPool();
      super.onDestroy();
   }

   @Override
   public void onEditMedia(Intent var1) {
   }

   @Override
   public void onEnterFragment() {
   }

   @Override
   public void onExitFragment() {
   }

   protected void onExitPictureSelector() {
      if (!ActivityCompatHelper.isDestroy(this.getActivity())) {
         if (this.isNormalDefaultEnter()) {
            if (PictureSelectionConfig.viewLifecycle != null) {
               PictureSelectionConfig.viewLifecycle.onDestroy(this);
            }

            this.getActivity().finish();
         } else {
            List var2 = this.getActivity().getSupportFragmentManager().getFragments();

            for (int var1 = 0; var1 < var2.size(); var1++) {
               if ((Fragment)var2.get(var1) instanceof PictureCommonFragment) {
                  this.onBackCurrentFragment();
               }
            }
         }
      }

      PictureSelectionConfig.destroy();
   }

   @Override
   public void onFixedSelectedChange(LocalMedia var1) {
   }

   @Override
   public void onFragmentResume() {
   }

   @Override
   public void onInterceptCameraEvent(int var1) {
      ForegroundService.startForegroundService(this.getContext());
      PictureSelectionConfig.onCameraInterceptListener.openCamera(this, var1, 909);
   }

   @Override
   public void onKeyBackFragmentFinish() {
      if (!ActivityCompatHelper.isDestroy(this.getActivity())) {
         if (this.config.isActivityResultBack) {
            this.getActivity().setResult(0);
            this.onSelectFinish(0, null);
         } else if (PictureSelectionConfig.onResultCallListener != null) {
            PictureSelectionConfig.onResultCallListener.onCancel();
         }

         this.onExitPictureSelector();
      }
   }

   @Override
   public void onOldCompress(ArrayList<LocalMedia> var1) {
      this.showLoading();
      PictureSelectionConfig.compressEngine.onStartCompress(this.getContext(), var1, new OnCallbackListener<ArrayList<LocalMedia>>(this) {
         final PictureCommonFragment this$0;

         {
            this.this$0 = var1;
         }

         public void onCall(ArrayList<LocalMedia> var1) {
            this.this$0.onResultEvent(var1);
         }
      });
   }

   @Override
   public void onOldCrop(ArrayList<LocalMedia> var1) {
      int var2 = 0;

      LocalMedia var3;
      while (true) {
         if (var2 >= var1.size()) {
            var3 = null;
            break;
         }

         var3 = (LocalMedia)var1.get(var2);
         if (PictureMimeType.isHasImage(((LocalMedia)var1.get(var2)).getMimeType())) {
            break;
         }

         var2++;
      }

      PictureSelectionConfig.cropEngine.onStartCrop(this, var3, var1, 69);
   }

   @Override
   public void onPermissionExplainEvent(boolean var1, String[] var2) {
      if (PictureSelectionConfig.onPermissionDescriptionListener != null) {
         if (var1) {
            if (PermissionChecker.isCheckSelfPermission(this.getContext(), var2)) {
               SpUtils.putBoolean(this.getContext(), var2[0], false);
            } else if (!SpUtils.getBoolean(this.getContext(), var2[0], false)) {
               PictureSelectionConfig.onPermissionDescriptionListener.onPermissionDescription(this, var2);
            }
         } else {
            PictureSelectionConfig.onPermissionDescriptionListener.onDismiss(this);
         }
      }
   }

   @Override
   public void onRecreateEngine() {
      this.createImageLoaderEngine();
      this.createCompressEngine();
      this.createSandboxFileEngine();
      this.createLoaderDataEngine();
      this.createResultCallbackListener();
      this.createLayoutResourceListener();
   }

   public void onRequestPermissionsResult(int var1, String[] var2, int[] var3) {
      super.onRequestPermissionsResult(var1, var2, var3);
      if (this.mPermissionResultCallback != null) {
         PermissionChecker.getInstance().onRequestPermissionsResult(var3, this.mPermissionResultCallback);
         this.mPermissionResultCallback = null;
      }
   }

   @Override
   public void onResultEvent(ArrayList<LocalMedia> var1) {
      if (this.checkTransformSandboxFile()) {
         this.uriToFileTransform29(var1);
      } else if (this.checkOldTransformSandboxFile()) {
         this.copyExternalPathToAppInDirFor29(var1);
      } else {
         this.mergeOriginalImage(var1);
         this.dispatchUriToFileTransformResult(var1);
      }
   }

   public void onSaveInstanceState(Bundle var1) {
      super.onSaveInstanceState(var1);
      PictureSelectionConfig var2 = this.config;
      if (var2 != null) {
         var1.putParcelable("com.luck.picture.lib.PictureSelectorConfig", var2);
      }
   }

   protected void onSelectFinish(int var1, ArrayList<LocalMedia> var2) {
      if (this.iBridgePictureBehavior != null) {
         PictureCommonFragment.SelectorResult var3 = this.getResult(var1, var2);
         this.iBridgePictureBehavior.onSelectFinish(var3);
      }
   }

   @Override
   public void onSelectedChange(boolean var1, LocalMedia var2) {
   }

   @Override
   public void onSelectedOnlyCamera() {
      PhotoItemSelectedDialog var1 = PhotoItemSelectedDialog.newInstance();
      var1.setOnItemClickListener(new OnItemClickListener(this) {
         final PictureCommonFragment this$0;

         {
            this.this$0 = var1;
         }

         @Override
         public void onItemClick(View var1, int var2) {
            if (var2 != 0) {
               if (var2 == 1) {
                  if (PictureSelectionConfig.onCameraInterceptListener != null) {
                     this.this$0.onInterceptCameraEvent(2);
                  } else {
                     this.this$0.openVideoCamera();
                  }
               }
            } else if (PictureSelectionConfig.onCameraInterceptListener != null) {
               this.this$0.onInterceptCameraEvent(1);
            } else {
               this.this$0.openImageCamera();
            }
         }
      });
      var1.setOnDismissListener(new PhotoItemSelectedDialog.OnDismissListener(this) {
         final PictureCommonFragment this$0;

         {
            this.this$0 = var1;
         }

         @Override
         public void onDismiss(boolean var1, DialogInterface var2) {
            if (this.this$0.config.isOnlyCamera && var1) {
               this.this$0.onKeyBackFragmentFinish();
            }
         }
      });
      var1.show(this.getChildFragmentManager(), "PhotoItemSelectedDialog");
   }

   public void onViewCreated(View var1, Bundle var2) {
      super.onViewCreated(var1, var2);
      this.mLoadingDialog = new PictureLoadingDialog(this.getContext());
      if (var2 != null) {
         this.config = (PictureSelectionConfig)var2.getParcelable("com.luck.picture.lib.PictureSelectorConfig");
      }

      if (this.config == null) {
         this.config = PictureSelectionConfig.getInstance();
      }

      if (PictureSelectionConfig.viewLifecycle != null) {
         PictureSelectionConfig.viewLifecycle.onViewCreated(this, var1, var2);
      }

      this.setRequestedOrientation();
      this.setTranslucentStatusBar();
      this.setRootViewKeyListener(this.requireView());
      if (this.config.isOpenClickSound && !this.config.isOnlyCamera) {
         SoundPool var3 = new SoundPool(1, 3, 0);
         this.soundPool = var3;
         this.soundID = var3.load(this.getContext(), R.raw.ps_click_music, 1);
      }
   }

   @Override
   public void openImageCamera() {
      this.onPermissionExplainEvent(true, PermissionConfig.CAMERA);
      if (PictureSelectionConfig.onPermissionsEventListener != null) {
         this.onApplyPermissionsEvent(PermissionEvent.EVENT_IMAGE_CAMERA, PermissionConfig.CAMERA);
      } else {
         PermissionChecker.getInstance().requestPermissions(this, PermissionConfig.CAMERA, new PermissionResultCallback(this) {
            final PictureCommonFragment this$0;

            {
               this.this$0 = var1;
            }

            @Override
            public void onDenied() {
               this.this$0.handlePermissionDenied(PermissionConfig.CAMERA);
            }

            @Override
            public void onGranted() {
               this.this$0.startCameraImageCapture();
            }
         });
      }
   }

   @Override
   public void openSelectedCamera() {
      int var1 = this.config.chooseMode;
      if (var1 != 0) {
         if (var1 != 1) {
            if (var1 != 2) {
               if (var1 == 3) {
                  this.openSoundRecording();
               }
            } else {
               this.openVideoCamera();
            }
         } else {
            this.openImageCamera();
         }
      } else if (this.config.ofAllCameraType == SelectMimeType.ofImage()) {
         this.openImageCamera();
      } else if (this.config.ofAllCameraType == SelectMimeType.ofVideo()) {
         this.openVideoCamera();
      } else {
         this.onSelectedOnlyCamera();
      }
   }

   @Override
   public void openSoundRecording() {
      if (PictureSelectionConfig.onRecordAudioListener != null) {
         ForegroundService.startForegroundService(this.getContext());
         PictureSelectionConfig.onRecordAudioListener.onRecordAudio(this, 909);
      } else {
         StringBuilder var1 = new StringBuilder();
         var1.append("OnRecordAudioInterceptListener");
         var1.append(" interface needs to be implemented for recording");
         throw new NullPointerException(var1.toString());
      }
   }

   @Override
   public void openVideoCamera() {
      this.onPermissionExplainEvent(true, PermissionConfig.CAMERA);
      if (PictureSelectionConfig.onPermissionsEventListener != null) {
         this.onApplyPermissionsEvent(PermissionEvent.EVENT_VIDEO_CAMERA, PermissionConfig.CAMERA);
      } else {
         PermissionChecker.getInstance().requestPermissions(this, PermissionConfig.CAMERA, new PermissionResultCallback(this) {
            final PictureCommonFragment this$0;

            {
               this.this$0 = var1;
            }

            @Override
            public void onDenied() {
               this.this$0.handlePermissionDenied(PermissionConfig.CAMERA);
            }

            @Override
            public void onGranted() {
               this.this$0.startCameraVideoCapture();
            }
         });
      }
   }

   @Override
   public void reStartSavedInstance(Bundle var1) {
   }

   @Override
   public void sendChangeSubSelectPositionEvent(boolean var1) {
   }

   @Override
   public void sendFixedSelectedChangeEvent(LocalMedia var1) {
      if (!ActivityCompatHelper.isDestroy(this.getActivity())) {
         List var4 = this.getActivity().getSupportFragmentManager().getFragments();

         for (int var2 = 0; var2 < var4.size(); var2++) {
            Fragment var3 = (Fragment)var4.get(var2);
            if (var3 instanceof PictureCommonFragment) {
               ((PictureCommonFragment)var3).onFixedSelectedChange(var1);
            }
         }
      }
   }

   @Override
   public void sendSelectedChangeEvent(boolean var1, LocalMedia var2) {
      if (!ActivityCompatHelper.isDestroy(this.getActivity())) {
         List var4 = this.getActivity().getSupportFragmentManager().getFragments();

         for (int var3 = 0; var3 < var4.size(); var3++) {
            Fragment var5 = (Fragment)var4.get(var3);
            if (var5 instanceof PictureCommonFragment) {
               ((PictureCommonFragment)var5).onSelectedChange(var1, var2);
            }
         }
      }
   }

   @Override
   public void sendSelectedOriginalChangeEvent() {
      if (!ActivityCompatHelper.isDestroy(this.getActivity())) {
         List var2 = this.getActivity().getSupportFragmentManager().getFragments();

         for (int var1 = 0; var1 < var2.size(); var1++) {
            Fragment var3 = (Fragment)var2.get(var1);
            if (var3 instanceof PictureCommonFragment) {
               ((PictureCommonFragment)var3).onCheckOriginalChange();
            }
         }
      }
   }

   public void setEnterAnimationDuration(long var1) {
      this.enterAnimDuration = var1;
   }

   public void setPermissionsResultAction(PermissionResultCallback var1) {
      this.mPermissionResultCallback = var1;
   }

   protected void setRequestedOrientation() {
      if (!ActivityCompatHelper.isDestroy(this.getActivity())) {
         this.getActivity().setRequestedOrientation(this.config.requestedOrientation);
      }
   }

   public void setRootViewKeyListener(View var1) {
      var1.setFocusableInTouchMode(true);
      var1.requestFocus();
      var1.setOnKeyListener(new OnKeyListener(this) {
         final PictureCommonFragment this$0;

         {
            this.this$0 = var1;
         }

         public boolean onKey(View var1, int var2, KeyEvent var3) {
            if (var2 == 4 && var3.getAction() == 1) {
               this.this$0.onKeyBackFragmentFinish();
               return true;
            } else {
               return false;
            }
         }
      });
   }

   @Override
   public void showLoading() {
      try {
         if (ActivityCompatHelper.isDestroy(this.getActivity())) {
            return;
         }

         if (!this.mLoadingDialog.isShowing()) {
            this.mLoadingDialog.show();
         }
      } catch (Exception var2) {
         var2.printStackTrace();
      }
   }

   protected void startCameraImageCapture() {
      if (!ActivityCompatHelper.isDestroy(this.getActivity())) {
         this.onPermissionExplainEvent(false, null);
         if (PictureSelectionConfig.onCameraInterceptListener != null) {
            this.onInterceptCameraEvent(1);
         } else {
            Intent var1 = new Intent("android.media.action.IMAGE_CAPTURE");
            if (var1.resolveActivity(this.getActivity().getPackageManager()) != null) {
               ForegroundService.startForegroundService(this.getContext());
               Uri var2 = MediaStoreUtils.createCameraOutImageUri(this.getContext(), this.config);
               if (var2 != null) {
                  if (this.config.isCameraAroundState) {
                     var1.putExtra("android.intent.extras.CAMERA_FACING", 1);
                  }

                  var1.putExtra("output", var2);
                  this.startActivityForResult(var1, 909);
               }
            }
         }
      }
   }

   protected void startCameraVideoCapture() {
      if (!ActivityCompatHelper.isDestroy(this.getActivity())) {
         this.onPermissionExplainEvent(false, null);
         if (PictureSelectionConfig.onCameraInterceptListener != null) {
            this.onInterceptCameraEvent(2);
         } else {
            Intent var1 = new Intent("android.media.action.VIDEO_CAPTURE");
            if (var1.resolveActivity(this.getActivity().getPackageManager()) != null) {
               ForegroundService.startForegroundService(this.getContext());
               Uri var2 = MediaStoreUtils.createCameraOutVideoUri(this.getContext(), this.config);
               if (var2 != null) {
                  var1.putExtra("output", var2);
                  if (this.config.isCameraAroundState) {
                     var1.putExtra("android.intent.extras.CAMERA_FACING", 1);
                  }

                  var1.putExtra("android.intent.extra.quickCapture", this.config.isQuickCapture);
                  var1.putExtra("android.intent.extra.durationLimit", this.config.recordVideoMaxSecond);
                  var1.putExtra("android.intent.extra.videoQuality", this.config.videoQuality);
                  this.startActivityForResult(var1, 909);
               }
            }
         }
      }
   }

   public static class SelectorResult {
      public int mResultCode;
      public Intent mResultData;

      public SelectorResult(int var1, Intent var2) {
         this.mResultCode = var1;
         this.mResultData = var2;
      }
   }
}
