package com.google.common.base;

import java.io.Closeable;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.lang.ref.PhantomReference;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.lang.reflect.Method;
import java.net.URL;
import java.net.URLClassLoader;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.annotation.CheckForNull;

@ElementTypesAreNonnullByDefault
public class FinalizableReferenceQueue implements Closeable {
   private static final String FINALIZER_CLASS_NAME = "com.google.common.base.internal.Finalizer";
   private static final Logger logger = Logger.getLogger(FinalizableReferenceQueue.class.getName());
   private static final Method startFinalizer = getStartFinalizer(
      loadFinalizer(new FinalizableReferenceQueue.SystemLoader(), new FinalizableReferenceQueue.DecoupledLoader(), new FinalizableReferenceQueue.DirectLoader())
   );
   final PhantomReference<Object> frqRef;
   final ReferenceQueue<Object> queue;
   final boolean threadStarted;

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public FinalizableReferenceQueue() {
      ReferenceQueue var2 = new ReferenceQueue();
      this.queue = var2;
      PhantomReference var3 = new PhantomReference<>(this, var2);
      this.frqRef = var3;
      boolean var1 = true;

      label29: {
         try {
            try {
               startFinalizer.invoke(null, FinalizableReference.class, var2, var3);
               break label29;
            } catch (IllegalAccessException var6) {
               var8 = var6;
            }
         } catch (Throwable var7) {
            logger.log(Level.INFO, "Failed to start reference finalizer thread. Reference cleanup will only occur when new references are created.", var7);
            var1 = false;
            break label29;
         }

         throw new AssertionError(var8);
      }

      this.threadStarted = var1;
   }

   static Method getStartFinalizer(Class<?> var0) {
      try {
         return var0.getMethod("startFinalizer", Class.class, ReferenceQueue.class, PhantomReference.class);
      } catch (NoSuchMethodException var1) {
         throw new AssertionError(var1);
      }
   }

   private static Class<?> loadFinalizer(FinalizableReferenceQueue.FinalizerLoader... var0) {
      int var2 = var0.length;

      for (int var1 = 0; var1 < var2; var1++) {
         Class var3 = var0[var1].loadFinalizer();
         if (var3 != null) {
            return var3;
         }
      }

      throw new AssertionError();
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   void cleanUp() {
      if (!this.threadStarted) {
         while (true) {
            Reference var1 = this.queue.poll();
            if (var1 == null) {
               return;
            }

            var1.clear();

            try {
               ((FinalizableReference)var1).finalizeReferent();
            } catch (Throwable var3) {
               logger.log(Level.SEVERE, "Error cleaning up after reference.", var3);
               continue;
            }
         }
      }
   }

   @Override
   public void close() {
      this.frqRef.enqueue();
      this.cleanUp();
   }

   static class DecoupledLoader implements FinalizableReferenceQueue.FinalizerLoader {
      private static final String LOADING_ERROR = "Could not load Finalizer in its own class loader. Loading Finalizer in the current class loader instead. As a result, you will not be able to garbage collect this class loader. To support reclaiming this class loader, either resolve the underlying issue, or move Guava to your system class path.";

      URL getBaseUrl() throws IOException {
         String var2 = String.valueOf("com.google.common.base.internal.Finalizer".replace('.', '/')).concat(".class");
         URL var1 = this.getClass().getClassLoader().getResource(var2);
         if (var1 != null) {
            String var3 = var1.toString();
            if (!var3.endsWith(var2)) {
               String var4 = String.valueOf(var3);
               String var5;
               if (var4.length() != 0) {
                  var5 = "Unsupported path style: ".concat(var4);
               } else {
                  var5 = new String("Unsupported path style: ");
               }

               throw new IOException(var5);
            } else {
               return new URL(var1, var3.substring(0, var3.length() - var2.length()));
            }
         } else {
            throw new FileNotFoundException(var2);
         }
      }

      @CheckForNull
      @Override
      public Class<?> loadFinalizer() {
         try {
            return this.newLoader(this.getBaseUrl()).loadClass("com.google.common.base.internal.Finalizer");
         } catch (Exception var2) {
            FinalizableReferenceQueue.logger
               .log(
                  Level.WARNING,
                  "Could not load Finalizer in its own class loader. Loading Finalizer in the current class loader instead. As a result, you will not be able to garbage collect this class loader. To support reclaiming this class loader, either resolve the underlying issue, or move Guava to your system class path.",
                  (Throwable)var2
               );
            return null;
         }
      }

      URLClassLoader newLoader(URL var1) {
         return new URLClassLoader(new URL[]{var1}, null);
      }
   }

   static class DirectLoader implements FinalizableReferenceQueue.FinalizerLoader {
      @Override
      public Class<?> loadFinalizer() {
         try {
            return Class.forName("com.google.common.base.internal.Finalizer");
         } catch (ClassNotFoundException var2) {
            throw new AssertionError(var2);
         }
      }
   }

   interface FinalizerLoader {
      @CheckForNull
      Class<?> loadFinalizer();
   }

   static class SystemLoader implements FinalizableReferenceQueue.FinalizerLoader {
      static boolean disabled;

      @CheckForNull
      @Override
      public Class<?> loadFinalizer() {
         if (disabled) {
            return null;
         } else {
            ClassLoader var1;
            try {
               var1 = ClassLoader.getSystemClassLoader();
            } catch (SecurityException var2) {
               FinalizableReferenceQueue.logger.info("Not allowed to access system class loader.");
               return null;
            }

            if (var1 != null) {
               try {
                  return var1.loadClass("com.google.common.base.internal.Finalizer");
               } catch (ClassNotFoundException var3) {
               }
            }

            return null;
         }
      }
   }
}
