package org.jaudiotagger.audio.mp3;

import java.io.File;
import java.io.IOException;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.text.SimpleDateFormat;
import java.util.Locale;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.jaudiotagger.audio.AudioHeader;
import org.jaudiotagger.audio.exceptions.InvalidAudioFrameException;
import org.jaudiotagger.logging.ErrorMessage;
import org.jaudiotagger.logging.Hex;

public class MP3AudioHeader implements AudioHeader {
   private static final int CONVERTS_BYTE_TO_BITS = 8;
   private static final int CONVERT_TO_KILOBITS = 1000;
   private static final int FILE_BUFFER_SIZE = 5000;
   private static final int MIN_BUFFER_REMAINING_REQUIRED = 196;
   private static final int NO_SECONDS_IN_HOUR = 3600;
   private static final String TYPE_MP3 = "mp3";
   private static final char isVbrIdentifier = '~';
   public static Logger logger = Logger.getLogger("org.jaudiotagger.audio.mp3");
   private static final SimpleDateFormat timeInFormat = new SimpleDateFormat("ss", Locale.UK);
   private static final SimpleDateFormat timeOutFormat = new SimpleDateFormat("mm:ss", Locale.UK);
   private static final SimpleDateFormat timeOutOverAnHourFormat = new SimpleDateFormat("kk:mm:ss", Locale.UK);
   private long bitrate;
   private String encoder = "";
   private long fileSize;
   protected MPEGFrameHeader mp3FrameHeader;
   protected VbriFrame mp3VbriFrame;
   protected XingFrame mp3XingFrame;
   private long numberOfFrames;
   private long numberOfFramesEstimate;
   private long startByte;
   private double timePerFrame;
   private double trackLength;

   public MP3AudioHeader() {
   }

   public MP3AudioHeader(File var1) throws IOException, InvalidAudioFrameException {
      if (!this.seek(var1, 0L)) {
         StringBuilder var2 = new StringBuilder();
         var2.append("No audio header found within");
         var2.append(var1.getName());
         throw new InvalidAudioFrameException(var2.toString());
      }
   }

   public MP3AudioHeader(File var1, long var2) throws IOException, InvalidAudioFrameException {
      if (!this.seek(var1, var2)) {
         throw new InvalidAudioFrameException(ErrorMessage.NO_AUDIO_HEADER_FOUND.getMsg(var1.getName()));
      }
   }

   private double getTimePerFrame() {
      return this.timePerFrame;
   }

   private boolean isNextFrameValid(File var1, long var2, ByteBuffer var4, FileChannel var5) throws IOException {
      if (logger.isLoggable(Level.FINEST)) {
         Logger var9 = logger;
         StringBuilder var10 = new StringBuilder();
         var10.append("Checking next frame");
         var10.append(var1.getName());
         var10.append(":fpc:");
         var10.append(var2);
         var10.append("skipping to:");
         var10.append((long)this.mp3FrameHeader.getFrameLength() + var2);
         var9.finer(var10.toString());
      }

      int var6 = var4.position();
      int var7 = this.mp3FrameHeader.getFrameLength();
      boolean var8 = false;
      if (var7 > 4804) {
         Logger var13 = logger;
         StringBuilder var14 = new StringBuilder();
         var14.append("Frame size is too large to be a frame:");
         var14.append(this.mp3FrameHeader.getFrameLength());
         var13.finer(var14.toString());
         return false;
      } else {
         if (var4.remaining() <= this.mp3FrameHeader.getFrameLength() + 196) {
            Logger var12 = logger;
            StringBuilder var15 = new StringBuilder();
            var15.append("Buffer too small, need to reload, buffer size:");
            var15.append(var4.remaining());
            var12.finer(var15.toString());
            ((Buffer)var4).clear();
            var5.position(var2);
            var5.read(var4, var5.position());
            ((Buffer)var4).flip();
            if (var4.limit() <= 196) {
               logger.finer("Nearly at end of file, no header found:");
               return false;
            }

            if (var4.limit() <= this.mp3FrameHeader.getFrameLength() + 196) {
               logger.finer("Nearly at end of file, no room for next frame, no header found:");
               return false;
            }

            var6 = 0;
         }

         ((Buffer)var4).position(var4.position() + this.mp3FrameHeader.getFrameLength());
         label31:
         if (MPEGFrameHeader.isMPEGFrame(var4)) {
            try {
               MPEGFrameHeader.parseMPEGHeader(var4);
               logger.finer("Check next frame confirms is an audio header ");
            } catch (InvalidAudioFrameException var11) {
               logger.finer("Check next frame has identified this is not an audio header");
               break label31;
            }

            var8 = true;
         } else {
            logger.finer("isMPEGFrame has identified this is not an audio header");
         }

         ((Buffer)var4).position(var6);
         return var8;
      }
   }

