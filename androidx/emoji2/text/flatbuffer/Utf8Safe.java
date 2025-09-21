package androidx.emoji2.text.flatbuffer;

import java.nio.Buffer;
import java.nio.ByteBuffer;

public final class Utf8Safe extends Utf8 {
   private static int computeEncodedLength(CharSequence var0) {
      int var4 = var0.length();
      int var2 = 0;

      while (var2 < var4 && var0.charAt(var2) < 128) {
         var2++;
      }

      int var1 = var4;

      int var3;
      while (true) {
         var3 = var1;
         if (var2 >= var4) {
            break;
         }

         char var6 = var0.charAt(var2);
         if (var6 >= 2048) {
            var3 = var1 + encodedLengthGeneral(var0, var2);
            break;
         }

         var1 += 127 - var6 >>> 31;
         var2++;
      }

      if (var3 >= var4) {
         return var3;
      } else {
         StringBuilder var5 = new StringBuilder();
         var5.append("UTF-8 length does not fit in int: ");
         var5.append((long)var3 + 4294967296L);
         throw new IllegalArgumentException(var5.toString());
      }
   }

   public static String decodeUtf8Array(byte[] var0, int var1, int var2) {
      if ((var1 | var2 | var0.length - var1 - var2) < 0) {
         throw new ArrayIndexOutOfBoundsException(String.format("buffer length=%d, index=%d, size=%d", var0.length, var1, var2));
      } else {
         int var6 = var1 + var2;
         char[] var7 = new char[var2];

         for (var2 = 0; var1 < var6; var2++) {
            byte var3 = var0[var1];
            if (!Utf8.DecodeUtil.isOneByte(var3)) {
               break;
            }

            var1++;
            Utf8.DecodeUtil.handleOneByte(var3, var7, var2);
         }

         int var11 = var1;
         var1 = var2;

         while (var11 < var6) {
            int var16 = var11 + 1;
            byte var14 = var0[var11];
            if (Utf8.DecodeUtil.isOneByte(var14)) {
               var2 = var1 + 1;
               Utf8.DecodeUtil.handleOneByte(var14, var7, var1);
               var1 = var2;

               for (var11 = var16; var11 < var6; var1++) {
                  var14 = var0[var11];
                  if (!Utf8.DecodeUtil.isOneByte(var14)) {
                     break;
                  }

                  var11++;
                  Utf8.DecodeUtil.handleOneByte(var14, var7, var1);
               }
            } else if (Utf8.DecodeUtil.isTwoBytes(var14)) {
               if (var16 >= var6) {
                  throw new IllegalArgumentException("Invalid UTF-8");
               }

               Utf8.DecodeUtil.handleTwoBytes(var14, var0[var16], var7, var1);
               var11 = var16 + 1;
               var1++;
            } else if (Utf8.DecodeUtil.isThreeBytes(var14)) {
               if (var16 >= var6 - 1) {
                  throw new IllegalArgumentException("Invalid UTF-8");
               }

               var11 = var16 + 1;
               Utf8.DecodeUtil.handleThreeBytes(var14, var0[var16], var0[var11], var7, var1);
               var11++;
               var1++;
            } else {
               if (var16 >= var6 - 2) {
                  throw new IllegalArgumentException("Invalid UTF-8");
               }

               var2 = var16 + 1;
               byte var4 = var0[var16];
               var16 = var2 + 1;
               Utf8.DecodeUtil.handleFourBytes(var14, var4, var0[var2], var0[var16], var7, var1);
               var11 = var16 + 1;
               var1 = var1 + 1 + 1;
            }
         }

         return new String(var7, 0, var1);
      }
   }

