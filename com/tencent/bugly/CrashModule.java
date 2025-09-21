package com.tencent.bugly;

import android.content.Context;
import android.text.TextUtils;
import com.tencent.bugly.crashreport.CrashReport;
import com.tencent.bugly.crashreport.common.strategy.StrategyBean;
import com.tencent.bugly.proguard.aa;
import com.tencent.bugly.proguard.al;
import com.tencent.bugly.proguard.aq;
import com.tencent.bugly.proguard.at;
import com.tencent.bugly.proguard.au;
import com.tencent.bugly.proguard.o;
import com.tencent.bugly.proguard.u;
import com.tencent.bugly.proguard.z;

public class CrashModule extends o {
   public static final int MODULE_ID = 1004;
   private static int c;
   private static CrashModule e = new CrashModule();
   private long a;
   private BuglyStrategy.a b;
   private boolean d = false;

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private void a(Context var1, BuglyStrategy var2) {
      synchronized (this){} // $VF: monitorenter 
      if (var2 == null) {
         // $VF: monitorexit
      } else {
         try {
            String var5 = var2.getLibBuglySOFilePath();
            if (!TextUtils.isEmpty(var5)) {
               aa.a(var1).t = var5;
               al.a("setted libBugly.so file path :%s", var5);
            }

            if (var2.getCrashHandleCallback() != null) {
               this.b = var2.getCrashHandleCallback();
               al.a("setted CrashHanldeCallback");
            }

            if (var2.getAppReportDelay() > 0L) {
               long var3 = var2.getAppReportDelay();
               this.a = var3;
               al.a("setted delay: %d", var3);
            }
         } finally {
            // $VF: monitorexit
         }
      }
   }

   public static CrashModule getInstance() {
      e.id = 1004;
      return e;
   }

   @Override
   public String[] getTables() {
      return new String[]{"t_cr"};
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public boolean hasInitialized() {
      synchronized (this){} // $VF: monitorenter 

      boolean var1;
      try {
         var1 = this.d;
      } finally {
         // $VF: monitorexit
      }

      return var1;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public void init(Context var1, boolean var2, BuglyStrategy var3) {
      synchronized (this){} // $VF: monitorenter 
      label1335:
      if (var1 != null) {
         Throwable var10000;
         label1343: {
            try {
               if (this.d) {
                  break label1335;
               }
            } catch (Throwable var247) {
               var10000 = var247;
               boolean var10001 = false;
               break label1343;
            }

            at var252;
            try {
               al.a("Initializing crash module.");
               u var7 = u.a();
               int var4 = c + 1;
               c = var4;
               var7.a(var4);
               this.d = true;
               CrashReport.setContext(var1);
               this.a(var1, var3);
               var252 = at.a(var1, var2, this.b);
               var252.t.a();
            } catch (Throwable var246) {
               var10000 = var246;
               boolean var253 = false;
               break label1343;
            }

            label1328:
            if (var3 != null) {
               try {
                  var252.B = var3.getCallBackType();
                  var252.C = var3.getCloseErrorCallback();
                  at.o = var3.isUploadSpotCrash();
                  aa.a(var1).S = var3.isEnableRecordAnrMainStack();
                  if (!var3.isEnableCatchAnrTrace()) {
                     var252.u.disableCatchAnrTrace();
                     break label1328;
                  }
               } catch (Throwable var245) {
                  var10000 = var245;
                  boolean var254 = false;
                  break label1343;
               }

               try {
                  var252.u.enableCatchAnrTrace();
               } catch (Throwable var244) {
                  var10000 = var244;
                  boolean var255 = false;
                  break label1343;
               }
            } else {
               try {
                  var252.u.enableCatchAnrTrace();
               } catch (Throwable var243) {
                  var10000 = var243;
                  boolean var256 = false;
                  break label1343;
               }
            }

            try {
               if (aa.b().d.equals(z.a(var252.c))) {
                  var252.u.removeEmptyNativeRecordFiles();
               }
            } catch (Throwable var242) {
               var10000 = var242;
               boolean var257 = false;
               break label1343;
            }

            label1353: {
               label1303:
               if (var3 != null) {
                  try {
                     if (var3.isEnableNativeCrashMonitor()) {
                        break label1303;
                     }
                  } catch (Throwable var241) {
                     var10000 = var241;
                     boolean var258 = false;
                     break label1343;
                  }

                  try {
                     al.a("[crash] Closed native crash monitor!");
                     var252.d();
                     break label1353;
                  } catch (Throwable var240) {
                     var10000 = var240;
                     boolean var259 = false;
                     break label1343;
                  }
               }

               try {
                  var252.e();
               } catch (Throwable var239) {
                  var10000 = var239;
                  boolean var260 = false;
                  break label1343;
               }
            }

            label1354: {
               label1288:
               if (var3 != null) {
                  try {
                     if (var3.isEnableANRCrashMonitor()) {
                        break label1288;
                     }
                  } catch (Throwable var238) {
                     var10000 = var238;
                     boolean var261 = false;
                     break label1343;
                  }

                  try {
                     al.a("[crash] Closed ANR monitor!");
                     var252.g();
                     break label1354;
                  } catch (Throwable var237) {
                     var10000 = var237;
                     boolean var262 = false;
                     break label1343;
                  }
               }

               try {
                  var252.f();
               } catch (Throwable var236) {
                  var10000 = var236;
                  boolean var263 = false;
                  break label1343;
               }
            }

            if (var3 != null) {
               try {
                  at.e = var3.isMerged();
               } catch (Throwable var235) {
                  var10000 = var235;
                  boolean var264 = false;
                  break label1343;
               }
            }

            long var5;
            if (var3 != null) {
               try {
                  var5 = var3.getAppReportDelay();
               } catch (Throwable var234) {
                  var10000 = var234;
                  boolean var265 = false;
                  break label1343;
               }
            } else {
               var5 = 0L;
            }

            try {
               var252.a(var5);
               var252.u.checkUploadRecordCrash();
               au.a(var1);
               aq var250 = aq.a();
               var250.a("android.net.conn.CONNECTIVITY_CHANGE");
               var250.a(var1);
               u var249 = u.a();
               int var251 = c - 1;
               c = var251;
               var249.a(var251);
            } catch (Throwable var233) {
               var10000 = var233;
               boolean var266 = false;
               break label1343;
            }

            // $VF: monitorexit
            return;
         }

         Throwable var248 = var10000;
         // $VF: monitorexit
         throw var248;
      }

      // $VF: monitorexit
   }

   @Override
   public void onServerStrategyChanged(StrategyBean var1) {
      if (var1 != null) {
         at var2 = at.a();
         if (var2 != null) {
            var2.t.a(var1);
            var2.u.onStrategyChanged(var1);
            var2.x.b();
         }
      }
   }
}
