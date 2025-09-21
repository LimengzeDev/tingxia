package org.jaudiotagger.tag.id3;

import java.io.File;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.channels.WritableByteChannel;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.jaudiotagger.audio.mp3.MP3File;
import org.jaudiotagger.logging.ErrorMessage;
import org.jaudiotagger.tag.EmptyFrameException;
import org.jaudiotagger.tag.FieldDataInvalidException;
import org.jaudiotagger.tag.FieldKey;
import org.jaudiotagger.tag.InvalidDataTypeException;
import org.jaudiotagger.tag.InvalidFrameException;
import org.jaudiotagger.tag.InvalidFrameIdentifierException;
import org.jaudiotagger.tag.KeyNotFoundException;
import org.jaudiotagger.tag.PaddingException;
import org.jaudiotagger.tag.TagException;
import org.jaudiotagger.tag.TagField;
import org.jaudiotagger.tag.TagNotFoundException;
import org.jaudiotagger.tag.TagOptionSingleton;
import org.jaudiotagger.tag.id3.framebody.AbstractFrameBodyTextInfo;
import org.jaudiotagger.tag.id3.framebody.FrameBodyPIC;
import org.jaudiotagger.tag.id3.framebody.FrameBodyTCON;
import org.jaudiotagger.tag.id3.framebody.FrameBodyTDRC;
import org.jaudiotagger.tag.id3.valuepair.ImageFormats;
import org.jaudiotagger.tag.images.Artwork;
import org.jaudiotagger.tag.images.ArtworkFactory;
import org.jaudiotagger.tag.reference.PictureTypes;

public class ID3v22Tag extends AbstractID3v2Tag {
   public static final byte MAJOR_VERSION = 2;
   public static final int MASK_V22_COMPRESSION = 64;
   public static final int MASK_V22_UNSYNCHRONIZATION = 128;
   public static final byte RELEASE = 2;
   public static final byte REVISION = 0;
   protected static final String TYPE_COMPRESSION = "compression";
   protected static final String TYPE_UNSYNCHRONISATION = "unsyncronisation";
   protected boolean compression = false;
   protected boolean unsynchronization = false;

   public ID3v22Tag() {
      this.frameMap = new LinkedHashMap<>();
      this.encryptedFrameMap = new LinkedHashMap<>();
   }

   public ID3v22Tag(ByteBuffer var1) throws TagException {
      this(var1, "");
   }

   public ID3v22Tag(ByteBuffer var1, String var2) throws TagException {
      this.setLoggingFilename(var2);
      this.read(var1);
   }

   public ID3v22Tag(AbstractTag var1) {
      this.frameMap = new LinkedHashMap<>();
      this.encryptedFrameMap = new LinkedHashMap<>();
      logger.config("Creating tag from a tag of a different version");
      if (var1 != null) {
         if (!(var1 instanceof ID3v23Tag) && var1 instanceof ID3v22Tag) {
            throw new UnsupportedOperationException("Copy Constructor not called. Please type cast the argument");
         }

         ID3v24Tag var2;
         if (var1 instanceof ID3v24Tag) {
            var2 = (ID3v24Tag)var1;
         } else {
            var2 = new ID3v24Tag(var1);
         }

         this.setLoggingFilename(var2.getLoggingFilename());
         this.copyPrimitives(var2);
         this.copyFrames(var2);
         logger.config("Created tag from a tag of a different version");
      }
   }

   public ID3v22Tag(ID3v22Tag var1) {
      super(var1);
      logger.config("Creating tag from another tag of same type");
      this.copyPrimitives(var1);
      this.copyFrames(var1);
   }

