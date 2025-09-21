package com.google.firebase.database.core;

import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.InternalHelpers;
import com.google.firebase.database.Query;
import com.google.firebase.database.collection.LLRBNode;
import com.google.firebase.database.connection.CompoundHash;
import com.google.firebase.database.connection.ListenHashProvider;
import com.google.firebase.database.core.operation.AckUserWrite;
import com.google.firebase.database.core.operation.ListenComplete;
import com.google.firebase.database.core.operation.Merge;
import com.google.firebase.database.core.operation.Operation;
import com.google.firebase.database.core.operation.OperationSource;
import com.google.firebase.database.core.operation.Overwrite;
import com.google.firebase.database.core.persistence.PersistenceManager;
import com.google.firebase.database.core.utilities.Clock;
import com.google.firebase.database.core.utilities.ImmutableTree;
import com.google.firebase.database.core.utilities.NodeSizeEstimator;
import com.google.firebase.database.core.utilities.Pair;
import com.google.firebase.database.core.utilities.Utilities;
import com.google.firebase.database.core.view.CacheNode;
import com.google.firebase.database.core.view.Change;
import com.google.firebase.database.core.view.DataEvent;
import com.google.firebase.database.core.view.Event;
import com.google.firebase.database.core.view.QuerySpec;
import com.google.firebase.database.core.view.View;
import com.google.firebase.database.logging.LogWrapper;
import com.google.firebase.database.snapshot.ChildKey;
import com.google.firebase.database.snapshot.EmptyNode;
import com.google.firebase.database.snapshot.IndexedNode;
import com.google.firebase.database.snapshot.NamedNode;
import com.google.firebase.database.snapshot.Node;
import com.google.firebase.database.snapshot.RangeMerge;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import java.util.concurrent.Callable;

public class SyncTree {
   private static final long SIZE_THRESHOLD_FOR_COMPOUND_HASH = 1024L;
   private final Set<QuerySpec> keepSyncedQueries;
   private final SyncTree.ListenProvider listenProvider;
   private final LogWrapper logger;
   private long nextQueryTag = 1L;
   private final WriteTree pendingWriteTree;
   private final PersistenceManager persistenceManager;
   private final Map<QuerySpec, Tag> queryToTagMap;
   private ImmutableTree<SyncPoint> syncPointTree = ImmutableTree.emptyInstance();
   private final Map<Tag, QuerySpec> tagToQueryMap;

   public SyncTree(Context var1, PersistenceManager var2, SyncTree.ListenProvider var3) {
      this.pendingWriteTree = new WriteTree();
      this.tagToQueryMap = new HashMap<>();
      this.queryToTagMap = new HashMap<>();
      this.keepSyncedQueries = new HashSet<>();
      this.listenProvider = var3;
      this.persistenceManager = var2;
      this.logger = var1.getLogger("SyncTree");
   }

   private List<Event> applyOperationDescendantsHelper(Operation var1, ImmutableTree<SyncPoint> var2, Node var3, WriteTreeRef var4) {
      SyncPoint var6 = (SyncPoint)var2.getValue();
      Node var5 = var3;
      if (var3 == null) {
         var5 = var3;
         if (var6 != null) {
            var5 = var6.getCompleteServerCache(Path.getEmptyPath());
         }
      }

      ArrayList var7 = new ArrayList();
      var2.getChildren().inOrderTraversal(new LLRBNode.NodeVisitor<ChildKey, ImmutableTree<SyncPoint>>(this, var5, var4, var1, var7) {
         final SyncTree this$0;
         final List val$events;
         final Operation val$operation;
         final Node val$resolvedServerCache;
         final WriteTreeRef val$writesCache;

         {
            this.this$0 = var1;
            this.val$resolvedServerCache = var2;
            this.val$writesCache = var3;
            this.val$operation = var4;
            this.val$events = var5;
         }

         public void visitEntry(ChildKey var1, ImmutableTree<SyncPoint> var2) {
            Node var3 = this.val$resolvedServerCache;
            if (var3 != null) {
               var3 = var3.getImmediateChild(var1);
            } else {
               var3 = null;
            }

            WriteTreeRef var4 = this.val$writesCache.child(var1);
            Operation var5 = this.val$operation.operationForChild(var1);
            if (var5 != null) {
               this.val$events.addAll(this.this$0.applyOperationDescendantsHelper(var5, var2, var3, var4));
            }
         }
      });
      if (var6 != null) {
         var7.addAll(var6.applyOperation(var1, var4, var5));
      }

      return var7;
   }

