package com.google.firebase.database.snapshot;

import com.google.firebase.database.collection.ImmutableSortedMap;
import com.google.firebase.database.collection.LLRBNode;
import com.google.firebase.database.core.Path;
import com.google.firebase.database.core.utilities.Utilities;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map.Entry;

public class ChildrenNode implements Node {
   public static Comparator<ChildKey> NAME_ONLY_COMPARATOR = new Comparator<ChildKey>() {
      public int compare(ChildKey var1, ChildKey var2) {
         return var1.compareTo(var2);
      }
   };
   private final ImmutableSortedMap<ChildKey, Node> children;
   private String lazyHash = null;
   private final Node priority;

   protected ChildrenNode() {
      this.children = ImmutableSortedMap.Builder.emptyMap(NAME_ONLY_COMPARATOR);
      this.priority = PriorityUtilities.NullPriority();
   }

   protected ChildrenNode(ImmutableSortedMap<ChildKey, Node> var1, Node var2) {
      if (var1.isEmpty() && !var2.isEmpty()) {
         throw new IllegalArgumentException("Can't create empty ChildrenNode with priority!");
      } else {
         this.priority = var2;
         this.children = var1;
      }
   }

   private static void addIndentation(StringBuilder var0, int var1) {
      for (int var2 = 0; var2 < var1; var2++) {
         var0.append(" ");
      }
   }

   private void toString(StringBuilder var1, int var2) {
      if (this.children.isEmpty() && this.priority.isEmpty()) {
         var1.append("{ }");
      } else {
         var1.append("{\n");

         for (Entry var5 : this.children) {
            int var3 = var2 + 2;
            addIndentation(var1, var3);
            var1.append(((ChildKey)var5.getKey()).asString());
            var1.append("=");
            if (var5.getValue() instanceof ChildrenNode) {
               ((ChildrenNode)var5.getValue()).toString(var1, var3);
            } else {
               var1.append(((Node)var5.getValue()).toString());
            }

            var1.append("\n");
         }

         if (!this.priority.isEmpty()) {
            addIndentation(var1, var2 + 2);
            var1.append(".priority=");
            var1.append(this.priority.toString());
            var1.append("\n");
         }

         addIndentation(var1, var2);
         var1.append("}");
      }
   }

   public int compareTo(Node var1) {
      if (this.isEmpty()) {
         return var1.isEmpty() ? 0 : -1;
      } else if (var1.isLeafNode()) {
         return 1;
      } else if (var1.isEmpty()) {
         return 1;
      } else {
         return var1 == Node.MAX_NODE ? -1 : 0;
      }
   }

   @Override
   public boolean equals(Object var1) {
      if (var1 == null) {
         return false;
      } else if (var1 == this) {
         return true;
      } else if (!(var1 instanceof ChildrenNode)) {
         return false;
      } else {
         ChildrenNode var2 = (ChildrenNode)var1;
         if (!this.getPriority().equals(var2.getPriority())) {
            return false;
         } else if (this.children.size() != var2.children.size()) {
            return false;
         } else {
            var1 = this.children.iterator();
            Iterator var4 = var2.children.iterator();

            while (var1.hasNext() && var4.hasNext()) {
               Entry var6 = (Entry)var1.next();
               Entry var3 = (Entry)var4.next();
               if (!((ChildKey)var6.getKey()).equals(var3.getKey()) || !((Node)var6.getValue()).equals(var3.getValue())) {
                  return false;
               }
            }

            if (!var1.hasNext() && !var4.hasNext()) {
               return true;
            } else {
               throw new IllegalStateException("Something went wrong internally.");
            }
         }
      }
   }

   public void forEachChild(ChildrenNode.ChildVisitor var1) {
      this.forEachChild(var1, false);
   }

