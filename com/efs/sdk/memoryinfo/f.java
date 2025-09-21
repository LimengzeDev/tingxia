package com.efs.sdk.memoryinfo;

import android.os.Process;
import android.os.Build.VERSION;
import android.os.Debug.MemoryInfo;
import android.text.TextUtils;
import android.util.Log;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

final class f {
   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static long a() {
      long var5 = -1L;
      boolean var111 = false /* VF: Semaphore variable */;

      BufferedReader var7;
      label813: {
         long var3;
         label805: {
            try {
               var111 = true;
               StringBuilder var9 = new StringBuilder("/proc/");
               var9.append(Process.myPid());
               var9.append("/status");
               File var10 = new File(var9.toString());
               FileReader var8 = new FileReader(var10);
               var7 = new BufferedReader(var8);
               var111 = false;
            } finally {
               if (var111) {
                  var7 = null;
                  var3 = var5;
                  break label805;
               }
            }

            int var1;
            String[] var124;
            label787: {
               label786: {
                  try {
                     var123 = new StringBuilder();
                  } catch (Throwable var120) {
                     boolean var10001 = false;
                     break label786;
                  }

                  label784:
                  while (true) {
                     String var126;
                     try {
                        var126 = var7.readLine();
                     } catch (Throwable var118) {
                        boolean var131 = false;
                        break;
                     }

                     if (var126 == null) {
                        int var2;
                        try {
                           var124 = var123.toString().trim().split("\n");
                           var1 = var124.length;
                           var2 = var124.length;
                        } catch (Throwable var117) {
                           boolean var133 = false;
                           break;
                        }

                        for (int var0 = 0; var0 < var2; var0++) {
                           var126 = var124[var0];

                           try {
                              if (var126.startsWith("VmSize")) {
                                 Matcher var128 = Pattern.compile("\\d+").matcher(var126);
                                 if (var128.find()) {
                                    var3 = Long.parseLong(var128.group());
                                    break label787;
                                 }
                              }
                           } catch (Throwable var116) {
                              boolean var134 = false;
                              break label784;
                           }
                        }

                        var3 = -1L;
                        break label787;
                     }

                     try {
                        var123.append(var126);
                        var123.append('\n');
                     } catch (Throwable var119) {
                        boolean var132 = false;
                        break;
                     }
                  }
               }

               var3 = var5;
               break label805;
            }

            var5 = var3;
            if (var3 != -1L) {
               break label813;
            }

            var5 = var3;
            if (var1 <= 12) {
               break label813;
            }

            try {
               var125 = Pattern.compile("\\d+").matcher(var124[12]);
            } catch (Throwable var115) {
               boolean var135 = false;
               break label805;
            }

            var5 = var3;

            label752:
            try {
               if (var125.find()) {
                  var5 = Long.parseLong(var125.group());
               }
               break label813;
            } catch (Throwable var114) {
               boolean var136 = false;
               break label752;
            }
         }

         if (var7 != null) {
            try {
               var7.close();
            } finally {
               return var3;
            }
         }

         return var3;
      }

      try {
         var7.close();
      } finally {
         return var5;
      }

      return var5;
   }

   public static long a(MemoryInfo var0) {
      if (VERSION.SDK_INT >= 23) {
         String var4 = var0.getMemoryStat("summary.graphics");

         try {
            if (!TextUtils.isEmpty(var4)) {
               return Long.parseLong(var4);
            }
         } catch (Exception var3) {
         }
      }

      return 0L;
   }

   public static void a(String var0, Throwable var1) {
      if (a.DEBUG) {
         Log.e("MemoryCollect", var0, var1);
      }
   }
}
