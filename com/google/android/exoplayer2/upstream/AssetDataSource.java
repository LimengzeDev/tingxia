package com.google.android.exoplayer2.upstream;

import android.content.Context;
import android.content.res.AssetManager;
import android.net.Uri;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;

public final class AssetDataSource extends BaseDataSource {
   private final AssetManager assetManager;
   private long bytesRemaining;
   private InputStream inputStream;
   private boolean opened;
   private Uri uri;

   public AssetDataSource(Context var1) {
      super(false);
      this.assetManager = var1.getAssets();
   }

   public void close() throws AssetDataSource.AssetDataSourceException {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: aload 0
      // 01: aconst_null
      // 02: putfield com/google/android/exoplayer2/upstream/AssetDataSource.uri Landroid/net/Uri;
      // 05: aload 0
      // 06: getfield com/google/android/exoplayer2/upstream/AssetDataSource.inputStream Ljava/io/InputStream;
      // 09: astore 1
      // 0a: aload 1
      // 0b: ifnull 12
      // 0e: aload 1
      // 0f: invokevirtual java/io/InputStream.close ()V
      // 12: aload 0
      // 13: aconst_null
      // 14: putfield com/google/android/exoplayer2/upstream/AssetDataSource.inputStream Ljava/io/InputStream;
      // 17: aload 0
      // 18: getfield com/google/android/exoplayer2/upstream/AssetDataSource.opened Z
      // 1b: ifeq 27
      // 1e: aload 0
      // 1f: bipush 0
      // 20: putfield com/google/android/exoplayer2/upstream/AssetDataSource.opened Z
      // 23: aload 0
      // 24: invokevirtual com/google/android/exoplayer2/upstream/AssetDataSource.transferEnded ()V
      // 27: return
      // 28: astore 1
      // 29: goto 3b
      // 2c: astore 1
      // 2d: new com/google/android/exoplayer2/upstream/AssetDataSource$AssetDataSourceException
      // 30: astore 2
      // 31: aload 2
      // 32: aload 1
      // 33: sipush 2000
      // 36: invokespecial com/google/android/exoplayer2/upstream/AssetDataSource$AssetDataSourceException.<init> (Ljava/lang/Throwable;I)V
      // 39: aload 2
      // 3a: athrow
      // 3b: aload 0
      // 3c: aconst_null
      // 3d: putfield com/google/android/exoplayer2/upstream/AssetDataSource.inputStream Ljava/io/InputStream;
      // 40: aload 0
      // 41: getfield com/google/android/exoplayer2/upstream/AssetDataSource.opened Z
      // 44: ifeq 50
      // 47: aload 0
      // 48: bipush 0
      // 49: putfield com/google/android/exoplayer2/upstream/AssetDataSource.opened Z
      // 4c: aload 0
      // 4d: invokevirtual com/google/android/exoplayer2/upstream/AssetDataSource.transferEnded ()V
      // 50: aload 1
      // 51: athrow
   }

