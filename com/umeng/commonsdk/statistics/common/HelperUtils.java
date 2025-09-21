package com.umeng.commonsdk.statistics.common;

import android.text.TextUtils;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.StringWriter;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

public class HelperUtils {
   public static final String LINE_SEPARATOR = System.getProperty("line.separator");
   private static final String TAG = "helper";

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   public static String MD5(String var0) {
      if (var0 == null) {
         return null;
      } else {
         StringBuffer var7;
         byte[] var8;
         try {
            var8 = var0.getBytes();
            MessageDigest var2 = MessageDigest.getInstance("MD5");
            var2.reset();
            var2.update(var8);
            var8 = var2.digest();
            var7 = new StringBuffer();
         } catch (Exception var6) {
            boolean var10001 = false;
            return var0.replaceAll("[^[a-z][A-Z][0-9][.][_]]", "");
         }

         int var1 = 0;

         while (true) {
            try {
               if (var1 >= var8.length) {
                  break;
               }

               var7.append(String.format("%02X", var8[var1]));
            } catch (Exception var5) {
               boolean var9 = false;
               return var0.replaceAll("[^[a-z][A-Z][0-9][.][_]]", "");
            }

            var1++;
         }

         try {
            return var7.toString();
         } catch (Exception var4) {
            boolean var10 = false;
            return var0.replaceAll("[^[a-z][A-Z][0-9][.][_]]", "");
         }
      }
   }

