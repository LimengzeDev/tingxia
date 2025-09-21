package com.drake.net.utils

import android.widget.Toast
import com.drake.net.NetConfig
import kotlin.jvm.functions.Function0

object TipUtils private constructor() {
   @JvmStatic
   public TipUtils INSTANCE = new TipUtils();

   private final var toast: Toast?


   @JvmStatic
   public fun toast(message: String?) {
      if (var0 != null) {
         SuspendKt.runMain((new Function0<Unit>(var0) {
            final java.lang.String $message;

            {
               super(0);
               this.$message = var1;
            }

            public final void invoke() {
               var var1: Toast = TipUtils.access$getToast$p();
               if (var1 != null) {
                  var1.cancel();
               }

               var var2: TipUtils = TipUtils.INSTANCE;
               TipUtils.access$setToast$p(Toast.makeText(NetConfig.INSTANCE.getApp(), this.$message, 0));
               var1 = TipUtils.access$getToast$p();
               if (var1 != null) {
                  var1.show();
               }
            }
         }) as Function0<Unit>);
      }
   }
}
