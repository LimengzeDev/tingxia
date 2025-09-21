package org.jaudiotagger.audio.mp4.atom;

import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.Map;
import org.jaudiotagger.audio.generic.Utils;

public class Mp4EsdsBox extends AbstractMp4Box {
   public static final int AVERAGE_BITRATE_LENGTH = 4;
   public static final int BUFFER_SIZE_LENGTH = 3;
   public static final int CHANNEL_FLAGS_LENGTH = 1;
   public static final int CONFIG_TYPE_LENGTH = 1;
   public static final int DESCRIPTOR_OBJECT_TYPE_LENGTH = 1;
   public static final int DESCRIPTOR_TYPE_LENGTH = 1;
   public static final int ES_ID_LENGTH = 2;
   private static final int FILLER_END = 254;
   private static final int FILLER_OTHER = 129;
   private static final int FILLER_START = 128;
   public static final int MAX_BITRATE_LENGTH = 4;
   public static final int OBJECT_TYPE_LENGTH = 1;
   public static final int OTHER_FLAG_LENGTH = 3;
   private static final int SECTION_FIVE = 5;
   private static final int SECTION_FOUR = 4;
   private static final int SECTION_SIX = 6;
   private static final int SECTION_THREE = 3;
   public static final int STREAM_PRIORITY_LENGTH = 1;
   public static final int STREAM_TYPE_LENGTH = 1;
   public static final int VERSION_FLAG_LENGTH = 1;
   private static Map<Integer, Mp4EsdsBox.AudioProfile> audioProfileMap;
   private static Map<Integer, Mp4EsdsBox.Kind> kindMap = new HashMap<>();
   private Mp4EsdsBox.AudioProfile audioProfile;
   private int avgBitrate;
   private Mp4EsdsBox.Kind kind;
   private int maxBitrate;
   private int numberOfChannels;

   static {
      Mp4EsdsBox.Kind[] var3 = Mp4EsdsBox.Kind.values();
      int var2 = var3.length;
      byte var1 = 0;

      for (int var0 = 0; var0 < var2; var0++) {
         Mp4EsdsBox.Kind var4 = var3[var0];
         kindMap.put(var4.getId(), var4);
      }

      audioProfileMap = new HashMap<>();
      Mp4EsdsBox.AudioProfile[] var8 = Mp4EsdsBox.AudioProfile.values();
      var2 = var8.length;

      for (int var5 = var1; var5 < var2; var5++) {
         Mp4EsdsBox.AudioProfile var7 = var8[var5];
         audioProfileMap.put(var7.getId(), var7);
      }
   }

   public Mp4EsdsBox(Mp4BoxHeader var1, ByteBuffer var2) {
      this.header = var1;
      ((Buffer)var2).position(var2.position() + 1 + 3);
      if (var2.get() == 3) {
         this.processSectionHeader(var2);
         ((Buffer)var2).position(var2.position() + 2 + 1);
      }

      if (var2.get() == 4) {
         this.processSectionHeader(var2);
         this.kind = kindMap.get(Integer.valueOf(var2.get()));
         ((Buffer)var2).position(var2.position() + 1 + 3);
         this.maxBitrate = Utils.getIntBE(var2, var2.position(), var2.position() + 4 - 1);
         ((Buffer)var2).position(var2.position() + 4);
         this.avgBitrate = Utils.getIntBE(var2, var2.position(), var2.position() + 4 - 1);
         ((Buffer)var2).position(var2.position() + 4);
      }

      if (var2.get() == 5) {
         this.processSectionHeader(var2);
         this.audioProfile = audioProfileMap.get(var2.get() >> 3);
         this.numberOfChannels = var2.get() << 1 >> 4;
      }
   }

   public Mp4EsdsBox.AudioProfile getAudioProfile() {
      return this.audioProfile;
   }

   public int getAvgBitrate() {
      return this.avgBitrate;
   }

   public Mp4EsdsBox.Kind getKind() {
      return this.kind;
   }

   public int getMaxBitrate() {
      return this.maxBitrate;
   }

   public int getNumberOfChannels() {
      return this.numberOfChannels;
   }

   public int processSectionHeader(ByteBuffer var1) {
      byte var2 = var1.get();
      int var3 = var2 & 255;
      if (var3 == 128 || var3 == 129 || var3 == 254) {
         var1.get();
         var1.get();
         var2 = var1.get();
      }

      return var2;
   }

   public static enum AudioProfile {
      CELP,
      HILN,
      HVXC,
      LOW_COMPLEXITY,
      MAIN,
      MAIN_SYNTHESIS,
      SCALEABLE,
      TTSI,
      TWIN_VQ,
      T_F,
      T_F_LC,
      T_F_MAIN,
      WAVETABLE;

