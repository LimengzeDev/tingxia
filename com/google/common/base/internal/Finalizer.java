package com.google.common.base.internal;

import java.lang.ref.PhantomReference;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

public class Finalizer implements Runnable {
   private static final String FINALIZABLE_REFERENCE = "com.google.common.base.FinalizableReference";
   @NullableDecl
   private static final Constructor<Thread> bigThreadConstructor;
   @NullableDecl
   private static final Field inheritableThreadLocals;
   private static final Logger logger = Logger.getLogger(Finalizer.class.getName());
   private final WeakReference<Class<?>> finalizableReferenceClassReference;
   private final PhantomReference<Object> frqReference;
   private final ReferenceQueue<Object> queue;

   static {
      Constructor var0 = getBigThreadConstructor();
      bigThreadConstructor = var0;
      Field var1;
      if (var0 == null) {
         var1 = getInheritableThreadLocalsField();
      } else {
         var1 = null;
      }

      inheritableThreadLocals = var1;
   }

   private Finalizer(Class<?> var1, ReferenceQueue<Object> var2, PhantomReference<Object> var3) {
      this.queue = var2;
      this.finalizableReferenceClassReference = new WeakReference<>(var1);
      this.frqReference = var3;
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private boolean cleanUp(Reference<?> var1) {
      Method var3 = this.getFinalizeReferentMethod();
      if (var3 == null) {
         return false;
      } else {
         Reference var2;
         do {
            var1.clear();
            if (var1 == this.frqReference) {
               return false;
            }

            label36:
            try {
               var3.invoke(var1);
            } catch (Throwable var5) {
               logger.log(Level.SEVERE, "Error cleaning up after reference.", var5);
               break label36;
            }

            var2 = this.queue.poll();
            var1 = var2;
         } while (var2 != null);

         return true;
      }
   }

   @NullableDecl
   private static Constructor<Thread> getBigThreadConstructor() {
      try {
         return Thread.class.getConstructor(ThreadGroup.class, Runnable.class, String.class, long.class, boolean.class);
      } finally {
         ;
      }
   }

   @NullableDecl
   private Method getFinalizeReferentMethod() {
      Class var1 = this.finalizableReferenceClassReference.get();
      if (var1 == null) {
         return null;
      } else {
         try {
            return var1.getMethod("finalizeReferent");
         } catch (NoSuchMethodException var2) {
            throw new AssertionError(var2);
         }
      }
   }

   @NullableDecl
   private static Field getInheritableThreadLocalsField() {
      try {
         Field var0 = Thread.class.getDeclaredField("inheritableThreadLocals");
         var0.setAccessible(true);
         return var0;
      } finally {
         logger.log(Level.INFO, "Couldn't access Thread.inheritableThreadLocals. Reference finalizer threads will inherit thread local values.");
         return null;
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static void startFinalizer(Class<?> var0, ReferenceQueue<Object> var1, PhantomReference<Object> var2) {
      if (!var0.getName().equals("com.google.common.base.FinalizableReference")) {
         throw new IllegalArgumentException("Expected com.google.common.base.FinalizableReference.");
      } else {
         String var3;
         label122: {
            var21 = new Finalizer(var0, var1, var2);
            var3 = Finalizer.class.getName();
            Constructor var16 = bigThreadConstructor;
            if (var16 != null) {
               label120:
               try {
                  var17 = (Thread)var16.newInstance((ThreadGroup)null, var21, var3, 0L, false);
                  break label122;
               } catch (Throwable var15) {
                  logger.log(Level.INFO, "Failed to create a thread without inherited thread-local values", var15);
                  break label120;
               }
            }

            var17 = null;
         }

         Thread var20 = var17;
         if (var17 == null) {
            var20 = new Thread((ThreadGroup)null, var21, var3);
         }

         var20.setDaemon(true);

         label113: {
            Throwable var10000;
            label126: {
               try {
                  var18 = inheritableThreadLocals;
               } catch (Throwable var14) {
                  var10000 = var14;
                  boolean var10001 = false;
                  break label126;
               }

               if (var18 == null) {
                  break label113;
               }

               label108:
               try {
                  var18.set(var20, null);
                  break label113;
               } catch (Throwable var13) {
                  var10000 = var13;
                  boolean var22 = false;
                  break label108;
               }
            }

            Throwable var19 = var10000;
            logger.log(Level.INFO, "Failed to clear thread local values inherited by reference finalizer thread.", var19);
         }

         var20.start();
      }
   }

   @Override
   public void run() {
      while (true) {
         boolean var1;
         try {
            var1 = this.cleanUp(this.queue.remove());
         } catch (InterruptedException var3) {
            continue;
         }

         if (!var1) {
            return;
         }
      }
   }
}
