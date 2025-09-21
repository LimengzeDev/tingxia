package com.google.common.base;

import java.io.Serializable;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.Map;
import java.util.WeakHashMap;
import javax.annotation.CheckForNull;

@ElementTypesAreNonnullByDefault
public final class Enums {
   private static final Map<Class<? extends Enum<?>>, Map<String, WeakReference<? extends Enum<?>>>> enumConstantCache = new WeakHashMap<>();

   private Enums() {
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static <T extends Enum<T>> Map<String, WeakReference<? extends Enum<?>>> getEnumConstants(Class<T> var0) {
      Map var3 = enumConstantCache;
      synchronized (var3){} // $VF: monitorenter 

      Throwable var10000;
      label128: {
         Map var2;
         try {
            var2 = (Map)var3.get(var0);
         } catch (Throwable var23) {
            var10000 = var23;
            boolean var10001 = false;
            break label128;
         }

         Map var1 = var2;
         if (var2 == null) {
            try {
               var1 = populateCache(var0);
            } catch (Throwable var22) {
               var10000 = var22;
               boolean var25 = false;
               break label128;
            }
         }

         label117:
         try {
            // $VF: monitorexit
            return var1;
         } catch (Throwable var21) {
            var10000 = var21;
            boolean var26 = false;
            break label117;
         }
      }

      while (true) {
         Throwable var24 = var10000;

         try {
            // $VF: monitorexit
            throw var24;
         } catch (Throwable var20) {
            var10000 = var20;
            boolean var27 = false;
            continue;
         }
      }
   }

   public static Field getField(Enum<?> var0) {
      Class var1 = var0.getDeclaringClass();

      try {
         return var1.getDeclaredField(var0.name());
      } catch (NoSuchFieldException var2) {
         throw new AssertionError(var2);
      }
   }

   public static <T extends Enum<T>> Optional<T> getIfPresent(Class<T> var0, String var1) {
      Preconditions.checkNotNull(var0);
      Preconditions.checkNotNull(var1);
      return Platform.getEnumIfPresent(var0, var1);
   }

   private static <T extends Enum<T>> Map<String, WeakReference<? extends Enum<?>>> populateCache(Class<T> var0) {
      HashMap var2 = new HashMap();

      for (Enum var3 : EnumSet.allOf(var0)) {
         var2.put(var3.name(), new WeakReference<>(var3));
      }

      enumConstantCache.put(var0, var2);
      return var2;
   }

   public static <T extends Enum<T>> Converter<String, T> stringConverter(Class<T> var0) {
      return new Enums.StringConverter<>(var0);
   }

   private static final class StringConverter<T extends Enum<T>> extends Converter<String, T> implements Serializable {
      private static final long serialVersionUID = 0L;
      private final Class<T> enumClass;

      StringConverter(Class<T> var1) {
         this.enumClass = Preconditions.checkNotNull(var1);
      }

      protected String doBackward(T var1) {
         return var1.name();
      }

      protected T doForward(String var1) {
         return Enum.valueOf(this.enumClass, var1);
      }

      @Override
      public boolean equals(@CheckForNull Object var1) {
         if (var1 instanceof Enums.StringConverter) {
            var1 = var1;
            return this.enumClass.equals(var1.enumClass);
         } else {
            return false;
         }
      }

      @Override
      public int hashCode() {
         return this.enumClass.hashCode();
      }

      @Override
      public String toString() {
         String var1 = this.enumClass.getName();
         StringBuilder var2 = new StringBuilder(String.valueOf(var1).length() + 29);
         var2.append("Enums.stringConverter(");
         var2.append(var1);
         var2.append(".class)");
         return var2.toString();
      }
   }
}
