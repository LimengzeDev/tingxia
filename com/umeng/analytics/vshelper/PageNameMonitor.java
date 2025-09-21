package com.umeng.analytics.vshelper;

public class PageNameMonitor implements com.umeng.analytics.vshelper.a {
   private static String currentActivity;
   private static String currentCustomPage;
   private static Object lock = new Object();

   private PageNameMonitor() {
   }

   public static PageNameMonitor getInstance() {
      return PageNameMonitor.a.a;
   }

   @Override
   public void activityPause(String param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 00: getstatic com/umeng/analytics/vshelper/PageNameMonitor.lock Ljava/lang/Object;
      // 03: astore 2
      // 04: aload 2
      // 05: monitorenter
      // 06: aconst_null
      // 07: putstatic com/umeng/analytics/vshelper/PageNameMonitor.currentActivity Ljava/lang/String;
      // 0a: aload 2
      // 0b: monitorexit
      // 0c: return
      // 0d: astore 1
      // 0e: aload 2
      // 0f: monitorexit
      // 10: aload 1
      // 11: athrow
   }

   @Override
   public void activityResume(String param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 00: getstatic com/umeng/analytics/vshelper/PageNameMonitor.lock Ljava/lang/Object;
      // 03: astore 2
      // 04: aload 2
      // 05: monitorenter
      // 06: aload 1
      // 07: putstatic com/umeng/analytics/vshelper/PageNameMonitor.currentActivity Ljava/lang/String;
      // 0a: aload 2
      // 0b: monitorexit
      // 0c: return
      // 0d: astore 1
      // 0e: aload 2
      // 0f: monitorexit
      // 10: aload 1
      // 11: athrow
   }

   @Override
   public void customPageBegin(String param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 00: getstatic com/umeng/analytics/vshelper/PageNameMonitor.lock Ljava/lang/Object;
      // 03: astore 2
      // 04: aload 2
      // 05: monitorenter
      // 06: aload 1
      // 07: putstatic com/umeng/analytics/vshelper/PageNameMonitor.currentCustomPage Ljava/lang/String;
      // 0a: aload 2
      // 0b: monitorexit
      // 0c: return
      // 0d: astore 1
      // 0e: aload 2
      // 0f: monitorexit
      // 10: aload 1
      // 11: athrow
   }

   @Override
   public void customPageEnd(String param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 00: getstatic com/umeng/analytics/vshelper/PageNameMonitor.lock Ljava/lang/Object;
      // 03: astore 1
      // 04: aload 1
      // 05: monitorenter
      // 06: aconst_null
      // 07: putstatic com/umeng/analytics/vshelper/PageNameMonitor.currentCustomPage Ljava/lang/String;
      // 0a: aload 1
      // 0b: monitorexit
      // 0c: return
      // 0d: astore 2
      // 0e: aload 1
      // 0f: monitorexit
      // 10: aload 2
      // 11: athrow
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public String getCurrenPageName() {
      Object var1 = lock;
      synchronized (var1){} // $VF: monitorenter 

      Throwable var10000;
      label206: {
         String var2;
         try {
            var2 = currentCustomPage;
         } catch (Throwable var44) {
            var10000 = var44;
            boolean var10001 = false;
            break label206;
         }

         if (var2 != null) {
            label194:
            try {
               // $VF: monitorexit
               return var2;
            } catch (Throwable var40) {
               var10000 = var40;
               boolean var47 = false;
               break label194;
            }
         } else {
            label202: {
               try {
                  var2 = currentActivity;
               } catch (Throwable var43) {
                  var10000 = var43;
                  boolean var48 = false;
                  break label202;
               }

               if (var2 != null) {
                  label196:
                  try {
                     // $VF: monitorexit
                     return var2;
                  } catch (Throwable var41) {
                     var10000 = var41;
                     boolean var49 = false;
                     break label196;
                  }
               } else {
                  label198:
                  try {
                     // $VF: monitorexit
                     return null;
                  } catch (Throwable var42) {
                     var10000 = var42;
                     boolean var50 = false;
                     break label198;
                  }
               }
            }
         }
      }

      while (true) {
         Throwable var46 = var10000;

         try {
            // $VF: monitorexit
            throw var46;
         } catch (Throwable var39) {
            var10000 = var39;
            boolean var51 = false;
            continue;
         }
      }
   }

   private static class a {
      private static final PageNameMonitor a = new PageNameMonitor();
   }
}