   private void readHeaderFlags(ByteBuffer var1) throws TagException {
      byte var2 = var1.get();
      boolean var3;
      if ((var2 & 128) != 0) {
         var3 = true;
      } else {
         var3 = false;
      }

      this.unsynchronization = var3;
      boolean var4;
      if ((var2 & 64) != 0) {
         var4 = true;
      } else {
         var4 = false;
      }

      this.compression = var4;
      if (var3) {
         logger.config(ErrorMessage.ID3_TAG_UNSYNCHRONIZED.getMsg(this.getLoggingFilename()));
      }

      if (this.compression) {
         logger.config(ErrorMessage.ID3_TAG_COMPRESSED.getMsg(this.getLoggingFilename()));
      }

      if ((var2 & 32) != 0) {
         logger.warning(ErrorMessage.ID3_INVALID_OR_UNKNOWN_FLAG_SET.getMsg(this.getLoggingFilename(), 32));
      }

      if ((var2 & 16) != 0) {
         logger.warning(ErrorMessage.ID3_INVALID_OR_UNKNOWN_FLAG_SET.getMsg(this.getLoggingFilename(), 16));
      }

      if ((var2 & 8) != 0) {
         logger.warning(ErrorMessage.ID3_INVALID_OR_UNKNOWN_FLAG_SET.getMsg(this.getLoggingFilename(), 8));
      }

      if ((var2 & 4) != 0) {
         logger.warning(ErrorMessage.ID3_INVALID_OR_UNKNOWN_FLAG_SET.getMsg(this.getLoggingFilename(), 4));
      }

      if ((var2 & 2) != 0) {
         logger.warning(ErrorMessage.ID3_INVALID_OR_UNKNOWN_FLAG_SET.getMsg(this.getLoggingFilename(), 2));
      }

      if ((var2 & 1) != 0) {
         logger.warning(ErrorMessage.ID3_INVALID_OR_UNKNOWN_FLAG_SET.getMsg(this.getLoggingFilename(), 8));
      }
   }

   private ByteBuffer writeHeaderToBuffer(int var1, int var2) throws IOException {
      byte var3 = 0;
      this.compression = false;
      ByteBuffer var5 = ByteBuffer.allocate(10);
      var5.put(TAG_ID);
      var5.put(this.getMajorVersion());
      var5.put(this.getRevision());
      if (this.unsynchronization) {
         var3 = (byte)-128;
      }

      byte var4 = var3;
      if (this.compression) {
         var4 = (byte)(var3 | 64);
      }

      var5.put(var4);
      var5.put(ID3SyncSafeInteger.valueToBuffer(var1 + var2));
      ((Buffer)var5).flip();
      return var5;
   }

   @Override
   protected void addFrame(AbstractID3v2Frame var1) {
      try {
         if (var1.getIdentifier().equals("TDRC") && var1.getBody() instanceof FrameBodyTDRC) {
            this.translateFrame(var1);
         } else if (var1 instanceof ID3v22Frame) {
            this.copyFrameIntoMap(var1.getIdentifier(), var1);
         } else {
            ID3v22Frame var6 = new ID3v22Frame(var1);
            this.copyFrameIntoMap(var6.getIdentifier(), var6);
         }
      } catch (InvalidFrameException var5) {
         Logger var2 = logger;
         Level var3 = Level.SEVERE;
         StringBuilder var4 = new StringBuilder();
         var4.append("Unable to convert frame:");
         var4.append(var1.getIdentifier());
         var2.log(var3, var4.toString());
      }
   }

   @Override
   protected void copyPrimitives(AbstractID3v2Tag var1) {
      logger.config("Copying primitives");
      super.copyPrimitives(var1);
      if (var1 instanceof ID3v22Tag) {
         ID3v22Tag var2 = (ID3v22Tag)var1;
         this.compression = var2.compression;
         this.unsynchronization = var2.unsynchronization;
      } else if (var1 instanceof ID3v23Tag) {
         ID3v23Tag var3 = (ID3v23Tag)var1;
         this.compression = var3.compression;
         this.unsynchronization = var3.unsynchronization;
      } else if (var1 instanceof ID3v24Tag) {
         ID3v24Tag var4 = (ID3v24Tag)var1;
         this.compression = false;
         this.unsynchronization = var4.unsynchronization;
      }
   }

