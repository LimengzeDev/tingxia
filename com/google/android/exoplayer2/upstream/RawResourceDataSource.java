package com.google.android.exoplayer2.upstream;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.content.res.Resources.NotFoundException;
import android.net.Uri;
import android.text.TextUtils;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import java.io.EOFException;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;

public final class RawResourceDataSource extends BaseDataSource {
   public static final String RAW_RESOURCE_SCHEME = "rawresource";
   private AssetFileDescriptor assetFileDescriptor;
   private long bytesRemaining;
   private InputStream inputStream;
   private boolean opened;
   private final String packageName;
   private final Resources resources;
   private Uri uri;

   public RawResourceDataSource(Context var1) {
      super(false);
      this.resources = var1.getResources();
      this.packageName = var1.getPackageName();
   }

   public static Uri buildRawResourceUri(int var0) {
      StringBuilder var1 = new StringBuilder(26);
      var1.append("rawresource:///");
      var1.append(var0);
      return Uri.parse(var1.toString());
   }

   public void close() throws RawResourceDataSource.RawResourceDataSourceException {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: aload 0
      // 01: aconst_null
      // 02: putfield com/google/android/exoplayer2/upstream/RawResourceDataSource.uri Landroid/net/Uri;
      // 05: aload 0
      // 06: getfield com/google/android/exoplayer2/upstream/RawResourceDataSource.inputStream Ljava/io/InputStream;
      // 09: astore 1
      // 0a: aload 1
      // 0b: ifnull 12
      // 0e: aload 1
      // 0f: invokevirtual java/io/InputStream.close ()V
      // 12: aload 0
      // 13: aconst_null
      // 14: putfield com/google/android/exoplayer2/upstream/RawResourceDataSource.inputStream Ljava/io/InputStream;
      // 17: aload 0
      // 18: getfield com/google/android/exoplayer2/upstream/RawResourceDataSource.assetFileDescriptor Landroid/content/res/AssetFileDescriptor;
      // 1b: astore 1
      // 1c: aload 1
      // 1d: ifnull 24
      // 20: aload 1
      // 21: invokevirtual android/content/res/AssetFileDescriptor.close ()V
      // 24: aload 0
      // 25: aconst_null
      // 26: putfield com/google/android/exoplayer2/upstream/RawResourceDataSource.assetFileDescriptor Landroid/content/res/AssetFileDescriptor;
      // 29: aload 0
      // 2a: getfield com/google/android/exoplayer2/upstream/RawResourceDataSource.opened Z
      // 2d: ifeq 39
      // 30: aload 0
      // 31: bipush 0
      // 32: putfield com/google/android/exoplayer2/upstream/RawResourceDataSource.opened Z
      // 35: aload 0
      // 36: invokevirtual com/google/android/exoplayer2/upstream/RawResourceDataSource.transferEnded ()V
      // 39: return
      // 3a: astore 1
      // 3b: goto 4e
      // 3e: astore 1
      // 3f: new com/google/android/exoplayer2/upstream/RawResourceDataSource$RawResourceDataSourceException
      // 42: astore 2
      // 43: aload 2
      // 44: aconst_null
      // 45: aload 1
      // 46: sipush 2000
      // 49: invokespecial com/google/android/exoplayer2/upstream/RawResourceDataSource$RawResourceDataSourceException.<init> (Ljava/lang/String;Ljava/lang/Throwable;I)V
      // 4c: aload 2
      // 4d: athrow
      // 4e: aload 0
      // 4f: aconst_null
      // 50: putfield com/google/android/exoplayer2/upstream/RawResourceDataSource.assetFileDescriptor Landroid/content/res/AssetFileDescriptor;
      // 53: aload 0
      // 54: getfield com/google/android/exoplayer2/upstream/RawResourceDataSource.opened Z
      // 57: ifeq 63
      // 5a: aload 0
      // 5b: bipush 0
      // 5c: putfield com/google/android/exoplayer2/upstream/RawResourceDataSource.opened Z
      // 5f: aload 0
      // 60: invokevirtual com/google/android/exoplayer2/upstream/RawResourceDataSource.transferEnded ()V
      // 63: aload 1
      // 64: athrow
      // 65: astore 1
      // 66: goto 79
      // 69: astore 2
      // 6a: new com/google/android/exoplayer2/upstream/RawResourceDataSource$RawResourceDataSourceException
      // 6d: astore 1
      // 6e: aload 1
      // 6f: aconst_null
      // 70: aload 2
      // 71: sipush 2000
      // 74: invokespecial com/google/android/exoplayer2/upstream/RawResourceDataSource$RawResourceDataSourceException.<init> (Ljava/lang/String;Ljava/lang/Throwable;I)V
      // 77: aload 1
      // 78: athrow
      // 79: aload 0
      // 7a: aconst_null
      // 7b: putfield com/google/android/exoplayer2/upstream/RawResourceDataSource.inputStream Ljava/io/InputStream;
      // 7e: aload 0
      // 7f: getfield com/google/android/exoplayer2/upstream/RawResourceDataSource.assetFileDescriptor Landroid/content/res/AssetFileDescriptor;
      // 82: astore 2
      // 83: aload 2
      // 84: ifnull 8b
      // 87: aload 2
      // 88: invokevirtual android/content/res/AssetFileDescriptor.close ()V
      // 8b: aload 0
      // 8c: aconst_null
      // 8d: putfield com/google/android/exoplayer2/upstream/RawResourceDataSource.assetFileDescriptor Landroid/content/res/AssetFileDescriptor;
      // 90: aload 0
      // 91: getfield com/google/android/exoplayer2/upstream/RawResourceDataSource.opened Z
      // 94: ifeq a0
      // 97: aload 0
      // 98: bipush 0
      // 99: putfield com/google/android/exoplayer2/upstream/RawResourceDataSource.opened Z
      // 9c: aload 0
      // 9d: invokevirtual com/google/android/exoplayer2/upstream/RawResourceDataSource.transferEnded ()V
      // a0: aload 1
      // a1: athrow
      // a2: astore 1
      // a3: goto b6
      // a6: astore 2
      // a7: new com/google/android/exoplayer2/upstream/RawResourceDataSource$RawResourceDataSourceException
      // aa: astore 1
      // ab: aload 1
      // ac: aconst_null
      // ad: aload 2
      // ae: sipush 2000
      // b1: invokespecial com/google/android/exoplayer2/upstream/RawResourceDataSource$RawResourceDataSourceException.<init> (Ljava/lang/String;Ljava/lang/Throwable;I)V
      // b4: aload 1
      // b5: athrow
      // b6: aload 0
      // b7: aconst_null
      // b8: putfield com/google/android/exoplayer2/upstream/RawResourceDataSource.assetFileDescriptor Landroid/content/res/AssetFileDescriptor;
      // bb: aload 0
      // bc: getfield com/google/android/exoplayer2/upstream/RawResourceDataSource.opened Z
      // bf: ifeq cb
      // c2: aload 0
      // c3: bipush 0
      // c4: putfield com/google/android/exoplayer2/upstream/RawResourceDataSource.opened Z
      // c7: aload 0
      // c8: invokevirtual com/google/android/exoplayer2/upstream/RawResourceDataSource.transferEnded ()V
      // cb: aload 1
      // cc: athrow
   }

