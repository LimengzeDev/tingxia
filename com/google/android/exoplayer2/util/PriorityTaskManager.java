package com.google.android.exoplayer2.util;

import java.io.IOException;
import java.util.Collections;
import java.util.PriorityQueue;

public final class PriorityTaskManager {
   private int highestPriority;
   private final Object lock = new Object();
   private final PriorityQueue<Integer> queue = new PriorityQueue<>(10, Collections.reverseOrder());

   public PriorityTaskManager() {
      this.highestPriority = Integer.MIN_VALUE;
   }

   public void add(int param1) {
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
      // 01: getfield com/google/android/exoplayer2/util/PriorityTaskManager.lock Ljava/lang/Object;
      // 04: astore 3
      // 05: aload 3
      // 06: monitorenter
      // 07: aload 0
      // 08: getfield com/google/android/exoplayer2/util/PriorityTaskManager.queue Ljava/util/PriorityQueue;
      // 0b: iload 1
      // 0c: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0f: invokevirtual java/util/PriorityQueue.add (Ljava/lang/Object;)Z
      // 12: pop
      // 13: aload 0
      // 14: aload 0
      // 15: getfield com/google/android/exoplayer2/util/PriorityTaskManager.highestPriority I
      // 18: iload 1
      // 19: invokestatic java/lang/Math.max (II)I
      // 1c: putfield com/google/android/exoplayer2/util/PriorityTaskManager.highestPriority I
      // 1f: aload 3
      // 20: monitorexit
      // 21: return
      // 22: astore 2
      // 23: aload 3
      // 24: monitorexit
      // 25: aload 2
      // 26: athrow
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void proceed(int var1) throws InterruptedException {
      Object var2 = this.lock;
      synchronized (var2){} // $VF: monitorenter 

      while (true) {
         Throwable var10000;
         label103: {
            try {
               if (this.highestPriority != var1) {
                  this.lock.wait();
                  continue;
               }
            } catch (Throwable var15) {
               var10000 = var15;
               boolean var10001 = false;
               break label103;
            }

            label96:
            try {
               // $VF: monitorexit
               return;
            } catch (Throwable var14) {
               var10000 = var14;
               boolean var16 = false;
               break label96;
            }
         }

         while (true) {
            Throwable var3 = var10000;

            try {
               // $VF: monitorexit
               throw var3;
            } catch (Throwable var13) {
               var10000 = var13;
               boolean var17 = false;
               continue;
            }
         }
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public boolean proceedNonBlocking(int var1) {
      Object var3 = this.lock;
      synchronized (var3){} // $VF: monitorenter 

      Throwable var10000;
      label101: {
         boolean var2;
         label100: {
            label99: {
               try {
                  if (this.highestPriority == var1) {
                     break label99;
                  }
               } catch (Throwable var16) {
                  var10000 = var16;
                  boolean var10001 = false;
                  break label101;
               }

               var2 = false;
               break label100;
            }

            var2 = true;
         }

         label93:
         try {
            // $VF: monitorexit
            return var2;
         } catch (Throwable var15) {
            var10000 = var15;
            boolean var17 = false;
            break label93;
         }
      }

      while (true) {
         Throwable var4 = var10000;

         try {
            // $VF: monitorexit
            throw var4;
         } catch (Throwable var14) {
            var10000 = var14;
            boolean var18 = false;
            continue;
         }
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void proceedOrThrow(int var1) throws PriorityTaskManager.PriorityTooLowException {
      Object var2 = this.lock;
      synchronized (var2){} // $VF: monitorenter 

      Throwable var10000;
      label92: {
         try {
            if (this.highestPriority == var1) {
               // $VF: monitorexit
               return;
            }
         } catch (Throwable var15) {
            var10000 = var15;
            boolean var10001 = false;
            break label92;
         }

         label86:
         try {
            PriorityTaskManager.PriorityTooLowException var16 = new PriorityTaskManager.PriorityTooLowException(var1, this.highestPriority);
            throw var16;
         } catch (Throwable var14) {
            var10000 = var14;
            boolean var17 = false;
            break label86;
         }
      }

      while (true) {
         Throwable var3 = var10000;

         try {
            // $VF: monitorexit
            throw var3;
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
   public void remove(int var1) {
      Object var3 = this.lock;
      synchronized (var3){} // $VF: monitorenter 

      Throwable var10000;
      label130: {
         label129: {
            label128: {
               try {
                  this.queue.remove(var1);
                  if (this.queue.isEmpty()) {
                     break label128;
                  }
               } catch (Throwable var23) {
                  var10000 = var23;
                  boolean var10001 = false;
                  break label130;
               }

               try {
                  var1 = Util.castNonNull(this.queue.peek());
                  break label129;
               } catch (Throwable var22) {
                  var10000 = var22;
                  boolean var25 = false;
                  break label130;
               }
            }

            var1 = Integer.MIN_VALUE;
         }

         label121:
         try {
            this.highestPriority = var1;
            this.lock.notifyAll();
            // $VF: monitorexit
            return;
         } catch (Throwable var21) {
            var10000 = var21;
            boolean var26 = false;
            break label121;
         }
      }

      while (true) {
         Throwable var2 = var10000;

         try {
            // $VF: monitorexit
            throw var2;
         } catch (Throwable var20) {
            var10000 = var20;
            boolean var27 = false;
            continue;
         }
      }
   }

   public static class PriorityTooLowException extends IOException {
      public PriorityTooLowException(int var1, int var2) {
         StringBuilder var3 = new StringBuilder(60);
         var3.append("Priority too low [priority=");
         var3.append(var1);
         var3.append(", highest=");
         var3.append(var2);
         var3.append("]");
         super(var3.toString());
      }
   }
}
