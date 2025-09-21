package com.google.firebase.database.core.view;

import com.google.firebase.database.core.CompoundWrite;
import com.google.firebase.database.core.Path;
import com.google.firebase.database.core.WriteTreeRef;
import com.google.firebase.database.core.operation.AckUserWrite;
import com.google.firebase.database.core.operation.Merge;
import com.google.firebase.database.core.operation.Operation;
import com.google.firebase.database.core.operation.Overwrite;
import com.google.firebase.database.core.utilities.ImmutableTree;
import com.google.firebase.database.core.utilities.Utilities;
import com.google.firebase.database.core.view.filter.ChildChangeAccumulator;
import com.google.firebase.database.core.view.filter.NodeFilter;
import com.google.firebase.database.snapshot.ChildKey;
import com.google.firebase.database.snapshot.ChildrenNode;
import com.google.firebase.database.snapshot.EmptyNode;
import com.google.firebase.database.snapshot.Index;
import com.google.firebase.database.snapshot.IndexedNode;
import com.google.firebase.database.snapshot.KeyIndex;
import com.google.firebase.database.snapshot.NamedNode;
import com.google.firebase.database.snapshot.Node;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;

public class ViewProcessor {
   private static NodeFilter.CompleteChildSource NO_COMPLETE_SOURCE = new NodeFilter.CompleteChildSource() {
      @Override
      public NamedNode getChildAfterChild(Index var1, NamedNode var2, boolean var3) {
         return null;
      }

      @Override
      public Node getCompleteChild(ChildKey var1) {
         return null;
      }
   };
   private final NodeFilter filter;

   public ViewProcessor(NodeFilter var1) {
      this.filter = var1;
   }

   private ViewCache ackUserWrite(ViewCache var1, Path var2, ImmutableTree<Boolean> var3, WriteTreeRef var4, Node var5, ChildChangeAccumulator var6) {
      if (var4.shadowingWrite(var2) != null) {
         return var1;
      } else {
         boolean var7 = var1.getServerCache().isFiltered();
         CacheNode var9 = var1.getServerCache();
         if (var3.getValue() == null) {
            CompoundWrite var15 = CompoundWrite.emptyWrite();
            Iterator var10 = var3.iterator();
            CompoundWrite var14 = var15;

            while (var10.hasNext()) {
               Path var11 = (Path)((Entry)var10.next()).getKey();
               Path var16 = var2.child(var11);
               if (var9.isCompleteForPath(var16)) {
                  var14 = var14.addWrite(var11, var9.getNode().getChild(var16));
               }
            }

            return this.applyServerMerge(var1, var2, var14, var4, var5, var7, var6);
         } else if ((!var2.isEmpty() || !var9.isFullyInitialized()) && !var9.isCompleteForPath(var2)) {
            ViewCache var12 = var1;
            if (var2.isEmpty()) {
               CompoundWrite var13 = CompoundWrite.emptyWrite();

               for (NamedNode var17 : var9.getNode()) {
                  var13 = var13.addWrite(var17.getName(), var17.getNode());
               }

               var12 = this.applyServerMerge(var1, var2, var13, var4, var5, var7, var6);
            }

            return var12;
         } else {
            return this.applyServerOverwrite(var1, var2, var9.getNode().getChild(var2), var4, var5, var7, var6);
         }
      }
   }

   private ViewCache applyServerMerge(ViewCache var1, Path var2, CompoundWrite var3, WriteTreeRef var4, Node var5, boolean var6, ChildChangeAccumulator var7) {
      if (var1.getServerCache().getNode().isEmpty() && !var1.getServerCache().isFullyInitialized()) {
         return var1;
      } else {
         boolean var9;
         if (var3.rootWrite() == null) {
            var9 = true;
         } else {
            var9 = false;
         }

         Utilities.hardAssert(var9, "Can't have a merge that is an overwrite");
         CompoundWrite var15;
         if (var2.isEmpty()) {
            var15 = var3;
         } else {
            var15 = CompoundWrite.emptyWrite().addWrites(var2, var3);
         }

         Node var17 = var1.getServerCache().getNode();
         Map var11 = var15.childCompoundWrites();
         Iterator var10 = var11.entrySet().iterator();
         ViewCache var16 = var1;

         while (var10.hasNext()) {
            Entry var14 = (Entry)var10.next();
            ChildKey var12 = (ChildKey)var14.getKey();
            if (var17.hasChild(var12)) {
               Node var13 = var17.getImmediateChild(var12);
               var13 = ((CompoundWrite)var14.getValue()).apply(var13);
               var16 = this.applyServerOverwrite(var16, new Path(var12), var13, var4, var5, var6, var7);
            }
         }

         for (Entry var20 : var11.entrySet()) {
            ChildKey var19 = (ChildKey)var20.getKey();
            CompoundWrite var23 = (CompoundWrite)var20.getValue();
            boolean var8;
            if (!var1.getServerCache().isCompleteForChild(var19) && var23.rootWrite() == null) {
               var8 = true;
            } else {
               var8 = false;
            }

            if (!var17.hasChild(var19) && !var8) {
               Node var24 = var17.getImmediateChild(var19);
               Node var21 = ((CompoundWrite)var20.getValue()).apply(var24);
               var16 = this.applyServerOverwrite(var16, new Path(var19), var21, var4, var5, var6, var7);
            }
         }

         return var16;
      }
   }

