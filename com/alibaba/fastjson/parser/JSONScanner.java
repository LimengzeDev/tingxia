package com.alibaba.fastjson.parser;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONException;
import com.alibaba.fastjson.util.ASMUtils;
import com.alibaba.fastjson.util.IOUtils;
import java.math.BigDecimal;
import java.math.MathContext;
import java.util.Calendar;
import java.util.Collection;
import java.util.Date;
import java.util.SimpleTimeZone;
import java.util.TimeZone;

public final class JSONScanner extends JSONLexerBase {
   private final int len;
   private final String text;

   public JSONScanner(String var1) {
      this(var1, JSON.DEFAULT_PARSER_FEATURE);
   }

   public JSONScanner(String var1, int var2) {
      super(var2);
      this.text = var1;
      this.len = var1.length();
      this.bp = -1;
      this.next();
      if (this.ch == '\ufeff') {
         this.next();
      }
   }

   public JSONScanner(char[] var1, int var2) {
      this(var1, var2, JSON.DEFAULT_PARSER_FEATURE);
   }

   public JSONScanner(char[] var1, int var2, int var3) {
      this(new String(var1, 0, var2), var3);
   }

   static boolean charArrayCompare(String var0, int var1, char[] var2) {
      int var4 = var2.length;
      if (var4 + var1 > var0.length()) {
         return false;
      } else {
         for (int var3 = 0; var3 < var4; var3++) {
            if (var2[var3] != var0.charAt(var1 + var3)) {
               return false;
            }
         }

         return true;
      }
   }

   static boolean checkDate(char var0, char var1, char var2, char var3, char var4, char var5, int var6, int var7) {
      if (var0 >= '0' && var0 <= '9' && var1 >= '0' && var1 <= '9' && var2 >= '0' && var2 <= '9' && var3 >= '0' && var3 <= '9') {
         if (var4 == '0') {
            if (var5 < '1' || var5 > '9') {
               return false;
            }
         } else {
            if (var4 != '1') {
               return false;
            }

            if (var5 != '0' && var5 != '1' && var5 != '2') {
               return false;
            }
         }

         if (var6 == 48) {
            if (var7 < 49 || var7 > 57) {
               return false;
            }

            return true;
         }

         if (var6 != 49 && var6 != 50) {
            if (var6 != 51 || var7 != 48 && var7 != 49) {
               return false;
            }

            return true;
         }

         if (var7 >= 48 && var7 <= 57) {
            return true;
         }
      }

      return false;
   }

   private boolean checkTime(char var1, char var2, char var3, char var4, char var5, char var6) {
      if (var1 == '0') {
         if (var2 < '0' || var2 > '9') {
            return false;
         }
      } else if (var1 == '1') {
         if (var2 < '0' || var2 > '9') {
            return false;
         }
      } else if (var1 != '2' || var2 < '0' || var2 > '4') {
         return false;
      }

      if (var3 >= '0' && var3 <= '5') {
         if (var4 < '0' || var4 > '9') {
            return false;
         }
      } else {
         if (var3 != '6') {
            return false;
         }

         if (var4 != '0') {
            return false;
         }
      }

      if (var5 >= '0' && var5 <= '5') {
         return var6 >= '0' && var6 <= '9';
      } else {
         return var5 != '6' ? false : var6 == '0';
      }
   }

   private boolean scanISO8601DateIfMatch(boolean var1, int var2) {
      if (var2 < 8) {
         return false;
      } else {
         char var7 = this.charAt(this.bp);
         char var11 = this.charAt(this.bp + 1);
         char var10 = var11;
         char var8 = this.charAt(this.bp + 2);
         int var15 = this.bp;
         int var17 = 3;
         char var6 = this.charAt(var15 + 3);
         char var12 = this.charAt(this.bp + 4);
         char var3 = this.charAt(this.bp + 5);
         char var4 = this.charAt(this.bp + 6);
         char var5 = this.charAt(this.bp + 7);
         if (!var1 && var2 > 13) {
            int var16 = this.charAt(this.bp + var2 - 1);
            int var86 = this.charAt(this.bp + var2 - 2);
            if (var7 == '/' && var11 == 'D' && var8 == 'a' && var6 == 't' && var12 == 'e' && var3 == '(' && var16 == 47 && var86 == 41) {
               var16 = -1;
               var86 = 6;

               while (var86 < var2) {
                  char var109 = this.charAt(this.bp + var86);
                  if (var109 == '+') {
                     var17 = var86;
                  } else {
                     if (var109 < '0') {
                        break;
                     }

                     var17 = var16;
                     if (var109 > '9') {
                        break;
                     }
                  }

                  var86++;
                  var16 = var17;
               }

               if (var16 == -1) {
                  return false;
               }

               var2 = this.bp + 6;
               long var19 = Long.parseLong(this.subString(var2, this.bp + var16 - var2));
               this.calendar = Calendar.getInstance(this.timeZone, this.locale);
               this.calendar.setTimeInMillis(var19);
               this.token = 5;
               return true;
            }
         }

         label570:
         if (var2 != 8 && var2 != 14) {
            if (var2 == 16) {
               char var87 = this.charAt(this.bp + 10);
               if (var87 == 'T' || var87 == ' ') {
                  break label570;
               }
            }

            if (var2 != 17 || this.charAt(this.bp + 6) == '-') {
               if (var2 < 9) {
                  return false;
               }

               char var9;
               label481: {
                  char var84;
                  label480: {
                     label479: {
                        label630: {
                           var9 = this.charAt(this.bp + 8);
                           var84 = this.charAt(this.bp + 9);
                           label475:
                           if ((var12 != '-' || var5 != '-') && (var12 != '/' || var5 != '/')) {
                              if (var12 == '-' && var4 == '-') {
                                 if (var9 == ' ') {
                                    var88 = 8;
                                    break label630;
                                 }

                                 var88 = 9;
                              } else {
                                 label621: {
                                    if ((var8 != '.' || var3 != '.') && (var8 != '-' || var3 != '-')) {
                                       if (var9 == 'T') {
                                          var88 = 8;
                                          var84 = var12;
                                          var12 = var3;
                                          var9 = var4;
                                          var10 = var5;
                                          break label480;
                                       }

                                       if (var12 != 24180 && var12 != '년') {
                                          return false;
                                       }

                                       if (var5 != 26376 && var5 != '월') {
                                          if (var4 != 26376 && var4 != '월') {
                                             return false;
                                          }

                                          if (var9 == 26085 || var9 == '일') {
                                             var88 = 10;
                                             break label630;
                                          }

                                          if (var84 != 26085 && var84 != '일') {
                                             return false;
                                          }

                                          var88 = 10;
                                          break label621;
                                       }

                                       if (var84 != 26085 && var84 != '일') {
                                          if (this.charAt(this.bp + 10) != 26085 && this.charAt(this.bp + 10) != '일') {
                                             return false;
                                          }

                                          var88 = 11;
                                          break label479;
                                       }

                                       var88 = 10;
                                       break label475;
                                    }

                                    var8 = var6;
                                    var88 = 10;
                                    var3 = var4;
                                    var4 = var5;
                                    var5 = var9;
                                    var6 = var84;
                                    var7 = var8;
                                    var8 = var12;
                                    var9 = var7;
                                    break label481;
                                 }
                              }

                              byte var82 = 48;
                              var8 = var3;
                              var4 = var11;
                              var10 = var9;
                              var9 = var5;
                              var3 = var7;
                              var5 = var8;
                              var7 = (char)var82;
                              break label481;
                           } else {
                              if (var84 != ' ') {
                                 var88 = 10;
                                 break label479;
                              }

                              var88 = 9;
                           }

                           byte var46 = 48;
                           var10 = var9;
                           var9 = (char)var46;
                           var12 = var4;
                           var84 = var3;
                           break label480;
                        }

                        byte var83 = 48;
                        var4 = var11;
                        var3 = var7;
                        var10 = var5;
                        byte var79 = 48;
                        var5 = var8;
                        var7 = (char)var83;
                        var8 = var3;
                        var9 = (char)var79;
                        break label481;
                     }

                     var5 = var8;
                     var4 = var11;
                     var10 = var84;
                     var3 = var7;
                     var7 = var3;
                     var8 = var4;
                     break label481;
                  }

                  var4 = var11;
                  var3 = var7;
                  var5 = var8;
                  var7 = var84;
                  var8 = var12;
               }

               if (!checkDate(var3, var4, var5, var6, var7, var8, var9, var10)) {
                  return false;
               }

               this.setCalendar(var3, var4, var5, var6, var7, var8, var9, var10);
               var3 = this.charAt(this.bp + var88);
               if (var3 == 'T' && var2 == 16 && var88 == 8 && this.charAt(this.bp + 15) == 'Z') {
                  var3 = this.charAt(this.bp + var88 + 1);
                  var4 = this.charAt(this.bp + var88 + 2);
                  var6 = this.charAt(this.bp + var88 + 3);
                  var8 = this.charAt(this.bp + var88 + 4);
                  var7 = this.charAt(this.bp + var88 + 5);
                  var5 = this.charAt(this.bp + var88 + 6);
                  if (!this.checkTime(var3, var4, var6, var8, var7, var5)) {
                     return false;
                  }

                  this.setTime(var3, var4, var6, var8, var7, var5);
                  this.calendar.set(14, 0);
                  if (this.calendar.getTimeZone().getRawOffset() != 0) {
                     String[] var111 = TimeZone.getAvailableIDs(0);
                     if (var111.length > 0) {
                        TimeZone var112 = TimeZone.getTimeZone(var111[0]);
                        this.calendar.setTimeZone(var112);
                     }
                  }

                  this.token = 5;
                  return true;
               } else {
                  if (var3 == 'T' || var3 == ' ' && !var1) {
                     if (var2 < var88 + 9) {
                        return false;
                     }

                     if (this.charAt(this.bp + var88 + 3) != ':') {
                        return false;
                     }

                     if (this.charAt(this.bp + var88 + 6) != ':') {
                        return false;
                     }

                     var7 = this.charAt(this.bp + var88 + 1);
                     var6 = this.charAt(this.bp + var88 + 2);
                     var8 = this.charAt(this.bp + var88 + 4);
                     var5 = this.charAt(this.bp + var88 + 5);
                     var3 = this.charAt(this.bp + var88 + 7);
                     var4 = this.charAt(this.bp + var88 + 8);
                     if (!this.checkTime(var7, var6, var8, var5, var3, var4)) {
                        return false;
                     }

                     this.setTime(var7, var6, var8, var5, var3, var4);
                     int var18 = this.charAt(this.bp + var88 + 9);
                     int var94 = -1;
                     byte var24;
                     if (var18 == 46) {
                        var18 = var88 + 11;
                        if (var2 < var18) {
                           return false;
                        }

                        char var95 = this.charAt(this.bp + var88 + 10);
                        if (var95 < '0' || var95 > '9') {
                           return false;
                        }

                        label405: {
                           var94 = var95 - '0';
                           if (var2 > var18) {
                              char var23 = this.charAt(this.bp + var88 + 11);
                              if (var23 >= '0' && var23 <= '9') {
                                 var94 = var94 * 10 + (var23 - '0');
                                 var24 = 2;
                                 break label405;
                              }
                           }

                           var24 = 1;
                        }

                        if (var24 == 2) {
                           char var107 = this.charAt(this.bp + var88 + 12);
                           if (var107 >= '0' && var107 <= '9') {
                              var94 = var107 - '0' + var94 * 10;
                              var24 = 3;
                           }
                        }
                     } else {
                        byte var108 = 0;
                        var24 = var94;
                        var94 = var108;
                     }

                     this.calendar.set(14, var94);
                     var3 = this.charAt(this.bp + var88 + 10 + var24);
                     var5 = var3;
                     var94 = var24;
                     if (var3 == ' ') {
                        var94 = var24 + 1;
                        var5 = this.charAt(this.bp + var88 + 10 + var94);
                     }

                     if (var5 == '+' || var5 == '-') {
                        var6 = this.charAt(this.bp + var88 + 10 + var94 + 1);
                        if (var6 < '0' || var6 > '1') {
                           return false;
                        }

                        var7 = this.charAt(this.bp + var88 + 10 + var94 + 2);
                        if (var7 < '0' || var7 > '9') {
                           return false;
                        }

                        char var26 = this.charAt(this.bp + var88 + 10 + var94 + 3);
                        var4 = '3';
                        if (var26 == ':') {
                           var4 = this.charAt(this.bp + var88 + 10 + var94 + 4);
                           var3 = this.charAt(this.bp + var88 + 10 + var94 + 5);
                           if (var4 == '4' && var3 == '5') {
                              if ((var6 != '1' || var7 != '2' && var7 != '3') && (var6 != '0' || var7 != '5' && var7 != '8')) {
                                 return false;
                              }
                           } else {
                              if (var4 != '0' && var4 != '3') {
                                 return false;
                              }

                              if (var3 != '0') {
                                 return false;
                              }
                           }

                           var24 = (byte)6;
                        } else {
                           label645: {
                              label378: {
                                 if (var26 == '0') {
                                    var4 = this.charAt(this.bp + var88 + 10 + var94 + 4);
                                    if (var4 != '0' && var4 != '3') {
                                       return false;
                                    }
                                 } else if (var26 != '3' || this.charAt(this.bp + var88 + 10 + var94 + 4) != '0') {
                                    if (var26 != '4' || this.charAt(this.bp + var88 + 10 + var94 + 4) != '5') {
                                       var4 = '0';
                                       var3 = '0';
                                       var24 = (byte)var17;
                                       break label645;
                                    }

                                    var4 = '4';
                                    var3 = '5';
                                    break label378;
                                 }

                                 var3 = '0';
                              }

                              var24 = (byte)5;
                           }
                        }

                        this.setTimeZone(var5, var6, var7, var4, var3);
                     } else if (var5 == 'Z') {
                        if (this.calendar.getTimeZone().getRawOffset() != 0) {
                           String[] var21 = TimeZone.getAvailableIDs(0);
                           if (var21.length > 0) {
                              TimeZone var110 = TimeZone.getTimeZone(var21[0]);
                              this.calendar.setTimeZone(var110);
                           }
                        }

                        var24 = (byte)1;
                     } else {
                        var24 = (byte)0;
                     }

                     var17 = this.bp;
                     var24 = var88 + 10 + var94 + var24;
                     char var89 = this.charAt(var17 + var24);
                     if (var89 != 26 && var89 != '"') {
                        return false;
                     }

                     var24 = this.bp + var24;
                     this.bp = var24;
                     this.ch = this.charAt(var24);
                     this.token = 5;
                  } else {
                     if (var3 != '"' && var3 != 26 && var3 != 26085 && var3 != '일') {
                        if (var3 != '+' && var3 != '-') {
                           return false;
                        }

                        if (this.len == var88 + 6) {
                           if (this.charAt(this.bp + var88 + 3) == ':' && this.charAt(this.bp + var88 + 4) == '0' && this.charAt(this.bp + var88 + 5) == '0') {
                              this.setTime('0', '0', '0', '0', '0', '0');
                              this.calendar.set(14, 0);
                              this.setTimeZone(var3, this.charAt(this.bp + var88 + 1), this.charAt(this.bp + var88 + 2));
                              return true;
                           }

                           return false;
                        }

                        return false;
                     }

                     this.calendar.set(11, 0);
                     this.calendar.set(12, 0);
                     this.calendar.set(13, 0);
                     this.calendar.set(14, 0);
                     var2 = this.bp + var88;
                     this.bp = var2;
                     this.ch = this.charAt(var2);
                     this.token = 5;
                  }

                  return true;
               }
            }
         }

         if (var1) {
            return false;
         } else {
            var11 = this.charAt(this.bp + 8);
            boolean var98;
            if (var12 == '-' && var5 == '-') {
               var98 = 1;
            } else {
               var98 = 0;
            }

            boolean var90;
            if (var98 && var2 == 16) {
               var90 = 1;
            } else {
               var90 = 0;
            }

            if (var98 && var2 == 17) {
               var98 = (boolean)1;
            } else {
               var98 = (boolean)0;
            }

            char var73;
            if (var98 || var90) {
               var73 = this.charAt(this.bp + 9);
               var5 = var11;
            } else if (var12 == '-' && var4 == '-') {
               var4 = var3;
               var73 = var5;
               var3 = '0';
               var5 = '0';
            } else {
               var73 = var3;
               char var14 = var4;
               var3 = var12;
               var4 = var73;
               var5 = var14;
               var73 = var5;
            }

            if (!checkDate(var7, var11, var8, var6, var3, var4, var5, var73)) {
               return false;
            } else {
               this.setCalendar(var7, var11, var8, var6, var3, var4, var5, var73);
               if (var2 == 8) {
                  var90 = 0;
                  var17 = 0;
                  var2 = 0;
                  var98 = 0;
               } else {
                  var3 = this.charAt(this.bp + 9);
                  var4 = this.charAt(this.bp + 10);
                  var6 = this.charAt(this.bp + 11);
                  var5 = this.charAt(this.bp + 12);
                  var8 = this.charAt(this.bp + 13);
                  if ((!var98 || var4 != 'T' || var8 != ':' || this.charAt(this.bp + 16) != 'Z') && (!var90 || var4 != ' ' && var4 != 'T' || var8 != ':')) {
                     var7 = var6;
                     var73 = var11;
                     var5 = var8;
                     var8 = var5;
                     var6 = var3;
                  } else {
                     var4 = this.charAt(this.bp + 14);
                     var7 = this.charAt(this.bp + 15);
                     var8 = '0';
                     byte var74 = 48;
                     var6 = var5;
                     var5 = (char)var74;
                     var73 = var6;
                  }

                  if (!this.checkTime(var73, var6, var4, var7, var8, var5)) {
                     return false;
                  }

                  if (var2 == 17 && !var98) {
                     char var100 = this.charAt(this.bp + 14);
                     char var91 = this.charAt(this.bp + 15);
                     char var30 = this.charAt(this.bp + 16);
                     if (var100 < '0' || var100 > '9') {
                        return false;
                     }

                     if (var91 < '0' || var91 > '9') {
                        return false;
                     }

                     if (var30 < '0' || var30 > '9') {
                        return false;
                     }

                     var2 = (var100 - '0') * 100 + (var91 - '0') * 10 + (var30 - '0');
                  } else {
                     var2 = 0;
                  }

                  var17 = var5 - '0' + (var8 - '0') * 10;
                  var98 = (var73 - '0') * 10 + (var6 - '0');
                  var90 = (var4 - '0') * 10 + (var7 - '0');
               }

               this.calendar.set(11, var98);
               this.calendar.set(12, var90);
               this.calendar.set(13, var17);
               this.calendar.set(14, var2);
               this.token = 5;
               return true;
            }
         }
      }
   }

