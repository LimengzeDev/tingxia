package com.google.android.gms.common.server.response;

import com.google.android.gms.common.util.Base64Utils;
import com.google.android.gms.common.util.JsonUtils;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Stack;

public class FastParser<T extends FastJsonResponse> {
   private static final char[] zaa = new char[]{'u', 'l', 'l'};
   private static final char[] zab = new char[]{'r', 'u', 'e'};
   private static final char[] zac = new char[]{'r', 'u', 'e', '"'};
   private static final char[] zad = new char[]{'a', 'l', 's', 'e'};
   private static final char[] zae = new char[]{'a', 'l', 's', 'e', '"'};
   private static final char[] zaf = new char[]{'\n'};
   private static final zai<Integer> zag = new zaa();
   private static final zai<Long> zah = new zab();
   private static final zai<Float> zai = new zac();
   private static final zai<Double> zaj = new zad();
   private static final zai<Boolean> zak = new zae();
   private static final zai<String> zal = new zaf();
   private static final zai<BigInteger> zam = new zag();
   private static final zai<BigDecimal> zan = new zah();
   private final char[] zao = new char[1];
   private final char[] zap = new char[32];
   private final char[] zaq = new char[1024];
   private final StringBuilder zar = new StringBuilder(32);
   private final StringBuilder zas = new StringBuilder(1024);
   private final Stack<Integer> zat = new Stack<>();

   private static final String zaA(BufferedReader var0, char[] var1, StringBuilder var2, char[] var3) throws FastParser.ParseException, IOException {
      var2.setLength(0);
      var0.mark(var1.length);
      boolean var7 = false;
      boolean var5 = false;

      while (true) {
         int var9 = var0.read(var1);
         if (var9 == -1) {
            throw new FastParser.ParseException("Unexpected EOF while parsing string");
         }

         for (int var6 = 0; var6 < var9; var6++) {
            char var4 = var1[var6];
            if (Character.isISOControl(var4)) {
               if (var3 == null) {
                  throw new FastParser.ParseException("Unexpected control character while reading string");
               }

               int var8 = 0;

               while (true) {
                  if (var8 > 0) {
                     throw new FastParser.ParseException("Unexpected control character while reading string");
                  }

                  if (var3[var8] == var4) {
                     break;
                  }

                  var8++;
               }
            }

            if (var4 == '"') {
               if (!var5) {
                  var2.append(var1, 0, var6);
                  var0.reset();
                  var0.skip((long)(var6 + 1));
                  if (var7) {
                     return JsonUtils.unescapeString(var2.toString());
                  }

                  return var2.toString();
               }
            } else if (var4 == '\\') {
               var5 ^= true;
               var7 = true;
               continue;
            }

            var5 = false;
         }

         var2.append(var1, 0, var9);
         var0.mark(var1.length);
      }
   }

   private final char zai(BufferedReader var1) throws FastParser.ParseException, IOException {
      if (var1.read(this.zao) != -1) {
         while (Character.isWhitespace(this.zao[0])) {
            if (var1.read(this.zao) == -1) {
               return '\u0000';
            }
         }

         return this.zao[0];
      } else {
         return '\u0000';
      }
   }

   private final double zaj(BufferedReader var1) throws FastParser.ParseException, IOException {
      int var2 = this.zam(var1, this.zaq);
      return var2 == 0 ? 0.0 : Double.parseDouble(new String(this.zaq, 0, var2));
   }

   private final float zak(BufferedReader var1) throws FastParser.ParseException, IOException {
      int var2 = this.zam(var1, this.zaq);
      return var2 == 0 ? 0.0F : Float.parseFloat(new String(this.zaq, 0, var2));
   }

