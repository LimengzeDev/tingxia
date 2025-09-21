package com.tencent.bugly.proguard;

import android.util.Pair;
import java.io.BufferedReader;
import java.io.Closeable;
import java.io.DataOutputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import org.json.JSONArray;
import org.json.JSONObject;

public final class ad {
   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static Pair<Integer, String> a(String var0, String var1, Map<String, String> var2) {
      Object var6 = null;
      int var3 = -1;
      boolean var491 = false /* VF: Semaphore variable */;

      label2428: {
         URL var5;
         label2421: {
            try {
               var491 = true;
               var5 = new URL(var0);
               var514 = (HttpURLConnection)var5.openConnection();
               var491 = false;
            } finally {
               if (var491) {
                  var515 = null;
                  var5 = null;
                  var514 = (HttpURLConnection)var6;
                  break label2421;
               }
            }

            int var4 = var3;

            label2409: {
               Throwable var10000;
               label2422: {
                  try {
                     var514.setRequestMethod("POST");
                  } catch (Throwable var512) {
                     var10000 = var512;
                     boolean var10001 = false;
                     break label2422;
                  }

                  var4 = var3;

                  try {
                     var514.setDoOutput(true);
                  } catch (Throwable var511) {
                     var10000 = var511;
                     boolean var530 = false;
                     break label2422;
                  }

                  var4 = var3;

                  try {
                     var514.setDoInput(true);
                  } catch (Throwable var510) {
                     var10000 = var510;
                     boolean var531 = false;
                     break label2422;
                  }

                  var4 = var3;

                  try {
                     var514.setUseCaches(false);
                  } catch (Throwable var509) {
                     var10000 = var509;
                     boolean var532 = false;
                     break label2422;
                  }

                  var4 = var3;

                  try {
                     var514.setRequestProperty("Content-Type", "application/x-www-form-urlencoded");
                  } catch (Throwable var508) {
                     var10000 = var508;
                     boolean var533 = false;
                     break label2422;
                  }

                  var4 = var3;

                  try {
                     a(var514, (Map<String, String>)var2);
                  } catch (Throwable var507) {
                     var10000 = var507;
                     boolean var534 = false;
                     break label2422;
                  }

                  var4 = var3;

                  try {
                     var514.setConnectTimeout(5000);
                  } catch (Throwable var506) {
                     var10000 = var506;
                     boolean var535 = false;
                     break label2422;
                  }

                  var4 = var3;

                  try {
                     var514.setReadTimeout(5000);
                  } catch (Throwable var505) {
                     var10000 = var505;
                     boolean var536 = false;
                     break label2422;
                  }

                  var4 = var3;

                  try {
                     var514.connect();
                  } catch (Throwable var504) {
                     var10000 = var504;
                     boolean var537 = false;
                     break label2422;
                  }

                  var4 = var3;

                  try {
                     var516 = var1.getBytes("UTF-8");
                  } catch (Throwable var503) {
                     var10000 = var503;
                     boolean var538 = false;
                     break label2422;
                  }

                  var4 = var3;

                  try {
                     var523 = new DataOutputStream;
                  } catch (Throwable var502) {
                     var10000 = var502;
                     boolean var539 = false;
                     break label2422;
                  }

                  var4 = var3;

                  try {
                     var523./* $VF: Unable to resugar constructor */<init>(var514.getOutputStream());
                  } catch (Throwable var501) {
                     var10000 = var501;
                     boolean var540 = false;
                     break label2422;
                  }

                  try {
                     var523.write(var516);
                     var523.flush();
                     var523.close();
                  } finally {
                     ;
                  }

                  var4 = var3;

                  try {
                     var3 = var514.getResponseCode();
                  } catch (Throwable var500) {
                     var10000 = var500;
                     boolean var541 = false;
                     break label2422;
                  }

                  if (var3 >= 400) {
                     var4 = var3;

                     label2352:
                     try {
                        var515 = var514.getErrorStream();
                     } catch (Throwable var498) {
                        var10000 = var498;
                        boolean var542 = false;
                        break label2352;
                     }
                  } else {
                     var4 = var3;

                     label2355:
                     try {
                        var515 = var514.getInputStream();
                     } catch (Throwable var499) {
                        var10000 = var499;
                        boolean var543 = false;
                        break label2355;
                     }
                  }
                  break label2409;
               }

               var2 = var10000;
               var5 = null;
               var515 = null;
               var3 = var4;
               break label2421;
            }

            Throwable var529;
            label2347: {
               try {
                  InputStreamReader var524 = new InputStreamReader(var515, "UTF-8");
                  var518 = new BufferedReader(var524);
                  var525 = new StringBuilder();
               } catch (Throwable var497) {
                  var529 = var497;
                  boolean var544 = false;
                  break label2347;
               }

               while (true) {
                  try {
                     var6 = var518.readLine();
                  } catch (Throwable var495) {
                     var529 = var495;
                     boolean var545 = false;
                     break;
                  }

                  if (var6 == null) {
                     try {
                        var518.close();
                        var520 = var525.toString();
                        break label2428;
                     } catch (Throwable var494) {
                        var529 = var494;
                        boolean var547 = false;
                        break;
                     }
                  }

                  try {
                     var525.append((String)var6);
                     var525.append("\r\n");
                  } catch (Throwable var496) {
                     var529 = var496;
                     boolean var546 = false;
                     break;
                  }
               }
            }

            var2 = var529;
            var5 = null;
         }

         try {
            al.b((Throwable)var2);
            var519 = var2.getMessage();
         } finally {
            a(var5);
            a(var515);
            if (var514 != null) {
               var514.disconnect();
            }
         }

         return new Pair(var3, var519);
      }

      a(null);
      a(var515);
      int var521 = var3;
      var1 = var520;
      if (var514 != null) {
         var514.disconnect();
         var521 = var3;
         var1 = var520;
      }

      return new Pair(var521, var1);
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static Pair<Integer, String> a(List<String> var0) {
      Throwable var10000;
      label85: {
         JSONObject var1;
         JSONArray var2;
         HashMap var3;
         try {
            var3 = new HashMap();
            var3.put("Atta-Type", "batch-report");
            var1 = new JSONObject();
            var1.put("attaid", "0d000062340").put("token", "2273782735").put("type", "batch").put("version", "v1.0.0");
            var2 = new JSONArray();
            var16 = var0.iterator();
         } catch (Throwable var14) {
            var10000 = var14;
            boolean var10001 = false;
            break label85;
         }

         while (true) {
            try {
               if (var16.hasNext()) {
                  var2.put((String)var16.next());
                  continue;
               }
            } catch (Throwable var15) {
               var10000 = var15;
               boolean var18 = false;
               break;
            }

            try {
               var1.put("datas", var2);
               return a("https://h.trace.qq.com/kv", var1.toString(), var3);
            } catch (Throwable var13) {
               var10000 = var13;
               boolean var19 = false;
               break;
            }
         }
      }

      Throwable var17 = var10000;
      al.b(var17);
      return new Pair(-1, var17.getMessage());
   }

   private static void a(Closeable var0) {
      if (var0 != null) {
         try {
            var0.close();
         } catch (Exception var1) {
            al.b(var1);
         }
      }
   }

   private static void a(HttpURLConnection var0, Map<String, String> var1) {
      if (var0 != null && var1 != null && !var1.isEmpty()) {
         for (Entry var2 : var1.entrySet()) {
            var0.setRequestProperty((String)var2.getKey(), (String)var2.getValue());
         }
      }
   }
}
