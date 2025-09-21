package kotlin.reflect.jvm.internal.impl.protobuf;

final class Utf8 {
   private static int incompleteStateFor(int var0) {
      int var1 = var0;
      if (var0 > -12) {
         var1 = -1;
      }

      return var1;
   }

   private static int incompleteStateFor(int var0, int var1) {
      if (var0 <= -12 && var1 <= -65) {
         var0 ^= var1 << 8;
      } else {
         var0 = -1;
      }

      return var0;
   }

   private static int incompleteStateFor(int var0, int var1, int var2) {
      if (var0 <= -12 && var1 <= -65 && var2 <= -65) {
         var0 = var0 ^ var1 << 8 ^ var2 << 16;
      } else {
         var0 = -1;
      }

      return var0;
   }

   private static int incompleteStateFor(byte[] var0, int var1, int var2) {
      byte var3 = var0[var1 - 1];
      var2 -= var1;
      if (var2 != 0) {
         if (var2 != 1) {
            if (var2 == 2) {
               return incompleteStateFor(var3, var0[var1], var0[var1 + 1]);
            } else {
               throw new AssertionError();
            }
         } else {
            return incompleteStateFor(var3, var0[var1]);
         }
      } else {
         return incompleteStateFor(var3);
      }
   }

   public static boolean isValidUtf8(byte[] var0) {
      return isValidUtf8(var0, 0, var0.length);
   }

   public static boolean isValidUtf8(byte[] var0, int var1, int var2) {
      boolean var3;
      if (partialIsValidUtf8(var0, var1, var2) == 0) {
         var3 = true;
      } else {
         var3 = false;
      }

      return var3;
   }

   public static int partialIsValidUtf8(int var0, byte[] var1, int var2, int var3) {
      int var4 = var2;
      if (var0 != 0) {
         if (var2 >= var3) {
            return var0;
         }

         byte var7 = (byte)var0;
         if (var7 < -32) {
            if (var7 < -62) {
               return -1;
            }

            var0 = var2 + 1;
            if (var1[var2] > -65) {
               return -1;
            }
         } else if (var7 < -16) {
            byte var5 = (byte)(~(var0 >> 8));
            byte var9 = var5;
            var4 = var2;
            if (var5 == 0) {
               var4 = var2 + 1;
               var9 = var1[var2];
               if (var4 >= var3) {
                  return incompleteStateFor(var7, var9);
               }
            }

            if (var9 > -65 || var7 == -32 && var9 < -96 || var7 == -19 && var9 >= -96) {
               return -1;
            }

            var0 = var4 + 1;
            if (var1[var4] > -65) {
               return -1;
            }
         } else {
            byte var13 = (byte)(~(var0 >> 8));
            int var14 = 0;
            byte var11;
            if (var13 == 0) {
               var11 = var2 + 1;
               var13 = var1[var2];
               if (var11 >= var3) {
                  return incompleteStateFor(var7, var13);
               }

               var2 = var11;
               var11 = var14;
            } else {
               var11 = (byte)(var0 >> 16);
            }

            byte var6 = (byte)var11;
            var14 = var2;
            if (var11 == 0) {
               var14 = var2 + 1;
               var6 = var1[var2];
               if (var14 >= var3) {
                  return incompleteStateFor(var7, var13, var6);
               }
            }

            if (var13 > -65 || (var7 << 28) + var13 + 112 >> 30 != 0 || var6 > -65) {
               return -1;
            }

            var0 = var14 + 1;
            if (var1[var14] > -65) {
               return -1;
            }
         }

         var4 = var0;
      }

      return partialIsValidUtf8(var1, var4, var3);
   }

   public static int partialIsValidUtf8(byte[] var0, int var1, int var2) {
      while (var1 < var2 && var0[var1] >= 0) {
         var1++;
      }

      if (var1 >= var2) {
         var1 = 0;
      } else {
         var1 = partialIsValidUtf8NonAscii(var0, var1, var2);
      }

      return var1;
   }

   private static int partialIsValidUtf8NonAscii(byte[] var0, int var1, int var2) {
      while (var1 < var2) {
         int var3 = var1 + 1;
         byte var4 = var0[var1];
         var1 = var3;
         if (var4 < 0) {
            if (var4 < -32) {
               if (var3 >= var2) {
                  return var4;
               }

               if (var4 >= -62) {
                  var1 = var3 + 1;
                  if (var0[var3] <= -65) {
                     continue;
                  }
               }

               return -1;
            } else if (var4 < -16) {
               if (var3 >= var2 - 1) {
                  return incompleteStateFor(var0, var3, var2);
               }

               int var5 = var3 + 1;
               byte var7 = var0[var3];
               if (var7 <= -65 && (var4 != -32 || var7 >= -96) && (var4 != -19 || var7 < -96)) {
                  var1 = var5 + 1;
                  if (var0[var5] <= -65) {
                     continue;
                  }
               }

               return -1;
            } else {
               if (var3 >= var2 - 2) {
                  return incompleteStateFor(var0, var3, var2);
               }

               var1 = var3 + 1;
               int var8 = var0[var3];
               if (var8 <= -65 && (var4 << 28) + var8 + 112 >> 30 == 0) {
                  var8 = var1 + 1;
                  if (var0[var1] <= -65) {
                     var1 = var8 + 1;
                     if (var0[var8] <= -65) {
                        continue;
                     }
                  }
               }

               return -1;
            }
         }
      }

      return 0;
   }
}