   private final int zal(BufferedReader var1) throws FastParser.ParseException, IOException {
      int var6 = this.zam(var1, this.zaq);
      if (var6 == 0) {
         return 0;
      } else {
         char[] var8 = this.zaq;
         if (var6 > 0) {
            int var2 = var8[0];
            int var5;
            if (var2 == 45) {
               var5 = Integer.MIN_VALUE;
            } else {
               var5 = -2147483647;
            }

            byte var3;
            if (var2 == 45) {
               var3 = 1;
            } else {
               var3 = 0;
            }

            int var4;
            if (var3 < var6) {
               var4 = var3 + 1;
               var2 = Character.digit(var8[var3], 10);
               if (var2 < 0) {
                  throw new FastParser.ParseException("Unexpected non-digit character");
               }

               var2 = -var2;
            } else {
               var4 = var3;
               var2 = 0;
            }

            while (var4 < var6) {
               int var7 = Character.digit(var8[var4], 10);
               if (var7 < 0) {
                  throw new FastParser.ParseException("Unexpected non-digit character");
               }

               if (var2 < -214748364) {
                  throw new FastParser.ParseException("Number too large");
               }

               var2 *= 10;
               if (var2 < var5 + var7) {
                  throw new FastParser.ParseException("Number too large");
               }

               var2 -= var7;
               var4++;
            }

            if (var3 != 0) {
               if (var4 <= 1) {
                  throw new FastParser.ParseException("No digits to parse");
               }
            } else {
               var2 = -var2;
            }

            return var2;
         } else {
            throw new FastParser.ParseException("No number to parse");
         }
      }
   }

   private final int zam(BufferedReader var1, char[] var2) throws FastParser.ParseException, IOException {
      char var3 = this.zai(var1);
      if (var3 == 0) {
         throw new FastParser.ParseException("Unexpected EOF");
      } else if (var3 != ',') {
         if (var3 == 'n') {
            this.zax(var1, zaa);
            return 0;
         } else {
            var1.mark(1024);
            int var5;
            if (var3 == '"') {
               int var4 = 0;
               boolean var6 = false;

               while (true) {
                  var5 = var4;
                  if (var4 >= 1024) {
                     break;
                  }

                  var5 = var4;
                  if (var1.read(var2, var4, 1) == -1) {
                     break;
                  }

                  var3 = var2[var4];
                  if (Character.isISOControl(var3)) {
                     throw new FastParser.ParseException("Unexpected control character while reading string");
                  }

                  label47: {
                     if (var3 == '"') {
                        if (!var6) {
                           var1.reset();
                           var1.skip((long)(var4 + 1));
                           return var4;
                        }
                     } else if (var3 == '\\') {
                        var10 = var6 ^ true;
                        break label47;
                     }

                     var10 = false;
                  }

                  var4++;
                  var6 = var10;
               }
            } else {
               var2[0] = var3;
               int var9 = 1;

               while (true) {
                  var5 = var9;
                  if (var9 >= 1024) {
                     break;
                  }

                  var5 = var9;
                  if (var1.read(var2, var9, 1) == -1) {
                     break;
                  }

                  var3 = var2[var9];
                  if (var3 == '}' || var3 == ',' || Character.isWhitespace(var3) || var2[var9] == ']') {
                     var1.reset();
                     var1.skip((long)(var9 - 1));
                     var2[var9] = 0;
                     return var9;
                  }

                  var9++;
               }
            }

            if (var5 == 1024) {
               throw new FastParser.ParseException("Absurdly long value");
            } else {
               throw new FastParser.ParseException("Unexpected EOF");
            }
         }
      } else {
         throw new FastParser.ParseException("Missing value");
      }
   }

   private final long zan(BufferedReader var1) throws FastParser.ParseException, IOException {
      int var4 = this.zam(var1, this.zaq);
      if (var4 == 0) {
         return 0L;
      } else {
         char[] var12 = this.zaq;
         if (var4 > 0) {
            byte var2 = 0;
            int var3 = var12[0];
            long var8;
            if (var3 == 45) {
               var8 = Long.MIN_VALUE;
            } else {
               var8 = -9223372036854775807L;
            }

            if (var3 == 45) {
               var2 = 1;
            }

            long var6;
            if (var2 < var4) {
               var3 = var2 + 1;
               int var5 = Character.digit(var12[var2], 10);
               if (var5 < 0) {
                  throw new FastParser.ParseException("Unexpected non-digit character");
               }

               var6 = (long)(-var5);
            } else {
               var6 = 0L;
               var3 = var2;
            }

            while (var3 < var4) {
               int var14 = Character.digit(var12[var3], 10);
               if (var14 < 0) {
                  throw new FastParser.ParseException("Unexpected non-digit character");
               }

               if (var6 < -922337203685477580L) {
                  throw new FastParser.ParseException("Number too large");
               }

               var6 *= 10L;
               long var10 = (long)var14;
               if (var6 < var8 + var10) {
                  throw new FastParser.ParseException("Number too large");
               }

               var6 -= var10;
               var3++;
            }

            if (var2 != 0) {
               if (var3 <= 1) {
                  throw new FastParser.ParseException("No digits to parse");
               }
            } else {
               var6 = -var6;
            }

            return var6;
         } else {
            throw new FastParser.ParseException("No number to parse");
         }
      }
   }

