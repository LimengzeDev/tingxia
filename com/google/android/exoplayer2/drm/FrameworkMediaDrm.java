package com.google.android.exoplayer2.drm;

import android.media.DeniedByServerException;
import android.media.MediaCrypto;
import android.media.MediaCryptoException;
import android.media.MediaDrm;
import android.media.MediaDrmException;
import android.media.NotProvisionedException;
import android.media.UnsupportedSchemeException;
import android.media.MediaDrm.PlaybackComponent;
import android.media.metrics.LogSessionId;
import android.os.PersistableBundle;
import android.text.TextUtils;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.analytics.PlayerId;
import com.google.android.exoplayer2.extractor.mp4.PsshAtomUtil;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.Util;
import com.google.common.base.Charsets;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

public final class FrameworkMediaDrm implements ExoMediaDrm {
   private static final String CENC_SCHEME_MIME_TYPE = "cenc";
   public static final ExoMediaDrm.Provider DEFAULT_PROVIDER = FrameworkMediaDrm$$ExternalSyntheticLambda3.INSTANCE;
   private static final String MOCK_LA_URL = "<LA_URL>https://x</LA_URL>";
   private static final String MOCK_LA_URL_VALUE = "https://x";
   private static final String TAG = "FrameworkMediaDrm";
   private static final int UTF_16_BYTES_PER_CHARACTER = 2;
   private final MediaDrm mediaDrm;
   private int referenceCount;
   private final UUID uuid;

   private FrameworkMediaDrm(UUID var1) throws UnsupportedSchemeException {
      Assertions.checkNotNull(var1);
      Assertions.checkArgument(C.COMMON_PSSH_UUID.equals(var1) ^ true, "Use C.CLEARKEY_UUID instead");
      this.uuid = var1;
      MediaDrm var2 = new MediaDrm(adjustUuid(var1));
      this.mediaDrm = var2;
      this.referenceCount = 1;
      if (C.WIDEVINE_UUID.equals(var1) && needsForceWidevineL3Workaround()) {
         forceWidevineL3(var2);
      }
   }

   private static byte[] addLaUrlAttributeIfMissing(byte[] var0) {
      ParsableByteArray var5 = new ParsableByteArray(var0);
      int var4 = var5.readLittleEndianInt();
      short var2 = var5.readLittleEndianShort();
      short var1 = var5.readLittleEndianShort();
      if (var2 == 1 && var1 == 1) {
         String var10 = var5.readString(var5.readLittleEndianShort(), Charsets.UTF_16LE);
         if (var10.contains("<LA_URL>")) {
            return var0;
         } else {
            int var3 = var10.indexOf("</DATA>");
            if (var3 == -1) {
               Log.w("FrameworkMediaDrm", "Could not find the </DATA> tag. Skipping LA_URL workaround.");
            }

            String var7 = var10.substring(0, var3);
            String var11 = var10.substring(var3);
            StringBuilder var6 = new StringBuilder(String.valueOf(var7).length() + 26 + String.valueOf(var11).length());
            var6.append(var7);
            var6.append("<LA_URL>https://x</LA_URL>");
            var6.append(var11);
            String var12 = var6.toString();
            var3 = var4 + 52;
            ByteBuffer var8 = ByteBuffer.allocate(var3);
            var8.order(ByteOrder.LITTLE_ENDIAN);
            var8.putInt(var3);
            var8.putShort((short)var2);
            var8.putShort((short)var1);
            var8.putShort((short)(var12.length() * 2));
            var8.put(var12.getBytes(Charsets.UTF_16LE));
            return var8.array();
         }
      } else {
         Log.i("FrameworkMediaDrm", "Unexpected record count or type. Skipping LA_URL workaround.");
         return var0;
      }
   }

   private static byte[] adjustRequestData(UUID var0, byte[] var1) {
      return C.CLEARKEY_UUID.equals(var0) ? ClearKeyUtil.adjustRequestData(var1) : var1;
   }

