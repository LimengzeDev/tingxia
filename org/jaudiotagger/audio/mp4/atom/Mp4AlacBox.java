package org.jaudiotagger.audio.mp4.atom;

import java.nio.Buffer;
import java.nio.ByteBuffer;
import org.jaudiotagger.audio.exceptions.CannotReadException;
import org.jaudiotagger.audio.generic.Utils;

public class Mp4AlacBox extends AbstractMp4Box {
   public static final int OTHER_FLAG_LENGTH = 4;
   private int bitRate;
   private int channels;
   private int historyMult;
   private int initialHistory;
   private int kModifier;
   private int maxCodedFrameSize;
   private int maxSamplePerFrame;
   private int sampleRate;
   private int sampleSize;
   private int unknown1;
   private int unknown2;

   public Mp4AlacBox(Mp4BoxHeader var1, ByteBuffer var2) {
      this.header = var1;
      this.dataBuffer = var2;
   }

   public int getBitRate() {
      return this.bitRate;
   }

   public int getChannels() {
      return this.channels;
   }

   public int getHistoryMult() {
      return this.historyMult;
   }

   public int getInitialHistory() {
      return this.initialHistory;
   }

   public int getKModifier() {
      return this.kModifier;
   }

   public int getMaxCodedFrameSize() {
      return this.maxCodedFrameSize;
   }

   public int getMaxSamplePerFrame() {
      return this.maxSamplePerFrame;
   }

   public int getSampleRate() {
      return this.sampleRate;
   }

   public int getSampleSize() {
      return this.sampleSize;
   }

   public int getUnknown1() {
      return this.unknown1;
   }

   public int getUnknown2() {
      return this.unknown2;
   }

   public void processData() throws CannotReadException {
      ((Buffer)this.dataBuffer).position(this.dataBuffer.position() + 4);
      this.maxSamplePerFrame = Utils.readUBEInt32(this.dataBuffer);
      this.unknown1 = Utils.readUInt8(this.dataBuffer);
      this.sampleSize = Utils.readUInt8(this.dataBuffer);
      this.historyMult = Utils.readUInt8(this.dataBuffer);
      this.initialHistory = Utils.readUInt8(this.dataBuffer);
      this.kModifier = Utils.readUInt8(this.dataBuffer);
      this.channels = Utils.readUInt8(this.dataBuffer);
      this.unknown2 = Utils.readUBEInt16(this.dataBuffer);
      this.maxCodedFrameSize = Utils.readUBEInt32(this.dataBuffer);
      this.bitRate = Utils.readUBEInt32(this.dataBuffer);
      this.sampleRate = Utils.readUBEInt32(this.dataBuffer);
   }

   @Override
   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("maxSamplePerFrame:");
      var1.append(this.maxSamplePerFrame);
      var1.append("unknown1:");
      var1.append(this.unknown1);
      var1.append("sampleSize:");
      var1.append(this.sampleSize);
      var1.append("historyMult:");
      var1.append(this.historyMult);
      var1.append("initialHistory:");
      var1.append(this.initialHistory);
      var1.append("kModifier:");
      var1.append(this.kModifier);
      var1.append("channels:");
      var1.append(this.channels);
      var1.append("unknown2 :");
      var1.append(this.unknown2);
      var1.append("maxCodedFrameSize:");
      var1.append(this.maxCodedFrameSize);
      var1.append("bitRate:");
      var1.append(this.bitRate);
      var1.append("sampleRate:");
      var1.append(this.sampleRate);
      return var1.toString();
   }
}
