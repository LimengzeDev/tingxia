package com.hp.hpl.sparta.xpath;

import java.io.IOException;
import java.io.Reader;

public class SimpleStreamTokenizer {
   private static final int QUOTE = -6;
   public static final int TT_EOF = -1;
   public static final int TT_NUMBER = -2;
   public static final int TT_WORD = -3;
   private static final int WHITESPACE = -5;
   private final StringBuffer buf_;
   private final int[] charType_;
   private char inQuote_;
   private int nextType_;
   public int nval;
   private boolean pushedBack_;
   private final Reader reader_;
   public String sval;
   public int ttype = Integer.MIN_VALUE;

   public SimpleStreamTokenizer(Reader var1) throws IOException {
      this.nval = Integer.MIN_VALUE;
      this.sval = "";
      this.buf_ = new StringBuffer();
      this.charType_ = new int[256];
      char var2 = 0;
      this.pushedBack_ = false;
      this.inQuote_ = 0;
      this.reader_ = var1;

      while (true) {
         int[] var3 = this.charType_;
         if (var2 >= var3.length) {
            this.nextToken();
            return;
         }

         if (('A' > var2 || var2 > 'Z') && ('a' > var2 || var2 > 'z') && var2 != '-') {
            if ('0' <= var2 && var2 <= '9') {
               var3[var2] = -2;
            } else if (var2 >= 0 && var2 <= ' ') {
               var3[var2] = -5;
            } else {
               var3[var2] = var2;
            }
         } else {
            var3[var2] = -3;
         }

         var2++;
      }
   }

   public int nextToken() throws IOException {
      if (this.pushedBack_) {
         this.pushedBack_ = false;
         return this.ttype;
      } else {
         this.ttype = this.nextType_;

         int var8;
         do {
            int var3 = 0;

            int var1;
            boolean var4;
            int var5;
            char var6;
            do {
               var5 = this.reader_.read();
               if (var5 == -1) {
                  if (this.inQuote_ != 0) {
                     throw new IOException("Unterminated quote");
                  }

                  var1 = -1;
               } else {
                  var1 = this.charType_[var5];
               }

               var6 = this.inQuote_;
               if (var6 == 0 && var1 == -5) {
                  var4 = true;
               } else {
                  var4 = false;
               }

               if (!var3 && !var4) {
                  var8 = (boolean)0;
               } else {
                  var8 = (boolean)1;
               }

               var3 = var8;
            } while (var4);

            if (var1 == 39 || var1 == 34) {
               if (var6 == 0) {
                  this.inQuote_ = (char)var1;
               } else if (var6 == var1) {
                  this.inQuote_ = 0;
               }
            }

            var3 = this.inQuote_;
            if (var3 != 0) {
               var1 = var3;
            }

            label116: {
               if (!var8) {
                  var8 = this.ttype;
                  if ((var8 < -1 || var8 == 39 || var8 == 34) && var8 == var1) {
                     var8 = 0;
                     break label116;
                  }
               }

               var8 = 1;
            }

            if (var8) {
               var3 = this.ttype;
               if (var3 != -3) {
                  if (var3 != -2) {
                     if (var3 == 34 || var3 == 39) {
                        this.sval = this.buf_.toString().substring(1, this.buf_.length() - 1);
                        this.buf_.setLength(0);
                     }
                  } else {
                     this.nval = Integer.parseInt(this.buf_.toString());
                     this.buf_.setLength(0);
                  }
               } else {
                  this.sval = this.buf_.toString();
                  this.buf_.setLength(0);
               }

               if (var1 != -5) {
                  if (var1 == -6) {
                     var3 = var5;
                  } else {
                     var3 = var1;
                  }

                  this.nextType_ = var3;
               }
            }

            if (var1 == -3 || var1 == -2 || var1 == 34 || var1 == 39) {
               this.buf_.append((char)var5);
            }
         } while (!var8);

         return this.ttype;
      }
   }

   public void ordinaryChar(char var1) {
      this.charType_[var1] = var1;
   }

   public void pushBack() {
      this.pushedBack_ = true;
   }

   @Override
   public String toString() {
      int var1 = this.ttype;
      if (var1 != -3) {
         if (var1 == -2) {
            return Integer.toString(this.nval);
         }

         if (var1 == -1) {
            return "(EOF)";
         }

         if (var1 != 34) {
            if (var1 != 39) {
               StringBuilder var4 = new StringBuilder();
               var4.append("'");
               var4.append((char)this.ttype);
               var4.append("'");
               return var4.toString();
            }

            StringBuilder var3 = new StringBuilder();
            var3.append("'");
            var3.append(this.sval);
            var3.append("'");
            return var3.toString();
         }
      }

      StringBuilder var2 = new StringBuilder();
      var2.append("\"");
      var2.append(this.sval);
      var2.append("\"");
      return var2.toString();
   }

   public void wordChars(char var1, char var2) {
      while (var1 <= var2) {
         this.charType_[var1] = -3;
         var1++;
      }
   }
}