   public TagField createArtworkField(byte[] var1, String var2) {
      ID3v22Frame var4 = this.createFrame(this.getFrameAndSubIdFromGenericKey(FieldKey.COVER_ART).getFrameId());
      FrameBodyPIC var3 = (FrameBodyPIC)var4.getBody();
      var3.setObjectValue("PictureData", var1);
      var3.setObjectValue("PictureType", PictureTypes.DEFAULT_ID);
      var3.setObjectValue("ImageType", ImageFormats.getFormatForMimeType(var2));
      var3.setObjectValue("Description", "");
      return var4;
   }

   @Override
   public TagField createField(FieldKey var1, String var2) throws KeyNotFoundException, FieldDataInvalidException {
      if (var1 != null) {
         if (var1 == FieldKey.GENRE) {
            if (var2 != null) {
               ID3v22Frame var3 = this.createFrame(this.getFrameAndSubIdFromGenericKey(var1).getFrameId());
               FrameBodyTCON var4 = (FrameBodyTCON)var3.getBody();
               var4.setV23Format();
               var4.setText(FrameBodyTCON.convertGenericToID3v22Genre(var2));
               return var3;
            } else {
               throw new IllegalArgumentException(ErrorMessage.GENERAL_INVALID_NULL_ARGUMENT.getMsg());
            }
         } else {
            return super.createField(var1, var2);
         }
      } else {
         throw new KeyNotFoundException();
      }
   }

   public TagField createField(ID3v22FieldKey var1, String var2) throws KeyNotFoundException, FieldDataInvalidException {
      if (var1 != null) {
         return super.doCreateTagField(new AbstractID3v2Tag.FrameAndSubId(this, var1.getFrameId(), var1.getSubId()), var2);
      } else {
         throw new KeyNotFoundException();
      }
   }

   @Override
   public TagField createField(Artwork var1) throws FieldDataInvalidException {
      ID3v22Frame var2 = this.createFrame(this.getFrameAndSubIdFromGenericKey(FieldKey.COVER_ART).getFrameId());
      FrameBodyPIC var3 = (FrameBodyPIC)var2.getBody();
      if (!var1.isLinked()) {
         var3.setObjectValue("PictureData", var1.getBinaryData());
         var3.setObjectValue("PictureType", Integer.valueOf(var1.getPictureType()));
         var3.setObjectValue("ImageType", ImageFormats.getFormatForMimeType(var1.getMimeType()));
         var3.setObjectValue("Description", "");
         return var2;
      } else {
         try {
            var3.setObjectValue("PictureData", var1.getImageUrl().getBytes("ISO-8859-1"));
         } catch (UnsupportedEncodingException var4) {
            throw new RuntimeException(var4.getMessage());
         }

         var3.setObjectValue("PictureType", Integer.valueOf(var1.getPictureType()));
         var3.setObjectValue("ImageType", "-->");
         var3.setObjectValue("Description", "");
         return var2;
      }
   }

   public ID3v22Frame createFrame(String var1) {
      return new ID3v22Frame(var1);
   }

   @Override
   public void createStructure() {
      MP3File.getStructureFormatter().openHeadingElement("tag", this.getIdentifier());
      super.createStructureHeader();
      MP3File.getStructureFormatter().openHeadingElement("header", "");
      MP3File.getStructureFormatter().addElement("compression", this.compression);
      MP3File.getStructureFormatter().addElement("unsyncronisation", this.unsynchronization);
      MP3File.getStructureFormatter().closeHeadingElement("header");
      super.createStructureBody();
      MP3File.getStructureFormatter().closeHeadingElement("tag");
   }

   @Override
   public void deleteField(String var1) {
      super.doDeleteTagField(new AbstractID3v2Tag.FrameAndSubId(this, var1, null));
   }

   public void deleteField(ID3v22FieldKey var1) throws KeyNotFoundException {
      if (var1 != null) {
         super.doDeleteTagField(new AbstractID3v2Tag.FrameAndSubId(this, var1.getFrameId(), var1.getSubId()));
      } else {
         throw new KeyNotFoundException();
      }
   }

   @Override
   public boolean equals(Object var1) {
      boolean var2 = var1 instanceof ID3v22Tag;
      boolean var3 = false;
      if (!var2) {
         return false;
      } else {
         ID3v22Tag var4 = (ID3v22Tag)var1;
         if (this.compression != var4.compression) {
            return false;
         } else {
            var2 = var3;
            if (this.unsynchronization == var4.unsynchronization) {
               var2 = var3;
               if (super.equals(var1)) {
                  var2 = true;
               }
            }

            return var2;
         }
      }
   }

