package com.umeng.commonsdk.debug;

import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import com.umeng.commonsdk.UMConfigure;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONObject;

public class UMLog {
   private static final String AQ = "├───────────────────解决方案─────────────────────────────────────────────────────────────────────────────";
   private static final String BOTTOM_BORDER = "└────────────────────────────────────────────────────────────────────────────────────────────────────────────────";
   private static final char BOTTOM_LEFT_CORNER = '└';
   private static final String DOUBLE_DIVIDER = "────────────────────────────────────────────────────────";
   private static final String DOUBLE_DIVIDER_AQ = "───────────────────问题─────────────────────";
   private static final char HORIZONTAL_LINE = '│';
   private static final String INDENT = "     ";
   private static final int JSON_INDENT = 2;
   private static final int KEYLENGTH = 10;
   private static final String MIDDLE_BORDER = "├┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄";
   private static final char MIDDLE_CORNER = '├';
   private static final String SINGLE_DIVIDER = "┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄";
   private static final String SINGLE_DIVIDER_AQ = "───────────────────解决方案─────────────────────";
   private static final String TAG = "UMLog";
   private static final String TOP_BORDER = "┌────────────────────────────────────────────────────────────────────────────────────────────────────────────────";
   private static final String TOP_BORDER_AQ = "┌───────────────────问题─────────────────────────────────────────────────────────────────────────────";
   private static final char TOP_LEFT_CORNER = '┌';

   public static void aq(int var0, String var1, String var2) {
      try {
         if (!UMConfigure.isDebugLog()) {
            return;
         }

         UInterface var3 = getLogger(var0);
         var3.log("UMLog", "┌───────────────────问题─────────────────────────────────────────────────────────────────────────────");
         StringBuilder var4 = new StringBuilder();
         var4.append("│     ");
         var4.append(var1);
         var3.log("UMLog", var4.toString());
         var3.log("UMLog", "├───────────────────解决方案─────────────────────────────────────────────────────────────────────────────");
         StringBuilder var6 = new StringBuilder();
         var6.append("│     ");
         var6.append(var2);
         var3.log("UMLog", var6.toString());
         var3.log("UMLog", "└────────────────────────────────────────────────────────────────────────────────────────────────────────────────");
      } catch (Exception var5) {
      }
   }

   public static void aq(String var0, int var1, String var2) {
      aq(null, var0, var1, var2);
   }

   public static void aq(String var0, int var1, String var2, String var3) {
      try {
         if (!UMConfigure.isDebugLog()) {
            return;
         }

         UInterface var4 = getLogger(var1);
         StringBuilder var5 = new StringBuilder();
         var5.append("UMLog_");
         var5.append(var0);
         var0 = var5.toString();
         var4.log(var0, "┌───────────────────问题─────────────────────────────────────────────────────────────────────────────");
         var5 = new StringBuilder();
         var5.append("│     ");
         var5.append(var2);
         var4.log(var0, var5.toString());
         var4.log(var0, "├───────────────────解决方案─────────────────────────────────────────────────────────────────────────────");
         StringBuilder var8 = new StringBuilder();
         var8.append("│     ");
         var8.append(var3);
         var4.log(var0, var8.toString());
         var4.log(var0, "└────────────────────────────────────────────────────────────────────────────────────────────────────────────────");
      } catch (Exception var6) {
      }
   }

   public static void aq(String var0, int var1, String var2, String[] var3, String[] var4, String[] var5, String[] var6) {
      aq(null, var0, var1, var2, var3, var4, var5, var6);
   }

