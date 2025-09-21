package org.jaudiotagger.audio.asf;

import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Logger;
import org.jaudiotagger.audio.AudioFile;
import org.jaudiotagger.audio.asf.data.AsfHeader;
import org.jaudiotagger.audio.asf.data.MetadataContainer;
import org.jaudiotagger.audio.asf.data.MetadataDescriptor;
import org.jaudiotagger.audio.asf.io.AsfExtHeaderReader;
import org.jaudiotagger.audio.asf.io.AsfHeaderReader;
import org.jaudiotagger.audio.asf.io.ContentBrandingReader;
import org.jaudiotagger.audio.asf.io.ContentDescriptionReader;
import org.jaudiotagger.audio.asf.io.FileHeaderReader;
import org.jaudiotagger.audio.asf.io.LanguageListReader;
import org.jaudiotagger.audio.asf.io.MetadataReader;
import org.jaudiotagger.audio.asf.io.StreamChunkReader;
import org.jaudiotagger.audio.asf.util.TagConverter;
import org.jaudiotagger.audio.exceptions.CannotReadException;
import org.jaudiotagger.audio.exceptions.InvalidAudioFrameException;
import org.jaudiotagger.audio.exceptions.ReadOnlyFileException;
import org.jaudiotagger.audio.generic.AudioFileReader;
import org.jaudiotagger.audio.generic.GenericAudioHeader;
import org.jaudiotagger.tag.TagException;
import org.jaudiotagger.tag.asf.AsfTag;

public class AsfFileReader extends AudioFileReader {
   static final boolean $assertionsDisabled = false;
   private static final AsfHeaderReader HEADER_READER;
   private static final Logger LOGGER = Logger.getLogger("org.jaudiotagger.audio.asf");

   static {
      ArrayList var1 = new ArrayList();
      var1.add(ContentDescriptionReader.class);
      var1.add(ContentBrandingReader.class);
      var1.add(MetadataReader.class);
      var1.add(LanguageListReader.class);
      AsfExtHeaderReader var0 = new AsfExtHeaderReader(var1, true);
      var1.add(FileHeaderReader.class);
      var1.add(StreamChunkReader.class);
      AsfHeaderReader var2 = new AsfHeaderReader(var1, true);
      HEADER_READER = var2;
      var2.setExtendedHeaderReader(var0);
   }

   private boolean determineVariableBitrate(AsfHeader var1) {
      MetadataContainer var4 = var1.findExtendedContentDescription();
      boolean var3 = false;
      boolean var2 = var3;
      if (var4 != null) {
         List var5 = var4.getDescriptorsByName("IsVBR");
         var2 = var3;
         if (var5 != null) {
            var2 = var3;
            if (!var5.isEmpty()) {
               var2 = Boolean.TRUE.toString().equals(((MetadataDescriptor)var5.get(0)).getString());
            }
         }
      }

      return var2;
   }

   private GenericAudioHeader getAudioHeader(AsfHeader var1) throws CannotReadException {
      GenericAudioHeader var3 = new GenericAudioHeader();
      if (var1.getFileHeader() != null) {
         if (var1.getAudioStreamChunk() != null) {
            var3.setBitrate(var1.getAudioStreamChunk().getKbps());
            var3.setChannelNumber((int)var1.getAudioStreamChunk().getChannelCount());
            StringBuilder var4 = new StringBuilder();
            var4.append("ASF (audio): ");
            var4.append(var1.getAudioStreamChunk().getCodecDescription());
            var3.setEncodingType(var4.toString());
            boolean var2;
            if (var1.getAudioStreamChunk().getCompressionFormat() == 355L) {
               var2 = true;
            } else {
               var2 = false;
            }

            var3.setLossless(var2);
            var3.setPreciseLength(var1.getFileHeader().getPreciseDuration());
            var3.setSamplingRate((int)var1.getAudioStreamChunk().getSamplingRate());
            var3.setVariableBitRate(this.determineVariableBitrate(var1));
            var3.setBitsPerSample(var1.getAudioStreamChunk().getBitsPerSample());
            return var3;
         } else {
            throw new CannotReadException("Invalid ASF/WMA file. No audio stream contained.");
         }
      } else {
         throw new CannotReadException("Invalid ASF/WMA file. File header object not available.");
      }
   }

