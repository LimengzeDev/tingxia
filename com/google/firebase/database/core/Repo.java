package com.google.firebase.database.core;

import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseException;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.InternalHelpers;
import com.google.firebase.database.MutableData;
import com.google.firebase.database.Query;
import com.google.firebase.database.Transaction;
import com.google.firebase.database.ValueEventListener;
import com.google.firebase.database.connection.HostInfo;
import com.google.firebase.database.connection.ListenHashProvider;
import com.google.firebase.database.connection.PersistentConnection;
import com.google.firebase.database.connection.RangeMerge;
import com.google.firebase.database.connection.RequestResultCallback;
import com.google.firebase.database.core.persistence.NoopPersistenceManager;
import com.google.firebase.database.core.persistence.PersistenceManager;
import com.google.firebase.database.core.utilities.DefaultClock;
import com.google.firebase.database.core.utilities.DefaultRunLoop;
import com.google.firebase.database.core.utilities.OffsetClock;
import com.google.firebase.database.core.utilities.Tree;
import com.google.firebase.database.core.utilities.Utilities;
import com.google.firebase.database.core.view.Event;
import com.google.firebase.database.core.view.EventRaiser;
import com.google.firebase.database.core.view.QuerySpec;
import com.google.firebase.database.logging.LogWrapper;
import com.google.firebase.database.snapshot.ChildKey;
import com.google.firebase.database.snapshot.EmptyNode;
import com.google.firebase.database.snapshot.IndexedNode;
import com.google.firebase.database.snapshot.Node;
import com.google.firebase.database.snapshot.NodeUtilities;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;

public class Repo implements PersistentConnection.Delegate {
   private static final int GET_TIMEOUT_MS = 3000;
   private static final String INTERRUPT_REASON = "repo_interrupt";
   private static final int TRANSACTION_MAX_RETRIES = 25;
   private static final String TRANSACTION_OVERRIDE_BY_SET = "overriddenBySet";
   private static final String TRANSACTION_TOO_MANY_RETRIES = "maxretries";
   private PersistentConnection connection;
   private final Context ctx;
   private final LogWrapper dataLogger;
   public long dataUpdateCount;
   private FirebaseDatabase database;
   private final EventRaiser eventRaiser;
   private boolean hijackHash;
   private SnapshotHolder infoData;
   private SyncTree infoSyncTree;
   private boolean loggedTransactionPersistenceWarning;
   private long nextWriteId;
   private SparseSnapshotTree onDisconnect;
   private final LogWrapper operationLogger;
   private final RepoInfo repoInfo;
   private final OffsetClock serverClock = new OffsetClock(new DefaultClock(), 0L);
   private SyncTree serverSyncTree;
   private final LogWrapper transactionLogger;
   private long transactionOrder;
   private Tree<List<Repo.TransactionData>> transactionQueueTree;

   Repo(RepoInfo var1, Context var2, FirebaseDatabase var3) {
      this.hijackHash = false;
      this.dataUpdateCount = 0L;
      this.nextWriteId = 1L;
      this.loggedTransactionPersistenceWarning = false;
      this.transactionOrder = 0L;
      this.repoInfo = var1;
      this.ctx = var2;
      this.database = var3;
      this.operationLogger = var2.getLogger("RepoOperation");
      this.transactionLogger = var2.getLogger("Transaction");
      this.dataLogger = var2.getLogger("DataOperation");
      this.eventRaiser = new EventRaiser(var2);
      this.scheduleNow(new Runnable(this) {
         final Repo this$0;

         {
            this.this$0 = var1;
         }

         @Override
         public void run() {
            this.this$0.deferredInitialization();
         }
      });
   }

   private Path abortTransactions(Path var1, int var2) {
      Path var3 = this.getAncestorTransactionNode(var1).getPath();
      if (this.transactionLogger.logsDebug()) {
         LogWrapper var5 = this.operationLogger;
         StringBuilder var4 = new StringBuilder();
         var4.append("Aborting transactions for path: ");
         var4.append(var1);
         var4.append(". Affected: ");
         var4.append(var3);
         var5.debug(var4.toString());
      }

      Tree var6 = this.transactionQueueTree.subTree(var1);
      var6.forEachAncestor(new Tree.TreeFilter<List<Repo.TransactionData>>(this, var2) {
         final Repo this$0;
         final int val$reason;

         {
            this.this$0 = var1;
            this.val$reason = var2;
         }

         @Override
         public boolean filterTreeNode(Tree<List<Repo.TransactionData>> var1) {
            this.this$0.abortTransactionsAtNode(var1, this.val$reason);
            return false;
         }
      });
      this.abortTransactionsAtNode(var6, var2);
      var6.forEachDescendant(new Tree.TreeVisitor<List<Repo.TransactionData>>(this, var2) {
         final Repo this$0;
         final int val$reason;

         {
            this.this$0 = var1;
            this.val$reason = var2;
         }

         @Override
         public void visitTree(Tree<List<Repo.TransactionData>> var1) {
            this.this$0.abortTransactionsAtNode(var1, this.val$reason);
         }
      });
      return var3;
   }

   private void abortTransactionsAtNode(Tree<List<Repo.TransactionData>> var1, int var2) {
      List var7 = (List)var1.getValue();
      ArrayList var9 = new ArrayList();
      if (var7 != null) {
         ArrayList var8 = new ArrayList();
         DatabaseError var6;
         if (var2 == -9) {
            var6 = DatabaseError.fromStatus("overriddenBySet");
         } else {
            boolean var5;
            if (var2 == -25) {
               var5 = true;
            } else {
               var5 = false;
            }

            StringBuilder var16 = new StringBuilder();
            var16.append("Unknown transaction abort reason: ");
            var16.append(var2);
            Utilities.hardAssert(var5, var16.toString());
            var6 = DatabaseError.fromCode(-25);
         }

         int var3 = 0;

         int var4;
         for (var4 = -1; var3 < var7.size(); var3++) {
            Repo.TransactionData var11 = (Repo.TransactionData)var7.get(var3);
            if (var11.status != Repo.TransactionStatus.SENT_NEEDS_ABORT) {
               if (var11.status == Repo.TransactionStatus.SENT) {
                  boolean var13;
                  if (var4 == var3 - 1) {
                     var13 = true;
                  } else {
                     var13 = false;
                  }

                  Utilities.hardAssert(var13);
                  var11.status = Repo.TransactionStatus.SENT_NEEDS_ABORT;
                  var11.abortReason = var6;
                  var4 = var3;
               } else {
                  boolean var14;
                  if (var11.status == Repo.TransactionStatus.RUN) {
                     var14 = true;
                  } else {
                     var14 = false;
                  }

                  Utilities.hardAssert(var14);
                  this.removeEventCallback(new ValueEventRegistration(this, var11.outstandingListener, QuerySpec.defaultQueryAtPath(var11.path)));
                  if (var2 == -9) {
                     var9.addAll(this.serverSyncTree.ackUserWrite(var11.currentWriteId, true, false, this.serverClock));
                  } else {
                     if (var2 == -25) {
                        var14 = true;
                     } else {
                        var14 = false;
                     }

                     StringBuilder var10 = new StringBuilder();
                     var10.append("Unknown transaction abort reason: ");
                     var10.append(var2);
                     Utilities.hardAssert(var14, var10.toString());
                  }

                  var8.add(new Runnable(this, var11, var6) {
                     final Repo this$0;
                     final DatabaseError val$abortError;
                     final Repo.TransactionData val$transaction;

                     {
                        this.this$0 = var1;
                        this.val$transaction = var2;
                        this.val$abortError = var3;
                     }

                     @Override
                     public void run() {
                        this.val$transaction.handler.onComplete(this.val$abortError, false, null);
                     }
                  });
               }
            }
         }

         if (var4 == -1) {
            var1.setValue(null);
         } else {
            var1.setValue(var7.subList(0, var4 + 1));
         }

         this.postEvents(var9);
         Iterator var12 = var8.iterator();

         while (var12.hasNext()) {
            this.postEvent((Runnable)var12.next());
         }
      }
   }

