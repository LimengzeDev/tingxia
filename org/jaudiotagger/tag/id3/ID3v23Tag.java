package org.jaudiotagger.tag.id3;

import java.io.File;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.channels.WritableByteChannel;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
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
import org.jaudiotagger.tag.id3.framebody.FrameBodyAPIC;
import org.jaudiotagger.tag.id3.framebody.FrameBodyTCON;
import org.jaudiotagger.tag.id3.framebody.FrameBodyTDAT;
import org.jaudiotagger.tag.id3.framebody.FrameBodyTDRC;
import org.jaudiotagger.tag.id3.framebody.FrameBodyTIME;
import org.jaudiotagger.tag.id3.framebody.FrameBodyTYER;
import org.jaudiotagger.tag.images.Artwork;
import org.jaudiotagger.tag.images.ArtworkFactory;
import org.jaudiotagger.tag.reference.PictureTypes;

public class ID3v23Tag extends AbstractID3v2Tag {
   protected static int FIELD_TAG_EXT_SIZE_LENGTH;
   public static final byte MAJOR_VERSION = 3;
   public static final int MASK_V23_CRC_DATA_PRESENT = 128;
   public static final int MASK_V23_EMBEDDED_INFO_FLAG = 2;
   public static final int MASK_V23_EXPERIMENTAL = 32;
   public static final int MASK_V23_EXTENDED_HEADER = 64;
   public static final int MASK_V23_UNSYNCHRONIZATION = 128;
   public static final byte RELEASE = 2;
   public static final byte REVISION = 0;
   protected static int TAG_EXT_HEADER_CRC_LENGTH;
   protected static int TAG_EXT_HEADER_DATA_LENGTH = 10 - 4;
   protected static int TAG_EXT_HEADER_LENGTH;
   protected static final String TYPE_CRCDATA = "crcdata";
   protected static final String TYPE_EXPERIMENTAL = "experimental";
   protected static final String TYPE_EXTENDED = "extended";
   protected static final String TYPE_PADDINGSIZE = "paddingsize";
   protected static final String TYPE_UNSYNCHRONISATION = "unsyncronisation";
   protected boolean compression;
   private int crc32;
   protected boolean crcDataFlag = false;
   protected boolean experimental = false;
   protected boolean extended = false;
   private int paddingSize = 0;
   protected boolean unsynchronization = false;

   public ID3v23Tag() {
      this.compression = false;
      this.frameMap = new LinkedHashMap<>();
      this.encryptedFrameMap = new LinkedHashMap<>();
   }

   public ID3v23Tag(ByteBuffer var1) throws TagException {
      this(var1, "");
   }

   public ID3v23Tag(ByteBuffer var1, String var2) throws TagException {
      this.compression = false;
      this.setLoggingFilename(var2);
      this.read(var1);
   }

