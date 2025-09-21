package com.google.firebase.database.core;

import com.google.android.gms.common.internal.Preconditions;
import com.google.firebase.FirebaseApp;
import com.google.firebase.database.DatabaseException;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.android.AndroidPlatform;
import com.google.firebase.database.connection.ConnectionContext;
import com.google.firebase.database.connection.ConnectionTokenProvider;
import com.google.firebase.database.connection.HostInfo;
import com.google.firebase.database.connection.PersistentConnection;
import com.google.firebase.database.core.persistence.NoopPersistenceManager;
import com.google.firebase.database.core.persistence.PersistenceManager;
import com.google.firebase.database.core.utilities.DefaultRunLoop;
import com.google.firebase.database.logging.LogWrapper;
import com.google.firebase.database.logging.Logger;
import java.io.File;
import java.util.List;
import java.util.concurrent.ScheduledExecutorService;

public class Context {
   private static final long DEFAULT_CACHE_SIZE = 10485760L;
   protected TokenProvider appCheckTokenProvider;
   protected TokenProvider authTokenProvider;
   protected long cacheSize;
   protected EventTarget eventTarget;
   protected FirebaseApp firebaseApp;
   private PersistenceManager forcedPersistenceManager;
   private boolean frozen;
   protected Logger.Level logLevel = Logger.Level.INFO;
   protected List<String> loggedComponents;
   protected Logger logger;
   protected boolean persistenceEnabled;
   protected String persistenceKey;
   private Platform platform;
   protected RunLoop runLoop;
   private boolean stopped;
   protected String userAgent;

   public Context() {
      this.cacheSize = 10485760L;
      this.frozen = false;
      this.stopped = false;
   }

   private String buildUserAgent(String var1) {
      StringBuilder var2 = new StringBuilder();
      var2.append("Firebase/");
      var2.append("5");
      var2.append("/");
      var2.append(FirebaseDatabase.getSdkVersion());
      var2.append("/");
      var2.append(var1);
      return var2.toString();
   }

   private void ensureAppTokenProvider() {
      Preconditions.checkNotNull(this.appCheckTokenProvider, "You must register an appCheckTokenProvider before initializing Context.");
   }

   private void ensureAuthTokenProvider() {
      Preconditions.checkNotNull(this.authTokenProvider, "You must register an authTokenProvider before initializing Context.");
   }

   private void ensureEventTarget() {
      if (this.eventTarget == null) {
         this.eventTarget = this.getPlatform().newEventTarget(this);
      }
   }

   private void ensureLogger() {
      if (this.logger == null) {
         this.logger = this.getPlatform().newLogger(this, this.logLevel, this.loggedComponents);
      }
   }

   private void ensureRunLoop() {
      if (this.runLoop == null) {
         this.runLoop = this.platform.newRunLoop(this);
      }
   }

   private void ensureSessionIdentifier() {
      if (this.persistenceKey == null) {
         this.persistenceKey = "default";
      }
   }

   private void ensureUserAgent() {
      if (this.userAgent == null) {
         this.userAgent = this.buildUserAgent(this.getPlatform().getUserAgent(this));
      }
   }

   private ScheduledExecutorService getExecutorService() {
      RunLoop var1 = this.getRunLoop();
      if (var1 instanceof DefaultRunLoop) {
         return ((DefaultRunLoop)var1).getExecutorService();
      } else {
         throw new RuntimeException("Custom run loops are not supported!");
      }
   }

   private Platform getPlatform() {
      if (this.platform == null) {
         this.initializeAndroidPlatform();
      }

      return this.platform;
   }

