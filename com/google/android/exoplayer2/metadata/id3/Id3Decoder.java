package com.google.android.exoplayer2.metadata.id3;

import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.MetadataInputBuffer;
import com.google.android.exoplayer2.metadata.SimpleMetadataDecoder;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.ParsableBitArray;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.Util;
import com.google.common.base.Ascii;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;

public final class Id3Decoder extends SimpleMetadataDecoder {
   private static final int FRAME_FLAG_V3_HAS_GROUP_IDENTIFIER = 32;
   private static final int FRAME_FLAG_V3_IS_COMPRESSED = 128;
   private static final int FRAME_FLAG_V3_IS_ENCRYPTED = 64;
   private static final int FRAME_FLAG_V4_HAS_DATA_LENGTH = 1;
   private static final int FRAME_FLAG_V4_HAS_GROUP_IDENTIFIER = 64;
   private static final int FRAME_FLAG_V4_IS_COMPRESSED = 8;
   private static final int FRAME_FLAG_V4_IS_ENCRYPTED = 4;
   private static final int FRAME_FLAG_V4_IS_UNSYNCHRONIZED = 2;
   public static final int ID3_HEADER_LENGTH = 10;
   public static final int ID3_TAG = 4801587;
   private static final int ID3_TEXT_ENCODING_ISO_8859_1 = 0;
   private static final int ID3_TEXT_ENCODING_UTF_16 = 1;
   private static final int ID3_TEXT_ENCODING_UTF_16BE = 2;
   private static final int ID3_TEXT_ENCODING_UTF_8 = 3;
   public static final Id3Decoder.FramePredicate NO_FRAMES_PREDICATE = Id3Decoder$$ExternalSyntheticLambda0.INSTANCE;
   private static final String TAG = "Id3Decoder";
   private final Id3Decoder.FramePredicate framePredicate;

   public Id3Decoder() {
      this(null);
   }

   public Id3Decoder(Id3Decoder.FramePredicate var1) {
      this.framePredicate = var1;
   }

   private static byte[] copyOfRangeIfValid(byte[] var0, int var1, int var2) {
      return var2 <= var1 ? Util.EMPTY_BYTE_ARRAY : Arrays.copyOfRange(var0, var1, var2);
   }

   private static ApicFrame decodeApicFrame(ParsableByteArray var0, int var1, int var2) throws UnsupportedEncodingException {
      int var3 = var0.readUnsignedByte();
      String var8 = getCharsetName(var3);
      int var4 = var1 - 1;
      byte[] var7 = new byte[var4];
      var0.readBytes(var7, 0, var4);
      String var10;
      if (var2 == 2) {
         String var9 = String.valueOf(Ascii.toLowerCase(new String(var7, 0, 3, "ISO-8859-1")));
         String var6;
         if (var9.length() != 0) {
            var6 = "image/".concat(var9);
         } else {
            var6 = new String("image/");
         }

         var10 = var6;
         if ("image/jpg".equals(var6)) {
            var10 = "image/jpeg";
         }

         var1 = 2;
      } else {
         var1 = indexOfZeroByte(var7, 0);
         String var15 = Ascii.toLowerCase(new String(var7, 0, var1, "ISO-8859-1"));
         var10 = var15;
         if (var15.indexOf(47) == -1) {
            String var11 = String.valueOf(var15);
            if (var11.length() != 0) {
               var10 = "image/".concat(var11);
            } else {
               var10 = new String("image/");
            }
         }
      }

      byte var14 = var7[var1 + 1];
      int var5 = var1 + 2;
      var1 = indexOfEos(var7, var5, var3);
      return new ApicFrame(var10, new String(var7, var5, var1 - var5, var8), var14 & 255, copyOfRangeIfValid(var7, var1 + delimiterLength(var3), var4));
   }

   private static BinaryFrame decodeBinaryFrame(ParsableByteArray var0, int var1, String var2) {
      byte[] var3 = new byte[var1];
      var0.readBytes(var3, 0, var1);
      return new BinaryFrame(var2, var3);
   }

   private static ChapterFrame decodeChapterFrame(ParsableByteArray var0, int var1, int var2, boolean var3, int var4, Id3Decoder.FramePredicate var5) throws UnsupportedEncodingException {
      int var6 = var0.getPosition();
      int var7 = indexOfZeroByte(var0.getData(), var6);
      String var13 = new String(var0.getData(), var6, var7 - var6, "ISO-8859-1");
      var0.setPosition(var7 + 1);
      var7 = var0.readInt();
      int var8 = var0.readInt();
      long var9 = var0.readUnsignedInt();
      if (var9 == 4294967295L) {
         var9 = -1L;
      }

      long var11 = var0.readUnsignedInt();
      if (var11 == 4294967295L) {
         var11 = -1L;
      }

      ArrayList var14 = new ArrayList();

      while (var0.getPosition() < var6 + var1) {
         Id3Frame var15 = decodeFrame(var2, var0, var3, var4, var5);
         if (var15 != null) {
            var14.add(var15);
         }
      }

      return new ChapterFrame(var13, var7, var8, var9, var11, var14.toArray(new Id3Frame[0]));
   }

