package org.litepal.util;

import android.text.TextUtils;
import java.io.IOException;
import java.util.Collection;
import java.util.Iterator;
import java.util.Locale;
import org.litepal.LitePalApplication;
import org.litepal.exceptions.LitePalSupportException;
import org.litepal.parser.LitePalAttr;

public class BaseUtility {
   private BaseUtility() {
   }

   public static String capitalize(String var0) {
      if (!TextUtils.isEmpty(var0)) {
         StringBuilder var1 = new StringBuilder();
         var1.append(var0.substring(0, 1).toUpperCase(Locale.US));
         var1.append(var0.substring(1));
         return var1.toString();
      } else {
         if (var0 == null) {
            var0 = null;
         } else {
            var0 = "";
         }

         return var0;
      }
   }

   public static String changeCase(String var0) {
      if (var0 != null) {
         String var1 = LitePalAttr.getInstance().getCases();
         if ("keep".equals(var1)) {
            return var0;
         } else {
            return "upper".equals(var1) ? var0.toUpperCase(Locale.US) : var0.toLowerCase(Locale.US);
         }
      } else {
         return null;
      }
   }

   public static void checkConditionsCorrect(String... var0) {
      if (var0 != null) {
         int var1 = var0.length;
         if (var1 > 0 && var1 != count(var0[0], "?") + 1) {
            throw new LitePalSupportException("The parameters in conditions are incorrect.");
         }
      }
   }

   public static boolean containsIgnoreCases(Collection<String> var0, String var1) {
      boolean var3 = false;
      if (var0 == null) {
         return false;
      } else if (var1 == null) {
         return var0.contains(null);
      } else {
         Iterator var4 = var0.iterator();

         boolean var2;
         while (true) {
            var2 = var3;
            if (!var4.hasNext()) {
               break;
            }

            if (var1.equalsIgnoreCase((String)var4.next())) {
               var2 = true;
               break;
            }
         }

         return var2;
      }
   }

   public static int count(String var0, String var1) {
      boolean var5 = TextUtils.isEmpty(var0);
      int var4 = 0;
      int var2 = 0;
      int var3 = var4;
      if (!var5) {
         var3 = var4;
         if (!TextUtils.isEmpty(var1)) {
            var4 = var0.indexOf(var1);

            while (true) {
               var3 = var2;
               if (var4 == -1) {
                  break;
               }

               var2++;
               var0 = var0.substring(var4 + var1.length());
               var4 = var0.indexOf(var1);
            }
         }
      }

      return var3;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   public static boolean isClassAndMethodExist(String var0, String var1) {
      Exception var10000;
      label33: {
         int var3;
         try {
            var7 = Class.forName(var0).getMethods();
            var3 = var7.length;
         } catch (Exception var6) {
            var10000 = var6;
            boolean var10001 = false;
            break label33;
         }

         int var2 = 0;

         while (true) {
            if (var2 >= var3) {
               return false;
            }

            boolean var4;
            try {
               var4 = var1.equals(var7[var2].getName());
            } catch (Exception var5) {
               var10000 = var5;
               boolean var9 = false;
               break;
            }

            if (var4) {
               return true;
            }

            var2++;
         }
      }

      Exception var8 = var10000;
      var8.printStackTrace();
      return false;
   }

   public static boolean isFieldTypeSupported(String var0) {
      return "boolean".equals(var0)
         || "java.lang.Boolean".equals(var0)
         || "float".equals(var0)
         || "java.lang.Float".equals(var0)
         || "double".equals(var0)
         || "java.lang.Double".equals(var0)
         || "int".equals(var0)
         || "java.lang.Integer".equals(var0)
         || "long".equals(var0)
         || "java.lang.Long".equals(var0)
         || "short".equals(var0)
         || "java.lang.Short".equals(var0)
         || "char".equals(var0)
         || "java.lang.Character".equals(var0)
         || "java.lang.String".equals(var0)
         || "java.util.Date".equals(var0);
   }

   public static boolean isGenericTypeSupported(String var0) {
      if ("java.lang.String".equals(var0)) {
         return true;
      } else if ("java.lang.Integer".equals(var0)) {
         return true;
      } else if ("java.lang.Float".equals(var0)) {
         return true;
      } else if ("java.lang.Double".equals(var0)) {
         return true;
      } else if ("java.lang.Long".equals(var0)) {
         return true;
      } else if ("java.lang.Short".equals(var0)) {
         return true;
      } else {
         return "java.lang.Boolean".equals(var0) ? true : "java.lang.Character".equals(var0);
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   public static boolean isLitePalXMLExists() {
      String[] var3;
      try {
         var3 = LitePalApplication.getContext().getAssets().list("");
      } catch (IOException var6) {
         boolean var10001 = false;
         return false;
      }

      if (var3 != null) {
         int var1;
         try {
            if (var3.length <= 0) {
               return false;
            }

            var1 = var3.length;
         } catch (IOException var5) {
            boolean var7 = false;
            return false;
         }

         for (int var0 = 0; var0 < var1; var0++) {
            boolean var2;
            try {
               var2 = "litepal.xml".equalsIgnoreCase(var3[var0]);
            } catch (IOException var4) {
               boolean var8 = false;
               break;
            }

            if (var2) {
               return true;
            }
         }
      }

      return false;
   }
}
