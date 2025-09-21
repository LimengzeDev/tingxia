package com.google.common.cache;

import com.google.common.base.Function;
import com.google.common.base.Preconditions;
import com.google.common.base.Supplier;
import com.google.common.util.concurrent.Futures;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.ListenableFutureTask;
import com.google.errorprone.annotations.CheckReturnValue;
import java.io.Serializable;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;

@ElementTypesAreNonnullByDefault
public abstract class CacheLoader<K, V> {
   protected CacheLoader() {
   }

   @CheckReturnValue
   public static <K, V> CacheLoader<K, V> asyncReloading(CacheLoader<K, V> var0, Executor var1) {
      Preconditions.checkNotNull(var0);
      Preconditions.checkNotNull(var1);
      return new CacheLoader<K, V>(var0, var1) {
         final Executor val$executor;
         final CacheLoader val$loader;

         {
            this.val$loader = var1;
            this.val$executor = var2;
         }

         @Override
         public V load(K var1) throws Exception {
            return (V)this.val$loader.load(var1);
         }

         @Override
         public Map<K, V> loadAll(Iterable<? extends K> var1) throws Exception {
            return this.val$loader.loadAll(var1);
         }

         @Override
         public ListenableFuture<V> reload(K var1, V var2) throws Exception {
            var1 = ListenableFutureTask.create(new Callable<V>(this, var1, var2) {
               final <unrepresentable> this$0;
               final Object val$key;
               final Object val$oldValue;

               {
                  this.this$0 = var1;
                  this.val$key = var2;
                  this.val$oldValue = var3;
               }

               @Override
               public V call() throws Exception {
                  return (V)this.this$0.val$loader.reload(this.val$key, this.val$oldValue).get();
               }
            });
            this.val$executor.execute(var1);
            return var1;
         }
      };
   }

   @CheckReturnValue
   public static <K, V> CacheLoader<K, V> from(Function<K, V> var0) {
      return new CacheLoader.FunctionToCacheLoader<>(var0);
   }

   @CheckReturnValue
   public static <V> CacheLoader<Object, V> from(Supplier<V> var0) {
      return new CacheLoader.SupplierToCacheLoader<>(var0);
   }

   public abstract V load(K var1) throws Exception;

   public Map<K, V> loadAll(Iterable<? extends K> var1) throws Exception {
      throw new CacheLoader.UnsupportedLoadingOperationException();
   }

   public ListenableFuture<V> reload(K var1, V var2) throws Exception {
      Preconditions.checkNotNull(var1);
      Preconditions.checkNotNull(var2);
      return Futures.immediateFuture(this.load((K)var1));
   }

   private static final class FunctionToCacheLoader<K, V> extends CacheLoader<K, V> implements Serializable {
      private static final long serialVersionUID = 0L;
      private final Function<K, V> computingFunction;

      public FunctionToCacheLoader(Function<K, V> var1) {
         this.computingFunction = Preconditions.checkNotNull(var1);
      }

      @Override
      public V load(K var1) {
         return this.computingFunction.apply(Preconditions.checkNotNull((K)var1));
      }
   }

   public static final class InvalidCacheLoadException extends RuntimeException {
      public InvalidCacheLoadException(String var1) {
         super(var1);
      }
   }

   private static final class SupplierToCacheLoader<V> extends CacheLoader<Object, V> implements Serializable {
      private static final long serialVersionUID = 0L;
      private final Supplier<V> computingSupplier;

      public SupplierToCacheLoader(Supplier<V> var1) {
         this.computingSupplier = Preconditions.checkNotNull(var1);
      }

      @Override
      public V load(Object var1) {
         Preconditions.checkNotNull(var1);
         return this.computingSupplier.get();
      }
   }

   public static final class UnsupportedLoadingOperationException extends UnsupportedOperationException {
      UnsupportedLoadingOperationException() {
      }
   }
}