   private ViewCache applyServerOverwrite(ViewCache var1, Path var2, Node var3, WriteTreeRef var4, Node var5, boolean var6, ChildChangeAccumulator var7) {
      CacheNode var10 = var1.getServerCache();
      NodeFilter var9 = this.filter;
      if (!var6) {
         var9 = var9.getIndexedFilter();
      }

      var6 = var2.isEmpty();
      boolean var8 = true;
      IndexedNode var14;
      if (var6) {
         var14 = var9.updateFullNode(var10.getIndexedNode(), IndexedNode.from(var3, var9.getIndex()), null);
      } else if (var9.filtersNodes() && !var10.isFiltered()) {
         Utilities.hardAssert(var2.isEmpty() ^ true, "An empty path should have been caught in the other branch");
         ChildKey var20 = var2.getFront();
         Path var21 = var2.popFront();
         var3 = var10.getNode().getImmediateChild(var20).updateChild(var21, var3);
         IndexedNode var17 = var10.getIndexedNode().updateChild(var20, var3);
         var14 = var9.updateFullNode(var10.getIndexedNode(), var17, null);
      } else {
         ChildKey var12 = var2.getFront();
         if (!var10.isCompleteForPath(var2) && var2.size() > 1) {
            return var1;
         }

         Path var11 = var2.popFront();
         var3 = var10.getNode().getImmediateChild(var12).updateChild(var11, var3);
         if (var12.isPriorityChildName()) {
            var14 = var9.updatePriority(var10.getIndexedNode(), var3);
         } else {
            var14 = var9.updateChild(var10.getIndexedNode(), var12, var3, var11, NO_COMPLETE_SOURCE, null);
         }
      }

      var6 = var8;
      if (!var10.isFullyInitialized()) {
         if (var2.isEmpty()) {
            var6 = var8;
         } else {
            var6 = false;
         }
      }

      var1 = var1.updateServerSnap(var14, var6, var9.filtersNodes());
      return this.generateEventCacheAfterServerEvent(var1, var2, var4, new ViewProcessor.WriteTreeCompleteChildSource(var4, var1, var5), var7);
   }

   private ViewCache applyUserMerge(ViewCache var1, Path var2, CompoundWrite var3, WriteTreeRef var4, Node var5, ChildChangeAccumulator var6) {
      boolean var7;
      if (var3.rootWrite() == null) {
         var7 = true;
      } else {
         var7 = false;
      }

      Utilities.hardAssert(var7, "Can't have a merge that is an overwrite");
      Iterator var9 = var3.iterator();
      ViewCache var8 = var1;

      while (var9.hasNext()) {
         Entry var11 = (Entry)var9.next();
         Path var10 = var2.child((Path)var11.getKey());
         if (cacheHasChild(var1, var10.getFront())) {
            var8 = this.applyUserOverwrite(var8, var10, (Node)var11.getValue(), var4, var5, var6);
         }
      }

      var9 = var3.iterator();
      ViewCache var12 = var8;

      while (var9.hasNext()) {
         Entry var15 = (Entry)var9.next();
         Path var13 = var2.child((Path)var15.getKey());
         if (!cacheHasChild(var1, var13.getFront())) {
            var12 = this.applyUserOverwrite(var12, var13, (Node)var15.getValue(), var4, var5, var6);
         }
      }

      return var12;
   }