   public static String decodeUtf8Buffer(ByteBuffer var0, int var1, int var2) {
      if ((var1 | var2 | var0.limit() - var1 - var2) < 0) {
         throw new ArrayIndexOutOfBoundsException(String.format("buffer limit=%d, index=%d, limit=%d", var0.limit(), var1, var2));
      } else {
         int var6 = var1 + var2;
         char[] var7 = new char[var2];

         for (var2 = 0; var1 < var6; var2++) {
            byte var3 = var0.get(var1);
            if (!Utf8.DecodeUtil.isOneByte(var3)) {
               break;
            }

            var1++;
            Utf8.DecodeUtil.handleOneByte(var3, var7, var2);
         }

         int var11 = var1;
         var1 = var2;

         while (var11 < var6) {
            int var16 = var11 + 1;
            byte var14 = var0.get(var11);
            if (Utf8.DecodeUtil.isOneByte(var14)) {
               var2 = var1 + 1;
               Utf8.DecodeUtil.handleOneByte(var14, var7, var1);
               var1 = var2;

               for (var11 = var16; var11 < var6; var1++) {
                  var14 = var0.get(var11);
                  if (!Utf8.DecodeUtil.isOneByte(var14)) {
                     break;
                  }

                  var11++;
                  Utf8.DecodeUtil.handleOneByte(var14, var7, var1);
               }
            } else if (Utf8.DecodeUtil.isTwoBytes(var14)) {
               if (var16 >= var6) {
                  throw new IllegalArgumentException("Invalid UTF-8");
               }

               Utf8.DecodeUtil.handleTwoBytes(var14, var0.get(var16), var7, var1);
               var11 = var16 + 1;
               var1++;
            } else if (Utf8.DecodeUtil.isThreeBytes(var14)) {
               if (var16 >= var6 - 1) {
                  throw new IllegalArgumentException("Invalid UTF-8");
               }

               var11 = var16 + 1;
               Utf8.DecodeUtil.handleThreeBytes(var14, var0.get(var16), var0.get(var11), var7, var1);
               var11++;
               var1++;
            } else {
               if (var16 >= var6 - 2) {
                  throw new IllegalArgumentException("Invalid UTF-8");
               }

               var2 = var16 + 1;
               byte var4 = var0.get(var16);
               var16 = var2 + 1;
               Utf8.DecodeUtil.handleFourBytes(var14, var4, var0.get(var2), var0.get(var16), var7, var1);
               var11 = var16 + 1;
               var1 = var1 + 1 + 1;
            }
         }

         return new String(var7, 0, var1);
      }
   }