   private final String zao(BufferedReader var1) throws FastParser.ParseException, IOException {
      return this.zap(var1, this.zap, this.zar, null);
   }

   private final String zap(BufferedReader var1, char[] var2, StringBuilder var3, char[] var4) throws FastParser.ParseException, IOException {
      char var5 = this.zai(var1);
      if (var5 != '"') {
         if (var5 == 'n') {
            this.zax(var1, zaa);
            return null;
         } else {
            throw new FastParser.ParseException("Expected string");
         }
      } else {
         return zaA(var1, var2, var3, var4);
      }
   }

   private final String zaq(BufferedReader var1) throws FastParser.ParseException, IOException {
      this.zat.push(2);
      char var2 = this.zai(var1);
      if (var2 != '"') {
         if (var2 != ']') {
            if (var2 == '}') {
               this.zaw(2);
               return null;
            } else {
               StringBuilder var4 = new StringBuilder(19);
               var4.append("Unexpected token: ");
               var4.append(var2);
               throw new FastParser.ParseException(var4.toString());
            }
         } else {
            this.zaw(2);
            this.zaw(1);
            this.zaw(5);
            return null;
         }
      } else {
         this.zat.push(3);
         String var3 = zaA(var1, this.zap, this.zar, null);
         this.zaw(3);
         if (this.zai(var1) == ':') {
            return var3;
         } else {
            throw new FastParser.ParseException("Expected key/value separator");
         }
      }
   }

   private final String zar(BufferedReader var1) throws FastParser.ParseException, IOException {
      var1.mark(1024);
      int var3 = this.zai(var1);
      int var5 = 1;
      if (var3 == 34) {
         if (var1.read(this.zao) == -1) {
            throw new FastParser.ParseException("Unexpected EOF while parsing string");
         }

         char var19 = this.zao[0];
         boolean var15 = false;

         while (true) {
            char var16 = var19;
            boolean var21 = var15;
            if (var19 == '"') {
               if (!var15) {
                  break;
               }

               var16 = '"';
               var21 = true;
            }

            if (var16 == '\\') {
               var15 = var21 ^ true;
            } else {
               var15 = false;
            }

            if (var1.read(this.zao) == -1) {
               throw new FastParser.ParseException("Unexpected EOF while parsing string");
            }

            char var12 = this.zao[0];
            if (Character.isISOControl(var12)) {
               throw new FastParser.ParseException("Unexpected control character while reading string");
            }

            var19 = var12;
         }
      } else {
         if (var3 == 44) {
            throw new FastParser.ParseException("Missing value");
         }

         if (var3 != 91) {
            if (var3 != 123) {
               var1.reset();
               this.zam(var1, this.zaq);
            } else {
               this.zat.push(1);
               var1.mark(32);
               char var11 = this.zai(var1);
               if (var11 == '}') {
                  this.zaw(1);
               } else {
                  if (var11 != '"') {
                     StringBuilder var9 = new StringBuilder(18);
                     var9.append("Unexpected token ");
                     var9.append(var11);
                     throw new FastParser.ParseException(var9.toString());
                  }

                  var1.reset();
                  this.zaq(var1);

                  while (this.zar(var1) != null) {
                  }

                  this.zaw(1);
               }
            }
         } else {
            this.zat.push(5);
            var1.mark(32);
            if (this.zai(var1) == ']') {
               this.zaw(5);
            } else {
               var1.reset();
               char var6 = '\u0000';

               label126:
               while (true) {
                  boolean var7 = false;
                  var3 = var5;
                  int var17 = var6;

                  while (var3 > 0) {
                     char var2 = this.zai(var1);
                     if (var2 == 0) {
                        throw new FastParser.ParseException("Unexpected EOF while parsing array");
                     }

                     if (Character.isISOControl(var2)) {
                        throw new FastParser.ParseException("Unexpected control character while reading array");
                     }

                     boolean var4 = (boolean)var17;
                     var6 = var2;
                     if (var2 == '"') {
                        var4 = (boolean)var17;
                        if (!var7) {
                           var4 = (boolean)(var17 ^ true);
                        }

                        var6 = '"';
                     }

                     var17 = var3;
                     char var8 = var6;
                     if (var6 == '[') {
                        var17 = var3;
                        if (!var4) {
                           var17 = var3 + 1;
                        }

                        var8 = '[';
                     }

                     var3 = var17;
                     if (var8 == ']') {
                        var3 = var17;
                        if (!var4) {
                           var3 = var17 - 1;
                        }
                     }

                     var6 = var4;
                     var5 = var3;
                     if (var8 != '\\') {
                        continue label126;
                     }

                     var6 = var4;
                     var5 = var3;
                     if (!var4) {
                        continue label126;
                     }

                     var7 ^= true;
                     var17 = var4;
                  }

                  this.zaw(5);
                  break;
               }
            }
         }
      }

      char var13 = this.zai(var1);
      if (var13 == ',') {
         this.zaw(2);
         return this.zaq(var1);
      } else if (var13 == '}') {
         this.zaw(2);
         return null;
      } else {
         StringBuilder var10 = new StringBuilder(18);
         var10.append("Unexpected token ");
         var10.append(var13);
         throw new FastParser.ParseException(var10.toString());
      }
   }

