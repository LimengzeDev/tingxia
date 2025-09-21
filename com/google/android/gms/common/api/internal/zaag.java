package com.google.android.gms.common.api.internal;

import androidx.fragment.app.FragmentActivity;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.PendingResult;
import com.google.android.gms.common.api.Status;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.concurrent.TimeUnit;

public class zaag extends GoogleApiClient {
   private final String zaa = "Method is not supported by connectionless client. APIs supporting connectionless client must not call this method.";

   public zaag(String var1) {
   }

   @Override
   public final ConnectionResult blockingConnect() {
      throw new UnsupportedOperationException(this.zaa);
   }

   @Override
   public final ConnectionResult blockingConnect(long var1, TimeUnit var3) {
      throw new UnsupportedOperationException(this.zaa);
   }

   @Override
   public final PendingResult<Status> clearDefaultAccountAndReconnect() {
      throw new UnsupportedOperationException(this.zaa);
   }

   @Override
   public final void connect() {
      throw new UnsupportedOperationException(this.zaa);
   }

   @Override
   public final void disconnect() {
      throw new UnsupportedOperationException(this.zaa);
   }

   @Override
   public final void dump(String var1, FileDescriptor var2, PrintWriter var3, String[] var4) {
      throw new UnsupportedOperationException(this.zaa);
   }

   @Override
   public final ConnectionResult getConnectionResult(Api<?> var1) {
      throw new UnsupportedOperationException(this.zaa);
   }

   @Override
   public final boolean hasConnectedApi(Api<?> var1) {
      throw new UnsupportedOperationException(this.zaa);
   }

   @Override
   public final boolean isConnected() {
      throw new UnsupportedOperationException(this.zaa);
   }

   @Override
   public final boolean isConnecting() {
      throw new UnsupportedOperationException(this.zaa);
   }

   @Override
   public final boolean isConnectionCallbacksRegistered(GoogleApiClient.ConnectionCallbacks var1) {
      throw new UnsupportedOperationException(this.zaa);
   }

   @Override
   public final boolean isConnectionFailedListenerRegistered(GoogleApiClient.OnConnectionFailedListener var1) {
      throw new UnsupportedOperationException(this.zaa);
   }

   @Override
   public final void reconnect() {
      throw new UnsupportedOperationException(this.zaa);
   }

   @Override
   public final void registerConnectionCallbacks(GoogleApiClient.ConnectionCallbacks var1) {
      throw new UnsupportedOperationException(this.zaa);
   }

   @Override
   public final void registerConnectionFailedListener(GoogleApiClient.OnConnectionFailedListener var1) {
      throw new UnsupportedOperationException(this.zaa);
   }

   @Override
   public final void stopAutoManage(FragmentActivity var1) {
      throw new UnsupportedOperationException(this.zaa);
   }

   @Override
   public final void unregisterConnectionCallbacks(GoogleApiClient.ConnectionCallbacks var1) {
      throw new UnsupportedOperationException(this.zaa);
   }

   @Override
   public final void unregisterConnectionFailedListener(GoogleApiClient.OnConnectionFailedListener var1) {
      throw new UnsupportedOperationException(this.zaa);
   }
}
