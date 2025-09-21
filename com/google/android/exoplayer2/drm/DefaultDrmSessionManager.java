package com.google.android.exoplayer2.drm;

import android.media.ResourceBusyException;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.analytics.PlayerId;
import com.google.android.exoplayer2.upstream.DefaultLoadErrorHandlingPolicy;
import com.google.android.exoplayer2.upstream.LoadErrorHandlingPolicy;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.android.exoplayer2.util.Util;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.Sets;
import com.google.common.collect.UnmodifiableIterator;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;

public class DefaultDrmSessionManager implements DrmSessionManager {
   public static final long DEFAULT_SESSION_KEEPALIVE_MS = 300000L;
   public static final int INITIAL_DRM_REQUEST_RETRY_COUNT = 3;
   public static final int MODE_DOWNLOAD = 2;
   public static final int MODE_PLAYBACK = 0;
   public static final int MODE_QUERY = 1;
   public static final int MODE_RELEASE = 3;
   public static final String PLAYREADY_CUSTOM_DATA_KEY = "PRCustomData";
   private static final String TAG = "DefaultDrmSessionMgr";
   private final MediaDrmCallback callback;
   private ExoMediaDrm exoMediaDrm;
   private final ExoMediaDrm.Provider exoMediaDrmProvider;
   private final Set<DefaultDrmSession> keepaliveSessions;
   private final HashMap<String, String> keyRequestParameters;
   private final LoadErrorHandlingPolicy loadErrorHandlingPolicy;
   volatile DefaultDrmSessionManager.MediaDrmHandler mediaDrmHandler;
   private int mode;
   private final boolean multiSession;
   private DefaultDrmSession noMultiSessionDrmSession;
   private byte[] offlineLicenseKeySetId;
   private DefaultDrmSession placeholderDrmSession;
   private final boolean playClearSamplesWithoutKeys;
   private Handler playbackHandler;
   private Looper playbackLooper;
   private PlayerId playerId;
   private final Set<DefaultDrmSessionManager.PreacquiredSessionReference> preacquiredSessionReferences;
   private int prepareCallsCount;
   private final DefaultDrmSessionManager.ProvisioningManagerImpl provisioningManagerImpl;
   private final DefaultDrmSessionManager.ReferenceCountListenerImpl referenceCountListener;
   private final long sessionKeepaliveMs;
   private final List<DefaultDrmSession> sessions;
   private final int[] useDrmSessionsForClearContentTrackTypes;
   private final UUID uuid;

   private DefaultDrmSessionManager(
      UUID var1,
      ExoMediaDrm.Provider var2,
      MediaDrmCallback var3,
      HashMap<String, String> var4,
      boolean var5,
      int[] var6,
      boolean var7,
      LoadErrorHandlingPolicy var8,
      long var9
   ) {
      Assertions.checkNotNull(var1);
      Assertions.checkArgument(C.COMMON_PSSH_UUID.equals(var1) ^ true, "Use C.CLEARKEY_UUID instead");
      this.uuid = var1;
      this.exoMediaDrmProvider = var2;
      this.callback = var3;
      this.keyRequestParameters = var4;
      this.multiSession = var5;
      this.useDrmSessionsForClearContentTrackTypes = var6;
      this.playClearSamplesWithoutKeys = var7;
      this.loadErrorHandlingPolicy = var8;
      this.provisioningManagerImpl = new DefaultDrmSessionManager.ProvisioningManagerImpl(this);
      this.referenceCountListener = new DefaultDrmSessionManager.ReferenceCountListenerImpl(this);
      this.mode = 0;
      this.sessions = new ArrayList<>();
      this.preacquiredSessionReferences = Sets.newIdentityHashSet();
      this.keepaliveSessions = Sets.newIdentityHashSet();
      this.sessionKeepaliveMs = var9;
   }

   @Deprecated
   public DefaultDrmSessionManager(UUID var1, ExoMediaDrm var2, MediaDrmCallback var3, HashMap<String, String> var4) {
      HashMap var5 = var4;
      if (var4 == null) {
         var5 = new HashMap();
      }

      this(var1, var2, var3, var5, false, 3);
   }