   public ID3v23Tag(AbstractTag var1) {
      this.compression = false;
      logger.config("Creating tag from a tag of a different version");
      this.frameMap = new LinkedHashMap<>();
      this.encryptedFrameMap = new LinkedHashMap<>();
      if (var1 != null) {
         if (var1 instanceof ID3v23Tag) {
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

   public ID3v23Tag(ID3v23Tag var1) {
      super(var1);
      this.compression = false;
      logger.config("Creating tag from another tag of same type");
      this.copyPrimitives(var1);
      this.copyFrames(var1);
   }

   private void readExtendedHeader(ByteBuffer var1, int var2) {
      int var3 = var1.getInt();
      var2 = TAG_EXT_HEADER_DATA_LENGTH;
      if (var3 == var2) {
         boolean var4;
         if ((var1.get() & 128) != 0) {
            var4 = true;
         } else {
            var4 = false;
         }

         this.crcDataFlag = var4;
         if (var4) {
            logger.warning(ErrorMessage.ID3_TAG_CRC_FLAG_SET_INCORRECTLY.getMsg(this.getLoggingFilename()));
         }

         var1.get();
         var2 = var1.getInt();
         this.paddingSize = var2;
         if (var2 > 0) {
            logger.config(ErrorMessage.ID3_TAG_PADDING_SIZE.getMsg(this.getLoggingFilename(), this.paddingSize));
         }
      } else if (var3 == var2 + TAG_EXT_HEADER_CRC_LENGTH) {
         logger.config(ErrorMessage.ID3_TAG_CRC.getMsg(this.getLoggingFilename()));
         boolean var8;
         if ((var1.get() & 128) != 0) {
            var8 = true;
         } else {
            var8 = false;
         }

         this.crcDataFlag = var8;
         if (!var8) {
            logger.warning(ErrorMessage.ID3_TAG_CRC_FLAG_SET_INCORRECTLY.getMsg(this.getLoggingFilename()));
         }

         var1.get();
         var2 = var1.getInt();
         this.paddingSize = var2;
         if (var2 > 0) {
            logger.config(ErrorMessage.ID3_TAG_PADDING_SIZE.getMsg(this.getLoggingFilename(), this.paddingSize));
         }

         this.crc32 = var1.getInt();
         logger.config(ErrorMessage.ID3_TAG_CRC_SIZE.getMsg(this.getLoggingFilename(), this.crc32));
      } else {
         logger.warning(ErrorMessage.ID3_EXTENDED_HEADER_SIZE_INVALID.getMsg(this.getLoggingFilename(), var3));
         ((Buffer)var1).position(var1.position() - FIELD_TAG_EXT_SIZE_LENGTH);
      }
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
      if ((var2 & 64) != 0) {
         var3 = true;
      } else {
         var3 = false;
      }

      this.extended = var3;
      if ((var2 & 32) != 0) {
         var3 = true;
      } else {
         var3 = false;
      }

      this.experimental = var3;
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
         logger.warning(ErrorMessage.ID3_INVALID_OR_UNKNOWN_FLAG_SET.getMsg(this.getLoggingFilename(), 1));
      }

      if (this.isUnsynchronization()) {
         logger.config(ErrorMessage.ID3_TAG_UNSYNCHRONIZED.getMsg(this.getLoggingFilename()));
      }

      if (this.extended) {
         logger.config(ErrorMessage.ID3_TAG_EXTENDED.getMsg(this.getLoggingFilename()));
      }

      if (this.experimental) {
         logger.config(ErrorMessage.ID3_TAG_EXPERIMENTAL.getMsg(this.getLoggingFilename()));
      }
   }

   private ByteBuffer writeHeaderToBuffer(int var1, int var2) throws IOException {
      this.extended = false;
      this.experimental = false;
      this.crcDataFlag = false;
      ByteBuffer var7 = ByteBuffer.allocate(TAG_EXT_HEADER_LENGTH + 10 + TAG_EXT_HEADER_CRC_LENGTH);
      var7.put(TAG_ID);
      var7.put(this.getMajorVersion());
      var7.put(this.getRevision());
      byte var4;
      if (this.isUnsynchronization()) {
         var4 = (byte)128;
      } else {
         var4 = 0;
      }

      byte var3 = var4;
      if (this.extended) {
         var3 = (byte)(var4 | 64);
      }

      var4 = var3;
      if (this.experimental) {
         var4 = (byte)(var3 | 32);
      }

      var7.put(var4);
      int var5;
      if (this.extended) {
         int var6 = TAG_EXT_HEADER_LENGTH + 0;
         var5 = var6;
         if (this.crcDataFlag) {
            var5 = var6 + TAG_EXT_HEADER_CRC_LENGTH;
         }
      } else {
         var5 = 0;
      }

      var7.put(ID3SyncSafeInteger.valueToBuffer(var2 + var1 + var5));
      if (this.extended) {
         if (this.crcDataFlag) {
            var7.putInt(TAG_EXT_HEADER_DATA_LENGTH + TAG_EXT_HEADER_CRC_LENGTH);
            var7.put((byte)128);
            var7.put((byte)0);
            var7.putInt(this.paddingSize);
            var7.putInt(this.crc32);
         } else {
            var7.putInt(TAG_EXT_HEADER_DATA_LENGTH);
            var7.put((byte)0);
            var7.put((byte)0);
            var7.putInt(var1);
         }
      }

      ((Buffer)var7).flip();
      return var7;
   }

   @Override
   protected void addFrame(AbstractID3v2Frame var1) {
      try {
         if (var1.getIdentifier().equals("TDRC") && var1.getBody() instanceof FrameBodyTDRC) {
            this.translateFrame(var1);
         } else if (var1 instanceof ID3v23Frame) {
            this.copyFrameIntoMap(var1.getIdentifier(), var1);
         } else {
            ID3v23Frame var6 = new ID3v23Frame(var1);
            this.copyFrameIntoMap(var6.getIdentifier(), var6);
         }
      } catch (InvalidFrameException var5) {
         Logger var3 = logger;
         Level var2 = Level.SEVERE;
         StringBuilder var4 = new StringBuilder();
         var4.append("Unable to convert frame:");
         var4.append(var1.getIdentifier());
         var3.log(var2, var4.toString());
      }
   }

   @Override
   protected void copyPrimitives(AbstractID3v2Tag var1) {
      logger.config("Copying primitives");
      super.copyPrimitives(var1);
      if (var1 instanceof ID3v23Tag) {
         ID3v23Tag var2 = (ID3v23Tag)var1;
         this.crcDataFlag = var2.crcDataFlag;
         this.experimental = var2.experimental;
         this.extended = var2.extended;
         this.crc32 = var2.crc32;
         this.paddingSize = var2.paddingSize;
      }
   }

   public TagField createArtworkField(byte[] var1, String var2) {
      ID3v23Frame var4 = this.createFrame(this.getFrameAndSubIdFromGenericKey(FieldKey.COVER_ART).getFrameId());
      FrameBodyAPIC var3 = (FrameBodyAPIC)var4.getBody();
      var3.setObjectValue("PictureData", var1);
      var3.setObjectValue("PictureType", PictureTypes.DEFAULT_ID);
      var3.setObjectValue("MIMEType", var2);
      var3.setObjectValue("Description", "");
      return var4;
   }

   @Override
   public TagField createField(FieldKey var1, String var2) throws KeyNotFoundException, FieldDataInvalidException {
      if (var1 != null) {
         if (var1 == FieldKey.GENRE) {
            if (var2 != null) {
               ID3v23Frame var12 = this.createFrame(this.getFrameAndSubIdFromGenericKey(var1).getFrameId());
               FrameBodyTCON var21 = (FrameBodyTCON)var12.getBody();
               var21.setV23Format();
               if (TagOptionSingleton.getInstance().isWriteMp3GenresAsText()) {
                  var21.setText(var2);
               } else {
                  var21.setText(FrameBodyTCON.convertGenericToID3v23Genre(var2));
               }

               return var12;
            } else {
               throw new IllegalArgumentException(ErrorMessage.GENERAL_INVALID_NULL_ARGUMENT.getMsg());
            }
         } else if (var1 == FieldKey.YEAR) {
            if (var2.length() == 1) {
               ID3v23Frame var25 = this.createFrame("TYER");
               AbstractFrameBodyTextInfo var11 = (AbstractFrameBodyTextInfo)var25.getBody();
               StringBuilder var20 = new StringBuilder();
               var20.append("000");
               var20.append(var2);
               var11.setText(var20.toString());
               return var25;
            } else if (var2.length() == 2) {
               ID3v23Frame var19 = this.createFrame("TYER");
               AbstractFrameBodyTextInfo var10 = (AbstractFrameBodyTextInfo)var19.getBody();
               StringBuilder var24 = new StringBuilder();
               var24.append("00");
               var24.append(var2);
               var10.setText(var24.toString());
               return var19;
            } else if (var2.length() == 3) {
               ID3v23Frame var9 = this.createFrame("TYER");
               AbstractFrameBodyTextInfo var18 = (AbstractFrameBodyTextInfo)var9.getBody();
               StringBuilder var23 = new StringBuilder();
               var23.append("0");
               var23.append(var2);
               var18.setText(var23.toString());
               return var9;
            } else if (var2.length() == 4) {
               ID3v23Frame var8 = this.createFrame("TYER");
               ((AbstractFrameBodyTextInfo)var8.getBody()).setText(var2);
               return var8;
            } else if (var2.length() > 4) {
               ID3v23Frame var7 = this.createFrame("TYER");
               ((AbstractFrameBodyTextInfo)var7.getBody()).setText(var2.substring(0, 4));
               if (var2.length() >= 10) {
                  String var16 = var2.substring(5, 7);
                  String var6 = var2.substring(8, 10);
                  ID3v23Frame var14 = this.createFrame("TDAT");
                  AbstractFrameBodyTextInfo var22 = (AbstractFrameBodyTextInfo)var14.getBody();
                  StringBuilder var26 = new StringBuilder();
                  var26.append(var6);
                  var26.append(var16);
                  var22.setText(var26.toString());
                  TyerTdatAggregatedFrame var17 = new TyerTdatAggregatedFrame();
                  var17.addFrame(var7);
                  var17.addFrame(var14);
                  return var17;
               } else if (var2.length() >= 7) {
                  String var4 = var2.substring(5, 7);
                  ID3v23Frame var13 = this.createFrame("TDAT");
                  AbstractFrameBodyTextInfo var3 = (AbstractFrameBodyTextInfo)var13.getBody();
                  StringBuilder var5 = new StringBuilder();
                  var5.append("01");
                  var5.append(var4);
                  var3.setText(var5.toString());
                  TyerTdatAggregatedFrame var15 = new TyerTdatAggregatedFrame();
                  var15.addFrame(var7);
                  var15.addFrame(var13);
                  return var15;
               } else {
                  return var7;
               }
            } else {
               return null;
            }
         } else {
            return super.createField(var1, var2);
         }
      } else {
         throw new KeyNotFoundException();
      }
   }

   public TagField createField(ID3v23FieldKey var1, String var2) throws KeyNotFoundException, FieldDataInvalidException {
      if (var1 != null) {
         return super.doCreateTagField(new AbstractID3v2Tag.FrameAndSubId(this, var1.getFrameId(), var1.getSubId()), var2);
      } else {
         throw new KeyNotFoundException();
      }
   }

   @Override
   public TagField createField(Artwork var1) throws FieldDataInvalidException {
      ID3v23Frame var2 = this.createFrame(this.getFrameAndSubIdFromGenericKey(FieldKey.COVER_ART).getFrameId());
      FrameBodyAPIC var3 = (FrameBodyAPIC)var2.getBody();
      if (!var1.isLinked()) {
         var3.setObjectValue("PictureData", var1.getBinaryData());
         var3.setObjectValue("PictureType", Integer.valueOf(var1.getPictureType()));
         var3.setObjectValue("MIMEType", var1.getMimeType());
         var3.setObjectValue("Description", "");
         return var2;
      } else {
         try {
            var3.setObjectValue("PictureData", var1.getImageUrl().getBytes("ISO-8859-1"));
         } catch (UnsupportedEncodingException var4) {
            throw new RuntimeException(var4.getMessage());
         }

         var3.setObjectValue("PictureType", Integer.valueOf(var1.getPictureType()));
         var3.setObjectValue("MIMEType", "-->");
         var3.setObjectValue("Description", "");
         return var2;
      }
   }

   public ID3v23Frame createFrame(String var1) {
      return new ID3v23Frame(var1);
   }

   @Override
   public void createStructure() {
      MP3File.getStructureFormatter().openHeadingElement("tag", this.getIdentifier());
      super.createStructureHeader();
      MP3File.getStructureFormatter().openHeadingElement("header", "");
      MP3File.getStructureFormatter().addElement("unsyncronisation", this.isUnsynchronization());
      MP3File.getStructureFormatter().addElement("extended", this.extended);
      MP3File.getStructureFormatter().addElement("experimental", this.experimental);
      MP3File.getStructureFormatter().addElement("crcdata", this.crc32);
      MP3File.getStructureFormatter().addElement("paddingsize", this.paddingSize);
      MP3File.getStructureFormatter().closeHeadingElement("header");
      super.createStructureBody();
      MP3File.getStructureFormatter().closeHeadingElement("tag");
   }

   @Override
   public void deleteField(String var1) {
      super.doDeleteTagField(new AbstractID3v2Tag.FrameAndSubId(this, var1, null));
   }

   public void deleteField(ID3v23FieldKey var1) throws KeyNotFoundException {
      if (var1 != null) {
         super.doDeleteTagField(new AbstractID3v2Tag.FrameAndSubId(this, var1.getFrameId(), var1.getSubId()));
      } else {
         throw new KeyNotFoundException();
      }
   }

   @Override
   public boolean equals(Object var1) {
      boolean var2 = var1 instanceof ID3v23Tag;
      boolean var3 = false;
      if (!var2) {
         return false;
      } else {
         ID3v23Tag var4 = (ID3v23Tag)var1;
         if (this.crc32 != var4.crc32) {
            return false;
         } else if (this.crcDataFlag != var4.crcDataFlag) {
            return false;
         } else if (this.experimental != var4.experimental) {
            return false;
         } else if (this.extended != var4.extended) {
            return false;
         } else {
            var2 = var3;
            if (this.paddingSize == var4.paddingSize) {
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
               var3.add(FrameBodyTCON.convertID3v23GenreToGeneric((String)var4.next()));
            }
         }

         return var3;
      }
   }

   @Override
   public List<Artwork> getArtworkList() {
      List var2 = this.getFields(FieldKey.COVER_ART);
      ArrayList var1 = new ArrayList(var2.size());
      Iterator var5 = var2.iterator();

      while (var5.hasNext()) {
         FrameBodyAPIC var3 = (FrameBodyAPIC)((AbstractID3v2Frame)((TagField)var5.next())).getBody();
         Artwork var4 = ArtworkFactory.getNew();
         var4.setMimeType(var3.getMimeType());
         var4.setPictureType(var3.getPictureType());
         if (var3.isImageUrl()) {
            var4.setLinked(true);
            var4.setImageUrl(var3.getImageUrl());
         } else {
            var4.setBinaryData(var3.getImageData());
         }

         var1.add(var4);
      }

      return var1;
   }

   public int getCrc32() {
      return this.crc32;
   }

   public String getFirst(ID3v23FieldKey var1) throws KeyNotFoundException {
      if (var1 != null) {
         FieldKey var2 = ID3v23Frames.getInstanceOf().getGenericKeyFromId3(var1);
         return var2 != null ? super.getFirst(var2) : super.doGetValueAtIndex(new AbstractID3v2Tag.FrameAndSubId(this, var1.getFrameId(), var1.getSubId()), 0);
      } else {
         throw new KeyNotFoundException();
      }
   }

   @Override
   protected AbstractID3v2Tag.FrameAndSubId getFrameAndSubIdFromGenericKey(FieldKey var1) {
      if (var1 != null) {
         ID3v23FieldKey var2 = ID3v23Frames.getInstanceOf().getId3KeyFromGenericKey(var1);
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
      return ID3v23Frames.getInstanceOf();
   }

   @Override
   public String getIdentifier() {
      return "ID3v2.30";
   }

   @Override
   public byte getMajorVersion() {
      return 3;
   }

   public int getPaddingSize() {
      return this.paddingSize;
   }

   @Override
   public Comparator getPreferredFrameOrderComparator() {
      return ID3v23PreferredFrameOrderComparator.getInstanceof();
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
      boolean var3 = this.extended;
      int var1 = 10;
      if (var3) {
         int var2 = 10 + TAG_EXT_HEADER_LENGTH;
         var1 = var2;
         if (this.crcDataFlag) {
            var1 = var2 + TAG_EXT_HEADER_CRC_LENGTH;
         }
      }

      return var1 + super.getSize();
   }

   @Override
   public String getValue(FieldKey var1, int var2) throws KeyNotFoundException {
      if (var1 != null) {
         if (var1 == FieldKey.YEAR) {
            AggregatedFrame var3 = (AggregatedFrame)this.getFrame("TYERTDAT");
            return var3 != null ? var3.getContent() : super.getValue(var1, var2);
         } else if (var1 == FieldKey.GENRE) {
            List var4 = this.getFields(var1);
            return var4 != null && var4.size() > 0
               ? FrameBodyTCON.convertID3v23GenreToGeneric(((FrameBodyTCON)((AbstractID3v2Frame)var4.get(0)).getBody()).getValues().get(var2))
               : "";
         } else {
            return super.getValue(var1, var2);
         }
      } else {
         throw new KeyNotFoundException();
      }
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
   protected void loadFrameIntoSpecifiedMap(HashMap var1, String var2, AbstractID3v2Frame var3) {
      if (!var2.equals("TYER") && !var2.equals("TDAT")) {
         super.loadFrameIntoSpecifiedMap(var1, var2, var3);
      } else {
         if (!var1.containsKey(var2) && !var1.containsKey("TYERTDAT")) {
            if (var2.equals("TYER")) {
               if (var1.containsKey("TDAT")) {
                  TyerTdatAggregatedFrame var6 = new TyerTdatAggregatedFrame();
                  var6.addFrame(var3);
                  var6.addFrame((AbstractID3v2Frame)var1.get("TDAT"));
                  var1.remove("TDAT");
                  var1.put("TYERTDAT", var6);
               } else {
                  var1.put("TYER", var3);
               }
            } else if (var2.equals("TDAT")) {
               if (var1.containsKey("TYER")) {
                  TyerTdatAggregatedFrame var7 = new TyerTdatAggregatedFrame();
                  var7.addFrame((AbstractID3v2Frame)var1.get("TYER"));
                  var7.addFrame(var3);
                  var1.remove("TYER");
                  var1.put("TYERTDAT", var7);
               } else {
                  var1.put("TDAT", var3);
               }
            }
         } else {
            if (this.duplicateFrameId.length() > 0) {
               StringBuilder var4 = new StringBuilder();
               var4.append(this.duplicateFrameId);
               var4.append(";");
               this.duplicateFrameId = var4.toString();
            }

            StringBuilder var5 = new StringBuilder();
            var5.append(this.duplicateFrameId);
            var5.append(var2);
            this.duplicateFrameId = var5.toString();
            this.duplicateBytes = this.duplicateBytes + var3.getSize();
         }
      }
   }

   @Override
   public void read(ByteBuffer var1) throws TagException {
      if (this.seek(var1)) {
         Logger var3 = logger;
         StringBuilder var4 = new StringBuilder();
         var4.append(this.getLoggingFilename());
         var4.append(":");
         var4.append("Reading ID3v23 tag");
         var3.config(var4.toString());
         this.readHeaderFlags(var1);
         int var2 = ID3SyncSafeInteger.bufferToValue(var1);
         logger.config(ErrorMessage.ID_TAG_SIZE.getMsg(this.getLoggingFilename(), var2));
         if (this.extended) {
            this.readExtendedHeader(var1, var2);
         }

         ByteBuffer var8 = var1.slice();
         var1 = var8;
         if (this.isUnsynchronization()) {
            var1 = ID3Unsynchronization.synchronize(var8);
         }

         this.readFrames(var1, var2);
         var3 = logger;
         StringBuilder var7 = new StringBuilder();
         var7.append(this.getLoggingFilename());
         var7.append(":Loaded Frames,there are:");
         var7.append(this.frameMap.keySet().size());
         var3.config(var7.toString());
      } else {
         StringBuilder var5 = new StringBuilder();
         var5.append(this.getIdentifier());
         var5.append(" tag not found");
         throw new TagNotFoundException(var5.toString());
      }
   }

   protected void readFrames(ByteBuffer var1, int var2) {
      this.frameMap = new LinkedHashMap<>();
      this.encryptedFrameMap = new LinkedHashMap<>();
      this.fileReadSize = var2;
      Logger var3 = logger;
      StringBuilder var4 = new StringBuilder();
      var4.append(this.getLoggingFilename());
      var4.append(":Start of frame body at:");
      var4.append(var1.position());
      var4.append(",frames data size is:");
      var4.append(var2);
      var3.finest(var4.toString());

      while (var1.position() < var2) {
         try {
            var3 = logger;
            var4 = new StringBuilder();
            var4.append(this.getLoggingFilename());
            var4.append(":Looking for next frame at:");
            var4.append(var1.position());
            var3.finest(var4.toString());
            ID3v23Frame var18 = new ID3v23Frame(var1, this.getLoggingFilename());
            this.loadFrameIntoMap(var18.getIdentifier(), var18);
         } catch (PaddingException var6) {
            Logger var21 = logger;
            StringBuilder var16 = new StringBuilder();
            var16.append(this.getLoggingFilename());
            var16.append(":Found padding starting at:");
            var16.append(var1.position());
            var21.config(var16.toString());
            break;
         } catch (EmptyFrameException var7) {
            Logger var20 = logger;
            StringBuilder var15 = new StringBuilder();
            var15.append(this.getLoggingFilename());
            var15.append(":Empty Frame:");
            var15.append(var7.getMessage());
            var20.warning(var15.toString());
            this.emptyFrameBytes += 10;
         } catch (InvalidFrameIdentifierException var8) {
            var3 = logger;
            StringBuilder var12 = new StringBuilder();
            var12.append(this.getLoggingFilename());
            var12.append(":Invalid Frame Identifier:");
            var12.append(var8.getMessage());
            var3.warning(var12.toString());
            this.invalidFrames++;
            break;
         } catch (InvalidFrameException var9) {
            Logger var11 = logger;
            StringBuilder var13 = new StringBuilder();
            var13.append(this.getLoggingFilename());
            var13.append(":Invalid Frame:");
            var13.append(var9.getMessage());
            var11.warning(var13.toString());
            this.invalidFrames++;
            break;
         } catch (InvalidDataTypeException var10) {
            Logger var19 = logger;
            StringBuilder var5 = new StringBuilder();
            var5.append(this.getLoggingFilename());
            var5.append(":Corrupt Frame:");
            var5.append(var10.getMessage());
            var19.warning(var5.toString());
            this.invalidFrames++;
         }
      }
   }

   protected void translateFrame(AbstractID3v2Frame var1) {
      FrameBodyTDRC var5 = (FrameBodyTDRC)var1.getBody();
      var5.findMatchingMaskAndExtractV3Values();
      if (!var5.getYear().equals("")) {
         ID3v23Frame var4 = new ID3v23Frame("TYER");
         ((FrameBodyTYER)var4.getBody()).setText(var5.getYear());
         Logger var2 = logger;
         StringBuilder var3 = new StringBuilder();
         var3.append("Adding Frame:");
         var3.append(var4.getIdentifier());
         var2.config(var3.toString());
         this.frameMap.put(var4.getIdentifier(), var4);
      }

      if (!var5.getDate().equals("")) {
         ID3v23Frame var11 = new ID3v23Frame("TDAT");
         ((FrameBodyTDAT)var11.getBody()).setText(var5.getDate());
         ((FrameBodyTDAT)var11.getBody()).setMonthOnly(var5.isMonthOnly());
         Logger var7 = logger;
         StringBuilder var9 = new StringBuilder();
         var9.append("Adding Frame:");
         var9.append(var11.getIdentifier());
         var7.config(var9.toString());
         this.frameMap.put(var11.getIdentifier(), var11);
      }

      if (!var5.getTime().equals("")) {
         ID3v23Frame var8 = new ID3v23Frame("TIME");
         ((FrameBodyTIME)var8.getBody()).setText(var5.getTime());
         ((FrameBodyTIME)var8.getBody()).setHoursOnly(var5.isHoursOnly());
         Logger var10 = logger;
         StringBuilder var6 = new StringBuilder();
         var6.append("Adding Frame:");
         var6.append(var8.getIdentifier());
         var10.config(var6.toString());
         this.frameMap.put(var8.getIdentifier(), var8);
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
      byte[] var12 = this.writeFramesToBuffer().toByteArray();
      var7 = logger;
      StringBuilder var9 = new StringBuilder();
      var9.append(this.getLoggingFilename());
      var9.append(":bodybytebuffer:sizebeforeunsynchronisation:");
      var9.append(var12.length);
      var7.config(var9.toString());
      boolean var6;
      if (TagOptionSingleton.getInstance().isUnsyncTags() && ID3Unsynchronization.requiresUnsynchronization(var12)) {
         var6 = true;
      } else {
         var6 = false;
      }

      this.unsynchronization = var6;
      byte[] var11 = var12;
      if (this.isUnsynchronization()) {
         var11 = ID3Unsynchronization.unsynchronize(var12);
         Logger var13 = logger;
         var9 = new StringBuilder();
         var9.append(this.getLoggingFilename());
         var9.append(":bodybytebuffer:sizeafterunsynchronisation:");
         var9.append(var11.length);
         var13.config(var9.toString());
      }

      int var4 = this.calculateTagSize(var11.length + 10, (int)var2);
      int var5 = var4 - (var11.length + 10);
      Logger var14 = logger;
      var9 = new StringBuilder();
      var9.append(this.getLoggingFilename());
      var9.append(":Current audiostart:");
      var9.append(var2);
      var14.config(var9.toString());
      Logger var15 = logger;
      var9 = new StringBuilder();
      var9.append(this.getLoggingFilename());
      var9.append(":Size including padding:");
      var9.append(var4);
      var15.config(var9.toString());
      Logger var16 = logger;
      var9 = new StringBuilder();
      var9.append(this.getLoggingFilename());
      var9.append(":Padding:");
      var9.append(var5);
      var16.config(var9.toString());
      this.writeBufferToFile(var1, this.writeHeaderToBuffer(var5, var11.length), var11, var5, var4, var2);
      return (long)var4;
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
         Logger var10 = logger;
         StringBuilder var9 = new StringBuilder();
         var9.append(this.getLoggingFilename());
         var9.append(":bodybytebuffer:sizeafterunsynchronisation:");
         var9.append(var7.length);
         var10.config(var9.toString());
      }

      var1.write(this.writeHeaderToBuffer(0, var7.length));
      var1.write(ByteBuffer.wrap(var7));
   }
}