   private void setCalendar(char var1, char var2, char var3, char var4, char var5, char var6, char var7, char var8) {
      this.calendar = Calendar.getInstance(this.timeZone, this.locale);
      this.calendar.set(1, (var1 - '0') * 1000 + (var2 - '0') * 100 + (var3 - '0') * 10 + (var4 - '0'));
      this.calendar.set(2, (var5 - '0') * 10 + (var6 - '0') - 1);
      this.calendar.set(5, (var7 - '0') * 10 + (var8 - '0'));
   }

   @Override
   public final String addSymbol(int var1, int var2, int var3, SymbolTable var4) {
      return var4.addSymbol(this.text, var1, var2, var3);
   }

   @Override
   protected final void arrayCopy(int var1, char[] var2, int var3, int var4) {
      this.text.getChars(var1, var4 + var1, var2, var3);
   }

   @Override
   public byte[] bytesValue() {
      int var2 = this.token;
      int var1 = 0;
      if (var2 == 26) {
         int var4 = this.np;
         var2 = this.sp;
         if (var2 % 2 == 0) {
            int var5 = var2 / 2;

            byte[] var13;
            for (var13 = new byte[var5]; var1 < var5; var1++) {
               String var9 = this.text;
               var2 = var1 * 2 + var4 + 1;
               char var6 = var9.charAt(var2);
               char var7 = this.text.charAt(var2 + 1);
               byte var3 = 48;
               byte var12;
               if (var6 <= '9') {
                  var12 = 48;
               } else {
                  var12 = 55;
               }

               if (var7 > '9') {
                  var3 = 55;
               }

               var13[var1] = (byte)(var6 - var12 << 4 | var7 - var3);
            }

            return var13;
         } else {
            StringBuilder var8 = new StringBuilder();
            var8.append("illegal state. ");
            var8.append(var2);
            throw new JSONException(var8.toString());
         }
      } else {
         return !this.hasSpecial ? IOUtils.decodeBase64(this.text, this.np + 1, this.sp) : IOUtils.decodeBase64(new String(this.sbuf, 0, this.sp));
      }
   }

   @Override
   public final boolean charArrayCompare(char[] var1) {
      return charArrayCompare(this.text, this.bp, var1);
   }

   @Override
   public final char charAt(int var1) {
      return var1 >= this.len ? '\u001a' : this.text.charAt(var1);
   }

   @Override
   protected final void copyTo(int var1, int var2, char[] var3) {
      this.text.getChars(var1, var2 + var1, var3, 0);
   }

   @Override
   public final BigDecimal decimalValue() {
      int var1;
      label25: {
         char var3 = this.charAt(this.np + this.sp - 1);
         int var2 = this.sp;
         if (var3 != 'L' && var3 != 'S' && var3 != 'B' && var3 != 'F') {
            var1 = var2;
            if (var3 != 'D') {
               break label25;
            }
         }

         var1 = var2 - 1;
      }

      if (var1 <= 65535) {
         int var5 = this.np;
         if (var1 < this.sbuf.length) {
            this.text.getChars(var5, var5 + var1, this.sbuf, 0);
            return new BigDecimal(this.sbuf, 0, var1, MathContext.UNLIMITED);
         } else {
            char[] var4 = new char[var1];
            this.text.getChars(var5, var5 + var1, var4, 0);
            return new BigDecimal(var4, 0, var1, MathContext.UNLIMITED);
         }
      } else {
         throw new JSONException("decimal overflow");
      }
   }

   @Override
   public final int indexOf(char var1, int var2) {
      return this.text.indexOf(var1, var2);
   }

   @Override
   public String info() {
      StringBuilder var5 = new StringBuilder();
      int var2 = 0;
      int var4 = 1;
      int var1 = 1;

      while (var2 < this.bp) {
         int var3 = var4;
         if (this.text.charAt(var2) == '\n') {
            var3 = var4 + 1;
            var1 = 1;
         }

         var2++;
         var1++;
         var4 = var3;
      }

      var5.append("pos ");
      var5.append(this.bp);
      var5.append(", line ");
      var5.append(var4);
      var5.append(", column ");
      var5.append(var1);
      if (this.text.length() < 65535) {
         var5.append(this.text);
      } else {
         var5.append(this.text.substring(0, 65535));
      }

      return var5.toString();
   }

   @Override
   public boolean isEOF() {
      int var1 = this.bp;
      int var2 = this.len;
      boolean var4 = true;
      boolean var3 = var4;
      if (var1 != var2) {
         if (this.ch == 26 && this.bp + 1 >= this.len) {
            var3 = var4;
         } else {
            var3 = false;
         }
      }

      return var3;
   }

