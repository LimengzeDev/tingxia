package org.jaudiotagger.audio.real;

import java.io.DataInputStream;
import java.io.IOException;
import java.io.RandomAccessFile;
import org.jaudiotagger.audio.exceptions.CannotReadException;
import org.jaudiotagger.audio.generic.AudioFileReader;
import org.jaudiotagger.audio.generic.GenericAudioHeader;
import org.jaudiotagger.audio.generic.Utils;
import org.jaudiotagger.tag.FieldDataInvalidException;
import org.jaudiotagger.tag.FieldKey;
import org.jaudiotagger.tag.Tag;

public class RealFileReader extends AudioFileReader {
   private RealChunk findContChunk(RandomAccessFile var1) throws IOException, CannotReadException {
      RealChunk.readChunk(var1);
      RealChunk.readChunk(var1);
      RealChunk var2 = RealChunk.readChunk(var1);

      while (!var2.isCONT()) {
         var2 = RealChunk.readChunk(var1);
      }

      return var2;
   }

   private RealChunk findPropChunk(RandomAccessFile var1) throws IOException, CannotReadException {
      RealChunk.readChunk(var1);
      return RealChunk.readChunk(var1);
   }

   @Override
   protected GenericAudioHeader getEncodingInfo(RandomAccessFile var1) throws CannotReadException, IOException {
      GenericAudioHeader var8 = new GenericAudioHeader();
      DataInputStream var9 = this.findPropChunk(var1).getDataInputStream();
      if (Utils.readUint16(var9) == 0) {
         long var5 = Utils.readUint32(var9) / 1000L;
         long var3 = Utils.readUint32(var9) / 1000L;
         Utils.readUint32(var9);
         Utils.readUint32(var9);
         Utils.readUint32(var9);
         int var2 = Utils.readUint32AsInt(var9) / 1000;
         Utils.readUint32(var9);
         Utils.readUint32(var9);
         Utils.readUint32(var9);
         Utils.readUint16(var9);
         Utils.readUint16(var9);
         var8.setBitrate((int)var3);
         var8.setLength(var2);
         boolean var7;
         if (var5 != var3) {
            var7 = true;
         } else {
            var7 = false;
         }

         var8.setVariableBitRate(var7);
      }

      return var8;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   @Override
   protected Tag getTag(RandomAccessFile var1) throws CannotReadException, IOException {
      DataInputStream var2 = this.findContChunk(var1).getDataInputStream();
      String var3 = Utils.readString(var2, Utils.readUint16(var2));
      String var12 = Utils.readString(var2, Utils.readUint16(var2));
      String var4 = Utils.readString(var2, Utils.readUint16(var2));
      String var6 = Utils.readString(var2, Utils.readUint16(var2));
      RealTag var5 = new RealTag();

      FieldDataInvalidException var10000;
      label46: {
         FieldKey var7;
         label41: {
            label40: {
               try {
                  var7 = FieldKey.TITLE;
                  if (var3.length() == 0) {
                     break label40;
                  }
               } catch (FieldDataInvalidException var11) {
                  var10000 = var11;
                  boolean var10001 = false;
                  break label46;
               }

               var14 = var3;
               break label41;
            }

            var14 = var12;
         }

         try {
            var5.addField(var7, var14);
            var15 = FieldKey.ARTIST;
         } catch (FieldDataInvalidException var10) {
            var10000 = var10;
            boolean var16 = false;
            break label46;
         }

         label30: {
            try {
               if (var3.length() != 0) {
                  break label30;
               }
            } catch (FieldDataInvalidException var9) {
               var10000 = var9;
               boolean var17 = false;
               break label46;
            }

            var12 = var4;
         }

         try {
            var5.addField(var15, var12);
            var5.addField(FieldKey.COMMENT, var6);
            return var5;
         } catch (FieldDataInvalidException var8) {
            var10000 = var8;
            boolean var18 = false;
         }
      }

      FieldDataInvalidException var13 = var10000;
      throw new RuntimeException(var13);
   }
}
