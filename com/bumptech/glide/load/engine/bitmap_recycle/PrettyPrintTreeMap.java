package com.bumptech.glide.load.engine.bitmap_recycle;

import java.util.TreeMap;
import java.util.Map.Entry;

class PrettyPrintTreeMap<K, V> extends TreeMap<K, V> {
   @Override
   public String toString() {
      StringBuilder var3 = new StringBuilder();
      var3.append("( ");

      for (Entry var2 : this.entrySet()) {
         var3.append('{');
         var3.append(var2.getKey());
         var3.append(':');
         var3.append(var2.getValue());
         var3.append("}, ");
      }

      if (!this.isEmpty()) {
         var3.replace(var3.length() - 2, var3.length(), "");
      }

      var3.append(" )");
      return var3.toString();
   }
}
