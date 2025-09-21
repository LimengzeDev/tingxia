package com.luck.picture.lib.basic;

import android.content.Context;
import android.media.MediaScannerConnection;
import android.media.MediaScannerConnection.MediaScannerConnectionClient;
import android.net.Uri;
import android.text.TextUtils;

public class PictureMediaScannerConnection implements MediaScannerConnectionClient {
   private PictureMediaScannerConnection.ScanListener mListener;
   private final MediaScannerConnection mMs;
   private final String mPath;

   public PictureMediaScannerConnection(Context var1, String var2) {
      this.mPath = var2;
      MediaScannerConnection var3 = new MediaScannerConnection(var1.getApplicationContext(), this);
      this.mMs = var3;
      var3.connect();
   }

   public PictureMediaScannerConnection(Context var1, String var2, PictureMediaScannerConnection.ScanListener var3) {
      this.mListener = var3;
      this.mPath = var2;
      MediaScannerConnection var4 = new MediaScannerConnection(var1.getApplicationContext(), this);
      this.mMs = var4;
      var4.connect();
   }

   public void onMediaScannerConnected() {
      if (!TextUtils.isEmpty(this.mPath)) {
         this.mMs.scanFile(this.mPath, null);
      }
   }

   public void onScanCompleted(String var1, Uri var2) {
      this.mMs.disconnect();
      PictureMediaScannerConnection.ScanListener var3 = this.mListener;
      if (var3 != null) {
         var3.onScanFinish();
      }
   }

   public interface ScanListener {
      void onScanFinish();
   }
}