   private final BigDecimal zas(BufferedReader var1) throws FastParser.ParseException, IOException {
      int var2 = this.zam(var1, this.zaq);
      return var2 == 0 ? null : new BigDecimal(new String(this.zaq, 0, var2));
   }

   private final BigInteger zat(BufferedReader var1) throws FastParser.ParseException, IOException {
      int var2 = this.zam(var1, this.zaq);
      return var2 == 0 ? null : new BigInteger(new String(this.zaq, 0, var2));
   }

   private final <O> ArrayList<O> zau(BufferedReader var1, zai<O> var2) throws FastParser.ParseException, IOException {
      char var3 = this.zai(var1);
      if (var3 == 'n') {
         this.zax(var1, zaa);
         return null;
      } else if (var3 == '[') {
         this.zat.push(5);
         ArrayList var4 = new ArrayList();

         while (true) {
            var1.mark(1024);
            var3 = this.zai(var1);
            if (var3 == 0) {
               throw new FastParser.ParseException("Unexpected EOF");
            }

            if (var3 != ',') {
               if (var3 == ']') {
                  this.zaw(5);
                  return var4;
               }

               var1.reset();
               var4.add(var2.zaa(this, var1));
            }
         }
      } else {
         throw new FastParser.ParseException("Expected start of array");
      }
   }

   private final <T extends FastJsonResponse> ArrayList<T> zav(BufferedReader var1, FastJsonResponse.Field<?, ?> var2) throws FastParser.ParseException, IOException {
      ArrayList var4 = new ArrayList();
      char var3 = this.zai(var1);
      if (var3 == ']') {
         this.zaw(5);
         return var4;
      } else if (var3 == 'n') {
         this.zax(var1, zaa);
         this.zaw(5);
         return null;
      } else if (var3 != '{') {
         StringBuilder var9 = new StringBuilder(19);
         var9.append("Unexpected token: ");
         var9.append(var3);
         throw new FastParser.ParseException(var9.toString());
      } else {
         this.zat.push(1);

         while (true) {
            try {
               FastJsonResponse var5 = var2.zad();
               if (!this.zaz(var1, var5)) {
                  return var4;
               }

               var4.add(var5);
            } catch (InstantiationException var6) {
               throw new FastParser.ParseException("Error instantiating inner object", var6);
            } catch (IllegalAccessException var7) {
               throw new FastParser.ParseException("Error instantiating inner object", var7);
            }

            var3 = this.zai(var1);
            if (var3 != ',') {
               if (var3 == ']') {
                  this.zaw(5);
                  return var4;
               }

               StringBuilder var8 = new StringBuilder(19);
               var8.append("Unexpected token: ");
               var8.append(var3);
               throw new FastParser.ParseException(var8.toString());
            }

            if (this.zai(var1) != '{') {
               throw new FastParser.ParseException("Expected start of next object in array");
            }

            this.zat.push(1);
         }
      }
   }

