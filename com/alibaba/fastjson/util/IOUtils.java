package com.alibaba.fastjson.util;

import com.alibaba.fastjson.JSONException;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.io.Reader;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.Charset;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.CoderResult;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.util.Arrays;
import java.util.Properties;

public class IOUtils {
   public static final char[] ASCII_CHARS;
   public static final char[] CA;
   public static final Properties DEFAULT_PROPERTIES = new Properties();
   public static final char[] DIGITS = new char[]{'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
   static final char[] DigitOnes;
   static final char[] DigitTens;
   public static final String FASTJSON_COMPATIBLEWITHFIELDNAME = "fastjson.compatibleWithFieldName";
   public static final String FASTJSON_COMPATIBLEWITHJAVABEAN = "fastjson.compatibleWithJavaBean";
   public static final String FASTJSON_PROPERTIES = "fastjson.properties";
   public static final int[] IA;
   public static final Charset UTF8 = Charset.forName("UTF-8");
   static final char[] digits;
   public static final boolean[] firstIdentifierFlags = new boolean[256];
   public static final boolean[] identifierFlags = new boolean[256];
   public static final char[] replaceChars;
   static final int[] sizeTable;
   public static final byte[] specicalFlags_doubleQuotes;
   public static final boolean[] specicalFlags_doubleQuotesFlags;
   public static final byte[] specicalFlags_singleQuotes;
   public static final boolean[] specicalFlags_singleQuotesFlags;

   static {
      int var0 = 0;

      while (true) {
         boolean[] var3 = firstIdentifierFlags;
         if (var0 >= var3.length) {
            var0 = (char)0;

            while (true) {
               var3 = identifierFlags;
               if (var0 >= var3.length) {
                  label160:
                  try {
                     loadPropertiesFromFile();
                  } finally {
                     break label160;
                  }

                  byte[] var4 = new byte[161];
                  specicalFlags_doubleQuotes = var4;
                  byte[] var14 = new byte[161];
                  specicalFlags_singleQuotes = var14;
                  specicalFlags_doubleQuotesFlags = new boolean[161];
                  specicalFlags_singleQuotesFlags = new boolean[161];
                  replaceChars = new char[93];
                  var4[0] = 4;
                  var4[1] = 4;
                  var4[2] = 4;
                  var4[3] = 4;
                  var4[4] = 4;
                  var4[5] = 4;
                  var4[6] = 4;
                  var4[7] = 4;
                  var4[8] = 1;
                  var4[9] = 1;
                  var4[10] = 1;
                  var4[11] = 4;
                  var4[12] = 1;
                  var4[13] = 1;
                  var4[34] = 1;
                  var4[92] = 1;
                  var14[0] = 4;
                  var14[1] = 4;
                  var14[2] = 4;
                  var14[3] = 4;
                  var14[4] = 4;
                  var14[5] = 4;
                  var14[6] = 4;
                  var14[7] = 4;
                  var14[8] = 1;
                  var14[9] = 1;
                  var14[10] = 1;
                  var14[11] = 4;
                  var14[12] = 1;
                  var14[13] = 1;
                  var14[92] = 1;
                  var14[39] = 1;

                  for (int var8 = 14; var8 <= 31; var8++) {
                     specicalFlags_doubleQuotes[var8] = 4;
                     specicalFlags_singleQuotes[var8] = 4;
                  }

                  for (int var9 = 127; var9 < 160; var9++) {
                     specicalFlags_doubleQuotes[var9] = 4;
                     specicalFlags_singleQuotes[var9] = 4;
                  }

                  for (int var10 = 0; var10 < 161; var10++) {
                     var3 = specicalFlags_doubleQuotesFlags;
                     boolean var2;
                     if (specicalFlags_doubleQuotes[var10] != 0) {
                        var2 = true;
                     } else {
                        var2 = false;
                     }

                     var3[var10] = var2;
                     var3 = specicalFlags_singleQuotesFlags;
                     if (specicalFlags_singleQuotes[var10] != 0) {
                        var2 = true;
                     } else {
                        var2 = false;
                     }

                     var3[var10] = var2;
                  }

                  char[] var17 = replaceChars;
                  var17[0] = '0';
                  var17[1] = '1';
                  var17[2] = '2';
                  var17[3] = '3';
                  var17[4] = '4';
                  var17[5] = '5';
                  var17[6] = '6';
                  var17[7] = '7';
                  var17[8] = 'b';
                  var17[9] = 't';
                  var17[10] = 'n';
                  var17[11] = 'v';
                  var17[12] = 'f';
                  var17[13] = 'r';
                  var17[34] = '"';
                  var17[39] = '\'';
                  var17[47] = '/';
                  var17[92] = '\\';
                  ASCII_CHARS = new char[]{
                     '0',
                     '0',
                     '0',
                     '1',
                     '0',
                     '2',
                     '0',
                     '3',
                     '0',
                     '4',
                     '0',
                     '5',
                     '0',
                     '6',
                     '0',
                     '7',
                     '0',
                     '8',
                     '0',
                     '9',
                     '0',
                     'A',
                     '0',
                     'B',
                     '0',
                     'C',
                     '0',
                     'D',
                     '0',
                     'E',
                     '0',
                     'F',
                     '1',
                     '0',
                     '1',
                     '1',
                     '1',
                     '2',
                     '1',
                     '3',
                     '1',
                     '4',
                     '1',
                     '5',
                     '1',
                     '6',
                     '1',
                     '7',
                     '1',
                     '8',
                     '1',
                     '9',
                     '1',
                     'A',
                     '1',
                     'B',
                     '1',
                     'C',
                     '1',
                     'D',
                     '1',
                     'E',
                     '1',
                     'F',
                     '2',
                     '0',
                     '2',
                     '1',
                     '2',
                     '2',
                     '2',
                     '3',
                     '2',
                     '4',
                     '2',
                     '5',
                     '2',
                     '6',
                     '2',
                     '7',
                     '2',
                     '8',
                     '2',
                     '9',
                     '2',
                     'A',
                     '2',
                     'B',
                     '2',
                     'C',
                     '2',
                     'D',
                     '2',
                     'E',
                     '2',
                     'F'
                  };
                  digits = new char[]{
                     '0',
                     '1',
                     '2',
                     '3',
                     '4',
                     '5',
                     '6',
                     '7',
                     '8',
                     '9',
                     'a',
                     'b',
                     'c',
                     'd',
                     'e',
                     'f',
                     'g',
                     'h',
                     'i',
                     'j',
                     'k',
                     'l',
                     'm',
                     'n',
                     'o',
                     'p',
                     'q',
                     'r',
                     's',
                     't',
                     'u',
                     'v',
                     'w',
                     'x',
                     'y',
                     'z'
                  };
                  DigitTens = new char[]{
                     '0',
                     '0',
                     '0',
                     '0',
                     '0',
                     '0',
                     '0',
                     '0',
                     '0',
                     '0',
                     '1',
                     '1',
                     '1',
                     '1',
                     '1',
                     '1',
                     '1',
                     '1',
                     '1',
                     '1',
                     '2',
                     '2',
                     '2',
                     '2',
                     '2',
                     '2',
                     '2',
                     '2',
                     '2',
                     '2',
                     '3',
                     '3',
                     '3',
                     '3',
                     '3',
                     '3',
                     '3',
                     '3',
                     '3',
                     '3',
                     '4',
                     '4',
                     '4',
                     '4',
                     '4',
                     '4',
                     '4',
                     '4',
                     '4',
                     '4',
                     '5',
                     '5',
                     '5',
                     '5',
                     '5',
                     '5',
                     '5',
                     '5',
                     '5',
                     '5',
                     '6',
                     '6',
                     '6',
                     '6',
                     '6',
                     '6',
                     '6',
                     '6',
                     '6',
                     '6',
                     '7',
                     '7',
                     '7',
                     '7',
                     '7',
                     '7',
                     '7',
                     '7',
                     '7',
                     '7',
                     '8',
                     '8',
                     '8',
                     '8',
                     '8',
                     '8',
                     '8',
                     '8',
                     '8',
                     '8',
                     '9',
                     '9',
                     '9',
                     '9',
                     '9',
                     '9',
                     '9',
                     '9',
                     '9',
                     '9'
                  };
                  DigitOnes = new char[]{
                     '0',
                     '1',
                     '2',
                     '3',
                     '4',
                     '5',
                     '6',
                     '7',
                     '8',
                     '9',
                     '0',
                     '1',
                     '2',
                     '3',
                     '4',
                     '5',
                     '6',
                     '7',
                     '8',
                     '9',
                     '0',
                     '1',
                     '2',
                     '3',
                     '4',
                     '5',
                     '6',
                     '7',
                     '8',
                     '9',
                     '0',
                     '1',
                     '2',
                     '3',
                     '4',
                     '5',
                     '6',
                     '7',
                     '8',
                     '9',
                     '0',
                     '1',
                     '2',
                     '3',
                     '4',
                     '5',
                     '6',
                     '7',
                     '8',
                     '9',
                     '0',
                     '1',
                     '2',
                     '3',
                     '4',
                     '5',
                     '6',
                     '7',
                     '8',
                     '9',
                     '0',
                     '1',
                     '2',
                     '3',
                     '4',
                     '5',
                     '6',
                     '7',
                     '8',
                     '9',
                     '0',
                     '1',
                     '2',
                     '3',
                     '4',
                     '5',
                     '6',
                     '7',
                     '8',
                     '9',
                     '0',
                     '1',
                     '2',
                     '3',
                     '4',
                     '5',
                     '6',
                     '7',
                     '8',
                     '9',
                     '0',
                     '1',
                     '2',
                     '3',
                     '4',
                     '5',
                     '6',
                     '7',
                     '8',
                     '9'
                  };
                  sizeTable = new int[]{9, 99, 999, 9999, 99999, 999999, 9999999, 99999999, 999999999, Integer.MAX_VALUE};
                  char[] var18 = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/".toCharArray();
                  CA = var18;
                  int[] var19 = new int[256];
                  IA = var19;
                  Arrays.fill(var19, -1);
                  int var1 = var18.length;
                  var0 = 0;

                  while (var0 < var1) {
                     IA[CA[var0]] = var0++;
                  }

                  IA[61] = 0;
                  return;
               }

               if (var0 >= 'A' && var0 <= 'Z') {
                  var3[var0] = true;
               } else if (var0 >= 'a' && var0 <= 'z') {
                  var3[var0] = true;
               } else if (var0 == '_') {
                  var3[var0] = true;
               } else if (var0 >= '0' && var0 <= '9') {
                  var3[var0] = true;
               }

               var0++;
            }
         }

         if (var0 >= 65 && var0 <= 90) {
            var3[var0] = true;
         } else if (var0 >= 97 && var0 <= 122) {
            var3[var0] = true;
         } else if (var0 == 95 || var0 == 36) {
            var3[var0] = true;
         }

         var0++;
      }
   }

   public static void close(Closeable var0) {
      if (var0 != null) {
         try {
            var0.close();
         } catch (Exception var1) {
         }
      }
   }

   public static void decode(CharsetDecoder var0, ByteBuffer var1, CharBuffer var2) {
      try {
         CoderResult var6 = var0.decode(var1, var2, true);
         if (!var6.isUnderflow()) {
            var6.throwException();
         }

         CoderResult var5 = var0.flush(var2);
         if (!var5.isUnderflow()) {
            var5.throwException();
         }
      } catch (CharacterCodingException var3) {
         StringBuilder var4 = new StringBuilder();
         var4.append("utf8 decode error, ");
         var4.append(var3.getMessage());
         throw new JSONException(var4.toString(), var3);
      }
   }

   public static byte[] decodeBase64(String var0) {
      int var2 = var0.length();
      byte var7 = 0;
      if (var2 == 0) {
         return new byte[0];
      } else {
         int var1 = var2 - 1;
         int var3 = 0;

         int var5;
         while (true) {
            var5 = var1;
            if (var3 >= var1) {
               break;
            }

            var5 = var1;
            if (IA[var0.charAt(var3) & 255] >= 0) {
               break;
            }

            var3++;
         }

         while (var5 > 0 && IA[var0.charAt(var5) & 255] < 0) {
            var5--;
         }

         byte var16;
         if (var0.charAt(var5) == '=') {
            if (var0.charAt(var5 - 1) == '=') {
               var16 = 2;
            } else {
               var16 = 1;
            }
         } else {
            var16 = 0;
         }

         int var4 = var5 - var3 + 1;
         int var6;
         if (var2 > 76) {
            if (var0.charAt(76) == '\r') {
               var2 = var4 / 78;
            } else {
               var2 = 0;
            }

            var6 = var2 << 1;
         } else {
            var6 = 0;
         }

         int var8 = ((var4 - var6) * 6 >> 3) - var16;
         byte[] var15 = new byte[var8];
         int var9 = var8 / 3;
         var2 = 0;
         var4 = 0;

         while (var2 < var9 * 3) {
            int var27;
            label66: {
               int[] var14 = IA;
               int var11 = var3 + 1;
               int var10 = var14[var0.charAt(var3)];
               var3 = var11 + 1;
               int var12 = var14[var0.charAt(var11)];
               var11 = var3 + 1;
               int var13 = var14[var0.charAt(var3)];
               var3 = var11 + 1;
               var12 = var10 << 18 | var12 << 12 | var13 << 6 | var14[var0.charAt(var11)];
               var11 = var2 + 1;
               var15[var2] = (byte)(var12 >> 16);
               var27 = var11 + 1;
               var15[var11] = (byte)(var12 >> 8);
               var15[var27] = (byte)var12;
               var2 = var4;
               if (var6 > 0) {
                  var2 = ++var4;
                  if (var4 == 19) {
                     var3 += 2;
                     var4 = 0;
                     break label66;
                  }
               }

               var4 = var2;
            }

            var2 = var27 + 1;
         }

         if (var2 < var8) {
            var6 = 0;
            var4 = var3;

            for (var3 = var7; var4 <= var5 - var16; var4++) {
               var3 |= IA[var0.charAt(var4)] << 18 - var6 * 6;
               var6++;
            }

            for (byte var17 = 16; var2 < var8; var2++) {
               var15[var2] = (byte)(var3 >> var17);
               var17 -= 8;
            }
         }

         return var15;
      }
   }

   public static byte[] decodeBase64(String var0, int var1, int var2) {
      byte var7 = 0;
      if (var2 == 0) {
         return new byte[0];
      } else {
         int var4 = var1 + var2 - 1;
         int var3 = var1;

         int var5;
         while (true) {
            var5 = var4;
            if (var3 >= var4) {
               break;
            }

            var5 = var4;
            if (IA[var0.charAt(var3)] >= 0) {
               break;
            }

            var3++;
         }

         while (var5 > 0 && IA[var0.charAt(var5)] < 0) {
            var5--;
         }

         byte var16;
         if (var0.charAt(var5) == '=') {
            if (var0.charAt(var5 - 1) == '=') {
               var16 = 2;
            } else {
               var16 = 1;
            }
         } else {
            var16 = 0;
         }

         var4 = var5 - var3 + 1;
         int var6;
         if (var2 > 76) {
            if (var0.charAt(76) == '\r') {
               var2 = var4 / 78;
            } else {
               var2 = 0;
            }

            var6 = var2 << 1;
         } else {
            var6 = 0;
         }

         int var9 = ((var4 - var6) * 6 >> 3) - var16;
         byte[] var15 = new byte[var9];
         int var10 = var9 / 3;
         var2 = 0;
         int var8 = 0;
         var4 = var3;
         var3 = var8;

         while (var2 < var10 * 3) {
            label66: {
               int[] var14 = IA;
               int var11 = var4 + 1;
               int var28 = var14[var0.charAt(var4)];
               var4 = var11 + 1;
               var11 = var14[var0.charAt(var11)];
               int var12 = var4 + 1;
               int var13 = var14[var0.charAt(var4)];
               var4 = var12 + 1;
               var12 = var28 << 18 | var11 << 12 | var13 << 6 | var14[var0.charAt(var12)];
               var11 = var2 + 1;
               var15[var2] = (byte)(var12 >> 16);
               var8 = var11 + 1;
               var15[var11] = (byte)(var12 >> 8);
               var15[var8] = (byte)var12;
               var2 = var3;
               if (var6 > 0) {
                  var2 = ++var3;
                  if (var3 == 19) {
                     var4 += 2;
                     var3 = 0;
                     break label66;
                  }
               }

               var3 = var2;
            }

            var2 = var8 + 1;
         }

         if (var2 < var9) {
            var6 = 0;

            for (var3 = var7; var4 <= var5 - var16; var4++) {
               var3 |= IA[var0.charAt(var4)] << 18 - var6 * 6;
               var6++;
            }

            for (byte var17 = 16; var2 < var9; var2++) {
               var15[var2] = (byte)(var3 >> var17);
               var17 -= 8;
            }
         }

         return var15;
      }
   }

   public static byte[] decodeBase64(char[] var0, int var1, int var2) {
      byte var7 = 0;
      if (var2 == 0) {
         return new byte[0];
      } else {
         int var4 = var1 + var2 - 1;
         int var3 = var1;

         int var5;
         while (true) {
            var5 = var4;
            if (var3 >= var4) {
               break;
            }

            var5 = var4;
            if (IA[var0[var3]] >= 0) {
               break;
            }

            var3++;
         }

         while (var5 > 0 && IA[var0[var5]] < 0) {
            var5--;
         }

         byte var16;
         if (var0[var5] == '=') {
            if (var0[var5 - 1] == '=') {
               var16 = 2;
            } else {
               var16 = 1;
            }
         } else {
            var16 = 0;
         }

         var4 = var5 - var3 + 1;
         int var6;
         if (var2 > 76) {
            if (var0[76] == '\r') {
               var2 = var4 / 78;
            } else {
               var2 = 0;
            }

            var6 = var2 << 1;
         } else {
            var6 = 0;
         }

         int var9 = ((var4 - var6) * 6 >> 3) - var16;
         byte[] var14 = new byte[var9];
         int var10 = var9 / 3;
         var2 = 0;
         int var8 = 0;
         var4 = var3;
         var3 = var8;

         while (var2 < var10 * 3) {
            label66: {
               int[] var15 = IA;
               int var11 = var4 + 1;
               int var28 = var15[var0[var4]];
               var4 = var11 + 1;
               var11 = var15[var0[var11]];
               int var12 = var4 + 1;
               int var13 = var15[var0[var4]];
               var4 = var12 + 1;
               var11 = var28 << 18 | var11 << 12 | var13 << 6 | var15[var0[var12]];
               var12 = var2 + 1;
               var14[var2] = (byte)(var11 >> 16);
               var8 = var12 + 1;
               var14[var12] = (byte)(var11 >> 8);
               var14[var8] = (byte)var11;
               var2 = var3;
               if (var6 > 0) {
                  var2 = ++var3;
                  if (var3 == 19) {
                     var4 += 2;
                     var3 = 0;
                     break label66;
                  }
               }

               var3 = var2;
            }

            var2 = var8 + 1;
         }

         if (var2 < var9) {
            var6 = 0;

            for (var3 = var7; var4 <= var5 - var16; var4++) {
               var3 |= IA[var0[var4]] << 18 - var6 * 6;
               var6++;
            }

            for (byte var17 = 16; var2 < var9; var2++) {
               var14[var2] = (byte)(var3 >> var17);
               var17 -= 8;
            }
         }

         return var14;
      }
   }

   public static int decodeUTF8(byte[] var0, int var1, int var2, char[] var3) {
      int var7 = var1 + var2;
      int var8 = Math.min(var2, var3.length);
      int var6 = 0;
      int var5 = var1;

      while (true) {
         var1 = var6;
         var2 = var5;
         if (var6 >= var8) {
            break;
         }

         var1 = var6;
         var2 = var5;
         if (var0[var5] < 0) {
            break;
         }

         var3[var6] = (char)var0[var5];
         var6++;
         var5++;
      }

      while (var2 < var7) {
         var5 = var2 + 1;
         int var12 = var0[var2];
         if (var12 < 0) {
            if (var12 >> 5 != -2 || (var12 & 30) == 0) {
               if (var12 >> 4 != -2) {
                  if (var12 >> 3 == -2 && var5 + 2 < var7) {
                     var8 = var5 + 1;
                     int var20 = var0[var5];
                     var5 = var8 + 1;
                     byte var24 = var0[var8];
                     byte var9 = var0[var5];
                     var12 = var12 << 18 ^ var20 << 12 ^ var24 << 6 ^ 3678080 ^ var9;
                     if ((var20 & 192) == 128 && (var24 & 192) == 128 && (var9 & 192) == 128 && var12 >= 65536 && var12 < 1114112) {
                        var20 = var1 + 1;
                        var3[var1] = (char)((var12 >>> 10) + 55232);
                        var1 = var20 + 1;
                        var3[var20] = (char)((var12 & 1023) + 56320);
                        var2 = var5 + 1;
                        continue;
                     }
                  }

                  return -1;
               } else {
                  var6 = var5 + 1;
                  if (var6 < var7) {
                     byte var22 = var0[var5];
                     byte var16 = var0[var6];
                     if ((var12 != -32 || (var22 & 224) != 128) && (var22 & 192) == 128 && (var16 & 192) == 128) {
                        char var4 = (char)(var12 << 12 ^ var22 << 6 ^ -123008 ^ var16);
                        boolean var13;
                        if (var4 >= '\ud800' && var4 < '\ue000') {
                           var13 = true;
                        } else {
                           var13 = false;
                        }

                        if (var13) {
                           return -1;
                        }

                        var3[var1] = var4;
                        var1++;
                        var2 = var6 + 1;
                        continue;
                     }
                  }

                  return -1;
               }
            } else {
               if (var5 >= var7) {
                  return -1;
               }

               byte var18 = var0[var5];
               if ((var18 & 192) != 128) {
                  return -1;
               }

               var3[var1] = (char)(var12 << 6 ^ var18 ^ 3968);
               var2 = var5 + 1;
               var1++;
            }
         } else {
            var3[var1] = (char)var12;
            var2 = var5;
            var1++;
         }
      }

      return var1;
   }

   public static int encodeUTF8(char[] var0, int var1, int var2, byte[] var3) {
      int var6 = var1 + var2;
      int var7 = Math.min(var2, var3.length);
      int var4 = 0;
      var2 = var1;

      int var5;
      while (true) {
         var1 = var4;
         var5 = var2;
         if (var4 >= var7 + 0) {
            break;
         }

         var1 = var4;
         var5 = var2;
         if (var0[var2] >= 128) {
            break;
         }

         var3[var4] = (byte)var0[var2];
         var4++;
         var2++;
      }

      while (true) {
         while (true) {
            if (var5 >= var6) {
               return var1;
            }

            var2 = var5 + 1;
            int var21 = var0[var5];
            if (var21 < 128) {
               var4 = var1 + 1;
               var3[var1] = (byte)var21;
               var1 = var4;
            } else {
               if (var21 < 2048) {
                  var4 = var1 + 1;
                  var3[var1] = (byte)(var21 >> 6 | 192);
                  var1 = var4 + 1;
                  var3[var4] = (byte)(var21 & 63 | 128);
                  break;
               }

               if (var21 >= 55296 && var21 < 57344) {
                  var4 = var2 - 1;
                  if (var21 >= 55296 && var21 < 56320) {
                     if (var6 - var4 < 2) {
                        var4 = -1;
                     } else {
                        int var17 = var0[var4 + 1];
                        if (var17 < 56320 || var17 >= 57344) {
                           var17 = var1 + 1;
                           var3[var1] = 63;
                           var1 = var17;
                           break;
                        }

                        var4 = (var21 << 10) + var17 - 56613888;
                     }
                  } else {
                     var4 = var21;
                     if (var21 >= 56320) {
                        var4 = var21;
                        if (var21 < 57344) {
                           var4 = var1 + 1;
                           var3[var1] = 63;
                           var1 = var4;
                           break;
                        }
                     }
                  }

                  if (var4 < 0) {
                     var4 = var1 + 1;
                     var3[var1] = 63;
                     var1 = var4;
                  } else {
                     var21 = var1 + 1;
                     var3[var1] = (byte)(var4 >> 18 | 240);
                     var7 = var21 + 1;
                     var3[var21] = (byte)(var4 >> 12 & 63 | 128);
                     var1 = var7 + 1;
                     var3[var7] = (byte)(63 & var4 >> 6 | 128);
                     var3[var1] = (byte)(var4 & 63 | 128);
                     var2++;
                     var1++;
                  }
                  break;
               }

               var7 = var1 + 1;
               var3[var1] = (byte)(var21 >> 12 | 224);
               var4 = var7 + 1;
               var3[var7] = (byte)(63 & var21 >> 6 | 128);
               var1 = var4 + 1;
               var3[var4] = (byte)(var21 & 63 | 128);
            }

            var5 = var2;
         }

         var5 = var2;
      }
   }

   public static boolean firstIdentifier(char var0) {
      boolean[] var2 = firstIdentifierFlags;
      boolean var1;
      if (var0 < var2.length && var2[var0]) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public static void getChars(byte var0, int var1, char[] var2) {
      byte var3;
      if (var0 < 0) {
         var3 = 45;
         var0 = -var0;
      } else {
         var3 = 0;
      }

      while (true) {
         int var4 = 52429 * var0 >>> 19;
         var1--;
         var2[var1] = digits[var0 - ((var4 << 3) + (var4 << 1))];
         if (var4 == 0) {
            if (var3 != 0) {
               var2[var1 - 1] = (char)var3;
            }

            return;
         }

         var0 = var4;
      }
   }

   public static void getChars(int var0, int var1, char[] var2) {
      byte var3;
      if (var0 < 0) {
         var3 = 45;
         var0 = -var0;
      } else {
         var3 = 0;
      }

      while (true) {
         int var4 = var0;
         int var5 = var1;
         if (var0 < 65536) {
            while (true) {
               var0 = 52429 * var4 >>> 19;
               var5--;
               var2[var5] = digits[var4 - ((var0 << 3) + (var0 << 1))];
               if (var0 == 0) {
                  if (var3 != 0) {
                     var2[var5 - 1] = (char)var3;
                  }

                  return;
               }

               var4 = var0;
            }
         }

         var4 = var0 / 100;
         var0 -= (var4 << 6) + (var4 << 5) + (var4 << 2);
         var1--;
         var2[var1] = DigitOnes[var0];
         var1--;
         var2[var1] = DigitTens[var0];
         var0 = var4;
      }
   }

   public static void getChars(long var0, int var2, char[] var3) {
      byte var4;
      if (var0 < 0L) {
         var4 = 45;
         var0 = -var0;
      } else {
         var4 = 0;
      }

      while (var0 > 2147483647L) {
         long var8 = var0 / 100L;
         int var5 = (int)(var0 - ((var8 << 6) + (var8 << 5) + (var8 << 2)));
         var2--;
         var3[var2] = DigitOnes[var5];
         var2--;
         var3[var2] = DigitTens[var5];
         var0 = var8;
      }

      int var13 = (int)var0;

      while (true) {
         int var6 = var13;
         int var7 = var2;
         if (var13 < 65536) {
            while (true) {
               var2 = 52429 * var6 >>> 19;
               var7--;
               var3[var7] = digits[var6 - ((var2 << 3) + (var2 << 1))];
               if (var2 == 0) {
                  if (var4 != 0) {
                     var3[var7 - 1] = (char)var4;
                  }

                  return;
               }

               var6 = var2;
            }
         }

         var6 = var13 / 100;
         var13 -= (var6 << 6) + (var6 << 5) + (var6 << 2);
         var2--;
         var3[var2] = DigitOnes[var13];
         var2--;
         var3[var2] = DigitTens[var13];
         var13 = var6;
      }
   }

   public static String getStringProperty(String var0) {
      String var1;
      try {
         var1 = System.getProperty(var0);
      } catch (SecurityException var3) {
         var1 = null;
      }

      String var2 = var1;
      if (var1 == null) {
         var2 = DEFAULT_PROPERTIES.getProperty(var0);
      }

      return var2;
   }

   public static boolean isIdent(char var0) {
      boolean[] var2 = identifierFlags;
      boolean var1;
      if (var0 < var2.length && var2[var0]) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public static boolean isValidJsonpQueryParam(String var0) {
      if (var0 != null && var0.length() != 0) {
         int var3 = var0.length();

         for (int var2 = 0; var2 < var3; var2++) {
            char var1 = var0.charAt(var2);
            if (var1 != '.' && !isIdent(var1)) {
               return false;
            }
         }

         return true;
      } else {
         return false;
      }
   }

   public static void loadPropertiesFromFile() {
      InputStream var0 = AccessController.doPrivileged(new PrivilegedAction<InputStream>() {
         public InputStream run() {
            ClassLoader var1 = Thread.currentThread().getContextClassLoader();
            return var1 != null ? var1.getResourceAsStream("fastjson.properties") : ClassLoader.getSystemResourceAsStream("fastjson.properties");
         }
      });
      if (var0 != null) {
         try {
            DEFAULT_PROPERTIES.load(var0);
            var0.close();
         } catch (IOException var1) {
         }
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   public static String readAll(Reader var0) {
      StringBuilder var2 = new StringBuilder();

      Exception var10000;
      label30: {
         char[] var3;
         try {
            var3 = new char[2048];
         } catch (Exception var6) {
            var10000 = var6;
            boolean var10001 = false;
            break label30;
         }

         while (true) {
            int var1;
            try {
               var1 = var0.read(var3, 0, 2048);
            } catch (Exception var5) {
               var10000 = var5;
               boolean var8 = false;
               break;
            }

            if (var1 < 0) {
               return var2.toString();
            }

            try {
               var2.append(var3, 0, var1);
            } catch (Exception var4) {
               var10000 = var4;
               boolean var9 = false;
               break;
            }
         }
      }

      Exception var7 = var10000;
      throw new JSONException("read string from reader error", var7);
   }

   public static int stringSize(int var0) {
      int var1 = 0;

      while (var0 > sizeTable[var1]) {
         var1++;
      }

      return var1 + 1;
   }

   public static int stringSize(long var0) {
      int var2 = 1;

      for (long var3 = 10L; var2 < 19; var2++) {
         if (var0 < var3) {
            return var2;
         }

         var3 *= 10L;
      }

      return 19;
   }
}
