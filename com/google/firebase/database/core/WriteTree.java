package com.google.firebase.database.core;

import com.google.firebase.database.core.utilities.Predicate;
import com.google.firebase.database.core.utilities.Utilities;
import com.google.firebase.database.core.view.CacheNode;
import com.google.firebase.database.snapshot.ChildKey;
import com.google.firebase.database.snapshot.EmptyNode;
import com.google.firebase.database.snapshot.Index;
import com.google.firebase.database.snapshot.NamedNode;
import com.google.firebase.database.snapshot.Node;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map.Entry;

public class WriteTree {
   private static final Predicate<UserWriteRecord> DEFAULT_FILTER = new Predicate<UserWriteRecord>() {
      public boolean evaluate(UserWriteRecord var1) {
         return var1.isVisible();
      }
   };
   private List<UserWriteRecord> allWrites;
   private Long lastWriteId;
   private CompoundWrite visibleWrites = CompoundWrite.emptyWrite();

   public WriteTree() {
      this.allWrites = new ArrayList<>();
      this.lastWriteId = -1L;
   }

   private static CompoundWrite layerTree(List<UserWriteRecord> var0, Predicate<UserWriteRecord> var1, Path var2) {
      CompoundWrite var3 = CompoundWrite.emptyWrite();
      Iterator var4 = var0.iterator();
      CompoundWrite var6 = var3;

      while (var4.hasNext()) {
         UserWriteRecord var7 = (UserWriteRecord)var4.next();
         if (var1.evaluate(var7)) {
            Path var5 = var7.getPath();
            if (var7.isOverwrite()) {
               if (var2.contains(var5)) {
                  var6 = var6.addWrite(Path.getRelative(var2, var5), var7.getOverwrite());
               } else if (var5.contains(var2)) {
                  var6 = var6.addWrite(Path.getEmptyPath(), var7.getOverwrite().getChild(Path.getRelative(var5, var2)));
               }
            } else if (var2.contains(var5)) {
               var6 = var6.addWrites(Path.getRelative(var2, var5), var7.getMerge());
            } else if (var5.contains(var2)) {
               var5 = Path.getRelative(var5, var2);
               if (var5.isEmpty()) {
                  var6 = var6.addWrites(Path.getEmptyPath(), var7.getMerge());
               } else {
                  Node var8 = var7.getMerge().getCompleteNode(var5);
                  if (var8 != null) {
                     var6 = var6.addWrite(Path.getEmptyPath(), var8);
                  }
               }
            }
         }
      }

      return var6;
   }

   private boolean recordContainsPath(UserWriteRecord var1, Path var2) {
      if (var1.isOverwrite()) {
         return var1.getPath().contains(var2);
      } else {
         for (Entry var3 : var1.getMerge()) {
            if (var1.getPath().child((Path)var3.getKey()).contains(var2)) {
               return true;
            }
         }

         return false;
      }
   }

   private void resetTree() {
      this.visibleWrites = layerTree(this.allWrites, DEFAULT_FILTER, Path.getEmptyPath());
      if (this.allWrites.size() > 0) {
         List var1 = this.allWrites;
         this.lastWriteId = ((UserWriteRecord)var1.get(var1.size() - 1)).getWriteId();
      } else {
         this.lastWriteId = -1L;
      }
   }

   public void addMerge(Path var1, CompoundWrite var2, Long var3) {
      boolean var4;
      if (var3 > this.lastWriteId) {
         var4 = true;
      } else {
         var4 = false;
      }

      Utilities.hardAssert(var4);
      this.allWrites.add(new UserWriteRecord(var3, var1, var2));
      this.visibleWrites = this.visibleWrites.addWrites(var1, var2);
      this.lastWriteId = var3;
   }

   public void addOverwrite(Path var1, Node var2, Long var3, boolean var4) {
      boolean var5;
      if (var3 > this.lastWriteId) {
         var5 = true;
      } else {
         var5 = false;
      }

      Utilities.hardAssert(var5);
      this.allWrites.add(new UserWriteRecord(var3, var1, var2, var4));
      if (var4) {
         this.visibleWrites = this.visibleWrites.addWrite(var1, var2);
      }

      this.lastWriteId = var3;
   }

