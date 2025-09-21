package com.hjq.gson.factory.element;

import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.internal.ObjectConstructor;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import com.hjq.gson.factory.GsonFactory;
import com.hjq.gson.factory.ParseExceptionCallback;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.Collection;

public class CollectionTypeAdapter<E> extends TypeAdapter<Collection<E>> {
   private final TypeAdapter<E> mElementTypeAdapter;
   private String mFieldName;
   private final ObjectConstructor<? extends Collection<E>> mObjectConstructor;
   private TypeToken<?> mTypeToken;

   public CollectionTypeAdapter(Gson var1, Type var2, TypeAdapter<E> var3, ObjectConstructor<? extends Collection<E>> var4) {
      this.mElementTypeAdapter = new TypeAdapterRuntimeTypeWrapper<>(var1, var3, var2);
      this.mObjectConstructor = var4;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   public Collection<E> read(JsonReader var1) throws IOException {
      JsonToken var2 = var1.peek();
      Collection var4 = this.mObjectConstructor.construct();
      if (var2 == JsonToken.NULL) {
         var1.nextNull();
         return var4;
      } else if (var2 != JsonToken.BEGIN_ARRAY) {
         var1.skipValue();
         ParseExceptionCallback var7 = GsonFactory.getParseExceptionCallback();
         if (var7 != null) {
            var7.onParseObjectException(this.mTypeToken, this.mFieldName, var2);
         }

         return var4;
      } else {
         var1.beginArray();

         while (var1.hasNext()) {
            var2 = null;

            IllegalArgumentException var10000;
            label49: {
               JsonToken var3;
               try {
                  var3 = var1.peek();
               } catch (IllegalArgumentException var6) {
                  var10000 = var6;
                  boolean var10001 = false;
                  break label49;
               }

               var2 = var3;

               try {
                  var4.add(this.mElementTypeAdapter.read(var1));
                  continue;
               } catch (IllegalArgumentException var5) {
                  var10000 = var5;
                  boolean var11 = false;
               }
            }

            IllegalArgumentException var9 = var10000;
            var9.printStackTrace();
            ParseExceptionCallback var10 = GsonFactory.getParseExceptionCallback();
            if (var10 != null) {
               var10.onParseListItemException(this.mTypeToken, this.mFieldName, var2);
            }
         }

         var1.endArray();
         return var4;
      }
   }

   public void setReflectiveType(TypeToken<?> var1, String var2) {
      this.mTypeToken = var1;
      this.mFieldName = var2;
   }

   public void write(JsonWriter var1, Collection<E> var2) throws IOException {
      if (var2 == null) {
         var1.nullValue();
      } else {
         var1.beginArray();

         for (Object var3 : var2) {
            this.mElementTypeAdapter.write(var1, (E)var3);
         }

         var1.endArray();
      }
   }
}
