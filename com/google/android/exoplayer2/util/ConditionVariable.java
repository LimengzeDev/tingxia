package com.google.android.exoplayer2.util;

public class ConditionVariable {
   private final Clock clock;
   private boolean isOpen;

   public ConditionVariable() {
      this(Clock.DEFAULT);
   }

   public ConditionVariable(Clock var1) {
      this.clock = var1;
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void block() throws InterruptedException {
      synchronized (this){} // $VF: monitorenter 

      while (true) {
         boolean var3 = false /* VF: Semaphore variable */;

         try {
            var3 = true;
            if (this.isOpen) {
               var3 = false;
               break;
            }

            this.wait();
            var3 = false;
         } finally {
            if (var3) {
               // $VF: monitorexit
            }
         }
      }

      // $VF: monitorexit
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public boolean block(long var1) throws InterruptedException {
      Throwable var10000;
      synchronized (this){} // $VF: monitorenter 
      label241:
      if (var1 <= 0L) {
         boolean var7;
         try {
            var7 = this.isOpen;
         } catch (Throwable var45) {
            var10000 = var45;
            boolean var10001 = false;
            break label241;
         }

         // $VF: monitorexit
         return var7;
      } else {
         label245: {
            long var3;
            try {
               var3 = this.clock.elapsedRealtime();
            } catch (Throwable var50) {
               var10000 = var50;
               boolean var53 = false;
               break label245;
            }

            long var5 = var1 + var3;
            var1 = var3;
            if (var5 < var3) {
               try {
                  this.block();
               } catch (Throwable var48) {
                  var10000 = var48;
                  boolean var56 = false;
                  break label245;
               }
            } else {
               while (true) {
                  try {
                     if (this.isOpen) {
                        break;
                     }
                  } catch (Throwable var49) {
                     var10000 = var49;
                     boolean var54 = false;
                     break label245;
                  }

                  if (var1 >= var5) {
                     break;
                  }

                  try {
                     this.wait(var5 - var1);
                     var1 = this.clock.elapsedRealtime();
                  } catch (Throwable var47) {
                     var10000 = var47;
                     boolean var55 = false;
                     break label245;
                  }
               }
            }

            boolean var52;
            try {
               var52 = this.isOpen;
            } catch (Throwable var46) {
               var10000 = var46;
               boolean var57 = false;
               break label245;
            }

            // $VF: monitorexit
            return var52;
         }
      }

      Throwable var8 = var10000;
      // $VF: monitorexit
      throw var8;
   }

   public void blockUninterruptible() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: aload 0
      // 01: monitorenter
      // 02: bipush 0
      // 03: istore 1
      // 04: aload 0
      // 05: getfield com/google/android/exoplayer2/util/ConditionVariable.isOpen Z
      // 08: istore 2
      // 09: iload 2
      // 0a: ifne 1a
      // 0d: aload 0
      // 0e: invokevirtual java/lang/Object.wait ()V
      // 11: goto 04
      // 14: astore 3
      // 15: bipush 1
      // 16: istore 1
      // 17: goto 04
      // 1a: iload 1
      // 1b: ifeq 24
      // 1e: invokestatic java/lang/Thread.currentThread ()Ljava/lang/Thread;
      // 21: invokevirtual java/lang/Thread.interrupt ()V
      // 24: aload 0
      // 25: monitorexit
      // 26: return
      // 27: astore 3
      // 28: aload 0
      // 29: monitorexit
      // 2a: aload 3
      // 2b: athrow
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public boolean close() {
      synchronized (this){} // $VF: monitorenter 

      boolean var1;
      try {
         var1 = this.isOpen;
         this.isOpen = false;
      } finally {
         // $VF: monitorexit
      }

      return var1;
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public boolean isOpen() {
      synchronized (this){} // $VF: monitorenter 

      boolean var1;
      try {
         var1 = this.isOpen;
      } finally {
         // $VF: monitorexit
      }

      return var1;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public boolean open() {
      synchronized (this){} // $VF: monitorenter 

      Throwable var10000;
      label60: {
         boolean var1;
         try {
            var1 = this.isOpen;
         } catch (Throwable var8) {
            var10000 = var8;
            boolean var10001 = false;
            break label60;
         }

         if (var1) {
            // $VF: monitorexit
            return false;
         }

         try {
            this.isOpen = true;
            this.notifyAll();
         } catch (Throwable var7) {
            var10000 = var7;
            boolean var9 = false;
            break label60;
         }

         // $VF: monitorexit
         return true;
      }

      Throwable var2 = var10000;
      // $VF: monitorexit
      throw var2;
   }
}