   @Override
   public String getBitRate() {
      XingFrame var1 = this.mp3XingFrame;
      if (var1 != null && var1.isVbr()) {
         StringBuilder var3 = new StringBuilder();
         var3.append('~');
         var3.append(String.valueOf(this.bitrate));
         return var3.toString();
      } else if (this.mp3VbriFrame != null) {
         StringBuilder var2 = new StringBuilder();
         var2.append('~');
         var2.append(String.valueOf(this.bitrate));
         return var2.toString();
      } else {
         return String.valueOf(this.bitrate);
      }
   }

   @Override
   public long getBitRateAsNumber() {
      return this.bitrate;
   }

   @Override
   public int getBitsPerSample() {
      return 16;
   }

   @Override
   public String getChannels() {
      return this.mp3FrameHeader.getChannelModeAsString();
   }

   public String getEmphasis() {
      return this.mp3FrameHeader.getEmphasisAsString();
   }

   public String getEncoder() {
      return this.encoder;
   }

   @Override
   public String getEncodingType() {
      return "mp3";
   }

   @Override
   public String getFormat() {
      StringBuilder var1 = new StringBuilder();
      var1.append(this.mp3FrameHeader.getVersionAsString());
      var1.append(" ");
      var1.append(this.mp3FrameHeader.getLayerAsString());
      return var1.toString();
   }

   public long getMp3StartByte() {
      return this.startByte;
   }

   public String getMpegLayer() {
      return this.mp3FrameHeader.getLayerAsString();
   }

   public String getMpegVersion() {
      return this.mp3FrameHeader.getVersionAsString();
   }

   public long getNumberOfFrames() {
      return this.numberOfFrames;
   }

   public long getNumberOfFramesEstimate() {
      return this.numberOfFramesEstimate;
   }

   public double getPreciseTrackLength() {
      return this.trackLength;
   }

   @Override
   public String getSampleRate() {
      return String.valueOf(this.mp3FrameHeader.getSamplingRate());
   }

   @Override
   public int getSampleRateAsNumber() {
      return this.mp3FrameHeader.getSamplingRate();
   }

   @Override
   public int getTrackLength() {
      return (int)this.getPreciseTrackLength();
   }

