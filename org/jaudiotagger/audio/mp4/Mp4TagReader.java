package org.jaudiotagger.audio.mp4;

import java.io.IOException;
import java.io.RandomAccessFile;
import java.io.UnsupportedEncodingException;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.util.logging.Logger;
import org.jaudiotagger.audio.exceptions.CannotReadException;
import org.jaudiotagger.audio.generic.Utils;
import org.jaudiotagger.audio.mp4.atom.Mp4BoxHeader;
import org.jaudiotagger.audio.mp4.atom.Mp4MetaBox;
import org.jaudiotagger.logging.ErrorMessage;
import org.jaudiotagger.tag.mp4.Mp4FieldKey;
import org.jaudiotagger.tag.mp4.Mp4NonStandardFieldKey;
import org.jaudiotagger.tag.mp4.Mp4Tag;
import org.jaudiotagger.tag.mp4.field.Mp4DiscNoField;
import org.jaudiotagger.tag.mp4.field.Mp4FieldType;
import org.jaudiotagger.tag.mp4.field.Mp4GenreField;
import org.jaudiotagger.tag.mp4.field.Mp4TagBinaryField;
import org.jaudiotagger.tag.mp4.field.Mp4TagByteField;
import org.jaudiotagger.tag.mp4.field.Mp4TagCoverField;
import org.jaudiotagger.tag.mp4.field.Mp4TagRawBinaryField;
import org.jaudiotagger.tag.mp4.field.Mp4TagReverseDnsField;
import org.jaudiotagger.tag.mp4.field.Mp4TagTextField;
import org.jaudiotagger.tag.mp4.field.Mp4TagTextNumberField;
import org.jaudiotagger.tag.mp4.field.Mp4TrackField;

public class Mp4TagReader {
   public static Logger logger = Logger.getLogger("org.jaudiotagger.tag.mp4");

   private void createMp4Field(Mp4Tag var1, Mp4BoxHeader var2, ByteBuffer var3) throws UnsupportedEncodingException {
      if (var2.getDataLength() != 0) {
         boolean var9 = var2.getId().equals("----");
         int var5 = 0;
         int var6 = 0;
         if (var9) {
            try {
               Mp4TagReverseDnsField var10 = new Mp4TagReverseDnsField(var2, var3);
               var1.addField(var10);
            } catch (Exception var13) {
               logger.warning(ErrorMessage.MP4_UNABLE_READ_REVERSE_DNS_FIELD.getMsg(var13.getMessage()));
               var1.addField(new Mp4TagRawBinaryField(var2, var3));
            }
         } else {
            int var4 = var3.position();
            var9 = Utils.getString(var3, 4, 4, "ISO-8859-1").equals("data");
            ((Buffer)var3).position(var4);
            if (var9) {
               int var7 = Utils.getIntBE(var3, 9, 11);
               Mp4FieldType var19 = Mp4FieldType.getFieldType(var7);
               Logger var11 = logger;
               StringBuilder var12 = new StringBuilder();
               var12.append("Box Type id:");
               var12.append(var2.getId());
               var12.append(":type:");
               var12.append(var19);
               var11.config(var12.toString());
               if (var2.getId().equals(Mp4FieldKey.TRACK.getFieldName())) {
                  var1.addField(new Mp4TrackField(var2.getId(), var3));
               } else if (var2.getId().equals(Mp4FieldKey.DISCNUMBER.getFieldName())) {
                  var1.addField(new Mp4DiscNoField(var2.getId(), var3));
               } else if (var2.getId().equals(Mp4FieldKey.GENRE.getFieldName())) {
                  var1.addField(new Mp4GenreField(var2.getId(), var3));
               } else if (!var2.getId().equals(Mp4FieldKey.ARTWORK.getFieldName()) && !Mp4FieldType.isCoverArtType(var19)) {
                  if (var19 == Mp4FieldType.TEXT) {
                     var1.addField(new Mp4TagTextField(var2.getId(), var3));
                  } else if (var19 == Mp4FieldType.IMPLICIT) {
                     var1.addField(new Mp4TagTextNumberField(var2.getId(), var3));
                  } else if (var19 == Mp4FieldType.INTEGER) {
                     var1.addField(new Mp4TagByteField(var2.getId(), var3));
                  } else {
                     Mp4FieldKey[] var20 = Mp4FieldKey.values();
                     int var8 = var20.length;
                     var4 = 0;

                     while (true) {
                        var16 = (boolean)var6;
                        if (var4 >= var8) {
                           break;
                        }

                        if (var20[var4].getFieldName().equals(var2.getId())) {
                           var11 = logger;
                           StringBuilder var21 = new StringBuilder();
                           var21.append("Known Field:");
                           var21.append(var2.getId());
                           var21.append(" with invalid field type of:");
                           var21.append(var7);
                           var21.append(" is ignored");
                           var11.warning(var21.toString());
                           var16 = true;
                           break;
                        }

                        var4++;
                     }

                     if (!var16) {
                        var11 = logger;
                        StringBuilder var22 = new StringBuilder();
                        var22.append("UnKnown Field:");
                        var22.append(var2.getId());
                        var22.append(" with invalid field type of:");
                        var22.append(var7);
                        var22.append(" created as binary");
                        var11.warning(var22.toString());
                        var1.addField(new Mp4TagBinaryField(var2.getId(), var3));
                     }
                  }
               } else {
                  for (int var14 = 0; var5 < var2.getDataLength(); var14++) {
                     if (var14 > 0) {
                        var6 = var5 + 9;
                        var19 = Mp4FieldType.getFieldType(Utils.getIntBE(var3, var6, var6 + 3 - 1));
                     }

                     Mp4TagCoverField var23 = new Mp4TagCoverField(var3, var19);
                     var1.addField(var23);
                     var5 += var23.getDataAndHeaderSize();
                  }
               }
            } else if (var2.getId().equals(Mp4NonStandardFieldKey.AAPR.getFieldName())) {
               var1.addField(new Mp4TagRawBinaryField(var2, var3));
            } else {
               var1.addField(new Mp4TagRawBinaryField(var2, var3));
            }
         }
      }
   }

