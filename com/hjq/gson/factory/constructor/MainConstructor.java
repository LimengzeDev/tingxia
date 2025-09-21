package com.hjq.gson.factory.constructor;

import com.google.gson.Gson;
import com.google.gson.InstanceCreator;
import com.google.gson.ReflectionAccessFilter;
import com.google.gson.internal.ObjectConstructor;
import com.google.gson.internal.ReflectionAccessFilterHelper;
import com.google.gson.internal.reflect.ReflectionHelper;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Constructor;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Collection;
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.SortedMap;
import java.util.SortedSet;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.ConcurrentNavigableMap;

public final class MainConstructor {
   private final Map<Type, InstanceCreator<?>> mInstanceCreators;
   private final List<ReflectionAccessFilter> mReflectionFilters;
   private final boolean mUseJdkUnsafe;

   public MainConstructor(Map<Type, InstanceCreator<?>> var1, boolean var2, List<ReflectionAccessFilter> var3) {
      this.mInstanceCreators = var1;
      this.mUseJdkUnsafe = var2;
      this.mReflectionFilters = var3;
   }

   static String checkInstantiable(Class<?> var0) {
      int var1 = var0.getModifiers();
      if (Modifier.isInterface(var1)) {
         StringBuilder var3 = new StringBuilder();
         var3.append("Interfaces can't be instantiated! Register an InstanceCreator or a TypeAdapter for this type. Interface name: ");
         var3.append(var0.getName());
         return var3.toString();
      } else if (Modifier.isAbstract(var1)) {
         StringBuilder var2 = new StringBuilder();
         var2.append("Abstract classes can't be instantiated! Register an InstanceCreator or a TypeAdapter for this type. Class name: ");
         var2.append(var0.getName());
         return var2.toString();
      } else {
         return null;
      }
   }

   private static <T> ObjectConstructor<T> newDefaultConstructor(
      MainConstructor var0, Gson var1, Class<? super T> var2, ReflectionAccessFilter.FilterResult var3
   ) {
      if (Modifier.isAbstract(var2.getModifiers())) {
         return null;
      } else {
         boolean var5 = false;

         Constructor var6;
         try {
            var6 = var2.getDeclaredConstructor();
         } catch (NoSuchMethodException var7) {
            return null;
         }

         boolean var4;
         label35: {
            if (var3 != ReflectionAccessFilter.FilterResult.ALLOW) {
               var4 = var5;
               if (!ReflectionAccessFilterHelper.canAccess(var6, null)) {
                  break label35;
               }

               if (var3 == ReflectionAccessFilter.FilterResult.BLOCK_ALL) {
                  var4 = var5;
                  if (!Modifier.isPublic(var6.getModifiers())) {
                     break label35;
                  }
               }
            }

            var4 = true;
         }

         if (!var4) {
            StringBuilder var8 = new StringBuilder();
            var8.append("Unable to invoke no-args constructor of ");
            var8.append(var2);
            var8.append(
               "; constructor is not accessible and ReflectionAccessFilter does not permit making it accessible. Register an InstanceCreator or a TypeAdapter for this type, change the visibility of the constructor or adjust the access filter."
            );
            return new ExceptionConstructor<>(var8.toString());
         } else {
            if (var3 == ReflectionAccessFilter.FilterResult.ALLOW) {
               String var9 = ReflectionHelper.tryMakeAccessible(var6);
               if (var9 != null) {
                  return new ExceptionConstructor<>(var9);
               }
            }

            return new ReflectCreatorConstructor<>(var0, var1, var2, var6);
         }
      }
   }

