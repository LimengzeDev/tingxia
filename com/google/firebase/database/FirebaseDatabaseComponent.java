package com.google.firebase.database;

import com.google.firebase.FirebaseApp;
import com.google.firebase.appcheck.interop.InternalAppCheckTokenProvider;
import com.google.firebase.auth.internal.InternalAuthProvider;
import com.google.firebase.database.android.AndroidAppCheckTokenProvider;
import com.google.firebase.database.android.AndroidAuthTokenProvider;
import com.google.firebase.database.core.DatabaseConfig;
import com.google.firebase.database.core.RepoInfo;
import com.google.firebase.database.core.TokenProvider;
import com.google.firebase.inject.Deferred;
import java.util.HashMap;
import java.util.Map;

class FirebaseDatabaseComponent {
   private final FirebaseApp app;
   private final TokenProvider appCheckProvider;
   private final TokenProvider authProvider;
   private final Map<RepoInfo, FirebaseDatabase> instances = new HashMap<>();

   FirebaseDatabaseComponent(FirebaseApp var1, Deferred<InternalAuthProvider> var2, Deferred<InternalAppCheckTokenProvider> var3) {
      this.app = var1;
      this.authProvider = new AndroidAuthTokenProvider(var2);
      this.appCheckProvider = new AndroidAppCheckTokenProvider(var3);
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   FirebaseDatabase get(RepoInfo var1) {
      synchronized (this){} // $VF: monitorenter 

      FirebaseDatabase var2;
      label99: {
         Throwable var10000;
         label103: {
            FirebaseDatabase var3;
            try {
               var3 = this.instances.get(var1);
            } catch (Throwable var15) {
               var10000 = var15;
               boolean var10001 = false;
               break label103;
            }

            var2 = var3;
            if (var3 != null) {
               break label99;
            }

            try {
               var17 = new DatabaseConfig();
               if (!this.app.isDefaultApp()) {
                  var17.setSessionPersistenceKey(this.app.getName());
               }
            } catch (Throwable var14) {
               var10000 = var14;
               boolean var18 = false;
               break label103;
            }

            label91:
            try {
               var17.setFirebaseApp(this.app);
               var17.setAuthTokenProvider(this.authProvider);
               var17.setAppCheckTokenProvider(this.appCheckProvider);
               var2 = new FirebaseDatabase(this.app, var1, var17);
               this.instances.put(var1, var2);
               break label99;
            } catch (Throwable var13) {
               var10000 = var13;
               boolean var19 = false;
               break label91;
            }
         }

         Throwable var16 = var10000;
         // $VF: monitorexit
         throw var16;
      }

      // $VF: monitorexit
      return var2;
   }
}