   private ViewCache applyUserOverwrite(ViewCache var1, Path var2, Node var3, WriteTreeRef var4, Node var5, ChildChangeAccumulator var6) {
      CacheNode var7 = var1.getEventCache();
      ViewProcessor.WriteTreeCompleteChildSource var14 = new ViewProcessor.WriteTreeCompleteChildSource(var4, var1, var5);
      ViewCache var11;
      if (var2.isEmpty()) {
         IndexedNode var10 = IndexedNode.from((Node)var3, this.filter.getIndex());
         var11 = var1.updateEventSnap(this.filter.updateFullNode(var1.getEventCache().getIndexedNode(), var10, var6), true, this.filter.filtersNodes());
      } else {
         ChildKey var13 = var2.getFront();
         if (var13.isPriorityChildName()) {
            var11 = var1.updateEventSnap(
               this.filter.updatePriority(var1.getEventCache().getIndexedNode(), (Node)var3), var7.isFullyInitialized(), var7.isFiltered()
            );
         } else {
            Path var9 = var2.popFront();
            Node var8 = var7.getNode().getImmediateChild(var13);
            if (!var9.isEmpty()) {
               Node var12 = var14.getCompleteChild(var13);
               if (var12 != null) {
                  if (var9.getBack().isPriorityChildName() && var12.getChild(var9.getParent()).isEmpty()) {
                     var3 = var12;
                  } else {
                     var3 = var12.updateChild(var9, (Node)var3);
                  }
               } else {
                  var3 = EmptyNode.Empty();
               }
            }

            var11 = var1;
            if (!var8.equals(var3)) {
               var11 = var1.updateEventSnap(
                  this.filter.updateChild(var7.getIndexedNode(), var13, (Node)var3, var9, var14, var6), var7.isFullyInitialized(), this.filter.filtersNodes()
               );
            }
         }
      }

      return var11;
   }

   private static boolean cacheHasChild(ViewCache var0, ChildKey var1) {
      return var0.getEventCache().isCompleteForChild(var1);
   }

   private ViewCache generateEventCacheAfterServerEvent(
      ViewCache var1, Path var2, WriteTreeRef var3, NodeFilter.CompleteChildSource var4, ChildChangeAccumulator var5
   ) {
      CacheNode var8 = var1.getEventCache();
      if (var3.shadowingWrite(var2) != null) {
         return var1;
      } else {
         boolean var6 = var2.isEmpty();
         boolean var7 = false;
         IndexedNode var14;
         if (var6) {
            Utilities.hardAssert(var1.getServerCache().isFullyInitialized(), "If change path is empty, we must have complete server data");
            Node var12;
            if (var1.getServerCache().isFiltered()) {
               Object var18 = var1.getCompleteServerSnap();
               if (!(var18 instanceof ChildrenNode)) {
                  var18 = EmptyNode.Empty();
               }

               var12 = var3.calcCompleteEventChildren((Node)var18);
            } else {
               var12 = var3.calcCompleteEventCache(var1.getCompleteServerSnap());
            }

            IndexedNode var13 = IndexedNode.from(var12, this.filter.getIndex());
            var14 = this.filter.updateFullNode(var1.getEventCache().getIndexedNode(), var13, var5);
         } else {
            ChildKey var10 = var2.getFront();
            if (var10.isPriorityChildName()) {
               if (var2.size() == 1) {
                  var6 = true;
               } else {
                  var6 = false;
               }

               Utilities.hardAssert(var6, "Can't have a priority with additional path components");
               Node var15 = var3.calcEventCacheAfterServerOverwrite(var2, var8.getNode(), var1.getServerCache().getNode());
               if (var15 != null) {
                  var14 = this.filter.updatePriority(var8.getIndexedNode(), var15);
               } else {
                  var14 = var8.getIndexedNode();
               }
            } else {
               Path var9 = var2.popFront();
               Node var17;
               if (var8.isCompleteForChild(var10)) {
                  Node var11 = var1.getServerCache().getNode();
                  Node var16 = var3.calcEventCacheAfterServerOverwrite(var2, var8.getNode(), var11);
                  if (var16 != null) {
                     var17 = var8.getNode().getImmediateChild(var10).updateChild(var9, var16);
                  } else {
                     var17 = var8.getNode().getImmediateChild(var10);
                  }
               } else {
                  var17 = var3.calcCompleteChild(var10, var1.getServerCache());
               }

               if (var17 != null) {
                  var14 = this.filter.updateChild(var8.getIndexedNode(), var10, var17, var9, var4, var5);
               } else {
                  var14 = var8.getIndexedNode();
               }
            }
         }

         if (!var8.isFullyInitialized() && !var2.isEmpty()) {
            return var1.updateEventSnap(var14, var7, this.filter.filtersNodes());
         } else {
            var6 = true;
            return var1.updateEventSnap(var14, var6, this.filter.filtersNodes());
         }
      }
   }

