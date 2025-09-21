package com.drake.net.response

import com.drake.net.component.Progress
import com.drake.net.convert.NetConverter
import com.drake.net.exception.ConvertException
import com.drake.net.exception.DownloadFileException
import com.drake.net.exception.NetException
import com.drake.net.interfaces.ProgressListener
import com.drake.net.request.RequestExtensionKt
import com.drake.net.tag.NetTag
import com.drake.net.utils.FileUtilsKt
import java.io.Closeable
import java.io.File
import java.lang.reflect.Type
import java.net.SocketException
import java.net.URLDecoder
import java.util.Arrays
import java.util.concurrent.CancellationException
import kotlin.jvm.internal.Intrinsics
import kotlin.jvm.internal.Ref.ObjectRef
import kotlin.reflect.TypesJVMKt
import okhttp3.Response
import okhttp3.internal.Util
import okio.BufferedSink
import okio.BufferedSource
import okio.Okio
import okio.Source

@Throws(java/io/IOException::class)
@JvmSynthetic
public inline fun <reified R> Response.convert(): R {
   try {
      try {
         var var1: NetConverter = RequestExtensionKt.converter(var0.request());
         Intrinsics.reifiedOperationMarker(6, "R");
         var var8: Any = var1.onConvert(TypesJVMKt.getJavaType(null), (Response)var0);
         Intrinsics.reifiedOperationMarker(1, "R");
         return (R)(var8 as Object);
      } catch (CancellationException var2) {
         var0 = var2;
      } catch (NetException var3) {
         var0 = var3;
         throw var3;
      }
   } catch (java.lang.Throwable var4) {
      throw new ConvertException((Response)var0, "An unexpected error occurred in the converter", var4, null, 8, null);
   }

   throw var0;
}

@Throws(java/io/IOException::class)
public fun <R> Response.convert(type: Type): R {
   try {
      try {
         return (R)RequestExtensionKt.converter(var0.request()).onConvert(var1, (Response)var0);
      } catch (CancellationException var2) {
         var0 = var2;
      } catch (NetException var3) {
         var0 = var3;
         throw var3;
      }
   } catch (java.lang.Throwable var4) {
      throw new ConvertException((Response)var0, "An unexpected error occurred in the converter", var4, null, 8, null);
   }

   throw var0;
}

