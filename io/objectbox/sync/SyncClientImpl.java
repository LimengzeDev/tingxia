package io.objectbox.sync;

import io.objectbox.BoxStore;
import io.objectbox.InternalAccess;
import io.objectbox.sync.listener.SyncChangeListener;
import io.objectbox.sync.listener.SyncCompletedListener;
import io.objectbox.sync.listener.SyncConnectionListener;
import io.objectbox.sync.listener.SyncListener;
import io.objectbox.sync.listener.SyncLoginListener;
import io.objectbox.sync.listener.SyncTimeListener;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import javax.annotation.Nullable;

public class SyncClientImpl implements SyncClient {
   @Nullable
   private BoxStore boxStore;
   @Nullable
   private volatile SyncCompletedListener completedListener;
   @Nullable
   private volatile SyncConnectionListener connectionListener;
   @Nullable
   private final ConnectivityMonitor connectivityMonitor;
   private volatile long handle;
   private final SyncClientImpl.InternalSyncClientListener internalListener;
   private volatile long lastLoginCode;
   @Nullable
   private volatile SyncLoginListener loginListener;
   private final String serverUrl;
   private volatile boolean started;
   @Nullable
   private volatile SyncTimeListener timeListener;

   SyncClientImpl(SyncBuilder var1) {
      this.boxStore = var1.boxStore;
      String var5 = var1.url;
      this.serverUrl = var5;
      this.connectivityMonitor = var1.platform.getConnectivityMonitor();
      long var2 = nativeCreate(InternalAccess.getHandle(var1.boxStore), var5, var1.trustedCertPaths);
      if (var2 != 0L) {
         this.handle = var2;
         if (var1.requestUpdatesMode != SyncBuilder.RequestUpdatesMode.AUTO) {
            boolean var4;
            if (var1.requestUpdatesMode != SyncBuilder.RequestUpdatesMode.MANUAL) {
               var4 = true;
            } else {
               var4 = false;
            }

            this.nativeSetRequestUpdatesMode(var2, var4, false);
         }

         if (var1.uncommittedAcks) {
            this.nativeSetUncommittedAcks(var2, true);
         }

         if (var1.listener != null) {
            this.setSyncListener(var1.listener);
         } else {
            this.loginListener = var1.loginListener;
            this.completedListener = var1.completedListener;
            if (var1.changeListener != null) {
               this.setSyncChangeListener(var1.changeListener);
            }

            this.connectionListener = var1.connectionListener;
            this.timeListener = var1.timeListener;
         }

         SyncClientImpl.InternalSyncClientListener var6 = new SyncClientImpl.InternalSyncClientListener(this);
         this.internalListener = var6;
         this.nativeSetListener(var2, var6);
         this.setLoginCredentials(var1.credentials);
         InternalAccess.setSyncClient(var1.boxStore, this);
      } else {
         throw new RuntimeException("Failed to create sync client: handle is zero.");
      }
   }

   private long getHandle() {
      long var1 = this.handle;
      if (var1 != 0L) {
         return var1;
      } else {
         throw new IllegalStateException("SyncClient already closed");
      }
   }

   private native boolean nativeCancelUpdates(long var1);

   private static native long nativeCreate(long var0, String var2, @Nullable String[] var3);

   private native void nativeDelete(long var1);

   private native int nativeGetState(long var1);

   private native void nativeObjectsMessageAddBytes(long var1, long var3, byte[] var5, boolean var6);

   private native void nativeObjectsMessageAddString(long var1, long var3, String var5);

   private native boolean nativeObjectsMessageSend(long var1, long var3);

   private native long nativeObjectsMessageStart(long var1, @Nullable String var3);

   private native boolean nativeRequestFullSync(long var1, boolean var3);

   private native boolean nativeRequestUpdates(long var1, boolean var3);

   private native long nativeRoundtripTime(long var1);

   private native long nativeServerTime(long var1);

   private native long nativeServerTimeDiff(long var1);

   private native void nativeSetListener(long var1, @Nullable SyncClientImpl.InternalSyncClientListener var3);

   private native void nativeSetLoginInfo(long var1, long var3, @Nullable byte[] var5);

   private native void nativeSetRequestUpdatesMode(long var1, boolean var3, boolean var4);

   private native void nativeSetSyncChangesListener(long var1, @Nullable SyncChangeListener var3);

   private native void nativeSetUncommittedAcks(long var1, boolean var3);

   private native void nativeStart(long var1);

   private native void nativeStop(long var1);

   private native boolean nativeTriggerReconnect(long var1);

   @Override
   public boolean awaitFirstLogin(long var1) {
      if (!this.started) {
         this.start();
      }

      return this.internalListener.awaitFirstLogin(var1);
   }

