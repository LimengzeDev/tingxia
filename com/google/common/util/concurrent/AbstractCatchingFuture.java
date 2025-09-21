package com.google.common.util.concurrent;

import com.google.common.base.Function;
import com.google.common.base.Preconditions;
import java.util.concurrent.Executor;
import javax.annotation.CheckForNull;

@ElementTypesAreNonnullByDefault
abstract class AbstractCatchingFuture<V, X extends Throwable, F, T> extends FluentFuture.TrustedFuture<V> implements Runnable {
   @CheckForNull
   Class<X> exceptionType;
   @CheckForNull
   F fallback;
   @CheckForNull
   ListenableFuture<? extends V> inputFuture;

   AbstractCatchingFuture(ListenableFuture<? extends V> var1, Class<X> var2, F var3) {
      this.inputFuture = Preconditions.checkNotNull(var1);
      this.exceptionType = Preconditions.checkNotNull(var2);
      this.fallback = Preconditions.checkNotNull((F)var3);
   }

   static <V, X extends Throwable> ListenableFuture<V> create(
      ListenableFuture<? extends V> var0, Class<X> var1, Function<? super X, ? extends V> var2, Executor var3
   ) {
      AbstractCatchingFuture.CatchingFuture var4 = new AbstractCatchingFuture.CatchingFuture(var0, var1, var2);
      var0.addListener(var4, MoreExecutors.rejectionPropagatingExecutor(var3, var4));
      return var4;
   }

   static <X extends Throwable, V> ListenableFuture<V> create(
      ListenableFuture<? extends V> var0, Class<X> var1, AsyncFunction<? super X, ? extends V> var2, Executor var3
   ) {
      AbstractCatchingFuture.AsyncCatchingFuture var4 = new AbstractCatchingFuture.AsyncCatchingFuture(var0, var1, var2);
      var0.addListener(var4, MoreExecutors.rejectionPropagatingExecutor(var3, var4));
      return var4;
   }

   @Override
   protected final void afterDone() {
      this.maybePropagateCancellationTo(this.inputFuture);
      this.inputFuture = null;
      this.exceptionType = null;
      this.fallback = null;
   }

   @ParametricNullness
   abstract T doFallback(F var1, X var2) throws Exception;

   @CheckForNull
   @Override
   protected String pendingToString() {
      ListenableFuture var1 = this.inputFuture;
      Class var4 = this.exceptionType;
      Object var2 = this.fallback;
      String var3 = super.pendingToString();
      String var7;
      if (var1 != null) {
         String var6 = String.valueOf(var1);
         StringBuilder var5 = new StringBuilder(String.valueOf(var6).length() + 16);
         var5.append("inputFuture=[");
         var5.append(var6);
         var5.append("], ");
         var7 = var5.toString();
      } else {
         var7 = "";
      }

      if (var4 != null && var2 != null) {
         var3 = String.valueOf(var4);
         var2 = String.valueOf(var2);
         StringBuilder var13 = new StringBuilder(String.valueOf(var7).length() + 29 + String.valueOf(var3).length() + String.valueOf(var2).length());
         var13.append(var7);
         var13.append("exceptionType=[");
         var13.append(var3);
         var13.append("], fallback=[");
         var13.append((String)var2);
         var13.append("]");
         return var13.toString();
      } else if (var3 != null) {
         String var8 = String.valueOf(var7);
         var2 = String.valueOf(var3);
         String var9;
         if (var2.length() != 0) {
            var9 = var8.concat((String)var2);
         } else {
            var9 = new String(var8);
         }

         return var9;
      } else {
         return null;
      }
   }

