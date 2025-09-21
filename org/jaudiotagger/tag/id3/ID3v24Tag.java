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
import org.jaudiotagger.tag.InvalidTagException;
import org.jaudiotagger.tag.KeyNotFoundException;
import org.jaudiotagger.tag.PaddingException;
import org.jaudiotagger.tag.TagException;
import org.jaudiotagger.tag.TagField;
import org.jaudiotagger.tag.TagNotFoundException;
import org.jaudiotagger.tag.TagOptionSingleton;
import org.jaudiotagger.tag.id3.framebody.FrameBodyAPIC;
import org.jaudiotagger.tag.id3.framebody.FrameBodyCOMM;
import org.jaudiotagger.tag.id3.framebody.FrameBodyTALB;
import org.jaudiotagger.tag.id3.framebody.FrameBodyTCON;
import org.jaudiotagger.tag.id3.framebody.FrameBodyTDRC;
import org.jaudiotagger.tag.id3.framebody.FrameBodyTIT2;
import org.jaudiotagger.tag.id3.framebody.FrameBodyTPE1;
import org.jaudiotagger.tag.id3.framebody.FrameBodyTRCK;
import org.jaudiotagger.tag.id3.framebody.FrameBodyUnsupported;
import org.jaudiotagger.tag.images.Artwork;
import org.jaudiotagger.tag.images.ArtworkFactory;
import org.jaudiotagger.tag.lyrics3.AbstractLyrics3;
import org.jaudiotagger.tag.lyrics3.Lyrics3v2;
import org.jaudiotagger.tag.lyrics3.Lyrics3v2Field;
import org.jaudiotagger.tag.reference.GenreTypes;
import org.jaudiotagger.tag.reference.PictureTypes;

public class ID3v24Tag extends AbstractID3v2Tag {
   public static final byte MAJOR_VERSION = 4;
   public static final int MASK_V24_COMPRESSION = 16;
   public static final int MASK_V24_CRC_DATA_PRESENT = 32;
   public static final int MASK_V24_DATA_LENGTH_INDICATOR = 2;
   public static final int MASK_V24_ENCRYPTION = 8;
   public static final int MASK_V24_EXPERIMENTAL = 32;
   public static final int MASK_V24_EXTENDED_HEADER = 64;
   public static final int MASK_V24_FILE_ALTER_PRESERVATION = 32;
   public static final int MASK_V24_FOOTER_PRESENT = 16;
   public static final int MASK_V24_FRAME_UNSYNCHRONIZATION = 4;
   public static final int MASK_V24_GROUPING_IDENTITY = 64;
   public static final int MASK_V24_IMAGE_ENCODING = 4;
   public static final int MASK_V24_IMAGE_SIZE_RESTRICTIONS = 6;
   public static final int MASK_V24_READ_ONLY = 16;
   public static final int MASK_V24_TAG_ALTER_PRESERVATION = 64;
   public static final int MASK_V24_TAG_RESTRICTIONS = 16;
   public static final int MASK_V24_TAG_SIZE_RESTRICTIONS = -64;
   public static final int MASK_V24_TAG_UPDATE = 64;
   public static final int MASK_V24_TEXT_ENCODING_RESTRICTIONS = 32;
   public static final int MASK_V24_TEXT_FIELD_SIZE_RESTRICTIONS = 24;
   public static final int MASK_V24_UNSYNCHRONIZATION = 128;
   public static final byte RELEASE = 2;
   public static final byte REVISION = 0;
   protected static int TAG_EXT_HEADER_CRC_DATA_LENGTH;
   protected static int TAG_EXT_HEADER_CRC_LENGTH;
   protected static int TAG_EXT_HEADER_LENGTH;
   protected static int TAG_EXT_HEADER_RESTRICTION_DATA_LENGTH;
   protected static int TAG_EXT_HEADER_RESTRICTION_LENGTH;
   protected static int TAG_EXT_HEADER_UPDATE_LENGTH;
   protected static int TAG_EXT_NUMBER_BYTES_DATA_LENGTH;
   protected static final String TYPE_CRCDATA = "crcdata";
   protected static final String TYPE_EXPERIMENTAL = "experimental";
   protected static final String TYPE_EXTENDED = "extended";
   protected static final String TYPE_FOOTER = "footer";
   protected static final String TYPE_IMAGEENCODINGRESTRICTION = "imageEncodingRestriction";
   protected static final String TYPE_IMAGESIZERESTRICTION = "imageSizeRestriction";
   protected static final String TYPE_PADDINGSIZE = "paddingsize";
   protected static final String TYPE_TAGRESTRICTION = "tagRestriction";
   protected static final String TYPE_TAGSIZERESTRICTION = "tagSizeRestriction";
   protected static final String TYPE_TEXTENCODINGRESTRICTION = "textEncodingRestriction";
   protected static final String TYPE_TEXTFIELDSIZERESTRICTION = "textFieldSizeRestriction";
   protected static final String TYPE_UNSYNCHRONISATION = "unsyncronisation";
   protected static final String TYPE_UPDATETAG = "updateTag";
   protected int crcData;
   protected boolean crcDataFlag = false;
   protected boolean experimental = false;
   protected boolean extended = false;
   protected boolean footer;
   protected byte imageEncodingRestriction;
   protected byte imageSizeRestriction;
   protected int paddingSize;
   protected boolean tagRestriction;
   protected byte tagSizeRestriction;
   protected byte textEncodingRestriction;
   protected byte textFieldSizeRestriction;
   protected boolean unsynchronization = false;
   protected boolean updateTag;

