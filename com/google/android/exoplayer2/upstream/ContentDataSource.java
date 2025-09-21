package com.google.android.exoplayer2.upstream;

import android.content.ContentResolver;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.media.ApplicationMediaCapabilities.Builder;
import android.net.Uri;
import android.os.Bundle;
import com.google.android.exoplayer2.util.Util;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

public final class ContentDataSource extends BaseDataSource {
   private AssetFileDescriptor assetFileDescriptor;
   private long bytesRemaining;
   private FileInputStream inputStream;
   private boolean opened;
   private final ContentResolver resolver;
   private Uri uri;

   public ContentDataSource(Context var1) {
      super(false);
      this.resolver = var1.getContentResolver();
   }

   public void close() throws ContentDataSource.ContentDataSourceException {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: aload 0
      // 01: aconst_null
      // 02: putfield com/google/android/exoplayer2/upstream/ContentDataSource.uri Landroid/net/Uri;
      // 05: aload 0
      // 06: getfield com/google/android/exoplayer2/upstream/ContentDataSource.inputStream Ljava/io/FileInputStream;
      // 09: astore 1
      // 0a: aload 1
      // 0b: ifnull 12
      // 0e: aload 1
      // 0f: invokevirtual java/io/FileInputStream.close ()V
      // 12: aload 0
      // 13: aconst_null
      // 14: putfield com/google/android/exoplayer2/upstream/ContentDataSource.inputStream Ljava/io/FileInputStream;
      // 17: aload 0
      // 18: getfield com/google/android/exoplayer2/upstream/ContentDataSource.assetFileDescriptor Landroid/content/res/AssetFileDescriptor;
      // 1b: astore 1
      // 1c: aload 1
      // 1d: ifnull 24
      // 20: aload 1
      // 21: invokevirtual android/content/res/AssetFileDescriptor.close ()V
      // 24: aload 0
      // 25: aconst_null
      // 26: putfield com/google/android/exoplayer2/upstream/ContentDataSource.assetFileDescriptor Landroid/content/res/AssetFileDescriptor;
      // 29: aload 0
      // 2a: getfield com/google/android/exoplayer2/upstream/ContentDataSource.opened Z
      // 2d: ifeq 39
      // 30: aload 0
      // 31: bipush 0
      // 32: putfield com/google/android/exoplayer2/upstream/ContentDataSource.opened Z
      // 35: aload 0
      // 36: invokevirtual com/google/android/exoplayer2/upstream/ContentDataSource.transferEnded ()V
      // 39: return
      // 3a: astore 1
      // 3b: goto 4d
      // 3e: astore 2
      // 3f: new com/google/android/exoplayer2/upstream/ContentDataSource$ContentDataSourceException
      // 42: astore 1
      // 43: aload 1
      // 44: aload 2
      // 45: sipush 2000
      // 48: invokespecial com/google/android/exoplayer2/upstream/ContentDataSource$ContentDataSourceException.<init> (Ljava/io/IOException;I)V
      // 4b: aload 1
      // 4c: athrow
      // 4d: aload 0
      // 4e: aconst_null
      // 4f: putfield com/google/android/exoplayer2/upstream/ContentDataSource.assetFileDescriptor Landroid/content/res/AssetFileDescriptor;
      // 52: aload 0
      // 53: getfield com/google/android/exoplayer2/upstream/ContentDataSource.opened Z
      // 56: ifeq 62
      // 59: aload 0
      // 5a: bipush 0
      // 5b: putfield com/google/android/exoplayer2/upstream/ContentDataSource.opened Z
      // 5e: aload 0
      // 5f: invokevirtual com/google/android/exoplayer2/upstream/ContentDataSource.transferEnded ()V
      // 62: aload 1
      // 63: athrow
      // 64: astore 2
      // 65: goto 77
      // 68: astore 1
      // 69: new com/google/android/exoplayer2/upstream/ContentDataSource$ContentDataSourceException
      // 6c: astore 2
      // 6d: aload 2
      // 6e: aload 1
      // 6f: sipush 2000
      // 72: invokespecial com/google/android/exoplayer2/upstream/ContentDataSource$ContentDataSourceException.<init> (Ljava/io/IOException;I)V
      // 75: aload 2
      // 76: athrow
      // 77: aload 0
      // 78: aconst_null
      // 79: putfield com/google/android/exoplayer2/upstream/ContentDataSource.inputStream Ljava/io/FileInputStream;
      // 7c: aload 0
      // 7d: getfield com/google/android/exoplayer2/upstream/ContentDataSource.assetFileDescriptor Landroid/content/res/AssetFileDescriptor;
      // 80: astore 1
      // 81: aload 1
      // 82: ifnull 89
      // 85: aload 1
      // 86: invokevirtual android/content/res/AssetFileDescriptor.close ()V
      // 89: aload 0
      // 8a: aconst_null
      // 8b: putfield com/google/android/exoplayer2/upstream/ContentDataSource.assetFileDescriptor Landroid/content/res/AssetFileDescriptor;
      // 8e: aload 0
      // 8f: getfield com/google/android/exoplayer2/upstream/ContentDataSource.opened Z
      // 92: ifeq 9e
      // 95: aload 0
      // 96: bipush 0
      // 97: putfield com/google/android/exoplayer2/upstream/ContentDataSource.opened Z
      // 9a: aload 0
      // 9b: invokevirtual com/google/android/exoplayer2/upstream/ContentDataSource.transferEnded ()V
      // 9e: aload 2
      // 9f: athrow
      // a0: astore 1
      // a1: goto b3
      // a4: astore 2
      // a5: new com/google/android/exoplayer2/upstream/ContentDataSource$ContentDataSourceException
      // a8: astore 1
      // a9: aload 1
      // aa: aload 2
      // ab: sipush 2000
      // ae: invokespecial com/google/android/exoplayer2/upstream/ContentDataSource$ContentDataSourceException.<init> (Ljava/io/IOException;I)V
      // b1: aload 1
      // b2: athrow
      // b3: aload 0
      // b4: aconst_null
      // b5: putfield com/google/android/exoplayer2/upstream/ContentDataSource.assetFileDescriptor Landroid/content/res/AssetFileDescriptor;
      // b8: aload 0
      // b9: getfield com/google/android/exoplayer2/upstream/ContentDataSource.opened Z
      // bc: ifeq c8
      // bf: aload 0
      // c0: bipush 0
      // c1: putfield com/google/android/exoplayer2/upstream/ContentDataSource.opened Z
      // c4: aload 0
      // c5: invokevirtual com/google/android/exoplayer2/upstream/ContentDataSource.transferEnded ()V
      // c8: aload 1
      // c9: athrow
   }

