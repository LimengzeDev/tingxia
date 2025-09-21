package com.google.firebase.database.core;

import com.google.firebase.database.connection.ConnectionContext;
import com.google.firebase.database.connection.HostInfo;
import com.google.firebase.database.connection.PersistentConnection;
import com.google.firebase.database.core.persistence.PersistenceManager;
import com.google.firebase.database.logging.Logger;
import java.io.File;
import java.util.List;

public interface Platform {
   PersistenceManager createPersistenceManager(Context var1, String var2);

   String getPlatformVersion();

   File getSSLCacheDirectory();

   String getUserAgent(Context var1);

   EventTarget newEventTarget(Context var1);

   Logger newLogger(Context var1, Logger.Level var2, List<String> var3);

   PersistentConnection newPersistentConnection(Context var1, ConnectionContext var2, HostInfo var3, PersistentConnection.Delegate var4);

   RunLoop newRunLoop(Context var1);
}
