package org.jaudiotagger.tag.id3;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.util.Iterator;
import java.util.logging.Logger;
import java.util.regex.Pattern;
import org.jaudiotagger.audio.generic.Utils;
import org.jaudiotagger.audio.mp3.MP3File;
import org.jaudiotagger.logging.ErrorMessage;
import org.jaudiotagger.logging.Hex;
import org.jaudiotagger.tag.EmptyFrameException;
import org.jaudiotagger.tag.InvalidDataTypeException;
import org.jaudiotagger.tag.InvalidFrameException;
import org.jaudiotagger.tag.InvalidFrameIdentifierException;
import org.jaudiotagger.tag.InvalidTagException;
import org.jaudiotagger.tag.TagOptionSingleton;
import org.jaudiotagger.tag.datatype.Lyrics3Line;
import org.jaudiotagger.tag.id3.framebody.AbstractID3v2FrameBody;
import org.jaudiotagger.tag.id3.framebody.FrameBodyCOMM;
import org.jaudiotagger.tag.id3.framebody.FrameBodyDeprecated;
import org.jaudiotagger.tag.id3.framebody.FrameBodySYLT;
import org.jaudiotagger.tag.id3.framebody.FrameBodyTALB;
import org.jaudiotagger.tag.id3.framebody.FrameBodyTCOM;
import org.jaudiotagger.tag.id3.framebody.FrameBodyTIT2;
import org.jaudiotagger.tag.id3.framebody.FrameBodyTMOO;
import org.jaudiotagger.tag.id3.framebody.FrameBodyTPE1;
import org.jaudiotagger.tag.id3.framebody.FrameBodyTXXX;
import org.jaudiotagger.tag.id3.framebody.FrameBodyUSLT;
import org.jaudiotagger.tag.id3.framebody.FrameBodyUnsupported;
import org.jaudiotagger.tag.id3.framebody.ID3v24FrameBody;
import org.jaudiotagger.tag.id3.valuepair.TextEncoding;
import org.jaudiotagger.tag.lyrics3.FieldFrameBodyAUT;
import org.jaudiotagger.tag.lyrics3.FieldFrameBodyEAL;
import org.jaudiotagger.tag.lyrics3.FieldFrameBodyEAR;
import org.jaudiotagger.tag.lyrics3.FieldFrameBodyETT;
import org.jaudiotagger.tag.lyrics3.FieldFrameBodyINF;
import org.jaudiotagger.tag.lyrics3.FieldFrameBodyLYR;
import org.jaudiotagger.tag.lyrics3.Lyrics3v2Field;
import org.jaudiotagger.utils.EqualsUtil;

public class ID3v24Frame extends AbstractID3v2Frame {
   protected static final int FRAME_DATA_LENGTH_SIZE = 4;
   protected static final int FRAME_ENCRYPTION_INDICATOR_SIZE = 1;
   protected static final int FRAME_FLAGS_SIZE = 2;
   protected static final int FRAME_GROUPING_INDICATOR_SIZE = 1;
   protected static final int FRAME_HEADER_SIZE = 10;
   protected static final int FRAME_ID_SIZE = 4;
   protected static final int FRAME_SIZE_SIZE = 4;
   private static Pattern validFrameIdentifier = Pattern.compile("[A-Z][0-9A-Z]{3}");
   private int encryptionMethod;
   private int groupIdentifier;

   public ID3v24Frame() {
   }

   public ID3v24Frame(String var1) {
      super(var1);
      this.statusFlags = new ID3v24Frame.StatusFlags(this);
      this.encodingFlags = new ID3v24Frame.EncodingFlags(this);
   }

   public ID3v24Frame(ByteBuffer var1) throws InvalidFrameException, InvalidDataTypeException {
      this(var1, "");
   }

   public ID3v24Frame(ByteBuffer var1, String var2) throws InvalidFrameException, InvalidDataTypeException {
      this.setLoggingFilename(var2);
      this.read(var1);
   }

