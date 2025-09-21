package io.objectbox.sync;

import io.objectbox.BoxStore;
import io.objectbox.sync.internal.Platform;
import io.objectbox.sync.listener.SyncChangeListener;
import io.objectbox.sync.listener.SyncCompletedListener;
import io.objectbox.sync.listener.SyncConnectionListener;
import io.objectbox.sync.listener.SyncListener;
import io.objectbox.sync.listener.SyncLoginListener;
import io.objectbox.sync.listener.SyncTimeListener;
import java.util.Arrays;
import javax.annotation.Nullable;

public class SyncBuilder {
   final BoxStore boxStore;
   @Nullable
   SyncChangeListener changeListener;
   @Nullable
   SyncCompletedListener completedListener;
   @Nullable
   SyncConnectionListener connectionListener;
   final SyncCredentials credentials;
   @Nullable
   SyncListener listener;
   @Nullable
   SyncLoginListener loginListener;
   final Platform platform;
   SyncBuilder.RequestUpdatesMode requestUpdatesMode = SyncBuilder.RequestUpdatesMode.AUTO;
   @Nullable
   SyncTimeListener timeListener;
   @Nullable
   String[] trustedCertPaths;
   boolean uncommittedAcks;
   final String url;

   public SyncBuilder(BoxStore var1, String var2, SyncCredentials var3) {
      this.checkNotNull(var1, "BoxStore is required.");
      this.checkNotNull(var2, "Sync server URL is required.");
      this.checkNotNull(var3, "Sync credentials are required.");
      if (BoxStore.isSyncAvailable()) {
         this.platform = Platform.findPlatform();
         this.boxStore = var1;
         this.url = var2;
         this.credentials = var3;
      } else {
         throw new IllegalStateException("This library does not include ObjectBox Sync. Please visit https://objectbox.io/sync/ for options.");
      }
   }

   private void checkNotNull(Object var1, String var2) {
      if (var1 == null) {
         throw new IllegalArgumentException(var2);
      }
   }

   public SyncClient build() {
      if (this.boxStore.getSyncClient() == null) {
         return new SyncClientImpl(this);
      } else {
         throw new IllegalStateException("The given store is already associated with a Sync client, close it first.");
      }
   }

   public SyncClient buildAndStart() {
      SyncClient var1 = this.build();
      var1.start();
      return var1;
   }

   public SyncBuilder changeListener(SyncChangeListener var1) {
      this.changeListener = var1;
      return this;
   }

   public SyncBuilder completedListener(SyncCompletedListener var1) {
      this.completedListener = var1;
      return this;
   }

   public SyncBuilder connectionListener(SyncConnectionListener var1) {
      this.connectionListener = var1;
      return this;
   }

   public SyncBuilder listener(SyncListener var1) {
      this.listener = var1;
      return this;
   }

   public SyncBuilder loginListener(SyncLoginListener var1) {
      this.loginListener = var1;
      return this;
   }

   public SyncBuilder requestUpdatesMode(SyncBuilder.RequestUpdatesMode var1) {
      this.requestUpdatesMode = var1;
      return this;
   }

   public SyncBuilder timeListener(SyncTimeListener var1) {
      this.timeListener = var1;
      return this;
   }

   public SyncBuilder trustedCertificates(String[] var1) {
      this.trustedCertPaths = Arrays.copyOf(var1, var1.length);
      return this;
   }

   public SyncBuilder uncommittedAcks() {
      this.uncommittedAcks = true;
      return this;
   }

   public static enum RequestUpdatesMode {
      AUTO,
      AUTO_NO_PUSHES,
      MANUAL;
      private static final SyncBuilder.RequestUpdatesMode[] $VALUES;

      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         SyncBuilder.RequestUpdatesMode var0 = new SyncBuilder.RequestUpdatesMode();
         MANUAL = var0;
         SyncBuilder.RequestUpdatesMode var2 = new SyncBuilder.RequestUpdatesMode();
         AUTO = var2;
         SyncBuilder.RequestUpdatesMode var1 = new SyncBuilder.RequestUpdatesMode();
         AUTO_NO_PUSHES = var1;
         $VALUES = new SyncBuilder.RequestUpdatesMode[]{var0, var2, var1};
      }
   }
}
