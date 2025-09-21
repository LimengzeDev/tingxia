package org.jaudiotagger.logging;

public class Hex {
   public static String asHex(byte var0) {
      StringBuilder var1 = new StringBuilder();
      var1.append("0x");
      var1.append(Integer.toHexString(var0));
      return var1.toString();
   }

   public static String asHex(long var0) {
      StringBuilder var2 = new StringBuilder();
      var2.append("0x");
      var2.append(Long.toHexString(var0));
      return var2.toString();
   }
}
