package com.google.android.material.snackbar;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.lang.ref.WeakReference;

class SnackbarManager {
   private static final int LONG_DURATION_MS = 2750;
   static final int MSG_TIMEOUT = 0;
   private static final int SHORT_DURATION_MS = 1500;
   private static SnackbarManager snackbarManager;
   private SnackbarManager.SnackbarRecord currentSnackbar;
   private final Handler handler;
   private final Object lock = new Object();
   private SnackbarManager.SnackbarRecord nextSnackbar;

   private SnackbarManager() {
      this.handler = new Handler(Looper.getMainLooper(), new android.os.Handler.Callback(this) {
         final SnackbarManager this$0;

         {
            this.this$0 = var1;
         }

         public boolean handleMessage(Message var1) {
            if (var1.what != 0) {
               return false;
            } else {
               this.this$0.handleTimeout((SnackbarManager.SnackbarRecord)var1.obj);
               return true;
            }
         }
      });
   }

   private boolean cancelSnackbarLocked(SnackbarManager.SnackbarRecord var1, int var2) {
      SnackbarManager.Callback var3 = var1.callback.get();
      if (var3 != null) {
         this.handler.removeCallbacksAndMessages(var1);
         var3.dismiss(var2);
         return true;
      } else {
         return false;
      }
   }

   static SnackbarManager getInstance() {
      if (snackbarManager == null) {
         snackbarManager = new SnackbarManager();
      }

      return snackbarManager;
   }

