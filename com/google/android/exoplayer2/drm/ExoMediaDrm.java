package com.google.android.exoplayer2.drm;

import android.media.DeniedByServerException;
import android.media.MediaCryptoException;
import android.media.MediaDrmException;
import android.media.NotProvisionedException;
import android.os.PersistableBundle;
import com.google.android.exoplayer2.analytics.PlayerId;
import com.google.android.exoplayer2.decoder.CryptoConfig;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

public interface ExoMediaDrm {
   int EVENT_KEY_EXPIRED = 3;
   int EVENT_KEY_REQUIRED = 2;
   int EVENT_PROVISION_REQUIRED = 1;
   int KEY_TYPE_OFFLINE = 2;
   int KEY_TYPE_RELEASE = 3;
   int KEY_TYPE_STREAMING = 1;

   void acquire();

   void closeSession(byte[] var1);

   CryptoConfig createCryptoConfig(byte[] var1) throws MediaCryptoException;

   int getCryptoType();

   ExoMediaDrm.KeyRequest getKeyRequest(byte[] var1, List<DrmInitData.SchemeData> var2, int var3, HashMap<String, String> var4) throws NotProvisionedException;

   PersistableBundle getMetrics();

   byte[] getPropertyByteArray(String var1);

   String getPropertyString(String var1);

   ExoMediaDrm.ProvisionRequest getProvisionRequest();

   byte[] openSession() throws MediaDrmException;

   byte[] provideKeyResponse(byte[] var1, byte[] var2) throws NotProvisionedException, DeniedByServerException;

   void provideProvisionResponse(byte[] var1) throws DeniedByServerException;

   Map<String, String> queryKeyStatus(byte[] var1);

   void release();

   boolean requiresSecureDecoder(byte[] var1, String var2);

   void restoreKeys(byte[] var1, byte[] var2);

   void setOnEventListener(ExoMediaDrm.OnEventListener var1);

   void setOnExpirationUpdateListener(ExoMediaDrm.OnExpirationUpdateListener var1);

   void setOnKeyStatusChangeListener(ExoMediaDrm.OnKeyStatusChangeListener var1);

   void setPlayerIdForSession(byte[] var1, PlayerId var2);

   void setPropertyByteArray(String var1, byte[] var2);

   void setPropertyString(String var1, String var2);

   public static final class AppManagedProvider implements ExoMediaDrm.Provider {
      private final ExoMediaDrm exoMediaDrm;

      public AppManagedProvider(ExoMediaDrm var1) {
         this.exoMediaDrm = var1;
      }

      @Override
      public ExoMediaDrm acquireExoMediaDrm(UUID var1) {
         this.exoMediaDrm.acquire();
         return this.exoMediaDrm;
      }
   }

   public static final class KeyRequest {
      public static final int REQUEST_TYPE_INITIAL = 0;
      public static final int REQUEST_TYPE_NONE = 3;
      public static final int REQUEST_TYPE_RELEASE = 2;
      public static final int REQUEST_TYPE_RENEWAL = 1;
      public static final int REQUEST_TYPE_UNKNOWN = Integer.MIN_VALUE;
      public static final int REQUEST_TYPE_UPDATE = 4;
      private final byte[] data;
      private final String licenseServerUrl;
      private final int requestType;

      public KeyRequest(byte[] var1, String var2) {
         this(var1, var2, Integer.MIN_VALUE);
      }

      public KeyRequest(byte[] var1, String var2, int var3) {
         this.data = var1;
         this.licenseServerUrl = var2;
         this.requestType = var3;
      }

      public byte[] getData() {
         return this.data;
      }

      public String getLicenseServerUrl() {
         return this.licenseServerUrl;
      }

      public int getRequestType() {
         return this.requestType;
      }

      @Documented
      @Retention(RetentionPolicy.SOURCE)
      @Target({ElementType.TYPE_USE})
      public @interface RequestType {
      }
   }

   public static final class KeyStatus {
      private final byte[] keyId;
      private final int statusCode;

      public KeyStatus(int var1, byte[] var2) {
         this.statusCode = var1;
         this.keyId = var2;
      }

      public byte[] getKeyId() {
         return this.keyId;
      }

      public int getStatusCode() {
         return this.statusCode;
      }
   }

   public interface OnEventListener {
      void onEvent(ExoMediaDrm var1, byte[] var2, int var3, int var4, byte[] var5);
   }

   public interface OnExpirationUpdateListener {
      void onExpirationUpdate(ExoMediaDrm var1, byte[] var2, long var3);
   }

   public interface OnKeyStatusChangeListener {
      void onKeyStatusChange(ExoMediaDrm var1, byte[] var2, List<ExoMediaDrm.KeyStatus> var3, boolean var4);
   }

   public interface Provider {
      ExoMediaDrm acquireExoMediaDrm(UUID var1);
   }

   public static final class ProvisionRequest {
      private final byte[] data;
      private final String defaultUrl;

      public ProvisionRequest(byte[] var1, String var2) {
         this.data = var1;
         this.defaultUrl = var2;
      }

      public byte[] getData() {
         return this.data;
      }

      public String getDefaultUrl() {
         return this.defaultUrl;
      }
   }
}
