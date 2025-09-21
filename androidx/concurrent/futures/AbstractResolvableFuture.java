package androidx.concurrent.futures;

import com.google.common.util.concurrent.ListenableFuture;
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

public abstract class AbstractResolvableFuture<V> implements ListenableFuture<V> {
   static final AbstractResolvableFuture.AtomicHelper ATOMIC_HELPER;
   static final boolean GENERATE_CANCELLATION_CAUSES = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
   private static final Object NULL;
   private static final long SPIN_THRESHOLD_NANOS = 1000L;
   private static final Logger log;
   volatile AbstractResolvableFuture.Listener listeners;
   volatile Object value;
   volatile AbstractResolvableFuture.Waiter waiters;

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      Class<AbstractResolvableFuture> var1 = AbstractResolvableFuture.class;
      log = Logger.getLogger(var1.getName());
      boolean var3 = false /* VF: Semaphore variable */;

      Object var0;
      label28: {
         try {
            var3 = true;
            var0 = new AbstractResolvableFuture.SafeAtomicHelper(
               AtomicReferenceFieldUpdater.newUpdater(AbstractResolvableFuture.Waiter.class, Thread.class, "thread"),
               AtomicReferenceFieldUpdater.newUpdater(AbstractResolvableFuture.Waiter.class, AbstractResolvableFuture.Waiter.class, "next"),
               AtomicReferenceFieldUpdater.newUpdater(var1, AbstractResolvableFuture.Waiter.class, "waiters"),
               AtomicReferenceFieldUpdater.newUpdater(var1, AbstractResolvableFuture.Listener.class, "listeners"),
               AtomicReferenceFieldUpdater.newUpdater(var1, Object.class, "value")
            );
            var3 = false;
         } finally {
            if (var3) {
               var0 = new AbstractResolvableFuture.SynchronizedHelper();
               break label28;
            }
         }

         var1 = null;
      }

      ATOMIC_HELPER = (AbstractResolvableFuture.AtomicHelper)var0;
      if (var1 != null) {
         log.log(Level.SEVERE, "SafeAtomicHelper is broken!", (Throwable)var1);
      }

