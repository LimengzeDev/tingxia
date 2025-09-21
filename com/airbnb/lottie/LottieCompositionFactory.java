package com.airbnb.lottie;

import android.content.Context;
import android.content.res.Resources.NotFoundException;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.airbnb.lottie.model.LottieCompositionCache;
import com.airbnb.lottie.parser.moshi.JsonReader;
import com.airbnb.lottie.utils.Logger;
import com.airbnb.lottie.utils.Utils;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import okio.BufferedSource;
import okio.Okio;
import org.json.JSONObject;

public class LottieCompositionFactory {
   private static final byte[] MAGIC = new byte[]{80, 75, 3, 4};
   private static final Map<String, LottieTask<LottieComposition>> taskCache = new HashMap<>();

   private LottieCompositionFactory() {
   }

   private static LottieTask<LottieComposition> cache(String var0, Callable<LottieResult<LottieComposition>> var1) {
      LottieComposition var2;
      if (var0 == null) {
         var2 = null;
      } else {
         var2 = LottieCompositionCache.getInstance().get(var0);
      }

      if (var2 != null) {
         return new LottieTask<>(new LottieCompositionFactory$$ExternalSyntheticLambda5(var2));
      } else {
         if (var0 != null) {
            Map var4 = taskCache;
            if (var4.containsKey(var0)) {
               return (LottieTask<LottieComposition>)var4.get(var0);
            }
         }

         LottieTask var5 = new LottieTask(var1);
         if (var0 != null) {
            AtomicBoolean var3 = new AtomicBoolean(false);
            var5.addListener(new LottieCompositionFactory$$ExternalSyntheticLambda0(var0, var3));
            var5.addFailureListener(new LottieCompositionFactory$$ExternalSyntheticLambda2(var0, var3));
            if (!var3.get()) {
               taskCache.put(var0, var5);
            }
         }

         return var5;
      }
   }

   public static void clearCache(Context var0) {
      taskCache.clear();
      LottieCompositionCache.getInstance().clear();
      L.networkCache(var0).clear();
   }

   private static LottieImageAsset findImageAssetForFileName(LottieComposition var0, String var1) {
      for (LottieImageAsset var2 : var0.getImages().values()) {
         if (var2.getFileName().equals(var1)) {
            return var2;
         }
      }

      return null;
   }

   public static LottieTask<LottieComposition> fromAsset(Context var0, String var1) {
      StringBuilder var2 = new StringBuilder();
      var2.append("asset_");
      var2.append(var1);
      return fromAsset(var0, var1, var2.toString());
   }

   public static LottieTask<LottieComposition> fromAsset(Context var0, String var1, String var2) {
      return cache(var2, new LottieCompositionFactory$$ExternalSyntheticLambda3(var0.getApplicationContext(), var1, var2));
   }