   @Override
   public boolean cancelUpdates() {
      return this.nativeCancelUpdates(this.getHandle());
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public void close() {
      synchronized (this){} // $VF: monitorenter 

      long var1;
      label334: {
         Throwable var10000;
         label335: {
            ConnectivityMonitor var3;
            try {
               var3 = this.connectivityMonitor;
            } catch (Throwable var59) {
               var10000 = var59;
               boolean var10001 = false;
               break label335;
            }

            if (var3 != null) {
               try {
                  var3.removeObserver();
               } catch (Throwable var58) {
                  var10000 = var58;
                  boolean var62 = false;
                  break label335;
               }
            }

            try {
               var60 = this.boxStore;
            } catch (Throwable var57) {
               var10000 = var57;
               boolean var63 = false;
               break label335;
            }

            if (var60 != null) {
               try {
                  if (var60.getSyncClient() == this) {
                     InternalAccess.setSyncClient(var60, null);
                  }
               } catch (Throwable var56) {
                  var10000 = var56;
                  boolean var64 = false;
                  break label335;
               }

               try {
                  this.boxStore = null;
               } catch (Throwable var55) {
                  var10000 = var55;
                  boolean var65 = false;
                  break label335;
               }
            }

            label310:
            try {
               var1 = this.handle;
               this.handle = 0L;
               // $VF: monitorexit
               break label334;
            } catch (Throwable var54) {
               var10000 = var54;
               boolean var66 = false;
               break label310;
            }
         }

         while (true) {
            Throwable var61 = var10000;

            try {
               // $VF: monitorexit
               throw var61;
            } catch (Throwable var53) {
               var10000 = var53;
               boolean var67 = false;
               continue;
            }
         }
      }

      if (var1 != 0L) {
         this.nativeDelete(var1);
      }
   }

   @Override
   protected void finalize() throws Throwable {
      this.close();
      super.finalize();
   }

   @Override
   public long getLastLoginCode() {
      return this.lastLoginCode;
   }

   @Override
   public long getRoundtripTimeNanos() {
      return this.nativeRoundtripTime(this.getHandle());
   }

   @Override
   public long getServerTimeDiffNanos() {
      return this.nativeServerTimeDiff(this.getHandle());
   }

   @Override
   public long getServerTimeNanos() {
      return this.nativeServerTime(this.getHandle());
   }

   @Override
   public String getServerUrl() {
      return this.serverUrl;
   }

   public SyncState getSyncState() {
      return SyncState.fromId(this.nativeGetState(this.getHandle()));
   }

   @Override
   public boolean isLoggedIn() {
      boolean var1;
      if (this.lastLoginCode == 20L) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   @Override
   public boolean isStarted() {
      return this.started;
   }

   @Override
   public void notifyConnectionAvailable() {
      this.nativeTriggerReconnect(this.getHandle());
   }

   @Override
   public boolean requestFullSync() {
      return this.nativeRequestFullSync(this.getHandle(), false);
   }

   public boolean requestFullSyncAndUpdates() {
      return this.nativeRequestFullSync(this.getHandle(), true);
   }

   @Override
   public boolean requestUpdates() {
      return this.nativeRequestUpdates(this.getHandle(), true);
   }

   @Override
   public boolean requestUpdatesOnce() {
      return this.nativeRequestUpdates(this.getHandle(), false);
   }

   @Override
   public void setLoginCredentials(SyncCredentials var1) {
      SyncCredentialsToken var2 = (SyncCredentialsToken)var1;
      this.nativeSetLoginInfo(this.getHandle(), var2.getTypeId(), var2.getTokenBytes());
      var2.clear();
   }

   @Override
   public void setSyncChangeListener(@Nullable SyncChangeListener var1) {
      this.nativeSetSyncChangesListener(this.getHandle(), var1);
   }

   @Override
   public void setSyncCompletedListener(@Nullable SyncCompletedListener var1) {
      this.completedListener = var1;
   }

   @Override
   public void setSyncConnectionListener(@Nullable SyncConnectionListener var1) {
      this.connectionListener = var1;
   }

   @Override
   public void setSyncListener(@Nullable SyncListener var1) {
      this.loginListener = var1;
      this.completedListener = var1;
      this.timeListener = var1;
      this.connectionListener = var1;
      this.setSyncChangeListener(var1);
   }

   @Override
   public void setSyncLoginListener(@Nullable SyncLoginListener var1) {
      this.loginListener = var1;
   }

   @Override
   public void setSyncTimeListener(@Nullable SyncTimeListener var1) {
      this.timeListener = var1;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public void start() {
      synchronized (this){} // $VF: monitorenter 

      label55: {
         Throwable var10000;
         label59: {
            ConnectivityMonitor var1;
            try {
               this.nativeStart(this.getHandle());
               this.started = true;
               var1 = this.connectivityMonitor;
            } catch (Throwable var7) {
               var10000 = var7;
               boolean var10001 = false;
               break label59;
            }

            if (var1 == null) {
               break label55;
            }

            label50:
            try {
               var1.setObserver(this);
               break label55;
            } catch (Throwable var6) {
               var10000 = var6;
               boolean var9 = false;
               break label50;
            }
         }

         Throwable var8 = var10000;
         // $VF: monitorexit
         throw var8;
      }

      // $VF: monitorexit
   }

   @Override
   public ObjectsMessageBuilder startObjectsMessage(long var1, @Nullable String var3) {
      return new SyncClientImpl.ObjectsMessageBuilderImpl(this, var1, var3);
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public void stop() {
      synchronized (this){} // $VF: monitorenter 

      label82: {
         Throwable var10000;
         label86: {
            ConnectivityMonitor var1;
            try {
               var1 = this.connectivityMonitor;
            } catch (Throwable var13) {
               var10000 = var13;
               boolean var10001 = false;
               break label86;
            }

            if (var1 != null) {
               try {
                  var1.removeObserver();
               } catch (Throwable var12) {
                  var10000 = var12;
                  boolean var15 = false;
                  break label86;
               }
            }

            label74:
            try {
               this.nativeStop(this.getHandle());
               this.started = false;
               break label82;
            } catch (Throwable var11) {
               var10000 = var11;
               boolean var16 = false;
               break label74;
            }
         }

         Throwable var14 = var10000;
         // $VF: monitorexit
         throw var14;
      }

      // $VF: monitorexit
   }

   private class InternalSyncClientListener {
      private final CountDownLatch firstLoginLatch;
      final SyncClientImpl this$0;

      private InternalSyncClientListener(SyncClientImpl var1) {
         this.this$0 = var1;
         this.firstLoginLatch = new CountDownLatch(1);
      }

      boolean awaitFirstLogin(long var1) {
         try {
            return this.firstLoginLatch.await(var1, TimeUnit.MILLISECONDS);
         } catch (InterruptedException var5) {
            return false;
         }
      }

      public void onDisconnect() {
         SyncConnectionListener var1 = this.this$0.connectionListener;
         if (var1 != null) {
            var1.onDisconnected();
         }
      }

      public void onLogin() {
         this.this$0.lastLoginCode = 20L;
         this.firstLoginLatch.countDown();
         SyncLoginListener var1 = this.this$0.loginListener;
         if (var1 != null) {
            var1.onLoggedIn();
         }
      }

      public void onLoginFailure(long var1) {
         this.this$0.lastLoginCode = var1;
         this.firstLoginLatch.countDown();
         SyncLoginListener var3 = this.this$0.loginListener;
         if (var3 != null) {
            var3.onLoginFailed(var1);
         }
      }

      public void onServerTimeUpdate(long var1) {
         SyncTimeListener var3 = this.this$0.timeListener;
         if (var3 != null) {
            var3.onServerTimeUpdate(var1);
         }
      }

      public void onSyncComplete() {
         SyncCompletedListener var1 = this.this$0.completedListener;
         if (var1 != null) {
            var1.onUpdatesCompleted();
         }
      }
   }

   public static class ObjectsMessageBuilderImpl implements ObjectsMessageBuilder {
      private final long builderHandle;
      private boolean sent;
      private final SyncClientImpl syncClient;

      private ObjectsMessageBuilderImpl(SyncClientImpl var1, long var2, @Nullable String var4) {
         this.syncClient = var1;
         this.builderHandle = var1.nativeObjectsMessageStart(var2, var4);
      }

      private void checkNotSent() {
         if (this.sent) {
            throw new IllegalStateException("Already sent this message, start a new one instead.");
         }
      }

      public SyncClientImpl.ObjectsMessageBuilderImpl addBytes(long var1, byte[] var3, boolean var4) {
         this.checkNotSent();
         this.syncClient.nativeObjectsMessageAddBytes(this.builderHandle, var1, var3, var4);
         return this;
      }

      public SyncClientImpl.ObjectsMessageBuilderImpl addString(long var1, String var3) {
         this.checkNotSent();
         this.syncClient.nativeObjectsMessageAddString(this.builderHandle, var1, var3);
         return this;
      }

      @Override
      public boolean send() {
         if (!this.syncClient.isStarted()) {
            return false;
         } else {
            this.checkNotSent();
            this.sent = true;
            SyncClientImpl var1 = this.syncClient;
            return var1.nativeObjectsMessageSend(var1.getHandle(), this.builderHandle);
         }
      }
   }
}
