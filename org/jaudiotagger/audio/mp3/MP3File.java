package org.jaudiotagger.audio.mp3;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.util.logging.Logger;
import org.jaudiotagger.audio.AudioFile;
import org.jaudiotagger.audio.exceptions.CannotWriteException;
import org.jaudiotagger.audio.exceptions.InvalidAudioFrameException;
import org.jaudiotagger.audio.exceptions.ReadOnlyFileException;
import org.jaudiotagger.logging.AbstractTagDisplayFormatter;
import org.jaudiotagger.logging.ErrorMessage;
import org.jaudiotagger.logging.Hex;
import org.jaudiotagger.logging.PlainTextTagDisplayFormatter;
import org.jaudiotagger.logging.XMLTagDisplayFormatter;
import org.jaudiotagger.tag.Tag;
import org.jaudiotagger.tag.TagException;
import org.jaudiotagger.tag.TagNotFoundException;
import org.jaudiotagger.tag.TagOptionSingleton;
import org.jaudiotagger.tag.id3.AbstractID3v2Tag;
import org.jaudiotagger.tag.id3.AbstractTag;
import org.jaudiotagger.tag.id3.ID3v11Tag;
import org.jaudiotagger.tag.id3.ID3v1Tag;
import org.jaudiotagger.tag.id3.ID3v22Tag;
import org.jaudiotagger.tag.id3.ID3v23Tag;
import org.jaudiotagger.tag.id3.ID3v24Tag;
import org.jaudiotagger.tag.lyrics3.AbstractLyrics3;
import org.jaudiotagger.tag.reference.ID3V2Version;

public class MP3File extends AudioFile {
   public static final int LOAD_ALL = 14;
   public static final int LOAD_IDV1TAG = 2;
   public static final int LOAD_IDV2TAG = 4;
   public static final int LOAD_LYRICS3 = 8;
   private static final int MINIMUM_FILESIZE = 150;
   protected static AbstractTagDisplayFormatter tagFormatter;
   private ID3v1Tag id3v1tag;
   private ID3v24Tag id3v2Asv24tag;
   private AbstractID3v2Tag id3v2tag;
   private AbstractLyrics3 lyrics3tag;

   public MP3File() {
      this.id3v2tag = null;
      this.id3v2Asv24tag = null;
      this.lyrics3tag = null;
      this.id3v1tag = null;
   }

   public MP3File(File var1) throws IOException, TagException, ReadOnlyFileException, InvalidAudioFrameException {
      this(var1, 14);
   }

