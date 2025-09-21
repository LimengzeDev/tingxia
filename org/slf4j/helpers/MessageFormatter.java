package org.slf4j.helpers;

import java.util.HashMap;
import java.util.Map;

public final class MessageFormatter {
   static final char DELIM_START = '{';
   static final char DELIM_STOP = '}';
   static final String DELIM_STR = "{}";
   private static final char ESCAPE_CHAR = '\\';

   public static final FormattingTuple arrayFormat(String var0, Object[] var1) {
      Throwable var3 = getThrowableCandidate(var1);
      Object[] var2 = var1;
      if (var3 != null) {
         var2 = trimmedCopy(var1);
      }

      return arrayFormat(var0, var2, var3);
   }

   public static final FormattingTuple arrayFormat(String var0, Object[] var1, Throwable var2) {
      if (var0 == null) {
         return new FormattingTuple(null, var1, var2);
      } else if (var1 == null) {
         return new FormattingTuple(var0);
      } else {
         StringBuilder var6 = new StringBuilder(var0.length() + 50);
         int var3 = 0;

         int var4;
         for (var4 = 0; var3 < var1.length; var3++) {
            int var5 = var0.indexOf("{}", var4);
            if (var5 == -1) {
               if (var4 == 0) {
                  return new FormattingTuple(var0, var1, var2);
               }

               var6.append(var0, var4, var0.length());
               return new FormattingTuple(var6.toString(), var1, var2);
            }

            if (isEscapedDelimeter(var0, var5)) {
               if (!isDoubleEscaped(var0, var5)) {
                  var3--;
                  var6.append(var0, var4, var5 - 1);
                  var6.append('{');
                  var4 = var5 + 1;
                  continue;
               }

               var6.append(var0, var4, var5 - 1);
               deeplyAppendParameter(var6, var1[var3], new HashMap<>());
            } else {
               var6.append(var0, var4, var5);
               deeplyAppendParameter(var6, var1[var3], new HashMap<>());
            }

            var4 = var5 + 2;
         }

         var6.append(var0, var4, var0.length());
         return new FormattingTuple(var6.toString(), var1, var2);
      }
   }

   private static void booleanArrayAppend(StringBuilder var0, boolean[] var1) {
      var0.append('[');
      int var3 = var1.length;

      for (int var2 = 0; var2 < var3; var2++) {
         var0.append(var1[var2]);
         if (var2 != var3 - 1) {
            var0.append(", ");
         }
      }

      var0.append(']');
   }

   private static void byteArrayAppend(StringBuilder var0, byte[] var1) {
      var0.append('[');
      int var3 = var1.length;

      for (int var2 = 0; var2 < var3; var2++) {
         var0.append(var1[var2]);
         if (var2 != var3 - 1) {
            var0.append(", ");
         }
      }

      var0.append(']');
   }

   private static void charArrayAppend(StringBuilder var0, char[] var1) {
      var0.append('[');
      int var3 = var1.length;

      for (int var2 = 0; var2 < var3; var2++) {
         var0.append(var1[var2]);
         if (var2 != var3 - 1) {
            var0.append(", ");
         }
      }

      var0.append(']');
   }

   private static void deeplyAppendParameter(StringBuilder var0, Object var1, Map<Object[], Object> var2) {
      if (var1 == null) {
         var0.append("null");
      } else {
         if (!var1.getClass().isArray()) {
            safeObjectAppend(var0, var1);
         } else if (var1 instanceof boolean[]) {
            booleanArrayAppend(var0, (boolean[])var1);
         } else if (var1 instanceof byte[]) {
            byteArrayAppend(var0, (byte[])var1);
         } else if (var1 instanceof char[]) {
            charArrayAppend(var0, (char[])var1);
         } else if (var1 instanceof short[]) {
            shortArrayAppend(var0, (short[])var1);
         } else if (var1 instanceof int[]) {
            intArrayAppend(var0, (int[])var1);
         } else if (var1 instanceof long[]) {
            longArrayAppend(var0, (long[])var1);
         } else if (var1 instanceof float[]) {
            floatArrayAppend(var0, (float[])var1);
         } else if (var1 instanceof double[]) {
            doubleArrayAppend(var0, (double[])var1);
         } else {
            objectArrayAppend(var0, (Object[])var1, var2);
         }
      }
   }

