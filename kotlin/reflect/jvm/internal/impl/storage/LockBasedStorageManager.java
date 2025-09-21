package kotlin.reflect.jvm.internal.impl.storage;

import java.util.Arrays;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.utils.ExceptionUtilsKt;
import kotlin.reflect.jvm.internal.impl.utils.WrappedValues;
import kotlin.text.StringsKt;

public class LockBasedStorageManager implements StorageManager {
   static final boolean $assertionsDisabled = false;
   public static final StorageManager NO_LOCKS = new LockBasedStorageManager(
      "NO_LOCKS", LockBasedStorageManager.ExceptionHandlingStrategy.THROW, EmptySimpleLock.INSTANCE
   ) {
      @Override
      protected <K, V> LockBasedStorageManager.RecursionDetectedResult<V> recursionDetectedDefault(String var1, K var2) {
         if (var1 == null) {
            $$$reportNull$$$0(0);
         }

         LockBasedStorageManager.RecursionDetectedResult var3 = LockBasedStorageManager.RecursionDetectedResult.fallThrough();
         if (var3 == null) {
            $$$reportNull$$$0(1);
         }

         return var3;
      }
   };
   private static final String PACKAGE_NAME = StringsKt.substringBeforeLast(LockBasedStorageManager.class.getCanonicalName(), ".", "");
   private final String debugText;
   private final LockBasedStorageManager.ExceptionHandlingStrategy exceptionHandlingStrategy;
   protected final SimpleLock lock;

   public LockBasedStorageManager(String var1) {
      this(var1, (Runnable)null, null);
   }

   public LockBasedStorageManager(String var1, Runnable var2, Function1<InterruptedException, Unit> var3) {
      this(var1, LockBasedStorageManager.ExceptionHandlingStrategy.THROW, SimpleLock.Companion.simpleLock(var2, var3));
   }

   private LockBasedStorageManager(String var1, LockBasedStorageManager.ExceptionHandlingStrategy var2, SimpleLock var3) {
      if (var1 == null) {
         $$$reportNull$$$0(4);
      }

      if (var2 == null) {
         $$$reportNull$$$0(5);
      }

      if (var3 == null) {
         $$$reportNull$$$0(6);
      }

      super();
      this.lock = var3;
      this.exceptionHandlingStrategy = var2;
      this.debugText = var1;
   }

   private static <K> ConcurrentMap<K, Object> createConcurrentHashMap() {
      return new ConcurrentHashMap<>(3, 1.0F, 2);
   }