      NULL = new Object();
   }

   protected AbstractResolvableFuture() {
   }

   private void addDoneString(StringBuilder var1) {
      try {
         Object var2 = getUninterruptibly(this);
         var1.append("SUCCESS, result=[");
         var1.append(this.userObjectToString(var2));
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

   private static CancellationException cancellationExceptionWithCause(String var0, Throwable var1) {
      CancellationException var2 = new CancellationException(var0);
      var2.initCause(var1);
      return var2;
   }

   static <T> T checkNotNull(T var0) {
      Objects.requireNonNull(var0);
      return (T)var0;
   }

   private AbstractResolvableFuture.Listener clearListeners(AbstractResolvableFuture.Listener var1) {
      AbstractResolvableFuture.Listener var3;
      do {
         var3 = this.listeners;
      } while (!ATOMIC_HELPER.casListeners(this, var3, AbstractResolvableFuture.Listener.TOMBSTONE));

      AbstractResolvableFuture.Listener var2 = var1;
      var1 = var3;

      while (var1 != null) {
         var3 = var1.next;
         var1.next = var2;
         var2 = var1;
         var1 = var3;
      }

      return var2;
   }

   static void complete(AbstractResolvableFuture<?> var0) {
      AbstractResolvableFuture.Listener var1 = null;

      label24:
      while (true) {
         var0.releaseWaiters();
         var0.afterDone();
         var1 = var0.clearListeners(var1);

         while (var1 != null) {
            AbstractResolvableFuture.Listener var4 = var1.next;
            Runnable var2 = var1.task;
            if (var2 instanceof AbstractResolvableFuture.SetFuture) {
               AbstractResolvableFuture.SetFuture var6 = (AbstractResolvableFuture.SetFuture)var2;
               AbstractResolvableFuture var7 = var6.owner;
               if (var7.value == var6) {
                  Object var3 = getFutureValue(var6.future);
                  if (ATOMIC_HELPER.casValue(var7, var6, var3)) {
                     var1 = var4;
                     var0 = var7;
                     continue label24;
                  }
               }
            } else {
               executeListener(var2, var1.executor);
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
         Logger var2 = log;
         Level var5 = Level.SEVERE;
         StringBuilder var3 = new StringBuilder();
         var3.append("RuntimeException while executing runnable ");
         var3.append(var0);
         var3.append(" with executor ");
         var3.append(var1);
         var2.log(var5, var3.toString(), (Throwable)var6);
      }
   }

   private V getDoneValue(Object var1) throws ExecutionException {
      if (!(var1 instanceof AbstractResolvableFuture.Cancellation)) {
         if (!(var1 instanceof AbstractResolvableFuture.Failure)) {
            Object var2 = var1;
            if (var1 == NULL) {
               var2 = null;
            }

            return (V)var2;
         } else {
            throw new ExecutionException(((AbstractResolvableFuture.Failure)var1).exception);
         }
      } else {
         throw cancellationExceptionWithCause("Task was cancelled.", ((AbstractResolvableFuture.Cancellation)var1).cause);
      }
   }

   static Object getFutureValue(ListenableFuture<?> param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: aload 0
      // 01: instanceof androidx/concurrent/futures/AbstractResolvableFuture
      // 04: ifeq 43
      // 07: aload 0
      // 08: checkcast androidx/concurrent/futures/AbstractResolvableFuture
      // 0b: getfield androidx/concurrent/futures/AbstractResolvableFuture.value Ljava/lang/Object;
      // 0e: astore 2
      // 0f: aload 2
      // 10: astore 0
      // 11: aload 2
      // 12: instanceof androidx/concurrent/futures/AbstractResolvableFuture$Cancellation
      // 15: ifeq 41
      // 18: aload 2
      // 19: checkcast androidx/concurrent/futures/AbstractResolvableFuture$Cancellation
      // 1c: astore 3
      // 1d: aload 2
      // 1e: astore 0
      // 1f: aload 3
      // 20: getfield androidx/concurrent/futures/AbstractResolvableFuture$Cancellation.wasInterrupted Z
      // 23: ifeq 41
      // 26: aload 3
      // 27: getfield androidx/concurrent/futures/AbstractResolvableFuture$Cancellation.cause Ljava/lang/Throwable;
      // 2a: ifnull 3d
      // 2d: new androidx/concurrent/futures/AbstractResolvableFuture$Cancellation
      // 30: dup
      // 31: bipush 0
      // 32: aload 3
      // 33: getfield androidx/concurrent/futures/AbstractResolvableFuture$Cancellation.cause Ljava/lang/Throwable;
      // 36: invokespecial androidx/concurrent/futures/AbstractResolvableFuture$Cancellation.<init> (ZLjava/lang/Throwable;)V
      // 39: astore 0
      // 3a: goto 41
      // 3d: getstatic androidx/concurrent/futures/AbstractResolvableFuture$Cancellation.CAUSELESS_CANCELLED Landroidx/concurrent/futures/AbstractResolvableFuture$Cancellation;
      // 40: astore 0
      // 41: aload 0
      // 42: areturn
      // 43: aload 0
      // 44: invokeinterface com/google/common/util/concurrent/ListenableFuture.isCancelled ()Z 1
      // 49: istore 1
      // 4a: getstatic androidx/concurrent/futures/AbstractResolvableFuture.GENERATE_CANCELLATION_CAUSES Z
      // 4d: bipush 1
      // 4e: ixor
      // 4f: iload 1
      // 50: iand
      // 51: ifeq 58
      // 54: getstatic androidx/concurrent/futures/AbstractResolvableFuture$Cancellation.CAUSELESS_CANCELLED Landroidx/concurrent/futures/AbstractResolvableFuture$Cancellation;
      // 57: areturn
      // 58: aload 0
      // 59: invokestatic androidx/concurrent/futures/AbstractResolvableFuture.getUninterruptibly (Ljava/util/concurrent/Future;)Ljava/lang/Object;
      // 5c: astore 3
      // 5d: aload 3
      // 5e: astore 2
      // 5f: aload 3
      // 60: ifnonnull 67
      // 63: getstatic androidx/concurrent/futures/AbstractResolvableFuture.NULL Ljava/lang/Object;
      // 66: astore 2
      // 67: aload 2
      // 68: areturn
      // 69: astore 0
      // 6a: new androidx/concurrent/futures/AbstractResolvableFuture$Failure
      // 6d: dup
      // 6e: aload 0
      // 6f: invokespecial androidx/concurrent/futures/AbstractResolvableFuture$Failure.<init> (Ljava/lang/Throwable;)V
      // 72: areturn
      // 73: astore 2
      // 74: iload 1
      // 75: ifne a2
      // 78: new java/lang/StringBuilder
      // 7b: dup
      // 7c: invokespecial java/lang/StringBuilder.<init> ()V
      // 7f: astore 3
      // 80: aload 3
      // 81: ldc_w "get() threw CancellationException, despite reporting isCancelled() == false: "
      // 84: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 87: pop
      // 88: aload 3
      // 89: aload 0
      // 8a: invokevirtual java/lang/StringBuilder.append (Ljava/lang/Object;)Ljava/lang/StringBuilder;
      // 8d: pop
      // 8e: new androidx/concurrent/futures/AbstractResolvableFuture$Failure
      // 91: dup
      // 92: new java/lang/IllegalArgumentException
      // 95: dup
      // 96: aload 3
      // 97: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 9a: aload 2
      // 9b: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;Ljava/lang/Throwable;)V
      // 9e: invokespecial androidx/concurrent/futures/AbstractResolvableFuture$Failure.<init> (Ljava/lang/Throwable;)V
      // a1: areturn
      // a2: new androidx/concurrent/futures/AbstractResolvableFuture$Cancellation
      // a5: dup
      // a6: bipush 0
      // a7: aload 2
      // a8: invokespecial androidx/concurrent/futures/AbstractResolvableFuture$Cancellation.<init> (ZLjava/lang/Throwable;)V
      // ab: areturn
      // ac: astore 0
      // ad: new androidx/concurrent/futures/AbstractResolvableFuture$Failure
      // b0: dup
      // b1: aload 0
      // b2: invokevirtual java/util/concurrent/ExecutionException.getCause ()Ljava/lang/Throwable;
      // b5: invokespecial androidx/concurrent/futures/AbstractResolvableFuture$Failure.<init> (Ljava/lang/Throwable;)V
      // b8: areturn
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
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
      AbstractResolvableFuture.Waiter var1;
      do {
         var1 = this.waiters;
      } while (!ATOMIC_HELPER.casWaiters(this, var1, AbstractResolvableFuture.Waiter.TOMBSTONE));

      while (var1 != null) {
         var1.unpark();
         var1 = var1.next;
      }
   }

   private void removeWaiter(AbstractResolvableFuture.Waiter var1) {
      var1.thread = null;

      label30:
      while (true) {
         var1 = this.waiters;
         if (var1 == AbstractResolvableFuture.Waiter.TOMBSTONE) {
            return;
         }

         AbstractResolvableFuture.Waiter var2 = null;

         while (var1 != null) {
            AbstractResolvableFuture.Waiter var4 = var1.next;
            AbstractResolvableFuture.Waiter var3;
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

   private String userObjectToString(Object var1) {
      return var1 == this ? "this future" : String.valueOf(var1);
   }

   public final void addListener(Runnable var1, Executor var2) {
      checkNotNull(var1);
      checkNotNull(var2);
      AbstractResolvableFuture.Listener var3 = this.listeners;
      if (var3 != AbstractResolvableFuture.Listener.TOMBSTONE) {
         AbstractResolvableFuture.Listener var5 = new AbstractResolvableFuture.Listener(var1, var2);

         AbstractResolvableFuture.Listener var4;
         do {
            var5.next = var3;
            if (ATOMIC_HELPER.casListeners(this, var3, var5)) {
               return;
            }

            var4 = this.listeners;
            var3 = var4;
         } while (var4 != AbstractResolvableFuture.Listener.TOMBSTONE);
      }

      executeListener(var1, var2);
   }

   protected void afterDone() {
   }

   public final boolean cancel(boolean var1) {
      ListenableFuture var6 = (ListenableFuture)this.value;
      boolean var4 = true;
      boolean var2;
      if (var6 == null) {
         var2 = true;
      } else {
         var2 = false;
      }

      boolean var11;
      if (var2 | var6 instanceof AbstractResolvableFuture.SetFuture) {
         AbstractResolvableFuture.Cancellation var5;
         if (GENERATE_CANCELLATION_CAUSES) {
            var5 = new AbstractResolvableFuture.Cancellation(var1, new CancellationException("Future.cancel() was called."));
         } else if (var1) {
            var5 = AbstractResolvableFuture.Cancellation.CAUSELESS_INTERRUPTED;
         } else {
            var5 = AbstractResolvableFuture.Cancellation.CAUSELESS_CANCELLED;
         }

         var11 = false;
         AbstractResolvableFuture var7 = this;

         while (true) {
            while (!ATOMIC_HELPER.casValue(var7, var6, var5)) {
               Object var8 = var7.value;
               var6 = (ListenableFuture)var8;
               if (!(var8 instanceof AbstractResolvableFuture.SetFuture)) {
                  return var11;
               }
            }

            if (var1) {
               var7.interruptTask();
            }

            complete(var7);
            var11 = var4;
            if (!(var6 instanceof AbstractResolvableFuture.SetFuture)) {
               break;
            }

            var6 = ((AbstractResolvableFuture.SetFuture)var6).future;
            if (!(var6 instanceof AbstractResolvableFuture)) {
               var6.cancel(var1);
               var11 = var4;
               break;
            }

            var7 = (AbstractResolvableFuture)var6;
            var6 = (ListenableFuture)var7.value;
            if (var6 == null) {
               var2 = true;
            } else {
               var2 = false;
            }

            var11 = var4;
            if (!(var2 | var6 instanceof AbstractResolvableFuture.SetFuture)) {
               break;
            }

            var11 = true;
         }
      } else {
         var11 = false;
      }

      return var11;
   }

   public final V get() throws InterruptedException, ExecutionException {
      if (!Thread.interrupted()) {
         Object var2 = this.value;
         boolean var1;
         if (var2 != null) {
            var1 = true;
         } else {
            var1 = false;
         }

         if (var1 & (var2 instanceof AbstractResolvableFuture.SetFuture ^ true)) {
            return this.getDoneValue(var2);
         } else {
            var2 = this.waiters;
            if (var2 != AbstractResolvableFuture.Waiter.TOMBSTONE) {
               AbstractResolvableFuture.Waiter var4 = new AbstractResolvableFuture.Waiter();

               AbstractResolvableFuture.Waiter var3;
               do {
                  var4.setNext((AbstractResolvableFuture.Waiter)var2);
                  if (ATOMIC_HELPER.casWaiters(this, (AbstractResolvableFuture.Waiter)var2, var4)) {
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
                     } while (!(var1 & (var2 instanceof AbstractResolvableFuture.SetFuture ^ true)));

                     return this.getDoneValue(var2);
                  }

                  var3 = this.waiters;
                  var2 = var3;
               } while (var3 != AbstractResolvableFuture.Waiter.TOMBSTONE);
            }

            return this.getDoneValue(this.value);
         }
      } else {
         throw new InterruptedException();
      }
   }

   public final V get(long var1, TimeUnit var3) throws InterruptedException, TimeoutException, ExecutionException {
      long var10 = var3.toNanos(var1);
      if (!Thread.interrupted()) {
         StringBuilder var12 = (StringBuilder)this.value;
         boolean var4;
         if (var12 != null) {
            var4 = true;
         } else {
            var4 = false;
         }

         if (var4 & (var12 instanceof AbstractResolvableFuture.SetFuture ^ true)) {
            return this.getDoneValue(var12);
         } else {
            long var8;
            if (var10 > 0L) {
               var8 = System.nanoTime() + var10;
            } else {
               var8 = 0L;
            }

            long var6 = var10;
            if (var10 >= 1000L) {
               var12 = this.waiters;
               if (var12 == AbstractResolvableFuture.Waiter.TOMBSTONE) {
                  return this.getDoneValue(this.value);
               }

               AbstractResolvableFuture.Waiter var14 = new AbstractResolvableFuture.Waiter();

               while (true) {
                  var14.setNext((AbstractResolvableFuture.Waiter)var12);
                  if (ATOMIC_HELPER.casWaiters(this, (AbstractResolvableFuture.Waiter)var12, var14)) {
                     do {
                        LockSupport.parkNanos(this, var10);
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

                        if (var4 & (var12 instanceof AbstractResolvableFuture.SetFuture ^ true)) {
                           return this.getDoneValue(var12);
                        }

                        var6 = var8 - System.nanoTime();
                        var10 = var6;
                     } while (var6 >= 1000L);

                     this.removeWaiter(var14);
                     break;
                  }

                  AbstractResolvableFuture.Waiter var13 = this.waiters;
                  var12 = var13;
                  if (var13 == AbstractResolvableFuture.Waiter.TOMBSTONE) {
                     return this.getDoneValue(this.value);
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

               if (var4 & (var12 instanceof AbstractResolvableFuture.SetFuture ^ true)) {
                  return this.getDoneValue(var12);
               }

               if (Thread.interrupted()) {
                  throw new InterruptedException();
               }

               var6 = var8 - System.nanoTime();
            }

            String var41 = this.toString();
            String var15 = var3.toString().toLowerCase(Locale.ROOT);
            var12 = new StringBuilder();
            var12.append("Waited ");
            var12.append(var1);
            var12.append(" ");
            var12.append(var3.toString().toLowerCase(Locale.ROOT));
            String var40 = var12.toString();
            String var33 = var40;
            if (var6 + 1000L < 0L) {
               var12 = new StringBuilder();
               var12.append(var40);
               var12.append(" (plus ");
               String var35 = var12.toString();
               var6 = -var6;
               var1 = var3.convert(var6, TimeUnit.NANOSECONDS);
               var6 -= var3.toNanos(var1);
               long var42;
               int var5 = (var42 = var1 - 0L) == 0L ? 0 : (var42 < 0L ? -1 : 1);
               if (var5 != 0 && var6 <= 1000L) {
                  var4 = false;
               } else {
                  var4 = true;
               }

               String var17 = var35;
               if (var5 > 0) {
                  StringBuilder var18 = new StringBuilder();
                  var18.append(var35);
                  var18.append(var1);
                  var18.append(" ");
                  var18.append(var15);
                  String var36 = var18.toString();
                  String var19 = var36;
                  if (var4) {
                     StringBuilder var20 = new StringBuilder();
                     var20.append(var36);
                     var20.append(",");
                     var19 = var20.toString();
                  }

                  var12 = new StringBuilder();
                  var12.append(var19);
                  var12.append(" ");
                  var17 = var12.toString();
               }

               String var38 = var17;
               if (var4) {
                  var12 = new StringBuilder();
                  var12.append(var17);
                  var12.append(var6);
                  var12.append(" nanoseconds ");
                  var38 = var12.toString();
               }

               StringBuilder var21 = new StringBuilder();
               var21.append(var38);
               var21.append("delay)");
               var33 = var21.toString();
            }

            if (this.isDone()) {
               StringBuilder var23 = new StringBuilder();
               var23.append(var33);
               var23.append(" but future completed as timeout expired");
               throw new TimeoutException(var23.toString());
            } else {
               StringBuilder var22 = new StringBuilder();
               var22.append(var33);
               var22.append(" for ");
               var22.append(var41);
               throw new TimeoutException(var22.toString());
            }
         }
      } else {
         throw new InterruptedException();
      }
   }

   protected void interruptTask() {
   }

   public final boolean isCancelled() {
      return this.value instanceof AbstractResolvableFuture.Cancellation;
   }

   public final boolean isDone() {
      Object var2 = this.value;
      boolean var1;
      if (var2 != null) {
         var1 = true;
      } else {
         var1 = false;
      }

      return (var2 instanceof AbstractResolvableFuture.SetFuture ^ true) & var1;
   }

   final void maybePropagateCancellationTo(Future<?> var1) {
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

   protected String pendingToString() {
      Object var2 = this.value;
      if (var2 instanceof AbstractResolvableFuture.SetFuture) {
         StringBuilder var3 = new StringBuilder();
         var3.append("setFuture=[");
         var3.append(this.userObjectToString(((AbstractResolvableFuture.SetFuture)var2).future));
         var3.append("]");
         return var3.toString();
      } else if (this instanceof ScheduledFuture) {
         StringBuilder var1 = new StringBuilder();
         var1.append("remaining delay=[");
         var1.append(((ScheduledFuture)this).getDelay(TimeUnit.MILLISECONDS));
         var1.append(" ms]");
         return var1.toString();
      } else {
         return null;
      }
   }

   protected boolean set(V var1) {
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
      AbstractResolvableFuture.Failure var2 = new AbstractResolvableFuture.Failure(checkNotNull(var1));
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
      checkNotNull(var1);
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

         var2 = new AbstractResolvableFuture.SetFuture<>(this, var1);
         if (ATOMIC_HELPER.casValue(this, null, var2)) {
            try {
               var1.addListener((Runnable)var2, DirectExecutor.INSTANCE);
            } catch (Throwable var9) {
               var3 = var9;

               try {
                  var10 = new AbstractResolvableFuture.Failure((Throwable)var3);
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

      if (var2 instanceof AbstractResolvableFuture.Cancellation) {
         var1.cancel(((AbstractResolvableFuture.Cancellation)var2).wasInterrupted);
      }

      return false;
   }

   @Override
   public String toString() {
      StringBuilder var2 = new StringBuilder();
      var2.append(super.toString());
      var2.append("[status=");
      if (this.isCancelled()) {
         var2.append("CANCELLED");
      } else if (this.isDone()) {
         this.addDoneString(var2);
      } else {
         String var5;
         try {
            var5 = this.pendingToString();
         } catch (RuntimeException var4) {
            StringBuilder var1 = new StringBuilder();
            var1.append("Exception thrown from implementation: ");
            var1.append(var4.getClass());
            var5 = var1.toString();
         }

         if (var5 != null && !var5.isEmpty()) {
            var2.append("PENDING, info=[");
            var2.append(var5);
            var2.append("]");
         } else if (this.isDone()) {
            this.addDoneString(var2);
         } else {
            var2.append("PENDING");
         }
      }

      var2.append("]");
      return var2.toString();
   }

   protected final boolean wasInterrupted() {
      Object var2 = this.value;
      boolean var1;
      if (var2 instanceof AbstractResolvableFuture.Cancellation && ((AbstractResolvableFuture.Cancellation)var2).wasInterrupted) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   private abstract static class AtomicHelper {
      private AtomicHelper() {
      }

      abstract boolean casListeners(AbstractResolvableFuture<?> var1, AbstractResolvableFuture.Listener var2, AbstractResolvableFuture.Listener var3);

      abstract boolean casValue(AbstractResolvableFuture<?> var1, Object var2, Object var3);

      abstract boolean casWaiters(AbstractResolvableFuture<?> var1, AbstractResolvableFuture.Waiter var2, AbstractResolvableFuture.Waiter var3);

      abstract void putNext(AbstractResolvableFuture.Waiter var1, AbstractResolvableFuture.Waiter var2);

      abstract void putThread(AbstractResolvableFuture.Waiter var1, Thread var2);
   }

   private static final class Cancellation {
      static final AbstractResolvableFuture.Cancellation CAUSELESS_CANCELLED;
      static final AbstractResolvableFuture.Cancellation CAUSELESS_INTERRUPTED;
      final Throwable cause;
      final boolean wasInterrupted;

      static {
         if (AbstractResolvableFuture.GENERATE_CANCELLATION_CAUSES) {
            CAUSELESS_CANCELLED = null;
            CAUSELESS_INTERRUPTED = null;
         } else {
            CAUSELESS_CANCELLED = new AbstractResolvableFuture.Cancellation(false, null);
            CAUSELESS_INTERRUPTED = new AbstractResolvableFuture.Cancellation(true, null);
         }
      }

      Cancellation(boolean var1, Throwable var2) {
         this.wasInterrupted = var1;
         this.cause = var2;
      }
   }

   private static final class Failure {
      static final AbstractResolvableFuture.Failure FALLBACK_INSTANCE = new AbstractResolvableFuture.Failure(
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
         this.exception = AbstractResolvableFuture.checkNotNull(var1);
      }
   }

   private static final class Listener {
      static final AbstractResolvableFuture.Listener TOMBSTONE = new AbstractResolvableFuture.Listener(null, null);
      final Executor executor;
      AbstractResolvableFuture.Listener next;
      final Runnable task;

      Listener(Runnable var1, Executor var2) {
         this.task = var1;
         this.executor = var2;
      }
   }

   private static final class SafeAtomicHelper extends AbstractResolvableFuture.AtomicHelper {
      final AtomicReferenceFieldUpdater<AbstractResolvableFuture, AbstractResolvableFuture.Listener> listenersUpdater;
      final AtomicReferenceFieldUpdater<AbstractResolvableFuture, Object> valueUpdater;
      final AtomicReferenceFieldUpdater<AbstractResolvableFuture.Waiter, AbstractResolvableFuture.Waiter> waiterNextUpdater;
      final AtomicReferenceFieldUpdater<AbstractResolvableFuture.Waiter, Thread> waiterThreadUpdater;
      final AtomicReferenceFieldUpdater<AbstractResolvableFuture, AbstractResolvableFuture.Waiter> waitersUpdater;

      SafeAtomicHelper(
         AtomicReferenceFieldUpdater<AbstractResolvableFuture.Waiter, Thread> var1,
         AtomicReferenceFieldUpdater<AbstractResolvableFuture.Waiter, AbstractResolvableFuture.Waiter> var2,
         AtomicReferenceFieldUpdater<AbstractResolvableFuture, AbstractResolvableFuture.Waiter> var3,
         AtomicReferenceFieldUpdater<AbstractResolvableFuture, AbstractResolvableFuture.Listener> var4,
         AtomicReferenceFieldUpdater<AbstractResolvableFuture, Object> var5
      ) {
         this.waiterThreadUpdater = var1;
         this.waiterNextUpdater = var2;
         this.waitersUpdater = var3;
         this.listenersUpdater = var4;
         this.valueUpdater = var5;
      }

      @Override
      boolean casListeners(AbstractResolvableFuture<?> var1, AbstractResolvableFuture.Listener var2, AbstractResolvableFuture.Listener var3) {
         return this.listenersUpdater.compareAndSet(var1, var2, var3);
      }

      @Override
      boolean casValue(AbstractResolvableFuture<?> var1, Object var2, Object var3) {
         return this.valueUpdater.compareAndSet(var1, var2, var3);
      }

      @Override
      boolean casWaiters(AbstractResolvableFuture<?> var1, AbstractResolvableFuture.Waiter var2, AbstractResolvableFuture.Waiter var3) {
         return this.waitersUpdater.compareAndSet(var1, var2, var3);
      }

      @Override
      void putNext(AbstractResolvableFuture.Waiter var1, AbstractResolvableFuture.Waiter var2) {
         this.waiterNextUpdater.lazySet(var1, var2);
      }

      @Override
      void putThread(AbstractResolvableFuture.Waiter var1, Thread var2) {
         this.waiterThreadUpdater.lazySet(var1, var2);
      }
   }

   private static final class SetFuture<V> implements Runnable {
      final ListenableFuture<? extends V> future;
      final AbstractResolvableFuture<V> owner;

      SetFuture(AbstractResolvableFuture<V> var1, ListenableFuture<? extends V> var2) {
         this.owner = var1;
         this.future = var2;
      }

      @Override
      public void run() {
         if (this.owner.value == this) {
            Object var1 = AbstractResolvableFuture.getFutureValue(this.future);
            if (AbstractResolvableFuture.ATOMIC_HELPER.casValue(this.owner, this, var1)) {
               AbstractResolvableFuture.complete(this.owner);
            }
         }
      }
   }

   private static final class SynchronizedHelper extends AbstractResolvableFuture.AtomicHelper {
      SynchronizedHelper() {
      }

      // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
      // $VF: Could not inline inconsistent finally blocks
      // $VF: Could not create synchronized statement, marking monitor enters and exits
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      @Override
      boolean casListeners(AbstractResolvableFuture<?> var1, AbstractResolvableFuture.Listener var2, AbstractResolvableFuture.Listener var3) {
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
      boolean casValue(AbstractResolvableFuture<?> var1, Object var2, Object var3) {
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
      boolean casWaiters(AbstractResolvableFuture<?> var1, AbstractResolvableFuture.Waiter var2, AbstractResolvableFuture.Waiter var3) {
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
      void putNext(AbstractResolvableFuture.Waiter var1, AbstractResolvableFuture.Waiter var2) {
         var1.next = var2;
      }

      @Override
      void putThread(AbstractResolvableFuture.Waiter var1, Thread var2) {
         var1.thread = var2;
      }
   }

   private static final class Waiter {
      static final AbstractResolvableFuture.Waiter TOMBSTONE = new AbstractResolvableFuture.Waiter(false);
      volatile AbstractResolvableFuture.Waiter next;
      volatile Thread thread;

      Waiter() {
         AbstractResolvableFuture.ATOMIC_HELPER.putThread(this, Thread.currentThread());
      }

      Waiter(boolean var1) {
      }

      void setNext(AbstractResolvableFuture.Waiter var1) {
         AbstractResolvableFuture.ATOMIC_HELPER.putNext(this, var1);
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