   public Node calcCompleteChild(Path var1, ChildKey var2, CacheNode var3) {
      Path var4 = var1.child(var2);
      Node var5 = this.visibleWrites.getCompleteNode(var4);
      if (var5 != null) {
         return var5;
      } else {
         return var3.isCompleteForChild(var2) ? this.visibleWrites.childCompoundWrite(var4).apply(var3.getNode().getImmediateChild(var2)) : null;
      }
   }

   public Node calcCompleteEventCache(Path var1, Node var2) {
      return this.calcCompleteEventCache(var1, var2, new ArrayList<>());
   }

   public Node calcCompleteEventCache(Path var1, Node var2, List<Long> var3) {
      return this.calcCompleteEventCache(var1, var2, var3, false);
   }

   public Node calcCompleteEventCache(Path var1, Node var2, List<Long> var3, boolean var4) {
      if (var3.isEmpty() && !var4) {
         Node var9 = this.visibleWrites.getCompleteNode(var1);
         if (var9 != null) {
            return var9;
         } else {
            CompoundWrite var7 = this.visibleWrites.childCompoundWrite(var1);
            if (var7.isEmpty()) {
               return (Node)var2;
            } else if (var2 == null && !var7.hasCompleteWrite(Path.getEmptyPath())) {
               return null;
            } else {
               if (var2 == null) {
                  var2 = EmptyNode.Empty();
               }

               return var7.apply((Node)var2);
            }
         }
      } else {
         CompoundWrite var5 = this.visibleWrites.childCompoundWrite(var1);
         if (!var4 && var5.isEmpty()) {
            return (Node)var2;
         } else if (!var4 && var2 == null && !var5.hasCompleteWrite(Path.getEmptyPath())) {
            return null;
         } else {
            Predicate var8 = new Predicate<UserWriteRecord>(this, var4, var3, var1) {
               final WriteTree this$0;
               final boolean val$includeHiddenWrites;
               final Path val$treePath;
               final List val$writeIdsToExclude;

               {
                  this.this$0 = var1;
                  this.val$includeHiddenWrites = var2;
                  this.val$writeIdsToExclude = var3;
                  this.val$treePath = var4;
               }

               public boolean evaluate(UserWriteRecord var1) {
                  boolean var2;
                  if (!var1.isVisible() && !this.val$includeHiddenWrites
                     || this.val$writeIdsToExclude.contains(var1.getWriteId())
                     || !var1.getPath().contains(this.val$treePath) && !this.val$treePath.contains(var1.getPath())) {
                     var2 = false;
                  } else {
                     var2 = true;
                  }

                  return var2;
               }
            };
            CompoundWrite var6 = layerTree(this.allWrites, var8, var1);
            if (var2 == null) {
               var2 = EmptyNode.Empty();
            }

            return var6.apply((Node)var2);
         }
      }
   }

   public Node calcCompleteEventChildren(Path var1, Node var2) {
      Object var3 = EmptyNode.Empty();
      Node var4 = this.visibleWrites.getCompleteNode(var1);
      if (var4 != null) {
         Object var8 = var3;
         if (!var4.isLeafNode()) {
            Iterator var12 = var4.iterator();

            while (true) {
               var8 = var3;
               if (!var12.hasNext()) {
                  break;
               }

               NamedNode var9 = (NamedNode)var12.next();
               var3 = ((Node)var3).updateImmediateChild(var9.getName(), var9.getNode());
            }
         }

         return (Node)var8;
      } else {
         CompoundWrite var6 = this.visibleWrites.childCompoundWrite(var1);

         for (NamedNode var13 : var2) {
            Node var5 = var6.childCompoundWrite(new Path(var13.getName())).apply(var13.getNode());
            var3 = ((Node)var3).updateImmediateChild(var13.getName(), var5);
         }

         for (NamedNode var11 : var6.getCompleteChildren()) {
            var3 = ((Node)var3).updateImmediateChild(var11.getName(), var11.getNode());
         }

         return (Node)var3;
      }
   }