   private ViewCache listenComplete(ViewCache var1, Path var2, WriteTreeRef var3, Node var4, ChildChangeAccumulator var5) {
      CacheNode var8 = var1.getServerCache();
      IndexedNode var7 = var8.getIndexedNode();
      boolean var6;
      if (!var8.isFullyInitialized() && !var2.isEmpty()) {
         var6 = false;
      } else {
         var6 = true;
      }

      return this.generateEventCacheAfterServerEvent(var1.updateServerSnap(var7, var6, var8.isFiltered()), var2, var3, NO_COMPLETE_SOURCE, var5);
   }

   private void maybeAddValueEvent(ViewCache var1, ViewCache var2, List<Change> var3) {
      CacheNode var5 = var2.getEventCache();
      if (var5.isFullyInitialized()) {
         boolean var4;
         if (!var5.getNode().isLeafNode() && !var5.getNode().isEmpty()) {
            var4 = false;
         } else {
            var4 = true;
         }

         if (!var3.isEmpty()
            || !var1.getEventCache().isFullyInitialized()
            || var4 && !var5.getNode().equals(var1.getCompleteEventSnap())
            || !var5.getNode().getPriority().equals(var1.getCompleteEventSnap().getPriority())) {
            var3.add(Change.valueChange(var5.getIndexedNode()));
         }
      }
   }

   public ViewProcessor.ProcessorResult applyOperation(ViewCache var1, Operation var2, WriteTreeRef var3, Node var4) {
      ChildChangeAccumulator var7 = new ChildChangeAccumulator();
      int var5 = <unrepresentable>.$SwitchMap$com$google$firebase$database$core$operation$Operation$OperationType[var2.getType().ordinal()];
      ViewCache var9;
      if (var5 != 1) {
         if (var5 != 2) {
            if (var5 != 3) {
               if (var5 != 4) {
                  StringBuilder var8 = new StringBuilder();
                  var8.append("Unknown operation: ");
                  var8.append(var2.getType());
                  throw new AssertionError(var8.toString());
               }

               var9 = this.listenComplete(var1, var2.getPath(), var3, var4, var7);
            } else {
               AckUserWrite var10 = (AckUserWrite)var2;
               if (!var10.isRevert()) {
                  var9 = this.ackUserWrite(var1, var10.getPath(), var10.getAffectedTree(), var3, var4, var7);
               } else {
                  var9 = this.revertUserWrite(var1, var10.getPath(), var3, var4, var7);
               }
            }
         } else {
            Merge var11 = (Merge)var2;
            if (var11.getSource().isFromUser()) {
               var9 = this.applyUserMerge(var1, var11.getPath(), var11.getChildren(), var3, var4, var7);
            } else {
               Utilities.hardAssert(var11.getSource().isFromServer());
               boolean var6;
               if (!var11.getSource().isTagged() && !var1.getServerCache().isFiltered()) {
                  var6 = false;
               } else {
                  var6 = true;
               }

               var9 = this.applyServerMerge(var1, var11.getPath(), var11.getChildren(), var3, var4, var6, var7);
            }
         }
      } else {
         Overwrite var12 = (Overwrite)var2;
         if (var12.getSource().isFromUser()) {
            var9 = this.applyUserOverwrite(var1, var12.getPath(), var12.getSnapshot(), var3, var4, var7);
         } else {
            Utilities.hardAssert(var12.getSource().isFromServer());
            boolean var14;
            if (var12.getSource().isTagged() || var1.getServerCache().isFiltered() && !var12.getPath().isEmpty()) {
               var14 = true;
            } else {
               var14 = false;
            }

            var9 = this.applyServerOverwrite(var1, var12.getPath(), var12.getSnapshot(), var3, var4, var14, var7);
         }
      }

      ArrayList var13 = new ArrayList<>(var7.getChanges());
      this.maybeAddValueEvent(var1, var9, var13);
      return new ViewProcessor.ProcessorResult(var9, var13);
   }