   public Uri getUri() {
      return this.uri;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   public long open(DataSpec var1) throws AssetDataSource.AssetDataSourceException {
      label86: {
         AssetDataSource.AssetDataSourceException var24;
         label88: {
            label92: {
               String var22;
               label90: {
                  String var6;
                  try {
                     Uri var5 = var1.uri;
                     this.uri = var5;
                     var6 = Assertions.checkNotNull(var5.getPath());
                     if (var6.startsWith("/android_asset/")) {
                        var22 = var6.substring(15);
                        break label90;
                     }
                  } catch (AssetDataSource.AssetDataSourceException var17) {
                     var24 = var17;
                     boolean var25 = false;
                     break label88;
                  } catch (IOException var18) {
                     var24 = var18;
                     boolean var10001 = false;
                     break label92;
                  }

                  var22 = var6;

                  try {
                     if (var6.startsWith("/")) {
                        var22 = var6.substring(1);
                     }
                  } catch (AssetDataSource.AssetDataSourceException var13) {
                     var24 = var13;
                     boolean var27 = false;
                     break label88;
                  } catch (IOException var14) {
                     var24 = var14;
                     boolean var26 = false;
                     break label92;
                  }
               }

               label74: {
                  try {
                     this.transferInitializing(var1);
                     InputStream var23 = this.assetManager.open(var22, 1);
                     this.inputStream = var23;
                     if (var23.skip(var1.position) >= var1.position) {
                        if (var1.length == -1L) {
                           break label74;
                        }

                        this.bytesRemaining = var1.length;
                        break label86;
                     }
                  } catch (AssetDataSource.AssetDataSourceException var15) {
                     var24 = var15;
                     boolean var29 = false;
                     break label88;
                  } catch (IOException var16) {
                     var24 = var16;
                     boolean var28 = false;
                     break label92;
                  }

                  try {
                     AssetDataSource.AssetDataSourceException var19 = new AssetDataSource.AssetDataSourceException(null, 2008);
                     throw var19;
                  } catch (AssetDataSource.AssetDataSourceException var11) {
                     var24 = var11;
                     boolean var31 = false;
                     break label88;
                  } catch (IOException var12) {
                     var24 = var12;
                     boolean var30 = false;
                     break label92;
                  }
               }

               long var3;
               try {
                  var3 = (long)this.inputStream.available();
                  this.bytesRemaining = var3;
               } catch (AssetDataSource.AssetDataSourceException var9) {
                  var24 = var9;
                  boolean var33 = false;
                  break label88;
               } catch (IOException var10) {
                  var24 = var10;
                  boolean var32 = false;
                  break label92;
               }

               if (var3 != 2147483647L) {
                  break label86;
               }

               try {
                  this.bytesRemaining = -1L;
                  break label86;
               } catch (AssetDataSource.AssetDataSourceException var7) {
                  var24 = var7;
                  boolean var35 = false;
                  break label88;
               } catch (IOException var8) {
                  var24 = var8;
                  boolean var34 = false;
               }
            }

            IOException var20 = var24;
            short var2;
            if (var20 instanceof FileNotFoundException) {
               var2 = 2005;
            } else {
               var2 = 2000;
            }

            throw new AssetDataSource.AssetDataSourceException(var20, var2);
         }

         AssetDataSource.AssetDataSourceException var21 = var24;
         throw var21;
      }

      this.opened = true;
      this.transferStarted(var1);
      return this.bytesRemaining;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   public int read(byte[] var1, int var2, int var3) throws AssetDataSource.AssetDataSourceException {
      if (var3 == 0) {
         return 0;
      } else {
         long var6 = this.bytesRemaining;
         if (var6 == 0L) {
            return -1;
         } else {
            label37: {
               IOException var10000;
               label36: {
                  if (var6 != -1L) {
                     long var4 = (long)var3;

                     try {
                        var3 = (int)Math.min(var6, var4);
                     } catch (IOException var9) {
                        var10000 = var9;
                        boolean var10001 = false;
                        break label36;
                     }
                  }

                  try {
                     var2 = Util.castNonNull(this.inputStream).read(var1, var2, var3);
                     break label37;
                  } catch (IOException var8) {
                     var10000 = var8;
                     boolean var13 = false;
                  }
               }

               IOException var10 = var10000;
               throw new AssetDataSource.AssetDataSourceException(var10, 2000);
            }

            if (var2 == -1) {
               return -1;
            } else {
               long var12 = this.bytesRemaining;
               if (var12 != -1L) {
                  this.bytesRemaining = var12 - (long)var2;
               }

               this.bytesTransferred(var2);
               return var2;
            }
         }
      }
   }

   public static final class AssetDataSourceException extends DataSourceException {
      @Deprecated
      public AssetDataSourceException(IOException var1) {
         super(var1, 2000);
      }

      public AssetDataSourceException(Throwable var1, int var2) {
         super(var1, var2);
      }
   }
}
