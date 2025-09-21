package org.jaudiotagger.tag.id3;

import java.lang.reflect.InvocationTargetException;
import java.util.Objects;
import java.util.logging.Logger;
import org.jaudiotagger.tag.TagException;

public class ID3Tags {
   public static Logger logger = Logger.getLogger("org.jaudiotagger.tag.id3");

   private ID3Tags() {
   }

   public static String convertFrameID22To23(String var0) {
      return var0.length() < 3 ? null : ID3Frames.convertv22Tov23.get((String)var0.subSequence(0, 3));
   }

   public static String convertFrameID22To24(String var0) {
      if (var0.length() < 3) {
         return null;
      } else {
         String var1 = ID3Frames.convertv22Tov23.get(var0.substring(0, 3));
         if (var1 != null) {
            var0 = ID3Frames.convertv23Tov24.get(var1);
            if (var0 == null) {
               return ID3v24Frames.getInstanceOf().getIdToValueMap().get(var1) != null ? var1 : null;
            } else {
               return var0;
            }
         } else {
            return null;
         }
      }
   }

   public static String convertFrameID23To22(String var0) {
      if (var0.length() < 4) {
         return null;
      } else {
         return ID3v23Frames.getInstanceOf().getIdToValueMap().containsKey(var0) ? ID3Frames.convertv23Tov22.get(var0.substring(0, 4)) : null;
      }
   }

   public static String convertFrameID23To24(String var0) {
      if (var0.length() < 4) {
         return null;
      } else if (ID3v23Frames.getInstanceOf().getIdToValueMap().containsKey(var0)) {
         return ID3v24Frames.getInstanceOf().getIdToValueMap().containsKey(var0) ? var0 : ID3Frames.convertv23Tov24.get(var0.substring(0, 4));
      } else {
         return null;
      }
   }

   public static String convertFrameID24To23(String var0) {
      if (var0.length() < 4) {
         return null;
      } else {
         String var1 = ID3Frames.convertv24Tov23.get(var0);
         if (var1 != null || !ID3v23Frames.getInstanceOf().getIdToValueMap().containsKey(var0)) {
            var0 = var1;
         }

         return var0;
      }
   }

   public static Object copyObject(Object var0) {
      if (var0 == null) {
         return null;
      } else {
         try {
            Class var8 = var0.getClass();
            return var0.getClass().getConstructor(var8).newInstance(var0);
         } catch (NoSuchMethodException var2) {
            StringBuilder var7 = new StringBuilder();
            var7.append("NoSuchMethodException: Error finding constructor to create copy:");
            var7.append(var0.getClass().getName());
            throw new IllegalArgumentException(var7.toString());
         } catch (IllegalAccessException var3) {
            StringBuilder var6 = new StringBuilder();
            var6.append("IllegalAccessException: No access to run constructor to create copy");
            var6.append(var0.getClass().getName());
            throw new IllegalArgumentException(var6.toString());
         } catch (InstantiationException var4) {
            StringBuilder var1 = new StringBuilder();
            var1.append("InstantiationException: Unable to instantiate constructor to copy");
            var1.append(var0.getClass().getName());
            throw new IllegalArgumentException(var1.toString());
         } catch (InvocationTargetException var5) {
            if (!(var5.getCause() instanceof Error)) {
               if (var5.getCause() instanceof RuntimeException) {
                  throw (RuntimeException)var5.getCause();
               } else {
                  throw new IllegalArgumentException("InvocationTargetException: Unable to invoke constructor to create copy");
               }
            } else {
               throw (Error)var5.getCause();
            }
         }
      }
   }

   public static long findNumber(String var0) throws TagException {
      return findNumber(var0, 0);
   }

