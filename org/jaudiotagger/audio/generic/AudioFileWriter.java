package org.jaudiotagger.audio.generic;

import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.logging.Logger;
import org.jaudiotagger.audio.AudioFile;
import org.jaudiotagger.audio.exceptions.CannotReadException;
import org.jaudiotagger.audio.exceptions.CannotWriteException;
import org.jaudiotagger.logging.ErrorMessage;
import org.jaudiotagger.tag.Tag;

public abstract class AudioFileWriter {
   private static final String FILE_NAME_TOO_LONG = "File name too long";
   private static final String FILE_NAME_TOO_LONG2 = "The filename, directory name, or volume label syntax is incorrect";
   private static final int FILE_NAME_TOO_LONG_SAFE_LIMIT = 50;
   private static final int MINIMUM_FILESIZE = 150;
   private static final String TEMP_FILENAME_SUFFIX = ".tmp";
   private static final String WRITE_MODE = "rw";
   public static Logger logger = Logger.getLogger("org.jaudiotagger.audio.generic");
   private AudioFileModificationListener modificationListener = null;

   private void precheckWrite(AudioFile var1) throws CannotWriteException {
      try {
         if (var1.getTag().isEmpty()) {
            this.delete(var1);
            return;
         }
      } catch (CannotReadException var3) {
         throw new CannotWriteException(ErrorMessage.GENERAL_WRITE_FAILED.getMsg(var1.getFile().getPath()));
      }

      if (var1.getFile().canWrite()) {
         if (var1.getFile().length() <= 150L) {
            logger.severe(ErrorMessage.GENERAL_WRITE_FAILED_BECAUSE_FILE_IS_TOO_SMALL.getMsg(var1.getFile().getPath()));
            throw new CannotWriteException(ErrorMessage.GENERAL_WRITE_FAILED_BECAUSE_FILE_IS_TOO_SMALL.getMsg(var1.getFile().getPath()));
         }
      } else {
         logger.severe(ErrorMessage.GENERAL_WRITE_FAILED.getMsg(var1.getFile().getPath()));
         throw new CannotWriteException(ErrorMessage.GENERAL_WRITE_FAILED.getMsg(var1.getFile().getPath()));
      }
   }

   public void delete(RandomAccessFile var1, RandomAccessFile var2) throws CannotReadException, CannotWriteException, IOException {
      var1.seek(0L);
      var2.seek(0L);
      this.deleteTag(var1, var2);
   }

