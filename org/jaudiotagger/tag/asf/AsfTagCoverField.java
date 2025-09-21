package org.jaudiotagger.tag.asf;

import java.io.ByteArrayOutputStream;
import java.io.UnsupportedEncodingException;
import java.util.logging.Logger;
import org.jaudiotagger.audio.asf.data.AsfHeader;
import org.jaudiotagger.audio.asf.data.MetadataDescriptor;
import org.jaudiotagger.audio.generic.Utils;
import org.jaudiotagger.logging.ErrorMessage;
import org.jaudiotagger.tag.id3.valuepair.ImageFormats;

public class AsfTagCoverField extends AbstractAsfTagImageField {
   public static final Logger LOGGER = Logger.getLogger("org.jaudiotagger.audio.asf.tag");
   private String description;
   private int endOfName = 0;
   private int imageDataSize;
   private String mimeType;
   private int pictureType;

   public AsfTagCoverField(MetadataDescriptor var1) {
      super(var1);
      if (var1.getName().equals(AsfFieldKey.COVER_ART.getFieldName())) {
         if (var1.getType() == 1) {
            try {
               this.processRawContent();
            } catch (UnsupportedEncodingException var2) {
               throw new RuntimeException(var2);
            }
         } else {
            throw new IllegalArgumentException("Descriptor type must be binary");
         }
      } else {
         throw new IllegalArgumentException("Descriptor description must be WM/Picture");
      }
   }

   public AsfTagCoverField(byte[] var1, int var2, String var3, String var4) {
      super(new MetadataDescriptor(AsfFieldKey.COVER_ART.getFieldName(), 1));
      this.getDescriptor().setBinaryValue(this.createRawContent(var1, var2, var3, var4));
   }

   private byte[] createRawContent(byte[] var1, int var2, String var3, String var4) {
      this.description = var3;
      this.imageDataSize = var1.length;
      this.pictureType = var2;
      this.mimeType = var4;
      String var5 = var4;
      if (var4 == null) {
         var4 = ImageFormats.getMimeTypeForBinarySignature(var1);
         var5 = var4;
         if (var4 == null) {
            LOGGER.warning(ErrorMessage.GENERAL_UNIDENITIFED_IMAGE_FORMAT.getMsg());
            var5 = "image/png";
         }
      }

      ByteArrayOutputStream var12 = new ByteArrayOutputStream();
      var12.write(var2);
      var12.write(Utils.getSizeLEInt32(var1.length), 0, 4);

      try {
         var13 = var5.getBytes(AsfHeader.ASF_CHARSET.name());
      } catch (UnsupportedEncodingException var7) {
         StringBuilder var8 = new StringBuilder();
         var8.append("Unable to find encoding:");
         var8.append(AsfHeader.ASF_CHARSET.name());
         throw new RuntimeException(var8.toString());
      }

      var12.write(var13, 0, var13.length);
      var12.write(0);
      var12.write(0);
      if (var3 != null && var3.length() > 0) {
         try {
            var10 = var3.getBytes(AsfHeader.ASF_CHARSET.name());
         } catch (UnsupportedEncodingException var6) {
            StringBuilder var9 = new StringBuilder();
            var9.append("Unable to find encoding:");
            var9.append(AsfHeader.ASF_CHARSET.name());
            throw new RuntimeException(var9.toString());
         }

         var12.write(var10, 0, var10.length);
      }

      var12.write(0);
      var12.write(0);
      var12.write(var1, 0, var1.length);
      return var12.toByteArray();
   }

   private void processRawContent() throws UnsupportedEncodingException {
      byte[] var4 = this.getRawContent();
      int var2 = 0;
      this.pictureType = var4[0];
      this.imageDataSize = Utils.getIntLE(this.getRawContent(), 1, 2);
      this.mimeType = null;
      this.description = null;
      byte var1 = 5;

      while (var1 < this.getRawContent().length - 1) {
         int var3 = var2;
         if (this.getRawContent()[var1] == 0) {
            var3 = var2;
            if (this.getRawContent()[var1 + 1] == 0) {
               if (this.mimeType == null) {
                  this.mimeType = new String(this.getRawContent(), 5, var1 - 5, "UTF-16LE");
                  var3 = var1 + 2;
               } else {
                  var3 = var2;
                  if (this.description == null) {
                     this.description = new String(this.getRawContent(), var2, var1 - var2, "UTF-16LE");
                     this.endOfName = var1 + 2;
                     break;
                  }
               }
            }
         }

         var1 += 2;
         var2 = var3;
      }
   }

   public String getDescription() {
      return this.description;
   }

   @Override
   public int getImageDataSize() {
      return this.imageDataSize;
   }

   public String getMimeType() {
      return this.mimeType;
   }

   public int getPictureType() {
      return this.pictureType;
   }

   @Override
   public byte[] getRawImageData() {
      ByteArrayOutputStream var1 = new ByteArrayOutputStream();
      var1.write(this.getRawContent(), this.endOfName, this.toWrap.getRawDataSize() - this.endOfName);
      return var1.toByteArray();
   }
}