   public ID3v24Tag() {
      this.crcData = 0;
      this.footer = false;
      this.updateTag = false;
      this.tagRestriction = false;
      this.imageEncodingRestriction = 0;
      this.imageSizeRestriction = 0;
      this.tagSizeRestriction = 0;
      this.textEncodingRestriction = 0;
      this.paddingSize = 0;
      this.textFieldSizeRestriction = 0;
      this.frameMap = new LinkedHashMap<>();
      this.encryptedFrameMap = new LinkedHashMap<>();
   }

   public ID3v24Tag(ByteBuffer var1) throws TagException {
      this(var1, "");
   }

   public ID3v24Tag(ByteBuffer var1, String var2) throws TagException {
      this.crcData = 0;
      this.footer = false;
      this.updateTag = false;
      this.tagRestriction = false;
      this.imageEncodingRestriction = 0;
      this.imageSizeRestriction = 0;
      this.tagSizeRestriction = 0;
      this.textEncodingRestriction = 0;
      this.paddingSize = 0;
      this.textFieldSizeRestriction = 0;
      this.frameMap = new LinkedHashMap<>();
      this.encryptedFrameMap = new LinkedHashMap<>();
      this.setLoggingFilename(var2);
      this.read(var1);
   }

   public ID3v24Tag(AbstractTag var1) {
      this.crcData = 0;
      this.footer = false;
      this.updateTag = false;
      this.tagRestriction = false;
      this.imageEncodingRestriction = 0;
      this.imageSizeRestriction = 0;
      this.tagSizeRestriction = 0;
      this.textEncodingRestriction = 0;
      this.paddingSize = 0;
      this.textFieldSizeRestriction = 0;
      logger.config("Creating tag from a tag of a different version");
      this.frameMap = new LinkedHashMap<>();
      this.encryptedFrameMap = new LinkedHashMap<>();
      if (var1 != null) {
         if (var1 instanceof ID3v24Tag) {
            throw new UnsupportedOperationException("Copy Constructor not called. Please type cast the argument");
         }

         if (var1 instanceof AbstractID3v2Tag) {
            AbstractID3v2Tag var6 = (AbstractID3v2Tag)var1;
            this.setLoggingFilename(var6.getLoggingFilename());
            this.copyPrimitives(var6);
            this.copyFrames(var6);
         } else if (var1 instanceof ID3v1Tag) {
            ID3v1Tag var2 = (ID3v1Tag)var1;
            if (var2.title.length() > 0) {
               FrameBodyTIT2 var3 = new FrameBodyTIT2((byte)0, var2.title);
               ID3v24Frame var4 = new ID3v24Frame("TIT2");
               var4.setBody(var3);
               this.frameMap.put(var4.getIdentifier(), var4);
            }

            if (var2.artist.length() > 0) {
               FrameBodyTPE1 var15 = new FrameBodyTPE1((byte)0, var2.artist);
               ID3v24Frame var22 = new ID3v24Frame("TPE1");
               var22.setBody(var15);
               this.frameMap.put(var22.getIdentifier(), var22);
            }

            if (var2.album.length() > 0) {
               FrameBodyTALB var16 = new FrameBodyTALB((byte)0, var2.album);
               ID3v24Frame var23 = new ID3v24Frame("TALB");
               var23.setBody(var16);
               this.frameMap.put(var23.getIdentifier(), var23);
            }

            if (var2.year.length() > 0) {
               FrameBodyTDRC var24 = new FrameBodyTDRC((byte)0, var2.year);
               ID3v24Frame var17 = new ID3v24Frame("TDRC");
               var17.setBody(var24);
               this.frameMap.put(var17.getIdentifier(), var17);
            }

            if (var2.comment.length() > 0) {
               FrameBodyCOMM var25 = new FrameBodyCOMM((byte)0, "ENG", "", var2.comment);
               ID3v24Frame var18 = new ID3v24Frame("COMM");
               var18.setBody(var25);
               this.frameMap.put(var18.getIdentifier(), var18);
            }

            if ((var2.genre & 255) >= 0 && (var2.genre & 255) != 255) {
               Integer var11 = var2.genre & 255;
               StringBuilder var19 = new StringBuilder();
               var19.append("(");
               var19.append(var11);
               var19.append(") ");
               var19.append(GenreTypes.getInstanceOf().getValueForId(var11));
               FrameBodyTCON var12 = new FrameBodyTCON((byte)0, var19.toString());
               ID3v24Frame var20 = new ID3v24Frame("TCON");
               var20.setBody(var12);
               this.frameMap.put(var20.getIdentifier(), var20);
            }

            if (var1 instanceof ID3v11Tag) {
               ID3v11Tag var7 = (ID3v11Tag)var1;
               if (var7.track > 0) {
                  FrameBodyTRCK var8 = new FrameBodyTRCK((byte)0, Byte.toString(var7.track));
                  ID3v24Frame var13 = new ID3v24Frame("TRCK");
                  var13.setBody(var8);
                  this.frameMap.put(var13.getIdentifier(), var13);
               }
            }
         } else if (var1 instanceof AbstractLyrics3) {
            Lyrics3v2 var9;
            if (var1 instanceof Lyrics3v2) {
               var9 = new Lyrics3v2((Lyrics3v2)var1);
            } else {
               var9 = new Lyrics3v2(var1);
            }

            for (Lyrics3v2Field var21 : var9) {
               try {
                  ID3v24Frame var14 = new ID3v24Frame(var21);
                  this.frameMap.put(var14.getIdentifier(), var14);
               } catch (InvalidTagException var5) {
                  logger.warning("Unable to convert Lyrics3 to v24 Frame:Frame Identifier");
               }
            }
         }
      }
   }

