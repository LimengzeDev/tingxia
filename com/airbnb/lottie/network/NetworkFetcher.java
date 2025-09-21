package com.airbnb.lottie.network;

import android.util.Pair;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.LottieCompositionFactory;
import com.airbnb.lottie.LottieResult;
import com.airbnb.lottie.utils.Logger;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.zip.ZipInputStream;

public class NetworkFetcher {
   private final LottieNetworkFetcher fetcher;
   private final NetworkCache networkCache;

   public NetworkFetcher(NetworkCache var1, LottieNetworkFetcher var2) {
      this.networkCache = var1;
      this.fetcher = var2;
   }

   private LottieComposition fetchFromCache(String var1, String var2) {
      if (var2 == null) {
         return null;
      } else {
         Pair var3 = this.networkCache.fetch(var1);
         if (var3 == null) {
            return null;
         } else {
            FileExtension var5 = (FileExtension)var3.first;
            InputStream var6 = (InputStream)var3.second;
            LottieResult var4;
            if (var5 == FileExtension.ZIP) {
               var4 = LottieCompositionFactory.fromZipStreamSync(new ZipInputStream(var6), var1);
            } else {
               var4 = LottieCompositionFactory.fromJsonInputStreamSync(var6, var1);
            }

            return var4.getValue() != null ? (LottieComposition)var4.getValue() : null;
         }
      }
   }

   private LottieResult<LottieComposition> fetchFromNetwork(String param1, String param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: new java/lang/StringBuilder
      // 003: dup
      // 004: invokespecial java/lang/StringBuilder.<init> ()V
      // 007: astore 4
      // 009: aload 4
      // 00b: ldc "Fetching "
      // 00d: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 010: pop
      // 011: aload 4
      // 013: aload 1
      // 014: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 017: pop
      // 018: aload 4
      // 01a: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 01d: invokestatic com/airbnb/lottie/utils/Logger.debug (Ljava/lang/String;)V
      // 020: aconst_null
      // 021: astore 5
      // 023: aconst_null
      // 024: astore 4
      // 026: aload 0
      // 027: getfield com/airbnb/lottie/network/NetworkFetcher.fetcher Lcom/airbnb/lottie/network/LottieNetworkFetcher;
      // 02a: aload 1
      // 02b: invokeinterface com/airbnb/lottie/network/LottieNetworkFetcher.fetchSync (Ljava/lang/String;)Lcom/airbnb/lottie/network/LottieFetchResult; 2
      // 030: astore 6
      // 032: aload 6
      // 034: astore 4
      // 036: aload 6
      // 038: astore 5
      // 03a: aload 6
      // 03c: invokeinterface com/airbnb/lottie/network/LottieFetchResult.isSuccessful ()Z 1
      // 041: ifeq 0d3
      // 044: aload 6
      // 046: astore 4
      // 048: aload 6
      // 04a: astore 5
      // 04c: aload 0
      // 04d: aload 1
      // 04e: aload 6
      // 050: invokeinterface com/airbnb/lottie/network/LottieFetchResult.bodyByteStream ()Ljava/io/InputStream; 1
      // 055: aload 6
      // 057: invokeinterface com/airbnb/lottie/network/LottieFetchResult.contentType ()Ljava/lang/String; 1
      // 05c: aload 2
      // 05d: invokespecial com/airbnb/lottie/network/NetworkFetcher.fromInputStream (Ljava/lang/String;Ljava/io/InputStream;Ljava/lang/String;Ljava/lang/String;)Lcom/airbnb/lottie/LottieResult;
      // 060: astore 1
      // 061: aload 6
      // 063: astore 4
      // 065: aload 6
      // 067: astore 5
      // 069: new java/lang/StringBuilder
      // 06c: astore 2
      // 06d: aload 6
      // 06f: astore 4
      // 071: aload 6
      // 073: astore 5
      // 075: aload 2
      // 076: invokespecial java/lang/StringBuilder.<init> ()V
      // 079: aload 6
      // 07b: astore 4
      // 07d: aload 6
      // 07f: astore 5
      // 081: aload 2
      // 082: ldc "Completed fetch from network. Success: "
      // 084: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 087: pop
      // 088: aload 6
      // 08a: astore 4
      // 08c: aload 6
      // 08e: astore 5
      // 090: aload 1
      // 091: invokevirtual com/airbnb/lottie/LottieResult.getValue ()Ljava/lang/Object;
      // 094: ifnull 09c
      // 097: bipush 1
      // 098: istore 3
      // 099: goto 09e
      // 09c: bipush 0
      // 09d: istore 3
      // 09e: aload 6
      // 0a0: astore 4
      // 0a2: aload 6
      // 0a4: astore 5
      // 0a6: aload 2
      // 0a7: iload 3
      // 0a8: invokevirtual java/lang/StringBuilder.append (Z)Ljava/lang/StringBuilder;
      // 0ab: pop
      // 0ac: aload 6
      // 0ae: astore 4
      // 0b0: aload 6
      // 0b2: astore 5
      // 0b4: aload 2
      // 0b5: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 0b8: invokestatic com/airbnb/lottie/utils/Logger.debug (Ljava/lang/String;)V
      // 0bb: aload 6
      // 0bd: ifnull 0d1
      // 0c0: aload 6
      // 0c2: invokeinterface com/airbnb/lottie/network/LottieFetchResult.close ()V 1
      // 0c7: goto 0d1
      // 0ca: astore 2
      // 0cb: ldc "LottieFetchResult close failed "
      // 0cd: aload 2
      // 0ce: invokestatic com/airbnb/lottie/utils/Logger.warning (Ljava/lang/String;Ljava/lang/Throwable;)V
      // 0d1: aload 1
      // 0d2: areturn
      // 0d3: aload 6
      // 0d5: astore 4
      // 0d7: aload 6
      // 0d9: astore 5
      // 0db: new java/lang/IllegalArgumentException
      // 0de: astore 1
      // 0df: aload 6
      // 0e1: astore 4
      // 0e3: aload 6
      // 0e5: astore 5
      // 0e7: aload 1
      // 0e8: aload 6
      // 0ea: invokeinterface com/airbnb/lottie/network/LottieFetchResult.error ()Ljava/lang/String; 1
      // 0ef: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 0f2: aload 6
      // 0f4: astore 4
      // 0f6: aload 6
      // 0f8: astore 5
      // 0fa: new com/airbnb/lottie/LottieResult
      // 0fd: dup
      // 0fe: aload 1
      // 0ff: invokespecial com/airbnb/lottie/LottieResult.<init> (Ljava/lang/Throwable;)V
      // 102: astore 1
      // 103: aload 6
      // 105: ifnull 119
      // 108: aload 6
      // 10a: invokeinterface com/airbnb/lottie/network/LottieFetchResult.close ()V 1
      // 10f: goto 119
      // 112: astore 2
      // 113: ldc "LottieFetchResult close failed "
      // 115: aload 2
      // 116: invokestatic com/airbnb/lottie/utils/Logger.warning (Ljava/lang/String;Ljava/lang/Throwable;)V
      // 119: aload 1
      // 11a: areturn
      // 11b: astore 1
      // 11c: goto 145
      // 11f: astore 1
      // 120: aload 5
      // 122: astore 4
      // 124: new com/airbnb/lottie/LottieResult
      // 127: dup
      // 128: aload 1
      // 129: invokespecial com/airbnb/lottie/LottieResult.<init> (Ljava/lang/Throwable;)V
      // 12c: astore 1
      // 12d: aload 5
      // 12f: ifnull 143
      // 132: aload 5
      // 134: invokeinterface com/airbnb/lottie/network/LottieFetchResult.close ()V 1
      // 139: goto 143
      // 13c: astore 2
      // 13d: ldc "LottieFetchResult close failed "
      // 13f: aload 2
      // 140: invokestatic com/airbnb/lottie/utils/Logger.warning (Ljava/lang/String;Ljava/lang/Throwable;)V
      // 143: aload 1
      // 144: areturn
      // 145: aload 4
      // 147: ifnull 15b
      // 14a: aload 4
      // 14c: invokeinterface com/airbnb/lottie/network/LottieFetchResult.close ()V 1
      // 151: goto 15b
      // 154: astore 2
      // 155: ldc "LottieFetchResult close failed "
      // 157: aload 2
      // 158: invokestatic com/airbnb/lottie/utils/Logger.warning (Ljava/lang/String;Ljava/lang/Throwable;)V
      // 15b: aload 1
      // 15c: athrow
   }

