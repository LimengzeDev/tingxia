package com.efs.sdk.base.core.util.a;

import com.efs.sdk.base.core.util.Log;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class e<T> implements Runnable {
   private List<b<T>> a = new ArrayList<>(5);
   private c<T> b;

   public e(c<T> var1) {
      this.b = var1;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public final T a() {
      Object var2 = null;
      Object var1 = var2;

      Throwable var10000;
      label710: {
         Iterator var3;
         try {
            var3 = this.a.iterator();
         } catch (Throwable var113) {
            var10000 = var113;
            boolean var10001 = false;
            break label710;
         }

         label709:
         while (true) {
            var1 = var2;

            label717: {
               try {
                  if (!var3.hasNext()) {
                     break label717;
                  }
               } catch (Throwable var114) {
                  var10000 = var114;
                  boolean var120 = false;
                  break;
               }

               var1 = var2;

               try {
                  var3.next();
                  continue;
               } catch (Throwable var112) {
                  var10000 = var112;
                  boolean var121 = false;
                  break;
               }
            }

            var1 = var2;

            try {
               var118 = this.b.a();
            } catch (Throwable var111) {
               var10000 = var111;
               boolean var122 = false;
               break;
            }

            var1 = var118;

            try {
               var2 = this.a.iterator();
            } catch (Throwable var109) {
               var10000 = var109;
               boolean var123 = false;
               break;
            }

            while (true) {
               var1 = var118;

               try {
                  if (!var2.hasNext()) {
                     break;
                  }
               } catch (Throwable var110) {
                  var10000 = var110;
                  boolean var124 = false;
                  break label709;
               }

               var1 = var118;

               try {
                  ((b)var2.next()).a(this.b, (T)var118);
               } catch (Throwable var108) {
                  var10000 = var108;
                  boolean var125 = false;
                  break label709;
               }
            }

            var1 = var118;

            Iterator var4;
            try {
               var4 = this.a.iterator();
            } catch (Throwable var107) {
               var10000 = var107;
               boolean var126 = false;
               break;
            }

            while (true) {
               var1 = var118;
               var2 = var118;

               try {
                  if (!var4.hasNext()) {
                     return (T)var2;
                  }
               } catch (Throwable var106) {
                  var10000 = var106;
                  boolean var127 = false;
                  break label709;
               }

               var1 = var118;

               try {
                  ((b)var4.next()).result(var118);
               } catch (Throwable var105) {
                  var10000 = var105;
                  boolean var128 = false;
                  break label709;
               }
            }
         }
      }

      var2 = var10000;
      Log.w("efs.util.concurrent", (Throwable)var2);
      Iterator var119 = this.a.iterator();

      while (true) {
         if (!var119.hasNext()) {
            return (T)var1;
         }

         var119.next();
      }
   }

   public final void a(List<b<T>> var1) {
      this.a.addAll(var1);
   }

   @Override
   public void run() {
      this.a();
   }
}
