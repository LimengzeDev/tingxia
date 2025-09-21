package com.google.android.exoplayer2.extractor.mp4;

import android.util.Pair;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.audio.AacUtil;
import com.google.android.exoplayer2.audio.Ac3Util;
import com.google.android.exoplayer2.audio.Ac4Util;
import com.google.android.exoplayer2.audio.OpusUtil;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.extractor.ExtractorUtil;
import com.google.android.exoplayer2.extractor.GaplessInfoHolder;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.mp4.MdtaMetadataEntry;
import com.google.android.exoplayer2.metadata.mp4.SmtaMetadataEntry;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.CodecSpecificDataUtil;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.Util;
import com.google.android.exoplayer2.video.AvcConfig;
import com.google.android.exoplayer2.video.ColorInfo;
import com.google.android.exoplayer2.video.DolbyVisionConfig;
import com.google.android.exoplayer2.video.HevcConfig;
import com.google.common.base.Function;
import com.google.common.collect.ImmutableList;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

final class AtomParsers {
   private static final int MAX_GAPLESS_TRIM_SIZE_SAMPLES = 4;
   private static final String TAG = "AtomParsers";
   private static final int TYPE_clcp = 1668047728;
   private static final int TYPE_mdta = 1835299937;
   private static final int TYPE_meta = 1835365473;
   private static final int TYPE_nclc = 1852009571;
   private static final int TYPE_nclx = 1852009592;
   private static final int TYPE_sbtl = 1935832172;
   private static final int TYPE_soun = 1936684398;
   private static final int TYPE_subt = 1937072756;
   private static final int TYPE_text = 1952807028;
   private static final int TYPE_vide = 1986618469;
   private static final byte[] opusMagic = Util.getUtf8Bytes("OpusHead");

   private AtomParsers() {
   }

   private static ByteBuffer allocateHdrStaticInfo() {
      return ByteBuffer.allocate(25).order(ByteOrder.LITTLE_ENDIAN);
   }

   private static boolean canApplyEditWithGaplessInfo(long[] var0, long var1, long var3, long var5) {
      int var7 = var0.length;
      boolean var9 = true;
      int var8 = var7 - 1;
      var7 = Util.constrainValue(4, 0, var8);
      var8 = Util.constrainValue(var0.length - 4, 0, var8);
      if (var0[0] > var3 || var3 >= var0[var7] || var0[var8] >= var5 || var5 > var1) {
         var9 = false;
      }

      return var9;
   }

   private static int findBoxPosition(ParsableByteArray var0, int var1, int var2, int var3) throws ParserException {
      int var4 = var0.getPosition();
      boolean var6;
      if (var4 >= var2) {
         var6 = true;
      } else {
         var6 = false;
      }

      ExtractorUtil.checkContainerInput(var6, null);

      while (var4 - var2 < var3) {
         var0.setPosition(var4);
         int var5 = var0.readInt();
         if (var5 > 0) {
            var6 = true;
         } else {
            var6 = false;
         }

         ExtractorUtil.checkContainerInput(var6, "childAtomSize must be positive");
         if (var0.readInt() == var1) {
            return var4;
         }

         var4 += var5;
      }

      return -1;
   }

   private static int getTrackTypeForHdlr(int var0) {
      if (var0 == 1936684398) {
         return 1;
      } else if (var0 == 1986618469) {
         return 2;
      } else if (var0 == 1952807028 || var0 == 1935832172 || var0 == 1937072756 || var0 == 1668047728) {
         return 3;
      } else {
         return var0 == 1835365473 ? 5 : -1;
      }
   }

   public static void maybeSkipRemainingMetaAtomHeaderBytes(ParsableByteArray var0) {
      int var2 = var0.getPosition();
      var0.skipBytes(4);
      int var1 = var2;
      if (var0.readInt() != 1751411826) {
         var1 = var2 + 4;
      }

      var0.setPosition(var1);
   }

   private static void parseAudioSampleEntry(
      ParsableByteArray var0, int var1, int var2, int var3, int var4, String var5, boolean var6, DrmInitData var7, AtomParsers.StsdData var8, int var9
   ) throws ParserException {
      var0.setPosition(var2 + 8 + 8);
      int var10;
      if (var6) {
         var10 = var0.readUnsignedShort();
         var0.skipBytes(6);
      } else {
         var0.skipBytes(8);
         var10 = 0;
      }

      int var11;
      int var13;
      int var14;
      if (var10 != 0 && var10 != 1) {
         if (var10 != 2) {
            return;
         }

         var0.skipBytes(16);
         var14 = (int)Math.round(var0.readDouble());
         var13 = var0.readUnsignedIntToInt();
         var0.skipBytes(20);
         var11 = 0;
      } else {
         var13 = var0.readUnsignedShort();
         var0.skipBytes(6);
         var14 = var0.readUnsignedFixedPoint1616();
         var0.setPosition(var0.getPosition() - 4);
         var11 = var0.readInt();
         if (var10 == 1) {
            var0.skipBytes(16);
         }
      }

      int var12 = var0.getPosition();
      DrmInitData var20 = var7;
      var10 = var1;
      if (var1 == 1701733217) {
         Pair var19 = parseSampleEntryEncryptionData(var0, var2, var3);
         DrmInitData var18 = var7;
         if (var19 != null) {
            var1 = (Integer)var19.first;
            if (var7 == null) {
               var18 = null;
            } else {
               var18 = var7.copyWithSchemeType(((TrackEncryptionBox)var19.second).schemeType);
            }

            var8.trackEncryptionBoxes[var9] = (TrackEncryptionBox)var19.second;
         }

         var0.setPosition(var12);
         var10 = var1;
         var20 = var18;
      }

      label225: {
         var28 = "audio/raw";
         if (var10 == 1633889587) {
            var28 = "audio/ac3";
         } else if (var10 == 1700998451) {
            var28 = "audio/eac3";
         } else if (var10 == 1633889588) {
            var28 = "audio/ac4";
         } else if (var10 == 1685353315) {
            var28 = "audio/vnd.dts";
         } else if (var10 != 1685353320 && var10 != 1685353324) {
            if (var10 == 1685353317) {
               var28 = "audio/vnd.dts.hd;profile=lbr";
            } else if (var10 == 1685353336) {
               var28 = "audio/vnd.dts.uhd;profile=p2";
            } else if (var10 == 1935764850) {
               var28 = "audio/3gpp";
            } else if (var10 == 1935767394) {
               var28 = "audio/amr-wb";
            } else {
               if (var10 == 1819304813 || var10 == 1936684916) {
                  var10 = 2;
                  break label225;
               }

               if (var10 == 1953984371) {
                  var10 = 268435456;
                  break label225;
               }

               if (var10 == 778924082 || var10 == 778924083) {
                  var28 = "audio/mpeg";
               } else if (var10 == 1835557169) {
                  var28 = "audio/mha1";
               } else if (var10 == 1835560241) {
                  var28 = "audio/mhm1";
               } else if (var10 == 1634492771) {
                  var28 = "audio/alac";
               } else if (var10 == 1634492791) {
                  var28 = "audio/g711-alaw";
               } else if (var10 == 1970037111) {
                  var28 = "audio/g711-mlaw";
               } else if (var10 == 1332770163) {
                  var28 = "audio/opus";
               } else if (var10 == 1716281667) {
                  var28 = "audio/flac";
               } else {
                  if (var10 != 1835823201) {
                     var10 = -1;
                     var28 = null;
                     break label225;
                  }

                  var28 = "audio/true-hd";
               }
            }
         } else {
            var28 = "audio/vnd.dts.hd";
         }

         var10 = -1;
      }

      String var21 = var28;
      String var44 = null;
      AacUtil.Config var29 = null;
      var1 = var14;
      var9 = var13;

      while (var12 - var2 < var3) {
         var0.setPosition(var12);
         int var16 = var0.readInt();
         boolean var17;
         if (var16 > 0) {
            var17 = true;
         } else {
            var17 = false;
         }

         String var22;
         Pair var47;
         label226: {
            ExtractorUtil.checkContainerInput(var17, "childAtomSize must be positive");
            var13 = var0.readInt();
            if (var13 == 1835557187) {
               var13 = var16 - 13;
               var29 = new byte[var13];
               var0.setPosition(var12 + 13);
               var0.readBytes((byte[])var29, 0, var13);
               var29 = ImmutableList.of(var29);
            } else {
               if (var13 == 1702061171 || var6 && var13 == 2002876005) {
                  int var15;
                  if (var13 == 1702061171) {
                     var15 = var12;
                  } else {
                     var15 = findBoxPosition(var0, 1702061171, var12, var16);
                  }

                  var13 = var9;
                  var14 = var1;
                  var22 = var44;
                  var47 = var29;
                  if (var15 != -1) {
                     var47 = parseEsdsFromParent(var0, var15);
                     String var23 = (String)var47.first;
                     byte[] var24 = (byte[])var47.second;
                     var13 = var9;
                     var14 = var1;
                     var21 = var23;
                     var22 = var44;
                     var47 = var29;
                     if (var24 != null) {
                        if ("audio/mp4a-latm".equals(var23)) {
                           var29 = AacUtil.parseAudioSpecificConfig(var24);
                           var1 = var29.sampleRateHz;
                           var9 = var29.channelCount;
                           var44 = var29.codecs;
                        }

                        var47 = ImmutableList.of(var24);
                        var22 = var44;
                        var21 = var23;
                        var14 = var1;
                        var13 = var9;
                     }
                  }
                  break label226;
               }

               if (var13 == 1684103987) {
                  var0.setPosition(var12 + 8);
                  var8.format = Ac3Util.parseAc3AnnexFFormat(var0, Integer.toString(var4), var5, var20);
               } else if (var13 == 1684366131) {
                  var0.setPosition(var12 + 8);
                  var8.format = Ac3Util.parseEAc3AnnexFFormat(var0, Integer.toString(var4), var5, var20);
               } else if (var13 == 1684103988) {
                  var0.setPosition(var12 + 8);
                  var8.format = Ac4Util.parseAc4AnnexEFormat(var0, Integer.toString(var4), var5, var20);
               } else if (var13 == 1684892784) {
                  if (var11 <= 0) {
                     StringBuilder var25 = new StringBuilder(60);
                     var25.append("Invalid sample rate for Dolby TrueHD MLP stream: ");
                     var25.append(var11);
                     throw ParserException.createForMalformedContainer(var25.toString(), null);
                  }

                  var1 = var11;
                  var9 = 2;
               } else if (var13 == 1684305011) {
                  var8.format = new Format.Builder()
                     .setId(var4)
                     .setSampleMimeType(var21)
                     .setChannelCount(var9)
                     .setSampleRate(var1)
                     .setDrmInitData(var20)
                     .setLanguage(var5)
                     .build();
               } else if (var13 == 1682927731) {
                  var13 = var16 - 8;
                  byte[] var45 = opusMagic;
                  byte[] var30 = Arrays.copyOf(var45, var45.length + var13);
                  var0.setPosition(var12 + 8);
                  var0.readBytes(var30, var45.length, var13);
                  var29 = OpusUtil.buildInitializationData(var30);
               } else if (var13 == 1684425825) {
                  var13 = var16 - 12;
                  byte[] var31 = new byte[var13 + 4];
                  var31[0] = 102;
                  var31[1] = 76;
                  var31[2] = 97;
                  var31[3] = 67;
                  var0.setPosition(var12 + 12);
                  var0.readBytes(var31, 4, var13);
                  var29 = ImmutableList.of(var31);
               } else if (var13 == 1634492771) {
                  var1 = var16 - 12;
                  byte[] var46 = new byte[var1];
                  var0.setPosition(var12 + 12);
                  var0.readBytes(var46, 0, var1);
                  Pair var32 = CodecSpecificDataUtil.parseAlacAudioSpecificConfig(var46);
                  var1 = (Integer)var32.first;
                  var9 = (Integer)var32.second;
                  var29 = ImmutableList.of(var46);
               }
            }

            var13 = var9;
            var14 = var1;
            var22 = var44;
            var47 = var29;
         }

         var12 += var16;
         var9 = var13;
         var1 = var14;
         var44 = var22;
         var29 = var47;
      }

      if (var8.format == null && var21 != null) {
         var8.format = new Format.Builder()
            .setId(var4)
            .setSampleMimeType(var21)
            .setCodecs(var44)
            .setChannelCount(var9)
            .setSampleRate(var1)
            .setPcmEncoding(var10)
            .setInitializationData(var29)
            .setDrmInitData(var20)
            .setLanguage(var5)
            .build();
      }
   }