   public static long findNumber(String var0, int var1) throws TagException {
      Objects.requireNonNull(var0, "String is null");
      if (var1 >= 0 && var1 < var0.length()) {
         while (var1 < var0.length() && (var0.charAt(var1) < '0' || var0.charAt(var1) > '9') && var0.charAt(var1) != '-') {
            var1++;
         }

         int var2 = var1 + 1;

         while (var2 < var0.length() && var0.charAt(var2) >= '0' && var0.charAt(var2) <= '9') {
            var2++;
         }

         if (var2 <= var0.length() && var2 > var1) {
            return Long.parseLong(var0.substring(var1, var2));
         } else {
            StringBuilder var4 = new StringBuilder();
            var4.append("Unable to find integer in string: ");
            var4.append(var0);
            throw new TagException(var4.toString());
         }
      } else {
         StringBuilder var3 = new StringBuilder();
         var3.append("Offset to image string is out of bounds: offset = ");
         var3.append(var1);
         var3.append(", string.length()");
         var3.append(var0.length());
         throw new IndexOutOfBoundsException(var3.toString());
      }
   }

   public static String forceFrameID22To23(String var0) {
      return ID3Frames.forcev22Tov23.get(var0);
   }

   public static String forceFrameID23To22(String var0) {
      return ID3Frames.forcev23Tov22.get(var0);
   }

   public static String forceFrameID23To24(String var0) {
      return ID3Frames.forcev23Tov24.get(var0);
   }

   public static String forceFrameID24To23(String var0) {
      return ID3Frames.forcev24Tov23.get(var0);
   }

   public static long getWholeNumber(Object var0) {
      long var2;
      if (var0 instanceof String) {
         var2 = Long.parseLong((String)var0);
      } else {
         int var1;
         if (var0 instanceof Byte) {
            var1 = (Byte)var0;
         } else if (var0 instanceof Short) {
            var1 = (Short)var0;
         } else {
            if (!(var0 instanceof Integer)) {
               if (!(var0 instanceof Long)) {
                  StringBuilder var4 = new StringBuilder();
                  var4.append("Unsupported value class: ");
                  var4.append(var0.getClass().getName());
                  throw new IllegalArgumentException(var4.toString());
               }

               var2 = (Long)var0;
               return var2;
            }

            var1 = (Integer)var0;
         }

         var2 = (long)var1;
      }

      return var2;
   }

   public static boolean isID3v22FrameIdentifier(String var0) {
      int var1 = var0.length();
      boolean var3 = false;
      if (var1 < 3) {
         return false;
      } else {
         boolean var2 = var3;
         if (var0.length() == 3) {
            var2 = var3;
            if (ID3v22Frames.getInstanceOf().getIdToValueMap().containsKey(var0)) {
               var2 = true;
            }
         }

         return var2;
      }
   }

   public static boolean isID3v23FrameIdentifier(String var0) {
      int var1 = var0.length();
      boolean var3 = false;
      boolean var2 = var3;
      if (var1 >= 4) {
         var2 = var3;
         if (ID3v23Frames.getInstanceOf().getIdToValueMap().containsKey(var0.substring(0, 4))) {
            var2 = true;
         }
      }

      return var2;
   }

   public static boolean isID3v24FrameIdentifier(String var0) {
      int var1 = var0.length();
      boolean var3 = false;
      boolean var2 = var3;
      if (var1 >= 4) {
         var2 = var3;
         if (ID3v24Frames.getInstanceOf().getIdToValueMap().containsKey(var0.substring(0, 4))) {
            var2 = true;
         }
      }

      return var2;
   }

   public static String stripChar(String var0, char var1) {
      if (var0 != null) {
         char[] var5 = new char[var0.length()];
         int var2 = 0;
         int var3 = 0;

         while (var2 < var0.length()) {
            int var4 = var3;
            if (var0.charAt(var2) != var1) {
               var5[var3] = var0.charAt(var2);
               var4 = var3 + 1;
            }

            var2++;
            var3 = var4;
         }

         return new String(var5, 0, var3);
      } else {
         return null;
      }
   }

   public static String truncate(String var0, int var1) {
      if (var0 == null) {
         return null;
      } else if (var1 < 0) {
         return null;
      } else {
         String var2 = var0;
         if (var0.length() > var1) {
            var2 = var0.substring(0, var1);
         }

         return var2;
      }
   }
}
