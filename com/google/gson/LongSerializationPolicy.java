package com.google.gson;

public enum LongSerializationPolicy {
   DEFAULT,
   STRING;
   private static final LongSerializationPolicy[] $VALUES;

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      LongSerializationPolicy var0 = new LongSerializationPolicy() {
         @Override
         public JsonElement serialize(Long var1) {
            return (JsonElement)(var1 == null ? JsonNull.INSTANCE : new JsonPrimitive(var1));
         }
      };
      DEFAULT = var0;
      LongSerializationPolicy var1 = new LongSerializationPolicy() {
         @Override
         public JsonElement serialize(Long var1) {
            return (JsonElement)(var1 == null ? JsonNull.INSTANCE : new JsonPrimitive(var1.toString()));
         }
      };
      STRING = var1;
      $VALUES = new LongSerializationPolicy[]{var0, var1};
   }

   private LongSerializationPolicy() {
   }

   public abstract JsonElement serialize(Long var1);
}
