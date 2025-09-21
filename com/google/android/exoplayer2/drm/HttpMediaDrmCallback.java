package com.google.android.exoplayer2.drm;

import android.net.Uri;
import android.text.TextUtils;
import com.google.android.exoplayer2.upstream.DataSourceInputStream;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.google.android.exoplayer2.upstream.StatsDataSource;
import com.google.android.exoplayer2.upstream.DataSpec.Builder;
import com.google.android.exoplayer2.upstream.HttpDataSource.Factory;
import com.google.android.exoplayer2.upstream.HttpDataSource.InvalidResponseCodeException;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

public final class HttpMediaDrmCallback implements MediaDrmCallback {
   private static final int MAX_MANUAL_REDIRECTS = 5;
   private final Factory dataSourceFactory;
   private final String defaultLicenseUrl;
   private final boolean forceDefaultLicenseUrl;
   private final Map<String, String> keyRequestProperties;

   public HttpMediaDrmCallback(String var1, Factory var2) {
      this(var1, false, var2);
   }

   public HttpMediaDrmCallback(String var1, boolean var2, Factory var3) {
      boolean var4;
      if (var2 && TextUtils.isEmpty(var1)) {
         var4 = false;
      } else {
         var4 = true;
      }

      Assertions.checkArgument(var4);
      this.dataSourceFactory = var3;
      this.defaultLicenseUrl = var1;
      this.forceDefaultLicenseUrl = var2;
      this.keyRequestProperties = new HashMap<>();
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static byte[] executePost(Factory var0, String var1, byte[] var2, Map<String, String> var3) throws MediaDrmCallbackException {
      StatsDataSource var5 = new StatsDataSource(var0.createDataSource());
      DataSpec var55 = new Builder().setUri(var1).setHttpRequestHeaders(var3).setHttpMethod(2).setHttpBody(var2).setFlags(1).build();
      int var4 = 0;
      DataSpec var52 = var55;

      Exception var10000;
      while (true) {
         try {
            var56 = new DataSourceInputStream(var5, var52);
         } catch (Exception var51) {
            var10000 = var51;
            boolean var10001 = false;
            break;
         }

         label242: {
            label243: {
               try {
                  try {
                     var58 = Util.toByteArray(var56);
                     break label242;
                  } catch (InvalidResponseCodeException var49) {
                     var57 = var49;
                  }
               } catch (Throwable var50) {
                  var10000 = var50;
                  boolean var60 = false;
                  break label243;
               }

               String var6;
               try {
                  var6 = getRedirectUrl(var57, var4);
               } catch (Throwable var48) {
                  var10000 = var48;
                  boolean var61 = false;
                  break label243;
               }

               label223:
               if (var6 != null) {
                  var4++;

                  try {
                     var52 = var52.buildUpon().setUri(var6).build();
                  } catch (Throwable var47) {
                     var10000 = var47;
                     boolean var62 = false;
                     break label223;
                  }

                  try {
                     Util.closeQuietly(var56);
                     continue;
                  } catch (Exception var45) {
                     var10000 = var45;
                     boolean var63 = false;
                     break;
                  }
               } else {
                  label211:
                  try {
                     throw var57;
                  } catch (Throwable var44) {
                     var10000 = var44;
                     boolean var64 = false;
                     break label211;
                  }
               }
            }

            Throwable var53 = var10000;

            try {
               Util.closeQuietly(var56);
               throw var53;
            } catch (Exception var43) {
               var10000 = var43;
               boolean var65 = false;
               break;
            }
         }

         try {
            Util.closeQuietly(var56);
            return var58;
         } catch (Exception var46) {
            var10000 = var46;
            boolean var66 = false;
            break;
         }
      }

      Exception var54 = var10000;
      throw new MediaDrmCallbackException(var55, (Uri)Assertions.checkNotNull(var5.getLastOpenedUri()), var5.getResponseHeaders(), var5.getBytesRead(), var54);
   }

   private static String getRedirectUrl(InvalidResponseCodeException var0, int var1) {
      boolean var4;
      if ((var0.responseCode == 307 || var0.responseCode == 308) && var1 < 5) {
         var4 = true;
      } else {
         var4 = false;
      }

      if (!var4) {
         return null;
      } else {
         Map var2 = var0.headerFields;
         if (var2 != null) {
            List var3 = (List)var2.get("Location");
            if (var3 != null && !var3.isEmpty()) {
               return (String)var3.get(0);
            }
         }

         return null;
      }
   }

   public void clearAllKeyRequestProperties() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 00: aload 0
      // 01: getfield com/google/android/exoplayer2/drm/HttpMediaDrmCallback.keyRequestProperties Ljava/util/Map;
      // 04: astore 1
      // 05: aload 1
      // 06: monitorenter
      // 07: aload 0
      // 08: getfield com/google/android/exoplayer2/drm/HttpMediaDrmCallback.keyRequestProperties Ljava/util/Map;
      // 0b: invokeinterface java/util/Map.clear ()V 1
      // 10: aload 1
      // 11: monitorexit
      // 12: return
      // 13: astore 2
      // 14: aload 1
      // 15: monitorexit
      // 16: aload 2
      // 17: athrow
   }