   private List<Event> applyOperationHelper(Operation var1, ImmutableTree<SyncPoint> var2, Node var3, WriteTreeRef var4) {
      if (var1.getPath().isEmpty()) {
         return this.applyOperationDescendantsHelper(var1, var2, var3, var4);
      } else {
         SyncPoint var6 = (SyncPoint)var2.getValue();
         Node var5 = var3;
         if (var3 == null) {
            var5 = var3;
            if (var6 != null) {
               var5 = var6.getCompleteServerCache(Path.getEmptyPath());
            }
         }

         ArrayList var11 = new ArrayList();
         ChildKey var8 = var1.getPath().getFront();
         Operation var7 = var1.operationForChild(var8);
         ImmutableTree var9 = (ImmutableTree)var2.getChildren().get(var8);
         if (var9 != null && var7 != null) {
            Node var10;
            if (var5 != null) {
               var10 = var5.getImmediateChild(var8);
            } else {
               var10 = null;
            }

            var11.addAll(this.applyOperationHelper(var7, var9, var10, var4.child(var8)));
         }

         if (var6 != null) {
            var11.addAll(var6.applyOperation(var1, var4, var5));
         }

         return var11;
      }
   }

   private List<Event> applyOperationToSyncPoints(Operation var1) {
      return this.applyOperationHelper(var1, this.syncPointTree, null, this.pendingWriteTree.childWrites(Path.getEmptyPath()));
   }

   private List<? extends Event> applyTaggedOperation(QuerySpec var1, Operation var2) {
      Path var5 = var1.getPath();
      SyncPoint var4 = this.syncPointTree.get(var5);
      boolean var3;
      if (var4 != null) {
         var3 = true;
      } else {
         var3 = false;
      }

      Utilities.hardAssert(var3, "Missing sync point for query tag that we're tracking");
      return var4.applyOperation(var2, this.pendingWriteTree.childWrites(var5), null);
   }

   private List<View> collectDistinctViewsForSubTree(ImmutableTree<SyncPoint> var1) {
      ArrayList var2 = new ArrayList();
      this.collectDistinctViewsForSubTree(var1, var2);
      return var2;
   }

   private void collectDistinctViewsForSubTree(ImmutableTree<SyncPoint> var1, List<View> var2) {
      SyncPoint var3 = (SyncPoint)var1.getValue();
      if (var3 != null && var3.hasCompleteView()) {
         var2.add(var3.getCompleteView());
      } else {
         if (var3 != null) {
            var2.addAll(var3.getQueryViews());
         }

         Iterator var4 = var1.getChildren().iterator();

         while (var4.hasNext()) {
            this.collectDistinctViewsForSubTree((ImmutableTree<SyncPoint>)((Entry)var4.next()).getValue(), var2);
         }
      }
   }

   private Tag getNextQueryTag() {
      long var1 = (long)(this.nextQueryTag++);
      return new Tag(var1);
   }

   private QuerySpec queryForListening(QuerySpec var1) {
      QuerySpec var2 = var1;
      if (var1.loadsAllData()) {
         var2 = var1;
         if (!var1.isDefault()) {
            var2 = QuerySpec.defaultQueryAtPath(var1.getPath());
         }
      }

      return var2;
   }

   private QuerySpec queryForTag(Tag var1) {
      return this.tagToQueryMap.get(var1);
   }