   public void forEachChild(ChildrenNode.ChildVisitor var1, boolean var2) {
      if (var2 && !this.getPriority().isEmpty()) {
         this.children.inOrderTraversal(new LLRBNode.NodeVisitor<ChildKey, Node>(this, var1) {
            boolean passedPriorityKey;
            final ChildrenNode this$0;
            final ChildrenNode.ChildVisitor val$visitor;

            {
               this.this$0 = var1;
               this.val$visitor = var2;
               this.passedPriorityKey = false;
            }

            public void visitEntry(ChildKey var1, Node var2) {
               if (!this.passedPriorityKey && var1.compareTo(ChildKey.getPriorityKey()) > 0) {
                  this.passedPriorityKey = true;
                  this.val$visitor.visitChild(ChildKey.getPriorityKey(), this.this$0.getPriority());
               }

               this.val$visitor.visitChild(var1, var2);
            }
         });
      } else {
         this.children.inOrderTraversal(var1);
      }
   }

   @Override
   public Node getChild(Path var1) {
      ChildKey var2 = var1.getFront();
      return (Node)(var2 == null ? this : this.getImmediateChild(var2).getChild(var1.popFront()));
   }

   @Override
   public int getChildCount() {
      return this.children.size();
   }

   public ChildKey getFirstChildKey() {
      return this.children.getMinKey();
   }

   @Override
   public String getHash() {
      if (this.lazyHash == null) {
         String var1 = this.getHashRepresentation(Node.HashVersion.V1);
         if (var1.isEmpty()) {
            var1 = "";
         } else {
            var1 = Utilities.sha1HexDigest(var1);
         }

         this.lazyHash = var1;
      }

      return this.lazyHash;
   }

   @Override
   public String getHashRepresentation(Node.HashVersion var1) {
      if (var1 != Node.HashVersion.V1) {
         throw new IllegalArgumentException("Hashes on children nodes only supported for V1");
      } else {
         StringBuilder var6 = new StringBuilder();
         if (!this.priority.isEmpty()) {
            var6.append("priority:");
            var6.append(this.priority.getHashRepresentation(Node.HashVersion.V1));
            var6.append(":");
         }

         ArrayList var5 = new ArrayList();
         Iterator var3 = this.iterator();

         label40:
         while (true) {
            boolean var2;
            for (var2 = false; var3.hasNext(); var2 = true) {
               NamedNode var4 = (NamedNode)var3.next();
               var5.add(var4);
               if (!var2 && var4.getNode().getPriority().isEmpty()) {
                  continue label40;
               }
            }

            if (var2) {
               Collections.sort(var5, PriorityIndex.getInstance());
            }

            for (NamedNode var7 : var5) {
               String var8 = var7.getNode().getHash();
               if (!var8.equals("")) {
                  var6.append(":");
                  var6.append(var7.getName().asString());
                  var6.append(":");
                  var6.append(var8);
               }
            }

            return var6.toString();
         }
      }
   }

   @Override
   public Node getImmediateChild(ChildKey var1) {
      if (var1.isPriorityChildName() && !this.priority.isEmpty()) {
         return this.priority;
      } else {
         return (Node)(this.children.containsKey(var1) ? this.children.get(var1) : EmptyNode.Empty());
      }
   }

   public ChildKey getLastChildKey() {
      return this.children.getMaxKey();
   }

   @Override
   public ChildKey getPredecessorChildKey(ChildKey var1) {
      return this.children.getPredecessorKey(var1);
   }

   @Override
   public Node getPriority() {
      return this.priority;
   }

   @Override
   public ChildKey getSuccessorChildKey(ChildKey var1) {
      return this.children.getSuccessorKey(var1);
   }

   @Override
   public Object getValue() {
      return this.getValue(false);
   }

