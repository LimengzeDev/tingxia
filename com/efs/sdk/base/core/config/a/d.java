package com.efs.sdk.base.core.config.a;

import com.efs.sdk.base.core.util.Log;
import java.text.SimpleDateFormat;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

public final class d {
   private static final SimpleDateFormat a = new SimpleDateFormat("yyyy/MM/dd HH:mm:ss", Locale.CHINA);

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static void a(Map<String, String> var0, JSONArray var1) {
      int var2 = 0;

      Throwable var10000;
      while (true) {
         JSONObject var3;
         try {
            if (var2 >= var1.length()) {
               return;
            }

            var3 = (JSONObject)var1.get(var2);
         } catch (Throwable var49) {
            var10000 = var49;
            boolean var10001 = false;
            break;
         }

         label268:
         if (var3 != null) {
            String var4;
            Object var5;
            try {
               if (var3.length() < 2) {
                  break label268;
               }

               var4 = var3.optString("opt");
               var5 = var3.opt("set");
            } catch (Throwable var48) {
               var10000 = var48;
               boolean var55 = false;
               break;
            }

            if (var4 != null && var5 != null) {
               String var6;
               String var7;
               try {
                  var7 = var3.optString("lt", null);
                  var6 = var3.optString("net", null);
               } catch (Throwable var47) {
                  var10000 = var47;
                  boolean var56 = false;
                  break;
               }

               String var51 = var4;
               if (var7 != null) {
                  try {
                     StringBuilder var52 = new StringBuilder();
                     var52.append(var4);
                     var52.append("_");
                     var52.append(var7);
                     var51 = var52.toString();
                  } catch (Throwable var46) {
                     var10000 = var46;
                     boolean var57 = false;
                     break;
                  }
               }

               var4 = var51;
               if (var6 != null) {
                  try {
                     StringBuilder var54 = new StringBuilder();
                     var54.append(var51);
                     var54.append("_");
                     var54.append(var6);
                     var4 = var54.toString();
                  } catch (Throwable var45) {
                     var10000 = var45;
                     boolean var58 = false;
                     break;
                  }
               }

               try {
                  var0.put(var4, String.valueOf(var5));
               } catch (Throwable var44) {
                  var10000 = var44;
                  boolean var59 = false;
                  break;
               }
            }
         }

         var2++;
      }

      Throwable var50 = var10000;
      Log.e("efs.config", "updateConfigCond error", var50);
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static boolean a(String var0, b var1) {
      Throwable var10000;
      label715: {
         int var3;
         HashMap var4;
         JSONObject var5;
         try {
            var4 = new HashMap();
            JSONObject var6 = new JSONObject(var0);
            var5 = var6.optJSONObject("config");
            var3 = var6.getInt("cver");
         } catch (Throwable var118) {
            var10000 = var118;
            boolean var10001 = false;
            break label715;
         }

         label709:
         if (var5 != null) {
            JSONObject var8;
            try {
               if (var5.length() <= 0) {
                  break label709;
               }

               var8 = var5.optJSONObject("common");
            } catch (Throwable var117) {
               var10000 = var117;
               boolean var125 = false;
               break label715;
            }

            label701:
            if (var8 != null) {
               Iterator var121;
               try {
                  if (var8.length() <= 0) {
                     break label701;
                  }

                  var121 = var8.keys();
               } catch (Throwable var116) {
                  var10000 = var116;
                  boolean var126 = false;
                  break label715;
               }

               while (true) {
                  try {
                     if (!var121.hasNext()) {
                        break;
                     }

                     String var7 = (String)var121.next();
                     var4.put(var7, var8.optString(var7, ""));
                  } catch (Throwable var115) {
                     var10000 = var115;
                     boolean var127 = false;
                     break label715;
                  }
               }
            }

            try {
               var120 = var5.optJSONArray("app_configs");
            } catch (Throwable var111) {
               var10000 = var111;
               boolean var128 = false;
               break label715;
            }

            label689:
            if (var120 != null) {
               try {
                  if (var120.length() <= 0) {
                     break label689;
                  }
               } catch (Throwable var114) {
                  var10000 = var114;
                  boolean var129 = false;
                  break label715;
               }

               int var2 = 0;

               while (true) {
                  JSONObject var123;
                  try {
                     if (var2 >= var120.length()) {
                        break;
                     }

                     var123 = (JSONObject)var120.get(var2);
                  } catch (Throwable var113) {
                     var10000 = var113;
                     boolean var130 = false;
                     break label715;
                  }

                  label676:
                  if (var123 != null) {
                     JSONArray var122;
                     try {
                        if (var123.length() != 2) {
                           break label676;
                        }

                        var122 = var123.optJSONArray("conditions");
                        var124 = var123.optJSONArray("actions");
                     } catch (Throwable var112) {
                        var10000 = var112;
                        boolean var131 = false;
                        break label715;
                     }

                     if (var122 != null && var124 != null) {
                        try {
                           if (var124.length() > 0) {
                              a(var4, var124);
                           }
                        } catch (Throwable var110) {
                           var10000 = var110;
                           boolean var132 = false;
                           break label715;
                        }
                     }
                  }

                  var2++;
               }
            }
         }

         label664:
         try {
            var1.a(var4);
            var1.a = var3;
            return true;
         } catch (Throwable var109) {
            var10000 = var109;
            boolean var133 = false;
            break label664;
         }
      }

      Throwable var119 = var10000;
      Log.e("efs.config", "parseConfig error, data is ".concat(String.valueOf(var0)), var119);
      return false;
   }
}