@Throws(com/drake/net/exception/DownloadFileException::class)
public fun Response.file(): File? {
   var var8: ObjectRef = new ObjectRef();
   var8.element = RequestExtensionKt.downloadFileDir(var0.request());
   var var6: File = new File(var8.element as java.lang.String);
   var var7: ObjectRef = new ObjectRef();
   var var5: java.lang.String;
   if (var6.isDirectory()) {
      var5 = fileName(var0);
      var6 = new File(var8.element as java.lang.String, var5);
   } else {
      var5 = var8.element as java.lang.String;
      var8.element = StringsKt.substringBeforeLast$default(var8.element as java.lang.String, File.separatorChar, null, 2, null);
      var5 = StringsKt.substringAfterLast$default(var5, File.separatorChar, null, 2, null);
   }

   var7.element = var6;

   var var10000: Exception;
   label216: {
      label217: {
         var var4: Boolean;
         try {
            var4 = (var7.element as File).exists();
         } catch (SocketException var43) {
            var10000 = var43;
            break label217;
         } catch (Exception var44) {
            var10000 = var44;
            break label216;
         }

         var var1: Boolean;
         label432: {
            var1 = false;
            if (var4) {
               label203: {
                  try {
                     if (!RequestExtensionKt.downloadMd5Verify(var0.request())) {
                        break label203;
                     }

                     var121 = Response.header$default(var0, "Content-MD5", null, 2, null);
                  } catch (SocketException var41) {
                     var10000 = var41;
                     break label217;
                  } catch (Exception var42) {
                     var10000 = var42;
                     break label216;
                  }

                  if (var121 != null) {
                     try {
                        if (FileUtilsKt.md5(var7.element as File, true) == var121) {
                           var122 = var0.request().tag(NetTag.DownloadListeners.class) as NetTag.DownloadListeners;
                           var115 = var122;
                           break label432;
                        }
                     } catch (SocketException var39) {
                        var10000 = var39;
                        break label217;
                     } catch (Exception var40) {
                        var10000 = var40;
                        break label216;
                     }
                  }
               }

               try {
                  if (RequestExtensionKt.downloadConflictRename(var0.request()) && (var7.element as File).getName() == var5) {
                     var7.element = file$rename(
                        var7, var8, FilesKt.getNameWithoutExtension(var7.element as File), FilesKt.getExtension(var7.element as File), 1L
                     );
                  }
               } catch (SocketException var37) {
                  var10000 = var37;
                  break label217;
               } catch (Exception var38) {
                  var10000 = var38;
                  break label216;
               }
            }

            try {
               if (RequestExtensionKt.downloadTempFile(var0.request())) {
                  var var10: java.lang.String = var8.element as java.lang.String;
                  var var125: StringBuilder = new StringBuilder();
                  var125.append((var7.element as File).getName());
                  var125.append(".downloading");
                  var7.element = new File(var10, var125.toString());
               }
            } catch (SocketException var35) {
               var10000 = var35;
               break label217;
            } catch (Exception var36) {
               var10000 = var36;
               break label216;
            }

            try {
               var126 = var0.body();
            } catch (SocketException var33) {
               var10000 = var33;
               break label217;
            } catch (Exception var34) {
               var10000 = var34;
               break label216;
            }

            if (var126 == null) {
               return null;
            }

            var var129: BufferedSource;
            try {
               var129 = var126.source();
            } catch (SocketException var31) {
               var10000 = var31;
               break label217;
            } catch (Exception var32) {
               var10000 = var32;
               break label216;
            }

            if (var129 == null) {
               return null;
            }

            try {
               if (!(var7.element as File).exists()) {
                  (var7.element as File).createNewFile();
               }
            } catch (SocketException var29) {
               var10000 = var29;
               break label217;
            } catch (Exception var30) {
               var10000 = var30;
               break label216;
            }

            try {
               var127 = Okio.buffer(Okio.sink$default(var7.element as File, false, 1, null)) as Closeable;
            } catch (SocketException var27) {
               var10000 = var27;
               break label217;
            } catch (Exception var28) {
               var10000 = var28;
               break label216;
            }

            try {
               (var127 as BufferedSink).writeAll(var129 as Source);
               Util.closeQuietly(var129 as Closeable);
            } catch (java.lang.Throwable var26) {
               var var117: java.lang.Throwable = var26;

               try {
                  throw var117;
               } catch (java.lang.Throwable var11) {
                  try {
                     CloseableKt.closeFinally(var127, var117);
                     throw var8;
                  } catch (SocketException var12) {
                     var10000 = var12;
                     break label217;
                  } catch (Exception var13) {
                     var10000 = var13;
                     break label216;
                  }
               }
            }

            try {
               CloseableKt.closeFinally(var127, null);
               if (RequestExtensionKt.downloadTempFile(var0.request())) {
                  var6 = new File(var8.element as java.lang.String, var5);
                  (var7.element as File).renameTo(var6);
                  return var6;
               }
            } catch (SocketException var24) {
               var10000 = var24;
               break label217;
            } catch (Exception var25) {
               var10000 = var25;
               break label216;
            }

            try {
               return var7.element as File;
            } catch (SocketException var22) {
               var10000 = var22;
               break label217;
            } catch (Exception var23) {
               var10000 = var23;
               break label216;
            }
         }

         label163: {
            if (var115 != null) {
               try {
                  if (!var115.isEmpty()) {
                     break label163;
                  }
               } catch (SocketException var20) {
                  var10000 = var20;
                  break label217;
               } catch (Exception var21) {
                  var10000 = var21;
                  break label216;
               }
            }

            var1 = true;
         }

         if (!var1) {
            try {
               var var2: Long = (var7.element as File).length();
               var116 = new Progress();
               var116.setCurrentByteCount$net_release(var2);
               var116.setTotalByteCount$net_release(var2);
               var116.setIntervalByteCount$net_release(var2);
               var116.setFinish$net_release(true);
               var123 = var122.iterator();
            } catch (SocketException var16) {
               var10000 = var16;
               break label217;
            } catch (Exception var17) {
               var10000 = var17;
               break label216;
            }

            while (true) {
               try {
                  if (!var123.hasNext()) {
                     break;
                  }

                  (var123.next() as ProgressListener).onProgress(var116);
               } catch (SocketException var18) {
                  var10000 = var18;
                  break label217;
               } catch (Exception var19) {
                  var10000 = var19;
                  break label216;
               }
            }
         }

         try {
            return var7.element as File;
         } catch (SocketException var14) {
            var10000 = var14;
         } catch (Exception var15) {
            var10000 = var15;
            break label216;
         }
      }

      if (RequestExtensionKt.downloadTempFile(var0.request())) {
         (var7.element as File).delete();
      }

      var var113: CancellationException = new CancellationException(var10000.toString());
      var113.initCause(var10000);
      throw var113;
   }

   throw new DownloadFileException(var0, null, var10000, null, 10, null);
}

