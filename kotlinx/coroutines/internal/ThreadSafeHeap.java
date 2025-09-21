package kotlinx.coroutines.internal

import java.util.Arrays
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater
import kotlin.jvm.internal.InlineMarker
import kotlinx.atomicfu.AtomicInt
import kotlinx.coroutines.DebugKt

open class ThreadSafeHeap<T extends ThreadSafeHeapNode & java.lang.Comparable<? super T>> {
   @JvmStatic
   private AtomicIntegerFieldUpdater _size$FU = AtomicIntegerFieldUpdater.newUpdater(ThreadSafeHeap.class, "_size");
   @Volatile
   @Volatile
   private int _size;
   private T[] a;

   private final val _size: AtomicInt
   private final var a: Array<Any?>?
   public final val isEmpty: Boolean
      public final get() {
         var var1: Boolean;
         if (this.getSize() == 0) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

   public final var size: Int
      public final get() {
         return _size$FU.get(this);
      }

      public final set(value) {
         _size$FU.set(this, var1);
      }



   private fun realloc(): Array<Any?> {
      var var2: Array<ThreadSafeHeapNode> = this.a;
      var var1: Array<ThreadSafeHeapNode>;
      if (this.a == null) {
         var1 = new ThreadSafeHeapNode[4];
         this.a = (T[])var1;
      } else {
         var1 = this.a;
         if (this.getSize() >= var2.length) {
            var var3: Array<Any> = Arrays.copyOf(var2, this.getSize() * 2);
            var1 = var3 as ThreadSafeHeapNode[];
            this.a = (T[])var3;
         }
      }

      return (T[])var1;
   }

   private tailrec fun siftDownFrom(i: Int) {
      var var2: Int = var1;

      while (true) {
         var var3: Int = var2 * 2 + 1;
         if (var2 * 2 + 1 >= this.getSize()) {
            return;
         }

         var var5: Array<ThreadSafeHeapNode> = this.a;
         var var4: Int = var3 + 1;
         var1 = var3;
         if (var4 < this.getSize()) {
            var var6: ThreadSafeHeapNode = var5[var4];
            var var7: java.lang.Comparable = var6 as java.lang.Comparable;
            var6 = var5[var3];
            var1 = var3;
            if (var7.compareTo(var6) < 0) {
               var1 = var4;
            }
         }

         var var11: ThreadSafeHeapNode = var5[var2];
         var var12: java.lang.Comparable = var11 as java.lang.Comparable;
         var var9: ThreadSafeHeapNode = var5[var1];
         if (var12.compareTo(var9) <= 0) {
            return;
         }

         this.swap(var2, var1);
         var2 = var1;
      }
   }

   private tailrec fun siftUpFrom(i: Int) {
      while (var1 > 0) {
         var var4: Array<ThreadSafeHeapNode> = this.a;
         var var2: Int = (var1 - 1) / 2;
         var var3: ThreadSafeHeapNode = var4[(var1 - 1) / 2];
         var var5: java.lang.Comparable = var3 as java.lang.Comparable;
         var var6: ThreadSafeHeapNode = var4[var1];
         if (var5.compareTo(var6) <= 0) {
            return;
         }

         this.swap(var1, var2);
         var1 = var2;
      }
   }

   private fun swap(i: Int, j: Int) {
      var var4: Array<ThreadSafeHeapNode> = this.a;
      var var5: ThreadSafeHeapNode = var4[var2];
      var var3: ThreadSafeHeapNode = var4[var1];
      var4[var1] = var5;
      var4[var2] = var3;
      var5.setIndex(var1);
      var3.setIndex(var2);
   }

   internal fun addImpl(node: Any) {
      if (DebugKt.getASSERTIONS_ENABLED()) {
         var var2: Boolean;
         if (var1.getHeap() == null) {
            var2 = true;
         } else {
            var2 = false;
         }

         if (!var2) {
            throw new AssertionError();
         }
      }

      var1.setHeap(this);
      var var3: Array<ThreadSafeHeapNode> = this.realloc();
      var var4: Int = this.getSize();
      this.setSize(var4 + 1);
      var3[var4] = var1;
      var1.setIndex(var4);
      this.siftUpFrom(var4);
   }

   public fun addLast(node: Any) {
      label13: {
         synchronized (this){} // $VF: monitorenter 

         try {
            this.addImpl((T)var1);
         } catch (java.lang.Throwable var2) {
            // $VF: monitorexit
         }

         // $VF: monitorexit
      }
   }

   public inline fun addLastIf(node: Any, cond: (Any?) -> Boolean): Boolean {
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
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.processStatement(ExprProcessor.java:148)
      //
      // Bytecode:
      // 00: aload 0
      // 01: monitorenter
      // 02: aload 2
      // 03: aload 0
      // 04: invokevirtual kotlinx/coroutines/internal/ThreadSafeHeap.firstImpl ()Lkotlinx/coroutines/internal/ThreadSafeHeapNode;
      // 07: invokeinterface kotlin/jvm/functions/Function1.invoke (Ljava/lang/Object;)Ljava/lang/Object; 2
      // 0c: checkcast java/lang/Boolean
      // 0f: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 12: ifeq 1f
      // 15: aload 0
      // 16: aload 1
      // 17: invokevirtual kotlinx/coroutines/internal/ThreadSafeHeap.addImpl (Lkotlinx/coroutines/internal/ThreadSafeHeapNode;)V
      // 1a: bipush 1
      // 1b: istore 3
      // 1c: goto 21
      // 1f: bipush 0
      // 20: istore 3
      // 21: bipush 1
      // 22: invokestatic kotlin/jvm/internal/InlineMarker.finallyStart (I)V
      // 25: aload 0
      // 26: monitorexit
      // 27: bipush 1
      // 28: invokestatic kotlin/jvm/internal/InlineMarker.finallyEnd (I)V
      // 2b: iload 3
      // 2c: ireturn
      // 2d: astore 1
      // 2e: bipush 1
      // 2f: invokestatic kotlin/jvm/internal/InlineMarker.finallyStart (I)V
      // 32: aload 0
      // 33: monitorexit
      // 34: bipush 1
      // 35: invokestatic kotlin/jvm/internal/InlineMarker.finallyEnd (I)V
      // 38: aload 1
      // 39: athrow
   }

   public fun clear() {
      synchronized (this){} // $VF: monitorenter 

      label28: {
         var var10000: java.lang.Throwable;
         label32: {
            var var1: Array<ThreadSafeHeapNode>;
            try {
               var1 = this.a;
            } catch (java.lang.Throwable var4) {
               var10000 = var4;
               break label32;
            }

            if (var1 != null) {
               try {
                  ArraysKt.fill$default(var1, null, 0, 0, 6, null);
               } catch (java.lang.Throwable var3) {
                  var10000 = var3;
                  break label32;
               }
            }

            label20:
            try {
               _size$FU.set(this, 0);
               break label28;
            } catch (java.lang.Throwable var2) {
               var10000 = var2;
               break label20;
            }
         }

         // $VF: monitorexit
         throw var10000;
      }

      // $VF: monitorexit
   }

   public fun find(predicate: (Any) -> Boolean): Any? {
      synchronized (this){} // $VF: monitorenter 
      var var2: Int = 0;

      var var5: ThreadSafeHeapNode;
      label39: {
         var var10000: java.lang.Throwable;
         label38: {
            var var3: Int;
            try {
               var3 = this.getSize();
            } catch (java.lang.Throwable var10) {
               var10000 = var10;
               break label38;
            }

            while (true) {
               var5 = null;
               if (var2 >= var3) {
                  break label39;
               }

               var var7: Array<ThreadSafeHeapNode>;
               try {
                  var7 = this.a;
               } catch (java.lang.Throwable var9) {
                  var10000 = var9;
                  break;
               }

               var5 = null;
               if (var7 != null) {
                  var5 = var7[var2];
               }

               var var4: Boolean;
               try {
                  var4 = var1.invoke(var5) as java.lang.Boolean;
               } catch (java.lang.Throwable var8) {
                  var10000 = var8;
                  break;
               }

               if (var4) {
                  break label39;
               }

               var2++;
            }
         }

         // $VF: monitorexit
         throw var10000;
      }

      // $VF: monitorexit
      return (T)var5;
   }

   internal fun firstImpl(): Any? {
      var var2: ThreadSafeHeapNode;
      if (this.a != null) {
         var2 = this.a[0];
      } else {
         var2 = null;
      }

      return (T)var2;
   }

   public fun peek(): Any? {
      label13: {
         synchronized (this){} // $VF: monitorenter 

         try {
            var var1: ThreadSafeHeapNode = this.firstImpl();
         } catch (java.lang.Throwable var2) {
            // $VF: monitorexit
         }

         // $VF: monitorexit
      }
   }

   public fun remove(node: Any): Boolean {
      synchronized (this){} // $VF: monitorenter 

      var var4: Boolean;
      label46: {
         var var10000: java.lang.Throwable;
         label50: {
            var var5: ThreadSafeHeap;
            try {
               var5 = var1.getHeap();
            } catch (java.lang.Throwable var9) {
               var10000 = var9;
               break label50;
            }

            var4 = true;
            var var2: Boolean = false;
            if (var5 == null) {
               var4 = false;
               break label46;
            }

            var var3: Int;
            label51: {
               try {
                  var3 = var1.getIndex();
                  if (!DebugKt.getASSERTIONS_ENABLED()) {
                     break label51;
                  }
               } catch (java.lang.Throwable var8) {
                  var10000 = var8;
                  break label50;
               }

               if (var3 >= 0) {
                  var2 = true;
               }

               if (!var2) {
                  try {
                     throw new AssertionError();
                  } catch (java.lang.Throwable var6) {
                     var10000 = var6;
                     break label50;
                  }
               }
            }

            label33:
            try {
               this.removeAtImpl(var3);
               break label46;
            } catch (java.lang.Throwable var7) {
               var10000 = var7;
               break label33;
            }
         }

         // $VF: monitorexit
         throw var10000;
      }

      // $VF: monitorexit
      return var4;
   }

   internal fun removeAtImpl(index: Int): Any {
      if (DebugKt.getASSERTIONS_ENABLED()) {
         var var2: Boolean;
         if (this.getSize() > 0) {
            var2 = true;
         } else {
            var2 = false;
         }

         if (!var2) {
            throw new AssertionError();
         }
      }

      var var5: Array<ThreadSafeHeapNode>;
      var5 = this.a;
      this.setSize(this.getSize() - 1);
      label36:
      if (var1 < this.getSize()) {
         this.swap(var1, this.getSize());
         var var9: Int = (var1 - 1) / 2;
         if (var1 > 0) {
            var var6: ThreadSafeHeapNode = var5[var1];
            var var7: java.lang.Comparable = var6 as java.lang.Comparable;
            var6 = var5[var9];
            if (var7.compareTo(var6) < 0) {
               this.swap(var1, var9);
               this.siftUpFrom(var9);
               break label36;
            }
         }

         this.siftDownFrom(var1);
      }

      var var11: ThreadSafeHeapNode = var5[this.getSize()];
      if (DebugKt.getASSERTIONS_ENABLED()) {
         var var8: Boolean = false;
         if (var11.getHeap() === this) {
            var8 = true;
         }

         if (!var8) {
            throw new AssertionError();
         }
      }

      var11.setHeap(null);
      var11.setIndex(-1);
      var5[this.getSize()] = null;
      return (T)var11;
   }

   public inline fun removeFirstIf(predicate: (Any) -> Boolean): Any? {
      synchronized (this){} // $VF: monitorenter 

      var var2: ThreadSafeHeapNode;
      label28: {
         var var10000: java.lang.Throwable;
         label32: {
            var var3: ThreadSafeHeapNode;
            try {
               var3 = this.firstImpl();
            } catch (java.lang.Throwable var5) {
               var10000 = var5;
               break label32;
            }

            var2 = null;
            if (var3 == null) {
               InlineMarker.finallyStart(2);
               // $VF: monitorexit
               InlineMarker.finallyEnd(2);
               return null;
            }

            label23:
            try {
               if (var1.invoke(var3) as java.lang.Boolean) {
                  var2 = this.removeAtImpl(0);
               }
               break label28;
            } catch (java.lang.Throwable var4) {
               var10000 = var4;
               break label23;
            }
         }

         InlineMarker.finallyStart(1);
         // $VF: monitorexit
         InlineMarker.finallyEnd(1);
         throw var10000;
      }

      InlineMarker.finallyStart(1);
      // $VF: monitorexit
      InlineMarker.finallyEnd(1);
      return (T)var2;
   }

   public fun removeFirstOrNull(): Any? {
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
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.processStatement(ExprProcessor.java:148)
      //
      // Bytecode:
      // 00: aload 0
      // 01: monitorenter
      // 02: aload 0
      // 03: invokevirtual kotlinx/coroutines/internal/ThreadSafeHeap.getSize ()I
      // 06: ifle 12
      // 09: aload 0
      // 0a: bipush 0
      // 0b: invokevirtual kotlinx/coroutines/internal/ThreadSafeHeap.removeAtImpl (I)Lkotlinx/coroutines/internal/ThreadSafeHeapNode;
      // 0e: astore 1
      // 0f: goto 14
      // 12: aconst_null
      // 13: astore 1
      // 14: aload 0
      // 15: monitorexit
      // 16: aload 1
      // 17: areturn
      // 18: astore 1
      // 19: aload 0
      // 1a: monitorexit
      // 1b: aload 1
      // 1c: athrow
   }
}