   @Override
   public boolean matchField2(char[] var1) {
      while (isWhitespace(this.ch)) {
         this.next();
      }

      if (!this.charArrayCompare(var1)) {
         this.matchStat = -2;
         return false;
      } else {
         int var4 = this.bp + var1.length;
         String var5 = this.text;
         int var3 = var4 + 1;

         char var2;
         for (var2 = var5.charAt(var4); isWhitespace(var2); var3++) {
            var2 = this.text.charAt(var3);
         }

         if (var2 == ':') {
            this.bp = var3;
            this.ch = this.charAt(this.bp);
            return true;
         } else {
            this.matchStat = -2;
            return false;
         }
      }
   }

   @Override
   public final char next() {
      int var2 = this.bp + 1;
      this.bp = var2;
      char var1;
      if (var2 >= this.len) {
         var1 = 26;
      } else {
         var1 = this.text.charAt(var2);
      }

      this.ch = var1;
      return var1;
   }

   @Override
   public final String numberString() {
      char var3 = this.charAt(this.np + this.sp - 1);
      int var2 = this.sp;
      if (var3 != 'L' && var3 != 'S' && var3 != 'B' && var3 != 'F' && var3 != 'D') {
         return this.subString(this.np, var2);
      } else {
         int var1 = var2 - 1;
         return this.subString(this.np, var1);
      }
   }

