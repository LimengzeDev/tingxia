package com.listendown.music.help;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import androidx.fragment.app.Fragment;
import com.luck.picture.lib.engine.CompressFileEngine;
import com.luck.picture.lib.engine.CropEngine;
import com.luck.picture.lib.engine.SandboxFileEngine;
import com.luck.picture.lib.entity.LocalMedia;
import com.luck.picture.lib.interfaces.OnCallbackIndexListener;
import com.luck.picture.lib.interfaces.OnKeyValueResultCallbackListener;
import com.luck.picture.lib.interfaces.OnResultCallbackListener;
import com.luck.picture.lib.style.PictureSelectorStyle;
import com.nmmedit.protect.NativeUtil;
import com.yalantis.ucrop.UCrop.Options;
import java.util.ArrayList;

public class PictureSelectorHelper {
   public static String TAG;

   static {
      NativeUtil.classes2Init0(796);
   }

   private static native Options buildOptions();

   private static native Options buildOptions2();

   public static native void camera(Activity var0, OnResultCallbackListener<LocalMedia> var1);

   public static native String getImagePath(LocalMedia var0);

   private static native String getSandboxPath();

   public static native void logSelectResults(Context var0, ArrayList<LocalMedia> var1);

   public static native void pictureSelection(Context var0, OnResultCallbackListener<LocalMedia> var1);

   public static native void pictureSelection(Context var0, boolean var1, OnResultCallbackListener<LocalMedia> var2);

   public static native void pictureSelection2(Context var0, boolean var1, OnResultCallbackListener<LocalMedia> var2);

   public static native void selectPicture(Context var0, int var1, OnResultCallbackListener<LocalMedia> var2);

   public static native void selectPicture(Context var0, OnResultCallbackListener<LocalMedia> var1);

   public static native void selectPictureAndCrop(Context var0, int var1, OnResultCallbackListener<LocalMedia> var2);

   private static native void setWechatStyle(Context var0, PictureSelectorStyle var1);

   public static class ImageCropEngine implements CropEngine {
      static {
         NativeUtil.classes2Init0(748);
      }

      @Override
      public native void onStartCrop(Fragment var1, LocalMedia var2, ArrayList<LocalMedia> var3, int var4);
   }

   public static class ImageCropEngine2 implements CropEngine {
      static {
         NativeUtil.classes2Init0(374);
      }

      @Override
      public native void onStartCrop(Fragment var1, LocalMedia var2, ArrayList<LocalMedia> var3, int var4);
   }

   private static class ImageFileCompressEngine implements CompressFileEngine {
      static {
         NativeUtil.classes2Init0(501);
      }

      private ImageFileCompressEngine() {
      }

      @Override
      public native void onStartCompress(Context var1, ArrayList<Uri> var2, OnKeyValueResultCallbackListener var3);
   }

   public static class MeSandboxFileEngine implements SandboxFileEngine {
      static {
         NativeUtil.classes2Init0(680);
      }

      @Override
      public native void onStartSandboxFileTransform(Context var1, boolean var2, int var3, LocalMedia var4, OnCallbackIndexListener<LocalMedia> var5);
   }
}
