package com.hjq.gson.factory.element;

import com.google.gson.JsonSyntaxException;
import com.google.gson.TypeAdapter;
import com.google.gson.internal.ObjectConstructor;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import com.hjq.gson.factory.GsonFactory;
import com.hjq.gson.factory.ParseExceptionCallback;
import java.io.IOException;
import java.util.Map;

public class ReflectiveTypeAdapter<T> extends TypeAdapter<T> {
   private final Map<String, ReflectiveFieldBound> mBoundFields;
   private final ObjectConstructor<T> mConstructor;
   private String mFieldName;
   private TypeToken<?> mTypeToken;

   public ReflectiveTypeAdapter(ObjectConstructor<T> var1, Map<String, ReflectiveFieldBound> var2) {
      this.mConstructor = var1;
      this.mBoundFields = var2;
   }

   @Override
   public T read(JsonReader var1) throws IOException {
      JsonToken var2 = var1.peek();
      if (var2 == JsonToken.NULL) {
         var1.nextNull();
         return null;
      } else if (var2 != JsonToken.BEGIN_OBJECT) {
         var1.skipValue();
         ParseExceptionCallback var9 = GsonFactory.getParseExceptionCallback();
         if (var9 != null) {
            var9.onParseObjectException(this.mTypeToken, this.mFieldName, var2);
         }

         return null;
      } else {
         var2 = this.mConstructor.construct();
         var1.beginObject();

         while (var1.hasNext()) {
            String var3 = var1.nextName();
            ReflectiveFieldBound var4 = this.mBoundFields.get(var3);
            if (var4 != null && var4.isDeserialized()) {
               JsonToken var11 = var1.peek();

               try {
                  var4.read(var1, var2);
               } catch (IllegalStateException var6) {
                  throw new JsonSyntaxException(var6);
               } catch (IllegalAccessException var7) {
                  throw new AssertionError(var7);
               } catch (IllegalArgumentException var8) {
                  var8.printStackTrace();
                  ParseExceptionCallback var5 = GsonFactory.getParseExceptionCallback();
                  if (var5 != null) {
                     var5.onParseObjectException(TypeToken.get(var2.getClass()), var4.getFieldName(), var11);
                  }
               }
            } else {
               var1.skipValue();
            }
         }

         var1.endObject();
         return (T)var2;
      }
   }

   public void setReflectiveType(TypeToken<?> var1, String var2) {
      this.mTypeToken = var1;
      this.mFieldName = var2;
   }

   @Override
   public void write(JsonWriter var1, T var2) throws IOException {
      if (var2 == null) {
         var1.nullValue();
      } else {
         var1.beginObject();

         for (ReflectiveFieldBound var4 : this.mBoundFields.values()) {
            try {
               if (var4.writeField(var2)) {
                  var1.name(var4.getFieldName());
                  var4.write(var1, var2);
               }
            } catch (IllegalAccessException var5) {
               throw new AssertionError(var5);
            }
         }

         var1.endObject();
      }
   }
}