   public ID3v24Tag(ID3v24Tag var1) {
      this.crcData = 0;
      this.footer = false;
      this.updateTag = false;
      this.tagRestriction = false;
      this.imageEncodingRestriction = 0;
      this.imageSizeRestriction = 0;
      this.tagSizeRestriction = 0;
      this.textEncodingRestriction = 0;
      this.paddingSize = 0;
      this.textFieldSizeRestriction = 0;
      logger.config("Creating tag from another tag of same type");
      this.copyPrimitives(var1);
      this.copyFrames(var1);
   }

   private void readExtendedHeader(ByteBuffer var1, int var2) throws InvalidTagException {
      var2 = var1.getInt();
      if (var2 > TAG_EXT_HEADER_LENGTH) {
         var1.get();
         int var8 = var1.get();
         boolean var4;
         if ((var8 & 64) != 0) {
            var4 = true;
         } else {
            var4 = false;
         }

         this.updateTag = var4;
         boolean var5;
         if ((var8 & 32) != 0) {
            var5 = true;
         } else {
            var5 = false;
         }

         this.crcDataFlag = var5;
         if ((var8 & 16) != 0) {
            var5 = true;
         } else {
            var5 = false;
         }

         this.tagRestriction = var5;
         if (var4) {
            var1.get();
         }

         if (this.crcDataFlag) {
            var1.get();
            var8 = TAG_EXT_HEADER_CRC_DATA_LENGTH;
            byte[] var6 = new byte[var8];
            var1.get(var6, 0, var8);
            this.crcData = 0;

            for (int var10 = 0; var10 < TAG_EXT_HEADER_CRC_DATA_LENGTH; var10++) {
               int var3 = this.crcData << 8;
               this.crcData = var3;
               this.crcData = var3 + var6[var10];
            }
         }

         if (this.tagRestriction) {
            var1.get();
            byte[] var12 = new byte[1];
            var1.get(var12, 0, 1);
            this.tagSizeRestriction = (byte)((var12[0] & -64) >> 6);
            this.textEncodingRestriction = (byte)((var12[0] & 32) >> 5);
            this.textFieldSizeRestriction = (byte)((var12[0] & 24) >> 3);
            this.imageEncodingRestriction = (byte)((var12[0] & 4) >> 2);
            this.imageSizeRestriction = (byte)(var12[0] & 6);
         }
      } else {
         throw new InvalidTagException(ErrorMessage.ID3_EXTENDED_HEADER_SIZE_TOO_SMALL.getMsg(this.getLoggingFilename(), var2));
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
         var3 = true;
      } else {
         var3 = false;
      }

      this.footer = var3;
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

      if (this.footer) {
         logger.warning(ErrorMessage.ID3_TAG_FOOTER.getMsg(this.getLoggingFilename()));
      }
   }

