package org.jaudiotagger.audio.mp3;

import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.Map;
import org.jaudiotagger.audio.exceptions.InvalidAudioFrameException;
import org.jaudiotagger.logging.AbstractTagDisplayFormatter;

public class MPEGFrameHeader {
   private static final int BYTE_1 = 0;
   private static final int BYTE_2 = 1;
   private static final int BYTE_3 = 2;
   private static final int BYTE_4 = 3;
   public static final int EMPHASIS_5015MS = 1;
   public static final int EMPHASIS_CCITT = 3;
   public static final int EMPHASIS_NONE = 0;
   public static final int EMPHASIS_RESERVED = 2;
   public static final int HEADER_SIZE = 4;
   public static final int LAYER_I = 3;
   public static final int LAYER_II = 2;
   public static final int LAYER_III = 1;
   private static final int LAYER_III_FRAME_SIZE_COEFFICIENT = 144;
   public static final int LAYER_III_SLOT_SIZE = 1;
   private static final int LAYER_II_FRAME_SIZE_COEFFICIENT = 144;
   public static final int LAYER_II_SLOT_SIZE = 1;
   private static final int LAYER_I_FRAME_SIZE_COEFFICIENT = 12;
   public static final int LAYER_I_SLOT_SIZE = 4;
   private static final int MASK_MP3_BITRATE = 240;
   private static final int MASK_MP3_COPY = 8;
   private static final int MASK_MP3_EMPHASIS = 3;
   private static final int MASK_MP3_FREQUENCY = 12;
   private static final int MASK_MP3_HOME = 4;
   private static final int MASK_MP3_ID = 8;
   private static final int MASK_MP3_LAYER = 6;
   private static final int MASK_MP3_MODE = 192;
   private static final int MASK_MP3_MODE_EXTENSION = 48;
   private static final int MASK_MP3_PADDING = 2;
   private static final int MASK_MP3_PRIVACY = 1;
   private static final int MASK_MP3_PROTECTION = 1;
   private static final int MASK_MP3_VERSION = 24;
   public static final int MODE_DUAL_CHANNEL = 2;
   private static final int MODE_EXTENSION_NONE = 0;
   private static final int MODE_EXTENSION_OFF_OFF = 0;
   private static final int MODE_EXTENSION_OFF_ON = 2;
   private static final int MODE_EXTENSION_ONE = 1;
   private static final int MODE_EXTENSION_ON_OFF = 1;
   private static final int MODE_EXTENSION_ON_ON = 3;
   private static final int MODE_EXTENSION_THREE = 3;
   private static final int MODE_EXTENSION_TWO = 2;
   public static final int MODE_JOINT_STEREO = 1;
   public static final int MODE_MONO = 3;
   public static final int MODE_STEREO = 0;
   private static final int SCALE_BY_THOUSAND = 1000;
   public static final int SYNC_BIT_ANDSAMPING_BYTE3 = 252;
   public static final int SYNC_BYTE1 = 255;
   public static final int SYNC_BYTE2 = 224;
   public static final int SYNC_SIZE = 2;
   public static final int VERSION_1 = 3;
   public static final int VERSION_2 = 2;
   public static final int VERSION_2_5 = 0;
   private static final Map<Integer, Integer> bitrateMap;
   private static final Map<Integer, String> emphasisMap;
   private static final byte[] header = new byte[4];
   private static final Map<Integer, String> modeExtensionLayerIIIMap;
   private static final Map<Integer, String> modeExtensionMap;
   public static final Map<Integer, String> modeMap;
   public static final Map<Integer, String> mpegLayerMap;
   public static final Map<Integer, String> mpegVersionMap;
   private static final Map<Integer, Map<Integer, Integer>> samplesPerFrameMap;
   private static final Map<Integer, Integer> samplesPerFrameV1Map;
   private static final Map<Integer, Integer> samplesPerFrameV25Map;
   private static final Map<Integer, Integer> samplesPerFrameV2Map;
   private static final Map<Integer, Map<Integer, Integer>> samplingRateMap;
   private static final Map<Integer, Integer> samplingV1Map;
   private static final Map<Integer, Integer> samplingV25Map;
   private static final Map<Integer, Integer> samplingV2Map;
   private Integer bitRate;
   private int channelMode;
   private String channelModeAsString;
   private int emphasis;
   private String emphasisAsString;
   private boolean isCopyrighted;
   private boolean isOriginal;
   private boolean isPadding;
   private boolean isPrivate;
   private boolean isProtected;
   private int layer;
   private String layerAsString;
   private String modeExtension;
   private byte[] mpegBytes;
   private Integer samplingRate;
   private int version;
   private String versionAsString;

