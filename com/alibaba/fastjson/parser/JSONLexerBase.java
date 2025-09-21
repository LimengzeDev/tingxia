package com.alibaba.fastjson.parser;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONException;
import com.alibaba.fastjson.util.IOUtils;
import java.io.Closeable;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.MathContext;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Date;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.Locale;
import java.util.TimeZone;
import java.util.UUID;

public abstract class JSONLexerBase implements JSONLexer, Closeable {
   protected static final int INT_MULTMIN_RADIX_TEN = -214748364;
   protected static final long MULTMIN_RADIX_TEN = -922337203685477580L;
   private static final ThreadLocal<char[]> SBUF_LOCAL = new ThreadLocal<>();
   protected static final int[] digits = new int[103];
   protected static final char[] typeFieldName;
   protected int bp;
   protected Calendar calendar = null;
   protected char ch;
   protected int eofPos;
   protected int features;
   protected boolean hasSpecial;
   protected Locale locale;
   public int matchStat;
   protected int nanos;
   protected int np;
   protected int pos;
   protected char[] sbuf;
   protected int sp;
   protected String stringDefaultValue;
   protected TimeZone timeZone = JSON.defaultTimeZone;
   protected int token;

   static {
      StringBuilder var1 = new StringBuilder();
      var1.append("\"");
      var1.append(JSON.DEFAULT_TYPE_KEY);
      var1.append("\":\"");
      typeFieldName = var1.toString().toCharArray();

      for (int var0 = 48; var0 <= 57; var0++) {
         digits[var0] = var0 - 48;
      }

      for (int var2 = 97; var2 <= 102; var2++) {
         digits[var2] = var2 - 97 + 10;
      }

      for (int var3 = 65; var3 <= 70; var3++) {
         digits[var3] = var3 - 65 + 10;
      }
   }

   public JSONLexerBase(int var1) {
      this.locale = JSON.defaultLocale;
      this.matchStat = 0;
      this.stringDefaultValue = null;
      this.nanos = 0;
      this.features = var1;
      if ((var1 & Feature.InitStringFieldAsEmpty.mask) != 0) {
         this.stringDefaultValue = "";
      }

      char[] var2 = SBUF_LOCAL.get();
      this.sbuf = var2;
      if (var2 == null) {
         this.sbuf = new char[512];
      }
   }