   private static <T extends Throwable> T sanitizeStackTrace(T var0) {
      if (var0 == null) {
         $$$reportNull$$$0(36);
      }

      StackTraceElement[] var5 = var0.getStackTrace();
      int var4 = var5.length;
      byte var3 = -1;
      int var1 = 0;

      int var2;
      while (true) {
         var2 = var3;
         if (var1 >= var4) {
            break;
         }

         if (!var5[var1].getClassName().startsWith(PACKAGE_NAME)) {
            var2 = var1;
            break;
         }

         var1++;
      }

      List var6 = Arrays.asList(var5).subList(var2, var4);
      var0.setStackTrace(var6.toArray(new StackTraceElement[var6.size()]));
      if (var0 == null) {
         $$$reportNull$$$0(37);
      }

      return (T)var0;
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public <T> T compute(Function0<? extends T> var1) {
      if (var1 == null) {
         $$$reportNull$$$0(34);
      }

      this.lock.lock();

      try {
         var9 = var1.invoke();
      } catch (Throwable var7) {
         Throwable var8 = var7;

         try {
            throw this.exceptionHandlingStrategy.handleException(var8);
         } finally {
            this.lock.unlock();
         }
      }

      this.lock.unlock();
      return (T)var9;
   }

   @Override
   public <K, V> CacheWithNotNullValues<K, V> createCacheWithNotNullValues() {
      return new LockBasedStorageManager.CacheWithNotNullValuesBasedOnMemoizedFunction<>(this, createConcurrentHashMap());
   }

   @Override
   public <K, V> CacheWithNullableValues<K, V> createCacheWithNullableValues() {
      return new LockBasedStorageManager.CacheWithNullableValuesBasedOnMemoizedFunction<>(this, createConcurrentHashMap());
   }

   @Override
   public <T> NotNullLazyValue<T> createLazyValue(Function0<? extends T> var1) {
      if (var1 == null) {
         $$$reportNull$$$0(23);
      }

      return new LockBasedStorageManager.LockBasedNotNullLazyValue<>(this, var1);
   }

   @Override
   public <T> NotNullLazyValue<T> createLazyValueWithPostCompute(
      Function0<? extends T> var1, Function1<? super Boolean, ? extends T> var2, Function1<? super T, Unit> var3
   ) {
      if (var1 == null) {
         $$$reportNull$$$0(28);
      }

      if (var3 == null) {
         $$$reportNull$$$0(29);
      }

      return new LockBasedStorageManager.LockBasedNotNullLazyValueWithPostCompute<T>(this, this, var1, var2, var3) {
         final LockBasedStorageManager this$0;
         final Function1 val$onRecursiveCall;
         final Function1 val$postCompute;

         {
            this.this$0 = var1;
            this.val$onRecursiveCall = var4;
            this.val$postCompute = var5;
         }

         @Override
         protected void doPostCompute(T var1) {
            if (var1 == null) {
               $$$reportNull$$$0(2);
            }

            this.val$postCompute.invoke(var1);
         }

         @Override
         protected LockBasedStorageManager.RecursionDetectedResult<T> recursionDetected(boolean var1) {
            Function1 var2 = this.val$onRecursiveCall;
            if (var2 == null) {
               LockBasedStorageManager.RecursionDetectedResult var4 = super.recursionDetected(var1);
               if (var4 == null) {
                  $$$reportNull$$$0(0);
               }

               return var4;
            } else {
               LockBasedStorageManager.RecursionDetectedResult var3 = LockBasedStorageManager.RecursionDetectedResult.value(var2.invoke(var1));
               if (var3 == null) {
                  $$$reportNull$$$0(1);
               }

               return var3;
            }
         }
      };
   }

   @Override
   public <K, V> MemoizedFunctionToNotNull<K, V> createMemoizedFunction(Function1<? super K, ? extends V> var1) {
      if (var1 == null) {
         $$$reportNull$$$0(9);
      }

      MemoizedFunctionToNotNull var2 = this.createMemoizedFunction(var1, createConcurrentHashMap());
      if (var2 == null) {
         $$$reportNull$$$0(10);
      }

      return var2;
   }

   public <K, V> MemoizedFunctionToNotNull<K, V> createMemoizedFunction(Function1<? super K, ? extends V> var1, ConcurrentMap<K, Object> var2) {
      if (var1 == null) {
         $$$reportNull$$$0(14);
      }

      if (var2 == null) {
         $$$reportNull$$$0(15);
      }

      return new LockBasedStorageManager.MapBasedMemoizedFunctionToNotNull<>(this, var2, var1);
   }

   @Override
   public <K, V> MemoizedFunctionToNullable<K, V> createMemoizedFunctionWithNullableValues(Function1<? super K, ? extends V> var1) {
      if (var1 == null) {
         $$$reportNull$$$0(19);
      }

      MemoizedFunctionToNullable var2 = this.createMemoizedFunctionWithNullableValues(var1, createConcurrentHashMap());
      if (var2 == null) {
         $$$reportNull$$$0(20);
      }

      return var2;
   }

   public <K, V> MemoizedFunctionToNullable<K, V> createMemoizedFunctionWithNullableValues(
      Function1<? super K, ? extends V> var1, ConcurrentMap<K, Object> var2
   ) {
      if (var1 == null) {
         $$$reportNull$$$0(21);
      }

      if (var2 == null) {
         $$$reportNull$$$0(22);
      }

      return new LockBasedStorageManager.MapBasedMemoizedFunction<>(this, var2, var1);
   }

   @Override
   public <T> NullableLazyValue<T> createNullableLazyValue(Function0<? extends T> var1) {
      if (var1 == null) {
         $$$reportNull$$$0(30);
      }

      return new LockBasedStorageManager.LockBasedLazyValue<>(this, var1);
   }

   @Override
   public <T> NotNullLazyValue<T> createRecursionTolerantLazyValue(Function0<? extends T> var1, T var2) {
      if (var1 == null) {
         $$$reportNull$$$0(26);
      }

      if (var2 == null) {
         $$$reportNull$$$0(27);
      }

      return new LockBasedStorageManager.LockBasedNotNullLazyValue<T>(this, this, var1, var2) {
         final LockBasedStorageManager this$0;
         final Object val$onRecursiveCall;

         {
            this.this$0 = var1;
            this.val$onRecursiveCall = var4;
         }

         @Override
         protected LockBasedStorageManager.RecursionDetectedResult<T> recursionDetected(boolean var1) {
            LockBasedStorageManager.RecursionDetectedResult var2 = LockBasedStorageManager.RecursionDetectedResult.value(this.val$onRecursiveCall);
            if (var2 == null) {
               $$$reportNull$$$0(0);
            }

            return var2;
         }
      };
   }

   protected <K, V> LockBasedStorageManager.RecursionDetectedResult<V> recursionDetectedDefault(String var1, K var2) {
      if (var1 == null) {
         $$$reportNull$$$0(35);
      }

      StringBuilder var3 = new StringBuilder();
      var3.append("Recursion detected ");
      var3.append(var1);
      if (var2 == null) {
         var1 = "";
      } else {
         StringBuilder var5 = new StringBuilder();
         var5.append("on input: ");
         var5.append(var2);
         var1 = var5.toString();
      }

      var3.append(var1);
      var3.append(" under ");
      var3.append(this);
      throw (AssertionError)sanitizeStackTrace(new AssertionError(var3.toString()));
   }

   @Override
   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append(this.getClass().getSimpleName());
      var1.append("@");
      var1.append(Integer.toHexString(this.hashCode()));
      var1.append(" (");
      var1.append(this.debugText);
      var1.append(")");
      return var1.toString();
   }

