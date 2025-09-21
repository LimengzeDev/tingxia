package com.alibaba.fastjson.util;

import java.lang.reflect.Array;
import java.math.BigInteger;

public final class RyuDouble {
   private static final int[][] POW5_INV_SPLIT;
   private static final int[][] POW5_SPLIT;

   static {
      Class var3 = int.class;
      POW5_SPLIT = (int[][])Array.newInstance(var3, 326, 4);
      POW5_INV_SPLIT = (int[][])Array.newInstance(var3, 291, 4);
      BigInteger var8 = BigInteger.ONE.shiftLeft(31).subtract(BigInteger.ONE);
      BigInteger var4 = BigInteger.ONE.shiftLeft(31).subtract(BigInteger.ONE);

      for (int var0 = 0; var0 < 326; var0++) {
         BigInteger var5 = BigInteger.valueOf(5L).pow(var0);
         int var2 = var5.bitLength();
         int var1;
         if (var0 == 0) {
            var1 = 1;
         } else {
            var1 = (int)(((long)var0 * 23219280L + 10000000L - 1L) / 10000000L);
         }

         if (var1 != var2) {
            StringBuilder var9 = new StringBuilder();
            var9.append(var2);
            var9.append(" != ");
            var9.append(var1);
            throw new IllegalStateException(var9.toString());
         }

         if (var0 < POW5_SPLIT.length) {
            for (int var6 = 0; var6 < 4; var6++) {
               POW5_SPLIT[var0][var6] = var5.shiftRight(var2 - 121 + (3 - var6) * 31).and(var8).intValue();
            }
         }

         if (var0 < POW5_INV_SPLIT.length) {
            var5 = BigInteger.ONE.shiftLeft(var2 + 121).divide(var5).add(BigInteger.ONE);

            for (int var7 = 0; var7 < 4; var7++) {
               if (var7 == 0) {
                  POW5_INV_SPLIT[var0][var7] = var5.shiftRight((3 - var7) * 31).intValue();
               } else {
                  POW5_INV_SPLIT[var0][var7] = var5.shiftRight((3 - var7) * 31).and(var4).intValue();
               }
            }
         }
      }
   }