   public ID3v24Frame(AbstractID3v2Frame var1) throws InvalidFrameException {
      if (!(var1 instanceof ID3v24Frame)) {
         boolean var2 = var1 instanceof ID3v23Frame;
         if (var2) {
            this.statusFlags = new ID3v24Frame.StatusFlags(this, (ID3v23Frame.StatusFlags)var1.getStatusFlags());
            this.encodingFlags = new ID3v24Frame.EncodingFlags(this, var1.getEncodingFlags().getFlags());
         } else {
            this.statusFlags = new ID3v24Frame.StatusFlags(this);
            this.encodingFlags = new ID3v24Frame.EncodingFlags(this);
         }

         if (var2) {
            this.createV24FrameFromV23Frame((ID3v23Frame)var1);
         } else if (var1 instanceof ID3v22Frame) {
            this.createV24FrameFromV23Frame(new ID3v23Frame(var1));
         }

         this.frameBody.setHeader(this);
      } else {
         throw new UnsupportedOperationException("Copy Constructor not called. Please type cast the argument");
      }
   }

   public ID3v24Frame(ID3v24Frame var1) {
      super(var1);
      this.statusFlags = new ID3v24Frame.StatusFlags(this, var1.getStatusFlags().getOriginalFlags());
      this.encodingFlags = new ID3v24Frame.EncodingFlags(this, var1.getEncodingFlags().getFlags());
   }

   public ID3v24Frame(Lyrics3v2Field var1) throws InvalidTagException {
      String var3 = var1.getIdentifier();
      if (var3.equals("IND")) {
         throw new InvalidTagException("Cannot create ID3v2.40 frame from Lyrics3 indications field.");
      } else {
         if (var3.equals("LYR")) {
            FieldFrameBodyLYR var8 = (FieldFrameBodyLYR)var1.getBody();
            Iterator var6 = var8.iterator();
            boolean var2 = var8.hasTimeStamp();
            FrameBodySYLT var5 = new FrameBodySYLT(0, "ENG", 2, 1, "", new byte[0]);
            FrameBodyUSLT var9 = new FrameBodyUSLT((byte)0, "ENG", "", "");

            while (var6.hasNext()) {
               Lyrics3Line var4 = (Lyrics3Line)var6.next();
               if (!var2) {
                  var9.addLyric(var4);
               }
            }

            if (var2) {
               this.frameBody = var5;
               this.frameBody.setHeader(this);
            } else {
               this.frameBody = var9;
               this.frameBody.setHeader(this);
            }
         } else if (var3.equals("INF")) {
            this.frameBody = new FrameBodyCOMM((byte)0, "ENG", "", ((FieldFrameBodyINF)var1.getBody()).getAdditionalInformation());
            this.frameBody.setHeader(this);
         } else if (var3.equals("AUT")) {
            this.frameBody = new FrameBodyTCOM((byte)0, ((FieldFrameBodyAUT)var1.getBody()).getAuthor());
            this.frameBody.setHeader(this);
         } else if (var3.equals("EAL")) {
            this.frameBody = new FrameBodyTALB((byte)0, ((FieldFrameBodyEAL)var1.getBody()).getAlbum());
            this.frameBody.setHeader(this);
         } else if (var3.equals("EAR")) {
            this.frameBody = new FrameBodyTPE1((byte)0, ((FieldFrameBodyEAR)var1.getBody()).getArtist());
            this.frameBody.setHeader(this);
         } else {
            if (!var3.equals("ETT")) {
               if (var3.equals("IMG")) {
                  throw new InvalidTagException("Cannot create ID3v2.40 frame from Lyrics3 image field.");
               }

               StringBuilder var7 = new StringBuilder();
               var7.append("Cannot caret ID3v2.40 frame from ");
               var7.append(var3);
               var7.append(" Lyrics3 field");
               throw new InvalidTagException(var7.toString());
            }

            this.frameBody = new FrameBodyTIT2((byte)0, ((FieldFrameBodyETT)var1.getBody()).getTitle());
            this.frameBody.setHeader(this);
         }
      }
   }