   private static ChapterTocFrame decodeChapterTOCFrame(ParsableByteArray var0, int var1, int var2, boolean var3, int var4, Id3Decoder.FramePredicate var5) throws UnsupportedEncodingException {
      int var7 = var0.getPosition();
      int var6 = indexOfZeroByte(var0.getData(), var7);
      String var13 = new String(var0.getData(), var7, var6 - var7, "ISO-8859-1");
      var0.setPosition(var6 + 1);
      var6 = var0.readUnsignedByte();
      boolean var11;
      if ((var6 & 2) != 0) {
         var11 = true;
      } else {
         var11 = false;
      }

      boolean var12;
      if ((var6 & 1) != 0) {
         var12 = true;
      } else {
         var12 = false;
      }

      int var8 = var0.readUnsignedByte();
      String[] var15 = new String[var8];

      for (int var18 = 0; var18 < var8; var18++) {
         int var9 = var0.getPosition();
         int var10 = indexOfZeroByte(var0.getData(), var9);
         var15[var18] = new String(var0.getData(), var9, var10 - var9, "ISO-8859-1");
         var0.setPosition(var10 + 1);
      }

      ArrayList var14 = new ArrayList();

      while (var0.getPosition() < var7 + var1) {
         Id3Frame var16 = decodeFrame(var2, var0, var3, var4, var5);
         if (var16 != null) {
            var14.add(var16);
         }
      }

      return new ChapterTocFrame(var13, var11, var12, var15, var14.toArray(new Id3Frame[0]));
   }

   private static CommentFrame decodeCommentFrame(ParsableByteArray var0, int var1) throws UnsupportedEncodingException {
      if (var1 < 4) {
         return null;
      } else {
         int var2 = var0.readUnsignedByte();
         String var3 = getCharsetName(var2);
         byte[] var4 = new byte[3];
         var0.readBytes(var4, 0, 3);
         String var5 = new String(var4, 0, 3);
         var1 -= 4;
         var4 = new byte[var1];
         var0.readBytes(var4, 0, var1);
         var1 = indexOfEos(var4, 0, var2);
         String var6 = new String(var4, 0, var1, var3);
         var1 += delimiterLength(var2);
         return new CommentFrame(var5, var6, decodeStringIfValid(var4, var1, indexOfEos(var4, var1, var2), var3));
      }
   }