   private static int encodeUtf8Array(CharSequence var0, byte[] var1, int var2, int var3) {
      int var7 = var0.length();
      int var8 = var3 + var2;

      for (var3 = 0; var3 < var7; var3++) {
         int var6 = var3 + var2;
         if (var6 >= var8) {
            break;
         }

         char var9 = var0.charAt(var3);
         if (var9 >= 128) {
            break;
         }

         var1[var6] = (byte)var9;
      }

      if (var3 == var7) {
         return var2 + var7;
      } else {
         int var18 = var2 + var3;
         var2 = var3;

         while (true) {
            if (var2 >= var7) {
               return var18;
            }

            char var5 = var0.charAt(var2);
            if (var5 < 128 && var18 < var8) {
               var3 = var18 + 1;
               var1[var18] = (byte)var5;
            } else if (var5 < 2048 && var18 <= var8 - 2) {
               int var24 = var18 + 1;
               var1[var18] = (byte)(var5 >>> 6 | 960);
               var3 = var24 + 1;
               var1[var24] = (byte)(var5 & '?' | 128);
            } else if ((var5 < '\ud800' || '\udfff' < var5) && var18 <= var8 - 3) {
               var3 = var18 + 1;
               var1[var18] = (byte)(var5 >>> '\f' | 480);
               var18 = var3 + 1;
               var1[var3] = (byte)(var5 >>> 6 & 63 | 128);
               var3 = var18 + 1;
               var1[var18] = (byte)(var5 & '?' | 128);
            } else {
               if (var18 > var8 - 4) {
                  if ('\ud800' <= var5 && var5 <= '\udfff') {
                     var3 = var2 + 1;
                     if (var3 == var0.length() || !Character.isSurrogatePair(var5, var0.charAt(var3))) {
                        throw new Utf8Safe.UnpairedSurrogateException(var2, var7);
                     }
                  }

                  StringBuilder var10 = new StringBuilder();
                  var10.append("Failed writing ");
                  var10.append(var5);
                  var10.append(" at index ");
                  var10.append(var18);
                  throw new ArrayIndexOutOfBoundsException(var10.toString());
               }

               var3 = var2 + 1;
               if (var3 == var0.length()) {
                  break;
               }

               char var4 = var0.charAt(var3);
               if (!Character.isSurrogatePair(var5, var4)) {
                  var2 = var3;
                  break;
               }

               var2 = Character.toCodePoint(var5, var4);
               int var22 = var18 + 1;
               var1[var18] = (byte)(var2 >>> 18 | 240);
               var18 = var22 + 1;
               var1[var22] = (byte)(var2 >>> 12 & 63 | 128);
               var22 = var18 + 1;
               var1[var18] = (byte)(var2 >>> 6 & 63 | 128);
               var18 = var22 + 1;
               var1[var22] = (byte)(var2 & 63 | 128);
               var2 = var3;
               var3 = var18;
            }

            var2++;
            var18 = var3;
         }

         throw new Utf8Safe.UnpairedSurrogateException(var2 - 1, var7);
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   private static void encodeUtf8Buffer(CharSequence var0, ByteBuffer var1) {
      int var10 = var0.length();
      int var6 = var1.position();
      int var5 = 0;

      int var8;
      label226: {
         int var7;
         label225:
         while (true) {
            if (var5 < var10) {
               var8 = var6;
               var7 = var5;

               char var9;
               try {
                  var9 = var0.charAt(var5);
               } catch (IndexOutOfBoundsException var23) {
                  boolean var10001 = false;
                  break;
               }

               if (var9 < 128) {
                  var8 = var6;
                  var7 = var5;

                  try {
                     var1.put(var6 + var5, (byte)var9);
                  } catch (IndexOutOfBoundsException var13) {
                     boolean var69 = false;
                     break;
                  }

                  var5++;
                  continue;
               }
            }

            if (var5 == var10) {
               var8 = var6;
               var7 = var5;

               try {
                  ((Buffer)var1).position(var6 + var5);
                  return;
               } catch (IndexOutOfBoundsException var14) {
                  boolean var68 = false;
                  break;
               }
            }

            var6 += var5;

            while (true) {
               if (var5 < var10) {
                  var8 = var6;
                  var7 = var5;

                  char var4;
                  try {
                     var4 = var0.charAt(var5);
                  } catch (IndexOutOfBoundsException var22) {
                     boolean var51 = false;
                     break label225;
                  }

                  label244: {
                     if (var4 < 128) {
                        var8 = var6;
                        var7 = var5;

                        try {
                           var1.put(var6, (byte)var4);
                        } catch (IndexOutOfBoundsException var21) {
                           boolean var67 = false;
                           break label225;
                        }
                     } else {
                        label242: {
                           label215:
                           if (var4 < 2048) {
                              var8 = var6 + 1;
                              byte var2 = (byte)(var4 >>> 6 | 192);
                              var7 = var8;

                              try {
                                 var1.put(var6, var2);
                              } catch (IndexOutOfBoundsException var32) {
                                 boolean var52 = false;
                                 break label215;
                              }

                              var7 = var8;

                              try {
                                 var1.put(var8, (byte)(var4 & '?' | 128));
                              } catch (IndexOutOfBoundsException var31) {
                                 boolean var53 = false;
                                 break label215;
                              }

                              var6 = var8;
                              break label242;
                           } else {
                              label245: {
                                 if (var4 >= '\ud800' && '\udfff' >= var4) {
                                    var7 = var5 + 1;
                                    if (var7 != var10) {
                                       var5 = var6;

                                       char var3;
                                       try {
                                          var3 = var0.charAt(var7);
                                       } catch (IndexOutOfBoundsException var29) {
                                          boolean var57 = false;
                                          break label244;
                                       }

                                       var5 = var6;

                                       label247: {
                                          try {
                                             if (!Character.isSurrogatePair(var4, var3)) {
                                                break label247;
                                             }
                                          } catch (IndexOutOfBoundsException var30) {
                                             boolean var58 = false;
                                             break label244;
                                          }

                                          var5 = var6;

                                          int var11;
                                          try {
                                             var11 = Character.toCodePoint(var4, var3);
                                          } catch (IndexOutOfBoundsException var28) {
                                             boolean var59 = false;
                                             break label244;
                                          }

                                          int var49 = var6 + 1;
                                          byte var37 = (byte)(var11 >>> 18 | 240);
                                          var5 = var49;

                                          try {
                                             var1.put(var6, var37);
                                          } catch (IndexOutOfBoundsException var27) {
                                             boolean var60 = false;
                                             break label244;
                                          }

                                          var8 = var49 + 1;
                                          var37 = (byte)(var11 >>> 12 & 63 | 128);
                                          var5 = var8;

                                          try {
                                             var1.put(var49, var37);
                                          } catch (IndexOutOfBoundsException var26) {
                                             boolean var61 = false;
                                             break label244;
                                          }

                                          var6 = var8 + 1;
                                          var37 = (byte)(var11 >>> 6 & 63 | 128);
                                          var5 = var6;

                                          try {
                                             var1.put(var8, var37);
                                          } catch (IndexOutOfBoundsException var25) {
                                             boolean var62 = false;
                                             break label244;
                                          }

                                          var5 = var6;

                                          try {
                                             var1.put(var6, (byte)(var11 & 63 | 128));
                                          } catch (IndexOutOfBoundsException var24) {
                                             boolean var63 = false;
                                             break label244;
                                          }

                                          var5 = var7;
                                          break label242;
                                       }

                                       var5 = var7;
                                    }

                                    var8 = var6;
                                    var7 = var5;

                                    Utf8Safe.UnpairedSurrogateException var12;
                                    try {
                                       var12 = new Utf8Safe.UnpairedSurrogateException;
                                    } catch (IndexOutOfBoundsException var18) {
                                       boolean var64 = false;
                                       break label225;
                                    }

                                    var8 = var6;
                                    var7 = var5;

                                    try {
                                       var12./* $VF: Unable to resugar constructor */<init>(var5, var10);
                                    } catch (IndexOutOfBoundsException var17) {
                                       boolean var65 = false;
                                       break label225;
                                    }

                                    var8 = var6;
                                    var7 = var5;

                                    try {
                                       throw var12;
                                    } catch (IndexOutOfBoundsException var15) {
                                       boolean var66 = false;
                                       break label225;
                                    }
                                 }

                                 int var48 = var6 + 1;
                                 byte var35 = (byte)(var4 >>> '\f' | 224);
                                 var7 = var48;

                                 try {
                                    var1.put(var6, var35);
                                 } catch (IndexOutOfBoundsException var33) {
                                    boolean var54 = false;
                                    break label245;
                                 }

                                 var6 = var48 + 1;
                                 var35 = (byte)(var4 >>> 6 & 63 | 128);
                                 var8 = var6;
                                 var7 = var5;

                                 try {
                                    var1.put(var48, var35);
                                 } catch (IndexOutOfBoundsException var20) {
                                    boolean var55 = false;
                                    break label225;
                                 }

                                 var8 = var6;
                                 var7 = var5;

                                 try {
                                    var1.put(var6, (byte)(var4 & '?' | 128));
                                    break label242;
                                 } catch (IndexOutOfBoundsException var19) {
                                    boolean var56 = false;
                                    break label225;
                                 }
                              }
                           }

                           var8 = var7;
                           break label226;
                        }
                     }

                     var5++;
                     var6++;
                     continue;
                  }

                  var8 = var5;
                  var5 = var7;
                  break label226;
               }

               var8 = var6;
               var7 = var5;

               try {
                  ((Buffer)var1).position(var6);
                  return;
               } catch (IndexOutOfBoundsException var16) {
                  boolean var50 = false;
                  break label225;
               }
            }
         }

         var5 = var7;
      }

      var6 = var1.position();
      int var45 = Math.max(var5, var8 - var1.position() + 1);
      StringBuilder var34 = new StringBuilder();
      var34.append("Failed writing ");
      var34.append(var0.charAt(var5));
      var34.append(" at index ");
      var34.append(var6 + var45);
      throw new ArrayIndexOutOfBoundsException(var34.toString());
   }

   private static int encodedLengthGeneral(CharSequence var0, int var1) {
      int var5 = var0.length();
      int var2 = 0;

      while (var1 < var5) {
         char var6 = var0.charAt(var1);
         int var3;
         if (var6 < 2048) {
            var2 += 127 - var6 >>> 31;
            var3 = var1;
         } else {
            int var4 = var2 + 2;
            var2 = var4;
            var3 = var1;
            if ('\ud800' <= var6) {
               var2 = var4;
               var3 = var1;
               if (var6 <= '\udfff') {
                  if (Character.codePointAt(var0, var1) < 65536) {
                     throw new Utf8Safe.UnpairedSurrogateException(var1, var5);
                  }

                  var3 = var1 + 1;
                  var2 = var4;
               }
            }
         }

         var1 = var3 + 1;
      }

      return var2;
   }

   @Override
   public String decodeUtf8(ByteBuffer var1, int var2, int var3) throws IllegalArgumentException {
      return var1.hasArray() ? decodeUtf8Array(var1.array(), var1.arrayOffset() + var2, var3) : decodeUtf8Buffer(var1, var2, var3);
   }

   @Override
   public void encodeUtf8(CharSequence var1, ByteBuffer var2) {
      if (var2.hasArray()) {
         int var3 = var2.arrayOffset();
         ((Buffer)var2).position(encodeUtf8Array(var1, var2.array(), var2.position() + var3, var2.remaining()) - var3);
      } else {
         encodeUtf8Buffer(var1, var2);
      }
   }

   @Override
   public int encodedLength(CharSequence var1) {
      return computeEncodedLength(var1);
   }

   static class UnpairedSurrogateException extends IllegalArgumentException {
      UnpairedSurrogateException(int var1, int var2) {
         StringBuilder var3 = new StringBuilder();
         var3.append("Unpaired surrogate at index ");
         var3.append(var1);
         var3.append(" of ");
         var3.append(var2);
         super(var3.toString());
      }
   }
}