   static Pair<Integer, TrackEncryptionBox> parseCommonEncryptionSinfFromParent(ParsableByteArray var0, int var1, int var2) throws ParserException {
      int var3 = var1 + 8;
      boolean var9 = false;
      String var11 = null;
      Integer var10 = null;
      int var5 = -1;
      int var4 = 0;

      while (var3 - var1 < var2) {
         var0.setPosition(var3);
         int var6 = var0.readInt();
         int var7 = var0.readInt();
         String var12;
         Integer var13;
         if (var7 == 1718775137) {
            var13 = var0.readInt();
            var12 = var11;
         } else if (var7 == 1935894637) {
            var0.skipBytes(4);
            var12 = var0.readString(4);
            var13 = var10;
         } else {
            var12 = var11;
            var13 = var10;
            if (var7 == 1935894633) {
               var5 = var3;
               var4 = var6;
               var13 = var10;
               var12 = var11;
            }
         }

         var3 += var6;
         var11 = var12;
         var10 = var13;
      }

      if (!"cenc".equals(var11) && !"cbc1".equals(var11) && !"cens".equals(var11) && !"cbcs".equals(var11)) {
         return null;
      } else {
         boolean var8;
         if (var10 != null) {
            var8 = true;
         } else {
            var8 = false;
         }

         ExtractorUtil.checkContainerInput(var8, "frma atom is mandatory");
         if (var5 != -1) {
            var8 = true;
         } else {
            var8 = false;
         }

         ExtractorUtil.checkContainerInput(var8, "schi atom is mandatory");
         TrackEncryptionBox var14 = parseSchiFromParent(var0, var5, var4, var11);
         var8 = var9;
         if (var14 != null) {
            var8 = true;
         }

         ExtractorUtil.checkContainerInput(var8, "tenc atom is mandatory");
         return Pair.create(var10, (TrackEncryptionBox)Util.castNonNull(var14));
      }
   }

   private static Pair<long[], long[]> parseEdts(Atom.ContainerAtom var0) {
      Atom.LeafAtom var8 = var0.getLeafAtomOfType(1701606260);
      if (var8 == null) {
         return null;
      } else {
         ParsableByteArray var7 = var8.data;
         var7.setPosition(8);
         int var3 = Atom.parseFullAtomVersion(var7.readInt());
         int var2 = var7.readUnsignedIntToInt();
         long[] var6 = new long[var2];
         long[] var9 = new long[var2];

         for (int var1 = 0; var1 < var2; var1++) {
            long var4;
            if (var3 == 1) {
               var4 = var7.readUnsignedLongToLong();
            } else {
               var4 = var7.readUnsignedInt();
            }

            var6[var1] = var4;
            if (var3 == 1) {
               var4 = var7.readLong();
            } else {
               var4 = (long)var7.readInt();
            }

            var9[var1] = var4;
            if (var7.readShort() != 1) {
               throw new IllegalArgumentException("Unsupported media rate.");
            }

            var7.skipBytes(2);
         }

         return Pair.create(var6, var9);
      }
   }

   private static Pair<String, byte[]> parseEsdsFromParent(ParsableByteArray var0, int var1) {
      var0.setPosition(var1 + 8 + 4);
      var0.skipBytes(1);
      parseExpandableClassSize(var0);
      var0.skipBytes(2);
      var1 = var0.readUnsignedByte();
      if ((var1 & 128) != 0) {
         var0.skipBytes(2);
      }

      if ((var1 & 64) != 0) {
         var0.skipBytes(var0.readUnsignedShort());
      }

      if ((var1 & 32) != 0) {
         var0.skipBytes(2);
      }

      var0.skipBytes(1);
      parseExpandableClassSize(var0);
      String var3 = MimeTypes.getMimeTypeFromMp4ObjectType(var0.readUnsignedByte());
      if (!"audio/mpeg".equals(var3) && !"audio/vnd.dts".equals(var3) && !"audio/vnd.dts.hd".equals(var3)) {
         var0.skipBytes(12);
         var0.skipBytes(1);
         var1 = parseExpandableClassSize(var0);
         byte[] var2 = new byte[var1];
         var0.readBytes(var2, 0, var1);
         return Pair.create(var3, var2);
      } else {
         return Pair.create(var3, null);
      }
   }

