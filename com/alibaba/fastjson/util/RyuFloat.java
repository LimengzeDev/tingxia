package com.alibaba.fastjson.util;

public final class RyuFloat {
   private static final int[][] POW5_INV_SPLIT = new int[][]{
      {268435456, 1},
      {214748364, 1717986919},
      {171798691, 1803886265},
      {137438953, 1013612282},
      {219902325, 1192282922},
      {175921860, 953826338},
      {140737488, 763061070},
      {225179981, 791400982},
      {180143985, 203624056},
      {144115188, 162899245},
      {230584300, 1978625710},
      {184467440, 1582900568},
      {147573952, 1266320455},
      {236118324, 308125809},
      {188894659, 675997377},
      {151115727, 970294631},
      {241785163, 1981968139},
      {193428131, 297084323},
      {154742504, 1955654377},
      {247588007, 1840556814},
      {198070406, 613451992},
      {158456325, 61264864},
      {253530120, 98023782},
      {202824096, 78419026},
      {162259276, 1780722139},
      {259614842, 1990161963},
      {207691874, 733136111},
      {166153499, 1016005619},
      {265845599, 337118801},
      {212676479, 699191770},
      {170141183, 988850146}
   };
   private static final int[][] POW5_SPLIT;

   static {
      int[] var4 = new int[]{536870912, 0};
      int[] var16 = new int[]{1048576000, 0};
      int[] var8 = new int[]{819200000, 0};
      int[] var7 = new int[]{1024000000, 0};
      int[] var9 = new int[]{640000000, 0};
      int[] var12 = new int[]{800000000, 0};
      int[] var27 = new int[]{625000000, 0};
      int[] var10 = new int[]{781250000, 0};
      int[] var13 = new int[]{610351562, 1073741824};
      int[] var18 = new int[]{953674316, 872415232};
      int[] var25 = new int[]{596046447, 1619001344};
      int[] var6 = new int[]{710542735, 1632302720};
      int[] var19 = new int[]{888178419, 1503507488};
      int[] var21 = new int[]{693889390, 839070905};
      int[] var0 = new int[]{867361737, 2122580455};
      int[] var20 = new int[]{542101086, 521306416};
      int[] var2 = new int[]{677626357, 1725374844};
      int[] var24 = new int[]{847032947, 546105819};
      int[] var22 = new int[]{1058791184, 145761362};
      int[] var23 = new int[]{661744490, 91100851};
      int[] var15 = new int[]{1009741958, 1466506084};
      int[] var11 = new int[]{631088724, 379695390};
      int[] var17 = new int[]{788860905, 474619238};
      int[] var3 = new int[]{986076131, 1130144959};
      int[] var26 = new int[]{616297582, 437905143};
      int[] var5 = new int[]{770371977, 1621123253};
      int[] var1 = new int[]{601853107, 1333611405};
      int[] var14 = new int[]{752316384, 1130143345};
      POW5_SPLIT = new int[][]{
         var4,
         {671088640, 0},
         {838860800, 0},
         var16,
         {655360000, 0},
         var8,
         var7,
         var9,
         var12,
         {1000000000, 0},
         var27,
         var10,
         {976562500, 0},
         var13,
         {762939453, 268435456},
         var18,
         var25,
         {745058059, 1486880768},
         {931322574, 1321730048},
         {582076609, 289210368},
         {727595761, 898383872},
         {909494701, 1659850752},
         {568434188, 1305842176},
         var6,
         var19,
         {555111512, 671256724},
         var21,
         var0,
         var20,
         var2,
         var24,
         var22,
         var23,
         {827180612, 1187617888},
         {1033975765, 1484522360},
         {646234853, 1196261931},
         {807793566, 2032198326},
         var15,
         var11,
         var17,
         var3,
         var26,
         var5,
         {962964972, 415791331},
         var1,
         var14,
         {940395480, 1412679181}
      };
   }

