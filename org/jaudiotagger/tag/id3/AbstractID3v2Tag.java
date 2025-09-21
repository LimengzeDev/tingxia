package org.jaudiotagger.tag.id3;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.OutputStream;
import java.io.RandomAccessFile;
import java.io.UnsupportedEncodingException;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.channels.Channels;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.nio.channels.WritableByteChannel;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.TreeSet;
import java.util.Map.Entry;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.jaudiotagger.audio.AudioFile;
import org.jaudiotagger.audio.exceptions.UnableToRenameFileException;
import org.jaudiotagger.audio.generic.Utils;
import org.jaudiotagger.audio.mp3.MP3File;
import org.jaudiotagger.logging.ErrorMessage;
import org.jaudiotagger.tag.FieldDataInvalidException;
import org.jaudiotagger.tag.FieldKey;
import org.jaudiotagger.tag.KeyNotFoundException;
import org.jaudiotagger.tag.Tag;
import org.jaudiotagger.tag.TagField;
import org.jaudiotagger.tag.datatype.Pair;
import org.jaudiotagger.tag.datatype.PairedTextEncodedStringNullTerminated;
import org.jaudiotagger.tag.id3.framebody.AbstractFrameBodyTextInfo;
import org.jaudiotagger.tag.id3.framebody.FrameBodyAPIC;
import org.jaudiotagger.tag.id3.framebody.FrameBodyCOMM;
import org.jaudiotagger.tag.id3.framebody.FrameBodyEncrypted;
import org.jaudiotagger.tag.id3.framebody.FrameBodyIPLS;
import org.jaudiotagger.tag.id3.framebody.FrameBodyPIC;
import org.jaudiotagger.tag.id3.framebody.FrameBodyPOPM;
import org.jaudiotagger.tag.id3.framebody.FrameBodyTIPL;
import org.jaudiotagger.tag.id3.framebody.FrameBodyTPOS;
import org.jaudiotagger.tag.id3.framebody.FrameBodyTRCK;
import org.jaudiotagger.tag.id3.framebody.FrameBodyTXXX;
import org.jaudiotagger.tag.id3.framebody.FrameBodyUFID;
import org.jaudiotagger.tag.id3.framebody.FrameBodyUSLT;
import org.jaudiotagger.tag.id3.framebody.FrameBodyUnsupported;
import org.jaudiotagger.tag.id3.framebody.FrameBodyWOAR;
import org.jaudiotagger.tag.id3.framebody.FrameBodyWXXX;
import org.jaudiotagger.tag.images.Artwork;
import org.jaudiotagger.tag.reference.PictureTypes;

public abstract class AbstractID3v2Tag extends AbstractID3Tag implements Tag {
   protected static final int FIELD_TAGID_LENGTH = 3;
   protected static final int FIELD_TAGID_POS = 0;
   protected static final int FIELD_TAG_FLAG_LENGTH = 1;
   protected static final int FIELD_TAG_FLAG_POS = 5;
   protected static final int FIELD_TAG_MAJOR_VERSION_LENGTH = 1;
   protected static final int FIELD_TAG_MAJOR_VERSION_POS = 3;
   protected static final int FIELD_TAG_MINOR_VERSION_LENGTH = 1;
   protected static final int FIELD_TAG_MINOR_VERSION_POS = 4;
   protected static final int FIELD_TAG_SIZE_LENGTH = 4;
   protected static final int FIELD_TAG_SIZE_POS = 6;
   private static final long MAXIMUM_WRITABLE_CHUNK_SIZE = 10000000L;
   public static final int TAG_HEADER_LENGTH = 10;
   protected static final byte[] TAG_ID = new byte[]{73, 68, 51};
   protected static final int TAG_SIZE_INCREMENT = 100;
   protected static final String TYPE_BODY = "body";
   protected static final String TYPE_DUPLICATEBYTES = "duplicateBytes";
   protected static final String TYPE_DUPLICATEFRAMEID = "duplicateFrameId";
   protected static final String TYPE_EMPTYFRAMEBYTES = "emptyFrameBytes";
   protected static final String TYPE_FILEREADSIZE = "fileReadSize";
   protected static final String TYPE_HEADER = "header";
   protected static final String TYPE_INVALIDFRAMES = "invalidFrames";
   protected int duplicateBytes;
   protected String duplicateFrameId;
   protected int emptyFrameBytes;
   public HashMap<String, Object> encryptedFrameMap;
   protected int fileReadSize;
   public HashMap<String, Object> frameMap = null;
   protected int invalidFrames;

   public AbstractID3v2Tag() {
      this.encryptedFrameMap = null;
      this.duplicateFrameId = "";
      this.duplicateBytes = 0;
      this.emptyFrameBytes = 0;
      this.fileReadSize = 0;
      this.invalidFrames = 0;
   }

   protected AbstractID3v2Tag(AbstractID3v2Tag var1) {
      this.encryptedFrameMap = null;
      this.duplicateFrameId = "";
      this.duplicateBytes = 0;
      this.emptyFrameBytes = 0;
      this.fileReadSize = 0;
      this.invalidFrames = 0;
   }

   private void addNewFrameOrAddField(List<TagField> var1, HashMap var2, AbstractID3v2Frame var3, AbstractID3v2Frame var4) {
      ArrayList var9 = new ArrayList();
      if (var3 != null) {
         var9.add(var3);
      } else {
         var9.addAll(var1);
      }

      boolean var7 = var4.getBody() instanceof FrameBodyTXXX;
      boolean var6 = true;
      boolean var5 = true;
      if (var7) {
         FrameBodyTXXX var8 = (FrameBodyTXXX)var4.getBody();
         ListIterator var10 = var9.listIterator();

         while (true) {
            if (!var10.hasNext()) {
               var5 = false;
               break;
            }

            FrameBodyTXXX var20 = (FrameBodyTXXX)((AbstractID3v2Frame)var10.next()).getBody();
            if (var8.getDescription().equals(var20.getDescription())) {
               var20.addTextValue(var8.getText());
               break;
            }
         }

         if (!var5) {
            this.addNewFrameToMap(var1, var2, var3, var4);
         }
      } else if (var4.getBody() instanceof FrameBodyWXXX) {
         FrameBodyWXXX var19 = (FrameBodyWXXX)var4.getBody();
         ListIterator var22 = var9.listIterator();

         while (true) {
            if (!var22.hasNext()) {
               var5 = false;
               break;
            }

            FrameBodyWXXX var21 = (FrameBodyWXXX)((AbstractID3v2Frame)var22.next()).getBody();
            if (var19.getDescription().equals(var21.getDescription())) {
               var21.addUrlLink(var19.getUrlLink());
               var5 = var6;
               break;
            }
         }

         if (!var5) {
            this.addNewFrameToMap(var1, var2, var3, var4);
         }
      } else if (var4.getBody() instanceof AbstractFrameBodyTextInfo) {
         AbstractFrameBodyTextInfo var11 = (AbstractFrameBodyTextInfo)var4.getBody();
         ((AbstractFrameBodyTextInfo)var3.getBody()).addTextValue(var11.getText());
      } else if (var4.getBody() instanceof FrameBodyIPLS) {
         FrameBodyIPLS var12 = (FrameBodyIPLS)var4.getBody();
         ((FrameBodyIPLS)var3.getBody()).addPair(var12.getText());
      } else if (var4.getBody() instanceof FrameBodyTIPL) {
         FrameBodyTIPL var13 = (FrameBodyTIPL)var4.getBody();
         ((FrameBodyTIPL)var3.getBody()).addPair(var13.getText());
      } else if (var4.getBody() instanceof FrameBodyTRCK) {
         FrameBodyTRCK var14 = (FrameBodyTRCK)var4.getBody();
         FrameBodyTRCK var16 = (FrameBodyTRCK)var3.getBody();
         if (var14.getTrackNo() != null && var14.getTrackNo() > 0) {
            var16.setTrackNo(var14.getTrackNoAsText());
         }

         if (var14.getTrackTotal() != null && var14.getTrackTotal() > 0) {
            var16.setTrackTotal(var14.getTrackTotalAsText());
         }
      } else if (var4.getBody() instanceof FrameBodyTPOS) {
         FrameBodyTPOS var15 = (FrameBodyTPOS)var4.getBody();
         FrameBodyTPOS var17 = (FrameBodyTPOS)var3.getBody();
         if (var15.getDiscNo() != null && var15.getDiscNo() > 0) {
            var17.setDiscNo(var15.getDiscNoAsText());
         }

         if (var15.getDiscTotal() != null && var15.getDiscTotal() > 0) {
            var17.setDiscTotal(var15.getDiscTotalAsText());
         }
      } else {
         this.addNewFrameToMap(var1, var2, var3, var4);
      }
   }

   private void addNewFrameToMap(List<TagField> var1, HashMap var2, AbstractID3v2Frame var3, AbstractID3v2Frame var4) {
      if (var1.size() == 0) {
         var1.add(var3);
         var1.add(var4);
         var2.put(var4.getId(), var1);
      } else {
         var1.add(var4);
      }
   }