      private static final Mp4EsdsBox.AudioProfile[] $VALUES;
      private String description;
      private int id;

      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         Mp4EsdsBox.AudioProfile var1 = new Mp4EsdsBox.AudioProfile(1, "Main");
         MAIN = var1;
         Mp4EsdsBox.AudioProfile var6 = new Mp4EsdsBox.AudioProfile(2, "Low Complexity");
         LOW_COMPLEXITY = var6;
         Mp4EsdsBox.AudioProfile var8 = new Mp4EsdsBox.AudioProfile(3, "Scaleable Sample rate");
         SCALEABLE = var8;
         Mp4EsdsBox.AudioProfile var12 = new Mp4EsdsBox.AudioProfile(4, "T/F");
         T_F = var12;
         Mp4EsdsBox.AudioProfile var7 = new Mp4EsdsBox.AudioProfile(5, "T/F Main");
         T_F_MAIN = var7;
         Mp4EsdsBox.AudioProfile var4 = new Mp4EsdsBox.AudioProfile(6, "T/F LC");
         T_F_LC = var4;
         Mp4EsdsBox.AudioProfile var11 = new Mp4EsdsBox.AudioProfile(7, "TWIN");
         TWIN_VQ = var11;
         Mp4EsdsBox.AudioProfile var5 = new Mp4EsdsBox.AudioProfile(8, "CELP");
         CELP = var5;
         Mp4EsdsBox.AudioProfile var3 = new Mp4EsdsBox.AudioProfile(9, "HVXC");
         HVXC = var3;
         Mp4EsdsBox.AudioProfile var10 = new Mp4EsdsBox.AudioProfile(10, "HILN");
         HILN = var10;
         Mp4EsdsBox.AudioProfile var0 = new Mp4EsdsBox.AudioProfile(11, "TTSI");
         TTSI = var0;
         Mp4EsdsBox.AudioProfile var9 = new Mp4EsdsBox.AudioProfile(12, "MAIN_SYNTHESIS");
         MAIN_SYNTHESIS = var9;
         Mp4EsdsBox.AudioProfile var2 = new Mp4EsdsBox.AudioProfile(13, "WAVETABLE");
         WAVETABLE = var2;
         $VALUES = new Mp4EsdsBox.AudioProfile[]{var1, var6, var8, var12, var7, var4, var11, var5, var3, var10, var0, var9, var2};
      }

      private AudioProfile(int var3, String var4) {
         this.id = var3;
         this.description = var4;
      }

      public String getDescription() {
         return this.description;
      }