   public ViewCache revertUserWrite(ViewCache var1, Path var2, WriteTreeRef var3, Node var4, ChildChangeAccumulator var5) {
      if (var3.shadowingWrite(var2) != null) {
         return var1;
      } else {
         ViewProcessor.WriteTreeCompleteChildSource var10 = new ViewProcessor.WriteTreeCompleteChildSource(var3, var1, var4);
         IndexedNode var8 = var1.getEventCache().getIndexedNode();
         IndexedNode var13;
         if (!var2.isEmpty() && !var2.getFront().isPriorityChildName()) {
            ChildKey var9 = var2.getFront();
            var4 = var3.calcCompleteChild(var9, var1.getServerCache());
            Node var7 = var4;
            if (var4 == null) {
               var7 = var4;
               if (var1.getServerCache().isCompleteForChild(var9)) {
                  var7 = var8.getNode().getImmediateChild(var9);
               }
            }

            IndexedNode var16;
            if (var7 != null) {
               var16 = this.filter.updateChild(var8, var9, var7, var2.popFront(), var10, var5);
            } else {
               var16 = var8;
               if (var7 == null) {
                  var16 = var8;
                  if (var1.getEventCache().getNode().hasChild(var9)) {
                     var16 = this.filter.updateChild(var8, var9, EmptyNode.Empty(), var2.popFront(), var10, var5);
                  }
               }
            }

            var13 = var16;
            if (var16.getNode().isEmpty()) {
               var13 = var16;
               if (var1.getServerCache().isFullyInitialized()) {
                  var7 = var3.calcCompleteEventCache(var1.getCompleteServerSnap());
                  var13 = var16;
                  if (var7.isLeafNode()) {
                     IndexedNode var14 = IndexedNode.from(var7, this.filter.getIndex());
                     var13 = this.filter.updateFullNode(var16, var14, var5);
                  }
               }
            }
         } else {
            Node var11;
            if (var1.getServerCache().isFullyInitialized()) {
               var11 = var3.calcCompleteEventCache(var1.getCompleteServerSnap());
            } else {
               var11 = var3.calcCompleteEventChildren(var1.getServerCache().getNode());
            }

            IndexedNode var12 = IndexedNode.from(var11, this.filter.getIndex());
            var13 = this.filter.updateFullNode(var8, var12, var5);
         }

         boolean var6;
         if (!var1.getServerCache().isFullyInitialized() && var3.shadowingWrite(Path.getEmptyPath()) == null) {
            var6 = false;
         } else {
            var6 = true;
         }

         return var1.updateEventSnap(var13, var6, this.filter.filtersNodes());
      }
   }

   public static class ProcessorResult {
      public final List<Change> changes;
      public final ViewCache viewCache;

      public ProcessorResult(ViewCache var1, List<Change> var2) {
         this.viewCache = var1;
         this.changes = var2;
      }
   }

   private static class WriteTreeCompleteChildSource implements NodeFilter.CompleteChildSource {
      private final Node optCompleteServerCache;
      private final ViewCache viewCache;
      private final WriteTreeRef writes;

      public WriteTreeCompleteChildSource(WriteTreeRef var1, ViewCache var2, Node var3) {
         this.writes = var1;
         this.viewCache = var2;
         this.optCompleteServerCache = var3;
      }

      @Override
      public NamedNode getChildAfterChild(Index var1, NamedNode var2, boolean var3) {
         Node var4 = this.optCompleteServerCache;
         if (var4 == null) {
            var4 = this.viewCache.getCompleteServerSnap();
         }

         return this.writes.calcNextNodeAfterPost(var4, var2, var3, var1);
      }

      @Override
      public Node getCompleteChild(ChildKey var1) {
         CacheNode var2 = this.viewCache.getEventCache();
         if (var2.isCompleteForChild(var1)) {
            return var2.getNode().getImmediateChild(var1);
         } else {
            Node var3 = this.optCompleteServerCache;
            if (var3 != null) {
               var2 = new CacheNode(IndexedNode.from(var3, KeyIndex.getInstance()), true, false);
            } else {
               var2 = this.viewCache.getServerCache();
            }

            return this.writes.calcCompleteChild(var1, var2);
         }
      }
   }
}