   public static boolean checkStrLen(String var0, int var1) {
      int var2;
      try {
         if (TextUtils.isEmpty(var0)) {
            return false;
         }

         var2 = var0.length();
      } catch (Exception var3) {
         return false;
      }

      return var2 <= var1;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   public static String getFileMD5(File var0) {
      byte[] var2 = new byte[1024];

      try {
         if (!var0.isFile()) {
            return "";
         }
      } catch (Exception var9) {
         boolean var10001 = false;
         return null;
      }

      FileInputStream var3;
      MessageDigest var4;
      try {
         var4 = MessageDigest.getInstance("MD5");
         var3 = new FileInputStream(var0);
      } catch (Exception var8) {
         boolean var10 = false;
         return null;
      }

      while (true) {
         int var1;
         try {
            var1 = var3.read(var2, 0, 1024);
         } catch (Exception var6) {
            boolean var11 = false;
            break;
         }

         if (var1 == -1) {
            try {
               var3.close();
            } catch (Exception var5) {
               boolean var13 = false;
               break;
            }

            return String.format("%1$032x", new BigInteger(1, var4.digest()));
         }

         try {
            var4.update(var2, 0, var1);
         } catch (Exception var7) {
            boolean var12 = false;
            break;
         }
      }

      return null;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   public static String getMD5(String var0) {
      NoSuchAlgorithmException var10000;
      label34: {
         byte[] var8;
         try {
            MessageDigest var2 = MessageDigest.getInstance("MD5");
            var2.update(var0.getBytes());
            var8 = var2.digest();
            var6 = new StringBuffer();
         } catch (NoSuchAlgorithmException var5) {
            var10000 = var5;
            boolean var10001 = false;
            break label34;
         }

         int var1 = 0;

         while (true) {
            try {
               if (var1 >= var8.length) {
                  break;
               }

               var6.append(Integer.toHexString(var8[var1] & 255 | -256).substring(6));
            } catch (NoSuchAlgorithmException var4) {
               var10000 = var4;
               boolean var9 = false;
               break label34;
            }

            var1++;
         }

         try {
            return var6.toString();
         } catch (NoSuchAlgorithmException var3) {
            var10000 = var3;
            boolean var10 = false;
         }
      }

      NoSuchAlgorithmException var7 = var10000;
      MLog.i("helper", "getMD5 error", var7);
      return "";
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static String getUmengMD5(String var0) {
      Throwable var10000;
      label91: {
         byte[] var17;
         try {
            MessageDigest var2 = MessageDigest.getInstance("MD5");
            var2.update(var0.getBytes());
            var17 = var2.digest();
            var15 = new StringBuffer();
         } catch (Throwable var14) {
            var10000 = var14;
            boolean var10001 = false;
            break label91;
         }

         int var1 = 0;

         while (true) {
            try {
               if (var1 >= var17.length) {
                  break;
               }

               var15.append(Integer.toHexString(var17[var1] & 255));
            } catch (Throwable var13) {
               var10000 = var13;
               boolean var18 = false;
               break label91;
            }

            var1++;
         }

         label77:
         try {
            return var15.toString();
         } catch (Throwable var12) {
            var10000 = var12;
            boolean var19 = false;
            break label77;
         }
      }

      Throwable var16 = var10000;
      MLog.i("helper", "getMD5 error", var16);
      return "";
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static String readFile(File var0) {
      label88: {
         boolean var1;
         try {
            var1 = var0.exists();
         } catch (Throwable var14) {
            boolean var10001 = false;
            break label88;
         }

         if (!var1) {
            safeClose(null);
            return null;
         }

         FileInputStream var2;
         try {
            var2 = new FileInputStream(var0);
         } catch (Throwable var13) {
            boolean var18 = false;
            break label88;
         }

         try {
            byte[] var16 = new byte[var2.available()];
            var2.read(var16);
            var17 = new String(var16);
         } finally {
            ;
         }

         safeClose(var2);
         return var17;
      }

      Object var15 = null;
      safeClose((InputStream)var15);
      return null;
   }

   public static byte[] readStreamToByteArray(InputStream var0) throws IOException {
      ByteArrayOutputStream var3 = new ByteArrayOutputStream();
      byte[] var2 = new byte[1024];

      while (true) {
         int var1 = var0.read(var2);
         if (-1 == var1) {
            return var3.toByteArray();
         }

         var3.write(var2, 0, var1);
      }
   }

   public static String readStreamToString(InputStream var0) throws IOException {
      InputStreamReader var3 = new InputStreamReader(var0);
      char[] var4 = new char[1024];
      StringWriter var2 = new StringWriter();

      while (true) {
         int var1 = var3.read(var4);
         if (-1 == var1) {
            return var2.toString();
         }

         var2.write(var4, 0, var1);
      }
   }

   public static void safeClose(InputStream var0) {
      if (var0 != null) {
         try {
            var0.close();
         } catch (Exception var1) {
         }
      }
   }

   public static void safeClose(OutputStream var0) {
      if (var0 != null) {
         try {
            var0.close();
         } catch (Exception var1) {
         }
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   public static String subStr(String var0, int var1) {
      String var6 = "";
      String var4 = var6;
      String var5 = var6;

      Exception var10000;
      label102: {
         try {
            if (TextUtils.isEmpty(var0)) {
               return var5;
            }
         } catch (Exception var15) {
            var10000 = var15;
            boolean var10001 = false;
            break label102;
         }

         var4 = var6;

         int var2;
         label92: {
            label103: {
               try {
                  if (var0.length() >= var1) {
                     break label103;
                  }
               } catch (Exception var14) {
                  var10000 = var14;
                  boolean var20 = false;
                  break label102;
               }

               var4 = var6;

               try {
                  var2 = var0.length();
                  break label92;
               } catch (Exception var13) {
                  var10000 = var13;
                  boolean var21 = false;
                  break label102;
               }
            }

            var2 = var1;
         }

         var4 = var6;

         try {
            var5 = var0.substring(0, var2);
         } catch (Exception var12) {
            var10000 = var12;
            boolean var22 = false;
            break label102;
         }

         var4 = var5;

         int var3;
         try {
            var3 = var5.getBytes("UTF-8").length;
         } catch (Exception var11) {
            var10000 = var11;
            boolean var23 = false;
            break label102;
         }

         var2 = var1;

         while (true) {
            if (var3 <= var1) {
               return var5;
            }

            var2--;
            var4 = var5;

            label69: {
               label105: {
                  try {
                     if (var2 <= var0.length()) {
                        break label105;
                     }
                  } catch (Exception var10) {
                     var10000 = var10;
                     boolean var24 = false;
                     break;
                  }

                  var4 = var5;

                  try {
                     var3 = var0.length();
                     break label69;
                  } catch (Exception var9) {
                     var10000 = var9;
                     boolean var25 = false;
                     break;
                  }
               }

               var3 = var2;
            }

            var4 = var5;

            try {
               var5 = var0.substring(0, var3);
            } catch (Exception var8) {
               var10000 = var8;
               boolean var26 = false;
               break;
            }

            var4 = var5;

            try {
               var3 = var5.getBytes("UTF-8").length;
            } catch (Exception var7) {
               var10000 = var7;
               boolean var27 = false;
               break;
            }
         }
      }

      Exception var16 = var10000;
      MLog.e(var16);
      return var4;
   }

   public static void writeFile(File var0, String var1) throws IOException {
      writeFile(var0, var1.getBytes());
   }

   public static void writeFile(File var0, byte[] var1) throws IOException {
      FileOutputStream var4 = new FileOutputStream(var0);

      try {
         var4.write(var1);
         var4.flush();
      } finally {
         safeClose(var4);
      }
   }
}