   private List<Event> removeEventRegistration(QuerySpec var1, EventRegistration var2, DatabaseError var3) {
      return this.persistenceManager.runInTransaction(new Callable<List<Event>>(this, var1, var2, var3) {
         final SyncTree this$0;
         final DatabaseError val$cancelError;
         final EventRegistration val$eventRegistration;
         final QuerySpec val$query;

         {
            this.this$0 = var1;
            this.val$query = var2;
            this.val$eventRegistration = var3;
            this.val$cancelError = var4;
         }

         public List<Event> call() {
            Path var10 = this.val$query.getPath();
            SyncPoint var8 = this.this$0.syncPointTree.get(var10);
            ArrayList var7 = new ArrayList();
            Object var6 = var7;
            if (var8 != null) {
               if (!this.val$query.isDefault() && !var8.viewExistsForQuery(this.val$query)) {
                  return var7;
               }

               Pair var12 = var8.removeEventRegistration(this.val$query, this.val$eventRegistration, this.val$cancelError);
               if (var8.isEmpty()) {
                  SyncTree var18 = this.this$0;
                  var18.syncPointTree = var18.syncPointTree.remove(var10);
               }

               List var9 = (List)var12.getFirst();
               List var19 = (List)var12.getSecond();
               Iterator var20 = var9.iterator();

               label112:
               while (true) {
                  boolean var3;
                  for (var3 = false; var20.hasNext(); var3 = true) {
                     QuerySpec var13 = (QuerySpec)var20.next();
                     this.this$0.persistenceManager.setQueryInactive(this.val$query);
                     if (!var3 && !var13.loadsAllData()) {
                        continue label112;
                     }
                  }

                  ImmutableTree var14 = this.this$0.syncPointTree;
                  boolean var2;
                  if (var14.getValue() != null && ((SyncPoint)var14.getValue()).hasCompleteView()) {
                     var2 = true;
                  } else {
                     var2 = false;
                  }

                  Iterator var11 = var10.iterator();

                  boolean var4;
                  while (true) {
                     var4 = var2;
                     if (!var11.hasNext()) {
                        break;
                     }

                     ImmutableTree var21 = var14.getChild((ChildKey)var11.next());
                     boolean var1;
                     if (var2 || var21.getValue() != null && ((SyncPoint)var21.getValue()).hasCompleteView()) {
                        var1 = true;
                     } else {
                        var1 = false;
                     }

                     var4 = var1;
                     if (var1) {
                        break;
                     }

                     var14 = var21;
                     var2 = var1;
                     if (var21.isEmpty()) {
                        var4 = var1;
                        break;
                     }
                  }

                  if (var3 && !var4) {
                     ImmutableTree var15 = this.this$0.syncPointTree.subtree(var10);
                     if (!var15.isEmpty()) {
                        for (View var24 : this.this$0.collectDistinctViewsForSubTree(var15)) {
                           SyncTree.ListenContainer var22 = this.this$0.new ListenContainer(this.this$0, var24);
                           QuerySpec var25 = var24.getQuery();
                           this.this$0.listenProvider.startListening(this.this$0.queryForListening(var25), var22.tag, var22, var22);
                        }
                     }
                  }

                  if (!var4 && !var9.isEmpty() && this.val$cancelError == null) {
                     if (var3) {
                        this.this$0.listenProvider.stopListening(this.this$0.queryForListening(this.val$query), null);
                     } else {
                        for (QuerySpec var26 : var9) {
                           Tag var23 = this.this$0.tagForQuery(var26);
                           boolean var5;
                           if (var23 != null) {
                              var5 = true;
                           } else {
                              var5 = false;
                           }

                           Utilities.hardAssert(var5);
                           this.this$0.listenProvider.stopListening(this.this$0.queryForListening(var26), var23);
                        }
                     }
                  }

                  this.this$0.removeTags(var9);
                  var6 = var19;
                  break;
               }
            }

            return (List<Event>)var6;
         }
      });
   }

   private void removeTags(List<QuerySpec> var1) {
      for (QuerySpec var5 : var1) {
         if (!var5.loadsAllData()) {
            Tag var3 = this.tagForQuery(var5);
            boolean var2;
            if (var3 != null) {
               var2 = true;
            } else {
               var2 = false;
            }

            Utilities.hardAssert(var2);
            this.queryToTagMap.remove(var5);
            this.tagToQueryMap.remove(var3);
         }
      }
   }

   private void setupListener(QuerySpec var1, View var2) {
      Path var4 = var1.getPath();
      Tag var3 = this.tagForQuery(var1);
      SyncTree.ListenContainer var6 = new SyncTree.ListenContainer(this, var2);
      this.listenProvider.startListening(this.queryForListening(var1), var3, var6, var6);
      ImmutableTree var5 = this.syncPointTree.subtree(var4);
      if (var3 != null) {
         Utilities.hardAssert(((SyncPoint)var5.getValue()).hasCompleteView() ^ true, "If we're adding a query, it shouldn't be shadowed");
      } else {
         var5.foreach(new ImmutableTree.TreeVisitor<SyncPoint, Void>(this) {
            final SyncTree this$0;

            {
               this.this$0 = var1;
            }

            public Void onNodeValue(Path var1, SyncPoint var2, Void var3) {
               if (!var1.isEmpty() && var2.hasCompleteView()) {
                  QuerySpec var5 = var2.getCompleteView().getQuery();
                  this.this$0.listenProvider.stopListening(this.this$0.queryForListening(var5), this.this$0.tagForQuery(var5));
               } else {
                  Iterator var6 = var2.getQueryViews().iterator();

                  while (var6.hasNext()) {
                     QuerySpec var4 = ((View)var6.next()).getQuery();
                     this.this$0.listenProvider.stopListening(this.this$0.queryForListening(var4), this.this$0.tagForQuery(var4));
                  }
               }

               return null;
            }
         });
      }
   }

   private Tag tagForQuery(QuerySpec var1) {
      return this.queryToTagMap.get(var1);
   }

