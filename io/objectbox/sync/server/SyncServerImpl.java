package io.objectbox.sync.server;

import io.objectbox.InternalAccess;
import io.objectbox.sync.SyncCredentialsToken;
import io.objectbox.sync.listener.SyncChangeListener;
import javax.annotation.Nullable;

public class SyncServerImpl implements SyncServer {
   private volatile long handle;
   @Nullable
   private volatile SyncChangeListener syncChangeListener;
   private final String url;

   SyncServerImpl(SyncServerBuilder var1) {
      String var4 = var1.url;
      this.url = var4;
      long var2 = nativeCreate(InternalAccess.getHandle(var1.boxStore), var4, var1.certificatePath);
      if (var2 == 0L) {
         throw new RuntimeException("Failed to create sync server: handle is zero.");
      } else {
         this.handle = var2;

         for (SyncCredentialsToken var7 : var1.credentials) {
            this.nativeSetAuthenticator(var2, var7.getTypeId(), var7.getTokenBytes());
            var7.clear();
         }

         for (PeerInfo var6 : var1.peers) {
            SyncCredentialsToken var9 = (SyncCredentialsToken)var6.credentials;
            this.nativeAddPeer(var2, var6.url, var9.getTypeId(), var9.getTokenBytes());
         }

         if (var1.changeListener != null) {
            this.setSyncChangeListener(var1.changeListener);
         }
      }
   }

   private long getHandle() {
      long var1 = this.handle;
      if (var1 != 0L) {
         return var1;
      } else {
         throw new IllegalStateException("SyncServer already closed");
      }
   }

   private native void nativeAddPeer(long var1, String var3, long var4, @Nullable byte[] var6);

   private static native long nativeCreate(long var0, String var2, @Nullable String var3);

   private native void nativeDelete(long var1);

   private native int nativeGetPort(long var1);

   private native String nativeGetStatsString(long var1);

   private native boolean nativeIsRunning(long var1);

   private native void nativeSetAuthenticator(long var1, long var3, @Nullable byte[] var5);

   private native void nativeSetSyncChangesListener(long var1, @Nullable SyncChangeListener var3);

   private native void nativeStart(long var1);

   private native void nativeStop(long var1);

   @Override
   public void close() {
      long var1 = this.handle;
      this.handle = 0L;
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
   public int getPort() {
      return this.nativeGetPort(this.getHandle());
   }

   @Override
   public String getStatsString() {
      return this.nativeGetStatsString(this.getHandle());
   }

   @Override
   public String getUrl() {
      return this.url;
   }

   @Override
   public boolean isRunning() {
      return this.nativeIsRunning(this.getHandle());
   }

   @Override
   public void setSyncChangeListener(@Nullable SyncChangeListener var1) {
      this.syncChangeListener = var1;
      this.nativeSetSyncChangesListener(this.getHandle(), var1);
   }

   @Override
   public void start() {
      this.nativeStart(this.getHandle());
   }

   @Override
   public void stop() {
      this.nativeStop(this.getHandle());
   }
}