   @Deprecated
   public DefaultDrmSessionManager(UUID var1, ExoMediaDrm var2, MediaDrmCallback var3, HashMap<String, String> var4, boolean var5) {
      HashMap var6 = var4;
      if (var4 == null) {
         var6 = new HashMap();
      }

      this(var1, var2, var3, var6, var5, 3);
   }

   @Deprecated
   public DefaultDrmSessionManager(UUID var1, ExoMediaDrm var2, MediaDrmCallback var3, HashMap<String, String> var4, boolean var5, int var6) {
      ExoMediaDrm.AppManagedProvider var7 = new ExoMediaDrm.AppManagedProvider(var2);
      HashMap var8;
      if (var4 == null) {
         var8 = new HashMap();
      } else {
         var8 = var4;
      }

      DefaultLoadErrorHandlingPolicy var9 = new DefaultLoadErrorHandlingPolicy(var6);
      this(var1, var7, var3, var8, var5, new int[0], false, var9, 300000L);
   }

   private DrmSession acquireSession(Looper var1, DrmSessionEventListener.EventDispatcher var2, Format var3, boolean var4) {
      this.maybeCreateMediaDrmHandler(var1);
      if (var3.drmInitData == null) {
         return this.maybeAcquirePlaceholderSession(MimeTypes.getTrackType(var3.sampleMimeType), var4);
      } else {
         byte[] var7 = this.offlineLicenseKeySetId;
         Object var5 = null;
         List var11;
         if (var7 == null) {
            List var8 = getSchemeDatas((DrmInitData)Assertions.checkNotNull(var3.drmInitData), this.uuid, false);
            var11 = var8;
            if (var8.isEmpty()) {
               DefaultDrmSessionManager.MissingSchemeDataException var9 = new DefaultDrmSessionManager.MissingSchemeDataException(this.uuid);
               Log.e("DefaultDrmSessionMgr", "DRM error", var9);
               if (var2 != null) {
                  var2.drmSessionManagerError(var9);
               }

               return new ErrorStateDrmSession(new DrmSession.DrmSessionException(var9, 6003));
            }
         } else {
            var11 = null;
         }

         DefaultDrmSession var10;
         if (!this.multiSession) {
            var10 = this.noMultiSessionDrmSession;
         } else {
            Iterator var6 = this.sessions.iterator();

            do {
               var10 = (DefaultDrmSession)var5;
               if (!var6.hasNext()) {
                  break;
               }

               var10 = (DefaultDrmSession)var6.next();
            } while (!Util.areEqual(var10.schemeDatas, var11));
         }

         if (var10 == null) {
            var10 = this.createAndAcquireSessionWithRetry(var11, false, var2, var4);
            if (!this.multiSession) {
               this.noMultiSessionDrmSession = var10;
            }

            this.sessions.add(var10);
         } else {
            var10.acquire(var2);
         }

         return var10;
      }
   }

   private static boolean acquisitionFailedIndicatingResourceShortage(DrmSession var0) {
      int var1 = var0.getState();
      boolean var3 = true;
      if (var1 == 1) {
         if (Util.SDK_INT < 19) {
            return var3;
         }

         if (((DrmSession.DrmSessionException)Assertions.checkNotNull(var0.getError())).getCause() instanceof ResourceBusyException) {
            return var3;
         }
      }

      return false;
   }

   private boolean canAcquireSession(DrmInitData var1) {
      byte[] var3 = this.offlineLicenseKeySetId;
      boolean var2 = true;
      if (var3 != null) {
         return true;
      } else {
         if (getSchemeDatas(var1, this.uuid, true).isEmpty()) {
            if (var1.schemeDataCount != 1 || !var1.get(0).matches(C.COMMON_PSSH_UUID)) {
               return false;
            }

            String var6 = String.valueOf(this.uuid);
            StringBuilder var4 = new StringBuilder(String.valueOf(var6).length() + 72);
            var4.append("DrmInitData only contains common PSSH SchemeData. Assuming support for: ");
            var4.append(var6);
            Log.w("DefaultDrmSessionMgr", var4.toString());
         }

         String var5 = var1.schemeType;
         if (var5 == null || "cenc".equals(var5)) {
            return true;
         } else if ("cbcs".equals(var5)) {
            if (Util.SDK_INT < 25) {
               var2 = false;
            }

            return var2;
         } else {
            return !"cbc1".equals(var5) && !"cens".equals(var5);
         }
      }
   }

