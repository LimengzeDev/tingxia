package org.jaudiotagger.audio.wav.util;

public class WavFormatHeader {
   private static final int WAVE_FORMAT_EXTENSIBLE = 65534;
   private static final int WAVE_FORMAT_PCM = 1;
   private int bitsPerSample;
   private int bytesPerSecond;
   private int channelMask;
   private int channels;
   private int format;
   private boolean isValid = false;
   private int sampleRate;
   private int subFormat;
   private int validBitsPerSample;

   public WavFormatHeader(byte[] var1) {
      String var3 = new String(var1, 0, 3);
      this.format = this.u(var1[9]) * 256 + this.u(var1[8]);
      if (var3.equals("fmt")) {
         int var2 = this.format;
         if (var2 == 1 || var2 == 65534) {
            this.channels = var1[10];
            this.sampleRate = this.u(var1[15]) * 16777216 + this.u(var1[14]) * 65536 + this.u(var1[13]) * 256 + this.u(var1[12]);
            this.bytesPerSecond = this.u(var1[19]) * 16777216 + this.u(var1[18]) * 65536 + this.u(var1[17]) * 256 + this.u(var1[16]);
            this.bitsPerSample = this.u(var1[22]);
            if (this.format == 65534 && this.u(var1[24]) == 22) {
               this.validBitsPerSample = this.u(var1[26]);
               this.channelMask = this.u(var1[31]) * 16777216 + this.u(var1[20]) * 65536 + this.u(var1[29]) * 256 + this.u(var1[28]);
               this.subFormat = this.u(var1[33]) * 256 + this.u(var1[32]);
            }

            this.isValid = true;
         }
      }
   }

   private int u(int var1) {
      return var1 & 0xFF;
   }

   public int getBitsPerSample() {
      return this.bitsPerSample;
   }

   public int getBytesPerSecond() {
      return this.bytesPerSecond;
   }

   public int getChannelMask() {
      return this.channelMask;
   }

   public int getChannelNumber() {
      return this.channels;
   }

   public int getFormat() {
      return this.format;
   }

   public int getSamplingRate() {
      return this.sampleRate;
   }

   public int getSubFormat() {
      return this.subFormat;
   }

   public int getValidBitsPerSample() {
      return this.validBitsPerSample;
   }

   public boolean isExtensible() {
      boolean var1;
      if (this.format == 65534) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public boolean isValid() {
      return this.isValid;
   }

   @Override
   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("RIFF-WAVE Header:\n");
      var1.append("Is valid?: ");
      var1.append(this.isValid);
      return var1.toString();
   }
}