   private String getTextValueForFrame(AbstractID3v2Frame var1) {
      return var1.getBody().getUserFriendlyValue();
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static long getV2TagSizeIfExists(File var0) throws IOException {
      ByteBuffer var4 = null;
      Throwable var3 = null;
      boolean var41 = false /* VF: Semaphore variable */;

      int var1;
      FileInputStream var2;
      label371: {
         label372: {
            try {
               var41 = true;
               var2 = new FileInputStream(var0);
               var41 = false;
            } finally {
               if (var41) {
                  var2 = null;
                  var48 = var4;
                  break label372;
               }
            }

            var48 = var3;

            Throwable var10000;
            label373: {
               try {
                  var51 = var2.getChannel();
               } catch (Throwable var46) {
                  var10000 = var46;
                  boolean var10001 = false;
                  break label373;
               }

               var48 = var51;

               try {
                  var4 = ByteBuffer.allocate(10);
               } catch (Throwable var45) {
                  var10000 = var45;
                  boolean var55 = false;
                  break label373;
               }

               var48 = var51;

               try {
                  var51.read(var4);
               } catch (Throwable var44) {
                  var10000 = var44;
                  boolean var56 = false;
                  break label373;
               }

               var48 = var51;

               try {
                  ((Buffer)var4).flip();
               } catch (Throwable var43) {
                  var10000 = var43;
                  boolean var57 = false;
                  break label373;
               }

               var48 = var51;

               label348:
               try {
                  var1 = var4.limit();
                  break label371;
               } catch (Throwable var42) {
                  var10000 = var42;
                  boolean var58 = false;
                  break label348;
               }
            }

            var3 = var10000;
         }

         if (var48 != null) {
            var48.close();
         }

         if (var2 != null) {
            var2.close();
         }

         throw var3;
      }

      if (var1 < 10) {
         if (var51 != null) {
            var51.close();
         }

         var2.close();
         return 0L;
      } else {
         if (var51 != null) {
            var51.close();
         }

         var2.close();
         byte[] var49 = new byte[3];
         var4.get(var49, 0, 3);
         if (!Arrays.equals(var49, TAG_ID)) {
            return 0L;
         } else {
            byte var50 = var4.get();
            if (var50 != 2 && var50 != 3 && var50 != 4) {
               return 0L;
            } else {
               var4.get();
               var4.get();
               return (long)(ID3SyncSafeInteger.bufferToValue(var4) + 10);
            }
         }
      }
   }

   private static boolean isID3V2Header(RandomAccessFile var0) throws IOException {
      long var1 = var0.getFilePointer();
      byte[] var3 = new byte[3];
      var0.read(var3);
      var0.seek(var1);
      return Arrays.equals(var3, TAG_ID);
   }

   public static boolean isId3Tag(RandomAccessFile var0) throws IOException {
      if (!isID3V2Header(var0)) {
         return false;
      } else {
         byte[] var1 = new byte[4];
         var0.seek(var0.getFilePointer() + 6L);
         var0.read(var1);
         var0.seek((long)(ID3SyncSafeInteger.bufferToValue(ByteBuffer.wrap(var1)) + 10));
         return true;
      }
   }

   private void replaceFile(File var1, File var2) throws IOException {
      String var4 = var1.getAbsoluteFile().getParentFile().getPath();
      StringBuilder var5 = new StringBuilder();
      var5.append(AudioFile.getBaseFilename(var1));
      var5.append(".old");
      File var6 = new File(var4, var5.toString());

      for (int var3 = 1; var6.exists(); var3++) {
         String var8 = var1.getAbsoluteFile().getParentFile().getPath();
         StringBuilder var7 = new StringBuilder();
         var7.append(AudioFile.getBaseFilename(var1));
         var7.append(".old");
         var7.append(var3);
         var6 = new File(var8, var7.toString());
      }

      if (var1.renameTo(var6)) {
         if (!var2.renameTo(var1)) {
            if (!var2.exists()) {
               logger.warning(ErrorMessage.GENERAL_WRITE_FAILED_NEW_FILE_DOESNT_EXIST.getMsg(var2.getAbsolutePath()));
            }

            if (!var6.renameTo(var1)) {
               logger.warning(ErrorMessage.GENERAL_WRITE_FAILED_TO_RENAME_ORIGINAL_BACKUP_TO_ORIGINAL.getMsg(var6.getAbsolutePath(), var1.getName()));
            }

            logger.warning(ErrorMessage.GENERAL_WRITE_FAILED_TO_RENAME_TO_ORIGINAL_FILE.getMsg(var1.getAbsolutePath(), var2.getName()));
            var2.delete();
            throw new UnableToRenameFileException(ErrorMessage.GENERAL_WRITE_FAILED_TO_RENAME_TO_ORIGINAL_FILE.getMsg(var1.getAbsolutePath(), var2.getName()));
         } else {
            if (!var6.delete()) {
               logger.warning(ErrorMessage.GENERAL_WRITE_WARNING_UNABLE_TO_DELETE_BACKUP_FILE.getMsg(var6.getAbsolutePath()));
            }
         }
      } else {
         logger.warning(ErrorMessage.GENERAL_WRITE_FAILED_TO_RENAME_ORIGINAL_FILE_TO_BACKUP.getMsg(var1.getAbsolutePath(), var6.getName()));
         var2.delete();
         throw new UnableToRenameFileException(
            ErrorMessage.GENERAL_WRITE_FAILED_TO_RENAME_ORIGINAL_FILE_TO_BACKUP.getMsg(var1.getAbsolutePath(), var6.getName())
         );
      }
   }

   private void writeFramesToBufferStream(Map var1, ByteArrayOutputStream var2) throws IOException {
      TreeSet var3 = new TreeSet(this.getPreferredFrameOrderComparator());
      var3.addAll(var1.keySet());
      Iterator var6 = var3.iterator();

      while (var6.hasNext()) {
         AbstractID3v2Frame var4 = (AbstractID3v2Frame)var1.get((String)var6.next());
         if (var4 instanceof AbstractID3v2Frame) {
            var4 = var4;
            var4.setLoggingFilename(this.getLoggingFilename());
            var4.write(var2);
         } else if (var4 instanceof AggregatedFrame) {
            for (var4 : ((AggregatedFrame)var4).getFrames()) {
               var4.setLoggingFilename(this.getLoggingFilename());
               var4.write(var2);
            }
         } else {
            for (var4 : (List)var4) {
               var4.setLoggingFilename(this.getLoggingFilename());
               var4.write(var2);
            }
         }
      }
   }

   @Override
   public void addField(FieldKey var1, String var2) throws KeyNotFoundException, FieldDataInvalidException {
      this.addField(this.createField(var1, var2));
   }

   @Override
   public void addField(TagField var1) throws FieldDataInvalidException {
      if (var1 != null) {
         boolean var2 = var1 instanceof AbstractID3v2Frame;
         if (!var2 && !(var1 instanceof AggregatedFrame)) {
            StringBuilder var6 = new StringBuilder();
            var6.append("Field ");
            var6.append(var1);
            var6.append(" is not of type AbstractID3v2Frame or AggregatedFrame");
            throw new FieldDataInvalidException(var6.toString());
         } else {
            if (var2) {
               AbstractID3v2Frame var3 = (AbstractID3v2Frame)var1;
               Object var4 = this.frameMap.get(var1.getId());
               if (var4 == null) {
                  this.frameMap.put(var1.getId(), var1);
               } else if (var4 instanceof List) {
                  this.addNewFrameOrAddField((List<TagField>)var4, this.frameMap, null, var3);
               } else {
                  AbstractID3v2Frame var5 = (AbstractID3v2Frame)var4;
                  this.addNewFrameOrAddField(new ArrayList<>(), this.frameMap, var5, var3);
               }
            } else {
               this.frameMap.put(var1.getId(), var1);
            }
         }
      }
   }

   @Override
   public void addField(Artwork var1) throws FieldDataInvalidException {
      this.addField(this.createField(var1));
   }

   protected abstract void addFrame(AbstractID3v2Frame var1);

   public void adjustPadding(File param1, int param2, long param3) throws FileNotFoundException, IOException {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/jaudiotagger/tag/id3/AbstractID3v2Tag.logger Ljava/util/logging/Logger;
      // 003: ldc_w "Need to move audio file to accommodate tag"
      // 006: invokevirtual java/util/logging/Logger.finer (Ljava/lang/String;)V
      // 009: iload 2
      // 00a: newarray 8
      // 00c: invokestatic java/nio/ByteBuffer.wrap ([B)Ljava/nio/ByteBuffer;
      // 00f: astore 21
      // 011: aload 1
      // 012: invokestatic org/jaudiotagger/audio/generic/Utils.getBaseFilenameForTempFile (Ljava/io/File;)Ljava/lang/String;
      // 015: ldc_w ".new"
      // 018: aload 1
      // 019: invokevirtual java/io/File.getParentFile ()Ljava/io/File;
      // 01c: invokestatic java/io/File.createTempFile (Ljava/lang/String;Ljava/lang/String;Ljava/io/File;)Ljava/io/File;
      // 01f: astore 15
      // 021: aload 15
      // 023: astore 17
      // 025: getstatic org/jaudiotagger/tag/id3/AbstractID3v2Tag.logger Ljava/util/logging/Logger;
      // 028: astore 18
      // 02a: new java/lang/StringBuilder
      // 02d: astore 16
      // 02f: aload 16
      // 031: invokespecial java/lang/StringBuilder.<init> ()V
      // 034: aload 16
      // 036: ldc_w "Created temp file:"
      // 039: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 03c: pop
      // 03d: aload 16
      // 03f: aload 17
      // 041: invokevirtual java/io/File.getName ()Ljava/lang/String;
      // 044: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 047: pop
      // 048: aload 16
      // 04a: ldc_w " for "
      // 04d: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 050: pop
      // 051: aload 16
      // 053: aload 1
      // 054: invokevirtual java/io/File.getName ()Ljava/lang/String;
      // 057: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 05a: pop
      // 05b: aload 18
      // 05d: aload 16
      // 05f: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 062: invokevirtual java/util/logging/Logger.finest (Ljava/lang/String;)V
      // 065: new java/io/FileOutputStream
      // 068: astore 16
      // 06a: aload 16
      // 06c: aload 17
      // 06e: invokespecial java/io/FileOutputStream.<init> (Ljava/io/File;)V
      // 071: aload 16
      // 073: invokevirtual java/io/FileOutputStream.getChannel ()Ljava/nio/channels/FileChannel;
      // 076: astore 20
      // 078: aconst_null
      // 079: astore 19
      // 07b: aconst_null
      // 07c: astore 18
      // 07e: new java/io/FileInputStream
      // 081: astore 16
      // 083: aload 16
      // 085: aload 1
      // 086: invokespecial java/io/FileInputStream.<init> (Ljava/io/File;)V
      // 089: aload 16
      // 08b: invokevirtual java/io/FileInputStream.getChannel ()Ljava/nio/channels/FileChannel;
      // 08e: astore 16
      // 090: aload 20
      // 092: aload 21
      // 094: invokevirtual java/nio/channels/FileChannel.write (Ljava/nio/ByteBuffer;)I
      // 097: i2l
      // 098: lstore 7
      // 09a: getstatic org/jaudiotagger/tag/id3/AbstractID3v2Tag.logger Ljava/util/logging/Logger;
      // 09d: astore 19
      // 09f: new java/lang/StringBuilder
      // 0a2: astore 18
      // 0a4: aload 18
      // 0a6: invokespecial java/lang/StringBuilder.<init> ()V
      // 0a9: aload 18
      // 0ab: ldc_w "Copying:"
      // 0ae: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 0b1: pop
      // 0b2: aload 18
      // 0b4: aload 1
      // 0b5: invokevirtual java/io/File.length ()J
      // 0b8: lload 3
      // 0b9: lsub
      // 0ba: invokevirtual java/lang/StringBuilder.append (J)Ljava/lang/StringBuilder;
      // 0bd: pop
      // 0be: aload 18
      // 0c0: ldc_w "bytes"
      // 0c3: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 0c6: pop
      // 0c7: aload 19
      // 0c9: aload 18
      // 0cb: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 0ce: invokevirtual java/util/logging/Logger.finer (Ljava/lang/String;)V
      // 0d1: aload 1
      // 0d2: invokevirtual java/io/File.length ()J
      // 0d5: lstore 5
      // 0d7: lload 5
      // 0d9: lload 3
      // 0da: lsub
      // 0db: lstore 9
      // 0dd: lload 9
      // 0df: ldc2_w 10000000
      // 0e2: lcmp
      // 0e3: ifgt 16a
      // 0e6: aload 16
      // 0e8: lload 3
      // 0e9: invokevirtual java/nio/channels/FileChannel.position (J)Ljava/nio/channels/FileChannel;
      // 0ec: pop
      // 0ed: iload 2
      // 0ee: i2l
      // 0ef: lstore 3
      // 0f0: aload 20
      // 0f2: aload 16
      // 0f4: lload 3
      // 0f5: lload 9
      // 0f7: invokevirtual java/nio/channels/FileChannel.transferFrom (Ljava/nio/channels/ReadableByteChannel;JJ)J
      // 0fa: lstore 3
      // 0fb: getstatic org/jaudiotagger/tag/id3/AbstractID3v2Tag.logger Ljava/util/logging/Logger;
      // 0fe: astore 18
      // 100: new java/lang/StringBuilder
      // 103: astore 17
      // 105: aload 17
      // 107: invokespecial java/lang/StringBuilder.<init> ()V
      // 10a: aload 17
      // 10c: ldc_w "Written padding:"
      // 10f: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 112: pop
      // 113: aload 17
      // 115: lload 7
      // 117: invokevirtual java/lang/StringBuilder.append (J)Ljava/lang/StringBuilder;
      // 11a: pop
      // 11b: aload 17
      // 11d: ldc_w " Data:"
      // 120: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 123: pop
      // 124: aload 17
      // 126: lload 3
      // 127: invokevirtual java/lang/StringBuilder.append (J)Ljava/lang/StringBuilder;
      // 12a: pop
      // 12b: aload 18
      // 12d: aload 17
      // 12f: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 132: invokevirtual java/util/logging/Logger.finer (Ljava/lang/String;)V
      // 135: lload 3
      // 136: lload 9
      // 138: lcmp
      // 139: ifne 13f
      // 13c: goto 204
      // 13f: new java/lang/RuntimeException
      // 142: astore 1
      // 143: aload 1
      // 144: getstatic org/jaudiotagger/logging/ErrorMessage.MP3_UNABLE_TO_ADJUST_PADDING Lorg/jaudiotagger/logging/ErrorMessage;
      // 147: bipush 2
      // 148: anewarray 375
      // 14b: dup
      // 14c: bipush 0
      // 14d: lload 9
      // 14f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 152: aastore
      // 153: dup
      // 154: bipush 1
      // 155: lload 3
      // 156: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 159: aastore
      // 15a: invokevirtual org/jaudiotagger/logging/ErrorMessage.getMsg ([Ljava/lang/Object;)Ljava/lang/String;
      // 15d: invokespecial java/lang/RuntimeException.<init> (Ljava/lang/String;)V
      // 160: aload 1
      // 161: athrow
      // 162: astore 1
      // 163: goto 2d1
      // 166: astore 1
      // 167: goto 2e7
      // 16a: lload 9
      // 16c: ldc2_w 10000000
      // 16f: ldiv
      // 170: lstore 11
      // 172: lconst_0
      // 173: lstore 5
      // 175: bipush 0
      // 176: istore 2
      // 177: iload 2
      // 178: i2l
      // 179: lstore 13
      // 17b: lload 13
      // 17d: lload 11
      // 17f: lcmp
      // 180: ifge 1a4
      // 183: aload 16
      // 185: lload 3
      // 186: lload 13
      // 188: ldc2_w 10000000
      // 18b: lmul
      // 18c: ladd
      // 18d: ldc2_w 10000000
      // 190: aload 20
      // 192: invokevirtual java/nio/channels/FileChannel.transferTo (JJLjava/nio/channels/WritableByteChannel;)J
      // 195: lstore 13
      // 197: lload 5
      // 199: lload 13
      // 19b: ladd
      // 19c: lstore 5
      // 19e: iinc 2 1
      // 1a1: goto 177
      // 1a4: lload 11
      // 1a6: invokestatic java/lang/Long.signum (J)I
      // 1a9: pop
      // 1aa: lload 5
      // 1ac: aload 16
      // 1ae: lload 3
      // 1af: lload 11
      // 1b1: ldc2_w 10000000
      // 1b4: lmul
      // 1b5: ladd
      // 1b6: lload 9
      // 1b8: ldc2_w 10000000
      // 1bb: lrem
      // 1bc: aload 20
      // 1be: invokevirtual java/nio/channels/FileChannel.transferTo (JJLjava/nio/channels/WritableByteChannel;)J
      // 1c1: ladd
      // 1c2: lstore 3
      // 1c3: getstatic org/jaudiotagger/tag/id3/AbstractID3v2Tag.logger Ljava/util/logging/Logger;
      // 1c6: astore 19
      // 1c8: new java/lang/StringBuilder
      // 1cb: astore 18
      // 1cd: aload 18
      // 1cf: invokespecial java/lang/StringBuilder.<init> ()V
      // 1d2: aload 18
      // 1d4: ldc_w "Written padding:"
      // 1d7: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 1da: pop
      // 1db: aload 18
      // 1dd: lload 7
      // 1df: invokevirtual java/lang/StringBuilder.append (J)Ljava/lang/StringBuilder;
      // 1e2: pop
      // 1e3: aload 18
      // 1e5: ldc_w " Data:"
      // 1e8: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 1eb: pop
      // 1ec: aload 18
      // 1ee: lload 3
      // 1ef: invokevirtual java/lang/StringBuilder.append (J)Ljava/lang/StringBuilder;
      // 1f2: pop
      // 1f3: aload 19
      // 1f5: aload 18
      // 1f7: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 1fa: invokevirtual java/util/logging/Logger.finer (Ljava/lang/String;)V
      // 1fd: lload 3
      // 1fe: lload 9
      // 200: lcmp
      // 201: ifne 2a2
      // 204: aload 1
      // 205: invokevirtual java/io/File.lastModified ()J
      // 208: lstore 3
      // 209: aload 16
      // 20b: ifnull 21b
      // 20e: aload 16
      // 210: invokevirtual java/nio/channels/FileChannel.isOpen ()Z
      // 213: ifeq 21b
      // 216: aload 16
      // 218: invokevirtual java/nio/channels/FileChannel.close ()V
      // 21b: aload 20
      // 21d: ifnull 22d
      // 220: aload 20
      // 222: invokevirtual java/nio/channels/FileChannel.isOpen ()Z
      // 225: ifeq 22d
      // 228: aload 20
      // 22a: invokevirtual java/nio/channels/FileChannel.close ()V
      // 22d: aload 15
      // 22f: astore 17
      // 231: aload 0
      // 232: aload 1
      // 233: aload 17
      // 235: invokespecial org/jaudiotagger/tag/id3/AbstractID3v2Tag.replaceFile (Ljava/io/File;Ljava/io/File;)V
      // 238: aload 17
      // 23a: lload 3
      // 23b: invokevirtual java/io/File.setLastModified (J)Z
      // 23e: pop
      // 23f: aload 16
      // 241: ifnull 259
      // 244: aload 16
      // 246: invokevirtual java/nio/channels/FileChannel.isOpen ()Z
      // 249: ifeq 259
      // 24c: aload 16
      // 24e: invokevirtual java/nio/channels/FileChannel.close ()V
      // 251: goto 259
      // 254: astore 17
      // 256: goto 26e
      // 259: aload 20
      // 25b: ifnull 2a1
      // 25e: aload 20
      // 260: invokevirtual java/nio/channels/FileChannel.isOpen ()Z
      // 263: ifeq 2a1
      // 266: aload 20
      // 268: invokevirtual java/nio/channels/FileChannel.close ()V
      // 26b: goto 2a1
      // 26e: getstatic org/jaudiotagger/tag/id3/AbstractID3v2Tag.logger Ljava/util/logging/Logger;
      // 271: astore 15
      // 273: getstatic java/util/logging/Level.WARNING Ljava/util/logging/Level;
      // 276: astore 1
      // 277: new java/lang/StringBuilder
      // 27a: dup
      // 27b: invokespecial java/lang/StringBuilder.<init> ()V
      // 27e: astore 16
      // 280: aload 16
      // 282: ldc_w "Problem closing channels and locks:"
      // 285: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 288: pop
      // 289: aload 16
      // 28b: aload 17
      // 28d: invokevirtual java/lang/Exception.getMessage ()Ljava/lang/String;
      // 290: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 293: pop
      // 294: aload 15
      // 296: aload 1
      // 297: aload 16
      // 299: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 29c: aload 17
      // 29e: invokevirtual java/util/logging/Logger.log (Ljava/util/logging/Level;Ljava/lang/String;Ljava/lang/Throwable;)V
      // 2a1: return
      // 2a2: new java/lang/RuntimeException
      // 2a5: astore 1
      // 2a6: aload 1
      // 2a7: getstatic org/jaudiotagger/logging/ErrorMessage.MP3_UNABLE_TO_ADJUST_PADDING Lorg/jaudiotagger/logging/ErrorMessage;
      // 2aa: bipush 2
      // 2ab: anewarray 375
      // 2ae: dup
      // 2af: bipush 0
      // 2b0: lload 9
      // 2b2: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 2b5: aastore
      // 2b6: dup
      // 2b7: bipush 1
      // 2b8: lload 3
      // 2b9: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 2bc: aastore
      // 2bd: invokevirtual org/jaudiotagger/logging/ErrorMessage.getMsg ([Ljava/lang/Object;)Ljava/lang/String;
      // 2c0: invokespecial java/lang/RuntimeException.<init> (Ljava/lang/String;)V
      // 2c3: aload 1
      // 2c4: athrow
      // 2c5: astore 1
      // 2c6: goto 2dd
      // 2c9: aload 15
      // 2cb: astore 1
      // 2cc: astore 1
      // 2cd: goto 2e7
      // 2d0: astore 1
      // 2d1: goto 2dd
      // 2d4: astore 1
      // 2d5: aload 15
      // 2d7: astore 17
      // 2d9: goto 2e7
      // 2dc: astore 1
      // 2dd: aload 1
      // 2de: astore 15
      // 2e0: aload 16
      // 2e2: astore 1
      // 2e3: goto 313
      // 2e6: astore 1
      // 2e7: aload 15
      // 2e9: astore 17
      // 2eb: aload 16
      // 2ed: astore 17
      // 2ef: aload 1
      // 2f0: astore 16
      // 2f2: aload 17
      // 2f4: astore 1
      // 2f5: goto 305
      // 2f8: astore 15
      // 2fa: aload 18
      // 2fc: astore 1
      // 2fd: goto 313
      // 300: astore 16
      // 302: aload 19
      // 304: astore 1
      // 305: aload 15
      // 307: invokevirtual java/io/File.delete ()Z
      // 30a: pop
      // 30b: aload 16
      // 30d: athrow
      // 30e: astore 15
      // 310: goto 2fd
      // 313: aload 1
      // 314: ifnull 32a
      // 317: aload 1
      // 318: invokevirtual java/nio/channels/FileChannel.isOpen ()Z
      // 31b: ifeq 32a
      // 31e: aload 1
      // 31f: invokevirtual java/nio/channels/FileChannel.close ()V
      // 322: goto 32a
      // 325: astore 18
      // 327: goto 33f
      // 32a: aload 20
      // 32c: ifnull 372
      // 32f: aload 20
      // 331: invokevirtual java/nio/channels/FileChannel.isOpen ()Z
      // 334: ifeq 372
      // 337: aload 20
      // 339: invokevirtual java/nio/channels/FileChannel.close ()V
      // 33c: goto 372
      // 33f: getstatic org/jaudiotagger/tag/id3/AbstractID3v2Tag.logger Ljava/util/logging/Logger;
      // 342: astore 1
      // 343: getstatic java/util/logging/Level.WARNING Ljava/util/logging/Level;
      // 346: astore 17
      // 348: new java/lang/StringBuilder
      // 34b: dup
      // 34c: invokespecial java/lang/StringBuilder.<init> ()V
      // 34f: astore 16
      // 351: aload 16
      // 353: ldc_w "Problem closing channels and locks:"
      // 356: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 359: pop
      // 35a: aload 16
      // 35c: aload 18
      // 35e: invokevirtual java/lang/Exception.getMessage ()Ljava/lang/String;
      // 361: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 364: pop
      // 365: aload 1
      // 366: aload 17
      // 368: aload 16
      // 36a: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 36d: aload 18
      // 36f: invokevirtual java/util/logging/Logger.log (Ljava/util/logging/Level;Ljava/lang/String;Ljava/lang/Throwable;)V
      // 372: aload 15
      // 374: athrow
      // 375: astore 15
      // 377: getstatic org/jaudiotagger/tag/id3/AbstractID3v2Tag.logger Ljava/util/logging/Logger;
      // 37a: getstatic java/util/logging/Level.SEVERE Ljava/util/logging/Level;
      // 37d: aload 15
      // 37f: invokevirtual java/io/FileNotFoundException.getMessage ()Ljava/lang/String;
      // 382: aload 15
      // 384: invokevirtual java/util/logging/Logger.log (Ljava/util/logging/Level;Ljava/lang/String;Ljava/lang/Throwable;)V
      // 387: getstatic org/jaudiotagger/tag/id3/AbstractID3v2Tag.logger Ljava/util/logging/Logger;
      // 38a: getstatic org/jaudiotagger/logging/ErrorMessage.GENERAL_WRITE_FAILED_TO_MODIFY_TEMPORARY_FILE_IN_FOLDER Lorg/jaudiotagger/logging/ErrorMessage;
      // 38d: bipush 2
      // 38e: anewarray 375
      // 391: dup
      // 392: bipush 0
      // 393: aload 1
      // 394: invokevirtual java/io/File.getName ()Ljava/lang/String;
      // 397: aastore
      // 398: dup
      // 399: bipush 1
      // 39a: aload 1
      // 39b: invokevirtual java/io/File.getParentFile ()Ljava/io/File;
      // 39e: invokevirtual java/io/File.getPath ()Ljava/lang/String;
      // 3a1: aastore
      // 3a2: invokevirtual org/jaudiotagger/logging/ErrorMessage.getMsg ([Ljava/lang/Object;)Ljava/lang/String;
      // 3a5: invokevirtual java/util/logging/Logger.severe (Ljava/lang/String;)V
      // 3a8: new org/jaudiotagger/audio/exceptions/UnableToModifyFileException
      // 3ab: dup
      // 3ac: getstatic org/jaudiotagger/logging/ErrorMessage.GENERAL_WRITE_FAILED_TO_MODIFY_TEMPORARY_FILE_IN_FOLDER Lorg/jaudiotagger/logging/ErrorMessage;
      // 3af: bipush 2
      // 3b0: anewarray 375
      // 3b3: dup
      // 3b4: bipush 0
      // 3b5: aload 1
      // 3b6: invokevirtual java/io/File.getName ()Ljava/lang/String;
      // 3b9: aastore
      // 3ba: dup
      // 3bb: bipush 1
      // 3bc: aload 1
      // 3bd: invokevirtual java/io/File.getParentFile ()Ljava/io/File;
      // 3c0: invokevirtual java/io/File.getPath ()Ljava/lang/String;
      // 3c3: aastore
      // 3c4: invokevirtual org/jaudiotagger/logging/ErrorMessage.getMsg ([Ljava/lang/Object;)Ljava/lang/String;
      // 3c7: invokespecial org/jaudiotagger/audio/exceptions/UnableToModifyFileException.<init> (Ljava/lang/String;)V
      // 3ca: athrow
      // 3cb: astore 15
      // 3cd: getstatic org/jaudiotagger/tag/id3/AbstractID3v2Tag.logger Ljava/util/logging/Logger;
      // 3d0: getstatic java/util/logging/Level.SEVERE Ljava/util/logging/Level;
      // 3d3: aload 15
      // 3d5: invokevirtual java/io/IOException.getMessage ()Ljava/lang/String;
      // 3d8: aload 15
      // 3da: invokevirtual java/util/logging/Logger.log (Ljava/util/logging/Level;Ljava/lang/String;Ljava/lang/Throwable;)V
      // 3dd: aload 15
      // 3df: invokevirtual java/io/IOException.getMessage ()Ljava/lang/String;
      // 3e2: getstatic org/jaudiotagger/logging/FileSystemMessage.ACCESS_IS_DENIED Lorg/jaudiotagger/logging/FileSystemMessage;
      // 3e5: invokevirtual org/jaudiotagger/logging/FileSystemMessage.getMsg ()Ljava/lang/String;
      // 3e8: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 3eb: ifeq 432
      // 3ee: getstatic org/jaudiotagger/tag/id3/AbstractID3v2Tag.logger Ljava/util/logging/Logger;
      // 3f1: getstatic org/jaudiotagger/logging/ErrorMessage.GENERAL_WRITE_FAILED_TO_CREATE_TEMPORARY_FILE_IN_FOLDER Lorg/jaudiotagger/logging/ErrorMessage;
      // 3f4: bipush 2
      // 3f5: anewarray 375
      // 3f8: dup
      // 3f9: bipush 0
      // 3fa: aload 1
      // 3fb: invokevirtual java/io/File.getName ()Ljava/lang/String;
      // 3fe: aastore
      // 3ff: dup
      // 400: bipush 1
      // 401: aload 1
      // 402: invokevirtual java/io/File.getParentFile ()Ljava/io/File;
      // 405: invokevirtual java/io/File.getPath ()Ljava/lang/String;
      // 408: aastore
      // 409: invokevirtual org/jaudiotagger/logging/ErrorMessage.getMsg ([Ljava/lang/Object;)Ljava/lang/String;
      // 40c: invokevirtual java/util/logging/Logger.severe (Ljava/lang/String;)V
      // 40f: new org/jaudiotagger/audio/exceptions/UnableToCreateFileException
      // 412: dup
      // 413: getstatic org/jaudiotagger/logging/ErrorMessage.GENERAL_WRITE_FAILED_TO_CREATE_TEMPORARY_FILE_IN_FOLDER Lorg/jaudiotagger/logging/ErrorMessage;
      // 416: bipush 2
      // 417: anewarray 375
      // 41a: dup
      // 41b: bipush 0
      // 41c: aload 1
      // 41d: invokevirtual java/io/File.getName ()Ljava/lang/String;
      // 420: aastore
      // 421: dup
      // 422: bipush 1
      // 423: aload 1
      // 424: invokevirtual java/io/File.getParentFile ()Ljava/io/File;
      // 427: invokevirtual java/io/File.getPath ()Ljava/lang/String;
      // 42a: aastore
      // 42b: invokevirtual org/jaudiotagger/logging/ErrorMessage.getMsg ([Ljava/lang/Object;)Ljava/lang/String;
      // 42e: invokespecial org/jaudiotagger/audio/exceptions/UnableToCreateFileException.<init> (Ljava/lang/String;)V
      // 431: athrow
      // 432: getstatic org/jaudiotagger/tag/id3/AbstractID3v2Tag.logger Ljava/util/logging/Logger;
      // 435: getstatic org/jaudiotagger/logging/ErrorMessage.GENERAL_WRITE_FAILED_TO_CREATE_TEMPORARY_FILE_IN_FOLDER Lorg/jaudiotagger/logging/ErrorMessage;
      // 438: bipush 2
      // 439: anewarray 375
      // 43c: dup
      // 43d: bipush 0
      // 43e: aload 1
      // 43f: invokevirtual java/io/File.getName ()Ljava/lang/String;
      // 442: aastore
      // 443: dup
      // 444: bipush 1
      // 445: aload 1
      // 446: invokevirtual java/io/File.getParentFile ()Ljava/io/File;
      // 449: invokevirtual java/io/File.getPath ()Ljava/lang/String;
      // 44c: aastore
      // 44d: invokevirtual org/jaudiotagger/logging/ErrorMessage.getMsg ([Ljava/lang/Object;)Ljava/lang/String;
      // 450: invokevirtual java/util/logging/Logger.severe (Ljava/lang/String;)V
      // 453: new org/jaudiotagger/audio/exceptions/UnableToCreateFileException
      // 456: dup
      // 457: getstatic org/jaudiotagger/logging/ErrorMessage.GENERAL_WRITE_FAILED_TO_CREATE_TEMPORARY_FILE_IN_FOLDER Lorg/jaudiotagger/logging/ErrorMessage;
      // 45a: bipush 2
      // 45b: anewarray 375
      // 45e: dup
      // 45f: bipush 0
      // 460: aload 1
      // 461: invokevirtual java/io/File.getName ()Ljava/lang/String;
      // 464: aastore
      // 465: dup
      // 466: bipush 1
      // 467: aload 1
      // 468: invokevirtual java/io/File.getParentFile ()Ljava/io/File;
      // 46b: invokevirtual java/io/File.getPath ()Ljava/lang/String;
      // 46e: aastore
      // 46f: invokevirtual org/jaudiotagger/logging/ErrorMessage.getMsg ([Ljava/lang/Object;)Ljava/lang/String;
      // 472: invokespecial org/jaudiotagger/audio/exceptions/UnableToCreateFileException.<init> (Ljava/lang/String;)V
      // 475: athrow
   }

   protected int calculateTagSize(int var1, int var2) {
      return var1 <= var2 ? var2 : var1 + 100;
   }

   protected void copyFrameIntoMap(String var1, AbstractID3v2Frame var2) {
      if (this.frameMap.containsKey(var2.getIdentifier())) {
         Object var4 = this.frameMap.get(var2.getIdentifier());
         if (var4 instanceof AbstractID3v2Frame) {
            ArrayList var3 = new ArrayList();
            var3.add((AbstractID3v2Frame)var4);
            var3.add(var2);
            this.frameMap.put(var2.getIdentifier(), var3);
         } else {
            ((List)var4).add(var2);
         }
      } else {
         this.frameMap.put(var2.getIdentifier(), var2);
      }
   }

   protected void copyFrames(AbstractID3v2Tag var1) {
      this.frameMap = new LinkedHashMap<>();
      this.encryptedFrameMap = new LinkedHashMap<>();

      for (String var3 : var1.frameMap.keySet()) {
         var3 = (String)var1.frameMap.get(var3);
         if (var3 instanceof AbstractID3v2Frame) {
            this.addFrame((AbstractID3v2Frame)var3);
         } else if (var3 instanceof TyerTdatAggregatedFrame) {
            Iterator var6 = ((TyerTdatAggregatedFrame)var3).getFrames().iterator();

            while (var6.hasNext()) {
               this.addFrame((AbstractID3v2Frame)var6.next());
            }
         } else if (var3 instanceof ArrayList) {
            Iterator var5 = ((ArrayList)var3).iterator();

            while (var5.hasNext()) {
               this.addFrame((AbstractID3v2Frame)var5.next());
            }
         }
      }
   }

   protected void copyPrimitives(AbstractID3v2Tag var1) {
      logger.config("Copying Primitives");
      this.duplicateFrameId = var1.duplicateFrameId;
      this.duplicateBytes = var1.duplicateBytes;
      this.emptyFrameBytes = var1.emptyFrameBytes;
      this.fileReadSize = var1.fileReadSize;
      this.invalidFrames = var1.invalidFrames;
   }

   @Override
   public TagField createCompilationField(boolean var1) throws KeyNotFoundException, FieldDataInvalidException {
      return var1 ? this.createField(FieldKey.IS_COMPILATION, "1") : this.createField(FieldKey.IS_COMPILATION, "0");
   }

   @Override
   public TagField createField(FieldKey var1, String var2) throws KeyNotFoundException, FieldDataInvalidException {
      if (var1 != null) {
         AbstractID3v2Tag.FrameAndSubId var3 = this.getFrameAndSubIdFromGenericKey(var1);
         if (var1 == FieldKey.TRACK) {
            AbstractID3v2Frame var7 = this.createFrame(var3.getFrameId());
            ((FrameBodyTRCK)var7.getBody()).setTrackNo(var2);
            return var7;
         } else if (var1 == FieldKey.TRACK_TOTAL) {
            AbstractID3v2Frame var6 = this.createFrame(var3.getFrameId());
            ((FrameBodyTRCK)var6.getBody()).setTrackTotal(var2);
            return var6;
         } else if (var1 == FieldKey.DISC_NO) {
            AbstractID3v2Frame var5 = this.createFrame(var3.getFrameId());
            ((FrameBodyTPOS)var5.getBody()).setDiscNo(var2);
            return var5;
         } else if (var1 == FieldKey.DISC_TOTAL) {
            AbstractID3v2Frame var4 = this.createFrame(var3.getFrameId());
            ((FrameBodyTPOS)var4.getBody()).setDiscTotal(var2);
            return var4;
         } else {
            return this.doCreateTagField(var3, var2);
         }
      } else {
         throw new KeyNotFoundException();
      }
   }

   public abstract AbstractID3v2Frame createFrame(String var1);

   public TagField createLinkedArtworkField(String var1) {
      AbstractID3v2Frame var2 = this.createFrame(this.getFrameAndSubIdFromGenericKey(FieldKey.COVER_ART).getFrameId());
      if (var2.getBody() instanceof FrameBodyAPIC) {
         FrameBodyAPIC var3 = (FrameBodyAPIC)var2.getBody();
         var3.setObjectValue("PictureData", Utils.getDefaultBytes(var1, "ISO-8859-1"));
         var3.setObjectValue("PictureType", PictureTypes.DEFAULT_ID);
         var3.setObjectValue("MIMEType", "-->");
         var3.setObjectValue("Description", "");
      } else if (var2.getBody() instanceof FrameBodyPIC) {
         FrameBodyPIC var4 = (FrameBodyPIC)var2.getBody();
         var4.setObjectValue("PictureData", Utils.getDefaultBytes(var1, "ISO-8859-1"));
         var4.setObjectValue("PictureType", PictureTypes.DEFAULT_ID);
         var4.setObjectValue("ImageType", "-->");
         var4.setObjectValue("Description", "");
      }

      return var2;
   }

   public void createStructure() {
      this.createStructureHeader();
      this.createStructureBody();
   }

   public void createStructureBody() {
      MP3File.getStructureFormatter().openHeadingElement("body", "");

      for (Object var2 : this.frameMap.values()) {
         if (var2 instanceof AbstractID3v2Frame) {
            ((AbstractID3v2Frame)var2).createStructure();
         } else {
            var2 = ((ArrayList)var2).listIterator();

            while (var2.hasNext()) {
               ((AbstractID3v2Frame)var2.next()).createStructure();
            }
         }
      }

      MP3File.getStructureFormatter().closeHeadingElement("body");
   }

   public void createStructureHeader() {
      MP3File.getStructureFormatter().addElement("duplicateBytes", this.duplicateBytes);
      MP3File.getStructureFormatter().addElement("duplicateFrameId", this.duplicateFrameId);
      MP3File.getStructureFormatter().addElement("emptyFrameBytes", this.emptyFrameBytes);
      MP3File.getStructureFormatter().addElement("fileReadSize", this.fileReadSize);
      MP3File.getStructureFormatter().addElement("invalidFrames", this.invalidFrames);
   }

   @Override
   public void delete(RandomAccessFile var1) throws IOException {
      byte[] var4 = new byte[3];
      FileChannel var3 = var1.getChannel();
      var3.position();
      ByteBuffer var2 = ByteBuffer.allocate(10);
      var3.read(var2, 0L);
      ((Buffer)var2).flip();
      if (this.seek(var2)) {
         var1.seek(0L);
         var1.write(var4);
      }
   }

   @Override
   public void deleteArtworkField() throws KeyNotFoundException {
      this.deleteField(FieldKey.COVER_ART);
   }

   @Override
   public void deleteField(FieldKey var1) throws KeyNotFoundException {
      AbstractID3v2Tag.FrameAndSubId var2 = this.getFrameAndSubIdFromGenericKey(var1);
      if (var1 != null) {
         if (var1 == FieldKey.TRACK) {
            if (this.getFirst(FieldKey.TRACK_TOTAL).length() == 0) {
               this.doDeleteTagField(var2);
            } else {
               ((FrameBodyTRCK)((AbstractID3v2Frame)this.getFrame(var2.getFrameId())).getBody()).setTrackNo(0);
            }
         } else if (var1 == FieldKey.TRACK_TOTAL) {
            if (this.getFirst(FieldKey.TRACK).length() == 0) {
               this.doDeleteTagField(var2);
            } else {
               ((FrameBodyTRCK)((AbstractID3v2Frame)this.getFrame(var2.getFrameId())).getBody()).setTrackTotal(0);
            }
         } else if (var1 == FieldKey.DISC_NO) {
            if (this.getFirst(FieldKey.DISC_TOTAL).length() == 0) {
               this.doDeleteTagField(var2);
            } else {
               ((FrameBodyTPOS)((AbstractID3v2Frame)this.getFrame(var2.getFrameId())).getBody()).setDiscNo(0);
            }
         } else if (var1 == FieldKey.DISC_TOTAL) {
            if (this.getFirst(FieldKey.DISC_NO).length() == 0) {
               this.doDeleteTagField(var2);
            } else {
               ((FrameBodyTPOS)((AbstractID3v2Frame)this.getFrame(var2.getFrameId())).getBody()).setDiscTotal(0);
            }
         } else {
            this.doDeleteTagField(var2);
         }
      } else {
         throw new KeyNotFoundException();
      }
   }

   protected TagField doCreateTagField(AbstractID3v2Tag.FrameAndSubId var1, String var2) throws KeyNotFoundException, FieldDataInvalidException {
      AbstractID3v2Frame var3 = this.createFrame(var1.getFrameId());
      if (var3.getBody() instanceof FrameBodyUFID) {
         ((FrameBodyUFID)var3.getBody()).setOwner(var1.getSubId());

         try {
            ((FrameBodyUFID)var3.getBody()).setUniqueIdentifier(var2.getBytes("ISO-8859-1"));
         } catch (UnsupportedEncodingException var5) {
            throw new RuntimeException("When encoding UFID charset ISO-8859-1 was deemed unsupported");
         }
      } else if (var3.getBody() instanceof FrameBodyTXXX) {
         ((FrameBodyTXXX)var3.getBody()).setDescription(var1.getSubId());
         ((FrameBodyTXXX)var3.getBody()).setText(var2);
      } else if (var3.getBody() instanceof FrameBodyWXXX) {
         ((FrameBodyWXXX)var3.getBody()).setDescription(var1.getSubId());
         ((FrameBodyWXXX)var3.getBody()).setUrlLink(var2);
      } else if (var3.getBody() instanceof FrameBodyCOMM) {
         if (var1.getSubId() != null) {
            ((FrameBodyCOMM)var3.getBody()).setDescription(var1.getSubId());
            if (((FrameBodyCOMM)var3.getBody()).isMediaMonkeyFrame()) {
               ((FrameBodyCOMM)var3.getBody()).setLanguage("XXX");
            }
         }

         ((FrameBodyCOMM)var3.getBody()).setText(var2);
      } else if (var3.getBody() instanceof FrameBodyUSLT) {
         ((FrameBodyUSLT)var3.getBody()).setDescription("");
         ((FrameBodyUSLT)var3.getBody()).setLyric(var2);
      } else if (var3.getBody() instanceof FrameBodyWOAR) {
         ((FrameBodyWOAR)var3.getBody()).setUrlLink(var2);
      } else if (var3.getBody() instanceof AbstractFrameBodyTextInfo) {
         ((AbstractFrameBodyTextInfo)var3.getBody()).setText(var2);
      } else if (var3.getBody() instanceof FrameBodyPOPM) {
         ((FrameBodyPOPM)var3.getBody()).parseString(var2);
      } else if (var3.getBody() instanceof FrameBodyIPLS) {
         PairedTextEncodedStringNullTerminated.ValuePairs var4 = new PairedTextEncodedStringNullTerminated.ValuePairs();
         var4.add(var1.getSubId(), var2);
         var3.getBody().setObjectValue("Text", var4);
      } else {
         if (!(var3.getBody() instanceof FrameBodyTIPL)) {
            if (!(var3.getBody() instanceof FrameBodyAPIC) && !(var3.getBody() instanceof FrameBodyPIC)) {
               StringBuilder var6 = new StringBuilder();
               var6.append("Field with key of:");
               var6.append(var1.getFrameId());
               var6.append(":does not accept cannot parse data:");
               var6.append(var2);
               throw new FieldDataInvalidException(var6.toString());
            }

            throw new UnsupportedOperationException(ErrorMessage.ARTWORK_CANNOT_BE_CREATED_WITH_THIS_METHOD.getMsg());
         }

         PairedTextEncodedStringNullTerminated.ValuePairs var7 = new PairedTextEncodedStringNullTerminated.ValuePairs();
         var7.add(var1.getSubId(), var2);
         var3.getBody().setObjectValue("Text", var7);
      }

      return var3;
   }

   protected void doDeleteTagField(AbstractID3v2Tag.FrameAndSubId var1) throws KeyNotFoundException {
      if (var1.getSubId() == null) {
         this.removeFrame(var1.getFrameId());
      } else {
         List var3 = this.getFields(var1.getFrameId());
         ListIterator var2 = var3.listIterator();

         while (var2.hasNext()) {
            AbstractTagFrameBody var4 = ((AbstractID3v2Frame)var2.next()).getBody();
            if (var4 instanceof FrameBodyTXXX) {
               if (((FrameBodyTXXX)var4).getDescription().equals(var1.getSubId())) {
                  if (var3.size() == 1) {
                     this.removeFrame(var1.getFrameId());
                  } else {
                     var2.remove();
                  }
               }
            } else if (var4 instanceof FrameBodyCOMM) {
               if (((FrameBodyCOMM)var4).getDescription().equals(var1.getSubId())) {
                  if (var3.size() == 1) {
                     this.removeFrame(var1.getFrameId());
                  } else {
                     var2.remove();
                  }
               }
            } else if (var4 instanceof FrameBodyWXXX) {
               if (((FrameBodyWXXX)var4).getDescription().equals(var1.getSubId())) {
                  if (var3.size() == 1) {
                     this.removeFrame(var1.getFrameId());
                  } else {
                     var2.remove();
                  }
               }
            } else if (var4 instanceof FrameBodyUFID) {
               if (((FrameBodyUFID)var4).getOwner().equals(var1.getSubId())) {
                  if (var3.size() == 1) {
                     this.removeFrame(var1.getFrameId());
                  } else {
                     var2.remove();
                  }
               }
            } else if (var4 instanceof FrameBodyTIPL) {
               PairedTextEncodedStringNullTerminated.ValuePairs var8 = ((FrameBodyTIPL)var4).getPairing();
               ListIterator var9 = var8.getMapping().listIterator();

               while (var9.hasNext()) {
                  if (((Pair)var9.next()).getKey().equals(var1.getSubId())) {
                     var9.remove();
                  }
               }

               if (var8.getMapping().size() == 0) {
                  this.removeFrame(var1.getFrameId());
               }
            } else {
               if (!(var4 instanceof FrameBodyIPLS)) {
                  StringBuilder var6 = new StringBuilder();
                  var6.append("Need to implement getFields(FieldKey genericKey) for:");
                  var6.append(var4.getClass());
                  throw new RuntimeException(var6.toString());
               }

               PairedTextEncodedStringNullTerminated.ValuePairs var5 = ((FrameBodyIPLS)var4).getPairing();
               ListIterator var7 = var5.getMapping().listIterator();

               while (var7.hasNext()) {
                  if (((Pair)var7.next()).getKey().equals(var1.getSubId())) {
                     var7.remove();
                  }
               }

               if (var5.getMapping().size() == 0) {
                  this.removeFrame(var1.getFrameId());
               }
            }
         }
      }
   }

   protected String doGetValueAtIndex(AbstractID3v2Tag.FrameAndSubId var1, int var2) throws KeyNotFoundException {
      List var3 = this.doGetValues(var1);
      return var3.size() > var2 ? (String)var3.get(var2) : "";
   }

   protected List<String> doGetValues(AbstractID3v2Tag.FrameAndSubId var1) throws KeyNotFoundException {
      ArrayList var2 = new ArrayList();
      if (var1.getSubId() == null) {
         for (AbstractID3v2Frame var7 : this.getFields(var1.getFrameId())) {
            if (var7 != null) {
               if (var7.getBody() instanceof AbstractFrameBodyTextInfo) {
                  var2.addAll(((AbstractFrameBodyTextInfo)var7.getBody()).getValues());
               } else {
                  var2.add(this.getTextValueForFrame(var7));
               }
            }
         }

         return var2;
      } else {
         ListIterator var3 = this.getFields(var1.getFrameId()).listIterator();

         while (var3.hasNext()) {
            AbstractTagFrameBody var4 = ((AbstractID3v2Frame)var3.next()).getBody();
            if (var4 instanceof FrameBodyTXXX) {
               FrameBodyTXXX var14 = (FrameBodyTXXX)var4;
               if (var14.getDescription().equals(var1.getSubId())) {
                  var2.addAll(var14.getValues());
               }
            } else if (var4 instanceof FrameBodyWXXX) {
               FrameBodyWXXX var13 = (FrameBodyWXXX)var4;
               if (var13.getDescription().equals(var1.getSubId())) {
                  var2.addAll(var13.getUrlLinks());
               }
            } else if (var4 instanceof FrameBodyCOMM) {
               FrameBodyCOMM var12 = (FrameBodyCOMM)var4;
               if (var12.getDescription().equals(var1.getSubId())) {
                  var2.addAll(var12.getValues());
               }
            } else if (var4 instanceof FrameBodyUFID) {
               FrameBodyUFID var11 = (FrameBodyUFID)var4;
               if (var11.getOwner().equals(var1.getSubId()) && var11.getUniqueIdentifier() != null) {
                  var2.add(new String(var11.getUniqueIdentifier()));
               }
            } else if (var4 instanceof FrameBodyIPLS) {
               for (Pair var15 : ((FrameBodyIPLS)var4).getPairing().getMapping()) {
                  if (var15.getKey().equals(var1.getSubId()) && var15.getValue() != null) {
                     var2.add(var15.getValue());
                  }
               }
            } else {
               if (!(var4 instanceof FrameBodyTIPL)) {
                  StringBuilder var6 = new StringBuilder();
                  var6.append("Need to implement getFields(FieldKey genericKey) for:");
                  var6.append(var4.getClass());
                  throw new RuntimeException(var6.toString());
               }

               for (Pair var9 : ((FrameBodyTIPL)var4).getPairing().getMapping()) {
                  if (var9.getKey().equals(var1.getSubId()) && var9.getValue() != null) {
                     var2.add(var9.getValue());
                  }
               }
            }
         }

         return var2;
      }
   }

   @Override
   public boolean equals(Object var1) {
      boolean var2 = var1 instanceof AbstractID3v2Tag;
      boolean var3 = false;
      if (!var2) {
         return false;
      } else {
         AbstractID3v2Tag var4 = (AbstractID3v2Tag)var1;
         var2 = var3;
         if (this.frameMap.equals(var4.frameMap)) {
            var2 = var3;
            if (super.equals(var1)) {
               var2 = true;
            }
         }

         return var2;
      }
   }

   @Override
   public List<String> getAll(FieldKey var1) throws KeyNotFoundException {
      if (var1 != FieldKey.TRACK && var1 != FieldKey.TRACK_TOTAL && var1 != FieldKey.DISC_NO && var1 != FieldKey.DISC_TOTAL) {
         return this.doGetValues(this.getFrameAndSubIdFromGenericKey(var1));
      } else {
         ArrayList var2 = new ArrayList();
         List var3 = this.getFields(var1);
         if (var3 != null && var3.size() > 0) {
            AbstractID3v2Frame var4 = (AbstractID3v2Frame)var3.get(0);
            if (var1 == FieldKey.TRACK) {
               var2.add(((FrameBodyTRCK)var4.getBody()).getTrackNoAsText());
            } else if (var1 == FieldKey.TRACK_TOTAL) {
               var2.add(((FrameBodyTRCK)var4.getBody()).getTrackTotalAsText());
            } else if (var1 == FieldKey.DISC_NO) {
               var2.add(((FrameBodyTPOS)var4.getBody()).getDiscNoAsText());
            } else if (var1 == FieldKey.DISC_TOTAL) {
               var2.add(((FrameBodyTPOS)var4.getBody()).getDiscTotalAsText());
            } else if (var1 == FieldKey.RATING) {
               var2.add(String.valueOf(((FrameBodyPOPM)var4.getBody()).getRating()));
            }
         }

         return var2;
      }
   }

   public int getDuplicateBytes() {
      return this.duplicateBytes;
   }

   public String getDuplicateFrameId() {
      return this.duplicateFrameId;
   }

   public int getEmptyFrameBytes() {
      return this.emptyFrameBytes;
   }

   public Object getEncryptedFrame(String var1) {
      return this.encryptedFrameMap.get(var1);
   }

   @Override
   public int getFieldCount() {
      Iterator var3 = this.getFields();
      int var1 = 0;

      while (true) {
         try {
            TagField var2 = (TagField)var3.next();
         } catch (NoSuchElementException var4) {
            return var1;
         }

         var1++;
      }
   }

   @Override
   public int getFieldCountIncludingSubValues() {
      Iterator var3 = this.getFields();
      int var1 = 0;

      while (true) {
         int var2;
         while (true) {
            try {
               TagField var4 = (TagField)var3.next();
               if (var4 instanceof AbstractID3v2Frame) {
                  AbstractID3v2Frame var6 = (AbstractID3v2Frame)var4;
                  if (var6.getBody() instanceof AbstractFrameBodyTextInfo && !(var6.getBody() instanceof FrameBodyTXXX)) {
                     var2 = ((AbstractFrameBodyTextInfo)var6.getBody()).getNumberOfValues();
                     break;
                  }
               }
            } catch (NoSuchElementException var5) {
               return var1;
            }

            var1++;
         }

         var1 += var2;
      }
   }

   @Override
   public Iterator<TagField> getFields() {
      return new Iterator<TagField>(this, this.frameMap.entrySet().iterator(), this.frameMap.entrySet().iterator()) {
         private Iterator<TagField> fieldsIt;
         Entry<String, Object> latestEntry;
         final AbstractID3v2Tag this$0;
         final Iterator val$it;
         final Iterator val$itHasNext;

         {
            this.this$0 = var1;
            this.val$it = var2;
            this.val$itHasNext = var3;
            this.latestEntry = null;
         }

         private void changeIt() {
            if (this.val$it.hasNext()) {
               while (this.val$it.hasNext()) {
                  Entry var2 = (Entry)this.val$it.next();
                  this.latestEntry = (Entry<String, Object>)this.val$itHasNext.next();
                  if (var2.getValue() instanceof List) {
                     List var3 = (List)var2.getValue();
                     if (var3.size() == 0) {
                        continue;
                     }

                     this.fieldsIt = var3.iterator();
                     break;
                  }

                  ArrayList var1 = new ArrayList();
                  var1.add((TagField)var2.getValue());
                  this.fieldsIt = var1.iterator();
                  break;
               }
            }
         }

         @Override
         public boolean hasNext() {
            Iterator var1 = this.fieldsIt;
            if (var1 != null && var1.hasNext()) {
               return true;
            } else {
               return !this.val$itHasNext.hasNext() ? false : this.val$itHasNext.hasNext();
            }
         }

         public TagField next() {
            if (this.fieldsIt == null) {
               this.changeIt();
            }

            Iterator var1 = this.fieldsIt;
            if (var1 != null && !var1.hasNext()) {
               this.changeIt();
            }

            var1 = this.fieldsIt;
            if (var1 != null) {
               return (TagField)var1.next();
            } else {
               throw new NoSuchElementException();
            }
         }

         @Override
         public void remove() {
            this.fieldsIt.remove();
         }
      };
   }

   @Override
   public List<TagField> getFields(String var1) throws KeyNotFoundException {
      Object var3 = this.getFrame(var1);
      if (var3 == null) {
         return new ArrayList<>();
      } else if (var3 instanceof List) {
         return (List<TagField>)var3;
      } else if (var3 instanceof AbstractID3v2Frame) {
         ArrayList var4 = new ArrayList();
         var4.add((TagField)var3);
         return var4;
      } else {
         StringBuilder var2 = new StringBuilder();
         var2.append("Found entry in frameMap that was not a frame or a list:");
         var2.append(var3);
         throw new RuntimeException(var2.toString());
      }
   }

   @Override
   public List<TagField> getFields(FieldKey var1) throws KeyNotFoundException {
      if (var1 == null) {
         throw new IllegalArgumentException(ErrorMessage.GENERAL_INVALID_NULL_ARGUMENT.getMsg());
      } else {
         AbstractID3v2Tag.FrameAndSubId var3 = this.getFrameAndSubIdFromGenericKey(var1);
         List var4 = this.getFields(var3.getFrameId());
         ArrayList var2 = new ArrayList();
         if (var3.getSubId() == null) {
            if (var1 == FieldKey.TRACK) {
               for (TagField var11 : var4) {
                  AbstractTagFrameBody var15 = ((AbstractID3v2Frame)var11).getBody();
                  if (var15 instanceof FrameBodyTRCK && ((FrameBodyTRCK)var15).getTrackNo() != null) {
                     var2.add(var11);
                  }
               }

               return var2;
            } else if (var1 == FieldKey.TRACK_TOTAL) {
               for (TagField var19 : var4) {
                  AbstractTagFrameBody var14 = ((AbstractID3v2Frame)var19).getBody();
                  if (var14 instanceof FrameBodyTRCK && ((FrameBodyTRCK)var14).getTrackTotal() != null) {
                     var2.add(var19);
                  }
               }

               return var2;
            } else if (var1 == FieldKey.DISC_NO) {
               for (TagField var9 : var4) {
                  AbstractTagFrameBody var18 = ((AbstractID3v2Frame)var9).getBody();
                  if (var18 instanceof FrameBodyTPOS && ((FrameBodyTPOS)var18).getDiscNo() != null) {
                     var2.add(var9);
                  }
               }

               return var2;
            } else if (var1 == FieldKey.DISC_TOTAL) {
               for (TagField var17 : var4) {
                  AbstractTagFrameBody var12 = ((AbstractID3v2Frame)var17).getBody();
                  if (var12 instanceof FrameBodyTPOS && ((FrameBodyTPOS)var12).getDiscTotal() != null) {
                     var2.add(var17);
                  }
               }

               return var2;
            } else {
               return var4;
            }
         } else {
            for (TagField var16 : var4) {
               AbstractTagFrameBody var5 = ((AbstractID3v2Frame)var16).getBody();
               if (var5 instanceof FrameBodyTXXX) {
                  if (((FrameBodyTXXX)var5).getDescription().equals(var3.getSubId())) {
                     var2.add(var16);
                  }
               } else if (var5 instanceof FrameBodyWXXX) {
                  if (((FrameBodyWXXX)var5).getDescription().equals(var3.getSubId())) {
                     var2.add(var16);
                  }
               } else if (var5 instanceof FrameBodyCOMM) {
                  if (((FrameBodyCOMM)var5).getDescription().equals(var3.getSubId())) {
                     var2.add(var16);
                  }
               } else if (var5 instanceof FrameBodyUFID) {
                  if (((FrameBodyUFID)var5).getOwner().equals(var3.getSubId())) {
                     var2.add(var16);
                  }
               } else if (var5 instanceof FrameBodyIPLS) {
                  Iterator var22 = ((FrameBodyIPLS)var5).getPairing().getMapping().iterator();

                  while (var22.hasNext()) {
                     if (((Pair)var22.next()).getKey().equals(var3.getSubId())) {
                        var2.add(var16);
                     }
                  }
               } else {
                  if (!(var5 instanceof FrameBodyTIPL)) {
                     StringBuilder var7 = new StringBuilder();
                     var7.append("Need to implement getFields(FieldKey genericKey) for:");
                     var7.append(var5.getClass());
                     throw new RuntimeException(var7.toString());
                  }

                  Iterator var21 = ((FrameBodyTIPL)var5).getPairing().getMapping().iterator();

                  while (var21.hasNext()) {
                     if (((Pair)var21.next()).getKey().equals(var3.getSubId())) {
                        var2.add(var16);
                     }
                  }
               }
            }

            return var2;
         }
      }
   }

   protected FileLock getFileLockForWriting(FileChannel var1, String var2) throws IOException {
      Logger var4 = logger;
      StringBuilder var3 = new StringBuilder();
      var3.append("locking fileChannel for ");
      var3.append(var2);
      var4.finest(var3.toString());

      try {
         var6 = var1.tryLock();
      } catch (IOException var5) {
         return null;
      }

      if (var6 != null) {
         return var6;
      } else {
         throw new IOException(ErrorMessage.GENERAL_WRITE_FAILED_FILE_LOCKED.getMsg(var2));
      }
   }

   public int getFileReadBytes() {
      return this.fileReadSize;
   }

   @Override
   public String getFirst(String var1) {
      AbstractID3v2Frame var2 = this.getFirstField(var1);
      return var2 == null ? "" : this.getTextValueForFrame(var2);
   }

   @Override
   public String getFirst(FieldKey var1) throws KeyNotFoundException {
      return this.getValue(var1, 0);
   }

   @Override
   public Artwork getFirstArtwork() {
      List var1 = this.getArtworkList();
      return var1.size() > 0 ? (Artwork)var1.get(0) : null;
   }

   @Override
   public TagField getFirstField(FieldKey var1) throws KeyNotFoundException {
      List var2 = this.getFields(var1);
      return var2.size() > 0 ? (TagField)var2.get(0) : null;
   }

   public AbstractID3v2Frame getFirstField(String var1) {
      Object var2 = this.getFrame(var1);
      if (var2 == null) {
         return null;
      } else {
         return var2 instanceof List ? (AbstractID3v2Frame)((List)var2).get(0) : (AbstractID3v2Frame)var2;
      }
   }

   public Object getFrame(String var1) {
      return this.frameMap.get(var1);
   }

   protected abstract AbstractID3v2Tag.FrameAndSubId getFrameAndSubIdFromGenericKey(FieldKey var1);

   public Iterator getFrameOfType(String var1) {
      Iterator var3 = this.frameMap.keySet().iterator();
      HashSet var2 = new HashSet();

      while (var3.hasNext()) {
         String var4 = (String)var3.next();
         if (var4.startsWith(var1)) {
            var4 = (String)this.frameMap.get(var4);
            if (var4 instanceof List) {
               Iterator var6 = ((List)var4).iterator();

               while (var6.hasNext()) {
                  var2.add(var6.next());
               }
            } else {
               var2.add(var4);
            }
         }
      }

      return var2.iterator();
   }

   protected abstract ID3Frames getID3Frames();

   public int getInvalidFrames() {
      return this.invalidFrames;
   }

   public abstract Comparator getPreferredFrameOrderComparator();

   @Override
   public int getSize() {
      Iterator var3 = this.frameMap.values().iterator();
      int var1 = 0;

      while (var3.hasNext()) {
         Object var4 = var3.next();
         if (var4 instanceof AbstractID3v2Frame) {
            var1 += ((AbstractID3v2Frame)var4).getSize();
         } else {
            var4 = ((ArrayList)var4).listIterator();
            int var2 = var1;

            while (true) {
               var1 = var2;
               if (!var4.hasNext()) {
                  break;
               }

               var2 += ((AbstractID3v2Frame)var4.next()).getSize();
            }
         }
      }

      return var1;
   }

   @Override
   public String getValue(FieldKey var1, int var2) throws KeyNotFoundException {
      if (var1 == null) {
         throw new KeyNotFoundException();
      } else {
         if (var1 == FieldKey.TRACK || var1 == FieldKey.TRACK_TOTAL || var1 == FieldKey.DISC_NO || var1 == FieldKey.DISC_TOTAL) {
            List var3 = this.getFields(var1);
            if (var3 == null || var3.size() <= 0) {
               return "";
            }

            AbstractID3v2Frame var5 = (AbstractID3v2Frame)var3.get(0);
            if (var1 == FieldKey.TRACK) {
               return ((FrameBodyTRCK)var5.getBody()).getTrackNoAsText();
            }

            if (var1 == FieldKey.TRACK_TOTAL) {
               return ((FrameBodyTRCK)var5.getBody()).getTrackTotalAsText();
            }

            if (var1 == FieldKey.DISC_NO) {
               return ((FrameBodyTPOS)var5.getBody()).getDiscNoAsText();
            }

            if (var1 == FieldKey.DISC_TOTAL) {
               return ((FrameBodyTPOS)var5.getBody()).getDiscTotalAsText();
            }
         }

         if (var1 == FieldKey.RATING) {
            List var4 = this.getFields(var1);
            return var4 != null && var4.size() > var2 ? String.valueOf(((FrameBodyPOPM)((AbstractID3v2Frame)var4.get(var2)).getBody()).getRating()) : "";
         } else {
            return this.doGetValueAtIndex(this.getFrameAndSubIdFromGenericKey(var1), var2);
         }
      }
   }

   @Override
   public boolean hasCommonFields() {
      return true;
   }

   @Override
   public boolean hasField(String var1) {
      return this.hasFrame(var1);
   }

   @Override
   public boolean hasField(FieldKey var1) {
      if (var1 != null) {
         boolean var2 = false;

         try {
            var4 = this.getFirstField(var1);
         } catch (KeyNotFoundException var3) {
            logger.log(Level.SEVERE, var3.getMessage(), (Throwable)var3);
            return false;
         }

         if (var4 != null) {
            var2 = true;
         }

         return var2;
      } else {
         throw new IllegalArgumentException(ErrorMessage.GENERAL_INVALID_NULL_ARGUMENT.getMsg());
      }
   }

   public boolean hasFrame(String var1) {
      return this.frameMap.containsKey(var1);
   }

   public boolean hasFrameAndBody(String var1) {
      if (this.hasFrame(var1)) {
         Object var2 = this.getFrame(var1);
         return var2 instanceof AbstractID3v2Frame ? ((AbstractID3v2Frame)var2).getBody() instanceof FrameBodyUnsupported ^ true : true;
      } else {
         return false;
      }
   }

   public boolean hasFrameOfType(String var1) {
      Iterator var3 = this.frameMap.keySet().iterator();
      boolean var2 = false;

      while (var3.hasNext() && !var2) {
         if (((String)var3.next()).startsWith(var1)) {
            var2 = true;
         }
      }

      return var2;
   }

   @Override
   public boolean isEmpty() {
      boolean var1;
      if (this.frameMap.size() == 0) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   @Override
   public Iterator iterator() {
      return this.frameMap.values().iterator();
   }

   protected void loadFrameIntoMap(String var1, AbstractID3v2Frame var2) {
      if (var2.getBody() instanceof FrameBodyEncrypted) {
         this.loadFrameIntoSpecifiedMap(this.encryptedFrameMap, var1, var2);
      } else {
         this.loadFrameIntoSpecifiedMap(this.frameMap, var1, var2);
      }
   }

   protected void loadFrameIntoSpecifiedMap(HashMap var1, String var2, AbstractID3v2Frame var3) {
      if (!ID3v24Frames.getInstanceOf().isMultipleAllowed(var2)
         && !ID3v23Frames.getInstanceOf().isMultipleAllowed(var2)
         && !ID3v22Frames.getInstanceOf().isMultipleAllowed(var2)) {
         if (var1.containsKey(var2)) {
            Logger var8 = logger;
            StringBuilder var13 = new StringBuilder();
            var13.append("Ignoring Duplicate Frame:");
            var13.append(var2);
            var8.warning(var13.toString());
            if (this.duplicateFrameId.length() > 0) {
               StringBuilder var9 = new StringBuilder();
               var9.append(this.duplicateFrameId);
               var9.append(";");
               this.duplicateFrameId = var9.toString();
            }

            StringBuilder var10 = new StringBuilder();
            var10.append(this.duplicateFrameId);
            var10.append(var2);
            this.duplicateFrameId = var10.toString();
            this.duplicateBytes = this.duplicateBytes + ((AbstractID3v2Frame)this.frameMap.get(var2)).getSize();
         } else {
            Logger var17 = logger;
            StringBuilder var15 = new StringBuilder();
            var15.append("Adding Frame");
            var15.append(var2);
            var17.finer(var15.toString());
            var1.put(var2, var3);
         }
      } else if (var1.containsKey(var2)) {
         Object var4 = var1.get(var2);
         if (var4 instanceof ArrayList) {
            ((ArrayList)var4).add(var3);
            Logger var6 = logger;
            StringBuilder var11 = new StringBuilder();
            var11.append("Adding Multi Frame(1)");
            var11.append(var2);
            var6.finer(var11.toString());
         } else {
            ArrayList var5 = new ArrayList();
            var5.add((AbstractID3v2Frame)var4);
            var5.add(var3);
            var1.put(var2, var5);
            Logger var7 = logger;
            StringBuilder var12 = new StringBuilder();
            var12.append("Adding Multi Frame(2)");
            var12.append(var2);
            var7.finer(var12.toString());
         }
      } else {
         Logger var14 = logger;
         StringBuilder var16 = new StringBuilder();
         var16.append("Adding Multi FrameList(3)");
         var16.append(var2);
         var14.finer(var16.toString());
         var1.put(var2, var3);
      }
   }

   public void mergeDuplicateFrames(AbstractID3v2Frame var1, List<AbstractID3v2Frame> var2) {
      ListIterator var4 = var2.listIterator();

      while (var4.hasNext()) {
         AbstractID3v2Frame var3 = (AbstractID3v2Frame)var4.next();
         if (var1.getBody() instanceof FrameBodyTXXX) {
            if (((FrameBodyTXXX)var1.getBody()).getDescription().equals(((FrameBodyTXXX)var3.getBody()).getDescription())) {
               var4.set(var1);
               this.frameMap.put(var1.getId(), var2);
               return;
            }
         } else if (var1.getBody() instanceof FrameBodyWXXX) {
            if (((FrameBodyWXXX)var1.getBody()).getDescription().equals(((FrameBodyWXXX)var3.getBody()).getDescription())) {
               var4.set(var1);
               this.frameMap.put(var1.getId(), var2);
               return;
            }
         } else if (var1.getBody() instanceof FrameBodyCOMM) {
            if (((FrameBodyCOMM)var1.getBody()).getDescription().equals(((FrameBodyCOMM)var3.getBody()).getDescription())) {
               var4.set(var1);
               this.frameMap.put(var1.getId(), var2);
               return;
            }
         } else if (var1.getBody() instanceof FrameBodyUFID) {
            if (((FrameBodyUFID)var1.getBody()).getOwner().equals(((FrameBodyUFID)var3.getBody()).getOwner())) {
               var4.set(var1);
               this.frameMap.put(var1.getId(), var2);
               return;
            }
         } else if (var1.getBody() instanceof FrameBodyUSLT) {
            if (((FrameBodyUSLT)var1.getBody()).getDescription().equals(((FrameBodyUSLT)var3.getBody()).getDescription())) {
               var4.set(var1);
               this.frameMap.put(var1.getId(), var2);
               return;
            }
         } else if (var1.getBody() instanceof FrameBodyPOPM) {
            if (((FrameBodyPOPM)var1.getBody()).getEmailToUser().equals(((FrameBodyPOPM)var3.getBody()).getEmailToUser())) {
               var4.set(var1);
               this.frameMap.put(var1.getId(), var2);
               return;
            }
         } else {
            if (var1.getBody() instanceof FrameBodyTRCK) {
               FrameBodyTRCK var8 = (FrameBodyTRCK)var1.getBody();
               FrameBodyTRCK var10 = (FrameBodyTRCK)var3.getBody();
               if (var8.getTrackNo() != null && var8.getTrackNo() > 0) {
                  var10.setTrackNo(var8.getTrackNoAsText());
               }

               if (var8.getTrackTotal() != null && var8.getTrackTotal() > 0) {
                  var10.setTrackTotal(var8.getTrackTotalAsText());
               }

               return;
            }

            if (var1.getBody() instanceof FrameBodyTPOS) {
               FrameBodyTPOS var7 = (FrameBodyTPOS)var1.getBody();
               FrameBodyTPOS var9 = (FrameBodyTPOS)var3.getBody();
               Integer var11 = var7.getDiscNo();
               if (var11 != null && var11 > 0) {
                  var9.setDiscNo(var7.getDiscNoAsText());
               }

               Integer var12 = var7.getDiscTotal();
               if (var12 != null && var12 > 0) {
                  var9.setDiscTotal(var7.getDiscTotalAsText());
               }

               return;
            }

            if (var1.getBody() instanceof FrameBodyIPLS) {
               FrameBodyIPLS var6 = (FrameBodyIPLS)var1.getBody();
               ((FrameBodyIPLS)var3.getBody()).addPair(var6.getText());
               return;
            }

            if (var1.getBody() instanceof FrameBodyTIPL) {
               FrameBodyTIPL var5 = (FrameBodyTIPL)var1.getBody();
               ((FrameBodyTIPL)var3.getBody()).addPair(var5.getText());
               return;
            }
         }
      }

      if (!this.getID3Frames().isMultipleAllowed(var1.getId())) {
         this.frameMap.put(var1.getId(), var1);
      } else {
         var2.add(var1);
         this.frameMap.put(var1.getId(), var2);
      }
   }

   public void removeFrame(String var1) {
      Logger var3 = logger;
      StringBuilder var2 = new StringBuilder();
      var2.append("Removing frame with identifier:");
      var2.append(var1);
      var3.finest(var2.toString());
      this.frameMap.remove(var1);
   }

   public void removeFrameOfType(String var1) {
      HashSet var2 = new HashSet();

      for (String var3 : this.frameMap.keySet()) {
         if (var3.startsWith(var1)) {
            var2.add(var3);
         }
      }

      for (String var6 : var2) {
         Logger var5 = logger;
         StringBuilder var7 = new StringBuilder();
         var7.append("Removing frame with identifier:");
         var7.append(var6);
         var7.append("because starts with:");
         var7.append(var1);
         var5.finest(var7.toString());
         this.frameMap.remove(var6);
      }
   }

   public void removeUnsupportedFrames() {
      Iterator var1 = this.iterator();

      while (var1.hasNext()) {
         Logger var2 = (Logger)var1.next();
         if (var2 instanceof AbstractID3v2Frame) {
            AbstractID3v2Frame var3 = (AbstractID3v2Frame)var2;
            if (var3.getBody() instanceof FrameBodyUnsupported) {
               var2 = logger;
               StringBuilder var4 = new StringBuilder();
               var4.append("Removing frame");
               var4.append(var3.getIdentifier());
               var2.finest(var4.toString());
               var1.remove();
            }
         }
      }
   }

   @Override
   public boolean seek(ByteBuffer var1) {
      ((Buffer)var1).rewind();
      Logger var4 = logger;
      StringBuilder var3 = new StringBuilder();
      var3.append("ByteBuffer pos:");
      var3.append(var1.position());
      var3.append(":limit");
      var3.append(var1.limit());
      var3.append(":cap");
      var3.append(var1.capacity());
      var4.config(var3.toString());
      byte[] var5 = new byte[3];
      boolean var2 = false;
      var1.get(var5, 0, 3);
      if (!Arrays.equals(var5, TAG_ID)) {
         return false;
      } else if (var1.get() != this.getMajorVersion()) {
         return false;
      } else {
         if (var1.get() == this.getRevision()) {
            var2 = true;
         }

         return var2;
      }
   }

   @Override
   public boolean setEncoding(String var1) throws FieldDataInvalidException {
      throw new UnsupportedOperationException("Not Implemented Yet");
   }

   @Override
   public void setField(FieldKey var1, String var2) throws KeyNotFoundException, FieldDataInvalidException {
      this.setField(this.createField(var1, var2));
   }

   @Override
   public void setField(TagField var1) throws FieldDataInvalidException {
      boolean var2 = var1 instanceof AbstractID3v2Frame;
      if (!var2 && !(var1 instanceof AggregatedFrame)) {
         StringBuilder var6 = new StringBuilder();
         var6.append("Field ");
         var6.append(var1);
         var6.append(" is not of type AbstractID3v2Frame nor AggregatedFrame");
         throw new FieldDataInvalidException(var6.toString());
      } else {
         if (var2) {
            AbstractID3v2Frame var4 = (AbstractID3v2Frame)var1;
            Object var3 = this.frameMap.get(var1.getId());
            if (var3 == null) {
               this.frameMap.put(var1.getId(), var1);
            } else if (var3 instanceof AbstractID3v2Frame) {
               ArrayList var5 = new ArrayList();
               var5.add((AbstractID3v2Frame)var3);
               this.mergeDuplicateFrames(var4, var5);
            } else if (var3 instanceof List) {
               this.mergeDuplicateFrames(var4, (List<AbstractID3v2Frame>)var3);
            }
         } else {
            this.frameMap.put(var1.getId(), var1);
         }
      }
   }

   @Override
   public void setField(Artwork var1) throws FieldDataInvalidException {
      this.setField(this.createField(var1));
   }

   public void setFrame(String var1, List<AbstractID3v2Frame> var2) {
      Logger var3 = logger;
      StringBuilder var4 = new StringBuilder();
      var4.append("Adding ");
      var4.append(var2.size());
      var4.append(" frames for ");
      var4.append(var1);
      var3.finest(var4.toString());
      this.frameMap.put(var1, var2);
   }

   public void setFrame(AbstractID3v2Frame var1) {
      this.frameMap.put(var1.getIdentifier(), var1);
   }

   @Override
   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("Tag content:\n");
      Iterator var3 = this.getFields();

      while (var3.hasNext()) {
         TagField var2 = (TagField)var3.next();
         var1.append("\t");
         var1.append(var2.getId());
         var1.append(":");
         var1.append(var2.toString());
         var1.append("\n");
      }

      return var1.toString();
   }

   public abstract long write(File var1, long var2) throws IOException;

   public void write(OutputStream var1) throws IOException {
      this.write(Channels.newChannel(var1));
   }

   @Override
   public void write(RandomAccessFile var1) throws IOException {
   }

   public void write(WritableByteChannel var1) throws IOException {
   }

   protected void writeBufferToFile(File param1, ByteBuffer param2, byte[] param3, int param4, int param5, long param6) throws IOException {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: iload 5
      // 002: i2l
      // 003: lload 6
      // 005: lcmp
      // 006: ifle 01b
      // 009: getstatic org/jaudiotagger/tag/id3/AbstractID3v2Tag.logger Ljava/util/logging/Logger;
      // 00c: ldc_w "Adjusting Padding"
      // 00f: invokevirtual java/util/logging/Logger.finest (Ljava/lang/String;)V
      // 012: aload 0
      // 013: aload 1
      // 014: iload 5
      // 016: lload 6
      // 018: invokevirtual org/jaudiotagger/tag/id3/AbstractID3v2Tag.adjustPadding (Ljava/io/File;IJ)V
      // 01b: aconst_null
      // 01c: astore 10
      // 01e: aconst_null
      // 01f: astore 13
      // 021: aconst_null
      // 022: astore 12
      // 024: aconst_null
      // 025: astore 11
      // 027: aconst_null
      // 028: astore 9
      // 02a: aconst_null
      // 02b: astore 14
      // 02d: new java/io/RandomAccessFile
      // 030: astore 8
      // 032: aload 8
      // 034: aload 1
      // 035: ldc_w "rw"
      // 038: invokespecial java/io/RandomAccessFile.<init> (Ljava/io/File;Ljava/lang/String;)V
      // 03b: aload 8
      // 03d: invokevirtual java/io/RandomAccessFile.getChannel ()Ljava/nio/channels/FileChannel;
      // 040: astore 8
      // 042: aload 14
      // 044: astore 9
      // 046: aload 13
      // 048: astore 11
      // 04a: aload 0
      // 04b: aload 8
      // 04d: aload 1
      // 04e: invokevirtual java/io/File.getPath ()Ljava/lang/String;
      // 051: invokevirtual org/jaudiotagger/tag/id3/AbstractID3v2Tag.getFileLockForWriting (Ljava/nio/channels/FileChannel;Ljava/lang/String;)Ljava/nio/channels/FileLock;
      // 054: astore 12
      // 056: aload 12
      // 058: astore 9
      // 05a: aload 12
      // 05c: astore 10
      // 05e: aload 12
      // 060: astore 11
      // 062: aload 8
      // 064: aload 2
      // 065: invokevirtual java/nio/channels/FileChannel.write (Ljava/nio/ByteBuffer;)I
      // 068: pop
      // 069: aload 12
      // 06b: astore 9
      // 06d: aload 12
      // 06f: astore 10
      // 071: aload 12
      // 073: astore 11
      // 075: aload 8
      // 077: aload 3
      // 078: invokestatic java/nio/ByteBuffer.wrap ([B)Ljava/nio/ByteBuffer;
      // 07b: invokevirtual java/nio/channels/FileChannel.write (Ljava/nio/ByteBuffer;)I
      // 07e: pop
      // 07f: aload 12
      // 081: astore 9
      // 083: aload 12
      // 085: astore 10
      // 087: aload 12
      // 089: astore 11
      // 08b: aload 8
      // 08d: iload 4
      // 08f: newarray 8
      // 091: invokestatic java/nio/ByteBuffer.wrap ([B)Ljava/nio/ByteBuffer;
      // 094: invokevirtual java/nio/channels/FileChannel.write (Ljava/nio/ByteBuffer;)I
      // 097: pop
      // 098: aload 8
      // 09a: ifnull 0ac
      // 09d: aload 12
      // 09f: ifnull 0a7
      // 0a2: aload 12
      // 0a4: invokevirtual java/nio/channels/FileLock.release ()V
      // 0a7: aload 8
      // 0a9: invokevirtual java/nio/channels/FileChannel.close ()V
      // 0ac: return
      // 0ad: astore 1
      // 0ae: aload 9
      // 0b0: astore 2
      // 0b1: aload 8
      // 0b3: astore 3
      // 0b4: goto 321
      // 0b7: astore 3
      // 0b8: aload 10
      // 0ba: astore 2
      // 0bb: aload 8
      // 0bd: astore 9
      // 0bf: aload 3
      // 0c0: astore 10
      // 0c2: aload 2
      // 0c3: astore 8
      // 0c5: goto 0e7
      // 0c8: astore 10
      // 0ca: aload 8
      // 0cc: astore 9
      // 0ce: aload 11
      // 0d0: astore 8
      // 0d2: goto 20e
      // 0d5: astore 1
      // 0d6: aconst_null
      // 0d7: astore 2
      // 0d8: aload 9
      // 0da: astore 3
      // 0db: goto 321
      // 0de: astore 10
      // 0e0: aconst_null
      // 0e1: astore 8
      // 0e3: aload 12
      // 0e5: astore 9
      // 0e7: aload 8
      // 0e9: astore 2
      // 0ea: aload 9
      // 0ec: astore 3
      // 0ed: getstatic org/jaudiotagger/tag/id3/AbstractID3v2Tag.logger Ljava/util/logging/Logger;
      // 0f0: astore 13
      // 0f2: aload 8
      // 0f4: astore 2
      // 0f5: aload 9
      // 0f7: astore 3
      // 0f8: getstatic java/util/logging/Level.SEVERE Ljava/util/logging/Level;
      // 0fb: astore 12
      // 0fd: aload 8
      // 0ff: astore 2
      // 100: aload 9
      // 102: astore 3
      // 103: new java/lang/StringBuilder
      // 106: astore 11
      // 108: aload 8
      // 10a: astore 2
      // 10b: aload 9
      // 10d: astore 3
      // 10e: aload 11
      // 110: invokespecial java/lang/StringBuilder.<init> ()V
      // 113: aload 8
      // 115: astore 2
      // 116: aload 9
      // 118: astore 3
      // 119: aload 11
      // 11b: aload 0
      // 11c: invokevirtual org/jaudiotagger/tag/id3/AbstractID3v2Tag.getLoggingFilename ()Ljava/lang/String;
      // 11f: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 122: pop
      // 123: aload 8
      // 125: astore 2
      // 126: aload 9
      // 128: astore 3
      // 129: aload 11
      // 12b: aload 10
      // 12d: invokevirtual java/io/IOException.getMessage ()Ljava/lang/String;
      // 130: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 133: pop
      // 134: aload 8
      // 136: astore 2
      // 137: aload 9
      // 139: astore 3
      // 13a: aload 13
      // 13c: aload 12
      // 13e: aload 11
      // 140: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 143: aload 10
      // 145: invokevirtual java/util/logging/Logger.log (Ljava/util/logging/Level;Ljava/lang/String;Ljava/lang/Throwable;)V
      // 148: aload 8
      // 14a: astore 2
      // 14b: aload 9
      // 14d: astore 3
      // 14e: aload 10
      // 150: invokevirtual java/io/IOException.getMessage ()Ljava/lang/String;
      // 153: getstatic org/jaudiotagger/logging/FileSystemMessage.ACCESS_IS_DENIED Lorg/jaudiotagger/logging/FileSystemMessage;
      // 156: invokevirtual org/jaudiotagger/logging/FileSystemMessage.getMsg ()Ljava/lang/String;
      // 159: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 15c: ifeq 1b2
      // 15f: aload 8
      // 161: astore 2
      // 162: aload 9
      // 164: astore 3
      // 165: getstatic org/jaudiotagger/tag/id3/AbstractID3v2Tag.logger Ljava/util/logging/Logger;
      // 168: getstatic org/jaudiotagger/logging/ErrorMessage.GENERAL_WRITE_FAILED_TO_OPEN_FILE_FOR_EDITING Lorg/jaudiotagger/logging/ErrorMessage;
      // 16b: bipush 1
      // 16c: anewarray 375
      // 16f: dup
      // 170: bipush 0
      // 171: aload 1
      // 172: invokevirtual java/io/File.getParentFile ()Ljava/io/File;
      // 175: invokevirtual java/io/File.getPath ()Ljava/lang/String;
      // 178: aastore
      // 179: invokevirtual org/jaudiotagger/logging/ErrorMessage.getMsg ([Ljava/lang/Object;)Ljava/lang/String;
      // 17c: invokevirtual java/util/logging/Logger.severe (Ljava/lang/String;)V
      // 17f: aload 8
      // 181: astore 2
      // 182: aload 9
      // 184: astore 3
      // 185: new org/jaudiotagger/audio/exceptions/UnableToModifyFileException
      // 188: astore 10
      // 18a: aload 8
      // 18c: astore 2
      // 18d: aload 9
      // 18f: astore 3
      // 190: aload 10
      // 192: getstatic org/jaudiotagger/logging/ErrorMessage.GENERAL_WRITE_FAILED_TO_OPEN_FILE_FOR_EDITING Lorg/jaudiotagger/logging/ErrorMessage;
      // 195: bipush 1
      // 196: anewarray 375
      // 199: dup
      // 19a: bipush 0
      // 19b: aload 1
      // 19c: invokevirtual java/io/File.getParentFile ()Ljava/io/File;
      // 19f: invokevirtual java/io/File.getPath ()Ljava/lang/String;
      // 1a2: aastore
      // 1a3: invokevirtual org/jaudiotagger/logging/ErrorMessage.getMsg ([Ljava/lang/Object;)Ljava/lang/String;
      // 1a6: invokespecial org/jaudiotagger/audio/exceptions/UnableToModifyFileException.<init> (Ljava/lang/String;)V
      // 1a9: aload 8
      // 1ab: astore 2
      // 1ac: aload 9
      // 1ae: astore 3
      // 1af: aload 10
      // 1b1: athrow
      // 1b2: aload 8
      // 1b4: astore 2
      // 1b5: aload 9
      // 1b7: astore 3
      // 1b8: getstatic org/jaudiotagger/tag/id3/AbstractID3v2Tag.logger Ljava/util/logging/Logger;
      // 1bb: getstatic org/jaudiotagger/logging/ErrorMessage.GENERAL_WRITE_FAILED_TO_OPEN_FILE_FOR_EDITING Lorg/jaudiotagger/logging/ErrorMessage;
      // 1be: bipush 1
      // 1bf: anewarray 375
      // 1c2: dup
      // 1c3: bipush 0
      // 1c4: aload 1
      // 1c5: invokevirtual java/io/File.getParentFile ()Ljava/io/File;
      // 1c8: invokevirtual java/io/File.getPath ()Ljava/lang/String;
      // 1cb: aastore
      // 1cc: invokevirtual org/jaudiotagger/logging/ErrorMessage.getMsg ([Ljava/lang/Object;)Ljava/lang/String;
      // 1cf: invokevirtual java/util/logging/Logger.severe (Ljava/lang/String;)V
      // 1d2: aload 8
      // 1d4: astore 2
      // 1d5: aload 9
      // 1d7: astore 3
      // 1d8: new org/jaudiotagger/audio/exceptions/UnableToCreateFileException
      // 1db: astore 10
      // 1dd: aload 8
      // 1df: astore 2
      // 1e0: aload 9
      // 1e2: astore 3
      // 1e3: aload 10
      // 1e5: getstatic org/jaudiotagger/logging/ErrorMessage.GENERAL_WRITE_FAILED_TO_OPEN_FILE_FOR_EDITING Lorg/jaudiotagger/logging/ErrorMessage;
      // 1e8: bipush 1
      // 1e9: anewarray 375
      // 1ec: dup
      // 1ed: bipush 0
      // 1ee: aload 1
      // 1ef: invokevirtual java/io/File.getParentFile ()Ljava/io/File;
      // 1f2: invokevirtual java/io/File.getPath ()Ljava/lang/String;
      // 1f5: aastore
      // 1f6: invokevirtual org/jaudiotagger/logging/ErrorMessage.getMsg ([Ljava/lang/Object;)Ljava/lang/String;
      // 1f9: invokespecial org/jaudiotagger/audio/exceptions/UnableToCreateFileException.<init> (Ljava/lang/String;)V
      // 1fc: aload 8
      // 1fe: astore 2
      // 1ff: aload 9
      // 201: astore 3
      // 202: aload 10
      // 204: athrow
      // 205: astore 10
      // 207: aconst_null
      // 208: astore 8
      // 20a: aload 11
      // 20c: astore 9
      // 20e: aload 8
      // 210: astore 2
      // 211: aload 9
      // 213: astore 3
      // 214: getstatic org/jaudiotagger/tag/id3/AbstractID3v2Tag.logger Ljava/util/logging/Logger;
      // 217: astore 13
      // 219: aload 8
      // 21b: astore 2
      // 21c: aload 9
      // 21e: astore 3
      // 21f: getstatic java/util/logging/Level.SEVERE Ljava/util/logging/Level;
      // 222: astore 11
      // 224: aload 8
      // 226: astore 2
      // 227: aload 9
      // 229: astore 3
      // 22a: new java/lang/StringBuilder
      // 22d: astore 12
      // 22f: aload 8
      // 231: astore 2
      // 232: aload 9
      // 234: astore 3
      // 235: aload 12
      // 237: invokespecial java/lang/StringBuilder.<init> ()V
      // 23a: aload 8
      // 23c: astore 2
      // 23d: aload 9
      // 23f: astore 3
      // 240: aload 12
      // 242: aload 0
      // 243: invokevirtual org/jaudiotagger/tag/id3/AbstractID3v2Tag.getLoggingFilename ()Ljava/lang/String;
      // 246: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 249: pop
      // 24a: aload 8
      // 24c: astore 2
      // 24d: aload 9
      // 24f: astore 3
      // 250: aload 12
      // 252: aload 10
      // 254: invokevirtual java/io/FileNotFoundException.getMessage ()Ljava/lang/String;
      // 257: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 25a: pop
      // 25b: aload 8
      // 25d: astore 2
      // 25e: aload 9
      // 260: astore 3
      // 261: aload 13
      // 263: aload 11
      // 265: aload 12
      // 267: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 26a: aload 10
      // 26c: invokevirtual java/util/logging/Logger.log (Ljava/util/logging/Level;Ljava/lang/String;Ljava/lang/Throwable;)V
      // 26f: aload 8
      // 271: astore 2
      // 272: aload 9
      // 274: astore 3
      // 275: aload 10
      // 277: invokevirtual java/io/FileNotFoundException.getMessage ()Ljava/lang/String;
      // 27a: getstatic org/jaudiotagger/logging/FileSystemMessage.ACCESS_IS_DENIED Lorg/jaudiotagger/logging/FileSystemMessage;
      // 27d: invokevirtual org/jaudiotagger/logging/FileSystemMessage.getMsg ()Ljava/lang/String;
      // 280: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 283: ifeq 2d3
      // 286: aload 8
      // 288: astore 2
      // 289: aload 9
      // 28b: astore 3
      // 28c: getstatic org/jaudiotagger/tag/id3/AbstractID3v2Tag.logger Ljava/util/logging/Logger;
      // 28f: getstatic org/jaudiotagger/logging/ErrorMessage.GENERAL_WRITE_FAILED_TO_OPEN_FILE_FOR_EDITING Lorg/jaudiotagger/logging/ErrorMessage;
      // 292: bipush 1
      // 293: anewarray 375
      // 296: dup
      // 297: bipush 0
      // 298: aload 1
      // 299: invokevirtual java/io/File.getPath ()Ljava/lang/String;
      // 29c: aastore
      // 29d: invokevirtual org/jaudiotagger/logging/ErrorMessage.getMsg ([Ljava/lang/Object;)Ljava/lang/String;
      // 2a0: invokevirtual java/util/logging/Logger.severe (Ljava/lang/String;)V
      // 2a3: aload 8
      // 2a5: astore 2
      // 2a6: aload 9
      // 2a8: astore 3
      // 2a9: new org/jaudiotagger/audio/exceptions/UnableToModifyFileException
      // 2ac: astore 10
      // 2ae: aload 8
      // 2b0: astore 2
      // 2b1: aload 9
      // 2b3: astore 3
      // 2b4: aload 10
      // 2b6: getstatic org/jaudiotagger/logging/ErrorMessage.GENERAL_WRITE_FAILED_TO_OPEN_FILE_FOR_EDITING Lorg/jaudiotagger/logging/ErrorMessage;
      // 2b9: bipush 1
      // 2ba: anewarray 375
      // 2bd: dup
      // 2be: bipush 0
      // 2bf: aload 1
      // 2c0: invokevirtual java/io/File.getPath ()Ljava/lang/String;
      // 2c3: aastore
      // 2c4: invokevirtual org/jaudiotagger/logging/ErrorMessage.getMsg ([Ljava/lang/Object;)Ljava/lang/String;
      // 2c7: invokespecial org/jaudiotagger/audio/exceptions/UnableToModifyFileException.<init> (Ljava/lang/String;)V
      // 2ca: aload 8
      // 2cc: astore 2
      // 2cd: aload 9
      // 2cf: astore 3
      // 2d0: aload 10
      // 2d2: athrow
      // 2d3: aload 8
      // 2d5: astore 2
      // 2d6: aload 9
      // 2d8: astore 3
      // 2d9: getstatic org/jaudiotagger/tag/id3/AbstractID3v2Tag.logger Ljava/util/logging/Logger;
      // 2dc: getstatic org/jaudiotagger/logging/ErrorMessage.GENERAL_WRITE_FAILED_TO_OPEN_FILE_FOR_EDITING Lorg/jaudiotagger/logging/ErrorMessage;
      // 2df: bipush 1
      // 2e0: anewarray 375
      // 2e3: dup
      // 2e4: bipush 0
      // 2e5: aload 1
      // 2e6: invokevirtual java/io/File.getPath ()Ljava/lang/String;
      // 2e9: aastore
      // 2ea: invokevirtual org/jaudiotagger/logging/ErrorMessage.getMsg ([Ljava/lang/Object;)Ljava/lang/String;
      // 2ed: invokevirtual java/util/logging/Logger.severe (Ljava/lang/String;)V
      // 2f0: aload 8
      // 2f2: astore 2
      // 2f3: aload 9
      // 2f5: astore 3
      // 2f6: new org/jaudiotagger/audio/exceptions/UnableToCreateFileException
      // 2f9: astore 10
      // 2fb: aload 8
      // 2fd: astore 2
      // 2fe: aload 9
      // 300: astore 3
      // 301: aload 10
      // 303: getstatic org/jaudiotagger/logging/ErrorMessage.GENERAL_WRITE_FAILED_TO_OPEN_FILE_FOR_EDITING Lorg/jaudiotagger/logging/ErrorMessage;
      // 306: bipush 1
      // 307: anewarray 375
      // 30a: dup
      // 30b: bipush 0
      // 30c: aload 1
      // 30d: invokevirtual java/io/File.getPath ()Ljava/lang/String;
      // 310: aastore
      // 311: invokevirtual org/jaudiotagger/logging/ErrorMessage.getMsg ([Ljava/lang/Object;)Ljava/lang/String;
      // 314: invokespecial org/jaudiotagger/audio/exceptions/UnableToCreateFileException.<init> (Ljava/lang/String;)V
      // 317: aload 8
      // 319: astore 2
      // 31a: aload 9
      // 31c: astore 3
      // 31d: aload 10
      // 31f: athrow
      // 320: astore 1
      // 321: aload 3
      // 322: ifnull 331
      // 325: aload 2
      // 326: ifnull 32d
      // 329: aload 2
      // 32a: invokevirtual java/nio/channels/FileLock.release ()V
      // 32d: aload 3
      // 32e: invokevirtual java/nio/channels/FileChannel.close ()V
      // 331: aload 1
      // 332: athrow
   }

   protected ByteArrayOutputStream writeFramesToBuffer() throws IOException {
      ByteArrayOutputStream var1 = new ByteArrayOutputStream();
      this.writeFramesToBufferStream(this.frameMap, var1);
      this.writeFramesToBufferStream(this.encryptedFrameMap, var1);
      return var1;
   }

   class FrameAndSubId {
      private String frameId;
      private String subId;
      final AbstractID3v2Tag this$0;

      public FrameAndSubId(AbstractID3v2Tag var1, String var2, String var3) {
         this.this$0 = var1;
         this.frameId = var2;
         this.subId = var3;
      }

      public String getFrameId() {
         return this.frameId;
      }

      public String getSubId() {
         return this.subId;
      }
   }
}
