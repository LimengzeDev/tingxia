package org.jaudiotagger.tag.id3;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.util.logging.Logger;
import java.util.regex.Pattern;
import org.jaudiotagger.audio.generic.Utils;
import org.jaudiotagger.audio.mp3.MP3File;
import org.jaudiotagger.logging.Hex;
import org.jaudiotagger.tag.EmptyFrameException;
import org.jaudiotagger.tag.InvalidDataTypeException;
import org.jaudiotagger.tag.InvalidFrameException;
import org.jaudiotagger.tag.InvalidFrameIdentifierException;
import org.jaudiotagger.tag.id3.framebody.AbstractID3v2FrameBody;
import org.jaudiotagger.tag.id3.framebody.FrameBodyDeprecated;
import org.jaudiotagger.tag.id3.framebody.FrameBodyUnsupported;
import org.jaudiotagger.tag.id3.framebody.ID3v23FrameBody;
import org.jaudiotagger.tag.id3.valuepair.TextEncoding;
import org.jaudiotagger.utils.EqualsUtil;

public class ID3v23Frame extends AbstractID3v2Frame {
   protected static final int FRAME_COMPRESSION_UNCOMPRESSED_SIZE = 4;
   protected static final int FRAME_ENCRYPTION_INDICATOR_SIZE = 1;
   protected static final int FRAME_FLAGS_SIZE = 2;
   protected static final int FRAME_GROUPING_INDICATOR_SIZE = 1;
   protected static final int FRAME_HEADER_SIZE = 10;
   protected static final int FRAME_ID_SIZE = 4;
   protected static final int FRAME_SIZE_SIZE = 4;
   private static Pattern validFrameIdentifier = Pattern.compile("[A-Z][0-9A-Z]{3}");
   private int encryptionMethod;
   private int groupIdentifier;

   public ID3v23Frame() {
   }

   public ID3v23Frame(String var1) {
      super(var1);
      this.statusFlags = new ID3v23Frame.StatusFlags(this);
      this.encodingFlags = new ID3v23Frame.EncodingFlags(this);
   }

   public ID3v23Frame(ByteBuffer var1) throws InvalidFrameException, InvalidDataTypeException {
      this(var1, "");
   }

   public ID3v23Frame(ByteBuffer var1, String var2) throws InvalidFrameException, InvalidDataTypeException {
      this.setLoggingFilename(var2);
      this.read(var1);
   }