   public static int toString(float var0, char[] var1, int var2) {
      int var28;
      if (Float.isNaN(var0)) {
         var28 = var2 + 1;
         var1[var2] = 'N';
         int var4 = var28 + 1;
         var1[var28] = 'a';
         var28 = var4 + 1;
         var1[var4] = 'N';
      } else {
         if (var0 == Float.POSITIVE_INFINITY) {
            int var80 = var2 + 1;
            var1[var2] = 'I';
            var28 = var80 + 1;
            var1[var80] = 'n';
            var80 = var28 + 1;
            var1[var28] = 'f';
            var28 = var80 + 1;
            var1[var80] = 'i';
            var80 = var28 + 1;
            var1[var28] = 'n';
            var28 = var80 + 1;
            var1[var80] = 'i';
            var80 = var28 + 1;
            var1[var28] = 't';
            var1[var80] = 'y';
            return var80 + 1 - var2;
         }

         if (var0 == Float.NEGATIVE_INFINITY) {
            var28 = var2 + 1;
            var1[var2] = '-';
            int var58 = var28 + 1;
            var1[var28] = 'I';
            var28 = var58 + 1;
            var1[var58] = 'n';
            int var5 = var28 + 1;
            var1[var28] = 'f';
            var58 = var5 + 1;
            var1[var5] = 'i';
            var28 = var58 + 1;
            var1[var58] = 'n';
            var5 = var28 + 1;
            var1[var28] = 'i';
            var58 = var5 + 1;
            var1[var5] = 't';
            var28 = var58 + 1;
            var1[var58] = 'y';
         } else {
            int var6 = Float.floatToIntBits(var0);
            if (var6 != 0) {
               if (var6 == Integer.MIN_VALUE) {
                  int var78 = var2 + 1;
                  var1[var2] = '-';
                  var28 = var78 + 1;
                  var1[var78] = '0';
                  var78 = var28 + 1;
                  var1[var28] = '.';
                  var1[var78] = '0';
                  return var78 + 1 - var2;
               }

               int var85 = var6 >> 23 & 0xFF;
               int var62 = 8388607 & var6;
               if (var85 == 0) {
                  var28 = -149;
               } else {
                  var28 = var85 - 127 - 23;
                  var62 |= 8388608;
               }

               boolean var9;
               if (var6 < 0) {
                  var9 = true;
               } else {
                  var9 = false;
               }

               boolean var10;
               if ((var62 & 1) == 0) {
                  var10 = true;
               } else {
                  var10 = false;
               }

               var6 = var62 * 4;
               int var14 = var6 + 2;
               byte var63;
               if ((long)var62 == 8388608L && var85 > 1) {
                  var63 = 1;
               } else {
                  var63 = 2;
               }

               int var7 = var6 - var63;
               int var15 = var28 - 2;
               int var8;
               int var13;
               boolean var107;
               boolean var112;
               boolean var119;
               if (var15 >= 0) {
                  var13 = (int)((long)var15 * 3010299L / 10000000L);
                  if (var13 == 0) {
                     var28 = 1;
                  } else {
                     var28 = (int)(((long)var13 * 23219280L + 10000000L - 1L) / 10000000L);
                  }

                  var63 = -var15 + var13;
                  int[][] var27 = POW5_INV_SPLIT;
                  long var23 = (long)var27[var13][0];
                  long var19 = (long)var27[var13][1];
                  long var21 = (long)var6;
                  var28 = var28 + 59 - 1 + var63 - 31;
                  int var12 = (int)(var21 * var23 + (var21 * var19 >> 31) >> var28);
                  long var25 = (long)var14;
                  var8 = (int)(var25 * var23 + (var25 * var19 >> 31) >> var28);
                  var25 = (long)var7;
                  var112 = (int)(var23 * var25 + (var25 * var19 >> 31) >> var28);
                  if (var13 != 0 && (var8 - 1) / 10 <= var112 / 10) {
                     var85 = var13 - 1;
                     if (var85 == 0) {
                        var28 = 1;
                     } else {
                        var28 = (int)(((long)var85 * 23219280L + 10000000L - 1L) / 10000000L);
                     }

                     var85 = (int)(((long)var27[var85][0] * var21 + ((long)var27[var85][1] * var21 >> 31) >> var63 - 1 + (var28 + 59 - 1) - 31) % 10L);
                  } else {
                     var85 = 0;
                  }

                  var63 = var14;

                  for (var28 = 0; var63 > 0 && var63 % 5 == 0; var28++) {
                     var63 /= 5;
                  }

                  for (var63 = 0; var6 > 0 && var6 % 5 == 0; var63++) {
                     var6 /= 5;
                  }

                  for (var6 = 0; var7 > 0 && var7 % 5 == 0; var6++) {
                     var7 /= 5;
                  }

                  boolean var38;
                  if (var28 >= var13) {
                     var38 = true;
                  } else {
                     var38 = false;
                  }

                  boolean var67;
                  if (var63 >= var13) {
                     var67 = true;
                  } else {
                     var67 = false;
                  }

                  if (var6 >= var13) {
                     var107 = 1;
                  } else {
                     var107 = 0;
                  }

                  var6 = var112;
                  var119 = var38;
                  var112 = var67;
                  var63 = var12;
               } else {
                  var28 = -var15;
                  var13 = (int)((long)var28 * 6989700L / 10000000L);
                  var63 = var28 - var13;
                  if (var63 == 0) {
                     var28 = 1;
                  } else {
                     var28 = (int)(((long)var63 * 23219280L + 10000000L - 1L) / 10000000L);
                  }

                  int[][] var130 = POW5_SPLIT;
                  long var125 = (long)var130[var63][0];
                  long var124 = (long)var130[var63][1];
                  var28 = var13 - (var28 - 61) - 31;
                  long var126 = (long)var6;
                  var112 = (int)(var126 * var125 + (var126 * var124 >> 31) >> var28);
                  long var128 = (long)var14;
                  var8 = (int)(var128 * var125 + (var128 * var124 >> 31) >> var28);
                  var128 = (long)var7;
                  int var114 = (int)(var125 * var128 + (var128 * var124 >> 31) >> var28);
                  if (var13 != 0 && (var8 - 1) / 10 <= var114 / 10) {
                     if (++var63 == 0) {
                        var28 = 1;
                     } else {
                        var28 = (int)(((long)var63 * 23219280L + 10000000L - 1L) / 10000000L);
                     }

                     var28 = (int)(((long)var130[var63][0] * var126 + ((long)var130[var63][1] * var126 >> 31) >> var13 - 1 - (var28 - 61) - 31) % 10L);
                  } else {
                     var28 = 0;
                  }

                  boolean var88;
                  if (1 >= var13) {
                     var88 = true;
                  } else {
                     var88 = false;
                  }

                  boolean var71;
                  if (var13 < 23 && ((1 << var13 - 1) - 1 & var6) == 0) {
                     var71 = true;
                  } else {
                     var71 = false;
                  }

                  byte var101;
                  if (var7 % 2 == 1) {
                     var101 = 0;
                  } else {
                     var101 = 1;
                  }

                  boolean var102;
                  if (var101 >= var13) {
                     var102 = true;
                  } else {
                     var102 = false;
                  }

                  var107 = var102;
                  var6 = var114;
                  var13 += var15;
                  var63 = var112;
                  var112 = var71;
                  var119 = var88;
                  var85 = var28;
               }

               var28 = 1000000000;

               int var116;
               for (var116 = 10; var116 > 0 && var8 < var28; var116--) {
                  var28 /= 10;
               }

               int var18 = var13 + var116 - 1;
               boolean var118;
               if (var18 >= -3 && var18 < 7) {
                  var118 = false;
               } else {
                  var118 = true;
               }

               var28 = var8;
               if (var119) {
                  var28 = var8;
                  if (!var10) {
                     var28 = var8 - 1;
                  }
               }

               int var121 = 0;
               var8 = var28;
               var119 = (boolean)var107;
               var28 = var121;

               while (true) {
                  var121 = var8 / 10;
                  var107 = var6 / 10;
                  if (var121 <= var107 || var8 < 100 && var118) {
                     var107 = var85;
                     int var17 = var6;
                     var121 = var28;
                     int var16 = var63;
                     if (var119) {
                        var107 = var85;
                        var17 = var6;
                        var121 = var28;
                        var16 = var63;
                        if (var10) {
                           while (true) {
                              var107 = var85;
                              var17 = var6;
                              var121 = var28;
                              var16 = var63;
                              if (var6 % 10 != 0) {
                                 break;
                              }

                              if (var8 < 100 && var118) {
                                 var107 = var85;
                                 var17 = var6;
                                 var121 = var28;
                                 var16 = var63;
                                 break;
                              }

                              var8 /= 10;
                              var85 = var63 % 10;
                              var63 /= 10;
                              var6 /= 10;
                              var28++;
                           }
                        }
                     }

                     var28 = var107;
                     if (var112) {
                        var28 = var107;
                        if (var107 == 5) {
                           var28 = var107;
                           if (var16 % 2 == 0) {
                              var28 = 4;
                           }
                        }
                     }

                     byte var48;
                     if ((var16 != var17 || var119 && var10) && var28 < 5) {
                        var48 = 0;
                     } else {
                        var48 = 1;
                     }

                     var48 = var16 + var48;
                     var8 = var116 - var121;
                     if (var9) {
                        var63 = var2 + 1;
                        var1[var2] = '-';
                     } else {
                        var63 = var2;
                     }

                     if (var118) {
                        var85 = 0;

                        while (true) {
                           var6 = var48;
                           if (var85 >= var8 - 1) {
                              var1[var63] = (char)(var48 % 10 + 48);
                              var1[var63 + 1] = '.';
                              var63 += var8 + 1;
                              var48 = var63;
                              if (var8 == 1) {
                                 var1[var63] = '0';
                                 var48 = var63 + 1;
                              }

                              var85 = var48 + 1;
                              var1[var48] = 'E';
                              var48 = var85;
                              var63 = var18;
                              if (var18 < 0) {
                                 var1[var85] = '-';
                                 var63 = -var18;
                                 var48 = var85 + 1;
                              }

                              if (var63 >= 10) {
                                 var1[var48] = (char)(var63 / 10 + 48);
                                 var48++;
                              }

                              var85 = var48 + 1;
                              var1[var48] = (char)(var63 % 10 + 48);
                              var48 = var85;
                              break;
                           }

                           var48 /= 10;
                           var1[var63 + var8 - var85] = (char)(var6 % 10 + 48);
                           var85++;
                        }
                     } else if (var18 < 0) {
                        var85 = var63 + 1;
                        var1[var63] = '0';
                        var63 = var85 + 1;
                        var1[var85] = '.';

                        for (int var94 = -1; var94 > var18; var63++) {
                           var1[var63] = '0';
                           var94--;
                        }

                        var85 = 0;
                        var6 = var48;

                        for (var48 = var63; var85 < var8; var85++) {
                           var1[var63 + var8 - var85 - 1] = (char)(var6 % 10 + 48);
                           var6 /= 10;
                           var48++;
                        }
                     } else {
                        var6 = var18 + 1;
                        if (var6 >= var8) {
                           for (int var96 = 0; var96 < var8; var96++) {
                              var1[var63 + var8 - var96 - 1] = (char)(var48 % 10 + 48);
                              var48 /= 10;
                           }

                           var48 = var63 + var8;

                           for (int var76 = var8; var76 < var6; var48++) {
                              var1[var48] = '0';
                              var76++;
                           }

                           var63 = var48 + 1;
                           var1[var48] = '.';
                           var48 = var63 + 1;
                           var1[var63] = '0';
                        } else {
                           var6 = var63 + 1;

                           for (int var97 = 0; var97 < var8; var97++) {
                              if (var8 - var97 - 1 == var18) {
                                 var1[var6 + var8 - var97 - 1] = '.';
                                 var6--;
                              }

                              var1[var6 + var8 - var97 - 1] = (char)(var48 % 10 + 48);
                              var48 /= 10;
                           }

                           var48 = var63 + var8 + 1;
                        }
                     }

                     return var48 - var2;
                  }

                  boolean var89;
                  if (var6 % 10 == 0) {
                     var89 = true;
                  } else {
                     var89 = false;
                  }

                  var119 &= var89;
                  var85 = var63 % 10;
                  var63 /= 10;
                  var28++;
                  var8 = var121;
                  var6 = var107;
               }
            }

            var28 = var2 + 1;
            var1[var2] = '0';
            int var61 = var28 + 1;
            var1[var28] = '.';
            var28 = var61 + 1;
            var1[var61] = '0';
         }
      }

      return var28 - var2;
   }

   public static String toString(float var0) {
      char[] var1 = new char[15];
      return new String(var1, 0, toString(var0, var1, 0));
   }
}
