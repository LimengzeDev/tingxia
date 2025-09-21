package com.alibaba.fastjson.serializer;

public abstract class BeforeFilter implements SerializeFilter {
   private static final Character COMMA = ',';
   private static final ThreadLocal<Character> seperatorLocal = new ThreadLocal<>();
   private static final ThreadLocal<JSONSerializer> serializerLocal = new ThreadLocal<>();

   final char writeBefore(JSONSerializer var1, Object var2, char var3) {
      ThreadLocal var4 = serializerLocal;
      JSONSerializer var5 = (JSONSerializer)var4.get();
      var4.set(var1);
      ThreadLocal var6 = seperatorLocal;
      var6.set(var3);
      this.writeBefore(var2);
      var4.set(var5);
      return (Character)var6.get();
   }

   public abstract void writeBefore(Object var1);

   protected final void writeKeyValue(String var1, Object var2) {
      JSONSerializer var6 = serializerLocal.get();
      ThreadLocal var5 = seperatorLocal;
      char var3 = (Character)var5.get();
      boolean var4 = var6.references.containsKey(var2);
      var6.writeKeyValue(var3, var1, var2);
      if (!var4) {
         var6.references.remove(var2);
      }

      if (var3 != ',') {
         var5.set(COMMA);
      }
   }
}
