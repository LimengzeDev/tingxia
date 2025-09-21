package com.just.agentweb;

import android.content.Context;
import android.os.Build.VERSION;
import android.text.TextUtils;
import android.webkit.WebView;
import java.io.File;
import java.io.RandomAccessFile;
import java.nio.channels.FileLock;
import java.util.HashSet;
import java.util.Iterator;

public class AgentWebCompat {
   private static void createFile(File var0, boolean var1) {
      if (var1) {
         try {
            if (!var0.exists()) {
               var0.createNewFile();
            }
         } catch (Exception var2) {
            var2.printStackTrace();
         }
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   public static void setDataDirectorySuffix(Context var0) {
      if (VERSION.SDK_INT >= 28) {
         Exception var10000;
         label81: {
            boolean var1;
            String var3;
            HashSet var4;
            String var5;
            try {
               var4 = new HashSet();
               var5 = var0.getDataDir().getAbsolutePath();
               var3 = ProcessUtils.getCurrentProcessName(var0);
               var1 = TextUtils.equals(var0.getPackageName(), var3);
            } catch (Exception var13) {
               var10000 = var13;
               boolean var10001 = false;
               break label81;
            }

            label82: {
               StringBuilder var16;
               if (!var1) {
                  String var2 = var3;

                  try {
                     if (TextUtils.isEmpty(var3)) {
                        var2 = var0.getPackageName();
                     }
                  } catch (Exception var10) {
                     var10000 = var10;
                     boolean var28 = false;
                     break label81;
                  }

                  try {
                     WebView.setDataDirectorySuffix(var2);
                     StringBuilder var14 = new StringBuilder();
                     var14.append("_");
                     var14.append(var2);
                     var2 = var14.toString();
                     StringBuilder var15 = new StringBuilder();
                     var15.append(var5);
                     var15.append("/app_webview");
                     var15.append(var2);
                     var15.append("/webview_data.lock");
                     var4.add(var15.toString());
                     if (!RomUtils.isHuawei()) {
                        break label82;
                     }

                     var16 = new StringBuilder();
                     var16.append(var5);
                     var16.append("/app_hws_webview");
                     var16.append(var2);
                     var16.append("/webview_data.lock");
                  } catch (Exception var12) {
                     var10000 = var12;
                     boolean var29 = false;
                     break label81;
                  }
               } else {
                  try {
                     StringBuilder var17 = new StringBuilder();
                     var17.append("_");
                     var17.append(var3);
                     String var25 = var17.toString();
                     StringBuilder var18 = new StringBuilder();
                     var18.append(var5);
                     var18.append("/app_webview");
                     var18.append("/webview_data.lock");
                     var4.add(var18.toString());
                     StringBuilder var19 = new StringBuilder();
                     var19.append(var5);
                     var19.append("/app_webview");
                     var19.append(var25);
                     var19.append("/webview_data.lock");
                     var4.add(var19.toString());
                     if (!RomUtils.isHuawei()) {
                        break label82;
                     }

                     StringBuilder var20 = new StringBuilder();
                     var20.append(var5);
                     var20.append("/app_hws_webview");
                     var20.append("/webview_data.lock");
                     var4.add(var20.toString());
                     var16 = new StringBuilder();
                     var16.append(var5);
                     var16.append("/app_hws_webview");
                     var16.append(var25);
                     var16.append("/webview_data.lock");
                  } catch (Exception var11) {
                     var10000 = var11;
                     boolean var30 = false;
                     break label81;
                  }
               }

               try {
                  var21 = var16.toString();
               } catch (Exception var9) {
                  var10000 = var9;
                  boolean var31 = false;
                  break label81;
               }

               try {
                  var4.add(var21);
               } catch (Exception var8) {
                  var10000 = var8;
                  boolean var32 = false;
                  break label81;
               }
            }

            Iterator var26;
            try {
               var26 = var4.iterator();
            } catch (Exception var7) {
               var10000 = var7;
               boolean var33 = false;
               break label81;
            }

            try {
               do {
                  if (!var26.hasNext()) {
                     return;
                  }

                  String var23 = (String)var26.next();
                  var27 = new File(var23);
               } while (!var27.exists());

               tryLockOrRecreateFile(var27);
               return;
            } catch (Exception var6) {
               var10000 = var6;
               boolean var34 = false;
            }
         }

         Exception var22 = var10000;
         var22.printStackTrace();
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   private static void tryLockOrRecreateFile(File var0) {
      Exception var10000;
      label31: {
         FileLock var6;
         try {
            RandomAccessFile var2 = new RandomAccessFile(var0, "rw");
            var6 = var2.getChannel().tryLock();
         } catch (Exception var5) {
            var10000 = var5;
            boolean var10001 = false;
            break label31;
         }

         if (var6 != null) {
            try {
               var6.close();
               return;
            } catch (Exception var3) {
               var10000 = var3;
               boolean var8 = false;
            }
         } else {
            try {
               createFile(var0, var0.delete());
               return;
            } catch (Exception var4) {
               var10000 = var4;
               boolean var9 = false;
            }
         }
      }

      Exception var7 = var10000;
      var7.printStackTrace();
      boolean var1 = false;
      if (var0.exists()) {
         var1 = var0.delete();
      }

      createFile(var0, var1);
   }
}