   static {
      HashMap var3 = new HashMap();
      mpegVersionMap = var3;
      Integer var0 = 0;
      var3.put(var0, "MPEG-2.5");
      Integer var1 = 2;
      var3.put(var1, "MPEG-2");
      Integer var2 = 3;
      var3.put(var2, "MPEG-1");
      HashMap var4 = new HashMap();
      mpegLayerMap = var4;
      var4.put(var2, "Layer 1");
      var4.put(var1, "Layer 2");
      Integer var15 = 1;
      var4.put(var15, "Layer 3");
      HashMap var13 = new HashMap();
      bitrateMap = var13;
      Integer var6 = 32;
      var13.put(30, var6);
      Integer var9 = 64;
      var13.put(46, var9);
      Integer var14 = 96;
      var13.put(62, var14);
      Integer var8 = 128;
      var13.put(78, var8);
      Integer var10 = 160;
      var13.put(94, var10);
      var13.put(110, 192);
      var13.put(126, 224);
      var13.put(142, 256);
      var13.put(158, 288);
      var13.put(174, 320);
      var13.put(190, 352);
      Integer var16 = 384;
      var13.put(206, var16);
      var13.put(222, 416);
      var13.put(238, 448);
      var13.put(28, var6);
      Integer var11 = 48;
      var13.put(44, var11);
      Integer var12 = 56;
      var13.put(60, var12);
      var13.put(76, var9);
      Integer var7 = 80;
      var13.put(92, var7);
      var13.put(108, var14);
      Integer var5 = 112;
      var13.put(124, var5);
      var13.put(140, var8);
      var13.put(156, var10);
      var13.put(172, 192);
      var13.put(188, 224);
      var13.put(204, 256);
      var13.put(220, 320);
      var13.put(236, var16);
      var13.put(26, var6);
      var13.put(42, 40);
      var13.put(58, var11);
      var13.put(74, var12);
      var13.put(90, var9);
      var13.put(106, var7);
      var13.put(122, var14);
      var13.put(138, var5);
      var13.put(154, var8);
      var13.put(170, var10);
      var13.put(186, 192);
      var13.put(202, 224);
      var13.put(218, 256);
      var13.put(234, 320);
      var13.put(22, var6);
      var13.put(38, var11);
      var13.put(54, var12);
      var13.put(70, var9);
      var13.put(86, var7);
      var13.put(102, var14);
      var13.put(118, var5);
      var13.put(134, var8);
      var13.put(150, 144);
      var13.put(166, var10);
      var13.put(182, 176);
      var13.put(198, 192);
      var13.put(214, 224);
      var13.put(230, 256);
      var13.put(20, 8);
      var13.put(36, 16);
      var13.put(52, 24);
      var13.put(68, var6);
      var13.put(84, 40);
      var13.put(100, var11);
      var13.put(116, var12);
      var13.put(132, var9);
      var13.put(148, var7);
      var13.put(164, var14);
      var13.put(180, var5);
      var13.put(196, var8);
      var13.put(212, 144);
      var13.put(228, var10);
      var13.put(18, 8);
      var13.put(34, 16);
      var13.put(50, 24);
      var13.put(66, var6);
      var13.put(82, 40);
      var13.put(98, var11);
      var13.put(114, var12);
      var13.put(130, var9);
      var13.put(146, var7);
      var13.put(162, var14);
      var13.put(178, var5);
      var13.put(194, var8);
      var13.put(210, 144);
      var13.put(226, var10);
      HashMap var17 = new HashMap();
      modeMap = var17;
      var17.put(var0, "Stereo");
      var17.put(var15, "Joint Stereo");
      var17.put(var1, "Dual");
      var17.put(var2, "Mono");
      HashMap var18 = new HashMap();
      emphasisMap = var18;
      var18.put(var0, "None");
      var18.put(var15, "5015MS");
      var18.put(var1, "Reserved");
      var18.put(var2, "CCITT");
      HashMap var19 = new HashMap();
      modeExtensionMap = var19;
      HashMap var22 = new HashMap();
      modeExtensionLayerIIIMap = var22;
      var19.put(var0, "4-31");
      var19.put(var15, "8-31");
      var19.put(var1, "12-31");
      var19.put(var2, "16-31");
      var22.put(var0, "off-off");
      var22.put(var15, "on-off");
      var22.put(var1, "off-on");
      var22.put(var2, "on-on");
      HashMap var25 = new HashMap();
      samplingRateMap = var25;
      HashMap var23 = new HashMap();
      samplingV1Map = var23;
      HashMap var20 = new HashMap();
      samplingV2Map = var20;
      HashMap var27 = new HashMap();
      samplingV25Map = var27;
      var23.put(var0, 44100);
      var23.put(var15, 48000);
      var23.put(var1, 32000);
      var20.put(var0, 22050);
      var20.put(var15, 24000);
      var20.put(var1, 16000);
      var27.put(var0, 11025);
      var27.put(var15, 12000);
      var27.put(var1, 8000);
      var25.put(var2, var23);
      var25.put(var1, var20);
      var25.put(var0, var27);
      HashMap var28 = new HashMap();
      samplesPerFrameMap = var28;
      HashMap var29 = new HashMap();
      samplesPerFrameV1Map = var29;
      HashMap var26 = new HashMap();
      samplesPerFrameV2Map = var26;
      HashMap var21 = new HashMap();
      samplesPerFrameV25Map = var21;
      var29.put(var2, var16);
      var6 = 1152;
      var29.put(var1, var6);
      var29.put(var15, var6);
      var26.put(var2, var16);
      var26.put(var1, var6);
      var26.put(var15, var6);
      var21.put(var2, var16);
      var21.put(var1, var6);
      var21.put(var15, var6);
      var28.put(var2, var29);
      var28.put(var1, var26);
      var28.put(var0, var21);
   }

