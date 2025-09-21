package com.google.firebase.database;

import android.text.TextUtils;
import com.google.android.gms.common.internal.Preconditions;
import com.google.firebase.FirebaseApp;
import com.google.firebase.database.core.DatabaseConfig;
import com.google.firebase.database.core.Path;
import com.google.firebase.database.core.Repo;
import com.google.firebase.database.core.RepoInfo;
import com.google.firebase.database.core.RepoManager;
import com.google.firebase.database.core.utilities.ParsedUrl;
import com.google.firebase.database.core.utilities.Utilities;
import com.google.firebase.database.core.utilities.Validation;
import com.google.firebase.emulators.EmulatedServiceSettings;
import java.util.Objects;

public class FirebaseDatabase {
   private static final String SDK_VERSION = "20.0.4";
   private final FirebaseApp app;
   private final DatabaseConfig config;
   private EmulatedServiceSettings emulatorSettings;
   private Repo repo;
   private final RepoInfo repoInfo;

   FirebaseDatabase(FirebaseApp var1, RepoInfo var2, DatabaseConfig var3) {
      this.app = var1;
      this.repoInfo = var2;
      this.config = var3;
   }

   private void assertUnfrozen(String var1) {
      if (this.repo != null) {
         StringBuilder var2 = new StringBuilder();
         var2.append("Calls to ");
         var2.append(var1);
         var2.append("() must be made before any other usage of FirebaseDatabase instance.");
         throw new DatabaseException(var2.toString());
      }
   }