   public List<? extends Event> ackUserWrite(long var1, boolean var3, boolean var4, Clock var5) {
      return this.persistenceManager.runInTransaction(new Callable<List<? extends Event>>(this, var4, var1, var3, var5) {
         final SyncTree this$0;
         final boolean val$persist;
         final boolean val$revert;
         final Clock val$serverClock;
         final long val$writeId;

         {
            this.this$0 = var1;
            this.val$persist = var2;
            this.val$writeId = var3;
            this.val$revert = var5;
            this.val$serverClock = var6;
         }

         public List<? extends Event> call() {
            if (this.val$persist) {
               this.this$0.persistenceManager.removeUserWrite(this.val$writeId);
            }

            UserWriteRecord var4 = this.this$0.pendingWriteTree.getWrite(this.val$writeId);
            boolean var1 = this.this$0.pendingWriteTree.removeWrite(this.val$writeId);
            if (var4.isVisible() && !this.val$revert) {
               Map var2 = ServerValues.generateServerValues(this.val$serverClock);
               if (var4.isOverwrite()) {
                  Node var6 = ServerValues.resolveDeferredValueSnapshot(var4.getOverwrite(), this.this$0, var4.getPath(), var2);
                  this.this$0.persistenceManager.applyUserWriteToServerCache(var4.getPath(), var6);
               } else {
                  CompoundWrite var7 = ServerValues.resolveDeferredValueMerge(var4.getMerge(), this.this$0, var4.getPath(), var2);
                  this.this$0.persistenceManager.applyUserWriteToServerCache(var4.getPath(), var7);
               }
            }

            if (!var1) {
               return Collections.emptyList();
            } else {
               ImmutableTree var8 = ImmutableTree.emptyInstance();
               ImmutableTree var3;
               if (var4.isOverwrite()) {
                  var3 = var8.set(Path.getEmptyPath(), true);
               } else {
                  Iterator var5 = var4.getMerge().iterator();

                  while (true) {
                     var3 = var8;
                     if (!var5.hasNext()) {
                        break;
                     }

                     var8 = var8.set((Path)((Entry)var5.next()).getKey(), true);
                  }
               }

               return this.this$0.applyOperationToSyncPoints(new AckUserWrite(var4.getPath(), var3, this.val$revert));
            }
         }
      });
   }

   public List<? extends Event> addEventRegistration(EventRegistration var1) {
      return this.persistenceManager.runInTransaction(new Callable<List<? extends Event>>(this, var1) {
         final SyncTree this$0;
         final EventRegistration val$eventRegistration;

         {
            this.this$0 = var1;
            this.val$eventRegistration = var2;
         }

         public List<? extends Event> call() {
            QuerySpec var9 = this.val$eventRegistration.getQuerySpec();
            Path var8 = var9.getPath();
            ImmutableTree var6 = this.this$0.syncPointTree;
            Node var4 = null;
            Path var5 = var8;
            boolean var1 = false;

            while (!var6.isEmpty()) {
               SyncPoint var10 = (SyncPoint)var6.getValue();
               Node var7 = var4;
               boolean var2 = var1;
               if (var10 != null) {
                  if (var4 == null) {
                     var4 = var10.getCompleteServerCache(var5);
                  }

                  if (!var1 && !var10.hasCompleteView()) {
                     var2 = false;
                     var7 = var4;
                  } else {
                     var2 = true;
                     var7 = var4;
                  }
               }

               ChildKey var12;
               if (var5.isEmpty()) {
                  var12 = ChildKey.fromString("");
               } else {
                  var12 = var5.getFront();
               }

               var6 = var6.getChild(var12);
               var5 = var5.popFront();
               var4 = var7;
               var1 = var2;
            }

            SyncPoint var16 = this.this$0.syncPointTree.get(var8);
            if (var16 == null) {
               var16 = new SyncPoint(this.this$0.persistenceManager);
               SyncTree var18 = this.this$0;
               var18.syncPointTree = var18.syncPointTree.set(var8, var16);
            } else {
               if (!var1 && !var16.hasCompleteView()) {
                  var1 = false;
               } else {
                  var1 = true;
               }

               if (var4 == null) {
                  var4 = var16.getCompleteServerCache(Path.getEmptyPath());
               }
            }

            this.this$0.persistenceManager.setQueryActive(var9);
            CacheNode var13;
            if (var4 != null) {
               var13 = new CacheNode(IndexedNode.from(var4, var9.getIndex()), true, false);
            } else {
               CacheNode var19 = this.this$0.persistenceManager.serverCache(var9);
               if (var19.isFullyInitialized()) {
                  var13 = var19;
               } else {
                  var4 = EmptyNode.Empty();

                  for (Entry var25 : this.this$0.syncPointTree.subtree(var8).getChildren()) {
                     SyncPoint var11 = (SyncPoint)((ImmutableTree)var25.getValue()).getValue();
                     if (var11 != null) {
                        Node var26 = var11.getCompleteServerCache(Path.getEmptyPath());
                        if (var26 != null) {
                           var4 = var4.updateImmediateChild((ChildKey)var25.getKey(), var26);
                        }
                     }
                  }

                  for (NamedNode var24 : var19.getNode()) {
                     if (!var4.hasChild(var24.getName())) {
                        var4 = var4.updateImmediateChild(var24.getName(), var24.getNode());
                     }
                  }

                  var13 = new CacheNode(IndexedNode.from(var4, var9.getIndex()), false, false);
               }
            }

            boolean var3 = var16.viewExistsForQuery(var9);
            if (!var3 && !var9.loadsAllData()) {
               Utilities.hardAssert(this.this$0.queryToTagMap.containsKey(var9) ^ true, "View does not exist but we have a tag");
               Tag var21 = this.this$0.getNextQueryTag();
               this.this$0.queryToTagMap.put(var9, var21);
               this.this$0.tagToQueryMap.put(var21, var9);
            }

            WriteTreeRef var22 = this.this$0.pendingWriteTree.childWrites(var8);
            List var15 = var16.addEventRegistration(this.val$eventRegistration, var22, var13);
            if (!var3 && !var1) {
               View var17 = var16.viewForQuery(var9);
               this.this$0.setupListener(var9, var17);
            }

            return var15;
         }
      });
   }

