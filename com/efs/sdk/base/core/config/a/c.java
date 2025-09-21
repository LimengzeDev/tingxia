package com.efs.sdk.base.core.config.a;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.Handler.Callback;
import android.text.TextUtils;
import android.util.Pair;
import android.webkit.ValueCallback;
import com.efs.sdk.base.IConfigRefreshAction;
import com.efs.sdk.base.core.c.f;
import com.efs.sdk.base.core.controller.ControllerCenter;
import com.efs.sdk.base.core.util.Log;
import com.efs.sdk.base.observer.IConfigCallback;
import com.efs.sdk.base.observer.IEfsReporterObserver;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import org.json.JSONObject;

public final class c implements Callback {
   public static final Random a = new Random();
   public IConfigRefreshAction b;
   public boolean c = true;
   public b d;
   public Map<IConfigCallback, String[]> e = new HashMap<>();
   private Handler f = new Handler(com.efs.sdk.base.core.util.a.a.a.getLooper(), this);
   private e g = new e();
   private long h;

   private c() {
      this.d = com.efs.sdk.base.core.config.a.b.a();
      this.h = ControllerCenter.getGlobalEnvStruct().configRefreshDelayMills;
   }

   public static c a() {
      return c.a.a;
   }

   private boolean a(b var1) {
      if (this.d.a >= var1.a) {
         return true;
      } else {
         StringBuilder var2 = new StringBuilder("current config version (");
         var2.append(this.d.a);
         var2.append(") is older than another (");
         var2.append(var1.a);
         var2.append(")");
         Log.i("efs.config", var2.toString());
         return false;
      }
   }

   private void e() {
      if (!f.a.a().a()) {
         Log.i("efs.config", "has no permission to refresh config from remote");
      } else if (!this.c) {
         Log.i("efs.config", "disable refresh config from remote");
      } else {
         String var1 = this.g().refresh();
         Log.i("efs.config", "from server. efs config is ".concat(String.valueOf(var1)));
         if (!TextUtils.isEmpty(var1)) {
            this.a(var1);
         }
      }
   }

   private void f() {
      boolean var1;
      try {
         var1 = this.g.a(this.d);
      } finally {
         ;
      }

      if (!var1) {
         this.f.sendEmptyMessageDelayed(3, 3000L);
      }
   }

   private IConfigRefreshAction g() {
      IConfigRefreshAction var2 = this.b;
      Object var1 = var2;
      if (var2 == null) {
         var1 = com.efs.sdk.base.core.config.a.a.a();
      }

      return (IConfigRefreshAction)var1;
   }

