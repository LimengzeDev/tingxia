package com.google.android.exoplayer2.extractor;

import android.util.Base64;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.flac.PictureFrame;
import com.google.android.exoplayer2.metadata.vorbis.VorbisComment;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.Util;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public final class VorbisUtil {
   private static final String TAG = "VorbisUtil";

   private VorbisUtil() {
   }

   public static int iLog(int var0) {
      int var1 = 0;

      while (var0 > 0) {
         var1++;
         var0 >>>= 1;
      }

      return var1;
   }

   private static long mapType1QuantValues(long var0, long var2) {
      return (long)Math.floor(Math.pow((double)var0, 1.0 / (double)var2));
   }

   public static Metadata parseVorbisComments(List<String> var0) {
      ArrayList var3 = new ArrayList();

      for (int var1 = 0; var1 < var0.size(); var1++) {
         String var4 = (String)var0.get(var1);
         String[] var2 = Util.splitAtFirst(var4, "=");
         if (var2.length != 2) {
            String var7 = String.valueOf(var4);
            String var8;
            if (var7.length() != 0) {
               var8 = "Failed to parse Vorbis comment: ".concat(var7);
            } else {
               var8 = new String("Failed to parse Vorbis comment: ");
            }

            Log.w("VorbisUtil", var8);
         } else if (var2[0].equals("METADATA_BLOCK_PICTURE")) {
            try {
               byte[] var9 = Base64.decode(var2[1], 0);
               ParsableByteArray var10 = new ParsableByteArray(var9);
               var3.add(PictureFrame.fromPictureBlock(var10));
            } catch (RuntimeException var5) {
               Log.w("VorbisUtil", "Failed to parse vorbis picture", var5);
            }
         } else {
            var3.add(new VorbisComment(var2[0], var2[1]));
         }
      }

      Metadata var6;
      if (var3.isEmpty()) {
         var6 = null;
      } else {
         var6 = new Metadata(var3);
      }

      return var6;
   }

   private static VorbisUtil.CodeBook readBook(VorbisBitArray var0) throws ParserException {
      if (var0.readBits(24) != 5653314) {
         int var16 = var0.getPosition();
         StringBuilder var13 = new StringBuilder(66);
         var13.append("expected code book to start with [0x56, 0x43, 0x42] at ");
         var13.append(var16);
         throw ParserException.createForMalformedContainer(var13.toString(), null);
      } else {
         int var5 = var0.readBits(16);
         int var4 = var0.readBits(24);
         long[] var11 = new long[var4];
         boolean var7 = var0.readBit();
         long var9 = 0L;
         int var1 = 0;
         if (!var7) {
            for (boolean var8 = var0.readBit(); var1 < var4; var1++) {
               if (var8) {
                  if (var0.readBit()) {
                     var11[var1] = (long)(var0.readBits(5) + 1);
                  } else {
                     var11[var1] = 0L;
                  }
               } else {
                  var11[var1] = (long)(var0.readBits(5) + 1);
               }
            }
         } else {
            var1 = var0.readBits(5) + 1;

            for (int var2 = 0; var2 < var4; var1++) {
               int var6 = var0.readBits(iLog(var4 - var2));

               for (int var3 = 0; var3 < var6 && var2 < var4; var3++) {
                  var11[var2] = (long)var1;
                  var2++;
               }
            }
         }

         int var17 = var0.readBits(4);
         if (var17 > 2) {
            StringBuilder var12 = new StringBuilder(53);
            var12.append("lookup type greater than 2 not decodable: ");
            var12.append(var17);
            throw ParserException.createForMalformedContainer(var12.toString(), null);
         } else {
            if (var17 == 1 || var17 == 2) {
               var0.skipBits(32);
               var0.skipBits(32);
               var1 = var0.readBits(4);
               var0.skipBits(1);
               if (var17 == 1) {
                  if (var5 != 0) {
                     var9 = mapType1QuantValues((long)var4, (long)var5);
                  }
               } else {
                  var9 = (long)var4 * (long)var5;
               }

               var0.skipBits((int)(var9 * (long)(var1 + 1)));
            }

            return new VorbisUtil.CodeBook(var5, var4, var11, var17, var7);
         }
      }
   }

   private static void readFloors(VorbisBitArray var0) throws ParserException {
      int var5 = var0.readBits(6);

      for (int var1 = 0; var1 < var5 + 1; var1++) {
         int var2 = var0.readBits(16);
         if (var2 == 0) {
            var0.skipBits(8);
            var0.skipBits(16);
            var0.skipBits(16);
            var0.skipBits(6);
            var0.skipBits(8);
            int var17 = var0.readBits(4);

            for (int var14 = 0; var14 < var17 + 1; var14++) {
               var0.skipBits(8);
            }
         } else {
            if (var2 != 1) {
               StringBuilder var10 = new StringBuilder(52);
               var10.append("floor type greater than 1 not decodable: ");
               var10.append(var2);
               throw ParserException.createForMalformedContainer(var10.toString(), null);
            }

            int var6 = var0.readBits(5);
            int var3 = -1;
            int[] var8 = new int[var6];
            var2 = 0;

            while (var2 < var6) {
               var8[var2] = var0.readBits(4);
               int var4 = var3;
               if (var8[var2] > var3) {
                  var4 = var8[var2];
               }

               var2++;
               var3 = var4;
            }

            int var18 = var3 + 1;
            int[] var9 = new int[var18];

            for (int var12 = 0; var12 < var18; var12++) {
               var9[var12] = var0.readBits(3) + 1;
               int var7 = var0.readBits(2);
               if (var7 > 0) {
                  var0.skipBits(8);
               }

               for (int var15 = 0; var15 < 1 << var7; var15++) {
                  var0.skipBits(8);
               }
            }

            var0.skipBits(2);
            int var20 = var0.readBits(4);
            var3 = 0;
            var18 = 0;

            for (int var13 = 0; var3 < var6; var3++) {
               for (var18 += var9[var8[var3]]; var13 < var18; var13++) {
                  var0.skipBits(var20);
               }
            }
         }
      }
   }

   private static void readMappings(int var0, VorbisBitArray var1) throws ParserException {
      int var5 = var1.readBits(6);

      for (int var2 = 0; var2 < var5 + 1; var2++) {
         int var3 = var1.readBits(16);
         if (var3 != 0) {
            StringBuilder var8 = new StringBuilder(52);
            var8.append("mapping type other than 0 not supported: ");
            var8.append(var3);
            Log.e("VorbisUtil", var8.toString());
         } else {
            if (var1.readBit()) {
               var3 = var1.readBits(4) + 1;
            } else {
               var3 = 1;
            }

            if (var1.readBit()) {
               int var6 = var1.readBits(8);

               for (int var4 = 0; var4 < var6 + 1; var4++) {
                  int var7 = var0 - 1;
                  var1.skipBits(iLog(var7));
                  var1.skipBits(iLog(var7));
               }
            }

            if (var1.readBits(2) != 0) {
               throw ParserException.createForMalformedContainer("to reserved bits must be zero after mapping coupling steps", null);
            }

            if (var3 > 1) {
               for (int var10 = 0; var10 < var0; var10++) {
                  var1.skipBits(4);
               }
            }

            for (int var11 = 0; var11 < var3; var11++) {
               var1.skipBits(8);
               var1.skipBits(8);
               var1.skipBits(8);
            }
         }
      }
   }

   private static VorbisUtil.Mode[] readModes(VorbisBitArray var0) {
      int var2 = var0.readBits(6) + 1;
      VorbisUtil.Mode[] var3 = new VorbisUtil.Mode[var2];

      for (int var1 = 0; var1 < var2; var1++) {
         var3[var1] = new VorbisUtil.Mode(var0.readBit(), var0.readBits(16), var0.readBits(16), var0.readBits(8));
      }

      return var3;
   }

   private static void readResidues(VorbisBitArray var0) throws ParserException {
      int var4 = var0.readBits(6);

      for (int var1 = 0; var1 < var4 + 1; var1++) {
         if (var0.readBits(16) > 2) {
            throw ParserException.createForMalformedContainer("residueType greater than 2 is not decodable", null);
         }

         var0.skipBits(24);
         var0.skipBits(24);
         var0.skipBits(24);
         int var5 = var0.readBits(6) + 1;
         var0.skipBits(8);
         int[] var7 = new int[var5];

         for (int var2 = 0; var2 < var5; var2++) {
            int var6 = var0.readBits(3);
            int var3;
            if (var0.readBit()) {
               var3 = var0.readBits(5);
            } else {
               var3 = 0;
            }

            var7[var2] = var3 * 8 + var6;
         }

         for (int var8 = 0; var8 < var5; var8++) {
            for (int var9 = 0; var9 < 8; var9++) {
               if ((var7[var8] & 1 << var9) != 0) {
                  var0.skipBits(8);
               }
            }
         }
      }
   }

   public static VorbisUtil.CommentHeader readVorbisCommentHeader(ParsableByteArray var0) throws ParserException {
      return readVorbisCommentHeader(var0, true, true);
   }

   public static VorbisUtil.CommentHeader readVorbisCommentHeader(ParsableByteArray var0, boolean var1, boolean var2) throws ParserException {
      int var4 = 0;
      if (var1) {
         verifyVorbisHeaderCapturePattern(3, var0, false);
      }

      String var8 = var0.readString((int)var0.readLittleEndianUnsignedInt());
      int var3 = var8.length();
      long var5 = var0.readLittleEndianUnsignedInt();
      String[] var7 = new String[(int)var5];

      for (var3 = 11 + var3 + 4; (long)var4 < var5; var4++) {
         var7[var4] = var0.readString((int)var0.readLittleEndianUnsignedInt());
         var3 = var3 + 4 + var7[var4].length();
      }

      if (var2 && (var0.readUnsignedByte() & 1) == 0) {
         throw ParserException.createForMalformedContainer("framing bit expected to be set", null);
      } else {
         return new VorbisUtil.CommentHeader(var8, var7, var3 + 1);
      }
   }

   public static VorbisUtil.VorbisIdHeader readVorbisIdentificationHeader(ParsableByteArray var0) throws ParserException {
      boolean var9 = true;
      verifyVorbisHeaderCapturePattern(1, var0, false);
      int var7 = var0.readLittleEndianUnsignedIntToInt();
      int var6 = var0.readUnsignedByte();
      int var5 = var0.readLittleEndianUnsignedIntToInt();
      int var2 = var0.readLittleEndianInt();
      int var1 = var2;
      if (var2 <= 0) {
         var1 = -1;
      }

      int var3 = var0.readLittleEndianInt();
      var2 = var3;
      if (var3 <= 0) {
         var2 = -1;
      }

      int var4 = var0.readLittleEndianInt();
      var3 = var4;
      if (var4 <= 0) {
         var3 = -1;
      }

      int var8 = var0.readUnsignedByte();
      var4 = (int)Math.pow(2.0, (double)(var8 & 15));
      var8 = (int)Math.pow(2.0, (double)((var8 & 240) >> 4));
      if ((var0.readUnsignedByte() & 1) <= 0) {
         var9 = false;
      }

      return new VorbisUtil.VorbisIdHeader(var7, var6, var5, var1, var2, var3, var4, var8, var9, Arrays.copyOf(var0.getData(), var0.limit()));
   }

   public static VorbisUtil.Mode[] readVorbisModes(ParsableByteArray var0, int var1) throws ParserException {
      byte var3 = 0;
      verifyVorbisHeaderCapturePattern(5, var0, false);
      int var4 = var0.readUnsignedByte();
      VorbisBitArray var5 = new VorbisBitArray(var0.getData());
      var5.skipBits(var0.getPosition() * 8);

      for (int var2 = 0; var2 < var4 + 1; var2++) {
         readBook(var5);
      }

      var4 = var5.readBits(6);

      for (int var7 = var3; var7 < var4 + 1; var7++) {
         if (var5.readBits(16) != 0) {
            throw ParserException.createForMalformedContainer("placeholder of time domain transforms not zeroed out", null);
         }
      }

      readFloors(var5);
      readResidues(var5);
      readMappings(var1, var5);
      VorbisUtil.Mode[] var6 = readModes(var5);
      if (var5.readBit()) {
         return var6;
      } else {
         throw ParserException.createForMalformedContainer("framing bit after modes not set as expected", null);
      }
   }

   public static boolean verifyVorbisHeaderCapturePattern(int var0, ParsableByteArray var1, boolean var2) throws ParserException {
      if (var1.bytesLeft() < 7) {
         if (var2) {
            return false;
         } else {
            var0 = var1.bytesLeft();
            StringBuilder var6 = new StringBuilder(29);
            var6.append("too short header: ");
            var6.append(var0);
            throw ParserException.createForMalformedContainer(var6.toString(), null);
         }
      } else if (var1.readUnsignedByte() != var0) {
         if (var2) {
            return false;
         } else {
            String var4 = String.valueOf(Integer.toHexString(var0));
            String var5;
            if (var4.length() != 0) {
               var5 = "expected header type ".concat(var4);
            } else {
               var5 = new String("expected header type ");
            }

            throw ParserException.createForMalformedContainer(var5, null);
         }
      } else if (var1.readUnsignedByte() == 118
         && var1.readUnsignedByte() == 111
         && var1.readUnsignedByte() == 114
         && var1.readUnsignedByte() == 98
         && var1.readUnsignedByte() == 105
         && var1.readUnsignedByte() == 115) {
         return true;
      } else if (var2) {
         return false;
      } else {
         throw ParserException.createForMalformedContainer("expected characters 'vorbis'", null);
      }
   }

   private static final class CodeBook {
      public final int dimensions;
      public final int entries;
      public final boolean isOrdered;
      public final long[] lengthMap;
      public final int lookupType;

      public CodeBook(int var1, int var2, long[] var3, int var4, boolean var5) {
         this.dimensions = var1;
         this.entries = var2;
         this.lengthMap = var3;
         this.lookupType = var4;
         this.isOrdered = var5;
      }
   }

   public static final class CommentHeader {
      public final String[] comments;
      public final int length;
      public final String vendor;

      public CommentHeader(String var1, String[] var2, int var3) {
         this.vendor = var1;
         this.comments = var2;
         this.length = var3;
      }
   }

   public static final class Mode {
      public final boolean blockFlag;
      public final int mapping;
      public final int transformType;
      public final int windowType;

      public Mode(boolean var1, int var2, int var3, int var4) {
         this.blockFlag = var1;
         this.windowType = var2;
         this.transformType = var3;
         this.mapping = var4;
      }
   }

   public static final class VorbisIdHeader {
      public final int bitrateMaximum;
      public final int bitrateMinimum;
      public final int bitrateNominal;
      public final int blockSize0;
      public final int blockSize1;
      public final int channels;
      public final byte[] data;
      public final boolean framingFlag;
      public final int sampleRate;
      public final int version;

      public VorbisIdHeader(int var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8, boolean var9, byte[] var10) {
         this.version = var1;
         this.channels = var2;
         this.sampleRate = var3;
         this.bitrateMaximum = var4;
         this.bitrateNominal = var5;
         this.bitrateMinimum = var6;
         this.blockSize0 = var7;
         this.blockSize1 = var8;
         this.framingFlag = var9;
         this.data = var10;
      }
   }
}
