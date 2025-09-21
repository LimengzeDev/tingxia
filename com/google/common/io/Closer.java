package com.google.common.io;

import com.google.common.base.Preconditions;
import com.google.common.base.Throwables;
import java.io.Closeable;
import java.io.IOException;
import java.lang.reflect.Method;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.annotation.CheckForNull;

@ElementTypesAreNonnullByDefault
public final class Closer implements Closeable {
   private static final Closer.Suppressor SUPPRESSOR;
   private final Deque<Closeable> stack = new ArrayDeque<>(4);
   final Closer.Suppressor suppressor;
   @CheckForNull
   private Throwable thrown;

   static {
      Closer.SuppressingSuppressor var1 = Closer.SuppressingSuppressor.tryCreate();
      Object var0 = var1;
      if (var1 == null) {
         var0 = Closer.LoggingSuppressor.INSTANCE;
      }

      SUPPRESSOR = (Closer.Suppressor)var0;
   }

   Closer(Closer.Suppressor var1) {
      this.suppressor = Preconditions.checkNotNull(var1);
   }

   public static Closer create() {
      return new Closer(SUPPRESSOR);
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public void close() throws IOException {
      Throwable var1 = this.thrown;

      while (!this.stack.isEmpty()) {
         Closeable var3 = this.stack.removeFirst();

         try {
            var3.close();
         } catch (Throwable var5) {
            if (var1 == null) {
               var1 = var5;
            } else {
               this.suppressor.suppress(var3, var1, var5);
            }
            continue;
         }
      }

      if (this.thrown == null && var1 != null) {
         Throwables.propagateIfPossible(var1, IOException.class);
         throw new AssertionError(var1);
      }
   }

   @ParametricNullness
   public <C extends Closeable> C register(@ParametricNullness C var1) {
      if (var1 != null) {
         this.stack.addFirst(var1);
      }

      return (C)var1;
   }

   public RuntimeException rethrow(Throwable var1) throws IOException {
      Preconditions.checkNotNull(var1);
      this.thrown = var1;
      Throwables.propagateIfPossible(var1, IOException.class);
      throw new RuntimeException(var1);
   }

   public <X extends Exception> RuntimeException rethrow(Throwable var1, Class<X> var2) throws IOException, X {
      Preconditions.checkNotNull(var1);
      this.thrown = var1;
      Throwables.propagateIfPossible(var1, IOException.class);
      Throwables.propagateIfPossible(var1, var2);
      throw new RuntimeException(var1);
   }

   public <X1 extends Exception, X2 extends Exception> RuntimeException rethrow(Throwable var1, Class<X1> var2, Class<X2> var3) throws IOException, X1, X2 {
      Preconditions.checkNotNull(var1);
      this.thrown = var1;
      Throwables.propagateIfPossible(var1, IOException.class);
      Throwables.propagateIfPossible(var1, var2, var3);
      throw new RuntimeException(var1);
   }

   static final class LoggingSuppressor implements Closer.Suppressor {
      static final Closer.LoggingSuppressor INSTANCE = new Closer.LoggingSuppressor();

      @Override
      public void suppress(Closeable var1, Throwable var2, Throwable var3) {
         Logger var4 = Closeables.logger;
         Level var7 = Level.WARNING;
         String var5 = String.valueOf(var1);
         StringBuilder var6 = new StringBuilder(String.valueOf(var5).length() + 42);
         var6.append("Suppressing exception thrown when closing ");
         var6.append(var5);
         var4.log(var7, var6.toString(), var3);
      }
   }

   static final class SuppressingSuppressor implements Closer.Suppressor {
      private final Method addSuppressed;

      private SuppressingSuppressor(Method var1) {
         this.addSuppressed = var1;
      }

      @CheckForNull
      static Closer.SuppressingSuppressor tryCreate() {
         Method var0;
         try {
            var0 = Throwable.class.getMethod("addSuppressed", Throwable.class);
         } finally {
            ;
         }

         return new Closer.SuppressingSuppressor(var0);
      }

      // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      @Override
      public void suppress(Closeable var1, Throwable var2, Throwable var3) {
         if (var2 != var3) {
            boolean var6 = false /* VF: Semaphore variable */;

            try {
               var6 = true;
               this.addSuppressed.invoke(var2, var3);
               var6 = false;
            } finally {
               if (var6) {
                  Closer.LoggingSuppressor.INSTANCE.suppress(var1, var2, var3);
                  return;
               }
            }
         }
      }
   }

   interface Suppressor {
      void suppress(Closeable var1, Throwable var2, Throwable var3);
   }
}
