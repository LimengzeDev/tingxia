package androidx.transition;

import android.graphics.Canvas;
import android.os.Build.VERSION;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

class CanvasUtils {
   private static Method sInorderBarrierMethod;
   private static boolean sOrderMethodsFetched;
   private static Method sReorderBarrierMethod;

   private CanvasUtils() {
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   static void enableZ(Canvas var0, boolean var1) {
      if (VERSION.SDK_INT >= 21) {
         if (VERSION.SDK_INT >= 29) {
            if (var1) {
               var0.enableZ();
            } else {
               var0.disableZ();
            }
         } else {
            if (VERSION.SDK_INT == 28) {
               throw new IllegalStateException("This method doesn't work on Pie!");
            }

            if (!sOrderMethodsFetched) {
               try {
                  Method var2 = Canvas.class.getDeclaredMethod("insertReorderBarrier");
                  sReorderBarrierMethod = var2;
                  var2.setAccessible(true);
                  var2 = Canvas.class.getDeclaredMethod("insertInorderBarrier");
                  sInorderBarrierMethod = var2;
                  var2.setAccessible(true);
               } catch (NoSuchMethodException var3) {
               }

               sOrderMethodsFetched = true;
            }

            InvocationTargetException var10000;
            label83: {
               if (var1) {
                  Method var14;
                  try {
                     var14 = sReorderBarrierMethod;
                  } catch (IllegalAccessException var10) {
                     boolean var16 = false;
                     return;
                  } catch (InvocationTargetException var11) {
                     var10000 = var11;
                     boolean var10001 = false;
                     break label83;
                  }

                  if (var14 != null) {
                     try {
                        var14.invoke(var0);
                     } catch (IllegalAccessException var8) {
                        boolean var18 = false;
                        return;
                     } catch (InvocationTargetException var9) {
                        var10000 = var9;
                        boolean var17 = false;
                        break label83;
                     }
                  }
               }

               if (var1) {
                  return;
               }

               Method var15;
               try {
                  var15 = sInorderBarrierMethod;
               } catch (IllegalAccessException var6) {
                  boolean var20 = false;
                  return;
               } catch (InvocationTargetException var7) {
                  var10000 = var7;
                  boolean var19 = false;
                  break label83;
               }

               if (var15 == null) {
                  return;
               }

               try {
                  var15.invoke(var0);
                  return;
               } catch (IllegalAccessException var4) {
                  boolean var22 = false;
                  return;
               } catch (InvocationTargetException var5) {
                  var10000 = var5;
                  boolean var21 = false;
               }
            }

            InvocationTargetException var12 = var10000;
            throw new RuntimeException(var12.getCause());
         }
      }
   }
}