   private static class CacheWithNotNullValuesBasedOnMemoizedFunction<K, V>
      extends LockBasedStorageManager.CacheWithNullableValuesBasedOnMemoizedFunction<K, V>
      implements CacheWithNotNullValues<K, V> {
      static final boolean $assertionsDisabled = false;

      private CacheWithNotNullValuesBasedOnMemoizedFunction(
         LockBasedStorageManager var1, ConcurrentMap<LockBasedStorageManager.KeyWithComputation<K, V>, Object> var2
      ) {
         if (var1 == null) {
            $$$reportNull$$$0(0);
         }

         if (var2 == null) {
            $$$reportNull$$$0(1);
         }

         super(var1, var2);
      }

      @Override
      public V computeIfAbsent(K var1, Function0<? extends V> var2) {
         if (var2 == null) {
            $$$reportNull$$$0(2);
         }

         var1 = super.computeIfAbsent((K)var1, var2);
         if (var1 == null) {
            $$$reportNull$$$0(3);
         }

         return (V)var1;
      }
   }

   private static class CacheWithNullableValuesBasedOnMemoizedFunction<K, V>
      extends LockBasedStorageManager.MapBasedMemoizedFunction<LockBasedStorageManager.KeyWithComputation<K, V>, V>
      implements CacheWithNullableValues<K, V> {
      private CacheWithNullableValuesBasedOnMemoizedFunction(
         LockBasedStorageManager var1, ConcurrentMap<LockBasedStorageManager.KeyWithComputation<K, V>, Object> var2
      ) {
         if (var1 == null) {
            $$$reportNull$$$0(0);
         }

         if (var2 == null) {
            $$$reportNull$$$0(1);
         }

         super(var1, var2, new Function1<LockBasedStorageManager.KeyWithComputation<K, V>, V>() {
            public V invoke(LockBasedStorageManager.KeyWithComputation<K, V> var1) {
               return (V)var1.computation.invoke();
            }
         });
      }

      public V computeIfAbsent(K var1, Function0<? extends V> var2) {
         if (var2 == null) {
            $$$reportNull$$$0(2);
         }

         return this.invoke(new LockBasedStorageManager.KeyWithComputation<>((K)var1, var2));
      }
   }

   public interface ExceptionHandlingStrategy {
      LockBasedStorageManager.ExceptionHandlingStrategy THROW = new LockBasedStorageManager.ExceptionHandlingStrategy() {
         @Override
         public RuntimeException handleException(Throwable var1) {
            if (var1 == null) {
               $$$reportNull$$$0(0);
            }

            throw ExceptionUtilsKt.rethrow(var1);
         }
      };

      RuntimeException handleException(Throwable var1);
   }

