package com.umeng.analytics.filter;

import android.content.Context;
import android.text.TextUtils;
import com.umeng.commonsdk.debug.UMRTLog;
import com.umeng.commonsdk.framework.UMEnvelopeBuild;
import com.umeng.commonsdk.internal.crash.UMCrashManager;
import com.umeng.commonsdk.statistics.common.HelperUtils;
import com.umeng.commonsdk.statistics.idtracking.ImprintHandler;
import com.umeng.commonsdk.utils.FileLockCallback;
import com.umeng.commonsdk.utils.FileLockUtil;
import com.umeng.commonsdk.utils.UMUtils;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.IOException;

public class EventList extends c implements FileLockCallback {
   private static final int DELETE_LIST_DATA = 2;
   private static final int LOAD_LIST_DATA = 1;
   private static final int SAVE_LIST_DATA = 0;
   private Context mAppContext;
   protected String mEventList;
   protected String mEventListKey;
   protected String mEventListName;
   protected String mEventListVersionKey;
   private FileLockUtil mFileLock;

   public EventList(String var1, String var2) {
      this.mEventListName = var1;
      this.mEventListKey = var1;
      this.mEventListVersionKey = var2;
      this.mFileLock = new FileLockUtil();
   }

   private void deleteDataFile(File param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.NullPointerException: Cannot invoke "org.jetbrains.java.decompiler.util.collections.fixed.FastFixedSet.contains(Object)" because "predset" is null
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.FastExtendedPostdominanceHelper.lambda$removeErroneousNodes$1(FastExtendedPostdominanceHelper.java:231)
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.FastExtendedPostdominanceHelper.iterateReachability(FastExtendedPostdominanceHelper.java:373)
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.FastExtendedPostdominanceHelper.removeErroneousNodes(FastExtendedPostdominanceHelper.java:207)
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.FastExtendedPostdominanceHelper.getExtendedPostdominators(FastExtendedPostdominanceHelper.java:63)
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.findGeneralStatement(DomHelper.java:516)
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.processStatement(DomHelper.java:451)
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.processStatement(DomHelper.java:358)
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:208)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: aload 0
      // 01: getfield com/umeng/analytics/filter/EventList.mAppContext Landroid/content/Context;
      // 04: ifnull 24
      // 07: aload 0
      // 08: getfield com/umeng/analytics/filter/EventList.mFileLock Lcom/umeng/commonsdk/utils/FileLockUtil;
      // 0b: astore 2
      // 0c: aload 2
      // 0d: monitorenter
      // 0e: aload 1
      // 0f: invokevirtual java/io/File.exists ()Z
      // 12: ifeq 1a
      // 15: aload 1
      // 16: invokevirtual java/io/File.delete ()Z
      // 19: pop
      // 1a: aload 2
      // 1b: monitorexit
      // 1c: goto 24
      // 1f: astore 1
      // 20: aload 2
      // 21: monitorexit
      // 22: aload 1
      // 23: athrow
      // 24: return
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private boolean loadEventListFromFile(Context var1, File var2) {
      if (var2.exists() && TextUtils.isEmpty(this.mEventList)) {
         try {
            FileReader var3 = new FileReader(var2);
            var248 = new BufferedReader(var3);
         } finally {
            ;
         }

         Throwable var256;
         label1517: {
            label1518: {
               label1510: {
                  StringBuilder var4;
                  try {
                     var4 = new StringBuilder();
                  } catch (Throwable var246) {
                     var256 = var246;
                     boolean var10001 = false;
                     break label1510;
                  }

                  while (true) {
                     String var250;
                     try {
                        var250 = var248.readLine();
                     } catch (Throwable var244) {
                        var256 = var244;
                        boolean var257 = false;
                        break;
                     }

                     if (var250 == null) {
                        String var5;
                        String var6;
                        label1521: {
                           label1503: {
                              try {
                                 var5 = var4.toString();
                                 if (!TextUtils.isEmpty(var5)) {
                                    var6 = HelperUtils.getMD5(var5);
                                    var253 = UMEnvelopeBuild.imprintProperty(var1, this.mEventListVersionKey, "");
                                    this.mEventList = var5;
                                    this.eventListChange();
                                    StringBuilder var251 = new StringBuilder();
                                    var251.append("--->>> loadEventListFromFile: mEventList = ");
                                    var251.append(this.mEventList);
                                    UMRTLog.i("MobclickRT", var251.toString());
                                    if (!UMUtils.isMainProgress(var1)) {
                                       break label1521;
                                    }

                                    if (!var6.equalsIgnoreCase(var253)) {
                                       break label1503;
                                    }

                                    this.mEventList = var5;
                                    this.setMD5ClearFlag(false);
                                    break label1518;
                                 }
                              } catch (Throwable var247) {
                                 var256 = var247;
                                 boolean var259 = false;
                                 break;
                              }

                              try {
                                 var248.close();
                                 return false;
                              } catch (Throwable var243) {
                                 var256 = var243;
                                 boolean var260 = false;
                                 break label1517;
                              }
                           }

                           try {
                              this.setMD5ClearFlag(true);
                           } catch (Throwable var241) {
                              var256 = var241;
                              boolean var261 = false;
                              break;
                           }

                           try {
                              var248.close();
                           } catch (Throwable var237) {
                              UMCrashManager.reportCrash(var1, var237);
                              return false;
                           }

                           return false;
                        }

                        label1523: {
                           try {
                              if (var6.equalsIgnoreCase(var253)) {
                                 this.mEventList = var5;
                                 this.eventListChange();
                                 break label1523;
                              }
                           } catch (Throwable var240) {
                              var256 = var240;
                              boolean var262 = false;
                              break;
                           }

                           try {
                              var248.close();
                           } catch (Throwable var239) {
                              UMCrashManager.reportCrash(var1, var239);
                              return false;
                           }

                           return false;
                        }

                        try {
                           var248.close();
                        } catch (Throwable var238) {
                           UMCrashManager.reportCrash(var1, var238);
                           return true;
                        }

                        return true;
                     }

                     try {
                        var4.append(var250);
                     } catch (Throwable var245) {
                        var256 = var245;
                        boolean var258 = false;
                        break;
                     }
                  }
               }

               Throwable var252 = var256;
               boolean var67 = false /* VF: Semaphore variable */;

               try {
                  var67 = true;
                  UMCrashManager.reportCrash(var1, var252);
                  var67 = false;
               } finally {
                  if (var67) {
                     if (var248 != null) {
                        label1442:
                        try {
                           var248.close();
                        } catch (Throwable var234) {
                           UMCrashManager.reportCrash(var1, var234);
                           break label1442;
                        }
                     }
                  }
               }

               if (var248 == null) {
                  return false;
               }

               try {
                  var248.close();
                  return false;
               } catch (Throwable var242) {
                  var256 = var242;
                  boolean var263 = false;
                  break label1517;
               }
            }

            try {
               var248.close();
            } catch (Throwable var236) {
               UMCrashManager.reportCrash(var1, var236);
               return true;
            }

            return true;
         }

         Throwable var249 = var256;
         UMCrashManager.reportCrash(var1, var249);
      }

      return false;
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private void saveEventListToFile(Context var1, File var2) {
      try {
         FileOutputStream var3 = new FileOutputStream(var2);
         var3.write(this.mEventList.getBytes());
         var3.close();
      } catch (Throwable var5) {
         UMCrashManager.reportCrash(var1, var5);
         return;
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public boolean enabled() {
      synchronized (this){} // $VF: monitorenter 

      Throwable var10000;
      label97: {
         try {
            if (this.mEventList == null) {
               // $VF: monitorexit
               return false;
            }

            // $VF: monitorexit
         } catch (Throwable var13) {
            var10000 = var13;
            boolean var10001 = false;
            break label97;
         }

         label90:
         try {
            return true;
         } catch (Throwable var12) {
            var10000 = var12;
            boolean var14 = false;
            break label90;
         }
      }

      while (true) {
         Throwable var1 = var10000;

         try {
            // $VF: monitorexit
            throw var1;
         } catch (Throwable var11) {
            var10000 = var11;
            boolean var15 = false;
            continue;
         }
      }
   }

   protected void eventListChange() {
   }

   public boolean matchHit(String var1) {
      return false;
   }

   @Override
   public boolean onFileLock(File param1, int param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.NullPointerException: Cannot read field "id" because the return value of "org.jetbrains.java.decompiler.modules.decompiler.flow.FlattenStatementsHelper.getDirectNode(org.jetbrains.java.decompiler.modules.decompiler.stats.Statement)" is null
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:179)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.processStatement(ExprProcessor.java:112)
      //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.getFinallyInformation(FinallyProcessor.java:136)
      //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.iterateGraph(FinallyProcessor.java:85)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:178)
      //
      // Bytecode:
      // 00: iload 2
      // 01: ifne 19
      // 04: aload 0
      // 05: monitorenter
      // 06: aload 0
      // 07: aload 0
      // 08: getfield com/umeng/analytics/filter/EventList.mAppContext Landroid/content/Context;
      // 0b: aload 1
      // 0c: invokespecial com/umeng/analytics/filter/EventList.saveEventListToFile (Landroid/content/Context;Ljava/io/File;)V
      // 0f: aload 0
      // 10: monitorexit
      // 11: goto 62
      // 14: astore 1
      // 15: aload 0
      // 16: monitorexit
      // 17: aload 1
      // 18: athrow
      // 19: iload 2
      // 1a: bipush 1
      // 1b: if_icmpne 47
      // 1e: aload 0
      // 1f: monitorenter
      // 20: aload 0
      // 21: aload 0
      // 22: getfield com/umeng/analytics/filter/EventList.mAppContext Landroid/content/Context;
      // 25: aload 1
      // 26: invokespecial com/umeng/analytics/filter/EventList.loadEventListFromFile (Landroid/content/Context;Ljava/io/File;)Z
      // 29: ifeq 36
      // 2c: ldc "MobclickRT"
      // 2e: ldc "--->>> find event list data file, load it."
      // 30: invokestatic com/umeng/commonsdk/debug/UMRTLog.i (Ljava/lang/String;Ljava/lang/String;)V
      // 33: goto 3d
      // 36: ldc "MobclickRT"
      // 38: ldc "--->>> can't find event list file."
      // 3a: invokestatic com/umeng/commonsdk/debug/UMRTLog.i (Ljava/lang/String;Ljava/lang/String;)V
      // 3d: aload 0
      // 3e: monitorexit
      // 3f: goto 62
      // 42: astore 1
      // 43: aload 0
      // 44: monitorexit
      // 45: aload 1
      // 46: athrow
      // 47: iload 2
      // 48: bipush 2
      // 49: if_icmpne 62
      // 4c: aload 0
      // 4d: monitorenter
      // 4e: aload 0
      // 4f: aconst_null
      // 50: putfield com/umeng/analytics/filter/EventList.mEventList Ljava/lang/String;
      // 53: aload 0
      // 54: aload 1
      // 55: invokespecial com/umeng/analytics/filter/EventList.deleteDataFile (Ljava/io/File;)V
      // 58: aload 0
      // 59: monitorexit
      // 5a: goto 62
      // 5d: astore 1
      // 5e: aload 0
      // 5f: monitorexit
      // 60: aload 1
      // 61: athrow
      // 62: bipush 1
      // 63: ireturn
   }

   @Override
   public boolean onFileLock(String var1) {
      return false;
   }

   @Override
   public boolean onFileLock(String var1, Object var2) {
      return false;
   }

   @Override
   public void onImprintValueChanged(String var1, String var2) {
      if ("ekv_bl_ver".equals(var1) && var2 == null) {
         UMRTLog.i("MobclickRT", "--->>> disable black list for ekv.");
         File var3 = new File(this.mAppContext.getFilesDir(), this.mEventListName);
         this.mFileLock.doFileOperateion(var3, this, 2);
      }

      if ("ekv_wl_ver".equals(var1) && var2 == null) {
         UMRTLog.i("MobclickRT", "--->>> disable white list for ekv.");
         File var4 = new File(this.mAppContext.getFilesDir(), this.mEventListName);
         this.mFileLock.doFileOperateion(var4, this, 2);
      }
   }

   @Override
   public boolean onPreProcessImprintKey(String var1, String var2) {
      if (!TextUtils.isEmpty(var1) && !TextUtils.isEmpty(var2)) {
         int var3 = var2.length();
         StringBuilder var4 = new StringBuilder();
         var4.append("--->>> onPreProcessImprintKey: key = ");
         var4.append(var1);
         var4.append("; len of value=");
         var4.append(var3);
         UMRTLog.i("MobclickRT", var4.toString());
         StringBuilder var7 = new StringBuilder();
         var7.append("--->>> onPreProcessImprintKey: value = ");
         var7.append(var2);
         UMRTLog.i("MobclickRT", var7.toString());
         this.mEventList = var2;
         this.eventListChange();
         File var8 = new File(this.mAppContext.getFilesDir(), this.mEventListName);
         if (!var8.exists()) {
            try {
               var8.createNewFile();
            } catch (IOException var6) {
               try {
                  var8.createNewFile();
               } catch (IOException var5) {
                  UMCrashManager.reportCrash(this.mAppContext, var5);
               }
            }
         }

         this.mFileLock.doFileOperateion(var8, this, 0);
         this.setMD5ClearFlag(false);
      }

      return true;
   }

   public void register(Context var1) {
      if (this.mAppContext == null) {
         this.mAppContext = var1.getApplicationContext();
      }

      File var2 = new File(this.mAppContext.getFilesDir(), this.mEventListName);
      if (!TextUtils.isEmpty(UMEnvelopeBuild.imprintProperty(this.mAppContext, this.mEventListVersionKey, ""))) {
         if (var2.exists()) {
            this.mFileLock.doFileOperateion(var2, this, 1);
         } else {
            this.setMD5ClearFlag(true);
         }
      }

      if (UMUtils.isMainProgress(this.mAppContext)) {
         ImprintHandler.getImprintService(this.mAppContext).registPreProcessCallback(this.mEventListKey, this);
         ImprintHandler.getImprintService(this.mAppContext).registImprintCallback(this.mEventListVersionKey, this);
      }
   }

   public void setMD5ClearFlag(boolean var1) {
   }

   @Override
   public String toString() {
      if (!TextUtils.isEmpty(this.mEventListName) && !TextUtils.isEmpty(this.mEventListKey)) {
         StringBuilder var1 = new StringBuilder("[");
         StringBuilder var2 = new StringBuilder();
         var2.append("EventListName:");
         var2.append(this.mEventListName);
         var2.append(",");
         var1.append(var2.toString());
         var2 = new StringBuilder();
         var2.append("listKey:");
         var2.append(this.mEventListKey);
         var2.append(",");
         var1.append(var2.toString());
         if (!TextUtils.isEmpty(this.mEventList)) {
            var2 = new StringBuilder();
            var2.append("listKeyValue:");
            var2.append(this.mEventList);
            var2.append("]");
            var1.append(var2.toString());
         } else {
            var1.append("listKeyValue:empty,");
         }

         if (!TextUtils.isEmpty(this.mEventListVersionKey)) {
            var2 = new StringBuilder();
            var2.append("listKeyVer:");
            var2.append(this.mEventListVersionKey);
            var2.append("]");
            var1.append(var2.toString());
         } else {
            var1.append("listKeyVer:empty]");
         }

         return var1.toString();
      } else {
         return "Uninitialized EventList.";
      }
   }
}