   public ID3v23Frame(AbstractID3v2Frame var1) throws InvalidFrameException {
      logger.finer("Creating frame from a frame of a different version");
      if (!(var1 instanceof ID3v23Frame)) {
         boolean var2 = var1 instanceof ID3v24Frame;
         if (var2) {
            this.statusFlags = new ID3v23Frame.StatusFlags(this, (ID3v24Frame.StatusFlags)var1.getStatusFlags());
            this.encodingFlags = new ID3v23Frame.EncodingFlags(this, var1.getEncodingFlags().getFlags());
         }

         if (var2) {
            if (var1.getBody() instanceof FrameBodyUnsupported) {
               this.frameBody = new FrameBodyUnsupported((FrameBodyUnsupported)var1.getBody());
               this.frameBody.setHeader(this);
               this.identifier = var1.getIdentifier();
               Logger var12 = logger;
               StringBuilder var23 = new StringBuilder();
               var23.append("UNKNOWN:Orig id is:");
               var23.append(var1.getIdentifier());
               var23.append(":New id is:");
               var23.append(this.identifier);
               var12.config(var23.toString());
               return;
            }

            if (!(var1.getBody() instanceof FrameBodyDeprecated)) {
               if (ID3Tags.isID3v24FrameIdentifier(var1.getIdentifier())) {
                  logger.finer("isID3v24FrameIdentifier");
                  this.identifier = ID3Tags.convertFrameID24To23(var1.getIdentifier());
                  if (this.identifier != null) {
                     Logger var22 = logger;
                     StringBuilder var11 = new StringBuilder();
                     var11.append("V4:Orig id is:");
                     var11.append(var1.getIdentifier());
                     var11.append(":New id is:");
                     var11.append(this.identifier);
                     var22.finer(var11.toString());
                     this.frameBody = (AbstractTagFrameBody)ID3Tags.copyObject(var1.getBody());
                     this.frameBody.setHeader(this);
                     this.frameBody.setTextEncoding(ID3TextEncodingConversion.getTextEncoding(this, this.frameBody.getTextEncoding()));
                     return;
                  }

                  this.identifier = ID3Tags.forceFrameID24To23(var1.getIdentifier());
                  if (this.identifier != null) {
                     Logger var10 = logger;
                     StringBuilder var21 = new StringBuilder();
                     var21.append("V4:Orig id is:");
                     var21.append(var1.getIdentifier());
                     var21.append(":New id is:");
                     var21.append(this.identifier);
                     var10.finer(var21.toString());
                     this.frameBody = this.readBody(this.identifier, (AbstractID3v2FrameBody)var1.getBody());
                     this.frameBody.setHeader(this);
                     this.frameBody.setTextEncoding(ID3TextEncodingConversion.getTextEncoding(this, this.frameBody.getTextEncoding()));
                     return;
                  }

                  ByteArrayOutputStream var8 = new ByteArrayOutputStream();
                  ((AbstractID3v2FrameBody)var1.getBody()).write(var8);
                  this.identifier = var1.getIdentifier();
                  this.frameBody = new FrameBodyUnsupported(this.identifier, var8.toByteArray());
                  this.frameBody.setHeader(this);
                  Logger var20 = logger;
                  StringBuilder var9 = new StringBuilder();
                  var9.append("V4:Orig id is:");
                  var9.append(var1.getIdentifier());
                  var9.append(":New Id Unsupported is:");
                  var9.append(this.identifier);
                  var20.finer(var9.toString());
                  return;
               }

               Logger var6 = logger;
               StringBuilder var19 = new StringBuilder();
               var19.append("Orig id is:");
               var19.append(var1.getIdentifier());
               var19.append("Unable to create Frame Body");
               var6.severe(var19.toString());
               StringBuilder var7 = new StringBuilder();
               var7.append("Orig id is:");
               var7.append(var1.getIdentifier());
               var7.append("Unable to create Frame Body");
               throw new InvalidFrameException(var7.toString());
            }

            if (!ID3Tags.isID3v23FrameIdentifier(var1.getIdentifier())) {
               this.frameBody = new FrameBodyDeprecated((FrameBodyDeprecated)var1.getBody());
               this.frameBody.setHeader(this);
               this.frameBody.setTextEncoding(ID3TextEncodingConversion.getTextEncoding(this, this.frameBody.getTextEncoding()));
               this.identifier = var1.getIdentifier();
               Logger var5 = logger;
               StringBuilder var18 = new StringBuilder();
               var18.append("DEPRECATED:Orig id is:");
               var18.append(var1.getIdentifier());
               var18.append(":New id is:");
               var18.append(this.identifier);
               var5.config(var18.toString());
               return;
            }

            this.frameBody = ((FrameBodyDeprecated)var1.getBody()).getOriginalFrameBody();
            this.frameBody.setHeader(this);
            this.frameBody.setTextEncoding(ID3TextEncodingConversion.getTextEncoding(this, this.frameBody.getTextEncoding()));
            this.identifier = var1.getIdentifier();
            Logger var3 = logger;
            StringBuilder var4 = new StringBuilder();
            var4.append("DEPRECATED:Orig id is:");
            var4.append(var1.getIdentifier());
            var4.append(":New id is:");
            var4.append(this.identifier);
            var3.config(var4.toString());
         } else if (var1 instanceof ID3v22Frame) {
            if (!ID3Tags.isID3v22FrameIdentifier(var1.getIdentifier())) {
               this.frameBody = new FrameBodyUnsupported((FrameBodyUnsupported)var1.getBody());
               this.frameBody.setHeader(this);
               this.identifier = var1.getIdentifier();
               Logger var17 = logger;
               StringBuilder var28 = new StringBuilder();
               var28.append("UNKNOWN:Orig id is:");
               var28.append(var1.getIdentifier());
               var28.append(":New id is:");
               var28.append(this.identifier);
               var17.config(var28.toString());
               return;
            }

            this.identifier = ID3Tags.convertFrameID22To23(var1.getIdentifier());
            if (this.identifier != null) {
               Logger var27 = logger;
               StringBuilder var16 = new StringBuilder();
               var16.append("V3:Orig id is:");
               var16.append(var1.getIdentifier());
               var16.append(":New id is:");
               var16.append(this.identifier);
               var27.config(var16.toString());
               this.frameBody = (AbstractTagFrameBody)ID3Tags.copyObject(var1.getBody());
               this.frameBody.setHeader(this);
               return;
            }

            if (ID3Tags.isID3v22FrameIdentifier(var1.getIdentifier())) {
               this.identifier = ID3Tags.forceFrameID22To23(var1.getIdentifier());
               if (this.identifier != null) {
                  Logger var26 = logger;
                  StringBuilder var15 = new StringBuilder();
                  var15.append("V22Orig id is:");
                  var15.append(var1.getIdentifier());
                  var15.append("New id is:");
                  var15.append(this.identifier);
                  var26.config(var15.toString());
                  this.frameBody = this.readBody(this.identifier, (AbstractID3v2FrameBody)var1.getBody());
                  this.frameBody.setHeader(this);
                  return;
               }

               this.frameBody = new FrameBodyDeprecated((AbstractID3v2FrameBody)var1.getBody());
               this.frameBody.setHeader(this);
               this.identifier = var1.getIdentifier();
               Logger var14 = logger;
               StringBuilder var25 = new StringBuilder();
               var25.append("Deprecated:V22:orig id id is:");
               var25.append(var1.getIdentifier());
               var25.append(":New id is:");
               var25.append(this.identifier);
               var14.config(var25.toString());
               return;
            }
         }

         Logger var13 = logger;
         StringBuilder var24 = new StringBuilder();
         var24.append("Frame is unknown version:");
         var24.append(var1.getClass());
         var13.warning(var24.toString());
      } else {
         throw new UnsupportedOperationException("Copy Constructor not called. Please type cast the argument");
      }
   }

