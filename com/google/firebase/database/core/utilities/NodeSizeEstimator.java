package com.google.firebase.database.core.utilities;

import com.google.firebase.database.snapshot.BooleanNode;
import com.google.firebase.database.snapshot.ChildrenNode;
import com.google.firebase.database.snapshot.DoubleNode;
import com.google.firebase.database.snapshot.LeafNode;
import com.google.firebase.database.snapshot.LongNode;
import com.google.firebase.database.snapshot.NamedNode;
import com.google.firebase.database.snapshot.Node;
import com.google.firebase.database.snapshot.StringNode;
import java.util.Iterator;

public class NodeSizeEstimator {
   private static final int LEAF_PRIORITY_OVERHEAD = 24;

   private static long estimateLeafNodeSize(LeafNode<?> var0) {
      boolean var3 = var0 instanceof DoubleNode;
      long var1 = 8L;
      if (!var3 && !(var0 instanceof LongNode)) {
         if (var0 instanceof BooleanNode) {
            var1 = 4L;
         } else {
            if (!(var0 instanceof StringNode)) {
               StringBuilder var4 = new StringBuilder();
               var4.append("Unknown leaf node type: ");
               var4.append(var0.getClass());
               throw new IllegalArgumentException(var4.toString());
            }

            var1 = (long)((String)var0.getValue()).length() + 2L;
         }
      }

      return var0.getPriority().isEmpty() ? var1 : var1 + 24L + estimateLeafNodeSize((LeafNode<?>)var0.getPriority());
   }

   public static long estimateSerializedNodeSize(Node var0) {
      if (var0.isEmpty()) {
         return 4L;
      } else if (var0.isLeafNode()) {
         return estimateLeafNodeSize((LeafNode<?>)var0);
      } else {
         boolean var5 = var0 instanceof ChildrenNode;
         StringBuilder var6 = new StringBuilder();
         var6.append("Unexpected node type: ");
         var6.append(var0.getClass());
         Utilities.hardAssert(var5, var6.toString());
         long var1 = 1L;

         for (NamedNode var8 : var0) {
            var1 = var1 + (long)var8.getName().asString().length() + 4L + estimateSerializedNodeSize(var8.getNode());
         }

         long var3 = var1;
         if (!var0.getPriority().isEmpty()) {
            var3 = var1 + 12L + estimateLeafNodeSize((LeafNode<?>)var0.getPriority());
         }

         return var3;
      }
   }

   public static int nodeCount(Node var0) {
      boolean var2 = var0.isEmpty();
      int var1 = 0;
      if (var2) {
         return 0;
      } else if (var0.isLeafNode()) {
         return 1;
      } else {
         var2 = var0 instanceof ChildrenNode;
         StringBuilder var3 = new StringBuilder();
         var3.append("Unexpected node type: ");
         var3.append(var0.getClass());
         Utilities.hardAssert(var2, var3.toString());
         Iterator var4 = var0.iterator();

         while (var4.hasNext()) {
            var1 += nodeCount(((NamedNode)var4.next()).getNode());
         }

         return var1;
      }
   }
}
