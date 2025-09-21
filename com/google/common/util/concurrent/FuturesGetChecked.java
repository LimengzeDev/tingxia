package com.google.common.util.concurrent;

import com.google.common.base.Function;
import com.google.common.base.Preconditions;
import com.google.common.collect.Ordering;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import javax.annotation.CheckForNull;

@ElementTypesAreNonnullByDefault
final class FuturesGetChecked {
   private static final Ordering<Constructor<?>> WITH_STRING_PARAM_FIRST = Ordering.<Boolean>natural().onResultOf(new Function<Constructor<?>, Boolean>() {
      public Boolean apply(Constructor<?> var1) {
         return Arrays.asList(var1.getParameterTypes()).contains(String.class);
      }
   }).reverse();

   private FuturesGetChecked() {
   }

   private static FuturesGetChecked.GetCheckedTypeValidator bestGetCheckedTypeValidator() {
      return FuturesGetChecked.GetCheckedTypeValidatorHolder.BEST_VALIDATOR;
   }

   static void checkExceptionClassValidity(Class<? extends Exception> var0) {
      Preconditions.checkArgument(isCheckedException(var0), "Futures.getChecked exception type (%s) must not be a RuntimeException", var0);
      Preconditions.checkArgument(
         hasConstructorUsableByGetChecked(var0),
         "Futures.getChecked exception type (%s) must be an accessible class with an accessible constructor whose parameters (if any) must be of type String and/or Throwable",
         var0
      );
   }

   @ParametricNullness
   static <V, X extends Exception> V getChecked(FuturesGetChecked.GetCheckedTypeValidator var0, Future<V> var1, Class<X> var2) throws X {
      var0.validateClass(var2);

      try {
         return (V)var1.get();
      } catch (InterruptedException var3) {
         Thread.currentThread().interrupt();
         throw newWithCause(var2, var3);
      } catch (ExecutionException var4) {
         wrapAndThrowExceptionOrError(var4.getCause(), var2);
         throw new AssertionError();
      }
   }

   @ParametricNullness
   static <V, X extends Exception> V getChecked(Future<V> var0, Class<X> var1) throws X {
      return getChecked(bestGetCheckedTypeValidator(), var0, var1);
   }

   @ParametricNullness
   static <V, X extends Exception> V getChecked(Future<V> var0, Class<X> var1, long var2, TimeUnit var4) throws X {
      bestGetCheckedTypeValidator().validateClass(var1);

      try {
         return (V)var0.get(var2, var4);
      } catch (InterruptedException var5) {
         Thread.currentThread().interrupt();
         throw newWithCause(var1, var5);
      } catch (TimeoutException var6) {
         throw newWithCause(var1, var6);
      } catch (ExecutionException var7) {
         wrapAndThrowExceptionOrError(var7.getCause(), var1);
         throw new AssertionError();
      }
   }

   private static boolean hasConstructorUsableByGetChecked(Class<? extends Exception> var0) {
      try {
         Exception var1 = new Exception();
         newWithCause(var0, var1);
         return true;
      } catch (Exception var2) {
         return false;
      }
   }

   static boolean isCheckedException(Class<? extends Exception> var0) {
      return RuntimeException.class.isAssignableFrom(var0) ^ true;
   }

   @CheckForNull
   private static <X> X newFromConstructor(Constructor<X> var0, Throwable var1) {
      Class[] var4 = var0.getParameterTypes();
      Object[] var5 = new Object[var4.length];

      for (int var2 = 0; var2 < var4.length; var2++) {
         Class var3 = var4[var2];
         if (var3.equals(String.class)) {
            var5[var2] = var1.toString();
         } else {
            if (!var3.equals(Throwable.class)) {
               return null;
            }

            var5[var2] = var1;
         }
      }

      try {
         return (X)var0.newInstance(var5);
      } catch (InstantiationException | IllegalAccessException | InvocationTargetException | IllegalArgumentException var6) {
         return null;
      }
   }

   private static <X extends Exception> X newWithCause(Class<X> var0, Throwable var1) {
      Iterator var3 = preferringStrings(Arrays.asList((Constructor<X>[])var0.getConstructors())).iterator();

      while (var3.hasNext()) {
         Exception var2 = newFromConstructor((Constructor<Exception>)var3.next(), var1);
         if (var2 != null) {
            if (var2.getCause() == null) {
               var2.initCause(var1);
            }

            return (X)var2;
         }
      }

      String var4 = String.valueOf(var0);
      StringBuilder var5 = new StringBuilder(String.valueOf(var4).length() + 82);
      var5.append("No appropriate constructor for exception of type ");
      var5.append(var4);
      var5.append(" in response to chained exception");
      throw new IllegalArgumentException(var5.toString(), var1);
   }

   private static <X extends Exception> List<Constructor<X>> preferringStrings(List<Constructor<X>> var0) {
      return WITH_STRING_PARAM_FIRST.sortedCopy(var0);
   }

   static FuturesGetChecked.GetCheckedTypeValidator weakSetValidator() {
      return FuturesGetChecked.GetCheckedTypeValidatorHolder.WeakSetValidator.INSTANCE;
   }

   private static <X extends Exception> void wrapAndThrowExceptionOrError(Throwable var0, Class<X> var1) throws X {
      if (!(var0 instanceof Error)) {
         if (var0 instanceof RuntimeException) {
            throw new UncheckedExecutionException(var0);
         } else {
            throw newWithCause(var1, var0);
         }
      } else {
         throw new ExecutionError((Error)var0);
      }
   }

   interface GetCheckedTypeValidator {
      void validateClass(Class<? extends Exception> var1);
   }

   static class GetCheckedTypeValidatorHolder {
      static final FuturesGetChecked.GetCheckedTypeValidator BEST_VALIDATOR = getBestValidator();

      static FuturesGetChecked.GetCheckedTypeValidator getBestValidator() {
         return FuturesGetChecked.weakSetValidator();
      }

      static enum WeakSetValidator implements FuturesGetChecked.GetCheckedTypeValidator {
         INSTANCE;

         private static final FuturesGetChecked.GetCheckedTypeValidatorHolder.WeakSetValidator[] $VALUES = $values();
         private static final Set<WeakReference<Class<? extends Exception>>> validClasses = new CopyOnWriteArraySet<>();

         @Override
         public void validateClass(Class<? extends Exception> var1) {
            Iterator var2 = validClasses.iterator();

            while (var2.hasNext()) {
               if (var1.equals(((WeakReference)var2.next()).get())) {
                  return;
               }
            }

            FuturesGetChecked.checkExceptionClassValidity(var1);
            Set var3 = validClasses;
            if (var3.size() > 1000) {
               var3.clear();
            }

            var3.add(new WeakReference<>(var1));
         }
      }
   }
}