   private final void zaw(int var1) throws FastParser.ParseException {
      if (!this.zat.isEmpty()) {
         int var2 = this.zat.pop();
         if (var2 != var1) {
            StringBuilder var4 = new StringBuilder(46);
            var4.append("Expected state ");
            var4.append(var1);
            var4.append(" but had ");
            var4.append(var2);
            throw new FastParser.ParseException(var4.toString());
         }
      } else {
         StringBuilder var3 = new StringBuilder(46);
         var3.append("Expected state ");
         var3.append(var1);
         var3.append(" but had empty stack");
         throw new FastParser.ParseException(var3.toString());
      }
   }

   private final void zax(BufferedReader var1, char[] var2) throws FastParser.ParseException, IOException {
      int var3 = 0;

      while (true) {
         int var4 = var2.length;
         if (var3 >= var4) {
            return;
         }

         int var5 = var1.read(this.zap, 0, var4 - var3);
         if (var5 == -1) {
            throw new FastParser.ParseException("Unexpected EOF");
         }

         for (int var6 = 0; var6 < var5; var6++) {
            if (var2[var6 + var3] != this.zap[var6]) {
               throw new FastParser.ParseException("Unexpected character");
            }
         }

         var3 += var5;
      }
   }

   private final boolean zay(BufferedReader var1, boolean var2) throws FastParser.ParseException, IOException {
      char var3 = this.zai(var1);
      if (var3 != '"') {
         if (var3 != 'f') {
            if (var3 != 'n') {
               if (var3 == 't') {
                  char[] var6;
                  if (var2) {
                     var6 = zac;
                  } else {
                     var6 = zab;
                  }

                  this.zax(var1, var6);
                  return true;
               } else {
                  StringBuilder var5 = new StringBuilder(19);
                  var5.append("Unexpected token: ");
                  var5.append(var3);
                  throw new FastParser.ParseException(var5.toString());
               }
            } else {
               this.zax(var1, zaa);
               return false;
            }
         } else {
            char[] var4;
            if (var2) {
               var4 = zae;
            } else {
               var4 = zad;
            }

            this.zax(var1, var4);
            return false;
         }
      } else if (!var2) {
         return this.zay(var1, true);
      } else {
         throw new FastParser.ParseException("No boolean value found in string");
      }
   }

