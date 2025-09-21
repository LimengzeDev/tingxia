package io.objectbox.sync.server;

import io.objectbox.sync.SyncCredentials;

class PeerInfo {
   SyncCredentials credentials;
   String url;

   PeerInfo(String var1, SyncCredentials var2) {
      this.url = var1;
      this.credentials = var2;
   }
}
