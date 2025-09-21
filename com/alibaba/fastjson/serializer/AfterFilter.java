package com.alibaba.fastjson.serializer;

public abstract class AfterFilter implements SerializeFilter {
   private static final Character COMMA = ',';
   private static final ThreadLocal<Character> seperatorLocal = new ThreadLocal<>();
   private static final ThreadLocal<JSONSerializer> serializerLocal = new ThreadLocal<>();

   final char writeAfter(JSONSerializer var1, Object var2, char var3) {
      ThreadLocal var5 = serializerLocal;
      JSONSerializer var4 = (JSONSerializer)var5.get();
      var5.set(var1);
      ThreadLocal var6 = seperatorLocal;
      var6.set(var3);
      this.writeAfter(var2);
      var5.set(var4);
      return (Character)var6.get();
   }

   public abstract void writeAfter(Object var1);

   protected final void writeKeyValue(String var1, Object var2) {
      JSONSerializer var6 = serializerLocal.get();
      ThreadLocal var5 = seperatorLocal;
      char var3 = (Character)var5.get();
      boolean var4 = var6.containsReference(var2);
      var6.writeKeyValue(var3, var1, var2);
      if (!var4 && var6.references != null) {
         var6.references.remove(var2);
      }

      if (var3 != ',') {
         var5.set(COMMA);
      }
   }
}