   private void initServices() {
      this.ensureLogger();
      this.getPlatform();
      this.ensureUserAgent();
      this.ensureEventTarget();
      this.ensureRunLoop();
      this.ensureSessionIdentifier();
      this.ensureAuthTokenProvider();
      this.ensureAppTokenProvider();
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private void initializeAndroidPlatform() {
      synchronized (this){} // $VF: monitorenter 

      try {
         AndroidPlatform var1 = new AndroidPlatform(this.firebaseApp);
         this.platform = var1;
      } finally {
         // $VF: monitorexit
      }
   }

   private void restartServices() {
      this.eventTarget.restart();
      this.runLoop.restart();
   }

   private static ConnectionTokenProvider wrapTokenProvider(TokenProvider var0, ScheduledExecutorService var1) {
      return new Context$$ExternalSyntheticLambda0(var0, var1);
   }

   protected void assertUnfrozen() {
      if (this.isFrozen()) {
         throw new DatabaseException("Modifications to DatabaseConfig objects must occur before they are in use");
      }
   }

   void forcePersistenceManager(PersistenceManager var1) {
      this.forcedPersistenceManager = var1;
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   void freeze() {
      synchronized (this){} // $VF: monitorenter 

      try {
         if (!this.frozen) {
            this.frozen = true;
            this.initServices();
         }
      } finally {
         // $VF: monitorexit
      }
   }

   public TokenProvider getAppCheckTokenProvider() {
      return this.appCheckTokenProvider;
   }

   public TokenProvider getAuthTokenProvider() {
      return this.authTokenProvider;
   }

   public ConnectionContext getConnectionContext() {
      return new ConnectionContext(
         this.getLogger(),
         wrapTokenProvider(this.getAuthTokenProvider(), this.getExecutorService()),
         wrapTokenProvider(this.getAppCheckTokenProvider(), this.getExecutorService()),
         this.getExecutorService(),
         this.isPersistenceEnabled(),
         FirebaseDatabase.getSdkVersion(),
         this.getUserAgent(),
         this.firebaseApp.getOptions().getApplicationId(),
         this.getSSLCacheDirectory().getAbsolutePath()
      );
   }

   public EventTarget getEventTarget() {
      return this.eventTarget;
   }

   public Logger.Level getLogLevel() {
      return this.logLevel;
   }

   public LogWrapper getLogger(String var1) {
      return new LogWrapper(this.logger, var1);
   }

   public LogWrapper getLogger(String var1, String var2) {
      return new LogWrapper(this.logger, var1, var2);
   }

   public Logger getLogger() {
      return this.logger;
   }

   public List<String> getOptDebugLogComponents() {
      return this.loggedComponents;
   }

   public long getPersistenceCacheSizeBytes() {
      return this.cacheSize;
   }

   PersistenceManager getPersistenceManager(String var1) {
      PersistenceManager var2 = this.forcedPersistenceManager;
      if (var2 != null) {
         return var2;
      } else if (this.persistenceEnabled) {
         PersistenceManager var3 = this.platform.createPersistenceManager(this, var1);
         if (var3 != null) {
            return var3;
         } else {
            throw new IllegalArgumentException("You have enabled persistence, but persistence is not supported on this platform.");
         }
      } else {
         return new NoopPersistenceManager();
      }
   }

   public String getPlatformVersion() {
      return this.getPlatform().getPlatformVersion();
   }

   public RunLoop getRunLoop() {
      return this.runLoop;
   }

   public File getSSLCacheDirectory() {
      return this.getPlatform().getSSLCacheDirectory();
   }

   public String getSessionPersistenceKey() {
      return this.persistenceKey;
   }

   public String getUserAgent() {
      return this.userAgent;
   }

   public boolean isFrozen() {
      return this.frozen;
   }

   public boolean isPersistenceEnabled() {
      return this.persistenceEnabled;
   }

   public boolean isStopped() {
      return this.stopped;
   }

   public PersistentConnection newPersistentConnection(HostInfo var1, PersistentConnection.Delegate var2) {
      return this.getPlatform().newPersistentConnection(this, this.getConnectionContext(), var1, var2);
   }

   public void requireStarted() {
      if (this.stopped) {
         this.restartServices();
         this.stopped = false;
      }
   }

   void stop() {
      this.stopped = true;
      this.eventTarget.shutdown();
      this.runLoop.shutdown();
   }
}