   private static void doubleArrayAppend(StringBuilder var0, double[] var1) {
      var0.append('[');
      int var3 = var1.length;

      for (int var2 = 0; var2 < var3; var2++) {
         var0.append(var1[var2]);
         if (var2 != var3 - 1) {
            var0.append(", ");
         }
      }

      var0.append(']');
   }

   private static void floatArrayAppend(StringBuilder var0, float[] var1) {
      var0.append('[');
      int var3 = var1.length;

      for (int var2 = 0; var2 < var3; var2++) {
         var0.append(var1[var2]);
         if (var2 != var3 - 1) {
            var0.append(", ");
         }
      }

      var0.append(']');
   }

   public static final FormattingTuple format(String var0, Object var1) {
      return arrayFormat(var0, new Object[]{var1});
   }

   public static final FormattingTuple format(String var0, Object var1, Object var2) {
      return arrayFormat(var0, new Object[]{var1, var2});
   }

   static final Throwable getThrowableCandidate(Object[] var0) {
      if (var0 != null && ((Object[])var0).length != 0) {
         var0 = ((Object[])var0)[((Object[])var0).length - 1];
         if (var0 instanceof Throwable) {
            return (Throwable)var0;
         }
      }

      return null;
   }

   private static void intArrayAppend(StringBuilder var0, int[] var1) {
      var0.append('[');
      int var3 = var1.length;

      for (int var2 = 0; var2 < var3; var2++) {
         var0.append(var1[var2]);
         if (var2 != var3 - 1) {
            var0.append(", ");
         }
      }

      var0.append(']');
   }

   static final boolean isDoubleEscaped(String var0, int var1) {
      return var1 >= 2 && var0.charAt(var1 - 2) == '\\';
   }

   static final boolean isEscapedDelimeter(String var0, int var1) {
      return var1 == 0 ? false : var0.charAt(var1 - 1) == '\\';
   }

   private static void longArrayAppend(StringBuilder var0, long[] var1) {
      var0.append('[');
      int var3 = var1.length;

      for (int var2 = 0; var2 < var3; var2++) {
         var0.append(var1[var2]);
         if (var2 != var3 - 1) {
            var0.append(", ");
         }
      }

      var0.append(']');
   }

   private static void objectArrayAppend(StringBuilder var0, Object[] var1, Map<Object[], Object> var2) {
      var0.append('[');
      if (!var2.containsKey(var1)) {
         var2.put(var1, null);
         int var4 = var1.length;

         for (int var3 = 0; var3 < var4; var3++) {
            deeplyAppendParameter(var0, var1[var3], var2);
            if (var3 != var4 - 1) {
               var0.append(", ");
            }
         }

         var2.remove(var1);
      } else {
         var0.append("...");
      }

      var0.append(']');
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static void safeObjectAppend(StringBuilder var0, Object var1) {
      try {
         var0.append(var1.toString());
      } catch (Throwable var5) {
         StringBuilder var2 = new StringBuilder();
         var2.append("SLF4J: Failed toString() invocation on an object of type [");
         var2.append(var1.getClass().getName());
         var2.append("]");
         Util.report(var2.toString(), var5);
         var0.append("[FAILED toString()]");
         return;
      }
   }

   private static void shortArrayAppend(StringBuilder var0, short[] var1) {
      var0.append('[');
      int var3 = var1.length;

      for (int var2 = 0; var2 < var3; var2++) {
         var0.append(var1[var2]);
         if (var2 != var3 - 1) {
            var0.append(", ");
         }
      }

      var0.append(']');
   }

   private static Object[] trimmedCopy(Object[] var0) {
      if (var0 != null && var0.length != 0) {
         int var1 = var0.length - 1;
         Object[] var2 = new Object[var1];
         System.arraycopy(var0, 0, var2, 0, var1);
         return var2;
      } else {
         throw new IllegalStateException("non-sensical empty or null argument array");
      }
   }
}
