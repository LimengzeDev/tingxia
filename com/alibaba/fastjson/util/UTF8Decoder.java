package com.alibaba.fastjson.util;

import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.Charset;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.CoderResult;

public class UTF8Decoder extends CharsetDecoder {
   private static final Charset charset = Charset.forName("UTF-8");

   public UTF8Decoder() {
      super(charset, 1.0F, 1.0F);
   }

   private CoderResult decodeArrayLoop(ByteBuffer var1, CharBuffer var2) {
      byte[] var11 = var1.array();
      int var3 = var1.arrayOffset() + var1.position();
      int var6 = var1.arrayOffset() + var1.limit();
      char[] var12 = var2.array();
      int var5 = var2.arrayOffset() + var2.position();
      int var7 = var2.arrayOffset() + var2.limit();
      int var8 = Math.min(var6 - var3, var7 - var5);

      int var4;
      for (var4 = var5; var4 < var8 + var5 && var11[var3] >= 0; var3++) {
         var12[var4] = (char)var11[var3];
         var4++;
      }

      while (var3 < var6) {
         int var18 = var11[var3];
         if (var18 < 0) {
            if (var18 >> 5 == -2) {
               if (var6 - var3 < 2 || var4 >= var7) {
                  return xflow(var1, var3, var6, var2, var4, 2);
               }

               byte var22 = var11[var3 + 1];
               if (isMalformed2(var18, var22)) {
                  return malformed(var1, var3, var2, var4, 2);
               }

               var5 = var4 + 1;
               var12[var4] = (char)(var18 << 6 ^ var22 ^ 3968);
               var3 += 2;
               var4 = var5;
            } else if (var18 >> 4 == -2) {
               if (var6 - var3 < 3 || var4 >= var7) {
                  return xflow(var1, var3, var6, var2, var4, 3);
               }

               byte var21 = var11[var3 + 1];
               byte var23 = var11[var3 + 2];
               if (isMalformed3(var18, var21, var23)) {
                  return malformed(var1, var3, var2, var4, 3);
               }

               var5 = var4 + 1;
               var12[var4] = (char)(var18 << 12 ^ var21 << 6 ^ var23 ^ 8064);
               var3 += 3;
               var4 = var5;
            } else {
               if (var18 >> 3 != -2) {
                  return malformed(var1, var3, var2, var4, 1);
               }

               if (var6 - var3 >= 4 && var7 - var4 >= 2) {
                  byte var10 = var11[var3 + 1];
                  byte var9 = var11[var3 + 2];
                  int var14 = var11[var3 + 3];
                  var18 = (var18 & 7) << 18 | (var10 & 63) << 12 | (var9 & 63) << 6 | var14 & 63;
                  if (!isMalformed4(var10, var9, var14) && var18 >= 65536 && var18 <= 1114111) {
                     var14 = var4 + 1;
                     var18 -= 65536;
                     var12[var4] = (char)(var18 >> 10 & 1023 | 55296);
                     var4 = var14 + 1;
                     var12[var14] = (char)(var18 & 1023 | 56320);
                     var3 += 4;
                     continue;
                  }

                  return malformed(var1, var3, var2, var4, 4);
               }

               return xflow(var1, var3, var6, var2, var4, 4);
            }
         } else {
            if (var4 >= var7) {
               return xflow(var1, var3, var6, var2, var4, 1);
            }

            var5 = var4 + 1;
            var12[var4] = (char)var18;
            var3++;
            var4 = var5;
         }
      }

      return xflow(var1, var3, var6, var2, var4, 0);
   }

   private static boolean isMalformed2(int var0, int var1) {
      boolean var2;
      if ((var0 & 30) != 0 && (var1 & 192) == 128) {
         var2 = false;
      } else {
         var2 = true;
      }

      return var2;
   }

   private static boolean isMalformed3(int var0, int var1, int var2) {
      boolean var3;
      if ((var0 != -32 || (var1 & 224) != 128) && (var1 & 192) == 128 && (var2 & 192) == 128) {
         var3 = false;
      } else {
         var3 = true;
      }

      return var3;
   }

   private static boolean isMalformed4(int var0, int var1, int var2) {
      boolean var3;
      if ((var0 & 192) == 128 && (var1 & 192) == 128 && (var2 & 192) == 128) {
         var3 = false;
      } else {
         var3 = true;
      }

      return var3;
   }

   private static boolean isNotContinuation(int var0) {
      boolean var1;
      if ((var0 & 192) != 128) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   private static CoderResult lookupN(ByteBuffer var0, int var1) {
      for (int var2 = 1; var2 < var1; var2++) {
         if (isNotContinuation(var0.get())) {
            return CoderResult.malformedForLength(var2);
         }
      }

      return CoderResult.malformedForLength(var1);
   }

   private static CoderResult malformed(ByteBuffer var0, int var1, CharBuffer var2, int var3, int var4) {
      ((Buffer)var0).position(var1 - var0.arrayOffset());
      CoderResult var5 = malformedN(var0, var4);
      ((Buffer)var0).position(var1);
      ((Buffer)var2).position(var3);
      return var5;
   }

   public static CoderResult malformedN(ByteBuffer var0, int var1) {
      int var2 = 1;
      if (var1 != 1) {
         if (var1 == 2) {
            return CoderResult.malformedForLength(1);
         } else if (var1 != 3) {
            if (var1 != 4) {
               throw new IllegalStateException();
            } else {
               var1 = var0.get() & 255;
               var2 = var0.get() & 255;
               if (var1 > 244 || var1 == 240 && (var2 < 144 || var2 > 191) || var1 == 244 && (var2 & 240) != 128 || isNotContinuation(var2)) {
                  return CoderResult.malformedForLength(1);
               } else {
                  return isNotContinuation(var0.get()) ? CoderResult.malformedForLength(2) : CoderResult.malformedForLength(3);
               }
            }
         } else {
            byte var5 = var0.get();
            byte var3 = var0.get();
            if (var5 == -32 && (var3 & 224) == 128) {
               return CoderResult.malformedForLength(var2);
            } else {
               if (isNotContinuation(var3)) {
                  var5 = (byte)var2;
               } else {
                  var5 = 2;
               }

               return CoderResult.malformedForLength(var5);
            }
         }
      } else {
         byte var4 = var0.get();
         if (var4 >> 2 == -2) {
            return var0.remaining() < 4 ? CoderResult.UNDERFLOW : lookupN(var0, 5);
         } else if (var4 >> 1 == -2) {
            return var0.remaining() < 5 ? CoderResult.UNDERFLOW : lookupN(var0, 6);
         } else {
            return CoderResult.malformedForLength(1);
         }
      }
   }

   private static CoderResult xflow(Buffer var0, int var1, int var2, Buffer var3, int var4, int var5) {
      var0.position(var1);
      var3.position(var4);
      CoderResult var6;
      if (var5 != 0 && var2 - var1 >= var5) {
         var6 = CoderResult.OVERFLOW;
      } else {
         var6 = CoderResult.UNDERFLOW;
      }

      return var6;
   }

   @Override
   protected CoderResult decodeLoop(ByteBuffer var1, CharBuffer var2) {
      return this.decodeArrayLoop(var1, var2);
   }
}