   public static int toString(double var0, char[] var2, int var3) {
      if (Double.isNaN(var0)) {
         int var104 = var3 + 1;
         var2[var3] = 'N';
         int var136 = var104 + 1;
         var2[var104] = 'a';
         var104 = var136 + 1;
         var2[var136] = 'N';
         return var104 - var3;
      } else {
         int var78;
         if (var0 == Double.POSITIVE_INFINITY) {
            int var5 = var3 + 1;
            var2[var3] = 'I';
            var78 = var5 + 1;
            var2[var5] = 'n';
            int var6 = var78 + 1;
            var2[var78] = 'f';
            var5 = var6 + 1;
            var2[var6] = 'i';
            var78 = var5 + 1;
            var2[var5] = 'n';
            var6 = var78 + 1;
            var2[var78] = 'i';
            var5 = var6 + 1;
            var2[var6] = 't';
            var78 = var5 + 1;
            var2[var5] = 'y';
         } else {
            if (var0 == Double.NEGATIVE_INFINITY) {
               var78 = var3 + 1;
               var2[var3] = '-';
               int var132 = var78 + 1;
               var2[var78] = 'I';
               var78 = var132 + 1;
               var2[var132] = 'n';
               var132 = var78 + 1;
               var2[var78] = 'f';
               var78 = var132 + 1;
               var2[var132] = 'i';
               var132 = var78 + 1;
               var2[var78] = 'n';
               var78 = var132 + 1;
               var2[var132] = 'i';
               var132 = var78 + 1;
               var2[var78] = 't';
               var78 = var132 + 1;
               var2[var132] = 'y';
               return var78 - var3;
            }

            long var16 = Double.doubleToLongBits(var0);
            long var214;
            int var138 = (var214 = var16 - 0L) == 0L ? 0 : (var214 < 0L ? -1 : 1);
            if (var138 == 0) {
               var78 = var3 + 1;
               var2[var3] = '0';
               int var131 = var78 + 1;
               var2[var78] = '.';
               var78 = var131 + 1;
               var2[var131] = '0';
               return var78 - var3;
            }

            if (var16 == Long.MIN_VALUE) {
               int var107 = var3 + 1;
               var2[var3] = '-';
               var78 = var107 + 1;
               var2[var107] = '0';
               var107 = var78 + 1;
               var2[var78] = '.';
               var78 = var107 + 1;
               var2[var107] = '0';
            } else {
               var78 = (int)(var16 >>> 52 & 2047L);
               var16 &= 4503599627370495L;
               int var109;
               if (var78 == 0) {
                  var109 = -1074;
               } else {
                  var109 = var78 - 1023 - 52;
                  var16 |= 4503599627370496L;
               }

               boolean var10;
               if (var138 < 0) {
                  var10 = true;
               } else {
                  var10 = false;
               }

               boolean var11;
               if ((var16 & 1L) == 0L) {
                  var11 = true;
               } else {
                  var11 = false;
               }

               long var22 = 4L * var16;
               long var42 = var22 + 2L;
               byte var81;
               if (var16 == 4503599627370496L && var78 > 1) {
                  var81 = 0;
               } else {
                  var81 = 1;
               }

               long var24 = var22 - 1L - (long)var81;
               var138 = var109 - 2;
               int var8 = 3;
               boolean var113;
               boolean var140;
               int var152;
               long var169;
               long var175;
               if (var138 >= 0) {
                  var152 = Math.max(0, (int)((long)var138 * 3010299L / 10000000L) - 1);
                  if (var152 == 0) {
                     var81 = 1;
                  } else {
                     var81 = (int)(((long)var152 * 23219280L + 10000000L - 1L) / 10000000L);
                  }

                  int var159 = -var138 + var152 + (var81 + 122 - 1) - 93 - 21;
                  if (var159 < 0) {
                     StringBuilder var76 = new StringBuilder();
                     var76.append("");
                     var76.append(var159);
                     throw new IllegalArgumentException(var76.toString());
                  }

                  long var188;
                  long var190;
                  long var192;
                  long var195;
                  long var198;
                  long var201;
                  long var204;
                  long var205;
                  long var206;
                  long var207;
                  label450: {
                     label449: {
                        int[] var213 = POW5_INV_SPLIT[var152];
                        var192 = var22 >>> 31;
                        var206 = var22 & 2147483647L;
                        var198 = (long)var213[0];
                        var195 = (long)var213[0];
                        var188 = (long)var213[1];
                        var201 = (long)var213[1];
                        var190 = (long)var213[2];
                        var204 = (long)var213[2];
                        var207 = (long)var213[3];
                        var205 = (long)var213[3];
                        long var56 = var42 >>> 31;
                        long var165 = var42 & 2147483647L;
                        long var66 = (long)var213[0];
                        long var58 = (long)var213[0];
                        long var72 = (long)var213[1];
                        long var64 = (long)var213[1];
                        long var70 = (long)var213[2];
                        long var68 = (long)var213[2];
                        long var60 = (long)var213[3];
                        long var62 = (long)var213[3];
                        long var209 = var24 >>> 31;
                        long var54 = var24 & 2147483647L;
                        long var208 = (long)var213[0];
                        var175 = (long)var213[0];
                        long var52 = (long)var213[1];
                        var169 = (long)var213[1];
                        var81 = var213[2];
                        var16 = (
                                 (((var165 * var62 >>> 31) + var68 * var165 + var56 * var60 >>> 31) + var64 * var165 + var70 * var56 >>> 31)
                                       + var58 * var165
                                       + var72 * var56
                                    >>> 21
                              )
                              + (var66 * var56 << 10)
                           >>> var159;
                        var56 = (long)var81;
                        var58 = (long)var213[2];
                        var60 = (long)var213[3];
                        var175 = (
                                 (((var54 * (long)var213[3] >>> 31) + var58 * var54 + var209 * var60 >>> 31) + var169 * var54 + var56 * var209 >>> 31)
                                       + var175 * var54
                                       + var52 * var209
                                    >>> 21
                              )
                              + (var208 * var209 << 10)
                           >>> var159;
                        var169 = var16;
                        if (var152 <= 21) {
                           long var215;
                           var81 = (var215 = var22 % 5L - 0L) == 0L ? 0 : (var215 < 0L ? -1 : 1);
                           if (!var81) {
                              if (var81) {
                                 var81 = 0;
                              } else if (var22 % 25L != 0L) {
                                 var81 = 1;
                              } else if (var22 % 125L != 0L) {
                                 var81 = 2;
                              } else if (var22 % 625L != 0L) {
                                 var81 = 3;
                              } else {
                                 var169 = var22 / 625L;
                                 var113 = 4;

                                 while (true) {
                                    var81 = var113;
                                    if (var169 <= 0L) {
                                       break;
                                    }

                                    if (var169 % 5L != 0L) {
                                       var81 = var113;
                                       break;
                                    }

                                    var169 /= 5L;
                                    var113++;
                                 }
                              }

                              boolean var91;
                              if (var81 >= var152) {
                                 var91 = true;
                              } else {
                                 var91 = false;
                              }

                              var140 = var91;
                              var88 = false;
                              break label450;
                           }

                           if (var11) {
                              if (var24 % 5L != 0L) {
                                 var81 = 0;
                              } else if (var24 % 25L != 0L) {
                                 var81 = 1;
                              } else if (var24 % 125L != 0L) {
                                 var81 = 2;
                              } else if (var24 % 625L != 0L) {
                                 var81 = 3;
                              } else {
                                 var169 = var24 / 625L;
                                 var113 = 4;

                                 while (true) {
                                    var81 = var113;
                                    if (var169 <= 0L) {
                                       break;
                                    }

                                    if (var169 % 5L != 0L) {
                                       var81 = var113;
                                       break;
                                    }

                                    var169 /= 5L;
                                    var113++;
                                 }
                              }

                              var169 = var16;
                              if (var81 >= var152) {
                                 var88 = true;
                                 break label449;
                              }
                           } else {
                              if (var42 % 5L != 0L) {
                                 var81 = 0;
                              } else if (var42 % 25L != 0L) {
                                 var81 = 1;
                              } else if (var42 % 125L != 0L) {
                                 var81 = 2;
                              } else if (var42 % 625L != 0L) {
                                 var81 = 3;
                              } else {
                                 var169 = var42 / 625L;
                                 var113 = 4;

                                 while (true) {
                                    var81 = var113;
                                    if (var169 <= 0L) {
                                       break;
                                    }

                                    if (var169 % 5L != 0L) {
                                       var81 = var113;
                                       break;
                                    }

                                    var169 /= 5L;
                                    var113++;
                                 }
                              }

                              var169 = var16;
                              if (var81 >= var152) {
                                 var169 = var16 - 1L;
                              }
                           }
                        }

                        var88 = false;
                        var16 = var169;
                     }

                     var140 = 0;
                  }

                  var22 = (
                           (((var206 * var205 >>> 31) + var204 * var206 + var192 * var207 >>> 31) + var201 * var206 + var190 * var192 >>> 31)
                                 + var195 * var206
                                 + var188 * var192
                              >>> 21
                        )
                        + (var198 * var192 << 10)
                     >>> var159;
                  var169 = var175;
                  var113 = var88;
                  var175 = var22;
               } else {
                  var113 = -var138;
                  int var9 = Math.max(0, (int)((long)var113 * 6989700L / 10000000L) - 1);
                  var152 = var113 - var9;
                  if (var152 == 0) {
                     var113 = 1;
                  } else {
                     var113 = (int)(((long)var152 * 23219280L + 10000000L - 1L) / 10000000L);
                  }

                  var113 = var9 - (var113 - 121) - 93 - 21;
                  if (var113 < 0) {
                     StringBuilder var75 = new StringBuilder();
                     var75.append("");
                     var75.append(var113);
                     throw new IllegalArgumentException(var75.toString());
                  }

                  int[] var74 = POW5_SPLIT[var152];
                  long var48 = var22 >>> 31;
                  long var40 = var22 & 2147483647L;
                  long var44 = (long)var74[0];
                  long var46 = (long)var74[0];
                  long var36 = (long)var74[1];
                  long var34 = (long)var74[1];
                  long var50 = (long)var74[2];
                  long var38 = (long)var74[2];
                  long var32 = (long)var74[3];
                  var175 = (long)var74[3];
                  var16 = var42 >>> 31;
                  long var30 = var42 & 2147483647L;
                  var169 = (long)var74[0];
                  long var28 = (long)var74[0];
                  long var26 = (long)var74[1];
                  var175 = (
                           (((var40 * var175 >>> 31) + var38 * var40 + var48 * var32 >>> 31) + var34 * var40 + var50 * var48 >>> 31)
                                 + var46 * var40
                                 + var36 * var48
                              >>> 21
                        )
                        + (var44 * var48 << 10)
                     >>> var113;
                  var38 = (long)var74[1];
                  var36 = (long)var74[2];
                  var32 = (long)var74[2];
                  var34 = (long)var74[3];
                  var16 = (
                           (((var30 * (long)var74[3] >>> 31) + var32 * var30 + var16 * var34 >>> 31) + var38 * var30 + var36 * var16 >>> 31)
                                 + var28 * var30
                                 + var26 * var16
                              >>> 21
                        )
                        + (var169 * var16 << 10)
                     >>> var113;
                  var169 = var24 >>> 31;
                  var28 = var24 & 2147483647L;
                  var26 = (long)var74[0];
                  var30 = (long)var74[0];
                  var36 = (long)var74[1];
                  var24 = (long)var74[1];
                  var38 = (long)var74[2];
                  var32 = (long)var74[2];
                  var34 = (long)var74[3];
                  var169 = (
                           (((var28 * (long)var74[3] >>> 31) + var32 * var28 + var169 * var34 >>> 31) + var24 * var28 + var38 * var169 >>> 31)
                                 + var30 * var28
                                 + var36 * var169
                              >>> 21
                        )
                        + (var26 * var169 << 10)
                     >>> var113;
                  var152 = var9 + var138;
                  if (var9 <= 1) {
                     if (var11) {
                        boolean var82;
                        if (var81 == 1) {
                           var82 = true;
                        } else {
                           var82 = false;
                        }

                        var113 = var82;
                     } else {
                        var16--;
                        var113 = 0;
                     }

                     var140 = 1;
                  } else if (var9 < 63) {
                     boolean var83;
                     if ((var22 & (1L << var9 - 1) - 1L) == 0L) {
                        var83 = true;
                     } else {
                        var83 = false;
                     }

                     var113 = 0;
                     var140 = var83;
                  } else {
                     var113 = 0;
                     var140 = 0;
                  }
               }

               byte var92;
               if (var16 >= 1000000000000000000L) {
                  var92 = 19;
               } else if (var16 >= 100000000000000000L) {
                  var92 = 18;
               } else if (var16 >= 10000000000000000L) {
                  var92 = 17;
               } else if (var16 >= 1000000000000000L) {
                  var92 = 16;
               } else if (var16 >= 100000000000000L) {
                  var92 = 15;
               } else if (var16 >= 10000000000000L) {
                  var92 = 14;
               } else if (var16 >= 1000000000000L) {
                  var92 = 13;
               } else if (var16 >= 100000000000L) {
                  var92 = 12;
               } else if (var16 >= 10000000000L) {
                  var92 = 11;
               } else if (var16 >= 1000000000L) {
                  var92 = 10;
               } else if (var16 >= 100000000L) {
                  var92 = 9;
               } else if (var16 >= 10000000L) {
                  var92 = 8;
               } else if (var16 >= 1000000L) {
                  var92 = 7;
               } else if (var16 >= 100000L) {
                  var92 = 6;
               } else if (var16 >= 10000L) {
                  var92 = 5;
               } else if (var16 >= 1000L) {
                  var92 = 4;
               } else if (var16 >= 100L) {
                  var92 = var8;
               } else if (var16 >= 10L) {
                  var92 = 2;
               } else {
                  var92 = 1;
               }

               int var15 = var152 + var92 - 1;
               boolean var12;
               if (var15 >= -3 && var15 < 7) {
                  var12 = false;
               } else {
                  var12 = true;
               }

               if (!var113 && !var140) {
                  var113 = 0;
                  var140 = 0;

                  while (true) {
                     var24 = var16 / 10L;
                     var22 = var169 / 10L;
                     if (var24 <= var22 || var16 < 100L && var12) {
                        byte var145;
                        if (var175 != var169 && var140 < 5) {
                           var145 = 0;
                        } else {
                           var145 = 1;
                        }

                        var16 = var175 + (long)var145;
                        break;
                     }

                     var140 = (int)(var175 % 10L);
                     var175 /= 10L;
                     var113++;
                     var16 = var24;
                     var169 = var22;
                  }
               } else {
                  var8 = 0;
                  int var160 = 0;
                  var22 = var16;
                  var16 = var175;
                  boolean var153 = (boolean)var140;
                  var140 = var160;
                  boolean var13 = (boolean)var113;

                  while (true) {
                     var24 = var22 / 10L;
                     var175 = var169 / 10L;
                     if (var24 <= var175 || var22 < 100L && var12) {
                        var24 = var169;
                        var160 = var8;
                        var113 = var140;
                        boolean var14 = var153;
                        var175 = var16;
                        if (var13) {
                           var24 = var169;
                           var160 = var8;
                           var113 = var140;
                           var14 = var153;
                           var175 = var16;
                           if (var11) {
                              while (true) {
                                 var24 = var169;
                                 var160 = var8;
                                 var113 = var140;
                                 var14 = var153;
                                 var175 = var16;
                                 if (var169 % 10L != 0L) {
                                    break;
                                 }

                                 if (var22 < 100L && var12) {
                                    var24 = var169;
                                    var160 = var8;
                                    var113 = var140;
                                    var14 = var153;
                                    var175 = var16;
                                    break;
                                 }

                                 boolean var120;
                                 if (var8 == 0) {
                                    var120 = true;
                                 } else {
                                    var120 = false;
                                 }

                                 var153 &= var120;
                                 var8 = (int)(var16 % 10L);
                                 var22 /= 10L;
                                 var16 /= 10L;
                                 var169 /= 10L;
                                 var140++;
                              }
                           }
                        }

                        var140 = var160;
                        if (var14) {
                           var140 = var160;
                           if (var160 == 5) {
                              var140 = var160;
                              if (var175 % 2L == 0L) {
                                 var140 = 4;
                              }
                           }
                        }

                        byte var143;
                        if ((var175 != var24 || var13 && var11) && var140 < 5) {
                           var143 = 0;
                        } else {
                           var143 = 1;
                        }

                        var16 = var175 + (long)var143;
                        break;
                     }

                     boolean var117;
                     if (var169 % 10L == 0L) {
                        var117 = true;
                     } else {
                        var117 = false;
                     }

                     var13 &= var117;
                     if (var8 == 0) {
                        var117 = true;
                     } else {
                        var117 = false;
                     }

                     var153 &= var117;
                     var8 = (int)(var16 % 10L);
                     var16 /= 10L;
                     var140++;
                     var22 = var24;
                     var169 = var175;
                  }
               }

               var8 = var92 - var113;
               if (var10) {
                  var92 = var3 + 1;
                  var2[var3] = '-';
               } else {
                  var92 = var3;
               }

               if (!var12) {
                  if (var15 < 0) {
                     var113 = var92 + 1;
                     var2[var92] = '0';
                     var92 = var113 + 1;
                     var2[var113] = '.';

                     for (int var125 = -1; var125 > var15; var92++) {
                        var2[var92] = '0';
                        var125--;
                     }

                     var113 = var92;
                     var152 = 0;

                     while (true) {
                        var140 = var113;
                        if (var152 >= var8) {
                           break;
                        }

                        var2[var92 + var8 - var152 - 1] = (char)((int)(var16 % 10L + 48L));
                        var16 /= 10L;
                        var113++;
                        var152++;
                     }
                  } else {
                     var140 = var15 + 1;
                     if (var140 >= var8) {
                        for (int var127 = 0; var127 < var8; var127++) {
                           var2[var92 + var8 - var127 - 1] = (char)((int)(var16 % 10L + 48L));
                           var16 /= 10L;
                        }

                        var92 += var8;

                        for (int var128 = var8; var128 < var140; var92++) {
                           var2[var92] = '0';
                           var128++;
                        }

                        var113 = var92 + 1;
                        var2[var92] = '.';
                        var140 = var113 + 1;
                        var2[var113] = '0';
                     } else {
                        var140 = var92 + 1;

                        for (int var130 = 0; var130 < var8; var130++) {
                           if (var8 - var130 - 1 == var15) {
                              var2[var140 + var8 - var130 - 1] = '.';
                              var140--;
                           }

                           var2[var140 + var8 - var130 - 1] = (char)((int)(var16 % 10L + 48L));
                           var16 /= 10L;
                        }

                        var140 = var92 + var8 + 1;
                     }
                  }

                  return var140 - var3;
               }

               for (int var121 = 0; var121 < var8 - 1; var121++) {
                  var140 = (int)(var16 % 10L);
                  var16 /= 10L;
                  var2[var92 + var8 - var121] = (char)(var140 + 48);
               }

               var2[var92] = (char)((int)(var16 % 10L + 48L));
               var2[var92 + 1] = '.';
               var113 = var92 + var8 + 1;
               var92 = var113;
               if (var8 == 1) {
                  var2[var113] = '0';
                  var92 = var113 + 1;
               }

               var140 = var92 + 1;
               var2[var92] = 'E';
               var113 = var140;
               var92 = var15;
               if (var15 < 0) {
                  var2[var140] = '-';
                  var92 = -var15;
                  var113 = var140 + 1;
               }

               if (var92 >= 100) {
                  var8 = var113 + 1;
                  var2[var113] = (char)(var92 / 100 + 48);
                  var152 = var92 % 100;
                  var140 = var8 + 1;
                  var2[var8] = (char)(var152 / 10 + 48);
               } else {
                  var140 = var113;
                  var152 = var92;
                  if (var92 >= 10) {
                     var2[var113] = (char)(var92 / 10 + 48);
                     var140 = var113 + 1;
                     var152 = var92;
                  }
               }

               var78 = var140 + 1;
               var2[var140] = (char)(var152 % 10 + 48);
            }
         }

         return var78 - var3;
      }
   }

   public static String toString(double var0) {
      char[] var2 = new char[24];
      return new String(var2, 0, toString(var0, var2, 0));
   }
}
