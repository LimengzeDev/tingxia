package com.google.firebase.database.core.utilities;

import com.google.firebase.database.snapshot.ChildKey;
import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;

public class TreeNode<T> {
   public Map<ChildKey, TreeNode<T>> children = new HashMap<>();
   public T value;

   String toString(String var1) {
      StringBuilder var2 = new StringBuilder();
      var2.append(var1);
      var2.append("<value>: ");
      var2.append(this.value);
      var2.append("\n");
      String var6 = var2.toString();
      if (this.children.isEmpty()) {
         StringBuilder var8 = new StringBuilder();
         var8.append(var6);
         var8.append(var1);
         var8.append("<empty>");
         return var8.toString();
      } else {
         for (Entry var5 : this.children.entrySet()) {
            StringBuilder var4 = new StringBuilder();
            var4.append(var6);
            var4.append(var1);
            var4.append(var5.getKey());
            var4.append(":\n");
            TreeNode var7 = (TreeNode)var5.getValue();
            StringBuilder var9 = new StringBuilder();
            var9.append(var1);
            var9.append("\t");
            var4.append(var7.toString(var9.toString()));
            var4.append("\n");
            var6 = var4.toString();
         }

         return var6;
      }
   }
}
