package org.jaudiotagger.tag.id3.framebody;

import java.nio.ByteBuffer;
import org.jaudiotagger.tag.InvalidTagException;
import org.jaudiotagger.tag.datatype.NumberHashMap;
import org.jaudiotagger.tag.datatype.TCONString;
import org.jaudiotagger.tag.id3.valuepair.ID3V2ExtendedGenreTypes;
import org.jaudiotagger.tag.reference.GenreTypes;

public class FrameBodyTCON extends AbstractFrameBodyTextInfo implements ID3v24FrameBody, ID3v23FrameBody {
   public FrameBodyTCON() {
   }

   public FrameBodyTCON(byte var1, String var2) {
      super(var1, var2);
   }

   public FrameBodyTCON(ByteBuffer var1, int var2) throws InvalidTagException {
      super(var1, var2);
   }

   public FrameBodyTCON(FrameBodyTCON var1) {
      super(var1);
   }

   private static String bracketWrap(Object var0) {
      StringBuilder var1 = new StringBuilder();
      var1.append("(");
      var1.append(var0);
      var1.append(')');
      return var1.toString();
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   private static String checkBracketed(String var0) {
      String var2 = var0.replace("(", "").replace(")", "");

      label35: {
         int var1;
         try {
            var1 = Integer.parseInt(var2);
         } catch (NumberFormatException var4) {
            boolean var10001 = false;
            break label35;
         }

         var0 = var2;

         try {
            if (var1 < GenreTypes.getMaxStandardGenreId()) {
               var0 = GenreTypes.getInstanceOf().getValueForId(var1);
            }

            return var0;
         } catch (NumberFormatException var3) {
            boolean var7 = false;
         }
      }

      if (var2.equalsIgnoreCase(ID3V2ExtendedGenreTypes.RX.name())) {
         var0 = ID3V2ExtendedGenreTypes.RX.getDescription();
      } else {
         var0 = var2;
         if (var2.equalsIgnoreCase(ID3V2ExtendedGenreTypes.CR.name())) {
            var0 = ID3V2ExtendedGenreTypes.CR.getDescription();
         }
      }

      return var0;
   }

   public static String convertGenericToID3v22Genre(String var0) {
      return convertGenericToID3v23Genre(var0);
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   public static String convertGenericToID3v23Genre(String var0) {
      label42: {
         int var1;
         try {
            var1 = Integer.parseInt(var0);
         } catch (NumberFormatException var4) {
            boolean var10001 = false;
            break label42;
         }

         String var2 = var0;

         try {
            if (var1 < GenreTypes.getMaxGenreId()) {
               var2 = bracketWrap(String.valueOf(var1));
            }

            return var2;
         } catch (NumberFormatException var3) {
            boolean var7 = false;
         }
      }

      Integer var5 = GenreTypes.getInstanceOf().getIdForName(var0);
      if (var5 != null) {
         return bracketWrap(String.valueOf(var5));
      } else {
         String var6;
         if (var0.equalsIgnoreCase(ID3V2ExtendedGenreTypes.RX.getDescription())) {
            var6 = bracketWrap(ID3V2ExtendedGenreTypes.RX.name());
         } else if (var0.equalsIgnoreCase(ID3V2ExtendedGenreTypes.CR.getDescription())) {
            var6 = bracketWrap(ID3V2ExtendedGenreTypes.CR.name());
         } else if (var0.equalsIgnoreCase(ID3V2ExtendedGenreTypes.RX.name())) {
            var6 = bracketWrap(ID3V2ExtendedGenreTypes.RX.name());
         } else {
            var6 = var0;
            if (var0.equalsIgnoreCase(ID3V2ExtendedGenreTypes.CR.name())) {
               var6 = bracketWrap(ID3V2ExtendedGenreTypes.CR.name());
            }
         }

         return var6;
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   public static String convertGenericToID3v24Genre(String var0) {
      label42: {
         int var1;
         try {
            var1 = Integer.parseInt(var0);
         } catch (NumberFormatException var4) {
            boolean var10001 = false;
            break label42;
         }

         String var2 = var0;

         try {
            if (var1 < GenreTypes.getMaxGenreId()) {
               var2 = String.valueOf(var1);
            }

            return var2;
         } catch (NumberFormatException var3) {
            boolean var7 = false;
         }
      }

      Integer var5 = GenreTypes.getInstanceOf().getIdForName(var0);
      if (var5 != null) {
         return String.valueOf(var5);
      } else {
         String var6;
         if (var0.equalsIgnoreCase(ID3V2ExtendedGenreTypes.RX.getDescription())) {
            var6 = ID3V2ExtendedGenreTypes.RX.name();
         } else if (var0.equalsIgnoreCase(ID3V2ExtendedGenreTypes.CR.getDescription())) {
            var6 = ID3V2ExtendedGenreTypes.CR.name();
         } else if (var0.equalsIgnoreCase(ID3V2ExtendedGenreTypes.RX.name())) {
            var6 = ID3V2ExtendedGenreTypes.RX.name();
         } else {
            var6 = var0;
            if (var0.equalsIgnoreCase(ID3V2ExtendedGenreTypes.CR.name())) {
               var6 = ID3V2ExtendedGenreTypes.CR.name();
            }
         }

         return var6;
      }
   }

   public static String convertID3v22GenreToGeneric(String var0) {
      return convertID3v23GenreToGeneric(var0);
   }

   public static String convertID3v23GenreToGeneric(String var0) {
      if (var0.contains(")") && var0.lastIndexOf(41) < var0.length() - 1) {
         StringBuilder var1 = new StringBuilder();
         var1.append(checkBracketed(var0.substring(0, var0.lastIndexOf(41))));
         var1.append(' ');
         var1.append(var0.substring(var0.lastIndexOf(41) + 1));
         return var1.toString();
      } else {
         return checkBracketed(var0);
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   public static String convertID3v24GenreToGeneric(String var0) {
      label32: {
         int var1;
         try {
            var1 = Integer.parseInt(var0);
         } catch (NumberFormatException var4) {
            boolean var10001 = false;
            break label32;
         }

         String var2 = var0;

         try {
            if (var1 < GenreTypes.getMaxStandardGenreId()) {
               var2 = GenreTypes.getInstanceOf().getValueForId(var1);
            }

            return var2;
         } catch (NumberFormatException var3) {
            boolean var6 = false;
         }
      }

      String var5;
      if (var0.equalsIgnoreCase(ID3V2ExtendedGenreTypes.RX.name())) {
         var5 = ID3V2ExtendedGenreTypes.RX.getDescription();
      } else {
         var5 = var0;
         if (var0.equalsIgnoreCase(ID3V2ExtendedGenreTypes.CR.name())) {
            var5 = ID3V2ExtendedGenreTypes.CR.getDescription();
         }
      }

      return var5;
   }

   @Override
   public String getIdentifier() {
      return "TCON";
   }

   public void setV23Format() {
      ((TCONString)this.getObject("Text")).setNullSeperateMultipleValues(false);
   }

   @Override
   protected void setupObjectList() {
      this.objectList.add(new NumberHashMap("TextEncoding", this, 1));
      this.objectList.add(new TCONString("Text", this));
   }
}
