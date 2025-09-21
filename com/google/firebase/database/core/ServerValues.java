package com.google.firebase.database.core;

import com.google.firebase.database.core.utilities.Clock;
import com.google.firebase.database.core.utilities.Utilities;
import com.google.firebase.database.snapshot.ChildKey;
import com.google.firebase.database.snapshot.ChildrenNode;
import com.google.firebase.database.snapshot.Node;
import com.google.firebase.database.snapshot.NodeUtilities;
import com.google.firebase.database.snapshot.PriorityUtilities;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Map.Entry;

public class ServerValues {
   public static final String NAME_OP_INCREMENT = "increment";
   public static final String NAME_OP_TIMESTAMP = "timestamp";
   public static final String NAME_SUBKEY_SERVERVALUE = ".sv";

   private static boolean canBeRepresentedAsLong(Number var0) {
      boolean var1;
      if (!(var0 instanceof Double) && !(var0 instanceof Float)) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public static Map<String, Object> generateServerValues(Clock var0) {
      HashMap var1 = new HashMap();
      var1.put("timestamp", var0.millis());
      return var1;
   }

   static Object resolveComplexDeferredValue(Map<String, Object> var0, ValueProvider var1, Map<String, Object> var2) {
      if (!var0.containsKey("increment")) {
         return null;
      } else {
         Number var9 = (Number)var0.get("increment");
         if (!(var9 instanceof Number)) {
            return null;
         } else {
            Number var13 = var9;
            Node var12 = var1.node();
            var9 = var13;
            if (var12.isLeafNode()) {
               if (!(var12.getValue() instanceof Number)) {
                  var9 = var13;
               } else {
                  var9 = (Number)var12.getValue();
                  if (canBeRepresentedAsLong(var13) && canBeRepresentedAsLong(var9)) {
                     long var7 = var13.longValue();
                     long var3 = var9.longValue();
                     long var5 = var7 + var3;
                     if (((var7 ^ var5) & (var3 ^ var5)) >= 0L) {
                        return var5;
                     }
                  }

                  var9 = var13.doubleValue() + var9.doubleValue();
               }
            }

            return var9;
         }
      }
   }

   public static Object resolveDeferredLeafValue(Object var0, ValueProvider var1, Map<String, Object> var2) {
      if (!(var0 instanceof Map)) {
         return var0;
      } else {
         Map var3 = (Map)var0;
         if (!var3.containsKey(".sv")) {
            return var0;
         } else {
            Object var4 = var3.get(".sv");
            Object var5 = null;
            if (var4 instanceof String) {
               var5 = resolveScalarDeferredValue((String)var4, var2);
            } else if (var4 instanceof Map) {
               var5 = resolveComplexDeferredValue((Map<String, Object>)var4, var1, var2);
            }

            return var5 == null ? var0 : var5;
         }
      }
   }

   public static CompoundWrite resolveDeferredValueMerge(CompoundWrite var0, SyncTree var1, Path var2, Map<String, Object> var3) {
      CompoundWrite var4 = CompoundWrite.emptyWrite();
      Iterator var5 = var0.iterator();
      var0 = var4;

      while (var5.hasNext()) {
         Entry var8 = (Entry)var5.next();
         ValueProvider.DeferredValueProvider var6 = new ValueProvider.DeferredValueProvider(var1, var2.child((Path)var8.getKey()));
         var0 = var0.addWrite((Path)var8.getKey(), resolveDeferredValueSnapshot((Node)var8.getValue(), var6, var3));
      }

      return var0;
   }

   public static Node resolveDeferredValueSnapshot(Node var0, SyncTree var1, Path var2, Map<String, Object> var3) {
      return resolveDeferredValueSnapshot(var0, new ValueProvider.DeferredValueProvider(var1, var2), var3);
   }

   private static Node resolveDeferredValueSnapshot(Node var0, ValueProvider var1, Map<String, Object> var2) {
      Object var4 = var0.getPriority().getValue();
      Object var3 = resolveDeferredLeafValue(var4, var1.getImmediateChild(ChildKey.fromString(".priority")), var2);
      if (var0.isLeafNode()) {
         Object var6 = resolveDeferredLeafValue(var0.getValue(), var1, var2);
         return var6.equals(var0.getValue()) && Utilities.equals(var3, var4) ? var0 : NodeUtilities.NodeFromJSON(var6, PriorityUtilities.parsePriority(var3));
      } else if (var0.isEmpty()) {
         return var0;
      } else {
         ChildrenNode var5 = (ChildrenNode)var0;
         var4 = new SnapshotHolder(var5);
         var5.forEachChild(new ChildrenNode.ChildVisitor(var1, var2, (SnapshotHolder)var4) {
            final ValueProvider val$existing;
            final SnapshotHolder val$holder;
            final Map val$serverValues;

            {
               this.val$existing = var1;
               this.val$serverValues = var2;
               this.val$holder = var3;
            }

            @Override
            public void visitChild(ChildKey var1, Node var2) {
               Node var3 = ServerValues.resolveDeferredValueSnapshot(var2, this.val$existing.getImmediateChild(var1), this.val$serverValues);
               if (var3 != var2) {
                  this.val$holder.update(new Path(var1.asString()), var3);
               }
            }
         });
         return !((SnapshotHolder)var4).getRootNode().getPriority().equals(var3)
            ? ((SnapshotHolder)var4).getRootNode().updatePriority(PriorityUtilities.parsePriority(var3))
            : ((SnapshotHolder)var4).getRootNode();
      }
   }

   public static Node resolveDeferredValueSnapshot(Node var0, Node var1, Map<String, Object> var2) {
      return resolveDeferredValueSnapshot(var0, new ValueProvider.ExistingValueProvider(var1), var2);
   }

   static Object resolveScalarDeferredValue(String var0, Map<String, Object> var1) {
      return "timestamp".equals(var0) && var1.containsKey(var0) ? var1.get(var0) : null;
   }
}