   @Override
   public Object getValue(boolean var1) {
      if (this.isEmpty()) {
         return null;
      } else {
         HashMap var7 = new HashMap();
         Iterator var8 = this.children.iterator();
         byte var5 = 0;
         int var3 = 0;
         boolean var4 = true;
         int var2 = 0;

         while (var8.hasNext()) {
            Entry var10 = (Entry)var8.next();
            String var9 = ((ChildKey)var10.getKey()).asString();
            var7.put(var9, ((Node)var10.getValue()).getValue(var1));
            int var6 = var3 + 1;
            var3 = var6;
            if (var4) {
               if (var9.length() <= 1 || var9.charAt(0) != '0') {
                  Integer var13 = Utilities.tryParseInt(var9);
                  if (var13 != null && var13 >= 0) {
                     var3 = var6;
                     if (var13 > var2) {
                        var2 = var13;
                        var3 = var6;
                     }
                     continue;
                  }
               }

               var4 = false;
               var3 = var6;
            }
         }

         if (!var1 && var4 && var2 < var3 * 2) {
            ArrayList var12 = new ArrayList(var2 + 1);

            for (int var11 = var5; var11 <= var2; var11++) {
               StringBuilder var14 = new StringBuilder();
               var14.append("");
               var14.append(var11);
               var12.add(var7.get(var14.toString()));
            }

            return var12;
         } else {
            if (var1 && !this.priority.isEmpty()) {
               var7.put(".priority", this.priority.getValue());
            }

            return var7;
         }
      }
   }

   @Override
   public boolean hasChild(ChildKey var1) {
      return this.getImmediateChild(var1).isEmpty() ^ true;
   }

   @Override
   public int hashCode() {
      Iterator var2 = this.iterator();
      int var1 = 0;

      while (var2.hasNext()) {
         NamedNode var3 = (NamedNode)var2.next();
         var1 = (var1 * 31 + var3.getName().hashCode()) * 17 + var3.getNode().hashCode();
      }

      return var1;
   }

   @Override
   public boolean isEmpty() {
      return this.children.isEmpty();
   }

   @Override
   public boolean isLeafNode() {
      return false;
   }

   @Override
   public Iterator<NamedNode> iterator() {
      return new ChildrenNode.NamedNodeIterator(this.children.iterator());
   }

   @Override
   public Iterator<NamedNode> reverseIterator() {
      return new ChildrenNode.NamedNodeIterator(this.children.reverseIterator());
   }

   @Override
   public String toString() {
      StringBuilder var1 = new StringBuilder();
      this.toString(var1, 0);
      return var1.toString();
   }

   @Override
   public Node updateChild(Path var1, Node var2) {
      ChildKey var3 = var1.getFront();
      if (var3 == null) {
         return var2;
      } else if (var3.isPriorityChildName()) {
         Utilities.hardAssert(PriorityUtilities.isValidPriority(var2));
         return this.updatePriority(var2);
      } else {
         return this.updateImmediateChild(var3, this.getImmediateChild(var3).updateChild(var1.popFront(), var2));
      }
   }

   @Override
   public Node updateImmediateChild(ChildKey var1, Node var2) {
      if (var1.isPriorityChildName()) {
         return this.updatePriority(var2);
      } else {
         ImmutableSortedMap var4 = this.children;
         ImmutableSortedMap var3 = var4;
         if (var4.containsKey(var1)) {
            var3 = var4.remove(var1);
         }

         var4 = var3;
         if (!var2.isEmpty()) {
            var4 = var3.insert(var1, var2);
         }

         return (Node)(var4.isEmpty() ? EmptyNode.Empty() : new ChildrenNode(var4, this.priority));
      }
   }

   @Override
   public Node updatePriority(Node var1) {
      return (Node)(this.children.isEmpty() ? EmptyNode.Empty() : new ChildrenNode(this.children, var1));
   }

   public abstract static class ChildVisitor extends LLRBNode.NodeVisitor<ChildKey, Node> {
      public abstract void visitChild(ChildKey var1, Node var2);

      public void visitEntry(ChildKey var1, Node var2) {
         this.visitChild(var1, var2);
      }
   }

   private static class NamedNodeIterator implements Iterator<NamedNode> {
      private final Iterator<Entry<ChildKey, Node>> iterator;

      public NamedNodeIterator(Iterator<Entry<ChildKey, Node>> var1) {
         this.iterator = var1;
      }

      @Override
      public boolean hasNext() {
         return this.iterator.hasNext();
      }

      public NamedNode next() {
         Entry var1 = this.iterator.next();
         return new NamedNode((ChildKey)var1.getKey(), (Node)var1.getValue());
      }

      @Override
      public void remove() {
         this.iterator.remove();
      }
   }
}