   private static int parseExpandableClassSize(ParsableByteArray var0) {
      int var2 = var0.readUnsignedByte();

      int var1;
      for (var1 = var2 & 127; (var2 & 128) == 128; var1 = var1 << 7 | var2 & 127) {
         var2 = var0.readUnsignedByte();
      }

      return var1;
   }

   private static int parseHdlr(ParsableByteArray var0) {
      var0.setPosition(16);
      return var0.readInt();
   }

   private static Metadata parseIlst(ParsableByteArray var0, int var1) {
      var0.skipBytes(8);
      ArrayList var2 = new ArrayList();

      while (var0.getPosition() < var1) {
         Metadata.Entry var3 = MetadataUtil.parseIlstElement(var0);
         if (var3 != null) {
            var2.add(var3);
         }
      }

      Metadata var4;
      if (var2.isEmpty()) {
         var4 = null;
      } else {
         var4 = new Metadata(var2);
      }

      return var4;
   }

   private static Pair<Long, String> parseMdhd(ParsableByteArray var0) {
      byte var5 = 8;
      var0.setPosition(8);
      int var6 = Atom.parseFullAtomVersion(var0.readInt());
      byte var4;
      if (var6 == 0) {
         var4 = 8;
      } else {
         var4 = 16;
      }

      var0.skipBytes(var4);
      long var7 = var0.readUnsignedInt();
      var4 = var5;
      if (var6 == 0) {
         var4 = (byte)4;
      }

      var0.skipBytes(var4);
      var4 = var0.readUnsignedShort();
      char var1 = (char)((var4 >> 10 & 31) + 96);
      char var3 = (char)((var4 >> 5 & 31) + 96);
      char var2 = (char)((var4 & 31) + 96);
      StringBuilder var9 = new StringBuilder(3);
      var9.append(var1);
      var9.append(var3);
      var9.append(var2);
      return Pair.create(var7, var9.toString());
   }

   public static Metadata parseMdtaFromMeta(Atom.ContainerAtom var0) {
      Atom.LeafAtom var8 = var0.getLeafAtomOfType(1751411826);
      Atom.LeafAtom var7 = var0.getLeafAtomOfType(1801812339);
      Atom.LeafAtom var6 = var0.getLeafAtomOfType(1768715124);
      Object var5 = null;
      Metadata var9 = (Metadata)var5;
      if (var8 != null) {
         var9 = (Metadata)var5;
         if (var7 != null) {
            var9 = (Metadata)var5;
            if (var6 != null) {
               if (parseHdlr(var8.data) != 1835299937) {
                  var9 = (Metadata)var5;
               } else {
                  ParsableByteArray var14 = var7.data;
                  var14.setPosition(12);
                  int var2 = var14.readInt();
                  String[] var10 = new String[var2];

                  for (int var1 = 0; var1 < var2; var1++) {
                     int var3 = var14.readInt();
                     var14.skipBytes(4);
                     var10[var1] = var14.readString(var3 - 8);
                  }

                  ParsableByteArray var13 = var6.data;
                  var13.setPosition(8);
                  ArrayList var15 = new ArrayList();

                  while (var13.bytesLeft() > 8) {
                     int var12 = var13.getPosition();
                     int var11 = var13.readInt();
                     int var4 = var13.readInt() - 1;
                     if (var4 >= 0 && var4 < var2) {
                        MdtaMetadataEntry var17 = MetadataUtil.parseMdtaMetadataEntryFromIlst(var13, var12 + var11, var10[var4]);
                        if (var17 != null) {
                           var15.add(var17);
                        }
                     } else {
                        StringBuilder var16 = new StringBuilder(52);
                        var16.append("Skipped metadata with unknown key index: ");
                        var16.append(var4);
                        Log.w("AtomParsers", var16.toString());
                     }

                     var13.setPosition(var12 + var11);
                  }

                  if (var15.isEmpty()) {
                     var9 = (Metadata)var5;
                  } else {
                     var9 = new Metadata(var15);
                  }
               }
            }
         }
      }

      return var9;
   }

   private static void parseMetaDataSampleEntry(ParsableByteArray var0, int var1, int var2, int var3, AtomParsers.StsdData var4) {
      var0.setPosition(var2 + 8 + 8);
      if (var1 == 1835365492) {
         var0.readNullTerminatedString();
         String var5 = var0.readNullTerminatedString();
         if (var5 != null) {
            var4.format = new Format.Builder().setId(var3).setSampleMimeType(var5).build();
         }
      }
   }

   private static long parseMvhd(ParsableByteArray var0) {
      byte var1 = 8;
      var0.setPosition(8);
      if (Atom.parseFullAtomVersion(var0.readInt()) != 0) {
         var1 = 16;
      }

      var0.skipBytes(var1);
      return var0.readUnsignedInt();
   }

   private static float parsePaspFromParent(ParsableByteArray var0, int var1) {
      var0.setPosition(var1 + 8);
      var1 = var0.readUnsignedIntToInt();
      int var2 = var0.readUnsignedIntToInt();
      return (float)var1 / (float)var2;
   }

   private static byte[] parseProjFromParent(ParsableByteArray var0, int var1, int var2) {
      int var3 = var1 + 8;

      while (var3 - var1 < var2) {
         var0.setPosition(var3);
         int var4 = var0.readInt();
         if (var0.readInt() == 1886547818) {
            return Arrays.copyOfRange(var0.getData(), var3, var4 + var3);
         }

         var3 += var4;
      }

      return null;
   }

   private static Pair<Integer, TrackEncryptionBox> parseSampleEntryEncryptionData(ParsableByteArray var0, int var1, int var2) throws ParserException {
      int var3 = var0.getPosition();

      while (var3 - var1 < var2) {
         var0.setPosition(var3);
         int var4 = var0.readInt();
         boolean var5;
         if (var4 > 0) {
            var5 = true;
         } else {
            var5 = false;
         }

         ExtractorUtil.checkContainerInput(var5, "childAtomSize must be positive");
         if (var0.readInt() == 1936289382) {
            Pair var6 = parseCommonEncryptionSinfFromParent(var0, var3, var4);
            if (var6 != null) {
               return var6;
            }
         }

         var3 += var4;
      }

      return null;
   }

   private static TrackEncryptionBox parseSchiFromParent(ParsableByteArray var0, int var1, int var2, String var3) {
      int var4 = var1 + 8;

      while (true) {
         Object var8 = null;
         if (var4 - var1 >= var2) {
            return null;
         }

         var0.setPosition(var4);
         int var5 = var0.readInt();
         if (var0.readInt() == 1952804451) {
            var1 = Atom.parseFullAtomVersion(var0.readInt());
            var0.skipBytes(1);
            if (var1 == 0) {
               var0.skipBytes(1);
               var2 = 0;
               var1 = 0;
            } else {
               var2 = var0.readUnsignedByte();
               var1 = var2 & 15;
               var2 = (var2 & 240) >> 4;
            }

            boolean var6;
            if (var0.readUnsignedByte() == 1) {
               var6 = true;
            } else {
               var6 = false;
            }

            var4 = var0.readUnsignedByte();
            byte[] var9 = new byte[16];
            var0.readBytes(var9, 0, 16);
            byte[] var7 = (byte[])var8;
            if (var6) {
               var7 = (byte[])var8;
               if (var4 == 0) {
                  var5 = var0.readUnsignedByte();
                  var7 = new byte[var5];
                  var0.readBytes(var7, 0, var5);
               }
            }

            return new TrackEncryptionBox(var6, var3, var4, var9, var2, var1, var7);
         }

         var4 += var5;
      }
   }

   private static Metadata parseSmta(ParsableByteArray var0, int var1) {
      var0.skipBytes(12);

      while (var0.getPosition() < var1) {
         int var4 = var0.getPosition();
         int var3 = var0.readInt();
         if (var0.readInt() == 1935766900) {
            if (var3 < 14) {
               return null;
            }

            var0.skipBytes(5);
            var1 = var0.readUnsignedByte();
            if (var1 != 12 && var1 != 13) {
               return null;
            }

            float var2;
            if (var1 == 12) {
               var2 = 240.0F;
            } else {
               var2 = 120.0F;
            }

            var0.skipBytes(1);
            return new Metadata(new SmtaMetadataEntry(var2, var0.readUnsignedByte()));
         }

         var0.setPosition(var4 + var3);
      }

      return null;
   }