   public ID3v23Frame(ID3v23Frame var1) {
      super(var1);
      this.statusFlags = new ID3v23Frame.StatusFlags(this, var1.getStatusFlags().getOriginalFlags());
      this.encodingFlags = new ID3v23Frame.EncodingFlags(this, var1.getEncodingFlags().getFlags());
   }

   @Override
   public void createStructure() {
      MP3File.getStructureFormatter().openHeadingElement("frame", this.getIdentifier());
      MP3File.getStructureFormatter().addElement("frameSize", this.frameSize);
      this.statusFlags.createStructure();
      this.encodingFlags.createStructure();
      this.frameBody.createStructure();
      MP3File.getStructureFormatter().closeHeadingElement("frame");
   }

   @Override
   public boolean equals(Object var1) {
      boolean var2 = true;
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof ID3v23Frame)) {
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
   public AbstractID3v2Frame.EncodingFlags getEncodingFlags() {
      return this.encodingFlags;
   }

   public int getEncryptionMethod() {
      return this.encryptionMethod;
   }

   @Override
   protected int getFrameHeaderSize() {
      return 10;
   }

   @Override
   protected int getFrameIdSize() {
      return 4;
   }

   @Override
   protected int getFrameSizeSize() {
      return 4;
   }

   public int getGroupIdentifier() {
      return this.groupIdentifier;
   }

   @Override
   public int getSize() {
      return this.frameBody.getSize() + 10;
   }

   @Override
   public AbstractID3v2Frame.StatusFlags getStatusFlags() {
      return this.statusFlags;
   }

   @Override
   public boolean isBinary() {
      return ID3v23Frames.getInstanceOf().isBinary(this.getId());
   }

   @Override
   public boolean isCommon() {
      return ID3v23Frames.getInstanceOf().isCommon(this.getId());
   }

   public boolean isValidID3v2FrameIdentifier(String var1) {
      return validFrameIdentifier.matcher(var1).matches();
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public void read(ByteBuffer var1) throws InvalidFrameException, InvalidDataTypeException {
      String var6 = this.readIdentifier(var1);
      if (!this.isValidID3v2FrameIdentifier(var6)) {
         Logger var63 = logger;
         StringBuilder var54 = new StringBuilder();
         var54.append(this.getLoggingFilename());
         var54.append(":Invalid identifier:");
         var54.append(var6);
         var63.config(var54.toString());
         ((Buffer)var1).position(var1.position() - (this.getFrameIdSize() - 1));
         StringBuilder var44 = new StringBuilder();
         var44.append(this.getLoggingFilename());
         var44.append(":");
         var44.append(var6);
         var44.append(":is not a valid ID3v2.30 frame");
         throw new InvalidFrameIdentifierException(var44.toString());
      } else {
         this.frameSize = var1.getInt();
         if (this.frameSize >= 0) {
            if (this.frameSize == 0) {
               Logger var53 = logger;
               StringBuilder var62 = new StringBuilder();
               var62.append(this.getLoggingFilename());
               var62.append(":Empty Frame Size:");
               var62.append(var6);
               var53.warning(var62.toString());
               var1.get();
               var1.get();
               StringBuilder var43 = new StringBuilder();
               var43.append(var6);
               var43.append(" is empty frame");
               throw new EmptyFrameException(var43.toString());
            } else if (this.frameSize <= var1.remaining()) {
               this.statusFlags = new ID3v23Frame.StatusFlags(this, var1.get());
               this.encodingFlags = new ID3v23Frame.EncodingFlags(this, var1.get());
               String var55 = ID3Tags.convertFrameID23To24(var6);
               String var49 = var55;
               if (var55 == null) {
                  if (ID3Tags.isID3v23FrameIdentifier(var6)) {
                     var49 = var6;
                  } else {
                     var49 = "Unsupported";
                  }
               }

               Logger var8 = logger;
               StringBuilder var56 = new StringBuilder();
               var56.append(this.getLoggingFilename());
               var56.append(":Identifier was:");
               var56.append(var6);
               var56.append(" reading using:");
               var56.append(var49);
               var56.append("with frame size:");
               var56.append(this.frameSize);
               var8.fine(var56.toString());
               int var3 = 0;
               int var4 = -1;
               if (((ID3v23Frame.EncodingFlags)this.encodingFlags).isCompression()) {
                  var4 = var1.getInt();
                  var3 = 4;
                  Logger var57 = logger;
                  StringBuilder var64 = new StringBuilder();
                  var64.append(this.getLoggingFilename());
                  var64.append(":Decompressed frame size is:");
                  var64.append(var4);
                  var57.fine(var64.toString());
               }

               int var2 = var3;
               if (((ID3v23Frame.EncodingFlags)this.encodingFlags).isEncryption()) {
                  var2 = var3 + 1;
                  this.encryptionMethod = var1.get();
               }

               var3 = var2;
               if (((ID3v23Frame.EncodingFlags)this.encodingFlags).isGrouping()) {
                  var3 = var2 + 1;
                  this.groupIdentifier = var1.get();
               }

               if (((ID3v23Frame.EncodingFlags)this.encodingFlags).isNonStandardFlags()) {
                  Logger var58 = logger;
                  StringBuilder var65 = new StringBuilder();
                  var65.append(this.getLoggingFilename());
                  var65.append(":InvalidEncodingFlags:");
                  var65.append(Hex.asHex(((ID3v23Frame.EncodingFlags)this.encodingFlags).getFlags()));
                  var58.severe(var65.toString());
               }

               if (((ID3v23Frame.EncodingFlags)this.encodingFlags).isCompression() && var4 > this.frameSize * 100) {
                  StringBuilder var42 = new StringBuilder();
                  var42.append(var6);
                  var42.append(" is invalid frame, frame size ");
                  var42.append(this.frameSize);
                  var42.append(" cannot be:");
                  var42.append(var4);
                  var42.append(" when uncompressed");
                  throw new InvalidFrameException(var42.toString());
               } else {
                  var2 = this.frameSize - var3;
                  if (var2 <= 0) {
                     StringBuilder var41 = new StringBuilder();
                     var41.append(var6);
                     var41.append(" is invalid frame, realframeSize is:");
                     var41.append(var2);
                     throw new InvalidFrameException(var41.toString());
                  } else {
                     label430: {
                        Throwable var10000;
                        label454: {
                           label451: {
                              label455: {
                                 try {
                                    if (((ID3v23Frame.EncodingFlags)this.encodingFlags).isCompression()) {
                                       var60 = ID3Compression.uncompress(var6, this.getLoggingFilename(), var1, var4, var2);
                                       if (!((ID3v23Frame.EncodingFlags)this.encodingFlags).isEncryption()) {
                                          break label455;
                                       }

                                       this.frameBody = this.readEncryptedBody(var49, var60, var4);
                                       break label451;
                                    }
                                 } catch (Throwable var38) {
                                    var10000 = var38;
                                    boolean var10001 = false;
                                    break label454;
                                 }

                                 try {
                                    if (((ID3v23Frame.EncodingFlags)this.encodingFlags).isEncryption()) {
                                       this.frameBody = this.readEncryptedBody(var6, var1, this.frameSize);
                                       break label451;
                                    }
                                 } catch (Throwable var37) {
                                    var10000 = var37;
                                    boolean var66 = false;
                                    break label454;
                                 }

                                 try {
                                    ByteBuffer var59 = var1.slice();
                                    ((Buffer)var59).limit(var2);
                                    this.frameBody = this.readBody(var49, var59, var2);
                                    break label451;
                                 } catch (Throwable var35) {
                                    var10000 = var35;
                                    boolean var67 = false;
                                    break label454;
                                 }
                              }

                              try {
                                 this.frameBody = this.readBody(var49, var60, var4);
                              } catch (Throwable var36) {
                                 var10000 = var36;
                                 boolean var68 = false;
                                 break label454;
                              }
                           }

                           label403:
                           try {
                              if (!(this.frameBody instanceof ID3v23FrameBody)) {
                                 Logger var51 = logger;
                                 StringBuilder var61 = new StringBuilder();
                                 var61.append(this.getLoggingFilename());
                                 var61.append(":Converted frameBody with:");
                                 var61.append(var6);
                                 var61.append(" to deprecated frameBody");
                                 var51.config(var61.toString());
                                 FrameBodyDeprecated var52 = new FrameBodyDeprecated((AbstractID3v2FrameBody)this.frameBody);
                                 this.frameBody = var52;
                              }
                              break label430;
                           } catch (Throwable var34) {
                              var10000 = var34;
                              boolean var69 = false;
                              break label403;
                           }
                        }

                        Throwable var50 = var10000;
                        ((Buffer)var1).position(var1.position() + var2);
                        throw var50;
                     }

                     ((Buffer)var1).position(var1.position() + var2);
                  }
               }
            } else {
               Logger var7 = logger;
               StringBuilder var47 = new StringBuilder();
               var47.append(this.getLoggingFilename());
               var47.append(":Invalid Frame size of ");
               var47.append(this.frameSize);
               var47.append(" larger than size of");
               var47.append(var1.remaining());
               var47.append(" before mp3 audio:");
               var47.append(var6);
               var7.warning(var47.toString());
               var47 = new StringBuilder();
               var47.append(var6);
               var47.append(" is invalid frame:");
               var47.append(this.frameSize);
               var47.append(" larger than size of");
               var47.append(var1.remaining());
               var47.append(" before mp3 audio:");
               var47.append(var6);
               throw new InvalidFrameException(var47.toString());
            }
         } else {
            Logger var39 = logger;
            StringBuilder var5 = new StringBuilder();
            var5.append(this.getLoggingFilename());
            var5.append(":Invalid Frame Size:");
            var5.append(this.frameSize);
            var5.append(":");
            var5.append(var6);
            var39.warning(var5.toString());
            StringBuilder var40 = new StringBuilder();
            var40.append(var6);
            var40.append(" is invalid frame:");
            var40.append(this.frameSize);
            throw new InvalidFrameException(var40.toString());
         }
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
      Logger var4 = logger;
      StringBuilder var3 = new StringBuilder();
      var3.append("Writing frame to buffer:");
      var3.append(this.getIdentifier());
      var4.config(var3.toString());
      ByteBuffer var9 = ByteBuffer.allocate(10);
      ByteArrayOutputStream var8 = new ByteArrayOutputStream();
      ((AbstractID3v2FrameBody)this.frameBody).write(var8);
      if (this.getIdentifier().length() == 3) {
         StringBuilder var5 = new StringBuilder();
         var5.append(this.identifier);
         var5.append(' ');
         this.identifier = var5.toString();
      }

      var9.put(Utils.getDefaultBytes(this.getIdentifier(), "ISO-8859-1"), 0, 4);
      int var2 = this.frameBody.getSize();
      Logger var6 = logger;
      StringBuilder var10 = new StringBuilder();
      var10.append("Frame Size Is:");
      var10.append(var2);
      var6.fine(var10.toString());
      var9.putInt(this.frameBody.getSize());
      var9.put(this.statusFlags.getWriteFlags());
      ((ID3v23Frame.EncodingFlags)this.encodingFlags).unsetNonStandardFlags();
      ((ID3v23Frame.EncodingFlags)this.encodingFlags).unsetCompression();
      var9.put(this.encodingFlags.getFlags());

      try {
         var1.write(var9.array());
         if (((ID3v23Frame.EncodingFlags)this.encodingFlags).isEncryption()) {
            var1.write(this.encryptionMethod);
         }

         if (((ID3v23Frame.EncodingFlags)this.encodingFlags).isGrouping()) {
            var1.write(this.groupIdentifier);
         }

         var1.write(var8.toByteArray());
      } catch (IOException var7) {
         throw new RuntimeException(var7);
      }
   }

   class EncodingFlags extends AbstractID3v2Frame.EncodingFlags {
      public static final int MASK_COMPRESSION = 128;
      public static final int MASK_ENCRYPTION = 64;
      public static final int MASK_GROUPING_IDENTITY = 32;
      public static final String TYPE_COMPRESSION = "compression";
      public static final String TYPE_ENCRYPTION = "encryption";
      public static final String TYPE_GROUPIDENTITY = "groupidentity";
      final ID3v23Frame this$0;

      public EncodingFlags(ID3v23Frame var1) {
         super(var1);
         this.this$0 = var1;
      }

      public EncodingFlags(ID3v23Frame var1, byte var2) {
         super(var1, var2);
         this.this$0 = var1;
         this.logEnabledFlags();
      }

      @Override
      public void createStructure() {
         MP3File.getStructureFormatter().openHeadingElement("encodingFlags", "");
         MP3File.getStructureFormatter().addElement("compression", this.flags & 128);
         MP3File.getStructureFormatter().addElement("encryption", this.flags & 64);
         MP3File.getStructureFormatter().addElement("groupidentity", this.flags & 32);
         MP3File.getStructureFormatter().closeHeadingElement("encodingFlags");
      }

      public boolean isCompression() {
         boolean var1;
         if ((this.flags & 128) > 0) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public boolean isEncryption() {
         boolean var1;
         if ((this.flags & 64) > 0) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public boolean isGrouping() {
         boolean var1;
         if ((this.flags & 32) > 0) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public boolean isNonStandardFlags() {
         byte var1 = this.flags;
         boolean var3 = true;
         boolean var2 = var3;
         if ((var1 & 16) <= 0) {
            var2 = var3;
            if ((this.flags & 8) <= 0) {
               var2 = var3;
               if ((this.flags & 4) <= 0) {
                  var2 = var3;
                  if ((this.flags & 2) <= 0) {
                     if ((this.flags & 1) > 0) {
                        var2 = var3;
                     } else {
                        var2 = false;
                     }
                  }
               }
            }
         }

         return var2;
      }

      public void logEnabledFlags() {
         if (this.isNonStandardFlags()) {
            Logger var2 = AbstractTagItem.logger;
            StringBuilder var1 = new StringBuilder();
            var1.append(this.this$0.getLoggingFilename());
            var1.append(":");
            var1.append(this.this$0.identifier);
            var1.append(":Unknown Encoding Flags:");
            var1.append(Hex.asHex(this.flags));
            var2.warning(var1.toString());
         }

         if (this.isCompression()) {
            Logger var3 = AbstractTagItem.logger;
            StringBuilder var6 = new StringBuilder();
            var6.append(this.this$0.getLoggingFilename());
            var6.append(":");
            var6.append(this.this$0.identifier);
            var6.append(" is compressed");
            var3.warning(var6.toString());
         }

         if (this.isEncryption()) {
            Logger var7 = AbstractTagItem.logger;
            StringBuilder var4 = new StringBuilder();
            var4.append(this.this$0.getLoggingFilename());
            var4.append(":");
            var4.append(this.this$0.identifier);
            var4.append(" is encrypted");
            var7.warning(var4.toString());
         }

         if (this.isGrouping()) {
            Logger var5 = AbstractTagItem.logger;
            StringBuilder var8 = new StringBuilder();
            var8.append(this.this$0.getLoggingFilename());
            var8.append(":");
            var8.append(this.this$0.identifier);
            var8.append(" is grouped");
            var5.warning(var8.toString());
         }
      }

      public void setCompression() {
         this.flags = (byte)(this.flags | 128);
      }

      public void setEncryption() {
         this.flags = (byte)(this.flags | 64);
      }

      public void setGrouping() {
         this.flags = (byte)(this.flags | 32);
      }

      public void unsetCompression() {
         this.flags = (byte)(this.flags & 127);
      }

      public void unsetEncryption() {
         this.flags &= -65;
      }

      public void unsetGrouping() {
         this.flags &= -33;
      }

      public void unsetNonStandardFlags() {
         if (this.isNonStandardFlags()) {
            Logger var1 = AbstractTagItem.logger;
            StringBuilder var2 = new StringBuilder();
            var2.append(this.this$0.getLoggingFilename());
            var2.append(":");
            var2.append(this.this$0.getIdentifier());
            var2.append(":Unsetting Unknown Encoding Flags:");
            var2.append(Hex.asHex(this.flags));
            var1.warning(var2.toString());
            this.flags &= -17;
            this.flags &= -9;
            this.flags &= -5;
            this.flags &= -3;
            this.flags &= -2;
         }
      }
   }

   class StatusFlags extends AbstractID3v2Frame.StatusFlags {
      public static final int MASK_FILE_ALTER_PRESERVATION = 64;
      public static final int MASK_READ_ONLY = 32;
      public static final int MASK_TAG_ALTER_PRESERVATION = 128;
      public static final String TYPE_FILEALTERPRESERVATION = "typeFileAlterPreservation";
      public static final String TYPE_READONLY = "typeReadOnly";
      public static final String TYPE_TAGALTERPRESERVATION = "typeTagAlterPreservation";
      final ID3v23Frame this$0;

      public StatusFlags(ID3v23Frame var1) {
         super(var1);
         this.this$0 = var1;
         this.originalFlags = 0;
         this.writeFlags = 0;
      }

      StatusFlags(ID3v23Frame var1, byte var2) {
         super(var1);
         this.this$0 = var1;
         this.originalFlags = var2;
         this.writeFlags = var2;
         this.modifyFlags();
      }

      StatusFlags(ID3v23Frame var1, ID3v24Frame.StatusFlags var2) {
         super(var1);
         this.this$0 = var1;
         this.originalFlags = this.convertV4ToV3Flags(var2.getOriginalFlags());
         this.writeFlags = this.originalFlags;
         this.modifyFlags();
      }

      private byte convertV4ToV3Flags(byte var1) {
         byte var2;
         if ((var1 & 32) != 0) {
            var2 = (byte)64;
         } else {
            var2 = 0;
         }

         byte var3 = var2;
         if ((var1 & 64) != 0) {
            var3 = (byte)(var2 | -128);
         }

         return var3;
      }

      @Override
      public void createStructure() {
         MP3File.getStructureFormatter().openHeadingElement("statusFlags", "");
         MP3File.getStructureFormatter().addElement("typeTagAlterPreservation", this.originalFlags & 128);
         MP3File.getStructureFormatter().addElement("typeFileAlterPreservation", this.originalFlags & 64);
         MP3File.getStructureFormatter().addElement("typeReadOnly", this.originalFlags & 32);
         MP3File.getStructureFormatter().closeHeadingElement("statusFlags");
      }

      protected void modifyFlags() {
         String var1 = this.this$0.getIdentifier();
         if (ID3v23Frames.getInstanceOf().isDiscardIfFileAltered(var1)) {
            this.writeFlags = (byte)(this.writeFlags | 64);
            this.writeFlags = (byte)(this.writeFlags & 127);
         } else {
            this.writeFlags &= -65;
            this.writeFlags = (byte)(this.writeFlags & 127);
         }
      }
   }
}