   public void delete(AudioFile param1) throws CannotReadException, CannotWriteException {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.NullPointerException: Cannot invoke "org.jetbrains.java.decompiler.code.cfg.ExceptionRangeCFG.isCircular()" because "range" is null
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.graphToStatement(DomHelper.java:84)
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:203)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: aload 1
      // 001: invokevirtual org/jaudiotagger/audio/AudioFile.getFile ()Ljava/io/File;
      // 004: invokevirtual java/io/File.canWrite ()Z
      // 007: ifeq 4f6
      // 00a: aload 1
      // 00b: invokevirtual org/jaudiotagger/audio/AudioFile.getFile ()Ljava/io/File;
      // 00e: invokevirtual java/io/File.length ()J
      // 011: ldc2_w 150
      // 014: lcmp
      // 015: ifle 4da
      // 018: aconst_null
      // 019: astore 6
      // 01b: aconst_null
      // 01c: astore 9
      // 01e: aload 1
      // 01f: invokevirtual org/jaudiotagger/audio/AudioFile.getFile ()Ljava/io/File;
      // 022: invokevirtual java/io/File.getName ()Ljava/lang/String;
      // 025: bipush 46
      // 027: bipush 95
      // 029: invokevirtual java/lang/String.replace (CC)Ljava/lang/String;
      // 02c: ldc ".tmp"
      // 02e: aload 1
      // 02f: invokevirtual org/jaudiotagger/audio/AudioFile.getFile ()Ljava/io/File;
      // 032: invokevirtual java/io/File.getParentFile ()Ljava/io/File;
      // 035: invokestatic java/io/File.createTempFile (Ljava/lang/String;Ljava/lang/String;Ljava/io/File;)Ljava/io/File;
      // 038: astore 5
      // 03a: new java/io/RandomAccessFile
      // 03d: astore 8
      // 03f: aload 8
      // 041: aload 5
      // 043: ldc "rw"
      // 045: invokespecial java/io/RandomAccessFile.<init> (Ljava/io/File;Ljava/lang/String;)V
      // 048: new java/io/RandomAccessFile
      // 04b: astore 4
      // 04d: aload 4
      // 04f: aload 1
      // 050: invokevirtual org/jaudiotagger/audio/AudioFile.getFile ()Ljava/io/File;
      // 053: ldc "rw"
      // 055: invokespecial java/io/RandomAccessFile.<init> (Ljava/io/File;Ljava/lang/String;)V
      // 058: aload 4
      // 05a: lconst_0
      // 05b: invokevirtual java/io/RandomAccessFile.seek (J)V
      // 05e: aload 8
      // 060: lconst_0
      // 061: invokevirtual java/io/RandomAccessFile.seek (J)V
      // 064: aload 0
      // 065: getfield org/jaudiotagger/audio/generic/AudioFileWriter.modificationListener Lorg/jaudiotagger/audio/generic/AudioFileModificationListener;
      // 068: astore 6
      // 06a: aload 6
      // 06c: ifnull 078
      // 06f: aload 6
      // 071: aload 1
      // 072: bipush 1
      // 073: invokeinterface org/jaudiotagger/audio/generic/AudioFileModificationListener.fileWillBeModified (Lorg/jaudiotagger/audio/AudioFile;Z)V 3
      // 078: aload 0
      // 079: aload 4
      // 07b: aload 8
      // 07d: invokevirtual org/jaudiotagger/audio/generic/AudioFileWriter.deleteTag (Ljava/io/RandomAccessFile;Ljava/io/RandomAccessFile;)V
      // 080: aload 0
      // 081: getfield org/jaudiotagger/audio/generic/AudioFileWriter.modificationListener Lorg/jaudiotagger/audio/generic/AudioFileModificationListener;
      // 084: astore 6
      // 086: aload 6
      // 088: ifnull 095
      // 08b: aload 6
      // 08d: aload 1
      // 08e: aload 5
      // 090: invokeinterface org/jaudiotagger/audio/generic/AudioFileModificationListener.fileModified (Lorg/jaudiotagger/audio/AudioFile;Ljava/io/File;)V 3
      // 095: aload 1
      // 096: invokevirtual org/jaudiotagger/audio/AudioFile.getFile ()Ljava/io/File;
      // 099: astore 6
      // 09b: aload 4
      // 09d: invokevirtual java/io/RandomAccessFile.close ()V
      // 0a0: aload 8
      // 0a2: invokevirtual java/io/RandomAccessFile.close ()V
      // 0a5: aload 5
      // 0a7: invokevirtual java/io/File.length ()J
      // 0aa: lconst_0
      // 0ab: lcmp
      // 0ac: ifle 19d
      // 0af: aload 1
      // 0b0: invokevirtual org/jaudiotagger/audio/AudioFile.getFile ()Ljava/io/File;
      // 0b3: invokevirtual java/io/File.delete ()Z
      // 0b6: ifeq 152
      // 0b9: aload 5
      // 0bb: aload 1
      // 0bc: invokevirtual org/jaudiotagger/audio/AudioFile.getFile ()Ljava/io/File;
      // 0bf: invokevirtual java/io/File.renameTo (Ljava/io/File;)Z
      // 0c2: istore 3
      // 0c3: iload 3
      // 0c4: ifeq 107
      // 0c7: aload 5
      // 0c9: astore 4
      // 0cb: aload 5
      // 0cd: invokevirtual java/io/File.exists ()Z
      // 0d0: ifeq 222
      // 0d3: aload 5
      // 0d5: astore 4
      // 0d7: aload 5
      // 0d9: invokevirtual java/io/File.delete ()Z
      // 0dc: ifne 222
      // 0df: getstatic org/jaudiotagger/audio/generic/AudioFileWriter.logger Ljava/util/logging/Logger;
      // 0e2: getstatic org/jaudiotagger/logging/ErrorMessage.GENERAL_WRITE_FAILED_TO_DELETE_TEMPORARY_FILE Lorg/jaudiotagger/logging/ErrorMessage;
      // 0e5: bipush 1
      // 0e6: anewarray 4
      // 0e9: dup
      // 0ea: bipush 0
      // 0eb: aload 5
      // 0ed: invokevirtual java/io/File.getPath ()Ljava/lang/String;
      // 0f0: aastore
      // 0f1: invokevirtual org/jaudiotagger/logging/ErrorMessage.getMsg ([Ljava/lang/Object;)Ljava/lang/String;
      // 0f4: invokevirtual java/util/logging/Logger.warning (Ljava/lang/String;)V
      // 0f7: aload 5
      // 0f9: astore 4
      // 0fb: goto 222
      // 0fe: astore 6
      // 100: aload 5
      // 102: astore 4
      // 104: goto 1d2
      // 107: getstatic org/jaudiotagger/audio/generic/AudioFileWriter.logger Ljava/util/logging/Logger;
      // 10a: getstatic org/jaudiotagger/logging/ErrorMessage.GENERAL_WRITE_FAILED_TO_RENAME_TO_ORIGINAL_FILE Lorg/jaudiotagger/logging/ErrorMessage;
      // 10d: bipush 2
      // 10e: anewarray 4
      // 111: dup
      // 112: bipush 0
      // 113: aload 1
      // 114: invokevirtual org/jaudiotagger/audio/AudioFile.getFile ()Ljava/io/File;
      // 117: invokevirtual java/io/File.getPath ()Ljava/lang/String;
      // 11a: aastore
      // 11b: dup
      // 11c: bipush 1
      // 11d: aload 5
      // 11f: invokevirtual java/io/File.getPath ()Ljava/lang/String;
      // 122: aastore
      // 123: invokevirtual org/jaudiotagger/logging/ErrorMessage.getMsg ([Ljava/lang/Object;)Ljava/lang/String;
      // 126: invokevirtual java/util/logging/Logger.warning (Ljava/lang/String;)V
      // 129: new org/jaudiotagger/audio/exceptions/CannotWriteException
      // 12c: astore 4
      // 12e: aload 4
      // 130: getstatic org/jaudiotagger/logging/ErrorMessage.GENERAL_WRITE_FAILED_TO_RENAME_TO_ORIGINAL_FILE Lorg/jaudiotagger/logging/ErrorMessage;
      // 133: bipush 2
      // 134: anewarray 4
      // 137: dup
      // 138: bipush 0
      // 139: aload 1
      // 13a: invokevirtual org/jaudiotagger/audio/AudioFile.getFile ()Ljava/io/File;
      // 13d: invokevirtual java/io/File.getPath ()Ljava/lang/String;
      // 140: aastore
      // 141: dup
      // 142: bipush 1
      // 143: aload 5
      // 145: invokevirtual java/io/File.getPath ()Ljava/lang/String;
      // 148: aastore
      // 149: invokevirtual org/jaudiotagger/logging/ErrorMessage.getMsg ([Ljava/lang/Object;)Ljava/lang/String;
      // 14c: invokespecial org/jaudiotagger/audio/exceptions/CannotWriteException.<init> (Ljava/lang/String;)V
      // 14f: aload 4
      // 151: athrow
      // 152: getstatic org/jaudiotagger/audio/generic/AudioFileWriter.logger Ljava/util/logging/Logger;
      // 155: getstatic org/jaudiotagger/logging/ErrorMessage.GENERAL_WRITE_FAILED_TO_DELETE_ORIGINAL_FILE Lorg/jaudiotagger/logging/ErrorMessage;
      // 158: bipush 2
      // 159: anewarray 4
      // 15c: dup
      // 15d: bipush 0
      // 15e: aload 1
      // 15f: invokevirtual org/jaudiotagger/audio/AudioFile.getFile ()Ljava/io/File;
      // 162: invokevirtual java/io/File.getPath ()Ljava/lang/String;
      // 165: aastore
      // 166: dup
      // 167: bipush 1
      // 168: aload 5
      // 16a: invokevirtual java/io/File.getPath ()Ljava/lang/String;
      // 16d: aastore
      // 16e: invokevirtual org/jaudiotagger/logging/ErrorMessage.getMsg ([Ljava/lang/Object;)Ljava/lang/String;
      // 171: invokevirtual java/util/logging/Logger.warning (Ljava/lang/String;)V
      // 174: new org/jaudiotagger/audio/exceptions/CannotWriteException
      // 177: astore 4
      // 179: aload 4
      // 17b: getstatic org/jaudiotagger/logging/ErrorMessage.GENERAL_WRITE_FAILED_TO_DELETE_ORIGINAL_FILE Lorg/jaudiotagger/logging/ErrorMessage;
      // 17e: bipush 2
      // 17f: anewarray 4
      // 182: dup
      // 183: bipush 0
      // 184: aload 1
      // 185: invokevirtual org/jaudiotagger/audio/AudioFile.getFile ()Ljava/io/File;
      // 188: invokevirtual java/io/File.getPath ()Ljava/lang/String;
      // 18b: aastore
      // 18c: dup
      // 18d: bipush 1
      // 18e: aload 5
      // 190: invokevirtual java/io/File.getPath ()Ljava/lang/String;
      // 193: aastore
      // 194: invokevirtual org/jaudiotagger/logging/ErrorMessage.getMsg ([Ljava/lang/Object;)Ljava/lang/String;
      // 197: invokespecial org/jaudiotagger/audio/exceptions/CannotWriteException.<init> (Ljava/lang/String;)V
      // 19a: aload 4
      // 19c: athrow
      // 19d: aload 6
      // 19f: astore 4
      // 1a1: aload 5
      // 1a3: invokevirtual java/io/File.delete ()Z
      // 1a6: ifne 222
      // 1a9: getstatic org/jaudiotagger/audio/generic/AudioFileWriter.logger Ljava/util/logging/Logger;
      // 1ac: getstatic org/jaudiotagger/logging/ErrorMessage.GENERAL_WRITE_FAILED_TO_DELETE_TEMPORARY_FILE Lorg/jaudiotagger/logging/ErrorMessage;
      // 1af: bipush 1
      // 1b0: anewarray 4
      // 1b3: dup
      // 1b4: bipush 0
      // 1b5: aload 5
      // 1b7: invokevirtual java/io/File.getPath ()Ljava/lang/String;
      // 1ba: aastore
      // 1bb: invokevirtual org/jaudiotagger/logging/ErrorMessage.getMsg ([Ljava/lang/Object;)Ljava/lang/String;
      // 1be: invokevirtual java/util/logging/Logger.warning (Ljava/lang/String;)V
      // 1c1: aload 6
      // 1c3: astore 4
      // 1c5: goto 222
      // 1c8: astore 7
      // 1ca: aload 6
      // 1cc: astore 4
      // 1ce: aload 7
      // 1d0: astore 6
      // 1d2: getstatic org/jaudiotagger/audio/generic/AudioFileWriter.logger Ljava/util/logging/Logger;
      // 1d5: astore 8
      // 1d7: new java/lang/StringBuilder
      // 1da: dup
      // 1db: invokespecial java/lang/StringBuilder.<init> ()V
      // 1de: astore 7
      // 1e0: aload 7
      // 1e2: ldc "AudioFileWriter exception cleaning up delete:"
      // 1e4: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 1e7: pop
      // 1e8: aload 7
      // 1ea: aload 1
      // 1eb: invokevirtual org/jaudiotagger/audio/AudioFile.getFile ()Ljava/io/File;
      // 1ee: invokevirtual java/io/File.getPath ()Ljava/lang/String;
      // 1f1: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 1f4: pop
      // 1f5: aload 7
      // 1f7: ldc " or"
      // 1f9: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 1fc: pop
      // 1fd: aload 7
      // 1ff: aload 5
      // 201: invokevirtual java/io/File.getAbsolutePath ()Ljava/lang/String;
      // 204: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 207: pop
      // 208: aload 7
      // 20a: ldc ":"
      // 20c: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 20f: pop
      // 210: aload 7
      // 212: aload 6
      // 214: invokevirtual java/lang/StringBuilder.append (Ljava/lang/Object;)Ljava/lang/StringBuilder;
      // 217: pop
      // 218: aload 8
      // 21a: aload 7
      // 21c: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 21f: invokevirtual java/util/logging/Logger.severe (Ljava/lang/String;)V
      // 222: aload 0
      // 223: getfield org/jaudiotagger/audio/generic/AudioFileWriter.modificationListener Lorg/jaudiotagger/audio/generic/AudioFileModificationListener;
      // 226: astore 1
      // 227: aload 1
      // 228: ifnull 233
      // 22b: aload 1
      // 22c: aload 4
      // 22e: invokeinterface org/jaudiotagger/audio/generic/AudioFileModificationListener.fileOperationFinished (Ljava/io/File;)V 2
      // 233: return
      // 234: astore 7
      // 236: new org/jaudiotagger/audio/exceptions/CannotWriteException
      // 239: astore 6
      // 23b: aload 6
      // 23d: aload 7
      // 23f: invokespecial org/jaudiotagger/audio/exceptions/CannotWriteException.<init> (Ljava/lang/Throwable;)V
      // 242: aload 6
      // 244: athrow
      // 245: astore 7
      // 247: aload 4
      // 249: astore 6
      // 24b: aload 7
      // 24d: astore 4
      // 24f: aload 5
      // 251: astore 7
      // 253: aload 8
      // 255: astore 5
      // 257: goto 2c1
      // 25a: astore 6
      // 25c: aload 4
      // 25e: astore 7
      // 260: aload 6
      // 262: astore 4
      // 264: aload 7
      // 266: astore 6
      // 268: aload 5
      // 26a: astore 7
      // 26c: aload 8
      // 26e: astore 5
      // 270: goto 2da
      // 273: astore 4
      // 275: aload 9
      // 277: astore 6
      // 279: aload 5
      // 27b: astore 7
      // 27d: aload 8
      // 27f: astore 5
      // 281: goto 2c1
      // 284: astore 4
      // 286: aload 5
      // 288: astore 7
      // 28a: aload 8
      // 28c: astore 5
      // 28e: goto 2da
      // 291: astore 4
      // 293: aconst_null
      // 294: astore 8
      // 296: aload 9
      // 298: astore 6
      // 29a: aload 5
      // 29c: astore 7
      // 29e: aload 8
      // 2a0: astore 5
      // 2a2: goto 2c1
      // 2a5: astore 4
      // 2a7: aconst_null
      // 2a8: astore 8
      // 2aa: aload 5
      // 2ac: astore 7
      // 2ae: aload 8
      // 2b0: astore 5
      // 2b2: goto 2da
      // 2b5: astore 4
      // 2b7: aconst_null
      // 2b8: astore 7
      // 2ba: aconst_null
      // 2bb: astore 5
      // 2bd: aload 9
      // 2bf: astore 6
      // 2c1: bipush 0
      // 2c2: istore 2
      // 2c3: aload 6
      // 2c5: astore 9
      // 2c7: aload 4
      // 2c9: astore 8
      // 2cb: aload 7
      // 2cd: astore 4
      // 2cf: goto 329
      // 2d2: astore 4
      // 2d4: aconst_null
      // 2d5: astore 7
      // 2d7: aconst_null
      // 2d8: astore 5
      // 2da: new org/jaudiotagger/audio/exceptions/CannotWriteException
      // 2dd: astore 8
      // 2df: new java/lang/StringBuilder
      // 2e2: astore 9
      // 2e4: aload 9
      // 2e6: invokespecial java/lang/StringBuilder.<init> ()V
      // 2e9: aload 9
      // 2eb: ldc "\""
      // 2ed: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 2f0: pop
      // 2f1: aload 9
      // 2f3: aload 1
      // 2f4: invokevirtual org/jaudiotagger/audio/AudioFile.getFile ()Ljava/io/File;
      // 2f7: invokevirtual java/io/File.getAbsolutePath ()Ljava/lang/String;
      // 2fa: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 2fd: pop
      // 2fe: aload 9
      // 300: ldc "\" :"
      // 302: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 305: pop
      // 306: aload 9
      // 308: aload 4
      // 30a: invokevirtual java/lang/StringBuilder.append (Ljava/lang/Object;)Ljava/lang/StringBuilder;
      // 30d: pop
      // 30e: aload 8
      // 310: aload 9
      // 312: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 315: aload 4
      // 317: invokespecial org/jaudiotagger/audio/exceptions/CannotWriteException.<init> (Ljava/lang/String;Ljava/lang/Throwable;)V
      // 31a: aload 8
      // 31c: athrow
      // 31d: astore 8
      // 31f: bipush 1
      // 320: istore 2
      // 321: aload 7
      // 323: astore 4
      // 325: aload 6
      // 327: astore 9
      // 329: aload 1
      // 32a: invokevirtual org/jaudiotagger/audio/AudioFile.getFile ()Ljava/io/File;
      // 32d: astore 6
      // 32f: aload 9
      // 331: ifnull 345
      // 334: aload 9
      // 336: invokevirtual java/io/RandomAccessFile.close ()V
      // 339: goto 345
      // 33c: astore 7
      // 33e: aload 6
      // 340: astore 5
      // 342: goto 476
      // 345: aload 5
      // 347: ifnull 34f
      // 34a: aload 5
      // 34c: invokevirtual java/io/RandomAccessFile.close ()V
      // 34f: aload 4
      // 351: invokevirtual java/io/File.length ()J
      // 354: lconst_0
      // 355: lcmp
      // 356: ifle 44b
      // 359: iload 2
      // 35a: ifne 44b
      // 35d: aload 1
      // 35e: invokevirtual org/jaudiotagger/audio/AudioFile.getFile ()Ljava/io/File;
      // 361: invokevirtual java/io/File.delete ()Z
      // 364: ifeq 400
      // 367: aload 4
      // 369: aload 1
      // 36a: invokevirtual org/jaudiotagger/audio/AudioFile.getFile ()Ljava/io/File;
      // 36d: invokevirtual java/io/File.renameTo (Ljava/io/File;)Z
      // 370: istore 3
      // 371: iload 3
      // 372: ifeq 3b5
      // 375: aload 4
      // 377: astore 5
      // 379: aload 4
      // 37b: invokevirtual java/io/File.exists ()Z
      // 37e: ifeq 4c6
      // 381: aload 4
      // 383: astore 5
      // 385: aload 4
      // 387: invokevirtual java/io/File.delete ()Z
      // 38a: ifne 4c6
      // 38d: getstatic org/jaudiotagger/audio/generic/AudioFileWriter.logger Ljava/util/logging/Logger;
      // 390: getstatic org/jaudiotagger/logging/ErrorMessage.GENERAL_WRITE_FAILED_TO_DELETE_TEMPORARY_FILE Lorg/jaudiotagger/logging/ErrorMessage;
      // 393: bipush 1
      // 394: anewarray 4
      // 397: dup
      // 398: bipush 0
      // 399: aload 4
      // 39b: invokevirtual java/io/File.getPath ()Ljava/lang/String;
      // 39e: aastore
      // 39f: invokevirtual org/jaudiotagger/logging/ErrorMessage.getMsg ([Ljava/lang/Object;)Ljava/lang/String;
      // 3a2: invokevirtual java/util/logging/Logger.warning (Ljava/lang/String;)V
      // 3a5: aload 4
      // 3a7: astore 5
      // 3a9: goto 4c6
      // 3ac: astore 7
      // 3ae: aload 4
      // 3b0: astore 5
      // 3b2: goto 476
      // 3b5: getstatic org/jaudiotagger/audio/generic/AudioFileWriter.logger Ljava/util/logging/Logger;
      // 3b8: getstatic org/jaudiotagger/logging/ErrorMessage.GENERAL_WRITE_FAILED_TO_RENAME_TO_ORIGINAL_FILE Lorg/jaudiotagger/logging/ErrorMessage;
      // 3bb: bipush 2
      // 3bc: anewarray 4
      // 3bf: dup
      // 3c0: bipush 0
      // 3c1: aload 1
      // 3c2: invokevirtual org/jaudiotagger/audio/AudioFile.getFile ()Ljava/io/File;
      // 3c5: invokevirtual java/io/File.getPath ()Ljava/lang/String;
      // 3c8: aastore
      // 3c9: dup
      // 3ca: bipush 1
      // 3cb: aload 4
      // 3cd: invokevirtual java/io/File.getPath ()Ljava/lang/String;
      // 3d0: aastore
      // 3d1: invokevirtual org/jaudiotagger/logging/ErrorMessage.getMsg ([Ljava/lang/Object;)Ljava/lang/String;
      // 3d4: invokevirtual java/util/logging/Logger.warning (Ljava/lang/String;)V
      // 3d7: new org/jaudiotagger/audio/exceptions/CannotWriteException
      // 3da: astore 5
      // 3dc: aload 5
      // 3de: getstatic org/jaudiotagger/logging/ErrorMessage.GENERAL_WRITE_FAILED_TO_RENAME_TO_ORIGINAL_FILE Lorg/jaudiotagger/logging/ErrorMessage;
      // 3e1: bipush 2
      // 3e2: anewarray 4
      // 3e5: dup
      // 3e6: bipush 0
      // 3e7: aload 1
      // 3e8: invokevirtual org/jaudiotagger/audio/AudioFile.getFile ()Ljava/io/File;
      // 3eb: invokevirtual java/io/File.getPath ()Ljava/lang/String;
      // 3ee: aastore
      // 3ef: dup
      // 3f0: bipush 1
      // 3f1: aload 4
      // 3f3: invokevirtual java/io/File.getPath ()Ljava/lang/String;
      // 3f6: aastore
      // 3f7: invokevirtual org/jaudiotagger/logging/ErrorMessage.getMsg ([Ljava/lang/Object;)Ljava/lang/String;
      // 3fa: invokespecial org/jaudiotagger/audio/exceptions/CannotWriteException.<init> (Ljava/lang/String;)V
      // 3fd: aload 5
      // 3ff: athrow
      // 400: getstatic org/jaudiotagger/audio/generic/AudioFileWriter.logger Ljava/util/logging/Logger;
      // 403: getstatic org/jaudiotagger/logging/ErrorMessage.GENERAL_WRITE_FAILED_TO_DELETE_ORIGINAL_FILE Lorg/jaudiotagger/logging/ErrorMessage;
      // 406: bipush 2
      // 407: anewarray 4
      // 40a: dup
      // 40b: bipush 0
      // 40c: aload 1
      // 40d: invokevirtual org/jaudiotagger/audio/AudioFile.getFile ()Ljava/io/File;
      // 410: invokevirtual java/io/File.getPath ()Ljava/lang/String;
      // 413: aastore
      // 414: dup
      // 415: bipush 1
      // 416: aload 4
      // 418: invokevirtual java/io/File.getPath ()Ljava/lang/String;
      // 41b: aastore
      // 41c: invokevirtual org/jaudiotagger/logging/ErrorMessage.getMsg ([Ljava/lang/Object;)Ljava/lang/String;
      // 41f: invokevirtual java/util/logging/Logger.warning (Ljava/lang/String;)V
      // 422: new org/jaudiotagger/audio/exceptions/CannotWriteException
      // 425: astore 5
      // 427: aload 5
      // 429: getstatic org/jaudiotagger/logging/ErrorMessage.GENERAL_WRITE_FAILED_TO_DELETE_ORIGINAL_FILE Lorg/jaudiotagger/logging/ErrorMessage;
      // 42c: bipush 2
      // 42d: anewarray 4
      // 430: dup
      // 431: bipush 0
      // 432: aload 1
      // 433: invokevirtual org/jaudiotagger/audio/AudioFile.getFile ()Ljava/io/File;
      // 436: invokevirtual java/io/File.getPath ()Ljava/lang/String;
      // 439: aastore
      // 43a: dup
      // 43b: bipush 1
      // 43c: aload 4
      // 43e: invokevirtual java/io/File.getPath ()Ljava/lang/String;
      // 441: aastore
      // 442: invokevirtual org/jaudiotagger/logging/ErrorMessage.getMsg ([Ljava/lang/Object;)Ljava/lang/String;
      // 445: invokespecial org/jaudiotagger/audio/exceptions/CannotWriteException.<init> (Ljava/lang/String;)V
      // 448: aload 5
      // 44a: athrow
      // 44b: aload 6
      // 44d: astore 5
      // 44f: aload 4
      // 451: invokevirtual java/io/File.delete ()Z
      // 454: ifne 4c6
      // 457: getstatic org/jaudiotagger/audio/generic/AudioFileWriter.logger Ljava/util/logging/Logger;
      // 45a: getstatic org/jaudiotagger/logging/ErrorMessage.GENERAL_WRITE_FAILED_TO_DELETE_TEMPORARY_FILE Lorg/jaudiotagger/logging/ErrorMessage;
      // 45d: bipush 1
      // 45e: anewarray 4
      // 461: dup
      // 462: bipush 0
      // 463: aload 4
      // 465: invokevirtual java/io/File.getPath ()Ljava/lang/String;
      // 468: aastore
      // 469: invokevirtual org/jaudiotagger/logging/ErrorMessage.getMsg ([Ljava/lang/Object;)Ljava/lang/String;
      // 46c: invokevirtual java/util/logging/Logger.warning (Ljava/lang/String;)V
      // 46f: aload 6
      // 471: astore 5
      // 473: goto 4c6
      // 476: getstatic org/jaudiotagger/audio/generic/AudioFileWriter.logger Ljava/util/logging/Logger;
      // 479: astore 9
      // 47b: new java/lang/StringBuilder
      // 47e: dup
      // 47f: invokespecial java/lang/StringBuilder.<init> ()V
      // 482: astore 6
      // 484: aload 6
      // 486: ldc "AudioFileWriter exception cleaning up delete:"
      // 488: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 48b: pop
      // 48c: aload 6
      // 48e: aload 1
      // 48f: invokevirtual org/jaudiotagger/audio/AudioFile.getFile ()Ljava/io/File;
      // 492: invokevirtual java/io/File.getPath ()Ljava/lang/String;
      // 495: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 498: pop
      // 499: aload 6
      // 49b: ldc " or"
      // 49d: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 4a0: pop
      // 4a1: aload 6
      // 4a3: aload 4
      // 4a5: invokevirtual java/io/File.getAbsolutePath ()Ljava/lang/String;
      // 4a8: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 4ab: pop
      // 4ac: aload 6
      // 4ae: ldc ":"
      // 4b0: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 4b3: pop
      // 4b4: aload 6
      // 4b6: aload 7
      // 4b8: invokevirtual java/lang/StringBuilder.append (Ljava/lang/Object;)Ljava/lang/StringBuilder;
      // 4bb: pop
      // 4bc: aload 9
      // 4be: aload 6
      // 4c0: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 4c3: invokevirtual java/util/logging/Logger.severe (Ljava/lang/String;)V
      // 4c6: aload 0
      // 4c7: getfield org/jaudiotagger/audio/generic/AudioFileWriter.modificationListener Lorg/jaudiotagger/audio/generic/AudioFileModificationListener;
      // 4ca: astore 1
      // 4cb: aload 1
      // 4cc: ifnull 4d7
      // 4cf: aload 1
      // 4d0: aload 5
      // 4d2: invokeinterface org/jaudiotagger/audio/generic/AudioFileModificationListener.fileOperationFinished (Ljava/io/File;)V 2
      // 4d7: aload 8
      // 4d9: athrow
      // 4da: new org/jaudiotagger/audio/exceptions/CannotWriteException
      // 4dd: dup
      // 4de: getstatic org/jaudiotagger/logging/ErrorMessage.GENERAL_DELETE_FAILED Lorg/jaudiotagger/logging/ErrorMessage;
      // 4e1: bipush 1
      // 4e2: anewarray 4
      // 4e5: dup
      // 4e6: bipush 0
      // 4e7: aload 1
      // 4e8: invokevirtual org/jaudiotagger/audio/AudioFile.getFile ()Ljava/io/File;
      // 4eb: invokevirtual java/io/File.getPath ()Ljava/lang/String;
      // 4ee: aastore
      // 4ef: invokevirtual org/jaudiotagger/logging/ErrorMessage.getMsg ([Ljava/lang/Object;)Ljava/lang/String;
      // 4f2: invokespecial org/jaudiotagger/audio/exceptions/CannotWriteException.<init> (Ljava/lang/String;)V
      // 4f5: athrow
      // 4f6: new org/jaudiotagger/audio/exceptions/CannotWriteException
      // 4f9: dup
      // 4fa: getstatic org/jaudiotagger/logging/ErrorMessage.GENERAL_DELETE_FAILED Lorg/jaudiotagger/logging/ErrorMessage;
      // 4fd: bipush 1
      // 4fe: anewarray 4
      // 501: dup
      // 502: bipush 0
      // 503: aload 1
      // 504: invokevirtual org/jaudiotagger/audio/AudioFile.getFile ()Ljava/io/File;
      // 507: invokevirtual java/io/File.getPath ()Ljava/lang/String;
      // 50a: aastore
      // 50b: invokevirtual org/jaudiotagger/logging/ErrorMessage.getMsg ([Ljava/lang/Object;)Ljava/lang/String;
      // 50e: invokespecial org/jaudiotagger/audio/exceptions/CannotWriteException.<init> (Ljava/lang/String;)V
      // 511: athrow
   }

   protected abstract void deleteTag(RandomAccessFile var1, RandomAccessFile var2) throws CannotReadException, CannotWriteException, IOException;

   public void setAudioFileModificationListener(AudioFileModificationListener var1) {
      this.modificationListener = var1;
   }

   public void write(AudioFile param1) throws CannotWriteException {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/jaudiotagger/audio/generic/AudioFileWriter.logger Ljava/util/logging/Logger;
      // 003: astore 3
      // 004: new java/lang/StringBuilder
      // 007: dup
      // 008: invokespecial java/lang/StringBuilder.<init> ()V
      // 00b: astore 4
      // 00d: aload 4
      // 00f: ldc "Started writing tag data for file:"
      // 011: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 014: pop
      // 015: aload 4
      // 017: aload 1
      // 018: invokevirtual org/jaudiotagger/audio/AudioFile.getFile ()Ljava/io/File;
      // 01b: invokevirtual java/io/File.getName ()Ljava/lang/String;
      // 01e: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 021: pop
      // 022: aload 3
      // 023: aload 4
      // 025: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 028: invokevirtual java/util/logging/Logger.config (Ljava/lang/String;)V
      // 02b: aload 0
      // 02c: aload 1
      // 02d: invokespecial org/jaudiotagger/audio/generic/AudioFileWriter.precheckWrite (Lorg/jaudiotagger/audio/AudioFile;)V
      // 030: aload 1
      // 031: instanceof org/jaudiotagger/audio/mp3/MP3File
      // 034: ifeq 03c
      // 037: aload 1
      // 038: invokevirtual org/jaudiotagger/audio/AudioFile.commit ()V
      // 03b: return
      // 03c: aconst_null
      // 03d: astore 6
      // 03f: aload 1
      // 040: invokevirtual org/jaudiotagger/audio/AudioFile.getFile ()Ljava/io/File;
      // 043: invokevirtual java/io/File.getName ()Ljava/lang/String;
      // 046: bipush 46
      // 048: bipush 95
      // 04a: invokevirtual java/lang/String.replace (CC)Ljava/lang/String;
      // 04d: ldc ".tmp"
      // 04f: aload 1
      // 050: invokevirtual org/jaudiotagger/audio/AudioFile.getFile ()Ljava/io/File;
      // 053: invokevirtual java/io/File.getParentFile ()Ljava/io/File;
      // 056: invokestatic java/io/File.createTempFile (Ljava/lang/String;Ljava/lang/String;Ljava/io/File;)Ljava/io/File;
      // 059: astore 3
      // 05a: goto 09a
      // 05d: astore 3
      // 05e: aload 3
      // 05f: invokevirtual java/io/IOException.getMessage ()Ljava/lang/String;
      // 062: ldc "File name too long"
      // 064: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 067: ifeq 515
      // 06a: aload 1
      // 06b: invokevirtual org/jaudiotagger/audio/AudioFile.getFile ()Ljava/io/File;
      // 06e: invokevirtual java/io/File.getName ()Ljava/lang/String;
      // 071: invokevirtual java/lang/String.length ()I
      // 074: bipush 50
      // 076: if_icmple 515
      // 079: aload 1
      // 07a: invokevirtual org/jaudiotagger/audio/AudioFile.getFile ()Ljava/io/File;
      // 07d: invokevirtual java/io/File.getName ()Ljava/lang/String;
      // 080: bipush 0
      // 081: bipush 50
      // 083: invokevirtual java/lang/String.substring (II)Ljava/lang/String;
      // 086: bipush 46
      // 088: bipush 95
      // 08a: invokevirtual java/lang/String.replace (CC)Ljava/lang/String;
      // 08d: ldc ".tmp"
      // 08f: aload 1
      // 090: invokevirtual org/jaudiotagger/audio/AudioFile.getFile ()Ljava/io/File;
      // 093: invokevirtual java/io/File.getParentFile ()Ljava/io/File;
      // 096: invokestatic java/io/File.createTempFile (Ljava/lang/String;Ljava/lang/String;Ljava/io/File;)Ljava/io/File;
      // 099: astore 3
      // 09a: new java/io/RandomAccessFile
      // 09d: astore 5
      // 09f: aload 5
      // 0a1: aload 3
      // 0a2: ldc "rw"
      // 0a4: invokespecial java/io/RandomAccessFile.<init> (Ljava/io/File;Ljava/lang/String;)V
      // 0a7: new java/io/RandomAccessFile
      // 0aa: dup
      // 0ab: aload 1
      // 0ac: invokevirtual org/jaudiotagger/audio/AudioFile.getFile ()Ljava/io/File;
      // 0af: ldc "rw"
      // 0b1: invokespecial java/io/RandomAccessFile.<init> (Ljava/io/File;Ljava/lang/String;)V
      // 0b4: astore 4
      // 0b6: aload 4
      // 0b8: lconst_0
      // 0b9: invokevirtual java/io/RandomAccessFile.seek (J)V
      // 0bc: aload 5
      // 0be: lconst_0
      // 0bf: invokevirtual java/io/RandomAccessFile.seek (J)V
      // 0c2: aload 0
      // 0c3: getfield org/jaudiotagger/audio/generic/AudioFileWriter.modificationListener Lorg/jaudiotagger/audio/generic/AudioFileModificationListener;
      // 0c6: astore 6
      // 0c8: aload 6
      // 0ca: ifnull 0d6
      // 0cd: aload 6
      // 0cf: aload 1
      // 0d0: bipush 0
      // 0d1: invokeinterface org/jaudiotagger/audio/generic/AudioFileModificationListener.fileWillBeModified (Lorg/jaudiotagger/audio/AudioFile;Z)V 3
      // 0d6: aload 0
      // 0d7: aload 1
      // 0d8: invokevirtual org/jaudiotagger/audio/AudioFile.getTag ()Lorg/jaudiotagger/tag/Tag;
      // 0db: aload 4
      // 0dd: aload 5
      // 0df: invokevirtual org/jaudiotagger/audio/generic/AudioFileWriter.writeTag (Lorg/jaudiotagger/tag/Tag;Ljava/io/RandomAccessFile;Ljava/io/RandomAccessFile;)V
      // 0e2: aload 0
      // 0e3: getfield org/jaudiotagger/audio/generic/AudioFileWriter.modificationListener Lorg/jaudiotagger/audio/generic/AudioFileModificationListener;
      // 0e6: astore 6
      // 0e8: aload 6
      // 0ea: ifnull 0f6
      // 0ed: aload 6
      // 0ef: aload 1
      // 0f0: aload 3
      // 0f1: invokeinterface org/jaudiotagger/audio/generic/AudioFileModificationListener.fileModified (Lorg/jaudiotagger/audio/AudioFile;Ljava/io/File;)V 3
      // 0f6: aload 4
      // 0f8: invokevirtual java/io/RandomAccessFile.close ()V
      // 0fb: aload 5
      // 0fd: invokevirtual java/io/RandomAccessFile.close ()V
      // 100: goto 12c
      // 103: astore 4
      // 105: getstatic org/jaudiotagger/audio/generic/AudioFileWriter.logger Ljava/util/logging/Logger;
      // 108: getstatic java/util/logging/Level.WARNING Ljava/util/logging/Level;
      // 10b: getstatic org/jaudiotagger/logging/ErrorMessage.GENERAL_WRITE_PROBLEM_CLOSING_FILE_HANDLE Lorg/jaudiotagger/logging/ErrorMessage;
      // 10e: bipush 2
      // 10f: anewarray 4
      // 112: dup
      // 113: bipush 0
      // 114: aload 1
      // 115: invokevirtual org/jaudiotagger/audio/AudioFile.getFile ()Ljava/io/File;
      // 118: invokevirtual java/io/File.getAbsolutePath ()Ljava/lang/String;
      // 11b: aastore
      // 11c: dup
      // 11d: bipush 1
      // 11e: aload 4
      // 120: invokevirtual java/io/IOException.getMessage ()Ljava/lang/String;
      // 123: aastore
      // 124: invokevirtual org/jaudiotagger/logging/ErrorMessage.getMsg ([Ljava/lang/Object;)Ljava/lang/String;
      // 127: aload 4
      // 129: invokevirtual java/util/logging/Logger.log (Ljava/util/logging/Level;Ljava/lang/String;Ljava/lang/Throwable;)V
      // 12c: aload 1
      // 12d: invokevirtual org/jaudiotagger/audio/AudioFile.getFile ()Ljava/io/File;
      // 130: astore 5
      // 132: aload 3
      // 133: invokevirtual java/io/File.length ()J
      // 136: lconst_0
      // 137: lcmp
      // 138: ifle 30f
      // 13b: aload 1
      // 13c: invokevirtual org/jaudiotagger/audio/AudioFile.getFile ()Ljava/io/File;
      // 13f: invokevirtual java/io/File.getAbsoluteFile ()Ljava/io/File;
      // 142: invokevirtual java/io/File.getParentFile ()Ljava/io/File;
      // 145: invokevirtual java/io/File.getPath ()Ljava/lang/String;
      // 148: astore 4
      // 14a: new java/lang/StringBuilder
      // 14d: dup
      // 14e: invokespecial java/lang/StringBuilder.<init> ()V
      // 151: astore 6
      // 153: aload 6
      // 155: aload 1
      // 156: invokevirtual org/jaudiotagger/audio/AudioFile.getFile ()Ljava/io/File;
      // 159: invokestatic org/jaudiotagger/audio/AudioFile.getBaseFilename (Ljava/io/File;)Ljava/lang/String;
      // 15c: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 15f: pop
      // 160: aload 6
      // 162: ldc_w ".old"
      // 165: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 168: pop
      // 169: new java/io/File
      // 16c: dup
      // 16d: aload 4
      // 16f: aload 6
      // 171: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 174: invokespecial java/io/File.<init> (Ljava/lang/String;Ljava/lang/String;)V
      // 177: astore 4
      // 179: bipush 1
      // 17a: istore 2
      // 17b: aload 4
      // 17d: invokevirtual java/io/File.exists ()Z
      // 180: ifeq 1ce
      // 183: aload 1
      // 184: invokevirtual org/jaudiotagger/audio/AudioFile.getFile ()Ljava/io/File;
      // 187: invokevirtual java/io/File.getAbsoluteFile ()Ljava/io/File;
      // 18a: invokevirtual java/io/File.getParentFile ()Ljava/io/File;
      // 18d: invokevirtual java/io/File.getPath ()Ljava/lang/String;
      // 190: astore 4
      // 192: new java/lang/StringBuilder
      // 195: dup
      // 196: invokespecial java/lang/StringBuilder.<init> ()V
      // 199: astore 6
      // 19b: aload 6
      // 19d: aload 1
      // 19e: invokevirtual org/jaudiotagger/audio/AudioFile.getFile ()Ljava/io/File;
      // 1a1: invokestatic org/jaudiotagger/audio/AudioFile.getBaseFilename (Ljava/io/File;)Ljava/lang/String;
      // 1a4: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 1a7: pop
      // 1a8: aload 6
      // 1aa: ldc_w ".old"
      // 1ad: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 1b0: pop
      // 1b1: aload 6
      // 1b3: iload 2
      // 1b4: invokevirtual java/lang/StringBuilder.append (I)Ljava/lang/StringBuilder;
      // 1b7: pop
      // 1b8: new java/io/File
      // 1bb: dup
      // 1bc: aload 4
      // 1be: aload 6
      // 1c0: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 1c3: invokespecial java/io/File.<init> (Ljava/lang/String;Ljava/lang/String;)V
      // 1c6: astore 4
      // 1c8: iinc 2 1
      // 1cb: goto 17b
      // 1ce: aload 1
      // 1cf: invokevirtual org/jaudiotagger/audio/AudioFile.getFile ()Ljava/io/File;
      // 1d2: aload 4
      // 1d4: invokestatic org/jaudiotagger/audio/generic/Utils.rename (Ljava/io/File;Ljava/io/File;)Z
      // 1d7: ifne 22c
      // 1da: getstatic org/jaudiotagger/audio/generic/AudioFileWriter.logger Ljava/util/logging/Logger;
      // 1dd: getstatic java/util/logging/Level.SEVERE Ljava/util/logging/Level;
      // 1e0: getstatic org/jaudiotagger/logging/ErrorMessage.GENERAL_WRITE_FAILED_TO_RENAME_ORIGINAL_FILE_TO_BACKUP Lorg/jaudiotagger/logging/ErrorMessage;
      // 1e3: bipush 2
      // 1e4: anewarray 4
      // 1e7: dup
      // 1e8: bipush 0
      // 1e9: aload 1
      // 1ea: invokevirtual org/jaudiotagger/audio/AudioFile.getFile ()Ljava/io/File;
      // 1ed: invokevirtual java/io/File.getAbsolutePath ()Ljava/lang/String;
      // 1f0: aastore
      // 1f1: dup
      // 1f2: bipush 1
      // 1f3: aload 4
      // 1f5: invokevirtual java/io/File.getName ()Ljava/lang/String;
      // 1f8: aastore
      // 1f9: invokevirtual org/jaudiotagger/logging/ErrorMessage.getMsg ([Ljava/lang/Object;)Ljava/lang/String;
      // 1fc: invokevirtual java/util/logging/Logger.log (Ljava/util/logging/Level;Ljava/lang/String;)V
      // 1ff: aload 3
      // 200: ifnull 208
      // 203: aload 3
      // 204: invokevirtual java/io/File.delete ()Z
      // 207: pop
      // 208: new org/jaudiotagger/audio/exceptions/CannotWriteException
      // 20b: dup
      // 20c: getstatic org/jaudiotagger/logging/ErrorMessage.GENERAL_WRITE_FAILED_TO_RENAME_ORIGINAL_FILE_TO_BACKUP Lorg/jaudiotagger/logging/ErrorMessage;
      // 20f: bipush 2
      // 210: anewarray 4
      // 213: dup
      // 214: bipush 0
      // 215: aload 1
      // 216: invokevirtual org/jaudiotagger/audio/AudioFile.getFile ()Ljava/io/File;
      // 219: invokevirtual java/io/File.getPath ()Ljava/lang/String;
      // 21c: aastore
      // 21d: dup
      // 21e: bipush 1
      // 21f: aload 4
      // 221: invokevirtual java/io/File.getName ()Ljava/lang/String;
      // 224: aastore
      // 225: invokevirtual org/jaudiotagger/logging/ErrorMessage.getMsg ([Ljava/lang/Object;)Ljava/lang/String;
      // 228: invokespecial org/jaudiotagger/audio/exceptions/CannotWriteException.<init> (Ljava/lang/String;)V
      // 22b: athrow
      // 22c: aload 3
      // 22d: aload 1
      // 22e: invokevirtual org/jaudiotagger/audio/AudioFile.getFile ()Ljava/io/File;
      // 231: invokestatic org/jaudiotagger/audio/generic/Utils.rename (Ljava/io/File;Ljava/io/File;)Z
      // 234: ifne 2c7
      // 237: aload 3
      // 238: invokevirtual java/io/File.exists ()Z
      // 23b: ifne 255
      // 23e: getstatic org/jaudiotagger/audio/generic/AudioFileWriter.logger Ljava/util/logging/Logger;
      // 241: getstatic org/jaudiotagger/logging/ErrorMessage.GENERAL_WRITE_FAILED_NEW_FILE_DOESNT_EXIST Lorg/jaudiotagger/logging/ErrorMessage;
      // 244: bipush 1
      // 245: anewarray 4
      // 248: dup
      // 249: bipush 0
      // 24a: aload 3
      // 24b: invokevirtual java/io/File.getAbsolutePath ()Ljava/lang/String;
      // 24e: aastore
      // 24f: invokevirtual org/jaudiotagger/logging/ErrorMessage.getMsg ([Ljava/lang/Object;)Ljava/lang/String;
      // 252: invokevirtual java/util/logging/Logger.warning (Ljava/lang/String;)V
      // 255: aload 4
      // 257: aload 1
      // 258: invokevirtual org/jaudiotagger/audio/AudioFile.getFile ()Ljava/io/File;
      // 25b: invokevirtual java/io/File.renameTo (Ljava/io/File;)Z
      // 25e: ifne 283
      // 261: getstatic org/jaudiotagger/audio/generic/AudioFileWriter.logger Ljava/util/logging/Logger;
      // 264: getstatic org/jaudiotagger/logging/ErrorMessage.GENERAL_WRITE_FAILED_TO_RENAME_ORIGINAL_BACKUP_TO_ORIGINAL Lorg/jaudiotagger/logging/ErrorMessage;
      // 267: bipush 2
      // 268: anewarray 4
      // 26b: dup
      // 26c: bipush 0
      // 26d: aload 4
      // 26f: invokevirtual java/io/File.getAbsolutePath ()Ljava/lang/String;
      // 272: aastore
      // 273: dup
      // 274: bipush 1
      // 275: aload 1
      // 276: invokevirtual org/jaudiotagger/audio/AudioFile.getFile ()Ljava/io/File;
      // 279: invokevirtual java/io/File.getName ()Ljava/lang/String;
      // 27c: aastore
      // 27d: invokevirtual org/jaudiotagger/logging/ErrorMessage.getMsg ([Ljava/lang/Object;)Ljava/lang/String;
      // 280: invokevirtual java/util/logging/Logger.warning (Ljava/lang/String;)V
      // 283: getstatic org/jaudiotagger/audio/generic/AudioFileWriter.logger Ljava/util/logging/Logger;
      // 286: getstatic org/jaudiotagger/logging/ErrorMessage.GENERAL_WRITE_FAILED_TO_RENAME_TO_ORIGINAL_FILE Lorg/jaudiotagger/logging/ErrorMessage;
      // 289: bipush 2
      // 28a: anewarray 4
      // 28d: dup
      // 28e: bipush 0
      // 28f: aload 1
      // 290: invokevirtual org/jaudiotagger/audio/AudioFile.getFile ()Ljava/io/File;
      // 293: invokevirtual java/io/File.getAbsolutePath ()Ljava/lang/String;
      // 296: aastore
      // 297: dup
      // 298: bipush 1
      // 299: aload 3
      // 29a: invokevirtual java/io/File.getName ()Ljava/lang/String;
      // 29d: aastore
      // 29e: invokevirtual org/jaudiotagger/logging/ErrorMessage.getMsg ([Ljava/lang/Object;)Ljava/lang/String;
      // 2a1: invokevirtual java/util/logging/Logger.warning (Ljava/lang/String;)V
      // 2a4: new org/jaudiotagger/audio/exceptions/CannotWriteException
      // 2a7: dup
      // 2a8: getstatic org/jaudiotagger/logging/ErrorMessage.GENERAL_WRITE_FAILED_TO_RENAME_TO_ORIGINAL_FILE Lorg/jaudiotagger/logging/ErrorMessage;
      // 2ab: bipush 2
      // 2ac: anewarray 4
      // 2af: dup
      // 2b0: bipush 0
      // 2b1: aload 1
      // 2b2: invokevirtual org/jaudiotagger/audio/AudioFile.getFile ()Ljava/io/File;
      // 2b5: invokevirtual java/io/File.getAbsolutePath ()Ljava/lang/String;
      // 2b8: aastore
      // 2b9: dup
      // 2ba: bipush 1
      // 2bb: aload 3
      // 2bc: invokevirtual java/io/File.getName ()Ljava/lang/String;
      // 2bf: aastore
      // 2c0: invokevirtual org/jaudiotagger/logging/ErrorMessage.getMsg ([Ljava/lang/Object;)Ljava/lang/String;
      // 2c3: invokespecial org/jaudiotagger/audio/exceptions/CannotWriteException.<init> (Ljava/lang/String;)V
      // 2c6: athrow
      // 2c7: aload 4
      // 2c9: invokevirtual java/io/File.delete ()Z
      // 2cc: ifne 2e7
      // 2cf: getstatic org/jaudiotagger/audio/generic/AudioFileWriter.logger Ljava/util/logging/Logger;
      // 2d2: getstatic org/jaudiotagger/logging/ErrorMessage.GENERAL_WRITE_WARNING_UNABLE_TO_DELETE_BACKUP_FILE Lorg/jaudiotagger/logging/ErrorMessage;
      // 2d5: bipush 1
      // 2d6: anewarray 4
      // 2d9: dup
      // 2da: bipush 0
      // 2db: aload 4
      // 2dd: invokevirtual java/io/File.getAbsolutePath ()Ljava/lang/String;
      // 2e0: aastore
      // 2e1: invokevirtual org/jaudiotagger/logging/ErrorMessage.getMsg ([Ljava/lang/Object;)Ljava/lang/String;
      // 2e4: invokevirtual java/util/logging/Logger.warning (Ljava/lang/String;)V
      // 2e7: aload 3
      // 2e8: invokevirtual java/io/File.exists ()Z
      // 2eb: ifeq 32d
      // 2ee: aload 3
      // 2ef: invokevirtual java/io/File.delete ()Z
      // 2f2: ifne 32d
      // 2f5: getstatic org/jaudiotagger/audio/generic/AudioFileWriter.logger Ljava/util/logging/Logger;
      // 2f8: getstatic org/jaudiotagger/logging/ErrorMessage.GENERAL_WRITE_FAILED_TO_DELETE_TEMPORARY_FILE Lorg/jaudiotagger/logging/ErrorMessage;
      // 2fb: bipush 1
      // 2fc: anewarray 4
      // 2ff: dup
      // 300: bipush 0
      // 301: aload 3
      // 302: invokevirtual java/io/File.getPath ()Ljava/lang/String;
      // 305: aastore
      // 306: invokevirtual org/jaudiotagger/logging/ErrorMessage.getMsg ([Ljava/lang/Object;)Ljava/lang/String;
      // 309: invokevirtual java/util/logging/Logger.warning (Ljava/lang/String;)V
      // 30c: goto 32d
      // 30f: aload 3
      // 310: invokevirtual java/io/File.delete ()Z
      // 313: ifne 32d
      // 316: getstatic org/jaudiotagger/audio/generic/AudioFileWriter.logger Ljava/util/logging/Logger;
      // 319: getstatic org/jaudiotagger/logging/ErrorMessage.GENERAL_WRITE_FAILED_TO_DELETE_TEMPORARY_FILE Lorg/jaudiotagger/logging/ErrorMessage;
      // 31c: bipush 1
      // 31d: anewarray 4
      // 320: dup
      // 321: bipush 0
      // 322: aload 3
      // 323: invokevirtual java/io/File.getPath ()Ljava/lang/String;
      // 326: aastore
      // 327: invokevirtual org/jaudiotagger/logging/ErrorMessage.getMsg ([Ljava/lang/Object;)Ljava/lang/String;
      // 32a: invokevirtual java/util/logging/Logger.warning (Ljava/lang/String;)V
      // 32d: aload 0
      // 32e: getfield org/jaudiotagger/audio/generic/AudioFileWriter.modificationListener Lorg/jaudiotagger/audio/generic/AudioFileModificationListener;
      // 331: astore 1
      // 332: aload 1
      // 333: ifnull 33e
      // 336: aload 1
      // 337: aload 5
      // 339: invokeinterface org/jaudiotagger/audio/generic/AudioFileModificationListener.fileOperationFinished (Ljava/io/File;)V 2
      // 33e: return
      // 33f: astore 7
      // 341: new org/jaudiotagger/audio/exceptions/CannotWriteException
      // 344: astore 6
      // 346: aload 6
      // 348: aload 7
      // 34a: invokespecial org/jaudiotagger/audio/exceptions/CannotWriteException.<init> (Ljava/lang/Throwable;)V
      // 34d: aload 6
      // 34f: athrow
      // 350: astore 3
      // 351: goto 3f1
      // 354: astore 6
      // 356: getstatic org/jaudiotagger/audio/generic/AudioFileWriter.logger Ljava/util/logging/Logger;
      // 359: getstatic java/util/logging/Level.SEVERE Ljava/util/logging/Level;
      // 35c: getstatic org/jaudiotagger/logging/ErrorMessage.GENERAL_WRITE_FAILED_BECAUSE Lorg/jaudiotagger/logging/ErrorMessage;
      // 35f: bipush 2
      // 360: anewarray 4
      // 363: dup
      // 364: bipush 0
      // 365: aload 1
      // 366: invokevirtual org/jaudiotagger/audio/AudioFile.getFile ()Ljava/io/File;
      // 369: aastore
      // 36a: dup
      // 36b: bipush 1
      // 36c: aload 6
      // 36e: invokevirtual java/lang/Exception.getMessage ()Ljava/lang/String;
      // 371: aastore
      // 372: invokevirtual org/jaudiotagger/logging/ErrorMessage.getMsg ([Ljava/lang/Object;)Ljava/lang/String;
      // 375: aload 6
      // 377: invokevirtual java/util/logging/Logger.log (Ljava/util/logging/Level;Ljava/lang/String;Ljava/lang/Throwable;)V
      // 37a: aload 4
      // 37c: invokevirtual java/io/RandomAccessFile.close ()V
      // 37f: aload 5
      // 381: invokevirtual java/io/RandomAccessFile.close ()V
      // 384: goto 3b0
      // 387: astore 7
      // 389: getstatic org/jaudiotagger/audio/generic/AudioFileWriter.logger Ljava/util/logging/Logger;
      // 38c: getstatic java/util/logging/Level.WARNING Ljava/util/logging/Level;
      // 38f: getstatic org/jaudiotagger/logging/ErrorMessage.GENERAL_WRITE_PROBLEM_CLOSING_FILE_HANDLE Lorg/jaudiotagger/logging/ErrorMessage;
      // 392: bipush 2
      // 393: anewarray 4
      // 396: dup
      // 397: bipush 0
      // 398: aload 1
      // 399: invokevirtual org/jaudiotagger/audio/AudioFile.getFile ()Ljava/io/File;
      // 39c: invokevirtual java/io/File.getAbsolutePath ()Ljava/lang/String;
      // 39f: aastore
      // 3a0: dup
      // 3a1: bipush 1
      // 3a2: aload 7
      // 3a4: invokevirtual java/io/IOException.getMessage ()Ljava/lang/String;
      // 3a7: aastore
      // 3a8: invokevirtual org/jaudiotagger/logging/ErrorMessage.getMsg ([Ljava/lang/Object;)Ljava/lang/String;
      // 3ab: aload 7
      // 3ad: invokevirtual java/util/logging/Logger.log (Ljava/util/logging/Level;Ljava/lang/String;Ljava/lang/Throwable;)V
      // 3b0: aload 3
      // 3b1: invokevirtual java/io/File.delete ()Z
      // 3b4: ifne 3ce
      // 3b7: getstatic org/jaudiotagger/audio/generic/AudioFileWriter.logger Ljava/util/logging/Logger;
      // 3ba: getstatic org/jaudiotagger/logging/ErrorMessage.GENERAL_WRITE_FAILED_TO_DELETE_TEMPORARY_FILE Lorg/jaudiotagger/logging/ErrorMessage;
      // 3bd: bipush 1
      // 3be: anewarray 4
      // 3c1: dup
      // 3c2: bipush 0
      // 3c3: aload 3
      // 3c4: invokevirtual java/io/File.getAbsolutePath ()Ljava/lang/String;
      // 3c7: aastore
      // 3c8: invokevirtual org/jaudiotagger/logging/ErrorMessage.getMsg ([Ljava/lang/Object;)Ljava/lang/String;
      // 3cb: invokevirtual java/util/logging/Logger.warning (Ljava/lang/String;)V
      // 3ce: new org/jaudiotagger/audio/exceptions/CannotWriteException
      // 3d1: astore 3
      // 3d2: aload 3
      // 3d3: getstatic org/jaudiotagger/logging/ErrorMessage.GENERAL_WRITE_FAILED_BECAUSE Lorg/jaudiotagger/logging/ErrorMessage;
      // 3d6: bipush 2
      // 3d7: anewarray 4
      // 3da: dup
      // 3db: bipush 0
      // 3dc: aload 1
      // 3dd: invokevirtual org/jaudiotagger/audio/AudioFile.getFile ()Ljava/io/File;
      // 3e0: aastore
      // 3e1: dup
      // 3e2: bipush 1
      // 3e3: aload 6
      // 3e5: invokevirtual java/lang/Exception.getMessage ()Ljava/lang/String;
      // 3e8: aastore
      // 3e9: invokevirtual org/jaudiotagger/logging/ErrorMessage.getMsg ([Ljava/lang/Object;)Ljava/lang/String;
      // 3ec: invokespecial org/jaudiotagger/audio/exceptions/CannotWriteException.<init> (Ljava/lang/String;)V
      // 3ef: aload 3
      // 3f0: athrow
      // 3f1: aload 4
      // 3f3: invokevirtual java/io/RandomAccessFile.close ()V
      // 3f6: aload 5
      // 3f8: invokevirtual java/io/RandomAccessFile.close ()V
      // 3fb: goto 427
      // 3fe: astore 4
      // 400: getstatic org/jaudiotagger/audio/generic/AudioFileWriter.logger Ljava/util/logging/Logger;
      // 403: getstatic java/util/logging/Level.WARNING Ljava/util/logging/Level;
      // 406: getstatic org/jaudiotagger/logging/ErrorMessage.GENERAL_WRITE_PROBLEM_CLOSING_FILE_HANDLE Lorg/jaudiotagger/logging/ErrorMessage;
      // 409: bipush 2
      // 40a: anewarray 4
      // 40d: dup
      // 40e: bipush 0
      // 40f: aload 1
      // 410: invokevirtual org/jaudiotagger/audio/AudioFile.getFile ()Ljava/io/File;
      // 413: invokevirtual java/io/File.getAbsolutePath ()Ljava/lang/String;
      // 416: aastore
      // 417: dup
      // 418: bipush 1
      // 419: aload 4
      // 41b: invokevirtual java/io/IOException.getMessage ()Ljava/lang/String;
      // 41e: aastore
      // 41f: invokevirtual org/jaudiotagger/logging/ErrorMessage.getMsg ([Ljava/lang/Object;)Ljava/lang/String;
      // 422: aload 4
      // 424: invokevirtual java/util/logging/Logger.log (Ljava/util/logging/Level;Ljava/lang/String;Ljava/lang/Throwable;)V
      // 427: aload 3
      // 428: athrow
      // 429: astore 4
      // 42b: goto 434
      // 42e: astore 4
      // 430: aload 6
      // 432: astore 5
      // 434: getstatic org/jaudiotagger/audio/generic/AudioFileWriter.logger Ljava/util/logging/Logger;
      // 437: getstatic java/util/logging/Level.SEVERE Ljava/util/logging/Level;
      // 43a: getstatic org/jaudiotagger/logging/ErrorMessage.GENERAL_WRITE_FAILED_TO_OPEN_FILE_FOR_EDITING Lorg/jaudiotagger/logging/ErrorMessage;
      // 43d: bipush 1
      // 43e: anewarray 4
      // 441: dup
      // 442: bipush 0
      // 443: aload 1
      // 444: invokevirtual org/jaudiotagger/audio/AudioFile.getFile ()Ljava/io/File;
      // 447: invokevirtual java/io/File.getAbsolutePath ()Ljava/lang/String;
      // 44a: aastore
      // 44b: invokevirtual org/jaudiotagger/logging/ErrorMessage.getMsg ([Ljava/lang/Object;)Ljava/lang/String;
      // 44e: aload 4
      // 450: invokevirtual java/util/logging/Logger.log (Ljava/util/logging/Level;Ljava/lang/String;Ljava/lang/Throwable;)V
      // 453: aload 5
      // 455: ifnull 486
      // 458: aload 5
      // 45a: invokevirtual java/io/RandomAccessFile.close ()V
      // 45d: goto 486
      // 460: astore 5
      // 462: getstatic org/jaudiotagger/audio/generic/AudioFileWriter.logger Ljava/util/logging/Logger;
      // 465: getstatic java/util/logging/Level.WARNING Ljava/util/logging/Level;
      // 468: getstatic org/jaudiotagger/logging/ErrorMessage.GENERAL_WRITE_PROBLEM_CLOSING_FILE_HANDLE Lorg/jaudiotagger/logging/ErrorMessage;
      // 46b: bipush 2
      // 46c: anewarray 4
      // 46f: dup
      // 470: bipush 0
      // 471: aload 1
      // 472: invokevirtual org/jaudiotagger/audio/AudioFile.getFile ()Ljava/io/File;
      // 475: aastore
      // 476: dup
      // 477: bipush 1
      // 478: aload 4
      // 47a: invokevirtual java/io/IOException.getMessage ()Ljava/lang/String;
      // 47d: aastore
      // 47e: invokevirtual org/jaudiotagger/logging/ErrorMessage.getMsg ([Ljava/lang/Object;)Ljava/lang/String;
      // 481: aload 5
      // 483: invokevirtual java/util/logging/Logger.log (Ljava/util/logging/Level;Ljava/lang/String;Ljava/lang/Throwable;)V
      // 486: aload 3
      // 487: invokevirtual java/io/File.delete ()Z
      // 48a: ifne 4a4
      // 48d: getstatic org/jaudiotagger/audio/generic/AudioFileWriter.logger Ljava/util/logging/Logger;
      // 490: getstatic org/jaudiotagger/logging/ErrorMessage.GENERAL_WRITE_FAILED_TO_DELETE_TEMPORARY_FILE Lorg/jaudiotagger/logging/ErrorMessage;
      // 493: bipush 1
      // 494: anewarray 4
      // 497: dup
      // 498: bipush 0
      // 499: aload 3
      // 49a: invokevirtual java/io/File.getAbsolutePath ()Ljava/lang/String;
      // 49d: aastore
      // 49e: invokevirtual org/jaudiotagger/logging/ErrorMessage.getMsg ([Ljava/lang/Object;)Ljava/lang/String;
      // 4a1: invokevirtual java/util/logging/Logger.warning (Ljava/lang/String;)V
      // 4a4: new org/jaudiotagger/audio/exceptions/CannotWriteException
      // 4a7: dup
      // 4a8: getstatic org/jaudiotagger/logging/ErrorMessage.GENERAL_WRITE_FAILED_TO_OPEN_FILE_FOR_EDITING Lorg/jaudiotagger/logging/ErrorMessage;
      // 4ab: bipush 1
      // 4ac: anewarray 4
      // 4af: dup
      // 4b0: bipush 0
      // 4b1: aload 1
      // 4b2: invokevirtual org/jaudiotagger/audio/AudioFile.getFile ()Ljava/io/File;
      // 4b5: invokevirtual java/io/File.getAbsolutePath ()Ljava/lang/String;
      // 4b8: aastore
      // 4b9: invokevirtual org/jaudiotagger/logging/ErrorMessage.getMsg ([Ljava/lang/Object;)Ljava/lang/String;
      // 4bc: invokespecial org/jaudiotagger/audio/exceptions/CannotWriteException.<init> (Ljava/lang/String;)V
      // 4bf: athrow
      // 4c0: astore 3
      // 4c1: getstatic org/jaudiotagger/audio/generic/AudioFileWriter.logger Ljava/util/logging/Logger;
      // 4c4: getstatic java/util/logging/Level.SEVERE Ljava/util/logging/Level;
      // 4c7: getstatic org/jaudiotagger/logging/ErrorMessage.GENERAL_WRITE_FAILED_TO_CREATE_TEMPORARY_FILE_IN_FOLDER Lorg/jaudiotagger/logging/ErrorMessage;
      // 4ca: bipush 2
      // 4cb: anewarray 4
      // 4ce: dup
      // 4cf: bipush 0
      // 4d0: aload 1
      // 4d1: invokevirtual org/jaudiotagger/audio/AudioFile.getFile ()Ljava/io/File;
      // 4d4: invokevirtual java/io/File.getName ()Ljava/lang/String;
      // 4d7: aastore
      // 4d8: dup
      // 4d9: bipush 1
      // 4da: aload 1
      // 4db: invokevirtual org/jaudiotagger/audio/AudioFile.getFile ()Ljava/io/File;
      // 4de: invokevirtual java/io/File.getParentFile ()Ljava/io/File;
      // 4e1: invokevirtual java/io/File.getAbsolutePath ()Ljava/lang/String;
      // 4e4: aastore
      // 4e5: invokevirtual org/jaudiotagger/logging/ErrorMessage.getMsg ([Ljava/lang/Object;)Ljava/lang/String;
      // 4e8: aload 3
      // 4e9: invokevirtual java/util/logging/Logger.log (Ljava/util/logging/Level;Ljava/lang/String;Ljava/lang/Throwable;)V
      // 4ec: new org/jaudiotagger/audio/exceptions/CannotWriteException
      // 4ef: dup
      // 4f0: getstatic org/jaudiotagger/logging/ErrorMessage.GENERAL_WRITE_FAILED_TO_CREATE_TEMPORARY_FILE_IN_FOLDER Lorg/jaudiotagger/logging/ErrorMessage;
      // 4f3: bipush 2
      // 4f4: anewarray 4
      // 4f7: dup
      // 4f8: bipush 0
      // 4f9: aload 1
      // 4fa: invokevirtual org/jaudiotagger/audio/AudioFile.getFile ()Ljava/io/File;
      // 4fd: invokevirtual java/io/File.getName ()Ljava/lang/String;
      // 500: aastore
      // 501: dup
      // 502: bipush 1
      // 503: aload 1
      // 504: invokevirtual org/jaudiotagger/audio/AudioFile.getFile ()Ljava/io/File;
      // 507: invokevirtual java/io/File.getParentFile ()Ljava/io/File;
      // 50a: invokevirtual java/io/File.getAbsolutePath ()Ljava/lang/String;
      // 50d: aastore
      // 50e: invokevirtual org/jaudiotagger/logging/ErrorMessage.getMsg ([Ljava/lang/Object;)Ljava/lang/String;
      // 511: invokespecial org/jaudiotagger/audio/exceptions/CannotWriteException.<init> (Ljava/lang/String;)V
      // 514: athrow
      // 515: getstatic org/jaudiotagger/audio/generic/AudioFileWriter.logger Ljava/util/logging/Logger;
      // 518: getstatic java/util/logging/Level.SEVERE Ljava/util/logging/Level;
      // 51b: getstatic org/jaudiotagger/logging/ErrorMessage.GENERAL_WRITE_FAILED_TO_CREATE_TEMPORARY_FILE_IN_FOLDER Lorg/jaudiotagger/logging/ErrorMessage;
      // 51e: bipush 2
      // 51f: anewarray 4
      // 522: dup
      // 523: bipush 0
      // 524: aload 1
      // 525: invokevirtual org/jaudiotagger/audio/AudioFile.getFile ()Ljava/io/File;
      // 528: invokevirtual java/io/File.getName ()Ljava/lang/String;
      // 52b: aastore
      // 52c: dup
      // 52d: bipush 1
      // 52e: aload 1
      // 52f: invokevirtual org/jaudiotagger/audio/AudioFile.getFile ()Ljava/io/File;
      // 532: invokevirtual java/io/File.getParentFile ()Ljava/io/File;
      // 535: invokevirtual java/io/File.getAbsolutePath ()Ljava/lang/String;
      // 538: aastore
      // 539: invokevirtual org/jaudiotagger/logging/ErrorMessage.getMsg ([Ljava/lang/Object;)Ljava/lang/String;
      // 53c: aload 3
      // 53d: invokevirtual java/util/logging/Logger.log (Ljava/util/logging/Level;Ljava/lang/String;Ljava/lang/Throwable;)V
      // 540: new org/jaudiotagger/audio/exceptions/CannotWriteException
      // 543: dup
      // 544: getstatic org/jaudiotagger/logging/ErrorMessage.GENERAL_WRITE_FAILED_TO_CREATE_TEMPORARY_FILE_IN_FOLDER Lorg/jaudiotagger/logging/ErrorMessage;
      // 547: bipush 2
      // 548: anewarray 4
      // 54b: dup
      // 54c: bipush 0
      // 54d: aload 1
      // 54e: invokevirtual org/jaudiotagger/audio/AudioFile.getFile ()Ljava/io/File;
      // 551: invokevirtual java/io/File.getName ()Ljava/lang/String;
      // 554: aastore
      // 555: dup
      // 556: bipush 1
      // 557: aload 1
      // 558: invokevirtual org/jaudiotagger/audio/AudioFile.getFile ()Ljava/io/File;
      // 55b: invokevirtual java/io/File.getParentFile ()Ljava/io/File;
      // 55e: invokevirtual java/io/File.getAbsolutePath ()Ljava/lang/String;
      // 561: aastore
      // 562: invokevirtual org/jaudiotagger/logging/ErrorMessage.getMsg ([Ljava/lang/Object;)Ljava/lang/String;
      // 565: invokespecial org/jaudiotagger/audio/exceptions/CannotWriteException.<init> (Ljava/lang/String;)V
      // 568: athrow
   }

   protected abstract void writeTag(Tag var1, RandomAccessFile var2, RandomAccessFile var3) throws CannotReadException, CannotWriteException, IOException;
}
