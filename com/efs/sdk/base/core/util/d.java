package com.efs.sdk.base.core.util;

import android.os.Process;
import android.text.TextUtils;
import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

public final class d {
   private static String a;
   private static List<Integer> b;
   private static long c;

   public static int a() {
      return Process.myPid();
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static String a(int var0) {
      Object var3 = null;

      BufferedReader var1;
      try {
         StringBuilder var4 = new StringBuilder("/proc/");
         var4.append(var0);
         var4.append("/cmdline");
         FileInputStream var2 = new FileInputStream(var4.toString());
         InputStreamReader var5 = new InputStreamReader(var2);
         var1 = new BufferedReader(var5);
      } finally {
         ;
      }

      String var94;
      label468: {
         Throwable var10000;
         label453: {
            try {
               var92 = new StringBuilder();
            } catch (Throwable var89) {
               var10000 = var89;
               boolean var10001 = false;
               break label453;
            }

            while (true) {
               try {
                  var0 = var1.read();
               } catch (Throwable var87) {
                  var10000 = var87;
                  boolean var95 = false;
                  break;
               }

               if (var0 <= 0) {
                  try {
                     var92.trimToSize();
                     var94 = var92.toString();
                     break label468;
                  } catch (Throwable var86) {
                     var10000 = var86;
                     boolean var97 = false;
                     break;
                  }
               }

               try {
                  var92.append((char)var0);
               } catch (Throwable var88) {
                  var10000 = var88;
                  boolean var96 = false;
                  break;
               }
            }
         }

         Throwable var93 = var10000;

         try {
            Log.e("efs.base", "get process name error", var93);
         } finally {
            if (var1 != null) {
               label430:
               try {
                  var1.close();
               } catch (Throwable var83) {
                  var83.printStackTrace();
                  break label430;
               }
            }
         }

         return "";
      }

      try {
         var1.close();
      } catch (Throwable var85) {
         var85.printStackTrace();
         return var94;
      }

      return var94;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static boolean a(String var0) {
      Throwable var10000;
      label581: {
         int var3;
         try {
            var3 = Integer.parseInt(var0);
            var115 = b;
         } catch (Throwable var114) {
            var10000 = var114;
            boolean var10001 = false;
            break label581;
         }

         boolean var1;
         boolean var2 = false;
         var1 = var2;
         label575:
         if (var115 != null) {
            label582: {
               try {
                  if (var115.isEmpty()) {
                     break label582;
                  }
               } catch (Throwable var113) {
                  var10000 = var113;
                  boolean var119 = false;
                  break label581;
               }

               var1 = var2;

               label566: {
                  try {
                     if (c <= 0L) {
                        break label575;
                     }

                     if (System.currentTimeMillis() - c > 600000L) {
                        break label566;
                     }
                  } catch (Throwable var112) {
                     var10000 = var112;
                     boolean var120 = false;
                     break label581;
                  }

                  var1 = true;
                  break label575;
               }

               var1 = var2;
               break label575;
            }

            var1 = var2;
         }

         if (!var1) {
            try {
               var116 = b;
            } catch (Throwable var110) {
               var10000 = var110;
               boolean var121 = false;
               break label581;
            }

            if (var116 != null) {
               try {
                  var116.clear();
               } catch (Throwable var109) {
                  var10000 = var109;
                  boolean var122 = false;
                  break label581;
               }
            } else {
               try {
                  ArrayList var117 = new ArrayList();
                  b = var117;
               } catch (Throwable var108) {
                  var10000 = var108;
                  boolean var123 = false;
                  break label581;
               }
            }

            try {
               if (!TextUtils.isEmpty(a(Process.myPid()))) {
                  b.add(Process.myPid());
               }
            } catch (Throwable var107) {
               var10000 = var107;
               boolean var124 = false;
               break label581;
            }

            try {
               if (!TextUtils.isEmpty(a(var3))) {
                  b.add(var3);
               }
            } catch (Throwable var111) {
               var10000 = var111;
               boolean var125 = false;
               break label581;
            }

            try {
               c = System.currentTimeMillis();
            } catch (Throwable var106) {
               var10000 = var106;
               boolean var126 = false;
               break label581;
            }
         }

         label540:
         try {
            return b.contains(var3);
         } catch (Throwable var105) {
            var10000 = var105;
            boolean var127 = false;
            break label540;
         }
      }

      Throwable var118 = var10000;
      Log.e("efs.base", "Process exist judge error", var118);
      return true;
   }

   public static String b() {
      String var1 = a;
      String var0 = var1;
      if (TextUtils.isEmpty(var1)) {
         var0 = a(Process.myPid());
         a = var0;
      }

      return var0;
   }
}
