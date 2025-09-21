package com.google.firebase.database.core;

import com.google.firebase.database.core.utilities.ImmutableTree;
import com.google.firebase.database.core.utilities.Utilities;
import com.google.firebase.database.snapshot.ChildKey;
import com.google.firebase.database.snapshot.NamedNode;
import com.google.firebase.database.snapshot.Node;
import com.google.firebase.database.snapshot.NodeUtilities;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;

public final class CompoundWrite implements Iterable<Entry<Path, Node>> {
   private static final CompoundWrite EMPTY = new CompoundWrite(new ImmutableTree<>(null));
   private final ImmutableTree<Node> writeTree;

   private CompoundWrite(ImmutableTree<Node> var1) {
      this.writeTree = var1;
   }

   private Node applySubtreeWrite(Path var1, ImmutableTree<Node> var2, Node var3) {
      if (var2.getValue() != null) {
         return var3.updateChild(var1, (Node)var2.getValue());
      } else {
         ImmutableTree var5 = null;
         Iterator var6 = var2.getChildren().iterator();
         Node var8 = var5;

         while (var6.hasNext()) {
            Entry var7 = (Entry)var6.next();
            var5 = (ImmutableTree)var7.getValue();
            ChildKey var11 = (ChildKey)var7.getKey();
            if (var11.isPriorityChildName()) {
               boolean var4;
               if (var5.getValue() != null) {
                  var4 = true;
               } else {
                  var4 = false;
               }

               Utilities.hardAssert(var4, "Priority writes must always be leaf nodes");
               var8 = (Node)var5.getValue();
            } else {
               var3 = this.applySubtreeWrite(var1.child(var11), var5, var3);
            }
         }

         Node var10 = var3;
         if (!var3.getChild(var1).isEmpty()) {
            var10 = var3;
            if (var8 != null) {
               var10 = var3.updateChild(var1.child(ChildKey.getPriorityKey()), var8);
            }
         }

         return var10;
      }
   }

   public static CompoundWrite emptyWrite() {
      return EMPTY;
   }

   public static CompoundWrite fromChildMerge(Map<ChildKey, Node> var0) {
      ImmutableTree var1 = ImmutableTree.emptyInstance();
      Iterator var2 = var0.entrySet().iterator();
      ImmutableTree var4 = var1;

      while (var2.hasNext()) {
         Entry var5 = (Entry)var2.next();
         ImmutableTree var3 = new ImmutableTree<>((Node)var5.getValue());
         var4 = var4.setTree(new Path((ChildKey)var5.getKey()), var3);
      }

      return new CompoundWrite(var4);
   }

   public static CompoundWrite fromPathMerge(Map<Path, Node> var0) {
      ImmutableTree var1 = ImmutableTree.emptyInstance();
      Iterator var2 = var0.entrySet().iterator();
      ImmutableTree var4 = var1;

      while (var2.hasNext()) {
         Entry var3 = (Entry)var2.next();
         var1 = new ImmutableTree<>((Node)var3.getValue());
         var4 = var4.setTree((Path)var3.getKey(), var1);
      }

      return new CompoundWrite(var4);
   }

   public static CompoundWrite fromValue(Map<String, Object> var0) {
      ImmutableTree var1 = ImmutableTree.emptyInstance();
      Iterator var2 = var0.entrySet().iterator();
      ImmutableTree var4 = var1;

      while (var2.hasNext()) {
         Entry var5 = (Entry)var2.next();
         ImmutableTree var3 = new ImmutableTree<>(NodeUtilities.NodeFromJSON(var5.getValue()));
         var4 = var4.setTree(new Path((String)var5.getKey()), var3);
      }

      return new CompoundWrite(var4);
   }

   public CompoundWrite addWrite(Path var1, Node var2) {
      if (var1.isEmpty()) {
         return new CompoundWrite(new ImmutableTree<>(var2));
      } else {
         Path var3 = this.writeTree.findRootMostPathWithValue(var1);
         if (var3 != null) {
            Path var5 = Path.getRelative(var3, var1);
            Node var6 = this.writeTree.get(var3);
            ChildKey var4 = var5.getBack();
            if (var4 != null && var4.isPriorityChildName() && var6.getChild(var5.getParent()).isEmpty()) {
               return this;
            } else {
               Node var7 = var6.updateChild(var5, var2);
               return new CompoundWrite(this.writeTree.set(var3, var7));
            }
         } else {
            ImmutableTree var8 = new ImmutableTree<>(var2);
            return new CompoundWrite(this.writeTree.setTree(var1, var8));
         }
      }
   }