   public void clearKeyRequestProperty(String param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 00: aload 1
      // 01: invokestatic com/google/android/exoplayer2/util/Assertions.checkNotNull (Ljava/lang/Object;)Ljava/lang/Object;
      // 04: pop
      // 05: aload 0
      // 06: getfield com/google/android/exoplayer2/drm/HttpMediaDrmCallback.keyRequestProperties Ljava/util/Map;
      // 09: astore 2
      // 0a: aload 2
      // 0b: monitorenter
      // 0c: aload 0
      // 0d: getfield com/google/android/exoplayer2/drm/HttpMediaDrmCallback.keyRequestProperties Ljava/util/Map;
      // 10: aload 1
      // 11: invokeinterface java/util/Map.remove (Ljava/lang/Object;)Ljava/lang/Object; 2
      // 16: pop
      // 17: aload 2
      // 18: monitorexit
      // 19: return
      // 1a: astore 1
      // 1b: aload 2
      // 1c: monitorexit
      // 1d: aload 1
      // 1e: athrow
   }

   @Override
   public byte[] executeKeyRequest(UUID param1, ExoMediaDrm.KeyRequest param2) throws MediaDrmCallbackException {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 00: aload 2
      // 01: invokevirtual com/google/android/exoplayer2/drm/ExoMediaDrm$KeyRequest.getLicenseServerUrl ()Ljava/lang/String;
      // 04: astore 3
      // 05: aload 0
      // 06: getfield com/google/android/exoplayer2/drm/HttpMediaDrmCallback.forceDefaultLicenseUrl Z
      // 09: ifne 16
      // 0c: aload 3
      // 0d: astore 4
      // 0f: aload 3
      // 10: invokestatic android/text/TextUtils.isEmpty (Ljava/lang/CharSequence;)Z
      // 13: ifeq 1c
      // 16: aload 0
      // 17: getfield com/google/android/exoplayer2/drm/HttpMediaDrmCallback.defaultLicenseUrl Ljava/lang/String;
      // 1a: astore 4
      // 1c: aload 4
      // 1e: invokestatic android/text/TextUtils.isEmpty (Ljava/lang/CharSequence;)Z
      // 21: ifne 9a
      // 24: new java/util/HashMap
      // 27: dup
      // 28: invokespecial java/util/HashMap.<init> ()V
      // 2b: astore 5
      // 2d: getstatic com/google/android/exoplayer2/C.PLAYREADY_UUID Ljava/util/UUID;
      // 30: aload 1
      // 31: invokevirtual java/util/UUID.equals (Ljava/lang/Object;)Z
      // 34: ifeq 3d
      // 37: ldc "text/xml"
      // 39: astore 3
      // 3a: goto 50
      // 3d: getstatic com/google/android/exoplayer2/C.CLEARKEY_UUID Ljava/util/UUID;
      // 40: aload 1
      // 41: invokevirtual java/util/UUID.equals (Ljava/lang/Object;)Z
      // 44: ifeq 4d
      // 47: ldc "application/json"
      // 49: astore 3
      // 4a: goto 50
      // 4d: ldc "application/octet-stream"
      // 4f: astore 3
      // 50: aload 5
      // 52: ldc "Content-Type"
      // 54: aload 3
      // 55: invokeinterface java/util/Map.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; 3
      // 5a: pop
      // 5b: getstatic com/google/android/exoplayer2/C.PLAYREADY_UUID Ljava/util/UUID;
      // 5e: aload 1
      // 5f: invokevirtual java/util/UUID.equals (Ljava/lang/Object;)Z
      // 62: ifeq 71
      // 65: aload 5
      // 67: ldc "SOAPAction"
      // 69: ldc "http://schemas.microsoft.com/DRM/2007/03/protocols/AcquireLicense"
      // 6b: invokeinterface java/util/Map.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; 3
      // 70: pop
      // 71: aload 0
      // 72: getfield com/google/android/exoplayer2/drm/HttpMediaDrmCallback.keyRequestProperties Ljava/util/Map;
      // 75: astore 1
      // 76: aload 1
      // 77: monitorenter
      // 78: aload 5
      // 7a: aload 0
      // 7b: getfield com/google/android/exoplayer2/drm/HttpMediaDrmCallback.keyRequestProperties Ljava/util/Map;
      // 7e: invokeinterface java/util/Map.putAll (Ljava/util/Map;)V 2
      // 83: aload 1
      // 84: monitorexit
      // 85: aload 0
      // 86: getfield com/google/android/exoplayer2/drm/HttpMediaDrmCallback.dataSourceFactory Lcom/google/android/exoplayer2/upstream/HttpDataSource$Factory;
      // 89: aload 4
      // 8b: aload 2
      // 8c: invokevirtual com/google/android/exoplayer2/drm/ExoMediaDrm$KeyRequest.getData ()[B
      // 8f: aload 5
      // 91: invokestatic com/google/android/exoplayer2/drm/HttpMediaDrmCallback.executePost (Lcom/google/android/exoplayer2/upstream/HttpDataSource$Factory;Ljava/lang/String;[BLjava/util/Map;)[B
      // 94: areturn
      // 95: astore 2
      // 96: aload 1
      // 97: monitorexit
      // 98: aload 2
      // 99: athrow
      // 9a: new com/google/android/exoplayer2/drm/MediaDrmCallbackException
      // 9d: dup
      // 9e: new com/google/android/exoplayer2/upstream/DataSpec$Builder
      // a1: dup
      // a2: invokespecial com/google/android/exoplayer2/upstream/DataSpec$Builder.<init> ()V
      // a5: getstatic android/net/Uri.EMPTY Landroid/net/Uri;
      // a8: invokevirtual com/google/android/exoplayer2/upstream/DataSpec$Builder.setUri (Landroid/net/Uri;)Lcom/google/android/exoplayer2/upstream/DataSpec$Builder;
      // ab: invokevirtual com/google/android/exoplayer2/upstream/DataSpec$Builder.build ()Lcom/google/android/exoplayer2/upstream/DataSpec;
      // ae: getstatic android/net/Uri.EMPTY Landroid/net/Uri;
      // b1: invokestatic com/google/common/collect/ImmutableMap.of ()Lcom/google/common/collect/ImmutableMap;
      // b4: lconst_0
      // b5: new java/lang/IllegalStateException
      // b8: dup
      // b9: ldc "No license URL"
      // bb: invokespecial java/lang/IllegalStateException.<init> (Ljava/lang/String;)V
      // be: invokespecial com/google/android/exoplayer2/drm/MediaDrmCallbackException.<init> (Lcom/google/android/exoplayer2/upstream/DataSpec;Landroid/net/Uri;Ljava/util/Map;JLjava/lang/Throwable;)V
      // c1: athrow
   }

