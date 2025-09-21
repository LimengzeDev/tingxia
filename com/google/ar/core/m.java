package com.google.ar.core;

import java.util.Map;

final class m {
   final Map a = new l();

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public final AugmentedFace a(long var1, Session var3) {
      synchronized (this){} // $VF: monitorenter 

      Throwable var10000;
      label60: {
         Long var4;
         AugmentedFace var13;
         try {
            Map var5 = this.a;
            var4 = var1;
            var13 = (AugmentedFace)var5.get(var4);
         } catch (Throwable var11) {
            var10000 = var11;
            boolean var10001 = false;
            break label60;
         }

         if (var13 != null) {
            // $VF: monitorexit
            return var13;
         }

         try {
            var13 = new AugmentedFace(var1, var3);
            this.a.put(var4, var13);
         } catch (Throwable var10) {
            var10000 = var10;
            boolean var15 = false;
            break label60;
         }

         // $VF: monitorexit
         return var13;
      }

      Throwable var12 = var10000;
      // $VF: monitorexit
      throw var12;
   }
}
