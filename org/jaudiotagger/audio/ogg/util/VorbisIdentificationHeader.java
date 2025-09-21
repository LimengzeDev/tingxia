package org.jaudiotagger.audio.ogg.util;

import java.util.logging.Logger;
import org.jaudiotagger.audio.generic.Utils;
import org.jaudiotagger.audio.ogg.VorbisVersion;

public class VorbisIdentificationHeader implements VorbisHeader {
   public static final int FIELD_AUDIO_CHANNELS_LENGTH = 1;
   public static final int FIELD_AUDIO_CHANNELS_POS = 11;
   public static final int FIELD_AUDIO_SAMPLE_RATE_LENGTH = 4;
   public static final int FIELD_AUDIO_SAMPLE_RATE_POS = 12;
   public static final int FIELD_BITRATE_MAX_LENGTH = 4;
   public static final int FIELD_BITRATE_MAX_POS = 16;
   public static final int FIELD_BITRATE_MIN_LENGTH = 4;
   public static final int FIELD_BITRATE_MIN_POS = 24;
   public static final int FIELD_BITRATE_NOMAIML_LENGTH = 4;
   public static final int FIELD_BITRATE_NOMAIML_POS = 20;
   public static final int FIELD_BLOCKSIZE_LENGTH = 1;
   public static final int FIELD_BLOCKSIZE_POS = 28;
   public static final int FIELD_FRAMING_FLAG_LENGTH = 1;
   public static final int FIELD_FRAMING_FLAG_POS = 29;
   public static final int FIELD_VORBIS_VERSION_LENGTH = 4;
   public static final int FIELD_VORBIS_VERSION_POS = 7;
   public static Logger logger = Logger.getLogger("org.jaudiotagger.audio.ogg.atom");
   private int audioChannels;
   private int audioSampleRate;
   private int bitrateMaximal;
   private int bitrateMinimal;
   private int bitrateNominal;
   private boolean isValid = false;
   private int vorbisVersion;

   public VorbisIdentificationHeader(byte[] var1) {
      this.decodeHeader(var1);
   }

   private int u(int var1) {
      return var1 & 0xFF;
   }

   public void decodeHeader(byte[] var1) {
      byte var2 = var1[0];
      Logger var3 = logger;
      StringBuilder var4 = new StringBuilder();
      var4.append("packetType");
      var4.append((int)var2);
      var3.fine(var4.toString());
      String var7 = Utils.getString(var1, 1, 6, "ISO-8859-1");
      if (var2 == VorbisPacketType.IDENTIFICATION_HEADER.getType() && var7.equals("vorbis")) {
         this.vorbisVersion = var1[7] + (var1[8] << 8) + (var1[9] << 16) + (var1[10] << 24);
         var3 = logger;
         var4 = new StringBuilder();
         var4.append("vorbisVersion");
         var4.append(this.vorbisVersion);
         var3.fine(var4.toString());
         this.audioChannels = this.u(var1[11]);
         Logger var14 = logger;
         StringBuilder var9 = new StringBuilder();
         var9.append("audioChannels");
         var9.append(this.audioChannels);
         var14.fine(var9.toString());
         this.audioSampleRate = this.u(var1[12]) + (this.u(var1[13]) << 8) + (this.u(var1[14]) << 16) + (this.u(var1[15]) << 24);
         var3 = logger;
         var4 = new StringBuilder();
         var4.append("audioSampleRate");
         var4.append(this.audioSampleRate);
         var3.fine(var4.toString());
         var3 = logger;
         var4 = new StringBuilder();
         var4.append("audioSampleRate");
         var4.append(var1[12]);
         var4.append(" ");
         var4.append(var1[13]);
         var4.append(" ");
         var4.append(var1[14]);
         var3.fine(var4.toString());
         this.bitrateMinimal = this.u(var1[16]) + (this.u(var1[17]) << 8) + (this.u(var1[18]) << 16) + (this.u(var1[19]) << 24);
         this.bitrateNominal = this.u(var1[20]) + (this.u(var1[21]) << 8) + (this.u(var1[22]) << 16) + (this.u(var1[23]) << 24);
         this.bitrateMaximal = this.u(var1[24]) + (this.u(var1[25]) << 8) + (this.u(var1[26]) << 16) + (this.u(var1[27]) << 24);
         var2 = var1[29];
         Logger var5 = logger;
         StringBuilder var12 = new StringBuilder();
         var12.append("framingFlag");
         var12.append((int)var2);
         var5.fine(var12.toString());
         if (var2 != 0) {
            this.isValid = true;
         }
      }
   }

   public int getChannelNumber() {
      return this.audioChannels;
   }

   public String getEncodingType() {
      return VorbisVersion.values()[this.vorbisVersion].toString();
   }

   public int getMaxBitrate() {
      return this.bitrateMaximal;
   }

   public int getMinBitrate() {
      return this.bitrateMinimal;
   }

   public int getNominalBitrate() {
      return this.bitrateNominal;
   }

   public int getSamplingRate() {
      return this.audioSampleRate;
   }

   public boolean isValid() {
      return this.isValid;
   }
}
