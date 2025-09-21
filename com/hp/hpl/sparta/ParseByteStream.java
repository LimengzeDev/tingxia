package com.hp.hpl.sparta;

import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.UnsupportedEncodingException;

class ParseByteStream implements ParseSource {
   private ParseCharStream parseSource_;

   public ParseByteStream(String var1, InputStream var2, ParseLog var3, String var4, ParseHandler var5) throws ParseException, IOException {
      if (var3 == null) {
         var3 = DEFAULT_LOG;
      }

      if (var2.markSupported()) {
         var2.mark(MAXLOOKAHEAD);
         byte[] var7 = new byte[4];
         int var6 = var2.read(var7);
         if (var4 == null) {
            var4 = guessEncoding(var1, var7, var6, var3);
         }

         try {
            var2.reset();
            InputStreamReader var20 = new InputStreamReader(var2, fixEncoding(var4));

            try {
               ParseCharStream var19 = new ParseCharStream(var1, var20, var3, var4, var5);
               this.parseSource_ = var19;
            } catch (IOException var11) {
               StringBuilder var16 = new StringBuilder();
               var16.append("Problem reading with assumed encoding of ");
               var16.append(var4);
               var16.append(" so restarting with ");
               var16.append("euc-jp");
               var3.note(var16.toString(), var1, 1);
               var2.reset();

               try {
                  var20 = new InputStreamReader(var2, fixEncoding("euc-jp"));
               } catch (UnsupportedEncodingException var10) {
                  StringBuilder var17 = new StringBuilder();
                  var17.append("\"");
                  var17.append("euc-jp");
                  var17.append("\" is not a supported encoding");
                  ParseException var21 = new ParseException(var3, var1, 1, 0, "euc-jp", var17.toString());
                  throw var21;
               }

               ParseCharStream var18 = new ParseCharStream(var1, var20, var3, null, var5);
               this.parseSource_ = var18;
            }
         } catch (EncodingMismatchException var12) {
            String var15 = var12.getDeclaredEncoding();
            StringBuilder var8 = new StringBuilder();
            var8.append("Encoding declaration of ");
            var8.append(var15);
            var8.append(" is different that assumed ");
            var8.append(var4);
            var8.append(" so restarting the parsing with the new encoding");
            var3.note(var8.toString(), var1, 1);
            var2.reset();

            try {
               var14 = new InputStreamReader(var2, fixEncoding(var15));
            } catch (UnsupportedEncodingException var9) {
               StringBuilder var13 = new StringBuilder();
               var13.append("\"");
               var13.append(var15);
               var13.append("\" is not a supported encoding");
               throw new ParseException(var3, var1, 1, 0, var15, var13.toString());
            }

            this.parseSource_ = new ParseCharStream(var1, var14, var3, null, var5);
         }
      } else {
         throw new Error("Precondition violation: the InputStream passed to ParseByteStream must support mark");
      }
   }

   private static boolean equals(byte[] var0, int var1) {
      boolean var3 = false;
      boolean var2 = var3;
      if (var0[0] == (byte)(var1 >>> 24)) {
         var2 = var3;
         if (var0[1] == (byte)(var1 >>> 16 & 0xFF)) {
            var2 = var3;
            if (var0[2] == (byte)(var1 >>> 8 & 0xFF)) {
               var2 = var3;
               if (var0[3] == (byte)(var1 & 0xFF)) {
                  var2 = true;
               }
            }
         }
      }

      return var2;
   }

   private static boolean equals(byte[] var0, short var1) {
      boolean var3 = false;
      boolean var2 = var3;
      if (var0[0] == (byte)(var1 >>> 8)) {
         var2 = var3;
         if (var0[1] == (byte)(var1 & 255)) {
            var2 = true;
         }
      }

      return var2;
   }

   private static String fixEncoding(String var0) {
      String var1 = var0;
      if (var0.toLowerCase().equals("utf8")) {
         var1 = "UTF-8";
      }

      return var1;
   }

   private static String guessEncoding(String var0, byte[] var1, int var2, ParseLog var3) throws IOException {
      String var4;
      label68: {
         if (var2 != 4) {
            if (var2 <= 0) {
               var4 = "no characters in input";
            } else {
               StringBuilder var7 = new StringBuilder();
               var7.append("less than 4 characters in input: \"");
               var7.append(new String(var1, 0, var2));
               var7.append("\"");
               var4 = var7.toString();
            }

            var3.error(var4, var0, 1);
         } else {
            label67: {
               if (!equals(var1, 65279)
                  && !equals(var1, -131072)
                  && !equals(var1, 65534)
                  && !equals(var1, -16842752)
                  && !equals(var1, 60)
                  && !equals(var1, 1006632960)
                  && !equals(var1, 15360)
                  && !equals(var1, 3932160)) {
                  if (equals(var1, 3932223)) {
                     var4 = "UTF-16BE";
                     break label68;
                  }

                  if (equals(var1, 1006649088)) {
                     var4 = "UTF-16LE";
                     break label68;
                  }

                  if (equals(var1, 1010792557)) {
                     break label67;
                  }

                  if (equals(var1, 1282385812)) {
                     var4 = "EBCDIC";
                     break label68;
                  }

                  if (!equals(var1, (short)-2) && !equals(var1, (short)-257)) {
                     break label67;
                  }

                  var4 = "UTF-16";
                  break label68;
               }

               var4 = "UCS-4";
               break label68;
            }
         }

         var4 = "UTF-8";
      }

      if (!var4.equals("UTF-8")) {
         StringBuilder var5 = new StringBuilder();
         var5.append("From start ");
         var5.append(hex(var1[0]));
         var5.append(" ");
         var5.append(hex(var1[1]));
         var5.append(" ");
         var5.append(hex(var1[2]));
         var5.append(" ");
         var5.append(hex(var1[3]));
         var5.append(" deduced encoding = ");
         var5.append(var4);
         var3.note(var5.toString(), var0, 1);
      }

      return var4;
   }

   private static String hex(byte var0) {
      String var2 = Integer.toHexString(var0);
      var0 = var2.length();
      if (var0 != 1) {
         String var4 = var2;
         if (var0 != 2) {
            var4 = var2.substring(var2.length() - 2);
         }

         return var4;
      } else {
         StringBuilder var1 = new StringBuilder();
         var1.append("0");
         var1.append(var2);
         return var1.toString();
      }
   }

   @Override
   public int getLineNumber() {
      return this.parseSource_.getLineNumber();
   }

   @Override
   public String getSystemId() {
      return this.parseSource_.getSystemId();
   }

   @Override
   public String toString() {
      return this.parseSource_.toString();
   }
}
