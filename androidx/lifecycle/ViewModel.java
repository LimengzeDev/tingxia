package androidx.lifecycle;

import java.io.Closeable;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

public abstract class ViewModel {
   private final Map<String, Object> mBagOfTags = new HashMap<>();
   private volatile boolean mCleared = false;

   private static void closeWithRuntimeException(Object var0) {
      if (var0 instanceof Closeable) {
         try {
            ((Closeable)var0).close();
         } catch (IOException var1) {
            throw new RuntimeException(var1);
         }
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   final void clear() {
      this.mCleared = true;
      Map var1 = this.mBagOfTags;
      label151:
      if (var1 != null) {
         synchronized (var1){} // $VF: monitorenter 

         Throwable var10000;
         label166: {
            Iterator var2;
            try {
               var2 = this.mBagOfTags.values().iterator();
            } catch (Throwable var21) {
               var10000 = var21;
               boolean var10001 = false;
               break label166;
            }

            while (true) {
               try {
                  if (var2.hasNext()) {
                     closeWithRuntimeException(var2.next());
                     continue;
                  }
               } catch (Throwable var22) {
                  var10000 = var22;
                  boolean var24 = false;
                  break;
               }

               try {
                  // $VF: monitorexit
                  break label151;
               } catch (Throwable var20) {
                  var10000 = var20;
                  boolean var25 = false;
                  break;
               }
            }
         }

         while (true) {
            Throwable var23 = var10000;

            try {
               // $VF: monitorexit
               throw var23;
            } catch (Throwable var19) {
               var10000 = var19;
               boolean var26 = false;
               continue;
            }
         }
      }

      this.onCleared();
   }

   <T> T getTag(String param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 00: aload 0
      // 01: getfield androidx/lifecycle/ViewModel.mBagOfTags Ljava/util/Map;
      // 04: astore 2
      // 05: aload 2
      // 06: ifnonnull 0b
      // 09: aconst_null
      // 0a: areturn
      // 0b: aload 2
      // 0c: monitorenter
      // 0d: aload 0
      // 0e: getfield androidx/lifecycle/ViewModel.mBagOfTags Ljava/util/Map;
      // 11: aload 1
      // 12: invokeinterface java/util/Map.get (Ljava/lang/Object;)Ljava/lang/Object; 2
      // 17: astore 1
      // 18: aload 2
      // 19: monitorexit
      // 1a: aload 1
      // 1b: areturn
      // 1c: astore 1
      // 1d: aload 2
      // 1e: monitorexit
      // 1f: aload 1
      // 20: athrow
   }

   protected void onCleared() {
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   <T> T setTagIfAbsent(String var1, T var2) {
      Map var4 = this.mBagOfTags;
      synchronized (var4){} // $VF: monitorenter 

      Object var3;
      label162: {
         Throwable var10000;
         label163: {
            try {
               var3 = this.mBagOfTags.get(var1);
            } catch (Throwable var24) {
               var10000 = var24;
               boolean var10001 = false;
               break label163;
            }

            if (var3 == null) {
               try {
                  this.mBagOfTags.put(var1, var2);
               } catch (Throwable var23) {
                  var10000 = var23;
                  boolean var26 = false;
                  break label163;
               }
            }

            label150:
            try {
               // $VF: monitorexit
               break label162;
            } catch (Throwable var22) {
               var10000 = var22;
               boolean var27 = false;
               break label150;
            }
         }

         while (true) {
            Throwable var25 = var10000;

            try {
               // $VF: monitorexit
               throw var25;
            } catch (Throwable var21) {
               var10000 = var21;
               boolean var28 = false;
               continue;
            }
         }
      }

      if (var3 != null) {
         var2 = var3;
      }

      if (this.mCleared) {
         closeWithRuntimeException(var2);
      }

      return (T)var2;
   }
}
