package com.hjq.gson.factory.element;

import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.TypeAdapterFactory;
import com.google.gson.internal.$Gson$Types;
import com.google.gson.reflect.TypeToken;
import com.hjq.gson.factory.constructor.MainConstructor;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;
import java.util.Collection;

public class CollectionTypeAdapterFactory implements TypeAdapterFactory {
   private final MainConstructor mMainConstructor;

   public CollectionTypeAdapterFactory(MainConstructor var1) {
      this.mMainConstructor = var1;
   }

   @Override
   public <T> TypeAdapter<T> create(Gson var1, TypeToken<T> var2) {
      Type var4 = var2.getType();
      Class var3 = var2.getRawType();
      if (ReflectiveTypeUtils.containsClass(var3)) {
         return null;
      } else if (!(var2.getType() instanceof GenericArrayType) && (!(var2.getType() instanceof Class) || !((Class)var2.getType()).isArray())) {
         if (!Collection.class.isAssignableFrom(var3)) {
            return null;
         } else {
            Type var6 = $Gson$Types.getCollectionElementType(var4, var3);
            CollectionTypeAdapter var5 = new CollectionTypeAdapter<>(var1, var6, var1.getAdapter(TypeToken.get(var6)), this.mMainConstructor.get(var1, var2));
            var5.setReflectiveType(var2, null);
            return var5;
         }
      } else {
         return null;
      }
   }
}