   @Override
   public List<String> getAll(FieldKey var1) throws KeyNotFoundException {
      if (var1 != FieldKey.GENRE) {
         return super.getAll(var1);
      } else {
         List var2 = this.getFields(var1);
         ArrayList var3 = new ArrayList();
         if (var2 != null && var2.size() > 0) {
            Iterator var4 = ((FrameBodyTCON)((AbstractID3v2Frame)var2.get(0)).getBody()).getValues().iterator();

            while (var4.hasNext()) {
               var3.add(FrameBodyTCON.convertID3v22GenreToGeneric((String)var4.next()));
            }
         }

         return var3;
      }
   }

   @Override
   public List<Artwork> getArtworkList() {
      List var2 = this.getFields(FieldKey.COVER_ART);
      ArrayList var1 = new ArrayList(var2.size());
      Iterator var4 = var2.iterator();

      while (var4.hasNext()) {
         FrameBodyPIC var5 = (FrameBodyPIC)((AbstractID3v2Frame)((TagField)var4.next())).getBody();
         Artwork var3 = ArtworkFactory.getNew();
         var3.setMimeType(ImageFormats.getMimeTypeForFormat(var5.getFormatType()));
         var3.setPictureType(var5.getPictureType());
         if (var5.isImageUrl()) {
            var3.setLinked(true);
            var3.setImageUrl(var5.getImageUrl());
         } else {
            var3.setBinaryData(var5.getImageData());
         }

         var1.add(var3);
      }

      return var1;
   }

   public String getFirst(ID3v22FieldKey var1) throws KeyNotFoundException {
      if (var1 != null) {
         FieldKey var2 = ID3v22Frames.getInstanceOf().getGenericKeyFromId3(var1);
         return var2 != null ? super.getFirst(var2) : super.doGetValueAtIndex(new AbstractID3v2Tag.FrameAndSubId(this, var1.getFrameId(), var1.getSubId()), 0);
      } else {
         throw new KeyNotFoundException();
      }
   }

   @Override
   protected AbstractID3v2Tag.FrameAndSubId getFrameAndSubIdFromGenericKey(FieldKey var1) {
      if (var1 != null) {
         ID3v22FieldKey var2 = ID3v22Frames.getInstanceOf().getId3KeyFromGenericKey(var1);
         if (var2 != null) {
            return new AbstractID3v2Tag.FrameAndSubId(this, var2.getFrameId(), var2.getSubId());
         } else {
            throw new KeyNotFoundException(var1.name());
         }
      } else {
         throw new IllegalArgumentException(ErrorMessage.GENERAL_INVALID_NULL_ARGUMENT.getMsg());
      }
   }

   @Override
   protected ID3Frames getID3Frames() {
      return ID3v22Frames.getInstanceOf();
   }

   @Override
   public String getIdentifier() {
      return "ID3v2_2.20";
   }

   @Override
   public byte getMajorVersion() {
      return 2;
   }

   @Override
   public Comparator getPreferredFrameOrderComparator() {
      return ID3v22PreferredFrameOrderComparator.getInstanceof();
   }

   @Override
   public byte getRelease() {
      return 2;
   }

   @Override
   public byte getRevision() {
      return 0;
   }

   @Override
   public int getSize() {
      return super.getSize() + 10;
   }

   @Override
   public String getValue(FieldKey var1, int var2) throws KeyNotFoundException {
      if (var1 != null) {
         if (var1 == FieldKey.GENRE) {
            List var3 = this.getFields(var1);
            return var3 != null && var3.size() > 0
               ? FrameBodyTCON.convertID3v22GenreToGeneric(((FrameBodyTCON)((AbstractID3v2Frame)var3.get(0)).getBody()).getValues().get(var2))
               : "";
         } else {
            return super.getValue(var1, var2);
         }
      } else {
         throw new KeyNotFoundException();
      }
   }

