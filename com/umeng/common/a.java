package com.umeng.common;

import android.content.Context;
import android.text.TextUtils;
import android.util.Base64;
import com.umeng.commonsdk.debug.UMRTLog;
import com.umeng.commonsdk.statistics.common.DataHelper;
import com.umeng.commonsdk.utils.UMUtils;

public class a {
   private static String a;
   private static final String b = "umeng+";
   private static final String c = "ek__id";
   private static final String d = "ek_key";
   private static String e;
   private static final String f = "umeng_subprocess_info";
   private static String g;
   private static a h;

   private a() {
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static a a() {
      if (h == null) {
         Class<a> var0 = a.class;
         synchronized (var0){} // $VF: monitorenter 

         Throwable var10000;
         label108: {
            try {
               if (h == null) {
                  a var1 = new a();
                  h = var1;
               }
            } catch (Throwable var13) {
               var10000 = var13;
               boolean var10001 = false;
               break label108;
            }

            label105:
            try {
               // $VF: monitorexit
               return h;
            } catch (Throwable var12) {
               var10000 = var12;
               boolean var15 = false;
               break label105;
            }
         }

         while (true) {
            Throwable var14 = var10000;

            try {
               // $VF: monitorexit
               throw var14;
            } catch (Throwable var11) {
               var10000 = var11;
               boolean var16 = false;
               continue;
            }
         }
      } else {
         return h;
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private String c(String var1) {
      String var5 = "";

      String var6;
      try {
         var6 = var1.substring(1, 9);
      } catch (Throwable var348) {
         boolean var10001 = false;
         return var5;
      }

      try {
         var349 = new StringBuilder;
      } catch (Throwable var347) {
         boolean var354 = false;
         return var5;
      }

      try {
         var349./* $VF: Unable to resugar constructor */<init>();
      } catch (Throwable var346) {
         boolean var355 = false;
         return var5;
      }

      int var3 = 0;

      while (true) {
         try {
            if (var3 >= var6.length()) {
               break;
            }
         } catch (Throwable var343) {
            boolean var356 = false;
            return var5;
         }

         char var2;
         try {
            var2 = var6.charAt(var3);
         } catch (Throwable var342) {
            boolean var357 = false;
            return var5;
         }

         label1788: {
            label1789: {
               try {
                  if (!Character.isDigit(var2)) {
                     break label1789;
                  }
               } catch (Throwable var345) {
                  boolean var358 = false;
                  return var5;
               }

               label1790: {
                  try {
                     if (Integer.parseInt(Character.toString(var2)) != 0) {
                        break label1790;
                     }
                  } catch (Throwable var344) {
                     boolean var359 = false;
                     return var5;
                  }

                  try {
                     var349.append(0);
                     break label1788;
                  } catch (Throwable var341) {
                     boolean var360 = false;
                     return var5;
                  }
               }

               try {
                  var349.append(10 - Integer.parseInt(Character.toString(var2)));
                  break label1788;
               } catch (Throwable var340) {
                  boolean var361 = false;
                  return var5;
               }
            }

            try {
               var349.append(var2);
            } catch (Throwable var339) {
               boolean var362 = false;
               return var5;
            }
         }

         var3++;
      }

      try {
         var1 = var349.toString();
      } catch (Throwable var338) {
         boolean var363 = false;
         return var5;
      }

      try {
         var353 = new StringBuilder;
      } catch (Throwable var337) {
         boolean var364 = false;
         return var1;
      }

      try {
         var353./* $VF: Unable to resugar constructor */<init>();
      } catch (Throwable var336) {
         boolean var365 = false;
         return var1;
      }

      try {
         var353.append(var1);
      } catch (Throwable var335) {
         boolean var366 = false;
         return var1;
      }

      try {
         var352 = new StringBuilder;
      } catch (Throwable var334) {
         boolean var367 = false;
         return var1;
      }

      try {
         var352./* $VF: Unable to resugar constructor */<init>(var1);
      } catch (Throwable var333) {
         boolean var368 = false;
         return var1;
      }

      try {
         var353.append(var352.reverse().toString());
      } catch (Throwable var332) {
         boolean var369 = false;
         return var1;
      }

      try {
         var1 = var353.toString();
      } catch (Throwable var331) {
         boolean var370 = false;
         return var1;
      }

      return var1;
   }

   public String a(String var1) {
      try {
         if (!TextUtils.isEmpty(a)) {
            var1 = Base64.encodeToString(DataHelper.encrypt(var1.getBytes(), a.getBytes()), 0);
         }
      } catch (Exception var2) {
         var1 = null;
      }

      return var1;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void a(Context var1) {
      boolean var2;
      String var3;
      try {
         if (!TextUtils.isEmpty(a)) {
            return;
         }

         var3 = UMUtils.getMultiProcessSP(var1, "ek__id");
         var2 = TextUtils.isEmpty(var3);
      } catch (Throwable var33) {
         boolean var10001 = false;
         return;
      }

      if (!var2) {
         try {
            e = this.c(var3);
            StringBuilder var37 = new StringBuilder();
            var37.append("--->>>> primaryKey: ");
            var37.append(e);
            UMRTLog.e("MobclickRT", var37.toString());
         } catch (Throwable var32) {
            boolean var38 = false;
            return;
         }
      }

      try {
         var34 = var1.getApplicationContext().getSharedPreferences("umeng_subprocess_info", 0);
      } catch (Throwable var31) {
         boolean var39 = false;
         return;
      }

      if (var34 != null) {
         try {
            g = var34.getString("ek__id", null);
            StringBuilder var35 = new StringBuilder();
            var35.append("--->>> 子进程备份秘钥：主进程key: ");
            var35.append(g);
            UMRTLog.e("MobclickRT", var35.toString());
         } catch (Throwable var30) {
            boolean var40 = false;
            return;
         }
      }

      try {
         a = this.c(UMUtils.genId());
         StringBuilder var36 = new StringBuilder();
         var36.append("--->>>> 正式秘钥：key: ");
         var36.append(a);
         UMRTLog.e("MobclickRT", var36.toString());
      } catch (Throwable var29) {
         boolean var41 = false;
         return;
      }
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public String b(String var1) {
      String var2 = null;
      Object var3 = null;

      String var23;
      try {
         if (TextUtils.isEmpty(a)) {
            return var1;
         }

         var23 = new String(DataHelper.decrypt(Base64.decode(var1.getBytes(), 0), a.getBytes()));
      } catch (Exception var20) {
         UMRTLog.e("MobclickRT", "--->>> 子进程事件数据解密失败!");
         if (!TextUtils.isEmpty(e)) {
            UMRTLog.e("MobclickRT", "--->>> 子进程事件数据解密失败，换老秘钥重试");

            label111: {
               try {
                  byte[] var4 = Base64.decode(var1.getBytes(), 0);
                  var2 = new String(DataHelper.decrypt(var4, e.getBytes()));
               } catch (Exception var19) {
                  var2 = (String)var3;
                  break label111;
               }

               try {
                  UMRTLog.e("MobclickRT", "--->>> 子进程事件数据解密失败，换老秘钥重试成功。");
                  return var2;
               } catch (Exception var18) {
               }
            }

            UMRTLog.e("MobclickRT", "--->>> 子进程事件数据解密失败，换老秘钥重试失败。换子进程备份key重试。");
            boolean var15 = false /* VF: Semaphore variable */;

            try {
               var15 = true;
               var3 = Base64.decode(var1.getBytes(), 0);
               var1 = new String(DataHelper.decrypt((byte[])var3, g.getBytes()));
               var15 = false;
            } finally {
               if (var15) {
                  UMRTLog.e("MobclickRT", "--->>> 子进程事件数据解密失败，子进程备份key重试失败。");
                  return var2;
               }
            }

            try {
               UMRTLog.e("MobclickRT", "--->>> 子进程事件数据解密失败，子进程备份key重试成功。");
            } finally {
               ;
            }

            var2 = var1;
         }

         return var2;
      }

      return var23;
   }
}