   private void checkIfFrameSizeThatIsNotSyncSafe(ByteBuffer var1) throws InvalidFrameException {
      if (this.frameSize > 127) {
         int var3 = var1.position();
         ((Buffer)var1).position(var3 - this.getFrameIdSize());
         int var2 = var1.getInt();
         ((Buffer)var1).position(var3 - this.getFrameIdSize());
         boolean var4 = ID3SyncSafeInteger.isBufferNotSyncSafe(var1);
         ((Buffer)var1).position(var3);
         if (var4) {
            Logger var5 = logger;
            StringBuilder var6 = new StringBuilder();
            var6.append(this.getLoggingFilename());
            var6.append(":");
            var6.append("Frame size is NOT stored as a sync safe integer:");
            var6.append(this.identifier);
            var5.warning(var6.toString());
            if (var2 > var1.remaining() - -this.getFrameFlagsSize()) {
               var5 = logger;
               StringBuilder var7 = new StringBuilder();
               var7.append(this.getLoggingFilename());
               var7.append(":");
               var7.append("Invalid Frame size larger than size before mp3 audio:");
               var7.append(this.identifier);
               var5.warning(var7.toString());
               StringBuilder var8 = new StringBuilder();
               var8.append(this.identifier);
               var8.append(" is invalid frame");
               throw new InvalidFrameException(var8.toString());
            }

            this.frameSize = var2;
         } else {
            byte[] var12 = new byte[this.getFrameIdSize()];
            ((Buffer)var1).position(this.frameSize + var3 + this.getFrameFlagsSize());
            if (var1.remaining() < this.getFrameIdSize()) {
               ((Buffer)var1).position(var3);
            } else {
               var1.get(var12, 0, this.getFrameIdSize());
               ((Buffer)var1).position(var3);
               if (!this.isValidID3v2FrameIdentifier(new String(var12)) && !ID3SyncSafeInteger.isBufferEmpty(var12)) {
                  if (var2 > var1.remaining() - this.getFrameFlagsSize()) {
                     ((Buffer)var1).position(var3);
                  } else {
                     var12 = new byte[this.getFrameIdSize()];
                     ((Buffer)var1).position(var3 + var2 + this.getFrameFlagsSize());
                     if (var1.remaining() >= this.getFrameIdSize()) {
                        var1.get(var12, 0, this.getFrameIdSize());
                        String var16 = new String(var12);
                        ((Buffer)var1).position(var3);
                        if (this.isValidID3v2FrameIdentifier(var16)) {
                           this.frameSize = var2;
                           Logger var14 = logger;
                           StringBuilder var9 = new StringBuilder();
                           var9.append(this.getLoggingFilename());
                           var9.append(":");
                           var9.append("Assuming frame size is NOT stored as a sync safe integer:");
                           var9.append(this.identifier);
                           var14.warning(var9.toString());
                        } else if (ID3SyncSafeInteger.isBufferEmpty(var12)) {
                           this.frameSize = var2;
                           Logger var15 = logger;
                           StringBuilder var10 = new StringBuilder();
                           var10.append(this.getLoggingFilename());
                           var10.append(":");
                           var10.append("Assuming frame size is NOT stored as a sync safe integer:");
                           var10.append(this.identifier);
                           var15.warning(var10.toString());
                        }
                     } else {
                        ((Buffer)var1).position(var3);
                        if (var1.remaining() == 0) {
                           this.frameSize = var2;
                        }
                     }
                  }
               }
            }
         }
      }
   }

