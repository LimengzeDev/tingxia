package okhttp3

import java.util.ArrayDeque
import java.util.ArrayList
import java.util.Collections
import java.util.Deque
import java.util.concurrent.BlockingQueue
import java.util.concurrent.ExecutorService
import java.util.concurrent.SynchronousQueue
import java.util.concurrent.ThreadPoolExecutor
import java.util.concurrent.TimeUnit
import okhttp3.internal.Util
import okhttp3.internal.connection.RealCall
import okhttp3.internal.connection.RealCall.AsyncCall

class Dispatcher {
   public final val executorService: ExecutorService
      public final get() {
         label20: {
            synchronized (this){} // $VF: monitorenter 

            try {
               if (this.executorServiceOrNull == null) {
                  var var2: TimeUnit = TimeUnit.SECONDS;
                  var var8: BlockingQueue = new SynchronousQueue();
                  var var4: StringBuilder = new StringBuilder();
                  var4.append(Util.okHttpName);
                  var4.append(" Dispatcher");
                  this.executorServiceOrNull = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60L, var2, var8, Util.threadFactory(var4.toString(), false));
               }
            } catch (java.lang.Throwable var5) {
               // $VF: monitorexit
            }

            // $VF: monitorexit
         }
      }

   private final var executorServiceOrNull: ExecutorService?
   public final var idleCallback: Runnable?
      public final get() {
         label13: {
            synchronized (this){} // $VF: monitorenter 

            try {
               var var1: Runnable = this.idleCallback;
            } catch (java.lang.Throwable var2) {
               // $VF: monitorexit
            }

            // $VF: monitorexit
         }
      }

      public final set(<set-?>) {
         label13: {
            synchronized (this){} // $VF: monitorenter 

            try {
               this.idleCallback = var1;
            } catch (java.lang.Throwable var2) {
               // $VF: monitorexit
            }

            // $VF: monitorexit
         }
      }

   public final var maxRequests: Int = 64
      public final get() {
         label13: {
            synchronized (this){} // $VF: monitorenter 

            try {
               var var1: Int = this.maxRequests;
            } catch (java.lang.Throwable var3) {
               // $VF: monitorexit
            }

            // $VF: monitorexit
         }
      }

      public final set(maxRequests) {
         var var2: Boolean = true;
         if (var1 < 1) {
            var2 = false;
         }

         label18:
         if (var2) {
            synchronized (this){} // $VF: monitorenter 

            try {
               this.maxRequests = var1;
            } catch (java.lang.Throwable var4) {
               // $VF: monitorexit
            }

            // $VF: monitorexit
         } else {
            var var3: StringBuilder = new StringBuilder();
            var3.append("max < 1: ");
            var3.append(var1);
            throw (new IllegalArgumentException(var3.toString().toString())) as java.lang.Throwable;
         }
      }

   public final var maxRequestsPerHost: Int = 5
      public final get() {
         label13: {
            synchronized (this){} // $VF: monitorenter 

            try {
               var var1: Int = this.maxRequestsPerHost;
            } catch (java.lang.Throwable var3) {
               // $VF: monitorexit
            }

            // $VF: monitorexit
         }
      }

      public final set(maxRequestsPerHost) {
         var var2: Boolean = true;
         if (var1 < 1) {
            var2 = false;
         }

         label18:
         if (var2) {
            synchronized (this){} // $VF: monitorenter 

            try {
               this.maxRequestsPerHost = var1;
            } catch (java.lang.Throwable var4) {
               // $VF: monitorexit
            }

            // $VF: monitorexit
         } else {
            var var3: StringBuilder = new StringBuilder();
            var3.append("max < 1: ");
            var3.append(var1);
            throw (new IllegalArgumentException(var3.toString().toString())) as java.lang.Throwable;
         }
      }

   private final val readyAsyncCalls: ArrayDeque<AsyncCall> = new ArrayDeque()
   private final val runningAsyncCalls: ArrayDeque<AsyncCall> = new ArrayDeque()
   private final val runningSyncCalls: ArrayDeque<RealCall> = new ArrayDeque()


   public constructor(executorService: ExecutorService) : this() {
      this.executorServiceOrNull = var1;
   }

   private fun findExistingCallWithHost(host: String): AsyncCall? {
      for (RealCall.AsyncCall var2 : this.runningAsyncCalls) {
         if (var2.getHost() == var1) {
            return var2;
         }
      }

      for (RealCall.AsyncCall var5 : this.readyAsyncCalls) {
         if (var5.getHost() == var1) {
            return var5;
         }
      }

      return null;
   }

   private fun <T> finished(calls: Deque<T>, call: T) {
      synchronized (this) {
         if (!var1.remove(var2)) {
            throw (new AssertionError("Call wasn't in-flight!")) as java.lang.Throwable;
         }

         var2 = this.idleCallback;
      }

      // $VF: monitorexit
      if (!this.promoteAndExecute() && var2 != null) {
         var2.run();
      }
   }

   private fun promoteAndExecute(): Boolean {
      if (Util.assertionsEnabled && Thread.holdsLock(this)) {
         var var53: StringBuilder = new StringBuilder();
         var53.append("Thread ");
         var var51: Thread = Thread.currentThread();
         var53.append(var51.getName());
         var53.append(" MUST NOT hold lock on ");
         var53.append(this);
         throw (new AssertionError(var53.toString())) as java.lang.Throwable;
      } else {
         var var4: java.util.List = new ArrayList();
         synchronized (this){} // $VF: monitorenter 

         var var1: Int;
         var var3: Boolean;
         label77: {
            var var10000: java.lang.Throwable;
            label83: {
               var var6: java.util.Iterator;
               try {
                  var6 = this.readyAsyncCalls.iterator();
               } catch (java.lang.Throwable var10) {
                  var10000 = var10;
                  break label83;
               }

               while (true) {
                  var var5: RealCall.AsyncCall;
                  label71:
                  try {
                     if (var6.hasNext()) {
                        var5 = var6.next() as RealCall.AsyncCall;
                        if (this.runningAsyncCalls.size() < this.maxRequests) {
                           break label71;
                        }
                     }
                     break;
                  } catch (java.lang.Throwable var12) {
                     var10000 = var12;
                     break label83;
                  }

                  try {
                     if (var5.getCallsPerHost().get() >= this.maxRequestsPerHost) {
                        continue;
                     }
                  } catch (java.lang.Throwable var11) {
                     var10000 = var11;
                     break label83;
                  }

                  try {
                     var6.remove();
                     var5.getCallsPerHost().incrementAndGet();
                     var4.add(var5);
                     this.runningAsyncCalls.add(var5);
                  } catch (java.lang.Throwable var9) {
                     var10000 = var9;
                     break label83;
                  }
               }

               var var2: Int;
               try {
                  var2 = this.runningCallsCount();
               } catch (java.lang.Throwable var8) {
                  var10000 = var8;
                  break label83;
               }

               var1 = 0;
               if (var2 > 0) {
                  var3 = true;
               } else {
                  var3 = false;
               }

               label50:
               try {
                  break label77;
               } catch (java.lang.Throwable var7) {
                  var10000 = var7;
                  break label50;
               }
            }

            // $VF: monitorexit
            throw var10000;
         }

         // $VF: monitorexit

         for (int var49 = var4.size(); var1 < var49; var1++) {
            (var4.get(var1) as RealCall.AsyncCall).executeOn(this.executorService());
         }

         return var3;
      }
   }

   @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "executorService", imports = []))
   public fun executorService(): ExecutorService {
      return this.executorService();
   }

   public fun cancelAll() {
      synchronized (this){} // $VF: monitorenter 

      label64: {
         var var10000: java.lang.Throwable;
         label63: {
            var var1: java.util.Iterator;
            try {
               var1 = this.readyAsyncCalls.iterator();
            } catch (java.lang.Throwable var6) {
               var10000 = var6;
               break label63;
            }

            label62:
            while (true) {
               try {
                  if (var1.hasNext()) {
                     (var1.next() as RealCall.AsyncCall).getCall().cancel();
                     continue;
                  }
               } catch (java.lang.Throwable var7) {
                  var10000 = var7;
                  break;
               }

               try {
                  var1 = this.runningAsyncCalls.iterator();
               } catch (java.lang.Throwable var4) {
                  var10000 = var4;
                  break;
               }

               while (true) {
                  try {
                     if (!var1.hasNext()) {
                        break;
                     }

                     (var1.next() as RealCall.AsyncCall).getCall().cancel();
                  } catch (java.lang.Throwable var5) {
                     var10000 = var5;
                     break label62;
                  }
               }

               try {
                  var1 = this.runningSyncCalls.iterator();
               } catch (java.lang.Throwable var3) {
                  var10000 = var3;
                  break;
               }

               while (true) {
                  try {
                     if (!var1.hasNext()) {
                        break label64;
                     }

                     (var1.next() as RealCall).cancel();
                  } catch (java.lang.Throwable var2) {
                     var10000 = var2;
                     break label62;
                  }
               }
            }
         }

         // $VF: monitorexit
         throw var10000;
      }

      // $VF: monitorexit
   }

   internal fun enqueue(call: AsyncCall) {
      synchronized (this){} // $VF: monitorenter 

      label31: {
         var var10000: java.lang.Throwable;
         label30: {
            label29: {
               var var2: RealCall.AsyncCall;
               try {
                  this.readyAsyncCalls.add(var1);
                  if (var1.getCall().getForWebSocket()) {
                     break label29;
                  }

                  var2 = this.findExistingCallWithHost(var1.getHost());
               } catch (java.lang.Throwable var5) {
                  var10000 = var5;
                  break label30;
               }

               if (var2 != null) {
                  try {
                     var1.reuseCallsPerHostFrom(var2);
                  } catch (java.lang.Throwable var4) {
                     var10000 = var4;
                     break label30;
                  }
               }
            }

            label21:
            try {
               break label31;
            } catch (java.lang.Throwable var3) {
               var10000 = var3;
               break label21;
            }
         }

         // $VF: monitorexit
         throw var10000;
      }

      // $VF: monitorexit
      this.promoteAndExecute();
   }

   internal fun executed(call: RealCall) {
      label13: {
         synchronized (this){} // $VF: monitorenter 

         try {
            this.runningSyncCalls.add(var1);
         } catch (java.lang.Throwable var2) {
            // $VF: monitorexit
         }

         // $VF: monitorexit
      }
   }

   internal fun finished(call: AsyncCall) {
      var1.getCallsPerHost().decrementAndGet();
      this.finished(this.runningAsyncCalls, var1);
   }

   internal fun finished(call: RealCall) {
      this.finished(this.runningSyncCalls, var1);
   }

   public fun queuedCalls(): List<Call> {
      synchronized (this){} // $VF: monitorenter 

      var var17: java.util.List;
      label34: {
         var var10000: java.lang.Throwable;
         label33: {
            var var18: java.util.Collection;
            try {
               var var1: java.lang.Iterable = this.readyAsyncCalls;
               var18 = new ArrayList(CollectionsKt.collectionSizeOrDefault(this.readyAsyncCalls, 10));
               var15 = var1.iterator();
            } catch (java.lang.Throwable var4) {
               var10000 = var4;
               break label33;
            }

            while (true) {
               try {
                  if (var15.hasNext()) {
                     var18.add((var15.next() as RealCall.AsyncCall).getCall());
                     continue;
                  }
               } catch (java.lang.Throwable var5) {
                  var10000 = var5;
                  break;
               }

               try {
                  var17 = Collections.unmodifiableList(var18 as java.util.List);
                  break label34;
               } catch (java.lang.Throwable var3) {
                  var10000 = var3;
                  break;
               }
            }
         }

         // $VF: monitorexit
         throw var10000;
      }

      // $VF: monitorexit
      return var17;
   }

   public fun queuedCallsCount(): Int {
      label13: {
         synchronized (this){} // $VF: monitorenter 

         try {
            var var1: Int = this.readyAsyncCalls.size();
         } catch (java.lang.Throwable var3) {
            // $VF: monitorexit
         }

         // $VF: monitorexit
      }
   }

   public fun runningCalls(): List<Call> {
      synchronized (this){} // $VF: monitorenter 

      var var17: java.util.List;
      label34: {
         var var10000: java.lang.Throwable;
         label33: {
            var var18: java.util.Iterator;
            var var19: java.util.Collection;
            try {
               var1 = this.runningSyncCalls;
               var var2: java.lang.Iterable = this.runningAsyncCalls;
               var19 = new ArrayList(CollectionsKt.collectionSizeOrDefault(this.runningAsyncCalls, 10));
               var18 = var2.iterator();
            } catch (java.lang.Throwable var5) {
               var10000 = var5;
               break label33;
            }

            while (true) {
               try {
                  if (var18.hasNext()) {
                     var19.add((var18.next() as RealCall.AsyncCall).getCall());
                     continue;
                  }
               } catch (java.lang.Throwable var6) {
                  var10000 = var6;
                  break;
               }

               try {
                  var17 = Collections.unmodifiableList(CollectionsKt.plus(var1, var19 as java.util.List));
                  break label34;
               } catch (java.lang.Throwable var4) {
                  var10000 = var4;
                  break;
               }
            }
         }

         // $VF: monitorexit
         throw var10000;
      }

      // $VF: monitorexit
      return var17;
   }

   public fun runningCallsCount(): Int {
      label13: {
         synchronized (this){} // $VF: monitorenter 

         try {
            var var2: Int = this.runningAsyncCalls.size();
            var var1: Int = this.runningSyncCalls.size();
         } catch (java.lang.Throwable var4) {
            // $VF: monitorexit
         }

         // $VF: monitorexit
      }
   }
}