   private static byte[] adjustRequestInitData(UUID var0, byte[] var1) {
      byte[] var2 = var1;
      if (C.PLAYREADY_UUID.equals(var0)) {
         var2 = PsshAtomUtil.parseSchemeSpecificData(var1, var0);
         if (var2 != null) {
            var1 = var2;
         }

         var2 = PsshAtomUtil.buildPsshAtom(C.PLAYREADY_UUID, addLaUrlAttributeIfMissing(var1));
      }

      if (Util.SDK_INT < 23 && C.WIDEVINE_UUID.equals(var0)
         || C.PLAYREADY_UUID.equals(var0)
            && "Amazon".equals(Util.MANUFACTURER)
            && ("AFTB".equals(Util.MODEL) || "AFTS".equals(Util.MODEL) || "AFTM".equals(Util.MODEL) || "AFTT".equals(Util.MODEL))) {
         byte[] var3 = PsshAtomUtil.parseSchemeSpecificData(var2, var0);
         if (var3 != null) {
            return var3;
         }
      }

      return var2;
   }

   private static String adjustRequestMimeType(UUID var0, String var1) {
      return Util.SDK_INT >= 26 || !C.CLEARKEY_UUID.equals(var0) || !"video/mp4".equals(var1) && !"audio/mp4".equals(var1) ? var1 : "cenc";
   }

   private static UUID adjustUuid(UUID var0) {
      UUID var1 = var0;
      if (Util.SDK_INT < 27) {
         var1 = var0;
         if (C.CLEARKEY_UUID.equals(var0)) {
            var1 = C.COMMON_PSSH_UUID;
         }
      }

      return var1;
   }

   private static void forceWidevineL3(MediaDrm var0) {
      var0.setPropertyString("securityLevel", "L3");
   }

   private static DrmInitData.SchemeData getSchemeData(UUID var0, List<DrmInitData.SchemeData> var1) {
      if (!C.WIDEVINE_UUID.equals(var0)) {
         return (DrmInitData.SchemeData)var1.get(0);
      } else {
         if (Util.SDK_INT >= 28 && var1.size() > 1) {
            DrmInitData.SchemeData var7 = (DrmInitData.SchemeData)var1.get(0);
            int var3 = 0;
            int var2 = 0;

            while (true) {
               if (var3 >= var1.size()) {
                  var11 = true;
                  break;
               }

               DrmInitData.SchemeData var5 = (DrmInitData.SchemeData)var1.get(var3);
               byte[] var6 = (byte[])Assertions.checkNotNull(var5.data);
               if (!Util.areEqual(var5.mimeType, var7.mimeType)
                  || !Util.areEqual(var5.licenseServerUrl, var7.licenseServerUrl)
                  || !PsshAtomUtil.isPsshAtom(var6)) {
                  var11 = false;
                  break;
               }

               var2 += var6.length;
               var3++;
            }

            if (var11) {
               byte[] var15 = new byte[var2];
               var3 = 0;

               for (int var10 = 0; var3 < var1.size(); var3++) {
                  byte[] var14 = (byte[])Assertions.checkNotNull(((DrmInitData.SchemeData)var1.get(var3)).data);
                  int var4 = var14.length;
                  System.arraycopy(var14, 0, var15, var10, var4);
                  var10 += var4;
               }

               return var7.copyWithData(var15);
            }
         }

         for (int var9 = 0; var9 < var1.size(); var9++) {
            DrmInitData.SchemeData var8 = (DrmInitData.SchemeData)var1.get(var9);
            int var12 = PsshAtomUtil.parseVersion((byte[])Assertions.checkNotNull(var8.data));
            if (Util.SDK_INT < 23 && var12 == 0) {
               return var8;
            }

            if (Util.SDK_INT >= 23 && var12 == 1) {
               return var8;
            }
         }

         return (DrmInitData.SchemeData)var1.get(0);
      }
   }

   public static boolean isCryptoSchemeSupported(UUID var0) {
      return MediaDrm.isCryptoSchemeSupported(adjustUuid(var0));
   }

   private static boolean needsForceWidevineL3Workaround() {
      return "ASUS_Z00AD".equals(Util.MODEL);
   }