   @Override
   public byte[] executeProvisionRequest(UUID var1, ExoMediaDrm.ProvisionRequest var2) throws MediaDrmCallbackException {
      String var4 = var2.getDefaultUrl();
      String var6 = Util.fromUtf8Bytes(var2.getData());
      StringBuilder var3 = new StringBuilder(String.valueOf(var4).length() + 15 + String.valueOf(var6).length());
      var3.append(var4);
      var3.append("&signedRequest=");
      var3.append(var6);
      String var5 = var3.toString();
      return executePost(this.dataSourceFactory, var5, null, Collections.emptyMap());
   }

   public void setKeyRequestProperty(String param1, String param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 00: aload 1
      // 01: invokestatic com/google/android/exoplayer2/util/Assertions.checkNotNull (Ljava/lang/Object;)Ljava/lang/Object;
      // 04: pop
      // 05: aload 2
      // 06: invokestatic com/google/android/exoplayer2/util/Assertions.checkNotNull (Ljava/lang/Object;)Ljava/lang/Object;
      // 09: pop
      // 0a: aload 0
      // 0b: getfield com/google/android/exoplayer2/drm/HttpMediaDrmCallback.keyRequestProperties Ljava/util/Map;
      // 0e: astore 3
      // 0f: aload 3
      // 10: monitorenter
      // 11: aload 0
      // 12: getfield com/google/android/exoplayer2/drm/HttpMediaDrmCallback.keyRequestProperties Ljava/util/Map;
      // 15: aload 1
      // 16: aload 2
      // 17: invokeinterface java/util/Map.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; 3
      // 1c: pop
      // 1d: aload 3
      // 1e: monitorexit
      // 1f: return
      // 20: astore 1
      // 21: aload 3
      // 22: monitorexit
      // 23: aload 1
      // 24: athrow
   }
}
