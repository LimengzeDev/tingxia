package com.google.firebase.database.snapshot;

import com.google.firebase.database.core.Path;
import com.google.firebase.database.core.utilities.Utilities;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

public class RangeMerge {
   private final Path optExclusiveStart;
   private final Path optInclusiveEnd;
   private final Node snap;

   public RangeMerge(com.google.firebase.database.connection.RangeMerge var1) {
      List var2 = var1.getOptExclusiveStart();
      Object var3 = null;
      Path var5;
      if (var2 != null) {
         var5 = new Path(var2);
      } else {
         var5 = null;
      }

      this.optExclusiveStart = var5;
      List var4 = var1.getOptInclusiveEnd();
      Path var6 = (Path)var3;
      if (var4 != null) {
         var6 = new Path(var4);
      }

      this.optInclusiveEnd = var6;
      this.snap = NodeUtilities.NodeFromJSON(var1.getSnap());
   }

   public RangeMerge(Path var1, Path var2, Node var3) {
      this.optExclusiveStart = var1;
      this.optInclusiveEnd = var2;
      this.snap = var3;
   }

   private Node updateRangeInNode(Path var1, Node var2, Node var3) {
      Path var9 = this.optExclusiveStart;
      boolean var8 = true;
      int var4;
      if (var9 == null) {
         var4 = 1;
      } else {
         var4 = var1.compareTo(var9);
      }

      var9 = this.optInclusiveEnd;
      int var5;
      if (var9 == null) {
         var5 = -1;
      } else {
         var5 = var1.compareTo(var9);
      }

      var9 = this.optExclusiveStart;
      boolean var6;
      if (var9 != null && var1.contains(var9)) {
         var6 = true;
      } else {
         var6 = false;
      }

      var9 = this.optInclusiveEnd;
      boolean var7;
      if (var9 != null && var1.contains(var9)) {
         var7 = true;
      } else {
         var7 = false;
      }

      if (var4 > 0 && var5 < 0 && !var7) {
         return var3;
      } else if (var4 > 0 && var7 && var3.isLeafNode()) {
         return var3;
      } else if (var4 > 0 && var5 == 0) {
         Utilities.hardAssert(var7);
         Utilities.hardAssert(var3.isLeafNode() ^ true);
         return (Node)(var2.isLeafNode() ? EmptyNode.Empty() : var2);
      } else if (!var6 && !var7) {
         var7 = var8;
         if (var5 <= 0) {
            if (var4 <= 0) {
               var7 = var8;
            } else {
               var7 = false;
            }
         }

         Utilities.hardAssert(var7);
         return var2;
      } else {
         HashSet var18 = new HashSet();
         Iterator var10 = var2.iterator();

         while (var10.hasNext()) {
            var18.add(((NamedNode)var10.next()).getName());
         }

         var10 = var3.iterator();

         while (var10.hasNext()) {
            var18.add(((NamedNode)var10.next()).getName());
         }

         ArrayList var21 = new ArrayList(var18.size() + 1);
         var21.addAll(var18);
         if (!var3.getPriority().isEmpty() || !var2.getPriority().isEmpty()) {
            var21.add(ChildKey.getPriorityKey());
         }

         var10 = var21.iterator();
         Node var19 = var2;

         while (var10.hasNext()) {
            ChildKey var11 = (ChildKey)var10.next();
            Node var13 = var2.getImmediateChild(var11);
            Node var12 = this.updateRangeInNode(var1.child(var11), var2.getImmediateChild(var11), var3.getImmediateChild(var11));
            if (var12 != var13) {
               var19 = var19.updateImmediateChild(var11, var12);
            }
         }

         return var19;
      }
   }

   public Node applyTo(Node var1) {
      return this.updateRangeInNode(Path.getEmptyPath(), var1, this.snap);
   }

   Path getEnd() {
      return this.optInclusiveEnd;
   }

   Path getStart() {
      return this.optExclusiveStart;
   }

   @Override
   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("RangeMerge{optExclusiveStart=");
      var1.append(this.optExclusiveStart);
      var1.append(", optInclusiveEnd=");
      var1.append(this.optInclusiveEnd);
      var1.append(", snap=");
      var1.append(this.snap);
      var1.append('}');
      return var1.toString();
   }
}