   private static TrackSampleTable parseStbl(Track var0, Atom.ContainerAtom var1, GaplessInfoHolder var2) throws ParserException {
      Atom.LeafAtom var27 = var1.getLeafAtomOfType(1937011578);
      Object var28;
      if (var27 != null) {
         var28 = new AtomParsers.StszSampleSizeBox(var27, var0.format);
      } else {
         var27 = var1.getLeafAtomOfType(1937013298);
         if (var27 == null) {
            throw ParserException.createForMalformedContainer("Track has no sample table size information", null);
         }

         var28 = new AtomParsers.Stz2SampleSizeBox(var27);
      }

      int var9 = ((AtomParsers.SampleSizeBox)var28).getSampleCount();
      if (var9 == 0) {
         return new TrackSampleTable(var0, new long[0], new int[0], 0, new long[0], new int[0], 0L);
      } else {
         var27 = var1.getLeafAtomOfType(1937007471);
         boolean var25;
         if (var27 == null) {
            var27 = (Atom.LeafAtom)Assertions.checkNotNull(var1.getLeafAtomOfType(1668232756));
            var25 = true;
         } else {
            var25 = false;
         }

         ParsableByteArray var29 = var27.data;
         ParsableByteArray var31 = ((Atom.LeafAtom)Assertions.checkNotNull(var1.getLeafAtomOfType(1937011555))).data;
         ParsableByteArray var33 = ((Atom.LeafAtom)Assertions.checkNotNull(var1.getLeafAtomOfType(1937011827))).data;
         var27 = var1.getLeafAtomOfType(1937011571);
         ParsableByteArray var106;
         if (var27 != null) {
            var106 = var27.data;
         } else {
            var106 = null;
         }

         Atom.LeafAtom var36 = var1.getLeafAtomOfType(1668576371);
         ParsableByteArray var30;
         if (var36 != null) {
            var30 = var36.data;
         } else {
            var30 = null;
         }

         AtomParsers.ChunkIterator var34 = new AtomParsers.ChunkIterator(var31, var29, var25);
         var33.setPosition(12);
         int var8 = var33.readUnsignedIntToInt() - 1;
         int var7 = var33.readUnsignedIntToInt();
         int var13 = var33.readUnsignedIntToInt();
         int var4;
         if (var30 != null) {
            var30.setPosition(12);
            var4 = var30.readUnsignedIntToInt();
         } else {
            var4 = 0;
         }

         int var3;
         int var5;
         label310: {
            if (var106 != null) {
               var106.setPosition(12);
               var3 = var106.readUnsignedIntToInt();
               if (var3 > 0) {
                  var5 = var106.readUnsignedIntToInt() - 1;
                  break label310;
               }

               var106 = null;
            } else {
               var3 = 0;
            }

            var5 = -1;
         }

         int var10 = ((AtomParsers.SampleSizeBox)var28).getFixedSampleSize();
         String var37 = var0.format.sampleMimeType;
         boolean var6;
         if (var10 != -1
            && ("audio/raw".equals(var37) || "audio/g711-mlaw".equals(var37) || "audio/g711-alaw".equals(var37))
            && var8 == 0
            && var4 == 0
            && var3 == 0) {
            var6 = 1;
         } else {
            var6 = 0;
         }

         long var19;
         long[] var39;
         long[] var108;
         int[] var110;
         int[] var111;
         if (var6) {
            long[] var38 = new long[var34.length];

            for (var107 = new int[var34.length]; var34.moveNext(); var107[var34.index] = var34.numSamples) {
               var38[var34.index] = var34.offset;
            }

            FixedSampleSizeRechunker.Results var115 = FixedSampleSizeRechunker.rechunk(var10, var38, var107, (long)var13);
            var39 = var115.offsets;
            var110 = var115.sizes;
            var3 = var115.maximumSize;
            var108 = var115.timestamps;
            var111 = var115.flags;
            var19 = var115.duration;
            var5 = var9;
         } else {
            long[] var112 = new long[var9];
            int[] var119 = new int[var9];
            long[] var40 = new long[var9];
            int[] var32 = new int[var9];
            int var12 = var5;
            int var15 = 0;
            var10 = 0;
            int var16 = 0;
            int var17 = 0;
            int var11 = 0;
            long var21 = 0L;
            var19 = 0L;
            var6 = var7;
            int var14 = var3;
            var7 = var17;
            int var49 = var16;
            var3 = var4;
            var5 = var9;
            var9 = var15;

            while (true) {
               if (var9 >= var5) {
                  var17 = var6;
                  var6 = var7;
                  var109 = var32;
                  var110 = var119;
                  break;
               }

               var25 = true;

               while (var7 == 0) {
                  boolean var26 = var34.moveNext();
                  var25 = var26;
                  if (!var26) {
                     break;
                  }

                  var19 = var34.offset;
                  var7 = var34.numSamples;
                  var25 = var26;
               }

               var17 = var6;
               if (!var25) {
                  Log.w("AtomParsers", "Unexpected end of chunk data");
                  var112 = Arrays.copyOf(var112, var9);
                  var110 = Arrays.copyOf(var119, var9);
                  var40 = Arrays.copyOf(var40, var9);
                  var109 = Arrays.copyOf(var32, var9);
                  var5 = var9;
                  var6 = var7;
                  break;
               }

               var16 = var3;
               var6 = var49;
               var15 = var11;
               if (var30 != null) {
                  while (var11 == 0 && var3 > 0) {
                     var11 = var30.readUnsignedIntToInt();
                     var49 = var30.readInt();
                     var3--;
                  }

                  var15 = var11 - 1;
                  var6 = var49;
                  var16 = var3;
               }

               var112[var9] = var19;
               var119[var9] = ((AtomParsers.SampleSizeBox)var28).readNextSampleSize();
               var11 = var10;
               if (var119[var9] > var10) {
                  var11 = var119[var9];
               }

               var40[var9] = var21 + (long)var6;
               byte var44;
               if (var106 == null) {
                  var44 = 1;
               } else {
                  var44 = 0;
               }

               var32[var9] = var44;
               var44 = var12;
               int var18 = var14;
               if (var9 == var12) {
                  var32[var9] = 1;
                  var4 = var14 - 1;
                  var44 = var12;
                  var18 = var4;
                  if (var4 > 0) {
                     var44 = ((ParsableByteArray)Assertions.checkNotNull(var106)).readUnsignedIntToInt() - 1;
                     var18 = var4;
                  }
               }

               var21 += (long)var13;
               var4 = var6 - 1;
               if (var4 == 0 && var8 > 0) {
                  var4 = var33.readUnsignedIntToInt();
                  var10 = var33.readInt();
                  var8--;
               } else {
                  var10 = var13;
               }

               long var23 = (long)var119[var9];
               var17 = var7 - 1;
               var9++;
               var19 += var23;
               var13 = var10;
               var12 = var44;
               var14 = var18;
               var10 = var11;
               var6 = var4;
               var3 = var16;
               var49 = var6;
               var7 = var17;
               var11 = var15;
            }

            label336: {
               var19 = (long)var49;
               if (var30 != null) {
                  while (var3 > 0) {
                     if (var30.readUnsignedIntToInt() != 0) {
                        var46 = false;
                        break label336;
                     }

                     var30.readInt();
                     var3--;
                  }
               }

               var46 = true;
            }

            if (var14 != 0 || var17 != 0 || var6 != 0 || var8 != 0 || var11 != 0 || !var46) {
               var4 = var0.id;
               String var116;
               if (!var46) {
                  var116 = ", ctts invalid";
               } else {
                  var116 = "";
               }

               StringBuilder var120 = new StringBuilder(var116.length() + 262);
               var120.append("Inconsistent stbl box for track ");
               var120.append(var4);
               var120.append(": remainingSynchronizationSamples ");
               var120.append(var14);
               var120.append(", remainingSamplesAtTimestampDelta ");
               var120.append(var17);
               var120.append(", remainingSamplesInChunk ");
               var120.append(var6);
               var120.append(", remainingTimestampDeltaChanges ");
               var120.append(var8);
               var120.append(", remainingSamplesAtTimestampOffset ");
               var120.append(var11);
               var120.append(var116);
               Log.w("AtomParsers", var120.toString());
            }

            var3 = var10;
            var19 = var21 + var19;
            var111 = var109;
            var108 = var40;
            var39 = var112;
         }

         long var93 = Util.scaleLargeTimestamp(var19, 1000000L, var0.timescale);
         if (var0.editListDurations == null) {
            Util.scaleLargeTimestampsInPlace(var108, 1000000L, var0.timescale);
            return new TrackSampleTable(var0, var39, var110, var3, var108, var111, var93);
         } else {
            if (var0.editListDurations.length == 1 && var0.type == 1 && var108.length >= 2) {
               var93 = ((long[])Assertions.checkNotNull(var0.editListMediaTimes))[0];
               long var99 = var93 + Util.scaleLargeTimestamp(var0.editListDurations[0], var0.timescale, var0.movieTimescale);
               if (canApplyEditWithGaplessInfo(var108, var19, var93, var99)) {
                  var93 = Util.scaleLargeTimestamp(var93 - var108[0], (long)var0.format.sampleRate, var0.timescale);
                  var99 = Util.scaleLargeTimestamp(var19 - var99, (long)var0.format.sampleRate, var0.timescale);
                  if ((var93 != 0L || var99 != 0L) && var93 <= 2147483647L && var99 <= 2147483647L) {
                     var2.encoderDelay = (int)var93;
                     var2.encoderPadding = (int)var99;
                     Util.scaleLargeTimestampsInPlace(var108, 1000000L, var0.timescale);
                     return new TrackSampleTable(
                        var0, var39, var110, var3, var108, var111, Util.scaleLargeTimestamp(var0.editListDurations[0], 1000000L, var0.movieTimescale)
                     );
                  }
               }
            }

            int[] var41 = var111;
            if (var0.editListDurations.length == 1 && var0.editListDurations[0] == 0L) {
               var93 = ((long[])Assertions.checkNotNull(var0.editListMediaTimes))[0];

               for (int var58 = 0; var58 < var108.length; var58++) {
                  var108[var58] = Util.scaleLargeTimestamp(var108[var58] - var93, 1000000L, var0.timescale);
               }

               return new TrackSampleTable(var0, var39, var110, var3, var108, var111, Util.scaleLargeTimestamp(var19 - var93, 1000000L, var0.timescale));
            } else {
               if (var0.type == 1) {
                  var25 = true;
               } else {
                  var25 = false;
               }

               int[] var124 = new int[var0.editListDurations.length];
               int[] var122 = new int[var0.editListDurations.length];
               long[] var113 = (long[])Assertions.checkNotNull(var0.editListMediaTimes);
               var8 = 0;
               int var66 = 0;
               var7 = 0;

               for (int var53 = 0; var8 < var0.editListDurations.length; var8++) {
                  var93 = var113[var8];
                  if (var93 != -1L) {
                     var19 = Util.scaleLargeTimestamp(var0.editListDurations[var8], var0.timescale, var0.movieTimescale);
                     var124[var8] = Util.binarySearchFloor(var108, var93, true, true);
                     var122[var8] = Util.binarySearchCeil(var108, var93 + var19, var25, false);

                     while (var124[var8] < var122[var8] && (var41[var124[var8]] & 1) == 0) {
                        var124[var8]++;
                     }

                     var7 += var122[var8] - var124[var8];
                     boolean var54;
                     if (var53 != var124[var8]) {
                        var54 = true;
                     } else {
                        var54 = false;
                     }

                     var9 = var122[var8];
                     var66 |= var54;
                     var53 = var9;
                  }
               }

               int var77 = 0;
               int var55 = 1;
               if (var7 == var5) {
                  var55 = 0;
               }

               boolean var81 = (boolean)(var66 | var55);
               long[] var114;
               if (var81) {
                  var114 = new long[var7];
               } else {
                  var114 = var39;
               }

               int[] var118;
               if (var81) {
                  var118 = new int[var7];
               } else {
                  var118 = var110;
               }

               var55 = var3;
               if (var81) {
                  var55 = 0;
               }

               int[] var121;
               if (var81) {
                  var121 = new int[var7];
               } else {
                  var121 = var41;
               }

               long[] var35 = new long[var7];
               var19 = 0L;
               var66 = 0;
               var3 = var77;

               for (long[] var123 = var39; var3 < var0.editListDurations.length; var41 = var41) {
                  var93 = var0.editListMediaTimes[var3];
                  var5 = var124[var3];
                  var77 = var122[var3];
                  if (var81) {
                     var7 = var77 - var5;
                     System.arraycopy(var123, var5, var114, var66, var7);
                     System.arraycopy(var110, var5, var118, var66, var7);
                     System.arraycopy(var41, var5, var121, var66, var7);
                  }

                  int var57 = var66;
                  var3 = var55;

                  while (var5 < var77) {
                     var35[var57] = Util.scaleLargeTimestamp(var19, 1000000L, var0.movieTimescale)
                        + Util.scaleLargeTimestamp(Math.max(0L, var108[var5] - var93), 1000000L, var0.timescale);
                     var7 = var3;
                     if (var81) {
                        var7 = var3;
                        if (var118[var57] > var3) {
                           var7 = var110[var5];
                        }
                     }

                     var57++;
                     var5++;
                     var3 = var7;
                  }

                  var19 += var0.editListDurations[var3];
                  var3++;
                  byte var68;
                  var3 = var68;
                  var66 = var57;
                  var55 = var3;
               }

               return new TrackSampleTable(var0, var114, var118, var55, var35, var121, Util.scaleLargeTimestamp(var19, 1000000L, var0.movieTimescale));
            }
         }
      }
   }

