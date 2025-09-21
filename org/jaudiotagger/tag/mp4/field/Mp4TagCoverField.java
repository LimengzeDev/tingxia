package org.jaudiotagger.tag.mp4.field;

import java.io.UnsupportedEncodingException;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import org.jaudiotagger.audio.mp4.atom.Mp4BoxHeader;
import org.jaudiotagger.logging.ErrorMessage;
import org.jaudiotagger.tag.id3.valuepair.ImageFormats;
import org.jaudiotagger.tag.mp4.Mp4FieldKey;

public class Mp4TagCoverField extends Mp4TagBinaryField {
   private int dataAndHeaderSize;
   private Mp4FieldType imageType;

   public Mp4TagCoverField() {
      super(Mp4FieldKey.ARTWORK.getFieldName());
   }

   public Mp4TagCoverField(ByteBuffer var1, Mp4FieldType var2) throws UnsupportedEncodingException {
      super(Mp4FieldKey.ARTWORK.getFieldName(), var1);
      this.imageType = var2;
      if (!Mp4FieldType.isCoverArtType(var2)) {
         logger.warning(ErrorMessage.MP4_IMAGE_FORMAT_IS_NOT_TO_EXPECTED_TYPE.getMsg(var2));
      }
   }

   public Mp4TagCoverField(byte[] var1) {
      super(Mp4FieldKey.ARTWORK.getFieldName(), var1);
      if (ImageFormats.binaryDataIsPngFormat(var1)) {
         this.imageType = Mp4FieldType.COVERART_PNG;
      } else if (ImageFormats.binaryDataIsJpgFormat(var1)) {
         this.imageType = Mp4FieldType.COVERART_JPEG;
      } else if (ImageFormats.binaryDataIsGifFormat(var1)) {
         this.imageType = Mp4FieldType.COVERART_GIF;
      } else if (ImageFormats.binaryDataIsBmpFormat(var1)) {
         this.imageType = Mp4FieldType.COVERART_BMP;
      } else {
         logger.warning(ErrorMessage.GENERAL_UNIDENITIFED_IMAGE_FORMAT.getMsg());
         this.imageType = Mp4FieldType.COVERART_PNG;
      }
   }

   public static String getMimeTypeForImageType(Mp4FieldType var0) {
      if (var0 == Mp4FieldType.COVERART_PNG) {
         return "image/png";
      } else if (var0 == Mp4FieldType.COVERART_JPEG) {
         return "image/jpeg";
      } else if (var0 == Mp4FieldType.COVERART_GIF) {
         return "image/gif";
      } else {
         return var0 == Mp4FieldType.COVERART_BMP ? "image/bmp" : null;
      }
   }

   @Override
   protected void build(ByteBuffer var1) {
      Mp4BoxHeader var3 = new Mp4BoxHeader(var1);
      this.dataSize = var3.getDataLength();
      this.dataAndHeaderSize = var3.getLength();
      ((Buffer)var1).position(var1.position() + 8);
      this.dataBytes = new byte[this.dataSize - 8];
      var1.get(this.dataBytes, 0, this.dataBytes.length);
      int var2 = var1.position();
      if (var1.position() + 8 <= var1.limit()) {
         var3 = new Mp4BoxHeader(var1);
         if (var3.getId().equals("name")) {
            this.dataSize = this.dataSize + var3.getDataLength();
            this.dataAndHeaderSize = this.dataAndHeaderSize + var3.getLength();
         } else {
            ((Buffer)var1).position(var2);
         }
      }
   }

   public int getDataAndHeaderSize() {
      return this.dataAndHeaderSize;
   }

   @Override
   public Mp4FieldType getFieldType() {
      return this.imageType;
   }

   @Override
   public boolean isBinary() {
      return true;
   }

   @Override
   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append(this.imageType);
      var1.append(":");
      var1.append(this.dataBytes.length);
      var1.append("bytes");
      return var1.toString();
   }
}
