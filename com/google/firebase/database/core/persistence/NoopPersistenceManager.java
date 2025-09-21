package com.google.firebase.database.core.persistence;

import android.util.Log;
import com.google.firebase.database.core.CompoundWrite;
import com.google.firebase.database.core.Path;
import com.google.firebase.database.core.UserWriteRecord;
import com.google.firebase.database.core.utilities.Utilities;
import com.google.firebase.database.core.view.CacheNode;
import com.google.firebase.database.core.view.QuerySpec;
import com.google.firebase.database.snapshot.ChildKey;
import com.google.firebase.database.snapshot.EmptyNode;
import com.google.firebase.database.snapshot.IndexedNode;
import com.google.firebase.database.snapshot.Node;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Callable;

public class NoopPersistenceManager implements PersistenceManager {
   private static final String TAG = "NoopPersistenceManager";
   private boolean insideTransaction = false;

   private void verifyInsideTransaction() {
      Utilities.hardAssert(this.insideTransaction, "Transaction expected to already be in progress.");
   }

   @Override
   public void applyUserWriteToServerCache(Path var1, CompoundWrite var2) {
      this.verifyInsideTransaction();
   }

   @Override
   public void applyUserWriteToServerCache(Path var1, Node var2) {
      this.verifyInsideTransaction();
   }

   @Override
   public List<UserWriteRecord> loadUserWrites() {
      return Collections.emptyList();
   }

   @Override
   public void removeAllUserWrites() {
      this.verifyInsideTransaction();
   }

   @Override
   public void removeUserWrite(long var1) {
      this.verifyInsideTransaction();
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public <T> T runInTransaction(Callable<T> var1) {
      Utilities.hardAssert(this.insideTransaction ^ true, "runInTransaction called when an existing transaction is already in progress.");
      this.insideTransaction = true;

      try {
         var10 = var1.call();
      } catch (Throwable var8) {
         Throwable var2 = var8;

         try {
            Log.e("NoopPersistenceManager", "Caught Throwable.", var2);
            RuntimeException var9 = new RuntimeException(var2);
            throw var9;
         } finally {
            this.insideTransaction = false;
         }
      }

      this.insideTransaction = false;
      return (T)var10;
   }

   @Override
   public void saveUserMerge(Path var1, CompoundWrite var2, long var3) {
      this.verifyInsideTransaction();
   }

   @Override
   public void saveUserOverwrite(Path var1, Node var2, long var3) {
      this.verifyInsideTransaction();
   }

   @Override
   public CacheNode serverCache(QuerySpec var1) {
      return new CacheNode(IndexedNode.from(EmptyNode.Empty(), var1.getIndex()), false, false);
   }

   @Override
   public void setQueryActive(QuerySpec var1) {
      this.verifyInsideTransaction();
   }

   @Override
   public void setQueryComplete(QuerySpec var1) {
      this.verifyInsideTransaction();
   }

   @Override
   public void setQueryInactive(QuerySpec var1) {
      this.verifyInsideTransaction();
   }

   @Override
   public void setTrackedQueryKeys(QuerySpec var1, Set<ChildKey> var2) {
      this.verifyInsideTransaction();
   }

   @Override
   public void updateServerCache(Path var1, CompoundWrite var2) {
      this.verifyInsideTransaction();
   }

   @Override
   public void updateServerCache(QuerySpec var1, Node var2) {
      this.verifyInsideTransaction();
   }

   @Override
   public void updateTrackedQueryKeys(QuerySpec var1, Set<ChildKey> var2, Set<ChildKey> var3) {
      this.verifyInsideTransaction();
   }
}