   private final boolean zaz(BufferedReader var1, FastJsonResponse var2) throws FastParser.ParseException, IOException {
      Map var7 = var2.getFieldMappings();
      String var5 = this.zaq(var1);
      Integer var6 = 1;
      if (var5 == null) {
         this.zaw(1);
         return false;
      } else {
         while (var5 != null) {
            FastJsonResponse.Field var8 = (FastJsonResponse.Field)var7.get(var5);
            if (var8 != null) {
               this.zat.push(4);
               int var4 = var8.zaa;
               switch (var4) {
                  case 0:
                     if (var8.zab) {
                        var2.zav(var8, this.zau(var1, zag));
                     } else {
                        var2.zau(var8, this.zal(var1));
                     }
                     break;
                  case 1:
                     if (var8.zab) {
                        var2.zag(var8, this.zau(var1, zam));
                     } else {
                        var2.zae(var8, this.zat(var1));
                     }
                     break;
                  case 2:
                     if (var8.zab) {
                        var2.zay(var8, this.zau(var1, zah));
                     } else {
                        var2.zax(var8, this.zan(var1));
                     }
                     break;
                  case 3:
                     if (var8.zab) {
                        var2.zas(var8, this.zau(var1, zai));
                     } else {
                        var2.zaq(var8, this.zak(var1));
                     }
                     break;
                  case 4:
                     if (var8.zab) {
                        var2.zao(var8, this.zau(var1, zaj));
                     } else {
                        var2.zam(var8, this.zaj(var1));
                     }
                     break;
                  case 5:
                     if (var8.zab) {
                        var2.zac(var8, this.zau(var1, zan));
                     } else {
                        var2.zaa(var8, this.zas(var1));
                     }
                     break;
                  case 6:
                     if (var8.zab) {
                        var2.zaj(var8, this.zau(var1, zak));
                     } else {
                        var2.zai(var8, this.zay(var1, false));
                     }
                     break;
                  case 7:
                     if (var8.zab) {
                        var2.zaC(var8, this.zau(var1, zal));
                     } else {
                        var2.zaA(var8, this.zao(var1));
                     }
                     break;
                  case 8:
                     var2.zal(var8, Base64Utils.decode(this.zap(var1, this.zaq, this.zas, zaf)));
                     break;
                  case 9:
                     var2.zal(var8, Base64Utils.decodeUrlSafe(this.zap(var1, this.zaq, this.zas, zaf)));
                     break;
                  case 10:
                     char var22 = this.zai(var1);
                     HashMap var25;
                     if (var22 == 'n') {
                        this.zax(var1, zaa);
                        var25 = null;
                     } else {
                        if (var22 != '{') {
                           throw new FastParser.ParseException("Expected start of a map object");
                        }

                        this.zat.push(var6);
                        var25 = new HashMap();

                        while (true) {
                           var22 = this.zai(var1);
                           if (var22 == 0) {
                              throw new FastParser.ParseException("Unexpected EOF");
                           }

                           if (var22 != '"') {
                              if (var22 == '}') {
                                 this.zaw(1);
                                 break;
                              }
                           } else {
                              String var9 = zaA(var1, this.zap, this.zar, null);
                              if (this.zai(var1) != ':') {
                                 String var16 = String.valueOf(var9);
                                 String var17;
                                 if (var16.length() != 0) {
                                    var17 = "No map value found for key ".concat(var16);
                                 } else {
                                    var17 = new String("No map value found for key ");
                                 }

                                 throw new FastParser.ParseException(var17);
                              }

                              if (this.zai(var1) != '"') {
                                 String var14 = String.valueOf(var9);
                                 String var15;
                                 if (var14.length() != 0) {
                                    var15 = "Expected String value for key ".concat(var14);
                                 } else {
                                    var15 = new String("Expected String value for key ");
                                 }

                                 throw new FastParser.ParseException(var15);
                              }

                              var25.put(var9, zaA(var1, this.zap, this.zar, null));
                              char var3 = this.zai(var1);
                              if (var3 != ',') {
                                 if (var3 != '}') {
                                    StringBuilder var13 = new StringBuilder(48);
                                    var13.append("Unexpected character while parsing string map: ");
                                    var13.append(var3);
                                    throw new FastParser.ParseException(var13.toString());
                                 }

                                 this.zaw(1);
                                 break;
                              }
                           }
                        }
                     }

                     var2.zaB(var8, var25);
                     break;
                  case 11:
                     if (var8.zab) {
                        char var20 = this.zai(var1);
                        if (var20 == 'n') {
                           this.zax(var1, zaa);
                           var2.addConcreteTypeArrayInternal(var8, var8.zae, null);
                        } else {
                           this.zat.push(5);
                           if (var20 != '[') {
                              throw new FastParser.ParseException("Expected array start");
                           }

                           var2.addConcreteTypeArrayInternal(var8, var8.zae, this.zav(var1, var8));
                        }
                     } else {
                        char var21 = this.zai(var1);
                        if (var21 == 'n') {
                           this.zax(var1, zaa);
                           var2.addConcreteTypeInternal(var8, var8.zae, null);
                        } else {
                           this.zat.push(var6);
                           if (var21 != '{') {
                              throw new FastParser.ParseException("Expected start of object");
                           }

                           try {
                              FastJsonResponse var24 = var8.zad();
                              this.zaz(var1, var24);
                              var2.addConcreteTypeInternal(var8, var8.zae, var24);
                           } catch (InstantiationException var10) {
                              throw new FastParser.ParseException("Error instantiating inner object", var10);
                           } catch (IllegalAccessException var11) {
                              throw new FastParser.ParseException("Error instantiating inner object", var11);
                           }
                        }
                     }
                     break;
                  default:
                     StringBuilder var12 = new StringBuilder(30);
                     var12.append("Invalid field type ");
                     var12.append(var4);
                     throw new FastParser.ParseException(var12.toString());
               }

               this.zaw(4);
               this.zaw(2);
               char var19 = this.zai(var1);
               if (var19 != ',') {
                  if (var19 != '}') {
                     StringBuilder var18 = new StringBuilder(55);
                     var18.append("Expected end of object or field separator, but found: ");
                     var18.append(var19);
                     throw new FastParser.ParseException(var18.toString());
                  }

                  var5 = null;
               } else {
                  var5 = this.zaq(var1);
               }
            } else {
               var5 = this.zar(var1);
            }
         }

         this.zaw(1);
         return true;
      }
   }