   public static FrameworkMediaDrm newInstance(UUID var0) throws UnsupportedDrmException {
      try {
         return new FrameworkMediaDrm(var0);
      } catch (UnsupportedSchemeException var1) {
         throw new UnsupportedDrmException(1, var1);
      } catch (Exception var2) {
         throw new UnsupportedDrmException(2, var2);
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public void acquire() {
      synchronized (this){} // $VF: monitorenter 

      label63: {
         Throwable var10000;
         label62: {
            boolean var1;
            label61: {
               label60: {
                  try {
                     if (this.referenceCount > 0) {
                        break label60;
                     }
                  } catch (Throwable var8) {
                     var10000 = var8;
                     boolean var10001 = false;
                     break label62;
                  }

                  var1 = false;
                  break label61;
               }

               var1 = true;
            }

            label54:
            try {
               Assertions.checkState(var1);
               this.referenceCount++;
               break label63;
            } catch (Throwable var7) {
               var10000 = var7;
               boolean var9 = false;
               break label54;
            }
         }

         Throwable var2 = var10000;
         // $VF: monitorexit
         throw var2;
      }

      // $VF: monitorexit
   }

   @Override
   public void closeSession(byte[] var1) {
      this.mediaDrm.closeSession(var1);
   }

   public FrameworkCryptoConfig createCryptoConfig(byte[] var1) throws MediaCryptoException {
      boolean var2;
      if (Util.SDK_INT < 21 && C.WIDEVINE_UUID.equals(this.uuid) && "L3".equals(this.getPropertyString("securityLevel"))) {
         var2 = true;
      } else {
         var2 = false;
      }

      return new FrameworkCryptoConfig(adjustUuid(this.uuid), var1, var2);
   }

   @Override
   public int getCryptoType() {
      return 2;
   }

   @Override
   public ExoMediaDrm.KeyRequest getKeyRequest(byte[] var1, List<DrmInitData.SchemeData> var2, int var3, HashMap<String, String> var4) throws NotProvisionedException {
      Object var7 = null;
      byte[] var5;
      String var6;
      DrmInitData.SchemeData var9;
      if (var2 != null) {
         var9 = getSchemeData(this.uuid, var2);
         var5 = adjustRequestInitData(this.uuid, (byte[])Assertions.checkNotNull(var9.data));
         var6 = adjustRequestMimeType(this.uuid, var9.mimeType);
      } else {
         var5 = null;
         var6 = null;
         var9 = (DrmInitData.SchemeData)var7;
      }

      android.media.MediaDrm.KeyRequest var13 = this.mediaDrm.getKeyRequest(var1, var5, var6, var3, var4);
      byte[] var14 = adjustRequestData(this.uuid, var13.getData());
      String var11 = var13.getDefaultUrl();
      String var8 = var11;
      if ("https://x".equals(var11)) {
         var8 = "";
      }

      String var12 = var8;
      if (TextUtils.isEmpty(var8)) {
         var12 = var8;
         if (var9 != null) {
            var12 = var8;
            if (!TextUtils.isEmpty(var9.licenseServerUrl)) {
               var12 = var9.licenseServerUrl;
            }
         }
      }

      if (Util.SDK_INT >= 23) {
         var3 = var13.getRequestType();
      } else {
         var3 = Integer.MIN_VALUE;
      }

      return new ExoMediaDrm.KeyRequest(var14, var12, var3);
   }

   @Override
   public PersistableBundle getMetrics() {
      return Util.SDK_INT < 28 ? null : this.mediaDrm.getMetrics();
   }

   @Override
   public byte[] getPropertyByteArray(String var1) {
      return this.mediaDrm.getPropertyByteArray(var1);
   }

   @Override
   public String getPropertyString(String var1) {
      return this.mediaDrm.getPropertyString(var1);
   }

   @Override
   public ExoMediaDrm.ProvisionRequest getProvisionRequest() {
      android.media.MediaDrm.ProvisionRequest var1 = this.mediaDrm.getProvisionRequest();
      return new ExoMediaDrm.ProvisionRequest(var1.getData(), var1.getDefaultUrl());
   }

   @Override
   public byte[] openSession() throws MediaDrmException {
      return this.mediaDrm.openSession();
   }

   @Override
   public byte[] provideKeyResponse(byte[] var1, byte[] var2) throws NotProvisionedException, DeniedByServerException {
      byte[] var3 = var2;
      if (C.CLEARKEY_UUID.equals(this.uuid)) {
         var3 = ClearKeyUtil.adjustResponseData(var2);
      }

      return this.mediaDrm.provideKeyResponse(var1, var3);
   }

   @Override
   public void provideProvisionResponse(byte[] var1) throws DeniedByServerException {
      this.mediaDrm.provideProvisionResponse(var1);
   }

   @Override
   public Map<String, String> queryKeyStatus(byte[] var1) {
      return this.mediaDrm.queryKeyStatus(var1);
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public void release() {
      synchronized (this){} // $VF: monitorenter 

      label55: {
         Throwable var10000;
         label59: {
            int var1;
            try {
               var1 = this.referenceCount - 1;
               this.referenceCount = var1;
            } catch (Throwable var8) {
               var10000 = var8;
               boolean var10001 = false;
               break label59;
            }

            if (var1 != 0) {
               break label55;
            }

            label50:
            try {
               this.mediaDrm.release();
               break label55;
            } catch (Throwable var7) {
               var10000 = var7;
               boolean var9 = false;
               break label50;
            }
         }

         Throwable var2 = var10000;
         // $VF: monitorexit
         throw var2;
      }

      // $VF: monitorexit
   }

   @Override
   public boolean requiresSecureDecoder(byte[] var1, String var2) {
      if (Util.SDK_INT >= 31) {
         return FrameworkMediaDrm.Api31.requiresSecureDecoder(this.mediaDrm, var2);
      } else {
         try {
            var8 = new MediaCrypto(this.uuid, var1);
         } catch (MediaCryptoException var7) {
            return true;
         }

         boolean var3;
         try {
            var3 = var8.requiresSecureDecoderComponent(var2);
         } finally {
            var8.release();
         }

         return var3;
      }
   }

   @Override
   public void restoreKeys(byte[] var1, byte[] var2) {
      this.mediaDrm.restoreKeys(var1, var2);
   }

   @Override
   public void setOnEventListener(ExoMediaDrm.OnEventListener var1) {
      MediaDrm var2 = this.mediaDrm;
      FrameworkMediaDrm$$ExternalSyntheticLambda0 var3;
      if (var1 == null) {
         var3 = null;
      } else {
         var3 = new FrameworkMediaDrm$$ExternalSyntheticLambda0(this, var1);
      }

      var2.setOnEventListener(var3);
   }

   @Override
   public void setOnExpirationUpdateListener(ExoMediaDrm.OnExpirationUpdateListener var1) {
      if (Util.SDK_INT >= 23) {
         MediaDrm var2 = this.mediaDrm;
         FrameworkMediaDrm$$ExternalSyntheticLambda1 var3;
         if (var1 == null) {
            var3 = null;
         } else {
            var3 = new FrameworkMediaDrm$$ExternalSyntheticLambda1(this, var1);
         }

         var2.setOnExpirationUpdateListener(var3, null);
      } else {
         throw new UnsupportedOperationException();
      }
   }

   @Override
   public void setOnKeyStatusChangeListener(ExoMediaDrm.OnKeyStatusChangeListener var1) {
      if (Util.SDK_INT >= 23) {
         MediaDrm var2 = this.mediaDrm;
         FrameworkMediaDrm$$ExternalSyntheticLambda2 var3;
         if (var1 == null) {
            var3 = null;
         } else {
            var3 = new FrameworkMediaDrm$$ExternalSyntheticLambda2(this, var1);
         }

         var2.setOnKeyStatusChangeListener(var3, null);
      } else {
         throw new UnsupportedOperationException();
      }
   }

   @Override
   public void setPlayerIdForSession(byte[] var1, PlayerId var2) {
      if (Util.SDK_INT >= 31) {
         FrameworkMediaDrm.Api31.setLogSessionIdOnMediaDrmSession(this.mediaDrm, var1, var2);
      }
   }

   @Override
   public void setPropertyByteArray(String var1, byte[] var2) {
      this.mediaDrm.setPropertyByteArray(var1, var2);
   }

   @Override
   public void setPropertyString(String var1, String var2) {
      this.mediaDrm.setPropertyString(var1, var2);
   }

   private static class Api31 {
      public static boolean requiresSecureDecoder(MediaDrm var0, String var1) {
         return var0.requiresSecureDecoder(var1);
      }

      public static void setLogSessionIdOnMediaDrmSession(MediaDrm var0, byte[] var1, PlayerId var2) {
         LogSessionId var3 = var2.getLogSessionId();
         if (!var3.equals(LogSessionId.LOG_SESSION_ID_NONE)) {
            ((PlaybackComponent)Assertions.checkNotNull(var0.getPlaybackComponent(var1))).setLogSessionId(var3);
         }
      }
   }
}
