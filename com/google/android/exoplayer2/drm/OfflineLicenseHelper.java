package com.google.android.exoplayer2.drm;

import android.os.ConditionVariable;
import android.os.Handler;
import android.os.HandlerThread;
import android.util.Pair;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.analytics.PlayerId;
import com.google.android.exoplayer2.source.MediaSource;
import com.google.android.exoplayer2.upstream.HttpDataSource.Factory;
import com.google.android.exoplayer2.util.Assertions;
import java.util.Map;
import java.util.UUID;

public final class OfflineLicenseHelper {
   private static final Format FORMAT_WITH_EMPTY_DRM_INIT_DATA = new Format.Builder().setDrmInitData(new DrmInitData()).build();
   private final ConditionVariable conditionVariable;
   private final DefaultDrmSessionManager drmSessionManager;
   private final DrmSessionEventListener.EventDispatcher eventDispatcher;
   private final HandlerThread handlerThread;

   public OfflineLicenseHelper(DefaultDrmSessionManager var1, DrmSessionEventListener.EventDispatcher var2) {
      this.drmSessionManager = var1;
      this.eventDispatcher = var2;
      HandlerThread var4 = new HandlerThread("ExoPlayer:OfflineLicenseHelper");
      this.handlerThread = var4;
      var4.start();
      this.conditionVariable = new ConditionVariable();
      DrmSessionEventListener var3 = new DrmSessionEventListener(this) {
         final OfflineLicenseHelper this$0;

         {
            this.this$0 = var1;
         }

         @Override
         public void onDrmKeysLoaded(int var1, MediaSource.MediaPeriodId var2) {
            this.this$0.conditionVariable.open();
         }

         @Override
         public void onDrmKeysRemoved(int var1, MediaSource.MediaPeriodId var2) {
            this.this$0.conditionVariable.open();
         }

         @Override
         public void onDrmKeysRestored(int var1, MediaSource.MediaPeriodId var2) {
            this.this$0.conditionVariable.open();
         }

         @Override
         public void onDrmSessionManagerError(int var1, MediaSource.MediaPeriodId var2, Exception var3) {
            this.this$0.conditionVariable.open();
         }
      };
      var2.addEventListener(new Handler(var4.getLooper()), var3);
   }

   @Deprecated
   public OfflineLicenseHelper(
      UUID var1, ExoMediaDrm.Provider var2, MediaDrmCallback var3, Map<String, String> var4, DrmSessionEventListener.EventDispatcher var5
   ) {
      this(new DefaultDrmSessionManager.Builder().setUuidAndExoMediaDrmProvider(var1, var2).setKeyRequestParameters(var4).build(var3), var5);
   }

   private byte[] blockingKeyRequest(int var1, byte[] var2, Format var3) throws DrmSession.DrmSessionException {
      this.drmSessionManager.setPlayer(this.handlerThread.getLooper(), PlayerId.UNSET);
      this.drmSessionManager.prepare();
      DrmSession var5 = this.openBlockingKeyRequest(var1, var2, var3);
      DrmSession.DrmSessionException var6 = var5.getError();
      byte[] var4 = var5.getOfflineLicenseKeySetId();
      var5.release(this.eventDispatcher);
      this.drmSessionManager.release();
      if (var6 == null) {
         return (byte[])Assertions.checkNotNull(var4);
      } else {
         throw var6;
      }
   }

   public static OfflineLicenseHelper newWidevineInstance(String var0, Factory var1, DrmSessionEventListener.EventDispatcher var2) {
      return newWidevineInstance(var0, false, var1, var2);
   }

   public static OfflineLicenseHelper newWidevineInstance(String var0, boolean var1, Factory var2, DrmSessionEventListener.EventDispatcher var3) {
      return newWidevineInstance(var0, var1, var2, null, var3);
   }

   public static OfflineLicenseHelper newWidevineInstance(
      String var0, boolean var1, Factory var2, Map<String, String> var3, DrmSessionEventListener.EventDispatcher var4
   ) {
      return new OfflineLicenseHelper(
         new DefaultDrmSessionManager.Builder().setKeyRequestParameters(var3).build(new HttpMediaDrmCallback(var0, var1, var2)), var4
      );
   }

