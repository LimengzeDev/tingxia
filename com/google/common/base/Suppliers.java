package com.google.common.base;

import java.io.Serializable;
import java.util.concurrent.TimeUnit;
import javax.annotation.CheckForNull;

@ElementTypesAreNonnullByDefault
public final class Suppliers {
   private Suppliers() {
   }

   public static <F, T> Supplier<T> compose(Function<? super F, T> var0, Supplier<F> var1) {
      return new Suppliers.SupplierComposition<>(var0, var1);
   }

   public static <T> Supplier<T> memoize(Supplier<T> var0) {
      if (!(var0 instanceof Suppliers.NonSerializableMemoizingSupplier) && !(var0 instanceof Suppliers.MemoizingSupplier)) {
         if (var0 instanceof Serializable) {
            var0 = new Suppliers.MemoizingSupplier(var0);
         } else {
            var0 = new Suppliers.NonSerializableMemoizingSupplier(var0);
         }

         return var0;
      } else {
         return var0;
      }
   }

   public static <T> Supplier<T> memoizeWithExpiration(Supplier<T> var0, long var1, TimeUnit var3) {
      return new Suppliers.ExpiringMemoizingSupplier<>(var0, var1, var3);
   }

   public static <T> Supplier<T> ofInstance(@ParametricNullness T var0) {
      return new Suppliers.SupplierOfInstance<>((T)var0);
   }

   public static <T> Function<Supplier<T>, T> supplierFunction() {
      return Suppliers.SupplierFunctionImpl.INSTANCE;
   }

   public static <T> Supplier<T> synchronizedSupplier(Supplier<T> var0) {
      return new Suppliers.ThreadSafeSupplier<>(var0);
   }

   static class ExpiringMemoizingSupplier<T> implements Supplier<T>, Serializable {
      private static final long serialVersionUID = 0L;
      final Supplier<T> delegate;
      final long durationNanos;
      transient volatile long expirationNanos;
      @CheckForNull
      transient volatile T value;

      ExpiringMemoizingSupplier(Supplier<T> var1, long var2, TimeUnit var4) {
         this.delegate = Preconditions.checkNotNull(var1);
         this.durationNanos = var4.toNanos(var2);
         boolean var5;
         if (var2 > 0L) {
            var5 = true;
         } else {
            var5 = false;
         }

         Preconditions.checkArgument(var5, "duration (%s %s) must be > 0", var2, var4);
      }

      @ParametricNullness
      @Override
      public T get() {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         //
         // Bytecode:
         // 00: aload 0
         // 01: getfield com/google/common/base/Suppliers$ExpiringMemoizingSupplier.expirationNanos J
         // 04: lstore 3
         // 05: invokestatic com/google/common/base/Platform.systemNanoTime ()J
         // 08: lstore 1
         // 09: lload 3
         // 0a: lconst_0
         // 0b: lcmp
         // 0c: ifeq 17
         // 0f: lload 1
         // 10: lload 3
         // 11: lsub
         // 12: lconst_0
         // 13: lcmp
         // 14: iflt 50
         // 17: aload 0
         // 18: monitorenter
         // 19: lload 3
         // 1a: aload 0
         // 1b: getfield com/google/common/base/Suppliers$ExpiringMemoizingSupplier.expirationNanos J
         // 1e: lcmp
         // 1f: ifne 4e
         // 22: aload 0
         // 23: getfield com/google/common/base/Suppliers$ExpiringMemoizingSupplier.delegate Lcom/google/common/base/Supplier;
         // 26: invokeinterface com/google/common/base/Supplier.get ()Ljava/lang/Object; 1
         // 2b: astore 5
         // 2d: aload 0
         // 2e: aload 5
         // 30: putfield com/google/common/base/Suppliers$ExpiringMemoizingSupplier.value Ljava/lang/Object;
         // 33: lload 1
         // 34: aload 0
         // 35: getfield com/google/common/base/Suppliers$ExpiringMemoizingSupplier.durationNanos J
         // 38: ladd
         // 39: lstore 3
         // 3a: lload 3
         // 3b: lstore 1
         // 3c: lload 3
         // 3d: lconst_0
         // 3e: lcmp
         // 3f: ifne 44
         // 42: lconst_1
         // 43: lstore 1
         // 44: aload 0
         // 45: lload 1
         // 46: putfield com/google/common/base/Suppliers$ExpiringMemoizingSupplier.expirationNanos J
         // 49: aload 0
         // 4a: monitorexit
         // 4b: aload 5
         // 4d: areturn
         // 4e: aload 0
         // 4f: monitorexit
         // 50: aload 0
         // 51: getfield com/google/common/base/Suppliers$ExpiringMemoizingSupplier.value Ljava/lang/Object;
         // 54: invokestatic com/google/common/base/NullnessCasts.uncheckedCastNullableTToT (Ljava/lang/Object;)Ljava/lang/Object;
         // 57: areturn
         // 58: astore 5
         // 5a: aload 0
         // 5b: monitorexit
         // 5c: aload 5
         // 5e: athrow
      }

