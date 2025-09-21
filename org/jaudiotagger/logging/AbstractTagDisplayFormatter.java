package org.jaudiotagger.logging;

import java.util.HashMap;

public abstract class AbstractTagDisplayFormatter {
   private static HashMap<String, String> hexBinaryMap;
   protected int level;

   static {
      HashMap var0 = new HashMap();
      hexBinaryMap = var0;
      var0.put("0", "0000");
      hexBinaryMap.put("1", "0001");
      hexBinaryMap.put("2", "0010");
      hexBinaryMap.put("3", "0011");
      hexBinaryMap.put("4", "0100");
      hexBinaryMap.put("5", "0101");
      hexBinaryMap.put("6", "0110");
      hexBinaryMap.put("7", "0111");
      hexBinaryMap.put("8", "1000");
      hexBinaryMap.put("9", "1001");
      hexBinaryMap.put("a", "1010");
      hexBinaryMap.put("b", "1011");
      hexBinaryMap.put("c", "1100");
      hexBinaryMap.put("d", "1101");
      hexBinaryMap.put("e", "1110");
      hexBinaryMap.put("f", "1111");
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   public static String displayAsBinary(byte var0) {
      String var2 = "";
      String var1 = Integer.toHexString(var0);

      label45: {
         label56: {
            try {
               if (var1.length() == 8) {
                  var2 = var1.substring(6, 7);
                  var1 = var1.substring(7, 8);
                  break label45;
               }
            } catch (StringIndexOutOfBoundsException var7) {
               boolean var10001 = false;
               return "";
            }

            try {
               if (var1.length() == 2) {
                  var2 = var1.substring(0, 1);
                  var1 = var1.substring(1, 2);
                  break label45;
               }
            } catch (StringIndexOutOfBoundsException var6) {
               boolean var9 = false;
               return "";
            }

            try {
               if (var1.length() != 1) {
                  break label56;
               }
            } catch (StringIndexOutOfBoundsException var5) {
               boolean var10 = false;
               return "";
            }

            var2 = "0";

            try {
               var1 = var1.substring(0, 1);
               break label45;
            } catch (StringIndexOutOfBoundsException var4) {
               boolean var11 = false;
               return "";
            }
         }

         var1 = "";
      }

      StringBuilder var3 = new StringBuilder();
      var3.append(hexBinaryMap.get(var2));
      var3.append(hexBinaryMap.get(var1));
      return var3.toString();
   }

   public abstract void addElement(String var1, int var2);

   public abstract void addElement(String var1, String var2);

   public abstract void addElement(String var1, boolean var2);

   public abstract void closeHeadingElement(String var1);

   public abstract void openHeadingElement(String var1, int var2);

   public abstract void openHeadingElement(String var1, String var2);

   public abstract void openHeadingElement(String var1, boolean var2);

   @Override
   public abstract String toString();
}