   public boolean isCompression() {
      return this.compression;
   }

   public boolean isUnsynchronization() {
      return this.unsynchronization;
   }

   @Override
   protected void loadFrameIntoMap(String var1, AbstractID3v2Frame var2) {
      if (var2.getBody() instanceof FrameBodyTCON) {
         ((FrameBodyTCON)var2.getBody()).setV23Format();
      }

      super.loadFrameIntoMap(var1, var2);
   }

   @Override
   public void read(ByteBuffer var1) throws TagException {
      if (this.seek(var1)) {
         Logger var3 = logger;
         StringBuilder var4 = new StringBuilder();
         var4.append(this.getLoggingFilename());
         var4.append(":");
         var4.append("Reading tag from file");
         var3.config(var4.toString());
         this.readHeaderFlags(var1);
         int var2 = ID3SyncSafeInteger.bufferToValue(var1);
         ByteBuffer var7 = var1.slice();
         var1 = var7;
         if (this.unsynchronization) {
            var1 = ID3Unsynchronization.synchronize(var7);
         }

         this.readFrames(var1, var2);
         var3 = logger;
         StringBuilder var6 = new StringBuilder();
         var6.append(this.getLoggingFilename());
         var6.append(":");
         var6.append("Loaded Frames,there are:");
         var6.append(this.frameMap.keySet().size());
         var3.config(var6.toString());
      } else {
         throw new TagNotFoundException("ID3v2.20 tag not found");
      }
   }

   protected void readFrames(ByteBuffer var1, int var2) {
      this.frameMap = new LinkedHashMap<>();
      this.encryptedFrameMap = new LinkedHashMap<>();
      this.fileReadSize = var2;
      Logger var4 = logger;
      StringBuilder var3 = new StringBuilder();
      var3.append(this.getLoggingFilename());
      var3.append(":");
      var3.append("Start of frame body at:");
      var3.append(var1.position());
      var3.append(",frames sizes and padding is:");
      var3.append(var2);
      var4.finest(var3.toString());

      while (var1.position() < var2) {
         try {
            Logger var15 = logger;
            StringBuilder var21 = new StringBuilder();
            var21.append(this.getLoggingFilename());
            var21.append(":");
            var21.append("looking for next frame at:");
            var21.append(var1.position());
            var15.finest(var21.toString());
            ID3v22Frame var16 = new ID3v22Frame(var1, this.getLoggingFilename());
            this.loadFrameIntoMap(var16.getIdentifier(), var16);
         } catch (PaddingException var6) {
            var4 = logger;
            var3 = new StringBuilder();
            var3.append(this.getLoggingFilename());
            var3.append(":Found padding starting at:");
            var3.append(var1.position());
            var4.config(var3.toString());
            break;
         } catch (EmptyFrameException var7) {
            Logger var22 = logger;
            StringBuilder var19 = new StringBuilder();
            var19.append(this.getLoggingFilename());
            var19.append(":");
            var19.append("Empty Frame:");
            var19.append(var7.getMessage());
            var22.warning(var19.toString());
            this.emptyFrameBytes += 6;
         } catch (InvalidFrameIdentifierException var8) {
            var4 = logger;
            var3 = new StringBuilder();
            var3.append(this.getLoggingFilename());
            var3.append(":");
            var3.append("Invalid Frame Identifier:");
            var3.append(var8.getMessage());
            var4.config(var3.toString());
            this.invalidFrames++;
            break;
         } catch (InvalidFrameException var9) {
            Logger var12 = logger;
            StringBuilder var17 = new StringBuilder();
            var17.append(this.getLoggingFilename());
            var17.append(":");
            var17.append("Invalid Frame:");
            var17.append(var9.getMessage());
            var12.warning(var17.toString());
            this.invalidFrames++;
            break;
         } catch (InvalidDataTypeException var10) {
            Logger var11 = logger;
            StringBuilder var5 = new StringBuilder();
            var5.append(this.getLoggingFilename());
            var5.append(":Corrupt Frame:");
            var5.append(var10.getMessage());
            var11.warning(var5.toString());
            this.invalidFrames++;
         }
      }
   }