   private static class KeyWithComputation<K, V> {
      private final Function0<? extends V> computation;
      private final K key;

      public KeyWithComputation(K var1, Function0<? extends V> var2) {
         this.key = (K)var1;
         this.computation = var2;
      }

      @Override
      public boolean equals(Object var1) {
         if (this == var1) {
            return true;
         } else if (var1 != null && this.getClass() == var1.getClass()) {
            var1 = var1;
            return this.key.equals(var1.key);
         } else {
            return false;
         }
      }

      @Override
      public int hashCode() {
         return this.key.hashCode();
      }
   }

   private static class LockBasedLazyValue<T> implements NullableLazyValue<T> {
      private final Function0<? extends T> computable;
      private final LockBasedStorageManager storageManager;
      private volatile Object value;

      public LockBasedLazyValue(LockBasedStorageManager var1, Function0<? extends T> var2) {
         if (var1 == null) {
            $$$reportNull$$$0(0);
         }

         if (var2 == null) {
            $$$reportNull$$$0(1);
         }

         super();
         this.value = LockBasedStorageManager.NotValue.NOT_COMPUTED;
         this.storageManager = var1;
         this.computable = var2;
      }

      // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
      // $VF: Could not inline inconsistent finally blocks
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      @Override
      public T invoke() {
         LockBasedStorageManager.RecursionDetectedResult var1 = (LockBasedStorageManager.RecursionDetectedResult)this.value;
         if (!(var1 instanceof LockBasedStorageManager.NotValue)) {
            return WrappedValues.unescapeThrowable(var1);
         } else {
            this.storageManager.lock.lock();

            label491: {
               Throwable var10000;
               label497: {
                  Object var2;
                  try {
                     var2 = this.value;
                     if (!(var2 instanceof LockBasedStorageManager.NotValue)) {
                        var1 = WrappedValues.unescapeThrowable(var2);
                        break label491;
                     }
                  } catch (Throwable var74) {
                     var10000 = var74;
                     boolean var10001 = false;
                     break label497;
                  }

                  try {
                     if (var2 == LockBasedStorageManager.NotValue.COMPUTING) {
                        this.value = LockBasedStorageManager.NotValue.RECURSION_WAS_DETECTED;
                        var1 = this.recursionDetected(true);
                        if (!var1.isFallThrough()) {
                           var1 = var1.getValue();
                           break label491;
                        }
                     }
                  } catch (Throwable var73) {
                     var10000 = var73;
                     boolean var80 = false;
                     break label497;
                  }

                  try {
                     if (var2 == LockBasedStorageManager.NotValue.RECURSION_WAS_DETECTED) {
                        var1 = this.recursionDetected(false);
                        if (!var1.isFallThrough()) {
                           var1 = var1.getValue();
                           break label491;
                        }
                     }
                  } catch (Throwable var72) {
                     var10000 = var72;
                     boolean var81 = false;
                     break label497;
                  }

                  try {
                     this.value = LockBasedStorageManager.NotValue.COMPUTING;
                  } catch (Throwable var71) {
                     var10000 = var71;
                     boolean var82 = false;
                     break label497;
                  }

                  try {
                     var1 = this.computable.invoke();
                     this.postCompute((T)var1);
                     this.value = var1;
                     break label491;
                  } catch (Throwable var70) {
                     label498: {
                        Throwable var77 = var70;

                        label471: {
                           try {
                              if (ExceptionUtilsKt.isProcessCanceledException(var77)) {
                                 break label471;
                              }

                              if (this.value == LockBasedStorageManager.NotValue.COMPUTING) {
                                 this.value = WrappedValues.escapeThrowable(var77);
                              }
                           } catch (Throwable var69) {
                              var10000 = var69;
                              boolean var83 = false;
                              break label498;
                           }

                           try {
                              throw this.storageManager.exceptionHandlingStrategy.handleException(var77);
                           } catch (Throwable var68) {
                              var10000 = var68;
                              boolean var84 = false;
                              break label498;
                           }
                        }

                        label463:
                        try {
                           this.value = LockBasedStorageManager.NotValue.NOT_COMPUTED;
                           throw (RuntimeException)var77;
                        } catch (Throwable var67) {
                           var10000 = var67;
                           boolean var85 = false;
                           break label463;
                        }
                     }
                  }
               }

               Throwable var78 = var10000;
               this.storageManager.lock.unlock();
               throw var78;
            }

            this.storageManager.lock.unlock();
            return (T)var1;
         }
      }