   private static Id3Frame decodeFrame(int param0, ParsableByteArray param1, boolean param2, int param3, Id3Decoder.FramePredicate param4) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: aload 1
      // 001: invokevirtual com/google/android/exoplayer2/util/ParsableByteArray.readUnsignedByte ()I
      // 004: istore 14
      // 006: aload 1
      // 007: invokevirtual com/google/android/exoplayer2/util/ParsableByteArray.readUnsignedByte ()I
      // 00a: istore 13
      // 00c: aload 1
      // 00d: invokevirtual com/google/android/exoplayer2/util/ParsableByteArray.readUnsignedByte ()I
      // 010: istore 15
      // 012: iload 0
      // 013: bipush 3
      // 014: if_icmplt 020
      // 017: aload 1
      // 018: invokevirtual com/google/android/exoplayer2/util/ParsableByteArray.readUnsignedByte ()I
      // 01b: istore 10
      // 01d: goto 023
      // 020: bipush 0
      // 021: istore 10
      // 023: iload 0
      // 024: bipush 4
      // 025: if_icmpne 06c
      // 028: aload 1
      // 029: invokevirtual com/google/android/exoplayer2/util/ParsableByteArray.readUnsignedIntToInt ()I
      // 02c: istore 6
      // 02e: iload 6
      // 030: istore 5
      // 032: iload 2
      // 033: ifne 065
      // 036: iload 6
      // 038: bipush 24
      // 03a: ishr
      // 03b: sipush 255
      // 03e: iand
      // 03f: bipush 21
      // 041: ishl
      // 042: iload 6
      // 044: sipush 255
      // 047: iand
      // 048: iload 6
      // 04a: bipush 8
      // 04c: ishr
      // 04d: sipush 255
      // 050: iand
      // 051: bipush 7
      // 053: ishl
      // 054: ior
      // 055: iload 6
      // 057: bipush 16
      // 059: ishr
      // 05a: sipush 255
      // 05d: iand
      // 05e: bipush 14
      // 060: ishl
      // 061: ior
      // 062: ior
      // 063: istore 5
      // 065: iload 5
      // 067: istore 11
      // 069: goto 083
      // 06c: iload 0
      // 06d: bipush 3
      // 06e: if_icmpne 07a
      // 071: aload 1
      // 072: invokevirtual com/google/android/exoplayer2/util/ParsableByteArray.readUnsignedIntToInt ()I
      // 075: istore 5
      // 077: goto 065
      // 07a: aload 1
      // 07b: invokevirtual com/google/android/exoplayer2/util/ParsableByteArray.readUnsignedInt24 ()I
      // 07e: istore 5
      // 080: goto 065
      // 083: iload 0
      // 084: bipush 3
      // 085: if_icmplt 091
      // 088: aload 1
      // 089: invokevirtual com/google/android/exoplayer2/util/ParsableByteArray.readUnsignedShort ()I
      // 08c: istore 9
      // 08e: goto 094
      // 091: bipush 0
      // 092: istore 9
      // 094: iload 14
      // 096: ifne 0bc
      // 099: iload 13
      // 09b: ifne 0bc
      // 09e: iload 15
      // 0a0: ifne 0bc
      // 0a3: iload 10
      // 0a5: ifne 0bc
      // 0a8: iload 11
      // 0aa: ifne 0bc
      // 0ad: iload 9
      // 0af: ifne 0bc
      // 0b2: aload 1
      // 0b3: aload 1
      // 0b4: invokevirtual com/google/android/exoplayer2/util/ParsableByteArray.limit ()I
      // 0b7: invokevirtual com/google/android/exoplayer2/util/ParsableByteArray.setPosition (I)V
      // 0ba: aconst_null
      // 0bb: areturn
      // 0bc: aload 1
      // 0bd: invokevirtual com/google/android/exoplayer2/util/ParsableByteArray.getPosition ()I
      // 0c0: iload 11
      // 0c2: iadd
      // 0c3: istore 16
      // 0c5: iload 16
      // 0c7: aload 1
      // 0c8: invokevirtual com/google/android/exoplayer2/util/ParsableByteArray.limit ()I
      // 0cb: if_icmple 0df
      // 0ce: ldc "Id3Decoder"
      // 0d0: ldc "Frame size exceeds remaining tag data"
      // 0d2: invokestatic com/google/android/exoplayer2/util/Log.w (Ljava/lang/String;Ljava/lang/String;)V
      // 0d5: aload 1
      // 0d6: aload 1
      // 0d7: invokevirtual com/google/android/exoplayer2/util/ParsableByteArray.limit ()I
      // 0da: invokevirtual com/google/android/exoplayer2/util/ParsableByteArray.setPosition (I)V
      // 0dd: aconst_null
      // 0de: areturn
      // 0df: aload 4
      // 0e1: ifnull 0ff
      // 0e4: aload 4
      // 0e6: iload 0
      // 0e7: iload 14
      // 0e9: iload 13
      // 0eb: iload 15
      // 0ed: iload 10
      // 0ef: invokeinterface com/google/android/exoplayer2/metadata/id3/Id3Decoder$FramePredicate.evaluate (IIIII)Z 6
      // 0f4: ifne 0ff
      // 0f7: aload 1
      // 0f8: iload 16
      // 0fa: invokevirtual com/google/android/exoplayer2/util/ParsableByteArray.setPosition (I)V
      // 0fd: aconst_null
      // 0fe: areturn
      // 0ff: iload 0
      // 100: bipush 3
      // 101: if_icmpne 14a
      // 104: iload 9
      // 106: sipush 128
      // 109: iand
      // 10a: ifeq 113
      // 10d: bipush 1
      // 10e: istore 5
      // 110: goto 116
      // 113: bipush 0
      // 114: istore 5
      // 116: iload 9
      // 118: bipush 64
      // 11a: iand
      // 11b: ifeq 124
      // 11e: bipush 1
      // 11f: istore 8
      // 121: goto 127
      // 124: bipush 0
      // 125: istore 8
      // 127: iload 9
      // 129: bipush 32
      // 12b: iand
      // 12c: ifeq 135
      // 12f: bipush 1
      // 130: istore 7
      // 132: goto 138
      // 135: bipush 0
      // 136: istore 7
      // 138: iload 5
      // 13a: istore 9
      // 13c: bipush 0
      // 13d: istore 12
      // 13f: iload 5
      // 141: istore 6
      // 143: iload 12
      // 145: istore 5
      // 147: goto 1c3
      // 14a: iload 0
      // 14b: bipush 4
      // 14c: if_icmpne 1b4
      // 14f: iload 9
      // 151: bipush 64
      // 153: iand
      // 154: ifeq 15d
      // 157: bipush 1
      // 158: istore 6
      // 15a: goto 160
      // 15d: bipush 0
      // 15e: istore 6
      // 160: iload 9
      // 162: bipush 8
      // 164: iand
      // 165: ifeq 16e
      // 168: bipush 1
      // 169: istore 7
      // 16b: goto 171
      // 16e: bipush 0
      // 16f: istore 7
      // 171: iload 9
      // 173: bipush 4
      // 174: iand
      // 175: ifeq 17e
      // 178: bipush 1
      // 179: istore 8
      // 17b: goto 181
      // 17e: bipush 0
      // 17f: istore 8
      // 181: iload 9
      // 183: bipush 2
      // 184: iand
      // 185: ifeq 18e
      // 188: bipush 1
      // 189: istore 5
      // 18b: goto 191
      // 18e: bipush 0
      // 18f: istore 5
      // 191: iload 9
      // 193: bipush 1
      // 194: iand
      // 195: ifeq 19e
      // 198: bipush 1
      // 199: istore 9
      // 19b: goto 1a1
      // 19e: bipush 0
      // 19f: istore 9
      // 1a1: iload 6
      // 1a3: istore 12
      // 1a5: iload 9
      // 1a7: istore 6
      // 1a9: iload 7
      // 1ab: istore 9
      // 1ad: iload 12
      // 1af: istore 7
      // 1b1: goto 1c3
      // 1b4: bipush 0
      // 1b5: istore 7
      // 1b7: bipush 0
      // 1b8: istore 6
      // 1ba: bipush 0
      // 1bb: istore 8
      // 1bd: bipush 0
      // 1be: istore 5
      // 1c0: bipush 0
      // 1c1: istore 9
      // 1c3: iload 9
      // 1c5: ifne 473
      // 1c8: iload 8
      // 1ca: ifeq 1d0
      // 1cd: goto 473
      // 1d0: iload 11
      // 1d2: istore 8
      // 1d4: iload 7
      // 1d6: ifeq 1e4
      // 1d9: iload 11
      // 1db: bipush 1
      // 1dc: isub
      // 1dd: istore 8
      // 1df: aload 1
      // 1e0: bipush 1
      // 1e1: invokevirtual com/google/android/exoplayer2/util/ParsableByteArray.skipBytes (I)V
      // 1e4: iload 8
      // 1e6: istore 7
      // 1e8: iload 6
      // 1ea: ifeq 1f8
      // 1ed: iload 8
      // 1ef: bipush 4
      // 1f0: isub
      // 1f1: istore 7
      // 1f3: aload 1
      // 1f4: bipush 4
      // 1f5: invokevirtual com/google/android/exoplayer2/util/ParsableByteArray.skipBytes (I)V
      // 1f8: iload 7
      // 1fa: istore 6
      // 1fc: iload 5
      // 1fe: ifeq 209
      // 201: aload 1
      // 202: iload 7
      // 204: invokestatic com/google/android/exoplayer2/metadata/id3/Id3Decoder.removeUnsynchronization (Lcom/google/android/exoplayer2/util/ParsableByteArray;I)I
      // 207: istore 6
      // 209: iload 14
      // 20b: bipush 84
      // 20d: if_icmpne 235
      // 210: iload 13
      // 212: bipush 88
      // 214: if_icmpne 235
      // 217: iload 15
      // 219: bipush 88
      // 21b: if_icmpne 235
      // 21e: iload 0
      // 21f: bipush 2
      // 220: if_icmpeq 22a
      // 223: iload 10
      // 225: bipush 88
      // 227: if_icmpne 235
      // 22a: aload 1
      // 22b: iload 6
      // 22d: invokestatic com/google/android/exoplayer2/metadata/id3/Id3Decoder.decodeTxxxFrame (Lcom/google/android/exoplayer2/util/ParsableByteArray;I)Lcom/google/android/exoplayer2/metadata/id3/TextInformationFrame;
      // 230: astore 4
      // 232: goto 3f9
      // 235: iload 14
      // 237: bipush 84
      // 239: if_icmpne 258
      // 23c: aload 1
      // 23d: iload 6
      // 23f: iload 0
      // 240: iload 14
      // 242: iload 13
      // 244: iload 15
      // 246: iload 10
      // 248: invokestatic com/google/android/exoplayer2/metadata/id3/Id3Decoder.getFrameId (IIIII)Ljava/lang/String;
      // 24b: invokestatic com/google/android/exoplayer2/metadata/id3/Id3Decoder.decodeTextInformationFrame (Lcom/google/android/exoplayer2/util/ParsableByteArray;ILjava/lang/String;)Lcom/google/android/exoplayer2/metadata/id3/TextInformationFrame;
      // 24e: astore 4
      // 250: goto 3f9
      // 253: astore 4
      // 255: goto 46a
      // 258: iload 14
      // 25a: bipush 87
      // 25c: if_icmpne 284
      // 25f: iload 13
      // 261: bipush 88
      // 263: if_icmpne 284
      // 266: iload 15
      // 268: bipush 88
      // 26a: if_icmpne 284
      // 26d: iload 0
      // 26e: bipush 2
      // 26f: if_icmpeq 279
      // 272: iload 10
      // 274: bipush 88
      // 276: if_icmpne 284
      // 279: aload 1
      // 27a: iload 6
      // 27c: invokestatic com/google/android/exoplayer2/metadata/id3/Id3Decoder.decodeWxxxFrame (Lcom/google/android/exoplayer2/util/ParsableByteArray;I)Lcom/google/android/exoplayer2/metadata/id3/UrlLinkFrame;
      // 27f: astore 4
      // 281: goto 3f9
      // 284: iload 14
      // 286: bipush 87
      // 288: if_icmpne 2a2
      // 28b: aload 1
      // 28c: iload 6
      // 28e: iload 0
      // 28f: iload 14
      // 291: iload 13
      // 293: iload 15
      // 295: iload 10
      // 297: invokestatic com/google/android/exoplayer2/metadata/id3/Id3Decoder.getFrameId (IIIII)Ljava/lang/String;
      // 29a: invokestatic com/google/android/exoplayer2/metadata/id3/Id3Decoder.decodeUrlLinkFrame (Lcom/google/android/exoplayer2/util/ParsableByteArray;ILjava/lang/String;)Lcom/google/android/exoplayer2/metadata/id3/UrlLinkFrame;
      // 29d: astore 4
      // 29f: goto 3f9
      // 2a2: iload 14
      // 2a4: bipush 80
      // 2a6: if_icmpne 2c9
      // 2a9: iload 13
      // 2ab: bipush 82
      // 2ad: if_icmpne 2c9
      // 2b0: iload 15
      // 2b2: bipush 73
      // 2b4: if_icmpne 2c9
      // 2b7: iload 10
      // 2b9: bipush 86
      // 2bb: if_icmpne 2c9
      // 2be: aload 1
      // 2bf: iload 6
      // 2c1: invokestatic com/google/android/exoplayer2/metadata/id3/Id3Decoder.decodePrivFrame (Lcom/google/android/exoplayer2/util/ParsableByteArray;I)Lcom/google/android/exoplayer2/metadata/id3/PrivFrame;
      // 2c4: astore 4
      // 2c6: goto 3f9
      // 2c9: iload 14
      // 2cb: bipush 71
      // 2cd: if_icmpne 2f5
      // 2d0: iload 13
      // 2d2: bipush 69
      // 2d4: if_icmpne 2f5
      // 2d7: iload 15
      // 2d9: bipush 79
      // 2db: if_icmpne 2f5
      // 2de: iload 10
      // 2e0: bipush 66
      // 2e2: if_icmpeq 2ea
      // 2e5: iload 0
      // 2e6: bipush 2
      // 2e7: if_icmpne 2f5
      // 2ea: aload 1
      // 2eb: iload 6
      // 2ed: invokestatic com/google/android/exoplayer2/metadata/id3/Id3Decoder.decodeGeobFrame (Lcom/google/android/exoplayer2/util/ParsableByteArray;I)Lcom/google/android/exoplayer2/metadata/id3/GeobFrame;
      // 2f0: astore 4
      // 2f2: goto 3f9
      // 2f5: iload 0
      // 2f6: bipush 2
      // 2f7: if_icmpne 312
      // 2fa: iload 14
      // 2fc: bipush 80
      // 2fe: if_icmpne 33a
      // 301: iload 13
      // 303: bipush 73
      // 305: if_icmpne 33a
      // 308: iload 15
      // 30a: bipush 67
      // 30c: if_icmpne 33a
      // 30f: goto 32e
      // 312: iload 14
      // 314: bipush 65
      // 316: if_icmpne 33a
      // 319: iload 13
      // 31b: bipush 80
      // 31d: if_icmpne 33a
      // 320: iload 15
      // 322: bipush 73
      // 324: if_icmpne 33a
      // 327: iload 10
      // 329: bipush 67
      // 32b: if_icmpne 33a
      // 32e: aload 1
      // 32f: iload 6
      // 331: iload 0
      // 332: invokestatic com/google/android/exoplayer2/metadata/id3/Id3Decoder.decodeApicFrame (Lcom/google/android/exoplayer2/util/ParsableByteArray;II)Lcom/google/android/exoplayer2/metadata/id3/ApicFrame;
      // 335: astore 4
      // 337: goto 3f9
      // 33a: iload 14
      // 33c: bipush 67
      // 33e: if_icmpne 366
      // 341: iload 13
      // 343: bipush 79
      // 345: if_icmpne 366
      // 348: iload 15
      // 34a: bipush 77
      // 34c: if_icmpne 366
      // 34f: iload 10
      // 351: bipush 77
      // 353: if_icmpeq 35b
      // 356: iload 0
      // 357: bipush 2
      // 358: if_icmpne 366
      // 35b: aload 1
      // 35c: iload 6
      // 35e: invokestatic com/google/android/exoplayer2/metadata/id3/Id3Decoder.decodeCommentFrame (Lcom/google/android/exoplayer2/util/ParsableByteArray;I)Lcom/google/android/exoplayer2/metadata/id3/CommentFrame;
      // 361: astore 4
      // 363: goto 3f9
      // 366: iload 14
      // 368: bipush 67
      // 36a: if_icmpne 392
      // 36d: iload 13
      // 36f: bipush 72
      // 371: if_icmpne 392
      // 374: iload 15
      // 376: bipush 65
      // 378: if_icmpne 392
      // 37b: iload 10
      // 37d: bipush 80
      // 37f: if_icmpne 392
      // 382: aload 1
      // 383: iload 6
      // 385: iload 0
      // 386: iload 2
      // 387: iload 3
      // 388: aload 4
      // 38a: invokestatic com/google/android/exoplayer2/metadata/id3/Id3Decoder.decodeChapterFrame (Lcom/google/android/exoplayer2/util/ParsableByteArray;IIZILcom/google/android/exoplayer2/metadata/id3/Id3Decoder$FramePredicate;)Lcom/google/android/exoplayer2/metadata/id3/ChapterFrame;
      // 38d: astore 4
      // 38f: goto 3f9
      // 392: iload 14
      // 394: bipush 67
      // 396: if_icmpne 3be
      // 399: iload 13
      // 39b: bipush 84
      // 39d: if_icmpne 3be
      // 3a0: iload 15
      // 3a2: bipush 79
      // 3a4: if_icmpne 3be
      // 3a7: iload 10
      // 3a9: bipush 67
      // 3ab: if_icmpne 3be
      // 3ae: aload 1
      // 3af: iload 6
      // 3b1: iload 0
      // 3b2: iload 2
      // 3b3: iload 3
      // 3b4: aload 4
      // 3b6: invokestatic com/google/android/exoplayer2/metadata/id3/Id3Decoder.decodeChapterTOCFrame (Lcom/google/android/exoplayer2/util/ParsableByteArray;IIZILcom/google/android/exoplayer2/metadata/id3/Id3Decoder$FramePredicate;)Lcom/google/android/exoplayer2/metadata/id3/ChapterTocFrame;
      // 3b9: astore 4
      // 3bb: goto 3f9
      // 3be: iload 14
      // 3c0: bipush 77
      // 3c2: if_icmpne 3e5
      // 3c5: iload 13
      // 3c7: bipush 76
      // 3c9: if_icmpne 3e5
      // 3cc: iload 15
      // 3ce: bipush 76
      // 3d0: if_icmpne 3e5
      // 3d3: iload 10
      // 3d5: bipush 84
      // 3d7: if_icmpne 3e5
      // 3da: aload 1
      // 3db: iload 6
      // 3dd: invokestatic com/google/android/exoplayer2/metadata/id3/Id3Decoder.decodeMlltFrame (Lcom/google/android/exoplayer2/util/ParsableByteArray;I)Lcom/google/android/exoplayer2/metadata/id3/MlltFrame;
      // 3e0: astore 4
      // 3e2: goto 3f9
      // 3e5: aload 1
      // 3e6: iload 6
      // 3e8: iload 0
      // 3e9: iload 14
      // 3eb: iload 13
      // 3ed: iload 15
      // 3ef: iload 10
      // 3f1: invokestatic com/google/android/exoplayer2/metadata/id3/Id3Decoder.getFrameId (IIIII)Ljava/lang/String;
      // 3f4: invokestatic com/google/android/exoplayer2/metadata/id3/Id3Decoder.decodeBinaryFrame (Lcom/google/android/exoplayer2/util/ParsableByteArray;ILjava/lang/String;)Lcom/google/android/exoplayer2/metadata/id3/BinaryFrame;
      // 3f7: astore 4
      // 3f9: aload 4
      // 3fb: ifnonnull 44f
      // 3fe: iload 0
      // 3ff: iload 14
      // 401: iload 13
      // 403: iload 15
      // 405: iload 10
      // 407: invokestatic com/google/android/exoplayer2/metadata/id3/Id3Decoder.getFrameId (IIIII)Ljava/lang/String;
      // 40a: astore 17
      // 40c: aload 17
      // 40e: invokestatic java/lang/String.valueOf (Ljava/lang/Object;)Ljava/lang/String;
      // 411: invokevirtual java/lang/String.length ()I
      // 414: istore 0
      // 415: new java/lang/StringBuilder
      // 418: astore 18
      // 41a: aload 18
      // 41c: iload 0
      // 41d: bipush 50
      // 41f: iadd
      // 420: invokespecial java/lang/StringBuilder.<init> (I)V
      // 423: aload 18
      // 425: ldc_w "Failed to decode frame: id="
      // 428: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 42b: pop
      // 42c: aload 18
      // 42e: aload 17
      // 430: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 433: pop
      // 434: aload 18
      // 436: ldc_w ", frameSize="
      // 439: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 43c: pop
      // 43d: aload 18
      // 43f: iload 6
      // 441: invokevirtual java/lang/StringBuilder.append (I)Ljava/lang/StringBuilder;
      // 444: pop
      // 445: ldc "Id3Decoder"
      // 447: aload 18
      // 449: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 44c: invokestatic com/google/android/exoplayer2/util/Log.w (Ljava/lang/String;Ljava/lang/String;)V
      // 44f: aload 1
      // 450: iload 16
      // 452: invokevirtual com/google/android/exoplayer2/util/ParsableByteArray.setPosition (I)V
      // 455: aload 4
      // 457: areturn
      // 458: astore 4
      // 45a: ldc "Id3Decoder"
      // 45c: ldc_w "Unsupported character encoding"
      // 45f: invokestatic com/google/android/exoplayer2/util/Log.w (Ljava/lang/String;Ljava/lang/String;)V
      // 462: aload 1
      // 463: iload 16
      // 465: invokevirtual com/google/android/exoplayer2/util/ParsableByteArray.setPosition (I)V
      // 468: aconst_null
      // 469: areturn
      // 46a: aload 1
      // 46b: iload 16
      // 46d: invokevirtual com/google/android/exoplayer2/util/ParsableByteArray.setPosition (I)V
      // 470: aload 4
      // 472: athrow
      // 473: ldc "Id3Decoder"
      // 475: ldc_w "Skipping unsupported compressed or encrypted frame"
      // 478: invokestatic com/google/android/exoplayer2/util/Log.w (Ljava/lang/String;Ljava/lang/String;)V
      // 47b: aload 1
      // 47c: iload 16
      // 47e: invokevirtual com/google/android/exoplayer2/util/ParsableByteArray.setPosition (I)V
      // 481: aconst_null
      // 482: areturn
   }

   private static GeobFrame decodeGeobFrame(ParsableByteArray var0, int var1) throws UnsupportedEncodingException {
      int var2 = var0.readUnsignedByte();
      String var6 = getCharsetName(var2);
      byte[] var5 = new byte[--var1];
      var0.readBytes(var5, 0, var1);
      int var3 = indexOfZeroByte(var5, 0);
      String var7 = new String(var5, 0, var3, "ISO-8859-1");
      int var4 = indexOfEos(var5, ++var3, var2);
      String var8 = decodeStringIfValid(var5, var3, var4, var6);
      var4 += delimiterLength(var2);
      var3 = indexOfEos(var5, var4, var2);
      return new GeobFrame(var7, var8, decodeStringIfValid(var5, var4, var3, var6), copyOfRangeIfValid(var5, var3 + delimiterLength(var2), var1));
   }

   private static Id3Decoder.Id3Header decodeHeader(ParsableByteArray var0) {
      if (var0.bytesLeft() < 10) {
         Log.w("Id3Decoder", "Data too short to be an ID3 tag");
         return null;
      } else {
         int var1 = var0.readUnsignedInt24();
         boolean var7 = false;
         if (var1 != 4801587) {
            String var9 = String.valueOf(String.format("%06X", var1));
            String var10;
            if (var9.length() != 0) {
               var10 = "Unexpected first three bytes of ID3 tag header: 0x".concat(var9);
            } else {
               var10 = new String("Unexpected first three bytes of ID3 tag header: 0x");
            }

            Log.w("Id3Decoder", var10);
            return null;
         } else {
            int var5 = var0.readUnsignedByte();
            var0.skipBytes(1);
            int var4 = var0.readUnsignedByte();
            int var3 = var0.readSynchSafeInt();
            if (var5 == 2) {
               boolean var2;
               if ((var4 & 64) != 0) {
                  var2 = true;
               } else {
                  var2 = false;
               }

               var1 = var3;
               if (var2) {
                  Log.w("Id3Decoder", "Skipped ID3 tag with majorVersion=2 and undefined compression scheme");
                  return null;
               }
            } else if (var5 == 3) {
               boolean var15;
               if ((var4 & 64) != 0) {
                  var15 = true;
               } else {
                  var15 = false;
               }

               var1 = var3;
               if (var15) {
                  var1 = var0.readInt();
                  var0.skipBytes(var1);
                  var1 = var3 - (var1 + 4);
               }
            } else {
               if (var5 != 4) {
                  StringBuilder var8 = new StringBuilder(57);
                  var8.append("Skipped ID3 tag with unsupported majorVersion=");
                  var8.append(var5);
                  Log.w("Id3Decoder", var8.toString());
                  return null;
               }

               boolean var13;
               if ((var4 & 64) != 0) {
                  var13 = 1;
               } else {
                  var13 = 0;
               }

               int var16 = var3;
               if (var13) {
                  var13 = var0.readSynchSafeInt();
                  var0.skipBytes(var13 - 4);
                  var16 = var3 - var13;
               }

               boolean var17;
               if ((var4 & 16) != 0) {
                  var17 = true;
               } else {
                  var17 = false;
               }

               var1 = var16;
               if (var17) {
                  var1 = var16 - 10;
               }
            }

            boolean var6 = var7;
            if (var5 < 4) {
               var6 = var7;
               if ((var4 & 128) != 0) {
                  var6 = true;
               }
            }

            return new Id3Decoder.Id3Header(var5, var6, var1);
         }
      }
   }

   private static MlltFrame decodeMlltFrame(ParsableByteArray var0, int var1) {
      int var4 = var0.readUnsignedShort();
      int var5 = var0.readUnsignedInt24();
      int var3 = var0.readUnsignedInt24();
      int var6 = var0.readUnsignedByte();
      int var2 = var0.readUnsignedByte();
      ParsableBitArray var10 = new ParsableBitArray();
      var10.reset(var0);
      int var7 = (var1 - 10) * 8 / (var6 + var2);
      int[] var12 = new int[var7];
      int[] var11 = new int[var7];

      for (int var13 = 0; var13 < var7; var13++) {
         int var8 = var10.readBits(var6);
         int var9 = var10.readBits(var2);
         var12[var13] = var8;
         var11[var13] = var9;
      }

      return new MlltFrame(var4, var5, var3, var12, var11);
   }

   private static PrivFrame decodePrivFrame(ParsableByteArray var0, int var1) throws UnsupportedEncodingException {
      byte[] var3 = new byte[var1];
      var0.readBytes(var3, 0, var1);
      int var2 = indexOfZeroByte(var3, 0);
      return new PrivFrame(new String(var3, 0, var2, "ISO-8859-1"), copyOfRangeIfValid(var3, var2 + 1, var1));
   }

   private static String decodeStringIfValid(byte[] var0, int var1, int var2, String var3) throws UnsupportedEncodingException {
      return var2 > var1 && var2 <= var0.length ? new String(var0, var1, var2 - var1, var3) : "";
   }

   private static TextInformationFrame decodeTextInformationFrame(ParsableByteArray var0, int var1, String var2) throws UnsupportedEncodingException {
      if (var1 < 1) {
         return null;
      } else {
         int var3 = var0.readUnsignedByte();
         String var4 = getCharsetName(var3);
         byte[] var5 = new byte[--var1];
         var0.readBytes(var5, 0, var1);
         return new TextInformationFrame(var2, null, new String(var5, 0, indexOfEos(var5, 0, var3), var4));
      }
   }

   private static TextInformationFrame decodeTxxxFrame(ParsableByteArray var0, int var1) throws UnsupportedEncodingException {
      if (var1 < 1) {
         return null;
      } else {
         int var2 = var0.readUnsignedByte();
         String var3 = getCharsetName(var2);
         byte[] var4 = new byte[--var1];
         var0.readBytes(var4, 0, var1);
         var1 = indexOfEos(var4, 0, var2);
         String var5 = new String(var4, 0, var1, var3);
         var1 += delimiterLength(var2);
         return new TextInformationFrame("TXXX", var5, decodeStringIfValid(var4, var1, indexOfEos(var4, var1, var2), var3));
      }
   }

   private static UrlLinkFrame decodeUrlLinkFrame(ParsableByteArray var0, int var1, String var2) throws UnsupportedEncodingException {
      byte[] var3 = new byte[var1];
      var0.readBytes(var3, 0, var1);
      return new UrlLinkFrame(var2, null, new String(var3, 0, indexOfZeroByte(var3, 0), "ISO-8859-1"));
   }

   private static UrlLinkFrame decodeWxxxFrame(ParsableByteArray var0, int var1) throws UnsupportedEncodingException {
      if (var1 < 1) {
         return null;
      } else {
         int var2 = var0.readUnsignedByte();
         String var4 = getCharsetName(var2);
         byte[] var3 = new byte[--var1];
         var0.readBytes(var3, 0, var1);
         var1 = indexOfEos(var3, 0, var2);
         String var5 = new String(var3, 0, var1, var4);
         var1 += delimiterLength(var2);
         return new UrlLinkFrame("WXXX", var5, decodeStringIfValid(var3, var1, indexOfZeroByte(var3, var1), "ISO-8859-1"));
      }
   }

   private static int delimiterLength(int var0) {
      byte var1;
      if (var0 != 0 && var0 != 3) {
         var1 = 2;
      } else {
         var1 = 1;
      }

      return var1;
   }

   private static String getCharsetName(int var0) {
      if (var0 != 1) {
         if (var0 != 2) {
            return var0 != 3 ? "ISO-8859-1" : "UTF-8";
         } else {
            return "UTF-16BE";
         }
      } else {
         return "UTF-16";
      }
   }

   private static String getFrameId(int var0, int var1, int var2, int var3, int var4) {
      String var5;
      if (var0 == 2) {
         var5 = String.format(Locale.US, "%c%c%c", var1, var2, var3);
      } else {
         var5 = String.format(Locale.US, "%c%c%c%c", var1, var2, var3, var4);
      }

      return var5;
   }

   private static int indexOfEos(byte[] var0, int var1, int var2) {
      int var4 = indexOfZeroByte(var0, var1);
      if (var2 != 0) {
         int var3 = var4;
         if (var2 != 3) {
            while (var3 < var0.length - 1) {
               if ((var3 - var1) % 2 == 0 && var0[var3 + 1] == 0) {
                  return var3;
               }

               var3 = indexOfZeroByte(var0, var3 + 1);
            }

            return var0.length;
         }
      }

      return var4;
   }

   private static int indexOfZeroByte(byte[] var0, int var1) {
      while (var1 < var0.length) {
         if (var0[var1] == 0) {
            return var1;
         }

         var1++;
      }

      return var0.length;
   }

   private static int removeUnsynchronization(ParsableByteArray var0, int var1) {
      byte[] var6 = var0.getData();
      int var4 = var0.getPosition();
      int var3 = var4;
      int var2 = var1;

      while (true) {
         int var5 = var3 + 1;
         if (var5 >= var4 + var2) {
            return var2;
         }

         var1 = var2;
         if ((var6[var3] & 255) == 255) {
            var1 = var2;
            if (var6[var5] == 0) {
               System.arraycopy(var6, var3 + 2, var6, var5, var2 - (var3 - var4) - 2);
               var1 = var2 - 1;
            }
         }

         var3 = var5;
         var2 = var1;
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static boolean validateFrames(ParsableByteArray var0, int var1, int var2, boolean var3) {
      int var8 = var0.getPosition();

      Throwable var10000;
      while (true) {
         int var4;
         try {
            var4 = var0.bytesLeft();
         } catch (Throwable var43) {
            var10000 = var43;
            boolean var10001 = false;
            break;
         }

         boolean var7 = true;
         if (var4 < var2) {
            var0.setPosition(var8);
            return true;
         }

         int var6;
         long var9;
         if (var1 >= 3) {
            try {
               var4 = var0.readInt();
               var9 = var0.readUnsignedInt();
               var6 = var0.readUnsignedShort();
            } catch (Throwable var42) {
               var10000 = var42;
               boolean var52 = false;
               break;
            }
         } else {
            int var5;
            try {
               var4 = var0.readUnsignedInt24();
               var5 = var0.readUnsignedInt24();
            } catch (Throwable var41) {
               var10000 = var41;
               boolean var53 = false;
               break;
            }

            var9 = (long)var5;
            var6 = 0;
         }

         if (var4 == 0 && var9 == 0L && var6 == 0) {
            var0.setPosition(var8);
            return true;
         }

         long var11 = var9;
         if (var1 == 4) {
            var11 = var9;
            if (!var3) {
               if ((8421504L & var9) != 0L) {
                  var0.setPosition(var8);
                  return false;
               }

               var11 = (var9 >> 24 & 255L) << 21 | var9 & 255L | (var9 >> 8 & 255L) << 7 | (var9 >> 16 & 255L) << 14;
            }
         }

         byte var49;
         label359: {
            if (var1 == 4) {
               if ((var6 & 64) != 0) {
                  var49 = 1;
               } else {
                  var49 = 0;
               }

               var45 = var49;
               if ((var6 & 1) != 0) {
                  var45 = var49;
                  var49 = var7;
                  break label359;
               }
            } else if (var1 == 3) {
               if ((var6 & 32) != 0) {
                  var49 = 1;
               } else {
                  var49 = 0;
               }

               var45 = var49;
               if ((var6 & 128) != 0) {
                  var45 = var49;
                  var49 = var7;
                  break label359;
               }
            } else {
               var45 = 0;
            }

            var49 = 0;
         }

         var6 = var45;
         if (var49) {
            var6 = var45 + 4;
         }

         if (var11 < (long)var6) {
            var0.setPosition(var8);
            return false;
         }

         try {
            var4 = var0.bytesLeft();
         } catch (Throwable var40) {
            var10000 = var40;
            boolean var54 = false;
            break;
         }

         if ((long)var4 < var11) {
            var0.setPosition(var8);
            return false;
         }

         var4 = (int)var11;

         try {
            var0.skipBytes(var4);
         } catch (Throwable var39) {
            var10000 = var39;
            boolean var55 = false;
            break;
         }
      }

      Throwable var13 = var10000;
      var0.setPosition(var8);
      throw var13;
   }

   @Override
   protected Metadata decode(MetadataInputBuffer var1, ByteBuffer var2) {
      return this.decode(var2.array(), var2.limit());
   }

   public Metadata decode(byte[] var1, int var2) {
      ArrayList var6 = new ArrayList();
      ParsableByteArray var9 = new ParsableByteArray(var1, var2);
      Id3Decoder.Id3Header var8 = decodeHeader(var9);
      if (var8 == null) {
         return null;
      } else {
         int var4 = var9.getPosition();
         byte var11;
         if (var8.majorVersion == 2) {
            var11 = 6;
         } else {
            var11 = 10;
         }

         int var3 = var8.framesSize;
         if (var8.isUnsynchronized) {
            var3 = removeUnsynchronization(var9, var8.framesSize);
         }

         var9.setLimit(var4 + var3);
         var3 = var8.majorVersion;
         boolean var5 = false;
         if (!validateFrames(var9, var3, var11, false)) {
            if (var8.majorVersion != 4 || !validateFrames(var9, 4, var11, true)) {
               var11 = var8.majorVersion;
               StringBuilder var10 = new StringBuilder(56);
               var10.append("Failed to validate ID3 tag with majorVersion=");
               var10.append(var11);
               Log.w("Id3Decoder", var10.toString());
               return null;
            }

            var5 = true;
         }

         while (var9.bytesLeft() >= var11) {
            Id3Frame var7 = decodeFrame(var8.majorVersion, var9, var5, var11, this.framePredicate);
            if (var7 != null) {
               var6.add(var7);
            }
         }

         return new Metadata(var6);
      }
   }

   public interface FramePredicate {
      boolean evaluate(int var1, int var2, int var3, int var4, int var5);
   }

   private static final class Id3Header {
      private final int framesSize;
      private final boolean isUnsynchronized;
      private final int majorVersion;

      public Id3Header(int var1, boolean var2, int var3) {
         this.majorVersion = var1;
         this.isUnsynchronized = var2;
         this.framesSize = var3;
      }
   }
}
