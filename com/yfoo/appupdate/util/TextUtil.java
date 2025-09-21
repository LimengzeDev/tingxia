package com.yfoo.appupdate.util;

import android.content.Context;
import android.text.TextUtils;
import android.text.format.Formatter;
import java.io.File;
import java.io.FileInputStream;
import java.math.BigDecimal;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class TextUtil {
   private static final String TAG = "TextUtil";

   public static int DaoZhaoText(String var0, String var1, int var2) {
      return var2 >= 0 && var2 <= var0.length() && !"".equals(var0) && !"".equals(var1) ? var0.lastIndexOf(var1, var2) : -1;
   }

   public static String FilteringSuffix(String var0) {
      return filtration(
         filtration(filtration(filtration(filtration(filtration(var0, ".flac", ""), ".mp3", ""), ".wav", ""), ".ape", ""), ".ogg", ""), ".m4a", ""
      );
   }

   public static String ReadTextFile(String var0, String var1) {
      boolean var3 = new File(var0).exists();
      String var4 = "";
      if (!var3) {
         return "";
      } else {
         label27: {
            String var5;
            FileInputStream var6;
            try {
               var6 = new FileInputStream(var0);
               int var2 = var6.available();
               byte[] var11 = new byte[var2];
               var6.read(var11);
               var5 = new String(var11, 0, var2, var1);
            } catch (Exception var9) {
               var10 = var9;
               var1 = var4;
               break label27;
            }

            try {
               var6.close();
               return var5;
            } catch (Exception var8) {
               Exception var12 = var8;

               try {
                  var12.printStackTrace();
                  return var5;
               } catch (Exception var7) {
                  var10 = var7;
                  var1 = var5;
               }
            }
         }

         var10.printStackTrace();
         return var1;
      }
   }

   public static String covertSize(Context var0, long var1) {
      return Formatter.formatFileSize(var0, var1);
   }

   public static String covertSpeed(Context var0, long var1) {
      StringBuilder var3 = new StringBuilder();
      var3.append("size:");
      var3.append(var1);
      LogUtil.D("TextUtil", var3.toString());
      var3 = new StringBuilder();
      var3.append(Formatter.formatFileSize(var0, var1 * 1024L));
      var3.append("/s");
      return var3.toString();
   }

   public static String filtration(String var0, String var1, String var2) {
      if (!"".equals(var1) && !"".equals(var0)) {
         StringBuilder var3 = new StringBuilder();
         var3.append("\\Q");
         var3.append(var1);
         var3.append("\\E");
         return var0.replaceAll(var3.toString(), var2);
      } else {
         return "";
      }
   }

   public static String[] getCentreText(String var0, String var1, String var2) {
      if (!"".equals(var0) && !"".equals(var1) && !"".equals(var2)) {
         StringBuilder var3 = new StringBuilder();
         var3.append("(?<=\\Q");
         var3.append(var1);
         var3.append("\\E).*?(?=\\Q");
         var3.append(var2);
         var3.append("\\E)");
         return regex(var0, var3.toString());
      } else {
         return new String[0];
      }
   }

   public static String getCentreText2(String var0, String var1, String var2) {
      String[] var3 = getCentreText(var0, var1, var2);
      return var3.length > 0 ? var3[0] : "";
   }

   public static String getFileName(String var0) {
      return var0.substring(0, var0.lastIndexOf("."));
   }

   public static String getFileNameSuffix(String var0) {
      String[] var1 = var0.split("\\.");
      return var1[var1.length - 1];
   }

   public static String getTextLeft(String var0, int var1) {
      if (!"".equals(var0) && var1 > 0) {
         String var2 = var0;
         if (var1 <= var0.length()) {
            var2 = var0.substring(0, var1);
         }

         return var2;
      } else {
         return "";
      }
   }

   public static String getTextRight(String var0, int var1) {
      if (!"".equals(var0) && var1 > 0) {
         String var2 = var0;
         if (var1 <= var0.length()) {
            var2 = var0.substring(var0.length() - var1, var0.length());
         }

         return var2;
      } else {
         return "";
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   public static String md5(String var0) {
      if (TextUtils.isEmpty(var0)) {
         return "";
      } else {
         NoSuchAlgorithmException var10000;
         label56: {
            int var2;
            byte[] var4;
            StringBuilder var5;
            try {
               var4 = MessageDigest.getInstance("MD5").digest(var0.getBytes());
               var5 = new StringBuilder();
               var2 = var4.length;
            } catch (NoSuchAlgorithmException var10) {
               var10000 = var10;
               boolean var10001 = false;
               break label56;
            }

            for (int var1 = 0; var1 < var2; var1++) {
               String var3;
               try {
                  var3 = Integer.toHexString(var4[var1] & 255);
               } catch (NoSuchAlgorithmException var8) {
                  var10000 = var8;
                  boolean var14 = false;
                  break label56;
               }

               var0 = var3;

               try {
                  if (var3.length() == 1) {
                     StringBuilder var12 = new StringBuilder();
                     var12.append("0");
                     var12.append(var3);
                     var0 = var12.toString();
                  }
               } catch (NoSuchAlgorithmException var9) {
                  var10000 = var9;
                  boolean var15 = false;
                  break label56;
               }

               try {
                  var5.append(var0);
               } catch (NoSuchAlgorithmException var7) {
                  var10000 = var7;
                  boolean var16 = false;
                  break label56;
               }
            }

            try {
               return var5.toString();
            } catch (NoSuchAlgorithmException var6) {
               var10000 = var6;
               boolean var17 = false;
            }
         }

         NoSuchAlgorithmException var13 = var10000;
         var13.printStackTrace();
         return "";
      }
   }

   public static String[] regex(String var0, String var1) {
      Matcher var3 = Pattern.compile(var1, 40).matcher(var0);
      ArrayList var2 = new ArrayList();

      while (var3.find()) {
         var2.add(var3.group());
      }

      return var2.toArray(new String[var2.size()]);
   }

   public static String secToTime(int var0) {
      if (var0 <= 0) {
         return "00:00";
      } else {
         int var2 = var0 / 60;
         String var5;
         if (var2 < 60) {
            StringBuilder var3 = new StringBuilder();
            var3.append(unitFormat(var2));
            var3.append(":");
            var3.append(unitFormat(var0 % 60));
            var5 = var3.toString();
         } else {
            int var1 = var2 / 60;
            if (var1 > 99) {
               return "99:59:59";
            }

            var2 %= 60;
            StringBuilder var6 = new StringBuilder();
            var6.append(unitFormat(var1));
            var6.append(":");
            var6.append(unitFormat(var2));
            var6.append(":");
            var6.append(unitFormat(var0 - var1 * 3600 - var2 * 60));
            var5 = var6.toString();
         }

         return var5;
      }
   }

   public static String timestamp2timeText(String var0) {
      if (var0 != null && !var0.equals("")) {
         Long var4;
         if (var0.length() == 10) {
            var4 = Long.parseLong(var0) * 1000L;
         } else {
            if (var0.length() != 13) {
               return "";
            }

            var4 = Long.parseLong(var0);
         }

         try {
            SimpleDateFormat var2 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
            Date var1 = new Date(var4);
            return var2.format(var1);
         } catch (Exception var3) {
            var3.printStackTrace();
         }
      }

      return "";
   }

   public static String unitFormat(int var0) {
      String var2;
      if (var0 >= 0 && var0 < 10) {
         StringBuilder var3 = new StringBuilder();
         var3.append("0");
         var3.append(Integer.toString(var0));
         var2 = var3.toString();
      } else {
         StringBuilder var1 = new StringBuilder();
         var1.append("");
         var1.append(var0);
         var2 = var1.toString();
      }

      return var2;
   }

   public static double 四舍五入(double var0, int var2) {
      return new BigDecimal(String.valueOf(var0)).setScale(var2, 4).doubleValue();
   }

   public void TextArraySort(String[] var1) {
      Arrays.sort(var1, String.CASE_INSENSITIVE_ORDER);
   }
}