   private MPEGFrameHeader() throws InvalidAudioFrameException {
   }

   private MPEGFrameHeader(byte[] var1) throws InvalidAudioFrameException {
      this.mpegBytes = var1;
      this.setBitrate();
      this.setVersion();
      this.setLayer();
      this.setProtected();
      this.setSamplingRate();
      this.setPadding();
      this.setPrivate();
      this.setChannelMode();
      this.setModeExtension();
      this.setCopyrighted();
      this.setOriginal();
      this.setEmphasis();
   }

   public static boolean isMPEGFrame(ByteBuffer var0) {
      int var1 = var0.position();
      boolean var2;
      if ((var0.get(var1) & 255) == 255 && (var0.get(var1 + 1) & 224) == 224 && (var0.get(var1 + 2) & 252) != 252) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   public static MPEGFrameHeader parseMPEGHeader(ByteBuffer var0) throws InvalidAudioFrameException {
      int var1 = var0.position();
      byte[] var2 = header;
      var0.get(var2, 0, 4);
      ((Buffer)var0).position(var1);
      return new MPEGFrameHeader(var2);
   }

   private void setBitrate() throws InvalidAudioFrameException {
      byte[] var4 = this.mpegBytes;
      byte var1 = var4[2];
      byte var3 = var4[1];
      byte var2 = var4[1];
      Integer var5 = bitrateMap.get(var2 & 6 | var1 & 240 | var3 & 8);
      this.bitRate = var5;
      if (var5 == null) {
         throw new InvalidAudioFrameException("Invalid bitrate");
      }
   }

   private void setChannelMode() throws InvalidAudioFrameException {
      int var1 = (this.mpegBytes[3] & 192) >>> 6;
      this.channelMode = var1;
      String var2 = modeMap.get(var1);
      this.channelModeAsString = var2;
      if (var2 == null) {
         throw new InvalidAudioFrameException("Invalid channel mode");
      }
   }

   private void setCopyrighted() {
      boolean var1;
      if ((this.mpegBytes[3] & 8) != 0) {
         var1 = true;
      } else {
         var1 = false;
      }

      this.isCopyrighted = var1;
   }

   private void setEmphasis() throws InvalidAudioFrameException {
      int var1 = this.mpegBytes[3] & 3;
      this.emphasis = var1;
      this.emphasisAsString = emphasisMap.get(var1);
      if (this.getEmphasisAsString() == null) {
         throw new InvalidAudioFrameException("Invalid emphasis");
      }
   }

   private void setLayer() throws InvalidAudioFrameException {
      int var1 = (this.mpegBytes[1] & 6) >>> 1;
      this.layer = var1;
      String var2 = mpegLayerMap.get(var1);
      this.layerAsString = var2;
      if (var2 == null) {
         throw new InvalidAudioFrameException("Invalid Layer");
      }
   }

   private void setModeExtension() throws InvalidAudioFrameException {
      int var1 = (this.mpegBytes[3] & 48) >> 4;
      if (this.layer == 1) {
         this.modeExtension = modeExtensionLayerIIIMap.get(var1);
         if (this.getModeExtension() == null) {
            throw new InvalidAudioFrameException("Invalid Mode Extension");
         }
      } else {
         this.modeExtension = modeExtensionMap.get(var1);
         if (this.getModeExtension() == null) {
            throw new InvalidAudioFrameException("Invalid Mode Extension");
         }
      }
   }

   private void setOriginal() {
      boolean var1;
      if ((this.mpegBytes[3] & 4) != 0) {
         var1 = true;
      } else {
         var1 = false;
      }

      this.isOriginal = var1;
   }

   private void setPadding() {
      boolean var1;
      if ((this.mpegBytes[2] & 2) != 0) {
         var1 = true;
      } else {
         var1 = false;
      }

      this.isPadding = var1;
   }

   private void setPrivate() {
      byte var1 = this.mpegBytes[2];
      boolean var2 = true;
      if ((var1 & 1) == 0) {
         var2 = false;
      }

      this.isPrivate = var2;
   }

   private void setProtected() {
      byte[] var2 = this.mpegBytes;
      boolean var1 = true;
      if ((var2[1] & 1) != 0) {
         var1 = false;
      }

      this.isProtected = var1;
   }

   private void setSamplingRate() throws InvalidAudioFrameException {
      byte var1 = this.mpegBytes[2];
      Map var2 = samplingRateMap.get(this.version);
      if (var2 != null) {
         Integer var3 = (Integer)var2.get((var1 & 12) >>> 2);
         this.samplingRate = var3;
         if (var3 == null) {
            throw new InvalidAudioFrameException("Invalid sampling rate");
         }
      } else {
         throw new InvalidAudioFrameException("Invalid version");
      }
   }

   private void setVersion() throws InvalidAudioFrameException {
      byte var1 = (byte)((this.mpegBytes[1] & 24) >> 3);
      this.version = var1;
      String var2 = mpegVersionMap.get(Integer.valueOf(var1));
      this.versionAsString = var2;
      if (var2 == null) {
         throw new InvalidAudioFrameException("Invalid mpeg version");
      }
   }

   public Integer getBitRate() {
      return this.bitRate;
   }

   public int getChannelMode() {
      return this.channelMode;
   }

   public String getChannelModeAsString() {
      return this.channelModeAsString;
   }

   public int getEmphasis() {
      return this.emphasis;
   }

   public String getEmphasisAsString() {
      return this.emphasisAsString;
   }

   public int getFrameLength() {
      int var1 = this.version;
      if (var1 == 0 || var1 == 2) {
         var1 = this.layer;
         if (var1 != 1) {
            if (var1 != 2) {
               if (var1 == 3) {
                  return (this.getBitRate() * 1000 * 12 / this.getSamplingRate() + this.getPaddingLength()) * 4;
               } else {
                  StringBuilder var6 = new StringBuilder();
                  var6.append("Mp3 Unknown Layer:");
                  var6.append(this.layer);
                  throw new RuntimeException(var6.toString());
               }
            } else {
               return this.getBitRate() * 1000 * 144 / this.getSamplingRate() + this.getPaddingLength() * 1;
            }
         } else {
            return this.getChannelMode() == 3
               ? this.getBitRate() * 1000 * 72 / this.getSamplingRate() + this.getPaddingLength() * 1
               : this.getBitRate() * 1000 * 144 / this.getSamplingRate() + this.getPaddingLength() * 1;
         }
      } else if (var1 == 3) {
         var1 = this.layer;
         if (var1 == 1) {
            return this.getBitRate() * 1000 * 144 / this.getSamplingRate() + this.getPaddingLength() * 1;
         } else if (var1 == 2) {
            return this.getBitRate() * 1000 * 144 / this.getSamplingRate() + this.getPaddingLength() * 1;
         } else if (var1 == 3) {
            return (this.getBitRate() * 1000 * 12 / this.getSamplingRate() + this.getPaddingLength()) * 4;
         } else {
            StringBuilder var5 = new StringBuilder();
            var5.append("Mp3 Unknown Layer:");
            var5.append(this.layer);
            throw new RuntimeException(var5.toString());
         }
      } else {
         StringBuilder var2 = new StringBuilder();
         var2.append("Mp3 Unknown Version:");
         var2.append(this.version);
         throw new RuntimeException(var2.toString());
      }
   }

   public int getLayer() {
      return this.layer;
   }

   public String getLayerAsString() {
      return this.layerAsString;
   }

   public String getModeExtension() {
      return this.modeExtension;
   }

   public int getNoOfSamples() {
      return samplesPerFrameMap.get(this.version).get(this.layer);
   }

   public int getNumberOfChannels() {
      int var1 = this.channelMode;
      if (var1 == 0 || var1 == 1 || var1 == 2) {
         return 2;
      } else {
         return var1 != 3 ? 0 : 1;
      }
   }

   public int getPaddingLength() {
      return this.isPadding() ? 1 : 0;
   }

   public Integer getSamplingRate() {
      return this.samplingRate;
   }

   public int getVersion() {
      return this.version;
   }

   public String getVersionAsString() {
      return this.versionAsString;
   }

   public boolean isCopyrighted() {
      return this.isCopyrighted;
   }

   public boolean isOriginal() {
      return this.isOriginal;
   }

   public boolean isPadding() {
      return this.isPadding;
   }

   public boolean isPrivate() {
      return this.isPrivate;
   }

   public boolean isProtected() {
      return this.isProtected;
   }

   public boolean isVariableBitRate() {
      return false;
   }

   @Override
   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append(" mpeg frameheader: frame length:");
      var1.append(this.getFrameLength());
      var1.append(" version:");
      var1.append(this.versionAsString);
      var1.append(" layer:");
      var1.append(this.layerAsString);
      var1.append(" channelMode:");
      var1.append(this.channelModeAsString);
      var1.append(" noOfSamples:");
      var1.append(this.getNoOfSamples());
      var1.append(" samplingRate:");
      var1.append(this.samplingRate);
      var1.append(" isPadding:");
      var1.append(this.isPadding);
      var1.append(" isProtected:");
      var1.append(this.isProtected);
      var1.append(" isPrivate:");
      var1.append(this.isPrivate);
      var1.append(" isCopyrighted:");
      var1.append(this.isCopyrighted);
      var1.append(" isOriginal:");
      var1.append(this.isCopyrighted);
      var1.append(" isVariableBitRate");
      var1.append(this.isVariableBitRate());
      var1.append(" header as binary:");
      var1.append(AbstractTagDisplayFormatter.displayAsBinary(this.mpegBytes[0]));
      var1.append(" ");
      var1.append(AbstractTagDisplayFormatter.displayAsBinary(this.mpegBytes[1]));
      var1.append(" ");
      var1.append(AbstractTagDisplayFormatter.displayAsBinary(this.mpegBytes[2]));
      var1.append(" ");
      var1.append(AbstractTagDisplayFormatter.displayAsBinary(this.mpegBytes[3]));
      return var1.toString();
   }
}