   public List<? extends Event> applyListenComplete(Path var1) {
      return this.persistenceManager.runInTransaction(new Callable<List<? extends Event>>(this, var1) {
         final SyncTree this$0;
         final Path val$path;

         {
            this.this$0 = var1;
            this.val$path = var2;
         }

         public List<? extends Event> call() {
            this.this$0.persistenceManager.setQueryComplete(QuerySpec.defaultQueryAtPath(this.val$path));
            return this.this$0.applyOperationToSyncPoints(new ListenComplete(OperationSource.SERVER, this.val$path));
         }
      });
   }

   public List<? extends Event> applyServerMerge(Path var1, Map<Path, Node> var2) {
      return this.persistenceManager.runInTransaction(new Callable<List<? extends Event>>(this, var2, var1) {
         final SyncTree this$0;
         final Map val$changedChildren;
         final Path val$path;

         {
            this.this$0 = var1;
            this.val$changedChildren = var2;
            this.val$path = var3;
         }

         public List<? extends Event> call() {
            CompoundWrite var1 = CompoundWrite.fromPathMerge(this.val$changedChildren);
            this.this$0.persistenceManager.updateServerCache(this.val$path, var1);
            return this.this$0.applyOperationToSyncPoints(new Merge(OperationSource.SERVER, this.val$path, var1));
         }
      });
   }

   public List<? extends Event> applyServerOverwrite(Path var1, Node var2) {
      return this.persistenceManager.runInTransaction(new Callable<List<? extends Event>>(this, var1, var2) {
         final SyncTree this$0;
         final Node val$newData;
         final Path val$path;

         {
            this.this$0 = var1;
            this.val$path = var2;
            this.val$newData = var3;
         }

         public List<? extends Event> call() {
            this.this$0.persistenceManager.updateServerCache(QuerySpec.defaultQueryAtPath(this.val$path), this.val$newData);
            return this.this$0.applyOperationToSyncPoints(new Overwrite(OperationSource.SERVER, this.val$path, this.val$newData));
         }
      });
   }

   public List<? extends Event> applyServerRangeMerges(Path var1, List<RangeMerge> var2) {
      SyncPoint var3 = this.syncPointTree.get(var1);
      if (var3 == null) {
         return Collections.emptyList();
      } else {
         View var6 = var3.getCompleteView();
         if (var6 == null) {
            return Collections.emptyList();
         } else {
            Node var7 = var6.getServerCache();
            Iterator var4 = var2.iterator();
            Node var5 = var7;

            while (var4.hasNext()) {
               var5 = ((RangeMerge)var4.next()).applyTo(var5);
            }

            return this.applyServerOverwrite(var1, var5);
         }
      }
   }

   public List<? extends Event> applyTaggedListenComplete(Tag var1) {
      return this.persistenceManager.runInTransaction(new Callable<List<? extends Event>>(this, var1) {
         final SyncTree this$0;
         final Tag val$tag;

         {
            this.this$0 = var1;
            this.val$tag = var2;
         }

         public List<? extends Event> call() {
            QuerySpec var2 = this.this$0.queryForTag(this.val$tag);
            if (var2 != null) {
               this.this$0.persistenceManager.setQueryComplete(var2);
               ListenComplete var1 = new ListenComplete(OperationSource.forServerTaggedQuery(var2.getParams()), Path.getEmptyPath());
               return this.this$0.applyTaggedOperation(var2, var1);
            } else {
               return Collections.emptyList();
            }
         }
      });
   }