   static FirebaseDatabase createForTests(FirebaseApp var0, RepoInfo var1, DatabaseConfig var2) {
      FirebaseDatabase var3 = new FirebaseDatabase(var0, var1, var2);
      var3.ensureRepo();
      return var3;
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private void ensureRepo() {
      synchronized (this){} // $VF: monitorenter 

      try {
         if (this.repo == null) {
            this.repoInfo.applyEmulatorSettings(this.emulatorSettings);
            this.repo = RepoManager.createRepo(this.config, this.repoInfo, this);
         }
      } finally {
         // $VF: monitorexit
      }
   }

   public static FirebaseDatabase getInstance() {
      FirebaseApp var0 = FirebaseApp.getInstance();
      if (var0 != null) {
         return getInstance(var0);
      } else {
         throw new DatabaseException("You must call FirebaseApp.initialize() first.");
      }
   }

   public static FirebaseDatabase getInstance(FirebaseApp var0) {
      String var2 = var0.getOptions().getDatabaseUrl();
      String var1 = var2;
      if (var2 == null) {
         if (var0.getOptions().getProjectId() == null) {
            throw new DatabaseException(
               "Failed to get FirebaseDatabase instance: Can't determine Firebase Database URL. Be sure to include a Project ID in your configuration."
            );
         }

         StringBuilder var3 = new StringBuilder();
         var3.append("https://");
         var3.append(var0.getOptions().getProjectId());
         var3.append("-default-rtdb.firebaseio.com");
         var1 = var3.toString();
      }

      return getInstance(var0, var1);
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static FirebaseDatabase getInstance(FirebaseApp var0, String var1) {
      Class<FirebaseDatabase> var2 = FirebaseDatabase.class;
      FirebaseDatabase var7;
      synchronized (var2) {
         if (TextUtils.isEmpty(var1)) {
            DatabaseException var8 = new DatabaseException(
               "Failed to get FirebaseDatabase instance: Specify DatabaseURL within FirebaseApp or from your getInstance() call."
            );
            throw var8;
         }

         Preconditions.checkNotNull(var0, "Provided FirebaseApp must not be null.");
         FirebaseDatabaseComponent var3 = var0.get(FirebaseDatabaseComponent.class);
         Preconditions.checkNotNull(var3, "Firebase Database component is not present.");
         ParsedUrl var6 = Utilities.parseUrl(var1);
         if (!var6.path.isEmpty()) {
            StringBuilder var9 = new StringBuilder();
            var9.append("Specified Database URL '");
            var9.append(var1);
            var9.append("' is invalid. It should point to the root of a Firebase Database but it includes a path: ");
            var9.append(var6.path.toString());
            DatabaseException var4 = new DatabaseException(var9.toString());
            throw var4;
         }

         var7 = var3.get(var6.repoInfo);
      }

      // $VF: monitorexit
      return var7;
   }

   public static FirebaseDatabase getInstance(String var0) {
      FirebaseApp var1 = FirebaseApp.getInstance();
      if (var1 != null) {
         return getInstance(var1, var0);
      } else {
         throw new DatabaseException("You must call FirebaseApp.initialize() first.");
      }
   }

   public static String getSdkVersion() {
      return "20.0.4";
   }

   public FirebaseApp getApp() {
      return this.app;
   }

   DatabaseConfig getConfig() {
      return this.config;
   }

   public DatabaseReference getReference() {
      this.ensureRepo();
      return new DatabaseReference(this.repo, Path.getEmptyPath());
   }

   public DatabaseReference getReference(String var1) {
      this.ensureRepo();
      Objects.requireNonNull(var1, "Can't pass null for argument 'pathString' in FirebaseDatabase.getReference()");
      Validation.validateRootPathString(var1);
      Path var2 = new Path(var1);
      return new DatabaseReference(this.repo, var2);
   }

   public DatabaseReference getReferenceFromUrl(String var1) {
      this.ensureRepo();
      Objects.requireNonNull(var1, "Can't pass null for argument 'url' in FirebaseDatabase.getReferenceFromUrl()");
      ParsedUrl var2 = Utilities.parseUrl(var1);
      var2.repoInfo.applyEmulatorSettings(this.emulatorSettings);
      if (var2.repoInfo.host.equals(this.repo.getRepoInfo().host)) {
         return new DatabaseReference(this.repo, var2.path);
      } else {
         StringBuilder var3 = new StringBuilder();
         var3.append("Invalid URL (");
         var3.append(var1);
         var3.append(") passed to getReference().  URL was expected to match configured Database URL: ");
         var3.append(this.getReference().toString());
         throw new DatabaseException(var3.toString());
      }
   }

   public void goOffline() {
      this.ensureRepo();
      RepoManager.interrupt(this.repo);
   }

   public void goOnline() {
      this.ensureRepo();
      RepoManager.resume(this.repo);
   }

   public void purgeOutstandingWrites() {
      this.ensureRepo();
      this.repo.scheduleNow(new Runnable(this) {
         final FirebaseDatabase this$0;

         {
            this.this$0 = var1;
         }

         @Override
         public void run() {
            this.this$0.repo.purgeOutstandingWrites();
         }
      });
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void setLogLevel(Logger.Level var1) {
      synchronized (this){} // $VF: monitorenter 

      try {
         this.assertUnfrozen("setLogLevel");
         this.config.setLogLevel(var1);
      } finally {
         // $VF: monitorexit
      }
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void setPersistenceCacheSizeBytes(long var1) {
      synchronized (this){} // $VF: monitorenter 

      try {
         this.assertUnfrozen("setPersistenceCacheSizeBytes");
         this.config.setPersistenceCacheSizeBytes(var1);
      } finally {
         // $VF: monitorexit
      }
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void setPersistenceEnabled(boolean var1) {
      synchronized (this){} // $VF: monitorenter 

      try {
         this.assertUnfrozen("setPersistenceEnabled");
         this.config.setPersistenceEnabled(var1);
      } finally {
         // $VF: monitorexit
      }
   }

   public void useEmulator(String var1, int var2) {
      if (this.repo == null) {
         this.emulatorSettings = new EmulatedServiceSettings(var1, var2);
      } else {
         throw new IllegalStateException("Cannot call useEmulator() after instance has already been initialized.");
      }
   }
}
