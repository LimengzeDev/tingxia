package com.google.common.util.concurrent;

import com.google.common.base.Preconditions;
import com.google.common.base.Strings;
import com.google.common.base.Throwables;
import com.google.common.util.concurrent.internal.InternalFutureFailureAccess;
import java.lang.reflect.Field;
import java.security.AccessController;
import java.security.PrivilegedActionException;
import java.security.PrivilegedExceptionAction;
import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.annotation.CheckForNull;
import sun.misc.Unsafe;

@ElementTypesAreNonnullByDefault
public abstract class AbstractFuture<V> extends InternalFutureFailureAccess implements ListenableFuture<V> {
   private static final AbstractFuture.AtomicHelper ATOMIC_HELPER;
   private static final boolean GENERATE_CANCELLATION_CAUSES;
   private static final Object NULL;
   private static final long SPIN_THRESHOLD_NANOS = 1000L;
   private static final Logger log;
   @CheckForNull
   private volatile AbstractFuture.Listener listeners;
   @CheckForNull
   private volatile Object value;
   @CheckForNull
   private volatile AbstractFuture.Waiter waiters;

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      Class<AbstractFuture> var4 = AbstractFuture.class;

      boolean var0;
      try {
         var0 = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
      } catch (SecurityException var13) {
         var0 = false;
      }

      GENERATE_CANCELLATION_CAUSES = var0;
      log = Logger.getLogger(var4.getName());
      Object var3 = null;
      boolean var12 = false /* VF: Semaphore variable */;

      Object var1;
      Object var2;
      label66: {
         try {
            var12 = true;
            var1 = new AbstractFuture.UnsafeAtomicHelper();
            var12 = false;
         } finally {
            if (var12) {
               boolean var8 = false /* VF: Semaphore variable */;

               try {
                  var8 = true;
                  var1 = new AbstractFuture.SafeAtomicHelper(
                     AtomicReferenceFieldUpdater.newUpdater(AbstractFuture.Waiter.class, Thread.class, "thread"),
                     AtomicReferenceFieldUpdater.newUpdater(AbstractFuture.Waiter.class, AbstractFuture.Waiter.class, "next"),
                     AtomicReferenceFieldUpdater.newUpdater(var4, AbstractFuture.Waiter.class, "waiters"),
                     AtomicReferenceFieldUpdater.newUpdater(var4, AbstractFuture.Listener.class, "listeners"),
                     AtomicReferenceFieldUpdater.newUpdater(var4, Object.class, "value")
                  );
                  var8 = false;
                  break label66;
               } finally {
                  if (var8) {
                     var1 = new AbstractFuture.SynchronizedHelper();
                     break label66;
                  }
               }
            }
         }

         var2 = null;
      }

      ATOMIC_HELPER = var1;
      if (var3 != null) {
         var1 = log;
         var1.log(Level.SEVERE, "UnsafeAtomicHelper is broken!", (Throwable)var2);
         var1.log(Level.SEVERE, "SafeAtomicHelper is broken!", (Throwable)var3);
      }

