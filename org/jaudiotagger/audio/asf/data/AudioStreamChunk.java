package org.jaudiotagger.audio.asf.data;

import java.math.BigInteger;
import org.jaudiotagger.audio.asf.util.Utils;

public final class AudioStreamChunk extends StreamChunk {
   public static final String[][] CODEC_DESCRIPTIONS;
   public static final long WMA = 353L;
   public static final long WMA_CBR = 31265L;
   public static final long WMA_LOSSLESS = 355L;
   public static final long WMA_PRO = 354L;
   public static final long WMA_VBR = 31266L;
   private long averageBytesPerSec;
   private int bitsPerSample;
   private long blockAlignment;
   private long channelCount;
   private byte[] codecData = new byte[0];
   private long compressionFormat;
   private GUID errorConcealment;
   private long samplingRate;

   static {
      String[] var1 = new String[]{"162", " (Windows Media Audio 9 series (Professional))"};
      String[] var0 = new String[]{"163", "(Windows Media Audio 9 series (Lossless))"};
      CODEC_DESCRIPTIONS = new String[][]{
         {"161", " (Windows Media Audio (ver 7,8,9))"}, var1, var0, {"7A21", " (GSM-AMR (CBR))"}, {"7A22", " (GSM-AMR (VBR))"}
      };
   }

   public AudioStreamChunk(BigInteger var1) {
      super(GUID.GUID_AUDIOSTREAM, var1);
   }

   public long getAverageBytesPerSec() {
      return this.averageBytesPerSec;
   }

   public int getBitsPerSample() {
      return this.bitsPerSample;
   }

   public long getBlockAlignment() {
      return this.blockAlignment;
   }

   public long getChannelCount() {
      return this.channelCount;
   }

   public byte[] getCodecData() {
      return (byte[])this.codecData.clone();
   }

   public String getCodecDescription() {
      StringBuilder var4 = new StringBuilder(Long.toHexString(this.getCompressionFormat()));
      String[][] var3 = CODEC_DESCRIPTIONS;
      int var2 = var3.length;
      int var1 = 0;

      while (true) {
         if (var1 >= var2) {
            var3 = " (Unknown)";
            break;
         }

         String[] var5 = var3[var1];
         if (var5[0].equalsIgnoreCase(var4.toString())) {
            var3 = var5[1];
            break;
         }

         var1++;
      }

      if (var4.length() % 2 == 0) {
         var4.insert(0, "0x");
      } else {
         var4.insert(0, "0x0");
      }

      var4.append((String)var3);
      return var4.toString();
   }

   public long getCompressionFormat() {
      return this.compressionFormat;
   }

   public GUID getErrorConcealment() {
      return this.errorConcealment;
   }

   public int getKbps() {
      return (int)this.getAverageBytesPerSec() * 8 / 1000;
   }

   public long getSamplingRate() {
      return this.samplingRate;
   }

   public boolean isErrorConcealed() {
      return this.getErrorConcealment().equals(GUID.GUID_AUDIO_ERROR_CONCEALEMENT_INTERLEAVED);
   }

   @Override
   public String prettyPrint(String var1) {
      StringBuilder var2 = new StringBuilder(super.prettyPrint(var1));
      var2.append(var1);
      var2.append("  |-> Audio info:");
      var2.append(Utils.LINE_SEPARATOR);
      var2.append(var1);
      var2.append("  |  : Bitrate : ");
      var2.append(this.getKbps());
      var2.append(Utils.LINE_SEPARATOR);
      var2.append(var1);
      var2.append("  |  : Channels : ");
      var2.append(this.getChannelCount());
      var2.append(" at ");
      var2.append(this.getSamplingRate());
      var2.append(" Hz");
      var2.append(Utils.LINE_SEPARATOR);
      var2.append(var1);
      var2.append("  |  : Bits per Sample: ");
      var2.append(this.getBitsPerSample());
      var2.append(Utils.LINE_SEPARATOR);
      var2.append(var1);
      var2.append("  |  : Formatcode: ");
      var2.append(this.getCodecDescription());
      var2.append(Utils.LINE_SEPARATOR);
      return var2.toString();
   }

   public void setAverageBytesPerSec(long var1) {
      this.averageBytesPerSec = var1;
   }

   public void setBitsPerSample(int var1) {
      this.bitsPerSample = var1;
   }

   public void setBlockAlignment(long var1) {
      this.blockAlignment = var1;
   }

   public void setChannelCount(long var1) {
      this.channelCount = var1;
   }

   public void setCodecData(byte[] var1) {
      if (var1 != null) {
         this.codecData = (byte[])var1.clone();
      } else {
         throw new IllegalArgumentException();
      }
   }

   public void setCompressionFormat(long var1) {
      this.compressionFormat = var1;
   }

   public void setErrorConcealment(GUID var1) {
      this.errorConcealment = var1;
   }

   public void setSamplingRate(long var1) {
      this.samplingRate = var1;
   }
}
