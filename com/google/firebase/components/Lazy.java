package com.google.firebase.components;

import com.google.firebase.inject.Provider;

public class Lazy<T> implements Provider<T> {
   private static final Object UNINITIALIZED = new Object();
   private volatile Object instance = UNINITIALIZED;
   private volatile Provider<T> provider;

   public Lazy(Provider<T> var1) {
      this.provider = var1;
   }

   Lazy(T var1) {
      this.instance = var1;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public T get() {
      Object var2 = this.instance;
      Object var3 = UNINITIALIZED;
      if (var2 == var3) {
         synchronized (this){} // $VF: monitorenter 

         Throwable var10000;
         label150: {
            try {
               var2 = this.instance;
            } catch (Throwable var23) {
               var10000 = var23;
               boolean var10001 = false;
               break label150;
            }

            Object var1 = var2;
            if (var2 == var3) {
               try {
                  var1 = this.provider.get();
                  this.instance = var1;
                  this.provider = null;
               } catch (Throwable var22) {
                  var10000 = var22;
                  boolean var26 = false;
                  break label150;
               }
            }

            label137:
            try {
               // $VF: monitorexit
               return (T)var1;
            } catch (Throwable var21) {
               var10000 = var21;
               boolean var27 = false;
               break label137;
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
      } else {
         return (T)var2;
      }
   }

   boolean isInitialized() {
      boolean var1;
      if (this.instance != UNINITIALIZED) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }
}
