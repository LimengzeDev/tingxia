package com.google.gson;

import com.google.gson.internal.LazilyParsedNumber;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.MalformedJsonException;
import java.io.IOException;
import java.math.BigDecimal;

public enum ToNumberPolicy implements ToNumberStrategy {
   BIG_DECIMAL,
   DOUBLE,
   LAZILY_PARSED_NUMBER,
   LONG_OR_DOUBLE;
   private static final ToNumberPolicy[] $VALUES;

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      ToNumberPolicy var0 = new ToNumberPolicy() {
         public Double readNumber(JsonReader var1) throws IOException {
            return var1.nextDouble();
         }
      };
      DOUBLE = var0;
      ToNumberPolicy var2 = new ToNumberPolicy() {
         @Override
         public Number readNumber(JsonReader var1) throws IOException {
            return new LazilyParsedNumber(var1.nextString());
         }
      };
      LAZILY_PARSED_NUMBER = var2;
      ToNumberPolicy var3 = new ToNumberPolicy() {
         @Override
         public Number readNumber(JsonReader var1) throws IOException, JsonParseException {
            String var4 = var1.nextString();

            long var2;
            try {
               var2 = Long.parseLong(var4);
            } catch (NumberFormatException var9) {
               try {
                  Double var10 = Double.valueOf(var4);
                  if ((var10.isInfinite() || var10.isNaN()) && !var1.isLenient()) {
                     StringBuilder var7 = new StringBuilder();
                     var7.append("JSON forbids NaN and infinities: ");
                     var7.append(var10);
                     var7.append("; at path ");
                     var7.append(var1.getPreviousPath());
                     MalformedJsonException var5 = new MalformedJsonException(var7.toString());
                     throw var5;
                  }

                  return var10;
               } catch (NumberFormatException var8) {
                  StringBuilder var6 = new StringBuilder();
                  var6.append("Cannot parse ");
                  var6.append(var4);
                  var6.append("; at path ");
                  var6.append(var1.getPreviousPath());
                  throw new JsonParseException(var6.toString(), var8);
               }
            }

            return var2;
         }
      };
      LONG_OR_DOUBLE = var3;
      ToNumberPolicy var1 = new ToNumberPolicy() {
         public BigDecimal readNumber(JsonReader var1) throws IOException {
            String var2 = var1.nextString();

            try {
               return new BigDecimal(var2);
            } catch (NumberFormatException var5) {
               StringBuilder var4 = new StringBuilder();
               var4.append("Cannot parse ");
               var4.append(var2);
               var4.append("; at path ");
               var4.append(var1.getPreviousPath());
               throw new JsonParseException(var4.toString(), var5);
            }
         }
      };
      BIG_DECIMAL = var1;
      $VALUES = new ToNumberPolicy[]{var0, var2, var3, var1};
   }

   private ToNumberPolicy() {
   }
}
