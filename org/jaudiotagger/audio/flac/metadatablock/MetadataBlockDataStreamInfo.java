package org.jaudiotagger.audio.flac.metadatablock;

import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.util.logging.Logger;

public class MetadataBlockDataStreamInfo implements MetadataBlockData {
   public static final int STREAM_INFO_DATA_LENGTH = 34;
   public static Logger logger = Logger.getLogger("org.jaudiotagger.audio.flac.MetadataBlockDataStreamInfo");
   private int bitsPerSample;
   private int channelNumber;
   private boolean isValid = true;
   private int maxBlockSize;
   private int maxFrameSize;
   private String md5;
   private int minBlockSize;
   private int minFrameSize;
   private ByteBuffer rawdata;
   private int samplingRate;
   private int samplingRatePerChannel;
   private float songLength;
   private int totalNumberOfSamples;

   public MetadataBlockDataStreamInfo(MetadataBlockHeader var1, RandomAccessFile var2) throws IOException {
      this.rawdata = ByteBuffer.allocate(var1.getDataLength());
      int var3 = var2.getChannel().read(this.rawdata);
      if (var3 < var1.getDataLength()) {
         StringBuilder var5 = new StringBuilder();
         var5.append("Unable to read required number of databytes read:");
         var5.append(var3);
         var5.append(":required:");
         var5.append(var1.getDataLength());
         throw new IOException(var5.toString());
      } else {
         ((Buffer)this.rawdata).rewind();
         this.minBlockSize = this.rawdata.getShort();
         this.maxBlockSize = this.rawdata.getShort();
         this.minFrameSize = this.readThreeByteInteger(this.rawdata.get(), this.rawdata.get(), this.rawdata.get());
         this.maxFrameSize = this.readThreeByteInteger(this.rawdata.get(), this.rawdata.get(), this.rawdata.get());
         this.samplingRate = this.readSamplingRate(this.rawdata.get(), this.rawdata.get(), this.rawdata.get());
         var3 = ((this.u(this.rawdata.get(12)) & 14) >>> 1) + 1;
         this.channelNumber = var3;
         this.samplingRatePerChannel = this.samplingRate / var3;
         this.bitsPerSample = ((this.u(this.rawdata.get(12)) & 1) << 4) + ((this.u(this.rawdata.get(13)) & 240) >>> 4) + 1;
         this.totalNumberOfSamples = this.readTotalNumberOfSamples(
            this.rawdata.get(13), this.rawdata.get(14), this.rawdata.get(15), this.rawdata.get(16), this.rawdata.get(17)
         );
         StringBuilder var4 = new StringBuilder();

         for (int var7 = 18; var7 < 34; var7++) {
            var4.append(String.format("%x", this.rawdata.get(var7)));
         }

         this.md5 = var4.toString();
         this.songLength = (float)((double)this.totalNumberOfSamples / (double)this.samplingRate);
         logger.config(this.toString());
      }
   }

   private int readSamplingRate(byte var1, byte var2, byte var3) {
      return (this.u(var1) << 12) + (this.u(var2) << 4) + ((this.u(var3) & 240) >>> 4);
   }

   private int readThreeByteInteger(byte var1, byte var2, byte var3) {
      return (this.u(var1) << 16) + (this.u(var2) << 8) + this.u(var3);
   }

   private int readTotalNumberOfSamples(byte var1, byte var2, byte var3, byte var4, byte var5) {
      return this.u(var5) + (this.u(var4) << 8) + (this.u(var3) << 16) + (this.u(var2) << 24) + ((this.u(var1) & 15) << 32);
   }

   private int u(int var1) {
      return var1 & 0xFF;
   }

   public int getBitsPerSample() {
      return this.bitsPerSample;
   }

   @Override
   public byte[] getBytes() {
      return this.rawdata.array();
   }

   public int getChannelNumber() {
      return this.channelNumber;
   }

   public String getEncodingType() {
      StringBuilder var1 = new StringBuilder();
      var1.append("FLAC ");
      var1.append(this.bitsPerSample);
      var1.append(" bits");
      return var1.toString();
   }

   @Override
   public int getLength() {
      return this.getBytes().length;
   }

   public String getMD5Signature() {
      return this.md5;
   }

   public float getPreciseLength() {
      return this.songLength;
   }

   public int getSamplingRate() {
      return this.samplingRate;
   }

   public int getSamplingRatePerChannel() {
      return this.samplingRatePerChannel;
   }

   public int getSongLength() {
      return (int)this.songLength;
   }

   public boolean isValid() {
      return this.isValid;
   }

   @Override
   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("MinBlockSize:");
      var1.append(this.minBlockSize);
      var1.append("MaxBlockSize:");
      var1.append(this.maxBlockSize);
      var1.append("MinFrameSize:");
      var1.append(this.minFrameSize);
      var1.append("MaxFrameSize:");
      var1.append(this.maxFrameSize);
      var1.append("SampleRateTotal:");
      var1.append(this.samplingRate);
      var1.append("SampleRatePerChannel:");
      var1.append(this.samplingRatePerChannel);
      var1.append(":Channel number:");
      var1.append(this.channelNumber);
      var1.append(":Bits per sample: ");
      var1.append(this.bitsPerSample);
      var1.append(":TotalNumberOfSamples: ");
      var1.append(this.totalNumberOfSamples);
      var1.append(":Length: ");
      var1.append(this.songLength);
      return var1.toString();
   }
}