      public boolean isComputed() {
         boolean var1;
         if (this.value != LockBasedStorageManager.NotValue.NOT_COMPUTED && this.value != LockBasedStorageManager.NotValue.COMPUTING) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      protected void postCompute(T var1) {
      }

      protected LockBasedStorageManager.RecursionDetectedResult<T> recursionDetected(boolean var1) {
         LockBasedStorageManager.RecursionDetectedResult var2 = this.storageManager.recursionDetectedDefault("in a lazy value", null);
         if (var2 == null) {
            $$$reportNull$$$0(2);
         }

         return var2;
      }
   }

   private abstract static class LockBasedLazyValueWithPostCompute<T> extends LockBasedStorageManager.LockBasedLazyValue<T> {
      private volatile SingleThreadValue<T> valuePostCompute;

      public LockBasedLazyValueWithPostCompute(LockBasedStorageManager var1, Function0<? extends T> var2) {
         if (var1 == null) {
            $$$reportNull$$$0(0);
         }

         if (var2 == null) {
            $$$reportNull$$$0(1);
         }

         super(var1, var2);
         this.valuePostCompute = null;
      }

      protected abstract void doPostCompute(T var1);

      @Override
      public T invoke() {
         SingleThreadValue var1 = this.valuePostCompute;
         return (T)(var1 != null && var1.hasValue() ? var1.getValue() : super.invoke());
      }

      @Override
      protected final void postCompute(T var1) {
         this.valuePostCompute = new SingleThreadValue<>((T)var1);

         try {
            this.doPostCompute((T)var1);
         } finally {
            this.valuePostCompute = null;
         }
      }
   }

   private static class LockBasedNotNullLazyValue<T> extends LockBasedStorageManager.LockBasedLazyValue<T> implements NotNullLazyValue<T> {
      static final boolean $assertionsDisabled = false;

      public LockBasedNotNullLazyValue(LockBasedStorageManager var1, Function0<? extends T> var2) {
         if (var1 == null) {
            $$$reportNull$$$0(0);
         }

         if (var2 == null) {
            $$$reportNull$$$0(1);
         }

         super(var1, var2);
      }

      @Override
      public T invoke() {
         Object var1 = super.invoke();
         if (var1 == null) {
            $$$reportNull$$$0(2);
         }

         return (T)var1;
      }
   }

   private abstract static class LockBasedNotNullLazyValueWithPostCompute<T>
      extends LockBasedStorageManager.LockBasedLazyValueWithPostCompute<T>
      implements NotNullLazyValue<T> {
      static final boolean $assertionsDisabled = false;

      public LockBasedNotNullLazyValueWithPostCompute(LockBasedStorageManager var1, Function0<? extends T> var2) {
         if (var1 == null) {
            $$$reportNull$$$0(0);
         }

         if (var2 == null) {
            $$$reportNull$$$0(1);
         }

         super(var1, var2);
      }

      @Override
      public T invoke() {
         Object var1 = super.invoke();
         if (var1 == null) {
            $$$reportNull$$$0(2);
         }

         return (T)var1;
      }
   }

   private static class MapBasedMemoizedFunction<K, V> implements MemoizedFunctionToNullable<K, V> {
      private final ConcurrentMap<K, Object> cache;
      private final Function1<? super K, ? extends V> compute;
      private final LockBasedStorageManager storageManager;

      public MapBasedMemoizedFunction(LockBasedStorageManager var1, ConcurrentMap<K, Object> var2, Function1<? super K, ? extends V> var3) {
         if (var1 == null) {
            $$$reportNull$$$0(0);
         }

         if (var2 == null) {
            $$$reportNull$$$0(1);
         }

         if (var3 == null) {
            $$$reportNull$$$0(2);
         }

         super();
         this.storageManager = var1;
         this.cache = var2;
         this.compute = var3;
      }

      private AssertionError raceCondition(K var1, Object var2) {
         StringBuilder var3 = new StringBuilder();
         var3.append("Race condition detected on input ");
         var3.append(var1);
         var3.append(". Old value is ");
         var3.append(var2);
         var3.append(" under ");
         var3.append(this.storageManager);
         var1 = LockBasedStorageManager.sanitizeStackTrace(new AssertionError(var3.toString()));
         if (var1 == null) {
            $$$reportNull$$$0(4);
         }

         return var1;
      }