fun `file$rename`(var0: ObjectRef<File>, var1: ObjectRef<java.lang.String>, var2: java.lang.String, var3: java.lang.String, var4: Long): File {
   var var7: java.lang.String = var1.element as java.lang.String;
   var var6: StringBuilder = new StringBuilder();
   var6.append(var2);
   var6.append("_(");
   var6.append(var4);
   var6.append(')');
   var6.append(var3);
   var0.element = new File(var7, var6.toString());
   var var8: File;
   if ((var0.element as File).exists()) {
      var8 = file$rename(var0, var1, var2, var3, var4 + 1L);
   } else {
      var8 = var0.element as File;
   }

   return var8;
}

public fun Response.fileName(): String {
   var var2: java.lang.String = RequestExtensionKt.downloadFileName(var0.request());
   var var1: Boolean;
   if (var2 != null && !StringsKt.isBlank(var2)) {
      var1 = false;
   } else {
      var1 = true;
   }

   if (var1) {
      var2 = null;
   }

   if (var2 != null) {
      return var2;
   } else {
      var var10: java.lang.String = Response.header$default(var0, "Content-Disposition", null, 2, null);
      if (var10 != null) {
         var2 = StringsKt.substringAfter(var10, "filename=", "");
         if (StringsKt.isBlank(var2)) {
            var2 = null;
         }

         if (var2 != null) {
            return var2;
         }

         var10 = StringsKt.substringAfter(var10, "filename*=", "");
         var var7: CharArray = "UTF-8''".toCharArray();
         var2 = StringsKt.trimStart(var10, Arrays.copyOf(var7, var7.length));
         if (StringsKt.isBlank(var2)) {
            var2 = null;
         }

         if (var2 != null) {
            return var2;
         }
      }

      var10 = StringsKt.substringBefore$default(CollectionsKt.last(var0.request().url().pathSegments()) as java.lang.String, "?", null, 2, null);
      if (StringsKt.isBlank(var10)) {
         var var5: StringBuilder = new StringBuilder();
         var5.append("unknown_");
         var5.append(System.currentTimeMillis());
         var2 = var5.toString();
      } else {
         var2 = var10;
         if (RequestExtensionKt.downloadFileNameDecode(var0.request())) {
            try {
               var2 = URLDecoder.decode(var10, "UTF8");
            } catch (Exception var4) {
               var2 = var10;
            }
         }
      }

      return var2;
   }
}