   public MP3File(File var1, int var2) throws IOException, TagException, ReadOnlyFileException, InvalidAudioFrameException {
      this(var1, var2, false);
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public MP3File(File var1, int var2, boolean var3) throws IOException, TagException, ReadOnlyFileException, InvalidAudioFrameException {
      RandomAccessFile var7 = null;
      this.id3v2tag = null;
      this.id3v2Asv24tag = null;
      this.lyrics3tag = null;
      this.id3v1tag = null;
      RandomAccessFile var6 = var7;

      label3269: {
         Throwable var10000;
         label3270: {
            try {
               this.file = var1;
            } catch (Throwable var711) {
               var10000 = var711;
               boolean var10001 = false;
               break label3270;
            }

            var6 = var7;

            try {
               var7 = this.checkFilePermissions(var1, var3);
            } catch (Throwable var710) {
               var10000 = var710;
               boolean var718 = false;
               break label3270;
            }

            var6 = var7;

            long var4;
            try {
               var4 = AbstractID3v2Tag.getV2TagSizeIfExists(var1);
            } catch (Throwable var709) {
               var10000 = var709;
               boolean var719 = false;
               break label3270;
            }

            var6 = var7;

            Logger var8;
            try {
               var8 = logger;
            } catch (Throwable var708) {
               var10000 = var708;
               boolean var720 = false;
               break label3270;
            }

            var6 = var7;

            StringBuilder var9;
            try {
               var9 = new StringBuilder;
            } catch (Throwable var707) {
               var10000 = var707;
               boolean var721 = false;
               break label3270;
            }

            var6 = var7;

            try {
               var9./* $VF: Unable to resugar constructor */<init>();
            } catch (Throwable var706) {
               var10000 = var706;
               boolean var722 = false;
               break label3270;
            }

            var6 = var7;

            try {
               var9.append("TagHeaderSize:");
            } catch (Throwable var705) {
               var10000 = var705;
               boolean var723 = false;
               break label3270;
            }

            var6 = var7;

            try {
               var9.append(Hex.asHex(var4));
            } catch (Throwable var704) {
               var10000 = var704;
               boolean var724 = false;
               break label3270;
            }

            var6 = var7;

            try {
               var8.config(var9.toString());
            } catch (Throwable var703) {
               var10000 = var703;
               boolean var725 = false;
               break label3270;
            }

            var6 = var7;

            try {
               var715 = new MP3AudioHeader;
            } catch (Throwable var702) {
               var10000 = var702;
               boolean var726 = false;
               break label3270;
            }

            var6 = var7;

            try {
               var715./* $VF: Unable to resugar constructor */<init>(var1, var4);
            } catch (Throwable var701) {
               var10000 = var701;
               boolean var727 = false;
               break label3270;
            }

            var6 = var7;

            try {
               this.audioHeader = var715;
            } catch (Throwable var700) {
               var10000 = var700;
               boolean var728 = false;
               break label3270;
            }

            var6 = var7;

            label3271: {
               try {
                  if (var4 == ((MP3AudioHeader)this.audioHeader).getMp3StartByte()) {
                     break label3271;
                  }
               } catch (Throwable var699) {
                  var10000 = var699;
                  boolean var729 = false;
                  break label3270;
               }

               var6 = var7;

               try {
                  var8 = logger;
               } catch (Throwable var698) {
                  var10000 = var698;
                  boolean var730 = false;
                  break label3270;
               }

               var6 = var7;

               try {
                  var9 = new StringBuilder;
               } catch (Throwable var697) {
                  var10000 = var697;
                  boolean var731 = false;
                  break label3270;
               }

               var6 = var7;

               try {
                  var9./* $VF: Unable to resugar constructor */<init>();
               } catch (Throwable var696) {
                  var10000 = var696;
                  boolean var732 = false;
                  break label3270;
               }

               var6 = var7;

               try {
                  var9.append("First header found after tag:");
               } catch (Throwable var695) {
                  var10000 = var695;
                  boolean var733 = false;
                  break label3270;
               }

               var6 = var7;

               try {
                  var9.append(this.audioHeader);
               } catch (Throwable var694) {
                  var10000 = var694;
                  boolean var734 = false;
                  break label3270;
               }

               var6 = var7;

               try {
                  var8.config(var9.toString());
               } catch (Throwable var693) {
                  var10000 = var693;
                  boolean var735 = false;
                  break label3270;
               }

               var6 = var7;

               try {
                  this.audioHeader = this.checkAudioStart(var4, (MP3AudioHeader)this.audioHeader);
               } catch (Throwable var692) {
                  var10000 = var692;
                  boolean var736 = false;
                  break label3270;
               }
            }

            var6 = var7;

            try {
               this.readV1Tag(var1, var7, var2);
            } catch (Throwable var691) {
               var10000 = var691;
               boolean var737 = false;
               break label3270;
            }

            var6 = var7;

            try {
               this.readV2Tag(var1, var2, (int)((MP3AudioHeader)this.audioHeader).getMp3StartByte());
            } catch (Throwable var690) {
               var10000 = var690;
               boolean var738 = false;
               break label3270;
            }

            var6 = var7;

            label3272: {
               try {
                  if (this.getID3v2Tag() != null) {
                     break label3272;
                  }
               } catch (Throwable var689) {
                  var10000 = var689;
                  boolean var739 = false;
                  break label3270;
               }

               var6 = var7;

               try {
                  var712 = this.id3v1tag;
               } catch (Throwable var688) {
                  var10000 = var688;
                  boolean var740 = false;
                  break label3270;
               }

               if (var712 == null) {
                  break label3269;
               }

               var6 = var7;

               try {
                  this.tag = var712;
                  break label3269;
               } catch (Throwable var687) {
                  var10000 = var687;
                  boolean var741 = false;
                  break label3270;
               }
            }

            var6 = var7;

            label3167:
            try {
               this.tag = this.getID3v2Tag();
               break label3269;
            } catch (Throwable var686) {
               var10000 = var686;
               boolean var742 = false;
               break label3167;
            }
         }

         Throwable var713 = var10000;
         if (var6 != null) {
            var6.close();
         }

         throw var713;
      }

      if (var7 != null) {
         var7.close();
      }
   }

   public MP3File(String var1) throws IOException, TagException, ReadOnlyFileException, InvalidAudioFrameException {
      this(new File(var1));
   }

   private MP3AudioHeader checkAudioStart(long var1, MP3AudioHeader var3) throws IOException, InvalidAudioFrameException {
      logger.warning(ErrorMessage.MP3_ID3TAG_LENGTH_INCORRECT.getMsg(this.file.getPath(), Hex.asHex(var1), Hex.asHex(var3.getMp3StartByte())));
      MP3AudioHeader var4 = new MP3AudioHeader(this.file, 0L);
      Logger var5 = logger;
      StringBuilder var6 = new StringBuilder();
      var6.append("Checking from start:");
      var6.append(var4);
      var5.config(var6.toString());
      if (var3.getMp3StartByte() == var4.getMp3StartByte()) {
         logger.config(ErrorMessage.MP3_START_OF_AUDIO_CONFIRMED.getMsg(this.file.getPath(), Hex.asHex(var4.getMp3StartByte())));
         return var3;
      } else {
         logger.config(ErrorMessage.MP3_RECALCULATED_POSSIBLE_START_OF_MP3_AUDIO.getMsg(this.file.getPath(), Hex.asHex(var4.getMp3StartByte())));
         if (var3.getNumberOfFrames() == var4.getNumberOfFrames()) {
            logger.warning(ErrorMessage.MP3_RECALCULATED_START_OF_MP3_AUDIO.getMsg(this.file.getPath(), Hex.asHex(var4.getMp3StartByte())));
            return var4;
         } else if (this.isFilePortionNull((int)var1, (int)var3.getMp3StartByte())) {
            return var3;
         } else {
            MP3AudioHeader var7 = new MP3AudioHeader(this.file, var4.getMp3StartByte() + (long)var4.mp3FrameHeader.getFrameLength());
            if (var7.getMp3StartByte() == var3.getMp3StartByte()) {
               logger.warning(ErrorMessage.MP3_START_OF_AUDIO_CONFIRMED.getMsg(this.file.getPath(), Hex.asHex(var3.getMp3StartByte())));
               return var3;
            } else if (var7.getNumberOfFrames() == var4.getNumberOfFrames()) {
               logger.warning(ErrorMessage.MP3_RECALCULATED_START_OF_MP3_AUDIO.getMsg(this.file.getPath(), Hex.asHex(var4.getMp3StartByte())));
               return var4;
            } else {
               logger.warning(ErrorMessage.MP3_RECALCULATED_START_OF_MP3_AUDIO.getMsg(this.file.getPath(), Hex.asHex(var3.getMp3StartByte())));
               return var3;
            }
         }
      }
   }

   private static void createPlainTextStructureFormatter() {
      tagFormatter = new PlainTextTagDisplayFormatter();
   }

   private static void createXMLStructureFormatter() {
      tagFormatter = new XMLTagDisplayFormatter();
   }

   public static AbstractTagDisplayFormatter getStructureFormatter() {
      return tagFormatter;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private boolean isFilePortionNull(int var1, int var2) throws IOException {
      Logger var6 = logger;
      StringBuilder var5 = new StringBuilder();
      var5.append("Checking file portion:");
      long var3 = (long)var1;
      var5.append(Hex.asHex(var3));
      var5.append(":");
      var5.append(Hex.asHex((long)var2));
      var6.config(var5.toString());
      FileChannel var66 = null;
      FileChannel var68 = null;

      FileInputStream var7;
      try {
         var7 = new FileInputStream(this.file);
      } finally {
         ;
      }

      var66 = var68;

      label417: {
         Throwable var10000;
         label418: {
            try {
               var68 = var7.getChannel();
            } catch (Throwable var64) {
               var10000 = var64;
               boolean var10001 = false;
               break label418;
            }

            var66 = var68;

            try {
               var68.position(var3);
            } catch (Throwable var63) {
               var10000 = var63;
               boolean var71 = false;
               break label418;
            }

            var66 = var68;

            ByteBuffer var8;
            try {
               var8 = ByteBuffer.allocateDirect(var2 - var1);
            } catch (Throwable var62) {
               var10000 = var62;
               boolean var72 = false;
               break label418;
            }

            var66 = var68;

            try {
               var68.read(var8);
            } catch (Throwable var61) {
               var10000 = var61;
               boolean var73 = false;
               break label418;
            }

            while (true) {
               var66 = var68;

               try {
                  if (!var8.hasRemaining()) {
                     break label417;
                  }
               } catch (Throwable var60) {
                  var10000 = var60;
                  boolean var74 = false;
                  break;
               }

               var66 = var68;

               try {
                  var65 = var8.get();
               } catch (Throwable var59) {
                  var10000 = var59;
                  boolean var75 = false;
                  break;
               }

               if (var65 != 0) {
                  if (var68 != null) {
                     var68.close();
                  }

                  var7.close();
                  return false;
               }
            }
         }

         Throwable var70 = var10000;
         if (var66 != null) {
            var66.close();
         }

         if (var7 != null) {
            var7.close();
         }

         throw var70;
      }

      if (var68 != null) {
         var68.close();
      }

      var7.close();
      return true;
   }

   private void readLyrics3Tag(File var1, RandomAccessFile var2, int var3) throws IOException {
   }

   private void readV1Tag(File var1, RandomAccessFile var2, int var3) throws IOException {
      if ((var3 & 2) != 0) {
         logger.finer("Attempting to read id3v1tags");

         try {
            ID3v11Tag var4 = new ID3v11Tag(var2, var1.getName());
            this.id3v1tag = var4;
         } catch (TagNotFoundException var6) {
            logger.config("No ids3v11 tag found");
         }

         try {
            if (this.id3v1tag == null) {
               ID3v1Tag var7 = new ID3v1Tag(var2, var1.getName());
               this.id3v1tag = var7;
            }
         } catch (TagNotFoundException var5) {
            logger.config("No id3v1 tag found");
         }
      }
   }

   private void readV2Tag(File param1, int param2, int param3) throws IOException, TagException {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: iload 3
      // 001: bipush 10
      // 003: if_icmplt 1a8
      // 006: getstatic org/jaudiotagger/audio/mp3/MP3File.logger Ljava/util/logging/Logger;
      // 009: ldc_w "Attempting to read id3v2tags"
      // 00c: invokevirtual java/util/logging/Logger.finer (Ljava/lang/String;)V
      // 00f: aconst_null
      // 010: astore 6
      // 012: aconst_null
      // 013: astore 4
      // 015: aconst_null
      // 016: astore 8
      // 018: aconst_null
      // 019: astore 7
      // 01b: new java/io/FileInputStream
      // 01e: astore 5
      // 020: aload 5
      // 022: aload 1
      // 023: invokespecial java/io/FileInputStream.<init> (Ljava/io/File;)V
      // 026: aload 6
      // 028: astore 4
      // 02a: aload 5
      // 02c: astore 6
      // 02e: aload 8
      // 030: astore 7
      // 032: aload 5
      // 034: invokevirtual java/io/FileInputStream.getChannel ()Ljava/nio/channels/FileChannel;
      // 037: astore 8
      // 039: aload 8
      // 03b: astore 4
      // 03d: aload 5
      // 03f: astore 6
      // 041: aload 8
      // 043: astore 7
      // 045: aload 8
      // 047: getstatic java/nio/channels/FileChannel$MapMode.READ_ONLY Ljava/nio/channels/FileChannel$MapMode;
      // 04a: lconst_0
      // 04b: iload 3
      // 04c: i2l
      // 04d: invokevirtual java/nio/channels/FileChannel.map (Ljava/nio/channels/FileChannel$MapMode;JJ)Ljava/nio/MappedByteBuffer;
      // 050: astore 9
      // 052: aload 5
      // 054: astore 6
      // 056: aload 9
      // 058: astore 4
      // 05a: aload 8
      // 05c: ifnull 06c
      // 05f: aload 8
      // 061: invokevirtual java/nio/channels/FileChannel.close ()V
      // 064: aload 9
      // 066: astore 4
      // 068: aload 5
      // 06a: astore 6
      // 06c: aload 6
      // 06e: invokevirtual java/io/FileInputStream.close ()V
      // 071: goto 0bd
      // 074: astore 1
      // 075: aconst_null
      // 076: astore 6
      // 078: goto 192
      // 07b: astore 4
      // 07d: aconst_null
      // 07e: astore 5
      // 080: aload 7
      // 082: astore 4
      // 084: aload 5
      // 086: astore 6
      // 088: iload 3
      // 089: invokestatic java/nio/ByteBuffer.allocate (I)Ljava/nio/ByteBuffer;
      // 08c: astore 8
      // 08e: aload 7
      // 090: astore 4
      // 092: aload 5
      // 094: astore 6
      // 096: aload 7
      // 098: aload 8
      // 09a: lconst_0
      // 09b: invokevirtual java/nio/channels/FileChannel.read (Ljava/nio/ByteBuffer;J)I
      // 09e: pop
      // 09f: aload 7
      // 0a1: ifnull 0a9
      // 0a4: aload 7
      // 0a6: invokevirtual java/nio/channels/FileChannel.close ()V
      // 0a9: aload 8
      // 0ab: astore 4
      // 0ad: aload 5
      // 0af: ifnull 0bd
      // 0b2: aload 5
      // 0b4: astore 6
      // 0b6: aload 8
      // 0b8: astore 4
      // 0ba: goto 06c
      // 0bd: aload 4
      // 0bf: invokevirtual java/nio/ByteBuffer.rewind ()Ljava/nio/Buffer;
      // 0c2: pop
      // 0c3: iload 2
      // 0c4: bipush 4
      // 0c5: iand
      // 0c6: ifeq 14b
      // 0c9: getstatic org/jaudiotagger/audio/mp3/MP3File.logger Ljava/util/logging/Logger;
      // 0cc: ldc_w "Attempting to read id3v2tags"
      // 0cf: invokevirtual java/util/logging/Logger.config (Ljava/lang/String;)V
      // 0d2: new org/jaudiotagger/tag/id3/ID3v24Tag
      // 0d5: astore 5
      // 0d7: aload 5
      // 0d9: aload 4
      // 0db: aload 1
      // 0dc: invokevirtual java/io/File.getName ()Ljava/lang/String;
      // 0df: invokespecial org/jaudiotagger/tag/id3/ID3v24Tag.<init> (Ljava/nio/ByteBuffer;Ljava/lang/String;)V
      // 0e2: aload 0
      // 0e3: aload 5
      // 0e5: invokevirtual org/jaudiotagger/audio/mp3/MP3File.setID3v2Tag (Lorg/jaudiotagger/tag/id3/AbstractID3v2Tag;)V
      // 0e8: goto 0f6
      // 0eb: astore 5
      // 0ed: getstatic org/jaudiotagger/audio/mp3/MP3File.logger Ljava/util/logging/Logger;
      // 0f0: ldc_w "No id3v24 tag found"
      // 0f3: invokevirtual java/util/logging/Logger.config (Ljava/lang/String;)V
      // 0f6: aload 0
      // 0f7: getfield org/jaudiotagger/audio/mp3/MP3File.id3v2tag Lorg/jaudiotagger/tag/id3/AbstractID3v2Tag;
      // 0fa: ifnonnull 121
      // 0fd: new org/jaudiotagger/tag/id3/ID3v23Tag
      // 100: astore 5
      // 102: aload 5
      // 104: aload 4
      // 106: aload 1
      // 107: invokevirtual java/io/File.getName ()Ljava/lang/String;
      // 10a: invokespecial org/jaudiotagger/tag/id3/ID3v23Tag.<init> (Ljava/nio/ByteBuffer;Ljava/lang/String;)V
      // 10d: aload 0
      // 10e: aload 5
      // 110: invokevirtual org/jaudiotagger/audio/mp3/MP3File.setID3v2Tag (Lorg/jaudiotagger/tag/id3/AbstractID3v2Tag;)V
      // 113: goto 121
      // 116: astore 5
      // 118: getstatic org/jaudiotagger/audio/mp3/MP3File.logger Ljava/util/logging/Logger;
      // 11b: ldc_w "No id3v23 tag found"
      // 11e: invokevirtual java/util/logging/Logger.config (Ljava/lang/String;)V
      // 121: aload 0
      // 122: getfield org/jaudiotagger/audio/mp3/MP3File.id3v2tag Lorg/jaudiotagger/tag/id3/AbstractID3v2Tag;
      // 125: ifnonnull 14b
      // 128: new org/jaudiotagger/tag/id3/ID3v22Tag
      // 12b: astore 5
      // 12d: aload 5
      // 12f: aload 4
      // 131: aload 1
      // 132: invokevirtual java/io/File.getName ()Ljava/lang/String;
      // 135: invokespecial org/jaudiotagger/tag/id3/ID3v22Tag.<init> (Ljava/nio/ByteBuffer;Ljava/lang/String;)V
      // 138: aload 0
      // 139: aload 5
      // 13b: invokevirtual org/jaudiotagger/audio/mp3/MP3File.setID3v2Tag (Lorg/jaudiotagger/tag/id3/AbstractID3v2Tag;)V
      // 13e: goto 14b
      // 141: astore 1
      // 142: getstatic org/jaudiotagger/audio/mp3/MP3File.logger Ljava/util/logging/Logger;
      // 145: ldc_w "No id3v22 tag found"
      // 148: invokevirtual java/util/logging/Logger.config (Ljava/lang/String;)V
      // 14b: aload 4
      // 14d: invokevirtual java/nio/ByteBuffer.clear ()Ljava/nio/Buffer;
      // 150: pop
      // 151: aload 4
      // 153: ifnull 1ce
      // 156: aload 4
      // 158: invokevirtual java/nio/ByteBuffer.isDirect ()Z
      // 15b: ifeq 1ce
      // 15e: aload 4
      // 160: checkcast sun/nio/ch/DirectBuffer
      // 163: invokeinterface sun/nio/ch/DirectBuffer.cleaner ()Lsun/misc/Cleaner; 1
      // 168: invokevirtual sun/misc/Cleaner.clean ()V
      // 16b: goto 1ce
      // 16e: astore 1
      // 16f: aload 4
      // 171: invokevirtual java/nio/ByteBuffer.clear ()Ljava/nio/Buffer;
      // 174: pop
      // 175: aload 4
      // 177: ifnull 18f
      // 17a: aload 4
      // 17c: invokevirtual java/nio/ByteBuffer.isDirect ()Z
      // 17f: ifeq 18f
      // 182: aload 4
      // 184: checkcast sun/nio/ch/DirectBuffer
      // 187: invokeinterface sun/nio/ch/DirectBuffer.cleaner ()Lsun/misc/Cleaner; 1
      // 18c: invokevirtual sun/misc/Cleaner.clean ()V
      // 18f: aload 1
      // 190: athrow
      // 191: astore 1
      // 192: aload 4
      // 194: ifnull 19c
      // 197: aload 4
      // 199: invokevirtual java/nio/channels/FileChannel.close ()V
      // 19c: aload 6
      // 19e: ifnull 1a6
      // 1a1: aload 6
      // 1a3: invokevirtual java/io/FileInputStream.close ()V
      // 1a6: aload 1
      // 1a7: athrow
      // 1a8: getstatic org/jaudiotagger/audio/mp3/MP3File.logger Ljava/util/logging/Logger;
      // 1ab: astore 1
      // 1ac: new java/lang/StringBuilder
      // 1af: dup
      // 1b0: invokespecial java/lang/StringBuilder.<init> ()V
      // 1b3: astore 4
      // 1b5: aload 4
      // 1b7: ldc_w "Not enough room for valid id3v2 tag:"
      // 1ba: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 1bd: pop
      // 1be: aload 4
      // 1c0: iload 3
      // 1c1: invokevirtual java/lang/StringBuilder.append (I)Ljava/lang/StringBuilder;
      // 1c4: pop
      // 1c5: aload 1
      // 1c6: aload 4
      // 1c8: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 1cb: invokevirtual java/util/logging/Logger.config (Ljava/lang/String;)V
      // 1ce: return
      // 1cf: astore 4
      // 1d1: goto 080
   }

   @Override
   public void commit() throws CannotWriteException {
      try {
         this.save();
      } catch (IOException var2) {
         throw new CannotWriteException(var2);
      } catch (TagException var3) {
         throw new CannotWriteException(var3);
      }
   }

   public Tag convertTag(Tag var1, ID3V2Version var2) {
      if (var1 instanceof ID3v24Tag) {
         int var3 = <unrepresentable>.$SwitchMap$org$jaudiotagger$tag$reference$ID3V2Version[var2.ordinal()];
         if (var3 == 1) {
            return new ID3v22Tag((ID3v24Tag)var1);
         }

         if (var3 == 2) {
            return new ID3v23Tag((ID3v24Tag)var1);
         }
      } else if (var1 instanceof ID3v23Tag) {
         int var4 = <unrepresentable>.$SwitchMap$org$jaudiotagger$tag$reference$ID3V2Version[var2.ordinal()];
         if (var4 == 1) {
            return new ID3v22Tag((ID3v23Tag)var1);
         }

         if (var4 == 3) {
            return new ID3v24Tag((ID3v23Tag)var1);
         }
      } else if (var1 instanceof ID3v22Tag) {
         int var5 = <unrepresentable>.$SwitchMap$org$jaudiotagger$tag$reference$ID3V2Version[var2.ordinal()];
         if (var5 == 2) {
            return new ID3v23Tag((ID3v22Tag)var1);
         }

         if (var5 == 3) {
            return new ID3v24Tag((ID3v22Tag)var1);
         }
      }

      return var1;
   }

   @Override
   public Tag createDefaultTag() {
      if (TagOptionSingleton.getInstance().getID3V2Version() == ID3V2Version.ID3_V24) {
         return new ID3v24Tag();
      } else if (TagOptionSingleton.getInstance().getID3V2Version() == ID3V2Version.ID3_V23) {
         return new ID3v23Tag();
      } else {
         return (Tag)(TagOptionSingleton.getInstance().getID3V2Version() == ID3V2Version.ID3_V22 ? new ID3v22Tag() : new ID3v24Tag());
      }
   }

   public void delete(AbstractTag var1) throws FileNotFoundException, IOException {
      RandomAccessFile var2 = new RandomAccessFile(this.file, "rw");
      var1.delete(var2);
      var2.close();
      if (var1 instanceof ID3v1Tag) {
         this.id3v1tag = null;
      }

      if (var1 instanceof AbstractID3v2Tag) {
         this.id3v2tag = null;
      }
   }

   @Override
   public String displayStructureAsPlainText() {
      createPlainTextStructureFormatter();
      tagFormatter.openHeadingElement("file", this.getFile().getAbsolutePath());
      if (this.getID3v1Tag() != null) {
         this.getID3v1Tag().createStructure();
      }

      if (this.getID3v2Tag() != null) {
         this.getID3v2Tag().createStructure();
      }

      tagFormatter.closeHeadingElement("file");
      return tagFormatter.toString();
   }

   @Override
   public String displayStructureAsXML() {
      createXMLStructureFormatter();
      tagFormatter.openHeadingElement("file", this.getFile().getAbsolutePath());
      if (this.getID3v1Tag() != null) {
         this.getID3v1Tag().createStructure();
      }

      if (this.getID3v2Tag() != null) {
         this.getID3v2Tag().createStructure();
      }

      tagFormatter.closeHeadingElement("file");
      return tagFormatter.toString();
   }

   public File extractID3v2TagDataIntoFile(File var1) throws TagNotFoundException, IOException {
      int var2 = (int)((MP3AudioHeader)this.audioHeader).getMp3StartByte();
      if (var2 >= 0) {
         FileInputStream var5 = new FileInputStream(this.file);
         FileChannel var3 = var5.getChannel();
         ByteBuffer var4 = ByteBuffer.allocate(var2);
         var3.read(var4);
         FileOutputStream var6 = new FileOutputStream(var1);
         var6.write(var4.array());
         var6.close();
         var3.close();
         var5.close();
         return var1;
      } else {
         throw new TagNotFoundException("There is no ID3v2Tag data in this file");
      }
   }

   public ID3v1Tag getID3v1Tag() {
      return this.id3v1tag;
   }

   public AbstractID3v2Tag getID3v2Tag() {
      return this.id3v2tag;
   }

   public ID3v24Tag getID3v2TagAsv24() {
      return this.id3v2Asv24tag;
   }

   public MP3AudioHeader getMP3AudioHeader() {
      return (MP3AudioHeader)this.getAudioHeader();
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   public long getMP3StartByte(File var1) throws InvalidAudioFrameException, IOException {
      InvalidAudioFrameException var16;
      label38: {
         label40: {
            long var2;
            MP3AudioHeader var4;
            try {
               var2 = AbstractID3v2Tag.getV2TagSizeIfExists(var1);
               var4 = new MP3AudioHeader(var1, var2);
            } catch (InvalidAudioFrameException var10) {
               var16 = var10;
               boolean var17 = false;
               break label38;
            } catch (IOException var11) {
               var10000 = var11;
               boolean var10001 = false;
               break label40;
            }

            MP3AudioHeader var12 = var4;

            try {
               if (var2 != var4.getMp3StartByte()) {
                  Logger var13 = logger;
                  StringBuilder var5 = new StringBuilder();
                  var5.append("First header found after tag:");
                  var5.append(var4);
                  var13.config(var5.toString());
                  var12 = this.checkAudioStart(var2, var4);
               }
            } catch (InvalidAudioFrameException var8) {
               var16 = var8;
               boolean var19 = false;
               break label38;
            } catch (IOException var9) {
               var10000 = var9;
               boolean var18 = false;
               break label40;
            }

            try {
               return var12.getMp3StartByte();
            } catch (InvalidAudioFrameException var6) {
               var16 = var6;
               boolean var21 = false;
               break label38;
            } catch (IOException var7) {
               var10000 = var7;
               boolean var20 = false;
            }
         }

         IOException var14 = var10000;
         throw var14;
      }

      InvalidAudioFrameException var15 = var16;
      throw var15;
   }

   @Override
   public Tag getTagAndConvertOrCreateAndSetDefault() {
      Tag var1 = this.convertTag(this.getTagOrCreateDefault(), TagOptionSingleton.getInstance().getID3V2Version());
      this.setTag(var1);
      return var1;
   }

   @Override
   public Tag getTagOrCreateDefault() {
      AbstractID3v2Tag var2 = this.getID3v2Tag();
      Object var1 = var2;
      if (var2 == null) {
         var1 = this.createDefaultTag();
      }

      return (Tag)var1;
   }

   public boolean hasID3v1Tag() {
      boolean var1;
      if (this.id3v1tag != null) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public boolean hasID3v2Tag() {
      boolean var1;
      if (this.id3v2tag != null) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public void precheck(File var1) throws IOException {
      if (var1.exists()) {
         if (var1.canWrite()) {
            if (var1.length() <= 150L) {
               logger.severe(ErrorMessage.GENERAL_WRITE_FAILED_BECAUSE_FILE_IS_TOO_SMALL.getMsg(var1.getName()));
               throw new IOException(ErrorMessage.GENERAL_WRITE_FAILED_BECAUSE_FILE_IS_TOO_SMALL.getMsg(var1.getName()));
            }
         } else {
            logger.severe(ErrorMessage.GENERAL_WRITE_FAILED.getMsg(var1.getName()));
            throw new IOException(ErrorMessage.GENERAL_WRITE_FAILED.getMsg(var1.getName()));
         }
      } else {
         logger.severe(ErrorMessage.GENERAL_WRITE_FAILED_BECAUSE_FILE_NOT_FOUND.getMsg(var1.getName()));
         throw new IOException(ErrorMessage.GENERAL_WRITE_FAILED_BECAUSE_FILE_NOT_FOUND.getMsg(var1.getName()));
      }
   }

   public void save() throws IOException, TagException {
      this.save(this.file);
   }

   public void save(File param1) throws IOException {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: aload 1
      // 001: invokevirtual java/io/File.getAbsoluteFile ()Ljava/io/File;
      // 004: astore 16
      // 006: getstatic org/jaudiotagger/audio/mp3/MP3File.logger Ljava/util/logging/Logger;
      // 009: astore 7
      // 00b: new java/lang/StringBuilder
      // 00e: dup
      // 00f: invokespecial java/lang/StringBuilder.<init> ()V
      // 012: astore 1
      // 013: aload 1
      // 014: ldc_w "Saving  : "
      // 017: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 01a: pop
      // 01b: aload 1
      // 01c: aload 16
      // 01e: invokevirtual java/io/File.getPath ()Ljava/lang/String;
      // 021: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 024: pop
      // 025: aload 7
      // 027: aload 1
      // 028: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 02b: invokevirtual java/util/logging/Logger.config (Ljava/lang/String;)V
      // 02e: aload 0
      // 02f: aload 16
      // 031: invokevirtual org/jaudiotagger/audio/mp3/MP3File.precheck (Ljava/io/File;)V
      // 034: aconst_null
      // 035: astore 13
      // 037: aconst_null
      // 038: astore 15
      // 03a: aconst_null
      // 03b: astore 12
      // 03d: aconst_null
      // 03e: astore 14
      // 040: aconst_null
      // 041: astore 7
      // 043: aload 13
      // 045: astore 8
      // 047: aload 15
      // 049: astore 11
      // 04b: aload 12
      // 04d: astore 10
      // 04f: aload 14
      // 051: astore 9
      // 053: invokestatic org/jaudiotagger/tag/TagOptionSingleton.getInstance ()Lorg/jaudiotagger/tag/TagOptionSingleton;
      // 056: invokevirtual org/jaudiotagger/tag/TagOptionSingleton.isId3v2Save ()Z
      // 059: istore 6
      // 05b: aload 7
      // 05d: astore 1
      // 05e: iload 6
      // 060: ifeq 37f
      // 063: aload 13
      // 065: astore 8
      // 067: aload 15
      // 069: astore 11
      // 06b: aload 12
      // 06d: astore 10
      // 06f: aload 14
      // 071: astore 9
      // 073: aload 0
      // 074: getfield org/jaudiotagger/audio/mp3/MP3File.id3v2tag Lorg/jaudiotagger/tag/id3/AbstractID3v2Tag;
      // 077: ifnonnull 204
      // 07a: aload 13
      // 07c: astore 8
      // 07e: aload 15
      // 080: astore 11
      // 082: aload 12
      // 084: astore 10
      // 086: aload 14
      // 088: astore 9
      // 08a: new java/io/RandomAccessFile
      // 08d: astore 7
      // 08f: aload 13
      // 091: astore 8
      // 093: aload 15
      // 095: astore 11
      // 097: aload 12
      // 099: astore 10
      // 09b: aload 14
      // 09d: astore 9
      // 09f: aload 7
      // 0a1: aload 16
      // 0a3: ldc_w "rw"
      // 0a6: invokespecial java/io/RandomAccessFile.<init> (Ljava/io/File;Ljava/lang/String;)V
      // 0a9: aload 7
      // 0ab: astore 8
      // 0ad: aload 7
      // 0af: astore 9
      // 0b1: aload 7
      // 0b3: astore 10
      // 0b5: aload 7
      // 0b7: astore 1
      // 0b8: new org/jaudiotagger/tag/id3/ID3v24Tag
      // 0bb: astore 11
      // 0bd: aload 7
      // 0bf: astore 8
      // 0c1: aload 7
      // 0c3: astore 9
      // 0c5: aload 7
      // 0c7: astore 10
      // 0c9: aload 7
      // 0cb: astore 1
      // 0cc: aload 11
      // 0ce: invokespecial org/jaudiotagger/tag/id3/ID3v24Tag.<init> ()V
      // 0d1: aload 7
      // 0d3: astore 8
      // 0d5: aload 7
      // 0d7: astore 9
      // 0d9: aload 7
      // 0db: astore 10
      // 0dd: aload 7
      // 0df: astore 1
      // 0e0: aload 11
      // 0e2: aload 7
      // 0e4: invokevirtual org/jaudiotagger/tag/id3/ID3v24Tag.delete (Ljava/io/RandomAccessFile;)V
      // 0e7: aload 7
      // 0e9: astore 8
      // 0eb: aload 7
      // 0ed: astore 9
      // 0ef: aload 7
      // 0f1: astore 10
      // 0f3: aload 7
      // 0f5: astore 1
      // 0f6: new org/jaudiotagger/tag/id3/ID3v23Tag
      // 0f9: astore 11
      // 0fb: aload 7
      // 0fd: astore 8
      // 0ff: aload 7
      // 101: astore 9
      // 103: aload 7
      // 105: astore 10
      // 107: aload 7
      // 109: astore 1
      // 10a: aload 11
      // 10c: invokespecial org/jaudiotagger/tag/id3/ID3v23Tag.<init> ()V
      // 10f: aload 7
      // 111: astore 8
      // 113: aload 7
      // 115: astore 9
      // 117: aload 7
      // 119: astore 10
      // 11b: aload 7
      // 11d: astore 1
      // 11e: aload 11
      // 120: aload 7
      // 122: invokevirtual org/jaudiotagger/tag/id3/ID3v23Tag.delete (Ljava/io/RandomAccessFile;)V
      // 125: aload 7
      // 127: astore 8
      // 129: aload 7
      // 12b: astore 9
      // 12d: aload 7
      // 12f: astore 10
      // 131: aload 7
      // 133: astore 1
      // 134: new org/jaudiotagger/tag/id3/ID3v22Tag
      // 137: astore 11
      // 139: aload 7
      // 13b: astore 8
      // 13d: aload 7
      // 13f: astore 9
      // 141: aload 7
      // 143: astore 10
      // 145: aload 7
      // 147: astore 1
      // 148: aload 11
      // 14a: invokespecial org/jaudiotagger/tag/id3/ID3v22Tag.<init> ()V
      // 14d: aload 7
      // 14f: astore 8
      // 151: aload 7
      // 153: astore 9
      // 155: aload 7
      // 157: astore 10
      // 159: aload 7
      // 15b: astore 1
      // 15c: aload 11
      // 15e: aload 7
      // 160: invokevirtual org/jaudiotagger/tag/id3/ID3v22Tag.delete (Ljava/io/RandomAccessFile;)V
      // 163: aload 7
      // 165: astore 8
      // 167: aload 7
      // 169: astore 9
      // 16b: aload 7
      // 16d: astore 10
      // 16f: aload 7
      // 171: astore 1
      // 172: getstatic org/jaudiotagger/audio/mp3/MP3File.logger Ljava/util/logging/Logger;
      // 175: astore 12
      // 177: aload 7
      // 179: astore 8
      // 17b: aload 7
      // 17d: astore 9
      // 17f: aload 7
      // 181: astore 10
      // 183: aload 7
      // 185: astore 1
      // 186: new java/lang/StringBuilder
      // 189: astore 11
      // 18b: aload 7
      // 18d: astore 8
      // 18f: aload 7
      // 191: astore 9
      // 193: aload 7
      // 195: astore 10
      // 197: aload 7
      // 199: astore 1
      // 19a: aload 11
      // 19c: invokespecial java/lang/StringBuilder.<init> ()V
      // 19f: aload 7
      // 1a1: astore 8
      // 1a3: aload 7
      // 1a5: astore 9
      // 1a7: aload 7
      // 1a9: astore 10
      // 1ab: aload 7
      // 1ad: astore 1
      // 1ae: aload 11
      // 1b0: ldc_w "Deleting ID3v2 tag:"
      // 1b3: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 1b6: pop
      // 1b7: aload 7
      // 1b9: astore 8
      // 1bb: aload 7
      // 1bd: astore 9
      // 1bf: aload 7
      // 1c1: astore 10
      // 1c3: aload 7
      // 1c5: astore 1
      // 1c6: aload 11
      // 1c8: aload 16
      // 1ca: invokevirtual java/io/File.getName ()Ljava/lang/String;
      // 1cd: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 1d0: pop
      // 1d1: aload 7
      // 1d3: astore 8
      // 1d5: aload 7
      // 1d7: astore 9
      // 1d9: aload 7
      // 1db: astore 10
      // 1dd: aload 7
      // 1df: astore 1
      // 1e0: aload 12
      // 1e2: aload 11
      // 1e4: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 1e7: invokevirtual java/util/logging/Logger.config (Ljava/lang/String;)V
      // 1ea: aload 7
      // 1ec: astore 8
      // 1ee: aload 7
      // 1f0: astore 9
      // 1f2: aload 7
      // 1f4: astore 10
      // 1f6: aload 7
      // 1f8: astore 1
      // 1f9: aload 7
      // 1fb: invokevirtual java/io/RandomAccessFile.close ()V
      // 1fe: aload 7
      // 200: astore 1
      // 201: goto 37f
      // 204: aload 13
      // 206: astore 8
      // 208: aload 15
      // 20a: astore 11
      // 20c: aload 12
      // 20e: astore 10
      // 210: aload 14
      // 212: astore 9
      // 214: getstatic org/jaudiotagger/audio/mp3/MP3File.logger Ljava/util/logging/Logger;
      // 217: astore 17
      // 219: aload 13
      // 21b: astore 8
      // 21d: aload 15
      // 21f: astore 11
      // 221: aload 12
      // 223: astore 10
      // 225: aload 14
      // 227: astore 9
      // 229: new java/lang/StringBuilder
      // 22c: astore 1
      // 22d: aload 13
      // 22f: astore 8
      // 231: aload 15
      // 233: astore 11
      // 235: aload 12
      // 237: astore 10
      // 239: aload 14
      // 23b: astore 9
      // 23d: aload 1
      // 23e: invokespecial java/lang/StringBuilder.<init> ()V
      // 241: aload 13
      // 243: astore 8
      // 245: aload 15
      // 247: astore 11
      // 249: aload 12
      // 24b: astore 10
      // 24d: aload 14
      // 24f: astore 9
      // 251: aload 1
      // 252: ldc_w "Writing ID3v2 tag:"
      // 255: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 258: pop
      // 259: aload 13
      // 25b: astore 8
      // 25d: aload 15
      // 25f: astore 11
      // 261: aload 12
      // 263: astore 10
      // 265: aload 14
      // 267: astore 9
      // 269: aload 1
      // 26a: aload 16
      // 26c: invokevirtual java/io/File.getName ()Ljava/lang/String;
      // 26f: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 272: pop
      // 273: aload 13
      // 275: astore 8
      // 277: aload 15
      // 279: astore 11
      // 27b: aload 12
      // 27d: astore 10
      // 27f: aload 14
      // 281: astore 9
      // 283: aload 17
      // 285: aload 1
      // 286: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 289: invokevirtual java/util/logging/Logger.config (Ljava/lang/String;)V
      // 28c: aload 13
      // 28e: astore 8
      // 290: aload 15
      // 292: astore 11
      // 294: aload 12
      // 296: astore 10
      // 298: aload 14
      // 29a: astore 9
      // 29c: aload 0
      // 29d: invokevirtual org/jaudiotagger/audio/mp3/MP3File.getAudioHeader ()Lorg/jaudiotagger/audio/AudioHeader;
      // 2a0: checkcast org/jaudiotagger/audio/mp3/MP3AudioHeader
      // 2a3: astore 17
      // 2a5: aload 13
      // 2a7: astore 8
      // 2a9: aload 15
      // 2ab: astore 11
      // 2ad: aload 12
      // 2af: astore 10
      // 2b1: aload 14
      // 2b3: astore 9
      // 2b5: aload 17
      // 2b7: invokevirtual org/jaudiotagger/audio/mp3/MP3AudioHeader.getMp3StartByte ()J
      // 2ba: lstore 4
      // 2bc: aload 13
      // 2be: astore 8
      // 2c0: aload 15
      // 2c2: astore 11
      // 2c4: aload 12
      // 2c6: astore 10
      // 2c8: aload 14
      // 2ca: astore 9
      // 2cc: aload 0
      // 2cd: getfield org/jaudiotagger/audio/mp3/MP3File.id3v2tag Lorg/jaudiotagger/tag/id3/AbstractID3v2Tag;
      // 2d0: aload 16
      // 2d2: lload 4
      // 2d4: invokevirtual org/jaudiotagger/tag/id3/AbstractID3v2Tag.write (Ljava/io/File;J)J
      // 2d7: lstore 2
      // 2d8: aload 7
      // 2da: astore 1
      // 2db: lload 4
      // 2dd: lload 2
      // 2de: lcmp
      // 2df: ifeq 37f
      // 2e2: aload 13
      // 2e4: astore 8
      // 2e6: aload 15
      // 2e8: astore 11
      // 2ea: aload 12
      // 2ec: astore 10
      // 2ee: aload 14
      // 2f0: astore 9
      // 2f2: getstatic org/jaudiotagger/audio/mp3/MP3File.logger Ljava/util/logging/Logger;
      // 2f5: astore 18
      // 2f7: aload 13
      // 2f9: astore 8
      // 2fb: aload 15
      // 2fd: astore 11
      // 2ff: aload 12
      // 301: astore 10
      // 303: aload 14
      // 305: astore 9
      // 307: new java/lang/StringBuilder
      // 30a: astore 1
      // 30b: aload 13
      // 30d: astore 8
      // 30f: aload 15
      // 311: astore 11
      // 313: aload 12
      // 315: astore 10
      // 317: aload 14
      // 319: astore 9
      // 31b: aload 1
      // 31c: invokespecial java/lang/StringBuilder.<init> ()V
      // 31f: aload 13
      // 321: astore 8
      // 323: aload 15
      // 325: astore 11
      // 327: aload 12
      // 329: astore 10
      // 32b: aload 14
      // 32d: astore 9
      // 32f: aload 1
      // 330: ldc_w "New mp3 start byte: "
      // 333: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 336: pop
      // 337: aload 13
      // 339: astore 8
      // 33b: aload 15
      // 33d: astore 11
      // 33f: aload 12
      // 341: astore 10
      // 343: aload 14
      // 345: astore 9
      // 347: aload 1
      // 348: lload 2
      // 349: invokevirtual java/lang/StringBuilder.append (J)Ljava/lang/StringBuilder;
      // 34c: pop
      // 34d: aload 13
      // 34f: astore 8
      // 351: aload 15
      // 353: astore 11
      // 355: aload 12
      // 357: astore 10
      // 359: aload 14
      // 35b: astore 9
      // 35d: aload 18
      // 35f: aload 1
      // 360: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 363: invokevirtual java/util/logging/Logger.config (Ljava/lang/String;)V
      // 366: aload 13
      // 368: astore 8
      // 36a: aload 15
      // 36c: astore 11
      // 36e: aload 12
      // 370: astore 10
      // 372: aload 14
      // 374: astore 9
      // 376: aload 17
      // 378: lload 2
      // 379: invokevirtual org/jaudiotagger/audio/mp3/MP3AudioHeader.setMp3StartByte (J)V
      // 37c: aload 7
      // 37e: astore 1
      // 37f: aload 1
      // 380: astore 8
      // 382: aload 1
      // 383: astore 11
      // 385: aload 1
      // 386: astore 10
      // 388: aload 1
      // 389: astore 9
      // 38b: new java/io/RandomAccessFile
      // 38e: astore 7
      // 390: aload 1
      // 391: astore 8
      // 393: aload 1
      // 394: astore 11
      // 396: aload 1
      // 397: astore 10
      // 399: aload 1
      // 39a: astore 9
      // 39c: aload 7
      // 39e: aload 16
      // 3a0: ldc_w "rw"
      // 3a3: invokespecial java/io/RandomAccessFile.<init> (Ljava/io/File;Ljava/lang/String;)V
      // 3a6: aload 7
      // 3a8: astore 8
      // 3aa: aload 7
      // 3ac: astore 9
      // 3ae: aload 7
      // 3b0: astore 10
      // 3b2: aload 7
      // 3b4: astore 1
      // 3b5: invokestatic org/jaudiotagger/tag/TagOptionSingleton.getInstance ()Lorg/jaudiotagger/tag/TagOptionSingleton;
      // 3b8: invokevirtual org/jaudiotagger/tag/TagOptionSingleton.isLyrics3Save ()Z
      // 3bb: ifeq 3ee
      // 3be: aload 7
      // 3c0: astore 8
      // 3c2: aload 7
      // 3c4: astore 9
      // 3c6: aload 7
      // 3c8: astore 10
      // 3ca: aload 7
      // 3cc: astore 1
      // 3cd: aload 0
      // 3ce: getfield org/jaudiotagger/audio/mp3/MP3File.lyrics3tag Lorg/jaudiotagger/tag/lyrics3/AbstractLyrics3;
      // 3d1: astore 11
      // 3d3: aload 11
      // 3d5: ifnull 3ee
      // 3d8: aload 7
      // 3da: astore 8
      // 3dc: aload 7
      // 3de: astore 9
      // 3e0: aload 7
      // 3e2: astore 10
      // 3e4: aload 7
      // 3e6: astore 1
      // 3e7: aload 11
      // 3e9: aload 7
      // 3eb: invokevirtual org/jaudiotagger/tag/lyrics3/AbstractLyrics3.write (Ljava/io/RandomAccessFile;)V
      // 3ee: aload 7
      // 3f0: astore 8
      // 3f2: aload 7
      // 3f4: astore 9
      // 3f6: aload 7
      // 3f8: astore 10
      // 3fa: aload 7
      // 3fc: astore 1
      // 3fd: invokestatic org/jaudiotagger/tag/TagOptionSingleton.getInstance ()Lorg/jaudiotagger/tag/TagOptionSingleton;
      // 400: invokevirtual org/jaudiotagger/tag/TagOptionSingleton.isId3v1Save ()Z
      // 403: ifeq 4bd
      // 406: aload 7
      // 408: astore 8
      // 40a: aload 7
      // 40c: astore 9
      // 40e: aload 7
      // 410: astore 10
      // 412: aload 7
      // 414: astore 1
      // 415: getstatic org/jaudiotagger/audio/mp3/MP3File.logger Ljava/util/logging/Logger;
      // 418: ldc_w "Processing ID3v1"
      // 41b: invokevirtual java/util/logging/Logger.config (Ljava/lang/String;)V
      // 41e: aload 7
      // 420: astore 8
      // 422: aload 7
      // 424: astore 9
      // 426: aload 7
      // 428: astore 10
      // 42a: aload 7
      // 42c: astore 1
      // 42d: aload 0
      // 42e: getfield org/jaudiotagger/audio/mp3/MP3File.id3v1tag Lorg/jaudiotagger/tag/id3/ID3v1Tag;
      // 431: ifnonnull 48d
      // 434: aload 7
      // 436: astore 8
      // 438: aload 7
      // 43a: astore 9
      // 43c: aload 7
      // 43e: astore 10
      // 440: aload 7
      // 442: astore 1
      // 443: getstatic org/jaudiotagger/audio/mp3/MP3File.logger Ljava/util/logging/Logger;
      // 446: ldc_w "Deleting ID3v1"
      // 449: invokevirtual java/util/logging/Logger.config (Ljava/lang/String;)V
      // 44c: aload 7
      // 44e: astore 8
      // 450: aload 7
      // 452: astore 9
      // 454: aload 7
      // 456: astore 10
      // 458: aload 7
      // 45a: astore 1
      // 45b: new org/jaudiotagger/tag/id3/ID3v1Tag
      // 45e: astore 11
      // 460: aload 7
      // 462: astore 8
      // 464: aload 7
      // 466: astore 9
      // 468: aload 7
      // 46a: astore 10
      // 46c: aload 7
      // 46e: astore 1
      // 46f: aload 11
      // 471: invokespecial org/jaudiotagger/tag/id3/ID3v1Tag.<init> ()V
      // 474: aload 7
      // 476: astore 8
      // 478: aload 7
      // 47a: astore 9
      // 47c: aload 7
      // 47e: astore 10
      // 480: aload 7
      // 482: astore 1
      // 483: aload 11
      // 485: aload 7
      // 487: invokevirtual org/jaudiotagger/tag/id3/ID3v1Tag.delete (Ljava/io/RandomAccessFile;)V
      // 48a: goto 4bd
      // 48d: aload 7
      // 48f: astore 8
      // 491: aload 7
      // 493: astore 9
      // 495: aload 7
      // 497: astore 10
      // 499: aload 7
      // 49b: astore 1
      // 49c: getstatic org/jaudiotagger/audio/mp3/MP3File.logger Ljava/util/logging/Logger;
      // 49f: ldc_w "Saving ID3v1"
      // 4a2: invokevirtual java/util/logging/Logger.config (Ljava/lang/String;)V
      // 4a5: aload 7
      // 4a7: astore 8
      // 4a9: aload 7
      // 4ab: astore 9
      // 4ad: aload 7
      // 4af: astore 10
      // 4b1: aload 7
      // 4b3: astore 1
      // 4b4: aload 0
      // 4b5: getfield org/jaudiotagger/audio/mp3/MP3File.id3v1tag Lorg/jaudiotagger/tag/id3/ID3v1Tag;
      // 4b8: aload 7
      // 4ba: invokevirtual org/jaudiotagger/tag/id3/ID3v1Tag.write (Ljava/io/RandomAccessFile;)V
      // 4bd: aload 7
      // 4bf: invokevirtual java/io/RandomAccessFile.close ()V
      // 4c2: return
      // 4c3: astore 7
      // 4c5: goto 4df
      // 4c8: astore 7
      // 4ca: goto 513
      // 4cd: astore 1
      // 4ce: aload 10
      // 4d0: astore 9
      // 4d2: goto 54d
      // 4d5: astore 1
      // 4d6: goto 573
      // 4d9: astore 7
      // 4db: aload 11
      // 4dd: astore 8
      // 4df: aload 8
      // 4e1: astore 1
      // 4e2: getstatic org/jaudiotagger/audio/mp3/MP3File.logger Ljava/util/logging/Logger;
      // 4e5: getstatic java/util/logging/Level.SEVERE Ljava/util/logging/Level;
      // 4e8: getstatic org/jaudiotagger/logging/ErrorMessage.GENERAL_WRITE_FAILED_BECAUSE Lorg/jaudiotagger/logging/ErrorMessage;
      // 4eb: bipush 2
      // 4ec: anewarray 156
      // 4ef: dup
      // 4f0: bipush 0
      // 4f1: aload 16
      // 4f3: invokevirtual java/io/File.getName ()Ljava/lang/String;
      // 4f6: aastore
      // 4f7: dup
      // 4f8: bipush 1
      // 4f9: aload 7
      // 4fb: invokevirtual java/lang/RuntimeException.getMessage ()Ljava/lang/String;
      // 4fe: aastore
      // 4ff: invokevirtual org/jaudiotagger/logging/ErrorMessage.getMsg ([Ljava/lang/Object;)Ljava/lang/String;
      // 502: aload 7
      // 504: invokevirtual java/util/logging/Logger.log (Ljava/util/logging/Level;Ljava/lang/String;Ljava/lang/Throwable;)V
      // 507: aload 8
      // 509: astore 1
      // 50a: aload 7
      // 50c: athrow
      // 50d: astore 7
      // 50f: aload 10
      // 511: astore 9
      // 513: aload 9
      // 515: astore 1
      // 516: getstatic org/jaudiotagger/audio/mp3/MP3File.logger Ljava/util/logging/Logger;
      // 519: getstatic java/util/logging/Level.SEVERE Ljava/util/logging/Level;
      // 51c: getstatic org/jaudiotagger/logging/ErrorMessage.GENERAL_WRITE_FAILED_BECAUSE Lorg/jaudiotagger/logging/ErrorMessage;
      // 51f: bipush 2
      // 520: anewarray 156
      // 523: dup
      // 524: bipush 0
      // 525: aload 16
      // 527: invokevirtual java/io/File.getName ()Ljava/lang/String;
      // 52a: aastore
      // 52b: dup
      // 52c: bipush 1
      // 52d: aload 7
      // 52f: invokevirtual java/io/IOException.getMessage ()Ljava/lang/String;
      // 532: aastore
      // 533: invokevirtual org/jaudiotagger/logging/ErrorMessage.getMsg ([Ljava/lang/Object;)Ljava/lang/String;
      // 536: aload 7
      // 538: invokevirtual java/util/logging/Logger.log (Ljava/util/logging/Level;Ljava/lang/String;Ljava/lang/Throwable;)V
      // 53b: aload 9
      // 53d: astore 1
      // 53e: aload 7
      // 540: athrow
      // 541: astore 7
      // 543: aload 1
      // 544: astore 8
      // 546: aload 7
      // 548: astore 1
      // 549: goto 573
      // 54c: astore 1
      // 54d: aload 9
      // 54f: astore 8
      // 551: getstatic org/jaudiotagger/audio/mp3/MP3File.logger Ljava/util/logging/Logger;
      // 554: getstatic java/util/logging/Level.SEVERE Ljava/util/logging/Level;
      // 557: getstatic org/jaudiotagger/logging/ErrorMessage.GENERAL_WRITE_FAILED_BECAUSE_FILE_NOT_FOUND Lorg/jaudiotagger/logging/ErrorMessage;
      // 55a: bipush 1
      // 55b: anewarray 156
      // 55e: dup
      // 55f: bipush 0
      // 560: aload 16
      // 562: invokevirtual java/io/File.getName ()Ljava/lang/String;
      // 565: aastore
      // 566: invokevirtual org/jaudiotagger/logging/ErrorMessage.getMsg ([Ljava/lang/Object;)Ljava/lang/String;
      // 569: aload 1
      // 56a: invokevirtual java/util/logging/Logger.log (Ljava/util/logging/Level;Ljava/lang/String;Ljava/lang/Throwable;)V
      // 56d: aload 9
      // 56f: astore 8
      // 571: aload 1
      // 572: athrow
      // 573: aload 8
      // 575: ifnull 57d
      // 578: aload 8
      // 57a: invokevirtual java/io/RandomAccessFile.close ()V
      // 57d: aload 1
      // 57e: athrow
   }

   public void setID3v1Tag(Tag var1) {
      logger.config("setting tagv1:v1 tag");
      this.id3v1tag = (ID3v1Tag)var1;
   }

   public void setID3v1Tag(AbstractTag var1) {
      logger.config("setting tagv1:abstract");
      this.id3v1tag = new ID3v11Tag(var1);
   }

   public void setID3v1Tag(ID3v1Tag var1) {
      logger.config("setting tagv1:v1 tag");
      this.id3v1tag = var1;
   }

   public void setID3v2Tag(AbstractID3v2Tag var1) {
      this.id3v2tag = var1;
      if (var1 instanceof ID3v24Tag) {
         this.id3v2Asv24tag = (ID3v24Tag)var1;
      } else {
         this.id3v2Asv24tag = new ID3v24Tag(var1);
      }
   }

   public void setID3v2Tag(AbstractTag var1) {
      this.id3v2tag = new ID3v24Tag(var1);
   }

   public void setID3v2TagOnly(AbstractID3v2Tag var1) {
      this.id3v2tag = var1;
      this.id3v2Asv24tag = null;
   }

   @Override
   public void setTag(Tag var1) {
      this.tag = var1;
      if (var1 instanceof ID3v1Tag) {
         this.setID3v1Tag((ID3v1Tag)var1);
      } else {
         this.setID3v2Tag((AbstractID3v2Tag)var1);
      }
   }
}
