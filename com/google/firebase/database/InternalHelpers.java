package com.google.firebase.database;

import com.google.firebase.FirebaseApp;
import com.google.firebase.database.core.DatabaseConfig;
import com.google.firebase.database.core.Path;
import com.google.firebase.database.core.Repo;
import com.google.firebase.database.core.RepoInfo;
import com.google.firebase.database.snapshot.IndexedNode;
import com.google.firebase.database.snapshot.Node;

public class InternalHelpers {
   public static DataSnapshot createDataSnapshot(DatabaseReference var0, IndexedNode var1) {
      return new DataSnapshot(var0, var1);
   }

   public static FirebaseDatabase createDatabaseForTests(FirebaseApp var0, RepoInfo var1, DatabaseConfig var2) {
      return FirebaseDatabase.createForTests(var0, var1, var2);
   }

   public static MutableData createMutableData(Node var0) {
      return new MutableData(var0);
   }

   public static DatabaseReference createReference(Repo var0, Path var1) {
      return new DatabaseReference(var0, var1);
   }
}
