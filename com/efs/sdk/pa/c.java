package com.efs.sdk.pa;

import android.text.TextUtils;
import android.util.Log;
import com.efs.sdk.base.protocol.file.EfsTextFile;
import com.efs.sdk.base.protocol.file.section.TextSection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map.Entry;

public final class c {
   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static void a(PAFactory var0, String var1, String var2) {
      Class<c> var3 = c.class;
      synchronized (var3){} // $VF: monitorenter 

      label347: {
         Throwable var10000;
         label351: {
            EfsTextFile var4;
            HashMap var5;
            try {
               var4 = new EfsTextFile(var1);
               var64 = var4.createAndAddKVSection("custom_info");
               var64.put("bserial", var0.getSerial());
               var64.put("bsver", var0.getSver());
               var5 = var0.getExtend();
            } catch (Throwable var62) {
               var10000 = var62;
               boolean var10001 = false;
               break label351;
            }

            label342:
            if (var5 != null) {
               Iterator var6;
               try {
                  if (var5.isEmpty()) {
                     break label342;
                  }

                  var6 = var5.entrySet().iterator();
               } catch (Throwable var61) {
                  var10000 = var61;
                  boolean var68 = false;
                  break label351;
               }

               while (true) {
                  try {
                     if (!var6.hasNext()) {
                        break;
                     }

                     Entry var67 = (Entry)var6.next();
                     var64.put((String)var67.getKey(), var67.getValue());
                  } catch (Throwable var60) {
                     var10000 = var60;
                     boolean var69 = false;
                     break label351;
                  }
               }
            }

            try {
               var64.put("crver", "2.1.155.umeng");
               if (!TextUtils.isEmpty(var2)) {
                  TextSection var65 = var4.createAndAddTextSection("stack");
                  var65.setBody(var2);
                  var65.setSep("linebreak");
               }
            } catch (Throwable var59) {
               var10000 = var59;
               boolean var70 = false;
               break label351;
            }

            try {
               var66 = var0.getReporter();
            } catch (Throwable var58) {
               var10000 = var58;
               boolean var71 = false;
               break label351;
            }

            if (var66 != null) {
               try {
                  var66.send(var4);
               } catch (Throwable var57) {
                  var10000 = var57;
                  boolean var72 = false;
                  break label351;
               }
            }

            label320:
            try {
               var0.getConfigManager().increaseUploadSmoothLogCnt();
               Log.d("fred_xx", "reportPaWpkStats: stack: ".concat(String.valueOf(var2)));
               break label347;
            } catch (Throwable var56) {
               var10000 = var56;
               boolean var73 = false;
               break label320;
            }
         }

         Throwable var63 = var10000;
         // $VF: monitorexit
         throw var63;
      }

      // $VF: monitorexit
   }
}
