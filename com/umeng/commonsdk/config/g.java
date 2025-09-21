package com.umeng.commonsdk.config;

import com.umeng.commonsdk.debug.UMRTLog;

public class g implements e {
   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public void a(String var1, Object var2, String[] var3) {
      if (var1 != null && var1.length() > 0) {
         boolean var18 = false /* VF: Semaphore variable */;

         long var6;
         try {
            var18 = true;
            var6 = Long.parseLong(var1);
            var18 = false;
         } finally {
            if (var18) {
               UMRTLog.e("Config", "--->>> SensitiveFieldHandler: handleConfigItem: parseLong exception.");
               return;
            }
         }

         if (var6 == -1L) {
            UMRTLog.e("Config", "--->>> SensitiveFieldHandler: handleConfigItem: invalid config value.");
         } else {
            StringBuilder var8 = new StringBuilder();
            var8.append("--->>> CollectFieldJudgment: handleConfigItem: item : ");
            var8.append(var1);
            UMRTLog.i("Config", var8.toString());
            if (var2 != null && var2 instanceof b) {
               int var4 = 0;

               while (true) {
                  try {
                     if (var4 >= var3.length) {
                        break;
                     }
                  } catch (Throwable var20) {
                     boolean var10001 = false;
                     break;
                  }

                  var1 = var3[var4];

                  try {
                     if (d.a(var1)) {
                        boolean var5 = a.a(var6, var4);
                        ((b)var2).a(var1, var5);
                     }
                  } catch (Throwable var19) {
                     boolean var25 = false;
                     break;
                  }

                  var4++;
               }
            }
         }
      }
   }
}