   private DefaultDrmSession createAndAcquireSession(List<DrmInitData.SchemeData> var1, boolean var2, DrmSessionEventListener.EventDispatcher var3) {
      Assertions.checkNotNull(this.exoMediaDrm);
      boolean var4 = this.playClearSamplesWithoutKeys;
      DefaultDrmSession var5 = new DefaultDrmSession(
         this.uuid,
         this.exoMediaDrm,
         this.provisioningManagerImpl,
         this.referenceCountListener,
         var1,
         this.mode,
         var4 | var2,
         var2,
         this.offlineLicenseKeySetId,
         this.keyRequestParameters,
         this.callback,
         (Looper)Assertions.checkNotNull(this.playbackLooper),
         this.loadErrorHandlingPolicy,
         (PlayerId)Assertions.checkNotNull(this.playerId)
      );
      var5.acquire(var3);
      if (this.sessionKeepaliveMs != -9223372036854775807L) {
         var5.acquire(null);
      }

      return var5;
   }

   private DefaultDrmSession createAndAcquireSessionWithRetry(
      List<DrmInitData.SchemeData> var1, boolean var2, DrmSessionEventListener.EventDispatcher var3, boolean var4
   ) {
      DefaultDrmSession var6 = this.createAndAcquireSession(var1, var2, var3);
      DefaultDrmSession var5 = var6;
      if (acquisitionFailedIndicatingResourceShortage(var6)) {
         var5 = var6;
         if (!this.keepaliveSessions.isEmpty()) {
            this.releaseAllKeepaliveSessions();
            this.undoAcquisition(var6, var3);
            var5 = this.createAndAcquireSession(var1, var2, var3);
         }
      }

      var6 = var5;
      if (acquisitionFailedIndicatingResourceShortage(var5)) {
         var6 = var5;
         if (var4) {
            var6 = var5;
            if (!this.preacquiredSessionReferences.isEmpty()) {
               this.releaseAllPreacquiredSessions();
               if (!this.keepaliveSessions.isEmpty()) {
                  this.releaseAllKeepaliveSessions();
               }

               this.undoAcquisition(var5, var3);
               var6 = this.createAndAcquireSession(var1, var2, var3);
            }
         }
      }

      return var6;
   }

