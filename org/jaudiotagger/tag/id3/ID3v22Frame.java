package org.jaudiotagger.tag.id3;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.math.BigInteger;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.regex.Pattern;
import org.jaudiotagger.audio.generic.Utils;
import org.jaudiotagger.audio.mp3.MP3File;
import org.jaudiotagger.tag.EmptyFrameException;
import org.jaudiotagger.tag.InvalidDataTypeException;
import org.jaudiotagger.tag.InvalidFrameException;
import org.jaudiotagger.tag.InvalidFrameIdentifierException;
import org.jaudiotagger.tag.id3.framebody.AbstractID3v2FrameBody;
import org.jaudiotagger.tag.id3.framebody.FrameBodyDeprecated;
import org.jaudiotagger.tag.id3.framebody.FrameBodyUnsupported;
import org.jaudiotagger.tag.id3.valuepair.TextEncoding;
import org.jaudiotagger.utils.EqualsUtil;

public class ID3v22Frame extends AbstractID3v2Frame {
   protected static final int FRAME_HEADER_SIZE = 6;
   protected static final int FRAME_ID_SIZE = 3;
   protected static final int FRAME_SIZE_SIZE = 3;
   private static Pattern validFrameIdentifier = Pattern.compile("[A-Z][0-9A-Z]{2}");

   public ID3v22Frame() {
   }

   public ID3v22Frame(String var1) {
      String var8;
      label38: {
         super();
         Logger var2 = logger;
         StringBuilder var3 = new StringBuilder();
         var3.append("Creating empty frame of type");
         var3.append(var1);
         var2.config(var3.toString());
         this.identifier = var1;
         if (ID3Tags.isID3v22FrameIdentifier(var1) && ID3Tags.forceFrameID22To23(var1) == null && !var1.equals("CRM")) {
            if (var1.equals("TYE") || var1.equals("TIM")) {
               var8 = "TDRC";
               break label38;
            }

            if (ID3Tags.isID3v22FrameIdentifier(var1)) {
               var8 = ID3Tags.convertFrameID22To23(var1);
               break label38;
            }
         }

         var8 = var1;
      }

      try {
         StringBuilder var9 = new StringBuilder();
         var9.append("org.jaudiotagger.tag.id3.framebody.FrameBody");
         var9.append(var8);
         this.frameBody = (AbstractTagFrameBody)Class.forName(var9.toString()).newInstance();
      } catch (ClassNotFoundException var4) {
         logger.log(Level.SEVERE, var4.getMessage(), (Throwable)var4);
         this.frameBody = new FrameBodyUnsupported(var1);
      } catch (InstantiationException var5) {
         logger.log(Level.SEVERE, var5.getMessage(), (Throwable)var5);
         throw new RuntimeException(var5);
      } catch (IllegalAccessException var6) {
         logger.log(Level.SEVERE, var6.getMessage(), (Throwable)var6);
         throw new RuntimeException(var6);
      }

      this.frameBody.setHeader(this);
      Logger var10 = logger;
      StringBuilder var7 = new StringBuilder();
      var7.append("Created empty frame of type");
      var7.append(this.identifier);
      var7.append("with frame body of");
      var7.append(var8);
      var10.config(var7.toString());
   }

   public ID3v22Frame(ByteBuffer var1) throws InvalidFrameException, InvalidDataTypeException {
      this(var1, "");
   }

   public ID3v22Frame(ByteBuffer var1, String var2) throws InvalidFrameException, InvalidDataTypeException {
      super();
      this.setLoggingFilename(var2);
      this.read(var1);
   }

   public ID3v22Frame(AbstractID3v2Frame var1) throws InvalidFrameException {
      super();
      logger.config("Creating frame from a frame of a different version");
      if (!(var1 instanceof ID3v22Frame)) {
         if (var1 instanceof ID3v24Frame) {
            this.createV22FrameFromV23Frame(new ID3v23Frame(var1));
         } else if (var1 instanceof ID3v23Frame) {
            this.createV22FrameFromV23Frame((ID3v23Frame)var1);
         }

         this.frameBody.setHeader(this);
         logger.config("Created frame from a frame of a different version");
      } else {
         throw new UnsupportedOperationException("Copy Constructor not called. Please type cast the argument");
      }
   }

   public ID3v22Frame(ID3v22Frame var1) {
      super(var1);
      logger.config("Creating frame from a frame of same version");
   }

   public ID3v22Frame(AbstractID3v2FrameBody var1) {
      super(var1);
   }