   private void ackWriteAndRerunTransactions(long var1, Path var3, DatabaseError var4) {
      if (var4 == null || var4.getCode() != -25) {
         boolean var5;
         if (var4 == null) {
            var5 = true;
         } else {
            var5 = false;
         }

         List var6 = this.serverSyncTree.ackUserWrite(var1, var5 ^ true, true, this.serverClock);
         if (var6.size() > 0) {
            this.rerunTransactions(var3);
         }

         this.postEvents(var6);
      }
   }

   private void aggregateTransactionQueues(List<Repo.TransactionData> var1, Tree<List<Repo.TransactionData>> var2) {
      List var3 = (List)var2.getValue();
      if (var3 != null) {
         var1.addAll(var3);
      }

      var2.forEachChild(new Tree.TreeVisitor<List<Repo.TransactionData>>(this, var1) {
         final Repo this$0;
         final List val$queue;

         {
            this.this$0 = var1;
            this.val$queue = var2;
         }

         @Override
         public void visitTree(Tree<List<Repo.TransactionData>> var1) {
            this.this$0.aggregateTransactionQueues(this.val$queue, var1);
         }
      });
   }

   private List<Repo.TransactionData> buildTransactionQueue(Tree<List<Repo.TransactionData>> var1) {
      ArrayList var2 = new ArrayList();
      this.aggregateTransactionQueues(var2, var1);
      Collections.sort(var2);
      return var2;
   }

   private void deferredInitialization() {
      HostInfo var1 = new HostInfo(this.repoInfo.host, this.repoInfo.namespace, this.repoInfo.secure);
      this.connection = this.ctx.newPersistentConnection(var1, this);
      this.ctx
         .getAuthTokenProvider()
         .addTokenChangeListener(((DefaultRunLoop)this.ctx.getRunLoop()).getExecutorService(), new TokenProvider.TokenChangeListener(this) {
            final Repo this$0;

            {
               this.this$0 = var1;
            }

            @Override
            public void onTokenChange() {
               this.this$0.operationLogger.debug("Auth token changed, triggering auth token refresh");
               this.this$0.connection.refreshAuthToken();
            }

            @Override
            public void onTokenChange(String var1) {
               this.this$0.operationLogger.debug("Auth token changed, triggering auth token refresh");
               this.this$0.connection.refreshAuthToken(var1);
            }
         });
      this.ctx
         .getAppCheckTokenProvider()
         .addTokenChangeListener(((DefaultRunLoop)this.ctx.getRunLoop()).getExecutorService(), new TokenProvider.TokenChangeListener(this) {
            final Repo this$0;

            {
               this.this$0 = var1;
            }

            @Override
            public void onTokenChange() {
               this.this$0.operationLogger.debug("App check token changed, triggering app check token refresh");
               this.this$0.connection.refreshAppCheckToken();
            }

            @Override
            public void onTokenChange(String var1) {
               this.this$0.operationLogger.debug("App check token changed, triggering app check token refresh");
               this.this$0.connection.refreshAppCheckToken(var1);
            }
         });
      this.connection.initialize();
      PersistenceManager var3 = this.ctx.getPersistenceManager(this.repoInfo.host);
      this.infoData = new SnapshotHolder();
      this.onDisconnect = new SparseSnapshotTree();
      this.transactionQueueTree = new Tree<>();
      this.infoSyncTree = new SyncTree(this.ctx, new NoopPersistenceManager(), new SyncTree.ListenProvider(this) {
         final Repo this$0;

         {
            this.this$0 = var1;
         }

         @Override
         public void startListening(QuerySpec var1, Tag var2, ListenHashProvider var3, SyncTree.CompletionListener var4) {
            this.this$0.scheduleNow(new Runnable(this, var1, var4) {
               final <unrepresentable> this$1;
               final SyncTree.CompletionListener val$onComplete;
               final QuerySpec val$query;

               {
                  this.this$1 = var1;
                  this.val$query = var2;
                  this.val$onComplete = var3;
               }

               @Override
               public void run() {
                  Node var1 = this.this$1.this$0.infoData.getNode(this.val$query.getPath());
                  if (!var1.isEmpty()) {
                     List var2 = this.this$1.this$0.infoSyncTree.applyServerOverwrite(this.val$query.getPath(), var1);
                     this.this$1.this$0.postEvents(var2);
                     this.val$onComplete.onListenComplete(null);
                  }
               }
            });
         }

         @Override
         public void stopListening(QuerySpec var1, Tag var2) {
         }
      });
      this.serverSyncTree = new SyncTree(this.ctx, var3, new SyncTree.ListenProvider(this) {
         final Repo this$0;

         {
            this.this$0 = var1;
         }

         @Override
         public void startListening(QuerySpec var1, Tag var2, ListenHashProvider var3, SyncTree.CompletionListener var4) {
            PersistentConnection var5 = this.this$0.connection;
            List var6 = var1.getPath().asList();
            Map var7 = var1.getParams().getWireProtocolParams();
            Long var8;
            if (var2 != null) {
               var8 = var2.getTagNumber();
            } else {
               var8 = null;
            }

            var5.listen(var6, var7, var3, var8, new RequestResultCallback(this, var4) {
               final <unrepresentable> this$1;
               final SyncTree.CompletionListener val$onListenComplete;

               {
                  this.this$1 = var1;
                  this.val$onListenComplete = var2;
               }

               @Override
               public void onRequestResult(String var1, String var2) {
                  DatabaseError var3 = Repo.fromErrorCode(var1, var2);
                  List var4 = this.val$onListenComplete.onListenComplete(var3);
                  this.this$1.this$0.postEvents(var4);
               }
            });
         }

         @Override
         public void stopListening(QuerySpec var1, Tag var2) {
            this.this$0.connection.unlisten(var1.getPath().asList(), var1.getParams().getWireProtocolParams());
         }
      });
      this.restoreWrites(var3);
      ChildKey var4 = Constants.DOT_INFO_AUTHENTICATED;
      Boolean var2 = false;
      this.updateInfo(var4, var2);
      this.updateInfo(Constants.DOT_INFO_CONNECTED, var2);
   }

