package org.jaudiotagger.tag.datatype;

public class Pair {
   private String key;
   private String value;

   public Pair(String var1, String var2) {
      this.setKey(var1);
      this.setValue(var2);
   }

   public String getKey() {
      return this.key;
   }

   public String getValue() {
      return this.value;
   }

   public void setKey(String var1) {
      this.key = var1;
   }

   public void setValue(String var1) {
      this.value = var1;
   }
}