   public Uri getUri() {
      return this.uri;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   public long open(DataSpec var1) throws ContentDataSource.ContentDataSourceException {
      short var2 = 2000;

      ContentDataSource.ContentDataSourceException var63;
      label184: {
         label185: {
            Uri var9;
            AssetFileDescriptor var58;
            label178: {
               label186: {
                  try {
                     var9 = var1.uri;
                     this.uri = var9;
                     this.transferInitializing(var1);
                     if (!"content".equals(var1.uri.getScheme())) {
                        break label186;
                     }

                     var8 = new Bundle();
                     if (Util.SDK_INT >= 31) {
                        ContentDataSource.Api31.disableTranscoding(var8);
                     }
                  } catch (ContentDataSource.ContentDataSourceException var41) {
                     var63 = var41;
                     boolean var64 = false;
                     break label184;
                  } catch (IOException var42) {
                     var63 = var42;
                     boolean var10001 = false;
                     break label185;
                  }

                  try {
                     var58 = this.resolver.openTypedAssetFileDescriptor(var9, "*/*", var8);
                     break label178;
                  } catch (ContentDataSource.ContentDataSourceException var35) {
                     var63 = var35;
                     boolean var66 = false;
                     break label184;
                  } catch (IOException var36) {
                     var63 = var36;
                     boolean var65 = false;
                     break label185;
                  }
               }

               try {
                  var58 = this.resolver.openAssetFileDescriptor(var9, "r");
               } catch (ContentDataSource.ContentDataSourceException var33) {
                  var63 = var33;
                  boolean var68 = false;
                  break label184;
               } catch (IOException var34) {
                  var63 = var34;
                  boolean var67 = false;
                  break label185;
               }
            }

            try {
               this.assetFileDescriptor = var58;
            } catch (ContentDataSource.ContentDataSourceException var31) {
               var63 = var31;
               boolean var70 = false;
               break label184;
            } catch (IOException var32) {
               var63 = var32;
               boolean var69 = false;
               break label185;
            }

            label166:
            if (var58 != null) {
               long var4;
               try {
                  var4 = var58.getLength();
                  var62 = new FileInputStream(var58.getFileDescriptor());
                  this.inputStream = var62;
               } catch (ContentDataSource.ContentDataSourceException var29) {
                  var63 = var29;
                  boolean var74 = false;
                  break label184;
               } catch (IOException var30) {
                  var63 = var30;
                  boolean var73 = false;
                  break label166;
               }

               label189: {
                  long var95;
                  int var50 = (var95 = var4 - -1L) == 0L ? 0 : (var95 < 0L ? -1 : 1);
                  if (var50) {
                     try {
                        if (var1.position > var4) {
                           break label189;
                        }
                     } catch (ContentDataSource.ContentDataSourceException var39) {
                        var63 = var39;
                        boolean var76 = false;
                        break label184;
                     } catch (IOException var40) {
                        var63 = var40;
                        boolean var75 = false;
                        break label166;
                     }
                  }

                  label190: {
                     long var57;
                     try {
                        var57 = var58.getStartOffset();
                        var57 = var62.skip(var1.position + var57) - var57;
                        if (var57 != var1.position) {
                           break label190;
                        }
                     } catch (ContentDataSource.ContentDataSourceException var37) {
                        var63 = var37;
                        boolean var78 = false;
                        break label184;
                     } catch (IOException var38) {
                        var63 = var38;
                        boolean var77 = false;
                        break label166;
                     }

                     if (!var50) {
                        try {
                           var60 = var62.getChannel();
                           var4 = var60.size();
                        } catch (ContentDataSource.ContentDataSourceException var25) {
                           var63 = var25;
                           boolean var80 = false;
                           break label184;
                        } catch (IOException var26) {
                           var63 = var26;
                           boolean var79 = false;
                           break label166;
                        }

                        if (var4 == 0L) {
                           try {
                              this.bytesRemaining = -1L;
                           } catch (ContentDataSource.ContentDataSourceException var23) {
                              var63 = var23;
                              boolean var82 = false;
                              break label184;
                           } catch (IOException var24) {
                              var63 = var24;
                              boolean var81 = false;
                              break label166;
                           }
                        } else {
                           try {
                              var4 -= var60.position();
                              this.bytesRemaining = var4;
                           } catch (ContentDataSource.ContentDataSourceException var21) {
                              var63 = var21;
                              boolean var84 = false;
                              break label184;
                           } catch (IOException var22) {
                              var63 = var22;
                              boolean var83 = false;
                              break label166;
                           }

                           if (var4 < 0L) {
                              try {
                                 ContentDataSource.ContentDataSourceException var44 = new ContentDataSource.ContentDataSourceException(null, 2008);
                                 throw var44;
                              } catch (ContentDataSource.ContentDataSourceException var13) {
                                 var63 = var13;
                                 boolean var86 = false;
                                 break label184;
                              } catch (IOException var14) {
                                 var63 = var14;
                                 boolean var85 = false;
                                 break label166;
                              }
                           }
                        }
                     } else {
                        var4 -= var57;

                        try {
                           this.bytesRemaining = var4;
                        } catch (ContentDataSource.ContentDataSourceException var27) {
                           var63 = var27;
                           boolean var88 = false;
                           break label184;
                        } catch (IOException var28) {
                           var63 = var28;
                           boolean var87 = false;
                           break label166;
                        }

                        if (var4 < 0L) {
                           try {
                              ContentDataSource.ContentDataSourceException var45 = new ContentDataSource.ContentDataSourceException(null, 2008);
                              throw var45;
                           } catch (ContentDataSource.ContentDataSourceException var15) {
                              var63 = var15;
                              boolean var90 = false;
                              break label184;
                           } catch (IOException var16) {
                              var63 = var16;
                              boolean var89 = false;
                              break label166;
                           }
                        }
                     }

                     if (var1.length != -1L) {
                        var4 = this.bytesRemaining;
                        if (var4 == -1L) {
                           var4 = var1.length;
                        } else {
                           var4 = Math.min(var4, var1.length);
                        }

                        this.bytesRemaining = var4;
                     }

                     this.opened = true;
                     this.transferStarted(var1);
                     if (var1.length != -1L) {
                        var4 = var1.length;
                     } else {
                        var4 = this.bytesRemaining;
                     }

                     return var4;
                  }

                  try {
                     ContentDataSource.ContentDataSourceException var46 = new ContentDataSource.ContentDataSourceException(null, 2008);
                     throw var46;
                  } catch (ContentDataSource.ContentDataSourceException var17) {
                     var63 = var17;
                     boolean var92 = false;
                     break label184;
                  } catch (IOException var18) {
                     var63 = var18;
                     boolean var91 = false;
                     break label166;
                  }
               }

               try {
                  ContentDataSource.ContentDataSourceException var49 = new ContentDataSource.ContentDataSourceException(null, 2008);
                  throw var49;
               } catch (ContentDataSource.ContentDataSourceException var11) {
                  var63 = var11;
                  boolean var94 = false;
                  break label184;
               } catch (IOException var12) {
                  var63 = var12;
                  boolean var93 = false;
               }
            } else {
               try {
                  String var10 = String.valueOf(var9);
                  int var3 = String.valueOf(var10).length();
                  StringBuilder var61 = new StringBuilder(var3 + 36);
                  var61.append("Could not open file descriptor for: ");
                  var61.append(var10);
                  IOException var43 = new IOException(var61.toString());
                  ContentDataSource.ContentDataSourceException var59 = new ContentDataSource.ContentDataSourceException(var43, 2000);
                  throw var59;
               } catch (ContentDataSource.ContentDataSourceException var19) {
                  var63 = var19;
                  boolean var72 = false;
                  break label184;
               } catch (IOException var20) {
                  var63 = var20;
                  boolean var71 = false;
               }
            }
         }

         IOException var47 = var63;
         if (var47 instanceof FileNotFoundException) {
            var2 = 2005;
         }

         throw new ContentDataSource.ContentDataSourceException(var47, var2);
      }

      ContentDataSource.ContentDataSourceException var48 = var63;
      throw var48;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   public int read(byte[] var1, int var2, int var3) throws ContentDataSource.ContentDataSourceException {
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
               throw new ContentDataSource.ContentDataSourceException(var10, 2000);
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

   private static final class Api31 {
      public static void disableTranscoding(Bundle var0) {
         var0.putParcelable(
            "android.provider.extra.MEDIA_CAPABILITIES",
            new Builder()
               .addSupportedVideoMimeType("video/hevc")
               .addSupportedHdrType("android.media.feature.hdr.dolby_vision")
               .addSupportedHdrType("android.media.feature.hdr.hdr10")
               .addSupportedHdrType("android.media.feature.hdr.hdr10_plus")
               .addSupportedHdrType("android.media.feature.hdr.hlg")
               .build()
         );
      }
   }

   public static class ContentDataSourceException extends DataSourceException {
      @Deprecated
      public ContentDataSourceException(IOException var1) {
         this(var1, 2000);
      }

      public ContentDataSourceException(IOException var1, int var2) {
         super(var1, var2);
      }
   }
}