   private AsfTag getTag(AsfHeader var1) {
      return TagConverter.createTagOf(var1);
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   @Override
   protected GenericAudioHeader getEncodingInfo(RandomAccessFile var1) throws CannotReadException, IOException {
      var1.seek(0L);

      Exception var10000;
      label33: {
         try {
            var6 = AsfHeaderReader.readInfoHeader(var1);
         } catch (Exception var5) {
            var10000 = var5;
            boolean var10001 = false;
            break label33;
         }

         if (var6 != null) {
            try {
               return this.getAudioHeader(var6);
            } catch (Exception var3) {
               var10000 = var3;
               boolean var9 = false;
            }
         } else {
            try {
               CannotReadException var8 = new CannotReadException("Some values must have been incorrect for interpretation as asf with wma content.");
               throw var8;
            } catch (Exception var4) {
               var10000 = var4;
               boolean var10 = false;
            }
         }
      }

      Exception var7 = var10000;
      if (!(var7 instanceof IOException)) {
         if (var7 instanceof CannotReadException) {
            throw (CannotReadException)var7;
         } else {
            StringBuilder var2 = new StringBuilder();
            var2.append("Failed to read. Cause: ");
            var2.append(var7.getMessage());
            throw new CannotReadException(var2.toString(), var7);
         }
      } else {
         throw (IOException)var7;
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   protected AsfTag getTag(RandomAccessFile var1) throws CannotReadException, IOException {
      var1.seek(0L);

      Exception var10000;
      label33: {
         try {
            var6 = AsfHeaderReader.readTagHeader(var1);
         } catch (Exception var5) {
            var10000 = var5;
            boolean var10001 = false;
            break label33;
         }

         if (var6 != null) {
            try {
               return TagConverter.createTagOf(var6);
            } catch (Exception var3) {
               var10000 = var3;
               boolean var9 = false;
            }
         } else {
            try {
               CannotReadException var8 = new CannotReadException("Some values must have been incorrect for interpretation as asf with wma content.");
               throw var8;
            } catch (Exception var4) {
               var10000 = var4;
               boolean var10 = false;
            }
         }
      }

      Exception var7 = var10000;
      logger.severe(var7.getMessage());
      if (!(var7 instanceof IOException)) {
         if (var7 instanceof CannotReadException) {
            throw (CannotReadException)var7;
         } else {
            StringBuilder var2 = new StringBuilder();
            var2.append("Failed to read. Cause: ");
            var2.append(var7.getMessage());
            throw new CannotReadException(var2.toString());
         }
      } else {
         throw (IOException)var7;
      }
   }

   @Override
   public AudioFile read(File param1) throws CannotReadException, IOException, TagException, ReadOnlyFileException, InvalidAudioFrameException {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: aload 1
      // 001: invokevirtual java/io/File.canRead ()Z
      // 004: ifeq 1ec
      // 007: new org/jaudiotagger/audio/asf/io/FullRequestInputStream
      // 00a: astore 3
      // 00b: new java/io/BufferedInputStream
      // 00e: astore 4
      // 010: new java/io/FileInputStream
      // 013: astore 2
      // 014: aload 2
      // 015: aload 1
      // 016: invokespecial java/io/FileInputStream.<init> (Ljava/io/File;)V
      // 019: aload 4
      // 01b: aload 2
      // 01c: invokespecial java/io/BufferedInputStream.<init> (Ljava/io/InputStream;)V
      // 01f: aload 3
      // 020: aload 4
      // 022: invokespecial org/jaudiotagger/audio/asf/io/FullRequestInputStream.<init> (Ljava/io/InputStream;)V
      // 025: aload 3
      // 026: astore 2
      // 027: getstatic org/jaudiotagger/audio/asf/AsfFileReader.HEADER_READER Lorg/jaudiotagger/audio/asf/io/AsfHeaderReader;
      // 02a: aload 3
      // 02b: invokestatic org/jaudiotagger/audio/asf/util/Utils.readGUID (Ljava/io/InputStream;)Lorg/jaudiotagger/audio/asf/data/GUID;
      // 02e: aload 3
      // 02f: lconst_0
      // 030: invokevirtual org/jaudiotagger/audio/asf/io/AsfHeaderReader.read (Lorg/jaudiotagger/audio/asf/data/GUID;Ljava/io/InputStream;J)Lorg/jaudiotagger/audio/asf/data/ChunkContainer;
      // 033: checkcast org/jaudiotagger/audio/asf/data/AsfHeader
      // 036: astore 4
      // 038: aload 4
      // 03a: ifnull 10d
      // 03d: aload 3
      // 03e: astore 2
      // 03f: aload 4
      // 041: invokevirtual org/jaudiotagger/audio/asf/data/AsfHeader.getFileHeader ()Lorg/jaudiotagger/audio/asf/data/FileHeader;
      // 044: ifnull 0e9
      // 047: aload 3
      // 048: astore 2
      // 049: aload 4
      // 04b: invokevirtual org/jaudiotagger/audio/asf/data/AsfHeader.getFileHeader ()Lorg/jaudiotagger/audio/asf/data/FileHeader;
      // 04e: invokevirtual org/jaudiotagger/audio/asf/data/FileHeader.getFileSize ()Ljava/math/BigInteger;
      // 051: invokevirtual java/math/BigInteger.longValue ()J
      // 054: aload 1
      // 055: invokevirtual java/io/File.length ()J
      // 058: lcmp
      // 059: ifeq 090
      // 05c: aload 3
      // 05d: astore 2
      // 05e: getstatic org/jaudiotagger/audio/asf/AsfFileReader.logger Ljava/util/logging/Logger;
      // 061: getstatic org/jaudiotagger/logging/ErrorMessage.ASF_FILE_HEADER_SIZE_DOES_NOT_MATCH_FILE_SIZE Lorg/jaudiotagger/logging/ErrorMessage;
      // 064: bipush 3
      // 065: anewarray 301
      // 068: dup
      // 069: bipush 0
      // 06a: aload 1
      // 06b: invokevirtual java/io/File.getAbsolutePath ()Ljava/lang/String;
      // 06e: aastore
      // 06f: dup
      // 070: bipush 1
      // 071: aload 4
      // 073: invokevirtual org/jaudiotagger/audio/asf/data/AsfHeader.getFileHeader ()Lorg/jaudiotagger/audio/asf/data/FileHeader;
      // 076: invokevirtual org/jaudiotagger/audio/asf/data/FileHeader.getFileSize ()Ljava/math/BigInteger;
      // 079: invokevirtual java/math/BigInteger.longValue ()J
      // 07c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 07f: aastore
      // 080: dup
      // 081: bipush 2
      // 082: aload 1
      // 083: invokevirtual java/io/File.length ()J
      // 086: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 089: aastore
      // 08a: invokevirtual org/jaudiotagger/logging/ErrorMessage.getMsg ([Ljava/lang/Object;)Ljava/lang/String;
      // 08d: invokevirtual java/util/logging/Logger.warning (Ljava/lang/String;)V
      // 090: aload 3
      // 091: astore 2
      // 092: new org/jaudiotagger/audio/AudioFile
      // 095: dup
      // 096: aload 1
      // 097: aload 0
      // 098: aload 4
      // 09a: invokespecial org/jaudiotagger/audio/asf/AsfFileReader.getAudioHeader (Lorg/jaudiotagger/audio/asf/data/AsfHeader;)Lorg/jaudiotagger/audio/generic/GenericAudioHeader;
      // 09d: aload 0
      // 09e: aload 4
      // 0a0: invokespecial org/jaudiotagger/audio/asf/AsfFileReader.getTag (Lorg/jaudiotagger/audio/asf/data/AsfHeader;)Lorg/jaudiotagger/tag/asf/AsfTag;
      // 0a3: invokespecial org/jaudiotagger/audio/AudioFile.<init> (Ljava/io/File;Lorg/jaudiotagger/audio/AudioHeader;Lorg/jaudiotagger/tag/Tag;)V
      // 0a6: astore 4
      // 0a8: aload 3
      // 0a9: invokevirtual java/io/InputStream.close ()V
      // 0ac: goto 0e6
      // 0af: astore 3
      // 0b0: getstatic org/jaudiotagger/audio/asf/AsfFileReader.LOGGER Ljava/util/logging/Logger;
      // 0b3: astore 2
      // 0b4: new java/lang/StringBuilder
      // 0b7: dup
      // 0b8: invokespecial java/lang/StringBuilder.<init> ()V
      // 0bb: astore 5
      // 0bd: aload 5
      // 0bf: ldc_w "\""
      // 0c2: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 0c5: pop
      // 0c6: aload 5
      // 0c8: aload 1
      // 0c9: invokevirtual java/lang/StringBuilder.append (Ljava/lang/Object;)Ljava/lang/StringBuilder;
      // 0cc: pop
      // 0cd: aload 5
      // 0cf: ldc_w "\" :"
      // 0d2: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 0d5: pop
      // 0d6: aload 5
      // 0d8: aload 3
      // 0d9: invokevirtual java/lang/StringBuilder.append (Ljava/lang/Object;)Ljava/lang/StringBuilder;
      // 0dc: pop
      // 0dd: aload 2
      // 0de: aload 5
      // 0e0: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 0e3: invokevirtual java/util/logging/Logger.severe (Ljava/lang/String;)V
      // 0e6: aload 4
      // 0e8: areturn
      // 0e9: aload 3
      // 0ea: astore 2
      // 0eb: new org/jaudiotagger/audio/exceptions/CannotReadException
      // 0ee: astore 4
      // 0f0: aload 3
      // 0f1: astore 2
      // 0f2: aload 4
      // 0f4: getstatic org/jaudiotagger/logging/ErrorMessage.ASF_FILE_HEADER_MISSING Lorg/jaudiotagger/logging/ErrorMessage;
      // 0f7: bipush 1
      // 0f8: anewarray 301
      // 0fb: dup
      // 0fc: bipush 0
      // 0fd: aload 1
      // 0fe: invokevirtual java/io/File.getAbsolutePath ()Ljava/lang/String;
      // 101: aastore
      // 102: invokevirtual org/jaudiotagger/logging/ErrorMessage.getMsg ([Ljava/lang/Object;)Ljava/lang/String;
      // 105: invokespecial org/jaudiotagger/audio/exceptions/CannotReadException.<init> (Ljava/lang/String;)V
      // 108: aload 3
      // 109: astore 2
      // 10a: aload 4
      // 10c: athrow
      // 10d: aload 3
      // 10e: astore 2
      // 10f: new org/jaudiotagger/audio/exceptions/CannotReadException
      // 112: astore 4
      // 114: aload 3
      // 115: astore 2
      // 116: aload 4
      // 118: getstatic org/jaudiotagger/logging/ErrorMessage.ASF_HEADER_MISSING Lorg/jaudiotagger/logging/ErrorMessage;
      // 11b: bipush 1
      // 11c: anewarray 301
      // 11f: dup
      // 120: bipush 0
      // 121: aload 1
      // 122: invokevirtual java/io/File.getAbsolutePath ()Ljava/lang/String;
      // 125: aastore
      // 126: invokevirtual org/jaudiotagger/logging/ErrorMessage.getMsg ([Ljava/lang/Object;)Ljava/lang/String;
      // 129: invokespecial org/jaudiotagger/audio/exceptions/CannotReadException.<init> (Ljava/lang/String;)V
      // 12c: aload 3
      // 12d: astore 2
      // 12e: aload 4
      // 130: athrow
      // 131: astore 4
      // 133: goto 147
      // 136: astore 4
      // 138: aload 3
      // 139: astore 2
      // 13a: goto 19c
      // 13d: astore 2
      // 13e: aconst_null
      // 13f: astore 3
      // 140: goto 1a6
      // 143: astore 4
      // 145: aconst_null
      // 146: astore 3
      // 147: aload 3
      // 148: astore 2
      // 149: new org/jaudiotagger/audio/exceptions/CannotReadException
      // 14c: astore 5
      // 14e: aload 3
      // 14f: astore 2
      // 150: new java/lang/StringBuilder
      // 153: astore 6
      // 155: aload 3
      // 156: astore 2
      // 157: aload 6
      // 159: invokespecial java/lang/StringBuilder.<init> ()V
      // 15c: aload 3
      // 15d: astore 2
      // 15e: aload 6
      // 160: ldc_w "\""
      // 163: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 166: pop
      // 167: aload 3
      // 168: astore 2
      // 169: aload 6
      // 16b: aload 1
      // 16c: invokevirtual java/lang/StringBuilder.append (Ljava/lang/Object;)Ljava/lang/StringBuilder;
      // 16f: pop
      // 170: aload 3
      // 171: astore 2
      // 172: aload 6
      // 174: ldc_w "\" :"
      // 177: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 17a: pop
      // 17b: aload 3
      // 17c: astore 2
      // 17d: aload 6
      // 17f: aload 4
      // 181: invokevirtual java/lang/StringBuilder.append (Ljava/lang/Object;)Ljava/lang/StringBuilder;
      // 184: pop
      // 185: aload 3
      // 186: astore 2
      // 187: aload 5
      // 189: aload 6
      // 18b: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 18e: aload 4
      // 190: invokespecial org/jaudiotagger/audio/exceptions/CannotReadException.<init> (Ljava/lang/String;Ljava/lang/Throwable;)V
      // 193: aload 3
      // 194: astore 2
      // 195: aload 5
      // 197: athrow
      // 198: astore 4
      // 19a: aconst_null
      // 19b: astore 2
      // 19c: aload 4
      // 19e: athrow
      // 19f: astore 4
      // 1a1: aload 2
      // 1a2: astore 3
      // 1a3: aload 4
      // 1a5: astore 2
      // 1a6: aload 3
      // 1a7: ifnull 1ea
      // 1aa: aload 3
      // 1ab: invokevirtual java/io/InputStream.close ()V
      // 1ae: goto 1ea
      // 1b1: astore 3
      // 1b2: getstatic org/jaudiotagger/audio/asf/AsfFileReader.LOGGER Ljava/util/logging/Logger;
      // 1b5: astore 5
      // 1b7: new java/lang/StringBuilder
      // 1ba: dup
      // 1bb: invokespecial java/lang/StringBuilder.<init> ()V
      // 1be: astore 4
      // 1c0: aload 4
      // 1c2: ldc_w "\""
      // 1c5: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 1c8: pop
      // 1c9: aload 4
      // 1cb: aload 1
      // 1cc: invokevirtual java/lang/StringBuilder.append (Ljava/lang/Object;)Ljava/lang/StringBuilder;
      // 1cf: pop
      // 1d0: aload 4
      // 1d2: ldc_w "\" :"
      // 1d5: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 1d8: pop
      // 1d9: aload 4
      // 1db: aload 3
      // 1dc: invokevirtual java/lang/StringBuilder.append (Ljava/lang/Object;)Ljava/lang/StringBuilder;
      // 1df: pop
      // 1e0: aload 5
      // 1e2: aload 4
      // 1e4: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 1e7: invokevirtual java/util/logging/Logger.severe (Ljava/lang/String;)V
      // 1ea: aload 2
      // 1eb: athrow
      // 1ec: new org/jaudiotagger/audio/exceptions/CannotReadException
      // 1ef: dup
      // 1f0: getstatic org/jaudiotagger/logging/ErrorMessage.GENERAL_READ_FAILED_DO_NOT_HAVE_PERMISSION_TO_READ_FILE Lorg/jaudiotagger/logging/ErrorMessage;
      // 1f3: bipush 1
      // 1f4: anewarray 301
      // 1f7: dup
      // 1f8: bipush 0
      // 1f9: aload 1
      // 1fa: invokevirtual java/io/File.getAbsolutePath ()Ljava/lang/String;
      // 1fd: aastore
      // 1fe: invokevirtual org/jaudiotagger/logging/ErrorMessage.getMsg ([Ljava/lang/Object;)Ljava/lang/String;
      // 201: invokespecial org/jaudiotagger/audio/exceptions/CannotReadException.<init> (Ljava/lang/String;)V
      // 204: athrow
   }
}
