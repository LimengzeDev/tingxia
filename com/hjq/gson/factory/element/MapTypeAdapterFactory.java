package com.hjq.gson.factory.element;

import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.TypeAdapterFactory;
import com.google.gson.internal.$Gson$Types;
import com.google.gson.internal.ObjectConstructor;
import com.google.gson.internal.bind.TypeAdapters;
import com.google.gson.reflect.TypeToken;
import com.hjq.gson.factory.constructor.MainConstructor;
import java.lang.reflect.Type;
import java.util.Map;

public class MapTypeAdapterFactory implements TypeAdapterFactory {
   final boolean mComplexMapKeySerialization;
   private final MainConstructor mMainConstructor;

   public MapTypeAdapterFactory(MainConstructor var1, boolean var2) {
      this.mMainConstructor = var1;
      this.mComplexMapKeySerialization = var2;
   }

   private TypeAdapter<?> getKeyAdapter(Gson var1, Type var2) {
      TypeAdapter var3;
      if (var2 != boolean.class && var2 != Boolean.class) {
         var3 = var1.getAdapter(TypeToken.get(var2));
      } else {
         var3 = TypeAdapters.BOOLEAN_AS_STRING;
      }

      return var3;
   }

   @Override
   public <T> TypeAdapter<T> create(Gson var1, TypeToken<T> var2) {
      Type var3 = var2.getType();
      if (!Map.class.isAssignableFrom(var2.getRawType())) {
         return null;
      } else {
         Type[] var8 = $Gson$Types.getMapKeyAndValueTypes(var3, $Gson$Types.getRawType(var3));
         TypeAdapter var4 = this.getKeyAdapter(var1, var8[0]);
         TypeAdapter var5 = var1.getAdapter(TypeToken.get(var8[1]));
         ObjectConstructor var6 = this.mMainConstructor.get(var1, var2);
         MapTypeAdapter var7 = new MapTypeAdapter(var1, var8[0], var4, var8[1], var5, var6, this.mComplexMapKeySerialization);
         var7.setReflectiveType(var2, null);
         return var7;
      }
   }
}
