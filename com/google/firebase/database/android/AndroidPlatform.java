package com.google.firebase.database.android;

import android.content.Context;
import android.os.Handler;
import android.os.Build.VERSION;
import android.util.Log;
import com.google.firebase.FirebaseApp;
import com.google.firebase.database.DatabaseException;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.connection.ConnectionContext;
import com.google.firebase.database.connection.HostInfo;
import com.google.firebase.database.connection.PersistentConnection;
import com.google.firebase.database.connection.PersistentConnectionImpl;
import com.google.firebase.database.core.EventTarget;
import com.google.firebase.database.core.Platform;
import com.google.firebase.database.core.RunLoop;
import com.google.firebase.database.core.persistence.DefaultPersistenceManager;
import com.google.firebase.database.core.persistence.LRUCachePolicy;
import com.google.firebase.database.core.persistence.PersistenceManager;
import com.google.firebase.database.core.utilities.DefaultRunLoop;
import com.google.firebase.database.logging.AndroidLogger;
import com.google.firebase.database.logging.LogWrapper;
import com.google.firebase.database.logging.Logger;
import java.io.File;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class AndroidPlatform implements Platform {
   private static final String APP_IN_BACKGROUND_INTERRUPT_REASON = "app_in_background";
   private final Context applicationContext;
   private final Set<String> createdPersistenceCaches = new HashSet<>();
   private final FirebaseApp firebaseApp;

   public AndroidPlatform(FirebaseApp var1) {
      this.firebaseApp = var1;
      if (var1 != null) {
         this.applicationContext = var1.getApplicationContext();
      } else {
         Log.e("FirebaseDatabase", "!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!");
         Log.e("FirebaseDatabase", "ERROR: You must call FirebaseApp.initializeApp() before using Firebase Database.");
         Log.e("FirebaseDatabase", "!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!");
         throw new RuntimeException("You need to call FirebaseApp.initializeApp() before using Firebase Database.");
      }
   }

   @Override
   public PersistenceManager createPersistenceManager(com.google.firebase.database.core.Context var1, String var2) {
      String var3 = var1.getSessionPersistenceKey();
      StringBuilder var4 = new StringBuilder();
      var4.append(var2);
      var4.append("_");
      var4.append(var3);
      var2 = var4.toString();
      if (!this.createdPersistenceCaches.contains(var2)) {
         this.createdPersistenceCaches.add(var2);
         return new DefaultPersistenceManager(
            var1, new SqlPersistenceStorageEngine(this.applicationContext, var1, var2), new LRUCachePolicy(var1.getPersistenceCacheSizeBytes())
         );
      } else {
         StringBuilder var5 = new StringBuilder();
         var5.append("SessionPersistenceKey '");
         var5.append(var3);
         var5.append("' has already been used.");
         throw new DatabaseException(var5.toString());
      }
   }

   @Override
   public String getPlatformVersion() {
      StringBuilder var1 = new StringBuilder();
      var1.append("android-");
      var1.append(FirebaseDatabase.getSdkVersion());
      return var1.toString();
   }

   @Override
   public File getSSLCacheDirectory() {
      return this.applicationContext.getApplicationContext().getDir("sslcache", 0);
   }

   @Override
   public String getUserAgent(com.google.firebase.database.core.Context var1) {
      StringBuilder var2 = new StringBuilder();
      var2.append(VERSION.SDK_INT);
      var2.append("/Android");
      return var2.toString();
   }

   @Override
   public EventTarget newEventTarget(com.google.firebase.database.core.Context var1) {
      return new AndroidEventTarget();
   }

   @Override
   public Logger newLogger(com.google.firebase.database.core.Context var1, Logger.Level var2, List<String> var3) {
      return new AndroidLogger(var2, var3);
   }

   @Override
   public PersistentConnection newPersistentConnection(
      com.google.firebase.database.core.Context var1, ConnectionContext var2, HostInfo var3, PersistentConnection.Delegate var4
   ) {
      PersistentConnectionImpl var5 = new PersistentConnectionImpl(var2, var3, var4);
      this.firebaseApp.addBackgroundStateChangeListener(new FirebaseApp.BackgroundStateChangeListener(this, var5) {
         final AndroidPlatform this$0;
         final PersistentConnection val$connection;

         {
            this.this$0 = var1;
            this.val$connection = var2;
         }

         @Override
         public void onBackgroundStateChanged(boolean var1) {
            if (var1) {
               this.val$connection.interrupt("app_in_background");
            } else {
               this.val$connection.resume("app_in_background");
            }
         }
      });
      return var5;
   }

   @Override
   public RunLoop newRunLoop(com.google.firebase.database.core.Context var1) {
      return new DefaultRunLoop(this, var1.getLogger("RunLoop")) {
         final AndroidPlatform this$0;
         final LogWrapper val$logger;

         {
            this.this$0 = var1;
            this.val$logger = var2;
         }

         @Override
         public void handleException(Throwable var1) {
            String var2 = DefaultRunLoop.messageForException(var1);
            this.val$logger.error(var2, var1);
            new Handler(this.this$0.applicationContext.getMainLooper()).post(new Runnable(this, var2, var1) {
               final <unrepresentable> this$1;
               final Throwable val$e;
               final String val$message;

               {
                  this.this$1 = var1;
                  this.val$message = var2;
                  this.val$e = var3;
               }

               @Override
               public void run() {
                  throw new RuntimeException(this.val$message, this.val$e);
               }
            });
            this.getExecutorService().shutdownNow();
         }
      };
   }
}
