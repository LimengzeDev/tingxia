package com.umeng.commonsdk.framework;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import com.umeng.commonsdk.debug.UMRTLog;
import com.umeng.commonsdk.internal.crash.UMCrashManager;
import com.umeng.commonsdk.statistics.common.ULog;
import org.json.JSONObject;

public class UMWorkDispatch {
   public static final String GENERAL_CONTENT = "content";
   public static final String GENERAL_HEADER = "header";
   public static final String KEY_EXCEPTION = "exception";
   private static final int MSG_AUTO_PROCESS = 769;
   private static final int MSG_CHECKER_TIMER = 771;
   private static final int MSG_DELAY_PROCESS = 770;
   private static final int MSG_QUIT = 784;
   private static final int MSG_SEND_EVENT = 768;
   private static HandlerThread mNetTask;
   private static a mSender;
   private static Object mSenderInitLock = new Object();
   private static Handler mTaskHandler;

   private UMWorkDispatch() {
   }

   public static void Quit() {
      Handler var0 = mTaskHandler;
      if (var0 != null) {
         Message var1 = var0.obtainMessage();
         var1.what = 784;
         mTaskHandler.sendMessage(var1);
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static void delayProcess() {
      ULog.d("--->>> delayProcess Enter...");
      UMRTLog.i("MobclickRT", "--->>> delayProcess Enter...");
      Context var4 = UMModuleRegister.getAppContext();
      if (var4 != null) {
         if (!UMFrUtils.isOnline(var4)) {
            return;
         }

         Throwable var10000;
         label337: {
            long var0 = UMEnvelopeBuild.maxDataSpace(var4);
            UMLogDataProtocol var5 = UMModuleRegister.getCallbackFromModuleName("analytics");
            JSONObject var2 = null;
            if (var5 != null) {
               JSONObject var3;
               try {
                  var3 = var5.setupReportData(var0);
               } catch (Throwable var47) {
                  var10000 = var47;
                  boolean var10001 = false;
                  break label337;
               }

               var2 = var3;
               if (var3 == null) {
                  try {
                     UMRTLog.i("MobclickRT", "--->>> analyticsCB.setupReportData() return null");
                     return;
                  } catch (Throwable var43) {
                     var10000 = var43;
                     boolean var56 = false;
                     break label337;
                  }
               }
            }

            if (var2 == null) {
               return;
            }

            JSONObject var51;
            try {
               if (var2.length() <= 0) {
                  return;
               }

               var51 = (JSONObject)var2.opt("header");
               var2 = (JSONObject)var2.opt("content");
            } catch (Throwable var46) {
               var10000 = var46;
               boolean var53 = false;
               break label337;
            }

            if (var4 == null || var51 == null || var2 == null) {
               return;
            }

            try {
               var2 = UMEnvelopeBuild.buildEnvelopeWithExtHeader(var4, var51, var2);
            } catch (Throwable var45) {
               var10000 = var45;
               boolean var54 = false;
               break label337;
            }

            if (var2 == null) {
               return;
            }

            label301:
            try {
               if (var2.has("exception")) {
                  StringBuilder var52 = new StringBuilder();
                  var52.append("--->>> autoProcess: Build envelope error code: ");
                  var52.append(var2.getInt("exception"));
                  UMRTLog.i("MobclickRT", var52.toString());
               }
            } finally {
               break label301;
            }

            label316:
            try {
               UMRTLog.i("MobclickRT", "--->>> autoProcess: removeCacheData ... ");
               var5.removeCacheData(var2);
               return;
            } catch (Throwable var44) {
               var10000 = var44;
               boolean var55 = false;
               break label316;
            }
         }

         Throwable var50 = var10000;
         UMCrashManager.reportCrash(var4, var50);
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static boolean eventHasExist() {
      Class<UMWorkDispatch> var1 = UMWorkDispatch.class;
      synchronized (var1){} // $VF: monitorenter 

      Throwable var10000;
      label60: {
         Handler var2;
         try {
            var2 = mTaskHandler;
         } catch (Throwable var8) {
            var10000 = var8;
            boolean var10001 = false;
            break label60;
         }

         if (var2 == null) {
            // $VF: monitorexit
            return false;
         }

         boolean var0;
         try {
            var0 = var2.hasMessages(771);
         } catch (Throwable var7) {
            var10000 = var7;
            boolean var10 = false;
            break label60;
         }

         // $VF: monitorexit
         return var0;
      }

      Throwable var9 = var10000;
      // $VF: monitorexit
      throw var9;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static boolean eventHasExist(int var0) {
      Class<UMWorkDispatch> var2 = UMWorkDispatch.class;
      synchronized (var2){} // $VF: monitorenter 

      Throwable var10000;
      label60: {
         Handler var3;
         try {
            var3 = mTaskHandler;
         } catch (Throwable var9) {
            var10000 = var9;
            boolean var10001 = false;
            break label60;
         }

         if (var3 == null) {
            // $VF: monitorexit
            return false;
         }

         boolean var1;
         try {
            var1 = var3.hasMessages(var0);
         } catch (Throwable var8) {
            var10000 = var8;
            boolean var11 = false;
            break label60;
         }

         // $VF: monitorexit
         return var1;
      }

      Throwable var10 = var10000;
      // $VF: monitorexit
      throw var10;
   }

   private static void handleEvent(Message var0) {
      int var1 = var0.arg1;
      Object var2 = var0.obj;
      UMLogDataProtocol var3 = UMModuleRegister.getCallbackFromModuleName(UMModuleRegister.eventType2ModuleName(var1));
      if (var3 != null) {
         StringBuilder var4 = new StringBuilder();
         var4.append("--->>> dispatch:handleEvent: call back workEvent with msg type [ 0x");
         var4.append(Integer.toHexString(var1));
         var4.append("]");
         ULog.d(var4.toString());
         var3.workEvent(var2, var1);
      }
   }

   private static void handleQuit() {
      if (mSender != null && mNetTask != null) {
         a.c();
         ULog.d("--->>> handleQuit: Quit dispatch thread.");
         mNetTask.quit();
         teardown();
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static void init() {
      Class<UMWorkDispatch> var0 = UMWorkDispatch.class;
      synchronized (var0){} // $VF: monitorenter 

      label125: {
         Throwable var10000;
         label129: {
            try {
               ULog.d("--->>> Dispatch: init Enter...");
            } catch (Throwable var21) {
               var10000 = var21;
               boolean var10001 = false;
               break label129;
            }

            try {
               if (mNetTask == null) {
                  HandlerThread var22 = new HandlerThread("work_thread");
                  mNetTask = var22;
                  var22.start();
                  if (mTaskHandler == null) {
                     Handler var23 = new Handler(mNetTask.getLooper()) {
                        public void handleMessage(Message var1) {
                           int var2 = var1.what;
                           if (var2 != 768) {
                              if (var2 != 784) {
                                 if (var2 != 770) {
                                    if (var2 == 771) {
                                       UMWorkDispatch.handleEvent(var1);
                                    }
                                 } else {
                                    UMWorkDispatch.delayProcess();
                                 }
                              } else {
                                 UMWorkDispatch.handleQuit();
                              }
                           } else {
                              UMWorkDispatch.handleEvent(var1);
                           }
                        }
                     };
                     mTaskHandler = var23;
                  }
               }
            } catch (Throwable var20) {
               Throwable var1 = var20;

               label117:
               try {
                  UMCrashManager.reportCrash(UMModuleRegister.getAppContext(), var1);
                  break label117;
               } catch (Throwable var19) {
                  var10000 = var19;
                  boolean var25 = false;
                  break label129;
               }
            }

            label115:
            try {
               ULog.d("--->>> Dispatch: init Exit...");
               break label125;
            } catch (Throwable var18) {
               var10000 = var18;
               boolean var26 = false;
               break label115;
            }
         }

         Throwable var24 = var10000;
         // $VF: monitorexit
         throw var24;
      }

      // $VF: monitorexit
   }

   public static void registerConnStateObserver(UMSenderStateNotify var0) {
      if (mSender != null) {
         a.a(var0);
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static void removeEvent() {
      Class<UMWorkDispatch> var0 = UMWorkDispatch.class;
      synchronized (var0){} // $VF: monitorenter 

      Throwable var10000;
      label60: {
         Handler var1;
         try {
            var1 = mTaskHandler;
         } catch (Throwable var7) {
            var10000 = var7;
            boolean var10001 = false;
            break label60;
         }

         if (var1 == null) {
            // $VF: monitorexit
            return;
         }

         try {
            var1.removeMessages(771);
         } catch (Throwable var6) {
            var10000 = var6;
            boolean var9 = false;
            break label60;
         }

         // $VF: monitorexit
         return;
      }

      Throwable var8 = var10000;
      // $VF: monitorexit
      throw var8;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static void removeEvent(int var0) {
      Class<UMWorkDispatch> var1 = UMWorkDispatch.class;
      synchronized (var1){} // $VF: monitorenter 

      Throwable var10000;
      label60: {
         Handler var2;
         try {
            var2 = mTaskHandler;
         } catch (Throwable var8) {
            var10000 = var8;
            boolean var10001 = false;
            break label60;
         }

         if (var2 == null) {
            // $VF: monitorexit
            return;
         }

         try {
            var2.removeMessages(var0);
         } catch (Throwable var7) {
            var10000 = var7;
            boolean var10 = false;
            break label60;
         }

         // $VF: monitorexit
         return;
      }

      Throwable var9 = var10000;
      // $VF: monitorexit
      throw var9;
   }

   public static void sendDelayProcessMsg(long var0) {
      Handler var2 = mTaskHandler;
      if (var2 != null) {
         if (var2.hasMessages(770)) {
            UMRTLog.i("MobclickRT", "--->>> MSG_DELAY_PROCESS has exist. do nothing.");
         } else {
            UMRTLog.i("MobclickRT", "--->>> MSG_DELAY_PROCESS not exist. send it.");
            Message var3 = mTaskHandler.obtainMessage();
            var3.what = 770;
            mTaskHandler.sendMessageDelayed(var3, var0);
         }
      }
   }

   public static void sendEvent(Context var0, int var1, UMLogDataProtocol var2, Object var3) {
      sendEventInternal(var0, 768, var1, var2, var3, 0L);
   }

   public static void sendEvent(Context var0, int var1, UMLogDataProtocol var2, Object var3, long var4) {
      sendEventInternal(var0, 768, var1, var2, var3, var4);
   }

   public static void sendEventEx(Context var0, int var1, UMLogDataProtocol var2, Object var3, long var4) {
      sendEventInternal(var0, 771, var1, var2, var3, var4);
   }

   public static void sendEventInternal(Context param0, int param1, int param2, UMLogDataProtocol param3, Object param4, long param5) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: aload 0
      // 01: ifnull 91
      // 04: aload 3
      // 05: ifnonnull 0b
      // 08: goto 91
      // 0b: aload 0
      // 0c: invokevirtual android/content/Context.getApplicationContext ()Landroid/content/Context;
      // 0f: invokestatic com/umeng/commonsdk/framework/UMModuleRegister.registerAppContext (Landroid/content/Context;)V
      // 12: iload 2
      // 13: aload 3
      // 14: invokestatic com/umeng/commonsdk/framework/UMModuleRegister.registerCallback (ILcom/umeng/commonsdk/framework/UMLogDataProtocol;)Z
      // 17: ifne 1b
      // 1a: return
      // 1b: getstatic com/umeng/commonsdk/framework/UMWorkDispatch.mNetTask Landroid/os/HandlerThread;
      // 1e: ifnull 27
      // 21: getstatic com/umeng/commonsdk/framework/UMWorkDispatch.mTaskHandler Landroid/os/Handler;
      // 24: ifnonnull 2a
      // 27: invokestatic com/umeng/commonsdk/framework/UMWorkDispatch.init ()V
      // 2a: getstatic com/umeng/commonsdk/framework/UMWorkDispatch.mTaskHandler Landroid/os/Handler;
      // 2d: ifnull 90
      // 30: aload 0
      // 31: invokestatic com/umeng/commonsdk/utils/UMUtils.isMainProgress (Landroid/content/Context;)Z
      // 34: ifeq 64
      // 37: getstatic com/umeng/commonsdk/framework/UMWorkDispatch.mSenderInitLock Ljava/lang/Object;
      // 3a: astore 3
      // 3b: aload 3
      // 3c: monitorenter
      // 3d: getstatic com/umeng/commonsdk/framework/UMWorkDispatch.mSender Lcom/umeng/commonsdk/framework/a;
      // 40: ifnonnull 5a
      // 43: aload 0
      // 44: invokestatic com/umeng/commonsdk/framework/UMFrUtils.syncLegacyEnvelopeIfNeeded (Landroid/content/Context;)V
      // 47: new com/umeng/commonsdk/framework/a
      // 4a: astore 7
      // 4c: aload 7
      // 4e: aload 0
      // 4f: getstatic com/umeng/commonsdk/framework/UMWorkDispatch.mTaskHandler Landroid/os/Handler;
      // 52: invokespecial com/umeng/commonsdk/framework/a.<init> (Landroid/content/Context;Landroid/os/Handler;)V
      // 55: aload 7
      // 57: putstatic com/umeng/commonsdk/framework/UMWorkDispatch.mSender Lcom/umeng/commonsdk/framework/a;
      // 5a: aload 3
      // 5b: monitorexit
      // 5c: goto 64
      // 5f: astore 0
      // 60: aload 3
      // 61: monitorexit
      // 62: aload 0
      // 63: athrow
      // 64: getstatic com/umeng/commonsdk/framework/UMWorkDispatch.mTaskHandler Landroid/os/Handler;
      // 67: invokevirtual android/os/Handler.obtainMessage ()Landroid/os/Message;
      // 6a: astore 0
      // 6b: aload 0
      // 6c: iload 1
      // 6d: putfield android/os/Message.what I
      // 70: aload 0
      // 71: iload 2
      // 72: putfield android/os/Message.arg1 I
      // 75: aload 0
      // 76: aload 4
      // 78: putfield android/os/Message.obj Ljava/lang/Object;
      // 7b: getstatic com/umeng/commonsdk/framework/UMWorkDispatch.mTaskHandler Landroid/os/Handler;
      // 7e: aload 0
      // 7f: lload 5
      // 81: invokevirtual android/os/Handler.sendMessageDelayed (Landroid/os/Message;J)Z
      // 84: pop
      // 85: goto 90
      // 88: astore 0
      // 89: invokestatic com/umeng/commonsdk/framework/UMModuleRegister.getAppContext ()Landroid/content/Context;
      // 8c: aload 0
      // 8d: invokestatic com/umeng/commonsdk/internal/crash/UMCrashManager.reportCrash (Landroid/content/Context;Ljava/lang/Throwable;)V
      // 90: return
      // 91: ldc_w "--->>> Context or UMLogDataProtocol parameter cannot be null!"
      // 94: invokestatic com/umeng/commonsdk/statistics/common/ULog.d (Ljava/lang/String;)V
      // 97: return
   }

   private static void teardown() {
      if (mNetTask != null) {
         mNetTask = null;
      }

      if (mTaskHandler != null) {
         mTaskHandler = null;
      }

      if (mSender != null) {
         mSender = null;
      }
   }
}