   public void parse(InputStream param1, T param2) throws FastParser.ParseException {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: new java/io/BufferedReader
      // 003: dup
      // 004: new java/io/InputStreamReader
      // 007: dup
      // 008: aload 1
      // 009: invokespecial java/io/InputStreamReader.<init> (Ljava/io/InputStream;)V
      // 00c: sipush 1024
      // 00f: invokespecial java/io/BufferedReader.<init> (Ljava/io/Reader;I)V
      // 012: astore 1
      // 013: aload 0
      // 014: getfield com/google/android/gms/common/server/response/FastParser.zat Ljava/util/Stack;
      // 017: bipush 0
      // 018: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 01b: invokevirtual java/util/Stack.push (Ljava/lang/Object;)Ljava/lang/Object;
      // 01e: pop
      // 01f: aload 0
      // 020: aload 1
      // 021: invokespecial com/google/android/gms/common/server/response/FastParser.zai (Ljava/io/BufferedReader;)C
      // 024: istore 3
      // 025: iload 3
      // 026: ifeq 0ea
      // 029: iload 3
      // 02a: bipush 91
      // 02c: if_icmpeq 076
      // 02f: iload 3
      // 030: bipush 123
      // 032: if_icmpne 04b
      // 035: aload 0
      // 036: getfield com/google/android/gms/common/server/response/FastParser.zat Ljava/util/Stack;
      // 039: bipush 1
      // 03a: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 03d: invokevirtual java/util/Stack.push (Ljava/lang/Object;)Ljava/lang/Object;
      // 040: pop
      // 041: aload 0
      // 042: aload 1
      // 043: aload 2
      // 044: invokespecial com/google/android/gms/common/server/response/FastParser.zaz (Ljava/io/BufferedReader;Lcom/google/android/gms/common/server/response/FastJsonResponse;)Z
      // 047: pop
      // 048: goto 0c7
      // 04b: new com/google/android/gms/common/server/response/FastParser$ParseException
      // 04e: astore 2
      // 04f: new java/lang/StringBuilder
      // 052: astore 4
      // 054: aload 4
      // 056: bipush 19
      // 058: invokespecial java/lang/StringBuilder.<init> (I)V
      // 05b: aload 4
      // 05d: ldc_w "Unexpected token: "
      // 060: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 063: pop
      // 064: aload 4
      // 066: iload 3
      // 067: invokevirtual java/lang/StringBuilder.append (C)Ljava/lang/StringBuilder;
      // 06a: pop
      // 06b: aload 2
      // 06c: aload 4
      // 06e: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 071: invokespecial com/google/android/gms/common/server/response/FastParser$ParseException.<init> (Ljava/lang/String;)V
      // 074: aload 2
      // 075: athrow
      // 076: aload 0
      // 077: getfield com/google/android/gms/common/server/response/FastParser.zat Ljava/util/Stack;
      // 07a: bipush 5
      // 07b: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 07e: invokevirtual java/util/Stack.push (Ljava/lang/Object;)Ljava/lang/Object;
      // 081: pop
      // 082: aload 2
      // 083: invokevirtual com/google/android/gms/common/server/response/FastJsonResponse.getFieldMappings ()Ljava/util/Map;
      // 086: astore 4
      // 088: aload 4
      // 08a: invokeinterface java/util/Map.size ()I 1
      // 08f: bipush 1
      // 090: if_icmpne 0dd
      // 093: aload 4
      // 095: invokeinterface java/util/Map.entrySet ()Ljava/util/Set; 1
      // 09a: invokeinterface java/util/Set.iterator ()Ljava/util/Iterator; 1
      // 09f: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 0a4: checkcast java/util/Map$Entry
      // 0a7: invokeinterface java/util/Map$Entry.getValue ()Ljava/lang/Object; 1
      // 0ac: checkcast com/google/android/gms/common/server/response/FastJsonResponse$Field
      // 0af: astore 4
      // 0b1: aload 0
      // 0b2: aload 1
      // 0b3: aload 4
      // 0b5: invokespecial com/google/android/gms/common/server/response/FastParser.zav (Ljava/io/BufferedReader;Lcom/google/android/gms/common/server/response/FastJsonResponse$Field;)Ljava/util/ArrayList;
      // 0b8: astore 5
      // 0ba: aload 2
      // 0bb: aload 4
      // 0bd: aload 4
      // 0bf: getfield com/google/android/gms/common/server/response/FastJsonResponse$Field.zae Ljava/lang/String;
      // 0c2: aload 5
      // 0c4: invokevirtual com/google/android/gms/common/server/response/FastJsonResponse.addConcreteTypeArrayInternal (Lcom/google/android/gms/common/server/response/FastJsonResponse$Field;Ljava/lang/String;Ljava/util/ArrayList;)V
      // 0c7: aload 0
      // 0c8: bipush 0
      // 0c9: invokespecial com/google/android/gms/common/server/response/FastParser.zaw (I)V
      // 0cc: aload 1
      // 0cd: invokevirtual java/io/BufferedReader.close ()V
      // 0d0: return
      // 0d1: astore 1
      // 0d2: ldc_w "FastParser"
      // 0d5: ldc_w "Failed to close reader while parsing."
      // 0d8: invokestatic android/util/Log.w (Ljava/lang/String;Ljava/lang/String;)I
      // 0db: pop
      // 0dc: return
      // 0dd: new com/google/android/gms/common/server/response/FastParser$ParseException
      // 0e0: astore 2
      // 0e1: aload 2
      // 0e2: ldc_w "Object array response class must have a single Field"
      // 0e5: invokespecial com/google/android/gms/common/server/response/FastParser$ParseException.<init> (Ljava/lang/String;)V
      // 0e8: aload 2
      // 0e9: athrow
      // 0ea: new com/google/android/gms/common/server/response/FastParser$ParseException
      // 0ed: astore 2
      // 0ee: aload 2
      // 0ef: ldc_w "No data to parse"
      // 0f2: invokespecial com/google/android/gms/common/server/response/FastParser$ParseException.<init> (Ljava/lang/String;)V
      // 0f5: aload 2
      // 0f6: athrow
      // 0f7: astore 2
      // 0f8: goto 109
      // 0fb: astore 4
      // 0fd: new com/google/android/gms/common/server/response/FastParser$ParseException
      // 100: astore 2
      // 101: aload 2
      // 102: aload 4
      // 104: invokespecial com/google/android/gms/common/server/response/FastParser$ParseException.<init> (Ljava/lang/Throwable;)V
      // 107: aload 2
      // 108: athrow
      // 109: aload 1
      // 10a: invokevirtual java/io/BufferedReader.close ()V
      // 10d: goto 11b
      // 110: astore 1
      // 111: ldc_w "FastParser"
      // 114: ldc_w "Failed to close reader while parsing."
      // 117: invokestatic android/util/Log.w (Ljava/lang/String;Ljava/lang/String;)I
      // 11a: pop
      // 11b: aload 2
      // 11c: athrow
   }

   public static class ParseException extends Exception {
      public ParseException(String var1) {
         super(var1);
      }

      public ParseException(String var1, Throwable var2) {
         super("Error instantiating inner object", var2);
      }

      public ParseException(Throwable var1) {
         super(var1);
      }
   }
}
