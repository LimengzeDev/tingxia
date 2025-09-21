package com.google.firebase.database.core.persistence;

import com.google.firebase.database.core.CompoundWrite;
import com.google.firebase.database.core.Context;
import com.google.firebase.database.core.Path;
import com.google.firebase.database.core.UserWriteRecord;
import com.google.firebase.database.core.utilities.Clock;
import com.google.firebase.database.core.utilities.DefaultClock;
import com.google.firebase.database.core.utilities.Utilities;
import com.google.firebase.database.core.view.CacheNode;
import com.google.firebase.database.core.view.QuerySpec;
import com.google.firebase.database.logging.LogWrapper;
import com.google.firebase.database.snapshot.ChildKey;
import com.google.firebase.database.snapshot.EmptyNode;
import com.google.firebase.database.snapshot.IndexedNode;
import com.google.firebase.database.snapshot.Node;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.Map.Entry;
import java.util.concurrent.Callable;

public class DefaultPersistenceManager implements PersistenceManager {
   private final CachePolicy cachePolicy;
   private final LogWrapper logger;
   private long serverCacheUpdatesSinceLastPruneCheck = 0L;
   private final PersistenceStorageEngine storageLayer;
   private final TrackedQueryManager trackedQueryManager;

   public DefaultPersistenceManager(Context var1, PersistenceStorageEngine var2, CachePolicy var3) {
      this(var1, var2, var3, new DefaultClock());
   }

   public DefaultPersistenceManager(Context var1, PersistenceStorageEngine var2, CachePolicy var3, Clock var4) {
      this.storageLayer = var2;
      LogWrapper var5 = var1.getLogger("Persistence");
      this.logger = var5;
      this.trackedQueryManager = new TrackedQueryManager(var2, var5, var4);
      this.cachePolicy = var3;
   }

   private void doPruneCheckAfterServerUpdate() {
      long var3 = this.serverCacheUpdatesSinceLastPruneCheck + 1L;
      this.serverCacheUpdatesSinceLastPruneCheck = var3;
      if (this.cachePolicy.shouldCheckCacheSize(var3)) {
         if (this.logger.logsDebug()) {
            this.logger.debug("Reached prune check threshold.");
         }

         this.serverCacheUpdatesSinceLastPruneCheck = 0L;
         boolean var2 = true;
         long var5 = this.storageLayer.serverCacheEstimatedSizeInBytes();
         boolean var1 = var2;
         var3 = var5;
         if (this.logger.logsDebug()) {
            LogWrapper var8 = this.logger;
            StringBuilder var7 = new StringBuilder();
            var7.append("Cache size: ");
            var7.append(var5);
            var8.debug(var7.toString());
            var3 = var5;
            var1 = var2;
         }

         while (var1 && this.cachePolicy.shouldPrune(var3, this.trackedQueryManager.countOfPrunableQueries())) {
            PruneForest var12 = this.trackedQueryManager.pruneOldQueries(this.cachePolicy);
            if (var12.prunesAnything()) {
               this.storageLayer.pruneCache(Path.getEmptyPath(), var12);
               var2 = var1;
            } else {
               var2 = false;
            }

            var5 = this.storageLayer.serverCacheEstimatedSizeInBytes();
            var1 = var2;
            var3 = var5;
            if (this.logger.logsDebug()) {
               LogWrapper var13 = this.logger;
               StringBuilder var14 = new StringBuilder();
               var14.append("Cache size after prune: ");
               var14.append(var5);
               var13.debug(var14.toString());
               var1 = var2;
               var3 = var5;
            }
         }
      }
   }

   @Override
   public void applyUserWriteToServerCache(Path var1, CompoundWrite var2) {
      for (Entry var3 : var2) {
         this.applyUserWriteToServerCache(var1.child((Path)var3.getKey()), (Node)var3.getValue());
      }
   }

   @Override
   public void applyUserWriteToServerCache(Path var1, Node var2) {
      if (!this.trackedQueryManager.hasActiveDefaultQuery(var1)) {
         this.storageLayer.overwriteServerCache(var1, var2);
         this.trackedQueryManager.ensureCompleteTrackedQuery(var1);
      }
   }

   @Override
   public List<UserWriteRecord> loadUserWrites() {
      return this.storageLayer.loadUserWrites();
   }

   @Override
   public void removeAllUserWrites() {
      this.storageLayer.removeAllUserWrites();
   }

