package com.google.android.exoplayer2.drm;

import android.media.NotProvisionedException;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.util.Pair;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.analytics.PlayerId;
import com.google.android.exoplayer2.decoder.CryptoConfig;
import com.google.android.exoplayer2.source.LoadEventInfo;
import com.google.android.exoplayer2.source.MediaLoadData;
import com.google.android.exoplayer2.upstream.LoadErrorHandlingPolicy;
import com.google.android.exoplayer2.upstream.LoadErrorHandlingPolicy.LoadErrorInfo;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Consumer;
import com.google.android.exoplayer2.util.CopyOnWriteMultiset;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.Util;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import org.checkerframework.checker.nullness.qual.EnsuresNonNullIf;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;

class DefaultDrmSession implements DrmSession {
   private static final int MAX_LICENSE_DURATION_TO_RENEW_SECONDS = 60;
   private static final int MSG_KEYS = 1;
   private static final int MSG_PROVISION = 0;
   private static final String TAG = "DefaultDrmSession";
   final MediaDrmCallback callback;
   private CryptoConfig cryptoConfig;
   private ExoMediaDrm.KeyRequest currentKeyRequest;
   private ExoMediaDrm.ProvisionRequest currentProvisionRequest;
   private final CopyOnWriteMultiset<DrmSessionEventListener.EventDispatcher> eventDispatchers;
   private final boolean isPlaceholderSession;
   private final HashMap<String, String> keyRequestParameters;
   private DrmSession.DrmSessionException lastException;
   private final LoadErrorHandlingPolicy loadErrorHandlingPolicy;
   private final ExoMediaDrm mediaDrm;
   private final int mode;
   private byte[] offlineLicenseKeySetId;
   private final boolean playClearSamplesWithoutKeys;
   private final PlayerId playerId;
   private final DefaultDrmSession.ProvisioningManager provisioningManager;
   private int referenceCount;
   private final DefaultDrmSession.ReferenceCountListener referenceCountListener;
   private DefaultDrmSession.RequestHandler requestHandler;
   private HandlerThread requestHandlerThread;
   final DefaultDrmSession.ResponseHandler responseHandler;
   public final List<DrmInitData.SchemeData> schemeDatas;
   private byte[] sessionId;
   private int state;
   final UUID uuid;

   public DefaultDrmSession(
      UUID var1,
      ExoMediaDrm var2,
      DefaultDrmSession.ProvisioningManager var3,
      DefaultDrmSession.ReferenceCountListener var4,
      List<DrmInitData.SchemeData> var5,
      int var6,
      boolean var7,
      boolean var8,
      byte[] var9,
      HashMap<String, String> var10,
      MediaDrmCallback var11,
      Looper var12,
      LoadErrorHandlingPolicy var13,
      PlayerId var14
   ) {
      if (var6 == 1 || var6 == 3) {
         Assertions.checkNotNull(var9);
      }

      this.uuid = var1;
      this.provisioningManager = var3;
      this.referenceCountListener = var4;
      this.mediaDrm = var2;
      this.mode = var6;
      this.playClearSamplesWithoutKeys = var7;
      this.isPlaceholderSession = var8;
      if (var9 != null) {
         this.offlineLicenseKeySetId = var9;
         this.schemeDatas = null;
      } else {
         this.schemeDatas = Collections.unmodifiableList((List<? extends DrmInitData.SchemeData>)Assertions.checkNotNull(var5));
      }

      this.keyRequestParameters = var10;
      this.callback = var11;
      this.eventDispatchers = new CopyOnWriteMultiset();
      this.loadErrorHandlingPolicy = var13;
      this.playerId = var14;
      this.state = 2;
      this.responseHandler = new DefaultDrmSession.ResponseHandler(this, var12);
   }

   private void dispatchEvent(Consumer<DrmSessionEventListener.EventDispatcher> var1) {
      Iterator var2 = this.eventDispatchers.elementSet().iterator();

      while (var2.hasNext()) {
         var1.accept((DrmSessionEventListener.EventDispatcher)var2.next());
      }
   }