   private DrmSession openBlockingKeyRequest(int var1, byte[] var2, Format var3) {
      Assertions.checkNotNull(var3.drmInitData);
      this.drmSessionManager.setMode(var1, var2);
      this.conditionVariable.close();
      DrmSession var4 = this.drmSessionManager.acquireSession(this.eventDispatcher, var3);
      this.conditionVariable.block();
      return (DrmSession)Assertions.checkNotNull(var4);
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public byte[] downloadLicense(Format var1) throws DrmSession.DrmSessionException {
      synchronized (this){} // $VF: monitorenter 

      label63: {
         Throwable var10000;
         label62: {
            boolean var2;
            label61: {
               label60: {
                  try {
                     if (var1.drmInitData != null) {
                        break label60;
                     }
                  } catch (Throwable var8) {
                     var10000 = var8;
                     boolean var10001 = false;
                     break label62;
                  }

                  var2 = false;
                  break label61;
               }

               var2 = true;
            }

            label54:
            try {
               Assertions.checkArgument(var2);
               var10 = this.blockingKeyRequest(2, null, var1);
               break label63;
            } catch (Throwable var7) {
               var10000 = var7;
               boolean var11 = false;
               break label54;
            }
         }

         Throwable var9 = var10000;
         // $VF: monitorexit
         throw var9;
      }

      // $VF: monitorexit
      return var10;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public Pair<Long, Long> getLicenseDurationRemainingSec(byte[] var1) throws DrmSession.DrmSessionException {
      synchronized (this){} // $VF: monitorenter 

      label145: {
         Throwable var10000;
         label149: {
            Pair var3;
            try {
               Assertions.checkNotNull(var1);
               this.drmSessionManager.setPlayer(this.handlerThread.getLooper(), PlayerId.UNSET);
               this.drmSessionManager.prepare();
               DrmSession var2 = this.openBlockingKeyRequest(1, var1, FORMAT_WITH_EMPTY_DRM_INIT_DATA);
               var24 = var2.getError();
               var3 = WidevineUtil.getLicenseDurationRemainingSec(var2);
               var2.release(this.eventDispatcher);
               this.drmSessionManager.release();
            } catch (Throwable var22) {
               var10000 = var22;
               boolean var10001 = false;
               break label149;
            }

            label135:
            if (var24 == null) {
               try {
                  var27 = (Pair)Assertions.checkNotNull(var3);
               } catch (Throwable var21) {
                  var10000 = var21;
                  boolean var30 = false;
                  break label135;
               }

               // $VF: monitorexit
               return var27;
            } else {
               label150: {
                  try {
                     if (var24.getCause() instanceof KeysExpiredException) {
                        var25 = Pair.create(0L, 0L);
                        break label145;
                     }
                  } catch (Throwable var23) {
                     var10000 = var23;
                     boolean var28 = false;
                     break label150;
                  }

                  label129:
                  try {
                     throw var24;
                  } catch (Throwable var20) {
                     var10000 = var20;
                     boolean var29 = false;
                     break label129;
                  }
               }
            }
         }

         Throwable var26 = var10000;
         // $VF: monitorexit
         throw var26;
      }

      // $VF: monitorexit
      return var25;
   }

   public void release() {
      this.handlerThread.quit();
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void releaseLicense(byte[] var1) throws DrmSession.DrmSessionException {
      synchronized (this){} // $VF: monitorenter 

      try {
         Assertions.checkNotNull(var1);
         this.blockingKeyRequest(3, var1, FORMAT_WITH_EMPTY_DRM_INIT_DATA);
      } finally {
         // $VF: monitorexit
      }
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public byte[] renewLicense(byte[] var1) throws DrmSession.DrmSessionException {
      synchronized (this){} // $VF: monitorenter 

      try {
         Assertions.checkNotNull(var1);
         var1 = this.blockingKeyRequest(2, var1, FORMAT_WITH_EMPTY_DRM_INIT_DATA);
      } finally {
         // $VF: monitorexit
      }

      return var1;
   }
}