   public String getTrackLengthAsString() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: aload 0
      // 01: invokevirtual org/jaudiotagger/audio/mp3/MP3AudioHeader.getTrackLength ()I
      // 04: i2l
      // 05: lstore 1
      // 06: getstatic org/jaudiotagger/audio/mp3/MP3AudioHeader.timeInFormat Ljava/text/SimpleDateFormat;
      // 09: astore 4
      // 0b: aload 4
      // 0d: monitorenter
      // 0e: aload 4
      // 10: lload 1
      // 11: invokestatic java/lang/String.valueOf (J)Ljava/lang/String;
      // 14: invokevirtual java/text/SimpleDateFormat.parse (Ljava/lang/String;)Ljava/util/Date;
      // 17: astore 3
      // 18: aload 4
      // 1a: monitorexit
      // 1b: lload 1
      // 1c: ldc2_w 3600
      // 1f: lcmp
      // 20: ifge 3d
      // 23: getstatic org/jaudiotagger/audio/mp3/MP3AudioHeader.timeOutFormat Ljava/text/SimpleDateFormat;
      // 26: astore 4
      // 28: aload 4
      // 2a: monitorenter
      // 2b: aload 4
      // 2d: aload 3
      // 2e: invokevirtual java/text/SimpleDateFormat.format (Ljava/util/Date;)Ljava/lang/String;
      // 31: astore 3
      // 32: aload 4
      // 34: monitorexit
      // 35: aload 3
      // 36: areturn
      // 37: astore 3
      // 38: aload 4
      // 3a: monitorexit
      // 3b: aload 3
      // 3c: athrow
      // 3d: getstatic org/jaudiotagger/audio/mp3/MP3AudioHeader.timeOutOverAnHourFormat Ljava/text/SimpleDateFormat;
      // 40: astore 4
      // 42: aload 4
      // 44: monitorenter
      // 45: aload 4
      // 47: aload 3
      // 48: invokevirtual java/text/SimpleDateFormat.format (Ljava/util/Date;)Ljava/lang/String;
      // 4b: astore 3
      // 4c: aload 4
      // 4e: monitorexit
      // 4f: aload 3
      // 50: areturn
      // 51: astore 3
      // 52: aload 4
      // 54: monitorexit
      // 55: aload 3
      // 56: athrow
      // 57: astore 3
      // 58: aload 4
      // 5a: monitorexit
      // 5b: aload 3
      // 5c: athrow
      // 5d: astore 5
      // 5f: getstatic org/jaudiotagger/audio/mp3/MP3AudioHeader.logger Ljava/util/logging/Logger;
      // 62: astore 3
      // 63: new java/lang/StringBuilder
      // 66: dup
      // 67: invokespecial java/lang/StringBuilder.<init> ()V
      // 6a: astore 4
      // 6c: aload 4
      // 6e: ldc_w "Unable to parse:"
      // 71: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 74: pop
      // 75: aload 4
      // 77: aload 0
      // 78: invokevirtual org/jaudiotagger/audio/mp3/MP3AudioHeader.getPreciseTrackLength ()D
      // 7b: invokevirtual java/lang/StringBuilder.append (D)Ljava/lang/StringBuilder;
      // 7e: pop
      // 7f: aload 4
      // 81: ldc_w " failed with ParseException:"
      // 84: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 87: pop
      // 88: aload 4
      // 8a: aload 5
      // 8c: invokevirtual java/text/ParseException.getMessage ()Ljava/lang/String;
      // 8f: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 92: pop
      // 93: aload 3
      // 94: aload 4
      // 96: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 99: invokevirtual java/util/logging/Logger.warning (Ljava/lang/String;)V
      // 9c: ldc ""
      // 9e: areturn
   }

   public boolean isCopyrighted() {
      return this.mp3FrameHeader.isCopyrighted();
   }

   @Override
   public boolean isLossless() {
      return false;
   }

   public boolean isOriginal() {
      return this.mp3FrameHeader.isOriginal();
   }

   public boolean isPadding() {
      return this.mp3FrameHeader.isPadding();
   }

   public boolean isPrivate() {
      return this.mp3FrameHeader.isPrivate();
   }

   public boolean isProtected() {
      return this.mp3FrameHeader.isProtected();
   }

   @Override
   public boolean isVariableBitRate() {
      XingFrame var1 = this.mp3XingFrame;
      if (var1 != null) {
         return var1.isVbr();
      } else {
         VbriFrame var2 = this.mp3VbriFrame;
         return var2 != null ? var2.isVbr() : this.mp3FrameHeader.isVariableBitRate();
      }
   }

   public boolean seek(File param1, long param2) throws IOException {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: new java/io/FileInputStream
      // 003: dup
      // 004: aload 1
      // 005: invokespecial java/io/FileInputStream.<init> (Ljava/io/File;)V
      // 008: astore 12
      // 00a: aload 12
      // 00c: invokevirtual java/io/FileInputStream.getChannel ()Ljava/nio/channels/FileChannel;
      // 00f: astore 13
      // 011: sipush 5000
      // 014: invokestatic java/nio/ByteBuffer.allocateDirect (I)Ljava/nio/ByteBuffer;
      // 017: astore 14
      // 019: aload 13
      // 01b: lload 2
      // 01c: invokevirtual java/nio/channels/FileChannel.position (J)Ljava/nio/channels/FileChannel;
      // 01f: pop
      // 020: aload 13
      // 022: aload 14
      // 024: lload 2
      // 025: invokevirtual java/nio/channels/FileChannel.read (Ljava/nio/ByteBuffer;J)I
      // 028: pop
      // 029: aload 14
      // 02b: invokevirtual java/nio/ByteBuffer.flip ()Ljava/nio/Buffer;
      // 02e: pop
      // 02f: bipush 0
      // 030: istore 8
      // 032: bipush 0
      // 033: istore 7
      // 035: bipush 0
      // 036: istore 6
      // 038: aload 14
      // 03a: invokevirtual java/nio/ByteBuffer.remaining ()I
      // 03d: sipush 196
      // 040: if_icmpgt 083
      // 043: aload 14
      // 045: invokevirtual java/nio/ByteBuffer.clear ()Ljava/nio/Buffer;
      // 048: pop
      // 049: aload 13
      // 04b: lload 2
      // 04c: invokevirtual java/nio/channels/FileChannel.position (J)Ljava/nio/channels/FileChannel;
      // 04f: pop
      // 050: aload 13
      // 052: aload 14
      // 054: aload 13
      // 056: invokevirtual java/nio/channels/FileChannel.position ()J
      // 059: invokevirtual java/nio/channels/FileChannel.read (Ljava/nio/ByteBuffer;J)I
      // 05c: pop
      // 05d: aload 14
      // 05f: invokevirtual java/nio/ByteBuffer.flip ()Ljava/nio/Buffer;
      // 062: pop
      // 063: aload 14
      // 065: invokevirtual java/nio/ByteBuffer.limit ()I
      // 068: istore 4
      // 06a: iload 4
      // 06c: sipush 196
      // 06f: if_icmpgt 083
      // 072: aload 13
      // 074: ifnull 07c
      // 077: aload 13
      // 079: invokevirtual java/nio/channels/FileChannel.close ()V
      // 07c: aload 12
      // 07e: invokevirtual java/io/FileInputStream.close ()V
      // 081: bipush 0
      // 082: ireturn
      // 083: aload 14
      // 085: invokestatic org/jaudiotagger/audio/mp3/MPEGFrameHeader.isMPEGFrame (Ljava/nio/ByteBuffer;)Z
      // 088: istore 9
      // 08a: iload 6
      // 08c: istore 5
      // 08e: iload 9
      // 090: ifeq 159
      // 093: getstatic org/jaudiotagger/audio/mp3/MP3AudioHeader.logger Ljava/util/logging/Logger;
      // 096: getstatic java/util/logging/Level.FINEST Ljava/util/logging/Level;
      // 099: invokevirtual java/util/logging/Logger.isLoggable (Ljava/util/logging/Level;)Z
      // 09c: ifeq 0c8
      // 09f: getstatic org/jaudiotagger/audio/mp3/MP3AudioHeader.logger Ljava/util/logging/Logger;
      // 0a2: astore 16
      // 0a4: new java/lang/StringBuilder
      // 0a7: astore 15
      // 0a9: aload 15
      // 0ab: invokespecial java/lang/StringBuilder.<init> ()V
      // 0ae: aload 15
      // 0b0: ldc_w "Found Possible header at:"
      // 0b3: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 0b6: pop
      // 0b7: aload 15
      // 0b9: lload 2
      // 0ba: invokevirtual java/lang/StringBuilder.append (J)Ljava/lang/StringBuilder;
      // 0bd: pop
      // 0be: aload 16
      // 0c0: aload 15
      // 0c2: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 0c5: invokevirtual java/util/logging/Logger.finest (Ljava/lang/String;)V
      // 0c8: aload 14
      // 0ca: invokestatic org/jaudiotagger/audio/mp3/MPEGFrameHeader.parseMPEGHeader (Ljava/nio/ByteBuffer;)Lorg/jaudiotagger/audio/mp3/MPEGFrameHeader;
      // 0cd: astore 15
      // 0cf: aload 0
      // 0d0: aload 15
      // 0d2: putfield org/jaudiotagger/audio/mp3/MP3AudioHeader.mp3FrameHeader Lorg/jaudiotagger/audio/mp3/MPEGFrameHeader;
      // 0d5: aload 14
      // 0d7: aload 15
      // 0d9: invokestatic org/jaudiotagger/audio/mp3/XingFrame.isXingFrame (Ljava/nio/ByteBuffer;Lorg/jaudiotagger/audio/mp3/MPEGFrameHeader;)Ljava/nio/ByteBuffer;
      // 0dc: astore 15
      // 0de: aload 15
      // 0e0: ifnull 104
      // 0e3: getstatic org/jaudiotagger/audio/mp3/MP3AudioHeader.logger Ljava/util/logging/Logger;
      // 0e6: getstatic java/util/logging/Level.FINEST Ljava/util/logging/Level;
      // 0e9: invokevirtual java/util/logging/Logger.isLoggable (Ljava/util/logging/Level;)Z
      // 0ec: ifeq 0f8
      // 0ef: getstatic org/jaudiotagger/audio/mp3/MP3AudioHeader.logger Ljava/util/logging/Logger;
      // 0f2: ldc_w "Found Possible XingHeader"
      // 0f5: invokevirtual java/util/logging/Logger.finest (Ljava/lang/String;)V
      // 0f8: aload 0
      // 0f9: aload 15
      // 0fb: invokestatic org/jaudiotagger/audio/mp3/XingFrame.parseXingFrame (Ljava/nio/ByteBuffer;)Lorg/jaudiotagger/audio/mp3/XingFrame;
      // 0fe: putfield org/jaudiotagger/audio/mp3/MP3AudioHeader.mp3XingFrame Lorg/jaudiotagger/audio/mp3/XingFrame;
      // 101: goto 132
      // 104: aload 14
      // 106: aload 0
      // 107: getfield org/jaudiotagger/audio/mp3/MP3AudioHeader.mp3FrameHeader Lorg/jaudiotagger/audio/mp3/MPEGFrameHeader;
      // 10a: invokestatic org/jaudiotagger/audio/mp3/VbriFrame.isVbriFrame (Ljava/nio/ByteBuffer;Lorg/jaudiotagger/audio/mp3/MPEGFrameHeader;)Ljava/nio/ByteBuffer;
      // 10d: astore 15
      // 10f: aload 15
      // 111: ifnull 138
      // 114: getstatic org/jaudiotagger/audio/mp3/MP3AudioHeader.logger Ljava/util/logging/Logger;
      // 117: getstatic java/util/logging/Level.FINEST Ljava/util/logging/Level;
      // 11a: invokevirtual java/util/logging/Logger.isLoggable (Ljava/util/logging/Level;)Z
      // 11d: ifeq 129
      // 120: getstatic org/jaudiotagger/audio/mp3/MP3AudioHeader.logger Ljava/util/logging/Logger;
      // 123: ldc_w "Found Possible VbriHeader"
      // 126: invokevirtual java/util/logging/Logger.finest (Ljava/lang/String;)V
      // 129: aload 0
      // 12a: aload 15
      // 12c: invokestatic org/jaudiotagger/audio/mp3/VbriFrame.parseVBRIFrame (Ljava/nio/ByteBuffer;)Lorg/jaudiotagger/audio/mp3/VbriFrame;
      // 12f: putfield org/jaudiotagger/audio/mp3/MP3AudioHeader.mp3VbriFrame Lorg/jaudiotagger/audio/mp3/VbriFrame;
      // 132: bipush 1
      // 133: istore 5
      // 135: goto 17a
      // 138: aload 0
      // 139: aload 1
      // 13a: lload 2
      // 13b: aload 14
      // 13d: aload 13
      // 13f: invokespecial org/jaudiotagger/audio/mp3/MP3AudioHeader.isNextFrameValid (Ljava/io/File;JLjava/nio/ByteBuffer;Ljava/nio/channels/FileChannel;)Z
      // 142: istore 6
      // 144: iload 6
      // 146: istore 5
      // 148: iload 6
      // 14a: ifeq 159
      // 14d: iload 6
      // 14f: istore 5
      // 151: goto 17a
      // 154: astore 15
      // 156: bipush 1
      // 157: istore 5
      // 159: aload 14
      // 15b: aload 14
      // 15d: invokevirtual java/nio/ByteBuffer.position ()I
      // 160: bipush 1
      // 161: iadd
      // 162: invokevirtual java/nio/ByteBuffer.position (I)Ljava/nio/Buffer;
      // 165: pop
      // 166: lload 2
      // 167: lconst_1
      // 168: ladd
      // 169: lstore 10
      // 16b: iload 5
      // 16d: istore 6
      // 16f: lload 10
      // 171: lstore 2
      // 172: iload 5
      // 174: ifeq 038
      // 177: lload 10
      // 179: lstore 2
      // 17a: iload 5
      // 17c: istore 6
      // 17e: lload 2
      // 17f: lstore 10
      // 181: aload 13
      // 183: ifnull 192
      // 186: aload 13
      // 188: invokevirtual java/nio/channels/FileChannel.close ()V
      // 18b: lload 2
      // 18c: lstore 10
      // 18e: iload 5
      // 190: istore 6
      // 192: aload 12
      // 194: invokevirtual java/io/FileInputStream.close ()V
      // 197: goto 1d1
      // 19a: astore 1
      // 19b: goto 22b
      // 19e: astore 1
      // 19f: getstatic org/jaudiotagger/audio/mp3/MP3AudioHeader.logger Ljava/util/logging/Logger;
      // 1a2: getstatic java/util/logging/Level.SEVERE Ljava/util/logging/Level;
      // 1a5: ldc_w "IOException occurred whilst trying to find sync"
      // 1a8: aload 1
      // 1a9: invokevirtual java/util/logging/Logger.log (Ljava/util/logging/Level;Ljava/lang/String;Ljava/lang/Throwable;)V
      // 1ac: aload 1
      // 1ad: athrow
      // 1ae: astore 14
      // 1b0: getstatic org/jaudiotagger/audio/mp3/MP3AudioHeader.logger Ljava/util/logging/Logger;
      // 1b3: getstatic java/util/logging/Level.WARNING Ljava/util/logging/Level;
      // 1b6: ldc_w "Reached end of file without finding sync match"
      // 1b9: aload 14
      // 1bb: invokevirtual java/util/logging/Logger.log (Ljava/util/logging/Level;Ljava/lang/String;Ljava/lang/Throwable;)V
      // 1be: iload 8
      // 1c0: istore 6
      // 1c2: lload 2
      // 1c3: lstore 10
      // 1c5: aload 13
      // 1c7: ifnull 192
      // 1ca: iload 7
      // 1cc: istore 5
      // 1ce: goto 186
      // 1d1: getstatic org/jaudiotagger/audio/mp3/MP3AudioHeader.logger Ljava/util/logging/Logger;
      // 1d4: getstatic java/util/logging/Level.FINEST Ljava/util/logging/Level;
      // 1d7: invokevirtual java/util/logging/Logger.isLoggable (Ljava/util/logging/Level;)Z
      // 1da: ifeq 206
      // 1dd: getstatic org/jaudiotagger/audio/mp3/MP3AudioHeader.logger Ljava/util/logging/Logger;
      // 1e0: astore 13
      // 1e2: new java/lang/StringBuilder
      // 1e5: dup
      // 1e6: invokespecial java/lang/StringBuilder.<init> ()V
      // 1e9: astore 12
      // 1eb: aload 12
      // 1ed: ldc_w "Return found matching mp3 header starting at"
      // 1f0: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 1f3: pop
      // 1f4: aload 12
      // 1f6: lload 10
      // 1f8: invokevirtual java/lang/StringBuilder.append (J)Ljava/lang/StringBuilder;
      // 1fb: pop
      // 1fc: aload 13
      // 1fe: aload 12
      // 200: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 203: invokevirtual java/util/logging/Logger.finer (Ljava/lang/String;)V
      // 206: aload 0
      // 207: aload 1
      // 208: invokevirtual java/io/File.length ()J
      // 20b: invokevirtual org/jaudiotagger/audio/mp3/MP3AudioHeader.setFileSize (J)V
      // 20e: aload 0
      // 20f: lload 10
      // 211: invokevirtual org/jaudiotagger/audio/mp3/MP3AudioHeader.setMp3StartByte (J)V
      // 214: aload 0
      // 215: invokevirtual org/jaudiotagger/audio/mp3/MP3AudioHeader.setTimePerFrame ()V
      // 218: aload 0
      // 219: invokevirtual org/jaudiotagger/audio/mp3/MP3AudioHeader.setNumberOfFrames ()V
      // 21c: aload 0
      // 21d: invokevirtual org/jaudiotagger/audio/mp3/MP3AudioHeader.setTrackLength ()V
      // 220: aload 0
      // 221: invokevirtual org/jaudiotagger/audio/mp3/MP3AudioHeader.setBitRate ()V
      // 224: aload 0
      // 225: invokevirtual org/jaudiotagger/audio/mp3/MP3AudioHeader.setEncoder ()V
      // 228: iload 6
      // 22a: ireturn
      // 22b: aload 13
      // 22d: ifnull 235
      // 230: aload 13
      // 232: invokevirtual java/nio/channels/FileChannel.close ()V
      // 235: aload 12
      // 237: invokevirtual java/io/FileInputStream.close ()V
      // 23a: aload 1
      // 23b: athrow
      // 23c: astore 15
      // 23e: iload 6
      // 240: istore 5
      // 242: goto 159
      // 245: astore 14
      // 247: goto 132
   }

   protected void setBitRate() {
      XingFrame var1 = this.mp3XingFrame;
      if (var1 == null || !var1.isVbr()) {
         VbriFrame var2 = this.mp3VbriFrame;
         if (var2 != null) {
            if (var2.getAudioSize() > 0) {
               this.bitrate = (long)((double)(this.mp3VbriFrame.getAudioSize() * 8) / (this.timePerFrame * (double)this.getNumberOfFrames() * 1000.0));
            } else {
               this.bitrate = (long)((double)((this.fileSize - this.startByte) * 8L) / (this.timePerFrame * (double)this.getNumberOfFrames() * 1000.0));
            }
         } else {
            this.bitrate = (long)this.mp3FrameHeader.getBitRate().intValue();
         }
      } else if (this.mp3XingFrame.isAudioSizeEnabled() && this.mp3XingFrame.getAudioSize() > 0) {
         this.bitrate = (long)((double)(this.mp3XingFrame.getAudioSize() * 8) / (this.timePerFrame * (double)this.getNumberOfFrames() * 1000.0));
      } else {
         this.bitrate = (long)((double)((this.fileSize - this.startByte) * 8L) / (this.timePerFrame * (double)this.getNumberOfFrames() * 1000.0));
      }
   }

   protected void setEncoder() {
      XingFrame var1 = this.mp3XingFrame;
      if (var1 != null) {
         if (var1.getLameFrame() != null) {
            this.encoder = this.mp3XingFrame.getLameFrame().getEncoder();
         }
      } else {
         VbriFrame var2 = this.mp3VbriFrame;
         if (var2 != null) {
            this.encoder = var2.getEncoder();
         }
      }
   }

   protected void setFileSize(long var1) {
      this.fileSize = var1;
   }

   protected void setMp3StartByte(long var1) {
      this.startByte = var1;
   }

   protected void setNumberOfFrames() {
      this.numberOfFramesEstimate = (this.fileSize - this.startByte) / (long)this.mp3FrameHeader.getFrameLength();
      XingFrame var1 = this.mp3XingFrame;
      if (var1 != null && var1.isFrameCountEnabled()) {
         this.numberOfFrames = (long)this.mp3XingFrame.getFrameCount();
      } else {
         VbriFrame var2 = this.mp3VbriFrame;
         if (var2 != null) {
            this.numberOfFrames = (long)var2.getFrameCount();
         } else {
            this.numberOfFrames = this.numberOfFramesEstimate;
         }
      }
   }

   protected void setTimePerFrame() {
      this.timePerFrame = (double)this.mp3FrameHeader.getNoOfSamples() / this.mp3FrameHeader.getSamplingRate().doubleValue();
      if ((this.mp3FrameHeader.getVersion() == 2 || this.mp3FrameHeader.getVersion() == 0)
         && (this.mp3FrameHeader.getLayer() == 2 || this.mp3FrameHeader.getLayer() == 1)
         && this.mp3FrameHeader.getNumberOfChannels() == 1) {
         this.timePerFrame /= 2.0;
      }
   }

   protected void setTrackLength() {
      this.trackLength = (double)this.numberOfFrames * this.getTimePerFrame();
   }

   @Override
   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("fileSize:");
      var1.append(this.fileSize);
      var1.append(" encoder:");
      var1.append(this.encoder);
      var1.append(" startByte:");
      var1.append(Hex.asHex(this.startByte));
      var1.append(" numberOfFrames:");
      var1.append(this.numberOfFrames);
      var1.append(" numberOfFramesEst:");
      var1.append(this.numberOfFramesEstimate);
      var1.append(" timePerFrame:");
      var1.append(this.timePerFrame);
      var1.append(" bitrate:");
      var1.append(this.bitrate);
      var1.append(" trackLength:");
      var1.append(this.getTrackLengthAsString());
      String var3 = var1.toString();
      String var4;
      if (this.mp3FrameHeader != null) {
         StringBuilder var2 = new StringBuilder();
         var2.append(var3);
         var2.append(this.mp3FrameHeader.toString());
         var4 = var2.toString();
      } else {
         StringBuilder var7 = new StringBuilder();
         var7.append(var3);
         var7.append(" mpegframeheader:false");
         var4 = var7.toString();
      }

      String var5;
      if (this.mp3XingFrame != null) {
         StringBuilder var8 = new StringBuilder();
         var8.append(var4);
         var8.append(this.mp3XingFrame.toString());
         var5 = var8.toString();
      } else {
         StringBuilder var9 = new StringBuilder();
         var9.append(var4);
         var9.append(" mp3XingFrame:false");
         var5 = var9.toString();
      }

      String var6;
      if (this.mp3VbriFrame != null) {
         StringBuilder var10 = new StringBuilder();
         var10.append(var5);
         var10.append(this.mp3VbriFrame.toString());
         var6 = var10.toString();
      } else {
         StringBuilder var11 = new StringBuilder();
         var11.append(var5);
         var11.append(" mp3VbriFrame:false");
         var6 = var11.toString();
      }

      return var6;
   }
}
