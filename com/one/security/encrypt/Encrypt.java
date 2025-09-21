package com.one.security.encrypt;

import com.one.security.Security;
import com.one.security.util.Logger;
import com.xieqing.yfoo.nativesecurity.SecurityJNI;

public class Encrypt {
   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private String encryptOrDecrypt(String var1, boolean var2) {
      Throwable var10000;
      synchronized (this){} // $VF: monitorenter 
      label43:
      if (var2) {
         try {
            var1 = SecurityJNI.nativeEncrypt(var1);
         } catch (Throwable var7) {
            var10000 = var7;
            boolean var10001 = false;
            break label43;
         }

         // $VF: monitorexit
         return var1;
      } else {
         label42: {
            try {
               var1 = SecurityJNI.nativeDecrypt(var1);
            } catch (Throwable var8) {
               var10000 = var8;
               boolean var12 = false;
               break label42;
            }

            // $VF: monitorexit
            return var1;
         }
      }

      Throwable var10 = var10000;
      // $VF: monitorexit
      throw var10;
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public String decrypt(String var1) {
      try {
         StringBuilder var2 = new StringBuilder();
         var2.append("decrypt text ");
         var2.append(var1);
         Logger.e(var2.toString());
         if (Security.getInstance().isInit()) {
            return this.encryptOrDecrypt(var1, false);
         } else {
            Logger.e("nativeInit not init");
            return var1;
         }
      } catch (Throwable var4) {
         var4.printStackTrace();
         return var1;
      }
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public String encrypt(String var1) {
      try {
         StringBuilder var2 = new StringBuilder();
         var2.append("encrypt text ");
         var2.append(var1);
         Logger.e(var2.toString());
         if (Security.getInstance().isInit()) {
            return this.encryptOrDecrypt(var1, true);
         } else {
            Logger.e("nativeInit not init");
            return var1;
         }
      } catch (Throwable var4) {
         var4.printStackTrace();
         return var1;
      }
   }
}
