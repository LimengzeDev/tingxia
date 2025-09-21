package com.umeng.commonsdk.statistics.common;

import android.text.TextUtils;
import android.util.Log;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.Formatter;
import java.util.Locale;

public class MLog {
   public static boolean DEBUG;
   private static final int LEVEL_DEBUG = 2;
   private static final int LEVEL_ERROR = 5;
   private static final int LEVEL_INFO = 3;
   private static final int LEVEL_VERBOSE = 1;
   private static final int LEVEL_WARN = 4;
   private static int LOG_MAXLENGTH;
   private static String TAG;

   private MLog() {
   }

   public static void d(String var0) {
      d(TAG, var0, null);
   }

   public static void d(String var0, String var1, Throwable var2) {
      if (DEBUG) {
         print(2, var0, var1, var2);
      }
   }

   public static void d(String var0, Throwable var1) {
      d(TAG, var0, var1);
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static void d(String var0, Object... var1) {
      String var2 = "";

      Throwable var10000;
      label93: {
         try {
            if (var0.contains("%")) {
               Formatter var17 = new Formatter();
               var0 = var17.format(var0, var1).toString();
               d(TAG, var0, null);
               return;
            }
         } catch (Throwable var14) {
            var10000 = var14;
            boolean var10001 = false;
            break label93;
         }

         if (var1 != null) {
            try {
               var2 = (String)var1[0];
            } catch (Throwable var13) {
               var10000 = var13;
               boolean var18 = false;
               break label93;
            }
         }

         label81:
         try {
            d(var0, var2, null);
            return;
         } catch (Throwable var12) {
            var10000 = var12;
            boolean var19 = false;
            break label81;
         }
      }

      Throwable var15 = var10000;
      e(var15);
   }

   public static void d(Throwable var0) {
      d(TAG, null, var0);
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static void d(Locale var0, String var1, Object... var2) {
      try {
         Formatter var3 = new Formatter(var0);
         String var6 = var3.format(var1, var2).toString();
         d(TAG, var6, null);
      } catch (Throwable var5) {
         e(var5);
         return;
      }
   }

   public static void e(String var0) {
      e(TAG, var0, null);
   }

   public static void e(String var0, String var1, Throwable var2) {
      if (DEBUG) {
         print(5, var0, var1, var2);
      }
   }

   public static void e(String var0, Throwable var1) {
      e(TAG, var0, var1);
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static void e(String var0, Object... var1) {
      String var2 = "";

      Throwable var10000;
      label93: {
         try {
            if (var0.contains("%")) {
               Formatter var17 = new Formatter();
               var0 = var17.format(var0, var1).toString();
               e(TAG, var0, null);
               return;
            }
         } catch (Throwable var14) {
            var10000 = var14;
            boolean var10001 = false;
            break label93;
         }

         if (var1 != null) {
            try {
               var2 = (String)var1[0];
            } catch (Throwable var13) {
               var10000 = var13;
               boolean var18 = false;
               break label93;
            }
         }

         label81:
         try {
            e(var0, var2, null);
            return;
         } catch (Throwable var12) {
            var10000 = var12;
            boolean var19 = false;
            break label81;
         }
      }

      Throwable var15 = var10000;
      e(var15);
   }

   public static void e(Throwable var0) {
      e(TAG, null, var0);
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static void e(Locale var0, String var1, Object... var2) {
      try {
         Formatter var3 = new Formatter(var0);
         String var6 = var3.format(var1, var2).toString();
         e(TAG, var6, null);
      } catch (Throwable var5) {
         e(var5);
         return;
      }
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static String getStackTrace(Throwable var0) {
      PrintWriter var2 = null;
      boolean var28 = false /* VF: Semaphore variable */;

      StringWriter var36;
      try {
         var28 = true;
         var36 = new StringWriter();
         var28 = false;
      } finally {
         if (var28) {
            Object var34 = null;
            var36 = var2;
            if (var2 != null) {
               label183:
               try {
                  var36.close();
               } finally {
                  break label183;
               }
            }

            if (var34 != null) {
               var34.close();
            }

            return "";
         }
      }

      try {
         var2 = new PrintWriter(var36);
      } finally {
         ;
      }

      try {
         var0.printStackTrace(var2);
         var2.flush();
         var36.flush();
         var35 = var36.toString();
      } finally {
         ;
      }

      label189:
      try {
         var36.close();
      } finally {
         break label189;
      }

      var2.close();
      return var35;
   }

   public static void i(String var0) {
      i(TAG, var0, null);
   }

   public static void i(String var0, String var1, Throwable var2) {
      if (DEBUG) {
         print(3, var0, var1, var2);
      }
   }

   public static void i(String var0, Throwable var1) {
      i(TAG, var0, var1);
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static void i(String var0, Object... var1) {
      String var2 = "";

      Throwable var10000;
      label93: {
         try {
            if (var0.contains("%")) {
               Formatter var17 = new Formatter();
               var0 = var17.format(var0, var1).toString();
               i(TAG, var0, null);
               return;
            }
         } catch (Throwable var14) {
            var10000 = var14;
            boolean var10001 = false;
            break label93;
         }

         if (var1 != null) {
            try {
               var2 = (String)var1[0];
            } catch (Throwable var13) {
               var10000 = var13;
               boolean var18 = false;
               break label93;
            }
         }

         label81:
         try {
            i(var0, var2, null);
            return;
         } catch (Throwable var12) {
            var10000 = var12;
            boolean var19 = false;
            break label81;
         }
      }

      Throwable var15 = var10000;
      e(var15);
   }

   public static void i(Throwable var0) {
      i(TAG, null, var0);
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static void i(Locale var0, String var1, Object... var2) {
      try {
         Formatter var3 = new Formatter(var0);
         String var6 = var3.format(var1, var2).toString();
         i(TAG, var6, null);
      } catch (Throwable var5) {
         e(var5);
         return;
      }
   }

   private static void print(int var0, String var1, String var2, Throwable var3) {
      if (!TextUtils.isEmpty(var2)) {
         int var7 = var2.length();
         int var4 = LOG_MAXLENGTH;
         int var6 = 0;
         int var5 = 0;

         while (var6 < 100) {
            if (var7 <= var4) {
               if (var0 != 1) {
                  if (var0 != 2) {
                     if (var0 != 3) {
                        if (var0 != 4) {
                           if (var0 == 5) {
                              Log.e(var1, var2.substring(var5, var7));
                           }
                        } else {
                           Log.w(var1, var2.substring(var5, var7));
                        }
                     } else {
                        Log.i(var1, var2.substring(var5, var7));
                     }
                  } else {
                     Log.d(var1, var2.substring(var5, var7));
                  }
               } else {
                  Log.v(var1, var2.substring(var5, var7));
               }
               break;
            }

            if (var0 != 1) {
               if (var0 != 2) {
                  if (var0 != 3) {
                     if (var0 != 4) {
                        if (var0 == 5) {
                           Log.e(var1, var2.substring(var5, var4));
                        }
                     } else {
                        Log.w(var1, var2.substring(var5, var4));
                     }
                  } else {
                     Log.i(var1, var2.substring(var5, var4));
                  }
               } else {
                  Log.d(var1, var2.substring(var5, var4));
               }
            } else {
               Log.v(var1, var2.substring(var5, var4));
            }

            int var8 = LOG_MAXLENGTH;
            var6++;
            var5 = var4;
            var4 += var8;
         }
      }

      if (var3 != null) {
         var2 = getStackTrace(var3);
         if (!TextUtils.isEmpty(var2)) {
            if (var0 != 1) {
               if (var0 != 2) {
                  if (var0 != 3) {
                     if (var0 != 4) {
                        if (var0 == 5) {
                           Log.e(var1, var2);
                        }
                     } else {
                        Log.w(var1, var2);
                     }
                  } else {
                     Log.i(var1, var2);
                  }
               } else {
                  Log.d(var1, var2);
               }
            } else {
               Log.v(var1, var2);
            }
         }
      }
   }

   public static void v(String var0) {
      v(TAG, var0, null);
   }

   public static void v(String var0, String var1, Throwable var2) {
      if (DEBUG) {
         print(1, var0, var1, var2);
      }
   }

   public static void v(String var0, Throwable var1) {
      v(TAG, var0, var1);
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static void v(String var0, Object... var1) {
      String var2 = "";

      Throwable var10000;
      label93: {
         try {
            if (var0.contains("%")) {
               Formatter var17 = new Formatter();
               var0 = var17.format(var0, var1).toString();
               v(TAG, var0, null);
               return;
            }
         } catch (Throwable var14) {
            var10000 = var14;
            boolean var10001 = false;
            break label93;
         }

         if (var1 != null) {
            try {
               var2 = (String)var1[0];
            } catch (Throwable var13) {
               var10000 = var13;
               boolean var18 = false;
               break label93;
            }
         }

         label81:
         try {
            v(var0, var2, null);
            return;
         } catch (Throwable var12) {
            var10000 = var12;
            boolean var19 = false;
            break label81;
         }
      }

      Throwable var15 = var10000;
      e(var15);
   }

   public static void v(Throwable var0) {
      v(TAG, null, var0);
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static void v(Locale var0, String var1, Object... var2) {
      try {
         Formatter var3 = new Formatter(var0);
         String var6 = var3.format(var1, var2).toString();
         v(TAG, var6, null);
      } catch (Throwable var5) {
         e(var5);
         return;
      }
   }

   public static void w(String var0) {
      w(TAG, var0, null);
   }

   public static void w(String var0, String var1, Throwable var2) {
      if (DEBUG) {
         print(4, var0, var1, var2);
      }
   }

   public static void w(String var0, Throwable var1) {
      w(TAG, var0, var1);
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static void w(String var0, Object... var1) {
      String var2 = "";

      Throwable var10000;
      label93: {
         try {
            if (var0.contains("%")) {
               Formatter var17 = new Formatter();
               var0 = var17.format(var0, var1).toString();
               w(TAG, var0, null);
               return;
            }
         } catch (Throwable var14) {
            var10000 = var14;
            boolean var10001 = false;
            break label93;
         }

         if (var1 != null) {
            try {
               var2 = (String)var1[0];
            } catch (Throwable var13) {
               var10000 = var13;
               boolean var18 = false;
               break label93;
            }
         }

         label81:
         try {
            w(var0, var2, null);
            return;
         } catch (Throwable var12) {
            var10000 = var12;
            boolean var19 = false;
            break label81;
         }
      }

      Throwable var15 = var10000;
      e(var15);
   }

   public static void w(Throwable var0) {
      w(TAG, null, var0);
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static void w(Locale var0, String var1, Object... var2) {
      try {
         Formatter var3 = new Formatter(var0);
         String var6 = var3.format(var1, var2).toString();
         w(TAG, var6, null);
      } catch (Throwable var5) {
         e(var5);
         return;
      }
   }
}