   public Uri getUri() {
      return this.uri;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   public long open(DataSpec var1) throws RawResourceDataSource.RawResourceDataSourceException {
      Uri var9 = var1.uri;
      this.uri = var9;
      int var2;
      if (!TextUtils.equals("rawresource", var9.getScheme())
         && (
            !TextUtils.equals("android.resource", var9.getScheme())
               || var9.getPathSegments().size() != 1
               || !Assertions.checkNotNull(var9.getLastPathSegment()).matches("\\d+")
         )) {
         if (!TextUtils.equals("android.resource", var9.getScheme())) {
            throw new RawResourceDataSource.RawResourceDataSourceException("URI must either use scheme rawresource or android.resource", null, 1004);
         }

         String var8 = Assertions.checkNotNull(var9.getPath());
         String var7 = var8;
         if (var8.startsWith("/")) {
            var7 = var8.substring(1);
         }

         var8 = var9.getHost();
         if (TextUtils.isEmpty(var8)) {
            var8 = "";
         } else {
            var8 = String.valueOf(var8).concat(":");
         }

         var8 = String.valueOf(var8);
         var7 = String.valueOf(var7);
         if (var7.length() != 0) {
            var7 = var8.concat(var7);
         } else {
            var7 = new String(var8);
         }

         var2 = this.resources.getIdentifier(var7, "raw", this.packageName);
         if (var2 == 0) {
            throw new RawResourceDataSource.RawResourceDataSourceException("Resource not found.", null, 2005);
         }
      } else {
         try {
            var2 = Integer.parseInt(Assertions.checkNotNull(var9.getLastPathSegment()));
         } catch (NumberFormatException var11) {
            throw new RawResourceDataSource.RawResourceDataSourceException("Resource identifier must be an integer.", null, 1004);
         }
      }

      this.transferInitializing(var1);

      AssetFileDescriptor var46;
      try {
         var46 = this.resources.openRawResourceFd(var2);
      } catch (NotFoundException var10) {
         throw new RawResourceDataSource.RawResourceDataSourceException(null, var10, 2005);
      }

      this.assetFileDescriptor = var46;
      if (var46 == null) {
         String var48 = String.valueOf(var9);
         StringBuilder var36 = new StringBuilder(String.valueOf(var48).length() + 24);
         var36.append("Resource is compressed: ");
         var36.append(var48);
         throw new RawResourceDataSource.RawResourceDataSourceException(var36.toString(), null, 2000);
      } else {
         RawResourceDataSource.RawResourceDataSourceException var53;
         label158: {
            label157: {
               label173: {
                  long var3 = var46.getLength();
                  FileInputStream var52 = new FileInputStream(var46.getFileDescriptor());
                  this.inputStream = var52;
                  long var71;
                  var2 = (var71 = var3 - -1L) == 0L ? 0 : (var71 < 0L ? -1 : 1);
                  if (var2) {
                     try {
                        if (var1.position > var3) {
                           break label173;
                        }
                     } catch (RawResourceDataSource.RawResourceDataSourceException var28) {
                        var53 = var28;
                        boolean var54 = false;
                        break label158;
                     } catch (IOException var29) {
                        var53 = var29;
                        boolean var10001 = false;
                        break label157;
                     }
                  }

                  label181: {
                     long var43;
                     try {
                        var43 = var46.getStartOffset();
                        var43 = var52.skip(var1.position + var43) - var43;
                        if (var43 != var1.position) {
                           break label181;
                        }
                     } catch (RawResourceDataSource.RawResourceDataSourceException var26) {
                        var53 = var26;
                        boolean var56 = false;
                        break label158;
                     } catch (IOException var27) {
                        var53 = var27;
                        boolean var55 = false;
                        break label157;
                     }

                     if (var2) {
                        var3 -= var43;

                        try {
                           this.bytesRemaining = var3;
                        } catch (RawResourceDataSource.RawResourceDataSourceException var22) {
                           var53 = var22;
                           boolean var64 = false;
                           break label158;
                        } catch (IOException var23) {
                           var53 = var23;
                           boolean var63 = false;
                           break label157;
                        }

                        if (var3 < 0L) {
                           try {
                              DataSourceException var31 = new DataSourceException(2008);
                              throw var31;
                           } catch (RawResourceDataSource.RawResourceDataSourceException var16) {
                              var53 = var16;
                              boolean var66 = false;
                              break label158;
                           } catch (IOException var17) {
                              var53 = var17;
                              boolean var65 = false;
                              break label157;
                           }
                        }
                     } else {
                        label179: {
                           try {
                              var47 = var52.getChannel();
                              if (var47.size() == 0L) {
                                 this.bytesRemaining = -1L;
                                 break label179;
                              }
                           } catch (RawResourceDataSource.RawResourceDataSourceException var24) {
                              var53 = var24;
                              boolean var58 = false;
                              break label158;
                           } catch (IOException var25) {
                              var53 = var25;
                              boolean var57 = false;
                              break label157;
                           }

                           try {
                              var3 = var47.size() - var47.position();
                              this.bytesRemaining = var3;
                           } catch (RawResourceDataSource.RawResourceDataSourceException var20) {
                              var53 = var20;
                              boolean var60 = false;
                              break label158;
                           } catch (IOException var21) {
                              var53 = var21;
                              boolean var59 = false;
                              break label157;
                           }

                           if (var3 < 0L) {
                              try {
                                 RawResourceDataSource.RawResourceDataSourceException var30 = new RawResourceDataSource.RawResourceDataSourceException(
                                    null, null, 2008
                                 );
                                 throw var30;
                              } catch (RawResourceDataSource.RawResourceDataSourceException var14) {
                                 var53 = var14;
                                 boolean var62 = false;
                                 break label158;
                              } catch (IOException var15) {
                                 var53 = var15;
                                 boolean var61 = false;
                                 break label157;
                              }
                           }
                        }
                     }

                     if (var1.length != -1L) {
                        var3 = this.bytesRemaining;
                        if (var3 == -1L) {
                           var3 = var1.length;
                        } else {
                           var3 = Math.min(var3, var1.length);
                        }

                        this.bytesRemaining = var3;
                     }

                     this.opened = true;
                     this.transferStarted(var1);
                     if (var1.length != -1L) {
                        var3 = var1.length;
                     } else {
                        var3 = this.bytesRemaining;
                     }

                     return var3;
                  }

                  try {
                     RawResourceDataSource.RawResourceDataSourceException var32 = new RawResourceDataSource.RawResourceDataSourceException(null, null, 2008);
                     throw var32;
                  } catch (RawResourceDataSource.RawResourceDataSourceException var18) {
                     var53 = var18;
                     boolean var68 = false;
                     break label158;
                  } catch (IOException var19) {
                     var53 = var19;
                     boolean var67 = false;
                     break label157;
                  }
               }

               try {
                  RawResourceDataSource.RawResourceDataSourceException var35 = new RawResourceDataSource.RawResourceDataSourceException(null, null, 2008);
                  throw var35;
               } catch (RawResourceDataSource.RawResourceDataSourceException var12) {
                  var53 = var12;
                  boolean var70 = false;
                  break label158;
               } catch (IOException var13) {
                  var53 = var13;
                  boolean var69 = false;
               }
            }

            IOException var33 = var53;
            throw new RawResourceDataSource.RawResourceDataSourceException(null, var33, 2000);
         }

         RawResourceDataSource.RawResourceDataSourceException var34 = var53;
         throw var34;
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   public int read(byte[] var1, int var2, int var3) throws RawResourceDataSource.RawResourceDataSourceException {
      if (var3 == 0) {
         return 0;
      } else {
         long var6 = this.bytesRemaining;
         if (var6 == 0L) {
            return -1;
         } else {
            label41: {
               IOException var10000;
               label40: {
                  if (var6 != -1L) {
                     long var4 = (long)var3;

                     try {
                        var3 = (int)Math.min(var6, var4);
                     } catch (IOException var9) {
                        var10000 = var9;
                        boolean var10001 = false;
                        break label40;
                     }
                  }

                  try {
                     var2 = Util.castNonNull(this.inputStream).read(var1, var2, var3);
                     break label41;
                  } catch (IOException var8) {
                     var10000 = var8;
                     boolean var13 = false;
                  }
               }

               IOException var10 = var10000;
               throw new RawResourceDataSource.RawResourceDataSourceException(null, var10, 2000);
            }

            if (var2 == -1) {
               if (this.bytesRemaining == -1L) {
                  return -1;
               } else {
                  throw new RawResourceDataSource.RawResourceDataSourceException(
                     "End of stream reached having not read sufficient data.", new EOFException(), 2000
                  );
               }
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

   public static class RawResourceDataSourceException extends DataSourceException {
      @Deprecated
      public RawResourceDataSourceException(String var1) {
         super(var1, null, 2000);
      }

      public RawResourceDataSourceException(String var1, Throwable var2, int var3) {
         super(var1, var2, var3);
      }

      @Deprecated
      public RawResourceDataSourceException(Throwable var1) {
         super(var1, 2000);
      }
   }
}
