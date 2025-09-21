package com.google.firebase.database.core.persistence;

import com.google.firebase.database.core.Path;
import com.google.firebase.database.core.utilities.Clock;
import com.google.firebase.database.core.utilities.ImmutableTree;
import com.google.firebase.database.core.utilities.Predicate;
import com.google.firebase.database.core.utilities.Utilities;
import com.google.firebase.database.core.view.QueryParams;
import com.google.firebase.database.core.view.QuerySpec;
import com.google.firebase.database.logging.LogWrapper;
import com.google.firebase.database.snapshot.ChildKey;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;

public class TrackedQueryManager {
   private static final Predicate<Map<QueryParams, TrackedQuery>> HAS_ACTIVE_DEFAULT_PREDICATE = new Predicate<Map<QueryParams, TrackedQuery>>() {
      public boolean evaluate(Map<QueryParams, TrackedQuery> var1) {
         TrackedQuery var3 = (TrackedQuery)var1.get(QueryParams.DEFAULT_PARAMS);
         boolean var2;
         if (var3 != null && var3.active) {
            var2 = true;
         } else {
            var2 = false;
         }

         return var2;
      }
   };
   private static final Predicate<Map<QueryParams, TrackedQuery>> HAS_DEFAULT_COMPLETE_PREDICATE = new Predicate<Map<QueryParams, TrackedQuery>>() {
      public boolean evaluate(Map<QueryParams, TrackedQuery> var1) {
         TrackedQuery var3 = (TrackedQuery)var1.get(QueryParams.DEFAULT_PARAMS);
         boolean var2;
         if (var3 != null && var3.complete) {
            var2 = true;
         } else {
            var2 = false;
         }

         return var2;
      }
   };
   private static final Predicate<TrackedQuery> IS_QUERY_PRUNABLE_PREDICATE = new Predicate<TrackedQuery>() {
      public boolean evaluate(TrackedQuery var1) {
         return var1.active ^ true;
      }
   };
   private static final Predicate<TrackedQuery> IS_QUERY_UNPRUNABLE_PREDICATE = new Predicate<TrackedQuery>() {
      public boolean evaluate(TrackedQuery var1) {
         return TrackedQueryManager.IS_QUERY_PRUNABLE_PREDICATE.evaluate(var1) ^ true;
      }
   };
   private final Clock clock;
   private long currentQueryId = 0L;
   private final LogWrapper logger;
   private final PersistenceStorageEngine storageLayer;
   private ImmutableTree<Map<QueryParams, TrackedQuery>> trackedQueryTree;

   public TrackedQueryManager(PersistenceStorageEngine var1, LogWrapper var2, Clock var3) {
      this.storageLayer = var1;
      this.logger = var2;
      this.clock = var3;
      this.trackedQueryTree = new ImmutableTree<>(null);
      this.resetPreviouslyActiveTrackedQueries();

      for (TrackedQuery var5 : var1.loadTrackedQueries()) {
         this.currentQueryId = Math.max(var5.id + 1L, this.currentQueryId);
         this.cacheTrackedQuery(var5);
      }
   }

   private static void assertValidTrackedQuery(QuerySpec var0) {
      boolean var1;
      if (var0.loadsAllData() && !var0.isDefault()) {
         var1 = false;
      } else {
         var1 = true;
      }

      Utilities.hardAssert(var1, "Can't have tracked non-default query that loads all data");
   }

   private void cacheTrackedQuery(TrackedQuery var1) {
      assertValidTrackedQuery(var1.querySpec);
      Map var4 = this.trackedQueryTree.get(var1.querySpec.getPath());
      Object var3 = var4;
      if (var4 == null) {
         var3 = new HashMap();
         this.trackedQueryTree = this.trackedQueryTree.set(var1.querySpec.getPath(), (Map<QueryParams, TrackedQuery>)var3);
      }

      TrackedQuery var5 = (TrackedQuery)var3.get(var1.querySpec.getParams());
      boolean var2;
      if (var5 != null && var5.id != var1.id) {
         var2 = false;
      } else {
         var2 = true;
      }

      Utilities.hardAssert(var2);
      var3.put(var1.querySpec.getParams(), var1);
   }

   private static long calculateCountToPrune(CachePolicy var0, long var1) {
      float var3 = var0.getPercentOfQueriesToPruneAtOnce();
      return var1 - Math.min((long)Math.floor((double)((float)var1 * (1.0F - var3))), var0.getMaxNumberOfQueriesToKeep());
   }

   private Set<Long> filteredQueryIdsAtPath(Path var1) {
      HashSet var2 = new HashSet();
      Map var4 = this.trackedQueryTree.get(var1);
      if (var4 != null) {
         for (TrackedQuery var3 : var4.values()) {
            if (!var3.querySpec.loadsAllData()) {
               var2.add(var3.id);
            }
         }
      }

      return var2;
   }