   public Mp4Tag read(RandomAccessFile var1) throws CannotReadException, IOException {
      Mp4Tag var5 = new Mp4Tag();
      Mp4BoxHeader var4 = Mp4BoxHeader.seekWithinLevel(var1, Mp4AtomIdentifier.MOOV.getFieldName());
      if (var4 == null) {
         throw new CannotReadException(ErrorMessage.MP4_FILE_NOT_CONTAINER.getMsg());
      } else {
         ByteBuffer var6 = ByteBuffer.allocate(var4.getLength() - 8);
         var1.getChannel().read(var6);
         ((Buffer)var6).rewind();
         Mp4BoxHeader var9;
         if (Mp4BoxHeader.seekWithinLevel(var6, Mp4AtomIdentifier.UDTA.getFieldName()) != null) {
            Mp4BoxHeader var8 = Mp4BoxHeader.seekWithinLevel(var6, Mp4AtomIdentifier.META.getFieldName());
            if (var8 == null) {
               logger.warning(ErrorMessage.MP4_FILE_HAS_NO_METADATA.getMsg());
               return var5;
            }

            new Mp4MetaBox(var8, var6).processData();
            var4 = Mp4BoxHeader.seekWithinLevel(var6, Mp4AtomIdentifier.ILST.getFieldName());
            var9 = var4;
            if (var4 == null) {
               logger.warning(ErrorMessage.MP4_FILE_HAS_NO_METADATA.getMsg());
               return var5;
            }
         } else {
            Mp4BoxHeader var10 = Mp4BoxHeader.seekWithinLevel(var6, Mp4AtomIdentifier.META.getFieldName());
            if (var10 == null) {
               logger.warning(ErrorMessage.MP4_FILE_HAS_NO_METADATA.getMsg());
               return var5;
            }

            new Mp4MetaBox(var10, var6).processData();
            var4 = Mp4BoxHeader.seekWithinLevel(var6, Mp4AtomIdentifier.ILST.getFieldName());
            var9 = var4;
            if (var4 == null) {
               logger.warning(ErrorMessage.MP4_FILE_HAS_NO_METADATA.getMsg());
               return var5;
            }
         }

         int var3 = var9.getLength() - 8;
         ByteBuffer var13 = var6.slice();
         Logger var14 = logger;
         StringBuilder var7 = new StringBuilder();
         var7.append("headerlengthsays:");
         var7.append(var3);
         var7.append("datalength:");
         var7.append(var13.limit());
         var14.config(var7.toString());
         int var2 = 0;
         Logger var15 = logger;
         var7 = new StringBuilder();
         var7.append("Started to read metadata fields at position is in metadata buffer:");
         var7.append(var13.position());
         var15.config(var7.toString());

         while (var2 < var3) {
            var9.update(var13);
            Logger var16 = logger;
            var7 = new StringBuilder();
            var7.append("Next position is at:");
            var7.append(var13.position());
            var16.config(var7.toString());
            this.createMp4Field(var5, var9, var13.slice());
            ((Buffer)var13).position(var13.position() + var9.getDataLength());
            var2 += var9.getLength();
         }

         return var5;
      }
   }
}