   private static AtomParsers.StsdData parseStsd(ParsableByteArray var0, int var1, int var2, String var3, DrmInitData var4, boolean var5) throws ParserException {
      var0.setPosition(12);
      int var7 = var0.readInt();
      AtomParsers.StsdData var12 = new AtomParsers.StsdData(var7);

      for (int var6 = 0; var6 < var7; var6++) {
         int var9 = var0.getPosition();
         int var10 = var0.readInt();
         boolean var11;
         if (var10 > 0) {
            var11 = true;
         } else {
            var11 = false;
         }

         ExtractorUtil.checkContainerInput(var11, "childAtomSize must be positive");
         int var8 = var0.readInt();
         if (var8 == 1635148593
            || var8 == 1635148595
            || var8 == 1701733238
            || var8 == 1831958048
            || var8 == 1836070006
            || var8 == 1752589105
            || var8 == 1751479857
            || var8 == 1932670515
            || var8 == 1211250227
            || var8 == 1987063864
            || var8 == 1987063865
            || var8 == 1635135537
            || var8 == 1685479798
            || var8 == 1685479729
            || var8 == 1685481573
            || var8 == 1685481521) {
            parseVideoSampleEntry(var0, var8, var9, var10, var1, var2, var4, var12, var6);
         } else if (var8 == 1836069985
            || var8 == 1701733217
            || var8 == 1633889587
            || var8 == 1700998451
            || var8 == 1633889588
            || var8 == 1835823201
            || var8 == 1685353315
            || var8 == 1685353317
            || var8 == 1685353320
            || var8 == 1685353324
            || var8 == 1685353336
            || var8 == 1935764850
            || var8 == 1935767394
            || var8 == 1819304813
            || var8 == 1936684916
            || var8 == 1953984371
            || var8 == 778924082
            || var8 == 778924083
            || var8 == 1835557169
            || var8 == 1835560241
            || var8 == 1634492771
            || var8 == 1634492791
            || var8 == 1970037111
            || var8 == 1332770163
            || var8 == 1716281667) {
            parseAudioSampleEntry(var0, var8, var9, var10, var1, var3, var5, var4, var12, var6);
         } else if (var8 == 1414810956 || var8 == 1954034535 || var8 == 2004251764 || var8 == 1937010800 || var8 == 1664495672) {
            parseTextSampleEntry(var0, var8, var9, var10, var1, var3, var12);
         } else if (var8 == 1835365492) {
            parseMetaDataSampleEntry(var0, var8, var9, var1, var12);
         } else if (var8 == 1667329389) {
            var12.format = new Format.Builder().setId(var1).setSampleMimeType("application/x-camera-motion").build();
         }

         var0.setPosition(var9 + var10);
      }

      return var12;
   }

