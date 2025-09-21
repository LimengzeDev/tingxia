package kotlinx.coroutines.android

import android.os.Build.VERSION
import java.lang.Thread.UncaughtExceptionHandler
import java.lang.reflect.Method
import java.lang.reflect.Modifier
import kotlin.coroutines.AbstractCoroutineContextElement
import kotlin.coroutines.CoroutineContext
import kotlinx.coroutines.CoroutineExceptionHandler

internal class AndroidExceptionPreHandler : AbstractCoroutineContextElement(CoroutineExceptionHandler.Key), CoroutineExceptionHandler {
   private final var _preHandler: Any? = this


   private fun preHandler(): Method? {
      if (this._preHandler != this) {
         return this._preHandler as Method;
      } else {
         var var12: Method = null;

         label36: {
            var var1: Boolean;
            var var5: Method;
            label92: {
               try {
                  var5 = Thread.class.getDeclaredMethod("getUncaughtExceptionPreHandler");
               } catch (java.lang.Throwable var7) {
                  break label36;
               }

               var1 = false;

               var var3: Boolean;
               try {
                  if (!Modifier.isPublic(var5.getModifiers())) {
                     break label92;
                  }

                  var3 = Modifier.isStatic(var5.getModifiers());
               } catch (java.lang.Throwable var6) {
                  break label36;
               }

               var1 = false;
               if (var3) {
                  var1 = true;
               }
            }

            if (var1) {
               var12 = var5;
            }
         }

         this._preHandler = var12;
         return var12;
      }
   }

   public override fun handleException(context: CoroutineContext, exception: Throwable) {
      var var7: Boolean;
      if (26 <= VERSION.SDK_INT && VERSION.SDK_INT < 28) {
         var7 = true;
      } else {
         var7 = false;
      }

      if (var7) {
         var var5: Method = this.preHandler();
         var var4: UncaughtExceptionHandler = null;
         var var6: Any;
         if (var5 != null) {
            var6 = var5.invoke(null);
         } else {
            var6 = null;
         }

         if (var6 is UncaughtExceptionHandler) {
            var4 = var6 as UncaughtExceptionHandler;
         }

         if (var4 != null) {
            var4.uncaughtException(Thread.currentThread(), var2);
         }
      }
   }
}
