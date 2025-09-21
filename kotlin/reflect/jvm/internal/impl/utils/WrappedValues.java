package kotlin.reflect.jvm.internal.impl.utils;

public class WrappedValues {
   private static final Object NULL_VALUE = new Object() {
      @Override
      public String toString() {
         return "NULL_VALUE";
      }
   };
   public static volatile boolean throwWrappedProcessCanceledException = false;

   public static <V> Object escapeNull(V var0) {
      if (var0 == null) {
         var0 = NULL_VALUE;
         if (var0 == null) {
            $$$reportNull$$$0(1);
         }

         return var0;
      } else {
         if (var0 == null) {
            $$$reportNull$$$0(2);
         }

         return var0;
      }
   }

   public static Object escapeThrowable(Throwable var0) {
      if (var0 == null) {
         $$$reportNull$$$0(3);
      }

      return new WrappedValues.ThrowableWrapper(var0);
   }

   public static <V> V unescapeExceptionOrNull(Object var0) {
      if (var0 == null) {
         $$$reportNull$$$0(4);
      }

      return unescapeNull(unescapeThrowable(var0));
   }

   public static <V> V unescapeNull(Object var0) {
      if (var0 == null) {
         $$$reportNull$$$0(0);
      }

      Object var1 = var0;
      if (var0 == NULL_VALUE) {
         var1 = null;
      }

      return (V)var1;
   }

   public static <V> V unescapeThrowable(Object var0) {
      if (var0 instanceof WrappedValues.ThrowableWrapper) {
         var0 = ((WrappedValues.ThrowableWrapper)var0).getThrowable();
         if (throwWrappedProcessCanceledException && ExceptionUtilsKt.isProcessCanceledException(var0)) {
            throw new WrappedValues.WrappedProcessCanceledException(var0);
         } else {
            throw ExceptionUtilsKt.rethrow(var0);
         }
      } else {
         return (V)var0;
      }
   }

   private static final class ThrowableWrapper {
      private final Throwable throwable;

      private ThrowableWrapper(Throwable var1) {
         if (var1 == null) {
            $$$reportNull$$$0(0);
         }

         super();
         this.throwable = var1;
      }

      public Throwable getThrowable() {
         Throwable var1 = this.throwable;
         if (var1 == null) {
            $$$reportNull$$$0(1);
         }

         return var1;
      }

      @Override
      public String toString() {
         return this.throwable.toString();
      }
   }

   public static class WrappedProcessCanceledException extends RuntimeException {
      public WrappedProcessCanceledException(Throwable var1) {
         super("Rethrow stored exception", var1);
      }
   }
}
