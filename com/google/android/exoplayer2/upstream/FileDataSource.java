package com.google.android.exoplayer2.upstream;

import android.net.Uri;
import android.system.ErrnoException;
import android.system.OsConstants;
import android.text.TextUtils;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;

public final class FileDataSource extends BaseDataSource {
   private long bytesRemaining;
   private RandomAccessFile file;
   private boolean opened;
   private Uri uri;

   public FileDataSource() {
      super(false);
   }

   private static RandomAccessFile openLocalFile(Uri var0) throws FileDataSource.FileDataSourceException {
      short var1 = 2006;

      try {
         return new RandomAccessFile(Assertions.checkNotNull(var0.getPath()), "r");
      } catch (FileNotFoundException var3) {
         if (TextUtils.isEmpty(var0.getQuery()) && TextUtils.isEmpty(var0.getFragment())) {
            if (Util.SDK_INT < 21 || !FileDataSource.Api21.isPermissionError(var3.getCause())) {
               var1 = 2005;
            }

            throw new FileDataSource.FileDataSourceException(var3, var1);
         } else {
            throw new FileDataSource.FileDataSourceException(
               String.format(
                  "uri has query and/or fragment, which are not supported. Did you call Uri.parse() on a string containing '?' or '#'? Use Uri.fromFile(new File(path)) to avoid this. path=%s,query=%s,fragment=%s",
                  var0.getPath(),
                  var0.getQuery(),
                  var0.getFragment()
               ),
               var3,
               1004
            );
         }
      } catch (SecurityException var4) {
         throw new FileDataSource.FileDataSourceException(var4, 2006);
      } catch (RuntimeException var5) {
         throw new FileDataSource.FileDataSourceException(var5, 2000);
      }
   }

   public void close() throws FileDataSource.FileDataSourceException {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: aload 0
      // 01: aconst_null
      // 02: putfield com/google/android/exoplayer2/upstream/FileDataSource.uri Landroid/net/Uri;
      // 05: aload 0
      // 06: getfield com/google/android/exoplayer2/upstream/FileDataSource.file Ljava/io/RandomAccessFile;
      // 09: astore 1
      // 0a: aload 1
      // 0b: ifnull 12
      // 0e: aload 1
      // 0f: invokevirtual java/io/RandomAccessFile.close ()V
      // 12: aload 0
      // 13: aconst_null
      // 14: putfield com/google/android/exoplayer2/upstream/FileDataSource.file Ljava/io/RandomAccessFile;
      // 17: aload 0
      // 18: getfield com/google/android/exoplayer2/upstream/FileDataSource.opened Z
      // 1b: ifeq 27
      // 1e: aload 0
      // 1f: bipush 0
      // 20: putfield com/google/android/exoplayer2/upstream/FileDataSource.opened Z
      // 23: aload 0
      // 24: invokevirtual com/google/android/exoplayer2/upstream/FileDataSource.transferEnded ()V
      // 27: return
      // 28: astore 1
      // 29: goto 3b
      // 2c: astore 1
      // 2d: new com/google/android/exoplayer2/upstream/FileDataSource$FileDataSourceException
      // 30: astore 2
      // 31: aload 2
      // 32: aload 1
      // 33: sipush 2000
      // 36: invokespecial com/google/android/exoplayer2/upstream/FileDataSource$FileDataSourceException.<init> (Ljava/lang/Throwable;I)V
      // 39: aload 2
      // 3a: athrow
      // 3b: aload 0
      // 3c: aconst_null
      // 3d: putfield com/google/android/exoplayer2/upstream/FileDataSource.file Ljava/io/RandomAccessFile;
      // 40: aload 0
      // 41: getfield com/google/android/exoplayer2/upstream/FileDataSource.opened Z
      // 44: ifeq 50
      // 47: aload 0
      // 48: bipush 0
      // 49: putfield com/google/android/exoplayer2/upstream/FileDataSource.opened Z
      // 4c: aload 0
      // 4d: invokevirtual com/google/android/exoplayer2/upstream/FileDataSource.transferEnded ()V
      // 50: aload 1
      // 51: athrow
   }

   public Uri getUri() {
      return this.uri;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   public long open(DataSpec var1) throws FileDataSource.FileDataSourceException {
      Uri var4 = var1.uri;
      this.uri = var4;
      this.transferInitializing(var1);
      RandomAccessFile var9 = openLocalFile(var4);
      this.file = var9;

      long var2;
      label37: {
         IOException var10000;
         label41: {
            label34: {
               try {
                  var9.seek(var1.position);
                  if (var1.length == -1L) {
                     var2 = this.file.length() - var1.position;
                     break label34;
                  }
               } catch (IOException var7) {
                  var10000 = var7;
                  boolean var10001 = false;
                  break label41;
               }

               try {
                  var2 = var1.length;
               } catch (IOException var6) {
                  var10000 = var6;
                  boolean var10 = false;
                  break label41;
               }
            }

            try {
               this.bytesRemaining = var2;
               break label37;
            } catch (IOException var5) {
               var10000 = var5;
               boolean var11 = false;
            }
         }

         IOException var8 = var10000;
         throw new FileDataSource.FileDataSourceException(var8, 2000);
      }

      if (var2 >= 0L) {
         this.opened = true;
         this.transferStarted(var1);
         return this.bytesRemaining;
      } else {
         throw new FileDataSource.FileDataSourceException(null, null, 2008);
      }
   }

   public int read(byte[] var1, int var2, int var3) throws FileDataSource.FileDataSourceException {
      if (var3 == 0) {
         return 0;
      } else if (this.bytesRemaining == 0L) {
         return -1;
      } else {
         try {
            var2 = Util.castNonNull(this.file).read(var1, var2, (int)Math.min(this.bytesRemaining, (long)var3));
         } catch (IOException var4) {
            throw new FileDataSource.FileDataSourceException(var4, 2000);
         }

         if (var2 > 0) {
            this.bytesRemaining -= (long)var2;
            this.bytesTransferred(var2);
         }

         return var2;
      }
   }

   private static final class Api21 {
      private static boolean isPermissionError(Throwable var0) {
         boolean var1;
         if (var0 instanceof ErrnoException && ((ErrnoException)var0).errno == OsConstants.EACCES) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }
   }

   public static final class Factory implements DataSource$Factory {
      private TransferListener listener;

      public FileDataSource createDataSource() {
         FileDataSource var1 = new FileDataSource();
         TransferListener var2 = this.listener;
         if (var2 != null) {
            var1.addTransferListener(var2);
         }

         return var1;
      }

      public FileDataSource.Factory setListener(TransferListener var1) {
         this.listener = var1;
         return this;
      }
   }

   public static class FileDataSourceException extends DataSourceException {
      @Deprecated
      public FileDataSourceException(Exception var1) {
         super(var1, 2000);
      }

      @Deprecated
      public FileDataSourceException(String var1, IOException var2) {
         super(var1, var2, 2000);
      }

      public FileDataSourceException(String var1, Throwable var2, int var3) {
         super(var1, var2, var3);
      }

      public FileDataSourceException(Throwable var1, int var2) {
         super(var1, var2);
      }
   }
}