   public static LottieResult<LottieComposition> fromAssetSync(Context var0, String var1) {
      StringBuilder var2 = new StringBuilder();
      var2.append("asset_");
      var2.append(var1);
      return fromAssetSync(var0, var1, var2.toString());
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   public static LottieResult<LottieComposition> fromAssetSync(Context var0, String var1, String var2) {
      IOException var10000;
      label31: {
         label33: {
            try {
               if (!var1.endsWith(".zip") && !var1.endsWith(".lottie")) {
                  break label33;
               }
            } catch (IOException var6) {
               var10000 = var6;
               boolean var10001 = false;
               break label31;
            }

            try {
               ZipInputStream var3 = new ZipInputStream(var0.getAssets().open(var1));
               return fromZipStreamSync(var3, var2);
            } catch (IOException var5) {
               var10000 = var5;
               boolean var8 = false;
               break label31;
            }
         }

         try {
            return fromJsonInputStreamSync(var0.getAssets().open(var1), var2);
         } catch (IOException var4) {
            var10000 = var4;
            boolean var9 = false;
         }
      }

      IOException var7 = var10000;
      return new LottieResult<>(var7);
   }

   @Deprecated
   public static LottieTask<LottieComposition> fromJson(JSONObject var0, String var1) {
      return cache(var1, new LottieCompositionFactory$$ExternalSyntheticLambda1(var0, var1));
   }

   public static LottieTask<LottieComposition> fromJsonInputStream(InputStream var0, String var1) {
      return cache(var1, new LottieCompositionFactory$$ExternalSyntheticLambda7(var0, var1));
   }

   public static LottieResult<LottieComposition> fromJsonInputStreamSync(InputStream var0, String var1) {
      return fromJsonInputStreamSync(var0, var1, true);
   }

   private static LottieResult<LottieComposition> fromJsonInputStreamSync(InputStream var0, String var1, boolean var2) {
      try {
         var5 = fromJsonReaderSync(JsonReader.of(Okio.buffer(Okio.source(var0))), var1);
      } finally {
         if (var2) {
            Utils.closeQuietly(var0);
         }
      }

      return var5;
   }

   public static LottieTask<LottieComposition> fromJsonReader(JsonReader var0, String var1) {
      return cache(var1, new LottieCompositionFactory$$ExternalSyntheticLambda6(var0, var1));
   }

   public static LottieResult<LottieComposition> fromJsonReaderSync(JsonReader var0, String var1) {
      return fromJsonReaderSyncInternal(var0, var1, true);
   }

   private static LottieResult<LottieComposition> fromJsonReaderSyncInternal(JsonReader param0, String param1, boolean param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: aload 0
      // 01: invokestatic com/airbnb/lottie/parser/LottieCompositionMoshiParser.parse (Lcom/airbnb/lottie/parser/moshi/JsonReader;)Lcom/airbnb/lottie/LottieComposition;
      // 04: astore 3
      // 05: aload 1
      // 06: ifnull 11
      // 09: invokestatic com/airbnb/lottie/model/LottieCompositionCache.getInstance ()Lcom/airbnb/lottie/model/LottieCompositionCache;
      // 0c: aload 1
      // 0d: aload 3
      // 0e: invokevirtual com/airbnb/lottie/model/LottieCompositionCache.put (Ljava/lang/String;Lcom/airbnb/lottie/LottieComposition;)V
      // 11: new com/airbnb/lottie/LottieResult
      // 14: dup
      // 15: aload 3
      // 16: invokespecial com/airbnb/lottie/LottieResult.<init> (Ljava/lang/Object;)V
      // 19: astore 1
      // 1a: iload 2
      // 1b: ifeq 22
      // 1e: aload 0
      // 1f: invokestatic com/airbnb/lottie/utils/Utils.closeQuietly (Ljava/io/Closeable;)V
      // 22: aload 1
      // 23: areturn
      // 24: astore 1
      // 25: goto 3c
      // 28: astore 1
      // 29: new com/airbnb/lottie/LottieResult
      // 2c: dup
      // 2d: aload 1
      // 2e: invokespecial com/airbnb/lottie/LottieResult.<init> (Ljava/lang/Throwable;)V
      // 31: astore 1
      // 32: iload 2
      // 33: ifeq 3a
      // 36: aload 0
      // 37: invokestatic com/airbnb/lottie/utils/Utils.closeQuietly (Ljava/io/Closeable;)V
      // 3a: aload 1
      // 3b: areturn
      // 3c: iload 2
      // 3d: ifeq 44
      // 40: aload 0
      // 41: invokestatic com/airbnb/lottie/utils/Utils.closeQuietly (Ljava/io/Closeable;)V
      // 44: aload 1
      // 45: athrow
   }

   public static LottieTask<LottieComposition> fromJsonString(String var0, String var1) {
      return cache(var1, new LottieCompositionFactory$$ExternalSyntheticLambda8(var0, var1));
   }

   public static LottieResult<LottieComposition> fromJsonStringSync(String var0, String var1) {
      return fromJsonReaderSync(JsonReader.of(Okio.buffer(Okio.source(new ByteArrayInputStream(var0.getBytes())))), var1);
   }

   @Deprecated
   public static LottieResult<LottieComposition> fromJsonSync(JSONObject var0, String var1) {
      return fromJsonStringSync(var0.toString(), var1);
   }

   public static LottieTask<LottieComposition> fromRawRes(Context var0, int var1) {
      return fromRawRes(var0, var1, rawResCacheKey(var0, var1));
   }

   public static LottieTask<LottieComposition> fromRawRes(Context var0, int var1, String var2) {
      return cache(var2, new LottieCompositionFactory$$ExternalSyntheticLambda9(new WeakReference<>(var0), var0.getApplicationContext(), var1, var2));
   }

   public static LottieResult<LottieComposition> fromRawResSync(Context var0, int var1) {
      return fromRawResSync(var0, var1, rawResCacheKey(var0, var1));
   }

   public static LottieResult<LottieComposition> fromRawResSync(Context var0, int var1, String var2) {
      try {
         BufferedSource var5 = Okio.buffer(Okio.source(var0.getResources().openRawResource(var1)));
         if (isZipCompressed(var5)) {
            ZipInputStream var3 = new ZipInputStream(var5.inputStream());
            return fromZipStreamSync(var3, var2);
         } else {
            return fromJsonInputStreamSync(var5.inputStream(), var2);
         }
      } catch (NotFoundException var4) {
         return new LottieResult<>(var4);
      }
   }

   public static LottieTask<LottieComposition> fromUrl(Context var0, String var1) {
      StringBuilder var2 = new StringBuilder();
      var2.append("url_");
      var2.append(var1);
      return fromUrl(var0, var1, var2.toString());
   }

   public static LottieTask<LottieComposition> fromUrl(Context var0, String var1, String var2) {
      return cache(var2, new LottieCompositionFactory$$ExternalSyntheticLambda4(var0, var1, var2));
   }

   public static LottieResult<LottieComposition> fromUrlSync(Context var0, String var1) {
      return fromUrlSync(var0, var1, var1);
   }

   public static LottieResult<LottieComposition> fromUrlSync(Context var0, String var1, String var2) {
      LottieResult var3 = L.networkFetcher(var0).fetchSync(var1, var2);
      if (var2 != null && var3.getValue() != null) {
         LottieCompositionCache.getInstance().put(var2, (LottieComposition)var3.getValue());
      }

      return var3;
   }

   public static LottieTask<LottieComposition> fromZipStream(ZipInputStream var0, String var1) {
      return cache(var1, new LottieCompositionFactory$$ExternalSyntheticLambda10(var0, var1));
   }

   public static LottieResult<LottieComposition> fromZipStreamSync(ZipInputStream var0, String var1) {
      try {
         var4 = fromZipStreamSyncInternal(var0, var1);
      } finally {
         Utils.closeQuietly(var0);
      }

      return var4;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   private static LottieResult<LottieComposition> fromZipStreamSyncInternal(ZipInputStream var0, String var1) {
      HashMap var4 = new HashMap();

      IOException var10000;
      label127: {
         ZipEntry var3;
         try {
            var3 = var0.getNextEntry();
         } catch (IOException var13) {
            var10000 = var13;
            boolean var10001 = false;
            break label127;
         }

         LottieComposition var2 = null;

         while (true) {
            if (var3 == null) {
               if (var2 == null) {
                  return new LottieResult<>(new IllegalArgumentException("Unable to parse composition"));
               }

               for (Entry var19 : var4.entrySet()) {
                  LottieImageAsset var15 = findImageAssetForFileName(var2, (String)var19.getKey());
                  if (var15 != null) {
                     var15.setBitmap(Utils.resizeBitmapIfNeeded((Bitmap)var19.getValue(), var15.getWidth(), var15.getHeight()));
                  }
               }

               for (Entry var16 : var2.getImages().entrySet()) {
                  if (((LottieImageAsset)var16.getValue()).getBitmap() == null) {
                     StringBuilder var17 = new StringBuilder();
                     var17.append("There is no image for ");
                     var17.append(((LottieImageAsset)var16.getValue()).getFileName());
                     return new LottieResult<>(new IllegalStateException(var17.toString()));
                  }
               }

               if (var1 != null) {
                  LottieCompositionCache.getInstance().put(var1, var2);
               }

               return new LottieResult<>(var2);
            }

            label136: {
               String var5;
               try {
                  var5 = var3.getName();
                  if (var5.contains("__MACOSX")) {
                     var0.closeEntry();
                     break label136;
                  }
               } catch (IOException var12) {
                  var10000 = var12;
                  boolean var22 = false;
                  break;
               }

               try {
                  if (var3.getName().equalsIgnoreCase("manifest.json")) {
                     var0.closeEntry();
                     break label136;
                  }
               } catch (IOException var11) {
                  var10000 = var11;
                  boolean var23 = false;
                  break;
               }

               try {
                  if (var3.getName().contains(".json")) {
                     var2 = fromJsonReaderSyncInternal(JsonReader.of(Okio.buffer(Okio.source(var0))), null, false).getValue();
                     break label136;
                  }
               } catch (IOException var10) {
                  var10000 = var10;
                  boolean var24 = false;
                  break;
               }

               label139: {
                  label89:
                  try {
                     if (!var5.contains(".png") && !var5.contains(".webp") && !var5.contains(".jpg") && !var5.contains(".jpeg")) {
                        break label89;
                     }
                     break label139;
                  } catch (IOException var9) {
                     var10000 = var9;
                     boolean var25 = false;
                     break;
                  }

                  try {
                     var0.closeEntry();
                     break label136;
                  } catch (IOException var8) {
                     var10000 = var8;
                     boolean var27 = false;
                     break;
                  }
               }

               try {
                  String[] var18 = var5.split("/");
                  var4.put(var18[var18.length - 1], BitmapFactory.decodeStream(var0));
               } catch (IOException var7) {
                  var10000 = var7;
                  boolean var26 = false;
                  break;
               }
            }

            try {
               var3 = var0.getNextEntry();
            } catch (IOException var6) {
               var10000 = var6;
               boolean var28 = false;
               break;
            }
         }
      }

      IOException var14 = var10000;
      return new LottieResult<>(var14);
   }

   private static boolean isNightMode(Context var0) {
      boolean var1;
      if ((var0.getResources().getConfiguration().uiMode & 48) == 32) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   private static Boolean isZipCompressed(BufferedSource var0) {
      Exception var10000;
      label50: {
         int var2;
         byte[] var4;
         try {
            var0 = var0.peek();
            var4 = MAGIC;
            var2 = var4.length;
         } catch (NoSuchMethodError var7) {
            boolean var13 = false;
            return false;
         } catch (Exception var8) {
            var10000 = var8;
            boolean var10001 = false;
            break label50;
         }

         int var1 = 0;

         while (true) {
            if (var1 >= var2) {
               try {
                  var0.close();
                  return true;
               } catch (NoSuchMethodError var5) {
                  boolean var17 = false;
                  return false;
               } catch (Exception var6) {
                  var10000 = var6;
                  boolean var16 = false;
                  break;
               }
            }

            byte var3 = var4[var1];

            try {
               if (var0.readByte() != var3) {
                  return false;
               }
            } catch (NoSuchMethodError var9) {
               boolean var15 = false;
               return false;
            } catch (Exception var10) {
               var10000 = var10;
               boolean var14 = false;
               break;
            }

            var1++;
         }
      }

      Exception var12 = var10000;
      Logger.error("Failed to check zip file header", var12);
      return false;
   }

   private static String rawResCacheKey(Context var0, int var1) {
      StringBuilder var2 = new StringBuilder();
      var2.append("rawRes");
      String var3;
      if (isNightMode(var0)) {
         var3 = "_night_";
      } else {
         var3 = "_day_";
      }

      var2.append(var3);
      var2.append(var1);
      return var2.toString();
   }

   public static void setMaxCacheSize(int var0) {
      LottieCompositionCache.getInstance().resize(var0);
   }
}
