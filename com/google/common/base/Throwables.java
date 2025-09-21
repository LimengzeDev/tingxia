package com.google.common.base;

import java.io.PrintWriter;
import java.io.StringWriter;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import javax.annotation.CheckForNull;

@ElementTypesAreNonnullByDefault
public final class Throwables {
   private static final String JAVA_LANG_ACCESS_CLASSNAME = "sun.misc.JavaLangAccess";
   static final String SHARED_SECRETS_CLASSNAME = "sun.misc.SharedSecrets";
   @CheckForNull
   private static final Method getStackTraceDepthMethod;
   @CheckForNull
   private static final Method getStackTraceElementMethod;
   @CheckForNull
   private static final Object jla;

   static {
      Object var2 = getJLA();
      jla = var2;
      Object var1 = null;
      Method var0;
      if (var2 == null) {
         var0 = null;
      } else {
         var0 = getGetMethod();
      }

      getStackTraceElementMethod = var0;
      if (var2 == null) {
         var0 = (Method)var1;
      } else {
         var0 = getSizeMethod(var2);
      }

      getStackTraceDepthMethod = var0;
   }

   private Throwables() {
   }

   public static List<Throwable> getCausalChain(Throwable var0) {
      Preconditions.checkNotNull(var0);
      ArrayList var4 = new ArrayList(4);
      var4.add(var0);
      boolean var1 = false;
      Throwable var2 = var0;
      var0 = var0;

      while (true) {
         Throwable var3 = var2.getCause();
         if (var3 == null) {
            return Collections.unmodifiableList(var4);
         }

         var4.add(var3);
         if (var3 == var0) {
            throw new IllegalArgumentException("Loop in causal chain detected.", var3);
         }

         var2 = var0;
         if (var1) {
            var2 = var0.getCause();
         }

         var1 ^= true;
         var0 = var2;
         var2 = var3;
      }
   }

   @CheckForNull
   public static <X extends Throwable> X getCauseAs(Throwable var0, Class<X> var1) {
      try {
         return (X)var1.cast(var0.getCause());
      } catch (ClassCastException var2) {
         var2.initCause(var0);
         throw var2;
      }
   }

   @CheckForNull
   private static Method getGetMethod() {
      return getJlaMethod("getStackTraceElement", Throwable.class, int.class);
   }

   @CheckForNull
   private static Object getJLA() {
      ThreadDeath var0 = null;

      try {
         return Class.forName("sun.misc.SharedSecrets", false, null).getMethod("getJavaLangAccess").invoke(null);
      } catch (ThreadDeath var4) {
         var0 = var4;
      } finally {
         return var0;
      }

      throw var0;
   }

   @CheckForNull
   private static Method getJlaMethod(String var0, Class<?>... var1) throws ThreadDeath {
      try {
         return Class.forName("sun.misc.JavaLangAccess", false, null).getMethod(var0, var1);
      } catch (ThreadDeath var4) {
         var6 = var4;
      } finally {
         ;
      }

      throw var6;
   }