   private static DatabaseError fromErrorCode(String var0, String var1) {
      return var0 != null ? DatabaseError.fromStatus(var0, var1) : null;
   }

   private Tree<List<Repo.TransactionData>> getAncestorTransactionNode(Path var1) {
      Tree var2 = this.transactionQueueTree;

      while (!var1.isEmpty() && var2.getValue() == null) {
         var2 = var2.subTree(new Path(var1.getFront()));
         var1 = var1.popFront();
      }

      return var2;
   }

   private Node getLatestState(Path var1) {
      return this.getLatestState(var1, new ArrayList<>());
   }

   private Node getLatestState(Path var1, List<Long> var2) {
      Node var4 = this.serverSyncTree.calcCompleteEventCache(var1, var2);
      Object var3 = var4;
      if (var4 == null) {
         var3 = EmptyNode.Empty();
      }

      return (Node)var3;
   }

   private long getNextWriteId() {
      return (long)(this.nextWriteId++);
   }

   private long nextTransactionOrder() {
      return (long)(this.transactionOrder++);
   }

   private void postEvents(List<? extends Event> var1) {
      if (!var1.isEmpty()) {
         this.eventRaiser.raiseEvents(var1);
      }
   }

   private void pruneCompletedTransactions(Tree<List<Repo.TransactionData>> var1) {
      List var3 = (List)var1.getValue();
      if (var3 != null) {
         int var2 = 0;

         while (var2 < var3.size()) {
            if (((Repo.TransactionData)var3.get(var2)).status == Repo.TransactionStatus.COMPLETED) {
               var3.remove(var2);
            } else {
               var2++;
            }
         }

         if (var3.size() > 0) {
            var1.setValue(var3);
         } else {
            var1.setValue(null);
         }
      }

      var1.forEachChild(new Tree.TreeVisitor<List<Repo.TransactionData>>(this) {
         final Repo this$0;

         {
            this.this$0 = var1;
         }

         @Override
         public void visitTree(Tree<List<Repo.TransactionData>> var1) {
            this.this$0.pruneCompletedTransactions(var1);
         }
      });
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private void rerunTransactionQueue(List<Repo.TransactionData> var1, Path var2) {
      if (!var1.isEmpty()) {
         ArrayList var8 = new ArrayList();
         ArrayList var9 = new ArrayList();
         Iterator var6 = var1.iterator();

         while (var6.hasNext()) {
            var9.add(((Repo.TransactionData)var6.next()).currentWriteId);
         }

         Iterator var11 = var1.iterator();

         while (true) {
            boolean var5 = var11.hasNext();
            int var3 = 0;
            boolean var4 = false;
            if (!var5) {
               this.pruneCompletedTransactions(this.transactionQueueTree);

               while (var3 < var8.size()) {
                  this.postEvent((Runnable)var8.get(var3));
                  var3++;
               }

               this.sendAllReadyTransactions();
               return;
            }

            Repo.TransactionData var10 = (Repo.TransactionData)var11.next();
            Path var17 = Path.getRelative(var2, var10.path);
            ArrayList var12 = new ArrayList();
            if (var17 != null) {
               var5 = true;
            } else {
               var5 = false;
            }

            label106: {
               Utilities.hardAssert(var5);
               Repo.TransactionStatus var24 = var10.status;
               Repo.TransactionStatus var18 = Repo.TransactionStatus.NEEDS_ABORT;
               Object var7 = null;
               if (var24 == var18) {
                  DatabaseError var25 = var10.abortReason;
                  var19 = var25;
                  if (var25.getCode() != -25) {
                     var12.addAll(this.serverSyncTree.ackUserWrite(var10.currentWriteId, true, false, this.serverClock));
                     var19 = var25;
                  }
               } else {
                  var22 = var4;
                  var19 = (DatabaseError)var7;
                  if (var10.status != Repo.TransactionStatus.RUN) {
                     break label106;
                  }

                  if (var10.retryCount >= 25) {
                     var19 = DatabaseError.fromStatus("maxretries");
                     var12.addAll(this.serverSyncTree.ackUserWrite(var10.currentWriteId, true, false, this.serverClock));
                  } else {
                     Node var13 = this.getLatestState(var10.path, var9);
                     var10.currentInputSnapshot = var13;
                     MutableData var20 = InternalHelpers.createMutableData(var13);

                     label100: {
                        try {
                           var26 = var10.handler.doTransaction(var20);
                        } catch (Throwable var16) {
                           this.operationLogger.error("Caught Throwable.", var16);
                           var19 = DatabaseError.fromException(var16);
                           var26 = Transaction.abort();
                           break label100;
                        }

                        var19 = null;
                     }

                     if (var26.isSuccess()) {
                        Long var21 = var10.currentWriteId;
                        Map var14 = ServerValues.generateServerValues(this.serverClock);
                        Node var27 = var26.getNode();
                        var13 = ServerValues.resolveDeferredValueSnapshot(var27, var13, var14);
                        var10.currentOutputSnapshotRaw = var27;
                        var10.currentOutputSnapshotResolved = var13;
                        var10.currentWriteId = this.getNextWriteId();
                        var9.remove(var21);
                        var12.addAll(this.serverSyncTree.applyUserOverwrite(var10.path, var27, var13, var10.currentWriteId, var10.applyLocally, false));
                        var12.addAll(this.serverSyncTree.ackUserWrite(var21, true, false, this.serverClock));
                        var22 = var4;
                        var19 = (DatabaseError)var7;
                        break label106;
                     }

                     var12.addAll(this.serverSyncTree.ackUserWrite(var10.currentWriteId, true, false, this.serverClock));
                  }
               }

               var22 = true;
            }

            this.postEvents(var12);
            if (var22) {
               var10.status = Repo.TransactionStatus.COMPLETED;
               DataSnapshot var28 = InternalHelpers.createDataSnapshot(
                  InternalHelpers.createReference(this, var10.path), IndexedNode.from(var10.currentInputSnapshot)
               );
               this.scheduleNow(
                  new Runnable(this, var10) {
                     final Repo this$0;
                     final Repo.TransactionData val$transaction;

                     {
                        this.this$0 = var1;
                        this.val$transaction = var2;
                     }

                     @Override
                     public void run() {
                        Repo var1 = this.this$0;
                        var1.removeEventCallback(
                           new ValueEventRegistration(var1, this.val$transaction.outstandingListener, QuerySpec.defaultQueryAtPath(this.val$transaction.path))
                        );
                     }
                  }
               );
               var8.add(new Runnable(this, var10, var19, var28) {
                  final Repo this$0;
                  final DatabaseError val$callbackError;
                  final DataSnapshot val$snapshot;
                  final Repo.TransactionData val$transaction;

                  {
                     this.this$0 = var1;
                     this.val$transaction = var2;
                     this.val$callbackError = var3;
                     this.val$snapshot = var4;
                  }

                  @Override
                  public void run() {
                     this.val$transaction.handler.onComplete(this.val$callbackError, false, this.val$snapshot);
                  }
               });
            }
         }
      }
   }

   private Path rerunTransactions(Path var1) {
      Tree var2 = this.getAncestorTransactionNode(var1);
      var1 = var2.getPath();
      this.rerunTransactionQueue(this.buildTransactionQueue(var2), var1);
      return var1;
   }

   private void restoreWrites(PersistenceManager var1) {
      List var4 = var1.loadUserWrites();
      Map var9 = ServerValues.generateServerValues(this.serverClock);
      Iterator var5 = var4.iterator();
      long var2 = Long.MIN_VALUE;

      while (var5.hasNext()) {
         UserWriteRecord var10 = (UserWriteRecord)var5.next();
         RequestResultCallback var6 = new RequestResultCallback(this, var10) {
            final Repo this$0;
            final UserWriteRecord val$write;

            {
               this.this$0 = var1;
               this.val$write = var2;
            }

            @Override
            public void onRequestResult(String var1, String var2) {
               DatabaseError var3 = Repo.fromErrorCode(var1, var2);
               this.this$0.warnIfWriteFailed("Persisted write", this.val$write.getPath(), var3);
               this.this$0.ackWriteAndRerunTransactions(this.val$write.getWriteId(), this.val$write.getPath(), var3);
            }
         };
         if (var2 >= var10.getWriteId()) {
            throw new IllegalStateException("Write ids were not in order.");
         }

         var2 = var10.getWriteId();
         this.nextWriteId = var10.getWriteId() + 1L;
         if (var10.isOverwrite()) {
            if (this.operationLogger.logsDebug()) {
               LogWrapper var8 = this.operationLogger;
               StringBuilder var7 = new StringBuilder();
               var7.append("Restoring overwrite with id ");
               var7.append(var10.getWriteId());
               var8.debug(var7.toString());
            }

            this.connection.put(var10.getPath().asList(), var10.getOverwrite().getValue(true), var6);
            Node var11 = ServerValues.resolveDeferredValueSnapshot(var10.getOverwrite(), this.serverSyncTree, var10.getPath(), var9);
            this.serverSyncTree.applyUserOverwrite(var10.getPath(), var10.getOverwrite(), var11, var10.getWriteId(), true, false);
         } else {
            if (this.operationLogger.logsDebug()) {
               LogWrapper var14 = this.operationLogger;
               StringBuilder var13 = new StringBuilder();
               var13.append("Restoring merge with id ");
               var13.append(var10.getWriteId());
               var14.debug(var13.toString());
            }

            this.connection.merge(var10.getPath().asList(), var10.getMerge().getValue(true), var6);
            CompoundWrite var12 = ServerValues.resolveDeferredValueMerge(var10.getMerge(), this.serverSyncTree, var10.getPath(), var9);
            this.serverSyncTree.applyUserMerge(var10.getPath(), var10.getMerge(), var12, var10.getWriteId(), false);
         }
      }
   }

   private void runOnDisconnectEvents() {
      Map var2 = ServerValues.generateServerValues(this.serverClock);
      ArrayList var1 = new ArrayList();
      this.onDisconnect
         .forEachTree(
            Path.getEmptyPath(),
            new SparseSnapshotTree.SparseSnapshotTreeVisitor(this, var2, var1) {
               final Repo this$0;
               final List val$events;
               final Map val$serverValues;

               {
                  this.this$0 = var1;
                  this.val$serverValues = var2;
                  this.val$events = var3;
               }

               @Override
               public void visitTree(Path var1, Node var2) {
                  var2 = ServerValues.resolveDeferredValueSnapshot(
                     var2, this.this$0.serverSyncTree.calcCompleteEventCache(var1, new ArrayList<>()), this.val$serverValues
                  );
                  this.val$events.addAll(this.this$0.serverSyncTree.applyServerOverwrite(var1, var2));
                  var1 = this.this$0.abortTransactions(var1, -9);
                  this.this$0.rerunTransactions(var1);
               }
            }
         );
      this.onDisconnect = new SparseSnapshotTree();
      this.postEvents(var1);
   }

   private void sendAllReadyTransactions() {
      Tree var1 = this.transactionQueueTree;
      this.pruneCompletedTransactions(var1);
      this.sendReadyTransactions(var1);
   }

   private void sendReadyTransactions(Tree<List<Repo.TransactionData>> var1) {
      if ((List)var1.getValue() != null) {
         List var5 = this.buildTransactionQueue(var1);
         boolean var2;
         if (var5.size() > 0) {
            var2 = true;
         } else {
            var2 = false;
         }

         Utilities.hardAssert(var2);
         Boolean var4 = true;
         Iterator var6 = var5.iterator();

         Boolean var3;
         while (true) {
            var3 = var4;
            if (!var6.hasNext()) {
               break;
            }

            if (((Repo.TransactionData)var6.next()).status != Repo.TransactionStatus.RUN) {
               var3 = false;
               break;
            }
         }

         if (var3) {
            this.sendTransactionQueue(var5, var1.getPath());
         }
      } else if (var1.hasChildren()) {
         var1.forEachChild(new Tree.TreeVisitor<List<Repo.TransactionData>>(this) {
            final Repo this$0;

            {
               this.this$0 = var1;
            }

            @Override
            public void visitTree(Tree<List<Repo.TransactionData>> var1) {
               this.this$0.sendReadyTransactions(var1);
            }
         });
      }
   }

   private void sendTransactionQueue(List<Repo.TransactionData> var1, Path var2) {
      ArrayList var5 = new ArrayList();
      Iterator var6 = var1.iterator();

      while (var6.hasNext()) {
         var5.add(((Repo.TransactionData)var6.next()).currentWriteId);
      }

      Node var10 = this.getLatestState(var2, var5);
      String var9;
      if (!this.hijackHash) {
         var9 = var10.getHash();
      } else {
         var9 = "badhash";
      }

      Iterator var7 = var1.iterator();

      while (true) {
         boolean var4 = var7.hasNext();
         boolean var3 = true;
         if (!var4) {
            var6 = (Iterator)var10.getValue(true);
            this.connection
               .compareAndPut(
                  var2.asList(),
                  var6,
                  var9,
                  new RequestResultCallback(this, var2, var1, this) {
                     final Repo this$0;
                     final Path val$path;
                     final List val$queue;
                     final Repo val$repo;

                     {
                        this.this$0 = var1;
                        this.val$path = var2;
                        this.val$queue = var3;
                        this.val$repo = var4;
                     }

                     @Override
                     public void onRequestResult(String var1, String var2) {
                        DatabaseError var10 = Repo.fromErrorCode(var1, var2);
                        this.this$0.warnIfWriteFailed("Transaction", this.val$path, var10);
                        ArrayList var7 = new ArrayList();
                        if (var10 == null) {
                           ArrayList var11 = new ArrayList();

                           for (Repo.TransactionData var4 : this.val$queue) {
                              var4.status = Repo.TransactionStatus.COMPLETED;
                              var7.addAll(this.this$0.serverSyncTree.ackUserWrite(var4.currentWriteId, false, false, this.this$0.serverClock));
                              Node var6 = var4.currentOutputSnapshotResolved;
                              var11.add(
                                 new Runnable(
                                    this,
                                    var4,
                                    InternalHelpers.createDataSnapshot(InternalHelpers.createReference(this.val$repo, var4.path), IndexedNode.from(var6))
                                 ) {
                                    final <unrepresentable> this$1;
                                    final DataSnapshot val$snap;
                                    final Repo.TransactionData val$txn;

                                    {
                                       this.this$1 = var1;
                                       this.val$txn = var2;
                                       this.val$snap = var3;
                                    }

                                    @Override
                                    public void run() {
                                       this.val$txn.handler.onComplete(null, true, this.val$snap);
                                    }
                                 }
                              );
                              Repo var15 = this.this$0;
                              var15.removeEventCallback(new ValueEventRegistration(var15, var4.outstandingListener, QuerySpec.defaultQueryAtPath(var4.path)));
                           }

                           Repo var13 = this.this$0;
                           var13.pruneCompletedTransactions(var13.transactionQueueTree.subTree(this.val$path));
                           this.this$0.sendAllReadyTransactions();
                           this.val$repo.postEvents(var7);

                           for (int var3 = 0; var3 < var11.size(); var3++) {
                              this.this$0.postEvent((Runnable)var11.get(var3));
                           }
                        } else {
                           if (var10.getCode() == -1) {
                              for (Repo.TransactionData var12 : this.val$queue) {
                                 if (var12.status == Repo.TransactionStatus.SENT_NEEDS_ABORT) {
                                    var12.status = Repo.TransactionStatus.NEEDS_ABORT;
                                 } else {
                                    var12.status = Repo.TransactionStatus.RUN;
                                 }
                              }
                           } else {
                              for (Repo.TransactionData var8 : this.val$queue) {
                                 var8.status = Repo.TransactionStatus.NEEDS_ABORT;
                                 var8.abortReason = var10;
                              }
                           }

                           this.this$0.rerunTransactions(this.val$path);
                        }
                     }
                  }
               );
            return;
         }

         Repo.TransactionData var8 = (Repo.TransactionData)var7.next();
         if (var8.status != Repo.TransactionStatus.RUN) {
            var3 = false;
         }

         Utilities.hardAssert(var3);
         var8.status = Repo.TransactionStatus.SENT;
         var8.retryCount++;
         var10 = var10.updateChild(Path.getRelative(var2, var8.path), var8.currentOutputSnapshotRaw);
      }
   }

   private void updateInfo(ChildKey var1, Object var2) {
      if (var1.equals(Constants.DOT_INFO_SERVERTIME_OFFSET)) {
         this.serverClock.setOffset((Long)var2);
      }

      Path var4 = new Path(Constants.DOT_INFO, var1);

      try {
         var2 = NodeUtilities.NodeFromJSON(var2);
         this.infoData.update(var4, var2);
         this.postEvents(this.infoSyncTree.applyServerOverwrite(var4, var2));
      } catch (DatabaseException var3) {
         this.operationLogger.error("Failed to parse info update", var3);
      }
   }

   private void warnIfWriteFailed(String var1, Path var2, DatabaseError var3) {
      if (var3 != null && var3.getCode() != -1 && var3.getCode() != -25) {
         LogWrapper var4 = this.operationLogger;
         StringBuilder var5 = new StringBuilder();
         var5.append(var1);
         var5.append(" at ");
         var5.append(var2.toString());
         var5.append(" failed: ");
         var5.append(var3.toString());
         var4.warn(var5.toString());
      }
   }

   public void addEventCallback(EventRegistration var1) {
      ChildKey var2 = var1.getQuerySpec().getPath().getFront();
      List var3;
      if (var2 != null && var2.equals(Constants.DOT_INFO)) {
         var3 = this.infoSyncTree.addEventRegistration(var1);
      } else {
         var3 = this.serverSyncTree.addEventRegistration(var1);
      }

      this.postEvents(var3);
   }

   void callOnComplete(DatabaseReference.CompletionListener var1, DatabaseError var2, Path var3) {
      if (var1 != null) {
         ChildKey var4 = var3.getBack();
         DatabaseReference var5;
         if (var4 != null && var4.isPriorityChildName()) {
            var5 = InternalHelpers.createReference(this, var3.getParent());
         } else {
            var5 = InternalHelpers.createReference(this, var3);
         }

         this.postEvent(new Runnable(this, var1, var2, var5) {
            final Repo this$0;
            final DatabaseError val$error;
            final DatabaseReference.CompletionListener val$onComplete;
            final DatabaseReference val$ref;

            {
               this.this$0 = var1;
               this.val$onComplete = var2;
               this.val$error = var3;
               this.val$ref = var4;
            }

            @Override
            public void run() {
               this.val$onComplete.onComplete(this.val$error, this.val$ref);
            }
         });
      }
   }

   PersistentConnection getConnection() {
      return this.connection;
   }

   public FirebaseDatabase getDatabase() {
      return this.database;
   }

   SyncTree getInfoSyncTree() {
      return this.infoSyncTree;
   }

   public RepoInfo getRepoInfo() {
      return this.repoInfo;
   }

   SyncTree getServerSyncTree() {
      return this.serverSyncTree;
   }

   public long getServerTime() {
      return this.serverClock.millis();
   }

   public Task<DataSnapshot> getValue(Query var1) {
      TaskCompletionSource var2 = new TaskCompletionSource();
      this.scheduleNow(
         new Runnable(this, var1, var2) {
            final Repo this$0;
            final Query val$query;
            final TaskCompletionSource val$source;

            {
               this.this$0 = var1;
               this.val$query = var2;
               this.val$source = var3;
            }

            @Override
            public void run() {
               Node var1 = this.this$0.serverSyncTree.getServerValue(this.val$query.getSpec());
               if (var1 != null) {
                  this.val$source.setResult(InternalHelpers.createDataSnapshot(this.val$query.getRef(), IndexedNode.from(var1)));
               } else {
                  this.this$0.serverSyncTree.setQueryActive(this.val$query.getSpec());
                  DataSnapshot var2 = this.this$0.serverSyncTree.persistenceServerCache(this.val$query);
                  if (var2.exists()) {
                     this.this$0.scheduleDelayed(new Repo$9$$ExternalSyntheticLambda1(this.val$source, var2), 3000L);
                  }

                  this.this$0
                     .connection
                     .get(this.val$query.getPath().asList(), this.val$query.getSpec().getParams().getWireProtocolParams())
                     .addOnCompleteListener(
                        ((DefaultRunLoop)this.this$0.ctx.getRunLoop()).getExecutorService(),
                        new Repo$9$$ExternalSyntheticLambda0(this, this.val$source, var2, this.val$query)
                     );
               }
            }
         }
      );
      return var2.getTask();
   }

   boolean hasListeners() {
      boolean var1;
      if (this.infoSyncTree.isEmpty() && this.serverSyncTree.isEmpty()) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   void interrupt() {
      this.connection.interrupt("repo_interrupt");
   }

   public void keepSynced(QuerySpec var1, boolean var2) {
      boolean var3;
      if (!var1.getPath().isEmpty() && var1.getPath().getFront().equals(Constants.DOT_INFO)) {
         var3 = false;
      } else {
         var3 = true;
      }

      Utilities.hardAssert(var3);
      this.serverSyncTree.keepSynced(var1, var2);
   }

   @Override
   public void onConnect() {
      this.onServerInfoUpdate(Constants.DOT_INFO_CONNECTED, true);
   }

   @Override
   public void onConnectionStatus(boolean var1) {
      this.onServerInfoUpdate(Constants.DOT_INFO_AUTHENTICATED, var1);
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   @Override
   public void onDataUpdate(List<String> var1, Object var2, boolean var3, Long var4) {
      Path var5 = new Path(var1);
      if (this.operationLogger.logsDebug()) {
         LogWrapper var6 = this.operationLogger;
         StringBuilder var20 = new StringBuilder();
         var20.append("onDataUpdate: ");
         var20.append(var5);
         var6.debug(var20.toString());
      }

      if (this.dataLogger.logsDebug()) {
         LogWrapper var21 = this.operationLogger;
         StringBuilder var32 = new StringBuilder();
         var32.append("onDataUpdate: ");
         var32.append(var5);
         var32.append(" ");
         var32.append(var2);
         var21.debug(var32.toString());
      }

      DatabaseException var10000;
      label118: {
         this.dataUpdateCount++;
         if (var4 != null) {
            try {
               var25 = new Tag(var4);
            } catch (DatabaseException var17) {
               var10000 = var17;
               boolean var39 = false;
               break label118;
            }

            if (!var3) {
               try {
                  var2 = NodeUtilities.NodeFromJSON(var2);
                  var1 = this.serverSyncTree.applyTaggedQueryOverwrite(var5, var2, var25);
               } catch (DatabaseException var14) {
                  var10000 = var14;
                  boolean var43 = false;
                  break label118;
               }
            } else {
               Iterator var8;
               try {
                  var31 = new HashMap();
                  var8 = ((Map)var2).entrySet().iterator();
               } catch (DatabaseException var16) {
                  var10000 = var16;
                  boolean var40 = false;
                  break label118;
               }

               while (true) {
                  try {
                     if (var8.hasNext()) {
                        Entry var34 = (Entry)var8.next();
                        var2 = NodeUtilities.NodeFromJSON(var34.getValue());
                        Path var35 = new Path((String)var34.getKey());
                        var31.put(var35, var2);
                        continue;
                     }
                  } catch (DatabaseException var18) {
                     var10000 = var18;
                     boolean var41 = false;
                     break label118;
                  }

                  try {
                     var1 = this.serverSyncTree.applyTaggedQueryMerge(var5, var31, var25);
                     break;
                  } catch (DatabaseException var15) {
                     var10000 = var15;
                     boolean var42 = false;
                     break label118;
                  }
               }
            }
         } else if (!var3) {
            try {
               Node var24 = NodeUtilities.NodeFromJSON(var2);
               var1 = this.serverSyncTree.applyServerOverwrite(var5, var24);
            } catch (DatabaseException var11) {
               var10000 = var11;
               boolean var38 = false;
               break label118;
            }
         } else {
            try {
               var22 = new HashMap();
               var30 = ((Map)var2).entrySet().iterator();
            } catch (DatabaseException var13) {
               var10000 = var13;
               boolean var10001 = false;
               break label118;
            }

            while (true) {
               try {
                  if (!var30.hasNext()) {
                     break;
                  }

                  Entry var7 = (Entry)var30.next();
                  var2 = NodeUtilities.NodeFromJSON(var7.getValue());
                  Path var33 = new Path((String)var7.getKey());
                  var22.put(var33, var2);
               } catch (DatabaseException var19) {
                  var10000 = var19;
                  boolean var36 = false;
                  break label118;
               }
            }

            try {
               var1 = this.serverSyncTree.applyServerMerge(var5, var22);
            } catch (DatabaseException var12) {
               var10000 = var12;
               boolean var37 = false;
               break label118;
            }
         }

         try {
            if (var1.size() > 0) {
               this.rerunTransactions(var5);
            }
         } catch (DatabaseException var10) {
            var10000 = var10;
            boolean var44 = false;
            break label118;
         }

         try {
            this.postEvents(var1);
            return;
         } catch (DatabaseException var9) {
            var10000 = var9;
            boolean var45 = false;
         }
      }

      DatabaseException var26 = var10000;
      this.operationLogger.error("FIREBASE INTERNAL ERROR", var26);
   }

   @Override
   public void onDisconnect() {
      this.onServerInfoUpdate(Constants.DOT_INFO_CONNECTED, false);
      this.runOnDisconnectEvents();
   }

   public void onDisconnectCancel(Path var1, DatabaseReference.CompletionListener var2) {
      this.connection.onDisconnectCancel(var1.asList(), new RequestResultCallback(this, var1, var2) {
         final Repo this$0;
         final DatabaseReference.CompletionListener val$onComplete;
         final Path val$path;

         {
            this.this$0 = var1;
            this.val$path = var2;
            this.val$onComplete = var3;
         }

         @Override
         public void onRequestResult(String var1, String var2) {
            DatabaseError var3 = Repo.fromErrorCode(var1, var2);
            if (var3 == null) {
               this.this$0.onDisconnect.forget(this.val$path);
            }

            this.this$0.callOnComplete(this.val$onComplete, var3, this.val$path);
         }
      });
   }

   public void onDisconnectSetValue(Path var1, Node var2, DatabaseReference.CompletionListener var3) {
      this.connection.onDisconnectPut(var1.asList(), var2.getValue(true), new RequestResultCallback(this, var1, var2, var3) {
         final Repo this$0;
         final Node val$newValue;
         final DatabaseReference.CompletionListener val$onComplete;
         final Path val$path;

         {
            this.this$0 = var1;
            this.val$path = var2;
            this.val$newValue = var3;
            this.val$onComplete = var4;
         }

         @Override
         public void onRequestResult(String var1, String var2) {
            DatabaseError var3 = Repo.fromErrorCode(var1, var2);
            this.this$0.warnIfWriteFailed("onDisconnect().setValue", this.val$path, var3);
            if (var3 == null) {
               this.this$0.onDisconnect.remember(this.val$path, this.val$newValue);
            }

            this.this$0.callOnComplete(this.val$onComplete, var3, this.val$path);
         }
      });
   }

   public void onDisconnectUpdate(Path var1, Map<Path, Node> var2, DatabaseReference.CompletionListener var3, Map<String, Object> var4) {
      this.connection.onDisconnectMerge(var1.asList(), var4, new RequestResultCallback(this, var1, var2, var3) {
         final Repo this$0;
         final DatabaseReference.CompletionListener val$listener;
         final Map val$newChildren;
         final Path val$path;

         {
            this.this$0 = var1;
            this.val$path = var2;
            this.val$newChildren = var3;
            this.val$listener = var4;
         }

         @Override
         public void onRequestResult(String var1, String var2) {
            DatabaseError var5 = Repo.fromErrorCode(var1, var2);
            this.this$0.warnIfWriteFailed("onDisconnect().updateChildren", this.val$path, var5);
            if (var5 == null) {
               for (Entry var4 : this.val$newChildren.entrySet()) {
                  this.this$0.onDisconnect.remember(this.val$path.child((Path)var4.getKey()), (Node)var4.getValue());
               }
            }

            this.this$0.callOnComplete(this.val$listener, var5, this.val$path);
         }
      });
   }

   @Override
   public void onRangeMergeUpdate(List<String> var1, List<RangeMerge> var2, Long var3) {
      Path var4 = new Path(var1);
      if (this.operationLogger.logsDebug()) {
         LogWrapper var5 = this.operationLogger;
         StringBuilder var6 = new StringBuilder();
         var6.append("onRangeMergeUpdate: ");
         var6.append(var4);
         var5.debug(var6.toString());
      }

      if (this.dataLogger.logsDebug()) {
         LogWrapper var11 = this.operationLogger;
         StringBuilder var7 = new StringBuilder();
         var7.append("onRangeMergeUpdate: ");
         var7.append(var4);
         var7.append(" ");
         var7.append(var2);
         var11.debug(var7.toString());
      }

      this.dataUpdateCount++;
      ArrayList var8 = new ArrayList(var2.size());
      Iterator var10 = var2.iterator();

      while (var10.hasNext()) {
         var8.add(new com.google.firebase.database.snapshot.RangeMerge((RangeMerge)var10.next()));
      }

      if (var3 != null) {
         var1 = this.serverSyncTree.applyTaggedRangeMerges(var4, var8, new Tag(var3));
      } else {
         var1 = this.serverSyncTree.applyServerRangeMerges(var4, var8);
      }

      if (var1.size() > 0) {
         this.rerunTransactions(var4);
      }

      this.postEvents(var1);
   }

   public void onServerInfoUpdate(ChildKey var1, Object var2) {
      this.updateInfo(var1, var2);
   }

   @Override
   public void onServerInfoUpdate(Map<String, Object> var1) {
      for (Entry var2 : var1.entrySet()) {
         this.updateInfo(ChildKey.fromString((String)var2.getKey()), var2.getValue());
      }
   }

   public void postEvent(Runnable var1) {
      this.ctx.requireStarted();
      this.ctx.getEventTarget().postEvent(var1);
   }

   public void purgeOutstandingWrites() {
      if (this.operationLogger.logsDebug()) {
         this.operationLogger.debug("Purging writes");
      }

      this.postEvents(this.serverSyncTree.removeAllWrites());
      this.abortTransactions(Path.getEmptyPath(), -25);
      this.connection.purgeOutstandingWrites();
   }

   public void removeEventCallback(EventRegistration var1) {
      List var2;
      if (Constants.DOT_INFO.equals(var1.getQuerySpec().getPath().getFront())) {
         var2 = this.infoSyncTree.removeEventRegistration(var1);
      } else {
         var2 = this.serverSyncTree.removeEventRegistration(var1);
      }

      this.postEvents(var2);
   }

   void resume() {
      this.connection.resume("repo_interrupt");
   }

   public void scheduleDelayed(Runnable var1, long var2) {
      this.ctx.requireStarted();
      this.ctx.getRunLoop().schedule(var1, var2);
   }

   public void scheduleNow(Runnable var1) {
      this.ctx.requireStarted();
      this.ctx.getRunLoop().scheduleNow(var1);
   }

   public void setHijackHash(boolean var1) {
      this.hijackHash = var1;
   }

   public void setValue(Path var1, Node var2, DatabaseReference.CompletionListener var3) {
      if (this.operationLogger.logsDebug()) {
         LogWrapper var7 = this.operationLogger;
         StringBuilder var6 = new StringBuilder();
         var6.append("set: ");
         var6.append(var1);
         var7.debug(var6.toString());
      }

      if (this.dataLogger.logsDebug()) {
         LogWrapper var11 = this.dataLogger;
         StringBuilder var8 = new StringBuilder();
         var8.append("set: ");
         var8.append(var1);
         var8.append(" ");
         var8.append(var2);
         var11.debug(var8.toString());
      }

      Map var9 = ServerValues.generateServerValues(this.serverClock);
      Node var10 = ServerValues.resolveDeferredValueSnapshot(var2, this.serverSyncTree.calcCompleteEventCache(var1, new ArrayList<>()), var9);
      long var4 = this.getNextWriteId();
      this.postEvents(this.serverSyncTree.applyUserOverwrite(var1, var2, var10, var4, true, true));
      this.connection.put(var1.asList(), var2.getValue(true), new RequestResultCallback(this, var1, var4, var3) {
         final Repo this$0;
         final DatabaseReference.CompletionListener val$onComplete;
         final Path val$path;
         final long val$writeId;

         {
            this.this$0 = var1;
            this.val$path = var2;
            this.val$writeId = var3;
            this.val$onComplete = var5;
         }

         @Override
         public void onRequestResult(String var1, String var2) {
            DatabaseError var3 = Repo.fromErrorCode(var1, var2);
            this.this$0.warnIfWriteFailed("setValue", this.val$path, var3);
            this.this$0.ackWriteAndRerunTransactions(this.val$writeId, this.val$path, var3);
            this.this$0.callOnComplete(this.val$onComplete, var3, this.val$path);
         }
      });
      this.rerunTransactions(this.abortTransactions(var1, -9));
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void startTransaction(Path var1, Transaction.Handler var2, boolean var3) {
      if (this.operationLogger.logsDebug()) {
         LogWrapper var5 = this.operationLogger;
         StringBuilder var4 = new StringBuilder();
         var4.append("transaction: ");
         var4.append(var1);
         var5.debug(var4.toString());
      }

      if (this.dataLogger.logsDebug()) {
         LogWrapper var16 = this.operationLogger;
         StringBuilder var24 = new StringBuilder();
         var24.append("transaction: ");
         var24.append(var1);
         var16.debug(var24.toString());
      }

      if (this.ctx.isPersistenceEnabled() && !this.loggedTransactionPersistenceWarning) {
         this.loggedTransactionPersistenceWarning = true;
         this.transactionLogger
            .info(
               "runTransaction() usage detected while persistence is enabled. Please be aware that transactions *will not* be persisted across database restarts.  See https://www.firebase.com/docs/android/guide/offline-capabilities.html#section-handling-transactions-offline for more details."
            );
      }

      DatabaseReference var7 = InternalHelpers.createReference(this, var1);
      ValueEventListener var17 = new ValueEventListener(this) {
         final Repo this$0;

         {
            this.this$0 = var1;
         }

         @Override
         public void onCancelled(DatabaseError var1) {
         }

         @Override
         public void onDataChange(DataSnapshot var1) {
         }
      };
      this.addEventCallback(new ValueEventRegistration(this, var17, var7.getSpec()));
      Repo.TransactionData var6 = new Repo.TransactionData(var1, var2, var17, Repo.TransactionStatus.INITIALIZING, var3, this.nextTransactionOrder());
      Node var18 = this.getLatestState(var1);
      var6.currentInputSnapshot = var18;
      MutableData var19 = InternalHelpers.createMutableData(var18);

      DatabaseError var25;
      label99: {
         Throwable var10000;
         label108: {
            try {
               var20 = var2.doTransaction(var19);
            } catch (Throwable var13) {
               var10000 = var13;
               boolean var10001 = false;
               break label108;
            }

            if (var20 != null) {
               var25 = null;
               break label99;
            }

            label92:
            try {
               NullPointerException var22 = new NullPointerException("Transaction returned null as result");
               throw var22;
            } catch (Throwable var12) {
               var10000 = var12;
               boolean var29 = false;
               break label92;
            }
         }

         Throwable var21 = var10000;
         this.operationLogger.error("Caught Throwable.", var21);
         var25 = DatabaseError.fromException(var21);
         var20 = Transaction.abort();
      }

      if (!var20.isSuccess()) {
         var6.currentOutputSnapshotRaw = null;
         var6.currentOutputSnapshotResolved = null;
         this.postEvent(new Runnable(this, var2, var25, InternalHelpers.createDataSnapshot(var7, IndexedNode.from(var6.currentInputSnapshot))) {
            final Repo this$0;
            final Transaction.Handler val$handler;
            final DatabaseError val$innerClassError;
            final DataSnapshot val$snap;

            {
               this.this$0 = var1;
               this.val$handler = var2;
               this.val$innerClassError = var3;
               this.val$snap = var4;
            }

            @Override
            public void run() {
               this.val$handler.onComplete(this.val$innerClassError, false, this.val$snap);
            }
         });
      } else {
         var6.status = Repo.TransactionStatus.RUN;
         Tree var28 = this.transactionQueueTree.subTree(var1);
         List var26 = (List)var28.getValue();
         Object var14 = var26;
         if (var26 == null) {
            var14 = new ArrayList();
         }

         var14.add(var6);
         var28.setValue(var14);
         Map var27 = ServerValues.generateServerValues(this.serverClock);
         Node var15 = var20.getNode();
         Node var23 = ServerValues.resolveDeferredValueSnapshot(var15, var6.currentInputSnapshot, var27);
         var6.currentOutputSnapshotRaw = var15;
         var6.currentOutputSnapshotResolved = var23;
         var6.currentWriteId = this.getNextWriteId();
         this.postEvents(this.serverSyncTree.applyUserOverwrite(var1, var15, var23, var6.currentWriteId, var3, false));
         this.sendAllReadyTransactions();
      }
   }

   @Override
   public String toString() {
      return this.repoInfo.toString();
   }

   public void updateChildren(Path var1, CompoundWrite var2, DatabaseReference.CompletionListener var3, Map<String, Object> var4) {
      if (this.operationLogger.logsDebug()) {
         LogWrapper var7 = this.operationLogger;
         StringBuilder var8 = new StringBuilder();
         var8.append("update: ");
         var8.append(var1);
         var7.debug(var8.toString());
      }

      if (this.dataLogger.logsDebug()) {
         LogWrapper var13 = this.dataLogger;
         StringBuilder var10 = new StringBuilder();
         var10.append("update: ");
         var10.append(var1);
         var10.append(" ");
         var10.append(var4);
         var13.debug(var10.toString());
      }

      if (var2.isEmpty()) {
         if (this.operationLogger.logsDebug()) {
            this.operationLogger.debug("update called with no changes. No-op");
         }

         this.callOnComplete(var3, null, var1);
      } else {
         Map var11 = ServerValues.generateServerValues(this.serverClock);
         CompoundWrite var12 = ServerValues.resolveDeferredValueMerge(var2, this.serverSyncTree, var1, var11);
         long var5 = this.getNextWriteId();
         this.postEvents(this.serverSyncTree.applyUserMerge(var1, var2, var12, var5, true));
         this.connection.merge(var1.asList(), var4, new RequestResultCallback(this, var1, var5, var3) {
            final Repo this$0;
            final DatabaseReference.CompletionListener val$onComplete;
            final Path val$path;
            final long val$writeId;

            {
               this.this$0 = var1;
               this.val$path = var2;
               this.val$writeId = var3;
               this.val$onComplete = var5;
            }

            @Override
            public void onRequestResult(String var1, String var2) {
               DatabaseError var3 = Repo.fromErrorCode(var1, var2);
               this.this$0.warnIfWriteFailed("updateChildren", this.val$path, var3);
               this.this$0.ackWriteAndRerunTransactions(this.val$writeId, this.val$path, var3);
               this.this$0.callOnComplete(this.val$onComplete, var3, this.val$path);
            }
         });
         Iterator var9 = var2.iterator();

         while (var9.hasNext()) {
            this.rerunTransactions(this.abortTransactions(var1.child((Path)((Entry)var9.next()).getKey()), -9));
         }
      }
   }

   private static class TransactionData implements Comparable<Repo.TransactionData> {
      private DatabaseError abortReason;
      private boolean applyLocally;
      private Node currentInputSnapshot;
      private Node currentOutputSnapshotRaw;
      private Node currentOutputSnapshotResolved;
      private long currentWriteId;
      private Transaction.Handler handler;
      private long order;
      private ValueEventListener outstandingListener;
      private Path path;
      private int retryCount;
      private Repo.TransactionStatus status;

      private TransactionData(Path var1, Transaction.Handler var2, ValueEventListener var3, Repo.TransactionStatus var4, boolean var5, long var6) {
         this.path = var1;
         this.handler = var2;
         this.outstandingListener = var3;
         this.status = var4;
         this.retryCount = 0;
         this.applyLocally = var5;
         this.order = var6;
         this.abortReason = null;
         this.currentInputSnapshot = null;
         this.currentOutputSnapshotRaw = null;
         this.currentOutputSnapshotResolved = null;
      }

      public int compareTo(Repo.TransactionData var1) {
         long var4 = this.order;
         long var2 = var1.order;
         if (var4 < var2) {
            return -1;
         } else {
            return var4 == var2 ? 0 : 1;
         }
      }
   }

   private static enum TransactionStatus {
      COMPLETED,
      INITIALIZING,
      NEEDS_ABORT,
      RUN,
      SENT,
      SENT_NEEDS_ABORT;
      private static final Repo.TransactionStatus[] $VALUES;

      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         Repo.TransactionStatus var0 = new Repo.TransactionStatus();
         INITIALIZING = var0;
         Repo.TransactionStatus var3 = new Repo.TransactionStatus();
         RUN = var3;
         Repo.TransactionStatus var5 = new Repo.TransactionStatus();
         SENT = var5;
         Repo.TransactionStatus var1 = new Repo.TransactionStatus();
         COMPLETED = var1;
         Repo.TransactionStatus var4 = new Repo.TransactionStatus();
         SENT_NEEDS_ABORT = var4;
         Repo.TransactionStatus var2 = new Repo.TransactionStatus();
         NEEDS_ABORT = var2;
         $VALUES = new Repo.TransactionStatus[]{var0, var3, var5, var1, var4, var2};
      }
   }
}