   @Override
   public final void run() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: aload 0
      // 001: getfield com/google/common/util/concurrent/AbstractCatchingFuture.inputFuture Lcom/google/common/util/concurrent/ListenableFuture;
      // 004: astore 9
      // 006: aload 0
      // 007: getfield com/google/common/util/concurrent/AbstractCatchingFuture.exceptionType Ljava/lang/Class;
      // 00a: astore 8
      // 00c: aload 0
      // 00d: getfield com/google/common/util/concurrent/AbstractCatchingFuture.fallback Ljava/lang/Object;
      // 010: astore 7
      // 012: bipush 1
      // 013: istore 3
      // 014: aload 9
      // 016: ifnonnull 01e
      // 019: bipush 1
      // 01a: istore 1
      // 01b: goto 020
      // 01e: bipush 0
      // 01f: istore 1
      // 020: aload 8
      // 022: ifnonnull 02a
      // 025: bipush 1
      // 026: istore 2
      // 027: goto 02c
      // 02a: bipush 0
      // 02b: istore 2
      // 02c: aload 7
      // 02e: ifnonnull 034
      // 031: goto 036
      // 034: bipush 0
      // 035: istore 3
      // 036: iload 3
      // 037: iload 1
      // 038: iload 2
      // 039: ior
      // 03a: ior
      // 03b: ifne 168
      // 03e: aload 0
      // 03f: invokevirtual com/google/common/util/concurrent/AbstractCatchingFuture.isCancelled ()Z
      // 042: ifeq 048
      // 045: goto 168
      // 048: aload 0
      // 049: aconst_null
      // 04a: putfield com/google/common/util/concurrent/AbstractCatchingFuture.inputFuture Lcom/google/common/util/concurrent/ListenableFuture;
      // 04d: aload 9
      // 04f: instanceof com/google/common/util/concurrent/internal/InternalFutureFailureAccess
      // 052: ifeq 062
      // 055: aload 9
      // 057: checkcast com/google/common/util/concurrent/internal/InternalFutureFailureAccess
      // 05a: invokestatic com/google/common/util/concurrent/internal/InternalFutures.tryInternalFastPathGetFailure (Lcom/google/common/util/concurrent/internal/InternalFutureFailureAccess;)Ljava/lang/Throwable;
      // 05d: astore 4
      // 05f: goto 065
      // 062: aconst_null
      // 063: astore 4
      // 065: aload 4
      // 067: astore 5
      // 069: aload 4
      // 06b: ifnonnull 07a
      // 06e: aload 9
      // 070: invokestatic com/google/common/util/concurrent/Futures.getDone (Ljava/util/concurrent/Future;)Ljava/lang/Object;
      // 073: astore 5
      // 075: goto 108
      // 078: astore 5
      // 07a: aconst_null
      // 07b: astore 6
      // 07d: aload 5
      // 07f: astore 4
      // 081: aload 6
      // 083: astore 5
      // 085: goto 108
      // 088: astore 6
      // 08a: aload 6
      // 08c: invokevirtual java/util/concurrent/ExecutionException.getCause ()Ljava/lang/Throwable;
      // 08f: astore 5
      // 091: aload 5
      // 093: astore 4
      // 095: aload 5
      // 097: ifnonnull 101
      // 09a: aload 9
      // 09c: invokevirtual java/lang/Object.getClass ()Ljava/lang/Class;
      // 09f: invokestatic java/lang/String.valueOf (Ljava/lang/Object;)Ljava/lang/String;
      // 0a2: astore 4
      // 0a4: aload 6
      // 0a6: invokevirtual java/lang/Object.getClass ()Ljava/lang/Class;
      // 0a9: invokestatic java/lang/String.valueOf (Ljava/lang/Object;)Ljava/lang/String;
      // 0ac: astore 5
      // 0ae: new java/lang/StringBuilder
      // 0b1: dup
      // 0b2: aload 4
      // 0b4: invokestatic java/lang/String.valueOf (Ljava/lang/Object;)Ljava/lang/String;
      // 0b7: invokevirtual java/lang/String.length ()I
      // 0ba: bipush 35
      // 0bc: iadd
      // 0bd: aload 5
      // 0bf: invokestatic java/lang/String.valueOf (Ljava/lang/Object;)Ljava/lang/String;
      // 0c2: invokevirtual java/lang/String.length ()I
      // 0c5: iadd
      // 0c6: invokespecial java/lang/StringBuilder.<init> (I)V
      // 0c9: astore 6
      // 0cb: aload 6
      // 0cd: ldc "Future type "
      // 0cf: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 0d2: pop
      // 0d3: aload 6
      // 0d5: aload 4
      // 0d7: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 0da: pop
      // 0db: aload 6
      // 0dd: ldc " threw "
      // 0df: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 0e2: pop
      // 0e3: aload 6
      // 0e5: aload 5
      // 0e7: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 0ea: pop
      // 0eb: aload 6
      // 0ed: ldc " without a cause"
      // 0ef: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 0f2: pop
      // 0f3: new java/lang/NullPointerException
      // 0f6: dup
      // 0f7: aload 6
      // 0f9: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 0fc: invokespecial java/lang/NullPointerException.<init> (Ljava/lang/String;)V
      // 0ff: astore 4
      // 101: aload 4
      // 103: astore 5
      // 105: goto 07a
      // 108: aload 4
      // 10a: ifnonnull 118
      // 10d: aload 0
      // 10e: aload 5
      // 110: invokestatic com/google/common/util/concurrent/NullnessCasts.uncheckedCastNullableTToT (Ljava/lang/Object;)Ljava/lang/Object;
      // 113: invokevirtual com/google/common/util/concurrent/AbstractCatchingFuture.set (Ljava/lang/Object;)Z
      // 116: pop
      // 117: return
      // 118: aload 4
      // 11a: aload 8
      // 11c: invokestatic com/google/common/util/concurrent/Platform.isInstanceOfThrowableClass (Ljava/lang/Throwable;Ljava/lang/Class;)Z
      // 11f: ifne 12a
      // 122: aload 0
      // 123: aload 9
      // 125: invokevirtual com/google/common/util/concurrent/AbstractCatchingFuture.setFuture (Lcom/google/common/util/concurrent/ListenableFuture;)Z
      // 128: pop
      // 129: return
      // 12a: aload 0
      // 12b: aload 7
      // 12d: aload 4
      // 12f: invokevirtual com/google/common/util/concurrent/AbstractCatchingFuture.doFallback (Ljava/lang/Object;Ljava/lang/Throwable;)Ljava/lang/Object;
      // 132: astore 4
      // 134: aload 0
      // 135: aconst_null
      // 136: putfield com/google/common/util/concurrent/AbstractCatchingFuture.exceptionType Ljava/lang/Class;
      // 139: aload 0
      // 13a: aconst_null
      // 13b: putfield com/google/common/util/concurrent/AbstractCatchingFuture.fallback Ljava/lang/Object;
      // 13e: aload 0
      // 13f: aload 4
      // 141: invokevirtual com/google/common/util/concurrent/AbstractCatchingFuture.setResult (Ljava/lang/Object;)V
      // 144: return
      // 145: astore 4
      // 147: aload 0
      // 148: aload 4
      // 14a: invokevirtual com/google/common/util/concurrent/AbstractCatchingFuture.setException (Ljava/lang/Throwable;)Z
      // 14d: pop
      // 14e: aload 0
      // 14f: aconst_null
      // 150: putfield com/google/common/util/concurrent/AbstractCatchingFuture.exceptionType Ljava/lang/Class;
      // 153: aload 0
      // 154: aconst_null
      // 155: putfield com/google/common/util/concurrent/AbstractCatchingFuture.fallback Ljava/lang/Object;
      // 158: return
      // 159: astore 4
      // 15b: aload 0
      // 15c: aconst_null
      // 15d: putfield com/google/common/util/concurrent/AbstractCatchingFuture.exceptionType Ljava/lang/Class;
      // 160: aload 0
      // 161: aconst_null
      // 162: putfield com/google/common/util/concurrent/AbstractCatchingFuture.fallback Ljava/lang/Object;
      // 165: aload 4
      // 167: athrow
      // 168: return
   }

   abstract void setResult(@ParametricNullness T var1);

   private static final class AsyncCatchingFuture<V, X extends Throwable>
      extends AbstractCatchingFuture<V, X, AsyncFunction<? super X, ? extends V>, ListenableFuture<? extends V>> {
      AsyncCatchingFuture(ListenableFuture<? extends V> var1, Class<X> var2, AsyncFunction<? super X, ? extends V> var3) {
         super(var1, var2, var3);
      }

      ListenableFuture<? extends V> doFallback(AsyncFunction<? super X, ? extends V> var1, X var2) throws Exception {
         ListenableFuture var3 = var1.apply(var2);
         Preconditions.checkNotNull(var3, "AsyncFunction.apply returned null instead of a Future. Did you mean to return immediateFuture(null)? %s", var1);
         return var3;
      }

      void setResult(ListenableFuture<? extends V> var1) {
         this.setFuture(var1);
      }
   }

   private static final class CatchingFuture<V, X extends Throwable> extends AbstractCatchingFuture<V, X, Function<? super X, ? extends V>, V> {
      CatchingFuture(ListenableFuture<? extends V> var1, Class<X> var2, Function<? super X, ? extends V> var3) {
         super(var1, var2, var3);
      }

      @ParametricNullness
      V doFallback(Function<? super X, ? extends V> var1, X var2) throws Exception {
         return (V)var1.apply(var2);
      }

      @Override
      void setResult(@ParametricNullness V var1) {
         this.set((V)var1);
      }
   }
}
