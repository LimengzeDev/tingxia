package androidx.databinding.adapters;

import android.os.Build.VERSION;
import android.util.SparseArray;
import android.view.View;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;

public class ListenerUtil {
   private static final SparseArray<WeakHashMap<View, WeakReference<?>>> sListeners = new SparseArray();

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static <T> T getListener(View var0, int var1) {
      if (VERSION.SDK_INT >= 14) {
         return (T)var0.getTag(var1);
      } else {
         SparseArray var2 = sListeners;
         synchronized (var2){} // $VF: monitorenter 

         Throwable var10000;
         label220: {
            WeakHashMap var3;
            try {
               var3 = (WeakHashMap)var2.get(var1);
            } catch (Throwable var45) {
               var10000 = var45;
               boolean var10001 = false;
               break label220;
            }

            if (var3 == null) {
               label208:
               try {
                  // $VF: monitorexit
                  return null;
               } catch (Throwable var41) {
                  var10000 = var41;
                  boolean var49 = false;
                  break label208;
               }
            } else {
               label216: {
                  try {
                     var46 = (WeakReference)var3.get(var0);
                  } catch (Throwable var44) {
                     var10000 = var44;
                     boolean var50 = false;
                     break label216;
                  }

                  if (var46 == null) {
                     label210:
                     try {
                        // $VF: monitorexit
                        return null;
                     } catch (Throwable var42) {
                        var10000 = var42;
                        boolean var51 = false;
                        break label210;
                     }
                  } else {
                     label212:
                     try {
                        Object var48 = var46.get();
                        // $VF: monitorexit
                        return (T)var48;
                     } catch (Throwable var43) {
                        var10000 = var43;
                        boolean var52 = false;
                        break label212;
                     }
                  }
               }
            }
         }

         while (true) {
            Throwable var47 = var10000;

            try {
               // $VF: monitorexit
               throw var47;
            } catch (Throwable var40) {
               var10000 = var40;
               boolean var53 = false;
               continue;
            }
         }
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static <T> T trackListener(View var0, T var1, int var2) {
      if (VERSION.SDK_INT >= 14) {
         Object var65 = var0.getTag(var2);
         var0.setTag(var2, var1);
         return (T)var65;
      } else {
         SparseArray var5 = sListeners;
         synchronized (var5){} // $VF: monitorenter 

         Throwable var10000;
         label289: {
            WeakHashMap var4;
            try {
               var4 = (WeakHashMap)var5.get(var2);
            } catch (Throwable var61) {
               var10000 = var61;
               boolean var10001 = false;
               break label289;
            }

            WeakHashMap var3 = var4;
            if (var4 == null) {
               try {
                  var3 = new WeakHashMap();
                  var5.put(var2, var3);
               } catch (Throwable var60) {
                  var10000 = var60;
                  boolean var67 = false;
                  break label289;
               }
            }

            WeakReference var62;
            if (var1 == null) {
               try {
                  var62 = (WeakReference)var3.remove(var0);
               } catch (Throwable var59) {
                  var10000 = var59;
                  boolean var68 = false;
                  break label289;
               }
            } else {
               try {
                  WeakReference var66 = new WeakReference<>(var1);
                  var62 = var3.put(var0, var66);
               } catch (Throwable var58) {
                  var10000 = var58;
                  boolean var69 = false;
                  break label289;
               }
            }

            if (var62 == null) {
               label268:
               try {
                  // $VF: monitorexit
                  return null;
               } catch (Throwable var56) {
                  var10000 = var56;
                  boolean var70 = false;
                  break label268;
               }
            } else {
               label270:
               try {
                  Object var64 = var62.get();
                  // $VF: monitorexit
                  return (T)var64;
               } catch (Throwable var57) {
                  var10000 = var57;
                  boolean var71 = false;
                  break label270;
               }
            }
         }

         while (true) {
            Throwable var63 = var10000;

            try {
               // $VF: monitorexit
               throw var63;
            } catch (Throwable var55) {
               var10000 = var55;
               boolean var72 = false;
               continue;
            }
         }
      }
   }
}
