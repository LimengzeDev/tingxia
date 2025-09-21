package io.objectbox.sync.server;

import io.objectbox.BoxStore;
import io.objectbox.sync.SyncCredentials;
import io.objectbox.sync.listener.SyncChangeListener;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.Nullable;

public class SyncServerBuilder {
   final BoxStore boxStore;
   @Nullable
   String certificatePath;
   SyncChangeListener changeListener;
   final List<SyncCredentials> credentials = new ArrayList<>();
   final List<PeerInfo> peers = new ArrayList<>();
   final String url;

   public SyncServerBuilder(BoxStore var1, String var2, SyncCredentials var3) {
      this.checkNotNull(var1, "BoxStore is required.");
      this.checkNotNull(var2, "Sync server URL is required.");
      this.checkNotNull(var3, "Authenticator credentials are required.");
      if (BoxStore.isSyncServerAvailable()) {
         this.boxStore = var1;
         this.url = var2;
         this.authenticatorCredentials(var3);
      } else {
         throw new IllegalStateException("This library does not include ObjectBox Sync Server. Please visit https://objectbox.io/sync/ for options.");
      }
   }

   private void checkNotNull(Object var1, String var2) {
      if (var1 == null) {
         throw new IllegalArgumentException(var2);
      }
   }

   public SyncServerBuilder authenticatorCredentials(SyncCredentials var1) {
      this.checkNotNull(var1, "Authenticator credentials must not be null.");
      this.credentials.add(var1);
      return this;
   }

   public SyncServer build() {
      if (!this.credentials.isEmpty()) {
         return new SyncServerImpl(this);
      } else {
         throw new IllegalStateException("At least one authenticator is required.");
      }
   }

   public SyncServer buildAndStart() {
      SyncServer var1 = this.build();
      var1.start();
      return var1;
   }

   public SyncServerBuilder certificatePath(String var1) {
      this.certificatePath = var1;
      return this;
   }

   public SyncServerBuilder changeListener(SyncChangeListener var1) {
      this.changeListener = var1;
      return this;
   }

   public SyncServerBuilder peer(String var1) {
      return this.peer(var1, SyncCredentials.none());
   }

   public SyncServerBuilder peer(String var1, SyncCredentials var2) {
      this.peers.add(new PeerInfo(var1, var2));
      return this;
   }
}
