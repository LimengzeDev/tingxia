package com.google.gson.internal.bind.util;

import java.text.ParseException;
import java.text.ParsePosition;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.Locale;
import java.util.TimeZone;

public class ISO8601Utils {
   private static final TimeZone TIMEZONE_UTC = TimeZone.getTimeZone("UTC");
   private static final String UTC_ID = "UTC";

   private static boolean checkOffset(String var0, int var1, char var2) {
      boolean var3;
      if (var1 < var0.length() && var0.charAt(var1) == var2) {
         var3 = true;
      } else {
         var3 = false;
      }

      return var3;
   }

   public static String format(Date var0) {
      return format(var0, false, TIMEZONE_UTC);
   }

   public static String format(Date var0, boolean var1) {
      return format(var0, var1, TIMEZONE_UTC);
   }

   public static String format(Date var0, boolean var1, TimeZone var2) {
      GregorianCalendar var7 = new GregorianCalendar(var2, Locale.US);
      var7.setTime(var0);
      byte var4;
      if (var1) {
         var4 = 4;
      } else {
         var4 = 0;
      }

      byte var5;
      if (var2.getRawOffset() == 0) {
         var5 = 1;
      } else {
         var5 = 6;
      }

      StringBuilder var8 = new StringBuilder(19 + var4 + var5);
      padInt(var8, var7.get(1), 4);
      char var3 = '-';
      var8.append('-');
      padInt(var8, var7.get(2) + 1, 2);
      var8.append('-');
      padInt(var8, var7.get(5), 2);
      var8.append('T');
      padInt(var8, var7.get(11), 2);
      var8.append(':');
      padInt(var8, var7.get(12), 2);
      var8.append(':');
      padInt(var8, var7.get(13), 2);
      if (var1) {
         var8.append('.');
         padInt(var8, var7.get(14), 3);
      }

      var4 = var2.getOffset(var7.getTimeInMillis());
      if (var4 != 0) {
         int var6 = var4 / 60000;
         var5 = Math.abs(var6 / 60);
         var6 = Math.abs(var6 % 60);
         if (var4 >= 0) {
            var3 = '+';
         }

         var8.append(var3);
         padInt(var8, var5, 2);
         var8.append(':');
         padInt(var8, var6, 2);
      } else {
         var8.append('Z');
      }

      return var8.toString();
   }

   private static int indexOfNonDigit(String var0, int var1) {
      while (var1 < var0.length()) {
         char var2 = var0.charAt(var1);
         if (var2 < '0' || var2 > '9') {
            return var1;
         }

         var1++;
      }

      return var0.length();
   }

