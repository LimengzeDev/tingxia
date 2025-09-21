package org.jaudiotagger.audio.mp4.atom;

import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.Charset;
import java.nio.charset.CharsetDecoder;
import java.util.HashMap;
import java.util.Map;
import org.jaudiotagger.audio.exceptions.CannotReadException;
import org.jaudiotagger.audio.mp4.Mp4AtomIdentifier;

public class Mp4HdlrBox extends AbstractMp4Box {
   public static final int HANDLER_LENGTH = 4;
   public static final int HANDLER_POS = 8;
   public static final int ITUNES_META_HDLR_DAT_LENGTH = 26;
   public static final int NAME_LENGTH = 2;
   public static final int OTHER_FLAG_LENGTH = 3;
   public static final int RESERVED1_LENGTH = 4;
   public static final int RESERVED1_POS = 12;
   public static final int RESERVED2_LENGTH = 4;
   public static final int RESERVED3_LENGTH = 4;
   public static final int RESERVED_FLAG_LENGTH = 4;
   public static final int VERSION_FLAG_LENGTH = 1;
   private static Map<String, Mp4HdlrBox.MediaDataType> mediaDataTypeMap = new HashMap<>();
   private String handlerType;
   private Mp4HdlrBox.MediaDataType mediaDataType;
   private String name;
   private int reserved;

   static {
      for (Mp4HdlrBox.MediaDataType var2 : Mp4HdlrBox.MediaDataType.values()) {
         mediaDataTypeMap.put(var2.getId(), var2);
      }
   }

   public Mp4HdlrBox(Mp4BoxHeader var1, ByteBuffer var2) {
      this.header = var1;
      this.dataBuffer = var2;
   }

   public static Mp4HdlrBox createiTunesStyleHdlrBox() {
      Mp4BoxHeader var1 = new Mp4BoxHeader(Mp4AtomIdentifier.HDLR.getFieldName());
      var1.setLength(34);
      ByteBuffer var0 = ByteBuffer.allocate(26);
      var0.put(8, (byte)109);
      var0.put(9, (byte)100);
      var0.put(10, (byte)105);
      var0.put(11, (byte)114);
      var0.put(12, (byte)97);
      var0.put(13, (byte)112);
      var0.put(14, (byte)112);
      var0.put(15, (byte)108);
      ((Buffer)var0).rewind();
      return new Mp4HdlrBox(var1, var0);
   }

   public String getHandlerType() {
      return this.handlerType;
   }

   public Mp4HdlrBox.MediaDataType getMediaDataType() {
      return this.mediaDataType;
   }

   public void processData() throws CannotReadException {
      ((Buffer)this.dataBuffer).position(this.dataBuffer.position() + 1 + 3 + 4);
      CharsetDecoder var1 = Charset.forName("ISO-8859-1").newDecoder();

      try {
         this.handlerType = var1.decode((ByteBuffer)((Buffer)this.dataBuffer.slice()).limit(4)).toString();
      } catch (CharacterCodingException var2) {
      }

      this.mediaDataType = mediaDataTypeMap.get(this.handlerType);
   }

   @Override
   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("handlerType:");
      var1.append(this.handlerType);
      var1.append(":human readable:");
      var1.append(this.mediaDataType.getDescription());
      return var1.toString();
   }

   public static enum MediaDataType {
      APPL,
      CRSM,
      HINT,
      IPSM,
      M7SM,
      MDIR,
      META,
      MJSM,
      MP7B,
      MP7T,
      OCSM,
      ODSM,
      SDSM,
      SOUN,
      VIDE;

      private static final Mp4HdlrBox.MediaDataType[] $VALUES;
      private String description;
      private String id;

      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         Mp4HdlrBox.MediaDataType var3 = new Mp4HdlrBox.MediaDataType(
            "odsm", "ObjectDescriptorStream - defined in ISO/IEC JTC1/SC29/WG11 - CODING OF MOVING PICTURES AND AUDIO"
         );
         ODSM = var3;
         Mp4HdlrBox.MediaDataType var6 = new Mp4HdlrBox.MediaDataType(
            "crsm", "ClockReferenceStream - defined in ISO/IEC JTC1/SC29/WG11 - CODING OF MOVING PICTURES AND AUDIO"
         );
         CRSM = var6;
         Mp4HdlrBox.MediaDataType var0 = new Mp4HdlrBox.MediaDataType(
            "sdsm", "SceneDescriptionStream - defined in ISO/IEC JTC1/SC29/WG11 - CODING OF MOVING PICTURES AND AUDIO"
         );
         SDSM = var0;
         Mp4HdlrBox.MediaDataType var2 = new Mp4HdlrBox.MediaDataType(
            "m7sm", "MPEG7Stream - defined in ISO/IEC JTC1/SC29/WG11 - CODING OF MOVING PICTURES AND AUDIO"
         );
         M7SM = var2;
         Mp4HdlrBox.MediaDataType var12 = new Mp4HdlrBox.MediaDataType(
            "ocsm", "ObjectContentInfoStream - defined in ISO/IEC JTC1/SC29/WG11 - CODING OF MOVING PICTURES AND AUDIO"
         );
         OCSM = var12;
         Mp4HdlrBox.MediaDataType var4 = new Mp4HdlrBox.MediaDataType(
            "ipsm", "IPMP Stream - defined in ISO/IEC JTC1/SC29/WG11 - CODING OF MOVING PICTURES AND AUDIO"
         );
         IPSM = var4;
         Mp4HdlrBox.MediaDataType var1 = new Mp4HdlrBox.MediaDataType(
            "mjsm", "MPEG-J Stream - defined in ISO/IEC JTC1/SC29/WG11 - CODING OF MOVING PICTURES AND AUDIO"
         );
         MJSM = var1;
         Mp4HdlrBox.MediaDataType var14 = new Mp4HdlrBox.MediaDataType("mdir", "Apple Meta Data iTunes Reader");
         MDIR = var14;
         Mp4HdlrBox.MediaDataType var11 = new Mp4HdlrBox.MediaDataType("mp7b", "MPEG-7 binary XML");
         MP7B = var11;
         Mp4HdlrBox.MediaDataType var13 = new Mp4HdlrBox.MediaDataType("mp7t", "MPEG-7 XML");
         MP7T = var13;
         Mp4HdlrBox.MediaDataType var5 = new Mp4HdlrBox.MediaDataType("vide", "Video Track");
         VIDE = var5;
         Mp4HdlrBox.MediaDataType var8 = new Mp4HdlrBox.MediaDataType("soun", "Sound Track");
         SOUN = var8;
         Mp4HdlrBox.MediaDataType var9 = new Mp4HdlrBox.MediaDataType("hint", "Hint Track");
         HINT = var9;
         Mp4HdlrBox.MediaDataType var10 = new Mp4HdlrBox.MediaDataType("appl", "Apple specific");
         APPL = var10;
         Mp4HdlrBox.MediaDataType var7 = new Mp4HdlrBox.MediaDataType(
            "meta", "Timed Metadata track - defined in ISO/IEC JTC1/SC29/WG11 - CODING OF MOVING PICTURES AND AUDIO"
         );
         META = var7;
         $VALUES = new Mp4HdlrBox.MediaDataType[]{var3, var6, var0, var2, var12, var4, var1, var14, var11, var13, var5, var8, var9, var10, var7};
      }

      private MediaDataType(String var3, String var4) {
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