   private static <T> ObjectConstructor<T> newDefaultImplementationConstructor(Type var0, Class<? super T> var1) {
      if (Collection.class.isAssignableFrom(var1)) {
         if (SortedSet.class.isAssignableFrom(var1)) {
            return SortedSetConstructor.getInstance();
         } else if (Set.class.isAssignableFrom(var1)) {
            return SetConstructor.getInstance();
         } else {
            return Queue.class.isAssignableFrom(var1) ? QueueConstructor.getInstance() : ListConstructor.getInstance();
         }
      } else if (Map.class.isAssignableFrom(var1)) {
         if (ConcurrentNavigableMap.class.isAssignableFrom(var1)) {
            return ConcurrentSkipListMapConstructor.getInstance();
         } else if (ConcurrentMap.class.isAssignableFrom(var1)) {
            return ConcurrentMapConstructor.getInstance();
         } else if (SortedMap.class.isAssignableFrom(var1)) {
            return SortedMapConstructor.getInstance();
         } else {
            return var0 instanceof ParameterizedType
                  && !String.class.isAssignableFrom(TypeToken.get(((ParameterizedType)var0).getActualTypeArguments()[0]).getRawType())
               ? LinkedHashMapConstructor.getInstance()
               : LinkedTreeMapConstructor.getInstance();
         }
      } else {
         return null;
      }
   }

   private static <T> ObjectConstructor<T> newSpecialCollectionConstructor(Type var0, Class<? super T> var1) {
      if (EnumSet.class.isAssignableFrom(var1)) {
         return new EnumSetConstructor<>(var0);
      } else {
         return var1 == EnumMap.class ? new EnumMapConstructor<>(var0) : null;
      }
   }

   private <T> ObjectConstructor<T> newUnsafeAllocator(Gson var1, Class<? super T> var2) {
      if (this.mUseJdkUnsafe) {
         return new ReflectSafeCreatorConstructor<>(this, var1, var2);
      } else {
         StringBuilder var3 = new StringBuilder();
         var3.append("Unable to create instance of ");
         var3.append(var2);
         var3.append(
            "; usage of JDK Unsafe is disabled. Registering an InstanceCreator or a TypeAdapter for this type, adding a no-args constructor, or enabling usage of JDK Unsafe may fix this problem."
         );
         return new ExceptionConstructor<>(var3.toString());
      }
   }

   public <T> ObjectConstructor<T> get(Gson var1, TypeToken<T> var2) {
      Type var3 = var2.getType();
      Class var7 = var2.getRawType();
      InstanceCreator var4 = this.mInstanceCreators.get(var3);
      if (var4 != null) {
         return new InstanceCreatorConstructor<>(var4, var3);
      } else {
         var4 = this.mInstanceCreators.get(var7);
         if (var4 != null) {
            return new InstanceCreatorConstructor<>(var4, var3);
         } else {
            ObjectConstructor var11 = newSpecialCollectionConstructor(var3, var7);
            if (var11 != null) {
               return var11;
            } else {
               ReflectionAccessFilter.FilterResult var12 = ReflectionAccessFilterHelper.getFilterResult(this.mReflectionFilters, var7);
               ObjectConstructor var5 = newDefaultConstructor(this, var1, var7, var12);
               if (var5 != null) {
                  return var5;
               } else {
                  ObjectConstructor var8 = newDefaultImplementationConstructor(var3, var7);
                  if (var8 != null) {
                     return var8;
                  } else {
                     String var9 = checkInstantiable(var7);
                     if (var9 != null) {
                        return new ExceptionConstructor<>(var9);
                     } else if (var12 == ReflectionAccessFilter.FilterResult.ALLOW) {
                        return this.newUnsafeAllocator(var1, var7);
                     } else {
                        StringBuilder var6 = new StringBuilder();
                        var6.append("Unable to create instance of ");
                        var6.append(var7);
                        var6.append(
                           "; ReflectionAccessFilter does not permit using reflection or Unsafe. Register an InstanceCreator or a TypeAdapter for this type or adjust the access filter to allow using reflection."
                        );
                        return new ExceptionConstructor<>(var6.toString());
                     }
                  }
               }
            }
         }
      }
   }

   @Override
   public String toString() {
      return this.mInstanceCreators.toString();
   }
}