   private void createV22FrameFromV23Frame(ID3v23Frame var1) throws InvalidFrameException {
      this.identifier = ID3Tags.convertFrameID23To22(var1.getIdentifier());
      if (this.identifier != null) {
         Logger var3 = logger;
         StringBuilder var2 = new StringBuilder();
         var2.append("V2:Orig id is:");
         var2.append(var1.getIdentifier());
         var2.append(":New id is:");
         var2.append(this.identifier);
         var3.config(var2.toString());
         this.frameBody = (AbstractID3v2FrameBody)ID3Tags.copyObject(var1.getBody());
      } else if (ID3Tags.isID3v23FrameIdentifier(var1.getIdentifier())) {
         this.identifier = ID3Tags.forceFrameID23To22(var1.getIdentifier());
         if (this.identifier == null) {
            StringBuilder var5 = new StringBuilder();
            var5.append("Unable to convert v23 frame:");
            var5.append(var1.getIdentifier());
            var5.append(" to a v22 frame");
            throw new InvalidFrameException(var5.toString());
         }

         Logger var4 = logger;
         StringBuilder var9 = new StringBuilder();
         var9.append("V2:Force:Orig id is:");
         var9.append(var1.getIdentifier());
         var9.append(":New id is:");
         var9.append(this.identifier);
         var4.config(var9.toString());
         this.frameBody = this.readBody(this.identifier, (AbstractID3v2FrameBody)var1.getBody());
      } else if (var1.getBody() instanceof FrameBodyDeprecated) {
         if (ID3Tags.isID3v22FrameIdentifier(var1.getIdentifier())) {
            this.frameBody = var1.getBody();
            this.identifier = var1.getIdentifier();
            Logger var6 = logger;
            StringBuilder var10 = new StringBuilder();
            var10.append("DEPRECATED:Orig id is:");
            var10.append(var1.getIdentifier());
            var10.append(":New id is:");
            var10.append(this.identifier);
            var6.config(var10.toString());
         } else {
            this.frameBody = new FrameBodyDeprecated((FrameBodyDeprecated)var1.getBody());
            this.identifier = var1.getIdentifier();
            Logger var11 = logger;
            StringBuilder var7 = new StringBuilder();
            var7.append("DEPRECATED:Orig id is:");
            var7.append(var1.getIdentifier());
            var7.append(":New id is:");
            var7.append(this.identifier);
            var11.config(var7.toString());
         }
      } else {
         this.frameBody = new FrameBodyUnsupported((FrameBodyUnsupported)var1.getBody());
         this.identifier = var1.getIdentifier();
         Logger var8 = logger;
         StringBuilder var12 = new StringBuilder();
         var12.append("v2:UNKNOWN:Orig id is:");
         var12.append(var1.getIdentifier());
         var12.append(":New id is:");
         var12.append(this.identifier);
         var8.config(var12.toString());
      }
   }

   private int decodeSize(byte[] var1) {
      int var2 = new BigInteger(var1).intValue();
      if (var2 < 0) {
         Logger var4 = logger;
         StringBuilder var3 = new StringBuilder();
         var3.append("Invalid Frame Size of:");
         var3.append(var2);
         var3.append("Decoded from bin:");
         var3.append(Integer.toBinaryString(var2));
         var3.append("Decoded from hex:");
         var3.append(Integer.toHexString(var2));
         var4.warning(var3.toString());
      }

      return var2;
   }

   private void encodeSize(ByteBuffer var1, int var2) {
      var1.put((byte)((0xFF0000 & var2) >> 16));
      var1.put((byte)((0xFF00 & var2) >> 8));
      var1.put((byte)(var2 & 0xFF));
      Logger var4 = logger;
      StringBuilder var3 = new StringBuilder();
      var3.append("Frame Size Is Actual:");
      var3.append(var2);
      var3.append(":Encoded bin:");
      var3.append(Integer.toBinaryString(var2));
      var3.append(":Encoded Hex");
      var3.append(Integer.toHexString(var2));
      var4.fine(var3.toString());
   }

   @Override
   public void createStructure() {
      MP3File.getStructureFormatter().openHeadingElement("frame", this.getIdentifier());
      MP3File.getStructureFormatter().addElement("frameSize", this.frameSize);
      this.frameBody.createStructure();
      MP3File.getStructureFormatter().closeHeadingElement("frame");
   }

