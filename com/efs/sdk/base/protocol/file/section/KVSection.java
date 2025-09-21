package com.efs.sdk.base.protocol.file.section;

import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;

public class KVSection extends AbsSection {
   private Map<String, Object> dataMap = new HashMap<>();

   public KVSection(String var1) {
      super("kv");
      this.name = var1;
      this.sep = "linebreak";
   }

   @Override
   public String changeToStr() {
      StringBuilder var1 = new StringBuilder(this.getDeclarationLine());
      var1.append("\n");

      for (Entry var2 : this.dataMap.entrySet()) {
         var1.append((String)var2.getKey());
         var1.append(":");
         var1.append(var2.getValue());
         var1.append("\n");
      }

      return var1.toString();
   }

   public Map<String, Object> getDataMap() {
      return this.dataMap;
   }

   public KVSection put(String var1, Object var2) {
      this.dataMap.put(var1, String.valueOf(var2));
      return this;
   }

   public KVSection putMap(Map<String, Object> var1) {
      this.dataMap.putAll(var1);
      return this;
   }

   public KVSection putNum(String var1, long var2) {
      this.dataMap.put("wl_".concat(String.valueOf(var1)), var2);
      return this;
   }

   public KVSection putString(String var1, String var2) {
      this.dataMap.put("wk_".concat(String.valueOf(var1)), var2);
      return this;
   }

   public KVSection putTimestamp(String var1, long var2) {
      this.dataMap.put("wd_".concat(String.valueOf(var1)), var2);
      return this;
   }
}