   @Override
   public Date scanDate(char var1) {
      char var3;
      int var8;
      label131: {
         boolean var5 = false;
         this.matchStat = 0;
         var8 = this.bp;
         var3 = this.ch;
         var1 = this.bp;
         int var6 = var1 + 1;
         char var7 = this.charAt(var1);
         Date var13;
         char var16;
         if (var7 == '"') {
            var16 = this.indexOf('"', var6);
            if (var16 == -1) {
               throw new JSONException("unclosed str");
            }

            this.bp = var6;
            if (!this.scanISO8601DateIfMatch(false, var16 - var6)) {
               this.bp = var8;
               this.ch = var3;
               this.matchStat = -1;
               return null;
            }

            var13 = this.calendar.getTime();
            char var2 = this.charAt(var16 + 1);

            for (this.bp = var8; var2 != ',' && var2 != ']'; var2 = this.charAt(++var16 + 1)) {
               if (!isWhitespace(var2)) {
                  this.bp = var8;
                  this.ch = var3;
                  this.matchStat = -1;
                  return null;
               }
            }

            this.bp = var16 + 1;
            this.ch = var2;
            var16 = var2;
         } else if (var7 != '-' && (var7 < '0' || var7 > '9')) {
            if (var7 != 'n') {
               break label131;
            }

            int var26 = var6 + 1;
            if (this.charAt(var6) != 'u') {
               break label131;
            }

            var16 = var26 + 1;
            if (this.charAt(var26) != 'l') {
               break label131;
            }

            var26 = var16 + 1;
            if (this.charAt(var16) != 'l') {
               break label131;
            }

            var16 = this.charAt(var26);
            this.bp = var26;
            var13 = null;
         } else {
            int var4 = var7;
            var16 = var6;
            if (var7 == '-') {
               var4 = this.charAt(var6);
               var16 = var6 + 1;
               var5 = true;
            }

            long var9;
            if (var4 >= 48 && var4 <= 57) {
               long var11 = (long)(var4 - 48);

               while (true) {
                  var4 = var16 + 1;
                  char var28 = this.charAt(var16);
                  if (var28 < '0' || var28 > '9') {
                     if (var28 != ',') {
                        var16 = var28;
                        var9 = var11;
                        if (var28 != ']') {
                           break;
                        }
                     }

                     this.bp = var4 - 1;
                     var16 = var28;
                     var9 = var11;
                     break;
                  }

                  var11 = var11 * 10L + (long)(var28 - '0');
                  var16 = var4;
               }
            } else {
               var16 = var4;
               var9 = 0L;
            }

            if (var9 < 0L) {
               this.bp = var8;
               this.ch = var3;
               this.matchStat = -1;
               return null;
            }

            long var29 = var9;
            if (var5) {
               var29 = -var9;
            }

            var13 = new Date(var29);
         }

         if (var16 == 44) {
            var16 = this.bp + 1;
            this.bp = var16;
            this.ch = this.charAt(var16);
            this.matchStat = 3;
            return var13;
         }

         var16 = this.bp + 1;
         this.bp = var16;
         int var20 = this.charAt(var16);
         if (var20 == 44) {
            this.token = 16;
            var20 = this.bp + 1;
            this.bp = var20;
            this.ch = this.charAt(var20);
         } else if (var20 == 93) {
            this.token = 15;
            var20 = this.bp + 1;
            this.bp = var20;
            this.ch = this.charAt(var20);
         } else if (var20 == 125) {
            this.token = 13;
            var20 = this.bp + 1;
            this.bp = var20;
            this.ch = this.charAt(var20);
         } else {
            if (var20 != 26) {
               this.bp = var8;
               this.ch = var3;
               this.matchStat = -1;
               return null;
            }

            this.ch = 26;
            this.token = 20;
         }

         this.matchStat = 4;
         return var13;
      }

      this.bp = var8;
      this.ch = var3;
      this.matchStat = -1;
      return null;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   @Override
   public double scanDouble(char var1) {
      this.matchStat = 0;
      int var8 = this.bp;
      int var9 = var8 + 1;
      int var11 = this.charAt(var8);
      boolean var28;
      if (var11 == 34) {
         var28 = 1;
      } else {
         var28 = 0;
      }

      int var10 = var9;
      if (var28) {
         var11 = this.charAt(var9);
         var10 = var9 + 1;
      }

      boolean var31;
      if (var11 == 45) {
         var31 = 1;
      } else {
         var31 = 0;
      }

      int var12 = var11;
      var11 = var10;
      if (var31) {
         var12 = this.charAt(var10);
         var11 = var10 + 1;
      }

      if (var12 >= 48 && var12 <= 57) {
         long var18 = (long)(var12 - 48);

         while (true) {
            int var13 = var11 + 1;
            int var41 = this.charAt(var11);
            if (var41 < 48 || var41 > 57) {
               boolean var36;
               if (var41 == 46) {
                  var36 = 1;
               } else {
                  var36 = 0;
               }

               long var20;
               if (var36) {
                  var36 = var13 + 1;
                  var41 = this.charAt(var13);
                  if (var41 < '0' || var41 > '9') {
                     this.matchStat = -1;
                     return 0.0;
                  }

                  var18 = var18 * 10L + (long)(var41 - '0');
                  var20 = 10L;

                  while (true) {
                     var13 = var36 + 1;
                     var41 = this.charAt(var36);
                     if (var41 < 48 || var41 > 57) {
                        break;
                     }

                     var18 = var18 * 10L + (long)(var41 - 48);
                     var20 *= 10L;
                     var36 = var13;
                  }
               } else {
                  var20 = 1L;
               }

               boolean var38;
               if (var41 != 101 && var41 != 69) {
                  var38 = 0;
               } else {
                  var38 = 1;
               }

               long var22 = var18;
               long var24 = var20;
               char var17 = (char)var28;
               boolean var15 = (boolean)var31;
               var12 = var13;
               boolean var16 = (boolean)var38;
               if (var38) {
                  int var14 = var13 + 1;
                  var17 = this.charAt(var13);
                  char var50;
                  if (var17 != '+') {
                     if (var17 == '-') {
                        var41 = this.charAt(var14);
                        var13 = var14 + 1;
                        var50 = var41;
                     } else {
                        var18 = var18;
                        var50 = var17;
                        var20 = var20;
                        var28 = var28;
                        var31 = var31;
                        var13 = var14;
                        var38 = var38;
                     }
                  } else {
                     var41 = this.charAt(var14);
                     var13 = var14 + 1;
                     var50 = var41;
                  }

                  while (true) {
                     var22 = var18;
                     var41 = var50;
                     var24 = var20;
                     var17 = (char)var28;
                     var15 = (boolean)var31;
                     var12 = var13;
                     var16 = (boolean)var38;
                     if (var50 < '0') {
                        break;
                     }

                     var22 = var18;
                     var41 = var50;
                     var24 = var20;
                     var17 = (char)var28;
                     var15 = (boolean)var31;
                     var12 = var13;
                     var16 = (boolean)var38;
                     if (var50 > '9') {
                        break;
                     }

                     var41 = var13 + 1;
                     char var48 = this.charAt(var13);
                     var18 = var18;
                     var50 = var48;
                     var20 = var20;
                     var28 = var28;
                     var31 = var31;
                     var13 = var41;
                     var38 = var38;
                  }
               }

               if (var17) {
                  if (var41 != 34) {
                     this.matchStat = -1;
                     return 0.0;
                  }

                  var28 = var12 + 1;
                  var41 = this.charAt(var12);
                  var38 = this.bp + 1;
                  var31 = var28 - var38 - 2;
               } else {
                  var38 = this.bp;
                  var31 = var12 - var38 - 1;
                  var28 = var12;
               }

               double var4;
               if (!var16 && var31 < 18) {
                  double var6 = (double)var22 / (double)var24;
                  var4 = var6;
                  if (var15) {
                     var4 = -var6;
                  }
               } else {
                  var4 = Double.parseDouble(this.subString(var38, var31));
               }

               if (var41 == var1) {
                  this.bp = var28;
                  this.ch = this.charAt(this.bp);
                  this.matchStat = 3;
                  this.token = 16;
                  return var4;
               }

               this.matchStat = -1;
               return var4;
            }

            var18 = var18 * 10L + (long)(var41 - 48);
            var11 = var13;
         }
      } else {
         if (var12 == 110) {
            var31 = var11 + 1;
            if (this.charAt(var11) == 'u') {
               var1 = var31 + 1;
               if (this.charAt(var31) == 'l') {
                  var10 = var1 + 1;
                  if (this.charAt(var1) == 'l') {
                     this.matchStat = 5;
                     var31 = var10 + 1;
                     char var3 = this.charAt(var10);
                     char var2 = var3;
                     var1 = var31;
                     if (var28) {
                        var2 = var3;
                        var1 = var31;
                        if (var3 == '"') {
                           var1 = var31 + 1;
                           var2 = this.charAt(var31);
                        }
                     }

                     while (var2 != ',') {
                        if (var2 == ']') {
                           this.bp = var1;
                           this.ch = this.charAt(this.bp);
                           this.matchStat = 5;
                           this.token = 15;
                           return 0.0;
                        }

                        if (!isWhitespace(var2)) {
                           this.matchStat = -1;
                           return 0.0;
                        }

                        var28 = var1 + 1;
                        var2 = this.charAt(var1);
                        var1 = var28;
                     }

                     this.bp = var1;
                     this.ch = this.charAt(this.bp);
                     this.matchStat = 5;
                     this.token = 16;
                     return 0.0;
                  }
               }
            }
         }

         this.matchStat = -1;
         return 0.0;
      }
   }

   @Override
   public boolean scanFieldBoolean(char[] var1) {
      this.matchStat = 0;
      if (!charArrayCompare(this.text, this.bp, var1)) {
         this.matchStat = -2;
         return false;
      } else {
         int var7 = this.bp;
         int var3 = this.bp + var1.length;
         int var6 = var3 + 1;
         int var5 = this.charAt(var3);
         boolean var4;
         if (var5 == 34) {
            var4 = true;
         } else {
            var4 = false;
         }

         var3 = var6;
         if (var4) {
            var5 = this.charAt(var6);
            var3 = var6 + 1;
         }

         char var2;
         boolean var8;
         label155: {
            if (var5 == 116) {
               var5 = var3 + 1;
               if (this.charAt(var3) != 'r') {
                  this.matchStat = -1;
                  return false;
               }

               var3 = var5 + 1;
               if (this.charAt(var5) != 'u') {
                  this.matchStat = -1;
                  return false;
               }

               var5 = var3 + 1;
               if (this.charAt(var3) != 'e') {
                  this.matchStat = -1;
                  return false;
               }

               var3 = var5;
               if (var4) {
                  if (this.charAt(var5) != '"') {
                     this.matchStat = -1;
                     return false;
                  }

                  var3 = var5 + 1;
               }

               this.bp = var3;
               var2 = this.charAt(this.bp);
            } else {
               label154: {
                  if (var5 == 102) {
                     var5 = var3 + 1;
                     if (this.charAt(var3) != 'a') {
                        this.matchStat = -1;
                        return false;
                     }

                     var6 = var5 + 1;
                     if (this.charAt(var5) != 'l') {
                        this.matchStat = -1;
                        return false;
                     }

                     var3 = var6 + 1;
                     if (this.charAt(var6) != 's') {
                        this.matchStat = -1;
                        return false;
                     }

                     var5 = var3 + 1;
                     if (this.charAt(var3) != 'e') {
                        this.matchStat = -1;
                        return false;
                     }

                     var3 = var5;
                     if (var4) {
                        if (this.charAt(var5) != '"') {
                           this.matchStat = -1;
                           return false;
                        }

                        var3 = var5 + 1;
                     }

                     this.bp = var3;
                     var2 = this.charAt(this.bp);
                  } else {
                     if (var5 == 49) {
                        var5 = var3;
                        if (var4) {
                           if (this.charAt(var3) != '"') {
                              this.matchStat = -1;
                              return false;
                           }

                           var5 = var3 + 1;
                        }

                        this.bp = var5;
                        var2 = this.charAt(this.bp);
                        break label154;
                     }

                     if (var5 != 48) {
                        this.matchStat = -1;
                        return false;
                     }

                     var5 = var3;
                     if (var4) {
                        if (this.charAt(var3) != '"') {
                           this.matchStat = -1;
                           return false;
                        }

                        var5 = var3 + 1;
                     }

                     this.bp = var5;
                     var2 = this.charAt(this.bp);
                  }

                  var8 = false;
                  break label155;
               }
            }

            var8 = true;
         }

         while (true) {
            if (var2 == ',') {
               var3 = this.bp + 1;
               this.bp = var3;
               this.ch = this.charAt(var3);
               this.matchStat = 3;
               this.token = 16;
               break;
            }

            if (var2 == '}') {
               var3 = this.bp + 1;
               this.bp = var3;
               var2 = this.charAt(var3);

               label122: {
                  while (var2 != ',') {
                     if (var2 == ']') {
                        this.token = 15;
                        var3 = this.bp + 1;
                        this.bp = var3;
                        this.ch = this.charAt(var3);
                        break label122;
                     }

                     if (var2 == '}') {
                        this.token = 13;
                        var3 = this.bp + 1;
                        this.bp = var3;
                        this.ch = this.charAt(var3);
                        break label122;
                     }

                     if (var2 == 26) {
                        this.token = 20;
                        break label122;
                     }

                     if (!isWhitespace(var2)) {
                        this.matchStat = -1;
                        return false;
                     }

                     var3 = this.bp + 1;
                     this.bp = var3;
                     var2 = this.charAt(var3);
                  }

                  this.token = 16;
                  var3 = this.bp + 1;
                  this.bp = var3;
                  this.ch = this.charAt(var3);
               }

               this.matchStat = 4;
               break;
            }

            if (!isWhitespace(var2)) {
               this.bp = var7;
               this.charAt(this.bp);
               this.matchStat = -1;
               return false;
            }

            var3 = this.bp + 1;
            this.bp = var3;
            var2 = this.charAt(var3);
         }

         return var8;
      }
   }

   @Override
   public Date scanFieldDate(char[] var1) {
      boolean var6 = false;
      this.matchStat = 0;
      int var9 = this.bp;
      char var3 = this.ch;
      if (!charArrayCompare(this.text, this.bp, var1)) {
         this.matchStat = -2;
         return null;
      } else {
         int var4 = this.bp + var1.length;
         int var7 = var4 + 1;
         char var8 = this.charAt(var4);
         Date var14;
         char var16;
         if (var8 == '"') {
            var16 = this.indexOf('"', var7);
            if (var16 == -1) {
               throw new JSONException("unclosed str");
            }

            this.bp = var7;
            if (!this.scanISO8601DateIfMatch(false, var16 - var7)) {
               this.bp = var9;
               this.matchStat = -1;
               return null;
            }

            var14 = this.calendar.getTime();
            char var2 = this.charAt(var16 + 1);

            for (this.bp = var9; var2 != ',' && var2 != '}'; var2 = this.charAt(++var16 + 1)) {
               if (!isWhitespace(var2)) {
                  this.matchStat = -1;
                  return null;
               }
            }

            this.bp = var16 + 1;
            this.ch = var2;
            var16 = var2;
         } else {
            if (var8 != '-' && (var8 < '0' || var8 > '9')) {
               this.matchStat = -1;
               return null;
            }

            int var5 = var7;
            var16 = var8;
            if (var8 == '-') {
               var16 = this.charAt(var7);
               var5 = var7 + 1;
               var6 = true;
            }

            long var10;
            if (var16 >= 48 && var16 <= 57) {
               long var12 = (long)(var16 - 48);

               while (true) {
                  var7 = var5 + 1;
                  char var23 = this.charAt(var5);
                  if (var23 < '0' || var23 > '9') {
                     if (var23 != ',') {
                        var16 = var23;
                        var10 = var12;
                        if (var23 != '}') {
                           break;
                        }
                     }

                     this.bp = var7 - 1;
                     var16 = var23;
                     var10 = var12;
                     break;
                  }

                  var12 = var12 * 10L + (long)(var23 - '0');
                  var5 = var7;
               }
            } else {
               var10 = 0L;
            }

            if (var10 < 0L) {
               this.matchStat = -1;
               return null;
            }

            long var25 = var10;
            if (var6) {
               var25 = -var10;
            }

            var14 = new Date(var25);
         }

         if (var16 == 44) {
            var16 = this.bp + 1;
            this.bp = var16;
            this.ch = this.charAt(var16);
            this.matchStat = 3;
            this.token = 16;
            return var14;
         } else {
            var16 = this.bp + 1;
            this.bp = var16;
            int var18 = this.charAt(var16);
            if (var18 == 44) {
               this.token = 16;
               var18 = this.bp + 1;
               this.bp = var18;
               this.ch = this.charAt(var18);
            } else if (var18 == 93) {
               this.token = 15;
               var18 = this.bp + 1;
               this.bp = var18;
               this.ch = this.charAt(var18);
            } else if (var18 == 125) {
               this.token = 13;
               var18 = this.bp + 1;
               this.bp = var18;
               this.ch = this.charAt(var18);
            } else {
               if (var18 != 26) {
                  this.bp = var9;
                  this.ch = var3;
                  this.matchStat = -1;
                  return null;
               }

               this.token = 20;
            }

            this.matchStat = 4;
            return var14;
         }
      }
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   @Override
   public int scanFieldInt(char[] var1) {
      this.matchStat = 0;
      int var12 = this.bp;
      char var4 = this.ch;
      if (!charArrayCompare(this.text, this.bp, var1)) {
         this.matchStat = -2;
         return 0;
      } else {
         int var6 = this.bp + var1.length;
         int var5 = var6 + 1;
         int var7 = this.charAt(var6);
         boolean var8;
         if (var7 == 34) {
            var8 = 1;
         } else {
            var8 = 0;
         }

         var6 = var5;
         if (var8) {
            var7 = this.charAt(var5);
            var6 = var5 + 1;
         }

         boolean var14;
         if (var7 == 45) {
            var14 = 1;
         } else {
            var14 = 0;
         }

         int var9 = var7;
         var7 = var6;
         if (var14) {
            var9 = this.charAt(var6);
            var7 = var6 + 1;
         }

         if (var9 >= 48 && var9 <= 57) {
            var9 -= 48;
            var6 = var7;
            var7 = var9;

            while (true) {
               int var10 = var6 + 1;
               char var3 = this.charAt(var6);
               if (var3 < '0' || var3 > '9') {
                  if (var3 == '.') {
                     this.matchStat = -1;
                     return 0;
                  } else if (var7 < 0) {
                     this.matchStat = -1;
                     return 0;
                  } else {
                     var6 = var7;
                     boolean var33 = (boolean)var14;
                     int var11 = var10;
                     char var2 = var3;
                     if (var8) {
                        if (var3 != '"') {
                           this.matchStat = -1;
                           return 0;
                        }

                        var6 = var10 + 1;
                        var2 = this.charAt(var10);
                        var11 = var6;
                        var33 = (boolean)var14;
                        var6 = var7;
                     }

                     while (var2 != ',' && var2 != '}') {
                        if (!isWhitespace(var2)) {
                           this.matchStat = -1;
                           return 0;
                        }

                        var8 = var11 + 1;
                        var2 = this.charAt(var11);
                        var11 = var8;
                        var33 = var33;
                        var6 = var6;
                     }

                     var14 = var11 - 1;
                     this.bp = var14;
                     if (var2 == ',') {
                        var14 = this.bp + 1;
                        this.bp = var14;
                        this.ch = this.charAt(var14);
                        this.matchStat = 3;
                        this.token = 16;
                        var14 = var6;
                        if (var33) {
                           var14 = -var6;
                        }

                        return var14;
                     } else {
                        if (var2 == '}') {
                           this.bp = var14;
                           var14 = this.bp + 1;
                           this.bp = var14;
                           var2 = this.charAt(var14);

                           label90: {
                              while (var2 != ',') {
                                 if (var2 == ']') {
                                    this.token = 15;
                                    var14 = this.bp + 1;
                                    this.bp = var14;
                                    this.ch = this.charAt(var14);
                                    break label90;
                                 }

                                 if (var2 == '}') {
                                    this.token = 13;
                                    var14 = this.bp + 1;
                                    this.bp = var14;
                                    this.ch = this.charAt(var14);
                                    break label90;
                                 }

                                 if (var2 == 26) {
                                    this.token = 20;
                                    break label90;
                                 }

                                 if (!isWhitespace(var2)) {
                                    this.bp = var12;
                                    this.ch = var4;
                                    this.matchStat = -1;
                                    return 0;
                                 }

                                 var14 = this.bp + 1;
                                 this.bp = var14;
                                 var2 = this.charAt(var14);
                              }

                              this.token = 16;
                              var14 = this.bp + 1;
                              this.bp = var14;
                              this.ch = this.charAt(var14);
                           }

                           this.matchStat = 4;
                        }

                        var14 = var6;
                        if (var33) {
                           var14 = -var6;
                        }

                        return var14;
                     }
                  }
               }

               var6 = var7 * 10;
               if (var6 < var7) {
                  this.matchStat = -1;
                  return 0;
               }

               var7 = var6 + (var3 - '0');
               var6 = var10;
            }
         } else {
            this.matchStat = -1;
            return 0;
         }
      }
   }

   @Override
   public long scanFieldLong(char[] var1) {
      this.matchStat = 0;
      int var9 = this.bp;
      char var4 = this.ch;
      if (!charArrayCompare(this.text, this.bp, var1)) {
         this.matchStat = -2;
         return 0L;
      } else {
         int var5 = this.bp + var1.length;
         int var7 = var5 + 1;
         int var6 = this.charAt(var5);
         boolean var8;
         if (var6 == 34) {
            var8 = true;
         } else {
            var8 = false;
         }

         var5 = var7;
         if (var8) {
            var6 = this.charAt(var7);
            var5 = var7 + 1;
         }

         boolean var25;
         if (var6 == 45) {
            var6 = this.charAt(var5);
            var25 = true;
            var5++;
         } else {
            var25 = false;
         }

         if (var6 >= 48 && var6 <= 57) {
            long var10 = (long)(var6 - 48);

            while (true) {
               var6 = var5 + 1;
               char var3 = this.charAt(var5);
               if (var3 < '0' || var3 > '9') {
                  if (var3 == '.') {
                     this.matchStat = -1;
                     return 0L;
                  } else {
                     char var2 = var3;
                     var5 = var6;
                     if (var8) {
                        if (var3 != '"') {
                           this.matchStat = -1;
                           return 0L;
                        }

                        var2 = this.charAt(var6);
                        var5 = var6 + 1;
                     }

                     if (var2 == ',' || var2 == '}') {
                        this.bp = var5 - 1;
                     }

                     boolean var24;
                     if (var10 >= 0L || var10 == Long.MIN_VALUE && var25) {
                        var24 = true;
                     } else {
                        var24 = false;
                     }

                     if (!var24) {
                        this.bp = var9;
                        this.ch = var4;
                        this.matchStat = -1;
                        return 0L;
                     } else {
                        while (var2 != ',') {
                           if (var2 == '}') {
                              var5 = this.bp + 1;
                              this.bp = var5;
                              var2 = this.charAt(var5);

                              while (true) {
                                 if (var2 == ',') {
                                    this.token = 16;
                                    var5 = this.bp + 1;
                                    this.bp = var5;
                                    this.ch = this.charAt(var5);
                                    break;
                                 }

                                 if (var2 == ']') {
                                    this.token = 15;
                                    var5 = this.bp + 1;
                                    this.bp = var5;
                                    this.ch = this.charAt(var5);
                                    break;
                                 }

                                 if (var2 == '}') {
                                    this.token = 13;
                                    var5 = this.bp + 1;
                                    this.bp = var5;
                                    this.ch = this.charAt(var5);
                                    break;
                                 }

                                 if (var2 == 26) {
                                    this.token = 20;
                                    break;
                                 }

                                 if (!isWhitespace(var2)) {
                                    this.bp = var9;
                                    this.ch = var4;
                                    this.matchStat = -1;
                                    return 0L;
                                 }

                                 var5 = this.bp + 1;
                                 this.bp = var5;
                                 var2 = this.charAt(var5);
                              }

                              this.matchStat = 4;
                              long var12 = var10;
                              if (var25) {
                                 var12 = -var10;
                              }

                              return var12;
                           }

                           if (!isWhitespace(var2)) {
                              this.matchStat = -1;
                              return 0L;
                           }

                           this.bp = var5;
                           var2 = this.charAt(var5);
                           var5++;
                        }

                        var5 = this.bp + 1;
                        this.bp = var5;
                        this.ch = this.charAt(var5);
                        this.matchStat = 3;
                        this.token = 16;
                        long var26 = var10;
                        if (var25) {
                           var26 = -var10;
                        }

                        return var26;
                     }
                  }
               }

               var10 = var10 * 10L + (long)(var3 - '0');
               var5 = var6;
            }
         } else {
            this.bp = var9;
            this.ch = var4;
            this.matchStat = -1;
            return 0L;
         }
      }
   }

   @Override
   public String scanFieldString(char[] var1) {
      this.matchStat = 0;
      int var8 = this.bp;
      char var3 = this.ch;

      while (!charArrayCompare(this.text, this.bp, var1)) {
         if (!isWhitespace(this.ch)) {
            this.matchStat = -2;
            return this.stringDefaultValue();
         }

         this.next();

         while (isWhitespace(this.ch)) {
            this.next();
         }
      }

      int var4 = this.bp + var1.length;
      int var6 = var4 + 1;
      char var2 = this.charAt(var4);
      int var5 = 0;
      var4 = 0;
      int var7 = var6;
      if (var2 != '"') {
         for (var5 = var6; isWhitespace(var2); var5++) {
            var4++;
            var2 = this.charAt(var5);
         }

         var7 = var5;
         var5 = var4;
         if (var2 != '"') {
            this.matchStat = -1;
            return this.stringDefaultValue();
         }
      }

      var6 = this.indexOf('"', var7);
      if (var6 == -1) {
         throw new JSONException("unclosed str");
      } else {
         String var10 = this.subString(var7, var6 - var7);
         var4 = var6;
         String var9 = var10;
         if (var10.indexOf(92) != -1) {
            var4 = var6;

            while (true) {
               var7 = var4 - 1;

               for (var6 = 0; var7 >= 0 && this.charAt(var7) == '\\'; var7--) {
                  var6++;
               }

               if (var6 % 2 == 0) {
                  var6 = var4 - (this.bp + var1.length + 1 + var5);
                  var9 = readString(this.sub_chars(this.bp + var1.length + 1 + var5, var6), var6);
                  break;
               }

               var4 = this.indexOf('"', var4 + 1);
            }
         }

         String var11 = var9;
         if ((this.features & Feature.TrimStringFieldValue.mask) != 0) {
            var11 = var9.trim();
         }

         for (var2 = this.charAt(var4 + 1); var2 != ',' && var2 != '}'; var2 = this.charAt(++var4 + 1)) {
            if (!isWhitespace(var2)) {
               this.matchStat = -1;
               return this.stringDefaultValue();
            }
         }

         this.bp = var4 + 1;
         this.ch = var2;
         if (var2 == ',') {
            var4 = this.bp + 1;
            this.bp = var4;
            this.ch = this.charAt(var4);
            this.matchStat = 3;
            return var11;
         } else {
            var4 = this.bp + 1;
            this.bp = var4;
            int var16 = this.charAt(var4);
            if (var16 == 44) {
               this.token = 16;
               var16 = this.bp + 1;
               this.bp = var16;
               this.ch = this.charAt(var16);
            } else if (var16 == 93) {
               this.token = 15;
               var16 = this.bp + 1;
               this.bp = var16;
               this.ch = this.charAt(var16);
            } else if (var16 == 125) {
               this.token = 13;
               var16 = this.bp + 1;
               this.bp = var16;
               this.ch = this.charAt(var16);
            } else {
               if (var16 != 26) {
                  this.bp = var8;
                  this.ch = var3;
                  this.matchStat = -1;
                  return this.stringDefaultValue();
               }

               this.token = 20;
            }

            this.matchStat = 4;
            return var11;
         }
      }
   }

   @Override
   public Collection<String> scanFieldStringArray(char[] var1, Class<?> var2) {
      this.matchStat = 0;

      while (this.ch == '\n' || this.ch == ' ') {
         int var5 = this.bp + 1;
         this.bp = var5;
         char var3;
         if (var5 >= this.len) {
            var3 = 26;
         } else {
            var3 = this.text.charAt(var5);
         }

         this.ch = var3;
      }

      if (!charArrayCompare(this.text, this.bp, var1)) {
         this.matchStat = -2;
         return null;
      } else {
         Collection var13 = this.newCollectionByType(var2);
         int var9 = this.bp;
         char var4 = this.ch;
         int var6 = this.bp + var1.length;
         int var16 = var6 + 1;
         Collection var12;
         char var35;
         if (this.charAt(var6) != '[') {
            if (!this.text.startsWith("ull", var16)) {
               this.matchStat = -1;
               return null;
            }

            var6 = var16 + 3;
            char var21 = this.charAt(var6);
            var12 = null;
            var6++;
            var35 = var21;
            var16 = var6;
         } else {
            var6 = var16 + 1;
            int var17 = this.charAt(var16);

            label137:
            while (true) {
               char var27;
               if (var17 == 34) {
                  var17 = this.indexOf('"', var6);
                  if (var17 == -1) {
                     throw new JSONException("unclosed str");
                  }

                  String var10 = this.subString(var6, var17 - var6);
                  var35 = var17;
                  String var11 = var10;
                  if (var10.indexOf(92) != -1) {
                     while (true) {
                        var35 = var17 - 1;

                        int var8;
                        for (var8 = 0; var35 >= 0 && this.charAt(var35) == '\\'; var35--) {
                           var8++;
                        }

                        if (var8 % 2 == 0) {
                           var35 = var17 - var6;
                           var11 = readString(this.sub_chars(var6, var35), var35);
                           var35 = var17;
                           break;
                        }

                        var17 = this.indexOf('"', var17 + 1);
                     }
                  }

                  var27 = var35 + 1;
                  var17 = var27 + 1;
                  var27 = this.charAt(var27);
                  var13.add(var11);
               } else {
                  if (var17 != 110 || !this.text.startsWith("ull", var6)) {
                     if (var17 != 93 || var13.size() != 0) {
                        this.matchStat = -1;
                        return null;
                     }

                     var16 = var6 + 1;
                     var35 = this.charAt(var6);
                     break;
                  }

                  var27 = var6 + 3;
                  var17 = var27 + 1;
                  var27 = this.charAt(var27);
                  var13.add(null);
               }

               if (var27 != 44) {
                  if (var27 != 93) {
                     this.matchStat = -1;
                     return null;
                  }

                  var27 = var17 + 1;
                  char var14 = this.charAt(var17);

                  while (true) {
                     var16 = var27;
                     var35 = var14;
                     if (!isWhitespace(var14)) {
                        break label137;
                     }

                     var14 = this.charAt(var27);
                     var27++;
                  }
               }

               var6 = var17 + 1;
               var17 = this.charAt(var17);
            }

            var12 = var13;
         }

         this.bp = var16;
         if (var35 == 44) {
            this.ch = this.charAt(this.bp);
            this.matchStat = 3;
            return var12;
         } else if (var35 != 125) {
            this.ch = var4;
            this.bp = var9;
            this.matchStat = -1;
            return null;
         } else {
            char var15 = this.charAt(this.bp);

            while (true) {
               if (var15 == ',') {
                  this.token = 16;
                  var16 = this.bp + 1;
                  this.bp = var16;
                  this.ch = this.charAt(var16);
                  break;
               }

               if (var15 == ']') {
                  this.token = 15;
                  var16 = this.bp + 1;
                  this.bp = var16;
                  this.ch = this.charAt(var16);
                  break;
               }

               if (var15 == '}') {
                  this.token = 13;
                  var16 = this.bp + 1;
                  this.bp = var16;
                  this.ch = this.charAt(var16);
                  break;
               }

               if (var15 == 26) {
                  this.token = 20;
                  this.ch = var15;
                  break;
               }

               boolean var32 = false;

               while (isWhitespace(var15)) {
                  var35 = var16 + 1;
                  var15 = this.charAt(var16);
                  this.bp = var35;
                  var32 = true;
                  var16 = var35;
               }

               if (!var32) {
                  this.matchStat = -1;
                  return null;
               }
            }

            this.matchStat = 4;
            return var12;
         }
      }
   }

   @Override
   public String[] scanFieldStringArray(char[] var1, int var2, SymbolTable var3) {
      int var9 = this.bp;
      char var5 = this.ch;

      while (isWhitespace(this.ch)) {
         this.next();
      }

      char var8;
      int var22;
      if (var1 != null) {
         this.matchStat = 0;
         if (!this.charArrayCompare(var1)) {
            this.matchStat = -2;
            return null;
         }

         var22 = this.bp + var1.length;
         String var12 = this.text;
         int var6 = var22 + 1;

         char var4;
         for (var4 = var12.charAt(var22); isWhitespace(var4); var6++) {
            var4 = this.text.charAt(var6);
         }

         if (var4 != ':') {
            this.matchStat = -1;
            return null;
         }

         String var13 = this.text;
         var22 = var6 + 1;
         var4 = var13.charAt(var6);
         var6 = var22;

         while (true) {
            var22 = var6;
            var8 = var4;
            if (!isWhitespace(var4)) {
               break;
            }

            var4 = this.text.charAt(var6);
            var6++;
         }
      } else {
         var22 = this.bp + 1;
         var8 = this.ch;
      }

      if (var8 != '[') {
         if (var8 == 'n' && this.text.startsWith("ull", this.bp + 1)) {
            this.bp += 4;
            this.ch = this.text.charAt(this.bp);
            return null;
         } else {
            this.matchStat = -1;
            return null;
         }
      } else {
         this.bp = var22;
         this.ch = this.text.charAt(this.bp);
         String[] var14;
         if (var2 >= 0) {
            var14 = new String[var2];
         } else {
            var14 = new String[4];
         }

         var2 = 0;
         String[] var10 = var14;

         while (true) {
            while (!isWhitespace(this.ch)) {
               if (this.ch != '"') {
                  this.bp = var9;
                  this.ch = var5;
                  this.matchStat = -1;
                  return null;
               }

               String var11 = this.scanSymbol(var3, '"');
               String[] var15 = var10;
               if (var2 == var10.length) {
                  var15 = new String[var10.length + (var10.length >> 1) + 1];
                  System.arraycopy(var10, 0, var15, 0, var10.length);
               }

               int var20 = var2 + 1;
               var15[var2] = var11;

               while (isWhitespace(this.ch)) {
                  this.next();
               }

               if (this.ch != ',') {
                  String[] var17 = var15;
                  if (var15.length != var20) {
                     var17 = new String[var20];
                     System.arraycopy(var15, 0, var17, 0, var20);
                  }

                  while (isWhitespace(this.ch)) {
                     this.next();
                  }

                  if (this.ch == ']') {
                     this.next();
                     return var17;
                  }

                  this.bp = var9;
                  this.ch = var5;
                  this.matchStat = -1;
                  return null;
               }

               this.next();
               var2 = var20;
               var10 = var15;
            }

            this.next();
         }
      }
   }

   @Override
   public long scanFieldSymbol(char[] var1) {
      this.matchStat = 0;

      while (!charArrayCompare(this.text, this.bp, var1)) {
         if (!isWhitespace(this.ch)) {
            this.matchStat = -2;
            return 0L;
         }

         this.next();

         while (isWhitespace(this.ch)) {
            this.next();
         }
      }

      int var3 = this.bp + var1.length;
      int var4 = var3 + 1;
      char var2 = this.charAt(var3);
      var3 = var4;
      if (var2 != '"') {
         for (var3 = var4; isWhitespace(var2); var3++) {
            var2 = this.charAt(var3);
         }

         if (var2 != '"') {
            this.matchStat = -1;
            return 0L;
         }
      }

      long var5 = -3750763034362895579L;

      while (true) {
         var4 = var3 + 1;
         int var9 = this.charAt(var3);
         if (var9 == 34) {
            this.bp = var4;
            var2 = this.charAt(this.bp);
            this.ch = var2;

            while (var2 != ',') {
               if (var2 == '}') {
                  this.next();
                  this.skipWhitespace();
                  var9 = this.getCurrent();
                  if (var9 == ',') {
                     this.token = 16;
                     var9 = this.bp + 1;
                     this.bp = var9;
                     this.ch = this.charAt(var9);
                  } else if (var9 == ']') {
                     this.token = 15;
                     var9 = this.bp + 1;
                     this.bp = var9;
                     this.ch = this.charAt(var9);
                  } else if (var9 == '}') {
                     this.token = 13;
                     var9 = this.bp + 1;
                     this.bp = var9;
                     this.ch = this.charAt(var9);
                  } else {
                     if (var9 != 26) {
                        this.matchStat = -1;
                        return 0L;
                     }

                     this.token = 20;
                  }

                  this.matchStat = 4;
                  return var5;
               }

               if (!isWhitespace(var2)) {
                  this.matchStat = -1;
                  return 0L;
               }

               var9 = this.bp + 1;
               this.bp = var9;
               var2 = this.charAt(var9);
            }

            var9 = this.bp + 1;
            this.bp = var9;
            this.ch = this.charAt(var9);
            this.matchStat = 3;
            return var5;
         }

         if (var4 > this.len) {
            this.matchStat = -1;
            return 0L;
         }

         var5 = (var5 ^ (long)var9) * 1099511628211L;
         var3 = var4;
      }
   }

   public boolean scanISO8601DateIfMatch() {
      return this.scanISO8601DateIfMatch(true);
   }

   public boolean scanISO8601DateIfMatch(boolean var1) {
      return this.scanISO8601DateIfMatch(var1, this.len - this.bp);
   }

   @Override
   public final int scanInt(char var1) {
      this.matchStat = 0;
      int var9 = this.bp;
      int var4 = this.bp;
      int var5 = var4 + 1;

      char var2;
      for (var2 = this.charAt(var4); isWhitespace(var2); var5++) {
         var2 = this.charAt(var5);
      }

      boolean var6;
      if (var2 == '"') {
         var6 = true;
      } else {
         var6 = false;
      }

      int var8 = var2;
      var4 = var5;
      if (var6) {
         var8 = this.charAt(var5);
         var4 = var5 + 1;
      }

      boolean var7;
      if (var8 == 45) {
         var7 = true;
      } else {
         var7 = false;
      }

      var5 = var4;
      if (var7) {
         var8 = this.charAt(var4);
         var5 = var4 + 1;
      }

      if (var8 >= 48 && var8 <= 57) {
         var4 = var8 - 48;

         while (true) {
            var8 = var5 + 1;
            char var17 = this.charAt(var5);
            if (var17 < '0' || var17 > '9') {
               if (var17 == '.') {
                  this.matchStat = -1;
                  return 0;
               } else {
                  var2 = var17;
                  var5 = var8;
                  if (var6) {
                     if (var17 != '"') {
                        this.matchStat = -1;
                        return 0;
                     }

                     var2 = this.charAt(var8);
                     var5 = var8 + 1;
                  }

                  if (var4 < 0) {
                     this.matchStat = -1;
                     return 0;
                  } else {
                     while (var2 != var1) {
                        if (!isWhitespace(var2)) {
                           this.matchStat = -1;
                           var1 = var4;
                           if (var7) {
                              var1 = -var4;
                           }

                           return var1;
                        }

                        var2 = this.charAt(var5);
                        var5++;
                     }

                     this.bp = var5;
                     this.ch = this.charAt(this.bp);
                     this.matchStat = 3;
                     this.token = 16;
                     var1 = var4;
                     if (var7) {
                        var1 = -var4;
                     }

                     return var1;
                  }
               }
            }

            var5 = var4 * 10;
            if (var5 < var4) {
               StringBuilder var10 = new StringBuilder();
               var10.append("parseInt error : ");
               var10.append(this.subString(var9, var8 - 1));
               throw new JSONException(var10.toString());
            }

            var4 = var5 + (var17 - '0');
            var5 = var8;
         }
      } else {
         if (var8 == 110) {
            var4 = var5 + 1;
            if (this.charAt(var5) == 'u') {
               var1 = var4 + 1;
               if (this.charAt(var4) == 'l') {
                  var5 = var1 + 1;
                  if (this.charAt(var1) == 'l') {
                     this.matchStat = 5;
                     var4 = var5 + 1;
                     char var3 = this.charAt(var5);
                     var2 = var3;
                     var1 = var4;
                     if (var6) {
                        var2 = var3;
                        var1 = var4;
                        if (var3 == '"') {
                           var1 = var4 + 1;
                           var2 = this.charAt(var4);
                        }
                     }

                     while (var2 != ',') {
                        if (var2 == ']') {
                           this.bp = var1;
                           this.ch = this.charAt(this.bp);
                           this.matchStat = 5;
                           this.token = 15;
                           return 0;
                        }

                        if (!isWhitespace(var2)) {
                           this.matchStat = -1;
                           return 0;
                        }

                        var4 = var1 + 1;
                        var2 = this.charAt(var1);
                        var1 = var4;
                     }

                     this.bp = var1;
                     this.ch = this.charAt(this.bp);
                     this.matchStat = 5;
                     this.token = 16;
                     return 0;
                  }
               }
            }
         }

         this.matchStat = -1;
         return 0;
      }
   }

   @Override
   public long scanLong(char var1) {
      boolean var9 = false;
      this.matchStat = 0;
      int var4 = this.bp;
      int var7 = var4 + 1;
      int var5 = this.charAt(var4);
      boolean var6;
      if (var5 == 34) {
         var6 = true;
      } else {
         var6 = false;
      }

      var4 = var7;
      if (var6) {
         var5 = this.charAt(var7);
         var4 = var7 + 1;
      }

      boolean var30;
      if (var5 == 45) {
         var30 = true;
      } else {
         var30 = false;
      }

      int var8 = var5;
      var5 = var4;
      if (var30) {
         char var27 = this.charAt(var4);
         var8 = var4 + 1;
         var5 = var8;
         var8 = var27;
      }

      if (var8 >= 48 && var8 <= 57) {
         long var10 = (long)(var8 - 48);
         var4 = var5;

         while (true) {
            var5 = var4 + 1;
            char var18 = this.charAt(var4);
            if (var18 < '0' || var18 > '9') {
               if (var18 == '.') {
                  this.matchStat = -1;
                  return 0L;
               } else {
                  var4 = var5;
                  char var17 = var18;
                  if (var6) {
                     if (var18 != '"') {
                        this.matchStat = -1;
                        return 0L;
                     }

                     var17 = this.charAt(var5);
                     var4 = var5 + 1;
                  }

                  label92: {
                     if (var10 < 0L) {
                        var29 = var9;
                        if (var10 != Long.MIN_VALUE) {
                           break label92;
                        }

                        var29 = var9;
                        if (!var30) {
                           break label92;
                        }
                     }

                     var29 = true;
                  }

                  if (!var29) {
                     this.matchStat = -1;
                     return 0L;
                  } else {
                     while (var17 != var1) {
                        if (!isWhitespace(var17)) {
                           this.matchStat = -1;
                           return var10;
                        }

                        var17 = this.charAt(var4);
                        var4++;
                     }

                     this.bp = var4;
                     this.ch = this.charAt(this.bp);
                     this.matchStat = 3;
                     this.token = 16;
                     long var12 = var10;
                     if (var30) {
                        var12 = -var10;
                     }

                     return var12;
                  }
               }
            }

            var10 = var10 * 10L + (long)(var18 - '0');
            var4 = var5;
         }
      } else {
         if (var8 == 110) {
            var1 = var5 + 1;
            if (this.charAt(var5) == 'u') {
               var4 = var1 + 1;
               if (this.charAt(var1) == 'l') {
                  var1 = var4 + 1;
                  if (this.charAt(var4) == 'l') {
                     this.matchStat = 5;
                     var4 = var1 + 1;
                     char var3 = this.charAt(var1);
                     char var2 = var3;
                     var1 = var4;
                     if (var6) {
                        var2 = var3;
                        var1 = var4;
                        if (var3 == '"') {
                           var1 = var4 + 1;
                           var2 = this.charAt(var4);
                        }
                     }

                     while (var2 != ',') {
                        if (var2 == ']') {
                           this.bp = var1;
                           this.ch = this.charAt(this.bp);
                           this.matchStat = 5;
                           this.token = 15;
                           return 0L;
                        }

                        if (!isWhitespace(var2)) {
                           this.matchStat = -1;
                           return 0L;
                        }

                        var4 = var1 + 1;
                        var2 = this.charAt(var1);
                        var1 = var4;
                     }

                     this.bp = var1;
                     this.ch = this.charAt(this.bp);
                     this.matchStat = 5;
                     this.token = 16;
                     return 0L;
                  }
               }
            }
         }

         this.matchStat = -1;
         return 0L;
      }
   }

   @Override
   public String scanTypeName(SymbolTable var1) {
      if (this.text.startsWith("\"@type\":\"", this.bp)) {
         int var4 = this.text.indexOf(34, this.bp + 9);
         if (var4 != -1) {
            this.bp += 9;
            int var3 = 0;

            for (int var2 = this.bp; var2 < var4; var2++) {
               var3 = var3 * 31 + this.text.charAt(var2);
            }

            String var5 = this.addSymbol(this.bp, var4 - this.bp, var3, var1);
            char var6 = this.text.charAt(var4 + 1);
            if (var6 != ',' && var6 != ']') {
               return null;
            }

            this.bp = var4 + 2;
            this.ch = this.text.charAt(this.bp);
            return var5;
         }
      }

      return null;
   }

   @Override
   public boolean seekArrayToItem(int var1) {
      if (var1 < 0) {
         StringBuilder var6 = new StringBuilder();
         var6.append("index must > 0, but ");
         var6.append(var1);
         throw new IllegalArgumentException(var6.toString());
      } else if (this.token == 20) {
         return false;
      } else if (this.token != 14) {
         throw new UnsupportedOperationException();
      } else {
         int var2 = 0;

         while (true) {
            boolean var4 = true;
            if (var2 >= var1) {
               this.nextToken();
               return true;
            }

            this.skipWhitespace();
            label73:
            if (this.ch != '"' && this.ch != '\'') {
               if (this.ch == '{') {
                  this.next();
                  this.token = 12;
                  this.skipObject(false);
               } else {
                  if (this.ch != '[') {
                     int var3 = this.bp + 1;

                     while (true) {
                        if (var3 >= this.text.length()) {
                           var7 = false;
                           break;
                        }

                        char var5 = this.text.charAt(var3);
                        if (var5 == ',') {
                           this.bp = var3 + 1;
                           this.ch = this.charAt(this.bp);
                           var7 = var4;
                           break;
                        }

                        if (var5 == ']') {
                           this.bp = var3 + 1;
                           this.ch = this.charAt(this.bp);
                           this.nextToken();
                           return false;
                        }

                        var3++;
                     }

                     if (!var7) {
                        throw new JSONException("illegal json.");
                     }
                     break label73;
                  }

                  this.next();
                  this.token = 14;
                  this.skipArray(false);
               }

               if (this.token != 16) {
                  if (this.token == 15) {
                     return false;
                  }

                  throw new UnsupportedOperationException();
               }
            } else {
               this.skipString();
               if (this.ch != ',') {
                  if (this.ch == ']') {
                     this.next();
                     this.nextToken(16);
                     return false;
                  }

                  throw new JSONException("illegal json.");
               }

               this.next();
            }

            var2++;
         }
      }
   }

   @Override
   public int seekObjectToField(long var1, boolean var3) {
      if (this.token == 20) {
         return -1;
      } else if (this.token != 13 && this.token != 15) {
         if (this.token != 12 && this.token != 16) {
            throw new UnsupportedOperationException(JSONToken.name(this.token));
         } else {
            while (this.ch != '}') {
               if (this.ch == 26) {
                  return -1;
               }

               if (this.ch != '"') {
                  this.skipWhitespace();
               }

               if (this.ch != '"') {
                  throw new UnsupportedOperationException();
               }

               long var9 = -3750763034362895579L;
               int var5 = this.bp + 1;

               while (var5 < this.text.length()) {
                  char var8 = this.text.charAt(var5);
                  int var6 = var5;
                  char var7 = var8;
                  if (var8 == '\\') {
                     var6 = var5 + 1;
                     if (var6 == this.text.length()) {
                        StringBuilder var11 = new StringBuilder();
                        var11.append("unclosed str, ");
                        var11.append(this.info());
                        throw new JSONException(var11.toString());
                     }

                     var7 = this.text.charAt(var6);
                  }

                  if (var7 == '"') {
                     this.bp = var6 + 1;
                     char var4;
                     if (this.bp >= this.text.length()) {
                        var4 = 26;
                     } else {
                        var4 = this.text.charAt(this.bp);
                     }

                     this.ch = var4;
                     break;
                  }

                  var9 = (var9 ^ (long)var7) * 1099511628211L;
                  var5 = var6 + 1;
               }

               if (var9 == var1) {
                  if (this.ch != ':') {
                     this.skipWhitespace();
                  }

                  if (this.ch == ':') {
                     var5 = this.bp + 1;
                     this.bp = var5;
                     char var14;
                     if (var5 >= this.text.length()) {
                        var14 = '\u001a';
                     } else {
                        var14 = this.text.charAt(var5);
                     }

                     this.ch = var14;
                     if (this.ch == ',') {
                        var5 = this.bp + 1;
                        this.bp = var5;
                        if (var5 >= this.text.length()) {
                           var14 = '\u001a';
                        } else {
                           var14 = this.text.charAt(var5);
                        }

                        this.ch = var14;
                        this.token = 16;
                     } else if (this.ch == ']') {
                        var5 = this.bp + 1;
                        this.bp = var5;
                        if (var5 >= this.text.length()) {
                           var14 = '\u001a';
                        } else {
                           var14 = this.text.charAt(var5);
                        }

                        this.ch = var14;
                        this.token = 15;
                     } else if (this.ch == '}') {
                        var5 = this.bp + 1;
                        this.bp = var5;
                        if (var5 >= this.text.length()) {
                           var14 = '\u001a';
                        } else {
                           var14 = this.text.charAt(var5);
                        }

                        this.ch = var14;
                        this.token = 13;
                     } else if (this.ch >= '0' && this.ch <= '9') {
                        this.sp = 0;
                        this.pos = this.bp;
                        this.scanNumber();
                     } else {
                        this.nextToken(2);
                     }
                  }

                  return 3;
               }

               if (this.ch != ':') {
                  this.skipWhitespace();
               }

               if (this.ch != ':') {
                  StringBuilder var24 = new StringBuilder();
                  var24.append("illegal json, ");
                  var24.append(this.info());
                  throw new JSONException(var24.toString());
               }

               var5 = this.bp + 1;
               this.bp = var5;
               char var12;
               if (var5 >= this.text.length()) {
                  var12 = '\u001a';
               } else {
                  var12 = this.text.charAt(var5);
               }

               this.ch = var12;
               if (this.ch != '"'
                  && this.ch != '\''
                  && this.ch != '{'
                  && this.ch != '['
                  && this.ch != '0'
                  && this.ch != '1'
                  && this.ch != '2'
                  && this.ch != '3'
                  && this.ch != '4'
                  && this.ch != '5'
                  && this.ch != '6'
                  && this.ch != '7'
                  && this.ch != '8'
                  && this.ch != '9'
                  && this.ch != '+'
                  && this.ch != '-') {
                  this.skipWhitespace();
               }

               if (this.ch == '-' || this.ch == '+' || this.ch >= '0' && this.ch <= '9') {
                  this.next();

                  while (this.ch >= '0' && this.ch <= '9') {
                     this.next();
                  }

                  if (this.ch == '.') {
                     this.next();

                     while (this.ch >= '0' && this.ch <= '9') {
                        this.next();
                     }
                  }

                  if (this.ch == 'E' || this.ch == 'e') {
                     this.next();
                     if (this.ch == '-' || this.ch == '+') {
                        this.next();
                     }

                     while (this.ch >= '0' && this.ch <= '9') {
                        this.next();
                     }
                  }

                  if (this.ch != ',') {
                     this.skipWhitespace();
                  }

                  if (this.ch == ',') {
                     this.next();
                  }
               } else if (this.ch == '"') {
                  this.skipString();
                  if (this.ch != ',' && this.ch != '}') {
                     this.skipWhitespace();
                  }

                  if (this.ch == ',') {
                     this.next();
                  }
               } else if (this.ch == 't') {
                  this.next();
                  if (this.ch == 'r') {
                     this.next();
                     if (this.ch == 'u') {
                        this.next();
                        if (this.ch == 'e') {
                           this.next();
                        }
                     }
                  }

                  if (this.ch != ',' && this.ch != '}') {
                     this.skipWhitespace();
                  }

                  if (this.ch == ',') {
                     this.next();
                  }
               } else if (this.ch == 'n') {
                  this.next();
                  if (this.ch == 'u') {
                     this.next();
                     if (this.ch == 'l') {
                        this.next();
                        if (this.ch == 'l') {
                           this.next();
                        }
                     }
                  }

                  if (this.ch != ',' && this.ch != '}') {
                     this.skipWhitespace();
                  }

                  if (this.ch == ',') {
                     this.next();
                  }
               } else if (this.ch == 'f') {
                  this.next();
                  if (this.ch == 'a') {
                     this.next();
                     if (this.ch == 'l') {
                        this.next();
                        if (this.ch == 's') {
                           this.next();
                           if (this.ch == 'e') {
                              this.next();
                           }
                        }
                     }
                  }

                  if (this.ch != ',' && this.ch != '}') {
                     this.skipWhitespace();
                  }

                  if (this.ch == ',') {
                     this.next();
                  }
               } else if (this.ch == '{') {
                  var5 = this.bp + 1;
                  this.bp = var5;
                  if (var5 >= this.text.length()) {
                     var12 = '\u001a';
                  } else {
                     var12 = this.text.charAt(var5);
                  }

                  this.ch = var12;
                  if (var3) {
                     this.token = 12;
                     return 1;
                  }

                  this.skipObject(false);
                  if (this.token == 13) {
                     return -1;
                  }
               } else {
                  if (this.ch != '[') {
                     throw new UnsupportedOperationException();
                  }

                  this.next();
                  if (var3) {
                     this.token = 14;
                     return 2;
                  }

                  this.skipArray(false);
                  if (this.token == 13) {
                     return -1;
                  }
               }
            }

            this.next();
            this.nextToken();
            return -1;
         }
      } else {
         this.nextToken();
         return -1;
      }
   }

   @Override
   public int seekObjectToField(long[] var1) {
      if (this.token != 12 && this.token != 16) {
         throw new UnsupportedOperationException();
      } else {
         while (this.ch != '}') {
            int var4 = this.ch;
            char var2 = 26;
            if (var4 == 26) {
               this.matchStat = -1;
               return -1;
            }

            if (this.ch != '"') {
               this.skipWhitespace();
            }

            if (this.ch != '"') {
               throw new UnsupportedOperationException();
            }

            long var8 = -3750763034362895579L;
            var4 = this.bp;

            while (true) {
               int var6 = var4 + 1;
               if (var6 >= this.text.length()) {
                  break;
               }

               char var7 = this.text.charAt(var6);
               var4 = var6;
               char var5 = var7;
               if (var7 == '\\') {
                  var4 = var6 + 1;
                  if (var4 == this.text.length()) {
                     StringBuilder var10 = new StringBuilder();
                     var10.append("unclosed str, ");
                     var10.append(this.info());
                     throw new JSONException(var10.toString());
                  }

                  var5 = this.text.charAt(var4);
               }

               if (var5 == '"') {
                  this.bp = var4 + 1;
                  char var3;
                  if (this.bp >= this.text.length()) {
                     var3 = 26;
                  } else {
                     var3 = this.text.charAt(this.bp);
                  }

                  this.ch = var3;
                  break;
               }

               var8 = (var8 ^ (long)var5) * 1099511628211L;
            }

            var4 = 0;

            while (true) {
               if (var4 >= var1.length) {
                  var4 = -1;
                  break;
               }

               if (var8 == var1[var4]) {
                  break;
               }

               var4++;
            }

            if (var4 != -1) {
               if (this.ch != ':') {
                  this.skipWhitespace();
               }

               if (this.ch == ':') {
                  int var18 = this.bp + 1;
                  this.bp = var18;
                  char var13;
                  if (var18 >= this.text.length()) {
                     var13 = 26;
                  } else {
                     var13 = this.text.charAt(var18);
                  }

                  this.ch = var13;
                  if (this.ch == ',') {
                     var18 = this.bp + 1;
                     this.bp = var18;
                     if (var18 < this.text.length()) {
                        var2 = this.text.charAt(var18);
                     }

                     this.ch = var2;
                     this.token = 16;
                  } else if (this.ch == ']') {
                     var18 = this.bp + 1;
                     this.bp = var18;
                     if (var18 < this.text.length()) {
                        var2 = this.text.charAt(var18);
                     }

                     this.ch = var2;
                     this.token = 15;
                  } else if (this.ch == '}') {
                     var18 = this.bp + 1;
                     this.bp = var18;
                     if (var18 < this.text.length()) {
                        var2 = this.text.charAt(var18);
                     }

                     this.ch = var2;
                     this.token = 13;
                  } else if (this.ch >= '0' && this.ch <= '9') {
                     this.sp = 0;
                     this.pos = this.bp;
                     this.scanNumber();
                  } else {
                     this.nextToken(2);
                  }
               }

               this.matchStat = 3;
               return var4;
            }

            if (this.ch != ':') {
               this.skipWhitespace();
            }

            if (this.ch != ':') {
               StringBuilder var11 = new StringBuilder();
               var11.append("illegal json, ");
               var11.append(this.info());
               throw new JSONException(var11.toString());
            }

            var4 = this.bp + 1;
            this.bp = var4;
            char var12;
            if (var4 >= this.text.length()) {
               var12 = 26;
            } else {
               var12 = this.text.charAt(var4);
            }

            this.ch = var12;
            if (this.ch != '"'
               && this.ch != '\''
               && this.ch != '{'
               && this.ch != '['
               && this.ch != '0'
               && this.ch != '1'
               && this.ch != '2'
               && this.ch != '3'
               && this.ch != '4'
               && this.ch != '5'
               && this.ch != '6'
               && this.ch != '7'
               && this.ch != '8'
               && this.ch != '9'
               && this.ch != '+'
               && this.ch != '-') {
               this.skipWhitespace();
            }

            if (this.ch == '-' || this.ch == '+' || this.ch >= '0' && this.ch <= '9') {
               this.next();

               while (this.ch >= '0' && this.ch <= '9') {
                  this.next();
               }

               if (this.ch == '.') {
                  this.next();

                  while (this.ch >= '0' && this.ch <= '9') {
                     this.next();
                  }
               }

               if (this.ch == 'E' || this.ch == 'e') {
                  this.next();
                  if (this.ch == '-' || this.ch == '+') {
                     this.next();
                  }

                  while (this.ch >= '0' && this.ch <= '9') {
                     this.next();
                  }
               }

               if (this.ch != ',') {
                  this.skipWhitespace();
               }

               if (this.ch == ',') {
                  this.next();
               }
            } else if (this.ch == '"') {
               this.skipString();
               if (this.ch != ',' && this.ch != '}') {
                  this.skipWhitespace();
               }

               if (this.ch == ',') {
                  this.next();
               }
            } else if (this.ch == '{') {
               var4 = this.bp + 1;
               this.bp = var4;
               if (var4 < this.text.length()) {
                  var2 = this.text.charAt(var4);
               }

               this.ch = var2;
               this.skipObject(false);
            } else {
               if (this.ch != '[') {
                  throw new UnsupportedOperationException();
               }

               this.next();
               this.skipArray(false);
            }
         }

         this.next();
         this.nextToken();
         this.matchStat = -1;
         return -1;
      }
   }

   protected void setTime(char var1, char var2, char var3, char var4, char var5, char var6) {
      this.calendar.set(11, (var1 - '0') * 10 + (var2 - '0'));
      this.calendar.set(12, (var3 - '0') * 10 + (var4 - '0'));
      this.calendar.set(13, (var5 - '0') * 10 + (var6 - '0'));
   }

   protected void setTimeZone(char var1, char var2, char var3) {
      this.setTimeZone(var1, var2, var3, '0', '0');
   }

   protected void setTimeZone(char var1, char var2, char var3, char var4, char var5) {
      var3 = ((var2 - 48) * 10 + (var3 - 48)) * 3600 * 1000 + ((var4 - '0') * 10 + (var5 - '0')) * 60 * 1000;
      var2 = var3;
      if (var1 == '-') {
         var2 = -var3;
      }

      if (this.calendar.getTimeZone().getRawOffset() != var2) {
         this.calendar.setTimeZone(new SimpleTimeZone(var2, Integer.toString(var2)));
      }
   }

   @Override
   public final void skipArray() {
      this.skipArray(false);
   }

   public final void skipArray(boolean var1) {
      int var4 = this.bp;
      boolean var6 = false;
      int var7 = 0;

      while (var4 < this.text.length()) {
         char var3 = this.text.charAt(var4);
         int var5;
         boolean var8;
         int var9;
         if (var3 == '\\') {
            if (var4 >= this.len - 1) {
               this.ch = var3;
               this.bp = var4;
               StringBuilder var10 = new StringBuilder();
               var10.append("illegal str, ");
               var10.append(this.info());
               throw new JSONException(var10.toString());
            }

            var9 = var4 + 1;
            var8 = var6;
            var5 = var7;
         } else if (var3 == '"') {
            var8 = var6 ^ true;
            var9 = var4;
            var5 = var7;
         } else if (var3 == '[') {
            if (var6) {
               var9 = var4;
               var8 = var6;
               var5 = var7;
            } else {
               var5 = var7 + 1;
               var9 = var4;
               var8 = var6;
            }
         } else {
            char var2 = 26;
            if (var3 == '{' && var1) {
               var5 = this.bp + 1;
               this.bp = var5;
               if (var5 < this.text.length()) {
                  var2 = this.text.charAt(var5);
               }

               this.ch = var2;
               this.skipObject(var1);
               var9 = var4;
               var8 = var6;
               var5 = var7;
            } else {
               var9 = var4;
               var8 = var6;
               var5 = var7;
               if (var3 == ']') {
                  if (var6) {
                     var9 = var4;
                     var8 = var6;
                     var5 = var7;
                  } else {
                     var7--;
                     var9 = var4;
                     var8 = var6;
                     var5 = var7;
                     if (var7 == -1) {
                        this.bp = var4 + 1;
                        if (this.bp == this.text.length()) {
                           this.ch = 26;
                           this.token = 20;
                           return;
                        }

                        this.ch = this.text.charAt(this.bp);
                        this.nextToken(16);
                        return;
                     }
                  }
               }
            }
         }

         var4 = var9 + 1;
         var6 = var8;
         var7 = var5;
      }

      if (var4 == this.text.length()) {
         StringBuilder var13 = new StringBuilder();
         var13.append("illegal str, ");
         var13.append(this.info());
         throw new JSONException(var13.toString());
      }
   }

   @Override
   public final void skipObject() {
      this.skipObject(false);
   }

   @Override
   public final void skipObject(boolean var1) {
      int var3 = this.bp;
      byte var9 = 0;
      boolean var5 = false;
      int var6 = 0;

      while (true) {
         int var4 = var9;
         int var7 = var3;
         if (var3 >= this.text.length()) {
            while (var4 < this.bp) {
               var3 = var7;
               if (var4 < this.text.length()) {
                  var3 = var7;
                  if (this.text.charAt(var4) == ' ') {
                     var3 = var7 + 1;
                  }
               }

               var4++;
               var7 = var3;
            }

            if (var7 != this.text.length()) {
               return;
            }

            StringBuilder var19 = new StringBuilder();
            var19.append("illegal str, ");
            var19.append(this.info());
            throw new JSONException(var19.toString());
         }

         char var2 = this.text.charAt(var3);
         int var8;
         boolean var18;
         if (var2 == '\\') {
            if (var3 >= this.len - 1) {
               this.ch = var2;
               this.bp = var3;
               StringBuilder var10 = new StringBuilder();
               var10.append("illegal str, ");
               var10.append(this.info());
               throw new JSONException(var10.toString());
            }

            var8 = var3 + 1;
            var18 = var5;
            var4 = var6;
         } else if (var2 == '"') {
            var18 = var5 ^ true;
            var4 = var6;
            var8 = var3;
         } else if (var2 == '{') {
            if (var5) {
               var18 = var5;
               var4 = var6;
               var8 = var3;
            } else {
               var4 = var6 + 1;
               var18 = var5;
               var8 = var3;
            }
         } else {
            var18 = var5;
            var4 = var6;
            var8 = var3;
            if (var2 == '}') {
               if (var5) {
                  var18 = var5;
                  var4 = var6;
                  var8 = var3;
               } else {
                  var6--;
                  var18 = var5;
                  var4 = var6;
                  var8 = var3;
                  if (var6 == -1) {
                     this.bp = var3 + 1;
                     var3 = this.bp;
                     var4 = this.text.length();
                     var2 = '\u001a';
                     if (var3 == var4) {
                        this.ch = 26;
                        this.token = 20;
                        return;
                     }

                     this.ch = this.text.charAt(this.bp);
                     if (this.ch == ',') {
                        this.token = 16;
                        var3 = this.bp + 1;
                        this.bp = var3;
                        if (var3 < this.text.length()) {
                           var2 = this.text.charAt(var3);
                        }

                        this.ch = var2;
                        return;
                     }

                     if (this.ch == '}') {
                        this.token = 13;
                        this.next();
                        return;
                     }

                     if (this.ch == ']') {
                        this.token = 15;
                        this.next();
                        return;
                     }

                     this.nextToken(16);
                     return;
                  }
               }
            }
         }

         var3 = var8 + 1;
         var5 = var18;
         var6 = var4;
      }
   }

   public final void skipString() {
      if (this.ch == '"') {
         int var1 = this.bp;

         while (true) {
            int var2 = var1 + 1;
            if (var2 >= this.text.length()) {
               throw new JSONException("unclosed str");
            }

            char var3 = this.text.charAt(var2);
            if (var3 == '\\') {
               var1 = var2;
               if (var2 < this.len - 1) {
                  var1 = var2 + 1;
               }
            } else {
               var1 = var2;
               if (var3 == '"') {
                  String var4 = this.text;
                  var1 = var2 + 1;
                  this.bp = var1;
                  this.ch = var4.charAt(var1);
                  return;
               }
            }
         }
      } else {
         throw new UnsupportedOperationException();
      }
   }

   @Override
   public final String stringVal() {
      return !this.hasSpecial ? this.subString(this.np + 1, this.sp) : new String(this.sbuf, 0, this.sp);
   }

   @Override
   public final String subString(int var1, int var2) {
      if (ASMUtils.IS_ANDROID) {
         if (var2 < this.sbuf.length) {
            this.text.getChars(var1, var1 + var2, this.sbuf, 0);
            return new String(this.sbuf, 0, var2);
         } else {
            char[] var3 = new char[var2];
            this.text.getChars(var1, var2 + var1, var3, 0);
            return new String(var3);
         }
      } else {
         return this.text.substring(var1, var2 + var1);
      }
   }

   @Override
   public final char[] sub_chars(int var1, int var2) {
      if (ASMUtils.IS_ANDROID && var2 < this.sbuf.length) {
         this.text.getChars(var1, var2 + var1, this.sbuf, 0);
         return this.sbuf;
      } else {
         char[] var3 = new char[var2];
         this.text.getChars(var1, var2 + var1, var3, 0);
         return var3;
      }
   }
}
