package com.just.agentweb.filechooser;

import android.net.Uri;
import android.webkit.ValueCallback;
import java.io.Serializable;

public class FileCompressor implements Serializable {
   private static FileCompressor sInstance;
   private FileCompressor.FileCompressEngine mFileCompressEngine;

   FileCompressor() {
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static final FileCompressor getInstance() {
      if (sInstance == null) {
         Class<FileCompressor> var0 = FileCompressor.class;
         synchronized (var0){} // $VF: monitorenter 

         Throwable var10000;
         label108: {
            try {
               if (sInstance == null) {
                  FileCompressor var1 = new FileCompressor();
                  sInstance = var1;
               }
            } catch (Throwable var13) {
               var10000 = var13;
               boolean var10001 = false;
               break label108;
            }

            label105:
            try {
               // $VF: monitorexit
               return sInstance;
            } catch (Throwable var12) {
               var10000 = var12;
               boolean var15 = false;
               break label105;
            }
         }

         while (true) {
            Throwable var14 = var10000;

            try {
               // $VF: monitorexit
               throw var14;
            } catch (Throwable var11) {
               var10000 = var11;
               boolean var16 = false;
               continue;
            }
         }
      } else {
         return sInstance;
      }
   }

   void fileCompress(String var1, Uri[] var2, ValueCallback<Uri[]> var3) {
      FileCompressor.FileCompressEngine var4 = this.mFileCompressEngine;
      if (var4 == null) {
         var3.onReceiveValue(var2);
      } else {
         var4.compressFile(var1, var2, var3);
      }
   }

   public void registerFileCompressEngine(FileCompressor.FileCompressEngine var1) {
      this.mFileCompressEngine = var1;
   }

   public void unregisterFileCompressEngine(FileCompressor.FileCompressEngine var1) {
      this.mFileCompressEngine = null;
   }

   public interface FileCompressEngine {
      void compressFile(String var1, Uri[] var2, ValueCallback<Uri[]> var3);
   }
}
