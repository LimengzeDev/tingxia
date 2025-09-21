package com.google.common.util.concurrent;

import com.google.common.base.Preconditions;
import java.util.concurrent.Executor;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.annotation.CheckForNull;

@ElementTypesAreNonnullByDefault
public final class ExecutionList {
   private static final Logger log = Logger.getLogger(ExecutionList.class.getName());
   private boolean executed;
   @CheckForNull
   private ExecutionList.RunnableExecutorPair runnables;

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

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void add(Runnable var1, Executor var2) {
      Preconditions.checkNotNull(var1, "Runnable was null.");
      Preconditions.checkNotNull(var2, "Executor was null.");
      synchronized (this){} // $VF: monitorenter 

      Throwable var10000;
      label104: {
         try {
            if (!this.executed) {
               ExecutionList.RunnableExecutorPair var3 = new ExecutionList.RunnableExecutorPair(var1, var2, this.runnables);
               this.runnables = var3;
               // $VF: monitorexit
               return;
            }
         } catch (Throwable var15) {
            var10000 = var15;
            boolean var10001 = false;
            break label104;
         }

         try {
            // $VF: monitorexit
         } catch (Throwable var14) {
            var10000 = var14;
            boolean var17 = false;
            break label104;
         }

         executeListener(var1, var2);
         return;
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
   public void execute() {
      synchronized (this){} // $VF: monitorenter 

      Throwable var10000;
      label204: {
         try {
            if (this.executed) {
               // $VF: monitorexit
               return;
            }
         } catch (Throwable var23) {
            var10000 = var23;
            boolean var10001 = false;
            break label204;
         }

         ExecutionList.RunnableExecutorPair var1;
         try {
            this.executed = true;
            var1 = this.runnables;
         } catch (Throwable var22) {
            var10000 = var22;
            boolean var26 = false;
            break label204;
         }

         ExecutionList.RunnableExecutorPair var2 = null;

         try {
            this.runnables = null;
            // $VF: monitorexit
         } catch (Throwable var21) {
            var10000 = var21;
            boolean var27 = false;
            break label204;
         }

         while (true) {
            ExecutionList.RunnableExecutorPair var3 = var2;
            if (var1 == null) {
               while (var3 != null) {
                  executeListener(var3.runnable, var3.executor);
                  var3 = var3.next;
               }

               return;
            }

            var3 = var1.next;
            var1.next = var2;
            var2 = var1;
            var1 = var3;
         }
      }

      while (true) {
         Throwable var24 = var10000;

         try {
            // $VF: monitorexit
            throw var24;
         } catch (Throwable var20) {
            var10000 = var20;
            boolean var28 = false;
            continue;
         }
      }
   }

   private static final class RunnableExecutorPair {
      final Executor executor;
      @CheckForNull
      ExecutionList.RunnableExecutorPair next;
      final Runnable runnable;

      RunnableExecutorPair(Runnable var1, Executor var2, @CheckForNull ExecutionList.RunnableExecutorPair var3) {
         this.runnable = var1;
         this.executor = var2;
         this.next = var3;
      }
   }
}