   private boolean isCurrentSnackbarLocked(SnackbarManager.Callback var1) {
      SnackbarManager.SnackbarRecord var3 = this.currentSnackbar;
      boolean var2;
      if (var3 != null && var3.isSnackbar(var1)) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   private boolean isNextSnackbarLocked(SnackbarManager.Callback var1) {
      SnackbarManager.SnackbarRecord var3 = this.nextSnackbar;
      boolean var2;
      if (var3 != null && var3.isSnackbar(var1)) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   private void scheduleTimeoutLocked(SnackbarManager.SnackbarRecord var1) {
      if (var1.duration != -2) {
         int var2 = 2750;
         if (var1.duration > 0) {
            var2 = var1.duration;
         } else if (var1.duration == -1) {
            var2 = 1500;
         }

         this.handler.removeCallbacksAndMessages(var1);
         Handler var3 = this.handler;
         var3.sendMessageDelayed(Message.obtain(var3, 0, var1), (long)var2);
      }
   }

   private void showNextSnackbarLocked() {
      SnackbarManager.SnackbarRecord var1 = this.nextSnackbar;
      if (var1 != null) {
         this.currentSnackbar = var1;
         this.nextSnackbar = null;
         SnackbarManager.Callback var2 = var1.callback.get();
         if (var2 != null) {
            var2.show();
         } else {
            this.currentSnackbar = null;
         }
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void dismiss(SnackbarManager.Callback var1, int var2) {
      Object var3 = this.lock;
      synchronized (var3){} // $VF: monitorenter 

      Throwable var10000;
      label151: {
         label145: {
            try {
               if (this.isCurrentSnackbarLocked(var1)) {
                  this.cancelSnackbarLocked(this.currentSnackbar, var2);
                  break label145;
               }
            } catch (Throwable var23) {
               var10000 = var23;
               boolean var10001 = false;
               break label151;
            }

            try {
               if (this.isNextSnackbarLocked(var1)) {
                  this.cancelSnackbarLocked(this.nextSnackbar, var2);
               }
            } catch (Throwable var22) {
               var10000 = var22;
               boolean var25 = false;
               break label151;
            }
         }

         label136:
         try {
            // $VF: monitorexit
            return;
         } catch (Throwable var21) {
            var10000 = var21;
            boolean var26 = false;
            break label136;
         }
      }

      while (true) {
         Throwable var24 = var10000;

         try {
            // $VF: monitorexit
            throw var24;
         } catch (Throwable var20) {
            var10000 = var20;
            boolean var27 = false;
            continue;
         }
      }
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   void handleTimeout(SnackbarManager.SnackbarRecord var1) {
      Object var2 = this.lock;
      synchronized (var2){} // $VF: monitorenter 

      Throwable var10000;
      label187: {
         label182: {
            try {
               if (this.currentSnackbar != var1 && this.nextSnackbar != var1) {
                  break label182;
               }
            } catch (Throwable var32) {
               var10000 = var32;
               boolean var10001 = false;
               break label187;
            }

            try {
               this.cancelSnackbarLocked(var1, 2);
            } catch (Throwable var31) {
               var10000 = var31;
               boolean var34 = false;
               break label187;
            }
         }

         try {
            // $VF: monitorexit
         } catch (Throwable var30) {
            var10000 = var30;
            boolean var35 = false;
            break label187;
         }

         label170:
         try {
            return;
         } catch (Throwable var29) {
            var10000 = var29;
            boolean var36 = false;
            break label170;
         }
      }

      while (true) {
         Throwable var33 = var10000;

         try {
            // $VF: monitorexit
            throw var33;
         } catch (Throwable var28) {
            var10000 = var28;
            boolean var37 = false;
            continue;
         }
      }
   }

   public boolean isCurrent(SnackbarManager.Callback param1) {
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
      // 01: getfield com/google/android/material/snackbar/SnackbarManager.lock Ljava/lang/Object;
      // 04: astore 3
      // 05: aload 3
      // 06: monitorenter
      // 07: aload 0
      // 08: aload 1
      // 09: invokespecial com/google/android/material/snackbar/SnackbarManager.isCurrentSnackbarLocked (Lcom/google/android/material/snackbar/SnackbarManager$Callback;)Z
      // 0c: istore 2
      // 0d: aload 3
      // 0e: monitorexit
      // 0f: iload 2
      // 10: ireturn
      // 11: astore 1
      // 12: aload 3
      // 13: monitorexit
      // 14: aload 1
      // 15: athrow
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public boolean isCurrentOrNext(SnackbarManager.Callback var1) {
      Object var3 = this.lock;
      synchronized (var3){} // $VF: monitorenter 

      Throwable var10000;
      label115: {
         boolean var2;
         label114: {
            label113: {
               try {
                  if (!this.isCurrentSnackbarLocked(var1) && !this.isNextSnackbarLocked(var1)) {
                     break label113;
                  }
               } catch (Throwable var15) {
                  var10000 = var15;
                  boolean var10001 = false;
                  break label115;
               }

               var2 = true;
               break label114;
            }

            var2 = false;
         }

         label104:
         try {
            // $VF: monitorexit
            return var2;
         } catch (Throwable var14) {
            var10000 = var14;
            boolean var17 = false;
            break label104;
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
   public void onDismissed(SnackbarManager.Callback var1) {
      Object var2 = this.lock;
      synchronized (var2){} // $VF: monitorenter 

      Throwable var10000;
      label101: {
         try {
            if (this.isCurrentSnackbarLocked(var1)) {
               this.currentSnackbar = null;
               if (this.nextSnackbar != null) {
                  this.showNextSnackbarLocked();
               }
            }

            // $VF: monitorexit
         } catch (Throwable var14) {
            var10000 = var14;
            boolean var10001 = false;
            break label101;
         }

         label98:
         try {
            return;
         } catch (Throwable var13) {
            var10000 = var13;
            boolean var16 = false;
            break label98;
         }
      }

      while (true) {
         Throwable var15 = var10000;

         try {
            // $VF: monitorexit
            throw var15;
         } catch (Throwable var12) {
            var10000 = var12;
            boolean var17 = false;
            continue;
         }
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void onShown(SnackbarManager.Callback var1) {
      Object var2 = this.lock;
      synchronized (var2){} // $VF: monitorenter 

      Throwable var10000;
      label96: {
         try {
            if (this.isCurrentSnackbarLocked(var1)) {
               this.scheduleTimeoutLocked(this.currentSnackbar);
            }
         } catch (Throwable var14) {
            var10000 = var14;
            boolean var10001 = false;
            break label96;
         }

         label93:
         try {
            // $VF: monitorexit
            return;
         } catch (Throwable var13) {
            var10000 = var13;
            boolean var16 = false;
            break label93;
         }
      }

      while (true) {
         Throwable var15 = var10000;

         try {
            // $VF: monitorexit
            throw var15;
         } catch (Throwable var12) {
            var10000 = var12;
            boolean var17 = false;
            continue;
         }
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void pauseTimeout(SnackbarManager.Callback var1) {
      Object var2 = this.lock;
      synchronized (var2){} // $VF: monitorenter 

      Throwable var10000;
      label101: {
         try {
            if (this.isCurrentSnackbarLocked(var1) && !this.currentSnackbar.paused) {
               this.currentSnackbar.paused = true;
               this.handler.removeCallbacksAndMessages(this.currentSnackbar);
            }

            // $VF: monitorexit
         } catch (Throwable var14) {
            var10000 = var14;
            boolean var10001 = false;
            break label101;
         }

         label98:
         try {
            return;
         } catch (Throwable var13) {
            var10000 = var13;
            boolean var16 = false;
            break label98;
         }
      }

      while (true) {
         Throwable var15 = var10000;

         try {
            // $VF: monitorexit
            throw var15;
         } catch (Throwable var12) {
            var10000 = var12;
            boolean var17 = false;
            continue;
         }
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void restoreTimeoutIfPaused(SnackbarManager.Callback var1) {
      Object var2 = this.lock;
      synchronized (var2){} // $VF: monitorenter 

      Throwable var10000;
      label101: {
         try {
            if (this.isCurrentSnackbarLocked(var1) && this.currentSnackbar.paused) {
               this.currentSnackbar.paused = false;
               this.scheduleTimeoutLocked(this.currentSnackbar);
            }

            // $VF: monitorexit
         } catch (Throwable var14) {
            var10000 = var14;
            boolean var10001 = false;
            break label101;
         }

         label98:
         try {
            return;
         } catch (Throwable var13) {
            var10000 = var13;
            boolean var16 = false;
            break label98;
         }
      }

      while (true) {
         Throwable var15 = var10000;

         try {
            // $VF: monitorexit
            throw var15;
         } catch (Throwable var12) {
            var10000 = var12;
            boolean var17 = false;
            continue;
         }
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void show(int var1, SnackbarManager.Callback var2) {
      Object var3 = this.lock;
      synchronized (var3){} // $VF: monitorenter 

      Throwable var10000;
      label338: {
         try {
            if (this.isCurrentSnackbarLocked(var2)) {
               this.currentSnackbar.duration = var1;
               this.handler.removeCallbacksAndMessages(this.currentSnackbar);
               this.scheduleTimeoutLocked(this.currentSnackbar);
               // $VF: monitorexit
               return;
            }
         } catch (Throwable var60) {
            var10000 = var60;
            boolean var10001 = false;
            break label338;
         }

         label328: {
            try {
               if (this.isNextSnackbarLocked(var2)) {
                  this.nextSnackbar.duration = var1;
                  break label328;
               }
            } catch (Throwable var59) {
               var10000 = var59;
               boolean var63 = false;
               break label338;
            }

            try {
               SnackbarManager.SnackbarRecord var4 = new SnackbarManager.SnackbarRecord(var1, var2);
               this.nextSnackbar = var4;
            } catch (Throwable var58) {
               var10000 = var58;
               boolean var64 = false;
               break label338;
            }
         }

         try {
            var61 = this.currentSnackbar;
         } catch (Throwable var57) {
            var10000 = var57;
            boolean var65 = false;
            break label338;
         }

         if (var61 != null) {
            try {
               if (this.cancelSnackbarLocked(var61, 4)) {
                  // $VF: monitorexit
                  return;
               }
            } catch (Throwable var56) {
               var10000 = var56;
               boolean var66 = false;
               break label338;
            }
         }

         label312:
         try {
            this.currentSnackbar = null;
            this.showNextSnackbarLocked();
            // $VF: monitorexit
            return;
         } catch (Throwable var55) {
            var10000 = var55;
            boolean var67 = false;
            break label312;
         }
      }

      while (true) {
         Throwable var62 = var10000;

         try {
            // $VF: monitorexit
            throw var62;
         } catch (Throwable var54) {
            var10000 = var54;
            boolean var68 = false;
            continue;
         }
      }
   }

   interface Callback {
      void dismiss(int var1);

      void show();
   }

   private static class SnackbarRecord {
      final WeakReference<SnackbarManager.Callback> callback;
      int duration;
      boolean paused;

      SnackbarRecord(int var1, SnackbarManager.Callback var2) {
         this.callback = new WeakReference<>(var2);
         this.duration = var1;
      }

      boolean isSnackbar(SnackbarManager.Callback var1) {
         boolean var2;
         if (var1 != null && this.callback.get() == var1) {
            var2 = true;
         } else {
            var2 = false;
         }

         return var2;
      }
   }
}