   private LottieResult<LottieComposition> fromInputStream(String var1, InputStream var2, String var3, String var4) throws IOException {
      String var5 = var3;
      if (var3 == null) {
         var5 = "application/json";
      }

      FileExtension var6;
      LottieResult var7;
      if (!var5.contains("application/zip")
         && !var5.contains("application/x-zip")
         && !var5.contains("application/x-zip-compressed")
         && !var1.split("\\?")[0].endsWith(".lottie")) {
         Logger.debug("Received json response.");
         FileExtension var9 = FileExtension.JSON;
         var7 = this.fromJsonStream(var1, var2, var4);
         var6 = var9;
      } else {
         Logger.debug("Handling zip response.");
         FileExtension var8 = FileExtension.ZIP;
         var7 = this.fromZipStream(var1, var2, var4);
         var6 = var8;
      }

      if (var4 != null && var7.getValue() != null) {
         this.networkCache.renameTempFile(var1, var6);
      }

      return var7;
   }

   private LottieResult<LottieComposition> fromJsonStream(String var1, InputStream var2, String var3) throws IOException {
      return var3 == null
         ? LottieCompositionFactory.fromJsonInputStreamSync(var2, null)
         : LottieCompositionFactory.fromJsonInputStreamSync(
            new FileInputStream(this.networkCache.writeTempCacheFile(var1, var2, FileExtension.JSON).getAbsolutePath()), var1
         );
   }

   private LottieResult<LottieComposition> fromZipStream(String var1, InputStream var2, String var3) throws IOException {
      return var3 == null
         ? LottieCompositionFactory.fromZipStreamSync(new ZipInputStream(var2), null)
         : LottieCompositionFactory.fromZipStreamSync(
            new ZipInputStream(new FileInputStream(this.networkCache.writeTempCacheFile(var1, var2, FileExtension.ZIP))), var1
         );
   }

   public LottieResult<LottieComposition> fetchSync(String var1, String var2) {
      LottieComposition var3 = this.fetchFromCache(var1, var2);
      if (var3 != null) {
         return new LottieResult<>(var3);
      } else {
         StringBuilder var4 = new StringBuilder();
         var4.append("Animation for ");
         var4.append(var1);
         var4.append(" not found in cache. Fetching from network.");
         Logger.debug(var4.toString());
         return this.fetchFromNetwork(var1, var2);
      }
   }
}
