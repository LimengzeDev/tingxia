package okhttp3.internal.connection

import java.lang.ref.Reference
import java.util.Objects
import java.util.concurrent.ConcurrentLinkedQueue
import java.util.concurrent.TimeUnit
import okhttp3.Address
import okhttp3.ConnectionPool
import okhttp3.Route
import okhttp3.internal.Util
import okhttp3.internal.concurrent.Task
import okhttp3.internal.concurrent.TaskQueue
import okhttp3.internal.concurrent.TaskRunner
import okhttp3.internal.platform.Platform

class RealConnectionPool(taskRunner: TaskRunner, maxIdleConnections: Int, keepAliveDuration: Long, timeUnit: TimeUnit) {
   @JvmStatic
   public RealConnectionPool.Companion Companion = new RealConnectionPool.Companion(null);

   private final val cleanupQueue: TaskQueue
   private final val cleanupTask: <unrepresentable>
   private final val connections: ConcurrentLinkedQueue<RealConnection>
   private final val keepAliveDurationNs: Long
   private final val maxIdleConnections: Int

   init {
      this.maxIdleConnections = var2;
      this.keepAliveDurationNs = var5.toNanos(var3);
      this.cleanupQueue = var1.newQueue();
      var var6: StringBuilder = new StringBuilder();
      var6.append(Util.okHttpName);
      var6.append(" ConnectionPool");
      this.cleanupTask = new Task(this, var6.toString()) {
         final RealConnectionPool this$0;

         {
            super(var2, false, 2, null);
            this.this$0 = var1;
         }

         @Override
         public long runOnce() {
            return this.this$0.cleanup(System.nanoTime());
         }
      };
      this.connections = new ConcurrentLinkedQueue<>();
      var var8: Boolean;
      if (var3 > 0L) {
         var8 = true;
      } else {
         var8 = false;
      }

      if (!var8) {
         var var7: StringBuilder = new StringBuilder();
         var7.append("keepAliveDuration <= 0: ");
         var7.append(var3);
         throw (new IllegalArgumentException(var7.toString().toString())) as java.lang.Throwable;
      }
   }

   private fun pruneAndGetAllocationCount(connection: RealConnection, now: Long): Int {
      if (Util.assertionsEnabled && !Thread.holdsLock(var1)) {
         var var8: StringBuilder = new StringBuilder();
         var8.append("Thread ");
         var var10: Thread = Thread.currentThread();
         var8.append(var10.getName());
         var8.append(" MUST hold lock on ");
         var8.append(var1);
         throw (new AssertionError(var8.toString())) as java.lang.Throwable;
      } else {
         var var5: java.util.List = var1.getCalls();
         var var4: Int = 0;

         while (var4 < var5.size()) {
            var var6: Reference = var5.get(var4) as Reference;
            if (var6.get() != null) {
               var4++;
            } else {
               Objects.requireNonNull(var6, "null cannot be cast to non-null type okhttp3.internal.connection.RealCall.CallReference");
               var var9: RealCall.CallReference = var6 as RealCall.CallReference;
               var var7: StringBuilder = new StringBuilder();
               var7.append("A connection to ");
               var7.append(var1.route().address().url());
               var7.append(" was leaked. ");
               var7.append("Did you forget to close a response body?");
               Platform.Companion.get().logCloseableLeak(var7.toString(), var9.getCallStackTrace());
               var5.remove(var4);
               var1.setNoNewExchanges(true);
               if (var5.isEmpty()) {
                  var1.setIdleAtNs$okhttp(var2 - this.keepAliveDurationNs);
                  return 0;
               }
            }
         }

         return var5.size();
      }
   }

