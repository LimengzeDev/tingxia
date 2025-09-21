package io.objectbox.sync;

import io.objectbox.sync.listener.SyncChangeListener;
import io.objectbox.sync.listener.SyncCompletedListener;
import io.objectbox.sync.listener.SyncConnectionListener;
import io.objectbox.sync.listener.SyncListener;
import io.objectbox.sync.listener.SyncLoginListener;
import io.objectbox.sync.listener.SyncTimeListener;
import java.io.Closeable;
import javax.annotation.Nullable;

public interface SyncClient extends Closeable {
   boolean awaitFirstLogin(long var1);

   boolean cancelUpdates();

   @Override
   void close();

   long getLastLoginCode();

   long getRoundtripTimeNanos();

   long getServerTimeDiffNanos();

   long getServerTimeNanos();

   String getServerUrl();

   boolean isLoggedIn();

   boolean isStarted();

   void notifyConnectionAvailable();

   boolean requestFullSync();

   boolean requestUpdates();

   boolean requestUpdatesOnce();

   void setLoginCredentials(SyncCredentials var1);

   void setSyncChangeListener(@Nullable SyncChangeListener var1);

   void setSyncCompletedListener(@Nullable SyncCompletedListener var1);

   void setSyncConnectionListener(@Nullable SyncConnectionListener var1);

   void setSyncListener(@Nullable SyncListener var1);

   void setSyncLoginListener(@Nullable SyncLoginListener var1);

   void setSyncTimeListener(@Nullable SyncTimeListener var1);

   void start();

   ObjectsMessageBuilder startObjectsMessage(long var1, @Nullable String var3);

   void stop();
}
