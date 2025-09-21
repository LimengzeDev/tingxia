package com.just.agentweb;

import android.os.Build.VERSION;
import android.webkit.JavascriptInterface;
import java.lang.reflect.Method;

public abstract class JsBaseInterfaceHolder implements JsInterfaceHolder {
   private AgentWeb.SecurityType mSecurityType;
   private WebCreator mWebCreator;

   protected JsBaseInterfaceHolder(WebCreator var1, AgentWeb.SecurityType var2) {
      this.mSecurityType = var2;
      this.mWebCreator = var1;
   }

   @Override
   public boolean checkObject(Object var1) {
      if (VERSION.SDK_INT < 17) {
         return true;
      } else if (this.mWebCreator.getWebViewType() == 2) {
         return true;
      } else {
         Method[] var8 = var1.getClass().getMethods();
         int var4 = var8.length;
         int var2 = 0;
         boolean var6 = false;

         boolean var7;
         while (true) {
            var7 = var6;
            if (var2 >= var4) {
               break;
            }

            var1 = var8[var2].getAnnotations();
            int var5 = var1.length;
            int var3 = 0;

            while (true) {
               var7 = var6;
               if (var3 >= var5) {
                  break;
               }

               if (var1[var3] instanceof JavascriptInterface) {
                  var7 = true;
                  break;
               }

               var3++;
            }

            if (var7) {
               break;
            }

            var2++;
            var6 = var7;
         }

         return var7;
      }
   }

   protected boolean checkSecurity() {
      boolean var1;
      if (this.mSecurityType == AgentWeb.SecurityType.STRICT_CHECK && this.mWebCreator.getWebViewType() != 2 && VERSION.SDK_INT <= 17) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }
}
