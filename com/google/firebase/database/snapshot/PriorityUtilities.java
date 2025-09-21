package com.google.firebase.database.snapshot;

import com.google.firebase.database.DatabaseException;
import com.google.firebase.database.core.Path;

public class PriorityUtilities {
   public static Node NullPriority() {
      return EmptyNode.Empty();
   }

   public static boolean isValidPriority(Node var0) {
      boolean var1;
      if (!var0.getPriority().isEmpty()
         || !var0.isEmpty() && !(var0 instanceof DoubleNode) && !(var0 instanceof StringNode) && !(var0 instanceof DeferredValueNode)) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   public static Node parsePriority(Path var0, Object var1) {
      Node var2 = NodeUtilities.NodeFromJSON(var1);
      var1 = var2;
      if (var2 instanceof LongNode) {
         var1 = new DoubleNode((double)((Long)var2.getValue()).longValue(), NullPriority());
      }

      if (!isValidPriority((Node)var1)) {
         var1 = new StringBuilder();
         String var3;
         if (var0 != null) {
            StringBuilder var6 = new StringBuilder();
            var6.append("Path '");
            var6.append(var0);
            var6.append("'");
            var3 = var6.toString();
         } else {
            var3 = "Node";
         }

         var1.append(var3);
         var1.append(" contains invalid priority: Must be a string, double, ServerValue, or null");
         throw new DatabaseException(var1.toString());
      } else {
         return (Node)var1;
      }
   }

   public static Node parsePriority(Object var0) {
      return parsePriority(null, var0);
   }
}