   public fun callAcquirePooledConnection(address: Address, call: RealCall, routes: List<Route>?, requireMultiplexed: Boolean): Boolean {
      var var7: java.util.Iterator = this.connections.iterator();

      var var5: RealConnection;
      while (true) {
         if (!var7.hasNext()) {
            return false;
         }

         var var10000: java.lang.Throwable;
         label52: {
            label53: {
               var5 = var7.next() as RealConnection;
               synchronized (var5){} // $VF: monitorenter 
               if (var4) {
                  label40:
                  try {
                     if (var5.isMultiplexed$okhttp()) {
                        break label40;
                     }
                     break label53;
                  } catch (java.lang.Throwable var11) {
                     var10000 = var11;
                     break label52;
                  }
               }

               try {
                  if (!var5.isEligible$okhttp(var1, var3)) {
                     break label53;
                  }
               } catch (java.lang.Throwable var10) {
                  var10000 = var10;
                  break label52;
               }

               try {
                  var2.acquireConnectionNoEvents(var5);
                  break;
               } catch (java.lang.Throwable var9) {
                  var10000 = var9;
                  break label52;
               }
            }

            try {
               ;
            } catch (java.lang.Throwable var8) {
               var10000 = var8;
               break label52;
            }

            // $VF: monitorexit
            continue;
         }

         // $VF: monitorexit
         throw var10000;
      }

      // $VF: monitorexit
      return true;
   }

   public fun cleanup(now: Long): Long {
      var var10: RealConnection = null as RealConnection;
      var var12: java.util.Iterator = this.connections.iterator();
      var var4: Int = 0;
      var var5: Long = java.lang.Long.MIN_VALUE;
      var var3: Int = 0;

      while (var12.hasNext()) {
         var var11: RealConnection = var12.next() as RealConnection;
         synchronized (var11){} // $VF: monitorenter 

         label97: {
            label96: {
               var var10000: java.lang.Throwable;
               label106: {
                  try {
                     if (this.pruneAndGetAllocationCount(var11, var1) > 0) {
                        break label96;
                     }
                  } catch (java.lang.Throwable var20) {
                     var10000 = var20;
                     break label106;
                  }

                  var4++;

                  var var7: Long;
                  try {
                     var7 = var1 - var11.getIdleAtNs$okhttp();
                  } catch (java.lang.Throwable var19) {
                     var10000 = var19;
                     break label106;
                  }

                  if (var7 > var5) {
                     label83: {
                        try {
                           ;
                        } catch (java.lang.Throwable var17) {
                           var10000 = var17;
                           break label83;
                        }

                        var10 = var11;
                        var5 = var7;
                     }
                  } else {
                     label85:
                     try {
                        ;
                     } catch (java.lang.Throwable var18) {
                        var10000 = var18;
                        break label85;
                     }
                  }
                  break label97;
               }

               // $VF: monitorexit
               throw var10000;
            }

            var3++;
         }

         // $VF: monitorexit
      }

      if (var5 >= this.keepAliveDurationNs || var4 > this.maxIdleConnections) {
         synchronized (var10){} // $VF: monitorenter 

         var var75: java.lang.Throwable;
         label108: {
            var var9: Boolean;
            try {
               var9 = var10.getCalls().isEmpty();
            } catch (java.lang.Throwable var16) {
               var75 = var16;
               break label108;
            }

            if (var9 xor true) {
               // $VF: monitorexit
               return 0L;
            }

            var var71: Long;
            try {
               var71 = var10.getIdleAtNs$okhttp();
            } catch (java.lang.Throwable var15) {
               var75 = var15;
               break label108;
            }

            if (var71 + var5 != var1) {
               // $VF: monitorexit
               return 0L;
            }

            try {
               var10.setNoNewExchanges(true);
               this.connections.remove(var10);
            } catch (java.lang.Throwable var14) {
               var75 = var14;
               break label108;
            }

            // $VF: monitorexit
            Util.closeQuietly(var10.socket());
            if (this.connections.isEmpty()) {
               this.cleanupQueue.cancelAll();
            }

            return 0L;
         }

         // $VF: monitorexit
         throw var75;
      } else if (var4 > 0) {
         return this.keepAliveDurationNs - var5;
      } else {
         return if (var3 > 0) this.keepAliveDurationNs else -1L;
      }
   }