   private static void parseTextSampleEntry(ParsableByteArray var0, int var1, int var2, int var3, int var4, String var5, AtomParsers.StsdData var6) {
      var0.setPosition(var2 + 8 + 8);
      String var10 = "application/ttml+xml";
      ImmutableList var9 = null;
      long var7 = Long.MAX_VALUE;
      String var11;
      if (var1 == 1414810956) {
         var11 = var10;
      } else if (var1 == 1954034535) {
         var1 = var3 - 8 - 8;
         byte[] var13 = new byte[var1];
         var0.readBytes(var13, 0, var1);
         var9 = ImmutableList.of(var13);
         var11 = "application/x-quicktime-tx3g";
      } else if (var1 == 2004251764) {
         var11 = "application/x-mp4-vtt";
      } else if (var1 == 1937010800) {
         var7 = 0L;
         var11 = var10;
      } else {
         if (var1 != 1664495672) {
            throw new IllegalStateException();
         }

         var6.requiredSampleTransformation = 1;
         var11 = "application/x-mp4-cea-608";
      }

      var6.format = new Format.Builder().setId(var4).setSampleMimeType(var11).setLanguage(var5).setSubsampleOffsetUs(var7).setInitializationData(var9).build();
   }

   private static AtomParsers.TkhdData parseTkhd(ParsableByteArray var0) {
      int var2 = 8;
      var0.setPosition(8);
      int var5 = Atom.parseFullAtomVersion(var0.readInt());
      byte var1;
      if (var5 == 0) {
         var1 = 8;
      } else {
         var1 = 16;
      }

      var0.skipBytes(var1);
      int var4 = var0.readInt();
      var0.skipBytes(4);
      int var6 = var0.getPosition();
      var1 = (byte)var2;
      if (var5 == 0) {
         var1 = (byte)4;
      }

      byte var3 = 0;
      var2 = 0;

      while (true) {
         if (var2 >= var1) {
            var15 = true;
            break;
         }

         if (var0.getData()[var6 + var2] != -1) {
            var15 = false;
            break;
         }

         var2++;
      }

      long var10 = -9223372036854775807L;
      long var8;
      if (var15) {
         var0.skipBytes(var1);
         var8 = var10;
      } else {
         if (var5 == 0) {
            var8 = var0.readUnsignedInt();
         } else {
            var8 = var0.readUnsignedLongToLong();
         }

         if (var8 == 0L) {
            var8 = var10;
         }
      }

      var0.skipBytes(16);
      int var7 = var0.readInt();
      var2 = var0.readInt();
      var0.skipBytes(4);
      var5 = var0.readInt();
      var6 = var0.readInt();
      if (var7 == 0 && var2 == 65536 && var5 == -65536 && var6 == 0) {
         var1 = 90;
      } else if (var7 == 0 && var2 == -65536 && var5 == 65536 && var6 == 0) {
         var1 = 270;
      } else {
         var1 = var3;
         if (var7 == -65536) {
            var1 = var3;
            if (var2 == 0) {
               var1 = var3;
               if (var5 == 0) {
                  var1 = var3;
                  if (var6 == -65536) {
                     var1 = 180;
                  }
               }
            }
         }
      }

      return new AtomParsers.TkhdData(var4, var8, var1);
   }

   private static Track parseTrak(Atom.ContainerAtom var0, Atom.LeafAtom var1, long var2, DrmInitData var4, boolean var5, boolean var6) throws ParserException {
      Atom.ContainerAtom var14 = (Atom.ContainerAtom)Assertions.checkNotNull(var0.getContainerAtomOfType(1835297121));
      int var7 = getTrackTypeForHdlr(parseHdlr(((Atom.LeafAtom)Assertions.checkNotNull(var14.getLeafAtomOfType(1751411826))).data));
      Object var12 = null;
      if (var7 == -1) {
         return null;
      } else {
         AtomParsers.TkhdData var13 = parseTkhd(((Atom.LeafAtom)Assertions.checkNotNull(var0.getLeafAtomOfType(1953196132))).data);
         long var8 = -9223372036854775807L;
         if (var2 == -9223372036854775807L) {
            var2 = var13.duration;
         }

         long var10 = parseMvhd(var1.data);
         if (var2 == -9223372036854775807L) {
            var2 = var8;
         } else {
            var2 = Util.scaleLargeTimestamp(var2, 1000000L, var10);
         }

         label28: {
            Atom.ContainerAtom var18 = (Atom.ContainerAtom)Assertions.checkNotNull(
               ((Atom.ContainerAtom)Assertions.checkNotNull(var14.getContainerAtomOfType(1835626086))).getContainerAtomOfType(1937007212)
            );
            var23 = parseMdhd(((Atom.LeafAtom)Assertions.checkNotNull(var14.getLeafAtomOfType(1835296868))).data);
            var22 = parseStsd(
               ((Atom.LeafAtom)Assertions.checkNotNull(var18.getLeafAtomOfType(1937011556))).data,
               var13.id,
               var13.rotationDegrees,
               (String)var23.second,
               var4,
               var6
            );
            if (!var5) {
               var0 = var0.getContainerAtomOfType(1701082227);
               if (var0 != null) {
                  Pair var19 = parseEdts(var0);
                  if (var19 != null) {
                     var16 = (long[])var19.first;
                     var20 = (long[])var19.second;
                     break label28;
                  }
               }
            }

            var16 = null;
            var20 = null;
         }

         Track var17;
         if (var22.format == null) {
            var17 = (Track)var12;
         } else {
            var17 = new Track(
               var13.id,
               var7,
               (Long)var23.first,
               var10,
               var2,
               var22.format,
               var22.requiredSampleTransformation,
               var22.trackEncryptionBoxes,
               var22.nalUnitLengthFieldLength,
               var16,
               var20
            );
         }

         return var17;
      }
   }

   public static List<TrackSampleTable> parseTraks(
      Atom.ContainerAtom var0, GaplessInfoHolder var1, long var2, DrmInitData var4, boolean var5, boolean var6, Function<Track, Track> var7
   ) throws ParserException {
      ArrayList var9 = new ArrayList();

      for (int var8 = 0; var8 < var0.containerChildren.size(); var8++) {
         Atom.ContainerAtom var11 = var0.containerChildren.get(var8);
         if (var11.type == 1953653099) {
            Track var10 = (Track)var7.apply(
               parseTrak(var11, (Atom.LeafAtom)Assertions.checkNotNull(var0.getLeafAtomOfType(1836476516)), var2, var4, var5, var6)
            );
            if (var10 != null) {
               var9.add(
                  parseStbl(
                     var10,
                     (Atom.ContainerAtom)Assertions.checkNotNull(
                        ((Atom.ContainerAtom)Assertions.checkNotNull(
                              ((Atom.ContainerAtom)Assertions.checkNotNull(var11.getContainerAtomOfType(1835297121))).getContainerAtomOfType(1835626086)
                           ))
                           .getContainerAtomOfType(1937007212)
                     ),
                     var1
                  )
               );
            }
         }
      }

      return var9;
   }

   public static Pair<Metadata, Metadata> parseUdta(Atom.LeafAtom var0) {
      ParsableByteArray var6 = var0.data;
      var6.setPosition(8);
      Metadata var7 = null;
      Metadata var4 = null;

      while (var6.bytesLeft() >= 8) {
         int var1 = var6.getPosition();
         int var3 = var6.readInt();
         int var2 = var6.readInt();
         Metadata var5;
         if (var2 == 1835365473) {
            var6.setPosition(var1);
            var5 = parseUdtaMeta(var6, var1 + var3);
         } else {
            var5 = var7;
            if (var2 == 1936553057) {
               var6.setPosition(var1);
               var4 = parseSmta(var6, var1 + var3);
               var5 = var7;
            }
         }

         var6.setPosition(var1 + var3);
         var7 = var5;
      }

      return Pair.create(var7, var4);
   }

   private static Metadata parseUdtaMeta(ParsableByteArray var0, int var1) {
      var0.skipBytes(8);
      maybeSkipRemainingMetaAtomHeaderBytes(var0);

      while (var0.getPosition() < var1) {
         int var3 = var0.getPosition();
         int var2 = var0.readInt();
         if (var0.readInt() == 1768715124) {
            var0.setPosition(var3);
            return parseIlst(var0, var3 + var2);
         }

         var0.setPosition(var3 + var2);
      }

      return null;
   }