   private void createV24FrameFromV23Frame(ID3v23Frame var1) throws InvalidFrameException {
      this.identifier = ID3Tags.convertFrameID23To24(var1.getIdentifier());
      Logger var3 = logger;
      StringBuilder var2 = new StringBuilder();
      var2.append("Creating V24frame from v23:");
      var2.append(var1.getIdentifier());
      var2.append(":");
      var2.append(this.identifier);
      var3.finer(var2.toString());
      if (var1.getBody() instanceof FrameBodyUnsupported) {
         this.frameBody = new FrameBodyUnsupported((FrameBodyUnsupported)var1.getBody());
         this.frameBody.setHeader(this);
         this.identifier = var1.getIdentifier();
         Logger var4 = logger;
         StringBuilder var9 = new StringBuilder();
         var9.append("V3:UnsupportedBody:Orig id is:");
         var9.append(var1.getIdentifier());
         var9.append(":New id is:");
         var9.append(this.identifier);
         var4.finer(var9.toString());
      } else if (this.identifier != null) {
         if (var1.getIdentifier().equals("TXXX") && ((FrameBodyTXXX)var1.getBody()).getDescription().equals("MOOD")) {
            this.frameBody = new FrameBodyTMOO((FrameBodyTXXX)var1.getBody());
            this.frameBody.setHeader(this);
            this.identifier = this.frameBody.getIdentifier();
         } else {
            Logger var5 = logger;
            StringBuilder var10 = new StringBuilder();
            var10.append("V3:Orig id is:");
            var10.append(var1.getIdentifier());
            var10.append(":New id is:");
            var10.append(this.identifier);
            var5.finer(var10.toString());
            this.frameBody = (AbstractTagFrameBody)ID3Tags.copyObject(var1.getBody());
            this.frameBody.setHeader(this);
         }
      } else if (ID3Tags.isID3v23FrameIdentifier(var1.getIdentifier())) {
         this.identifier = ID3Tags.forceFrameID23To24(var1.getIdentifier());
         if (this.identifier != null) {
            Logger var6 = logger;
            StringBuilder var11 = new StringBuilder();
            var11.append("V3:Orig id is:");
            var11.append(var1.getIdentifier());
            var11.append(":New id is:");
            var11.append(this.identifier);
            var6.config(var11.toString());
            this.frameBody = this.readBody(this.identifier, (AbstractID3v2FrameBody)var1.getBody());
            this.frameBody.setHeader(this);
         } else {
            this.frameBody = new FrameBodyDeprecated((AbstractID3v2FrameBody)var1.getBody());
            this.frameBody.setHeader(this);
            this.identifier = var1.getIdentifier();
            var3 = logger;
            var2 = new StringBuilder();
            var2.append("V3:Deprecated:Orig id is:");
            var2.append(var1.getIdentifier());
            var2.append(":New id is:");
            var2.append(this.identifier);
            var3.finer(var2.toString());
         }
      } else {
         this.frameBody = new FrameBodyUnsupported((FrameBodyUnsupported)var1.getBody());
         this.frameBody.setHeader(this);
         this.identifier = var1.getIdentifier();
         var3 = logger;
         var2 = new StringBuilder();
         var2.append("V3:Unknown:Orig id is:");
         var2.append(var1.getIdentifier());
         var2.append(":New id is:");
         var2.append(this.identifier);
         var3.finer(var2.toString());
      }
   }