   @Override
   public boolean equals(Object var1) {
      boolean var2 = true;
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof ID3v22Frame)) {
         return false;
      } else {
         var1 = var1;
         if (!EqualsUtil.areEqual(this.statusFlags, var1.statusFlags) || !EqualsUtil.areEqual(this.encodingFlags, var1.encodingFlags) || !super.equals(var1)) {
            var2 = false;
         }

         return var2;
      }
   }

   @Override
   protected int getFrameHeaderSize() {
      return 6;
   }

   @Override
   protected int getFrameIdSize() {
      return 3;
   }

   @Override
   protected int getFrameSizeSize() {
      return 3;
   }

   @Override
   public int getSize() {
      return this.frameBody.getSize() + this.getFrameHeaderSize();
   }

   @Override
   public boolean isBinary() {
      return ID3v22Frames.getInstanceOf().isBinary(this.getId());
   }

   @Override
   public boolean isCommon() {
      return ID3v22Frames.getInstanceOf().isCommon(this.getId());
   }

   @Override
   protected boolean isPadding(byte[] var1) {
      return var1[0] == 0 && var1[1] == 0 && var1[2] == 0;
   }

   public boolean isValidID3v2FrameIdentifier(String var1) {
      return validFrameIdentifier.matcher(var1).matches();
   }

   @Override
   public void read(ByteBuffer var1) throws InvalidFrameException, InvalidDataTypeException {
      String var3 = this.readIdentifier(var1);
      byte[] var2 = new byte[this.getFrameSizeSize()];
      if (this.isValidID3v2FrameIdentifier(var3)) {
         var1.get(var2, 0, this.getFrameSizeSize());
         this.frameSize = this.decodeSize(var2);
         if (this.frameSize >= 0) {
            if (this.frameSize != 0) {
               if (this.frameSize <= var1.remaining()) {
                  Logger var20 = logger;
                  StringBuilder var17 = new StringBuilder();
                  var17.append("Frame Size Is:");
                  var17.append(this.frameSize);
                  var20.fine(var17.toString());
                  String var21 = ID3Tags.convertFrameID22To24(var3);
                  String var18 = var21;
                  if (var21 == null) {
                     String var22 = ID3Tags.convertFrameID22To23(var3);
                     var18 = var22;
                     if (var22 == null) {
                        if (ID3Tags.isID3v22FrameIdentifier(var3)) {
                           var18 = var3;
                        } else {
                           var18 = "Unsupported";
                        }
                     }
                  }

                  Logger var5 = logger;
                  StringBuilder var23 = new StringBuilder();
                  var23.append("Identifier was:");
                  var23.append(var3);
                  var23.append(" reading using:");
                  var23.append(var18);
                  var5.fine(var23.toString());
                  ByteBuffer var19 = var1.slice();
                  ((Buffer)var19).limit(this.frameSize);

                  try {
                     this.frameBody = this.readBody(var18, var19, this.frameSize);
                  } finally {
                     ((Buffer)var1).position(var1.position() + this.frameSize);
                  }
               } else {
                  Logger var12 = logger;
                  StringBuilder var16 = new StringBuilder();
                  var16.append("Invalid Frame size larger than size before mp3 audio:");
                  var16.append(var3);
                  var12.warning(var16.toString());
                  StringBuilder var13 = new StringBuilder();
                  var13.append(var3);
                  var13.append(" is invalid frame");
                  throw new InvalidFrameException(var13.toString());
               }
            } else {
               Logger var15 = logger;
               StringBuilder var10 = new StringBuilder();
               var10.append("Empty Frame:");
               var10.append(var3);
               var15.warning(var10.toString());
               StringBuilder var11 = new StringBuilder();
               var11.append(var3);
               var11.append(" is empty frame");
               throw new EmptyFrameException(var11.toString());
            }
         } else {
            StringBuilder var9 = new StringBuilder();
            var9.append(var3);
            var9.append(" has invalid size of:");
            var9.append(this.frameSize);
            throw new InvalidFrameException(var9.toString());
         }
      } else {
         Logger var4 = logger;
         StringBuilder var14 = new StringBuilder();
         var14.append("Invalid identifier:");
         var14.append(var3);
         var4.config(var14.toString());
         ((Buffer)var1).position(var1.position() - (this.getFrameIdSize() - 1));
         StringBuilder var8 = new StringBuilder();
         var8.append(this.getLoggingFilename());
         var8.append(":");
         var8.append(var3);
         var8.append(":is not a valid ID3v2.20 frame");
         throw new InvalidFrameIdentifierException(var8.toString());
      }
   }

   @Override
   public void setEncoding(String var1) {
      Integer var2 = TextEncoding.getInstanceOf().getIdForValue(var1);
      if (var1 != null && var2 < 2) {
         this.getBody().setTextEncoding(var2.byteValue());
      }
   }

   @Override
   public void write(ByteArrayOutputStream var1) {
      Logger var3 = logger;
      StringBuilder var2 = new StringBuilder();
      var2.append("Write Frame to Buffer");
      var2.append(this.getIdentifier());
      var3.config(var2.toString());
      ByteBuffer var6 = ByteBuffer.allocate(this.getFrameHeaderSize());
      ByteArrayOutputStream var5 = new ByteArrayOutputStream();
      ((AbstractID3v2FrameBody)this.frameBody).write(var5);
      var6.put(Utils.getDefaultBytes(this.getIdentifier(), "ISO-8859-1"), 0, this.getFrameIdSize());
      this.encodeSize(var6, this.frameBody.getSize());

      try {
         var1.write(var6.array());
         var1.write(var5.toByteArray());
      } catch (IOException var4) {
         throw new RuntimeException(var4);
      }
   }
}
