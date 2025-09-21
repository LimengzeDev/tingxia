package org.jaudiotagger.audio.mp4.atom;

import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.Charset;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.CodingErrorAction;
import java.util.ArrayList;
import java.util.List;
import org.jaudiotagger.audio.exceptions.CannotReadException;
import org.jaudiotagger.audio.generic.Utils;

public class Mp4FtypBox extends AbstractMp4Box {
   private static final int COMPATIBLE_BRAND_LENGTH = 4;
   private static final int MAJOR_BRAND_LENGTH = 4;
   private static final int MAJOR_BRAND_POS = 0;
   private static final int MAJOR_BRAND_VERSION_LENGTH = 4;
   private static final int MAJOR_BRAND_VERSION_POS = 4;
   private List<String> compatibleBrands = new ArrayList<>();
   private String majorBrand;
   private int majorBrandVersion;

   public Mp4FtypBox(Mp4BoxHeader var1, ByteBuffer var2) {
      this.header = var1;
      this.dataBuffer = var2;
   }

   public List<String> getCompatibleBrands() {
      return this.compatibleBrands;
   }

   public String getMajorBrand() {
      return this.majorBrand;
   }

   public int getMajorBrandVersion() {
      return this.majorBrandVersion;
   }

   public void processData() throws CannotReadException {
      CharsetDecoder var1 = Charset.forName("ISO-8859-1").newDecoder();

      try {
         this.majorBrand = var1.decode((ByteBuffer)((Buffer)this.dataBuffer.slice()).limit(4)).toString();
      } catch (CharacterCodingException var4) {
      }

      ((Buffer)this.dataBuffer).position(this.dataBuffer.position() + 4);
      this.majorBrandVersion = Utils.getIntBE(this.dataBuffer, this.dataBuffer.position(), this.dataBuffer.position() + 4 - 1);
      ((Buffer)this.dataBuffer).position(this.dataBuffer.position() + 4);

      for (;
         this.dataBuffer.position() < this.dataBuffer.limit() && this.dataBuffer.limit() - this.dataBuffer.position() >= 4;
         ((Buffer)this.dataBuffer).position(this.dataBuffer.position() + 4)
      ) {
         var1.onMalformedInput(CodingErrorAction.REPORT);
         var1.onMalformedInput(CodingErrorAction.REPORT);

         try {
            String var2 = var1.decode((ByteBuffer)((Buffer)this.dataBuffer.slice()).limit(4)).toString();
            if (!var2.equals("\u0000\u0000\u0000\u0000")) {
               this.compatibleBrands.add(var2);
            }
         } catch (CharacterCodingException var3) {
         }
      }
   }

   @Override
   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("Major Brand:");
      var1.append(this.majorBrand);
      var1.append("Version:");
      var1.append(this.majorBrandVersion);
      String var2 = var1.toString();
      String var5 = var2;
      if (this.compatibleBrands.size() > 0) {
         var1 = new StringBuilder();
         var1.append(var2);
         var1.append("Compatible:");
         String var7 = var1.toString();

         for (String var4 : this.compatibleBrands) {
            StringBuilder var3 = new StringBuilder();
            var3.append(var7);
            var3.append(var4);
            String var8 = var3.toString();
            var3 = new StringBuilder();
            var3.append(var8);
            var3.append(",");
            var7 = var3.toString();
         }

         var5 = var7.substring(0, var7.length() - 1);
      }

      return var5;
   }

   public static enum Brand {
      AES_ENCRYPTED_AUDIO,
      APPLE_AAC_AUDIO,
      APPLE_AUDIO,
      APPLE_AUDIO_ONLY,
      ISO14496_12_BASE_MEDIA,
      ISO14496_12_MPEG7_METADATA,
      ISO14496_1_BASE_MEDIA,
      ISO14496_1_VERSION_1,
      ISO14496_1_VERSION_2,
      JVT_AVC,
      QUICKTIME_MOVIE,
      THREEG_MOBILE_MP4;

      private static final Mp4FtypBox.Brand[] $VALUES;
      private String description;
      private String id;

      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         Mp4FtypBox.Brand var4 = new Mp4FtypBox.Brand("isom", "ISO 14496-1");
         ISO14496_1_BASE_MEDIA = var4;
         Mp4FtypBox.Brand var8 = new Mp4FtypBox.Brand("iso2", "ISO 14496-12");
         ISO14496_12_BASE_MEDIA = var8;
         Mp4FtypBox.Brand var3 = new Mp4FtypBox.Brand("mp41", "ISO 14496-1");
         ISO14496_1_VERSION_1 = var3;
         Mp4FtypBox.Brand var1 = new Mp4FtypBox.Brand("mp42", "ISO 14496-2:Multi track with BIFS scenes");
         ISO14496_1_VERSION_2 = var1;
         Mp4FtypBox.Brand var10 = new Mp4FtypBox.Brand("qt  ", "Original Quicktime");
         QUICKTIME_MOVIE = var10;
         Mp4FtypBox.Brand var0 = new Mp4FtypBox.Brand("avc1", "JVT");
         JVT_AVC = var0;
         Mp4FtypBox.Brand var7 = new Mp4FtypBox.Brand("MPA ", "3G Mobile");
         THREEG_MOBILE_MP4 = var7;
         Mp4FtypBox.Brand var5 = new Mp4FtypBox.Brand("M4P ", "Apple Audio");
         APPLE_AAC_AUDIO = var5;
         Mp4FtypBox.Brand var6 = new Mp4FtypBox.Brand("M4B ", "Apple encrypted Audio");
         AES_ENCRYPTED_AUDIO = var6;
         Mp4FtypBox.Brand var11 = new Mp4FtypBox.Brand("mp71", "Apple Audio");
         APPLE_AUDIO = var11;
         Mp4FtypBox.Brand var2 = new Mp4FtypBox.Brand("mp71", "MAIN_SYNTHESIS");
         ISO14496_12_MPEG7_METADATA = var2;
         Mp4FtypBox.Brand var9 = new Mp4FtypBox.Brand("M4A ", "M4A Audio");
         APPLE_AUDIO_ONLY = var9;
         $VALUES = new Mp4FtypBox.Brand[]{var4, var8, var3, var1, var10, var0, var7, var5, var6, var11, var2, var9};
      }

      private Brand(String var3, String var4) {
         this.id = var3;
         this.description = var4;
      }

      public String getDescription() {
         return this.description;
      }

      public String getId() {
         return this.id;
      }
   }
}
