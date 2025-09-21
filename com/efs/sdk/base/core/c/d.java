package com.efs.sdk.base.core.c;

import android.os.Handler;
import android.os.Message;
import com.efs.sdk.base.core.b.h;
import com.efs.sdk.base.core.controller.ControllerCenter;
import com.efs.sdk.base.core.util.Log;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;

public final class d extends Handler {
   public int a = 5;
   public c b;
   private c c;
   private List<String> d = new ArrayList<>();
   private AtomicInteger e = new AtomicInteger(0);
   private com.efs.sdk.base.core.b.f f;

   private d() {
      super(com.efs.sdk.base.core.util.a.a.a.getLooper());
      this.b = new com.efs.sdk.base.core.c.a();
      this.c = new com.efs.sdk.base.core.f.e();
      this.f = new h();
   }

   public static d a() {
      return d.a.a;
   }

   final void a(Object var1, int var2) {
      Message var3 = Message.obtain();
      var3.what = 1;
      var3.obj = var1;
      var3.arg1 = var2;
      this.sendMessage(var3);
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public final void handleMessage(Message var1) {
      super.handleMessage(var1);
      if (f.a.a().a()) {
         int var2 = var1.what;
         if (var2 != 0) {
            if (var2 == 1) {
               Object var4 = var1.obj;
               if (var4 != null) {
                  this.d.remove(var4.toString());
               }

               if (var1.arg1 != 0) {
                  var2 = this.e.incrementAndGet();
               } else {
                  var2 = 0;
               }

               if (this.d.isEmpty()) {
                  if (var2 < 5) {
                     this.sendEmptyMessage(0);
                     return;
                  }

                  this.e.set(0);
                  this.sendEmptyMessageDelayed(0, ControllerCenter.getGlobalEnvStruct().getLogSendDelayMills());
                  Log.i("efs.send_log", "request error cnt gt 5, next request delay 10s");
               }
            }
         } else {
            String var165 = com.efs.sdk.base.core.config.b.a.a().a();
            if (!"denied".equalsIgnoreCase(var165) && !"disconnected".equalsIgnoreCase(var165)) {
               List var175 = Collections.emptyList();

               label1417: {
                  ArrayList var177;
                  label1416: {
                     label1435: {
                        int var3;
                        com.efs.sdk.base.core.b.a var6;
                        label1429: {
                           try {
                              var6 = com.efs.sdk.base.core.b.a.b.a();
                              var3 = this.a;
                              var5 = this.f;
                              var6.a();
                              var6.a();
                              var166 = com.efs.sdk.base.core.util.a.f(
                                 ControllerCenter.getGlobalEnvStruct().mAppContext, ControllerCenter.getGlobalEnvStruct().getAppid()
                              );
                              if (!var166.exists()) {
                                 var168 = Collections.emptyList();
                                 break label1429;
                              }
                           } catch (Throwable var164) {
                              boolean var10001 = false;
                              break label1435;
                           }

                           List var7;
                           label1436: {
                              label1404: {
                                 com.efs.sdk.base.core.f.f var8;
                                 try {
                                    var7 = com.efs.sdk.base.core.util.b.d(var166);
                                    if (!var6.b) {
                                       break label1436;
                                    }

                                    var8 = com.efs.sdk.base.core.f.f.a.a();
                                    var2 = var7.size();
                                    if (var8.b == null || !ControllerCenter.getGlobalEnvStruct().isEnableWaStat()) {
                                       break label1404;
                                    }
                                 } catch (Throwable var163) {
                                    boolean var184 = false;
                                    break label1435;
                                 }

                                 try {
                                    com.efs.sdk.base.core.f.b var167 = new com.efs.sdk.base.core.f.b("efs_core", "log_lag", var8.a.c);
                                    var167.put("cnt", Integer.valueOf(var2));
                                    var8.b.send(var167);
                                 } catch (Throwable var160) {
                                    boolean var185 = false;
                                    break label1435;
                                 }
                              }

                              try {
                                 var6.b = false;
                              } catch (Throwable var159) {
                                 boolean var186 = false;
                                 break label1435;
                              }
                           }

                           try {
                              Collections.sort(var7, var6.d);
                              var168 = new ArrayList(var3);
                              var2 = var7.size() - 1;
                           } catch (Throwable var158) {
                              boolean var187 = false;
                              break label1435;
                           }

                           for (; var2 >= 0; var2--) {
                              File var181;
                              try {
                                 if (var168.size() >= var3) {
                                    break;
                                 }

                                 var181 = (File)var7.get(var2);
                                 if (!var181.exists()) {
                                    continue;
                                 }
                              } catch (Throwable var162) {
                                 boolean var188 = false;
                                 break label1435;
                              }

                              if (var5 != null) {
                                 try {
                                    if (var5.a(var181)) {
                                       continue;
                                    }
                                 } catch (Throwable var161) {
                                    boolean var189 = false;
                                    break label1435;
                                 }
                              }

                              try {
                                 var168.add(var181);
                              } catch (Throwable var157) {
                                 boolean var190 = false;
                                 break label1435;
                              }
                           }
                        }

                        Iterator var180;
                        try {
                           var177 = new ArrayList(var3);
                           var180 = var168.iterator();
                        } catch (Throwable var156) {
                           boolean var191 = false;
                           break label1435;
                        }

                        while (true) {
                           com.efs.sdk.base.core.d.b var182;
                           try {
                              if (!var180.hasNext()) {
                                 break label1416;
                              }

                              var169 = (File)var180.next();
                              var182 = var6.a(var169);
                           } catch (Throwable var155) {
                              boolean var192 = false;
                              break;
                           }

                           if (var182 == null) {
                              try {
                                 StringBuilder var183 = new StringBuilder("file upload error, name is ");
                                 var183.append(var169.getName());
                                 Log.w("efs.cache", var183.toString());
                              } catch (Throwable var153) {
                                 boolean var194 = false;
                                 break;
                              }
                           } else {
                              try {
                                 var177.add(var182);
                              } catch (Throwable var154) {
                                 boolean var193 = false;
                                 break;
                              }
                           }
                        }
                     }

                     var170 = var175;
                     break label1417;
                  }

                  var170 = var177;
               }

               for (com.efs.sdk.base.core.d.b var178 : var170) {
                  if ("wa".equals(var178.a.a) || com.efs.sdk.base.core.c.b.a().a(var178.a.a, var178.a())) {
                     c var171 = this.b;
                     if ("wa".equals(var178.a.a)) {
                        var171 = this.c;
                     }

                     String var179 = UUID.randomUUID().toString();
                     this.d.add(var179);
                     if (com.efs.sdk.base.core.util.a.d.a(new e(var178, var171, var179)) == null) {
                        this.a(var179, -1);
                     }
                  }
               }

               if (this.d.size() <= 0) {
                  this.sendEmptyMessageDelayed(0, ControllerCenter.getGlobalEnvStruct().getLogSendIntervalMills());
               }

               return;
            }

            Log.i("efs.send_log", "log cann't be send because net status is ".concat(String.valueOf(var165)));
            this.sendEmptyMessageDelayed(0, ControllerCenter.getGlobalEnvStruct().getLogSendIntervalMills());
         }
      }
   }

   static final class a {
      private static final d a = new d((byte)0);
   }
}