   private List<TrackedQuery> getQueriesMatching(Predicate<TrackedQuery> var1) {
      ArrayList var3 = new ArrayList();
      Iterator var4 = this.trackedQueryTree.iterator();

      while (var4.hasNext()) {
         for (TrackedQuery var2 : ((Map)((Entry)var4.next()).getValue()).values()) {
            if (var1.evaluate(var2)) {
               var3.add(var2);
            }
         }
      }

      return var3;
   }

   private boolean includedInDefaultCompleteQuery(Path var1) {
      boolean var2;
      if (this.trackedQueryTree.findRootMostMatchingPath(var1, HAS_DEFAULT_COMPLETE_PREDICATE) != null) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   private static QuerySpec normalizeQuery(QuerySpec var0) {
      QuerySpec var1 = var0;
      if (var0.loadsAllData()) {
         var1 = QuerySpec.defaultQueryAtPath(var0.getPath());
      }

      return var1;
   }

   private void resetPreviouslyActiveTrackedQueries() {
      try {
         this.storageLayer.beginTransaction();
         this.storageLayer.resetPreviouslyActiveTrackedQueries(this.clock.millis());
         this.storageLayer.setTransactionSuccessful();
      } finally {
         this.storageLayer.endTransaction();
      }
   }

   private void saveTrackedQuery(TrackedQuery var1) {
      this.cacheTrackedQuery(var1);
      this.storageLayer.saveTrackedQuery(var1);
   }

   private void setQueryActiveFlag(QuerySpec var1, boolean var2) {
      var1 = normalizeQuery(var1);
      TrackedQuery var7 = this.findTrackedQuery(var1);
      long var3 = this.clock.millis();
      TrackedQuery var9;
      if (var7 != null) {
         var9 = var7.updateLastUse(var3).setActiveState(var2);
      } else {
         Utilities.hardAssert(var2, "If we're setting the query to inactive, we should already be tracking it!");
         long var5 = (long)(this.currentQueryId++);
         var9 = new TrackedQuery(var5, var1, var3, false, var2);
      }

      this.saveTrackedQuery(var9);
   }

   public long countOfPrunableQueries() {
      return (long)this.getQueriesMatching(IS_QUERY_PRUNABLE_PREDICATE).size();
   }

   public void ensureCompleteTrackedQuery(Path var1) {
      if (!this.includedInDefaultCompleteQuery(var1)) {
         QuerySpec var4 = QuerySpec.defaultQueryAtPath(var1);
         TrackedQuery var5 = this.findTrackedQuery(var4);
         TrackedQuery var6;
         if (var5 == null) {
            long var2 = (long)(this.currentQueryId++);
            var6 = new TrackedQuery(var2, var4, this.clock.millis(), true, false);
         } else {
            Utilities.hardAssert(var5.complete ^ true, "This should have been handled above!");
            var6 = var5.setComplete();
         }

         this.saveTrackedQuery(var6);
      }
   }

   public TrackedQuery findTrackedQuery(QuerySpec var1) {
      QuerySpec var2 = normalizeQuery(var1);
      Map var3 = this.trackedQueryTree.get(var2.getPath());
      TrackedQuery var4;
      if (var3 != null) {
         var4 = (TrackedQuery)var3.get(var2.getParams());
      } else {
         var4 = null;
      }

      return var4;
   }

   public Set<ChildKey> getKnownCompleteChildren(Path var1) {
      Utilities.hardAssert(this.isQueryComplete(QuerySpec.defaultQueryAtPath(var1)) ^ true, "Path is fully complete.");
      HashSet var2 = new HashSet();
      Set var3 = this.filteredQueryIdsAtPath(var1);
      if (!var3.isEmpty()) {
         var2.addAll(this.storageLayer.loadTrackedQueryKeys(var3));
      }

      for (Entry var4 : this.trackedQueryTree.subtree(var1).getChildren()) {
         ChildKey var6 = (ChildKey)var4.getKey();
         ImmutableTree var7 = (ImmutableTree)var4.getValue();
         if (var7.getValue() != null && HAS_DEFAULT_COMPLETE_PREDICATE.evaluate((Map<QueryParams, TrackedQuery>)var7.getValue())) {
            var2.add(var6);
         }
      }

      return var2;
   }

   public boolean hasActiveDefaultQuery(Path var1) {
      boolean var2;
      if (this.trackedQueryTree.rootMostValueMatching(var1, HAS_ACTIVE_DEFAULT_PREDICATE) != null) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   public boolean isQueryComplete(QuerySpec var1) {
      boolean var3 = this.includedInDefaultCompleteQuery(var1.getPath());
      boolean var2 = true;
      if (var3) {
         return true;
      } else if (var1.loadsAllData()) {
         return false;
      } else {
         Map var4 = this.trackedQueryTree.get(var1.getPath());
         if (var4 == null || !var4.containsKey(var1.getParams()) || !((TrackedQuery)var4.get(var1.getParams())).complete) {
            var2 = false;
         }

         return var2;
      }
   }

   public PruneForest pruneOldQueries(CachePolicy var1) {
      List var5 = this.getQueriesMatching(IS_QUERY_PRUNABLE_PREDICATE);
      long var3 = calculateCountToPrune(var1, (long)var5.size());
      PruneForest var8 = new PruneForest();
      if (this.logger.logsDebug()) {
         LogWrapper var7 = this.logger;
         StringBuilder var6 = new StringBuilder();
         var6.append("Pruning old queries.  Prunable: ");
         var6.append(var5.size());
         var6.append(" Count to prune: ");
         var6.append(var3);
         var7.debug(var6.toString());
      }

      Collections.sort(var5, new Comparator<TrackedQuery>(this) {
         final TrackedQueryManager this$0;

         {
            this.this$0 = var1;
         }

         public int compare(TrackedQuery var1, TrackedQuery var2) {
            return Utilities.compareLongs(var1.lastUse, var2.lastUse);
         }
      });

      for (int var2 = 0; (long)var2 < var3; var2++) {
         TrackedQuery var12 = (TrackedQuery)var5.get(var2);
         var8 = var8.prune(var12.querySpec.getPath());
         this.removeTrackedQuery(var12.querySpec);
      }

      for (int var9 = (int)var3; var9 < var5.size(); var9++) {
         var8 = var8.keep(((TrackedQuery)var5.get(var9)).querySpec.getPath());
      }

      List var13 = this.getQueriesMatching(IS_QUERY_UNPRUNABLE_PREDICATE);
      if (this.logger.logsDebug()) {
         LogWrapper var10 = this.logger;
         StringBuilder var14 = new StringBuilder();
         var14.append("Unprunable queries: ");
         var14.append(var13.size());
         var10.debug(var14.toString());
      }

      Iterator var11 = var13.iterator();

      while (var11.hasNext()) {
         var8 = var8.keep(((TrackedQuery)var11.next()).querySpec.getPath());
      }

      return var8;
   }

   public void removeTrackedQuery(QuerySpec var1) {
      var1 = normalizeQuery(var1);
      TrackedQuery var3 = this.findTrackedQuery(var1);
      boolean var2;
      if (var3 != null) {
         var2 = true;
      } else {
         var2 = false;
      }

      Utilities.hardAssert(var2, "Query must exist to be removed.");
      this.storageLayer.deleteTrackedQuery(var3.id);
      Map var5 = this.trackedQueryTree.get(var1.getPath());
      var5.remove(var1.getParams());
      if (var5.isEmpty()) {
         this.trackedQueryTree = this.trackedQueryTree.remove(var1.getPath());
      }
   }

   public void setQueriesComplete(Path var1) {
      this.trackedQueryTree.subtree(var1).foreach(new ImmutableTree.TreeVisitor<Map<QueryParams, TrackedQuery>, Void>(this) {
         final TrackedQueryManager this$0;

         {
            this.this$0 = var1;
         }

         public Void onNodeValue(Path var1, Map<QueryParams, TrackedQuery> var2, Void var3) {
            Iterator var4 = var2.entrySet().iterator();

            while (var4.hasNext()) {
               TrackedQuery var5 = (TrackedQuery)((Entry)var4.next()).getValue();
               if (!var5.complete) {
                  this.this$0.saveTrackedQuery(var5.setComplete());
               }
            }

            return null;
         }
      });
   }

   public void setQueryActive(QuerySpec var1) {
      this.setQueryActiveFlag(var1, true);
   }

   public void setQueryCompleteIfExists(QuerySpec var1) {
      TrackedQuery var2 = this.findTrackedQuery(normalizeQuery(var1));
      if (var2 != null && !var2.complete) {
         this.saveTrackedQuery(var2.setComplete());
      }
   }

   public void setQueryInactive(QuerySpec var1) {
      this.setQueryActiveFlag(var1, false);
   }

   void verifyCache() {
      List var3 = this.storageLayer.loadTrackedQueries();
      ArrayList var4 = new ArrayList();
      this.trackedQueryTree.foreach(new ImmutableTree.TreeVisitor<Map<QueryParams, TrackedQuery>, Void>(this, var4) {
         final TrackedQueryManager this$0;
         final List val$trackedQueries;

         {
            this.this$0 = var1;
            this.val$trackedQueries = var2;
         }

         public Void onNodeValue(Path var1, Map<QueryParams, TrackedQuery> var2, Void var3) {
            for (TrackedQuery var5 : var2.values()) {
               this.val$trackedQueries.add(var5);
            }

            return null;
         }
      });
      Collections.sort(var4, new Comparator<TrackedQuery>(this) {
         final TrackedQueryManager this$0;

         {
            this.this$0 = var1;
         }

         public int compare(TrackedQuery var1, TrackedQuery var2) {
            return Utilities.compareLongs(var1.id, var2.id);
         }
      });
      boolean var1 = var3.equals(var4);
      StringBuilder var2 = new StringBuilder();
      var2.append("Tracked queries out of sync.  Tracked queries: ");
      var2.append(var4);
      var2.append(" Stored queries: ");
      var2.append(var3);
      Utilities.hardAssert(var1, var2.toString());
   }
}