   public fun connectionBecameIdle(connection: RealConnection): Boolean {
      if (Util.assertionsEnabled && !Thread.holdsLock(var1)) {
         var var5: StringBuilder = new StringBuilder();
         var5.append("Thread ");
         var var4: Thread = Thread.currentThread();
         var5.append(var4.getName());
         var5.append(" MUST hold lock on ");
         var5.append(var1);
         throw (new AssertionError(var5.toString())) as java.lang.Throwable;
      } else {
         var var6: Boolean;
         if (!var1.getNoNewExchanges() && this.maxIdleConnections != 0) {
            TaskQueue.schedule$default(this.cleanupQueue, this.cleanupTask, 0L, 2, null);
            var6 = false;
         } else {
            var1.setNoNewExchanges(true);
            this.connections.remove(var1);
            var6 = true;
            if (this.connections.isEmpty()) {
               this.cleanupQueue.cancelAll();
               var6 = true;
            }
         }

         return var6;
      }
   }

   public fun connectionCount(): Int {
      return this.connections.size();
   }

   public fun evictAll() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.IndexOutOfBoundsException: Index -1 out of bounds for length 0
      //   at java.base/jdk.internal.util.Preconditions.outOfBounds(Preconditions.java:64)
      //   at java.base/jdk.internal.util.Preconditions.outOfBoundsCheckIndex(Preconditions.java:70)
      //   at java.base/jdk.internal.util.Preconditions.checkIndex(Preconditions.java:266)
      //   at java.base/java.util.Objects.checkIndex(Objects.java:359)
      //   at java.base/java.util.ArrayList.remove(ArrayList.java:504)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.IfStatement.initExprents(IfStatement.java:279)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.initStatementExprents(ExprProcessor.java:189)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.initStatementExprents(ExprProcessor.java:192)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.initStatementExprents(ExprProcessor.java:192)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.initStatementExprents(ExprProcessor.java:192)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.initStatementExprents(ExprProcessor.java:192)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.initStatementExprents(ExprProcessor.java:192)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.initStatementExprents(ExprProcessor.java:192)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.initStatementExprents(ExprProcessor.java:192)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.processStatement(ExprProcessor.java:148)
      //
      // Bytecode:
      // 00: aload 0
      // 01: getfield okhttp3/internal/connection/RealConnectionPool.connections Ljava/util/concurrent/ConcurrentLinkedQueue;
      // 04: invokevirtual java/util/concurrent/ConcurrentLinkedQueue.iterator ()Ljava/util/Iterator;
      // 07: astore 3
      // 08: aload 3
      // 09: ldc_w "connections.iterator()"
      // 0c: invokestatic kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue (Ljava/lang/Object;Ljava/lang/String;)V
      // 0f: aload 3
      // 10: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 15: ifeq 5e
      // 18: aload 3
      // 19: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 1e: checkcast okhttp3/internal/connection/RealConnection
      // 21: astore 2
      // 22: aload 2
      // 23: ldc_w "connection"
      // 26: invokestatic kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue (Ljava/lang/Object;Ljava/lang/String;)V
      // 29: aload 2
      // 2a: monitorenter
      // 2b: aload 2
      // 2c: invokevirtual okhttp3/internal/connection/RealConnection.getCalls ()Ljava/util/List;
      // 2f: invokeinterface java/util/List.isEmpty ()Z 1
      // 34: ifeq 4a
      // 37: aload 3
      // 38: invokeinterface java/util/Iterator.remove ()V 1
      // 3d: aload 2
      // 3e: bipush 1
      // 3f: invokevirtual okhttp3/internal/connection/RealConnection.setNoNewExchanges (Z)V
      // 42: aload 2
      // 43: invokevirtual okhttp3/internal/connection/RealConnection.socket ()Ljava/net/Socket;
      // 46: astore 1
      // 47: goto 4c
      // 4a: aconst_null
      // 4b: astore 1
      // 4c: aload 2
      // 4d: monitorexit
      // 4e: aload 1
      // 4f: ifnull 0f
      // 52: aload 1
      // 53: invokestatic okhttp3/internal/Util.closeQuietly (Ljava/net/Socket;)V
      // 56: goto 0f
      // 59: astore 1
      // 5a: aload 2
      // 5b: monitorexit
      // 5c: aload 1
      // 5d: athrow
      // 5e: aload 0
      // 5f: getfield okhttp3/internal/connection/RealConnectionPool.connections Ljava/util/concurrent/ConcurrentLinkedQueue;
      // 62: invokevirtual java/util/concurrent/ConcurrentLinkedQueue.isEmpty ()Z
      // 65: ifeq 6f
      // 68: aload 0
      // 69: getfield okhttp3/internal/connection/RealConnectionPool.cleanupQueue Lokhttp3/internal/concurrent/TaskQueue;
      // 6c: invokevirtual okhttp3/internal/concurrent/TaskQueue.cancelAll ()V
      // 6f: return
   }

   public fun idleConnectionCount(): Int {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 00: aload 0
      // 01: getfield okhttp3/internal/connection/RealConnectionPool.connections Ljava/util/concurrent/ConcurrentLinkedQueue;
      // 04: checkcast java/lang/Iterable
      // 07: astore 4
      // 09: aload 4
      // 0b: instanceof java/util/Collection
      // 0e: istore 3
      // 0f: bipush 0
      // 10: istore 2
      // 11: bipush 0
      // 12: istore 1
      // 13: iload 3
      // 14: ifeq 27
      // 17: aload 4
      // 19: checkcast java/util/Collection
      // 1c: invokeinterface java/util/Collection.isEmpty ()Z 1
      // 21: ifeq 27
      // 24: goto 7f
      // 27: aload 4
      // 29: invokeinterface java/lang/Iterable.iterator ()Ljava/util/Iterator; 1
      // 2e: astore 5
      // 30: iload 1
      // 31: istore 2
      // 32: aload 5
      // 34: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 39: ifeq 7f
      // 3c: aload 5
      // 3e: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 43: checkcast okhttp3/internal/connection/RealConnection
      // 46: astore 4
      // 48: aload 4
      // 4a: ldc_w "it"
      // 4d: invokestatic kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue (Ljava/lang/Object;Ljava/lang/String;)V
      // 50: aload 4
      // 52: monitorenter
      // 53: aload 4
      // 55: invokevirtual okhttp3/internal/connection/RealConnection.getCalls ()Ljava/util/List;
      // 58: invokeinterface java/util/List.isEmpty ()Z 1
      // 5d: istore 3
      // 5e: aload 4
      // 60: monitorexit
      // 61: iload 3
      // 62: ifeq 30
      // 65: iload 1
      // 66: bipush 1
      // 67: iadd
      // 68: istore 2
      // 69: iload 2
      // 6a: istore 1
      // 6b: iload 2
      // 6c: ifge 30
      // 6f: invokestatic kotlin/collections/CollectionsKt.throwCountOverflow ()V
      // 72: iload 2
      // 73: istore 1
      // 74: goto 30
      // 77: astore 5
      // 79: aload 4
      // 7b: monitorexit
      // 7c: aload 5
      // 7e: athrow
      // 7f: iload 2
      // 80: ireturn
   }

   public fun put(connection: RealConnection) {
      if (Util.assertionsEnabled && !Thread.holdsLock(var1)) {
         var var3: StringBuilder = new StringBuilder();
         var3.append("Thread ");
         var var2: Thread = Thread.currentThread();
         var3.append(var2.getName());
         var3.append(" MUST hold lock on ");
         var3.append(var1);
         throw (new AssertionError(var3.toString())) as java.lang.Throwable;
      } else {
         this.connections.add(var1);
         TaskQueue.schedule$default(this.cleanupQueue, this.cleanupTask, 0L, 2, null);
      }
   }

   companion object Companion private constructor() {
      public fun get(connectionPool: ConnectionPool): RealConnectionPool {
         return var1.getDelegate$okhttp();
      }
   }
}