   public List<? extends Event> applyTaggedQueryMerge(Path var1, Map<Path, Node> var2, Tag var3) {
      return this.persistenceManager.runInTransaction(new Callable<List<? extends Event>>(this, var3, var1, var2) {
         final SyncTree this$0;
         final Map val$changedChildren;
         final Path val$path;
         final Tag val$tag;

         {
            this.this$0 = var1;
            this.val$tag = var2;
            this.val$path = var3;
            this.val$changedChildren = var4;
         }

         public List<? extends Event> call() {
            QuerySpec var1 = this.this$0.queryForTag(this.val$tag);
            if (var1 != null) {
               Path var2 = Path.getRelative(var1.getPath(), this.val$path);
               CompoundWrite var3 = CompoundWrite.fromPathMerge(this.val$changedChildren);
               this.this$0.persistenceManager.updateServerCache(this.val$path, var3);
               Merge var4 = new Merge(OperationSource.forServerTaggedQuery(var1.getParams()), var2, var3);
               return this.this$0.applyTaggedOperation(var1, var4);
            } else {
               return Collections.emptyList();
            }
         }
      });
   }

   public List<? extends Event> applyTaggedQueryOverwrite(Path var1, Node var2, Tag var3) {
      return this.persistenceManager.runInTransaction(new Callable<List<? extends Event>>(this, var3, var1, var2) {
         final SyncTree this$0;
         final Path val$path;
         final Node val$snap;
         final Tag val$tag;

         {
            this.this$0 = var1;
            this.val$tag = var2;
            this.val$path = var3;
            this.val$snap = var4;
         }

         public List<? extends Event> call() {
            QuerySpec var2 = this.this$0.queryForTag(this.val$tag);
            if (var2 != null) {
               Path var3 = Path.getRelative(var2.getPath(), this.val$path);
               QuerySpec var1;
               if (var3.isEmpty()) {
                  var1 = var2;
               } else {
                  var1 = QuerySpec.defaultQueryAtPath(this.val$path);
               }

               this.this$0.persistenceManager.updateServerCache(var1, this.val$snap);
               Overwrite var4 = new Overwrite(OperationSource.forServerTaggedQuery(var2.getParams()), var3, this.val$snap);
               return this.this$0.applyTaggedOperation(var2, var4);
            } else {
               return Collections.emptyList();
            }
         }
      });
   }

   public List<? extends Event> applyTaggedRangeMerges(Path var1, List<RangeMerge> var2, Tag var3) {
      QuerySpec var6 = this.queryForTag(var3);
      if (var6 == null) {
         return Collections.emptyList();
      } else {
         Utilities.hardAssert(var1.equals(var6.getPath()));
         SyncPoint var7 = this.syncPointTree.get(var6.getPath());
         boolean var5 = true;
         boolean var4;
         if (var7 != null) {
            var4 = true;
         } else {
            var4 = false;
         }

         Utilities.hardAssert(var4, "Missing sync point for query tag that we're tracking");
         View var10 = var7.viewForQuery(var6);
         if (var10 != null) {
            var4 = var5;
         } else {
            var4 = false;
         }

         Utilities.hardAssert(var4, "Missing view for query tag that we're tracking");
         Node var11 = var10.getServerCache();
         Iterator var12 = var2.iterator();
         Node var8 = var11;

         while (var12.hasNext()) {
            var8 = ((RangeMerge)var12.next()).applyTo(var8);
         }

         return this.applyTaggedQueryOverwrite(var1, var8, var3);
      }
   }

   public List<? extends Event> applyUserMerge(Path var1, CompoundWrite var2, CompoundWrite var3, long var4, boolean var6) {
      return this.persistenceManager.runInTransaction(new Callable<List<? extends Event>>(this, var6, var1, var2, var4, var3) {
         final SyncTree this$0;
         final CompoundWrite val$children;
         final Path val$path;
         final boolean val$persist;
         final CompoundWrite val$unresolvedChildren;
         final long val$writeId;

         {
            this.this$0 = var1;
            this.val$persist = var2;
            this.val$path = var3;
            this.val$unresolvedChildren = var4;
            this.val$writeId = var5;
            this.val$children = var7;
         }

         public List<? extends Event> call() throws Exception {
            if (this.val$persist) {
               this.this$0.persistenceManager.saveUserMerge(this.val$path, this.val$unresolvedChildren, this.val$writeId);
            }

            this.this$0.pendingWriteTree.addMerge(this.val$path, this.val$children, this.val$writeId);
            return this.this$0.applyOperationToSyncPoints(new Merge(OperationSource.USER, this.val$path, this.val$children));
         }
      });
   }