   private static void parseVideoSampleEntry(
      ParsableByteArray var0, int var1, int var2, int var3, int var4, int var5, DrmInitData var6, AtomParsers.StsdData var7, int var8
   ) throws ParserException {
      var0.setPosition(var2 + 8 + 8);
      var0.skipBytes(16);
      int var28 = var0.readUnsignedShort();
      int var26 = var0.readUnsignedShort();
      var0.skipBytes(50);
      int var27 = var0.getPosition();
      DrmInitData var40 = var6;
      var1 = var1;
      if (var1 == 1701733238) {
         Pair var36 = parseSampleEntryEncryptionData(var0, var2, var3);
         var40 = var6;
         var1 = var1;
         if (var36 != null) {
            var1 = (Integer)var36.first;
            if (var6 == null) {
               var40 = null;
            } else {
               var40 = var6.copyWithSchemeType(((TrackEncryptionBox)var36.second).schemeType);
            }

            var7.trackEncryptionBoxes[var8] = (TrackEncryptionBox)var36.second;
         }

         var0.setPosition(var27);
      }

      String var41 = "video/3gpp";
      String var38;
      if (var1 == 1831958048) {
         var38 = "video/mpeg";
      } else if (var1 == 1211250227) {
         var38 = "video/3gpp";
      } else {
         var38 = null;
      }

      float var17 = 1.0F;
      byte[] var37 = null;
      String var65 = null;
      Format.Builder var52 = null;
      byte var19 = -1;
      int var20 = -1;
      int var56 = -1;
      var8 = -1;
      ByteBuffer var39 = null;
      boolean var24 = false;
      int var25 = var1;

      while (var27 - var2 < var3) {
         var0.setPosition(var27);
         var1 = var0.getPosition();
         int var29 = var0.readInt();
         if (var29 == 0 && var0.getPosition() - var2 == var3) {
            break;
         }

         boolean var31;
         if (var29 > 0) {
            var31 = true;
         } else {
            var31 = false;
         }

         ExtractorUtil.checkContainerInput(var31, "childAtomSize must be positive");
         int var30 = var0.readInt();
         if (var30 == 1635148611) {
            if (var38 == null) {
               var31 = true;
            } else {
               var31 = false;
            }

            ExtractorUtil.checkContainerInput(var31, null);
            var0.setPosition(var1 + 8);
            AvcConfig var66 = AvcConfig.parse(var0);
            var52 = var66.initializationData;
            var7.nalUnitLengthFieldLength = var66.nalUnitLengthFieldLength;
            if (!var24) {
               var17 = var66.pixelWidthHeightRatio;
            }

            var65 = var66.codecs;
            var38 = "video/avc";
         } else if (var30 == 1752589123) {
            if (var38 == null) {
               var31 = true;
            } else {
               var31 = false;
            }

            ExtractorUtil.checkContainerInput(var31, null);
            var0.setPosition(var1 + 8);
            HevcConfig var67 = HevcConfig.parse(var0);
            var52 = var67.initializationData;
            var7.nalUnitLengthFieldLength = var67.nalUnitLengthFieldLength;
            if (!var24) {
               var17 = var67.pixelWidthHeightRatio;
            }

            var65 = var67.codecs;
            var38 = "video/hevc";
         } else {
            label248: {
               label242: {
                  int var21;
                  byte var22;
                  int var23;
                  String var42;
                  String var68;
                  if (var30 != 1685480259 && var30 != 1685485123) {
                     if (var30 == 1987076931) {
                        if (var38 == null) {
                           var31 = true;
                        } else {
                           var31 = false;
                        }

                        ExtractorUtil.checkContainerInput(var31, null);
                        if (var25 == 1987063864) {
                           var38 = "video/x-vnd.on2.vp8";
                        } else {
                           var38 = "video/x-vnd.on2.vp9";
                        }
                        break label248;
                     }

                     if (var30 == 1635135811) {
                        if (var38 == null) {
                           var31 = true;
                        } else {
                           var31 = false;
                        }

                        ExtractorUtil.checkContainerInput(var31, null);
                        var38 = "video/av01";
                        break label248;
                     }

                     if (var30 == 1668050025) {
                        ByteBuffer var74 = var39;
                        if (var39 == null) {
                           var74 = allocateHdrStaticInfo();
                        }

                        ((Buffer)var74).position(21);
                        var74.putShort(var0.readShort());
                        var74.putShort(var0.readShort());
                        var39 = var74;
                        break label248;
                     }

                     if (var30 == 1835295606) {
                        ByteBuffer var73 = var39;
                        if (var39 == null) {
                           var73 = allocateHdrStaticInfo();
                        }

                        short var15 = var0.readShort();
                        short var13 = var0.readShort();
                        short var12 = var0.readShort();
                        short var9 = var0.readShort();
                        short var16 = var0.readShort();
                        short var11 = var0.readShort();
                        short var10 = var0.readShort();
                        short var14 = var0.readShort();
                        long var34 = var0.readUnsignedInt();
                        long var32 = var0.readUnsignedInt();
                        ((Buffer)var73).position(1);
                        var73.putShort(var16);
                        var73.putShort(var11);
                        var73.putShort(var15);
                        var73.putShort(var13);
                        var73.putShort(var12);
                        var73.putShort(var9);
                        var73.putShort(var10);
                        var73.putShort(var14);
                        var73.putShort((short)((int)(var34 / 10000L)));
                        var73.putShort((short)((int)(var32 / 10000L)));
                        var39 = var73;
                        break label248;
                     }

                     if (var30 == 1681012275) {
                        if (var38 == null) {
                           var31 = true;
                        } else {
                           var31 = false;
                        }

                        ExtractorUtil.checkContainerInput(var31, null);
                        var68 = var41;
                        var42 = var65;
                        var48 = var19;
                        var21 = var20;
                        var22 = (byte)var56;
                        var23 = var8;
                     } else {
                        if (var30 == 1702061171) {
                           if (var38 == null) {
                              var31 = true;
                           } else {
                              var31 = false;
                           }

                           ExtractorUtil.checkContainerInput(var31, null);
                           Pair var71 = parseEsdsFromParent(var0, var1);
                           var38 = (String)var71.first;
                           byte[] var72 = (byte[])var71.second;
                           if (var72 != null) {
                              var52 = ImmutableList.of(var72);
                           }

                           var48 = var19;
                           break label242;
                        }

                        if (var30 == 1885434736) {
                           var17 = parsePaspFromParent(var0, var1);
                           var24 = true;
                           break label248;
                        }

                        if (var30 == 1937126244) {
                           var37 = parseProjFromParent(var0, var1, var29);
                           break label248;
                        }

                        if (var30 == 1936995172) {
                           var30 = var0.readUnsignedByte();
                           var0.skipBytes(3);
                           var68 = var38;
                           var42 = var65;
                           var48 = var19;
                           var21 = var20;
                           var22 = (byte)var56;
                           var23 = var8;
                           if (var30 == 0) {
                              var1 = var0.readUnsignedByte();
                              if (var1 != 0) {
                                 if (var1 != 1) {
                                    if (var1 != 2) {
                                       if (var1 != 3) {
                                          var68 = var38;
                                          var42 = var65;
                                          var48 = var19;
                                          var21 = var20;
                                          var22 = (byte)var56;
                                          var23 = var8;
                                       } else {
                                          var48 = 3;
                                          var68 = var38;
                                          var42 = var65;
                                          var21 = var20;
                                          var22 = (byte)var56;
                                          var23 = var8;
                                       }
                                    } else {
                                       var48 = 2;
                                       var68 = var38;
                                       var42 = var65;
                                       var21 = var20;
                                       var22 = (byte)var56;
                                       var23 = var8;
                                    }
                                 } else {
                                    var48 = 1;
                                    var68 = var38;
                                    var42 = var65;
                                    var21 = var20;
                                    var22 = (byte)var56;
                                    var23 = var8;
                                 }
                              } else {
                                 var48 = 0;
                                 var68 = var38;
                                 var42 = var65;
                                 var21 = var20;
                                 var22 = (byte)var56;
                                 var23 = var8;
                              }
                           }
                        } else {
                           var68 = var38;
                           var42 = var65;
                           var48 = var19;
                           var21 = var20;
                           var22 = (byte)var56;
                           var23 = var8;
                           if (var30 == 1668246642) {
                              var1 = var0.readInt();
                              if (var1 != 1852009592 && var1 != 1852009571) {
                                 String var69 = String.valueOf(Atom.getAtomTypeString(var1));
                                 String var70;
                                 if (var69.length() != 0) {
                                    var70 = "Unsupported color type: ".concat(var69);
                                 } else {
                                    var70 = new String("Unsupported color type: ");
                                 }

                                 Log.w("AtomParsers", var70);
                                 var68 = var38;
                                 var42 = var65;
                                 var48 = var19;
                                 var21 = var20;
                                 var22 = (byte)var56;
                                 var23 = var8;
                              } else {
                                 var56 = var0.readUnsignedShort();
                                 var8 = var0.readUnsignedShort();
                                 var0.skipBytes(2);
                                 boolean var51;
                                 if (var29 == 19 && (var0.readUnsignedByte() & 128) != 0) {
                                    var51 = true;
                                 } else {
                                    var51 = false;
                                 }

                                 var21 = ColorInfo.isoColorPrimariesToColorSpace(var56);
                                 if (var51) {
                                    var22 = 1;
                                 } else {
                                    var22 = 2;
                                 }

                                 var23 = ColorInfo.isoTransferCharacteristicsToColorTransfer(var8);
                                 var68 = var38;
                                 var42 = var65;
                                 var48 = var19;
                              }
                           }
                        }
                     }
                  } else {
                     DolbyVisionConfig var44 = DolbyVisionConfig.parse(var0);
                     var68 = var38;
                     var42 = var65;
                     var48 = var19;
                     var21 = var20;
                     var22 = (byte)var56;
                     var23 = var8;
                     if (var44 != null) {
                        var42 = var44.codecs;
                        var68 = "video/dolby-vision";
                        var23 = var8;
                        var22 = (byte)var56;
                        var21 = var20;
                        var48 = var19;
                     }
                  }

                  var8 = var23;
                  var56 = var22;
                  var20 = var21;
                  var65 = var42;
                  var38 = var68;
               }

               var19 = var48;
            }
         }

         var27 += var29;
      }

      if (var38 != null) {
         var52 = new Format.Builder()
            .setId(var4)
            .setSampleMimeType(var38)
            .setCodecs(var65)
            .setWidth(var28)
            .setHeight(var26)
            .setPixelWidthHeightRatio(var17)
            .setRotationDegrees(var5)
            .setProjectionData(var37)
            .setStereoMode(var19)
            .setInitializationData(var52)
            .setDrmInitData(var40);
         if (var20 != -1 || var56 != -1 || var8 != -1 || var39 != null) {
            byte[] var45;
            if (var39 != null) {
               var45 = var39.array();
            } else {
               var45 = null;
            }

            var52.setColorInfo(new ColorInfo(var20, var56, var8, var45));
         }

         var7.format = var52.build();
      }
   }