   public static boolean isWhitespace(char var0) {
      boolean var1;
      if (var0 > ' ' || var0 != ' ' && var0 != '\n' && var0 != '\r' && var0 != '\t' && var0 != '\f' && var0 != '\b') {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   public static String readString(char[] var0, int var1) {
      char[] var9 = new char[var1];
      int var6 = 0;

      int var5;
      for (var5 = 0; var6 < var1; var6++) {
         char var2 = var0[var6];
         if (var2 != '\\') {
            var9[var5] = var2;
            var5++;
         } else {
            int var7 = var0[++var6];
            if (var7 != 34) {
               if (var7 != 39) {
                  if (var7 != 70) {
                     if (var7 == 92) {
                        var7 = var5 + 1;
                        var9[var5] = '\\';
                        var5 = var7;
                        continue;
                     }

                     if (var7 == 98) {
                        var7 = var5 + 1;
                        var9[var5] = '\b';
                        var5 = var7;
                        continue;
                     }

                     if (var7 != 102) {
                        if (var7 != 110) {
                           if (var7 != 114) {
                              if (var7 != 120) {
                                 switch (var7) {
                                    case 47:
                                       var7 = var5 + 1;
                                       var9[var5] = '/';
                                       var5 = var7;
                                       continue;
                                    case 48:
                                       var7 = var5 + 1;
                                       var9[var5] = 0;
                                       var5 = var7;
                                       continue;
                                    case 49:
                                       var7 = var5 + 1;
                                       var9[var5] = 1;
                                       var5 = var7;
                                       continue;
                                    case 50:
                                       var7 = var5 + 1;
                                       var9[var5] = 2;
                                       var5 = var7;
                                       continue;
                                    case 51:
                                       var7 = var5 + 1;
                                       var9[var5] = 3;
                                       var5 = var7;
                                       continue;
                                    case 52:
                                       var7 = var5 + 1;
                                       var9[var5] = 4;
                                       var5 = var7;
                                       continue;
                                    case 53:
                                       var7 = var5 + 1;
                                       var9[var5] = 5;
                                       var5 = var7;
                                       continue;
                                    case 54:
                                       var7 = var5 + 1;
                                       var9[var5] = 6;
                                       var5 = var7;
                                       continue;
                                    case 55:
                                       var7 = var5 + 1;
                                       var9[var5] = 7;
                                       var5 = var7;
                                       continue;
                                    default:
                                       switch (var7) {
                                          case 116:
                                             var7 = var5 + 1;
                                             var9[var5] = '\t';
                                             var5 = var7;
                                             continue;
                                          case 117:
                                             var7 = var5 + 1;
                                             char var3 = var0[++var6];
                                             char var4 = var0[++var6];
                                             var2 = var0[++var6];
                                             var9[var5] = (char)Integer.parseInt(new String(new char[]{var3, var4, var2, var0[++var6]}), 16);
                                             var5 = var7;
                                             continue;
                                          case 118:
                                             var7 = var5 + 1;
                                             var9[var5] = 11;
                                             var5 = var7;
                                             continue;
                                          default:
                                             throw new JSONException("unclosed.str.lit");
                                       }
                                 }
                              } else {
                                 var7 = var5 + 1;
                                 int[] var10 = digits;
                                 int var8 = var10[var0[++var6]];
                                 var9[var5] = (char)(var8 * 16 + var10[var0[++var6]]);
                                 var5 = var7;
                                 continue;
                              }
                           } else {
                              var7 = var5 + 1;
                              var9[var5] = '\r';
                              var5 = var7;
                              continue;
                           }
                        } else {
                           var7 = var5 + 1;
                           var9[var5] = '\n';
                           var5 = var7;
                           continue;
                        }
                     }
                  }

                  var7 = var5 + 1;
                  var9[var5] = '\f';
                  var5 = var7;
               } else {
                  var7 = var5 + 1;
                  var9[var5] = '\'';
                  var5 = var7;
               }
            } else {
               var7 = var5 + 1;
               var9[var5] = '"';
               var5 = var7;
            }
         }
      }

      return new String(var9, 0, var5);
   }

   private void scanStringSingleQuote() {
      this.np = this.bp;
      this.hasSpecial = false;

      while (true) {
         char var1 = this.next();
         if (var1 == '\'') {
            this.token = 4;
            this.next();
            return;
         }

         if (var1 != 26) {
            boolean var5 = true;
            if (var1 == '\\') {
               if (!this.hasSpecial) {
                  this.hasSpecial = true;
                  int var10 = this.sp;
                  char[] var7 = this.sbuf;
                  if (var10 > var7.length) {
                     char[] var12 = new char[var10 * 2];
                     System.arraycopy(var7, 0, var12, 0, var7.length);
                     this.sbuf = var12;
                  }

                  this.copyTo(this.np + 1, this.sp, this.sbuf);
               }

               var1 = this.next();
               if (var1 == '"') {
                  this.putChar('"');
               } else if (var1 != '\'') {
                  if (var1 != 'F') {
                     if (var1 == '\\') {
                        this.putChar('\\');
                        continue;
                     }

                     if (var1 == 'b') {
                        this.putChar('\b');
                        continue;
                     }

                     if (var1 != 'f') {
                        if (var1 != 'n') {
                           if (var1 != 'r') {
                              if (var1 == 'x') {
                                 char var2 = this.next();
                                 var1 = this.next();
                                 boolean var11;
                                 if ((var2 < '0' || var2 > '9') && (var2 < 'a' || var2 > 'f') && (var2 < 'A' || var2 > 'F')) {
                                    var11 = false;
                                 } else {
                                    var11 = true;
                                 }

                                 boolean var4;
                                 label174: {
                                    if (var1 >= '0') {
                                       var4 = var5;
                                       if (var1 <= '9') {
                                          break label174;
                                       }
                                    }

                                    if (var1 >= 'a') {
                                       var4 = var5;
                                       if (var1 <= 'f') {
                                          break label174;
                                       }
                                    }

                                    if (var1 >= 'A' && var1 <= 'F') {
                                       var4 = var5;
                                    } else {
                                       var4 = false;
                                    }
                                 }

                                 if (!var11 || !var4) {
                                    StringBuilder var14 = new StringBuilder();
                                    var14.append("invalid escape character \\x");
                                    var14.append(var2);
                                    var14.append(var1);
                                    throw new JSONException(var14.toString());
                                 }

                                 int[] var13 = digits;
                                 this.putChar((char)(var13[var2] * 16 + var13[var1]));
                                 continue;
                              }

                              switch (var1) {
                                 case '/':
                                    this.putChar('/');
                                    continue;
                                 case '0':
                                    this.putChar('\u0000');
                                    continue;
                                 case '1':
                                    this.putChar('\u0001');
                                    continue;
                                 case '2':
                                    this.putChar('\u0002');
                                    continue;
                                 case '3':
                                    this.putChar('\u0003');
                                    continue;
                                 case '4':
                                    this.putChar('\u0004');
                                    continue;
                                 case '5':
                                    this.putChar('\u0005');
                                    continue;
                                 case '6':
                                    this.putChar('\u0006');
                                    continue;
                                 case '7':
                                    this.putChar('\u0007');
                                    continue;
                                 default:
                                    switch (var1) {
                                       case 't':
                                          this.putChar('\t');
                                          continue;
                                       case 'u':
                                          this.putChar((char)Integer.parseInt(new String(new char[]{this.next(), this.next(), this.next(), this.next()}), 16));
                                          continue;
                                       case 'v':
                                          this.putChar('\u000b');
                                          continue;
                                       default:
                                          this.ch = var1;
                                          throw new JSONException("unclosed single-quote string");
                                    }
                              }
                           }

                           this.putChar('\r');
                           continue;
                        }

                        this.putChar('\n');
                        continue;
                     }
                  }

                  this.putChar('\f');
               } else {
                  this.putChar('\'');
               }
            } else if (!this.hasSpecial) {
               this.sp++;
            } else {
               int var3 = this.sp;
               char[] var6 = this.sbuf;
               if (var3 == var6.length) {
                  this.putChar(var1);
               } else {
                  this.sp = var3 + 1;
                  var6[var3] = var1;
               }
            }
         } else {
            if (this.isEOF()) {
               throw new JSONException("unclosed single-quote string");
            }

            this.putChar('\u001a');
         }
      }
   }

   public abstract String addSymbol(int var1, int var2, int var3, SymbolTable var4);

   protected abstract void arrayCopy(int var1, char[] var2, int var3, int var4);

   @Override
   public abstract byte[] bytesValue();

   protected abstract boolean charArrayCompare(char[] var1);

   public abstract char charAt(int var1);

   @Override
   public void close() {
      char[] var1 = this.sbuf;
      if (var1.length <= 8192) {
         SBUF_LOCAL.set(var1);
      }

      this.sbuf = null;
   }

   @Override
   public void config(Feature var1, boolean var2) {
      int var3 = Feature.config(this.features, var1, var2);
      this.features = var3;
      if ((var3 & Feature.InitStringFieldAsEmpty.mask) != 0) {
         this.stringDefaultValue = "";
      }
   }

   protected abstract void copyTo(int var1, int var2, char[] var3);

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   @Override
   public final Number decimalValue(boolean var1) {
      char var4 = this.charAt(this.np + this.sp - 1);
      NumberFormatException var10000;
      if (var4 == 'F') {
         try {
            return Float.parseFloat(this.numberString());
         } catch (NumberFormatException var7) {
            var10000 = var7;
            boolean var10001 = false;
         }
      } else if (var4 == 'D') {
         try {
            return Double.parseDouble(this.numberString());
         } catch (NumberFormatException var8) {
            var10000 = var8;
            boolean var11 = false;
         }
      } else if (var1) {
         try {
            return this.decimalValue();
         } catch (NumberFormatException var9) {
            var10000 = var9;
            boolean var12 = false;
         }
      } else {
         label31: {
            double var2;
            try {
               var2 = this.doubleValue();
            } catch (NumberFormatException var10) {
               var10000 = var10;
               boolean var13 = false;
               break label31;
            }

            return var2;
         }
      }

      NumberFormatException var5 = var10000;
      StringBuilder var6 = new StringBuilder();
      var6.append(var5.getMessage());
      var6.append(", ");
      var6.append(this.info());
      throw new JSONException(var6.toString());
   }

   @Override
   public abstract BigDecimal decimalValue();

   public double doubleValue() {
      return Double.parseDouble(this.numberString());
   }

   @Override
   public float floatValue() {
      String var4 = this.numberString();
      float var1 = Float.parseFloat(var4);
      if (var1 == 0.0F || var1 == Float.POSITIVE_INFINITY) {
         char var2 = var4.charAt(0);
         if (var2 > '0' && var2 <= '9') {
            StringBuilder var3 = new StringBuilder();
            var3.append("float overflow : ");
            var3.append(var4);
            throw new JSONException(var3.toString());
         }
      }

      return var1;
   }

   public Calendar getCalendar() {
      return this.calendar;
   }

   @Override
   public final char getCurrent() {
      return this.ch;
   }

   @Override
   public int getFeatures() {
      return this.features;
   }

   @Override
   public Locale getLocale() {
      return this.locale;
   }

   @Override
   public TimeZone getTimeZone() {
      return this.timeZone;
   }

   public abstract int indexOf(char var1, int var2);

   @Override
   public String info() {
      return "";
   }

   @Override
   public final int intValue() {
      int var1 = this.np;
      int var2 = 0;
      if (var1 == -1) {
         this.np = 0;
      }

      int var3 = this.np;
      int var6 = this.sp + var3;
      boolean var4;
      int var5;
      if (this.charAt(var3) == '-') {
         var5 = Integer.MIN_VALUE;
         var3++;
         var4 = true;
      } else {
         var5 = -2147483647;
         var4 = false;
      }

      var1 = var3;
      if (var3 < var6) {
         var2 = -(this.charAt(var3) - '0');
         var1 = var3 + 1;
      }

      while (true) {
         var3 = var1;
         if (var1 >= var6) {
            break;
         }

         var3 = var1 + 1;
         int var8 = this.charAt(var1);
         if (var8 == 76 || var8 == 83 || var8 == 66) {
            break;
         }

         var8 -= 48;
         if ((long)var2 < -214748364L) {
            throw new NumberFormatException(this.numberString());
         }

         var2 *= 10;
         if (var2 < var5 + var8) {
            throw new NumberFormatException(this.numberString());
         }

         var2 -= var8;
         var1 = var3;
      }

      if (var4) {
         if (var3 > this.np + 1) {
            return var2;
         } else {
            throw new NumberFormatException(this.numberString());
         }
      } else {
         return -var2;
      }
   }

   @Override
   public final Number integerValue() throws NumberFormatException {
      int var1 = this.np;
      boolean var4 = false;
      if (var1 == -1) {
         this.np = 0;
      }

      int var3 = this.np;
      var1 = this.sp + var3;
      byte var2 = 32;
      char var5 = this.charAt(var1 - 1);
      if (var5 != 'B') {
         if (var5 != 'L') {
            if (var5 == 'S') {
               var1--;
               var2 = 83;
            }
         } else {
            var1--;
            var2 = 76;
         }
      } else {
         var1--;
         var2 = 66;
      }

      long var8;
      if (this.charAt(this.np) == '-') {
         var8 = Long.MIN_VALUE;
         var3++;
         var4 = true;
      } else {
         var8 = -9223372036854775807L;
      }

      long var6;
      if (var3 < var1) {
         var6 = (long)(-(this.charAt(var3) - '0'));
         var3++;
      } else {
         var6 = 0L;
      }

      while (var3 < var1) {
         var5 = this.charAt(var3);
         if (var6 < -922337203685477580L) {
            return new BigInteger(this.numberString(), 10);
         }

         long var10 = var6 * 10L;
         var6 = (long)(var5 - '0');
         if (var10 < var8 + var6) {
            return new BigInteger(this.numberString(), 10);
         }

         var6 = var10 - var6;
         var3++;
      }

      if (!var4) {
         var6 = -var6;
         if (var6 > 2147483647L || var2 == 76) {
            return var6;
         } else if (var2 == 83) {
            return (short)((int)var6);
         } else {
            return (Number)(var2 == 66 ? (byte)((int)var6) : (int)var6);
         }
      } else if (var3 <= this.np + 1) {
         StringBuilder var12 = new StringBuilder();
         var12.append("illegal number format : ");
         var12.append(this.numberString());
         throw new JSONException(var12.toString());
      } else if (var6 < -2147483648L || var2 == 76) {
         return var6;
      } else if (var2 == 83) {
         return (short)((int)var6);
      } else {
         return (Number)(var2 == 66 ? (byte)((int)var6) : (int)var6);
      }
   }

   @Override
   public boolean isBlankInput() {
      int var2 = 0;

      while (true) {
         char var1 = this.charAt(var2);
         if (var1 == 26) {
            this.token = 20;
            return true;
         }

         if (!isWhitespace(var1)) {
            return false;
         }

         var2++;
      }
   }

   public abstract boolean isEOF();

   @Override
   public final boolean isEnabled(int var1) {
      boolean var2;
      if ((var1 & this.features) != 0) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   public final boolean isEnabled(int var1, int var2) {
      boolean var3;
      if ((this.features & var2) == 0 && (var1 & var2) == 0) {
         var3 = false;
      } else {
         var3 = true;
      }

      return var3;
   }

   @Override
   public final boolean isEnabled(Feature var1) {
      return this.isEnabled(var1.mask);
   }

   @Override
   public final boolean isRef() {
      int var1 = this.sp;
      boolean var3 = false;
      if (var1 != 4) {
         return false;
      } else {
         boolean var2 = var3;
         if (this.charAt(this.np + 1) == '$') {
            var2 = var3;
            if (this.charAt(this.np + 2) == 'r') {
               var2 = var3;
               if (this.charAt(this.np + 3) == 'e') {
                  var2 = var3;
                  if (this.charAt(this.np + 4) == 'f') {
                     var2 = true;
                  }
               }
            }
         }

         return var2;
      }
   }

   protected void lexError(String var1, Object... var2) {
      this.token = 1;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   @Override
   public final long longValue() throws NumberFormatException {
      int var2 = this.np;
      int var1 = 0;
      if (var2 == -1) {
         this.np = 0;
      }

      var2 = this.np;
      int var4 = this.sp + var2;
      long var5;
      if (this.charAt(var2) == '-') {
         var5 = Long.MIN_VALUE;
         var2++;
         var1 = 1;
      } else {
         var5 = -9223372036854775807L;
      }

      long var7;
      boolean var16;
      if (var2 < var4) {
         var16 = var2 + 1;
         var7 = (long)(-(this.charAt(var2) - '0'));
         var16 = var1;
         var1 = var16;
      } else {
         var7 = 0L;
         var16 = var1;
         var1 = var2;
      }

      while (true) {
         var2 = var1;
         if (var1 >= var4) {
            break;
         }

         var2 = var1 + 1;
         char var12 = this.charAt(var1);
         if (var12 == 'L' || var12 == 'S' || var12 == 'B') {
            break;
         }

         if (var7 < -922337203685477580L) {
            throw new NumberFormatException(this.numberString());
         }

         long var9 = var7 * 10L;
         var7 = (long)(var12 - '0');
         if (var9 < var5 + var7) {
            throw new NumberFormatException(this.numberString());
         }

         var7 = var9 - var7;
         var1 = var2;
      }

      if (var16) {
         if (var2 > this.np + 1) {
            return var7;
         } else {
            throw new NumberFormatException(this.numberString());
         }
      } else {
         return -var7;
      }
   }

   public int matchField(long var1) {
      throw new UnsupportedOperationException();
   }

   public final boolean matchField(char[] var1) {
      while (!this.charArrayCompare(var1)) {
         if (!isWhitespace(this.ch)) {
            return false;
         }

         this.next();
      }

      int var3 = this.bp + var1.length;
      this.bp = var3;
      char var2 = this.charAt(var3);
      this.ch = var2;
      if (var2 == '{') {
         this.next();
         this.token = 12;
      } else if (var2 == '[') {
         this.next();
         this.token = 14;
      } else if (var2 == 'S' && this.charAt(this.bp + 1) == 'e' && this.charAt(this.bp + 2) == 't' && this.charAt(this.bp + 3) == '[') {
         var3 = this.bp + 3;
         this.bp = var3;
         this.ch = this.charAt(var3);
         this.token = 21;
      } else {
         this.nextToken();
      }

      return true;
   }

   public boolean matchField2(char[] var1) {
      throw new UnsupportedOperationException();
   }

   public final int matchStat() {
      return this.matchStat;
   }

   public Collection<String> newCollectionByType(Class<?> var1) {
      if (var1.isAssignableFrom(HashSet.class)) {
         return new HashSet<>();
      } else if (var1.isAssignableFrom(ArrayList.class)) {
         return new ArrayList<>();
      } else if (var1.isAssignableFrom(LinkedList.class)) {
         return new LinkedList<>();
      } else {
         try {
            return (Collection<String>)var1.newInstance();
         } catch (Exception var2) {
            throw new JSONException(var2.getMessage(), var2);
         }
      }
   }

   @Override
   public abstract char next();

   public final void nextIdent() {
      while (isWhitespace(this.ch)) {
         this.next();
      }

      char var1 = this.ch;
      if (var1 != '_' && var1 != '$' && !Character.isLetter(var1)) {
         this.nextToken();
      } else {
         this.scanIdent();
      }
   }

   @Override
   public final void nextToken() {
      this.sp = 0;

      while (true) {
         this.pos = this.bp;
         int var1 = this.ch;
         if (var1 != 47) {
            if (var1 == 34) {
               this.scanString();
               return;
            }

            if (var1 == 44) {
               this.next();
               this.token = 16;
               return;
            }

            if (var1 >= 48 && var1 <= 57) {
               this.scanNumber();
               return;
            }

            if (var1 == 45) {
               this.scanNumber();
               return;
            }

            switch (var1) {
               case 8:
               case 9:
               case 10:
               case 12:
               case 13:
               case 32:
                  this.next();
                  continue;
               case 39:
                  if (this.isEnabled(Feature.AllowSingleQuotes)) {
                     this.scanStringSingleQuote();
                     return;
                  }

                  throw new JSONException("Feature.AllowSingleQuotes is false");
               case 40:
                  this.next();
                  this.token = 10;
                  return;
               case 41:
                  this.next();
                  this.token = 11;
                  return;
               case 43:
                  this.next();
                  this.scanNumber();
                  return;
               case 46:
                  this.next();
                  this.token = 25;
                  return;
               case 58:
                  this.next();
                  this.token = 17;
                  return;
               case 59:
                  this.next();
                  this.token = 24;
                  return;
               case 78:
               case 83:
               case 84:
               case 117:
                  this.scanIdent();
                  return;
               case 91:
                  this.next();
                  this.token = 14;
                  return;
               case 93:
                  this.next();
                  this.token = 15;
                  return;
               case 102:
                  this.scanFalse();
                  return;
               case 110:
                  this.scanNullOrNew();
                  return;
               case 116:
                  this.scanTrue();
                  return;
               case 120:
                  this.scanHex();
                  return;
               case 123:
                  this.next();
                  this.token = 12;
                  return;
               case 125:
                  this.next();
                  this.token = 13;
                  return;
            }

            if (this.isEOF()) {
               if (this.token == 20) {
                  throw new JSONException("EOF error");
               }

               this.token = 20;
               var1 = this.bp;
               this.pos = var1;
               this.eofPos = var1;
            } else {
               char var2 = this.ch;
               if (var2 <= 31 || var2 == 127) {
                  this.next();
                  continue;
               }

               this.lexError("illegal.char", String.valueOf((int)var2));
               this.next();
            }

            return;
         } else {
            this.skipComment();
         }
      }
   }

   @Override
   public final void nextToken(int var1) {
      this.sp = 0;

      while (true) {
         if (var1 != 2) {
            if (var1 != 4) {
               label109:
               if (var1 != 12) {
                  if (var1 == 18) {
                     this.nextIdent();
                     return;
                  }

                  if (var1 != 20) {
                     switch (var1) {
                        case 14:
                           char var6 = this.ch;
                           if (var6 == '[') {
                              this.token = 14;
                              this.next();
                              return;
                           }

                           if (var6 == '{') {
                              this.token = 12;
                              this.next();
                              return;
                           }
                           break label109;
                        case 15:
                           if (this.ch == ']') {
                              this.token = 15;
                              this.next();
                              return;
                           }
                           break;
                        case 16:
                           char var5 = this.ch;
                           if (var5 == ',') {
                              this.token = 16;
                              this.next();
                              return;
                           }

                           if (var5 == '}') {
                              this.token = 13;
                              this.next();
                              return;
                           }

                           if (var5 == ']') {
                              this.token = 15;
                              this.next();
                              return;
                           }

                           if (var5 == 26) {
                              this.token = 20;
                              return;
                           }

                           if (var5 == 'n') {
                              this.scanNullOrNew(false);
                              return;
                           }
                        default:
                           break label109;
                     }
                  }

                  if (this.ch == 26) {
                     this.token = 20;
                     return;
                  }
               } else {
                  char var4 = this.ch;
                  if (var4 == '{') {
                     this.token = 12;
                     this.next();
                     return;
                  }

                  if (var4 == '[') {
                     this.token = 14;
                     this.next();
                     return;
                  }
               }
            } else {
               char var3 = this.ch;
               if (var3 == '"') {
                  this.pos = this.bp;
                  this.scanString();
                  return;
               }

               if (var3 >= '0' && var3 <= '9') {
                  this.pos = this.bp;
                  this.scanNumber();
                  return;
               }

               if (var3 == '[') {
                  this.token = 14;
                  this.next();
                  return;
               }

               if (var3 == '{') {
                  this.token = 12;
                  this.next();
                  return;
               }
            }
         } else {
            char var2 = this.ch;
            if (var2 >= '0' && var2 <= '9') {
               this.pos = this.bp;
               this.scanNumber();
               return;
            }

            if (var2 == '"') {
               this.pos = this.bp;
               this.scanString();
               return;
            }

            if (var2 == '[') {
               this.token = 14;
               this.next();
               return;
            }

            if (var2 == '{') {
               this.token = 12;
               this.next();
               return;
            }
         }

         char var7 = this.ch;
         if (var7 != ' ' && var7 != '\n' && var7 != '\r' && var7 != '\t' && var7 != '\f' && var7 != '\b') {
            this.nextToken();
            return;
         }

         this.next();
      }
   }

   public final void nextTokenWithChar(char var1) {
      this.sp = 0;

      while (true) {
         char var2 = this.ch;
         if (var2 == var1) {
            this.next();
            this.nextToken();
            return;
         }

         if (var2 != ' ' && var2 != '\n' && var2 != '\r' && var2 != '\t' && var2 != '\f' && var2 != '\b') {
            StringBuilder var3 = new StringBuilder();
            var3.append("not match ");
            var3.append(var1);
            var3.append(" - ");
            var3.append(this.ch);
            var3.append(", info : ");
            var3.append(this.info());
            throw new JSONException(var3.toString());
         }

         this.next();
      }
   }

   @Override
   public final void nextTokenWithColon() {
      this.nextTokenWithChar(':');
   }

   @Override
   public final void nextTokenWithColon(int var1) {
      this.nextTokenWithChar(':');
   }

   @Override
   public abstract String numberString();

   @Override
   public final int pos() {
      return this.pos;
   }

   protected final void putChar(char var1) {
      int var4 = this.sp;
      char[] var6 = this.sbuf;
      if (var4 >= var6.length) {
         int var3 = var6.length * 2;
         int var2 = var3;
         if (var3 < var4) {
            var2 = var4 + 1;
         }

         char[] var5 = new char[var2];
         System.arraycopy(var6, 0, var5, 0, var6.length);
         this.sbuf = var5;
      }

      char[] var8 = this.sbuf;
      int var7 = this.sp++;
      var8[var7] = var1;
   }

   @Override
   public final void resetStringPosition() {
      this.sp = 0;
   }

   @Override
   public boolean scanBoolean(char var1) {
      boolean var5 = false;
      boolean var4 = false;
      this.matchStat = 0;
      char var2 = this.charAt(this.bp + 0);
      int var3 = 5;
      if (var2 == 't') {
         if (this.charAt(this.bp + 1) != 'r' || this.charAt(this.bp + 1 + 1) != 'u' || this.charAt(this.bp + 1 + 2) != 'e') {
            this.matchStat = -1;
            return false;
         }

         var2 = this.charAt(this.bp + 4);
         var4 = true;
      } else if (var2 == 'f') {
         if (this.charAt(this.bp + 1) != 'a'
            || this.charAt(this.bp + 1 + 1) != 'l'
            || this.charAt(this.bp + 1 + 2) != 's'
            || this.charAt(this.bp + 1 + 3) != 'e') {
            this.matchStat = -1;
            return false;
         }

         var2 = this.charAt(this.bp + 5);
         var3 = 6;
         var4 = var5;
      } else {
         label39: {
            if (var2 == '1') {
               var2 = this.charAt(this.bp + 1);
               var4 = true;
            } else {
               if (var2 != '0') {
                  var3 = 1;
                  var4 = var5;
                  break label39;
               }

               var2 = this.charAt(this.bp + 1);
            }

            var3 = 2;
         }
      }

      while (var2 != var1) {
         if (!isWhitespace(var2)) {
            this.matchStat = -1;
            return var4;
         }

         var2 = this.charAt(this.bp + var3);
         var3++;
      }

      var1 = this.bp + var3;
      this.bp = var1;
      this.ch = this.charAt(var1);
      this.matchStat = 3;
      return var4;
   }

   public Date scanDate(char var1) {
      int var3 = 0;
      this.matchStat = 0;
      int var2 = this.charAt(this.bp + 0);
      int var4 = 5;
      Date var10;
      if (var2 == 34) {
         var1 = this.indexOf('"', this.bp + 1);
         if (var1 == -1) {
            throw new JSONException("unclosed str");
         }

         var2 = this.bp + 1;
         String var11 = this.subString(var2, var1 - var2);
         var2 = var1;
         String var34 = var11;
         if (var11.indexOf(92) != -1) {
            while (true) {
               var2 = var1 - 1;

               for (var3 = 0; var2 >= 0 && this.charAt(var2) == '\\'; var2--) {
                  var3++;
               }

               if (var3 % 2 == 0) {
                  var3 = this.bp;
                  var2 = var1 - (var3 + 1);
                  var34 = readString(this.sub_chars(var3 + 1, var2), var2);
                  var2 = var1;
                  break;
               }

               var1 = this.indexOf('"', var1 + 1);
            }
         }

         var3 = this.bp;
         var1 = var2 - (var3 + 1) + 1 + 1;
         var2 = this.charAt(var3 + var1);
         JSONScanner var35 = new JSONScanner(var34);

         try {
            if (!var35.scanISO8601DateIfMatch(false)) {
               this.matchStat = -1;
               return null;
            }

            var10 = var35.getCalendar().getTime();
         } finally {
            var35.close();
         }

         var1++;
      } else {
         var1 = 2;
         if (var2 != 45 && (var2 < 48 || var2 > 57)) {
            if (var2 != 110 || this.charAt(this.bp + 1) != 'u' || this.charAt(this.bp + 1 + 1) != 'l' || this.charAt(this.bp + 1 + 2) != 'l') {
               this.matchStat = -1;
               return null;
            }

            this.matchStat = 5;
            var2 = this.charAt(this.bp + 4);
            var10 = null;
            var1 = var4;
         } else {
            if (var2 == 45) {
               var2 = this.charAt(this.bp + 1);
               var3 = 1;
            } else {
               var1 = 1;
            }

            long var6;
            if (var2 >= 48 && var2 <= 57) {
               long var8 = (long)(var2 - 48);

               while (true) {
                  var2 = this.bp;
                  var4 = var1 + 1;
                  char var5 = this.charAt(var2 + var1);
                  var2 = var5;
                  var6 = var8;
                  var1 = var4;
                  if (var5 < '0') {
                     break;
                  }

                  var2 = var5;
                  var6 = var8;
                  var1 = var4;
                  if (var5 > '9') {
                     break;
                  }

                  var8 = var8 * 10L + (long)(var5 - '0');
                  var1 = var4;
               }
            } else {
               var6 = 0L;
            }

            if (var6 < 0L) {
               this.matchStat = -1;
               return null;
            }

            long var33 = var6;
            if (var3) {
               var33 = -var6;
            }

            var10 = new Date(var33);
         }
      }

      if (var2 == 44) {
         var1 = this.bp + var1;
         this.bp = var1;
         this.ch = this.charAt(var1);
         this.matchStat = 3;
         this.token = 16;
         return var10;
      } else if (var2 == 93) {
         var3 = this.bp;
         var2 = var1 + 1;
         int var17 = this.charAt(var3 + var1);
         if (var17 == 44) {
            this.token = 16;
            var17 = this.bp + var2;
            this.bp = var17;
            this.ch = this.charAt(var17);
         } else if (var17 == 93) {
            this.token = 15;
            var17 = this.bp + var2;
            this.bp = var17;
            this.ch = this.charAt(var17);
         } else if (var17 == 125) {
            this.token = 13;
            var17 = this.bp + var2;
            this.bp = var17;
            this.ch = this.charAt(var17);
         } else {
            if (var17 != 26) {
               this.matchStat = -1;
               return null;
            }

            this.token = 20;
            this.bp += var2 - 1;
            this.ch = 26;
         }

         this.matchStat = 4;
         return var10;
      } else {
         this.matchStat = -1;
         return null;
      }
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   @Override
   public BigDecimal scanDecimal(char var1) {
      this.matchStat = 0;
      int var5 = this.charAt(this.bp + 0);
      boolean var10;
      if (var5 == 34) {
         var10 = 1;
      } else {
         var10 = 0;
      }

      byte var4;
      if (var10) {
         var5 = this.charAt(this.bp + 1);
         var4 = 2;
      } else {
         var4 = 1;
      }

      boolean var6;
      if (var5 == 45) {
         var6 = 1;
      } else {
         var6 = 0;
      }

      char var7 = (char)var5;
      var5 = var4;
      if (var6) {
         var7 = this.charAt(this.bp + var4);
         var5 = var4 + 1;
      }

      if (var7 >= '0' && var7 <= '9') {
         while (true) {
            var4 = this.bp;
            var6 = var5 + 1;
            int var33 = this.charAt(var4 + var5);
            if (var33 < 48 || var33 > 57) {
               boolean var47;
               if (var33 == 46) {
                  var47 = '\u0001';
               } else {
                  var47 = '\u0000';
               }

               var4 = var6;
               if (var47) {
                  var33 = this.bp;
                  var4 = var6 + 1;
                  int var35 = this.charAt(var33 + var6);
                  if (var35 < 48 || var35 > 57) {
                     this.matchStat = -1;
                     return null;
                  }

                  while (true) {
                     var35 = this.bp;
                     var6 = var4 + 1;
                     var47 = this.charAt(var35 + var4);
                     var33 = var47;
                     var4 = var6;
                     if (var47 < '0') {
                        break;
                     }

                     var33 = var47;
                     var4 = var6;
                     if (var47 > '9') {
                        break;
                     }

                     var4 = var6;
                  }
               }

               boolean var49;
               if (var33 != 101 && var33 != 69) {
                  var49 = 0;
               } else {
                  var49 = 1;
               }

               char var8 = (char)var10;
               var6 = var4;
               if (var49) {
                  var33 = this.bp;
                  var49 = var4 + 1;
                  var8 = this.charAt(var33 + var4);
                  char var51;
                  if (var8 != '+' && var8 != '-') {
                     var51 = var8;
                     var10 = var10;
                     var4 = var49;
                  } else {
                     char var39 = this.charAt(this.bp + var49);
                     var4 = var49 + 1;
                     var51 = var39;
                  }

                  while (true) {
                     var33 = var51;
                     var8 = (char)var10;
                     var6 = var4;
                     if (var51 < '0') {
                        break;
                     }

                     var33 = var51;
                     var8 = (char)var10;
                     var6 = var4;
                     if (var51 > '9') {
                        break;
                     }

                     var6 = this.bp;
                     var33 = var4 + 1;
                     char var26 = this.charAt(var6 + var4);
                     var51 = var26;
                     var10 = var10;
                     var4 = var33;
                  }
               }

               if (var8) {
                  if (var33 != 34) {
                     this.matchStat = -1;
                     return null;
                  }

                  int var27 = this.bp;
                  var10 = var6 + 1;
                  var33 = this.charAt(var27 + var6);
                  var6 = this.bp;
                  var4 = var6 + 1;
                  var49 = var6 + var10 - var4 - 2;
                  var6 = var10;
                  var10 = var49;
               } else {
                  var4 = this.bp;
                  var10 = var4 + var6 - var4 - 1;
               }

               if (var10 <= 65535) {
                  char[] var9 = this.sub_chars(var4, var10);
                  BigDecimal var54 = new BigDecimal(var9, 0, var9.length, MathContext.UNLIMITED);
                  if (var33 == 44) {
                     var10 = this.bp + var6;
                     this.bp = var10;
                     this.ch = this.charAt(var10);
                     this.matchStat = 3;
                     this.token = 16;
                     return var54;
                  }

                  if (var33 == 93) {
                     var4 = this.bp;
                     var10 = var6 + 1;
                     char var30 = this.charAt(var4 + var6);
                     if (var30 == ',') {
                        this.token = 16;
                        var10 = this.bp + var10;
                        this.bp = var10;
                        this.ch = this.charAt(var10);
                     } else if (var30 == ']') {
                        this.token = 15;
                        var10 = this.bp + var10;
                        this.bp = var10;
                        this.ch = this.charAt(var10);
                     } else if (var30 == '}') {
                        this.token = 13;
                        var10 = this.bp + var10;
                        this.bp = var10;
                        this.ch = this.charAt(var10);
                     } else {
                        if (var30 != 26) {
                           this.matchStat = -1;
                           return null;
                        }

                        this.token = 20;
                        this.bp += var10 - 1;
                        this.ch = 26;
                     }

                     this.matchStat = 4;
                     return var54;
                  }

                  this.matchStat = -1;
                  return null;
               }

               throw new JSONException("decimal overflow");
            }

            var5 = var6;
         }
      } else if (var7 == 'n' && this.charAt(this.bp + var5) == 'u' && this.charAt(this.bp + var5 + 1) == 'l' && this.charAt(this.bp + var5 + 2) == 'l') {
         this.matchStat = 5;
         var6 = var5 + 3;
         var4 = this.bp;
         var5 = var6 + 1;
         char var3 = this.charAt(var4 + var6);
         char var2 = var3;
         var4 = var5;
         if (var10) {
            var2 = var3;
            var4 = var5;
            if (var3 == '"') {
               var2 = this.charAt(this.bp + var5);
               var4 = var5 + 1;
            }
         }

         while (var2 != ',') {
            if (var2 == '}') {
               var10 = this.bp + var4;
               this.bp = var10;
               this.ch = this.charAt(var10);
               this.matchStat = 5;
               this.token = 13;
               return null;
            }

            if (!isWhitespace(var2)) {
               this.matchStat = -1;
               return null;
            }

            var2 = this.charAt(this.bp + var4);
            var4++;
         }

         var10 = this.bp + var4;
         this.bp = var10;
         this.ch = this.charAt(var10);
         this.matchStat = 5;
         this.token = 16;
         return null;
      } else {
         this.matchStat = -1;
         return null;
      }
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   @Override
   public double scanDouble(char var1) {
      this.matchStat = 0;
      int var11 = this.charAt(this.bp + 0);
      boolean var8;
      if (var11 == 34) {
         var8 = 1;
      } else {
         var8 = 0;
      }

      byte var10;
      if (var8) {
         var11 = this.charAt(this.bp + 1);
         var10 = 2;
      } else {
         var10 = 1;
      }

      boolean var9;
      if (var11 == 45) {
         var9 = 1;
      } else {
         var9 = 0;
      }

      int var12 = var11;
      var11 = var10;
      if (var9) {
         var12 = this.charAt(this.bp + var10);
         var11 = var10 + 1;
      }

      if (var12 >= 48 && var12 <= 57) {
         long var20 = (long)(var12 - 48);

         while (true) {
            var10 = this.bp;
            int var13 = var11 + 1;
            int var43 = this.charAt(var10 + var11);
            if (var43 < 48 || var43 > 57) {
               boolean var38;
               if (var43 == 46) {
                  var38 = 1;
               } else {
                  var38 = 0;
               }

               long var18;
               if (var38) {
                  var43 = this.bp;
                  var38 = var13 + 1;
                  int var45 = this.charAt(var43 + var13);
                  if (var45 < 48 || var45 > 57) {
                     this.matchStat = -1;
                     return 0.0;
                  }

                  var20 = var20 * 10L + (long)(var45 - 48);
                  var18 = 10L;

                  while (true) {
                     var45 = this.bp;
                     var13 = var38 + 1;
                     var43 = this.charAt(var45 + var38);
                     if (var43 < 48 || var43 > 57) {
                        break;
                     }

                     var20 = var20 * 10L + (long)(var43 - 48);
                     var18 *= 10L;
                     var38 = var13;
                  }
               } else {
                  var18 = 1L;
               }

               boolean var40;
               if (var43 != 101 && var43 != 69) {
                  var40 = 0;
               } else {
                  var40 = 1;
               }

               char var17 = (char)var8;
               long var22 = var18;
               boolean var15 = (boolean)var9;
               long var24 = var20;
               boolean var16 = (boolean)var40;
               var12 = var13;
               if (var40) {
                  var43 = this.bp;
                  int var14 = var13 + 1;
                  var17 = this.charAt(var43 + var13);
                  char var56;
                  if (var17 != '+') {
                     if (var17 == '-') {
                        char var48 = this.charAt(this.bp + var14);
                        var13 = var14 + 1;
                        var56 = var48;
                     } else {
                        var56 = var17;
                        var8 = var8;
                        var18 = var18;
                        var9 = var9;
                        var20 = var20;
                        var40 = var40;
                        var13 = var14;
                     }
                  } else {
                     char var49 = this.charAt(this.bp + var14);
                     var13 = var14 + 1;
                     var56 = var49;
                  }

                  while (true) {
                     var43 = var56;
                     var17 = (char)var8;
                     var22 = var18;
                     var15 = (boolean)var9;
                     var24 = var20;
                     var16 = (boolean)var40;
                     var12 = var13;
                     if (var56 < '0') {
                        break;
                     }

                     var43 = var56;
                     var17 = (char)var8;
                     var22 = var18;
                     var15 = (boolean)var9;
                     var24 = var20;
                     var16 = (boolean)var40;
                     var12 = var13;
                     if (var56 > '9') {
                        break;
                     }

                     var43 = this.bp;
                     var12 = var13 + 1;
                     char var51 = this.charAt(var43 + var13);
                     var56 = var51;
                     var8 = var8;
                     var18 = var18;
                     var9 = var9;
                     var20 = var20;
                     var40 = var40;
                     var13 = var12;
                  }
               }

               if (var17) {
                  if (var43 != 34) {
                     this.matchStat = -1;
                     return 0.0;
                  }

                  var9 = this.bp;
                  var8 = var12 + 1;
                  var43 = this.charAt(var9 + var12);
                  var9 = this.bp;
                  var40 = var9 + 1;
                  var9 = var9 + var8 - var40 - 2;
               } else {
                  var40 = this.bp;
                  var9 = var40 + var12 - var40 - 1;
                  var8 = var12;
               }

               double var4;
               if (!var16 && var9 < 17) {
                  double var6 = (double)var24 / (double)var22;
                  var4 = var6;
                  if (var15) {
                     var4 = -var6;
                  }
               } else {
                  var4 = Double.parseDouble(this.subString(var40, var9));
               }

               if (var43 == var1) {
                  var1 = this.bp + var8;
                  this.bp = var1;
                  this.ch = this.charAt(var1);
                  this.matchStat = 3;
                  this.token = 16;
                  return var4;
               }

               this.matchStat = -1;
               return var4;
            }

            var20 = var20 * 10L + (long)(var43 - 48);
            var11 = var13;
         }
      } else if (var12 == 110 && this.charAt(this.bp + var11) == 'u' && this.charAt(this.bp + var11 + 1) == 'l' && this.charAt(this.bp + var11 + 2) == 'l') {
         this.matchStat = 5;
         var10 = var11 + 3;
         var1 = this.bp;
         var9 = var10 + 1;
         char var3 = this.charAt(var1 + var10);
         char var2 = var3;
         var1 = var9;
         if (var8) {
            var2 = var3;
            var1 = var9;
            if (var3 == '"') {
               var2 = this.charAt(this.bp + var9);
               var1 = var9 + 1;
            }
         }

         while (var2 != ',') {
            if (var2 == ']') {
               var1 = this.bp + var1;
               this.bp = var1;
               this.ch = this.charAt(var1);
               this.matchStat = 5;
               this.token = 15;
               return 0.0;
            }

            if (!isWhitespace(var2)) {
               this.matchStat = -1;
               return 0.0;
            }

            var2 = this.charAt(this.bp + var1);
            var1++;
         }

         var1 = this.bp + var1;
         this.bp = var1;
         this.ch = this.charAt(var1);
         this.matchStat = 5;
         this.token = 16;
         return 0.0;
      } else {
         this.matchStat = -1;
         return 0.0;
      }
   }

   @Override
   public Enum<?> scanEnum(Class<?> var1, SymbolTable var2, char var3) {
      String var4 = this.scanSymbolWithSeperator(var2, var3);
      return var4 == null ? null : Enum.valueOf(var1, var4);
   }

   public long scanEnumSymbol(char[] var1) {
      this.matchStat = 0;
      if (!this.charArrayCompare(var1)) {
         this.matchStat = -2;
         return 0L;
      } else {
         int var3 = var1.length;
         int var4 = this.bp;
         int var2 = var3 + 1;
         if (this.charAt(var4 + var3) != '"') {
            this.matchStat = -1;
            return 0L;
         } else {
            long var5 = -3750763034362895579L;

            while (true) {
               var4 = this.bp;
               var3 = var2 + 1;
               int var18 = this.charAt(var4 + var2);
               if (var18 == 34) {
                  var18 = this.bp;
                  var2 = var3 + 1;
                  int var15 = this.charAt(var18 + var3);
                  if (var15 == 44) {
                     var2 = this.bp + var2;
                     this.bp = var2;
                     this.ch = this.charAt(var2);
                     this.matchStat = 3;
                     return var5;
                  }

                  if (var15 == 125) {
                     var18 = this.bp;
                     var15 = var2 + 1;
                     int var9 = this.charAt(var18 + var2);
                     if (var9 == 44) {
                        this.token = 16;
                        var9 = this.bp + var15;
                        this.bp = var9;
                        this.ch = this.charAt(var9);
                     } else if (var9 == 93) {
                        this.token = 15;
                        var9 = this.bp + var15;
                        this.bp = var9;
                        this.ch = this.charAt(var9);
                     } else if (var9 == 125) {
                        this.token = 13;
                        var9 = this.bp + var15;
                        this.bp = var9;
                        this.ch = this.charAt(var9);
                     } else {
                        if (var9 != 26) {
                           this.matchStat = -1;
                           return 0L;
                        }

                        this.token = 20;
                        this.bp += var15 - 1;
                        this.ch = 26;
                     }

                     this.matchStat = 4;
                     return var5;
                  }

                  this.matchStat = -1;
                  return 0L;
               }

               if (var18 >= 65 && var18 <= 90) {
                  var2 = var18 + 32;
               } else {
                  var2 = var18;
               }

               var5 = (var5 ^ (long)var2) * 1099511628211L;
               if (var18 == 92) {
                  this.matchStat = -1;
                  return 0L;
               }

               var2 = var3;
            }
         }
      }
   }

   public final void scanFalse() {
      if (this.ch == 'f') {
         this.next();
         if (this.ch == 'a') {
            this.next();
            if (this.ch == 'l') {
               this.next();
               if (this.ch == 's') {
                  this.next();
                  if (this.ch == 'e') {
                     this.next();
                     char var1 = this.ch;
                     if (var1 != ' '
                        && var1 != ','
                        && var1 != '}'
                        && var1 != ']'
                        && var1 != '\n'
                        && var1 != '\r'
                        && var1 != '\t'
                        && var1 != 26
                        && var1 != '\f'
                        && var1 != '\b'
                        && var1 != ':'
                        && var1 != '/') {
                        throw new JSONException("scan false error");
                     } else {
                        this.token = 7;
                     }
                  } else {
                     throw new JSONException("error parse false");
                  }
               } else {
                  throw new JSONException("error parse false");
               }
            } else {
               throw new JSONException("error parse false");
            }
         } else {
            throw new JSONException("error parse false");
         }
      } else {
         throw new JSONException("error parse false");
      }
   }

   public BigInteger scanFieldBigInteger(char[] var1) {
      this.matchStat = 0;
      if (!this.charArrayCompare(var1)) {
         this.matchStat = -2;
         return null;
      } else {
         int var5 = var1.length;
         int var4 = this.bp;
         int var6 = var5 + 1;
         int var28 = this.charAt(var4 + var5);
         boolean var7;
         if (var28 == 34) {
            var7 = 1;
         } else {
            var7 = 0;
         }

         var4 = var6;
         if (var7) {
            var28 = this.charAt(this.bp + var6);
            var4 = var6 + 1;
         }

         boolean var34;
         if (var28 == 45) {
            var34 = 1;
         } else {
            var34 = 0;
         }

         int var8 = var28;
         var28 = var4;
         if (var34) {
            var8 = this.charAt(this.bp + var4);
            var28 = var4 + 1;
         }

         if (var8 >= 48 && var8 <= 57) {
            long var11 = (long)(var8 - 48);
            var4 = var28;

            while (true) {
               var8 = this.bp;
               var28 = var4 + 1;
               var8 = this.charAt(var8 + var4);
               if (var8 < '0' || var8 > '9') {
                  var22 = false;
                  break;
               }

               long var13 = 10L * var11 + (long)(var8 - '0');
               if (var13 < var11) {
                  var22 = true;
                  break;
               }

               var11 = var13;
               var4 = var28;
            }

            int var9;
            if (var7) {
               if (var8 != '"') {
                  this.matchStat = -1;
                  return null;
               }

               var8 = this.bp;
               var7 = var28 + 1;
               var8 = this.charAt(var8 + var28);
               var28 = this.bp;
               int var10 = var1.length + var28 + 1;
               var9 = var28 + var7 - var10 - 2;
               var28 = var7;
               var7 = var10;
            } else {
               var9 = this.bp;
               var7 = var1.length + var9;
               var9 = var9 + var28 - var7 - 1;
            }

            BigInteger var15;
            if (var22 || var9 >= 20 && (!var34 || var9 >= 21)) {
               if (var9 > 65535) {
                  throw new JSONException("scanInteger overflow");
               }

               var15 = new BigInteger(this.subString(var7, var9), 10);
            } else {
               long var43 = var11;
               if (var34) {
                  var43 = -var11;
               }

               var15 = BigInteger.valueOf(var43);
            }

            if (var8 == ',') {
               var4 = this.bp + var28;
               this.bp = var4;
               this.ch = this.charAt(var4);
               this.matchStat = 3;
               this.token = 16;
               return var15;
            } else if (var8 == '}') {
               var34 = this.bp;
               var4 = var28 + 1;
               char var33 = this.charAt(var34 + var28);
               if (var33 == ',') {
                  this.token = 16;
                  var4 = this.bp + var4;
                  this.bp = var4;
                  this.ch = this.charAt(var4);
               } else if (var33 == ']') {
                  this.token = 15;
                  var4 = this.bp + var4;
                  this.bp = var4;
                  this.ch = this.charAt(var4);
               } else if (var33 == '}') {
                  this.token = 13;
                  var4 = this.bp + var4;
                  this.bp = var4;
                  this.ch = this.charAt(var4);
               } else {
                  if (var33 != 26) {
                     this.matchStat = -1;
                     return null;
                  }

                  this.token = 20;
                  this.bp += var4 - 1;
                  this.ch = 26;
               }

               this.matchStat = 4;
               return var15;
            } else {
               this.matchStat = -1;
               return null;
            }
         } else if (var8 == 110 && this.charAt(this.bp + var28) == 'u' && this.charAt(this.bp + var28 + 1) == 'l' && this.charAt(this.bp + var28 + 2) == 'l') {
            this.matchStat = 5;
            var34 = var28 + 3;
            var4 = this.bp;
            var28 = var34 + 1;
            char var3 = this.charAt(var4 + var34);
            char var2 = var3;
            var4 = var28;
            if (var7) {
               var2 = var3;
               var4 = var28;
               if (var3 == '"') {
                  var2 = this.charAt(this.bp + var28);
                  var4 = var28 + 1;
               }
            }

            while (var2 != ',') {
               if (var2 == '}') {
                  var4 = this.bp + var4;
                  this.bp = var4;
                  this.ch = this.charAt(var4);
                  this.matchStat = 5;
                  this.token = 13;
                  return null;
               }

               if (!isWhitespace(var2)) {
                  this.matchStat = -1;
                  return null;
               }

               var2 = this.charAt(this.bp + var4);
               var4++;
            }

            var4 = this.bp + var4;
            this.bp = var4;
            this.ch = this.charAt(var4);
            this.matchStat = 5;
            this.token = 16;
            return null;
         } else {
            this.matchStat = -1;
            return null;
         }
      }
   }

   public boolean scanFieldBoolean(char[] var1) {
      this.matchStat = 0;
      if (!this.charArrayCompare(var1)) {
         this.matchStat = -2;
         return false;
      } else {
         int var4 = var1.length;
         int var3 = this.bp;
         int var2 = var4 + 1;
         int var15 = this.charAt(var3 + var4);
         boolean var5;
         if (var15 == 116) {
            var4 = this.bp;
            var15 = var2 + 1;
            if (this.charAt(var4 + var2) != 'r') {
               this.matchStat = -1;
               return false;
            }

            var2 = this.bp;
            var4 = var15 + 1;
            if (this.charAt(var2 + var15) != 'u') {
               this.matchStat = -1;
               return false;
            }

            var15 = this.bp;
            var2 = var4 + 1;
            if (this.charAt(var15 + var4) != 'e') {
               this.matchStat = -1;
               return false;
            }

            var5 = true;
         } else {
            if (var15 != 102) {
               this.matchStat = -1;
               return false;
            }

            var4 = this.bp;
            var15 = var2 + 1;
            if (this.charAt(var4 + var2) != 'a') {
               this.matchStat = -1;
               return false;
            }

            var4 = this.bp;
            var2 = var15 + 1;
            if (this.charAt(var4 + var15) != 'l') {
               this.matchStat = -1;
               return false;
            }

            var4 = this.bp;
            var15 = var2 + 1;
            if (this.charAt(var4 + var2) != 's') {
               this.matchStat = -1;
               return false;
            }

            if (this.charAt(this.bp + var15) != 'e') {
               this.matchStat = -1;
               return false;
            }

            var2 = var15 + 1;
            var5 = false;
         }

         var4 = this.bp;
         var15 = var2 + 1;
         int var9 = this.charAt(var4 + var2);
         if (var9 == 44) {
            var9 = this.bp + var15;
            this.bp = var9;
            this.ch = this.charAt(var9);
            this.matchStat = 3;
            this.token = 16;
            return var5;
         } else if (var9 == 125) {
            var4 = this.bp;
            var9 = var15 + 1;
            char var21 = this.charAt(var4 + var15);
            if (var21 == ',') {
               this.token = 16;
               var9 = this.bp + var9;
               this.bp = var9;
               this.ch = this.charAt(var9);
            } else if (var21 == ']') {
               this.token = 15;
               var9 = this.bp + var9;
               this.bp = var9;
               this.ch = this.charAt(var9);
            } else if (var21 == '}') {
               this.token = 13;
               var9 = this.bp + var9;
               this.bp = var9;
               this.ch = this.charAt(var9);
            } else {
               if (var21 != 26) {
                  this.matchStat = -1;
                  return false;
               }

               this.token = 20;
               this.bp += var9 - 1;
               this.ch = 26;
            }

            this.matchStat = 4;
            return var5;
         } else {
            this.matchStat = -1;
            return false;
         }
      }
   }

   public Date scanFieldDate(char[] var1) {
      int var4 = 0;
      this.matchStat = 0;
      if (!this.charArrayCompare(var1)) {
         this.matchStat = -2;
         return null;
      } else {
         int var3 = var1.length;
         int var2 = this.bp;
         int var5 = var3 + 1;
         char var6 = this.charAt(var2 + var3);
         Date var15;
         char var28;
         if (var6 == '"') {
            var28 = this.indexOf('"', this.bp + var1.length + 1);
            if (var28 == -1) {
               throw new JSONException("unclosed str");
            }

            var2 = this.bp + var1.length + 1;
            String var12 = this.subString(var2, var28 - var2);
            var2 = var28;
            String var11 = var12;
            if (var12.indexOf(92) != -1) {
               var2 = var28;

               while (true) {
                  var4 = var2 - 1;

                  for (var28 = 0; var4 >= 0 && this.charAt(var4) == '\\'; var4--) {
                     var28++;
                  }

                  if (var28 % 2 == 0) {
                     var28 = this.bp;
                     var4 = var2 - (var1.length + var28 + 1);
                     var11 = readString(this.sub_chars(var28 + var1.length + 1, var4), var4);
                     break;
                  }

                  var2 = this.indexOf('"', var2 + 1);
               }
            }

            var28 = this.bp;
            var4 = var5 + var2 - (var1.length + var28 + 1) + 1;
            var2 = var4 + 1;
            var28 = this.charAt(var28 + var4);
            JSONScanner var36 = new JSONScanner(var11);

            try {
               if (!var36.scanISO8601DateIfMatch(false)) {
                  this.matchStat = -1;
                  return null;
               }

               var15 = var36.getCalendar().getTime();
            } finally {
               var36.close();
            }
         } else {
            if (var6 != '-' && (var6 < '0' || var6 > '9')) {
               this.matchStat = -1;
               return null;
            }

            var28 = var6;
            var2 = var5;
            if (var6 == '-') {
               var28 = this.charAt(this.bp + var5);
               var2 = var5 + 1;
               var4 = 1;
            }

            long var7;
            if (var28 >= 48 && var28 <= 57) {
               var7 = (long)(var28 - 48);
               var28 = var2;

               while (true) {
                  var5 = this.bp;
                  var2 = var28 + 1;
                  var28 = this.charAt(var5 + var28);
                  if (var28 < 48 || var28 > 57) {
                     break;
                  }

                  var7 = var7 * 10L + (long)(var28 - 48);
                  var28 = var2;
               }
            } else {
               var7 = 0L;
            }

            if (var7 < 0L) {
               this.matchStat = -1;
               return null;
            }

            long var9 = var7;
            if (var4) {
               var9 = -var7;
            }

            var15 = new Date(var9);
         }

         if (var28 == 44) {
            var2 = this.bp + var2;
            this.bp = var2;
            this.ch = this.charAt(var2);
            this.matchStat = 3;
            return var15;
         } else if (var28 == 125) {
            var4 = this.bp;
            var28 = var2 + 1;
            int var19 = this.charAt(var4 + var2);
            if (var19 == 44) {
               this.token = 16;
               var19 = this.bp + var28;
               this.bp = var19;
               this.ch = this.charAt(var19);
            } else if (var19 == 93) {
               this.token = 15;
               var19 = this.bp + var28;
               this.bp = var19;
               this.ch = this.charAt(var19);
            } else if (var19 == 125) {
               this.token = 13;
               var19 = this.bp + var28;
               this.bp = var19;
               this.ch = this.charAt(var19);
            } else {
               if (var19 != 26) {
                  this.matchStat = -1;
                  return null;
               }

               this.token = 20;
               this.bp += var28 - 1;
               this.ch = 26;
            }

            this.matchStat = 4;
            return var15;
         } else {
            this.matchStat = -1;
            return null;
         }
      }
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   public BigDecimal scanFieldDecimal(char[] var1) {
      this.matchStat = 0;
      if (!this.charArrayCompare(var1)) {
         this.matchStat = -2;
         return null;
      } else {
         int var5 = var1.length;
         int var4 = this.bp;
         int var7 = var5 + 1;
         int var6 = this.charAt(var4 + var5);
         boolean var12;
         if (var6 == 34) {
            var12 = 1;
         } else {
            var12 = 0;
         }

         var5 = var7;
         if (var12) {
            var6 = this.charAt(this.bp + var7);
            var5 = var7 + 1;
         }

         boolean var46;
         if (var6 == 45) {
            var46 = 1;
         } else {
            var46 = 0;
         }

         char var8 = (char)var6;
         var6 = var5;
         if (var46) {
            var8 = this.charAt(this.bp + var5);
            var6 = var5 + 1;
         }

         if (var8 >= '0' && var8 <= '9') {
            while (true) {
               var5 = this.bp;
               var46 = var6 + 1;
               int var38 = this.charAt(var5 + var6);
               if (var38 < 48 || var38 > 57) {
                  boolean var52;
                  if (var38 == 46) {
                     var52 = '\u0001';
                  } else {
                     var52 = '\u0000';
                  }

                  var5 = var46;
                  if (var52) {
                     var38 = this.bp;
                     var5 = var46 + 1;
                     int var40 = this.charAt(var38 + var46);
                     if (var40 < 48 || var40 > 57) {
                        this.matchStat = -1;
                        return null;
                     }

                     while (true) {
                        var40 = this.bp;
                        var46 = var5 + 1;
                        var52 = this.charAt(var40 + var5);
                        var38 = var52;
                        var5 = var46;
                        if (var52 < '0') {
                           break;
                        }

                        var38 = var52;
                        var5 = var46;
                        if (var52 > '9') {
                           break;
                        }

                        var5 = var46;
                     }
                  }

                  boolean var54;
                  if (var38 != 101 && var38 != 69) {
                     var54 = 0;
                  } else {
                     var54 = 1;
                  }

                  char var9 = (char)var12;
                  var46 = var5;
                  if (var54) {
                     var38 = this.bp;
                     var54 = var5 + 1;
                     var9 = this.charAt(var38 + var5);
                     char var56;
                     if (var9 != '+' && var9 != '-') {
                        var56 = var9;
                        var12 = var12;
                        var5 = var54;
                     } else {
                        char var44 = this.charAt(this.bp + var54);
                        var5 = var54 + 1;
                        var56 = var44;
                     }

                     while (true) {
                        var38 = var56;
                        var9 = (char)var12;
                        var46 = var5;
                        if (var56 < '0') {
                           break;
                        }

                        var38 = var56;
                        var9 = (char)var12;
                        var46 = var5;
                        if (var56 > '9') {
                           break;
                        }

                        var46 = this.bp;
                        var38 = var5 + 1;
                        char var29 = this.charAt(var46 + var5);
                        var56 = var29;
                        var12 = var12;
                        var5 = var38;
                     }
                  }

                  if (var9) {
                     if (var38 != 34) {
                        this.matchStat = -1;
                        return null;
                     }

                     var5 = this.bp;
                     var12 = var46 + 1;
                     var38 = this.charAt(var5 + var46);
                     var5 = this.bp;
                     var54 = var1.length + var5 + 1;
                     var5 = var5 + var12 - var54 - 2;
                     var46 = var12;
                     var12 = var54;
                  } else {
                     var5 = this.bp;
                     var12 = var1.length + var5;
                     var5 = var5 + var46 - var12 - 1;
                  }

                  if (var5 <= 65535) {
                     var1 = this.sub_chars(var12, var5);
                     BigDecimal var11 = new BigDecimal(var1, 0, var1.length, MathContext.UNLIMITED);
                     if (var38 == 44) {
                        var12 = this.bp + var46;
                        this.bp = var12;
                        this.ch = this.charAt(var12);
                        this.matchStat = 3;
                        this.token = 16;
                        return var11;
                     }

                     if (var38 == 125) {
                        var5 = this.bp;
                        var12 = var46 + 1;
                        char var35 = this.charAt(var5 + var46);
                        if (var35 == ',') {
                           this.token = 16;
                           var12 = this.bp + var12;
                           this.bp = var12;
                           this.ch = this.charAt(var12);
                        } else if (var35 == ']') {
                           this.token = 15;
                           var12 = this.bp + var12;
                           this.bp = var12;
                           this.ch = this.charAt(var12);
                        } else if (var35 == '}') {
                           this.token = 13;
                           var12 = this.bp + var12;
                           this.bp = var12;
                           this.ch = this.charAt(var12);
                        } else {
                           if (var35 != 26) {
                              this.matchStat = -1;
                              return null;
                           }

                           this.token = 20;
                           this.bp += var12 - 1;
                           this.ch = 26;
                        }

                        this.matchStat = 4;
                        return var11;
                     }

                     this.matchStat = -1;
                     return null;
                  }

                  throw new JSONException("scan decimal overflow");
               }

               var6 = var46;
            }
         } else if (var8 == 'n' && this.charAt(this.bp + var6) == 'u' && this.charAt(this.bp + var6 + 1) == 'l' && this.charAt(this.bp + var6 + 2) == 'l') {
            this.matchStat = 5;
            var5 = var6 + 3;
            var46 = this.bp;
            var6 = var5 + 1;
            char var3 = this.charAt(var46 + var5);
            char var2 = var3;
            var5 = var6;
            if (var12) {
               var2 = var3;
               var5 = var6;
               if (var3 == '"') {
                  var2 = this.charAt(this.bp + var6);
                  var5 = var6 + 1;
               }
            }

            while (var2 != ',') {
               if (var2 == '}') {
                  var12 = this.bp + var5;
                  this.bp = var12;
                  this.ch = this.charAt(var12);
                  this.matchStat = 5;
                  this.token = 13;
                  return null;
               }

               if (!isWhitespace(var2)) {
                  this.matchStat = -1;
                  return null;
               }

               var2 = this.charAt(this.bp + var5);
               var5++;
            }

            var12 = this.bp + var5;
            this.bp = var12;
            this.ch = this.charAt(var12);
            this.matchStat = 5;
            this.token = 16;
            return null;
         } else {
            this.matchStat = -1;
            return null;
         }
      }
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   public final double scanFieldDouble(char[] var1) {
      this.matchStat = 0;
      if (!this.charArrayCompare(var1)) {
         this.matchStat = -2;
         return 0.0;
      } else {
         int var9 = var1.length;
         int var10 = this.bp;
         int var8 = var9 + 1;
         int var50 = this.charAt(var10 + var9);
         boolean var14;
         if (var50 == 34) {
            var14 = true;
         } else {
            var14 = false;
         }

         var9 = var8;
         if (var14) {
            var50 = this.charAt(this.bp + var8);
            var9 = var8 + 1;
         }

         boolean var25;
         if (var50 == 45) {
            var25 = 1;
         } else {
            var25 = 0;
         }

         int var11 = var50;
         var50 = var9;
         if (var25) {
            var11 = this.charAt(this.bp + var9);
            var50 = var9 + 1;
         }

         if (var11 >= 48 && var11 <= 57) {
            long var17 = (long)(var11 - 48);

            while (true) {
               var9 = this.bp;
               int var12 = var50 + 1;
               var11 = this.charAt(var9 + var50);
               if (var11 < '0' || var11 > '9') {
                  long var23 = 1L;
                  boolean var42;
                  if (var11 == '.') {
                     var42 = 1;
                  } else {
                     var42 = 0;
                  }

                  if (var42) {
                     var42 = this.bp;
                     var50 = var12 + 1;
                     int var44 = this.charAt(var42 + var12);
                     if (var44 < 48 || var44 > 57) {
                        this.matchStat = -1;
                        return 0.0;
                     }

                     long var21 = var17 * 10L + (long)(var44 - 48);
                     long var19 = 10L;

                     while (true) {
                        var11 = this.bp;
                        var44 = var50 + 1;
                        char var54 = this.charAt(var11 + var50);
                        var17 = var21;
                        var11 = var54;
                        var12 = var44;
                        var23 = var19;
                        if (var54 < '0') {
                           break;
                        }

                        var17 = var21;
                        var11 = var54;
                        var12 = var44;
                        var23 = var19;
                        if (var54 > '9') {
                           break;
                        }

                        var21 = var21 * 10L + (long)(var54 - '0');
                        var19 *= 10L;
                        var50 = var44;
                     }
                  }

                  boolean var46;
                  if (var11 != 'e' && var11 != 'E') {
                     var46 = 0;
                  } else {
                     var46 = 1;
                  }

                  long var69 = var17;
                  boolean var15 = (boolean)var25;
                  char var16 = (char)var46;
                  var50 = var12;
                  if (var46) {
                     var50 = this.bp;
                     int var13 = var12 + 1;
                     var16 = this.charAt(var50 + var12);
                     char var67;
                     if (var16 != '+' && var16 != '-') {
                        var17 = var17;
                        var67 = var16;
                        var25 = var25;
                        var46 = var46;
                        var12 = var13;
                     } else {
                        char var57 = this.charAt(this.bp + var13);
                        var12 = var13 + 1;
                        var67 = var57;
                     }

                     while (true) {
                        var69 = var17;
                        var11 = var67;
                        var15 = (boolean)var25;
                        var16 = (char)var46;
                        var50 = var12;
                        if (var67 < '0') {
                           break;
                        }

                        var69 = var17;
                        var11 = var67;
                        var15 = (boolean)var25;
                        var16 = (char)var46;
                        var50 = var12;
                        if (var67 > '9') {
                           break;
                        }

                        var50 = this.bp;
                        var11 = var12 + 1;
                        char var59 = this.charAt(var50 + var12);
                        var17 = var17;
                        var67 = var59;
                        var25 = var25;
                        var46 = var46;
                        var12 = var11;
                     }
                  }

                  if (var14) {
                     if (var11 != '"') {
                        this.matchStat = -1;
                        return 0.0;
                     }

                     var25 = this.bp;
                     var11 = var50 + 1;
                     char var66 = this.charAt(var25 + var50);
                     var25 = this.bp;
                     var46 = var1.length + var25 + 1;
                     var25 = var25 + var11 - var46 - 2;
                     var50 = var11;
                     var11 = var66;
                  } else {
                     var25 = this.bp;
                     var46 = var1.length + var25;
                     var25 = var25 + var50 - var46 - 1;
                  }

                  double var4;
                  if (!var16 && var25 < 17) {
                     double var6 = (double)var69 / (double)var23;
                     var4 = var6;
                     if (var15) {
                        var4 = -var6;
                     }
                  } else {
                     var4 = Double.parseDouble(this.subString(var46, var25));
                  }

                  if (var11 == ',') {
                     var25 = this.bp + var50;
                     this.bp = var25;
                     this.ch = this.charAt(var25);
                     this.matchStat = 3;
                     this.token = 16;
                     return var4;
                  }

                  if (var11 == '}') {
                     var46 = this.bp;
                     var25 = var50 + 1;
                     char var49 = this.charAt(var46 + var50);
                     if (var49 == ',') {
                        this.token = 16;
                        var25 = this.bp + var25;
                        this.bp = var25;
                        this.ch = this.charAt(var25);
                     } else if (var49 == ']') {
                        this.token = 15;
                        var25 = this.bp + var25;
                        this.bp = var25;
                        this.ch = this.charAt(var25);
                     } else if (var49 == '}') {
                        this.token = 13;
                        var25 = this.bp + var25;
                        this.bp = var25;
                        this.ch = this.charAt(var25);
                     } else {
                        if (var49 != 26) {
                           this.matchStat = -1;
                           return 0.0;
                        }

                        this.token = 20;
                        this.bp += var25 - 1;
                        this.ch = 26;
                     }

                     this.matchStat = 4;
                     return var4;
                  }

                  this.matchStat = -1;
                  return 0.0;
               }

               var17 = var17 * 10L + (long)(var11 - '0');
               var50 = var12;
            }
         } else if (var11 == 110 && this.charAt(this.bp + var50) == 'u' && this.charAt(this.bp + var50 + 1) == 'l' && this.charAt(this.bp + var50 + 2) == 'l') {
            this.matchStat = 5;
            var50 += 3;
            var25 = this.bp;
            var9 = var50 + 1;
            char var3 = this.charAt(var25 + var50);
            char var2 = var3;
            var25 = var9;
            if (var14) {
               var2 = var3;
               var25 = var9;
               if (var3 == '"') {
                  var2 = this.charAt(this.bp + var9);
                  var25 = var9 + 1;
               }
            }

            while (var2 != ',') {
               if (var2 == '}') {
                  var25 = this.bp + var25;
                  this.bp = var25;
                  this.ch = this.charAt(var25);
                  this.matchStat = 5;
                  this.token = 13;
                  return 0.0;
               }

               if (!isWhitespace(var2)) {
                  this.matchStat = -1;
                  return 0.0;
               }

               var2 = this.charAt(this.bp + var25);
               var25++;
            }

            var25 = this.bp + var25;
            this.bp = var25;
            this.ch = this.charAt(var25);
            this.matchStat = 5;
            this.token = 16;
            return 0.0;
         } else {
            this.matchStat = -1;
            return 0.0;
         }
      }
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   public final float scanFieldFloat(char[] var1) {
      this.matchStat = 0;
      if (!this.charArrayCompare(var1)) {
         this.matchStat = -2;
         return 0.0F;
      } else {
         int var8 = var1.length;
         int var7 = this.bp;
         int var6 = var8 + 1;
         int var49 = this.charAt(var7 + var8);
         boolean var12;
         if (var49 == 34) {
            var12 = true;
         } else {
            var12 = false;
         }

         var7 = var6;
         if (var12) {
            var49 = this.charAt(this.bp + var6);
            var7 = var6 + 1;
         }

         boolean var23;
         if (var49 == 45) {
            var23 = 1;
         } else {
            var23 = 0;
         }

         int var9 = var49;
         var49 = var7;
         if (var23) {
            var9 = this.charAt(this.bp + var7);
            var49 = var7 + 1;
         }

         if (var9 >= 48 && var9 <= 57) {
            long var15 = (long)(var9 - 48);

            while (true) {
               var7 = this.bp;
               int var10 = var49 + 1;
               int var52 = this.charAt(var7 + var49);
               if (var52 < 48 || var52 > 57) {
                  boolean var40;
                  if (var52 == 46) {
                     var40 = 1;
                  } else {
                     var40 = 0;
                  }

                  long var17;
                  if (var40) {
                     var40 = this.bp;
                     var52 = var10 + 1;
                     int var42 = this.charAt(var40 + var10);
                     if (var42 < 48 || var42 > 57) {
                        this.matchStat = -1;
                        return 0.0F;
                     }

                     long var21 = var15 * 10L + (long)(var42 - 48);
                     long var19 = 10L;

                     while (true) {
                        var9 = this.bp;
                        var42 = var52 + 1;
                        char var57 = this.charAt(var9 + var52);
                        var52 = var57;
                        var17 = var19;
                        var15 = var21;
                        var10 = var42;
                        if (var57 < '0') {
                           break;
                        }

                        var52 = var57;
                        var17 = var19;
                        var15 = var21;
                        var10 = var42;
                        if (var57 > '9') {
                           break;
                        }

                        var21 = var21 * 10L + (long)(var57 - '0');
                        var19 *= 10L;
                        var52 = var42;
                     }
                  } else {
                     var17 = 1L;
                  }

                  boolean var44;
                  if (var52 != 101 && var52 != 69) {
                     var44 = 0;
                  } else {
                     var44 = 1;
                  }

                  long var65 = var17;
                  boolean var13 = (boolean)var23;
                  long var66 = var15;
                  boolean var14 = (boolean)var44;
                  var9 = var10;
                  if (var44) {
                     var9 = this.bp;
                     var52 = var10 + 1;
                     char var11 = this.charAt(var9 + var10);
                     if (var11 != '+' && var11 != '-') {
                        var10 = var52;
                     } else {
                        var10 = this.bp;
                        var9 = var52 + 1;
                        var11 = this.charAt(var10 + var52);
                        var10 = var9;
                     }

                     while (true) {
                        var52 = var11;
                        var65 = var17;
                        var13 = (boolean)var23;
                        var66 = var15;
                        var14 = (boolean)var44;
                        var9 = var10;
                        if (var11 < '0') {
                           break;
                        }

                        var52 = var11;
                        var65 = var17;
                        var13 = (boolean)var23;
                        var66 = var15;
                        var14 = (boolean)var44;
                        var9 = var10;
                        if (var11 > '9') {
                           break;
                        }

                        var9 = this.bp;
                        var52 = var10 + 1;
                        var11 = this.charAt(var9 + var10);
                        var10 = var52;
                     }
                  }

                  if (var12) {
                     if (var52 != 34) {
                        this.matchStat = -1;
                        return 0.0F;
                     }

                     var23 = this.bp;
                     var44 = var9 + 1;
                     var52 = this.charAt(var23 + var9);
                     var23 = this.bp;
                     var10 = var1.length + var23 + 1;
                     var23 = var23 + var44 - var10 - 2;
                     var9 = var44;
                     var44 = var10;
                  } else {
                     var23 = this.bp;
                     var44 = var1.length + var23;
                     var23 = var23 + var9 - var44 - 1;
                  }

                  float var4;
                  if (!var14 && var23 < 17) {
                     float var5 = (float)((double)var66 / (double)var65);
                     var4 = var5;
                     if (var13) {
                        var4 = -var5;
                     }
                  } else {
                     var4 = Float.parseFloat(this.subString(var44, var23));
                  }

                  if (var52 == 44) {
                     var23 = this.bp + var9;
                     this.bp = var23;
                     this.ch = this.charAt(var23);
                     this.matchStat = 3;
                     this.token = 16;
                     return var4;
                  }

                  if (var52 == 125) {
                     var44 = this.bp;
                     var23 = var9 + 1;
                     char var48 = this.charAt(var44 + var9);
                     if (var48 == ',') {
                        this.token = 16;
                        var23 = this.bp + var23;
                        this.bp = var23;
                        this.ch = this.charAt(var23);
                     } else if (var48 == ']') {
                        this.token = 15;
                        var23 = this.bp + var23;
                        this.bp = var23;
                        this.ch = this.charAt(var23);
                     } else if (var48 == '}') {
                        this.token = 13;
                        var23 = this.bp + var23;
                        this.bp = var23;
                        this.ch = this.charAt(var23);
                     } else {
                        if (var48 != 26) {
                           this.matchStat = -1;
                           return 0.0F;
                        }

                        this.bp += var23 - 1;
                        this.token = 20;
                        this.ch = 26;
                     }

                     this.matchStat = 4;
                     return var4;
                  }

                  this.matchStat = -1;
                  return 0.0F;
               }

               var15 = var15 * 10L + (long)(var52 - 48);
               var49 = var10;
            }
         } else if (var9 == 110 && this.charAt(this.bp + var49) == 'u' && this.charAt(this.bp + var49 + 1) == 'l' && this.charAt(this.bp + var49 + 2) == 'l') {
            this.matchStat = 5;
            var49 += 3;
            var23 = this.bp;
            var7 = var49 + 1;
            char var3 = this.charAt(var23 + var49);
            char var2 = var3;
            var23 = var7;
            if (var12) {
               var2 = var3;
               var23 = var7;
               if (var3 == '"') {
                  var2 = this.charAt(this.bp + var7);
                  var23 = var7 + 1;
               }
            }

            while (var2 != ',') {
               if (var2 == '}') {
                  var23 = this.bp + var23;
                  this.bp = var23;
                  this.ch = this.charAt(var23);
                  this.matchStat = 5;
                  this.token = 13;
                  return 0.0F;
               }

               if (!isWhitespace(var2)) {
                  this.matchStat = -1;
                  return 0.0F;
               }

               var2 = this.charAt(this.bp + var23);
               var23++;
            }

            var23 = this.bp + var23;
            this.bp = var23;
            this.ch = this.charAt(var23);
            this.matchStat = 5;
            this.token = 16;
            return 0.0F;
         } else {
            this.matchStat = -1;
            return 0.0F;
         }
      }
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   public final float[] scanFieldFloatArray(char[] var1) {
      this.matchStat = 0;
      boolean var19 = this.charArrayCompare(var1);
      if (!var19) {
         this.matchStat = -2;
         return null;
      } else {
         int var6 = var1.length;
         int var5 = this.bp;
         int var4 = var6 + 1;
         if (this.charAt(var5 + var6) != '[') {
            this.matchStat = -2;
            return null;
         } else {
            var5 = this.bp;
            var6 = var4 + 1;
            int var7 = this.charAt(var5 + var4);
            float[] var21 = new float[16];
            var4 = 0;

            label159:
            while (true) {
               int var9 = this.bp;
               int var18 = var9 + var6 - 1;
               boolean var26;
               if (var7 == 45) {
                  var26 = 1;
               } else {
                  var26 = 0;
               }

               int var8 = var7;
               var7 = var6;
               if (var26) {
                  var8 = this.charAt(var9 + var6);
                  var7 = var6 + 1;
               }

               if (var8 >= 48 && var8 <= 57) {
                  var8 -= 48;
                  var6 = var7;
                  var7 = var8;

                  while (true) {
                     var8 = this.bp;
                     int var10 = var6 + 1;
                     int var11 = this.charAt(var8 + var6);
                     if (var11 < 48 || var11 > 57) {
                        boolean var31;
                        if (var11 == 46) {
                           var31 = 1;
                        } else {
                           var31 = 0;
                        }

                        if (var31) {
                           var31 = this.bp;
                           var8 = var10 + 1;
                           char var33 = this.charAt(var31 + var10);
                           if (var33 < '0' || var33 > '9') {
                              this.matchStat = -1;
                              return null;
                           }

                           var7 = var7 * 10 + (var33 - '0');
                           var31 = (byte)10;

                           while (true) {
                              var9 = this.bp;
                              var10 = var8 + 1;
                              var11 = this.charAt(var9 + var8);
                              if (var11 < 48 || var11 > 57) {
                                 break;
                              }

                              var7 = var7 * 10 + (var11 - 48);
                              var31 *= 10;
                              var8 = var10;
                           }
                        } else {
                           var31 = (byte)1;
                        }

                        boolean var43;
                        if (var11 != 101 && var11 != 69) {
                           var43 = false;
                        } else {
                           var43 = true;
                        }

                        byte var14 = var31;
                        int var15 = var7;
                        float[] var20 = var21;
                        int var13 = var4;
                        boolean var16 = (boolean)var26;
                        boolean var17 = var43;
                        var9 = var10;
                        if (var43) {
                           var9 = this.bp;
                           var11 = var10 + 1;
                           char var12 = this.charAt(var9 + var10);
                           if (var12 != '+' && var12 != '-') {
                              var10 = var11;
                           } else {
                              var10 = this.bp;
                              var9 = var11 + 1;
                              var12 = this.charAt(var10 + var11);
                              var10 = var9;
                           }

                           while (true) {
                              var14 = var31;
                              var15 = var7;
                              var11 = var12;
                              var20 = var21;
                              var13 = var4;
                              var16 = (boolean)var26;
                              var17 = var43;
                              var9 = var10;
                              if (var12 < '0') {
                                 break;
                              }

                              var14 = var31;
                              var15 = var7;
                              var11 = var12;
                              var20 = var21;
                              var13 = var4;
                              var16 = (boolean)var26;
                              var17 = var43;
                              var9 = var10;
                              if (var12 > '9') {
                                 break;
                              }

                              var11 = this.bp;
                              var9 = var10 + 1;
                              var12 = this.charAt(var11 + var10);
                              var10 = var9;
                           }
                        }

                        var4 = this.bp + var9 - var18 - 1;
                        float var2;
                        if (!var17 && var4 < 10) {
                           float var3 = (float)var15 / (float)var14;
                           var2 = var3;
                           if (var16) {
                              var2 = -var3;
                           }
                        } else {
                           var2 = Float.parseFloat(this.subString(var18, var4));
                        }

                        var21 = var20;
                        if (var13 >= var20.length) {
                           var21 = new float[var20.length * 3 / 2];
                           System.arraycopy(var20, 0, var21, 0, var13);
                        }

                        var4 = var13 + 1;
                        var21[var13] = var2;
                        if (var11 == 44) {
                           var7 = this.charAt(this.bp + var9);
                           var6 = var9 + 1;
                        } else {
                           if (var11 == 93) {
                              var31 = this.bp;
                              var26 = var9 + 1;
                              int var36 = this.charAt(var31 + var9);
                              var20 = var21;
                              if (var4 != var21.length) {
                                 var20 = new float[var4];
                                 System.arraycopy(var21, 0, var20, 0, var4);
                              }

                              if (var36 == 44) {
                                 this.bp += var26 - 1;
                                 this.next();
                                 this.matchStat = 3;
                                 this.token = 16;
                                 return var20;
                              }

                              if (var36 == 125) {
                                 var36 = this.bp;
                                 var4 = var26 + 1;
                                 char var28 = this.charAt(var36 + var26);
                                 if (var28 == ',') {
                                    this.token = 16;
                                    this.bp += var4 - 1;
                                    this.next();
                                 } else if (var28 == ']') {
                                    this.token = 15;
                                    this.bp += var4 - 1;
                                    this.next();
                                 } else if (var28 == '}') {
                                    this.token = 13;
                                    this.bp += var4 - 1;
                                    this.next();
                                 } else {
                                    if (var28 != 26) {
                                       this.matchStat = -1;
                                       return null;
                                    }

                                    this.bp += var4 - 1;
                                    this.token = 20;
                                    this.ch = 26;
                                 }

                                 this.matchStat = 4;
                                 return var20;
                              }

                              this.matchStat = -1;
                              return null;
                           }

                           var7 = var11;
                           var6 = var9;
                        }
                        continue label159;
                     }

                     var7 = var7 * 10 + (var11 - 48);
                     var6 = var10;
                  }
               }

               this.matchStat = -1;
               return null;
            }
         }
      }
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   public final float[][] scanFieldFloatArray2(char[] var1) {
      this.matchStat = 0;
      if (!this.charArrayCompare(var1)) {
         this.matchStat = -2;
         return (float[][])null;
      } else {
         int var6 = var1.length;
         int var4 = this.bp;
         int var5 = var6 + 1;
         if (this.charAt(var4 + var6) != '[') {
            this.matchStat = -2;
            return (float[][])null;
         } else {
            var6 = this.bp;
            var4 = var5 + 1;
            int var32 = this.charAt(var6 + var5);
            float[][] var24 = new float[16][];
            int var9 = 0;

            while (true) {
               label200: {
                  int var7 = var32;
                  var6 = var4;
                  float[][] var21 = var24;
                  int var8 = var9;
                  if (var32 == 91) {
                     var32 = this.bp;
                     var6 = var4 + 1;
                     var7 = this.charAt(var32 + var4);
                     float[] var22 = new float[16];
                     var4 = 0;
                     var21 = var24;
                     float[] var25 = var22;

                     label179:
                     while (true) {
                        int var10 = this.bp;
                        int var20 = var10 + var6 - 1;
                        boolean var34;
                        if (var7 == '-') {
                           var34 = 1;
                        } else {
                           var34 = 0;
                        }

                        int var53 = var7;
                        var7 = var6;
                        if (var34) {
                           var53 = this.charAt(var10 + var6);
                           var7 = var6 + 1;
                        }

                        if (var53 < 48 || var53 > 57) {
                           this.matchStat = -1;
                           return (float[][])null;
                        }

                        var6 = var53 - 48;

                        while (true) {
                           var53 = this.bp;
                           int var12 = var7 + 1;
                           int var11 = this.charAt(var53 + var7);
                           if (var11 < 48 || var11 > 57) {
                              byte var44;
                              if (var11 == 46) {
                                 var7 = this.bp;
                                 var53 = var12 + 1;
                                 char var49 = this.charAt(var7 + var12);
                                 if (var49 < '0' || var49 > '9') {
                                    this.matchStat = -1;
                                    return (float[][])null;
                                 }

                                 var44 = var6 * 10 + (var49 - '0');
                                 byte var50 = 10;

                                 while (true) {
                                    var10 = this.bp;
                                    var12 = var53 + 1;
                                    var11 = this.charAt(var10 + var53);
                                    if (var11 < 48 || var11 > 57) {
                                       var44 = var50;
                                       var7 = var44;
                                       break;
                                    }

                                    var44 = var44 * 10 + (var11 - 48);
                                    var50 *= 10;
                                    var53 = var12;
                                 }
                              } else {
                                 byte var57 = 1;
                                 var7 = var6;
                                 var44 = var57;
                              }

                              boolean var58;
                              if (var11 != 101 && var11 != 69) {
                                 var58 = false;
                              } else {
                                 var58 = true;
                              }

                              byte var18 = (byte)var44;
                              float[] var23 = var25;
                              float[][] var70 = var21;
                              int var14 = var9;
                              int var16 = var7;
                              boolean var19 = var58;
                              int var15 = var4;
                              boolean var17 = (boolean)var34;
                              var10 = var12;
                              if (var58) {
                                 var10 = this.bp;
                                 var11 = var12 + 1;
                                 char var13 = this.charAt(var10 + var12);
                                 if (var13 != '+' && var13 != '-') {
                                    var12 = var11;
                                 } else {
                                    var12 = this.bp;
                                    var10 = var11 + 1;
                                    var13 = this.charAt(var12 + var11);
                                    var12 = var10;
                                 }

                                 while (true) {
                                    var11 = var13;
                                    var18 = (byte)var44;
                                    var23 = var25;
                                    var70 = var21;
                                    var14 = var9;
                                    var16 = var7;
                                    var19 = var58;
                                    var15 = var4;
                                    var17 = (boolean)var34;
                                    var10 = var12;
                                    if (var13 < '0') {
                                       break;
                                    }

                                    var11 = var13;
                                    var18 = (byte)var44;
                                    var23 = var25;
                                    var70 = var21;
                                    var14 = var9;
                                    var16 = var7;
                                    var19 = var58;
                                    var15 = var4;
                                    var17 = (boolean)var34;
                                    var10 = var12;
                                    if (var13 > '9') {
                                       break;
                                    }

                                    var11 = this.bp;
                                    var10 = var12 + 1;
                                    var13 = this.charAt(var11 + var12);
                                    var12 = var10;
                                 }
                              }

                              var4 = this.bp + var10 - var20 - 1;
                              float var2;
                              if (!var19 && var4 < 10) {
                                 float var3 = (float)var16 / (float)var18;
                                 var2 = var3;
                                 if (var17) {
                                    var2 = -var3;
                                 }
                              } else {
                                 var2 = Float.parseFloat(this.subString(var20, var4));
                              }

                              var25 = var23;
                              if (var15 >= var23.length) {
                                 var25 = new float[var23.length * 3 / 2];
                                 System.arraycopy(var23, 0, var25, 0, var15);
                              }

                              var4 = var15 + 1;
                              var25[var15] = var2;
                              if (var11 == 44) {
                                 var11 = this.charAt(this.bp + var10);
                                 var6 = var10 + 1;
                              } else {
                                 if (var11 == 93) {
                                    var34 = this.bp;
                                    var7 = var10 + 1;
                                    var32 = this.charAt(var34 + var10);
                                    float[] var69;
                                    if (var4 != var25.length) {
                                       var69 = new float[var4];
                                       System.arraycopy(var25, 0, var69, 0, var4);
                                    } else {
                                       var69 = var25;
                                    }

                                    var24 = var70;
                                    if (var14 >= var70.length) {
                                       var24 = new float[var70.length * 3 / 2][];
                                       System.arraycopy(var69, 0, var24, 0, var4);
                                    }

                                    var6 = var14 + 1;
                                    var24[var14] = var69;
                                    if (var32 == 44) {
                                       var32 = this.charAt(this.bp + var7);
                                       var4 = var7 + 1;
                                       break label200;
                                    }

                                    if (var32 != 93) {
                                       var4 = var7;
                                       break label200;
                                    }

                                    var34 = this.bp;
                                    var4 = var7 + 1;
                                    var7 = this.charAt(var34 + var7);
                                    var8 = var6;
                                    var6 = var4;
                                    var21 = var24;
                                    break label179;
                                 }

                                 var6 = var10;
                              }

                              var7 = (char)var11;
                              var21 = var70;
                              var9 = var14;
                              break;
                           }

                           var6 = var6 * 10 + (var11 - 48);
                           var7 = var12;
                        }
                     }
                  }

                  float[][] var26 = var21;
                  if (var8 != var21.length) {
                     var26 = new float[var8][];
                     System.arraycopy(var21, 0, var26, 0, var8);
                  }

                  if (var7 == 44) {
                     this.bp += var6 - 1;
                     this.next();
                     this.matchStat = 3;
                     this.token = 16;
                     return var26;
                  }

                  if (var7 == 125) {
                     var32 = this.bp;
                     var4 = var6 + 1;
                     char var38 = this.charAt(var32 + var6);
                     if (var38 == ',') {
                        this.token = 16;
                        this.bp += var4 - 1;
                        this.next();
                     } else if (var38 == ']') {
                        this.token = 15;
                        this.bp += var4 - 1;
                        this.next();
                     } else if (var38 == '}') {
                        this.token = 13;
                        this.bp += var4 - 1;
                        this.next();
                     } else {
                        if (var38 != 26) {
                           this.matchStat = -1;
                           return (float[][])null;
                        }

                        this.bp += var4 - 1;
                        this.token = 20;
                        this.ch = 26;
                     }

                     this.matchStat = 4;
                     return var26;
                  }

                  this.matchStat = -1;
                  return (float[][])null;
               }

               var9 = var6;
            }
         }
      }
   }

   public int scanFieldInt(char[] var1) {
      this.matchStat = 0;
      if (!this.charArrayCompare(var1)) {
         this.matchStat = -2;
         return 0;
      } else {
         int var3 = var1.length;
         int var2 = this.bp;
         int var5 = var3 + 1;
         int var4 = this.charAt(var2 + var3);
         boolean var9;
         if (var4 == 45) {
            var9 = true;
         } else {
            var9 = false;
         }

         var2 = var5;
         if (var9) {
            var4 = this.charAt(this.bp + var5);
            var2 = var5 + 1;
         }

         if (var4 >= 48 && var4 <= 57) {
            var5 = var4 - 48;
            var4 = var2;
            var2 = var5;

            while (true) {
               int var6 = this.bp;
               var5 = var4 + 1;
               int var11 = this.charAt(var6 + var4);
               if (var11 < 48 || var11 > 57) {
                  if (var11 == 46) {
                     this.matchStat = -1;
                     return 0;
                  } else if (var2 >= 0 && var5 <= var1.length + 14 || var2 == Integer.MIN_VALUE && var5 == 17 && var9) {
                     if (var11 == 44) {
                        var11 = this.bp + var5;
                        this.bp = var11;
                        this.ch = this.charAt(var11);
                        this.matchStat = 3;
                        this.token = 16;
                        var11 = var2;
                        if (var9) {
                           var11 = -var2;
                        }

                        return var11;
                     } else if (var11 == 125) {
                        var6 = this.bp;
                        var11 = var5 + 1;
                        char var21 = this.charAt(var6 + var5);
                        if (var21 == ',') {
                           this.token = 16;
                           var11 = this.bp + var11;
                           this.bp = var11;
                           this.ch = this.charAt(var11);
                        } else if (var21 == ']') {
                           this.token = 15;
                           var11 = this.bp + var11;
                           this.bp = var11;
                           this.ch = this.charAt(var11);
                        } else if (var21 == '}') {
                           this.token = 13;
                           var11 = this.bp + var11;
                           this.bp = var11;
                           this.ch = this.charAt(var11);
                        } else {
                           if (var21 != 26) {
                              this.matchStat = -1;
                              return 0;
                           }

                           this.token = 20;
                           this.bp += var11 - 1;
                           this.ch = 26;
                        }

                        this.matchStat = 4;
                        var11 = var2;
                        if (var9) {
                           var11 = -var2;
                        }

                        return var11;
                     } else {
                        this.matchStat = -1;
                        return 0;
                     }
                  } else {
                     this.matchStat = -1;
                     return 0;
                  }
               }

               var2 = var2 * 10 + (var11 - 48);
               var4 = var5;
            }
         } else {
            this.matchStat = -1;
            return 0;
         }
      }
   }

   public final int[] scanFieldIntArray(char[] var1) {
      this.matchStat = 0;
      if (!this.charArrayCompare(var1)) {
         this.matchStat = -2;
         return null;
      } else {
         int var4 = var1.length;
         int var2 = this.bp;
         int var3 = var4 + 1;
         if (this.charAt(var2 + var4) != '[') {
            this.matchStat = -2;
            return null;
         } else {
            var4 = this.bp;
            var2 = var3 + 1;
            int var15 = this.charAt(var4 + var3);
            int[] var10 = new int[16];
            int var27;
            if (var15 == 93) {
               var15 = this.bp;
               var4 = var2 + 1;
               var15 = this.charAt(var15 + var2);
               var27 = 0;
               var2 = var4;
            } else {
               var4 = 0;
               int[] var9 = var10;

               label83:
               while (true) {
                  boolean var6;
                  if (var15 == 45) {
                     var15 = this.charAt(this.bp + var2);
                     var2++;
                     var6 = true;
                  } else {
                     var6 = false;
                  }

                  if (var15 < 48 || var15 > 57) {
                     this.matchStat = -1;
                     return null;
                  }

                  var27 = var15 - 48;
                  var15 = var2;
                  var2 = var27;

                  while (true) {
                     var27 = this.bp;
                     int var7 = var15 + 1;
                     char var8 = this.charAt(var27 + var15);
                     if (var8 < '0' || var8 > '9') {
                        var10 = var9;
                        if (var4 >= var9.length) {
                           var10 = new int[var9.length * 3 / 2];
                           System.arraycopy(var9, 0, var10, 0, var4);
                        }

                        var27 = var4 + 1;
                        var15 = var2;
                        if (var6) {
                           var15 = -var2;
                        }

                        var10[var4] = var15;
                        if (var8 == ',') {
                           var15 = this.charAt(this.bp + var7);
                           var2 = var7 + 1;
                        } else {
                           var15 = var8;
                           var2 = var7;
                           if (var8 == ']') {
                              var15 = this.bp;
                              var2 = var7 + 1;
                              var15 = this.charAt(var15 + var7);
                              break label83;
                           }
                        }

                        var4 = var27;
                        var9 = var10;
                        break;
                     }

                     var2 = var2 * 10 + (var8 - '0');
                     var15 = var7;
                  }
               }
            }

            int[] var28 = var10;
            if (var27 != var10.length) {
               var28 = new int[var27];
               System.arraycopy(var10, 0, var28, 0, var27);
            }

            if (var15 == ',') {
               this.bp += var2 - 1;
               this.next();
               this.matchStat = 3;
               this.token = 16;
               return var28;
            } else if (var15 == '}') {
               var4 = this.bp;
               var15 = var2 + 1;
               char var14 = this.charAt(var4 + var2);
               if (var14 == ',') {
                  this.token = 16;
                  this.bp += var15 - 1;
                  this.next();
               } else if (var14 == ']') {
                  this.token = 15;
                  this.bp += var15 - 1;
                  this.next();
               } else if (var14 == '}') {
                  this.token = 13;
                  this.bp += var15 - 1;
                  this.next();
               } else {
                  if (var14 != 26) {
                     this.matchStat = -1;
                     return null;
                  }

                  this.bp += var15 - 1;
                  this.token = 20;
                  this.ch = 26;
               }

               this.matchStat = 4;
               return var28;
            } else {
               this.matchStat = -1;
               return null;
            }
         }
      }
   }

   public long scanFieldLong(char[] var1) {
      this.matchStat = 0;
      if (!this.charArrayCompare(var1)) {
         this.matchStat = -2;
         return 0L;
      } else {
         int var3 = var1.length;
         int var4 = this.bp;
         int var2 = var3 + 1;
         int var17 = this.charAt(var4 + var3);
         boolean var16;
         if (var17 == 45) {
            var17 = this.charAt(this.bp + var2);
            var2++;
            var16 = true;
         } else {
            var16 = false;
         }

         if (var17 >= 48 && var17 <= 57) {
            long var6 = (long)(var17 - 48);

            while (true) {
               int var5 = this.bp;
               var17 = var2 + 1;
               int var20 = this.charAt(var5 + var2);
               if (var20 < 48 || var20 > 57) {
                  if (var20 == 46) {
                     this.matchStat = -1;
                     return 0L;
                  } else {
                     boolean var10;
                     if (var17 - var1.length >= 21 || var6 < 0L && (var6 != Long.MIN_VALUE || !var16)) {
                        var10 = 0;
                     } else {
                        var10 = 1;
                     }

                     if (!var10) {
                        this.matchStat = -1;
                        return 0L;
                     } else if (var20 == 44) {
                        var10 = this.bp + var17;
                        this.bp = var10;
                        this.ch = this.charAt(var10);
                        this.matchStat = 3;
                        this.token = 16;
                        long var22 = var6;
                        if (var16) {
                           var22 = -var6;
                        }

                        return var22;
                     } else if (var20 == 125) {
                        var20 = this.bp;
                        var10 = var17 + 1;
                        char var19 = this.charAt(var20 + var17);
                        if (var19 == ',') {
                           this.token = 16;
                           var10 = this.bp + var10;
                           this.bp = var10;
                           this.ch = this.charAt(var10);
                        } else if (var19 == ']') {
                           this.token = 15;
                           var10 = this.bp + var10;
                           this.bp = var10;
                           this.ch = this.charAt(var10);
                        } else if (var19 == '}') {
                           this.token = 13;
                           var10 = this.bp + var10;
                           this.bp = var10;
                           this.ch = this.charAt(var10);
                        } else {
                           if (var19 != 26) {
                              this.matchStat = -1;
                              return 0L;
                           }

                           this.token = 20;
                           this.bp += var10 - 1;
                           this.ch = 26;
                        }

                        this.matchStat = 4;
                        long var8 = var6;
                        if (var16) {
                           var8 = -var6;
                        }

                        return var8;
                     } else {
                        this.matchStat = -1;
                        return 0L;
                     }
                  }
               }

               var6 = var6 * 10L + (long)(var20 - 48);
               var2 = var17;
            }
         } else {
            this.matchStat = -1;
            return 0L;
         }
      }
   }

   public String scanFieldString(char[] var1) {
      this.matchStat = 0;
      if (!this.charArrayCompare(var1)) {
         this.matchStat = -2;
         return this.stringDefaultValue();
      } else {
         int var5 = var1.length;
         if (this.charAt(this.bp + var5) != '"') {
            this.matchStat = -1;
            return this.stringDefaultValue();
         } else {
            int var2 = this.indexOf('"', this.bp + var1.length + 1);
            if (var2 == -1) {
               throw new JSONException("unclosed str");
            } else {
               int var3 = this.bp + var1.length + 1;
               String var7 = this.subString(var3, var2 - var3);
               var3 = var2;
               String var6 = var7;
               if (var7.indexOf(92) != -1) {
                  while (true) {
                     var3 = var2 - 1;

                     int var4;
                     for (var4 = 0; var3 >= 0 && this.charAt(var3) == '\\'; var3--) {
                        var4++;
                     }

                     if (var4 % 2 == 0) {
                        var4 = this.bp;
                        var3 = var2 - (var1.length + var4 + 1);
                        var6 = readString(this.sub_chars(var4 + var1.length + 1, var3), var3);
                        var3 = var2;
                        break;
                     }

                     var2 = this.indexOf('"', var2 + 1);
                  }
               }

               int var21 = this.bp;
               var3 = var5 + 1 + var3 - (var1.length + var21 + 1) + 1;
               var2 = var3 + 1;
               int var18 = this.charAt(var21 + var3);
               if (var18 == 44) {
                  var2 = this.bp + var2;
                  this.bp = var2;
                  this.ch = this.charAt(var2);
                  this.matchStat = 3;
                  return var6;
               } else if (var18 == 125) {
                  var21 = this.bp;
                  var18 = var2 + 1;
                  int var9 = this.charAt(var21 + var2);
                  if (var9 == 44) {
                     this.token = 16;
                     var9 = this.bp + var18;
                     this.bp = var9;
                     this.ch = this.charAt(var9);
                  } else if (var9 == 93) {
                     this.token = 15;
                     var9 = this.bp + var18;
                     this.bp = var9;
                     this.ch = this.charAt(var9);
                  } else if (var9 == 125) {
                     this.token = 13;
                     var9 = this.bp + var18;
                     this.bp = var9;
                     this.ch = this.charAt(var9);
                  } else {
                     if (var9 != 26) {
                        this.matchStat = -1;
                        return this.stringDefaultValue();
                     }

                     this.token = 20;
                     this.bp += var18 - 1;
                     this.ch = 26;
                  }

                  this.matchStat = 4;
                  return var6;
               } else {
                  this.matchStat = -1;
                  return this.stringDefaultValue();
               }
            }
         }
      }
   }

   public Collection<String> scanFieldStringArray(char[] var1, Class<?> var2) {
      this.matchStat = 0;
      if (!this.charArrayCompare(var1)) {
         this.matchStat = -2;
         return null;
      } else {
         Collection var7 = this.newCollectionByType(var2);
         int var4 = var1.length;
         int var5 = this.bp;
         int var3 = var4 + 1;
         if (this.charAt(var5 + var4) != '[') {
            this.matchStat = -1;
            return null;
         } else {
            var5 = this.bp;
            var4 = var3 + 1;
            int var10 = this.charAt(var5 + var3);

            while (true) {
               char var22;
               if (var10 == 34) {
                  var10 = this.indexOf('"', this.bp + var4);
                  if (var10 == -1) {
                     throw new JSONException("unclosed str");
                  }

                  var5 = this.bp + var4;
                  String var9 = this.subString(var5, var10 - var5);
                  String var8 = var9;
                  var5 = var10;
                  if (var9.indexOf(92) != -1) {
                     while (true) {
                        int var6 = var10 - 1;

                        for (var5 = 0; var6 >= 0 && this.charAt(var6) == '\\'; var6--) {
                           var5++;
                        }

                        if (var5 % 2 == 0) {
                           var6 = this.bp;
                           var5 = var10 - (var6 + var4);
                           var8 = readString(this.sub_chars(var6 + var4, var5), var5);
                           var5 = var10;
                           break;
                        }

                        var10 = this.indexOf('"', var10 + 1);
                     }
                  }

                  int var38 = this.bp;
                  var22 = var4 + var5 - (var38 + var4) + 1;
                  var10 = var22 + 1;
                  var22 = this.charAt(var38 + var22);
                  var7.add(var8);
               } else {
                  if (var10 != 110 || this.charAt(this.bp + var4) != 'u' || this.charAt(this.bp + var4 + 1) != 'l' || this.charAt(this.bp + var4 + 2) != 'l') {
                     if (var10 != 93 || var7.size() != 0) {
                        throw new JSONException("illega str");
                     }

                     char var13 = this.charAt(this.bp + var4);
                     var5 = var4 + 1;
                     var23 = var13;
                     var10 = var5;
                     break;
                  }

                  var10 = var4 + 3;
                  var22 = this.charAt(this.bp + var10);
                  var7.add(null);
                  var10++;
               }

               if (var22 != 44) {
                  if (var22 != 93) {
                     this.matchStat = -1;
                     return null;
                  }

                  var5 = this.bp;
                  var22 = var10 + 1;
                  char var35 = this.charAt(var5 + var10);
                  var10 = var22;
                  var23 = var35;
                  break;
               }

               char var33 = this.charAt(this.bp + var10);
               var4 = var10 + 1;
               var10 = var33;
            }

            if (var23 == ',') {
               var10 = this.bp + var10;
               this.bp = var10;
               this.ch = this.charAt(var10);
               this.matchStat = 3;
               return var7;
            } else if (var23 == '}') {
               var5 = this.bp;
               var4 = var10 + 1;
               int var16 = this.charAt(var5 + var10);
               if (var16 == 44) {
                  this.token = 16;
                  var16 = this.bp + var4;
                  this.bp = var16;
                  this.ch = this.charAt(var16);
               } else if (var16 == 93) {
                  this.token = 15;
                  var16 = this.bp + var4;
                  this.bp = var16;
                  this.ch = this.charAt(var16);
               } else if (var16 == 125) {
                  this.token = 13;
                  var16 = this.bp + var4;
                  this.bp = var16;
                  this.ch = this.charAt(var16);
               } else {
                  if (var16 != 26) {
                     this.matchStat = -1;
                     return null;
                  }

                  this.bp += var4 - 1;
                  this.token = 20;
                  this.ch = 26;
               }

               this.matchStat = 4;
               return var7;
            } else {
               this.matchStat = -1;
               return null;
            }
         }
      }
   }

   public String[] scanFieldStringArray(char[] var1, int var2, SymbolTable var3) {
      throw new UnsupportedOperationException();
   }

   public long scanFieldSymbol(char[] var1) {
      this.matchStat = 0;
      if (!this.charArrayCompare(var1)) {
         this.matchStat = -2;
         return 0L;
      } else {
         int var3 = var1.length;
         int var4 = this.bp;
         int var2 = var3 + 1;
         if (this.charAt(var4 + var3) != '"') {
            this.matchStat = -1;
            return 0L;
         } else {
            long var5 = -3750763034362895579L;

            while (true) {
               var4 = this.bp;
               var3 = var2 + 1;
               int var7 = this.charAt(var4 + var2);
               if (var7 == 34) {
                  var4 = this.bp;
                  var7 = var3 + 1;
                  int var15 = this.charAt(var4 + var3);
                  if (var15 == 44) {
                     var7 = this.bp + var7;
                     this.bp = var7;
                     this.ch = this.charAt(var7);
                     this.matchStat = 3;
                     return var5;
                  } else if (var15 == 125) {
                     var4 = this.bp;
                     var15 = var7 + 1;
                     int var9 = this.charAt(var4 + var7);
                     if (var9 == 44) {
                        this.token = 16;
                        var9 = this.bp + var15;
                        this.bp = var9;
                        this.ch = this.charAt(var9);
                     } else if (var9 == 93) {
                        this.token = 15;
                        var9 = this.bp + var15;
                        this.bp = var9;
                        this.ch = this.charAt(var9);
                     } else if (var9 == 125) {
                        this.token = 13;
                        var9 = this.bp + var15;
                        this.bp = var9;
                        this.ch = this.charAt(var9);
                     } else {
                        if (var9 != 26) {
                           this.matchStat = -1;
                           return 0L;
                        }

                        this.token = 20;
                        this.bp += var15 - 1;
                        this.ch = 26;
                     }

                     this.matchStat = 4;
                     return var5;
                  } else {
                     this.matchStat = -1;
                     return 0L;
                  }
               }

               var5 = (var5 ^ (long)var7) * 1099511628211L;
               if (var7 == 92) {
                  this.matchStat = -1;
                  return 0L;
               }

               var2 = var3;
            }
         }
      }
   }

   public UUID scanFieldUUID(char[] var1) {
      this.matchStat = 0;
      if (!this.charArrayCompare(var1)) {
         this.matchStat = -2;
         return null;
      } else {
         label317: {
            int var3 = var1.length;
            int var2 = this.bp;
            int var5 = var3 + 1;
            int var13 = this.charAt(var2 + var3);
            UUID var12;
            char var33;
            if (var13 == 34) {
               int var4 = this.indexOf('"', this.bp + var1.length + 1);
               if (var4 == -1) {
                  throw new JSONException("unclosed str");
               }

               int var6 = this.bp + var1.length + 1;
               var13 = var4 - var6;
               if (var13 == 36) {
                  var33 = 0;

                  long var7;
                  for (var7 = 0L; var33 < 8; var33++) {
                     int var42 = this.charAt(var6 + var33);
                     if (var42 >= 48 && var42 <= 57) {
                        var42 -= 48;
                     } else {
                        if (var42 >= 97 && var42 <= 102) {
                           var42 -= 97;
                        } else {
                           if (var42 < 65 || var42 > 70) {
                              this.matchStat = -2;
                              return null;
                           }

                           var42 -= 65;
                        }

                        var42 += 10;
                     }

                     var7 = var7 << 4 | (long)var42;
                  }

                  for (int var28 = 9; var28 < 13; var28++) {
                     int var45 = this.charAt(var6 + var28);
                     if (var45 >= 48 && var45 <= 57) {
                        var45 -= 48;
                     } else {
                        if (var45 >= 97 && var45 <= 102) {
                           var45 -= 97;
                        } else {
                           if (var45 < 65 || var45 > 70) {
                              this.matchStat = -2;
                              return null;
                           }

                           var45 -= 65;
                        }

                        var45 += 10;
                     }

                     var7 = var7 << 4 | (long)var45;
                  }

                  var33 = 14;

                  long var9;
                  for (var9 = var7; var33 < 18; var33++) {
                     int var48 = this.charAt(var6 + var33);
                     if (var48 >= 48 && var48 <= 57) {
                        var48 -= 48;
                     } else {
                        if (var48 >= 97 && var48 <= 102) {
                           var48 -= 97;
                        } else {
                           if (var48 < 65 || var48 > 70) {
                              this.matchStat = -2;
                              return null;
                           }

                           var48 -= 65;
                        }

                        var48 += 10;
                     }

                     var9 = var9 << 4 | (long)var48;
                  }

                  var33 = 19;

                  for (var7 = 0L; var33 < 23; var33++) {
                     int var51 = this.charAt(var6 + var33);
                     if (var51 >= 48 && var51 <= 57) {
                        var51 -= 48;
                     } else {
                        if (var51 >= 97 && var51 <= 102) {
                           var51 -= 97;
                        } else {
                           if (var51 < 65 || var51 > 70) {
                              this.matchStat = -2;
                              return null;
                           }

                           var51 -= 65;
                        }

                        var51 += 10;
                     }

                     var7 = var7 << 4 | (long)var51;
                  }

                  for (int var54 = 24; var54 < 36; var54++) {
                     int var60 = this.charAt(var6 + var54);
                     if (var60 >= 48 && var60 <= 57) {
                        var60 -= 48;
                     } else {
                        if (var60 >= 97 && var60 <= 102) {
                           var60 -= 97;
                        } else {
                           if (var60 < 65 || var60 > 70) {
                              this.matchStat = -2;
                              return null;
                           }

                           var60 -= 65;
                        }

                        var60 += 10;
                     }

                     var7 = var7 << 4 | (long)var60;
                  }

                  UUID var11 = new UUID(var9, var7);
                  int var55 = this.bp;
                  var33 = var5 + var4 - (var1.length + var55 + 1) + 1;
                  var13 = var33 + 1;
                  var33 = this.charAt(var55 + var33);
                  var12 = var11;
               } else {
                  if (var13 != 32) {
                     this.matchStat = -1;
                     return null;
                  }

                  var13 = 0;

                  long var64;
                  for (var64 = 0L; var13 < 16; var13++) {
                     int var34 = this.charAt(var6 + var13);
                     if (var34 >= 48 && var34 <= 57) {
                        var34 -= 48;
                     } else {
                        if (var34 >= 97 && var34 <= 102) {
                           var34 -= 97;
                        } else {
                           if (var34 < 65 || var34 > 70) {
                              this.matchStat = -2;
                              return null;
                           }

                           var34 -= 65;
                        }

                        var34 += 10;
                     }

                     var64 = var64 << 4 | (long)var34;
                  }

                  var33 = 16;

                  long var65;
                  for (var65 = 0L; var33 < 32; var33++) {
                     int var18 = this.charAt(var6 + var33);
                     if (var18 >= 48 && var18 <= 57) {
                        var18 -= 48;
                     } else if (var18 >= 97 && var18 <= 102) {
                        var18 = var18 - 97 + 10;
                     } else {
                        if (var18 < 65 || var18 > 70) {
                           this.matchStat = -2;
                           return null;
                        }

                        var18 = var18 - 65 + 10;
                     }

                     var65 = var65 << 4 | (long)var18;
                  }

                  UUID var66 = new UUID(var64, var65);
                  var33 = this.bp;
                  var4 = var5 + var4 - (var1.length + var33 + 1) + 1;
                  var13 = var4 + 1;
                  var33 = this.charAt(var33 + var4);
                  var12 = var66;
               }
            } else {
               if (var13 != 110) {
                  break label317;
               }

               var13 = this.bp;
               var33 = var5 + 1;
               if (this.charAt(var13 + var5) != 'u') {
                  break label317;
               }

               int var57 = this.bp;
               var13 = var33 + 1;
               if (this.charAt(var57 + var33) != 'l') {
                  break label317;
               }

               var33 = this.bp;
               var57 = var13 + 1;
               if (this.charAt(var33 + var13) != 'l') {
                  break label317;
               }

               var33 = this.charAt(this.bp + var57);
               var13 = var57 + 1;
               var12 = null;
            }

            if (var33 == 44) {
               var13 = this.bp + var13;
               this.bp = var13;
               this.ch = this.charAt(var13);
               this.matchStat = 3;
               return var12;
            }

            if (var33 == 125) {
               int var59 = this.bp;
               var33 = var13 + 1;
               int var22 = this.charAt(var59 + var13);
               if (var22 == 44) {
                  this.token = 16;
                  var22 = this.bp + var33;
                  this.bp = var22;
                  this.ch = this.charAt(var22);
               } else if (var22 == 93) {
                  this.token = 15;
                  var22 = this.bp + var33;
                  this.bp = var22;
                  this.ch = this.charAt(var22);
               } else if (var22 == 125) {
                  this.token = 13;
                  var22 = this.bp + var33;
                  this.bp = var22;
                  this.ch = this.charAt(var22);
               } else {
                  if (var22 != 26) {
                     this.matchStat = -1;
                     return null;
                  }

                  this.token = 20;
                  this.bp += var33 - 1;
                  this.ch = 26;
               }

               this.matchStat = 4;
               return var12;
            }

            this.matchStat = -1;
            return null;
         }

         this.matchStat = -1;
         return null;
      }
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   @Override
   public final float scanFloat(char var1) {
      this.matchStat = 0;
      int var9 = this.charAt(this.bp + 0);
      boolean var6;
      if (var9 == 34) {
         var6 = 1;
      } else {
         var6 = 0;
      }

      byte var8;
      if (var6) {
         var9 = this.charAt(this.bp + 1);
         var8 = 2;
      } else {
         var8 = 1;
      }

      boolean var7;
      if (var9 == 45) {
         var7 = 1;
      } else {
         var7 = 0;
      }

      int var10 = var9;
      var9 = var8;
      if (var7) {
         var10 = this.charAt(this.bp + var8);
         var9 = var8 + 1;
      }

      if (var10 >= 48 && var10 <= 57) {
         long var18 = (long)(var10 - 48);

         while (true) {
            var10 = this.bp;
            var8 = var9 + 1;
            int var11 = this.charAt(var10 + var9);
            if (var11 < 48 || var11 > 57) {
               long var22 = 1L;
               boolean var42;
               if (var11 == 46) {
                  var42 = 1;
               } else {
                  var42 = 0;
               }

               long var16 = var18;
               var10 = var8;
               if (var42) {
                  var10 = this.bp;
                  var42 = var8 + 1;
                  int var37 = this.charAt(var10 + var8);
                  if (var37 < 48 || var37 > 57) {
                     this.matchStat = -1;
                     return 0.0F;
                  }

                  long var20 = var18 * 10L + (long)(var37 - 48);
                  var18 = 10L;

                  while (true) {
                     var10 = this.bp;
                     var37 = var42 + 1;
                     char var44 = this.charAt(var10 + var42);
                     var16 = var20;
                     var11 = var44;
                     var10 = var37;
                     var22 = var18;
                     if (var44 < '0') {
                        break;
                     }

                     var16 = var20;
                     var11 = var44;
                     var10 = var37;
                     var22 = var18;
                     if (var44 > '9') {
                        break;
                     }

                     var20 = var20 * 10L + (long)(var44 - '0');
                     var18 *= 10L;
                     var42 = var37;
                  }
               }

               boolean var39;
               if (var11 != 101 && var11 != 69) {
                  var39 = 0;
               } else {
                  var39 = 1;
               }

               var18 = var16;
               boolean var15 = (boolean)var6;
               boolean var13 = (boolean)var7;
               boolean var14 = (boolean)var39;
               var42 = var10;
               if (var39) {
                  var42 = this.bp;
                  var11 = var10 + 1;
                  char var12 = this.charAt(var42 + var10);
                  if (var12 != '+' && var12 != '-') {
                     var10 = var11;
                  } else {
                     var10 = this.bp;
                     var42 = var11 + 1;
                     var12 = this.charAt(var10 + var11);
                     var10 = var42;
                  }

                  while (true) {
                     var18 = var16;
                     var15 = (boolean)var6;
                     var11 = var12;
                     var13 = (boolean)var7;
                     var14 = (boolean)var39;
                     var42 = var10;
                     if (var12 < '0') {
                        break;
                     }

                     var18 = var16;
                     var15 = (boolean)var6;
                     var11 = var12;
                     var13 = (boolean)var7;
                     var14 = (boolean)var39;
                     var42 = var10;
                     if (var12 > '9') {
                        break;
                     }

                     var11 = this.bp;
                     var42 = var10 + 1;
                     var12 = this.charAt(var11 + var10);
                     var10 = var42;
                  }
               }

               if (var15) {
                  if (var11 != 34) {
                     this.matchStat = -1;
                     return 0.0F;
                  }

                  var7 = this.bp;
                  var6 = var42 + 1;
                  var11 = this.charAt(var7 + var42);
                  var7 = this.bp;
                  var39 = var7 + 1;
                  var7 = var7 + var6 - var39 - 2;
                  var42 = var6;
                  var6 = var39;
               } else {
                  var6 = this.bp;
                  var7 = var6 + var42 - var6 - 1;
               }

               float var4;
               if (!var14 && var7 < 17) {
                  float var5 = (float)((double)var18 / (double)var22);
                  var4 = var5;
                  if (var13) {
                     var4 = -var5;
                  }
               } else {
                  var4 = Float.parseFloat(this.subString(var6, var7));
               }

               if (var11 == var1) {
                  var1 = this.bp + var42;
                  this.bp = var1;
                  this.ch = this.charAt(var1);
                  this.matchStat = 3;
                  this.token = 16;
                  return var4;
               }

               this.matchStat = -1;
               return var4;
            }

            var18 = var18 * 10L + (long)(var11 - 48);
            var9 = var8;
         }
      } else if (var10 == 110 && this.charAt(this.bp + var9) == 'u' && this.charAt(this.bp + var9 + 1) == 'l' && this.charAt(this.bp + var9 + 2) == 'l') {
         this.matchStat = 5;
         var1 = var9 + 3;
         var8 = this.bp;
         var7 = var1 + 1;
         char var3 = this.charAt(var8 + var1);
         char var2 = var3;
         var1 = var7;
         if (var6) {
            var2 = var3;
            var1 = var7;
            if (var3 == '"') {
               var2 = this.charAt(this.bp + var7);
               var1 = var7 + 1;
            }
         }

         while (var2 != ',') {
            if (var2 == ']') {
               var1 = this.bp + var1;
               this.bp = var1;
               this.ch = this.charAt(var1);
               this.matchStat = 5;
               this.token = 15;
               return 0.0F;
            }

            if (!isWhitespace(var2)) {
               this.matchStat = -1;
               return 0.0F;
            }

            var2 = this.charAt(this.bp + var1);
            var1++;
         }

         var1 = this.bp + var1;
         this.bp = var1;
         this.ch = this.charAt(var1);
         this.matchStat = 5;
         this.token = 16;
         return 0.0F;
      } else {
         this.matchStat = -1;
         return 0.0F;
      }
   }

   public final void scanHex() {
      if (this.ch != 'x') {
         StringBuilder var4 = new StringBuilder();
         var4.append("illegal state. ");
         var4.append(this.ch);
         throw new JSONException(var4.toString());
      } else {
         this.next();
         if (this.ch != '\'') {
            StringBuilder var3 = new StringBuilder();
            var3.append("illegal state. ");
            var3.append(this.ch);
            throw new JSONException(var3.toString());
         } else {
            this.np = this.bp;
            this.next();
            if (this.ch == '\'') {
               this.next();
               this.token = 26;
            } else {
               while (true) {
                  char var1 = this.next();
                  if ((var1 < '0' || var1 > '9') && (var1 < 'A' || var1 > 'F')) {
                     if (var1 == '\'') {
                        this.sp++;
                        this.next();
                        this.token = 26;
                        return;
                     } else {
                        StringBuilder var2 = new StringBuilder();
                        var2.append("illegal state. ");
                        var2.append(var1);
                        throw new JSONException(var2.toString());
                     }
                  }

                  this.sp++;
               }
            }
         }
      }
   }

   public final void scanIdent() {
      this.np = this.bp - 1;
      this.hasSpecial = false;

      do {
         this.sp++;
         this.next();
      } while (Character.isLetterOrDigit(this.ch));

      String var1 = this.stringVal();
      if ("null".equalsIgnoreCase(var1)) {
         this.token = 8;
      } else if ("new".equals(var1)) {
         this.token = 9;
      } else if ("true".equals(var1)) {
         this.token = 6;
      } else if ("false".equals(var1)) {
         this.token = 7;
      } else if ("undefined".equals(var1)) {
         this.token = 23;
      } else if ("Set".equals(var1)) {
         this.token = 21;
      } else if ("TreeSet".equals(var1)) {
         this.token = 22;
      } else {
         this.token = 18;
      }
   }

   @Override
   public int scanInt(char var1) {
      this.matchStat = 0;
      int var5 = this.charAt(this.bp + 0);
      boolean var7;
      if (var5 == 34) {
         var7 = 1;
      } else {
         var7 = 0;
      }

      byte var4;
      if (var7) {
         var5 = this.charAt(this.bp + 1);
         var4 = 2;
      } else {
         var4 = 1;
      }

      boolean var6;
      if (var5 == 45) {
         var6 = true;
      } else {
         var6 = false;
      }

      int var8 = var5;
      var5 = var4;
      if (var6) {
         var8 = this.charAt(this.bp + var4);
         var5 = var4 + 1;
      }

      if (var8 >= 48 && var8 <= 57) {
         var4 = var8 - 48;

         while (true) {
            var8 = this.bp;
            var7 = var5 + 1;
            char var16 = this.charAt(var8 + var5);
            if (var16 < '0' || var16 > '9') {
               if (var16 == '.') {
                  this.matchStat = -1;
                  return 0;
               } else if (var4 < 0) {
                  this.matchStat = -1;
                  return 0;
               } else {
                  while (var16 != var1) {
                     if (!isWhitespace(var16)) {
                        this.matchStat = -1;
                        var1 = var4;
                        if (var6) {
                           var1 = -var4;
                        }

                        return var1;
                     }

                     var16 = this.charAt(this.bp + var7);
                     var7++;
                  }

                  var1 = this.bp + var7;
                  this.bp = var1;
                  this.ch = this.charAt(var1);
                  this.matchStat = 3;
                  this.token = 16;
                  var1 = var4;
                  if (var6) {
                     var1 = -var4;
                  }

                  return var1;
               }
            }

            var4 = var4 * 10 + (var16 - '0');
            var5 = var7;
         }
      } else if (var8 == 110 && this.charAt(this.bp + var5) == 'u' && this.charAt(this.bp + var5 + 1) == 'l' && this.charAt(this.bp + var5 + 2) == 'l') {
         this.matchStat = 5;
         var1 = var5 + 3;
         var5 = this.bp;
         var4 = var1 + 1;
         char var3 = this.charAt(var5 + var1);
         char var2 = var3;
         var1 = var4;
         if (var7) {
            var2 = var3;
            var1 = var4;
            if (var3 == '"') {
               var5 = this.bp;
               var1 = var4 + 1;
               var2 = this.charAt(var5 + var4);
            }
         }

         while (var2 != ',') {
            if (var2 == ']') {
               var1 = this.bp + var1;
               this.bp = var1;
               this.ch = this.charAt(var1);
               this.matchStat = 5;
               this.token = 15;
               return 0;
            }

            if (!isWhitespace(var2)) {
               this.matchStat = -1;
               return 0;
            }

            var5 = this.bp;
            var4 = var1 + 1;
            var2 = this.charAt(var5 + var1);
            var1 = var4;
         }

         var1 = this.bp + var1;
         this.bp = var1;
         this.ch = this.charAt(var1);
         this.matchStat = 5;
         this.token = 16;
         return 0;
      } else {
         this.matchStat = -1;
         return 0;
      }
   }

   @Override
   public long scanLong(char var1) {
      this.matchStat = 0;
      int var5 = this.charAt(this.bp + 0);
      boolean var6;
      if (var5 == 34) {
         var6 = true;
      } else {
         var6 = false;
      }

      byte var4;
      if (var6) {
         var5 = this.charAt(this.bp + 1);
         var4 = 2;
      } else {
         var4 = 1;
      }

      boolean var7;
      if (var5 == 45) {
         var7 = true;
      } else {
         var7 = false;
      }

      int var8 = var5;
      var5 = var4;
      if (var7) {
         var8 = this.charAt(this.bp + var4);
         var5 = var4 + 1;
      }

      if (var8 >= 48 && var8 <= 57) {
         long var9 = (long)(var8 - 48);

         while (true) {
            var8 = this.bp;
            var4 = var5 + 1;
            char var18 = this.charAt(var8 + var5);
            if (var18 < '0' || var18 > '9') {
               if (var18 == '.') {
                  this.matchStat = -1;
                  return 0L;
               } else {
                  boolean var26;
                  if (var9 >= 0L || var9 == Long.MIN_VALUE && var7) {
                     var26 = true;
                  } else {
                     var26 = false;
                  }

                  if (!var26) {
                     throw new NumberFormatException(this.subString(this.bp, var4 - 1));
                  } else {
                     if (var6) {
                        if (var18 != '"') {
                           this.matchStat = -1;
                           return 0L;
                        }

                        var18 = this.charAt(this.bp + var4);
                        var4++;
                     }

                     while (var18 != var1) {
                        if (!isWhitespace(var18)) {
                           this.matchStat = -1;
                           return var9;
                        }

                        var18 = this.charAt(this.bp + var4);
                        var4++;
                     }

                     var1 = this.bp + var4;
                     this.bp = var1;
                     this.ch = this.charAt(var1);
                     this.matchStat = 3;
                     this.token = 16;
                     long var11 = var9;
                     if (var7) {
                        var11 = -var9;
                     }

                     return var11;
                  }
               }
            }

            var9 = var9 * 10L + (long)(var18 - '0');
            var5 = var4;
         }
      } else if (var8 == 110 && this.charAt(this.bp + var5) == 'u' && this.charAt(this.bp + var5 + 1) == 'l' && this.charAt(this.bp + var5 + 2) == 'l') {
         this.matchStat = 5;
         var1 = var5 + 3;
         var5 = this.bp;
         var4 = var1 + 1;
         char var3 = this.charAt(var5 + var1);
         char var2 = var3;
         var1 = var4;
         if (var6) {
            var2 = var3;
            var1 = var4;
            if (var3 == '"') {
               var5 = this.bp;
               var1 = var4 + 1;
               var2 = this.charAt(var5 + var4);
            }
         }

         while (var2 != ',') {
            if (var2 == ']') {
               var1 = this.bp + var1;
               this.bp = var1;
               this.ch = this.charAt(var1);
               this.matchStat = 5;
               this.token = 15;
               return 0L;
            }

            if (!isWhitespace(var2)) {
               this.matchStat = -1;
               return 0L;
            }

            var5 = this.bp;
            var4 = var1 + 1;
            var2 = this.charAt(var5 + var1);
            var1 = var4;
         }

         var1 = this.bp + var1;
         this.bp = var1;
         this.ch = this.charAt(var1);
         this.matchStat = 5;
         this.token = 16;
         return 0L;
      } else {
         this.matchStat = -1;
         return 0L;
      }
   }

   public final void scanNullOrNew() {
      this.scanNullOrNew(true);
   }

   public final void scanNullOrNew(boolean var1) {
      if (this.ch == 'n') {
         this.next();
         char var2 = this.ch;
         if (var2 != 'u') {
            if (var2 == 'e') {
               this.next();
               if (this.ch == 'w') {
                  this.next();
                  var2 = this.ch;
                  if (var2 != ' '
                     && var2 != ','
                     && var2 != '}'
                     && var2 != ']'
                     && var2 != '\n'
                     && var2 != '\r'
                     && var2 != '\t'
                     && var2 != 26
                     && var2 != '\f'
                     && var2 != '\b') {
                     throw new JSONException("scan new error");
                  } else {
                     this.token = 9;
                  }
               } else {
                  throw new JSONException("error parse new");
               }
            } else {
               throw new JSONException("error parse new");
            }
         } else {
            this.next();
            if (this.ch == 'l') {
               this.next();
               if (this.ch != 'l') {
                  throw new JSONException("error parse null");
               } else {
                  this.next();
                  var2 = this.ch;
                  if (var2 != ' '
                     && var2 != ','
                     && var2 != '}'
                     && var2 != ']'
                     && var2 != '\n'
                     && var2 != '\r'
                     && var2 != '\t'
                     && var2 != 26
                     && (var2 != ':' || !var1)
                     && var2 != '\f'
                     && var2 != '\b') {
                     throw new JSONException("scan null error");
                  } else {
                     this.token = 8;
                  }
               }
            } else {
               throw new JSONException("error parse null");
            }
         }
      } else {
         throw new JSONException("error parse null or new");
      }
   }

   @Override
   public final void scanNumber() {
      this.np = this.bp;
      char var1 = this.ch;
      boolean var2 = true;
      if (var1 == '-') {
         this.sp++;
         this.next();
      }

      while (true) {
         int var3 = this.ch;
         if (var3 < 48 || var3 > 57) {
            char var5 = '\u0000';
            if (var3 == 46) {
               this.sp++;
               this.next();

               while (true) {
                  var5 = this.ch;
                  if (var5 < '0' || var5 > '9') {
                     var5 = '\u0001';
                     break;
                  }

                  this.sp++;
                  this.next();
               }
            }

            var3 = this.sp;
            if (var3 > 65535) {
               throw new JSONException("scanNumber overflow");
            } else {
               char var4 = this.ch;
               if (var4 == 'L') {
                  this.sp = var3 + 1;
                  this.next();
               } else if (var4 == 'S') {
                  this.sp = var3 + 1;
                  this.next();
               } else if (var4 == 'B') {
                  this.sp = var3 + 1;
                  this.next();
               } else if (var4 == 'F') {
                  this.sp = var3 + 1;
                  this.next();
                  var5 = var2;
               } else if (var4 == 'D') {
                  this.sp = var3 + 1;
                  this.next();
                  var5 = var2;
               } else if (var4 == 'e' || var4 == 'E') {
                  this.sp = var3 + 1;
                  this.next();
                  var5 = this.ch;
                  if (var5 == '+' || var5 == '-') {
                     this.sp++;
                     this.next();
                  }

                  while (true) {
                     char var9 = this.ch;
                     if (var9 < '0' || var9 > '9') {
                        if (var9 != 'D') {
                           var5 = var2;
                           if (var9 != 'F') {
                              break;
                           }
                        }

                        this.sp++;
                        this.next();
                        var5 = var2;
                        break;
                     }

                     this.sp++;
                     this.next();
                  }
               }

               if (var5) {
                  this.token = 3;
               } else {
                  this.token = 2;
               }

               return;
            }
         }

         this.sp++;
         this.next();
      }
   }

   @Override
   public String scanString(char var1) {
      this.matchStat = 0;
      char var2 = this.charAt(this.bp + 0);
      if (var2 == 'n') {
         if (this.charAt(this.bp + 1) != 'u' || this.charAt(this.bp + 1 + 1) != 'l' || this.charAt(this.bp + 1 + 2) != 'l') {
            this.matchStat = -1;
            return null;
         } else if (this.charAt(this.bp + 4) == var1) {
            var1 = this.bp + 5;
            this.bp = var1;
            this.ch = this.charAt(var1);
            this.matchStat = 3;
            return null;
         } else {
            this.matchStat = -1;
            return null;
         }
      } else {
         int var4;
         for (var4 = 1; var2 != '"'; var4++) {
            if (!isWhitespace(var2)) {
               this.matchStat = -1;
               return this.stringDefaultValue();
            }

            var2 = this.charAt(this.bp + var4);
         }

         int var7 = this.bp + var4;
         int var3 = this.indexOf('"', var7);
         if (var3 == -1) {
            throw new JSONException("unclosed str");
         } else {
            String var9 = this.subString(this.bp + var4, var3 - var7);
            int var5 = var3;
            String var8 = var9;
            if (var9.indexOf(92) != -1) {
               while (true) {
                  int var6 = var3 - 1;

                  for (var5 = 0; var6 >= 0 && this.charAt(var6) == '\\'; var6--) {
                     var5++;
                  }

                  if (var5 % 2 == 0) {
                     var5 = var3 - var7;
                     var8 = readString(this.sub_chars(this.bp + 1, var5), var5);
                     var5 = var3;
                     break;
                  }

                  var3 = this.indexOf('"', var3 + 1);
               }
            }

            var4 += var5 - var7 + 1;
            var5 = this.bp;
            var3 = var4 + 1;

            for (char var13 = this.charAt(var5 + var4); var13 != var1; var3++) {
               if (!isWhitespace(var13)) {
                  if (var13 == ']') {
                     var1 = this.bp + var3;
                     this.bp = var1;
                     this.ch = this.charAt(var1);
                     this.matchStat = -1;
                  }

                  return var8;
               }

               var13 = this.charAt(this.bp + var3);
            }

            var1 = this.bp + var3;
            this.bp = var1;
            this.ch = this.charAt(var1);
            this.matchStat = 3;
            this.token = 16;
            return var8;
         }
      }
   }

   @Override
   public final void scanString() {
      this.np = this.bp;
      this.hasSpecial = false;

      while (true) {
         char var1 = this.next();
         if (var1 == '"') {
            this.token = 4;
            this.ch = this.next();
            return;
         }

         if (var1 != 26) {
            boolean var5 = true;
            if (var1 == '\\') {
               if (!this.hasSpecial) {
                  this.hasSpecial = true;
                  int var4 = this.sp;
                  char[] var14 = this.sbuf;
                  if (var4 >= var14.length) {
                     int var10 = var14.length * 2;
                     if (var4 > var10) {
                        var10 = var4;
                     }

                     char[] var7 = new char[var10];
                     System.arraycopy(var14, 0, var7, 0, var14.length);
                     this.sbuf = var7;
                  }

                  this.copyTo(this.np + 1, this.sp, this.sbuf);
               }

               var1 = this.next();
               if (var1 == '"') {
                  this.putChar('"');
               } else if (var1 != '\'') {
                  if (var1 != 'F') {
                     if (var1 == '\\') {
                        this.putChar('\\');
                        continue;
                     }

                     if (var1 == 'b') {
                        this.putChar('\b');
                        continue;
                     }

                     if (var1 != 'f') {
                        if (var1 != 'n') {
                           if (var1 != 'r') {
                              if (var1 == 'x') {
                                 var1 = this.next();
                                 char var2 = this.next();
                                 boolean var11;
                                 if ((var1 < '0' || var1 > '9') && (var1 < 'a' || var1 > 'f') && (var1 < 'A' || var1 > 'F')) {
                                    var11 = false;
                                 } else {
                                    var11 = true;
                                 }

                                 boolean var12;
                                 label178: {
                                    if (var2 >= '0') {
                                       var12 = var5;
                                       if (var2 <= '9') {
                                          break label178;
                                       }
                                    }

                                    if (var2 >= 'a') {
                                       var12 = var5;
                                       if (var2 <= 'f') {
                                          break label178;
                                       }
                                    }

                                    if (var2 >= 'A' && var2 <= 'F') {
                                       var12 = var5;
                                    } else {
                                       var12 = false;
                                    }
                                 }

                                 if (!var11 || !var12) {
                                    StringBuilder var17 = new StringBuilder();
                                    var17.append("invalid escape character \\x");
                                    var17.append(var1);
                                    var17.append(var2);
                                    throw new JSONException(var17.toString());
                                 }

                                 int[] var16 = digits;
                                 this.putChar((char)(var16[var1] * 16 + var16[var2]));
                                 continue;
                              }

                              switch (var1) {
                                 case '/':
                                    this.putChar('/');
                                    continue;
                                 case '0':
                                    this.putChar('\u0000');
                                    continue;
                                 case '1':
                                    this.putChar('\u0001');
                                    continue;
                                 case '2':
                                    this.putChar('\u0002');
                                    continue;
                                 case '3':
                                    this.putChar('\u0003');
                                    continue;
                                 case '4':
                                    this.putChar('\u0004');
                                    continue;
                                 case '5':
                                    this.putChar('\u0005');
                                    continue;
                                 case '6':
                                    this.putChar('\u0006');
                                    continue;
                                 case '7':
                                    this.putChar('\u0007');
                                    continue;
                                 default:
                                    switch (var1) {
                                       case 't':
                                          this.putChar('\t');
                                          continue;
                                       case 'u':
                                          this.putChar((char)Integer.parseInt(new String(new char[]{this.next(), this.next(), this.next(), this.next()}), 16));
                                          continue;
                                       case 'v':
                                          this.putChar('\u000b');
                                          continue;
                                       default:
                                          this.ch = var1;
                                          StringBuilder var15 = new StringBuilder();
                                          var15.append("unclosed string : ");
                                          var15.append(var1);
                                          throw new JSONException(var15.toString());
                                    }
                              }
                           }

                           this.putChar('\r');
                           continue;
                        }

                        this.putChar('\n');
                        continue;
                     }
                  }

                  this.putChar('\f');
               } else {
                  this.putChar('\'');
               }
            } else if (!this.hasSpecial) {
               this.sp++;
            } else {
               int var3 = this.sp;
               char[] var13 = this.sbuf;
               if (var3 == var13.length) {
                  this.putChar(var1);
               } else {
                  this.sp = var3 + 1;
                  var13[var3] = var1;
               }
            }
         } else {
            if (this.isEOF()) {
               StringBuilder var6 = new StringBuilder();
               var6.append("unclosed string : ");
               var6.append(var1);
               throw new JSONException(var6.toString());
            }

            this.putChar('\u001a');
         }
      }
   }

   @Override
   public void scanStringArray(Collection<String> var1, char var2) {
      this.matchStat = 0;
      int var3 = this.charAt(this.bp + 0);
      if (var3 == 110
         && this.charAt(this.bp + 1) == 'u'
         && this.charAt(this.bp + 1 + 1) == 'l'
         && this.charAt(this.bp + 1 + 2) == 'l'
         && this.charAt(this.bp + 1 + 3) == var2) {
         var2 = this.bp + 5;
         this.bp = var2;
         this.ch = this.charAt(var2);
         this.matchStat = 5;
      } else if (var3 != 91) {
         this.matchStat = -1;
      } else {
         var3 = this.charAt(this.bp + 1);
         int var4 = 2;

         while (true) {
            char var18;
            if (var3 == 'n' && this.charAt(this.bp + var4) == 'u' && this.charAt(this.bp + var4 + 1) == 'l' && this.charAt(this.bp + var4 + 2) == 'l') {
               var18 = var4 + 3;
               int var25 = this.bp;
               var3 = var18 + 1;
               var18 = this.charAt(var25 + var18);
               var1.add(null);
            } else {
               if (var3 == ']' && var1.size() == 0) {
                  var3 = this.bp;
                  int var24 = var4 + 1;
                  var3 = this.charAt(var3 + var4);
                  var4 = var24;
                  break;
               }

               if (var3 != '"') {
                  this.matchStat = -1;
                  return;
               }

               int var7 = this.bp + var4;
               int var5 = this.indexOf('"', var7);
               if (var5 == -1) {
                  throw new JSONException("unclosed str");
               }

               String var9 = this.subString(this.bp + var4, var5 - var7);
               String var8 = var9;
               var3 = var5;
               if (var9.indexOf(92) != -1) {
                  var3 = var5;

                  while (true) {
                     var5 = var3 - 1;

                     int var6;
                     for (var6 = 0; var5 >= 0 && this.charAt(var5) == '\\'; var5--) {
                        var6++;
                     }

                     if (var6 % 2 == 0) {
                        var5 = var3 - var7;
                        var8 = readString(this.sub_chars(this.bp + var4, var5), var5);
                        break;
                     }

                     var3 = this.indexOf('"', var3 + 1);
                  }
               }

               var5 = this.bp;
               var18 = var4 + var3 - (var5 + var4) + 1;
               var3 = var18 + 1;
               var18 = this.charAt(var5 + var18);
               var1.add(var8);
            }

            if (var18 != 44) {
               if (var18 != 93) {
                  this.matchStat = -1;
                  return;
               }

               int var27 = this.bp;
               var4 = var3 + 1;
               var3 = this.charAt(var27 + var3);
               break;
            }

            int var26 = this.bp;
            var4 = var3 + 1;
            var3 = this.charAt(var26 + var3);
         }

         if (var3 == var2) {
            var2 = this.bp + var4;
            this.bp = var2;
            this.ch = this.charAt(var2);
            this.matchStat = 3;
         } else {
            this.matchStat = -1;
         }
      }
   }

   @Override
   public final String scanSymbol(SymbolTable var1) {
      this.skipWhitespace();
      char var2 = this.ch;
      if (var2 == '"') {
         return this.scanSymbol(var1, '"');
      } else if (var2 == '\'') {
         if (this.isEnabled(Feature.AllowSingleQuotes)) {
            return this.scanSymbol(var1, '\'');
         } else {
            throw new JSONException("syntax error");
         }
      } else if (var2 == '}') {
         this.next();
         this.token = 13;
         return null;
      } else if (var2 == ',') {
         this.next();
         this.token = 16;
         return null;
      } else if (var2 == 26) {
         this.token = 20;
         return null;
      } else if (this.isEnabled(Feature.AllowUnQuotedFieldNames)) {
         return this.scanSymbolUnQuoted(var1);
      } else {
         throw new JSONException("syntax error");
      }
   }

   @Override
   public final String scanSymbol(SymbolTable var1, char var2) {
      this.np = this.bp;
      this.sp = 0;
      int var6 = 0;
      int var5 = 0;

      while (true) {
         char var3 = this.next();
         if (var3 == var2) {
            this.token = 4;
            String var10;
            if (!var6) {
               var2 = this.np;
               if (var2 == -1) {
                  var2 = 0;
               } else {
                  var2++;
               }

               var10 = this.addSymbol(var2, this.sp, var5, var1);
            } else {
               var10 = var1.addSymbol(this.sbuf, 0, this.sp, var5);
            }

            this.sp = 0;
            this.next();
            return var10;
         }

         if (var3 == 26) {
            throw new JSONException("unclosed.str");
         }

         if (var3 == '\\') {
            int var18 = var6;
            if (!var6) {
               var6 = this.sp;
               char[] var20 = this.sbuf;
               if (var6 >= var20.length) {
                  var18 = var20.length * 2;
                  if (var6 <= var18) {
                     var6 = var18;
                  }

                  char[] var9 = new char[var6];
                  System.arraycopy(var20, 0, var9, 0, var20.length);
                  this.sbuf = var9;
               }

               this.arrayCopy(this.np + 1, this.sbuf, 0, this.sp);
               var18 = 1;
            }

            var3 = this.next();
            if (var3 != '"') {
               if (var3 != '\'') {
                  if (var3 != 'F') {
                     if (var3 == '\\') {
                        var5 = var5 * 31 + 92;
                        this.putChar('\\');
                        var6 = var18;
                        continue;
                     }

                     if (var3 == 'b') {
                        var5 = var5 * 31 + 8;
                        this.putChar('\b');
                        var6 = var18;
                        continue;
                     }

                     if (var3 != 'f') {
                        if (var3 != 'n') {
                           if (var3 != 'r') {
                              if (var3 != 'x') {
                                 switch (var3) {
                                    case '/':
                                       var5 = var5 * 31 + 47;
                                       this.putChar('/');
                                       var6 = var18;
                                       continue;
                                    case '0':
                                       var5 = var5 * 31 + var3;
                                       this.putChar('\u0000');
                                       var6 = var18;
                                       continue;
                                    case '1':
                                       var5 = var5 * 31 + var3;
                                       this.putChar('\u0001');
                                       var6 = var18;
                                       continue;
                                    case '2':
                                       var5 = var5 * 31 + var3;
                                       this.putChar('\u0002');
                                       var6 = var18;
                                       continue;
                                    case '3':
                                       var5 = var5 * 31 + var3;
                                       this.putChar('\u0003');
                                       var6 = var18;
                                       continue;
                                    case '4':
                                       var5 = var5 * 31 + var3;
                                       this.putChar('\u0004');
                                       var6 = var18;
                                       continue;
                                    case '5':
                                       var5 = var5 * 31 + var3;
                                       this.putChar('\u0005');
                                       var6 = var18;
                                       continue;
                                    case '6':
                                       var5 = var5 * 31 + var3;
                                       this.putChar('\u0006');
                                       var6 = var18;
                                       continue;
                                    case '7':
                                       var5 = var5 * 31 + var3;
                                       this.putChar('\u0007');
                                       var6 = var18;
                                       continue;
                                    default:
                                       switch (var3) {
                                          case 't':
                                             var5 = var5 * 31 + 9;
                                             this.putChar('\t');
                                             var6 = var18;
                                             continue;
                                          case 'u':
                                             var6 = Integer.parseInt(new String(new char[]{this.next(), this.next(), this.next(), this.next()}), 16);
                                             var5 = var5 * 31 + var6;
                                             this.putChar((char)var6);
                                             var6 = var18;
                                             continue;
                                          case 'v':
                                             var5 = var5 * 31 + 11;
                                             this.putChar('\u000b');
                                             var6 = var18;
                                             continue;
                                          default:
                                             this.ch = var3;
                                             throw new JSONException("unclosed.str.lit");
                                       }
                                 }
                              } else {
                                 char var4 = this.next();
                                 this.ch = var4;
                                 var3 = this.next();
                                 this.ch = var3;
                                 int[] var21 = digits;
                                 var3 = (char)(var21[var4] * 16 + var21[var3]);
                                 var5 = var5 * 31 + var3;
                                 this.putChar(var3);
                                 var6 = var18;
                                 continue;
                              }
                           } else {
                              var5 = var5 * 31 + 13;
                              this.putChar('\r');
                              var6 = var18;
                              continue;
                           }
                        } else {
                           var5 = var5 * 31 + 10;
                           this.putChar('\n');
                           var6 = var18;
                           continue;
                        }
                     }
                  }

                  var5 = var5 * 31 + 12;
                  this.putChar('\f');
                  var6 = var18;
               } else {
                  var5 = var5 * 31 + 39;
                  this.putChar('\'');
                  var6 = var18;
               }
            } else {
               var5 = var5 * 31 + 34;
               this.putChar('"');
               var6 = var18;
            }
         } else {
            var5 = var5 * 31 + var3;
            if (!var6) {
               this.sp++;
            } else {
               int var7 = this.sp;
               char[] var8 = this.sbuf;
               if (var7 == var8.length) {
                  this.putChar(var3);
               } else {
                  this.sp = var7 + 1;
                  var8[var7] = var3;
               }
            }
         }
      }
   }

   @Override
   public final String scanSymbolUnQuoted(SymbolTable var1) {
      int var3 = this.token;
      int var2 = 0;
      if (var3 == 1 && this.pos == 0 && this.bp == 1) {
         this.bp = 0;
      }

      boolean[] var4 = IOUtils.firstIdentifierFlags;
      char var7 = this.ch;
      if (var7 >= var4.length || var4[var7]) {
         var2 = 1;
      }

      if (!var2) {
         StringBuilder var5 = new StringBuilder();
         var5.append("illegal identifier : ");
         var5.append(this.ch);
         var5.append(this.info());
         throw new JSONException(var5.toString());
      } else {
         var4 = IOUtils.identifierFlags;
         this.np = this.bp;
         this.sp = 1;
         var2 = var7;

         while (true) {
            var7 = this.next();
            if (var7 < var4.length && !var4[var7]) {
               this.ch = this.charAt(this.bp);
               this.token = 18;
               if (this.sp == 4
                  && var2 == 3392903
                  && this.charAt(this.np) == 'n'
                  && this.charAt(this.np + 1) == 'u'
                  && this.charAt(this.np + 2) == 'l'
                  && this.charAt(this.np + 3) == 'l') {
                  return null;
               }

               if (var1 == null) {
                  return this.subString(this.np, this.sp);
               }

               return this.addSymbol(this.np, this.sp, var2, var1);
            }

            var2 = var2 * 31 + var7;
            this.sp++;
         }
      }
   }

   @Override
   public String scanSymbolWithSeperator(SymbolTable var1, char var2) {
      int var4 = 0;
      this.matchStat = 0;
      int var5 = this.charAt(this.bp + 0);
      if (var5 == 110) {
         if (this.charAt(this.bp + 1) != 'u' || this.charAt(this.bp + 1 + 1) != 'l' || this.charAt(this.bp + 1 + 2) != 'l') {
            this.matchStat = -1;
            return null;
         } else if (this.charAt(this.bp + 4) == var2) {
            var2 = this.bp + 5;
            this.bp = var2;
            this.ch = this.charAt(var2);
            this.matchStat = 3;
            return null;
         } else {
            this.matchStat = -1;
            return null;
         }
      } else if (var5 != 34) {
         this.matchStat = -1;
         return null;
      } else {
         var5 = 1;

         while (true) {
            int var7 = this.bp;
            int var6 = var5 + 1;
            int var13 = this.charAt(var7 + var5);
            if (var13 == 34) {
               var7 = this.bp;
               var13 = var7 + 0 + 1;
               String var8 = this.addSymbol(var13, var7 + var6 - var13 - 1, var4, var1);
               var13 = this.bp;
               var4 = var6 + 1;

               for (char var3 = this.charAt(var13 + var6); var3 != var2; var4++) {
                  if (!isWhitespace(var3)) {
                     this.matchStat = -1;
                     return var8;
                  }

                  var3 = this.charAt(this.bp + var4);
               }

               var2 = this.bp + var4;
               this.bp = var2;
               this.ch = this.charAt(var2);
               this.matchStat = 3;
               return var8;
            }

            var4 = var4 * 31 + var13;
            if (var13 == 92) {
               this.matchStat = -1;
               return null;
            }

            var5 = var6;
         }
      }
   }

   public final void scanTrue() {
      if (this.ch == 't') {
         this.next();
         if (this.ch == 'r') {
            this.next();
            if (this.ch == 'u') {
               this.next();
               if (this.ch == 'e') {
                  this.next();
                  char var1 = this.ch;
                  if (var1 != ' '
                     && var1 != ','
                     && var1 != '}'
                     && var1 != ']'
                     && var1 != '\n'
                     && var1 != '\r'
                     && var1 != '\t'
                     && var1 != 26
                     && var1 != '\f'
                     && var1 != '\b'
                     && var1 != ':'
                     && var1 != '/') {
                     throw new JSONException("scan true error");
                  } else {
                     this.token = 6;
                  }
               } else {
                  throw new JSONException("error parse true");
               }
            } else {
               throw new JSONException("error parse true");
            }
         } else {
            throw new JSONException("error parse true");
         }
      } else {
         throw new JSONException("error parse true");
      }
   }

   public final int scanType(String var1) {
      int var3 = 0;
      this.matchStat = 0;
      char[] var6 = typeFieldName;
      if (!this.charArrayCompare(var6)) {
         return -2;
      } else {
         int var5 = this.bp + var6.length;

         int var4;
         for (var4 = var1.length(); var3 < var4; var3++) {
            if (var1.charAt(var3) != this.charAt(var5 + var3)) {
               return -1;
            }
         }

         var3 = var5 + var4;
         if (this.charAt(var3) != '"') {
            return -1;
         } else {
            var4 = var3 + 1;
            char var2 = this.charAt(var4);
            this.ch = var2;
            if (var2 == ',') {
               var3 = var4 + 1;
               this.ch = this.charAt(var3);
               this.bp = var3;
               this.token = 16;
               return 3;
            } else {
               var3 = var4;
               if (var2 == '}') {
                  var3 = var4 + 1;
                  var2 = this.charAt(var3);
                  this.ch = var2;
                  if (var2 == ',') {
                     this.token = 16;
                     this.ch = this.charAt(++var3);
                  } else if (var2 == ']') {
                     this.token = 15;
                     this.ch = this.charAt(++var3);
                  } else if (var2 == '}') {
                     this.token = 13;
                     this.ch = this.charAt(++var3);
                  } else {
                     if (var2 != 26) {
                        return -1;
                     }

                     this.token = 20;
                  }

                  this.matchStat = 4;
               }

               this.bp = var3;
               return this.matchStat;
            }
         }
      }
   }

   @Override
   public String scanTypeName(SymbolTable var1) {
      return null;
   }

   public UUID scanUUID(char var1) {
      this.matchStat = 0;
      var1 = this.charAt(this.bp + 0);
      UUID var9;
      char var41;
      if (var1 == '"') {
         int var3 = this.indexOf('"', this.bp + 1);
         if (var3 == -1) {
            throw new JSONException("unclosed str");
         }

         int var4 = this.bp + 1;
         var1 = var3 - var4;
         if (var1 == 36) {
            var1 = 0;

            long var5;
            for (var5 = 0L; var1 < 8; var1++) {
               var41 = this.charAt(var4 + var1);
               if (var41 >= '0' && var41 <= '9') {
                  var41 -= 48;
               } else {
                  if (var41 >= 'a' && var41 <= 'f') {
                     var41 -= 97;
                  } else {
                     if (var41 < 'A' || var41 > 'F') {
                        this.matchStat = -2;
                        return null;
                     }

                     var41 -= 65;
                  }

                  var41 += 10;
               }

               var5 = var5 << 4 | (long)var41;
            }

            for (int var13 = 9; var13 < 13; var13++) {
               int var28 = this.charAt(var4 + var13);
               if (var28 >= 48 && var28 <= 57) {
                  var28 -= 48;
               } else {
                  if (var28 >= 97 && var28 <= 102) {
                     var28 -= 97;
                  } else {
                     if (var28 < 65 || var28 > 70) {
                        this.matchStat = -2;
                        return null;
                     }

                     var28 -= 65;
                  }

                  var28 += 10;
               }

               var5 = var5 << 4 | (long)var28;
            }

            var1 = 14;

            long var7;
            for (var7 = var5; var1 < 18; var1++) {
               int var31 = this.charAt(var4 + var1);
               if (var31 >= 48 && var31 <= 57) {
                  var31 -= 48;
               } else {
                  if (var31 >= 97 && var31 <= 102) {
                     var31 -= 97;
                  } else {
                     if (var31 < 65 || var31 > 70) {
                        this.matchStat = -2;
                        return null;
                     }

                     var31 -= 65;
                  }

                  var31 += 10;
               }

               var7 = var7 << 4 | (long)var31;
            }

            var1 = 19;

            for (var5 = 0L; var1 < 23; var1++) {
               int var34 = this.charAt(var4 + var1);
               if (var34 >= 48 && var34 <= 57) {
                  var34 -= 48;
               } else {
                  if (var34 >= 97 && var34 <= 102) {
                     var34 -= 97;
                  } else {
                     if (var34 < 65 || var34 > 70) {
                        this.matchStat = -2;
                        return null;
                     }

                     var34 -= 65;
                  }

                  var34 += 10;
               }

               var5 = var5 << 4 | (long)var34;
            }

            for (int var16 = 24; var16 < 36; var16++) {
               int var37 = this.charAt(var4 + var16);
               if (var37 >= 48 && var37 <= 57) {
                  var37 -= 48;
               } else {
                  if (var37 >= 97 && var37 <= 102) {
                     var37 -= 97;
                  } else {
                     if (var37 < 65 || var37 > 70) {
                        this.matchStat = -2;
                        return null;
                     }

                     var37 -= 65;
                  }

                  var37 += 10;
               }

               var5 = var5 << 4 | (long)var37;
            }

            var9 = new UUID(var7, var5);
            var41 = this.bp;
            var3 = 1 + var3 - (var41 + 1) + 1;
            var1 = var3 + 1;
            var41 = this.charAt(var41 + var3);
         } else {
            if (var1 != 32) {
               this.matchStat = -1;
               return null;
            }

            var1 = 0;

            long var53;
            for (var53 = 0L; var1 < 16; var1++) {
               int var42 = this.charAt(var4 + var1);
               if (var42 >= 48 && var42 <= 57) {
                  var42 -= 48;
               } else {
                  if (var42 >= 97 && var42 <= 102) {
                     var42 -= 97;
                  } else {
                     if (var42 < 65 || var42 > 70) {
                        this.matchStat = -2;
                        return null;
                     }

                     var42 -= 65;
                  }

                  var42 += 10;
               }

               var53 = var53 << 4 | (long)var42;
            }

            var41 = 16;

            long var54;
            for (var54 = 0L; var41 < 32; var41++) {
               int var19 = this.charAt(var4 + var41);
               if (var19 >= 48 && var19 <= 57) {
                  var19 -= 48;
               } else if (var19 >= 97 && var19 <= 102) {
                  var19 = var19 - 97 + 10;
               } else {
                  if (var19 < 65 || var19 > 70) {
                     this.matchStat = -2;
                     return null;
                  }

                  var19 = var19 - 65 + 10;
               }

               var54 = var54 << 4 | (long)var19;
            }

            var9 = new UUID(var53, var54);
            var41 = this.bp;
            var3 = 1 + var3 - (var41 + 1) + 1;
            var1 = var3 + 1;
            var41 = this.charAt(var41 + var3);
         }
      } else {
         if (var1 != 'n' || this.charAt(this.bp + 1) != 'u' || this.charAt(this.bp + 2) != 'l' || this.charAt(this.bp + 3) != 'l') {
            this.matchStat = -1;
            return null;
         }

         var41 = this.bp;
         var1 = 5;
         var41 = this.charAt(var41 + 4);
         var9 = null;
      }

      if (var41 == 44) {
         var1 = this.bp + var1;
         this.bp = var1;
         this.ch = this.charAt(var1);
         this.matchStat = 3;
         return var9;
      } else if (var41 == 93) {
         int var51 = this.bp;
         var41 = var1 + 1;
         int var21 = this.charAt(var51 + var1);
         if (var21 == 44) {
            this.token = 16;
            var21 = this.bp + var41;
            this.bp = var21;
            this.ch = this.charAt(var21);
         } else if (var21 == 93) {
            this.token = 15;
            var21 = this.bp + var41;
            this.bp = var21;
            this.ch = this.charAt(var21);
         } else if (var21 == 125) {
            this.token = 13;
            var21 = this.bp + var41;
            this.bp = var21;
            this.ch = this.charAt(var21);
         } else {
            if (var21 != 26) {
               this.matchStat = -1;
               return null;
            }

            this.token = 20;
            this.bp += var41 - 1;
            this.ch = 26;
         }

         this.matchStat = 4;
         return var9;
      } else {
         this.matchStat = -1;
         return null;
      }
   }

   public boolean seekArrayToItem(int var1) {
      throw new UnsupportedOperationException();
   }

   public int seekObjectToField(long var1, boolean var3) {
      throw new UnsupportedOperationException();
   }

   public int seekObjectToField(long[] var1) {
      throw new UnsupportedOperationException();
   }

   public int seekObjectToFieldDeepScan(long var1) {
      throw new UnsupportedOperationException();
   }

   @Override
   public void setFeatures(int var1) {
      this.features = var1;
   }

   @Override
   public void setLocale(Locale var1) {
      this.locale = var1;
   }

   @Override
   public void setTimeZone(TimeZone var1) {
      this.timeZone = var1;
   }

   public void setToken(int var1) {
      this.token = var1;
   }

   public void skipArray() {
      throw new UnsupportedOperationException();
   }

   protected void skipComment() {
      this.next();
      char var1 = this.ch;
      if (var1 != '/') {
         if (var1 == '*') {
            this.next();

            while (true) {
               var1 = this.ch;
               if (var1 == 26) {
                  return;
               }

               if (var1 == '*') {
                  this.next();
                  if (this.ch == '/') {
                     this.next();
                     return;
                  }
               } else {
                  this.next();
               }
            }
         } else {
            throw new JSONException("invalid comment");
         }
      } else {
         do {
            this.next();
            var1 = this.ch;
            if (var1 == '\n') {
               this.next();
               return;
            }
         } while (var1 != 26);
      }
   }

   public void skipObject() {
      throw new UnsupportedOperationException();
   }

   public void skipObject(boolean var1) {
      throw new UnsupportedOperationException();
   }

   @Override
   public final void skipWhitespace() {
      while (true) {
         char var1 = this.ch;
         if (var1 <= '/') {
            if (var1 == ' ' || var1 == '\r' || var1 == '\n' || var1 == '\t' || var1 == '\f' || var1 == '\b') {
               this.next();
               continue;
            }

            if (var1 == '/') {
               this.skipComment();
               continue;
            }
         }

         return;
      }
   }

   public final String stringDefaultValue() {
      return this.stringDefaultValue;
   }

   @Override
   public abstract String stringVal();

   public abstract String subString(int var1, int var2);

   protected abstract char[] sub_chars(int var1, int var2);

   @Override
   public final int token() {
      return this.token;
   }

   @Override
   public final String tokenName() {
      return JSONToken.name(this.token);
   }
}
