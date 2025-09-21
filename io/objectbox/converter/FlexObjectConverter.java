package io.objectbox.converter;

import io.objectbox.flatbuffers.ArrayReadWriteBuf;
import io.objectbox.flatbuffers.FlexBuffers;
import io.objectbox.flatbuffers.FlexBuffersBuilder;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.concurrent.atomic.AtomicReference;

public class FlexObjectConverter implements PropertyConverter<Object, byte[]> {
   private static final AtomicReference<FlexBuffersBuilder> cachedBuilder = new AtomicReference<>();

   private void addMap(FlexBuffersBuilder var1, String var2, Map<Object, Object> var3) {
      int var4 = var1.startMap();

      for (Entry var8 : var3.entrySet()) {
         Object var6 = var8.getKey();
         Object var9 = var8.getValue();
         if (var6 == null || var9 == null) {
            throw new IllegalArgumentException("Map keys or values must not be null");
         }

         this.checkMapKeyType(var6);
         var6 = var6.toString();
         if (var9 instanceof Map) {
            this.addMap(var1, (String)var6, (Map<Object, Object>)var9);
         } else if (var9 instanceof List) {
            this.addVector(var1, (String)var6, (List<Object>)var9);
         } else if (var9 instanceof String) {
            var1.putString((String)var6, (String)var9);
         } else if (var9 instanceof Boolean) {
            var1.putBoolean((String)var6, (Boolean)var9);
         } else if (var9 instanceof Byte) {
            var1.putInt((String)var6, ((Byte)var9).intValue());
         } else if (var9 instanceof Short) {
            var1.putInt((String)var6, ((Short)var9).intValue());
         } else if (var9 instanceof Integer) {
            var1.putInt((String)var6, (Integer)var9);
         } else if (var9 instanceof Long) {
            var1.putInt((String)var6, (Long)var9);
         } else if (var9 instanceof Float) {
            var1.putFloat((String)var6, (Float)var9);
         } else if (var9 instanceof Double) {
            var1.putFloat((String)var6, (Double)var9);
         } else {
            if (!(var9 instanceof byte[])) {
               StringBuilder var7 = new StringBuilder();
               var7.append("Map values of this type are not supported: ");
               var7.append(var9.getClass().getSimpleName());
               throw new IllegalArgumentException(var7.toString());
            }

            var1.putBlob((String)var6, (byte[])var9);
         }
      }

      var1.endMap(var2, var4);
   }

   private void addValue(FlexBuffersBuilder var1, Object var2) {
      if (var2 instanceof Map) {
         this.addMap(var1, null, (Map<Object, Object>)var2);
      } else if (var2 instanceof List) {
         this.addVector(var1, null, (List<Object>)var2);
      } else if (var2 instanceof String) {
         var1.putString((String)var2);
      } else if (var2 instanceof Boolean) {
         var1.putBoolean((Boolean)var2);
      } else if (var2 instanceof Byte) {
         var1.putInt(((Byte)var2).intValue());
      } else if (var2 instanceof Short) {
         var1.putInt(((Short)var2).intValue());
      } else if (var2 instanceof Integer) {
         var1.putInt((Integer)var2);
      } else if (var2 instanceof Long) {
         var1.putInt((Long)var2);
      } else if (var2 instanceof Float) {
         var1.putFloat((Float)var2);
      } else if (var2 instanceof Double) {
         var1.putFloat((Double)var2);
      } else {
         if (!(var2 instanceof byte[])) {
            StringBuilder var3 = new StringBuilder();
            var3.append("Values of this type are not supported: ");
            var3.append(var2.getClass().getSimpleName());
            throw new IllegalArgumentException(var3.toString());
         }

         var1.putBlob((byte[])var2);
      }
   }

   private void addVector(FlexBuffersBuilder var1, String var2, List<Object> var3) {
      int var4 = var1.startVector();

      for (Object var7 : var3) {
         if (var7 == null) {
            throw new IllegalArgumentException("List elements must not be null");
         }

         if (var7 instanceof Map) {
            this.addMap(var1, null, (Map<Object, Object>)var7);
         } else if (var7 instanceof List) {
            this.addVector(var1, null, (List<Object>)var7);
         } else if (var7 instanceof String) {
            var1.putString((String)var7);
         } else if (var7 instanceof Boolean) {
            var1.putBoolean((Boolean)var7);
         } else if (var7 instanceof Byte) {
            var1.putInt(((Byte)var7).intValue());
         } else if (var7 instanceof Short) {
            var1.putInt(((Short)var7).intValue());
         } else if (var7 instanceof Integer) {
            var1.putInt((Integer)var7);
         } else if (var7 instanceof Long) {
            var1.putInt((Long)var7);
         } else if (var7 instanceof Float) {
            var1.putFloat((Float)var7);
         } else if (var7 instanceof Double) {
            var1.putFloat((Double)var7);
         } else {
            if (!(var7 instanceof byte[])) {
               StringBuilder var6 = new StringBuilder();
               var6.append("List values of this type are not supported: ");
               var6.append(var7.getClass().getSimpleName());
               throw new IllegalArgumentException(var6.toString());
            }

            var1.putBlob((byte[])var7);
         }
      }

      var1.endVector(var2, var4, false, false);
   }