   private void getFrameSize(ByteBuffer var1) throws InvalidFrameException {
      this.frameSize = ID3SyncSafeInteger.bufferToValue(var1);
      if (this.frameSize >= 0) {
         if (this.frameSize != 0) {
            if (this.frameSize <= var1.remaining() - 2) {
               this.checkIfFrameSizeThatIsNotSyncSafe(var1);
            } else {
               Logger var7 = logger;
               StringBuilder var10 = new StringBuilder();
               var10.append(this.getLoggingFilename());
               var10.append(":");
               var10.append("Invalid Frame size larger than size before mp3 audio:");
               var10.append(this.identifier);
               var7.warning(var10.toString());
               StringBuilder var8 = new StringBuilder();
               var8.append(this.identifier);
               var8.append(" is invalid frame");
               throw new InvalidFrameException(var8.toString());
            }
         } else {
            Logger var9 = logger;
            StringBuilder var3 = new StringBuilder();
            var3.append(this.getLoggingFilename());
            var3.append(":");
            var3.append("Empty Frame:");
            var3.append(this.identifier);
            var9.warning(var3.toString());
            var1.get();
            var1.get();
            StringBuilder var6 = new StringBuilder();
            var6.append(this.identifier);
            var6.append(" is empty frame");
            throw new EmptyFrameException(var6.toString());
         }
      } else {
         Logger var4 = logger;
         StringBuilder var2 = new StringBuilder();
         var2.append(this.getLoggingFilename());
         var2.append(":");
         var2.append("Invalid Frame size:");
         var2.append(this.identifier);
         var4.warning(var2.toString());
         StringBuilder var5 = new StringBuilder();
         var5.append(this.identifier);
         var5.append(" is invalid frame");
         throw new InvalidFrameException(var5.toString());
      }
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
      } else if (!(var1 instanceof ID3v24Frame)) {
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

   protected int getFrameFlagsSize() {
      return 2;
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
      return ID3v24Frames.getInstanceOf().isBinary(this.getId());
   }

   @Override
   public boolean isCommon() {
      return ID3v24Frames.getInstanceOf().isCommon(this.getId());
   }

   public boolean isValidID3v2FrameIdentifier(String var1) {
      return validFrameIdentifier.matcher(var1).matches();
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public void read(ByteBuffer var1) throws InvalidFrameException, InvalidDataTypeException {
      String var8 = this.readIdentifier(var1);
      boolean var6 = this.isValidID3v2FrameIdentifier(var8);
      int var3 = 1;
      if (var6) {
         this.getFrameSize(var1);
         this.statusFlags = new ID3v24Frame.StatusFlags(this, var1.get());
         this.encodingFlags = new ID3v24Frame.EncodingFlags(this, var1.get());
         byte var5 = -1;
         if (((ID3v24Frame.EncodingFlags)this.encodingFlags).isGrouping()) {
            this.groupIdentifier = var1.get();
         } else {
            var3 = 0;
         }

         int var2 = var3;
         if (((ID3v24Frame.EncodingFlags)this.encodingFlags).isEncryption()) {
            var2 = var3 + 1;
            this.encryptionMethod = var1.get();
         }

         int var4 = var2;
         var3 = var5;
         if (((ID3v24Frame.EncodingFlags)this.encodingFlags).isDataLengthIndicator()) {
            var3 = ID3SyncSafeInteger.bufferToValue(var1);
            var4 = var2 + 4;
            Logger var45 = logger;
            StringBuilder var51 = new StringBuilder();
            var51.append(this.getLoggingFilename());
            var51.append(":");
            var51.append("Frame Size Is:");
            var51.append(this.frameSize);
            var51.append(" Data Length Size:");
            var51.append(var3);
            var45.config(var51.toString());
         }

         var4 = this.frameSize - var4;
         ByteBuffer var46 = var1.slice();
         ((Buffer)var46).limit(var4);
         if (((ID3v24Frame.EncodingFlags)this.encodingFlags).isUnsynchronised()) {
            var46 = ID3Unsynchronization.synchronize(var46);
            var2 = var46.limit();
            Logger var52 = logger;
            StringBuilder var10 = new StringBuilder();
            var10.append(this.getLoggingFilename());
            var10.append(":");
            var10.append("Frame Size After Syncing is:");
            var10.append(var2);
            var52.config(var10.toString());
         } else {
            var2 = var4;
         }

         label332: {
            Throwable var10000;
            label344: {
               label341: {
                  label345: {
                     try {
                        if (((ID3v24Frame.EncodingFlags)this.encodingFlags).isCompression()) {
                           var46 = ID3Compression.uncompress(var8, this.getLoggingFilename(), var1, var3, var4);
                           if (!((ID3v24Frame.EncodingFlags)this.encodingFlags).isEncryption()) {
                              break label345;
                           }

                           this.frameBody = this.readEncryptedBody(var8, var46, var3);
                           break label341;
                        }
                     } catch (Throwable var40) {
                        var10000 = var40;
                        boolean var10001 = false;
                        break label344;
                     }

                     try {
                        if (((ID3v24Frame.EncodingFlags)this.encodingFlags).isEncryption()) {
                           ((Buffer)var1.slice()).limit(var4);
                           this.frameBody = this.readEncryptedBody(var8, var1, this.frameSize);
                           break label341;
                        }
                     } catch (Throwable var39) {
                        var10000 = var39;
                        boolean var54 = false;
                        break label344;
                     }

                     try {
                        this.frameBody = this.readBody(var8, var46, var2);
                        break label341;
                     } catch (Throwable var37) {
                        var10000 = var37;
                        boolean var55 = false;
                        break label344;
                     }
                  }

                  try {
                     this.frameBody = this.readBody(var8, var46, var3);
                  } catch (Throwable var38) {
                     var10000 = var38;
                     boolean var56 = false;
                     break label344;
                  }
               }

               label305:
               try {
                  if (!(this.frameBody instanceof ID3v24FrameBody)) {
                     Logger var49 = logger;
                     StringBuilder var53 = new StringBuilder();
                     var53.append(this.getLoggingFilename());
                     var53.append(":");
                     var53.append("Converted frame body with:");
                     var53.append(var8);
                     var53.append(" to deprecated framebody");
                     var49.config(var53.toString());
                     FrameBodyDeprecated var50 = new FrameBodyDeprecated((AbstractID3v2FrameBody)this.frameBody);
                     this.frameBody = var50;
                  }
                  break label332;
               } catch (Throwable var36) {
                  var10000 = var36;
                  boolean var57 = false;
                  break label305;
               }
            }

            Throwable var48 = var10000;
            ((Buffer)var1).position(var1.position() + var4);
            throw var48;
         }

         ((Buffer)var1).position(var1.position() + var4);
      } else {
         Logger var7 = logger;
         StringBuilder var9 = new StringBuilder();
         var9.append(this.getLoggingFilename());
         var9.append(":");
         var9.append("Invalid identifier:");
         var9.append(var8);
         var7.config(var9.toString());
         ((Buffer)var1).position(var1.position() - (this.getFrameIdSize() - 1));
         StringBuilder var41 = new StringBuilder();
         var41.append(this.getLoggingFilename());
         var41.append(":");
         var41.append(var8);
         var41.append(":is not a valid ID3v2.30 frame");
         throw new InvalidFrameIdentifierException(var41.toString());
      }
   }

   @Override
   public void setEncoding(String var1) {
      Integer var2 = TextEncoding.getInstanceOf().getIdForValue(var1);
      if (var1 != null && var2 < 4) {
         this.getBody().setTextEncoding(var2.byteValue());
      }
   }

   @Override
   public void write(ByteArrayOutputStream var1) {
      Logger var5 = logger;
      StringBuilder var4 = new StringBuilder();
      var4.append("Writing frame to file:");
      var4.append(this.getIdentifier());
      var5.config(var4.toString());
      ByteBuffer var6 = ByteBuffer.allocate(10);
      ByteArrayOutputStream var9 = new ByteArrayOutputStream();
      ((AbstractID3v2FrameBody)this.frameBody).write(var9);
      byte[] var11 = var9.toByteArray();
      boolean var2;
      if (TagOptionSingleton.getInstance().isUnsyncTags() && ID3Unsynchronization.requiresUnsynchronization(var11)) {
         var2 = true;
      } else {
         var2 = false;
      }

      byte[] var10 = var11;
      if (var2) {
         var10 = ID3Unsynchronization.unsynchronize(var11);
         Logger var7 = logger;
         StringBuilder var12 = new StringBuilder();
         var12.append("bodybytebuffer:sizeafterunsynchronisation:");
         var12.append(var10.length);
         var7.config(var12.toString());
      }

      if (this.getIdentifier().length() == 3) {
         StringBuilder var13 = new StringBuilder();
         var13.append(this.identifier);
         var13.append(' ');
         this.identifier = var13.toString();
      }

      var6.put(Utils.getDefaultBytes(this.getIdentifier(), "ISO-8859-1"), 0, 4);
      int var3 = var10.length;
      Logger var15 = logger;
      StringBuilder var14 = new StringBuilder();
      var14.append("Frame Size Is:");
      var14.append(var3);
      var15.fine(var14.toString());
      var6.put(ID3SyncSafeInteger.valueToBuffer(var3));
      var6.put(this.statusFlags.getWriteFlags());
      ((ID3v24Frame.EncodingFlags)this.encodingFlags).unsetNonStandardFlags();
      if (var2) {
         ((ID3v24Frame.EncodingFlags)this.encodingFlags).setUnsynchronised();
      } else {
         ((ID3v24Frame.EncodingFlags)this.encodingFlags).unsetUnsynchronised();
      }

      ((ID3v24Frame.EncodingFlags)this.encodingFlags).unsetCompression();
      ((ID3v24Frame.EncodingFlags)this.encodingFlags).unsetDataLengthIndicator();
      var6.put(this.encodingFlags.getFlags());

      try {
         var1.write(var6.array());
         if (((ID3v24Frame.EncodingFlags)this.encodingFlags).isEncryption()) {
            var1.write(this.encryptionMethod);
         }

         if (((ID3v24Frame.EncodingFlags)this.encodingFlags).isGrouping()) {
            var1.write(this.groupIdentifier);
         }

         var1.write(var10);
      } catch (IOException var8) {
         throw new RuntimeException(var8);
      }
   }

   class EncodingFlags extends AbstractID3v2Frame.EncodingFlags {
      public static final int MASK_COMPRESSION = 8;
      public static final int MASK_DATA_LENGTH_INDICATOR = 1;
      public static final int MASK_ENCRYPTION = 4;
      public static final int MASK_FRAME_UNSYNCHRONIZATION = 2;
      public static final int MASK_GROUPING_IDENTITY = 64;
      public static final String TYPE_COMPRESSION = "compression";
      public static final String TYPE_DATALENGTHINDICATOR = "dataLengthIndicator";
      public static final String TYPE_ENCRYPTION = "encryption";
      public static final String TYPE_FRAMEUNSYNCHRONIZATION = "frameUnsynchronisation";
      public static final String TYPE_GROUPIDENTITY = "groupidentity";
      final ID3v24Frame this$0;

      EncodingFlags(ID3v24Frame var1) {
         super(var1);
         this.this$0 = var1;
      }

      EncodingFlags(ID3v24Frame var1, byte var2) {
         super(var1, var2);
         this.this$0 = var1;
         this.logEnabledFlags();
      }

      @Override
      public void createStructure() {
         MP3File.getStructureFormatter().openHeadingElement("encodingFlags", "");
         MP3File.getStructureFormatter().addElement("compression", this.flags & 8);
         MP3File.getStructureFormatter().addElement("encryption", this.flags & 4);
         MP3File.getStructureFormatter().addElement("groupidentity", this.flags & 64);
         MP3File.getStructureFormatter().addElement("frameUnsynchronisation", this.flags & 2);
         MP3File.getStructureFormatter().addElement("dataLengthIndicator", this.flags & 1);
         MP3File.getStructureFormatter().closeHeadingElement("encodingFlags");
      }

      @Override
      public byte getFlags() {
         return this.flags;
      }

      public boolean isCompression() {
         boolean var1;
         if ((this.flags & 8) > 0) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public boolean isDataLengthIndicator() {
         byte var1 = this.flags;
         boolean var2 = true;
         if ((var1 & 1) <= 0) {
            var2 = false;
         }

         return var2;
      }

      public boolean isEncryption() {
         boolean var1;
         if ((this.flags & 4) > 0) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public boolean isGrouping() {
         boolean var1;
         if ((this.flags & 64) > 0) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public boolean isNonStandardFlags() {
         boolean var1;
         if ((this.flags & 128) <= 0 && (this.flags & 32) <= 0 && (this.flags & 16) <= 0) {
            var1 = false;
         } else {
            var1 = true;
         }

         return var1;
      }

      public boolean isUnsynchronised() {
         boolean var1;
         if ((this.flags & 2) > 0) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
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
            AbstractTagItem.logger.warning(ErrorMessage.MP3_FRAME_IS_COMPRESSED.getMsg(this.this$0.getLoggingFilename(), this.this$0.identifier));
         }

         if (this.isEncryption()) {
            AbstractTagItem.logger.warning(ErrorMessage.MP3_FRAME_IS_ENCRYPTED.getMsg(this.this$0.getLoggingFilename(), this.this$0.identifier));
         }

         if (this.isGrouping()) {
            AbstractTagItem.logger.config(ErrorMessage.MP3_FRAME_IS_GROUPED.getMsg(this.this$0.getLoggingFilename(), this.this$0.identifier));
         }

         if (this.isUnsynchronised()) {
            AbstractTagItem.logger.config(ErrorMessage.MP3_FRAME_IS_UNSYNCHRONISED.getMsg(this.this$0.getLoggingFilename(), this.this$0.identifier));
         }

         if (this.isDataLengthIndicator()) {
            AbstractTagItem.logger.config(ErrorMessage.MP3_FRAME_IS_DATA_LENGTH_INDICATOR.getMsg(this.this$0.getLoggingFilename(), this.this$0.identifier));
         }
      }

      public void setCompression() {
         this.flags = (byte)(this.flags | 8);
      }

      public void setDataLengthIndicator() {
         this.flags = (byte)(this.flags | 1);
      }

      public void setEncryption() {
         this.flags = (byte)(this.flags | 4);
      }

      public void setGrouping() {
         this.flags = (byte)(this.flags | 64);
      }

      public void setUnsynchronised() {
         this.flags = (byte)(this.flags | 2);
      }

      public void unsetCompression() {
         this.flags &= -9;
      }

      public void unsetDataLengthIndicator() {
         this.flags &= -2;
      }

      public void unsetEncryption() {
         this.flags &= -5;
      }

      public void unsetGrouping() {
         this.flags &= -65;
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
            this.flags = (byte)(this.flags & 127);
            this.flags &= -33;
            this.flags &= -17;
         }
      }

      public void unsetUnsynchronised() {
         this.flags &= -3;
      }
   }

   class StatusFlags extends AbstractID3v2Frame.StatusFlags {
      public static final int MASK_FILE_ALTER_PRESERVATION = 32;
      public static final int MASK_READ_ONLY = 16;
      public static final int MASK_TAG_ALTER_PRESERVATION = 64;
      public static final String TYPE_FILEALTERPRESERVATION = "typeFileAlterPreservation";
      public static final String TYPE_READONLY = "typeReadOnly";
      public static final String TYPE_TAGALTERPRESERVATION = "typeTagAlterPreservation";
      final ID3v24Frame this$0;

      StatusFlags(ID3v24Frame var1) {
         super(var1);
         this.this$0 = var1;
      }

      StatusFlags(ID3v24Frame var1, byte var2) {
         super(var1);
         this.this$0 = var1;
         this.originalFlags = var2;
         this.writeFlags = var2;
         this.modifyFlags();
      }

      StatusFlags(ID3v24Frame var1, ID3v23Frame.StatusFlags var2) {
         super(var1);
         this.this$0 = var1;
         this.originalFlags = this.convertV3ToV4Flags(var2.getOriginalFlags());
         this.writeFlags = this.originalFlags;
         this.modifyFlags();
      }

      private byte convertV3ToV4Flags(byte var1) {
         byte var2;
         if ((var1 & 64) != 0) {
            var2 = (byte)32;
         } else {
            var2 = 0;
         }

         byte var3 = var2;
         if ((var1 & 128) != 0) {
            var3 = (byte)(var2 | 64);
         }

         return var3;
      }

      @Override
      public void createStructure() {
         MP3File.getStructureFormatter().openHeadingElement("statusFlags", "");
         MP3File.getStructureFormatter().addElement("typeTagAlterPreservation", this.originalFlags & 64);
         MP3File.getStructureFormatter().addElement("typeFileAlterPreservation", this.originalFlags & 32);
         MP3File.getStructureFormatter().addElement("typeReadOnly", this.originalFlags & 16);
         MP3File.getStructureFormatter().closeHeadingElement("statusFlags");
      }

      protected void modifyFlags() {
         String var1 = this.this$0.getIdentifier();
         if (ID3v24Frames.getInstanceOf().isDiscardIfFileAltered(var1)) {
            this.writeFlags = (byte)(this.writeFlags | 32);
            this.writeFlags &= -65;
         } else {
            this.writeFlags &= -33;
            this.writeFlags &= -65;
         }
      }
   }
}
