package io.objectbox.converter;

import io.objectbox.flatbuffers.ArrayReadWriteBuf;
import io.objectbox.flatbuffers.FlexBuffers;
import io.objectbox.flatbuffers.FlexBuffersBuilder;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.concurrent.atomic.AtomicReference;

public class StringMapConverter implements PropertyConverter<Map<String, String>, byte[]> {
   private static final AtomicReference<FlexBuffersBuilder> cachedBuilder = new AtomicReference<>();

   public byte[] convertToDatabaseValue(Map<String, String> var1) {
      if (var1 == null) {
         return null;
      } else {
         FlexBuffersBuilder var4 = cachedBuilder.getAndSet(null);
         FlexBuffersBuilder var3 = var4;
         if (var4 == null) {
            var3 = new FlexBuffersBuilder(new ArrayReadWriteBuf(512), 3);
         }

         int var2 = var3.startMap();

         for (Entry var7 : var1.entrySet()) {
            if (var7.getKey() == null || var7.getValue() == null) {
               throw new IllegalArgumentException("Map keys or values must not be null");
            }

            var3.putString((String)var7.getKey(), (String)var7.getValue());
         }

         var3.endMap(null, var2);
         ByteBuffer var8 = var3.finish();
         byte[] var6 = new byte[var8.limit()];
         var8.get(var6);
         if (var8.limit() <= 262144) {
            var3.clear();
            cachedBuilder.getAndSet(var3);
         }

         return var6;
      }
   }

   public Map<String, String> convertToEntityProperty(byte[] var1) {
      if (var1 == null) {
         return null;
      } else {
         FlexBuffers.Map var4 = FlexBuffers.getRoot(new ArrayReadWriteBuf(var1, var1.length)).asMap();
         int var3 = var4.size();
         FlexBuffers.KeyVector var6 = var4.keys();
         FlexBuffers.Vector var7 = var4.values();
         HashMap var5 = new HashMap((int)((double)var3 / 0.75 + 1.0));

         for (int var2 = 0; var2 < var3; var2++) {
            var5.put(var6.get(var2).toString(), var7.get(var2).asString());
         }

         return var5;
      }
   }
}