      protected LockBasedStorageManager getStorageManager() {
         return this.storageManager;
      }

      // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
      // $VF: Could not inline inconsistent finally blocks
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      @Override
      public V invoke(K var1) {
         Object var2 = this.cache.get(var1);
         if (var2 != null && var2 != LockBasedStorageManager.NotValue.COMPUTING) {
            return WrappedValues.unescapeExceptionOrNull(var2);
         } else {
            this.storageManager.lock.lock();

            label1493: {
               Throwable var10000;
               label1500: {
                  Object var3;
                  try {
                     var3 = (LockBasedStorageManager.RecursionDetectedResult)this.cache.get(var1);
                  } catch (Throwable var270) {
                     var10000 = var270;
                     boolean var10001 = false;
                     break label1500;
                  }

                  var2 = var3;

                  label1490: {
                     try {
                        if (var3 != LockBasedStorageManager.NotValue.COMPUTING) {
                           break label1490;
                        }

                        var2 = LockBasedStorageManager.NotValue.RECURSION_WAS_DETECTED;
                        var3 = this.recursionDetected((K)var1, true);
                     } catch (Throwable var278) {
                        var10000 = var278;
                        boolean var290 = false;
                        break label1500;
                     }

                     try {
                        if (!var3.isFallThrough()) {
                           var1 = var3.getValue();
                           break label1493;
                        }
                     } catch (Throwable var269) {
                        var10000 = var269;
                        boolean var291 = false;
                        break label1500;
                     }
                  }

                  try {
                     if (var2 == LockBasedStorageManager.NotValue.RECURSION_WAS_DETECTED) {
                        var3 = this.recursionDetected((K)var1, false);
                        if (!var3.isFallThrough()) {
                           var1 = var3.getValue();
                           break label1493;
                        }
                     }
                  } catch (Throwable var268) {
                     var10000 = var268;
                     boolean var292 = false;
                     break label1500;
                  }

                  if (var2 != null) {
                     label1438:
                     try {
                        var1 = WrappedValues.unescapeExceptionOrNull(var2);
                        break label1493;
                     } catch (Throwable var267) {
                        var10000 = var267;
                        boolean var304 = false;
                        break label1438;
                     }
                  } else {
                     label1503: {
                        var3 = null;
                        var2 = var3;

                        label1501: {
                           try {
                              this.cache.put((K)var1, LockBasedStorageManager.NotValue.COMPUTING);
                           } catch (Throwable var277) {
                              var10000 = var277;
                              boolean var293 = false;
                              break label1501;
                           }

                           var2 = var3;

                           Object var5;
                           try {
                              var5 = this.compute.invoke((K)var1);
                           } catch (Throwable var276) {
                              var10000 = var276;
                              boolean var294 = false;
                              break label1501;
                           }

                           var2 = var3;

                           Object var6;
                           try {
                              var6 = this.cache.put((K)var1, WrappedValues.escapeNull(var5));
                           } catch (Throwable var275) {
                              var10000 = var275;
                              boolean var295 = false;
                              break label1501;
                           }

                           var2 = var3;

                           LockBasedStorageManager.NotValue var4;
                           try {
                              var4 = LockBasedStorageManager.NotValue.COMPUTING;
                           } catch (Throwable var274) {
                              var10000 = var274;
                              boolean var296 = false;
                              break label1501;
                           }

                           if (var6 == var4) {
                              this.storageManager.lock.unlock();
                              return (V)var5;
                           }

                           var2 = var3;

                           try {
                              var287 = this.raceCondition((K)var1, var6);
                           } catch (Throwable var273) {
                              var10000 = var273;
                              boolean var297 = false;
                              break label1501;
                           }

                           var2 = var287;

                           label1431:
                           try {
                              throw var287;
                           } catch (Throwable var266) {
                              var10000 = var266;
                              boolean var298 = false;
                              break label1431;
                           }
                        }

                        Throwable var288 = var10000;

                        label1502: {
                           try {
                              if (ExceptionUtilsKt.isProcessCanceledException(var288)) {
                                 break label1502;
                              }
                           } catch (Throwable var272) {
                              var10000 = var272;
                              boolean var299 = false;
                              break label1503;
                           }

                           if (var288 == var2) {
                              try {
                                 throw this.storageManager.exceptionHandlingStrategy.handleException(var288);
                              } catch (Throwable var263) {
                                 var10000 = var263;
                                 boolean var302 = false;
                                 break label1503;
                              }
                           }

                           try {
                              var2 = this.cache.put((K)var1, WrappedValues.escapeThrowable(var288));
                              if (var2 != LockBasedStorageManager.NotValue.COMPUTING) {
                                 throw this.raceCondition((K)var1, var2);
                              }
                           } catch (Throwable var271) {
                              var10000 = var271;
                              boolean var300 = false;
                              break label1503;
                           }

                           try {
                              throw this.storageManager.exceptionHandlingStrategy.handleException(var288);
                           } catch (Throwable var264) {
                              var10000 = var264;
                              boolean var301 = false;
                              break label1503;
                           }
                        }

                        label1429:
                        try {
                           this.cache.remove(var1);
                           throw (RuntimeException)var288;
                        } catch (Throwable var265) {
                           var10000 = var265;
                           boolean var303 = false;
                           break label1429;
                        }
                     }
                  }
               }

               var1 = var10000;
               this.storageManager.lock.unlock();
               throw var1;
            }

            this.storageManager.lock.unlock();
            return (V)var1;
         }
      }