   private static final class ChunkIterator {
      private final ParsableByteArray chunkOffsets;
      private final boolean chunkOffsetsAreLongs;
      public int index;
      public final int length;
      private int nextSamplesPerChunkChangeIndex;
      public int numSamples;
      public long offset;
      private int remainingSamplesPerChunkChanges;
      private final ParsableByteArray stsc;

      public ChunkIterator(ParsableByteArray var1, ParsableByteArray var2, boolean var3) throws ParserException {
         this.stsc = var1;
         this.chunkOffsets = var2;
         this.chunkOffsetsAreLongs = var3;
         var2.setPosition(12);
         this.length = var2.readUnsignedIntToInt();
         var1.setPosition(12);
         this.remainingSamplesPerChunkChanges = var1.readUnsignedIntToInt();
         int var4 = var1.readInt();
         var3 = true;
         if (var4 != 1) {
            var3 = false;
         }

         ExtractorUtil.checkContainerInput(var3, "first_chunk must be 1");
         this.index = -1;
      }

      public boolean moveNext() {
         int var1 = this.index + 1;
         this.index = var1;
         if (var1 == this.length) {
            return false;
         } else {
            long var2;
            if (this.chunkOffsetsAreLongs) {
               var2 = this.chunkOffsets.readUnsignedLongToLong();
            } else {
               var2 = this.chunkOffsets.readUnsignedInt();
            }

            this.offset = var2;
            if (this.index == this.nextSamplesPerChunkChangeIndex) {
               this.numSamples = this.stsc.readUnsignedIntToInt();
               this.stsc.skipBytes(4);
               var1 = this.remainingSamplesPerChunkChanges - 1;
               this.remainingSamplesPerChunkChanges = var1;
               if (var1 > 0) {
                  var1 = this.stsc.readUnsignedIntToInt() - 1;
               } else {
                  var1 = -1;
               }

               this.nextSamplesPerChunkChangeIndex = var1;
            }

            return true;
         }
      }
   }

   private interface SampleSizeBox {
      int getFixedSampleSize();

      int getSampleCount();

      int readNextSampleSize();
   }

   private static final class StsdData {
      public static final int STSD_HEADER_SIZE = 8;
      public Format format;
      public int nalUnitLengthFieldLength;
      public int requiredSampleTransformation;
      public final TrackEncryptionBox[] trackEncryptionBoxes;

      public StsdData(int var1) {
         this.trackEncryptionBoxes = new TrackEncryptionBox[var1];
         this.requiredSampleTransformation = 0;
      }
   }

   static final class StszSampleSizeBox implements AtomParsers.SampleSizeBox {
      private final ParsableByteArray data;
      private final int fixedSampleSize;
      private final int sampleCount;

      public StszSampleSizeBox(Atom.LeafAtom var1, Format var2) {
         int var3;
         super();
         var6 = var1.data;
         this.data = var6;
         var6.setPosition(12);
         int var4 = var6.readUnsignedIntToInt();
         var3 = var4;
         label17:
         if ("audio/raw".equals(var2.sampleMimeType)) {
            int var5 = Util.getPcmFrameSize(var2.pcmEncoding, var2.channelCount);
            if (var4 != 0) {
               var3 = var4;
               if (var4 % var5 == 0) {
                  break label17;
               }
            }

            StringBuilder var7 = new StringBuilder(88);
            var7.append("Audio sample size mismatch. stsd sample size: ");
            var7.append(var5);
            var7.append(", stsz sample size: ");
            var7.append(var4);
            Log.w("AtomParsers", var7.toString());
            var3 = var5;
         }

         var4 = var3;
         if (var3 == 0) {
            var4 = -1;
         }

         this.fixedSampleSize = var4;
         this.sampleCount = var6.readUnsignedIntToInt();
      }

      @Override
      public int getFixedSampleSize() {
         return this.fixedSampleSize;
      }

      @Override
      public int getSampleCount() {
         return this.sampleCount;
      }

      @Override
      public int readNextSampleSize() {
         int var2 = this.fixedSampleSize;
         int var1 = var2;
         if (var2 == -1) {
            var1 = this.data.readUnsignedIntToInt();
         }

         return var1;
      }
   }

   static final class Stz2SampleSizeBox implements AtomParsers.SampleSizeBox {
      private int currentByte;
      private final ParsableByteArray data;
      private final int fieldSize;
      private final int sampleCount;
      private int sampleIndex;

      public Stz2SampleSizeBox(Atom.LeafAtom var1) {
         ParsableByteArray var2 = var1.data;
         this.data = var2;
         var2.setPosition(12);
         this.fieldSize = var2.readUnsignedIntToInt() & 0xFF;
         this.sampleCount = var2.readUnsignedIntToInt();
      }

      @Override
      public int getFixedSampleSize() {
         return -1;
      }

      @Override
      public int getSampleCount() {
         return this.sampleCount;
      }

      @Override
      public int readNextSampleSize() {
         int var1 = this.fieldSize;
         if (var1 == 8) {
            return this.data.readUnsignedByte();
         } else if (var1 == 16) {
            return this.data.readUnsignedShort();
         } else {
            var1 = this.sampleIndex++;
            if (var1 % 2 == 0) {
               var1 = this.data.readUnsignedByte();
               this.currentByte = var1;
               return (var1 & 240) >> 4;
            } else {
               return this.currentByte & 15;
            }
         }
      }
   }

   private static final class TkhdData {
      private final long duration;
      private final int id;
      private final int rotationDegrees;

      public TkhdData(int var1, long var2, int var4) {
         this.id = var1;
         this.duration = var2;
         this.rotationDegrees = var4;
      }
   }
}
