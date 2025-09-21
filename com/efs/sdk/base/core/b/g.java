package com.efs.sdk.base.core.b;

import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.util.Base64;
import com.efs.sdk.base.core.controller.ControllerCenter;
import com.efs.sdk.base.core.util.Log;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public final class g extends Handler implements e {
   private final ConcurrentHashMap<String, g.a> a = new ConcurrentHashMap<>();
   private com.efs.sdk.base.core.e.a.d b = new com.efs.sdk.base.core.e.a.d();
   private com.efs.sdk.base.core.e.a.c c = new com.efs.sdk.base.core.e.a.c();

   g() {
      super(com.efs.sdk.base.core.util.a.a.a.getLooper());
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private boolean a(com.efs.sdk.base.core.d.b var1, File var2) {
      StringBuilder var6 = new StringBuilder();
      Object var3 = null;

      FileReader var4;
      try {
         var4 = new FileReader(var2);
      } finally {
         ;
      }

      BufferedReader var5;
      try {
         var5 = new BufferedReader(var4);
      } finally {
         ;
      }

      label320: {
         Throwable var10000;
         label315: {
            try {
               var3 = var5.readLine();
            } catch (Throwable var61) {
               var10000 = var61;
               boolean var10001 = false;
               break label315;
            }

            while (true) {
               if (var3 == null) {
                  try {
                     var1.a(var6.toString().getBytes());
                     var1.c();
                     this.c.a(var1);
                     var1.d = var2;
                     break label320;
                  } catch (Throwable var59) {
                     var10000 = var59;
                     boolean var68 = false;
                     break;
                  }
               }

               try {
                  var3 = com.efs.sdk.base.core.util.c.b.b(var3.getBytes());
                  if (!TextUtils.isEmpty((CharSequence)var3)) {
                     var6.append((String)var3);
                     var6.append("\n");
                  }
               } catch (Throwable var62) {
                  var10000 = var62;
                  boolean var66 = false;
                  break;
               }

               try {
                  var3 = var5.readLine();
               } catch (Throwable var60) {
                  var10000 = var60;
                  boolean var67 = false;
                  break;
               }
            }
         }

         Throwable var63 = var10000;

         try {
            Log.e("efs.cache", "local decode error", var63);
         } finally {
            com.efs.sdk.base.core.util.b.a(var5);
            com.efs.sdk.base.core.util.b.a(var4);
         }

         return false;
      }

      com.efs.sdk.base.core.util.b.a(var5);
      com.efs.sdk.base.core.util.b.a(var4);
      return true;
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static long b(String var0) {
      Map var3 = com.efs.sdk.base.core.config.a.c.a().c();
      var0 = "record_accumulation_time_".concat(String.valueOf(var0));
      if (!var3.containsKey(var0)) {
         return 60000L;
      } else {
         var0 = (String)var3.get(var0);
         if (TextUtils.isEmpty(var0)) {
            return 60000L;
         } else {
            try {
               return Math.max(Long.parseLong(var0) * 1000L, 1000L);
            } catch (Throwable var5) {
               Log.e("efs.cache", "get cache interval error", var5);
               return 60000L;
            }
         }
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private g.a b(com.efs.sdk.base.core.d.b var1) {
      if (this.a.containsKey(var1.a.a)) {
         return this.a.get(var1.a.a);
      } else {
         String var2 = com.efs.sdk.base.core.util.b.a(var1);
         File var3 = new File(
            com.efs.sdk.base.core.util.a.e(ControllerCenter.getGlobalEnvStruct().mAppContext, ControllerCenter.getGlobalEnvStruct().getAppid()), var2
         );

         try {
            var25 = new g.a(var3);
         } finally {
            ;
         }

         label157: {
            Throwable var10000;
            label150: {
               g.a var4;
               try {
                  var4 = this.a.putIfAbsent(var1.a.a, var25);
               } catch (Throwable var24) {
                  var10000 = var24;
                  boolean var10001 = false;
                  break label150;
               }

               if (var4 != null) {
                  label143:
                  try {
                     com.efs.sdk.base.core.util.b.a(var25);
                     com.efs.sdk.base.core.util.b.b(var3);
                     return var4;
                  } catch (Throwable var22) {
                     var10000 = var22;
                     boolean var28 = false;
                     break label143;
                  }
               } else {
                  label146:
                  try {
                     Message var27 = Message.obtain();
                     var27.obj = var1.a.a;
                     var27.what = 1;
                     this.sendMessageDelayed(var27, b(var1.a.a));
                     break label157;
                  } catch (Throwable var23) {
                     var10000 = var23;
                     boolean var29 = false;
                     break label146;
                  }
               }
            }

            Throwable var26 = var10000;
            var26.printStackTrace();
         }

         if (!"wa".equalsIgnoreCase(var1.a.a)) {
            com.efs.sdk.base.core.f.f.a.a().c.b();
         }

         return var25;
      }
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private void c(String var1) {
      if (this.a.containsKey(var1)) {
         g.a var2 = this.a.get(var1);
         if (var2 != null) {
            try {
               var2.flush();
               com.efs.sdk.base.core.util.b.a(var2);
               this.a(var2.b);
            } catch (Throwable var8) {
               Throwable var9 = var8;

               try {
                  var9.printStackTrace();
                  return;
               } finally {
                  this.a.remove(var1);
                  if (!"wa".equalsIgnoreCase(var1)) {
                     com.efs.sdk.base.core.f.f.a.a().c.c();
                  }
               }
            }

            this.a.remove(var1);
            if (!"wa".equalsIgnoreCase(var1)) {
               com.efs.sdk.base.core.f.f.a.a().c.c();
            }
         }
      }
   }

   @Override
   public final void a(com.efs.sdk.base.core.d.b var1) {
      Message var2 = Message.obtain();
      var2.obj = var1;
      var2.what = 0;
      this.sendMessage(var2);
   }

   @Override
   public final void a(File var1) {
      com.efs.sdk.base.core.d.b var3 = com.efs.sdk.base.core.util.b.b(var1.getName());
      if (var3 == null) {
         com.efs.sdk.base.core.b.a.b.a();
         com.efs.sdk.base.core.b.a.b(var1);
      } else if (this.a(var3, var1) && var3.c != null && var3.c.length > 0) {
         String var2 = com.efs.sdk.base.core.util.b.a(var3);
         com.efs.sdk.base.core.util.b.a(
            new File(com.efs.sdk.base.core.util.a.f(ControllerCenter.getGlobalEnvStruct().mAppContext, ControllerCenter.getGlobalEnvStruct().getAppid()), var2),
            var3.c
         );
         com.efs.sdk.base.core.util.b.b(var1);
      } else {
         com.efs.sdk.base.core.b.a.b.a();
         com.efs.sdk.base.core.b.a.b(var1);
      }
   }

   @Override
   public final void a(String var1) {
      if (!TextUtils.isEmpty(var1)) {
         Message var2 = Message.obtain();
         var2.obj = var1;
         var2.what = 1;
         this.sendMessage(var2);
      }
   }

   @Override
   public final boolean a(File var1, com.efs.sdk.base.core.d.b var2) {
      if (!var2.b()) {
         this.a(var1);
         return false;
      } else if (!var1.exists()) {
         return false;
      } else {
         var2.d = var1;
         var2.c();
         var2.b(1);
         return true;
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public final void handleMessage(Message var1) {
      int var2 = var1.what;
      if (var2 != 0) {
         if (var2 == 1) {
            if (var1.obj instanceof String) {
               this.c(var1.obj.toString());
            }

            return;
         }
      } else {
         com.efs.sdk.base.core.d.b var4 = (com.efs.sdk.base.core.d.b)var1.obj;

         for (int var39 = 0; var39 < 3; var39++) {
            Throwable var10000;
            label259: {
               g.a var3;
               try {
                  var3 = this.b(var4);
               } catch (Throwable var34) {
                  var10000 = var34;
                  boolean var10001 = false;
                  break label259;
               }

               if (var3 == null) {
                  label242:
                  try {
                     StringBuilder var35 = new StringBuilder("writer is null for type ");
                     var35.append(var4.a.a);
                     Log.w("efs.cache", var35.toString());
                     return;
                  } catch (Throwable var30) {
                     var10000 = var30;
                     boolean var41 = false;
                     break label242;
                  }
               } else {
                  label267: {
                     g.a var36 = var3;

                     label253: {
                        try {
                           if (var3.getChannel().position() + (long)var4.c.length <= 819200L) {
                              break label253;
                           }

                           this.c(var4.a.a);
                           var3 = this.b(var4);
                        } catch (Throwable var33) {
                           var10000 = var33;
                           boolean var42 = false;
                           break label267;
                        }

                        var36 = var3;
                        if (var3 == null) {
                           try {
                              StringBuilder var37 = new StringBuilder("writer is null for type ");
                              var37.append(var4.a.a);
                              Log.w("efs.cache", var37.toString());
                              return;
                           } catch (Throwable var31) {
                              var10000 = var31;
                              boolean var43 = false;
                              break label267;
                           }
                        }
                     }

                     label246:
                     try {
                        var36.write(Base64.encode(var4.c, 11));
                        var36.write("\n".getBytes());
                        return;
                     } catch (Throwable var32) {
                        var10000 = var32;
                        boolean var44 = false;
                        break label246;
                     }
                  }
               }
            }

            Throwable var38 = var10000;
            Log.e("efs.cache", "cache file error", var38);
         }
      }
   }

   static final class a extends FileOutputStream {
      long a;
      File b;

      a(File var1) {
         super(var1);
         this.b = var1;
         this.a = System.currentTimeMillis();
      }
   }
}