   protected void translateFrame(AbstractID3v2Frame var1) {
      FrameBodyTDRC var3 = (FrameBodyTDRC)var1.getBody();
      if (var3.getYear().length() != 0) {
         ID3v22Frame var2 = new ID3v22Frame("TYE");
         ((AbstractFrameBodyTextInfo)var2.getBody()).setText(var3.getYear());
         this.frameMap.put(var2.getIdentifier(), var2);
      }

      if (var3.getTime().length() != 0) {
         ID3v22Frame var4 = new ID3v22Frame("TIM");
         ((AbstractFrameBodyTextInfo)var4.getBody()).setText(var3.getTime());
         this.frameMap.put(var4.getIdentifier(), var4);
      }
   }

   @Override
   public long write(File var1, long var2) throws IOException {
      this.setLoggingFilename(var1.getName());
      Logger var7 = logger;
      StringBuilder var8 = new StringBuilder();
      var8.append("Writing tag to file:");
      var8.append(this.getLoggingFilename());
      var7.config(var8.toString());
      byte[] var11 = this.writeFramesToBuffer().toByteArray();
      boolean var6;
      if (TagOptionSingleton.getInstance().isUnsyncTags() && ID3Unsynchronization.requiresUnsynchronization(var11)) {
         var6 = true;
      } else {
         var6 = false;
      }

      this.unsynchronization = var6;
      byte[] var10 = var11;
      if (this.isUnsynchronization()) {
         var10 = ID3Unsynchronization.unsynchronize(var11);
         Logger var12 = logger;
         StringBuilder var9 = new StringBuilder();
         var9.append(this.getLoggingFilename());
         var9.append(":bodybytebuffer:sizeafterunsynchronisation:");
         var9.append(var10.length);
         var12.config(var9.toString());
      }

      int var5 = this.calculateTagSize(var10.length + 10, (int)var2);
      int var4 = var5 - (var10.length + 10);
      Logger var13 = logger;
      StringBuilder var16 = new StringBuilder();
      var16.append(this.getLoggingFilename());
      var16.append(":Current audiostart:");
      var16.append(var2);
      var13.config(var16.toString());
      Logger var17 = logger;
      var8 = new StringBuilder();
      var8.append(this.getLoggingFilename());
      var8.append(":Size including padding:");
      var8.append(var5);
      var17.config(var8.toString());
      Logger var18 = logger;
      var8 = new StringBuilder();
      var8.append(this.getLoggingFilename());
      var8.append(":Padding:");
      var8.append(var4);
      var18.config(var8.toString());
      this.writeBufferToFile(var1, this.writeHeaderToBuffer(var4, var10.length), var10, var4, var5, var2);
      return (long)var5;
   }

   @Override
   public void write(WritableByteChannel var1) throws IOException {
      Logger var4 = logger;
      StringBuilder var3 = new StringBuilder();
      var3.append(this.getLoggingFilename());
      var3.append(":Writing tag to channel");
      var4.config(var3.toString());
      byte[] var8 = this.writeFramesToBuffer().toByteArray();
      Logger var6 = logger;
      StringBuilder var5 = new StringBuilder();
      var5.append(this.getLoggingFilename());
      var5.append(":bodybytebuffer:sizebeforeunsynchronisation:");
      var5.append(var8.length);
      var6.config(var5.toString());
      boolean var2;
      if (TagOptionSingleton.getInstance().isUnsyncTags() && ID3Unsynchronization.requiresUnsynchronization(var8)) {
         var2 = true;
      } else {
         var2 = false;
      }

      this.unsynchronization = var2;
      byte[] var7 = var8;
      if (this.isUnsynchronization()) {
         var7 = ID3Unsynchronization.unsynchronize(var8);
         var4 = logger;
         var5 = new StringBuilder();
         var5.append(this.getLoggingFilename());
         var5.append(":bodybytebuffer:sizeafterunsynchronisation:");
         var5.append(var7.length);
         var4.config(var5.toString());
      }

      var1.write(this.writeHeaderToBuffer(0, var7.length));
      var1.write(ByteBuffer.wrap(var7));
   }
}