   private static List<DrmInitData.SchemeData> getSchemeDatas(DrmInitData var0, UUID var1, boolean var2) {
      ArrayList var6 = new ArrayList(var0.schemeDataCount);

      for (int var3 = 0; var3 < var0.schemeDataCount; var3++) {
         DrmInitData.SchemeData var5 = var0.get(var3);
         boolean var4;
         if (var5.matches(var1) || C.CLEARKEY_UUID.equals(var1) && var5.matches(C.COMMON_PSSH_UUID)) {
            var4 = true;
         } else {
            var4 = false;
         }

         if (var4 && (var5.data != null || var2)) {
            var6.add(var5);
         }
      }

      return var6;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @EnsuresNonNull({"this.playbackLooper", "this.playbackHandler"})
   private void initPlaybackLooper(Looper var1) {
      synchronized (this){} // $VF: monitorenter 

      label87: {
         Throwable var10000;
         label86: {
            Looper var3;
            try {
               var3 = this.playbackLooper;
            } catch (Throwable var15) {
               var10000 = var15;
               boolean var10001 = false;
               break label86;
            }

            if (var3 == null) {
               label79:
               try {
                  this.playbackLooper = var1;
                  Handler var17 = new Handler(var1);
                  this.playbackHandler = var17;
               } catch (Throwable var13) {
                  var10000 = var13;
                  boolean var18 = false;
                  break label79;
               }
            } else {
               boolean var2;
               if (var3 == var1) {
                  var2 = true;
               } else {
                  var2 = false;
               }

               label81:
               try {
                  Assertions.checkState(var2);
                  Assertions.checkNotNull(this.playbackHandler);
               } catch (Throwable var14) {
                  var10000 = var14;
                  boolean var19 = false;
                  break label81;
               }
            }
            break label87;
         }

         Throwable var16 = var10000;
         // $VF: monitorexit
         throw var16;
      }

      // $VF: monitorexit
   }

   private DrmSession maybeAcquirePlaceholderSession(int var1, boolean var2) {
      ExoMediaDrm var4 = (ExoMediaDrm)Assertions.checkNotNull(this.exoMediaDrm);
      boolean var3;
      if (var4.getCryptoType() == 2 && FrameworkCryptoConfig.WORKAROUND_DEVICE_NEEDS_KEYS_TO_CONFIGURE_CODEC) {
         var3 = true;
      } else {
         var3 = false;
      }

      if (!var3 && Util.linearSearch(this.useDrmSessionsForClearContentTrackTypes, var1) != -1 && var4.getCryptoType() != 1) {
         DefaultDrmSession var5 = this.placeholderDrmSession;
         if (var5 == null) {
            DefaultDrmSession var6 = this.createAndAcquireSessionWithRetry(ImmutableList.of(), true, null, var2);
            this.sessions.add(var6);
            this.placeholderDrmSession = var6;
         } else {
            var5.acquire(null);
         }

         return this.placeholderDrmSession;
      } else {
         return null;
      }
   }

   private void maybeCreateMediaDrmHandler(Looper var1) {
      if (this.mediaDrmHandler == null) {
         this.mediaDrmHandler = new DefaultDrmSessionManager.MediaDrmHandler(this, var1);
      }
   }

   private void maybeReleaseMediaDrm() {
      if (this.exoMediaDrm != null && this.prepareCallsCount == 0 && this.sessions.isEmpty() && this.preacquiredSessionReferences.isEmpty()) {
         ((ExoMediaDrm)Assertions.checkNotNull(this.exoMediaDrm)).release();
         this.exoMediaDrm = null;
      }
   }

   private void releaseAllKeepaliveSessions() {
      UnmodifiableIterator var1 = ImmutableSet.copyOf(this.keepaliveSessions).iterator();

      while (var1.hasNext()) {
         ((DrmSession)var1.next()).release(null);
      }
   }

   private void releaseAllPreacquiredSessions() {
      UnmodifiableIterator var1 = ImmutableSet.copyOf(this.preacquiredSessionReferences).iterator();

      while (var1.hasNext()) {
         ((DefaultDrmSessionManager.PreacquiredSessionReference)var1.next()).release();
      }
   }

   private void undoAcquisition(DrmSession var1, DrmSessionEventListener.EventDispatcher var2) {
      var1.release(var2);
      if (this.sessionKeepaliveMs != -9223372036854775807L) {
         var1.release(null);
      }
   }

   @Override
   public DrmSession acquireSession(DrmSessionEventListener.EventDispatcher var1, Format var2) {
      boolean var3;
      if (this.prepareCallsCount > 0) {
         var3 = true;
      } else {
         var3 = false;
      }

      Assertions.checkState(var3);
      Assertions.checkStateNotNull(this.playbackLooper);
      return this.acquireSession(this.playbackLooper, var1, var2, true);
   }

   @Override
   public int getCryptoType(Format var1) {
      int var2 = ((ExoMediaDrm)Assertions.checkNotNull(this.exoMediaDrm)).getCryptoType();
      if (var1.drmInitData == null) {
         int var3 = MimeTypes.getTrackType(var1.sampleMimeType);
         if (Util.linearSearch(this.useDrmSessionsForClearContentTrackTypes, var3) == -1) {
            var2 = 0;
         }

         return var2;
      } else {
         if (!this.canAcquireSession(var1.drmInitData)) {
            var2 = 1;
         }

         return var2;
      }
   }

   @Override
   public DrmSessionManager.DrmSessionReference preacquireSession(DrmSessionEventListener.EventDispatcher var1, Format var2) {
      boolean var3;
      if (this.prepareCallsCount > 0) {
         var3 = true;
      } else {
         var3 = false;
      }

      Assertions.checkState(var3);
      Assertions.checkStateNotNull(this.playbackLooper);
      DefaultDrmSessionManager.PreacquiredSessionReference var4 = new DefaultDrmSessionManager.PreacquiredSessionReference(this, var1);
      var4.acquire(var2);
      return var4;
   }

   @Override
   public final void prepare() {
      int var1 = this.prepareCallsCount++;
      if (var1 == 0) {
         if (this.exoMediaDrm == null) {
            ExoMediaDrm var2 = this.exoMediaDrmProvider.acquireExoMediaDrm(this.uuid);
            this.exoMediaDrm = var2;
            var2.setOnEventListener(new DefaultDrmSessionManager.MediaDrmEventListener(this));
         } else if (this.sessionKeepaliveMs != -9223372036854775807L) {
            for (int var3 = 0; var3 < this.sessions.size(); var3++) {
               this.sessions.get(var3).acquire(null);
            }
         }
      }
   }

   @Override
   public final void release() {
      int var1 = this.prepareCallsCount - 1;
      this.prepareCallsCount = var1;
      if (var1 == 0) {
         if (this.sessionKeepaliveMs != -9223372036854775807L) {
            ArrayList var2 = new ArrayList<>(this.sessions);

            for (int var3 = 0; var3 < var2.size(); var3++) {
               ((DefaultDrmSession)var2.get(var3)).release(null);
            }
         }

         this.releaseAllPreacquiredSessions();
         this.maybeReleaseMediaDrm();
      }
   }

   public void setMode(int var1, byte[] var2) {
      Assertions.checkState(this.sessions.isEmpty());
      if (var1 == 1 || var1 == 3) {
         Assertions.checkNotNull(var2);
      }

      this.mode = var1;
      this.offlineLicenseKeySetId = var2;
   }

   @Override
   public void setPlayer(Looper var1, PlayerId var2) {
      this.initPlaybackLooper(var1);
      this.playerId = var2;
   }

   public static final class Builder {
      private ExoMediaDrm.Provider exoMediaDrmProvider;
      private final HashMap<String, String> keyRequestParameters = new HashMap<>();
      private LoadErrorHandlingPolicy loadErrorHandlingPolicy;
      private boolean multiSession;
      private boolean playClearSamplesWithoutKeys;
      private long sessionKeepaliveMs;
      private int[] useDrmSessionsForClearContentTrackTypes;
      private UUID uuid = C.WIDEVINE_UUID;

      public Builder() {
         this.exoMediaDrmProvider = FrameworkMediaDrm.DEFAULT_PROVIDER;
         this.loadErrorHandlingPolicy = new DefaultLoadErrorHandlingPolicy();
         this.useDrmSessionsForClearContentTrackTypes = new int[0];
         this.sessionKeepaliveMs = 300000L;
      }

      public DefaultDrmSessionManager build(MediaDrmCallback var1) {
         return new DefaultDrmSessionManager(
            this.uuid,
            this.exoMediaDrmProvider,
            var1,
            this.keyRequestParameters,
            this.multiSession,
            this.useDrmSessionsForClearContentTrackTypes,
            this.playClearSamplesWithoutKeys,
            this.loadErrorHandlingPolicy,
            this.sessionKeepaliveMs
         );
      }

      public DefaultDrmSessionManager.Builder setKeyRequestParameters(Map<String, String> var1) {
         this.keyRequestParameters.clear();
         if (var1 != null) {
            this.keyRequestParameters.putAll(var1);
         }

         return this;
      }

      public DefaultDrmSessionManager.Builder setLoadErrorHandlingPolicy(LoadErrorHandlingPolicy var1) {
         this.loadErrorHandlingPolicy = (LoadErrorHandlingPolicy)Assertions.checkNotNull(var1);
         return this;
      }

      public DefaultDrmSessionManager.Builder setMultiSession(boolean var1) {
         this.multiSession = var1;
         return this;
      }

      public DefaultDrmSessionManager.Builder setPlayClearSamplesWithoutKeys(boolean var1) {
         this.playClearSamplesWithoutKeys = var1;
         return this;
      }

      public DefaultDrmSessionManager.Builder setSessionKeepaliveMs(long var1) {
         boolean var3;
         if (var1 <= 0L && var1 != -9223372036854775807L) {
            var3 = false;
         } else {
            var3 = true;
         }

         Assertions.checkArgument(var3);
         this.sessionKeepaliveMs = var1;
         return this;
      }

      public DefaultDrmSessionManager.Builder setUseDrmSessionsForClearContent(int... var1) {
         for (int var4 : var1) {
            boolean var6 = true;
            boolean var5 = var6;
            if (var4 != 2) {
               if (var4 == 1) {
                  var5 = var6;
               } else {
                  var5 = false;
               }
            }

            Assertions.checkArgument(var5);
         }

         this.useDrmSessionsForClearContentTrackTypes = (int[])var1.clone();
         return this;
      }

      public DefaultDrmSessionManager.Builder setUuidAndExoMediaDrmProvider(UUID var1, ExoMediaDrm.Provider var2) {
         this.uuid = (UUID)Assertions.checkNotNull(var1);
         this.exoMediaDrmProvider = (ExoMediaDrm.Provider)Assertions.checkNotNull(var2);
         return this;
      }
   }

   private class MediaDrmEventListener implements ExoMediaDrm.OnEventListener {
      final DefaultDrmSessionManager this$0;

      private MediaDrmEventListener(DefaultDrmSessionManager var1) {
         this.this$0 = var1;
      }

      @Override
      public void onEvent(ExoMediaDrm var1, byte[] var2, int var3, int var4, byte[] var5) {
         ((DefaultDrmSessionManager.MediaDrmHandler)Assertions.checkNotNull(this.this$0.mediaDrmHandler)).obtainMessage(var3, var2).sendToTarget();
      }
   }

   private class MediaDrmHandler extends Handler {
      final DefaultDrmSessionManager this$0;

      public MediaDrmHandler(DefaultDrmSessionManager var1, Looper var2) {
         super(var2);
         this.this$0 = var1;
      }

      public void handleMessage(Message var1) {
         byte[] var2 = (byte[])var1.obj;
         if (var2 != null) {
            for (DefaultDrmSession var4 : this.this$0.sessions) {
               if (var4.hasSessionId(var2)) {
                  var4.onMediaDrmEvent(var1.what);
                  break;
               }
            }
         }
      }
   }

   public static final class MissingSchemeDataException extends Exception {
      private MissingSchemeDataException(UUID var1) {
         String var3 = String.valueOf(var1);
         StringBuilder var2 = new StringBuilder(String.valueOf(var3).length() + 29);
         var2.append("Media does not support uuid: ");
         var2.append(var3);
         super(var2.toString());
      }
   }

   @Documented
   @Retention(RetentionPolicy.SOURCE)
   @Target({ElementType.TYPE_USE})
   public @interface Mode {
   }

   private class PreacquiredSessionReference implements DrmSessionManager.DrmSessionReference {
      private final DrmSessionEventListener.EventDispatcher eventDispatcher;
      private boolean isReleased;
      private DrmSession session;
      final DefaultDrmSessionManager this$0;

      public PreacquiredSessionReference(DefaultDrmSessionManager var1, DrmSessionEventListener.EventDispatcher var2) {
         this.this$0 = var1;
         this.eventDispatcher = var2;
      }

      public void acquire(Format var1) {
         ((Handler)Assertions.checkNotNull(this.this$0.playbackHandler))
            .post(new DefaultDrmSessionManager$PreacquiredSessionReference$$ExternalSyntheticLambda1(this, var1));
      }

      @Override
      public void release() {
         Util.postOrRun(
            (Handler)Assertions.checkNotNull(this.this$0.playbackHandler),
            new DefaultDrmSessionManager$PreacquiredSessionReference$$ExternalSyntheticLambda0(this)
         );
      }
   }

   private class ProvisioningManagerImpl implements DefaultDrmSession.ProvisioningManager {
      private DefaultDrmSession provisioningSession;
      private final Set<DefaultDrmSession> sessionsAwaitingProvisioning = new HashSet<>();

      public ProvisioningManagerImpl(DefaultDrmSessionManager var1) {
      }

      @Override
      public void onProvisionCompleted() {
         this.provisioningSession = null;
         ImmutableList var1 = ImmutableList.copyOf(this.sessionsAwaitingProvisioning);
         this.sessionsAwaitingProvisioning.clear();
         UnmodifiableIterator var2 = var1.iterator();

         while (var2.hasNext()) {
            ((DefaultDrmSession)var2.next()).onProvisionCompleted();
         }
      }

      @Override
      public void onProvisionError(Exception var1, boolean var2) {
         this.provisioningSession = null;
         ImmutableList var3 = ImmutableList.copyOf(this.sessionsAwaitingProvisioning);
         this.sessionsAwaitingProvisioning.clear();
         UnmodifiableIterator var4 = var3.iterator();

         while (var4.hasNext()) {
            ((DefaultDrmSession)var4.next()).onProvisionError(var1, var2);
         }
      }

      public void onSessionFullyReleased(DefaultDrmSession var1) {
         this.sessionsAwaitingProvisioning.remove(var1);
         if (this.provisioningSession == var1) {
            this.provisioningSession = null;
            if (!this.sessionsAwaitingProvisioning.isEmpty()) {
               var1 = this.sessionsAwaitingProvisioning.iterator().next();
               this.provisioningSession = var1;
               var1.provision();
            }
         }
      }

      @Override
      public void provisionRequired(DefaultDrmSession var1) {
         this.sessionsAwaitingProvisioning.add(var1);
         if (this.provisioningSession == null) {
            this.provisioningSession = var1;
            var1.provision();
         }
      }
   }

   private class ReferenceCountListenerImpl implements DefaultDrmSession.ReferenceCountListener {
      final DefaultDrmSessionManager this$0;

      private ReferenceCountListenerImpl(DefaultDrmSessionManager var1) {
         this.this$0 = var1;
      }

      @Override
      public void onReferenceCountDecremented(DefaultDrmSession var1, int var2) {
         if (var2 == 1 && this.this$0.prepareCallsCount > 0 && this.this$0.sessionKeepaliveMs != -9223372036854775807L) {
            this.this$0.keepaliveSessions.add(var1);
            ((Handler)Assertions.checkNotNull(this.this$0.playbackHandler))
               .postAtTime(
                  new DefaultDrmSessionManager$ReferenceCountListenerImpl$$ExternalSyntheticLambda0(var1),
                  var1,
                  SystemClock.uptimeMillis() + this.this$0.sessionKeepaliveMs
               );
         } else if (var2 == 0) {
            this.this$0.sessions.remove(var1);
            if (this.this$0.placeholderDrmSession == var1) {
               this.this$0.placeholderDrmSession = null;
            }

            if (this.this$0.noMultiSessionDrmSession == var1) {
               this.this$0.noMultiSessionDrmSession = null;
            }

            this.this$0.provisioningManagerImpl.onSessionFullyReleased(var1);
            if (this.this$0.sessionKeepaliveMs != -9223372036854775807L) {
               ((Handler)Assertions.checkNotNull(this.this$0.playbackHandler)).removeCallbacksAndMessages(var1);
               this.this$0.keepaliveSessions.remove(var1);
            }
         }

         this.this$0.maybeReleaseMediaDrm();
      }

      @Override
      public void onReferenceCountIncremented(DefaultDrmSession var1, int var2) {
         if (this.this$0.sessionKeepaliveMs != -9223372036854775807L) {
            this.this$0.keepaliveSessions.remove(var1);
            ((Handler)Assertions.checkNotNull(this.this$0.playbackHandler)).removeCallbacksAndMessages(var1);
         }
      }
   }
}