      public int getId() {
         return this.id;
      }
   }

   public static enum Kind {
      ADPCM_AUDIO,
      ALAW_AUDIO,
      DOLBY_V3_AUDIO,
      H261_VIDEO,
      H263_VIDEO,
      H264_VIDEO,
      JPEG_VIDEO,
      MPEG1_ADTS,
      MPEG1_VIDEO,
      MPEG2_422_VIDEO,
      MPEG2_ADTS_MAIN,
      MPEG2_HIGH_VIDEO,
      MPEG2_MAIN_VIDEO,
      MPEG2_SIMPLE_VIDEO,
      MPEG2_SNR_VIDEO,
      MPEG2_SPATIAL_VIDEO,
      MPEG4_ADTS_LOW_COMPLEXITY,
      MPEG4_ADTS_MAIN,
      MPEG4_ADTS_SCALEABLE_SAMPLING,
      MPEG4_AUDIO,
      MPEG4_AVC_PPS,
      MPEG4_AVC_SPS,
      MPEG4_VIDEO,
      MULAW_AUDIO,
      PCM_BIG_ENDIAN_AUDIO,
      PCM_LITTLE_ENDIAN_AUDIO,
      PRIVATE_AUDIO,
      PRIVATE_VIDEO,
      V1,
      V2,
      VORBIS_AUDIO,
      YV12_VIDEO;

      private static final Mp4EsdsBox.Kind[] $VALUES;
      private int id;

      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         Mp4EsdsBox.Kind var14 = new Mp4EsdsBox.Kind(1);
         V1 = var14;
         Mp4EsdsBox.Kind var17 = new Mp4EsdsBox.Kind(2);
         V2 = var17;
         Mp4EsdsBox.Kind var3 = new Mp4EsdsBox.Kind(32);
         MPEG4_VIDEO = var3;
         Mp4EsdsBox.Kind var15 = new Mp4EsdsBox.Kind(33);
         MPEG4_AVC_SPS = var15;
         Mp4EsdsBox.Kind var30 = new Mp4EsdsBox.Kind(34);
         MPEG4_AVC_PPS = var30;
         Mp4EsdsBox.Kind var29 = new Mp4EsdsBox.Kind(64);
         MPEG4_AUDIO = var29;
         Mp4EsdsBox.Kind var9 = new Mp4EsdsBox.Kind(96);
         MPEG2_SIMPLE_VIDEO = var9;
         Mp4EsdsBox.Kind var19 = new Mp4EsdsBox.Kind(97);
         MPEG2_MAIN_VIDEO = var19;
         Mp4EsdsBox.Kind var8 = new Mp4EsdsBox.Kind(98);
         MPEG2_SNR_VIDEO = var8;
         Mp4EsdsBox.Kind var10 = new Mp4EsdsBox.Kind(99);
         MPEG2_SPATIAL_VIDEO = var10;
         Mp4EsdsBox.Kind var0 = new Mp4EsdsBox.Kind(100);
         MPEG2_HIGH_VIDEO = var0;
         Mp4EsdsBox.Kind var18 = new Mp4EsdsBox.Kind(101);
         MPEG2_422_VIDEO = var18;
         Mp4EsdsBox.Kind var16 = new Mp4EsdsBox.Kind(102);
         MPEG4_ADTS_MAIN = var16;
         Mp4EsdsBox.Kind var21 = new Mp4EsdsBox.Kind(103);
         MPEG4_ADTS_LOW_COMPLEXITY = var21;
         Mp4EsdsBox.Kind var22 = new Mp4EsdsBox.Kind(104);
         MPEG4_ADTS_SCALEABLE_SAMPLING = var22;
         Mp4EsdsBox.Kind var7 = new Mp4EsdsBox.Kind(105);
         MPEG2_ADTS_MAIN = var7;
         Mp4EsdsBox.Kind var28 = new Mp4EsdsBox.Kind(106);
         MPEG1_VIDEO = var28;
         Mp4EsdsBox.Kind var12 = new Mp4EsdsBox.Kind(107);
         MPEG1_ADTS = var12;
         Mp4EsdsBox.Kind var27 = new Mp4EsdsBox.Kind(108);
         JPEG_VIDEO = var27;
         Mp4EsdsBox.Kind var31 = new Mp4EsdsBox.Kind(192);
         PRIVATE_AUDIO = var31;
         Mp4EsdsBox.Kind var23 = new Mp4EsdsBox.Kind(208);
         PRIVATE_VIDEO = var23;
         Mp4EsdsBox.Kind var6 = new Mp4EsdsBox.Kind(224);
         PCM_LITTLE_ENDIAN_AUDIO = var6;
         Mp4EsdsBox.Kind var11 = new Mp4EsdsBox.Kind(225);
         VORBIS_AUDIO = var11;
         Mp4EsdsBox.Kind var13 = new Mp4EsdsBox.Kind(226);
         DOLBY_V3_AUDIO = var13;
         Mp4EsdsBox.Kind var24 = new Mp4EsdsBox.Kind(227);
         ALAW_AUDIO = var24;
         Mp4EsdsBox.Kind var20 = new Mp4EsdsBox.Kind(228);
         MULAW_AUDIO = var20;
         Mp4EsdsBox.Kind var5 = new Mp4EsdsBox.Kind(229);
         ADPCM_AUDIO = var5;
         Mp4EsdsBox.Kind var2 = new Mp4EsdsBox.Kind(230);
         PCM_BIG_ENDIAN_AUDIO = var2;
         Mp4EsdsBox.Kind var1 = new Mp4EsdsBox.Kind(240);
         YV12_VIDEO = var1;
         Mp4EsdsBox.Kind var25 = new Mp4EsdsBox.Kind(241);
         H264_VIDEO = var25;
         Mp4EsdsBox.Kind var26 = new Mp4EsdsBox.Kind(242);
         H263_VIDEO = var26;
         Mp4EsdsBox.Kind var4 = new Mp4EsdsBox.Kind(243);
         H261_VIDEO = var4;
         $VALUES = new Mp4EsdsBox.Kind[]{
            var14,
            var17,
            var3,
            var15,
            var30,
            var29,
            var9,
            var19,
            var8,
            var10,
            var0,
            var18,
            var16,
            var21,
            var22,
            var7,
            var28,
            var12,
            var27,
            var31,
            var23,
            var6,
            var11,
            var13,
            var24,
            var20,
            var5,
            var2,
            var1,
            var25,
            var26,
            var4
         };
      }

      private Kind(int var3) {
         this.id = var3;
      }

      public int getId() {
         return this.id;
      }
   }
}