   private ByteBuffer writeHeaderToBuffer(int var1, int var2) throws IOException {
      this.unsynchronization = false;
      this.extended = false;
      this.experimental = false;
      this.footer = false;
      ByteBuffer var8 = ByteBuffer.allocate(10);
      var8.put(TAG_ID);
      var8.put(this.getMajorVersion());
      var8.put(this.getRevision());
      byte var3;
      if (this.isUnsynchronization()) {
         var3 = (byte)128;
      } else {
         var3 = 0;
      }

      byte var4 = var3;
      if (this.extended) {
         var4 = (byte)(var3 | 64);
      }

      var3 = var4;
      if (this.experimental) {
         var3 = (byte)(var4 | 32);
      }

      var4 = var3;
      if (this.footer) {
         var4 = (byte)(var3 | 16);
      }

      var8.put(var4);
      int var18;
      if (this.extended) {
         int var6 = TAG_EXT_HEADER_LENGTH + 0;
         var18 = var6;
         if (this.updateTag) {
            var18 = var6 + TAG_EXT_HEADER_UPDATE_LENGTH;
         }

         var6 = var18;
         if (this.crcDataFlag) {
            var6 = var18 + TAG_EXT_HEADER_CRC_LENGTH;
         }

         var18 = var6;
         if (this.tagRestriction) {
            var18 = var6 + TAG_EXT_HEADER_RESTRICTION_LENGTH;
         }
      } else {
         var18 = 0;
      }

      var8.put(ID3SyncSafeInteger.valueToBuffer(var1 + var2 + var18));
      ByteBuffer var7 = null;
      if (this.extended) {
         var2 = TAG_EXT_HEADER_LENGTH;
         var1 = var2;
         if (this.updateTag) {
            var1 = var2 + TAG_EXT_HEADER_UPDATE_LENGTH;
         }

         var2 = var1;
         if (this.crcDataFlag) {
            var2 = var1 + TAG_EXT_HEADER_CRC_LENGTH;
         }

         var1 = var2;
         if (this.tagRestriction) {
            var1 = var2 + TAG_EXT_HEADER_RESTRICTION_LENGTH;
         }

         var7 = ByteBuffer.allocate(var1);
         var7.putInt(var1);
         var7.put((byte)TAG_EXT_NUMBER_BYTES_DATA_LENGTH);
         if (this.updateTag) {
            var4 = (byte)64;
         } else {
            var4 = 0;
         }

         var3 = var4;
         if (this.crcDataFlag) {
            var3 = (byte)(var4 | 32);
         }

         var4 = var3;
         if (this.tagRestriction) {
            var4 = (byte)(var3 | 16);
         }

         var7.put(var4);
         if (this.updateTag) {
            var7.put((byte)0);
         }

         if (this.crcDataFlag) {
            var7.put((byte)TAG_EXT_HEADER_CRC_DATA_LENGTH);
            var7.put((byte)0);
            var7.putInt(this.crcData);
         }

         if (this.tagRestriction) {
            var7.put((byte)TAG_EXT_HEADER_RESTRICTION_DATA_LENGTH);
            var7.put((byte)0);
         }
      }

      if (var7 != null) {
         ((Buffer)var7).flip();
         var8.put(var7);
      }

      ((Buffer)var8).flip();
      return var8;
   }