   public static Throwable getRootCause(Throwable var0) {
      boolean var1 = false;
      Throwable var2 = var0;
      var0 = var0;

      while (true) {
         Throwable var3 = var2.getCause();
         if (var3 == null) {
            return var2;
         }

         if (var3 == var0) {
            throw new IllegalArgumentException("Loop in causal chain detected.", var3);
         }

         var2 = var0;
         if (var1) {
            var2 = var0.getCause();
         }

         var1 ^= true;
         var0 = var2;
         var2 = var3;
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   @CheckForNull
   private static Method getSizeMethod(Object var0) {
      Method var2;
      try {
         var2 = getJlaMethod("getStackTraceDepth", Throwable.class);
      } catch (IllegalAccessException | InvocationTargetException | UnsupportedOperationException var4) {
         boolean var10001 = false;
         return null;
      }

      if (var2 == null) {
         return null;
      } else {
         try {
            Throwable var1 = new Throwable();
            var2.invoke(var0, var1);
            return var2;
         } catch (IllegalAccessException | InvocationTargetException | UnsupportedOperationException var3) {
            boolean var5 = false;
            return null;
         }
      }
   }

   public static String getStackTraceAsString(Throwable var0) {
      StringWriter var1 = new StringWriter();
      var0.printStackTrace(new PrintWriter(var1));
      return var1.toString();
   }

   private static Object invokeAccessibleNonThrowingMethod(Method var0, Object var1, Object... var2) {
      try {
         return var0.invoke(var1, var2);
      } catch (IllegalAccessException var3) {
         throw new RuntimeException(var3);
      } catch (InvocationTargetException var4) {
         throw propagate(var4.getCause());
      }
   }

   private static List<StackTraceElement> jlaStackTrace(Throwable var0) {
      Preconditions.checkNotNull(var0);
      return new AbstractList<StackTraceElement>(var0) {
         final Throwable val$t;

         {
            this.val$t = var1;
         }

         public StackTraceElement get(int var1) {
            Method var2 = Throwables.getStackTraceElementMethod;
            java.util.Objects.requireNonNull(var2);
            var2 = var2;
            Object var3 = Throwables.jla;
            java.util.Objects.requireNonNull(var3);
            return (StackTraceElement)Throwables.invokeAccessibleNonThrowingMethod(var2, var3, this.val$t, var1);
         }

         @Override
         public int size() {
            Method var1 = Throwables.getStackTraceDepthMethod;
            java.util.Objects.requireNonNull(var1);
            Method var2 = var1;
            var1 = (Method)Throwables.jla;
            java.util.Objects.requireNonNull(var1);
            return (Integer)Throwables.invokeAccessibleNonThrowingMethod(var2, var1, this.val$t);
         }
      };
   }

   public static List<StackTraceElement> lazyStackTrace(Throwable var0) {
      List var1;
      if (lazyStackTraceIsLazy()) {
         var1 = jlaStackTrace(var0);
      } else {
         var1 = Collections.unmodifiableList(Arrays.asList(var0.getStackTrace()));
      }

      return var1;
   }

   public static boolean lazyStackTraceIsLazy() {
      boolean var0;
      if (getStackTraceElementMethod != null && getStackTraceDepthMethod != null) {
         var0 = true;
      } else {
         var0 = false;
      }

      return var0;
   }

   @Deprecated
   public static RuntimeException propagate(Throwable var0) {
      throwIfUnchecked(var0);
      throw new RuntimeException(var0);
   }

   @Deprecated
   public static <X extends Throwable> void propagateIfInstanceOf(@CheckForNull Throwable var0, Class<X> var1) throws X {
      if (var0 != null) {
         throwIfInstanceOf(var0, var1);
      }
   }

   @Deprecated
   public static void propagateIfPossible(@CheckForNull Throwable var0) {
      if (var0 != null) {
         throwIfUnchecked(var0);
      }
   }

   public static <X extends Throwable> void propagateIfPossible(@CheckForNull Throwable var0, Class<X> var1) throws X {
      propagateIfInstanceOf(var0, var1);
      propagateIfPossible(var0);
   }

   public static <X1 extends Throwable, X2 extends Throwable> void propagateIfPossible(@CheckForNull Throwable var0, Class<X1> var1, Class<X2> var2) throws X1, X2 {
      Preconditions.checkNotNull(var2);
      propagateIfInstanceOf(var0, var1);
      propagateIfPossible(var0, var2);
   }

   public static <X extends Throwable> void throwIfInstanceOf(Throwable var0, Class<X> var1) throws X {
      Preconditions.checkNotNull(var0);
      if (var1.isInstance(var0)) {
         throw (Throwable)var1.cast(var0);
      }
   }

   public static void throwIfUnchecked(Throwable var0) {
      Preconditions.checkNotNull(var0);
      if (!(var0 instanceof RuntimeException)) {
         if (var0 instanceof Error) {
            throw (Error)var0;
         }
      } else {
         throw (RuntimeException)var0;
      }
   }
}
