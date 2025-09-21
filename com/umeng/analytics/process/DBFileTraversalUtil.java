package com.umeng.analytics.process;

import com.umeng.commonsdk.debug.UMRTLog;
import com.umeng.commonsdk.utils.FileLockCallback;
import com.umeng.commonsdk.utils.FileLockUtil;
import java.io.File;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class DBFileTraversalUtil {
   private static ExecutorService a = Executors.newSingleThreadExecutor();
   private static FileLockUtil b = new FileLockUtil();

   public static void traverseDBFiles(String var0, FileLockCallback var1, DBFileTraversalUtil.a var2) {
      File var3 = new File(var0);
      if (var3.exists() && var3.isDirectory()) {
         a.execute(
            new Runnable(var3, var1, var2) {
               final File a;
               final FileLockCallback b;
               final DBFileTraversalUtil.a c;

               {
                  this.a = var1;
                  this.b = var2;
                  this.c = var3;
               }

               // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
               // $VF: Could not inline inconsistent finally blocks
               // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
               @Override
               public void run() {
                  label175: {
                     int var2;
                     File[] var5;
                     try {
                        var5 = this.a.listFiles();
                        var2 = var5.length;
                     } catch (Throwable var25) {
                        boolean var10001 = false;
                        break label175;
                     }

                     for (int var1 = 0; var1 < var2; var1++) {
                        File var3 = var5[var1];

                        try {
                           if (var3.getName().endsWith(".db")) {
                              DBFileTraversalUtil.b.doFileOperateion(var3, this.b);
                              StringBuilder var4 = new StringBuilder();
                              var4.append("--->>> file: ");
                              var4.append(var3.getName());
                              UMRTLog.i("MobclickRT", var4.toString());
                           }
                        } catch (Throwable var24) {
                           boolean var27 = false;
                           break label175;
                        }
                     }

                     DBFileTraversalUtil.a var26;
                     try {
                        var26 = this.c;
                     } catch (Throwable var23) {
                        boolean var28 = false;
                        break label175;
                     }

                     if (var26 != null) {
                        label152:
                        try {
                           var26.a();
                        } catch (Throwable var22) {
                           boolean var29 = false;
                           break label152;
                        }
                     }
                  }

                  UMRTLog.i("MobclickRT", "--->>> end *** ");
               }
            }
         );
      }
   }

   public interface a {
      void a();
   }
}
