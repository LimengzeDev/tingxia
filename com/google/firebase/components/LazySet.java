package com.google.firebase.components;

import com.google.firebase.inject.Provider;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

class LazySet<T> implements Provider<Set<T>> {
   private volatile Set<T> actualSet = null;
   private volatile Set<Provider<T>> providers = Collections.newSetFromMap(new ConcurrentHashMap<>());

   LazySet(Collection<Provider<T>> var1) {
      this.providers.addAll(var1);
   }

   static LazySet<?> fromCollection(Collection<Provider<?>> var0) {
      return new LazySet(var0);
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private void updateSet() {
      synchronized (this){} // $VF: monitorenter 

      label100: {
         Throwable var10000;
         label99: {
            Iterator var1;
            try {
               var1 = this.providers.iterator();
            } catch (Throwable var13) {
               var10000 = var13;
               boolean var10001 = false;
               break label99;
            }

            while (true) {
               try {
                  if (var1.hasNext()) {
                     Provider var2 = (Provider)var1.next();
                     this.actualSet.add((T)var2.get());
                     continue;
                  }
               } catch (Throwable var14) {
                  var10000 = var14;
                  boolean var16 = false;
                  break;
               }

               try {
                  this.providers = null;
                  break label100;
               } catch (Throwable var12) {
                  var10000 = var12;
                  boolean var17 = false;
                  break;
               }
            }
         }

         Throwable var15 = var10000;
         // $VF: monitorexit
         throw var15;
      }

      // $VF: monitorexit
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   void add(Provider<T> var1) {
      synchronized (this){} // $VF: monitorenter 

      try {
         if (this.actualSet == null) {
            this.providers.add(var1);
         } else {
            this.actualSet.add((T)var1.get());
         }
      } finally {
         // $VF: monitorexit
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public Set<T> get() {
      if (this.actualSet == null) {
         synchronized (this){} // $VF: monitorenter 

         Throwable var10000;
         label108: {
            try {
               if (this.actualSet == null) {
                  ConcurrentHashMap var1 = new ConcurrentHashMap();
                  this.actualSet = Collections.newSetFromMap(var1);
                  this.updateSet();
               }
            } catch (Throwable var13) {
               var10000 = var13;
               boolean var10001 = false;
               break label108;
            }

            label105:
            try {
               // $VF: monitorexit
               return Collections.unmodifiableSet(this.actualSet);
            } catch (Throwable var12) {
               var10000 = var12;
               boolean var15 = false;
               break label105;
            }
         }

         while (true) {
            Throwable var14 = var10000;

            try {
               // $VF: monitorexit
               throw var14;
            } catch (Throwable var11) {
               var10000 = var11;
               boolean var16 = false;
               continue;
            }
         }
      } else {
         return Collections.unmodifiableSet(this.actualSet);
      }
   }
}
