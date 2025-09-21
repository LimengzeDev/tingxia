package kotlin.reflect.jvm.internal;

import java.lang.ref.SoftReference;
import kotlin.jvm.functions.Function0;

public class ReflectProperties {
   public static <T> ReflectProperties.LazyVal<T> lazy(Function0<T> var0) {
      if (var0 == null) {
         $$$reportNull$$$0(0);
      }

      return new ReflectProperties.LazyVal<>(var0);
   }

   public static <T> ReflectProperties.LazySoftVal<T> lazySoft(T var0, Function0<T> var1) {
      if (var1 == null) {
         $$$reportNull$$$0(1);
      }

      return new ReflectProperties.LazySoftVal<>((T)var0, var1);
   }

   public static <T> ReflectProperties.LazySoftVal<T> lazySoft(Function0<T> var0) {
      if (var0 == null) {
         $$$reportNull$$$0(2);
      }

      return lazySoft(null, var0);
   }

   public static class LazySoftVal<T> extends ReflectProperties.Val<T> implements Function0<T> {
      private final Function0<T> initializer;
      private volatile SoftReference<Object> value;

      public LazySoftVal(T var1, Function0<T> var2) {
         if (var2 == null) {
            $$$reportNull$$$0(0);
         }

         super();
         this.value = null;
         this.initializer = var2;
         if (var1 != null) {
            this.value = new SoftReference<>(this.escape((T)var1));
         }
      }

      @Override
      public T invoke() {
         SoftReference var1 = this.value;
         if (var1 != null) {
            Object var2 = var1.get();
            if (var2 != null) {
               return this.unescape(var2);
            }
         }

         Object var3 = this.initializer.invoke();
         this.value = new SoftReference<>(this.escape((T)var3));
         return (T)var3;
      }
   }

   public static class LazyVal<T> extends ReflectProperties.Val<T> {
      private final Function0<T> initializer;
      private volatile Object value;

      public LazyVal(Function0<T> var1) {
         if (var1 == null) {
            $$$reportNull$$$0(0);
         }

         super();
         this.value = null;
         this.initializer = var1;
      }

      @Override
      public T invoke() {
         Object var1 = this.value;
         if (var1 != null) {
            return this.unescape(var1);
         } else {
            var1 = this.initializer.invoke();
            this.value = this.escape((T)var1);
            return (T)var1;
         }
      }
   }

   public abstract static class Val<T> {
      private static final Object NULL_VALUE = new Object() {
      };

      protected Object escape(T var1) {
         Object var2 = var1;
         if (var1 == null) {
            var2 = NULL_VALUE;
         }

         return var2;
      }

      public final T getValue(Object var1, Object var2) {
         return this.invoke();
      }

      public abstract T invoke();

      protected T unescape(Object var1) {
         Object var2 = var1;
         if (var1 == NULL_VALUE) {
            var2 = null;
         }

         return (T)var2;
      }
   }
}