      NULL = new Object();
   }

   protected AbstractFuture() {
   }

   private void addDoneString(StringBuilder var1) {
      try {
         Object var2 = getUninterruptibly(this);
         var1.append("SUCCESS, result=[");
         this.appendResultObject(var1, var2);
         var1.append("]");
      } catch (ExecutionException var3) {
         var1.append("FAILURE, cause=[");
         var1.append(var3.getCause());
         var1.append("]");
      } catch (CancellationException var4) {
         var1.append("CANCELLED");
      } catch (RuntimeException var5) {
         var1.append("UNKNOWN, cause=[");
         var1.append(var5.getClass());
         var1.append(" thrown from get()]");
      }
   }

   private void addPendingString(StringBuilder var1) {
      int var2 = var1.length();
      var1.append("PENDING");
      StringBuilder var3 = (StringBuilder)this.value;
      if (var3 instanceof AbstractFuture.SetFuture) {
         var1.append(", setFuture=[");
         this.appendUserObject(var1, ((AbstractFuture.SetFuture)var3).future);
         var1.append("]");
      } else {
         label24: {
            try {
               var3 = Strings.emptyToNull(this.pendingToString());
               break label24;
            } catch (RuntimeException var5) {
               var3 = var5;
            } catch (StackOverflowError var6) {
               var3 = var6;
            }

            String var4 = String.valueOf(var3.getClass());
            var3 = new StringBuilder(String.valueOf(var4).length() + 38);
            var3.append("Exception thrown from implementation: ");
            var3.append(var4);
            var3 = var3.toString();
         }

         if (var3 != null) {
            var1.append(", info=[");
            var1.append((String)var3);
            var1.append("]");
         }
      }

      if (this.isDone()) {
         var1.delete(var2, var1.length());
         this.addDoneString(var1);
      }
   }

   private void appendResultObject(StringBuilder var1, @CheckForNull Object var2) {
      if (var2 == null) {
         var1.append("null");
      } else if (var2 == this) {
         var1.append("this future");
      } else {
         var1.append(var2.getClass().getName());
         var1.append("@");
         var1.append(Integer.toHexString(System.identityHashCode(var2)));
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   private void appendUserObject(StringBuilder var1, @CheckForNull Object var2) {
      label31: {
         RuntimeException var8;
         label30: {
            StackOverflowError var10000;
            if (var2 == this) {
               try {
                  var1.append("this future");
                  return;
               } catch (RuntimeException var3) {
                  var8 = var3;
                  boolean var9 = false;
                  break label30;
               } catch (StackOverflowError var4) {
                  var10000 = var4;
                  boolean var10001 = false;
               }
            } else {
               try {
                  var1.append(var2);
                  return;
               } catch (RuntimeException var5) {
                  var8 = var5;
                  boolean var11 = false;
                  break label30;
               } catch (StackOverflowError var6) {
                  var10000 = var6;
                  boolean var10 = false;
               }
            }

            var2 = var10000;
            break label31;
         }

         var2 = var8;
      }

      var1.append("Exception thrown from implementation: ");
      var1.append(var2.getClass());
   }

   private static CancellationException cancellationExceptionWithCause(String var0, @CheckForNull Throwable var1) {
      CancellationException var2 = new CancellationException(var0);
      var2.initCause(var1);
      return var2;
   }

   @CheckForNull
   private AbstractFuture.Listener clearListeners(@CheckForNull AbstractFuture.Listener var1) {
      AbstractFuture.Listener var3;
      do {
         var3 = this.listeners;
      } while (!ATOMIC_HELPER.casListeners(this, var3, AbstractFuture.Listener.TOMBSTONE));

      AbstractFuture.Listener var2 = var1;
      var1 = var3;

      while (var1 != null) {
         var3 = var1.next;
         var1.next = var2;
         var2 = var1;
         var1 = var3;
      }

      return var2;
   }

   private static void complete(AbstractFuture<?> var0) {
      AbstractFuture.Listener var1 = null;

      label24:
      while (true) {
         var0.releaseWaiters();
         var0.afterDone();
         var1 = var0.clearListeners(var1);

         while (var1 != null) {
            AbstractFuture.Listener var4 = var1.next;
            Runnable var2 = var1.task;
            Objects.requireNonNull(var2);
            var2 = var2;
            if (var2 instanceof AbstractFuture.SetFuture) {
               AbstractFuture.SetFuture var6 = (AbstractFuture.SetFuture)var2;
               AbstractFuture var9 = var6.owner;
               if (var9.value == var6) {
                  Object var3 = getFutureValue(var6.future);
                  if (ATOMIC_HELPER.casValue(var9, var6, var3)) {
                     var1 = var4;
                     var0 = var9;
                     continue label24;
                  }
               }
            } else {
               Executor var7 = var1.executor;
               Objects.requireNonNull(var7);
               executeListener(var2, var7);
            }

            var1 = var4;
         }

         return;
      }
   }

   private static void executeListener(Runnable var0, Executor var1) {
      try {
         var1.execute(var0);
      } catch (RuntimeException var6) {
         Logger var4 = log;
         Level var2 = Level.SEVERE;
         String var7 = String.valueOf(var0);
         String var5 = String.valueOf(var1);
         StringBuilder var8 = new StringBuilder(String.valueOf(var7).length() + 57 + String.valueOf(var5).length());
         var8.append("RuntimeException while executing runnable ");
         var8.append(var7);
         var8.append(" with executor ");
         var8.append(var5);
         var4.log(var2, var8.toString(), (Throwable)var6);
      }
   }

   @ParametricNullness
   private V getDoneValue(Object var1) throws ExecutionException {
      if (!(var1 instanceof AbstractFuture.Cancellation)) {
         if (!(var1 instanceof AbstractFuture.Failure)) {
            Object var2 = var1;
            if (var1 == NULL) {
               var2 = NullnessCasts.uncheckedNull();
            }

            return (V)var2;
         } else {
            throw new ExecutionException(((AbstractFuture.Failure)var1).exception);
         }
      } else {
         throw cancellationExceptionWithCause("Task was cancelled.", ((AbstractFuture.Cancellation)var1).cause);
      }
   }

   private static Object getFutureValue(ListenableFuture<?> param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: aload 0
      // 001: instanceof com/google/common/util/concurrent/AbstractFuture$Trusted
      // 004: ifeq 04c
      // 007: aload 0
      // 008: checkcast com/google/common/util/concurrent/AbstractFuture
      // 00b: getfield com/google/common/util/concurrent/AbstractFuture.value Ljava/lang/Object;
      // 00e: astore 3
      // 00f: aload 3
      // 010: astore 0
      // 011: aload 3
      // 012: instanceof com/google/common/util/concurrent/AbstractFuture$Cancellation
      // 015: ifeq 045
      // 018: aload 3
      // 019: checkcast com/google/common/util/concurrent/AbstractFuture$Cancellation
      // 01c: astore 4
      // 01e: aload 3
      // 01f: astore 0
      // 020: aload 4
      // 022: getfield com/google/common/util/concurrent/AbstractFuture$Cancellation.wasInterrupted Z
      // 025: ifeq 045
      // 028: aload 4
      // 02a: getfield com/google/common/util/concurrent/AbstractFuture$Cancellation.cause Ljava/lang/Throwable;
      // 02d: ifnull 041
      // 030: new com/google/common/util/concurrent/AbstractFuture$Cancellation
      // 033: dup
      // 034: bipush 0
      // 035: aload 4
      // 037: getfield com/google/common/util/concurrent/AbstractFuture$Cancellation.cause Ljava/lang/Throwable;
      // 03a: invokespecial com/google/common/util/concurrent/AbstractFuture$Cancellation.<init> (ZLjava/lang/Throwable;)V
      // 03d: astore 0
      // 03e: goto 045
      // 041: getstatic com/google/common/util/concurrent/AbstractFuture$Cancellation.CAUSELESS_CANCELLED Lcom/google/common/util/concurrent/AbstractFuture$Cancellation;
      // 044: astore 0
      // 045: aload 0
      // 046: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;)Ljava/lang/Object;
      // 049: pop
      // 04a: aload 0
      // 04b: areturn
      // 04c: aload 0
      // 04d: instanceof com/google/common/util/concurrent/internal/InternalFutureFailureAccess
      // 050: ifeq 068
      // 053: aload 0
      // 054: checkcast com/google/common/util/concurrent/internal/InternalFutureFailureAccess
      // 057: invokestatic com/google/common/util/concurrent/internal/InternalFutures.tryInternalFastPathGetFailure (Lcom/google/common/util/concurrent/internal/InternalFutureFailureAccess;)Ljava/lang/Throwable;
      // 05a: astore 3
      // 05b: aload 3
      // 05c: ifnull 068
      // 05f: new com/google/common/util/concurrent/AbstractFuture$Failure
      // 062: dup
      // 063: aload 3
      // 064: invokespecial com/google/common/util/concurrent/AbstractFuture$Failure.<init> (Ljava/lang/Throwable;)V
      // 067: areturn
      // 068: aload 0
      // 069: invokeinterface com/google/common/util/concurrent/ListenableFuture.isCancelled ()Z 1
      // 06e: istore 2
      // 06f: getstatic com/google/common/util/concurrent/AbstractFuture.GENERATE_CANCELLATION_CAUSES Z
      // 072: bipush 1
      // 073: ixor
      // 074: iload 2
      // 075: iand
      // 076: ifeq 084
      // 079: getstatic com/google/common/util/concurrent/AbstractFuture$Cancellation.CAUSELESS_CANCELLED Lcom/google/common/util/concurrent/AbstractFuture$Cancellation;
      // 07c: astore 0
      // 07d: aload 0
      // 07e: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;)Ljava/lang/Object;
      // 081: pop
      // 082: aload 0
      // 083: areturn
      // 084: aload 0
      // 085: invokestatic com/google/common/util/concurrent/AbstractFuture.getUninterruptibly (Ljava/util/concurrent/Future;)Ljava/lang/Object;
      // 088: astore 4
      // 08a: iload 2
      // 08b: ifeq 0d3
      // 08e: new java/lang/IllegalArgumentException
      // 091: astore 3
      // 092: aload 0
      // 093: invokestatic java/lang/String.valueOf (Ljava/lang/Object;)Ljava/lang/String;
      // 096: astore 4
      // 098: aload 4
      // 09a: invokestatic java/lang/String.valueOf (Ljava/lang/Object;)Ljava/lang/String;
      // 09d: invokevirtual java/lang/String.length ()I
      // 0a0: istore 1
      // 0a1: new java/lang/StringBuilder
      // 0a4: astore 5
      // 0a6: aload 5
      // 0a8: iload 1
      // 0a9: bipush 84
      // 0ab: iadd
      // 0ac: invokespecial java/lang/StringBuilder.<init> (I)V
      // 0af: aload 5
      // 0b1: ldc_w "get() did not throw CancellationException, despite reporting isCancelled() == true: "
      // 0b4: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 0b7: pop
      // 0b8: aload 5
      // 0ba: aload 4
      // 0bc: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 0bf: pop
      // 0c0: aload 3
      // 0c1: aload 5
      // 0c3: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 0c6: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 0c9: new com/google/common/util/concurrent/AbstractFuture$Cancellation
      // 0cc: dup
      // 0cd: bipush 0
      // 0ce: aload 3
      // 0cf: invokespecial com/google/common/util/concurrent/AbstractFuture$Cancellation.<init> (ZLjava/lang/Throwable;)V
      // 0d2: areturn
      // 0d3: aload 4
      // 0d5: astore 3
      // 0d6: aload 4
      // 0d8: ifnonnull 0df
      // 0db: getstatic com/google/common/util/concurrent/AbstractFuture.NULL Ljava/lang/Object;
      // 0de: astore 3
      // 0df: aload 3
      // 0e0: areturn
      // 0e1: astore 0
      // 0e2: new com/google/common/util/concurrent/AbstractFuture$Failure
      // 0e5: dup
      // 0e6: aload 0
      // 0e7: invokespecial com/google/common/util/concurrent/AbstractFuture$Failure.<init> (Ljava/lang/Throwable;)V
      // 0ea: areturn
      // 0eb: astore 3
      // 0ec: iload 2
      // 0ed: ifne 12c
      // 0f0: aload 0
      // 0f1: invokestatic java/lang/String.valueOf (Ljava/lang/Object;)Ljava/lang/String;
      // 0f4: astore 4
      // 0f6: new java/lang/StringBuilder
      // 0f9: dup
      // 0fa: aload 4
      // 0fc: invokestatic java/lang/String.valueOf (Ljava/lang/Object;)Ljava/lang/String;
      // 0ff: invokevirtual java/lang/String.length ()I
      // 102: bipush 77
      // 104: iadd
      // 105: invokespecial java/lang/StringBuilder.<init> (I)V
      // 108: astore 0
      // 109: aload 0
      // 10a: ldc_w "get() threw CancellationException, despite reporting isCancelled() == false: "
      // 10d: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 110: pop
      // 111: aload 0
      // 112: aload 4
      // 114: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 117: pop
      // 118: new com/google/common/util/concurrent/AbstractFuture$Failure
      // 11b: dup
      // 11c: new java/lang/IllegalArgumentException
      // 11f: dup
      // 120: aload 0
      // 121: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 124: aload 3
      // 125: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;Ljava/lang/Throwable;)V
      // 128: invokespecial com/google/common/util/concurrent/AbstractFuture$Failure.<init> (Ljava/lang/Throwable;)V
      // 12b: areturn
      // 12c: new com/google/common/util/concurrent/AbstractFuture$Cancellation
      // 12f: dup
      // 130: bipush 0
      // 131: aload 3
      // 132: invokespecial com/google/common/util/concurrent/AbstractFuture$Cancellation.<init> (ZLjava/lang/Throwable;)V
      // 135: areturn
      // 136: astore 3
      // 137: iload 2
      // 138: ifeq 178
      // 13b: aload 0
      // 13c: invokestatic java/lang/String.valueOf (Ljava/lang/Object;)Ljava/lang/String;
      // 13f: astore 4
      // 141: new java/lang/StringBuilder
      // 144: dup
      // 145: aload 4
      // 147: invokestatic java/lang/String.valueOf (Ljava/lang/Object;)Ljava/lang/String;
      // 14a: invokevirtual java/lang/String.length ()I
      // 14d: bipush 84
      // 14f: iadd
      // 150: invokespecial java/lang/StringBuilder.<init> (I)V
      // 153: astore 0
      // 154: aload 0
      // 155: ldc_w "get() did not throw CancellationException, despite reporting isCancelled() == true: "
      // 158: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 15b: pop
      // 15c: aload 0
      // 15d: aload 4
      // 15f: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 162: pop
      // 163: new com/google/common/util/concurrent/AbstractFuture$Cancellation
      // 166: dup
      // 167: bipush 0
      // 168: new java/lang/IllegalArgumentException
      // 16b: dup
      // 16c: aload 0
      // 16d: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 170: aload 3
      // 171: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;Ljava/lang/Throwable;)V
      // 174: invokespecial com/google/common/util/concurrent/AbstractFuture$Cancellation.<init> (ZLjava/lang/Throwable;)V
      // 177: areturn
      // 178: new com/google/common/util/concurrent/AbstractFuture$Failure
      // 17b: dup
      // 17c: aload 3
      // 17d: invokevirtual java/util/concurrent/ExecutionException.getCause ()Ljava/lang/Throwable;
      // 180: invokespecial com/google/common/util/concurrent/AbstractFuture$Failure.<init> (Ljava/lang/Throwable;)V
      // 183: areturn
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @ParametricNullness
   private static <V> V getUninterruptibly(Future<V> var0) throws ExecutionException {
      boolean var1 = false;

      Object var2;
      while (true) {
         boolean var5 = false /* VF: Semaphore variable */;

         try {
            var5 = true;
            var2 = var0.get();
            var5 = false;
            break;
         } catch (InterruptedException var6) {
            var5 = false;
         } finally {
            if (var5) {
               if (var1) {
                  Thread.currentThread().interrupt();
               }
            }
         }

         var1 = true;
      }

      if (var1) {
         Thread.currentThread().interrupt();
      }

      return (V)var2;
   }

   private void releaseWaiters() {
      AbstractFuture.Waiter var1;
      do {
         var1 = this.waiters;
      } while (!ATOMIC_HELPER.casWaiters(this, var1, AbstractFuture.Waiter.TOMBSTONE));

      while (var1 != null) {
         var1.unpark();
         var1 = var1.next;
      }
   }

   private void removeWaiter(AbstractFuture.Waiter var1) {
      var1.thread = null;

      label30:
      while (true) {
         var1 = this.waiters;
         if (var1 == AbstractFuture.Waiter.TOMBSTONE) {
            return;
         }

         AbstractFuture.Waiter var2 = null;

         while (var1 != null) {
            AbstractFuture.Waiter var4 = var1.next;
            AbstractFuture.Waiter var3;
            if (var1.thread != null) {
               var3 = var1;
            } else if (var2 != null) {
               var2.next = var4;
               var3 = var2;
               if (var2.thread == null) {
                  continue label30;
               }
            } else {
               var3 = var2;
               if (!ATOMIC_HELPER.casWaiters(this, var1, var4)) {
                  continue label30;
               }
            }

            var1 = var4;
            var2 = var3;
         }

         return;
      }
   }

   @Override
   public void addListener(Runnable var1, Executor var2) {
      Preconditions.checkNotNull(var1, "Runnable was null.");
      Preconditions.checkNotNull(var2, "Executor was null.");
      if (!this.isDone()) {
         AbstractFuture.Listener var3 = this.listeners;
         if (var3 != AbstractFuture.Listener.TOMBSTONE) {
            AbstractFuture.Listener var5 = new AbstractFuture.Listener(var1, var2);

            AbstractFuture.Listener var4;
            do {
               var5.next = var3;
               if (ATOMIC_HELPER.casListeners(this, var3, var5)) {
                  return;
               }

               var4 = this.listeners;
               var3 = var4;
            } while (var4 != AbstractFuture.Listener.TOMBSTONE);
         }
      }

      executeListener(var1, var2);
   }

   protected void afterDone() {
   }

   @Override
   public boolean cancel(boolean var1) {
      Object var8 = this.value;
      boolean var4 = true;
      boolean var2;
      if (var8 == null) {
         var2 = true;
      } else {
         var2 = false;
      }

      boolean var13;
      if (var2 | var8 instanceof AbstractFuture.SetFuture) {
         AbstractFuture.Cancellation var6;
         if (GENERATE_CANCELLATION_CAUSES) {
            var6 = new AbstractFuture.Cancellation(var1, new CancellationException("Future.cancel() was called."));
         } else {
            AbstractFuture.Cancellation var5;
            if (var1) {
               var5 = AbstractFuture.Cancellation.CAUSELESS_INTERRUPTED;
            } else {
               var5 = AbstractFuture.Cancellation.CAUSELESS_CANCELLED;
            }

            Objects.requireNonNull(var5);
            var6 = var5;
         }

         var13 = false;
         AbstractFuture var7 = this;
         ListenableFuture var10 = (ListenableFuture)var8;

         while (true) {
            while (!ATOMIC_HELPER.casValue(var7, var10, var6)) {
               var8 = var7.value;
               var10 = (ListenableFuture)var8;
               if (!(var8 instanceof AbstractFuture.SetFuture)) {
                  return var13;
               }
            }

            if (var1) {
               var7.interruptTask();
            }

            complete(var7);
            var13 = var4;
            if (!(var10 instanceof AbstractFuture.SetFuture)) {
               break;
            }

            var10 = ((AbstractFuture.SetFuture)var10).future;
            if (!(var10 instanceof AbstractFuture.Trusted)) {
               var10.cancel(var1);
               var13 = var4;
               break;
            }

            var7 = (AbstractFuture)var10;
            var10 = (ListenableFuture)var7.value;
            if (var10 == null) {
               var2 = true;
            } else {
               var2 = false;
            }

            var13 = var4;
            if (!(var2 | var10 instanceof AbstractFuture.SetFuture)) {
               break;
            }

            var13 = true;
         }
      } else {
         var13 = false;
      }

      return var13;
   }

   @ParametricNullness
   @Override
   public V get() throws InterruptedException, ExecutionException {
      if (!Thread.interrupted()) {
         Object var2 = this.value;
         boolean var1;
         if (var2 != null) {
            var1 = true;
         } else {
            var1 = false;
         }

         if (var1 & (var2 instanceof AbstractFuture.SetFuture ^ true)) {
            return this.getDoneValue(var2);
         } else {
            var2 = this.waiters;
            if (var2 != AbstractFuture.Waiter.TOMBSTONE) {
               AbstractFuture.Waiter var4 = new AbstractFuture.Waiter();

               AbstractFuture.Waiter var3;
               do {
                  var4.setNext((AbstractFuture.Waiter)var2);
                  if (ATOMIC_HELPER.casWaiters(this, (AbstractFuture.Waiter)var2, var4)) {
                     do {
                        LockSupport.park(this);
                        if (Thread.interrupted()) {
                           this.removeWaiter(var4);
                           throw new InterruptedException();
                        }

                        var2 = this.value;
                        if (var2 != null) {
                           var1 = true;
                        } else {
                           var1 = false;
                        }
                     } while (!(var1 & (var2 instanceof AbstractFuture.SetFuture ^ true)));

                     return this.getDoneValue(var2);
                  }

                  var3 = this.waiters;
                  var2 = var3;
               } while (var3 != AbstractFuture.Waiter.TOMBSTONE);
            }

            var2 = this.value;
            Objects.requireNonNull(var2);
            return this.getDoneValue(var2);
         }
      } else {
         throw new InterruptedException();
      }
   }

   @ParametricNullness
   @Override
   public V get(long var1, TimeUnit var3) throws InterruptedException, TimeoutException, ExecutionException {
      long var10 = var3.toNanos(var1);
      if (!Thread.interrupted()) {
         StringBuilder var12 = (StringBuilder)this.value;
         boolean var4;
         if (var12 != null) {
            var4 = true;
         } else {
            var4 = false;
         }

         if (var4 & (var12 instanceof AbstractFuture.SetFuture ^ true)) {
            return this.getDoneValue(var12);
         } else {
            long var8;
            if (var10 > 0L) {
               var8 = System.nanoTime() + var10;
            } else {
               var8 = 0L;
            }

            label121: {
               long var6 = var10;
               if (var10 >= 1000L) {
                  var12 = this.waiters;
                  if (var12 == AbstractFuture.Waiter.TOMBSTONE) {
                     break label121;
                  }

                  AbstractFuture.Waiter var14 = new AbstractFuture.Waiter();

                  while (true) {
                     var14.setNext((AbstractFuture.Waiter)var12);
                     if (ATOMIC_HELPER.casWaiters(this, (AbstractFuture.Waiter)var12, var14)) {
                        do {
                           OverflowAvoidingLockSupport.parkNanos(this, var10);
                           if (Thread.interrupted()) {
                              this.removeWaiter(var14);
                              throw new InterruptedException();
                           }

                           var12 = this.value;
                           if (var12 != null) {
                              var4 = true;
                           } else {
                              var4 = false;
                           }

                           if (var4 & (var12 instanceof AbstractFuture.SetFuture ^ true)) {
                              return this.getDoneValue(var12);
                           }

                           var6 = var8 - System.nanoTime();
                           var10 = var6;
                        } while (var6 >= 1000L);

                        this.removeWaiter(var14);
                        break;
                     }

                     AbstractFuture.Waiter var13 = this.waiters;
                     var12 = var13;
                     if (var13 == AbstractFuture.Waiter.TOMBSTONE) {
                        break label121;
                     }
                  }
               }

               while (var6 > 0L) {
                  var12 = this.value;
                  if (var12 != null) {
                     var4 = true;
                  } else {
                     var4 = false;
                  }

                  if (var4 & (var12 instanceof AbstractFuture.SetFuture ^ true)) {
                     return this.getDoneValue(var12);
                  }

                  if (Thread.interrupted()) {
                     throw new InterruptedException();
                  }

                  var6 = var8 - System.nanoTime();
               }

               String var40 = this.toString();
               String var15 = var3.toString().toLowerCase(Locale.ROOT);
               String var38 = var3.toString().toLowerCase(Locale.ROOT);
               var12 = new StringBuilder(String.valueOf(var38).length() + 28);
               var12.append("Waited ");
               var12.append(var1);
               var12.append(" ");
               var12.append(var38);
               var38 = var12.toString();
               String var32 = var38;
               if (var6 + 1000L < 0L) {
                  String var33 = String.valueOf(var38).concat(" (plus ");
                  var6 = -var6;
                  var1 = var3.convert(var6, TimeUnit.NANOSECONDS);
                  var6 -= var3.toNanos(var1);
                  long var41;
                  int var5 = (var41 = var1 - 0L) == 0L ? 0 : (var41 < 0L ? -1 : 1);
                  if (var5 != 0 && var6 <= 1000L) {
                     var4 = false;
                  } else {
                     var4 = true;
                  }

                  String var17 = var33;
                  if (var5 > 0) {
                     String var18 = String.valueOf(var33);
                     var12 = new StringBuilder(String.valueOf(var18).length() + 21 + String.valueOf(var15).length());
                     var12.append(var18);
                     var12.append(var1);
                     var12.append(" ");
                     var12.append(var15);
                     String var35 = var12.toString();
                     String var19 = var35;
                     if (var4) {
                        var19 = String.valueOf(var35).concat(",");
                     }

                     var17 = String.valueOf(var19).concat(" ");
                  }

                  String var36 = var17;
                  if (var4) {
                     String var37 = String.valueOf(var17);
                     StringBuilder var20 = new StringBuilder(String.valueOf(var37).length() + 33);
                     var20.append(var37);
                     var20.append(var6);
                     var20.append(" nanoseconds ");
                     var36 = var20.toString();
                  }

                  var32 = String.valueOf(var36).concat("delay)");
               }

               if (this.isDone()) {
                  throw new TimeoutException(String.valueOf(var32).concat(" but future completed as timeout expired"));
               }

               StringBuilder var21 = new StringBuilder(String.valueOf(var32).length() + 5 + String.valueOf(var40).length());
               var21.append(var32);
               var21.append(" for ");
               var21.append(var40);
               throw new TimeoutException(var21.toString());
            }

            Object var22 = this.value;
            Objects.requireNonNull(var22);
            return this.getDoneValue(var22);
         }
      } else {
         throw new InterruptedException();
      }
   }

   protected void interruptTask() {
   }

   @Override
   public boolean isCancelled() {
      return this.value instanceof AbstractFuture.Cancellation;
   }

   @Override
   public boolean isDone() {
      Object var2 = this.value;
      boolean var1;
      if (var2 != null) {
         var1 = true;
      } else {
         var1 = false;
      }

      return (var2 instanceof AbstractFuture.SetFuture ^ true) & var1;
   }

   final void maybePropagateCancellationTo(@CheckForNull Future<?> var1) {
      boolean var2;
      if (var1 != null) {
         var2 = true;
      } else {
         var2 = false;
      }

      if (var2 & this.isCancelled()) {
         var1.cancel(this.wasInterrupted());
      }
   }

   @CheckForNull
   protected String pendingToString() {
      if (this instanceof ScheduledFuture) {
         long var1 = ((ScheduledFuture)this).getDelay(TimeUnit.MILLISECONDS);
         StringBuilder var3 = new StringBuilder(41);
         var3.append("remaining delay=[");
         var3.append(var1);
         var3.append(" ms]");
         return var3.toString();
      } else {
         return null;
      }
   }

   protected boolean set(@ParametricNullness V var1) {
      Object var2 = var1;
      if (var1 == null) {
         var2 = NULL;
      }

      if (ATOMIC_HELPER.casValue(this, null, var2)) {
         complete(this);
         return true;
      } else {
         return false;
      }
   }

   protected boolean setException(Throwable var1) {
      AbstractFuture.Failure var2 = new AbstractFuture.Failure(Preconditions.checkNotNull(var1));
      if (ATOMIC_HELPER.casValue(this, null, var2)) {
         complete(this);
         return true;
      } else {
         return false;
      }
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   protected boolean setFuture(ListenableFuture<? extends V> var1) {
      Preconditions.checkNotNull(var1);
      Object var3 = this.value;
      Object var2 = var3;
      if (var3 == null) {
         if (var1.isDone()) {
            Object var11 = getFutureValue(var1);
            if (ATOMIC_HELPER.casValue(this, null, var11)) {
               complete(this);
               return true;
            }

            return false;
         }

         var2 = new AbstractFuture.SetFuture<>(this, var1);
         if (ATOMIC_HELPER.casValue(this, null, var2)) {
            try {
               var1.addListener((Runnable)var2, DirectExecutor.INSTANCE);
            } catch (Throwable var9) {
               var3 = var9;

               try {
                  var10 = new AbstractFuture.Failure((Throwable)var3);
               } finally {
                  ;
               }

               ATOMIC_HELPER.casValue(this, var2, var10);
               return true;
            }

            return true;
         }

         var2 = this.value;
      }

      if (var2 instanceof AbstractFuture.Cancellation) {
         var1.cancel(((AbstractFuture.Cancellation)var2).wasInterrupted);
      }

      return false;
   }

   @Override
   public String toString() {
      StringBuilder var1 = new StringBuilder();
      if (this.getClass().getName().startsWith("com.google.common.util.concurrent.")) {
         var1.append(this.getClass().getSimpleName());
      } else {
         var1.append(this.getClass().getName());
      }

      var1.append('@');
      var1.append(Integer.toHexString(System.identityHashCode(this)));
      var1.append("[status=");
      if (this.isCancelled()) {
         var1.append("CANCELLED");
      } else if (this.isDone()) {
         this.addDoneString(var1);
      } else {
         this.addPendingString(var1);
      }

      var1.append("]");
      return var1.toString();
   }

   @CheckForNull
   @Override
   protected final Throwable tryInternalFastPathGetFailure() {
      if (this instanceof AbstractFuture.Trusted) {
         Object var1 = this.value;
         if (var1 instanceof AbstractFuture.Failure) {
            return ((AbstractFuture.Failure)var1).exception;
         }
      }

      return null;
   }

   protected final boolean wasInterrupted() {
      Object var2 = this.value;
      boolean var1;
      if (var2 instanceof AbstractFuture.Cancellation && ((AbstractFuture.Cancellation)var2).wasInterrupted) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   private abstract static class AtomicHelper {
      private AtomicHelper() {
      }

      abstract boolean casListeners(AbstractFuture<?> var1, @CheckForNull AbstractFuture.Listener var2, AbstractFuture.Listener var3);

      abstract boolean casValue(AbstractFuture<?> var1, @CheckForNull Object var2, Object var3);

      abstract boolean casWaiters(AbstractFuture<?> var1, @CheckForNull AbstractFuture.Waiter var2, @CheckForNull AbstractFuture.Waiter var3);

      abstract void putNext(AbstractFuture.Waiter var1, @CheckForNull AbstractFuture.Waiter var2);

      abstract void putThread(AbstractFuture.Waiter var1, Thread var2);
   }

   private static final class Cancellation {
      @CheckForNull
      static final AbstractFuture.Cancellation CAUSELESS_CANCELLED;
      @CheckForNull
      static final AbstractFuture.Cancellation CAUSELESS_INTERRUPTED;
      @CheckForNull
      final Throwable cause;
      final boolean wasInterrupted;

      static {
         if (AbstractFuture.GENERATE_CANCELLATION_CAUSES) {
            CAUSELESS_CANCELLED = null;
            CAUSELESS_INTERRUPTED = null;
         } else {
            CAUSELESS_CANCELLED = new AbstractFuture.Cancellation(false, null);
            CAUSELESS_INTERRUPTED = new AbstractFuture.Cancellation(true, null);
         }
      }

      Cancellation(boolean var1, @CheckForNull Throwable var2) {
         this.wasInterrupted = var1;
         this.cause = var2;
      }
   }

   private static final class Failure {
      static final AbstractFuture.Failure FALLBACK_INSTANCE = new AbstractFuture.Failure(
         new Throwable("Failure occurred while trying to finish a future.") {
            // $VF: Could not create synchronized statement, marking monitor enters and exits
            // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
            @Override
            public Throwable fillInStackTrace() {
               synchronized (this){} // $VF: monitorenter 
               // $VF: monitorexit
               return this;
            }
         }
      );
      final Throwable exception;

      Failure(Throwable var1) {
         this.exception = Preconditions.checkNotNull(var1);
      }
   }

   private static final class Listener {
      static final AbstractFuture.Listener TOMBSTONE = new AbstractFuture.Listener();
      @CheckForNull
      final Executor executor;
      @CheckForNull
      AbstractFuture.Listener next;
      @CheckForNull
      final Runnable task;

      Listener() {
         this.task = null;
         this.executor = null;
      }

      Listener(Runnable var1, Executor var2) {
         this.task = var1;
         this.executor = var2;
      }
   }

   private static final class SafeAtomicHelper extends AbstractFuture.AtomicHelper {
      final AtomicReferenceFieldUpdater<AbstractFuture, AbstractFuture.Listener> listenersUpdater;
      final AtomicReferenceFieldUpdater<AbstractFuture, Object> valueUpdater;
      final AtomicReferenceFieldUpdater<AbstractFuture.Waiter, AbstractFuture.Waiter> waiterNextUpdater;
      final AtomicReferenceFieldUpdater<AbstractFuture.Waiter, Thread> waiterThreadUpdater;
      final AtomicReferenceFieldUpdater<AbstractFuture, AbstractFuture.Waiter> waitersUpdater;

      SafeAtomicHelper(
         AtomicReferenceFieldUpdater<AbstractFuture.Waiter, Thread> var1,
         AtomicReferenceFieldUpdater<AbstractFuture.Waiter, AbstractFuture.Waiter> var2,
         AtomicReferenceFieldUpdater<AbstractFuture, AbstractFuture.Waiter> var3,
         AtomicReferenceFieldUpdater<AbstractFuture, AbstractFuture.Listener> var4,
         AtomicReferenceFieldUpdater<AbstractFuture, Object> var5
      ) {
         this.waiterThreadUpdater = var1;
         this.waiterNextUpdater = var2;
         this.waitersUpdater = var3;
         this.listenersUpdater = var4;
         this.valueUpdater = var5;
      }

      @Override
      boolean casListeners(AbstractFuture<?> var1, @CheckForNull AbstractFuture.Listener var2, AbstractFuture.Listener var3) {
         return this.listenersUpdater.compareAndSet(var1, var2, var3);
      }

      @Override
      boolean casValue(AbstractFuture<?> var1, @CheckForNull Object var2, Object var3) {
         return this.valueUpdater.compareAndSet(var1, var2, var3);
      }

      @Override
      boolean casWaiters(AbstractFuture<?> var1, @CheckForNull AbstractFuture.Waiter var2, @CheckForNull AbstractFuture.Waiter var3) {
         return this.waitersUpdater.compareAndSet(var1, var2, var3);
      }

      @Override
      void putNext(AbstractFuture.Waiter var1, @CheckForNull AbstractFuture.Waiter var2) {
         this.waiterNextUpdater.lazySet(var1, var2);
      }

      @Override
      void putThread(AbstractFuture.Waiter var1, Thread var2) {
         this.waiterThreadUpdater.lazySet(var1, var2);
      }
   }

   private static final class SetFuture<V> implements Runnable {
      final ListenableFuture<? extends V> future;
      final AbstractFuture<V> owner;

      SetFuture(AbstractFuture<V> var1, ListenableFuture<? extends V> var2) {
         this.owner = var1;
         this.future = var2;
      }

      @Override
      public void run() {
         if (this.owner.value == this) {
            Object var1 = AbstractFuture.getFutureValue(this.future);
            if (AbstractFuture.ATOMIC_HELPER.casValue(this.owner, this, var1)) {
               AbstractFuture.complete(this.owner);
            }
         }
      }
   }

   private static final class SynchronizedHelper extends AbstractFuture.AtomicHelper {
      private SynchronizedHelper() {
      }

      // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
      // $VF: Could not inline inconsistent finally blocks
      // $VF: Could not create synchronized statement, marking monitor enters and exits
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      @Override
      boolean casListeners(AbstractFuture<?> var1, @CheckForNull AbstractFuture.Listener var2, AbstractFuture.Listener var3) {
         synchronized (var1){} // $VF: monitorenter 

         Throwable var10000;
         label97: {
            try {
               if (var1.listeners == var2) {
                  var1.listeners = var3;
                  // $VF: monitorexit
                  return true;
               }

               // $VF: monitorexit
            } catch (Throwable var15) {
               var10000 = var15;
               boolean var10001 = false;
               break label97;
            }

            label90:
            try {
               return false;
            } catch (Throwable var14) {
               var10000 = var14;
               boolean var17 = false;
               break label90;
            }
         }

         while (true) {
            Throwable var16 = var10000;

            try {
               // $VF: monitorexit
               throw var16;
            } catch (Throwable var13) {
               var10000 = var13;
               boolean var18 = false;
               continue;
            }
         }
      }

      // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
      // $VF: Could not inline inconsistent finally blocks
      // $VF: Could not create synchronized statement, marking monitor enters and exits
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      @Override
      boolean casValue(AbstractFuture<?> var1, @CheckForNull Object var2, Object var3) {
         synchronized (var1){} // $VF: monitorenter 

         Throwable var10000;
         label97: {
            try {
               if (var1.value == var2) {
                  var1.value = var3;
                  // $VF: monitorexit
                  return true;
               }

               // $VF: monitorexit
            } catch (Throwable var15) {
               var10000 = var15;
               boolean var10001 = false;
               break label97;
            }

            label90:
            try {
               return false;
            } catch (Throwable var14) {
               var10000 = var14;
               boolean var17 = false;
               break label90;
            }
         }

         while (true) {
            var2 = var10000;

            try {
               // $VF: monitorexit
               throw var2;
            } catch (Throwable var13) {
               var10000 = var13;
               boolean var18 = false;
               continue;
            }
         }
      }

      // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
      // $VF: Could not inline inconsistent finally blocks
      // $VF: Could not create synchronized statement, marking monitor enters and exits
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      @Override
      boolean casWaiters(AbstractFuture<?> var1, @CheckForNull AbstractFuture.Waiter var2, @CheckForNull AbstractFuture.Waiter var3) {
         synchronized (var1){} // $VF: monitorenter 

         Throwable var10000;
         label97: {
            try {
               if (var1.waiters == var2) {
                  var1.waiters = var3;
                  // $VF: monitorexit
                  return true;
               }

               // $VF: monitorexit
            } catch (Throwable var15) {
               var10000 = var15;
               boolean var10001 = false;
               break label97;
            }

            label90:
            try {
               return false;
            } catch (Throwable var14) {
               var10000 = var14;
               boolean var17 = false;
               break label90;
            }
         }

         while (true) {
            Throwable var16 = var10000;

            try {
               // $VF: monitorexit
               throw var16;
            } catch (Throwable var13) {
               var10000 = var13;
               boolean var18 = false;
               continue;
            }
         }
      }

      @Override
      void putNext(AbstractFuture.Waiter var1, @CheckForNull AbstractFuture.Waiter var2) {
         var1.next = var2;
      }

      @Override
      void putThread(AbstractFuture.Waiter var1, Thread var2) {
         var1.thread = var2;
      }
   }

   interface Trusted<V> extends ListenableFuture<V> {
   }

   abstract static class TrustedFuture<V> extends AbstractFuture<V> implements AbstractFuture.Trusted<V> {
      @Override
      public final void addListener(Runnable var1, Executor var2) {
         super.addListener(var1, var2);
      }

      @Override
      public final boolean cancel(boolean var1) {
         return super.cancel(var1);
      }

      @ParametricNullness
      @Override
      public final V get() throws InterruptedException, ExecutionException {
         return super.get();
      }

      @ParametricNullness
      @Override
      public final V get(long var1, TimeUnit var3) throws InterruptedException, ExecutionException, TimeoutException {
         return super.get(var1, var3);
      }

      @Override
      public final boolean isCancelled() {
         return super.isCancelled();
      }

      @Override
      public final boolean isDone() {
         return super.isDone();
      }
   }

   private static final class UnsafeAtomicHelper extends AbstractFuture.AtomicHelper {
      static final long LISTENERS_OFFSET;
      static final Unsafe UNSAFE;
      static final long VALUE_OFFSET;
      static final long WAITERS_OFFSET;
      static final long WAITER_NEXT_OFFSET;
      static final long WAITER_THREAD_OFFSET;

      static {
         Unsafe var5;
         try {
            var5 = Unsafe.getUnsafe();
         } catch (SecurityException var4) {
            try {
               PrivilegedExceptionAction var0 = new PrivilegedExceptionAction<Unsafe>() {
                  public Unsafe run() throws Exception {
                     Class<Unsafe> var3 = Unsafe.class;

                     for (Field var5 : var3.getDeclaredFields()) {
                        var5.setAccessible(true);
                        Object var6 = var5.get(null);
                        if (var3.isInstance(var6)) {
                           return var3.cast(var6);
                        }
                     }

                     throw new NoSuchFieldError("the Unsafe");
                  }
               };
               var5 = AccessController.doPrivileged(var0);
            } catch (PrivilegedActionException var3) {
               throw new RuntimeException("Could not initialize intrinsics", var3.getCause());
            }
         }

         Class<AbstractFuture> var1 = AbstractFuture.class;

         try {
            WAITERS_OFFSET = var5.objectFieldOffset(var1.getDeclaredField("waiters"));
            LISTENERS_OFFSET = var5.objectFieldOffset(var1.getDeclaredField("listeners"));
            VALUE_OFFSET = var5.objectFieldOffset(var1.getDeclaredField("value"));
            WAITER_THREAD_OFFSET = var5.objectFieldOffset(AbstractFuture.Waiter.class.getDeclaredField("thread"));
            WAITER_NEXT_OFFSET = var5.objectFieldOffset(AbstractFuture.Waiter.class.getDeclaredField("next"));
            UNSAFE = var5;
         } catch (Exception var2) {
            Throwables.throwIfUnchecked(var2);
            throw new RuntimeException(var2);
         }
      }

      private UnsafeAtomicHelper() {
      }

      @Override
      boolean casListeners(AbstractFuture<?> var1, @CheckForNull AbstractFuture.Listener var2, AbstractFuture.Listener var3) {
         return UNSAFE.compareAndSwapObject(var1, LISTENERS_OFFSET, var2, var3);
      }

      @Override
      boolean casValue(AbstractFuture<?> var1, @CheckForNull Object var2, Object var3) {
         return UNSAFE.compareAndSwapObject(var1, VALUE_OFFSET, var2, var3);
      }

      @Override
      boolean casWaiters(AbstractFuture<?> var1, @CheckForNull AbstractFuture.Waiter var2, @CheckForNull AbstractFuture.Waiter var3) {
         return UNSAFE.compareAndSwapObject(var1, WAITERS_OFFSET, var2, var3);
      }

      @Override
      void putNext(AbstractFuture.Waiter var1, @CheckForNull AbstractFuture.Waiter var2) {
         UNSAFE.putObject(var1, WAITER_NEXT_OFFSET, var2);
      }

      @Override
      void putThread(AbstractFuture.Waiter var1, Thread var2) {
         UNSAFE.putObject(var1, WAITER_THREAD_OFFSET, var2);
      }
   }

   private static final class Waiter {
      static final AbstractFuture.Waiter TOMBSTONE = new AbstractFuture.Waiter(false);
      @CheckForNull
      volatile AbstractFuture.Waiter next;
      @CheckForNull
      volatile Thread thread;

      Waiter() {
         AbstractFuture.ATOMIC_HELPER.putThread(this, Thread.currentThread());
      }

      Waiter(boolean var1) {
      }

      void setNext(@CheckForNull AbstractFuture.Waiter var1) {
         AbstractFuture.ATOMIC_HELPER.putNext(this, var1);
      }

      void unpark() {
         Thread var1 = this.thread;
         if (var1 != null) {
            this.thread = null;
            LockSupport.unpark(var1);
         }
      }
   }
}