   private static void padInt(StringBuilder var0, int var1, int var2) {
      String var3 = Integer.toString(var1);

      for (int var4 = var2 - var3.length(); var4 > 0; var4--) {
         var0.append('0');
      }

      var0.append(var3);
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   public static Date parse(String var0, ParsePosition var1) throws ParseException {
      IllegalArgumentException var120;
      label392: {
         IndexOutOfBoundsException var133;
         label391: {
            label390: {
               label395: {
                  int var3;
                  try {
                     var3 = var1.getIndex();
                  } catch (IndexOutOfBoundsException var93) {
                     var133 = var93;
                     boolean var135 = false;
                     break label391;
                  } catch (NumberFormatException var94) {
                     var132 = var94;
                     boolean var134 = false;
                     break label390;
                  } catch (IllegalArgumentException var95) {
                     var10000 = var95;
                     boolean var10001 = false;
                     break label395;
                  }

                  int var4 = var3 + 4;

                  int var9;
                  try {
                     var9 = parseInt(var0, var3, var4);
                  } catch (IndexOutOfBoundsException var90) {
                     var133 = var90;
                     boolean var138 = false;
                     break label391;
                  } catch (NumberFormatException var91) {
                     var132 = var91;
                     boolean var137 = false;
                     break label390;
                  } catch (IllegalArgumentException var92) {
                     var10000 = var92;
                     boolean var136 = false;
                     break label395;
                  }

                  var3 = var4;

                  label380: {
                     try {
                        if (!checkOffset(var0, var4, '-')) {
                           break label380;
                        }
                     } catch (IndexOutOfBoundsException var87) {
                        var133 = var87;
                        boolean var141 = false;
                        break label391;
                     } catch (NumberFormatException var88) {
                        var132 = var88;
                        boolean var140 = false;
                        break label390;
                     } catch (IllegalArgumentException var89) {
                        var10000 = var89;
                        boolean var139 = false;
                        break label395;
                     }

                     var3 = var4 + 1;
                  }

                  var4 = var3 + 2;

                  int var10;
                  try {
                     var10 = parseInt(var0, var3, var4);
                  } catch (IndexOutOfBoundsException var84) {
                     var133 = var84;
                     boolean var144 = false;
                     break label391;
                  } catch (NumberFormatException var85) {
                     var132 = var85;
                     boolean var143 = false;
                     break label390;
                  } catch (IllegalArgumentException var86) {
                     var10000 = var86;
                     boolean var142 = false;
                     break label395;
                  }

                  var3 = var4;

                  label369: {
                     try {
                        if (!checkOffset(var0, var4, '-')) {
                           break label369;
                        }
                     } catch (IndexOutOfBoundsException var81) {
                        var133 = var81;
                        boolean var147 = false;
                        break label391;
                     } catch (NumberFormatException var82) {
                        var132 = var82;
                        boolean var146 = false;
                        break label390;
                     } catch (IllegalArgumentException var83) {
                        var10000 = var83;
                        boolean var145 = false;
                        break label395;
                     }

                     var3 = var4 + 1;
                  }

                  int var7 = var3 + 2;

                  int var11;
                  boolean var13;
                  try {
                     var11 = parseInt(var0, var3, var7);
                     var13 = checkOffset(var0, var7, 'T');
                  } catch (IndexOutOfBoundsException var78) {
                     var133 = var78;
                     boolean var150 = false;
                     break label391;
                  } catch (NumberFormatException var79) {
                     var132 = var79;
                     boolean var149 = false;
                     break label390;
                  } catch (IllegalArgumentException var80) {
                     var10000 = var80;
                     boolean var148 = false;
                     break label395;
                  }

                  if (!var13) {
                     try {
                        if (var0.length() <= var7) {
                           GregorianCalendar var121 = new GregorianCalendar(var9, var10 - 1, var11);
                           var121.setLenient(false);
                           var1.setIndex(var7);
                           return var121.getTime();
                        }
                     } catch (IndexOutOfBoundsException var75) {
                        var133 = var75;
                        boolean var153 = false;
                        break label391;
                     } catch (NumberFormatException var76) {
                        var132 = var76;
                        boolean var152 = false;
                        break label390;
                     } catch (IllegalArgumentException var77) {
                        var10000 = var77;
                        boolean var151 = false;
                        break label395;
                     }
                  }

                  int var111;
                  int var112;
                  label355: {
                     if (var13) {
                        var3 = var7 + 1;
                        var4 = var3 + 2;

                        try {
                           var111 = parseInt(var0, var3, var4);
                        } catch (IndexOutOfBoundsException var60) {
                           var133 = var60;
                           boolean var156 = false;
                           break label391;
                        } catch (NumberFormatException var61) {
                           var132 = var61;
                           boolean var155 = false;
                           break label390;
                        } catch (IllegalArgumentException var62) {
                           var10000 = var62;
                           boolean var154 = false;
                           break label395;
                        }

                        var3 = var4;

                        label351: {
                           try {
                              if (!checkOffset(var0, var4, ':')) {
                                 break label351;
                              }
                           } catch (IndexOutOfBoundsException var72) {
                              var133 = var72;
                              boolean var159 = false;
                              break label391;
                           } catch (NumberFormatException var73) {
                              var132 = var73;
                              boolean var158 = false;
                              break label390;
                           } catch (IllegalArgumentException var74) {
                              var10000 = var74;
                              boolean var157 = false;
                              break label395;
                           }

                           var3 = var4 + 1;
                        }

                        var4 = var3 + 2;

                        try {
                           var112 = parseInt(var0, var3, var4);
                        } catch (IndexOutOfBoundsException var57) {
                           var133 = var57;
                           boolean var162 = false;
                           break label391;
                        } catch (NumberFormatException var58) {
                           var132 = var58;
                           boolean var161 = false;
                           break label390;
                        } catch (IllegalArgumentException var59) {
                           var10000 = var59;
                           boolean var160 = false;
                           break label395;
                        }

                        var3 = var4;

                        label345: {
                           try {
                              if (!checkOffset(var0, var4, ':')) {
                                 break label345;
                              }
                           } catch (IndexOutOfBoundsException var69) {
                              var133 = var69;
                              boolean var165 = false;
                              break label391;
                           } catch (NumberFormatException var70) {
                              var132 = var70;
                              boolean var164 = false;
                              break label390;
                           } catch (IllegalArgumentException var71) {
                              var10000 = var71;
                              boolean var163 = false;
                              break label395;
                           }

                           var3 = var4 + 1;
                        }

                        label340: {
                           try {
                              if (var0.length() <= var3) {
                                 break label340;
                              }

                              var109 = var0.charAt(var3);
                           } catch (IndexOutOfBoundsException var66) {
                              var133 = var66;
                              boolean var168 = false;
                              break label391;
                           } catch (NumberFormatException var67) {
                              var132 = var67;
                              boolean var167 = false;
                              break label390;
                           } catch (IllegalArgumentException var68) {
                              var10000 = var68;
                              boolean var166 = false;
                              break label395;
                           }

                           if (var109 != 'Z' && var109 != '+' && var109 != '-') {
                              var7 = var3 + 2;

                              try {
                                 var3 = parseInt(var0, var3, var7);
                              } catch (IndexOutOfBoundsException var54) {
                                 var133 = var54;
                                 boolean var171 = false;
                                 break label391;
                              } catch (NumberFormatException var55) {
                                 var132 = var55;
                                 boolean var170 = false;
                                 break label390;
                              } catch (IllegalArgumentException var56) {
                                 var10000 = var56;
                                 boolean var169 = false;
                                 break label395;
                              }

                              var4 = var3;
                              if (var3 > 59) {
                                 var4 = var3;
                                 if (var3 < 63) {
                                    var4 = 59;
                                 }
                              }

                              label398: {
                                 try {
                                    if (!checkOffset(var0, var7, '.')) {
                                       break label398;
                                    }
                                 } catch (IndexOutOfBoundsException var63) {
                                    var133 = var63;
                                    boolean var174 = false;
                                    break label391;
                                 } catch (NumberFormatException var64) {
                                    var132 = var64;
                                    boolean var173 = false;
                                    break label390;
                                 } catch (IllegalArgumentException var65) {
                                    var10000 = var65;
                                    boolean var172 = false;
                                    break label395;
                                 }

                                 int var8 = var7 + 1;

                                 int var12;
                                 try {
                                    var7 = indexOfNonDigit(var0, var8 + 1);
                                    var12 = Math.min(var7, var8 + 3);
                                    var3 = parseInt(var0, var8, var12);
                                 } catch (IndexOutOfBoundsException var51) {
                                    var133 = var51;
                                    boolean var177 = false;
                                    break label391;
                                 } catch (NumberFormatException var52) {
                                    var132 = var52;
                                    boolean var176 = false;
                                    break label390;
                                 } catch (IllegalArgumentException var53) {
                                    var10000 = var53;
                                    boolean var175 = false;
                                    break label395;
                                 }

                                 var8 = var12 - var8;
                                 if (var8 != 1) {
                                    if (var8 == 2) {
                                       var3 *= 10;
                                    }
                                 } else {
                                    var3 *= 100;
                                 }

                                 var112 = var3;
                                 var3 = var111;
                                 var111 = var112;
                                 break label355;
                              }

                              var3 = var111;
                              byte var116 = 0;
                              var111 = var112;
                              var112 = var116;
                              break label355;
                           }
                        }

                        var7 = var3;
                        var3 = var111;
                        var111 = var112;
                     } else {
                        var3 = 0;
                        var111 = 0;
                     }

                     var112 = 0;
                     var4 = 0;
                  }

                  char var2;
                  label310: {
                     try {
                        if (var0.length() > var7) {
                           var2 = var0.charAt(var7);
                           break label310;
                        }
                     } catch (IndexOutOfBoundsException var48) {
                        var133 = var48;
                        boolean var180 = false;
                        break label391;
                     } catch (NumberFormatException var49) {
                        var132 = var49;
                        boolean var179 = false;
                        break label390;
                     } catch (IllegalArgumentException var50) {
                        var10000 = var50;
                        boolean var178 = false;
                        break label395;
                     }

                     try {
                        var120 = new IllegalArgumentException("No time zone indicator");
                        throw var120;
                     } catch (IndexOutOfBoundsException var45) {
                        var133 = var45;
                        boolean var183 = false;
                        break label391;
                     } catch (NumberFormatException var46) {
                        var132 = var46;
                        boolean var182 = false;
                        break label390;
                     } catch (IllegalArgumentException var47) {
                        var10000 = var47;
                        boolean var181 = false;
                        break label395;
                     }
                  }

                  String var123;
                  label403: {
                     if (var2 == 'Z') {
                        try {
                           var118 = TIMEZONE_UTC;
                        } catch (IndexOutOfBoundsException var33) {
                           var133 = var33;
                           boolean var207 = false;
                           break label391;
                        } catch (NumberFormatException var34) {
                           var132 = var34;
                           boolean var206 = false;
                           break label390;
                        } catch (IllegalArgumentException var35) {
                           var10000 = var35;
                           boolean var205 = false;
                           break label395;
                        }

                        var7++;
                     } else {
                        label402: {
                           if (var2 != '+' && var2 != '-') {
                              try {
                                 StringBuilder var124 = new StringBuilder();
                                 var124.append("Invalid time zone indicator '");
                                 var124.append(var2);
                                 var124.append("'");
                                 IndexOutOfBoundsException var119 = new IndexOutOfBoundsException(var124.toString());
                                 throw var119;
                              } catch (IndexOutOfBoundsException var18) {
                                 var133 = var18;
                                 boolean var204 = false;
                                 break label391;
                              } catch (NumberFormatException var19) {
                                 var132 = var19;
                                 boolean var203 = false;
                                 break label390;
                              } catch (IllegalArgumentException var20) {
                                 var10000 = var20;
                                 boolean var202 = false;
                                 break label395;
                              }
                           }

                           label294: {
                              try {
                                 var117 = var0.substring(var7);
                                 if (var117.length() >= 5) {
                                    break label294;
                                 }
                              } catch (IndexOutOfBoundsException var42) {
                                 var133 = var42;
                                 boolean var186 = false;
                                 break label391;
                              } catch (NumberFormatException var43) {
                                 var132 = var43;
                                 boolean var185 = false;
                                 break label390;
                              } catch (IllegalArgumentException var44) {
                                 var10000 = var44;
                                 boolean var184 = false;
                                 break label395;
                              }

                              try {
                                 StringBuilder var15 = new StringBuilder();
                                 var15.append(var117);
                                 var15.append("00");
                                 var117 = var15.toString();
                              } catch (IndexOutOfBoundsException var30) {
                                 var133 = var30;
                                 boolean var189 = false;
                                 break label391;
                              } catch (NumberFormatException var31) {
                                 var132 = var31;
                                 boolean var188 = false;
                                 break label390;
                              } catch (IllegalArgumentException var32) {
                                 var10000 = var32;
                                 boolean var187 = false;
                                 break label395;
                              }
                           }

                           label404: {
                              label286:
                              try {
                                 var7 += var117.length();
                                 if (!"+0000".equals(var117) && !"+00:00".equals(var117)) {
                                    break label286;
                                 }
                                 break label404;
                              } catch (IndexOutOfBoundsException var39) {
                                 var133 = var39;
                                 boolean var192 = false;
                                 break label391;
                              } catch (NumberFormatException var40) {
                                 var132 = var40;
                                 boolean var191 = false;
                                 break label390;
                              } catch (IllegalArgumentException var41) {
                                 var10000 = var41;
                                 boolean var190 = false;
                                 break label395;
                              }

                              try {
                                 StringBuilder var122 = new StringBuilder();
                                 var122.append("GMT");
                                 var122.append(var117);
                                 var123 = var122.toString();
                                 var118 = TimeZone.getTimeZone(var123);
                                 String var16 = var118.getID();
                                 if (!var16.equals(var123) && !var16.replace(":", "").equals(var123)) {
                                    break label403;
                                 }
                                 break label402;
                              } catch (IndexOutOfBoundsException var36) {
                                 var133 = var36;
                                 boolean var198 = false;
                                 break label391;
                              } catch (NumberFormatException var37) {
                                 var132 = var37;
                                 boolean var197 = false;
                                 break label390;
                              } catch (IllegalArgumentException var38) {
                                 var10000 = var38;
                                 boolean var196 = false;
                                 break label395;
                              }
                           }

                           try {
                              var118 = TIMEZONE_UTC;
                           } catch (IndexOutOfBoundsException var27) {
                              var133 = var27;
                              boolean var195 = false;
                              break label391;
                           } catch (NumberFormatException var28) {
                              var132 = var28;
                              boolean var194 = false;
                              break label390;
                           } catch (IllegalArgumentException var29) {
                              var10000 = var29;
                              boolean var193 = false;
                              break label395;
                           }
                        }
                     }

                     try {
                        GregorianCalendar var128 = new GregorianCalendar(var118);
                        var128.setLenient(false);
                        var128.set(1, var9);
                        var128.set(2, var10 - 1);
                        var128.set(5, var11);
                        var128.set(11, var3);
                        var128.set(12, var111);
                        var128.set(13, var4);
                        var128.set(14, var112);
                        var1.setIndex(var7);
                        return var128.getTime();
                     } catch (IndexOutOfBoundsException var24) {
                        var133 = var24;
                        boolean var210 = false;
                        break label391;
                     } catch (NumberFormatException var25) {
                        var132 = var25;
                        boolean var209 = false;
                        break label390;
                     } catch (IllegalArgumentException var26) {
                        var10000 = var26;
                        boolean var208 = false;
                        break label395;
                     }
                  }

                  try {
                     StringBuilder var17 = new StringBuilder();
                     var17.append("Mismatching time zone indicator: ");
                     var17.append(var123);
                     var17.append(" given, resolves to ");
                     var17.append(var118.getID());
                     IndexOutOfBoundsException var129 = new IndexOutOfBoundsException(var17.toString());
                     throw var129;
                  } catch (IndexOutOfBoundsException var21) {
                     var133 = var21;
                     boolean var201 = false;
                     break label391;
                  } catch (NumberFormatException var22) {
                     var132 = var22;
                     boolean var200 = false;
                     break label390;
                  } catch (IllegalArgumentException var23) {
                     var10000 = var23;
                     boolean var199 = false;
                  }
               }

               var120 = var10000;
               break label392;
            }

            var120 = var132;
            break label392;
         }

         var120 = var133;
      }

      if (var0 == null) {
         var0 = null;
      } else {
         StringBuilder var125 = new StringBuilder();
         var125.append('"');
         var125.append(var0);
         var125.append('"');
         var0 = var125.toString();
      }

      String var126;
      label254: {
         String var130 = var120.getMessage();
         if (var130 != null) {
            var126 = var130;
            if (!var130.isEmpty()) {
               break label254;
            }
         }

         StringBuilder var127 = new StringBuilder();
         var127.append("(");
         var127.append(var120.getClass().getName());
         var127.append(")");
         var126 = var127.toString();
      }

      StringBuilder var131 = new StringBuilder();
      var131.append("Failed to parse date [");
      var131.append(var0);
      var131.append("]: ");
      var131.append(var126);
      ParseException var97 = new ParseException(var131.toString(), var1.getIndex());
      var97.initCause(var120);
      throw var97;
   }

   private static int parseInt(String var0, int var1, int var2) throws NumberFormatException {
      if (var1 >= 0 && var2 <= var0.length() && var1 <= var2) {
         int var3;
         int var7;
         if (var1 < var2) {
            var3 = var1 + 1;
            var7 = Character.digit(var0.charAt(var1), 10);
            if (var7 < 0) {
               StringBuilder var6 = new StringBuilder();
               var6.append("Invalid number: ");
               var6.append(var0.substring(var1, var2));
               throw new NumberFormatException(var6.toString());
            }

            var7 = -var7;
         } else {
            var3 = var1;
            var7 = 0;
         }

         while (var3 < var2) {
            int var5 = Character.digit(var0.charAt(var3), 10);
            if (var5 < 0) {
               StringBuilder var8 = new StringBuilder();
               var8.append("Invalid number: ");
               var8.append(var0.substring(var1, var2));
               throw new NumberFormatException(var8.toString());
            }

            var7 = var7 * 10 - var5;
            var3++;
         }

         return -var7;
      } else {
         throw new NumberFormatException(var0);
      }
   }
}