   private boolean h() {
      com.efs.sdk.base.core.config.a.e.b();
      long var1 = 0L;

      long var3;
      try {
         e var5 = this.g;
         var5.c();
         if (var5.a == null) {
            return System.currentTimeMillis() - var1 >= this.d.d * 60L * 1000L;
         }

         var3 = var5.a.getLong("last_refresh_time", 0L);
      } finally {
         return System.currentTimeMillis() - var1 >= this.d.d * 60L * 1000L;
      }

      return System.currentTimeMillis() - var3 >= this.d.d * 60L * 1000L;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private void i() {
      Throwable var10000;
      label157: {
         Iterator var2;
         try {
            var2 = ControllerCenter.getGlobalEnvStruct().getCallback(1).iterator();
         } catch (Throwable var24) {
            var10000 = var24;
            boolean var10001 = false;
            break label157;
         }

         label156:
         while (true) {
            try {
               if (var2.hasNext()) {
                  ValueCallback var27 = (ValueCallback)var2.next();
                  JSONObject var3 = new JSONObject(this.d.f);
                  Message var5 = Message.obtain(null, 1, var3.toString());
                  Message var4 = Message.obtain();
                  Pair var28 = new Pair(var5, var4);
                  var27.onReceiveValue(var28);
                  var5.recycle();
                  var4.recycle();
                  continue;
               }
            } catch (Throwable var25) {
               var10000 = var25;
               boolean var29 = false;
               break;
            }

            Iterator var1;
            try {
               var1 = ControllerCenter.getGlobalEnvStruct().getEfsReporterObservers().iterator();
            } catch (Throwable var23) {
               var10000 = var23;
               boolean var30 = false;
               break;
            }

            while (true) {
               try {
                  if (!var1.hasNext()) {
                     return;
                  }

                  ((IEfsReporterObserver)var1.next()).onConfigChange();
               } catch (Throwable var22) {
                  var10000 = var22;
                  boolean var31 = false;
                  break label156;
               }
            }
         }
      }

      Throwable var26 = var10000;
      Log.e("efs.config", var26);
   }

   public final String a(boolean var1) {
      if (var1) {
         StringBuilder var3 = new StringBuilder("https://");
         var3.append(this.d.c);
         return var3.toString();
      } else {
         StringBuilder var2 = new StringBuilder();
         var2.append(this.d.b);
         var2.append(this.d.c);
         return var2.toString();
      }
   }

   public final void a(int var1) {
      if (var1 <= this.d.a) {
         StringBuilder var3 = new StringBuilder("current config version is ");
         var3.append(var1);
         var3.append(", no need to refresh");
         Log.i("efs.config", var3.toString());
      } else {
         Message var2 = Message.obtain();
         var2.arg1 = var1;
         var2.what = 1;
         this.f.sendMessage(var2);
      }
   }

   public final void a(String var1) {
      b var2 = com.efs.sdk.base.core.config.a.b.a();
      if (com.efs.sdk.base.core.config.a.d.a(var1, var2)) {
         if (!this.a(var2)) {
            this.d = var2;
            this.f();
            this.i();
            this.d();
         }
      } else {
         this.f.sendEmptyMessageDelayed(1, 3000L);
      }
   }

   public final void b() {
      this.f.sendEmptyMessage(0);
      this.f.sendEmptyMessageDelayed(2, this.h);
   }

   public final Map<String, String> c() {
      return new HashMap<>(this.d.f);
   }

   public final void d() {
      new Handler(Looper.getMainLooper())
         .post(
            new Runnable(this) {
               final c a;

               {
                  this.a = var1;
               }

               // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
               // $VF: Could not inline inconsistent finally blocks
               // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
               @Override
               public final void run() {
                  Iterator var8;
                  try {
                     var8 = this.a.e.keySet().iterator();
                  } catch (Throwable var47) {
                     boolean var10001 = false;
                     return;
                  }

                  while (true) {
                     String[] var3;
                     IConfigCallback var4;
                     HashMap var7;
                     try {
                        if (!var8.hasNext()) {
                           break;
                        }

                        var4 = (IConfigCallback)var8.next();
                        var3 = this.a.e.get(var4);
                        var7 = new HashMap();
                     } catch (Throwable var50) {
                        boolean var51 = false;
                        return;
                     }

                     label323:
                     if (var3 != null) {
                        int var2;
                        try {
                           if (var3.length == 0) {
                              break label323;
                           }

                           var2 = var3.length;
                        } catch (Throwable var49) {
                           boolean var52 = false;
                           return;
                        }

                        for (int var1 = 0; var1 < var2; var1++) {
                           String var5 = var3[var1];

                           try {
                              if (this.a.d.f.containsKey(var5)) {
                                 var7.put(var5, this.a.c().get(var5));
                                 StringBuilder var6 = new StringBuilder("--->>> configCallback key is ");
                                 var6.append(var5);
                                 var6.append(" ## value is ");
                                 var6.append(this.a.c().get(var5));
                                 Log.i("efs.config", var6.toString());
                              }
                           } catch (Throwable var48) {
                              boolean var53 = false;
                              return;
                           }
                        }
                     }

                     try {
                        var4.onChange(var7);
                     } catch (Throwable var46) {
                        boolean var54 = false;
                        return;
                     }
                  }

                  try {
                     this.a.e.clear();
                  } catch (Throwable var45) {
                     boolean var55 = false;
                     return;
                  }
               }
            }
         );
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public final boolean handleMessage(Message var1) {
      int var2 = var1.what;
      if (var2 != 0) {
         if (var2 != 1) {
            if (var2 != 2) {
               if (var2 == 3) {
                  this.f();
               }
            } else {
               try {
                  if (f.a.a().a()) {
                     if (!this.h()) {
                        Log.i("efs.config", "No update is required, less than 8h since the last update");
                     } else {
                        this.e();
                     }
                  }
               } catch (Throwable var10) {
                  var10.printStackTrace();
                  return true;
               }
            }
         } else {
            var2 = var1.arg1;
            if (var2 <= this.d.a) {
               StringBuilder var11 = new StringBuilder("current config version is ");
               var11.append(var2);
               var11.append(", no need to refresh");
               Log.i("efs.config", var11.toString());
               StringBuilder var12 = new StringBuilder("current config version(");
               var12.append(this.d.a);
               var12.append(") is ");
               var12.append(var2);
               var12.append(", no need to refresh");
               Log.i("efs.config", var12.toString());
            } else {
               this.e();
            }
         }
      } else {
         boolean var3 = com.efs.sdk.base.core.config.a.e.a();
         Log.i("efs.config", "delete old config is ".concat(String.valueOf(var3)));
         if (var3) {
            this.f.sendEmptyMessage(1);
         } else {
            e var4 = this.g;
            var4.c();
            b var13;
            if (var4.a == null) {
               var13 = null;
            } else {
               var13 = com.efs.sdk.base.core.config.a.b.a();
               var13.a = var4.a.getInt("cver", -1);
               Set var6 = var4.a.getAll().keySet();
               HashMap var5 = new HashMap();

               for (String var17 : var6) {
                  String var7 = var4.a.getString(var17, "");
                  if (!TextUtils.isEmpty(var7)) {
                     var5.put(var17, var7);
                  }
               }

               var13.a(var5);
            }

            if (var13 == null) {
               Log.i("efs.config", "first load local config false.");
            } else if (this.a(var13)) {
               Log.i("efs.config", "current config to same.");
            } else {
               this.d = var13;
               String var16 = "load config from storage";
               if (-1 != var13.a) {
                  this.i();
                  this.d();
                  StringBuilder var14 = new StringBuilder();
                  var14.append("load config from storage");
                  var14.append(" and notify observer");
                  var16 = var14.toString();
               }

               Log.i("efs.config", var16);
            }
         }
      }

      return true;
   }

   static final class a {
      private static final c a = new c((byte)0);
   }
}