   public CompoundWrite addWrite(ChildKey var1, Node var2) {
      return this.addWrite(new Path(var1), var2);
   }

   public CompoundWrite addWrites(Path var1, CompoundWrite var2) {
      return var2.writeTree.fold(this, new ImmutableTree.TreeVisitor<Node, CompoundWrite>(this, var1) {
         final CompoundWrite this$0;
         final Path val$path;

         {
            this.this$0 = var1;
            this.val$path = var2;
         }

         public CompoundWrite onNodeValue(Path var1, Node var2, CompoundWrite var3) {
            return var3.addWrite(this.val$path.child(var1), var2);
         }
      });
   }

   public Node apply(Node var1) {
      return this.applySubtreeWrite(Path.getEmptyPath(), this.writeTree, var1);
   }

   public CompoundWrite childCompoundWrite(Path var1) {
      if (var1.isEmpty()) {
         return this;
      } else {
         Node var2 = this.getCompleteNode(var1);
         return var2 != null ? new CompoundWrite(new ImmutableTree<>(var2)) : new CompoundWrite(this.writeTree.subtree(var1));
      }
   }

   public Map<ChildKey, CompoundWrite> childCompoundWrites() {
      HashMap var1 = new HashMap();

      for (Entry var2 : this.writeTree.getChildren()) {
         var1.put((ChildKey)var2.getKey(), new CompoundWrite((ImmutableTree<Node>)var2.getValue()));
      }

      return var1;
   }

   @Override
   public boolean equals(Object var1) {
      if (var1 == this) {
         return true;
      } else {
         return var1 != null && var1.getClass() == this.getClass() ? ((CompoundWrite)var1).getValue(true).equals(this.getValue(true)) : false;
      }
   }

   public List<NamedNode> getCompleteChildren() {
      ArrayList var1 = new ArrayList();
      if (this.writeTree.getValue() != null) {
         for (NamedNode var3 : this.writeTree.getValue()) {
            var1.add(new NamedNode(var3.getName(), var3.getNode()));
         }
      } else {
         for (Entry var5 : this.writeTree.getChildren()) {
            ImmutableTree var6 = (ImmutableTree)var5.getValue();
            if (var6.getValue() != null) {
               var1.add(new NamedNode((ChildKey)var5.getKey(), (Node)var6.getValue()));
            }
         }
      }

      return var1;
   }

   public Node getCompleteNode(Path var1) {
      Path var2 = this.writeTree.findRootMostPathWithValue(var1);
      return var2 != null ? this.writeTree.get(var2).getChild(Path.getRelative(var2, var1)) : null;
   }

   public Map<String, Object> getValue(boolean var1) {
      HashMap var2 = new HashMap();
      this.writeTree.foreach(new ImmutableTree.TreeVisitor<Node, Void>(this, var2, var1) {
         final CompoundWrite this$0;
         final boolean val$exportFormat;
         final Map val$writes;

         {
            this.this$0 = var1;
            this.val$writes = var2;
            this.val$exportFormat = var3;
         }

         public Void onNodeValue(Path var1, Node var2, Void var3) {
            this.val$writes.put(var1.wireFormat(), var2.getValue(this.val$exportFormat));
            return null;
         }
      });
      return var2;
   }

   public boolean hasCompleteWrite(Path var1) {
      boolean var2;
      if (this.getCompleteNode(var1) != null) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   @Override
   public int hashCode() {
      return this.getValue(true).hashCode();
   }

   public boolean isEmpty() {
      return this.writeTree.isEmpty();
   }

   @Override
   public Iterator<Entry<Path, Node>> iterator() {
      return this.writeTree.iterator();
   }

   public CompoundWrite removeWrite(Path var1) {
      return var1.isEmpty() ? EMPTY : new CompoundWrite(this.writeTree.setTree(var1, ImmutableTree.emptyInstance()));
   }

   public Node rootWrite() {
      return this.writeTree.getValue();
   }

   @Override
   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("CompoundWrite{");
      var1.append(this.getValue(true).toString());
      var1.append("}");
      return var1.toString();
   }
}