      protected LockBasedStorageManager.RecursionDetectedResult<V> recursionDetected(K var1, boolean var2) {
         var1 = this.storageManager.recursionDetectedDefault("", var1);
         if (var1 == null) {
            $$$reportNull$$$0(3);
         }

         return var1;
      }
   }

   private static class MapBasedMemoizedFunctionToNotNull<K, V>
      extends LockBasedStorageManager.MapBasedMemoizedFunction<K, V>
      implements MemoizedFunctionToNotNull<K, V> {
      static final boolean $assertionsDisabled = false;

      public MapBasedMemoizedFunctionToNotNull(LockBasedStorageManager var1, ConcurrentMap<K, Object> var2, Function1<? super K, ? extends V> var3) {
         if (var1 == null) {
            $$$reportNull$$$0(0);
         }

         if (var2 == null) {
            $$$reportNull$$$0(1);
         }

         if (var3 == null) {
            $$$reportNull$$$0(2);
         }

         super(var1, var2, var3);
      }

      @Override
      public V invoke(K var1) {
         var1 = super.invoke((K)var1);
         if (var1 == null) {
            $$$reportNull$$$0(3);
         }

         return (V)var1;
      }
   }

   private static enum NotValue {
      COMPUTING,
      NOT_COMPUTED,
      RECURSION_WAS_DETECTED;
      private static final LockBasedStorageManager.NotValue[] $VALUES;

      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         LockBasedStorageManager.NotValue var0 = new LockBasedStorageManager.NotValue();
         NOT_COMPUTED = var0;
         LockBasedStorageManager.NotValue var2 = new LockBasedStorageManager.NotValue();
         COMPUTING = var2;
         LockBasedStorageManager.NotValue var1 = new LockBasedStorageManager.NotValue();
         RECURSION_WAS_DETECTED = var1;
         $VALUES = new LockBasedStorageManager.NotValue[]{var0, var2, var1};
      }
   }

   private static class RecursionDetectedResult<T> {
      static final boolean $assertionsDisabled = false;
      private final boolean fallThrough;
      private final T value;

      private RecursionDetectedResult(T var1, boolean var2) {
         this.value = (T)var1;
         this.fallThrough = var2;
      }

      public static <T> LockBasedStorageManager.RecursionDetectedResult<T> fallThrough() {
         return new LockBasedStorageManager.RecursionDetectedResult<>(null, true);
      }

      public static <T> LockBasedStorageManager.RecursionDetectedResult<T> value(T var0) {
         return new LockBasedStorageManager.RecursionDetectedResult<>((T)var0, false);
      }

      public T getValue() {
         return this.value;
      }

      public boolean isFallThrough() {
         return this.fallThrough;
      }

      @Override
      public String toString() {
         String var1;
         if (this.isFallThrough()) {
            var1 = "FALL_THROUGH";
         } else {
            var1 = String.valueOf(this.value);
         }

         return var1;
      }
   }
}
