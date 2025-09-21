package org.jaudiotagger.audio.generic;

import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.logging.Logger;
import org.jaudiotagger.audio.AudioFile;
import org.jaudiotagger.audio.exceptions.CannotReadException;
import org.jaudiotagger.audio.exceptions.InvalidAudioFrameException;
import org.jaudiotagger.audio.exceptions.ReadOnlyFileException;
import org.jaudiotagger.tag.Tag;
import org.jaudiotagger.tag.TagException;

public abstract class AudioFileReader {
   private static final int MINIMUM_SIZE_FOR_VALID_AUDIO_FILE = 150;
   public static Logger logger = Logger.getLogger("org.jaudiotagger.audio.generic");

   protected abstract GenericAudioHeader getEncodingInfo(RandomAccessFile var1) throws CannotReadException, IOException;

   protected abstract Tag getTag(RandomAccessFile var1) throws CannotReadException, IOException;

   public AudioFile read(File param1) throws CannotReadException, IOException, TagException, ReadOnlyFileException, InvalidAudioFrameException {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/jaudiotagger/audio/generic/AudioFileReader.logger Ljava/util/logging/Logger;
      // 003: getstatic java/util/logging/Level.CONFIG Ljava/util/logging/Level;
      // 006: invokevirtual java/util/logging/Logger.isLoggable (Ljava/util/logging/Level;)Z
      // 009: ifeq 023
      // 00c: getstatic org/jaudiotagger/audio/generic/AudioFileReader.logger Ljava/util/logging/Logger;
      // 00f: getstatic org/jaudiotagger/logging/ErrorMessage.GENERAL_READ Lorg/jaudiotagger/logging/ErrorMessage;
      // 012: bipush 1
      // 013: anewarray 4
      // 016: dup
      // 017: bipush 0
      // 018: aload 1
      // 019: invokevirtual java/io/File.getAbsolutePath ()Ljava/lang/String;
      // 01c: aastore
      // 01d: invokevirtual org/jaudiotagger/logging/ErrorMessage.getMsg ([Ljava/lang/Object;)Ljava/lang/String;
      // 020: invokevirtual java/util/logging/Logger.config (Ljava/lang/String;)V
      // 023: aload 1
      // 024: invokevirtual java/io/File.canRead ()Z
      // 027: ifeq 15f
      // 02a: aload 1
      // 02b: invokevirtual java/io/File.length ()J
      // 02e: ldc2_w 150
      // 031: lcmp
      // 032: ifle 146
      // 035: new java/io/RandomAccessFile
      // 038: astore 3
      // 039: aload 3
      // 03a: aload 1
      // 03b: ldc "r"
      // 03d: invokespecial java/io/RandomAccessFile.<init> (Ljava/io/File;Ljava/lang/String;)V
      // 040: aload 3
      // 041: astore 2
      // 042: aload 3
      // 043: lconst_0
      // 044: invokevirtual java/io/RandomAccessFile.seek (J)V
      // 047: aload 3
      // 048: astore 2
      // 049: aload 0
      // 04a: aload 3
      // 04b: invokevirtual org/jaudiotagger/audio/generic/AudioFileReader.getEncodingInfo (Ljava/io/RandomAccessFile;)Lorg/jaudiotagger/audio/generic/GenericAudioHeader;
      // 04e: astore 4
      // 050: aload 3
      // 051: astore 2
      // 052: aload 3
      // 053: lconst_0
      // 054: invokevirtual java/io/RandomAccessFile.seek (J)V
      // 057: aload 3
      // 058: astore 2
      // 059: new org/jaudiotagger/audio/AudioFile
      // 05c: dup
      // 05d: aload 1
      // 05e: aload 4
      // 060: aload 0
      // 061: aload 3
      // 062: invokevirtual org/jaudiotagger/audio/generic/AudioFileReader.getTag (Ljava/io/RandomAccessFile;)Lorg/jaudiotagger/tag/Tag;
      // 065: invokespecial org/jaudiotagger/audio/AudioFile.<init> (Ljava/io/File;Lorg/jaudiotagger/audio/AudioHeader;Lorg/jaudiotagger/tag/Tag;)V
      // 068: astore 4
      // 06a: aload 3
      // 06b: invokevirtual java/io/RandomAccessFile.close ()V
      // 06e: goto 08c
      // 071: astore 2
      // 072: getstatic org/jaudiotagger/audio/generic/AudioFileReader.logger Ljava/util/logging/Logger;
      // 075: getstatic java/util/logging/Level.WARNING Ljava/util/logging/Level;
      // 078: getstatic org/jaudiotagger/logging/ErrorMessage.GENERAL_READ_FAILED_UNABLE_TO_CLOSE_RANDOM_ACCESS_FILE Lorg/jaudiotagger/logging/ErrorMessage;
      // 07b: bipush 1
      // 07c: anewarray 4
      // 07f: dup
      // 080: bipush 0
      // 081: aload 1
      // 082: invokevirtual java/io/File.getAbsolutePath ()Ljava/lang/String;
      // 085: aastore
      // 086: invokevirtual org/jaudiotagger/logging/ErrorMessage.getMsg ([Ljava/lang/Object;)Ljava/lang/String;
      // 089: invokevirtual java/util/logging/Logger.log (Ljava/util/logging/Level;Ljava/lang/String;)V
      // 08c: aload 4
      // 08e: areturn
      // 08f: astore 4
      // 091: goto 0a6
      // 094: astore 4
      // 096: aload 3
      // 097: astore 2
      // 098: goto 113
      // 09b: astore 2
      // 09c: aconst_null
      // 09d: astore 4
      // 09f: goto 11c
      // 0a2: astore 4
      // 0a4: aconst_null
      // 0a5: astore 3
      // 0a6: aload 3
      // 0a7: astore 2
      // 0a8: getstatic org/jaudiotagger/audio/generic/AudioFileReader.logger Ljava/util/logging/Logger;
      // 0ab: getstatic java/util/logging/Level.SEVERE Ljava/util/logging/Level;
      // 0ae: getstatic org/jaudiotagger/logging/ErrorMessage.GENERAL_READ Lorg/jaudiotagger/logging/ErrorMessage;
      // 0b1: bipush 1
      // 0b2: anewarray 4
      // 0b5: dup
      // 0b6: bipush 0
      // 0b7: aload 1
      // 0b8: invokevirtual java/io/File.getAbsolutePath ()Ljava/lang/String;
      // 0bb: aastore
      // 0bc: invokevirtual org/jaudiotagger/logging/ErrorMessage.getMsg ([Ljava/lang/Object;)Ljava/lang/String;
      // 0bf: aload 4
      // 0c1: invokevirtual java/util/logging/Logger.log (Ljava/util/logging/Level;Ljava/lang/String;Ljava/lang/Throwable;)V
      // 0c4: aload 3
      // 0c5: astore 2
      // 0c6: new org/jaudiotagger/audio/exceptions/CannotReadException
      // 0c9: astore 6
      // 0cb: aload 3
      // 0cc: astore 2
      // 0cd: new java/lang/StringBuilder
      // 0d0: astore 5
      // 0d2: aload 3
      // 0d3: astore 2
      // 0d4: aload 5
      // 0d6: invokespecial java/lang/StringBuilder.<init> ()V
      // 0d9: aload 3
      // 0da: astore 2
      // 0db: aload 5
      // 0dd: aload 1
      // 0de: invokevirtual java/io/File.getAbsolutePath ()Ljava/lang/String;
      // 0e1: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 0e4: pop
      // 0e5: aload 3
      // 0e6: astore 2
      // 0e7: aload 5
      // 0e9: ldc ":"
      // 0eb: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 0ee: pop
      // 0ef: aload 3
      // 0f0: astore 2
      // 0f1: aload 5
      // 0f3: aload 4
      // 0f5: invokevirtual java/lang/Exception.getMessage ()Ljava/lang/String;
      // 0f8: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 0fb: pop
      // 0fc: aload 3
      // 0fd: astore 2
      // 0fe: aload 6
      // 100: aload 5
      // 102: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 105: aload 4
      // 107: invokespecial org/jaudiotagger/audio/exceptions/CannotReadException.<init> (Ljava/lang/String;Ljava/lang/Throwable;)V
      // 10a: aload 3
      // 10b: astore 2
      // 10c: aload 6
      // 10e: athrow
      // 10f: astore 4
      // 111: aconst_null
      // 112: astore 2
      // 113: aload 4
      // 115: athrow
      // 116: astore 3
      // 117: aload 2
      // 118: astore 4
      // 11a: aload 3
      // 11b: astore 2
      // 11c: aload 4
      // 11e: ifnull 144
      // 121: aload 4
      // 123: invokevirtual java/io/RandomAccessFile.close ()V
      // 126: goto 144
      // 129: astore 3
      // 12a: getstatic org/jaudiotagger/audio/generic/AudioFileReader.logger Ljava/util/logging/Logger;
      // 12d: getstatic java/util/logging/Level.WARNING Ljava/util/logging/Level;
      // 130: getstatic org/jaudiotagger/logging/ErrorMessage.GENERAL_READ_FAILED_UNABLE_TO_CLOSE_RANDOM_ACCESS_FILE Lorg/jaudiotagger/logging/ErrorMessage;
      // 133: bipush 1
      // 134: anewarray 4
      // 137: dup
      // 138: bipush 0
      // 139: aload 1
      // 13a: invokevirtual java/io/File.getAbsolutePath ()Ljava/lang/String;
      // 13d: aastore
      // 13e: invokevirtual org/jaudiotagger/logging/ErrorMessage.getMsg ([Ljava/lang/Object;)Ljava/lang/String;
      // 141: invokevirtual java/util/logging/Logger.log (Ljava/util/logging/Level;Ljava/lang/String;)V
      // 144: aload 2
      // 145: athrow
      // 146: new org/jaudiotagger/audio/exceptions/CannotReadException
      // 149: dup
      // 14a: getstatic org/jaudiotagger/logging/ErrorMessage.GENERAL_READ_FAILED_FILE_TOO_SMALL Lorg/jaudiotagger/logging/ErrorMessage;
      // 14d: bipush 1
      // 14e: anewarray 4
      // 151: dup
      // 152: bipush 0
      // 153: aload 1
      // 154: invokevirtual java/io/File.getAbsolutePath ()Ljava/lang/String;
      // 157: aastore
      // 158: invokevirtual org/jaudiotagger/logging/ErrorMessage.getMsg ([Ljava/lang/Object;)Ljava/lang/String;
      // 15b: invokespecial org/jaudiotagger/audio/exceptions/CannotReadException.<init> (Ljava/lang/String;)V
      // 15e: athrow
      // 15f: new org/jaudiotagger/audio/exceptions/CannotReadException
      // 162: dup
      // 163: getstatic org/jaudiotagger/logging/ErrorMessage.GENERAL_READ_FAILED_FILE_TOO_SMALL Lorg/jaudiotagger/logging/ErrorMessage;
      // 166: bipush 1
      // 167: anewarray 4
      // 16a: dup
      // 16b: bipush 0
      // 16c: aload 1
      // 16d: invokevirtual java/io/File.getAbsolutePath ()Ljava/lang/String;
      // 170: aastore
      // 171: invokevirtual org/jaudiotagger/logging/ErrorMessage.getMsg ([Ljava/lang/Object;)Ljava/lang/String;
      // 174: invokespecial org/jaudiotagger/audio/exceptions/CannotReadException.<init> (Ljava/lang/String;)V
      // 177: athrow
   }
}
