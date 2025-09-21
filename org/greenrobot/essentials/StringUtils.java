package org.greenrobot.essentials;

import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

public class StringUtils {
   private static final char[] HEX_CHARS = new char[]{'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

   public static String decodeUrl(String var0) {
      try {
         return URLDecoder.decode(var0, "UTF-8");
      } catch (UnsupportedEncodingException var1) {
         throw new RuntimeException(var1);
      }
   }

   public static String decodeUrlIso(String var0) {
      try {
         return URLDecoder.decode(var0, "ISO-8859-1");
      } catch (UnsupportedEncodingException var1) {
         throw new RuntimeException(var1);
      }
   }

   public static String digest(String var0, String var1, String var2) {
      try {
         MessageDigest var6 = MessageDigest.getInstance(var1);
         var6.update(var0.getBytes(var2));
         return hex(var6.digest());
      } catch (NoSuchAlgorithmException var3) {
         var5 = var3;
      } catch (UnsupportedEncodingException var4) {
         var5 = var4;
      }

      throw new RuntimeException((Throwable)var5);
   }

   public static String ellipsize(String var0, int var1) {
      return ellipsize(var0, var1, "...");
   }

   public static String ellipsize(String var0, int var1, String var2) {
      String var3 = var0;
      if (var0 != null) {
         var3 = var0;
         if (var0.length() > var1) {
            StringBuilder var4 = new StringBuilder();
            var4.append(var0.substring(0, var1 - var2.length()));
            var4.append(var2);
            var3 = var4.toString();
         }
      }

      return var3;
   }

   public static String encodeUrl(String var0) {
      try {
         return URLEncoder.encode(var0, "UTF-8");
      } catch (UnsupportedEncodingException var1) {
         throw new RuntimeException(var1);
      }
   }

   public static String encodeUrlIso(String var0) {
      try {
         return URLEncoder.encode(var0, "ISO-8859-1");
      } catch (UnsupportedEncodingException var1) {
         throw new RuntimeException(var1);
      }
   }

   public static List<String> findLinesContaining(String var0, String var1) {
      String[] var6 = splitLines(var0, true);
      ArrayList var5 = new ArrayList();

      for (String var4 : var6) {
         if (var4.contains(var1)) {
            var5.add(var4);
         }
      }

      return var5;
   }

   public static String hex(byte[] var0) {
      int var3 = var0.length * 2;
      char[] var6 = new char[var3];
      int var2 = 0;

      for (int var1 = 0; var2 < var3; var1++) {
         int var5 = var0[var1] & 255;
         int var4 = var2 + 1;
         char[] var7 = HEX_CHARS;
         var6[var2] = var7[var5 >>> 4];
         var2 = var4 + 1;
         var6[var4] = var7[var5 & 15];
      }

      return new String(var6);
   }

   public static String join(Iterable<?> var0, String var1) {
      if (var0 != null) {
         StringBuilder var4 = new StringBuilder();
         Iterator var5 = var0.iterator();
         int var3 = var1.length();
         char var2 = 0;
         if (var3 == 1) {
            var2 = var1.charAt(0);
         }

         while (var5.hasNext()) {
            var4.append(var5.next());
            if (var5.hasNext()) {
               if (var2 != 0) {
                  var4.append(var2);
               } else {
                  var4.append(var1);
               }
            }
         }

         return var4.toString();
      } else {
         return "";
      }
   }

   public static String join(int[] var0, String var1) {
      if (var0 != null) {
         StringBuilder var5 = new StringBuilder(Math.max(16, (var1.length() + 1) * var0.length));
         int var4 = var1.length();
         int var3 = 0;
         char var2;
         if (var4 == 1) {
            var2 = var1.charAt(0);
         } else {
            var2 = 0;
         }

         while (var3 < var0.length) {
            if (var3 != 0) {
               if (var2 != 0) {
                  var5.append(var2);
               } else {
                  var5.append(var1);
               }
            }

            var5.append(var0[var3]);
            var3++;
         }

         return var5.toString();
      } else {
         return "";
      }
   }

   public static String join(String[] var0, String var1) {
      if (var0 != null) {
         StringBuilder var5 = new StringBuilder(Math.max(16, (var1.length() + 1) * var0.length));
         int var4 = var1.length();
         int var3 = 0;
         char var2;
         if (var4 == 1) {
            var2 = var1.charAt(0);
         } else {
            var2 = 0;
         }

         while (var3 < var0.length) {
            if (var3 != 0) {
               if (var2 != 0) {
                  var5.append(var2);
               } else {
                  var5.append(var1);
               }
            }

            var5.append(var0[var3]);
            var3++;
         }

         return var5.toString();
      } else {
         return "";
      }
   }

   public static String md5(String var0) {
      return digest(var0, "MD5", "UTF-8");
   }

   public static byte[] parseHex(String var0) {
      int var1 = var0.length();
      if (var1 % 2 != 0) {
         StringBuilder var6 = new StringBuilder();
         var6.append("Illegal string length: ");
         var6.append(var1);
         throw new IllegalArgumentException(var6.toString());
      } else {
         int var3 = var1 / 2;
         byte[] var5 = new byte[var3];
         int var2 = 0;
         var1 = 0;

         while (var2 < var3) {
            int var4 = var1 + 1;
            var5[var2] = (byte)(parseHexDigit(var0.charAt(var1)) << 4 | parseHexDigit(var0.charAt(var4)));
            var2++;
            var1 = var4 + 1;
         }

         return var5;
      }
   }

   public static int parseHexDigit(char var0) {
      if ('0' <= var0 && var0 <= '9') {
         return var0 - 48;
      } else {
         byte var1 = 65;
         if ('A' > var0 || var0 > 'F') {
            var1 = 97;
            if ('a' > var0 || var0 > 'f') {
               StringBuilder var2 = new StringBuilder();
               var2.append("Illegal hex digit: ");
               var2.append(var0);
               throw new IllegalArgumentException(var2.toString());
            }
         }

         return var0 - var1 + 10;
      }
   }

   public static String resolveEntity(String var0) {
      if (var0.length() > 1 && var0.charAt(0) == '#') {
         return var0.charAt(1) == 'x'
            ? String.valueOf((char)Integer.parseInt(var0.substring(2), 16))
            : String.valueOf((char)Integer.parseInt(var0.substring(1)));
      } else if (var0.equals("apos")) {
         return "'";
      } else if (var0.equals("quot")) {
         return "\"";
      } else if (var0.equals("gt")) {
         return ">";
      } else if (var0.equals("lt")) {
         return "<";
      } else {
         String var1 = var0;
         if (var0.equals("amp")) {
            var1 = "&";
         }

         return var1;
      }
   }

   public static String sha1(String var0) {
      return digest(var0, "SHA-1", "UTF-8");
   }

   public static String sha256(String var0) {
      return digest(var0, "SHA-256", "UTF-8");
   }

   public static String[] split(String var0, char var1) {
      String[] var5 = new String[32];
      int var3 = 0;
      int var2 = 0;

      while (true) {
         int var4 = var0.indexOf(var1, var3);
         if (var4 == -1) {
            var5 = Arrays.copyOf(var5, var2 + 1);
            var5[var2] = var0.substring(var3);
            return var5;
         }

         String[] var6 = var5;
         if (var2 == var5.length) {
            var6 = Arrays.copyOf(var5, var5.length * 2);
         }

         var6[var2] = var0.substring(var3, var4);
         var3 = var4 + 1;
         var2++;
         var5 = var6;
      }
   }

   public static String[] splitLines(String var0, boolean var1) {
      return var1 ? var0.split("[\n\r]+") : var0.split("\\r?\\n");
   }
}