      @Override
      public String toString() {
         String var3 = String.valueOf(this.delegate);
         long var1 = this.durationNanos;
         StringBuilder var4 = new StringBuilder(String.valueOf(var3).length() + 62);
         var4.append("Suppliers.memoizeWithExpiration(");
         var4.append(var3);
         var4.append(", ");
         var4.append(var1);
         var4.append(", NANOS)");
         return var4.toString();
      }
   }

   static class MemoizingSupplier<T> implements Supplier<T>, Serializable {
      private static final long serialVersionUID = 0L;
      final Supplier<T> delegate;
      transient volatile boolean initialized;
      @CheckForNull
      transient T value;

      MemoizingSupplier(Supplier<T> var1) {
         this.delegate = Preconditions.checkNotNull(var1);
      }

      // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
      // $VF: Could not inline inconsistent finally blocks
      // $VF: Could not create synchronized statement, marking monitor enters and exits
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      @ParametricNullness
      @Override
      public T get() {
         if (!this.initialized) {
            synchronized (this){} // $VF: monitorenter 

            Throwable var10000;
            label109: {
               try {
                  if (!this.initialized) {
                     Object var14 = this.delegate.get();
                     this.value = (T)var14;
                     this.initialized = true;
                     // $VF: monitorexit
                     return (T)var14;
                  }
               } catch (Throwable var13) {
                  var10000 = var13;
                  boolean var10001 = false;
                  break label109;
               }

               label103:
               try {
                  // $VF: monitorexit
                  return NullnessCasts.uncheckedCastNullableTToT(this.value);
               } catch (Throwable var12) {
                  var10000 = var12;
                  boolean var15 = false;
                  break label103;
               }
            }

            while (true) {
               Throwable var1 = var10000;

               try {
                  // $VF: monitorexit
                  throw var1;
               } catch (Throwable var11) {
                  var10000 = var11;
                  boolean var16 = false;
                  continue;
               }
            }
         } else {
            return NullnessCasts.uncheckedCastNullableTToT(this.value);
         }
      }

      @Override
      public String toString() {
         Object var3;
         if (this.initialized) {
            String var2 = String.valueOf(this.value);
            var3 = new StringBuilder(String.valueOf(var2).length() + 25);
            var3.append("<supplier that returned ");
            var3.append(var2);
            var3.append(">");
            var3 = var3.toString();
         } else {
            var3 = this.delegate;
         }

         String var5 = String.valueOf(var3);
         var3 = new StringBuilder(String.valueOf(var5).length() + 19);
         var3.append("Suppliers.memoize(");
         var3.append(var5);
         var3.append(")");
         return var3.toString();
      }
   }

   static class NonSerializableMemoizingSupplier<T> implements Supplier<T> {
      @CheckForNull
      volatile Supplier<T> delegate;
      volatile boolean initialized;
      @CheckForNull
      T value;

      NonSerializableMemoizingSupplier(Supplier<T> var1) {
         this.delegate = Preconditions.checkNotNull(var1);
      }

      // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
      // $VF: Could not inline inconsistent finally blocks
      // $VF: Could not create synchronized statement, marking monitor enters and exits
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      @ParametricNullness
      @Override
      public T get() {
         if (!this.initialized) {
            synchronized (this){} // $VF: monitorenter 

            Throwable var10000;
            label109: {
               try {
                  if (!this.initialized) {
                     Supplier var14 = this.delegate;
                     java.util.Objects.requireNonNull(var14);
                     var14 = (Supplier)var14.get();
                     this.value = (T)var14;
                     this.initialized = true;
                     this.delegate = null;
                     // $VF: monitorexit
                     return (T)var14;
                  }
               } catch (Throwable var13) {
                  var10000 = var13;
                  boolean var10001 = false;
                  break label109;
               }

               label103:
               try {
                  // $VF: monitorexit
                  return NullnessCasts.uncheckedCastNullableTToT(this.value);
               } catch (Throwable var12) {
                  var10000 = var12;
                  boolean var16 = false;
                  break label103;
               }
            }

            while (true) {
               Throwable var1 = var10000;

               try {
                  // $VF: monitorexit
                  throw var1;
               } catch (Throwable var11) {
                  var10000 = var11;
                  boolean var17 = false;
                  continue;
               }
            }
         } else {
            return NullnessCasts.uncheckedCastNullableTToT(this.value);
         }
      }

      @Override
      public String toString() {
         Supplier var2 = this.delegate;
         StringBuilder var1 = var2;
         if (var2 == null) {
            var1 = String.valueOf(this.value);
            StringBuilder var5 = new StringBuilder(String.valueOf(var1).length() + 25);
            var5.append("<supplier that returned ");
            var5.append((String)var1);
            var5.append(">");
            var1 = var5.toString();
         }

         String var6 = String.valueOf(var1);
         var1 = new StringBuilder(String.valueOf(var6).length() + 19);
         var1.append("Suppliers.memoize(");
         var1.append(var6);
         var1.append(")");
         return var1.toString();
      }
   }