   public Node calcEventCacheAfterServerOverwrite(Path var1, Path var2, Node var3, Node var4) {
      boolean var5;
      if (var3 == null && var4 == null) {
         var5 = false;
      } else {
         var5 = true;
      }

      Utilities.hardAssert(var5, "Either existingEventSnap or existingServerSnap must exist");
      var1 = var1.child(var2);
      if (this.visibleWrites.hasCompleteWrite(var1)) {
         return null;
      } else {
         CompoundWrite var7 = this.visibleWrites.childCompoundWrite(var1);
         return var7.isEmpty() ? var4.getChild(var2) : var7.apply(var4.getChild(var2));
      }
   }

   public NamedNode calcNextNodeAfterPost(Path var1, Node var2, NamedNode var3, boolean var4, Index var5) {
      CompoundWrite var8 = this.visibleWrites.childCompoundWrite(var1);
      Node var9 = var8.getCompleteNode(Path.getEmptyPath());
      Object var6 = null;
      Object var7 = null;
      if (var9 == null) {
         if (var2 == null) {
            return (NamedNode)var6;
         }

         var9 = var8.apply(var2);
      }

      Iterator var12 = var9.iterator();
      NamedNode var10 = (NamedNode)var7;

      while (true) {
         if (!var12.hasNext()) {
            return var10;
         }

         NamedNode var11 = (NamedNode)var12.next();
         if (var5.compare(var11, var3, var4) > 0 && (var10 == null || var5.compare(var11, var10, var4) < 0)) {
            var10 = var11;
         }
      }
   }

   public WriteTreeRef childWrites(Path var1) {
      return new WriteTreeRef(var1, this);
   }

   public Node getCompleteWriteData(Path var1) {
      return this.visibleWrites.getCompleteNode(var1);
   }

   public UserWriteRecord getWrite(long var1) {
      for (UserWriteRecord var3 : this.allWrites) {
         if (var3.getWriteId() == var1) {
            return var3;
         }
      }

      return null;
   }

   public List<UserWriteRecord> purgeAllWrites() {
      ArrayList var1 = new ArrayList<>(this.allWrites);
      this.visibleWrites = CompoundWrite.emptyWrite();
      this.allWrites = new ArrayList<>();
      return var1;
   }

   public boolean removeWrite(long var1) {
      Iterator var10 = this.allWrites.iterator();
      int var3 = 0;

      UserWriteRecord var9;
      while (true) {
         if (!var10.hasNext()) {
            var9 = null;
            break;
         }

         var9 = (UserWriteRecord)var10.next();
         if (var9.getWriteId() == var1) {
            break;
         }

         var3++;
      }

      boolean var7;
      if (var9 != null) {
         var7 = true;
      } else {
         var7 = false;
      }

      Utilities.hardAssert(var7, "removeWrite called with nonexistent writeId");
      this.allWrites.remove(var9);
      var7 = var9.isVisible();
      int var5 = this.allWrites.size() - 1;
      boolean var6 = false;

      while (var7 && var5 >= 0) {
         UserWriteRecord var13 = this.allWrites.get(var5);
         boolean var4 = var6;
         boolean var8 = var7;
         if (var13.isVisible()) {
            if (var5 >= var3 && this.recordContainsPath(var13, var9.getPath())) {
               var8 = false;
               var4 = var6;
            } else {
               var4 = var6;
               var8 = var7;
               if (var9.getPath().contains(var13.getPath())) {
                  var4 = true;
                  var8 = var7;
               }
            }
         }

         var5--;
         var6 = var4;
         var7 = var8;
      }

      if (!var7) {
         return false;
      } else if (var6) {
         this.resetTree();
         return true;
      } else {
         if (var9.isOverwrite()) {
            this.visibleWrites = this.visibleWrites.removeWrite(var9.getPath());
         } else {
            var10 = var9.getMerge().iterator();

            while (var10.hasNext()) {
               Path var11 = (Path)((Entry)var10.next()).getKey();
               this.visibleWrites = this.visibleWrites.removeWrite(var9.getPath().child(var11));
            }
         }

         return true;
      }
   }

   public Node shadowingWrite(Path var1) {
      return this.visibleWrites.getCompleteNode(var1);
   }
}
