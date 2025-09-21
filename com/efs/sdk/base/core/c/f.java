package com.efs.sdk.base.core.c;

import android.content.Context;
import com.efs.sdk.base.core.controller.ControllerCenter;
import com.efs.sdk.base.core.util.Log;
import java.io.File;
import java.io.FileOutputStream;
import java.nio.channels.FileLock;

public final class f {
   static FileLock b;
   volatile int a = 0;

   private f() {
      this.a(ControllerCenter.getGlobalEnvStruct().mAppContext);
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private void a(Context var1) {
      synchronized (this){} // $VF: monitorenter 

      try {
         Log.w("efs.send_log", "tryFileLock start! ");
         this.a = 1;
         Runnable var3 = new Runnable(this, var1) {
            final Context a;
            final f b;

            {
               this.b = var1;
               this.a = var2;
            }

            @Override
            public final void run() {
               try {
                  File var2 = com.efs.sdk.base.core.util.a.a(this.a);
                  if (!var2.exists()) {
                     var2.mkdirs();
                  }

                  StringBuilder var3 = new StringBuilder();
                  var3.append(var2.getPath());
                  var3.append(File.separator);
                  var3.append("sendlock");
                  File var5 = new File(var3.toString());
                  if (!var5.exists()) {
                     var5.createNewFile();
                  }

                  do {
                     FileOutputStream var7 = new FileOutputStream(var5);
                     var8 = var7.getChannel().lock();
                     f.b = var8;
                  } while (!var8.isValid());

                  StringBuilder var6 = new StringBuilder("tryFileLock sendlock sucess! processname: ");
                  var6.append(com.efs.sdk.base.core.util.d.b());
                  Log.w("efs.send_log", var6.toString());
                  this.b.a = 2;
               } catch (Exception var4) {
                  StringBuilder var1 = new StringBuilder("tryFileLock fail! ");
                  var1.append(var4.getMessage());
                  Log.w("efs.send_log", var1.toString());
                  this.b.a = 0;
               }
            }
         };
         Thread var2 = new Thread(var3);
         var2.start();
      } finally {
         // $VF: monitorexit
      }
   }

   public final boolean a() {
      if (this.a == 2) {
         return true;
      } else {
         if (this.a == 0) {
            this.a(ControllerCenter.getGlobalEnvStruct().mAppContext);
         }

         return false;
      }
   }

   public static final class a {
      private static final f a = new f((byte)0);
   }
}