   private static class SupplierComposition<F, T> implements Supplier<T>, Serializable {
      private static final long serialVersionUID = 0L;
      final Function<? super F, T> function;
      final Supplier<F> supplier;

      SupplierComposition(Function<? super F, T> var1, Supplier<F> var2) {
         this.function = Preconditions.checkNotNull(var1);
         this.supplier = Preconditions.checkNotNull(var2);
      }

      @Override
      public boolean equals(@CheckForNull Object var1) {
         boolean var4 = var1 instanceof Suppliers.SupplierComposition;
         boolean var3 = false;
         boolean var2 = var3;
         if (var4) {
            var1 = var1;
            var2 = var3;
            if (this.function.equals(var1.function)) {
               var2 = var3;
               if (this.supplier.equals(var1.supplier)) {
                  var2 = true;
               }
            }
         }

         return var2;
      }

      @ParametricNullness
      @Override
      public T get() {
         return this.function.apply(this.supplier.get());
      }

      @Override
      public int hashCode() {
         return Objects.hashCode(this.function, this.supplier);
      }

      @Override
      public String toString() {
         String var3 = String.valueOf(this.function);
         String var2 = String.valueOf(this.supplier);
         StringBuilder var1 = new StringBuilder(String.valueOf(var3).length() + 21 + String.valueOf(var2).length());
         var1.append("Suppliers.compose(");
         var1.append(var3);
         var1.append(", ");
         var1.append(var2);
         var1.append(")");
         return var1.toString();
      }
   }

   private interface SupplierFunction<T> extends Function<Supplier<T>, T> {
   }

   private static enum SupplierFunctionImpl implements Suppliers.SupplierFunction<Object> {
      INSTANCE;
      private static final Suppliers.SupplierFunctionImpl[] $VALUES = $values();

      @CheckForNull
      public Object apply(Supplier<Object> var1) {
         return var1.get();
      }

      @Override
      public String toString() {
         return "Suppliers.supplierFunction()";
      }
   }

   private static class SupplierOfInstance<T> implements Supplier<T>, Serializable {
      private static final long serialVersionUID = 0L;
      @ParametricNullness
      final T instance;

      SupplierOfInstance(@ParametricNullness T var1) {
         this.instance = (T)var1;
      }

      @Override
      public boolean equals(@CheckForNull Object var1) {
         if (var1 instanceof Suppliers.SupplierOfInstance) {
            var1 = var1;
            return Objects.equal(this.instance, var1.instance);
         } else {
            return false;
         }
      }

      @ParametricNullness
      @Override
      public T get() {
         return this.instance;
      }

      @Override
      public int hashCode() {
         return Objects.hashCode(this.instance);
      }

      @Override
      public String toString() {
         String var1 = String.valueOf(this.instance);
         StringBuilder var2 = new StringBuilder(String.valueOf(var1).length() + 22);
         var2.append("Suppliers.ofInstance(");
         var2.append(var1);
         var2.append(")");
         return var2.toString();
      }
   }

   private static class ThreadSafeSupplier<T> implements Supplier<T>, Serializable {
      private static final long serialVersionUID = 0L;
      final Supplier<T> delegate;

      ThreadSafeSupplier(Supplier<T> var1) {
         this.delegate = Preconditions.checkNotNull(var1);
      }

      @ParametricNullness
      @Override
      public T get() {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         // java.lang.NullPointerException: Cannot read field "id" because the return value of "org.jetbrains.java.decompiler.modules.decompiler.flow.FlattenStatementsHelper.getDirectNode(org.jetbrains.java.decompiler.modules.decompiler.stats.Statement)" is null
         //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:179)
         //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
         //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
         //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
         //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
         //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
         //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
         //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.processStatement(ExprProcessor.java:112)
         //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.getFinallyInformation(FinallyProcessor.java:136)
         //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.iterateGraph(FinallyProcessor.java:85)
         //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:178)
         //
         // Bytecode:
         // 00: aload 0
         // 01: getfield com/google/common/base/Suppliers$ThreadSafeSupplier.delegate Lcom/google/common/base/Supplier;
         // 04: astore 1
         // 05: aload 1
         // 06: monitorenter
         // 07: aload 0
         // 08: getfield com/google/common/base/Suppliers$ThreadSafeSupplier.delegate Lcom/google/common/base/Supplier;
         // 0b: invokeinterface com/google/common/base/Supplier.get ()Ljava/lang/Object; 1
         // 10: astore 2
         // 11: aload 1
         // 12: monitorexit
         // 13: aload 2
         // 14: areturn
         // 15: astore 2
         // 16: aload 1
         // 17: monitorexit
         // 18: aload 2
         // 19: athrow
      }

      @Override
      public String toString() {
         String var1 = String.valueOf(this.delegate);
         StringBuilder var2 = new StringBuilder(String.valueOf(var1).length() + 32);
         var2.append("Suppliers.synchronizedSupplier(");
         var2.append(var1);
         var2.append(")");
         return var2.toString();
      }
   }
}