   @Override
   public void addFrame(AbstractID3v2Frame var1) {
      try {
         if (var1 instanceof ID3v24Frame) {
            this.copyFrameIntoMap(var1.getIdentifier(), var1);
         } else {
            ID3v24Frame var6 = new ID3v24Frame(var1);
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
   protected void copyFrameIntoMap(String var1, AbstractID3v2Frame var2) {
      if (this.frameMap.containsKey(var2.getIdentifier())) {
         AbstractID3v2Frame var5 = (AbstractID3v2Frame)this.frameMap.get(var2.getIdentifier());
         if (var5 instanceof AbstractID3v2Frame) {
            var5 = (AbstractID3v2Frame)this.frameMap.get(var2.getIdentifier());
            if (var2.getBody() instanceof FrameBodyTDRC) {
               if (var5.getBody() instanceof FrameBodyTDRC) {
                  Logger var4 = logger;
                  StringBuilder var3 = new StringBuilder();
                  var3.append("Modifying frame in map:");
                  var3.append(var2.getIdentifier());
                  var4.finest(var3.toString());
                  FrameBodyTDRC var7 = (FrameBodyTDRC)var5.getBody();
                  FrameBodyTDRC var9 = (FrameBodyTDRC)var2.getBody();
                  if (var9.getOriginalID() == null) {
                     return;
                  }

                  if (var9.getOriginalID().equals("TYER")) {
                     var7.setYear(var9.getYear());
                  } else if (var9.getOriginalID().equals("TDAT")) {
                     var7.setDate(var9.getDate());
                     var7.setMonthOnly(var9.isMonthOnly());
                  } else if (var9.getOriginalID().equals("TIME")) {
                     var7.setTime(var9.getTime());
                     var7.setHoursOnly(var9.isHoursOnly());
                  }

                  var7.setObjectValue("Text", var7.getFormattedText());
               } else if (var5.getBody() instanceof FrameBodyUnsupported) {
                  this.frameMap.put(var2.getIdentifier(), var2);
               } else {
                  Logger var8 = logger;
                  StringBuilder var10 = new StringBuilder();
                  var10.append("Found duplicate TDRC frame in invalid situation,discarding:");
                  var10.append(var2.getIdentifier());
                  var8.warning(var10.toString());
               }
            } else {
               ArrayList var11 = new ArrayList();
               var11.add(var5);
               var11.add(var2);
               this.frameMap.put(var2.getIdentifier(), var11);
            }
         } else {
            ((List)var5).add(var2);
         }
      } else {
         this.frameMap.put(var2.getIdentifier(), var2);
      }
   }

   @Override
   protected void copyPrimitives(AbstractID3v2Tag var1) {
      logger.config("Copying primitives");
      super.copyPrimitives(var1);
      if (var1 instanceof ID3v24Tag) {
         ID3v24Tag var2 = (ID3v24Tag)var1;
         this.footer = var2.footer;
         this.tagRestriction = var2.tagRestriction;
         this.updateTag = var2.updateTag;
         this.imageEncodingRestriction = var2.imageEncodingRestriction;
         this.imageSizeRestriction = var2.imageSizeRestriction;
         this.tagSizeRestriction = var2.tagSizeRestriction;
         this.textEncodingRestriction = var2.textEncodingRestriction;
         this.textFieldSizeRestriction = var2.textFieldSizeRestriction;
      }
   }

   public TagField createArtworkField(byte[] var1, String var2) {
      ID3v24Frame var3 = this.createFrame(this.getFrameAndSubIdFromGenericKey(FieldKey.COVER_ART).getFrameId());
      FrameBodyAPIC var4 = (FrameBodyAPIC)var3.getBody();
      var4.setObjectValue("PictureData", var1);
      var4.setObjectValue("PictureType", PictureTypes.DEFAULT_ID);
      var4.setObjectValue("MIMEType", var2);
      var4.setObjectValue("Description", "");
      return var3;
   }

   @Override
   public TagField createField(FieldKey var1, String var2) throws KeyNotFoundException, FieldDataInvalidException {
      if (var1 != null) {
         if (var1 == FieldKey.GENRE) {
            if (var2 != null) {
               ID3v24Frame var3 = this.createFrame(this.getFrameAndSubIdFromGenericKey(var1).getFrameId());
               FrameBodyTCON var4 = (FrameBodyTCON)var3.getBody();
               if (TagOptionSingleton.getInstance().isWriteMp3GenresAsText()) {
                  var4.setText(var2);
               } else {
                  var4.setText(FrameBodyTCON.convertGenericToID3v24Genre(var2));
               }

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

   public TagField createField(ID3v24FieldKey var1, String var2) throws KeyNotFoundException, FieldDataInvalidException {
      if (var1 != null) {
         return super.doCreateTagField(new AbstractID3v2Tag.FrameAndSubId(this, var1.getFrameId(), var1.getSubId()), var2);
      } else {
         throw new KeyNotFoundException();
      }
   }

   @Override
   public TagField createField(Artwork var1) throws FieldDataInvalidException {
      ID3v24Frame var3 = this.createFrame(this.getFrameAndSubIdFromGenericKey(FieldKey.COVER_ART).getFrameId());
      FrameBodyAPIC var2 = (FrameBodyAPIC)var3.getBody();
      if (!var1.isLinked()) {
         var2.setObjectValue("PictureData", var1.getBinaryData());
         var2.setObjectValue("PictureType", Integer.valueOf(var1.getPictureType()));
         var2.setObjectValue("MIMEType", var1.getMimeType());
         var2.setObjectValue("Description", "");
         return var3;
      } else {
         try {
            var2.setObjectValue("PictureData", var1.getImageUrl().getBytes("ISO-8859-1"));
         } catch (UnsupportedEncodingException var4) {
            throw new RuntimeException(var4.getMessage());
         }

         var2.setObjectValue("PictureType", Integer.valueOf(var1.getPictureType()));
         var2.setObjectValue("MIMEType", "-->");
         var2.setObjectValue("Description", "");
         return var3;
      }
   }

   public ID3v24Frame createFrame(String var1) {
      return new ID3v24Frame(var1);
   }

   @Override
   public void createStructure() {
      MP3File.getStructureFormatter().openHeadingElement("tag", this.getIdentifier());
      super.createStructureHeader();
      MP3File.getStructureFormatter().openHeadingElement("header", "");
      MP3File.getStructureFormatter().addElement("unsyncronisation", this.isUnsynchronization());
      MP3File.getStructureFormatter().addElement("crcdata", this.crcData);
      MP3File.getStructureFormatter().addElement("experimental", this.experimental);
      MP3File.getStructureFormatter().addElement("extended", this.extended);
      MP3File.getStructureFormatter().addElement("paddingsize", this.paddingSize);
      MP3File.getStructureFormatter().addElement("footer", this.footer);
      MP3File.getStructureFormatter().addElement("imageEncodingRestriction", this.paddingSize);
      MP3File.getStructureFormatter().addElement("imageSizeRestriction", this.imageSizeRestriction);
      MP3File.getStructureFormatter().addElement("tagRestriction", this.tagRestriction);
      MP3File.getStructureFormatter().addElement("tagSizeRestriction", this.tagSizeRestriction);
      MP3File.getStructureFormatter().addElement("textFieldSizeRestriction", this.textFieldSizeRestriction);
      MP3File.getStructureFormatter().addElement("textEncodingRestriction", this.textEncodingRestriction);
      MP3File.getStructureFormatter().addElement("updateTag", this.updateTag);
      MP3File.getStructureFormatter().closeHeadingElement("header");
      super.createStructureBody();
      MP3File.getStructureFormatter().closeHeadingElement("tag");
   }

   @Override
   public void deleteField(String var1) {
      super.doDeleteTagField(new AbstractID3v2Tag.FrameAndSubId(this, var1, null));
   }

   public void deleteField(ID3v24FieldKey var1) throws KeyNotFoundException {
      if (var1 != null) {
         super.doDeleteTagField(new AbstractID3v2Tag.FrameAndSubId(this, var1.getFrameId(), var1.getSubId()));
      } else {
         throw new KeyNotFoundException();
      }
   }

   @Override
   public boolean equals(Object var1) {
      boolean var2 = var1 instanceof ID3v24Tag;
      boolean var3 = false;
      if (!var2) {
         return false;
      } else {
         ID3v24Tag var4 = (ID3v24Tag)var1;
         if (this.footer != var4.footer) {
            return false;
         } else if (this.imageEncodingRestriction != var4.imageEncodingRestriction) {
            return false;
         } else if (this.imageSizeRestriction != var4.imageSizeRestriction) {
            return false;
         } else if (this.tagRestriction != var4.tagRestriction) {
            return false;
         } else if (this.tagSizeRestriction != var4.tagSizeRestriction) {
            return false;
         } else if (this.textEncodingRestriction != var4.textEncodingRestriction) {
            return false;
         } else if (this.textFieldSizeRestriction != var4.textFieldSizeRestriction) {
            return false;
         } else {
            var2 = var3;
            if (this.updateTag == var4.updateTag) {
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
               var3.add(FrameBodyTCON.convertID3v24GenreToGeneric((String)var4.next()));
            }
         }

         return var3;
      }
   }

   @Override
   public List<Artwork> getArtworkList() {
      List var2 = this.getFields(FieldKey.COVER_ART);
      ArrayList var1 = new ArrayList(var2.size());
      Iterator var3 = var2.iterator();

      while (var3.hasNext()) {
         FrameBodyAPIC var4 = (FrameBodyAPIC)((AbstractID3v2Frame)((TagField)var3.next())).getBody();
         Artwork var5 = ArtworkFactory.getNew();
         var5.setMimeType(var4.getMimeType());
         var5.setPictureType(var4.getPictureType());
         if (var4.isImageUrl()) {
            var5.setLinked(true);
            var5.setImageUrl(var4.getImageUrl());
         } else {
            var5.setBinaryData(var4.getImageData());
         }

         var1.add(var5);
      }

      return var1;
   }

   public String getFirst(ID3v24FieldKey var1) throws KeyNotFoundException {
      if (var1 != null) {
         FieldKey var2 = ID3v24Frames.getInstanceOf().getGenericKeyFromId3(var1);
         return var2 != null ? super.getFirst(var2) : super.doGetValueAtIndex(new AbstractID3v2Tag.FrameAndSubId(this, var1.getFrameId(), var1.getSubId()), 0);
      } else {
         throw new KeyNotFoundException();
      }
   }

   @Override
   protected AbstractID3v2Tag.FrameAndSubId getFrameAndSubIdFromGenericKey(FieldKey var1) {
      if (var1 != null) {
         ID3v24FieldKey var2 = ID3v24Frames.getInstanceOf().getId3KeyFromGenericKey(var1);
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
      return ID3v24Frames.getInstanceOf();
   }

   @Override
   public String getIdentifier() {
      return "ID3v2.40";
   }

   @Override
   public byte getMajorVersion() {
      return 4;
   }

   @Override
   public Comparator getPreferredFrameOrderComparator() {
      return ID3v24PreferredFrameOrderComparator.getInstanceof();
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
         int var2 = TAG_EXT_HEADER_LENGTH + 10;
         var1 = var2;
         if (this.updateTag) {
            var1 = var2 + TAG_EXT_HEADER_UPDATE_LENGTH;
         }

         var2 = var1;
         if (this.crcDataFlag) {
            var2 = var1 + TAG_EXT_HEADER_CRC_LENGTH;
         }

         var1 = var2;
         if (this.tagRestriction) {
            var1 = var2 + TAG_EXT_HEADER_RESTRICTION_LENGTH;
         }
      }

      var1 += super.getSize();
      Logger var5 = logger;
      StringBuilder var4 = new StringBuilder();
      var4.append("Tag Size is");
      var4.append(var1);
      var5.finer(var4.toString());
      return var1;
   }

   @Override
   public String getValue(FieldKey var1, int var2) throws KeyNotFoundException {
      if (var1 != null) {
         if (var1 == FieldKey.GENRE) {
            List var3 = this.getFields(var1);
            return var3 != null && var3.size() > 0
               ? FrameBodyTCON.convertID3v24GenreToGeneric(((FrameBodyTCON)((AbstractID3v2Frame)var3.get(0)).getBody()).getValues().get(var2))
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
   public void read(ByteBuffer var1) throws TagException {
      if (this.seek(var1)) {
         Logger var4 = logger;
         StringBuilder var3 = new StringBuilder();
         var3.append(this.getLoggingFilename());
         var3.append(":");
         var3.append("Reading ID3v24 tag");
         var4.config(var3.toString());
         this.readHeaderFlags(var1);
         int var2 = ID3SyncSafeInteger.bufferToValue(var1);
         Logger var6 = logger;
         StringBuilder var7 = new StringBuilder();
         var7.append(this.getLoggingFilename());
         var7.append(":");
         var7.append("Reading tag from file size set in header is");
         var7.append(var2);
         var6.config(var7.toString());
         if (this.extended) {
            this.readExtendedHeader(var1, var2);
         }

         this.readFrames(var1, var2);
      } else {
         StringBuilder var5 = new StringBuilder();
         var5.append(this.getLoggingFilename());
         var5.append(":");
         var5.append(this.getIdentifier());
         var5.append(" tag not found");
         throw new TagNotFoundException(var5.toString());
      }
   }

   protected void readFrames(ByteBuffer var1, int var2) {
      Logger var3 = logger;
      StringBuilder var4 = new StringBuilder();
      var4.append(this.getLoggingFilename());
      var4.append(":");
      var4.append("Start of frame body at");
      var4.append(var1.position());
      var3.finest(var4.toString());
      this.frameMap = new LinkedHashMap<>();
      this.encryptedFrameMap = new LinkedHashMap<>();
      this.fileReadSize = var2;
      var3 = logger;
      var4 = new StringBuilder();
      var4.append(this.getLoggingFilename());
      var4.append(":");
      var4.append("Start of frame body at:");
      var4.append(var1.position());
      var4.append(",frames data size is:");
      var4.append(var2);
      var3.finest(var4.toString());

      while (var1.position() <= var2) {
         try {
            Logger var25 = logger;
            StringBuilder var19 = new StringBuilder();
            var19.append(this.getLoggingFilename());
            var19.append(":");
            var19.append("looking for next frame at:");
            var19.append(var1.position());
            var25.finest(var19.toString());
            ID3v24Frame var20 = new ID3v24Frame(var1, this.getLoggingFilename());
            this.loadFrameIntoMap(var20.getIdentifier(), var20);
         } catch (PaddingException var6) {
            var3 = logger;
            var4 = new StringBuilder();
            var4.append(this.getLoggingFilename());
            var4.append(":Found padding starting at:");
            var4.append(var1.position());
            var3.config(var4.toString());
            break;
         } catch (EmptyFrameException var7) {
            Logger var23 = logger;
            StringBuilder var17 = new StringBuilder();
            var17.append(this.getLoggingFilename());
            var17.append(":");
            var17.append("Empty Frame:");
            var17.append(var7.getMessage());
            var23.warning(var17.toString());
            this.emptyFrameBytes += 10;
         } catch (InvalidFrameIdentifierException var8) {
            var3 = logger;
            StringBuilder var12 = new StringBuilder();
            var12.append(this.getLoggingFilename());
            var12.append(":");
            var12.append("Invalid Frame Identifier:");
            var12.append(var8.getMessage());
            var3.config(var12.toString());
            this.invalidFrames++;
            break;
         } catch (InvalidFrameException var9) {
            Logger var11 = logger;
            StringBuilder var15 = new StringBuilder();
            var15.append(this.getLoggingFilename());
            var15.append(":");
            var15.append("Invalid Frame:");
            var15.append(var9.getMessage());
            var11.warning(var15.toString());
            this.invalidFrames++;
            break;
         } catch (InvalidDataTypeException var10) {
            Logger var22 = logger;
            StringBuilder var14 = new StringBuilder();
            var14.append(this.getLoggingFilename());
            var14.append(":Corrupt Frame:");
            var14.append(var10.getMessage());
            var22.warning(var14.toString());
            this.invalidFrames++;
         }
      }
   }

   @Override
   public long write(File var1, long var2) throws IOException {
      this.setLoggingFilename(var1.getName());
      Logger var6 = logger;
      StringBuilder var7 = new StringBuilder();
      var7.append("Writing tag to file:");
      var7.append(this.getLoggingFilename());
      var6.config(var7.toString());
      byte[] var8 = this.writeFramesToBuffer().toByteArray();
      int var5 = this.calculateTagSize(var8.length + 10, (int)var2);
      int var4 = var5 - (var8.length + 10);
      this.writeBufferToFile(var1, this.writeHeaderToBuffer(var4, var8.length), var8, var4, var5, var2);
      return (long)var5;
   }

   @Override
   public void write(WritableByteChannel var1) throws IOException {
      logger.config("Writing tag to channel");
      byte[] var2 = this.writeFramesToBuffer().toByteArray();
      var1.write(this.writeHeaderToBuffer(0, var2.length));
      var1.write(ByteBuffer.wrap(var2));
   }
}