   @Override
   public void removeUserWrite(long var1) {
      this.storageLayer.removeUserWrite(var1);
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public <T> T runInTransaction(Callable<T> var1) {
      this.storageLayer.beginTransaction();

      try {
         var10 = var1.call();
         this.storageLayer.setTransactionSuccessful();
      } catch (Throwable var8) {
         Throwable var2 = var8;

         try {
            this.logger.error("Caught Throwable.", var2);
            RuntimeException var9 = new RuntimeException(var2);
            throw var9;
         } finally {
            this.storageLayer.endTransaction();
         }
      }

      this.storageLayer.endTransaction();
      return (T)var10;
   }

   @Override
   public void saveUserMerge(Path var1, CompoundWrite var2, long var3) {
      this.storageLayer.saveUserMerge(var1, var2, var3);
   }

   @Override
   public void saveUserOverwrite(Path var1, Node var2, long var3) {
      this.storageLayer.saveUserOverwrite(var1, var2, var3);
   }

   @Override
   public CacheNode serverCache(QuerySpec var1) {
      boolean var2;
      Set var7;
      if (this.trackedQueryManager.isQueryComplete(var1)) {
         TrackedQuery var3 = this.trackedQueryManager.findTrackedQuery(var1);
         if (!var1.loadsAllData() && var3 != null && var3.complete) {
            var7 = this.storageLayer.loadTrackedQueryKeys(var3.id);
         } else {
            var7 = null;
         }

         var2 = true;
      } else {
         var7 = this.trackedQueryManager.getKnownCompleteChildren(var1.getPath());
         var2 = false;
      }

      Node var5 = this.storageLayer.serverCache(var1.getPath());
      if (var7 == null) {
         return new CacheNode(IndexedNode.from(var5, var1.getIndex()), var2, false);
      } else {
         EmptyNode var4 = EmptyNode.Empty();
         Iterator var6 = var7.iterator();
         Object var8 = var4;

         while (var6.hasNext()) {
            ChildKey var9 = (ChildKey)var6.next();
            var8 = ((Node)var8).updateImmediateChild(var9, var5.getImmediateChild(var9));
         }

         return new CacheNode(IndexedNode.from((Node)var8, var1.getIndex()), var2, true);
      }
   }

   @Override
   public void setQueryActive(QuerySpec var1) {
      this.trackedQueryManager.setQueryActive(var1);
   }

   @Override
   public void setQueryComplete(QuerySpec var1) {
      if (var1.loadsAllData()) {
         this.trackedQueryManager.setQueriesComplete(var1.getPath());
      } else {
         this.trackedQueryManager.setQueryCompleteIfExists(var1);
      }
   }

   @Override
   public void setQueryInactive(QuerySpec var1) {
      this.trackedQueryManager.setQueryInactive(var1);
   }

   @Override
   public void setTrackedQueryKeys(QuerySpec var1, Set<ChildKey> var2) {
      boolean var4 = var1.loadsAllData();
      boolean var3 = true;
      Utilities.hardAssert(var4 ^ true, "We should only track keys for filtered queries.");
      TrackedQuery var5 = this.trackedQueryManager.findTrackedQuery(var1);
      if (var5 == null || !var5.active) {
         var3 = false;
      }

      Utilities.hardAssert(var3, "We only expect tracked keys for currently-active queries.");
      this.storageLayer.saveTrackedQueryKeys(var5.id, var2);
   }

   @Override
   public void updateServerCache(Path var1, CompoundWrite var2) {
      this.storageLayer.mergeIntoServerCache(var1, var2);
      this.doPruneCheckAfterServerUpdate();
   }

   @Override
   public void updateServerCache(QuerySpec var1, Node var2) {
      if (var1.loadsAllData()) {
         this.storageLayer.overwriteServerCache(var1.getPath(), var2);
      } else {
         this.storageLayer.mergeIntoServerCache(var1.getPath(), var2);
      }

      this.setQueryComplete(var1);
      this.doPruneCheckAfterServerUpdate();
   }

   @Override
   public void updateTrackedQueryKeys(QuerySpec var1, Set<ChildKey> var2, Set<ChildKey> var3) {
      boolean var5 = var1.loadsAllData();
      boolean var4 = true;
      Utilities.hardAssert(var5 ^ true, "We should only track keys for filtered queries.");
      TrackedQuery var6 = this.trackedQueryManager.findTrackedQuery(var1);
      if (var6 == null || !var6.active) {
         var4 = false;
      }

      Utilities.hardAssert(var4, "We only expect tracked keys for currently-active queries.");
      this.storageLayer.updateTrackedQueryKeys(var6.id, var2, var3);
   }
}
