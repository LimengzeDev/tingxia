package com.hjq.gson.factory.constructor;

import com.google.gson.Gson;
import com.google.gson.internal.ObjectConstructor;
import com.google.gson.internal.UnsafeAllocator;

public final class ReflectSafeCreatorConstructor<T> implements ObjectConstructor<T> {
   private final ObjectConstructor<T> mKotlinDataClassDefaultValueConstructor;
   private final Class<? super T> mRawType;

   public ReflectSafeCreatorConstructor(MainConstructor var1, Gson var2, Class<? super T> var3) {
      this.mRawType = var3;
      this.mKotlinDataClassDefaultValueConstructor = new KotlinDataClassDefaultValueConstructor<>(var1, var2, var3);
   }

   @Override
   public T construct() {
      Object var1 = this.mKotlinDataClassDefaultValueConstructor.construct();
      if (var1 != null) {
         return (T)var1;
      } else {
         try {
            return UnsafeAllocator.INSTANCE.newInstance((Class<T>)this.mRawType);
         } catch (Exception var3) {
            StringBuilder var2 = new StringBuilder();
            var2.append("Unable to create instance of ");
            var2.append(this.mRawType);
            var2.append(". Registering an InstanceCreator or a TypeAdapter for this type, or adding a no-args constructor may fix this problem.");
            throw new RuntimeException(var2.toString(), var3);
         }
      }
   }
}