   public List<? extends Event> applyUserOverwrite(Path var1, Node var2, Node var3, long var4, boolean var6, boolean var7) {
      boolean var8;
      if (!var6 && var7) {
         var8 = false;
      } else {
         var8 = true;
      }

      Utilities.hardAssert(var8, "We shouldn't be persisting non-visible writes.");
      return this.persistenceManager
         .runInTransaction(
            new Callable<List<? extends Event>>(this, var7, var1, var2, var4, var3, var6) {
               final SyncTree this$0;
               final Node val$newData;
               final Node val$newDataUnresolved;
               final Path val$path;
               final boolean val$persist;
               final boolean val$visible;
               final long val$writeId;

               {
                  this.this$0 = var1;
                  this.val$persist = var2;
                  this.val$path = var3;
                  this.val$newDataUnresolved = var4;
                  this.val$writeId = var5;
                  this.val$newData = var7;
                  this.val$visible = var8;
               }

               public List<? extends Event> call() {
                  if (this.val$persist) {
                     this.this$0.persistenceManager.saveUserOverwrite(this.val$path, this.val$newDataUnresolved, this.val$writeId);
                  }

                  this.this$0.pendingWriteTree.addOverwrite(this.val$path, this.val$newData, this.val$writeId, this.val$visible);
                  return !this.val$visible
                     ? Collections.emptyList()
                     : this.this$0.applyOperationToSyncPoints(new Overwrite(OperationSource.USER, this.val$path, this.val$newData));
               }
            }
         );
   }

   public Node calcCompleteEventCache(Path var1, List<Long> var2) {
      ImmutableTree var6 = this.syncPointTree;
      SyncPoint var3 = (SyncPoint)var6.getValue();
      Path var7 = Path.getEmptyPath();
      Node var4 = null;
      Path var10 = var1;

      Node var12;
      do {
         ChildKey var5 = var10.getFront();
         Path var8 = var10.popFront();
         var7 = var7.child(var5);
         Path var9 = Path.getRelative(var7, var1);
         ImmutableTree var11;
         if (var5 != null) {
            var11 = var6.getChild(var5);
         } else {
            var11 = ImmutableTree.emptyInstance();
         }

         SyncPoint var13 = (SyncPoint)var11.getValue();
         var12 = var4;
         if (var13 != null) {
            var12 = var13.getCompleteServerCache(var9);
         }

         if (var8.isEmpty()) {
            break;
         }

         var6 = var11;
         var4 = var12;
         var10 = var8;
      } while (var12 == null);

      return this.pendingWriteTree.calcCompleteEventCache(var1, var12, var2, true);
   }

   public Node calcCompleteEventCacheFromRoot(Path var1, List<Long> var2) {
      SyncPoint var3 = this.syncPointTree.getValue();
      Node var4;
      if (var3 != null) {
         var4 = var3.getCompleteServerCache(Path.getEmptyPath());
      } else {
         var4 = null;
      }

      return var4 != null ? this.pendingWriteTree.calcCompleteEventCache(var1, var4, var2, true) : this.calcCompleteEventCache(var1, var2);
   }

   public Node getServerValue(QuerySpec var1) {
      return this.persistenceManager.runInTransaction(new SyncTree$$ExternalSyntheticLambda0(this, var1));
   }

   ImmutableTree<SyncPoint> getSyncPointTree() {
      return this.syncPointTree;
   }

   public boolean isEmpty() {
      return this.syncPointTree.isEmpty();
   }

   public void keepSynced(QuerySpec var1, boolean var2) {
      if (var2 && !this.keepSyncedQueries.contains(var1)) {
         this.addEventRegistration(new SyncTree.KeepSyncedEventRegistration(var1));
         this.keepSyncedQueries.add(var1);
      } else if (!var2 && this.keepSyncedQueries.contains(var1)) {
         this.removeEventRegistration(new SyncTree.KeepSyncedEventRegistration(var1));
         this.keepSyncedQueries.remove(var1);
      }
   }

   public DataSnapshot persistenceServerCache(Query var1) {
      return InternalHelpers.createDataSnapshot(var1.getRef(), this.persistenceManager.serverCache(var1.getSpec()).getIndexedNode());
   }

   public List<Event> removeAllEventRegistrations(QuerySpec var1, DatabaseError var2) {
      return this.removeEventRegistration(var1, null, var2);
   }

   public List<? extends Event> removeAllWrites() {
      return this.persistenceManager.runInTransaction(new Callable<List<? extends Event>>(this) {
         final SyncTree this$0;

         {
            this.this$0 = var1;
         }

         public List<? extends Event> call() throws Exception {
            this.this$0.persistenceManager.removeAllUserWrites();
            if (this.this$0.pendingWriteTree.purgeAllWrites().isEmpty()) {
               return Collections.emptyList();
            } else {
               ImmutableTree var1 = new ImmutableTree<>(true);
               return this.this$0.applyOperationToSyncPoints(new AckUserWrite(Path.getEmptyPath(), var1, true));
            }
         }
      });
   }

