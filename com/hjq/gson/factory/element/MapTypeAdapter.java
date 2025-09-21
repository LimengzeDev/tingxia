package com.hjq.gson.factory.element;

import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;
import com.google.gson.TypeAdapter;
import com.google.gson.internal.JsonReaderInternalAccess;
import com.google.gson.internal.ObjectConstructor;
import com.google.gson.internal.Streams;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import com.hjq.gson.factory.GsonFactory;
import com.hjq.gson.factory.ParseExceptionCallback;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.Map.Entry;

public class MapTypeAdapter<K, V> extends TypeAdapter<Map<K, V>> {
   private final boolean mComplexMapKeySerialization;
   private final ObjectConstructor<? extends Map<K, V>> mConstructor;
   private String mFieldName;
   private final TypeAdapter<K> mKeyTypeAdapter;
   private TypeToken<?> mTypeToken;
   private final TypeAdapter<V> mValueTypeAdapter;

   public MapTypeAdapter(Gson var1, Type var2, TypeAdapter<K> var3, Type var4, TypeAdapter<V> var5, ObjectConstructor<? extends Map<K, V>> var6, boolean var7) {
      this.mKeyTypeAdapter = new TypeAdapterRuntimeTypeWrapper<>(var1, var3, var2);
      this.mValueTypeAdapter = new TypeAdapterRuntimeTypeWrapper<>(var1, var5, var4);
      this.mConstructor = var6;
      this.mComplexMapKeySerialization = var7;
   }

   private String keyToString(JsonElement var1) {
      if (var1.isJsonPrimitive()) {
         JsonPrimitive var2 = var1.getAsJsonPrimitive();
         if (var2.isNumber()) {
            return String.valueOf(var2.getAsNumber());
         } else if (var2.isBoolean()) {
            return Boolean.toString(var2.getAsBoolean());
         } else if (var2.isString()) {
            return var2.getAsString();
         } else {
            throw new AssertionError();
         }
      } else if (var1.isJsonNull()) {
         return "null";
      } else {
         throw new AssertionError();
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   public Map<K, V> read(JsonReader var1) throws IOException {
      JsonToken var2 = var1.peek();
      Map var6 = this.mConstructor.construct();
      if (var2 == JsonToken.NULL) {
         var1.nextNull();
         return var6;
      } else {
         if (var2 == JsonToken.BEGIN_ARRAY) {
            var1.beginArray();

            while (var1.hasNext()) {
               if (var1.peek() == JsonToken.BEGIN_ARRAY) {
                  var1.beginArray();
                  var6.put(this.mKeyTypeAdapter.read(var1), this.mValueTypeAdapter.read(var1));
                  var1.endArray();
               } else {
                  var1.skipValue();
                  ParseExceptionCallback var3 = GsonFactory.getParseExceptionCallback();
                  if (var3 != null) {
                     var3.onParseObjectException(this.mTypeToken, this.mFieldName, var2);
                  }
               }
            }

            var1.endArray();
         } else if (var2 == JsonToken.BEGIN_OBJECT) {
            var1.beginObject();

            while (var1.hasNext()) {
               JsonReaderInternalAccess.INSTANCE.promoteNameToValue(var1);
               var2 = null;
               IllegalArgumentException var13 = null;

               JsonToken var4;
               label78: {
                  Object var5;
                  try {
                     var5 = this.mKeyTypeAdapter.read(var1);
                  } catch (IllegalArgumentException var9) {
                     var13 = var9;
                     var4 = null;
                     break label78;
                  }

                  var2 = var13;

                  IllegalArgumentException var10000;
                  label79: {
                     try {
                        var15 = var1.peek();
                     } catch (IllegalArgumentException var8) {
                        var10000 = var8;
                        boolean var10001 = false;
                        break label79;
                     }

                     var2 = var15;

                     try {
                        var6.put(var5, this.mValueTypeAdapter.read(var1));
                        continue;
                     } catch (IllegalArgumentException var7) {
                        var10000 = var7;
                        boolean var17 = false;
                     }
                  }

                  var13 = var10000;
                  var4 = var2;
                  var2 = (JsonToken)var5;
               }

               var13.printStackTrace();
               ParseExceptionCallback var16 = GsonFactory.getParseExceptionCallback();
               if (var16 != null) {
                  var16.onParseMapItemException(this.mTypeToken, this.mFieldName, String.valueOf(var2), var4);
               }
            }

            var1.endObject();
         } else {
            var1.skipValue();
            ParseExceptionCallback var10 = GsonFactory.getParseExceptionCallback();
            if (var10 != null) {
               var10.onParseObjectException(this.mTypeToken, this.mFieldName, var2);
            }
         }

         return var6;
      }
   }

   public void setReflectiveType(TypeToken<?> var1, String var2) {
      this.mTypeToken = var1;
      this.mFieldName = var2;
   }

   public void write(JsonWriter var1, Map<K, V> var2) throws IOException {
      if (var2 == null) {
         var1.nullValue();
      } else if (!this.mComplexMapKeySerialization) {
         var1.beginObject();

         for (Entry var17 : var2.entrySet()) {
            var1.name(String.valueOf(var17.getKey()));
            this.mValueTypeAdapter.write(var1, (V)var17.getValue());
         }

         var1.endObject();
      } else {
         ArrayList var8 = new ArrayList(var2.size());
         ArrayList var7 = new ArrayList(var2.size());
         Iterator var11 = var2.entrySet().iterator();
         byte var5 = 0;
         byte var6 = 0;
         boolean var3 = false;

         while (var11.hasNext()) {
            Entry var9 = (Entry)var11.next();
            JsonElement var10 = this.mKeyTypeAdapter.toJsonTree((K)var9.getKey());
            var8.add(var10);
            var7.add(var9.getValue());
            boolean var4;
            if (!var10.isJsonArray() && !var10.isJsonObject()) {
               var4 = false;
            } else {
               var4 = true;
            }

            var3 |= var4;
         }

         if (var3) {
            var1.beginArray();
            int var15 = var8.size();

            for (int var13 = var6; var13 < var15; var13++) {
               var1.beginArray();
               Streams.write((JsonElement)var8.get(var13), var1);
               this.mValueTypeAdapter.write(var1, (V)var7.get(var13));
               var1.endArray();
            }

            var1.endArray();
         } else {
            var1.beginObject();
            int var16 = var8.size();

            for (int var14 = var5; var14 < var16; var14++) {
               var1.name(this.keyToString((JsonElement)var8.get(var14)));
               this.mValueTypeAdapter.write(var1, (V)var7.get(var14));
            }

            var1.endObject();
         }
      }
   }
}
