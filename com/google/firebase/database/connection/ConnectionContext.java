package com.google.firebase.database.connection;

import com.google.firebase.database.logging.Logger;
import java.util.concurrent.ScheduledExecutorService;

public class ConnectionContext {
   private final ConnectionTokenProvider appCheckTokenProvider;
   private final String applicationId;
   private final ConnectionTokenProvider authTokenProvider;
   private final String clientSdkVersion;
   private final ScheduledExecutorService executorService;
   private final Logger logger;
   private final boolean persistenceEnabled;
   private final String sslCacheDirectory;
   private final String userAgent;

   public ConnectionContext(
      Logger var1,
      ConnectionTokenProvider var2,
      ConnectionTokenProvider var3,
      ScheduledExecutorService var4,
      boolean var5,
      String var6,
      String var7,
      String var8,
      String var9
   ) {
      this.logger = var1;
      this.authTokenProvider = var2;
      this.appCheckTokenProvider = var3;
      this.executorService = var4;
      this.persistenceEnabled = var5;
      this.clientSdkVersion = var6;
      this.userAgent = var7;
      this.applicationId = var8;
      this.sslCacheDirectory = var9;
   }

   public ConnectionTokenProvider getAppCheckTokenProvider() {
      return this.appCheckTokenProvider;
   }

   public String getApplicationId() {
      return this.applicationId;
   }

   public ConnectionTokenProvider getAuthTokenProvider() {
      return this.authTokenProvider;
   }

   public String getClientSdkVersion() {
      return this.clientSdkVersion;
   }

   public ScheduledExecutorService getExecutorService() {
      return this.executorService;
   }

   public Logger getLogger() {
      return this.logger;
   }

   public String getSslCacheDirectory() {
      return this.sslCacheDirectory;
   }

   public String getUserAgent() {
      return this.userAgent;
   }

   public boolean isPersistenceEnabled() {
      return this.persistenceEnabled;
   }
}