   public static void aq(String var0, String var1, int var2, String var3) {
      aq(var0, var1, var2, var3, null, null, null, null);
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   public static void aq(String var0, String var1, int var2, String var3, String[] var4, String[] var5, String[] var6, String[] var7) {
      try {
         if (!UMConfigure.isDebugLog()) {
            return;
         }
      } catch (Exception var21) {
         boolean var10001 = false;
         return;
      }

      label126: {
         label125: {
            try {
               if (TextUtils.isEmpty(var0)) {
                  break label125;
               }
            } catch (Exception var20) {
               boolean var28 = false;
               return;
            }

            try {
               StringBuilder var9 = new StringBuilder();
               var9.append("UMLog_");
               var9.append(var0);
               var0 = var9.toString();
               break label126;
            } catch (Exception var19) {
               boolean var29 = false;
               return;
            }
         }

         var0 = "UMLog";
      }

      try {
         if (TextUtils.isEmpty(var1) || TextUtils.isEmpty(var3)) {
            return;
         }

         var1 = var1.split(var3);
      } catch (Exception var18) {
         boolean var30 = false;
         return;
      }

      if (var1 != null) {
         try {
            if (var1.length < 2) {
               return;
            }
         } catch (Exception var17) {
            boolean var31 = false;
            return;
         }

         label110:
         if (var4 != null) {
            try {
               if (var4.length <= 0) {
                  break label110;
               }
            } catch (Exception var16) {
               boolean var32 = false;
               return;
            }

            label105:
            if (var5 != null) {
               try {
                  if (var5.length <= 0) {
                     break label105;
                  }
               } catch (Exception var15) {
                  boolean var33 = false;
                  return;
               }

               int var8 = 0;

               while (true) {
                  try {
                     if (var8 >= var4.length || var8 >= var5.length) {
                        break;
                     }

                     var1[0] = var1[0].replace(var4[var8], var5[var8]);
                  } catch (Exception var14) {
                     boolean var34 = false;
                     return;
                  }

                  var8++;
               }
            }
         }

         label89:
         if (var6 != null) {
            try {
               if (var6.length <= 0) {
                  break label89;
               }
            } catch (Exception var13) {
               boolean var35 = false;
               return;
            }

            label84:
            if (var7 != null) {
               try {
                  if (var7.length <= 0) {
                     break label84;
                  }
               } catch (Exception var12) {
                  boolean var36 = false;
                  return;
               }

               int var27 = 0;

               while (true) {
                  try {
                     if (var27 >= var6.length || var27 >= var7.length) {
                        break;
                     }

                     var1[1] = var1[1].replace(var6[var27], var7[var27]);
                  } catch (Exception var11) {
                     boolean var37 = false;
                     return;
                  }

                  var27++;
               }
            }
         }

         try {
            UInterface var24 = getLogger(var2);
            var24.log(var0, "┌───────────────────问题─────────────────────────────────────────────────────────────────────────────");
            StringBuilder var25 = new StringBuilder();
            var25.append("│     ");
            var25.append(var1[0]);
            var24.log(var0, var25.toString());
            var24.log(var0, "├───────────────────解决方案─────────────────────────────────────────────────────────────────────────────");
            StringBuilder var26 = new StringBuilder();
            var26.append("│     ");
            var26.append(var1[1]);
            var24.log(var0, var26.toString());
            var24.log(var0, "└────────────────────────────────────────────────────────────────────────────────────────────────────────────────");
         } catch (Exception var10) {
            boolean var38 = false;
         }
      }
   }

   public static void bundle(int var0, Bundle var1) {
      bundle(null, var0, var1);
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   public static void bundle(String var0, int var1, Bundle var2) {
      try {
         if (!UMConfigure.isDebugLog()) {
            return;
         }
      } catch (Exception var12) {
         boolean var10001 = false;
         return;
      }

      label61: {
         label60: {
            try {
               if (TextUtils.isEmpty(var0)) {
                  break label60;
               }
            } catch (Exception var11) {
               boolean var15 = false;
               return;
            }

            try {
               StringBuilder var3 = new StringBuilder();
               var3.append("UMLog_");
               var3.append(var0);
               var0 = var3.toString();
               break label61;
            } catch (Exception var10) {
               boolean var16 = false;
               return;
            }
         }

         var0 = "UMLog";
      }

      if (var2 != null) {
         UInterface var5;
         Iterator var14;
         try {
            var5 = getLogger(var1);
            var5.log(var0, "┌────────────────────────────────────────────────────────────────────────────────────────────────────────────────");
            var5.log(var0, "│key│value");
            var5.log(var0, "├┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄");
            var14 = var2.keySet().iterator();
         } catch (Exception var8) {
            boolean var17 = false;
            return;
         }

         while (true) {
            try {
               if (!var14.hasNext()) {
                  break;
               }

               String var6 = (String)var14.next();
               if (!TextUtils.isEmpty(var6) && var2.get(var6) != null) {
                  StringBuilder var4 = new StringBuilder();
                  var4.append('│');
                  var4.append(var6);
                  var4.append('│');
                  var4.append(var2.get(var6).toString());
                  var5.log(var0, var4.toString());
                  var5.log(var0, "├┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄");
               }
            } catch (Exception var9) {
               boolean var18 = false;
               return;
            }
         }

         try {
            var5.log(var0, "└────────────────────────────────────────────────────────────────────────────────────────────────────────────────");
         } catch (Exception var7) {
            boolean var19 = false;
         }
      }
   }

   public static UInterface getLogger(int var0) {
      Object var1;
      if (var0 != 0) {
         if (var0 != 1) {
            if (var0 != 2) {
               if (var0 != 3) {
                  var1 = new D();
               } else {
                  var1 = new D();
               }
            } else {
               var1 = new I();
            }
         } else {
            var1 = new W();
         }
      } else {
         var1 = new E();
      }

      return (UInterface)var1;
   }

   public static void jsonArry(String var0, JSONArray var1) {
      try {
         if (!UMConfigure.isDebugLog()) {
            return;
         }

         StringBuilder var2 = new StringBuilder();
         var2.append("UMLog_");
         var2.append(var0);
         Log.e(var2.toString(), var1.toString(2));
      } catch (Exception var3) {
      }
   }

   public static void jsonArry(JSONArray var0) {
      try {
         if (!UMConfigure.isDebugLog()) {
            return;
         }

         Log.e("UMLog", var0.toString(2));
      } catch (Exception var1) {
      }
   }

   public static void jsonObject(String var0, JSONObject var1) {
      try {
         if (!UMConfigure.isDebugLog()) {
            return;
         }

         StringBuilder var2 = new StringBuilder();
         var2.append("UMLog_");
         var2.append(var0);
         Log.e(var2.toString(), var1.toString(2));
      } catch (Exception var3) {
      }
   }

   public static void jsonObject(JSONObject var0) {
      try {
         if (!UMConfigure.isDebugLog()) {
            return;
         }

         Log.e("UMLog", var0.toString(2));
      } catch (Exception var1) {
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   public static void mutlInfo(int var0, String... var1) {
      try {
         if (!UMConfigure.isDebugLog()) {
            return;
         }
      } catch (Exception var11) {
         boolean var10001 = false;
         return;
      }

      int var2;
      UInterface var4;
      try {
         var2 = var1.length;
         var4 = getLogger(var0);
      } catch (Exception var10) {
         boolean var13 = false;
         return;
      }

      var0 = 0;
      if (var2 == 1) {
         try {
            var4.log("UMLog", var1[0]);
         } catch (Exception var5) {
            boolean var14 = false;
         }
      } else if (var2 >= 2) {
         try {
            var4.log("UMLog", "┌────────────────────────────────────────────────────────────────────────────────────────────────────────────────");
         } catch (Exception var9) {
            boolean var15 = false;
            return;
         }

         for (; var0 < var2; var0++) {
            try {
               StringBuilder var3 = new StringBuilder();
               var3.append("│     ");
               var3.append(var1[var0]);
               var4.log("UMLog", var3.toString());
            } catch (Exception var8) {
               boolean var16 = false;
               return;
            }

            if (var0 != var2 - 1) {
               try {
                  var4.log("UMLog", "├┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄");
               } catch (Exception var7) {
                  boolean var17 = false;
                  return;
               }
            }
         }

         try {
            var4.log("UMLog", "└────────────────────────────────────────────────────────────────────────────────────────────────────────────────");
         } catch (Exception var6) {
            boolean var18 = false;
         }
      }
   }

   public static void mutlInfo(String var0, int var1, String var2) {
      mutlInfo(null, var0, var1, var2);
   }

   public static void mutlInfo(String var0, int var1, String var2, String[] var3, String[] var4) {
      mutlInfo(null, var0, var1, var2, var3, var4);
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   public static void mutlInfo(String var0, int var1, String... var2) {
      try {
         if (!UMConfigure.isDebugLog()) {
            return;
         }
      } catch (Exception var12) {
         boolean var10001 = false;
         return;
      }

      int var3;
      UInterface var4;
      String var15;
      try {
         var3 = var2.length;
         var4 = getLogger(var1);
         StringBuilder var5 = new StringBuilder();
         var5.append("UMLog_");
         var5.append(var0);
         var15 = var5.toString();
      } catch (Exception var11) {
         boolean var16 = false;
         return;
      }

      var1 = 0;
      if (var3 == 1) {
         try {
            var4.log(var15, var2[0]);
         } catch (Exception var6) {
            boolean var17 = false;
         }
      } else if (var3 >= 2) {
         try {
            var4.log(var15, "┌────────────────────────────────────────────────────────────────────────────────────────────────────────────────");
         } catch (Exception var10) {
            boolean var18 = false;
            return;
         }

         for (; var1 < var3; var1++) {
            try {
               StringBuilder var13 = new StringBuilder();
               var13.append("│     ");
               var13.append(var2[var1]);
               var4.log(var15, var13.toString());
            } catch (Exception var9) {
               boolean var19 = false;
               return;
            }

            if (var1 != var3 - 1) {
               try {
                  var4.log(var15, "├┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄");
               } catch (Exception var8) {
                  boolean var20 = false;
                  return;
               }
            }
         }

         try {
            var4.log(var15, "└────────────────────────────────────────────────────────────────────────────────────────────────────────────────");
         } catch (Exception var7) {
            boolean var21 = false;
         }
      }
   }

   public static void mutlInfo(String var0, String var1, int var2, String var3) {
      mutlInfo(var0, var1, var2, var3, null, null);
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   public static void mutlInfo(String var0, String var1, int var2, String var3, String[] var4, String[] var5) {
      try {
         if (!UMConfigure.isDebugLog()) {
            return;
         }
      } catch (Exception var15) {
         boolean var10001 = false;
         return;
      }

      label130: {
         label129: {
            try {
               if (TextUtils.isEmpty(var0)) {
                  break label129;
               }
            } catch (Exception var21) {
               boolean var28 = false;
               return;
            }

            try {
               StringBuilder var8 = new StringBuilder();
               var8.append("UMLog_");
               var8.append(var0);
               var0 = var8.toString();
               break label130;
            } catch (Exception var14) {
               boolean var29 = false;
               return;
            }
         }

         var0 = "UMLog";
      }

      try {
         if (TextUtils.isEmpty(var1)) {
            return;
         }
      } catch (Exception var13) {
         boolean var30 = false;
         return;
      }

      byte var7;
      String var27;
      var7 = 0;
      var27 = var1;
      label122:
      if (var4 != null) {
         var27 = var1;

         try {
            if (var4.length <= 0) {
               break label122;
            }
         } catch (Exception var20) {
            boolean var31 = false;
            return;
         }

         var27 = var1;
         label116:
         if (var5 != null) {
            var27 = var1;

            try {
               if (var5.length <= 0) {
                  break label116;
               }
            } catch (Exception var19) {
               boolean var32 = false;
               return;
            }

            int var6 = 0;

            while (true) {
               var27 = var1;

               try {
                  if (var6 >= var4.length) {
                     break;
                  }
               } catch (Exception var18) {
                  boolean var33 = false;
                  return;
               }

               var27 = var1;

               try {
                  if (var6 >= var5.length) {
                     break;
                  }

                  var1 = var1.replace(var4[var6], var5[var6]);
               } catch (Exception var17) {
                  boolean var34 = false;
                  return;
               }

               var6++;
            }
         }
      }

      try {
         var23 = getLogger(var2);
         if (TextUtils.isEmpty(var3)) {
            var23.log(var0, var27);
            return;
         }
      } catch (Exception var16) {
         boolean var35 = false;
         return;
      }

      try {
         var3 = var27.split(var3);
      } catch (Exception var12) {
         boolean var36 = false;
         return;
      }

      if (var3 != null) {
         try {
            var23.log(var0, "┌────────────────────────────────────────────────────────────────────────────────────────────────────────────────");
         } catch (Exception var11) {
            boolean var37 = false;
            return;
         }

         var2 = var7;

         while (true) {
            try {
               if (var2 >= var3.length) {
                  break;
               }

               StringBuilder var26 = new StringBuilder();
               var26.append("│     ");
               var26.append(var3[var2]);
               var23.log(var0, var26.toString());
               if (var2 != var3.length - 1) {
                  var23.log(var0, "├┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄");
               }
            } catch (Exception var10) {
               boolean var38 = false;
               return;
            }

            var2++;
         }

         try {
            var23.log(var0, "└────────────────────────────────────────────────────────────────────────────────────────────────────────────────");
         } catch (Exception var9) {
            boolean var39 = false;
         }
      }
   }
}