   private List<Object> buildList(FlexBuffers.Vector var1) {
      int var3 = var1.size();
      ArrayList var6 = new ArrayList(var3);
      Boolean var5 = null;
      int var2 = 0;

      while (var2 < var3) {
         FlexBuffers.Reference var7 = var1.get(var2);
         Boolean var4;
         if (var7.isMap()) {
            var6.add(this.buildMap(var7.asMap()));
            var4 = var5;
         } else if (var7.isVector()) {
            var6.add(this.buildList(var7.asVector()));
            var4 = var5;
         } else if (var7.isString()) {
            var6.add(var7.asString());
            var4 = var5;
         } else if (var7.isBoolean()) {
            var6.add(var7.asBoolean());
            var4 = var5;
         } else if (var7.isInt()) {
            var4 = var5;
            if (var5 == null) {
               var4 = this.shouldRestoreAsLong(var7);
            }

            if (var4) {
               var6.add(var7.asLong());
            } else {
               var6.add(var7.asInt());
            }
         } else if (var7.isFloat()) {
            var6.add(var7.asFloat());
            var4 = var5;
         } else {
            if (!var7.isBlob()) {
               StringBuilder var8 = new StringBuilder();
               var8.append("List values of this type are not supported: ");
               var8.append(var7.getClass().getSimpleName());
               throw new IllegalArgumentException(var8.toString());
            }

            var6.add(var7.asBlob().getBytes());
            var4 = var5;
         }

         var2++;
         var5 = var4;
      }

      return var6;
   }

   private Map<Object, Object> buildMap(FlexBuffers.Map var1) {
      int var3 = var1.size();
      FlexBuffers.KeyVector var4 = var1.keys();
      FlexBuffers.Vector var6 = var1.values();
      HashMap var7 = new HashMap((int)((double)var3 / 0.75 + 1.0));

      for (int var2 = 0; var2 < var3; var2++) {
         Object var5 = this.convertToKey(var4.get(var2).toString());
         FlexBuffers.Reference var8 = var6.get(var2);
         if (var8.isMap()) {
            var7.put(var5, this.buildMap(var8.asMap()));
         } else if (var8.isVector()) {
            var7.put(var5, this.buildList(var8.asVector()));
         } else if (var8.isString()) {
            var7.put(var5, var8.asString());
         } else if (var8.isBoolean()) {
            var7.put(var5, var8.asBoolean());
         } else if (var8.isInt()) {
            if (this.shouldRestoreAsLong(var8)) {
               var7.put(var5, var8.asLong());
            } else {
               var7.put(var5, var8.asInt());
            }
         } else if (var8.isFloat()) {
            var7.put(var5, var8.asFloat());
         } else {
            if (!var8.isBlob()) {
               StringBuilder var9 = new StringBuilder();
               var9.append("Map values of this type are not supported: ");
               var9.append(var8.getClass().getSimpleName());
               throw new IllegalArgumentException(var9.toString());
            }

            var7.put(var5, var8.asBlob().getBytes());
         }
      }

      return var7;
   }

   protected void checkMapKeyType(Object var1) {
      if (!(var1 instanceof String)) {
         throw new IllegalArgumentException("Map keys must be String");
      }
   }

   public byte[] convertToDatabaseValue(Object var1) {
      if (var1 == null) {
         return null;
      } else {
         AtomicReference var4 = cachedBuilder;
         FlexBuffersBuilder var3 = (FlexBuffersBuilder)var4.getAndSet(null);
         FlexBuffersBuilder var2 = var3;
         if (var3 == null) {
            var2 = new FlexBuffersBuilder(new ArrayReadWriteBuf(512), 3);
         }

         this.addValue(var2, var1);
         var1 = var2.finish();
         byte[] var6 = new byte[var1.limit()];
         var1.get(var6);
         if (var1.limit() <= 262144) {
            var2.clear();
            var4.getAndSet(var2);
         }

         return var6;
      }
   }

   public Object convertToEntityProperty(byte[] var1) {
      if (var1 == null) {
         return null;
      } else {
         FlexBuffers.Reference var2 = FlexBuffers.getRoot(new ArrayReadWriteBuf(var1, var1.length));
         if (var2.isMap()) {
            return this.buildMap(var2.asMap());
         } else if (var2.isVector()) {
            return this.buildList(var2.asVector());
         } else if (var2.isString()) {
            return var2.asString();
         } else if (var2.isBoolean()) {
            return var2.asBoolean();
         } else if (var2.isInt()) {
            return this.shouldRestoreAsLong(var2) ? var2.asLong() : var2.asInt();
         } else if (var2.isFloat()) {
            return var2.asFloat();
         } else if (var2.isBlob()) {
            return var2.asBlob().getBytes();
         } else {
            StringBuilder var3 = new StringBuilder();
            var3.append("FlexBuffers type is not supported: ");
            var3.append(var2.getType());
            throw new IllegalArgumentException(var3.toString());
         }
      }
   }

   Object convertToKey(String var1) {
      return var1;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   protected boolean shouldRestoreAsLong(FlexBuffers.Reference var1) {
      int var2;
      boolean var3;
      label26: {
         Exception var10000;
         label29: {
            Field var4;
            try {
               var4 = var1.getClass().getDeclaredField("parentWidth");
            } catch (Exception var6) {
               var10000 = var6;
               boolean var10001 = false;
               break label29;
            }

            var3 = true;

            try {
               var4.setAccessible(true);
               var2 = (Integer)var4.get(var1);
               break label26;
            } catch (Exception var5) {
               var10000 = var5;
               boolean var8 = false;
            }
         }

         Exception var7 = var10000;
         throw new RuntimeException("FlexMapConverter could not determine FlexBuffers integer bit width.", var7);
      }

      if (var2 != 8) {
         var3 = false;
      }

      return var3;
   }
}