   @RequiresNonNull({"sessionId"})
   private void doLicense(boolean var1) {
      if (!this.isPlaceholderSession) {
         byte[] var5 = (byte[])Util.castNonNull(this.sessionId);
         int var2 = this.mode;
         if (var2 != 0 && var2 != 1) {
            if (var2 != 2) {
               if (var2 == 3) {
                  Assertions.checkNotNull(this.offlineLicenseKeySetId);
                  Assertions.checkNotNull(this.sessionId);
                  this.postKeyRequest(this.offlineLicenseKeySetId, 3, var1);
               }
            } else if (this.offlineLicenseKeySetId == null || this.restoreKeys()) {
               this.postKeyRequest(var5, 2, var1);
            }
         } else if (this.offlineLicenseKeySetId == null) {
            this.postKeyRequest(var5, 1, var1);
         } else if (this.state == 4 || this.restoreKeys()) {
            long var3 = this.getLicenseDurationRemainingSec();
            if (this.mode == 0 && var3 <= 60L) {
               StringBuilder var6 = new StringBuilder(88);
               var6.append("Offline license has expired or will expire soon. Remaining seconds: ");
               var6.append(var3);
               Log.d("DefaultDrmSession", var6.toString());
               this.postKeyRequest(var5, 2, var1);
            } else if (var3 <= 0L) {
               this.onError(new KeysExpiredException(), 2);
            } else {
               this.state = 4;
               this.dispatchEvent(DefaultDrmSession$$ExternalSyntheticLambda4.INSTANCE);
            }
         }
      }
   }

   private long getLicenseDurationRemainingSec() {
      if (!C.WIDEVINE_UUID.equals(this.uuid)) {
         return Long.MAX_VALUE;
      } else {
         Pair var1 = (Pair)Assertions.checkNotNull(WidevineUtil.getLicenseDurationRemainingSec(this));
         return Math.min((Long)var1.first, (Long)var1.second);
      }
   }

   @EnsuresNonNullIf(
      expression = {"sessionId"},
      result = true
   )
   private boolean isOpen() {
      int var1 = this.state;
      boolean var2;
      if (var1 != 3 && var1 != 4) {
         var2 = false;
      } else {
         var2 = true;
      }

      return var2;
   }