   public List<Event> removeEventRegistration(EventRegistration var1) {
      return this.removeEventRegistration(var1.getQuerySpec(), var1, null);
   }

   public void setQueryActive(QuerySpec var1) {
      this.persistenceManager.runInTransaction(new Callable<Void>(this, var1) {
         final SyncTree this$0;
         final QuerySpec val$query;

         {
            this.this$0 = var1;
            this.val$query = var2;
         }

         public Void call() {
            this.this$0.persistenceManager.setQueryActive(this.val$query);
            return null;
         }
      });
   }

   public void setQueryInactive(QuerySpec var1) {
      this.persistenceManager.runInTransaction(new Callable<Void>(this, var1) {
         final SyncTree this$0;
         final QuerySpec val$query;

         {
            this.this$0 = var1;
            this.val$query = var2;
         }

         public Void call() {
            this.this$0.persistenceManager.setQueryInactive(this.val$query);
            return null;
         }
      });
   }

   public interface CompletionListener {
      List<? extends Event> onListenComplete(DatabaseError var1);
   }

   private static class KeepSyncedEventRegistration extends EventRegistration {
      private QuerySpec spec;

      public KeepSyncedEventRegistration(QuerySpec var1) {
         this.spec = var1;
      }

      @Override
      public EventRegistration clone(QuerySpec var1) {
         return new SyncTree.KeepSyncedEventRegistration(var1);
      }

      @Override
      public DataEvent createEvent(Change var1, QuerySpec var2) {
         return null;
      }

      @Override
      public boolean equals(Object var1) {
         boolean var2;
         if (var1 instanceof SyncTree.KeepSyncedEventRegistration && ((SyncTree.KeepSyncedEventRegistration)var1).spec.equals(this.spec)) {
            var2 = true;
         } else {
            var2 = false;
         }

         return var2;
      }

      @Override
      public void fireCancelEvent(DatabaseError var1) {
      }

      @Override
      public void fireEvent(DataEvent var1) {
      }

      @Override
      public QuerySpec getQuerySpec() {
         return this.spec;
      }

      @Override
      public int hashCode() {
         return this.spec.hashCode();
      }

      @Override
      public boolean isSameListener(EventRegistration var1) {
         return var1 instanceof SyncTree.KeepSyncedEventRegistration;
      }

      @Override
      public boolean respondsTo(Event.EventType var1) {
         return false;
      }
   }

   private class ListenContainer implements ListenHashProvider, SyncTree.CompletionListener {
      private final Tag tag;
      final SyncTree this$0;
      private final View view;

      public ListenContainer(SyncTree var1, View var2) {
         this.this$0 = var1;
         this.view = var2;
         this.tag = var1.tagForQuery(var2.getQuery());
      }

      @Override
      public CompoundHash getCompoundHash() {
         com.google.firebase.database.snapshot.CompoundHash var2 = com.google.firebase.database.snapshot.CompoundHash.fromNode(this.view.getServerCache());
         List var3 = var2.getPosts();
         ArrayList var1 = new ArrayList(var3.size());
         Iterator var4 = var3.iterator();

         while (var4.hasNext()) {
            var1.add(((Path)var4.next()).asList());
         }

         return new CompoundHash(var1, var2.getHashes());
      }

      @Override
      public String getSimpleHash() {
         return this.view.getServerCache().getHash();
      }

      @Override
      public List<? extends Event> onListenComplete(DatabaseError var1) {
         if (var1 == null) {
            QuerySpec var5 = this.view.getQuery();
            Tag var4 = this.tag;
            return var4 != null ? this.this$0.applyTaggedListenComplete(var4) : this.this$0.applyListenComplete(var5.getPath());
         } else {
            LogWrapper var3 = this.this$0.logger;
            StringBuilder var2 = new StringBuilder();
            var2.append("Listen at ");
            var2.append(this.view.getQuery().getPath());
            var2.append(" failed: ");
            var2.append(var1.toString());
            var3.warn(var2.toString());
            return this.this$0.removeAllEventRegistrations(this.view.getQuery(), var1);
         }
      }

      @Override
      public boolean shouldIncludeCompoundHash() {
         boolean var1;
         if (NodeSizeEstimator.estimateSerializedNodeSize(this.view.getServerCache()) > 1024L) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }
   }

   public interface ListenProvider {
      void startListening(QuerySpec var1, Tag var2, ListenHashProvider var3, SyncTree.CompletionListener var4);

      void stopListening(QuerySpec var1, Tag var2);
   }
}