   private void onError(Exception var1, int var2) {
      this.lastException = new DrmSession.DrmSessionException(var1, DrmUtil.getErrorCodeForMediaDrmException(var1, var2));
      Log.e("DefaultDrmSession", "DRM session error", var1);
      this.dispatchEvent(new DefaultDrmSession$$ExternalSyntheticLambda1(var1));
      if (this.state != 4) {
         this.state = 1;
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   private void onKeyResponse(Object var1, Object var2) {
      if (var1 == this.currentKeyRequest && this.isOpen()) {
         this.currentKeyRequest = null;
         if (var2 instanceof Exception) {
            this.onKeysError((Exception)var2, false);
            return;
         }

         Exception var10000;
         label65: {
            try {
               var1 = (byte[])var2;
               if (this.mode == 3) {
                  this.mediaDrm.provideKeyResponse((byte[])Util.castNonNull(this.offlineLicenseKeySetId), var1);
                  this.dispatchEvent(DefaultDrmSession$$ExternalSyntheticLambda3.INSTANCE);
                  return;
               }
            } catch (Exception var8) {
               var10000 = var8;
               boolean var10001 = false;
               break label65;
            }

            int var3;
            try {
               var1 = this.mediaDrm.provideKeyResponse(this.sessionId, var1);
               var3 = this.mode;
            } catch (Exception var7) {
               var10000 = var7;
               boolean var12 = false;
               break label65;
            }

            label48: {
               if (var3 != 2) {
                  if (var3 != 0) {
                     break label48;
                  }

                  try {
                     if (this.offlineLicenseKeySetId == null) {
                        break label48;
                     }
                  } catch (Exception var6) {
                     var10000 = var6;
                     boolean var13 = false;
                     break label65;
                  }
               }

               if (var1 != null) {
                  try {
                     if (var1.length != 0) {
                        this.offlineLicenseKeySetId = var1;
                     }
                  } catch (Exception var5) {
                     var10000 = var5;
                     boolean var14 = false;
                     break label65;
                  }
               }
            }

            try {
               this.state = 4;
               this.dispatchEvent(DefaultDrmSession$$ExternalSyntheticLambda2.INSTANCE);
               return;
            } catch (Exception var4) {
               var10000 = var4;
               boolean var15 = false;
            }
         }

         Exception var11 = var10000;
         this.onKeysError(var11, true);
      }
   }

   private void onKeysError(Exception var1, boolean var2) {
      if (var1 instanceof NotProvisionedException) {
         this.provisioningManager.provisionRequired(this);
      } else {
         byte var3;
         if (var2) {
            var3 = 1;
         } else {
            var3 = 2;
         }

         this.onError(var1, var3);
      }
   }

   private void onKeysRequired() {
      if (this.mode == 0 && this.state == 4) {
         Util.castNonNull(this.sessionId);
         this.doLicense(false);
      }
   }

   private void onProvisionResponse(Object var1, Object var2) {
      if (var1 == this.currentProvisionRequest && (this.state == 2 || this.isOpen())) {
         this.currentProvisionRequest = null;
         if (var2 instanceof Exception) {
            this.provisioningManager.onProvisionError((Exception)var2, false);
         } else {
            try {
               this.mediaDrm.provideProvisionResponse((byte[])var2);
            } catch (Exception var3) {
               this.provisioningManager.onProvisionError(var3, true);
               return;
            }

            this.provisioningManager.onProvisionCompleted();
         }
      }
   }

   @EnsuresNonNullIf(
      expression = {"sessionId"},
      result = true
   )
   private boolean openInternal() {
      if (this.isOpen()) {
         return true;
      } else {
         try {
            byte[] var1 = this.mediaDrm.openSession();
            this.sessionId = var1;
            this.mediaDrm.setPlayerIdForSession(var1, this.playerId);
            this.cryptoConfig = this.mediaDrm.createCryptoConfig(this.sessionId);
            this.state = 3;
            DefaultDrmSession$$ExternalSyntheticLambda0 var4 = new DefaultDrmSession$$ExternalSyntheticLambda0(3);
            this.dispatchEvent(var4);
            Assertions.checkNotNull(this.sessionId);
            return true;
         } catch (NotProvisionedException var2) {
            this.provisioningManager.provisionRequired(this);
         } catch (Exception var3) {
            this.onError(var3, 1);
         }

         return false;
      }
   }

   private void postKeyRequest(byte[] var1, int var2, boolean var3) {
      try {
         this.currentKeyRequest = this.mediaDrm.getKeyRequest(var1, this.schemeDatas, var2, this.keyRequestParameters);
         ((DefaultDrmSession.RequestHandler)Util.castNonNull(this.requestHandler)).post(1, Assertions.checkNotNull(this.currentKeyRequest), var3);
      } catch (Exception var4) {
         this.onKeysError(var4, true);
      }
   }

   @RequiresNonNull({"sessionId", "offlineLicenseKeySetId"})
   private boolean restoreKeys() {
      try {
         this.mediaDrm.restoreKeys(this.sessionId, this.offlineLicenseKeySetId);
         return true;
      } catch (Exception var2) {
         this.onError(var2, 1);
         return false;
      }
   }

   @Override
   public void acquire(DrmSessionEventListener.EventDispatcher var1) {
      int var2 = this.referenceCount;
      boolean var3 = false;
      if (var2 < 0) {
         StringBuilder var4 = new StringBuilder(51);
         var4.append("Session reference count less than zero: ");
         var4.append(var2);
         Log.e("DefaultDrmSession", var4.toString());
         this.referenceCount = 0;
      }

      if (var1 != null) {
         this.eventDispatchers.add(var1);
      }

      var2 = this.referenceCount + 1;
      this.referenceCount = var2;
      if (var2 == 1) {
         if (this.state == 2) {
            var3 = true;
         }

         Assertions.checkState(var3);
         HandlerThread var5 = new HandlerThread("ExoPlayer:DrmRequestHandler");
         this.requestHandlerThread = var5;
         var5.start();
         this.requestHandler = new DefaultDrmSession.RequestHandler(this, this.requestHandlerThread.getLooper());
         if (this.openInternal()) {
            this.doLicense(true);
         }
      } else if (var1 != null && this.isOpen() && this.eventDispatchers.count(var1) == 1) {
         var1.drmSessionAcquired(this.state);
      }

      this.referenceCountListener.onReferenceCountIncremented(this, this.referenceCount);
   }

   @Override
   public final CryptoConfig getCryptoConfig() {
      return this.cryptoConfig;
   }

   @Override
   public final DrmSession.DrmSessionException getError() {
      DrmSession.DrmSessionException var1;
      if (this.state == 1) {
         var1 = this.lastException;
      } else {
         var1 = null;
      }

      return var1;
   }

   @Override
   public byte[] getOfflineLicenseKeySetId() {
      return this.offlineLicenseKeySetId;
   }

   @Override
   public final UUID getSchemeUuid() {
      return this.uuid;
   }

   @Override
   public final int getState() {
      return this.state;
   }

   public boolean hasSessionId(byte[] var1) {
      return Arrays.equals(this.sessionId, var1);
   }

   public void onMediaDrmEvent(int var1) {
      if (var1 == 2) {
         this.onKeysRequired();
      }
   }

   public void onProvisionCompleted() {
      if (this.openInternal()) {
         this.doLicense(true);
      }
   }

   public void onProvisionError(Exception var1, boolean var2) {
      byte var3;
      if (var2) {
         var3 = 1;
      } else {
         var3 = 3;
      }

      this.onError(var1, var3);
   }

   @Override
   public boolean playClearSamplesWithoutKeys() {
      return this.playClearSamplesWithoutKeys;
   }

   public void provision() {
      this.currentProvisionRequest = this.mediaDrm.getProvisionRequest();
      ((DefaultDrmSession.RequestHandler)Util.castNonNull(this.requestHandler)).post(0, Assertions.checkNotNull(this.currentProvisionRequest), true);
   }

   @Override
   public Map<String, String> queryKeyStatus() {
      byte[] var1 = this.sessionId;
      Map var2;
      if (var1 == null) {
         var2 = null;
      } else {
         var2 = this.mediaDrm.queryKeyStatus(var1);
      }

      return var2;
   }

   @Override
   public void release(DrmSessionEventListener.EventDispatcher var1) {
      int var2 = this.referenceCount;
      if (var2 <= 0) {
         Log.e("DefaultDrmSession", "release() called on a session that's already fully released.");
      } else {
         this.referenceCount = --var2;
         if (var2 == 0) {
            this.state = 0;
            ((DefaultDrmSession.ResponseHandler)Util.castNonNull(this.responseHandler)).removeCallbacksAndMessages(null);
            ((DefaultDrmSession.RequestHandler)Util.castNonNull(this.requestHandler)).release();
            this.requestHandler = null;
            ((HandlerThread)Util.castNonNull(this.requestHandlerThread)).quit();
            this.requestHandlerThread = null;
            this.cryptoConfig = null;
            this.lastException = null;
            this.currentKeyRequest = null;
            this.currentProvisionRequest = null;
            byte[] var3 = this.sessionId;
            if (var3 != null) {
               this.mediaDrm.closeSession(var3);
               this.sessionId = null;
            }
         }

         if (var1 != null) {
            this.eventDispatchers.remove(var1);
            if (this.eventDispatchers.count(var1) == 0) {
               var1.drmSessionReleased();
            }
         }

         this.referenceCountListener.onReferenceCountDecremented(this, this.referenceCount);
      }
   }

   @Override
   public boolean requiresSecureDecoder(String var1) {
      return this.mediaDrm.requiresSecureDecoder((byte[])Assertions.checkStateNotNull(this.sessionId), var1);
   }

   public interface ProvisioningManager {
      void onProvisionCompleted();

      void onProvisionError(Exception var1, boolean var2);

      void provisionRequired(DefaultDrmSession var1);
   }

   public interface ReferenceCountListener {
      void onReferenceCountDecremented(DefaultDrmSession var1, int var2);

      void onReferenceCountIncremented(DefaultDrmSession var1, int var2);
   }

   private class RequestHandler extends Handler {
      private boolean isReleased;
      final DefaultDrmSession this$0;

      public RequestHandler(DefaultDrmSession var1, Looper var2) {
         super(var2);
         this.this$0 = var1;
      }

      // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
      // $VF: Could not inline inconsistent finally blocks
      // $VF: Could not create synchronized statement, marking monitor enters and exits
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      private boolean maybeRetryRequest(Message var1, MediaDrmCallbackException var2) {
         DefaultDrmSession.RequestTask var5 = (DefaultDrmSession.RequestTask)var1.obj;
         if (!var5.allowRetry) {
            return false;
         } else {
            var5.errorCount++;
            if (var5.errorCount > this.this$0.loadErrorHandlingPolicy.getMinimumLoadableRetryCount(3)) {
               return false;
            } else {
               LoadEventInfo var7 = new LoadEventInfo(
                  var5.taskId,
                  var2.dataSpec,
                  var2.uriAfterRedirects,
                  var2.responseHeaders,
                  SystemClock.elapsedRealtime(),
                  SystemClock.elapsedRealtime() - var5.startTimeMs,
                  var2.bytesLoaded
               );
               MediaLoadData var6 = new MediaLoadData(3);
               Object var21;
               if (var2.getCause() instanceof IOException) {
                  var21 = (IOException)var2.getCause();
               } else {
                  var21 = new DefaultDrmSession.UnexpectedDrmSessionException(var2.getCause());
               }

               long var3 = this.this$0.loadErrorHandlingPolicy.getRetryDelayMsFor(new LoadErrorInfo(var7, var6, (IOException)var21, var5.errorCount));
               if (var3 == -9223372036854775807L) {
                  return false;
               } else {
                  synchronized (this){} // $VF: monitorenter 

                  Throwable var10000;
                  label132: {
                     try {
                        if (!this.isReleased) {
                           this.sendMessageDelayed(Message.obtain(var1), var3);
                           // $VF: monitorexit
                           return true;
                        }

                        // $VF: monitorexit
                     } catch (Throwable var19) {
                        var10000 = var19;
                        boolean var10001 = false;
                        break label132;
                     }

                     label125:
                     try {
                        return false;
                     } catch (Throwable var18) {
                        var10000 = var18;
                        boolean var22 = false;
                        break label125;
                     }
                  }

                  while (true) {
                     Throwable var20 = var10000;

                     try {
                        // $VF: monitorexit
                        throw var20;
                     } catch (Throwable var17) {
                        var10000 = var17;
                        boolean var23 = false;
                        continue;
                     }
                  }
               }
            }
         }
      }

      // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
      // $VF: Could not inline inconsistent finally blocks
      // $VF: Could not create synchronized statement, marking monitor enters and exits
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      public void handleMessage(Message var1) {
         DefaultDrmSession.RequestTask var5 = (DefaultDrmSession.RequestTask)var1.obj;

         Object var3;
         label200: {
            Exception var10000;
            label199: {
               label198: {
                  int var2;
                  try {
                     var2 = var1.what;
                  } catch (MediaDrmCallbackException var48) {
                     var10000 = var48;
                     boolean var54 = false;
                     break label198;
                  } catch (Exception var49) {
                     var10000 = var49;
                     boolean var10001 = false;
                     break label199;
                  }

                  if (var2 != 0) {
                     if (var2 == 1) {
                        try {
                           var3 = this.this$0.callback.executeKeyRequest(this.this$0.uuid, (ExoMediaDrm.KeyRequest)var5.request);
                           break label200;
                        } catch (MediaDrmCallbackException var42) {
                           var10000 = var42;
                           boolean var56 = false;
                        } catch (Exception var43) {
                           var10000 = var43;
                           boolean var55 = false;
                           break label199;
                        }
                     } else {
                        try {
                           var3 = new RuntimeException();
                           throw var3;
                        } catch (MediaDrmCallbackException var44) {
                           var10000 = var44;
                           boolean var58 = false;
                        } catch (Exception var45) {
                           var10000 = var45;
                           boolean var57 = false;
                           break label199;
                        }
                     }
                  } else {
                     try {
                        var3 = this.this$0.callback.executeProvisionRequest(this.this$0.uuid, (ExoMediaDrm.ProvisionRequest)var5.request);
                        break label200;
                     } catch (MediaDrmCallbackException var46) {
                        var10000 = var46;
                        boolean var60 = false;
                     } catch (Exception var47) {
                        var10000 = var47;
                        boolean var59 = false;
                        break label199;
                     }
                  }
               }

               MediaDrmCallbackException var4 = var10000;
               var3 = var4;
               if (this.maybeRetryRequest(var1, var4)) {
                  return;
               }
               break label200;
            }

            var3 = var10000;
            Log.w("DefaultDrmSession", "Key/provisioning request produced an unexpected exception. Not retrying.", (Throwable)var3);
         }

         this.this$0.loadErrorHandlingPolicy.onLoadTaskConcluded(var5.taskId);
         synchronized (this){} // $VF: monitorenter 

         Throwable var53;
         label182: {
            try {
               if (!this.isReleased) {
                  this.this$0.responseHandler.obtainMessage(var1.what, Pair.create(var5.request, var3)).sendToTarget();
               }
            } catch (Throwable var41) {
               var53 = var41;
               boolean var61 = false;
               break label182;
            }

            label179:
            try {
               // $VF: monitorexit
               return;
            } catch (Throwable var40) {
               var53 = var40;
               boolean var62 = false;
               break label179;
            }
         }

         while (true) {
            Throwable var50 = var53;

            try {
               // $VF: monitorexit
               throw var50;
            } catch (Throwable var39) {
               var53 = var39;
               boolean var63 = false;
               continue;
            }
         }
      }

      void post(int var1, Object var2, boolean var3) {
         this.obtainMessage(var1, new DefaultDrmSession.RequestTask(LoadEventInfo.getNewId(), var3, SystemClock.elapsedRealtime(), var2)).sendToTarget();
      }

      // $VF: Could not create synchronized statement, marking monitor enters and exits
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      public void release() {
         synchronized (this){} // $VF: monitorenter 

         try {
            this.removeCallbacksAndMessages(null);
            this.isReleased = true;
         } finally {
            // $VF: monitorexit
         }
      }
   }

   private static final class RequestTask {
      public final boolean allowRetry;
      public int errorCount;
      public final Object request;
      public final long startTimeMs;
      public final long taskId;

      public RequestTask(long var1, boolean var3, long var4, Object var6) {
         this.taskId = var1;
         this.allowRetry = var3;
         this.startTimeMs = var4;
         this.request = var6;
      }
   }

   private class ResponseHandler extends Handler {
      final DefaultDrmSession this$0;

      public ResponseHandler(DefaultDrmSession var1, Looper var2) {
         super(var2);
         this.this$0 = var1;
      }

      public void handleMessage(Message var1) {
         Pair var4 = (Pair)var1.obj;
         Object var3 = var4.first;
         Object var5 = var4.second;
         int var2 = var1.what;
         if (var2 != 0) {
            if (var2 == 1) {
               this.this$0.onKeyResponse(var3, var5);
            }
         } else {
            this.this$0.onProvisionResponse(var3, var5);
         }
      }
   }

   public static final class UnexpectedDrmSessionException extends IOException {
      public UnexpectedDrmSessionException(Throwable var1) {
         super(var1);
      }
   }
}
