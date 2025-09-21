package com.google.android.exoplayer2.extractor.flv;

import com.google.android.exoplayer2.extractor.Extractor;
import com.google.android.exoplayer2.extractor.ExtractorInput;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.ExtractorsFactory;
import com.google.android.exoplayer2.extractor.IndexSeekMap;
import com.google.android.exoplayer2.extractor.PositionHolder;
import com.google.android.exoplayer2.extractor.SeekMap;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.ParsableByteArray;
import java.io.IOException;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;

public final class FlvExtractor implements Extractor {
   public static final ExtractorsFactory FACTORY = FlvExtractor$$ExternalSyntheticLambda0.INSTANCE;
   private static final int FLV_HEADER_SIZE = 9;
   private static final int FLV_TAG = 4607062;
   private static final int FLV_TAG_HEADER_SIZE = 11;
   private static final int STATE_READING_FLV_HEADER = 1;
   private static final int STATE_READING_TAG_DATA = 4;
   private static final int STATE_READING_TAG_HEADER = 3;
   private static final int STATE_SKIPPING_TO_TAG_HEADER = 2;
   private static final int TAG_TYPE_AUDIO = 8;
   private static final int TAG_TYPE_SCRIPT_DATA = 18;
   private static final int TAG_TYPE_VIDEO = 9;
   private AudioTagPayloadReader audioReader;
   private int bytesToNextTagHeader;
   private ExtractorOutput extractorOutput;
   private final ParsableByteArray headerBuffer;
   private long mediaTagTimestampOffsetUs;
   private final ScriptTagPayloadReader metadataReader;
   private boolean outputFirstSample;
   private boolean outputSeekMap;
   private final ParsableByteArray scratch = new ParsableByteArray(4);
   private int state;
   private final ParsableByteArray tagData;
   private int tagDataSize;
   private final ParsableByteArray tagHeaderBuffer;
   private long tagTimestampUs;
   private int tagType;
   private VideoTagPayloadReader videoReader;

   public FlvExtractor() {
      this.headerBuffer = new ParsableByteArray(9);
      this.tagHeaderBuffer = new ParsableByteArray(11);
      this.tagData = new ParsableByteArray();
      this.metadataReader = new ScriptTagPayloadReader();
      this.state = 1;
   }

   @RequiresNonNull({"extractorOutput"})
   private void ensureReadyForMediaOutput() {
      if (!this.outputSeekMap) {
         this.extractorOutput.seekMap(new SeekMap.Unseekable(-9223372036854775807L));
         this.outputSeekMap = true;
      }
   }

   private long getCurrentTimestampUs() {
      long var1;
      if (this.outputFirstSample) {
         var1 = this.mediaTagTimestampOffsetUs + this.tagTimestampUs;
      } else if (this.metadataReader.getDurationUs() == -9223372036854775807L) {
         var1 = 0L;
      } else {
         var1 = this.tagTimestampUs;
      }

      return var1;
   }

   private ParsableByteArray prepareTagData(ExtractorInput var1) throws IOException {
      if (this.tagDataSize > this.tagData.capacity()) {
         ParsableByteArray var2 = this.tagData;
         var2.reset(new byte[Math.max(var2.capacity() * 2, this.tagDataSize)], 0);
      } else {
         this.tagData.setPosition(0);
      }

      this.tagData.setLimit(this.tagDataSize);
      var1.readFully(this.tagData.getData(), 0, this.tagDataSize);
      return this.tagData;
   }

   @RequiresNonNull({"extractorOutput"})
   private boolean readFlvHeader(ExtractorInput var1) throws IOException {
      byte[] var5 = this.headerBuffer.getData();
      boolean var3 = false;
      if (!var1.readFully(var5, 0, 9, true)) {
         return false;
      } else {
         this.headerBuffer.setPosition(0);
         this.headerBuffer.skipBytes(4);
         int var4 = this.headerBuffer.readUnsignedByte();
         boolean var2;
         if ((var4 & 4) != 0) {
            var2 = true;
         } else {
            var2 = false;
         }

         if ((var4 & 1) != 0) {
            var3 = true;
         }

         if (var2 && this.audioReader == null) {
            this.audioReader = new AudioTagPayloadReader(this.extractorOutput.track(8, 1));
         }

         if (var3 && this.videoReader == null) {
            this.videoReader = new VideoTagPayloadReader(this.extractorOutput.track(9, 2));
         }

         this.extractorOutput.endTracks();
         this.bytesToNextTagHeader = this.headerBuffer.readInt() - 9 + 4;
         this.state = 2;
         return true;
      }
   }

   @RequiresNonNull({"extractorOutput"})
   private boolean readTagData(ExtractorInput var1) throws IOException {
      boolean var5;
      boolean var9;
      label46: {
         long var3 = this.getCurrentTimestampUs();
         int var2 = this.tagType;
         var5 = false;
         if (var2 == 8 && this.audioReader != null) {
            this.ensureReadyForMediaOutput();
            var5 = this.audioReader.consume(this.prepareTagData(var1), var3);
         } else if (var2 == 9 && this.videoReader != null) {
            this.ensureReadyForMediaOutput();
            var5 = this.videoReader.consume(this.prepareTagData(var1), var3);
         } else {
            if (var2 != 18 || this.outputSeekMap) {
               var1.skipFully(this.tagDataSize);
               var9 = false;
               break label46;
            }

            var9 = this.metadataReader.consume(this.prepareTagData(var1), var3);
            var3 = this.metadataReader.getDurationUs();
            var5 = var9;
            if (var3 != -9223372036854775807L) {
               this.extractorOutput.seekMap(new IndexSeekMap(this.metadataReader.getKeyFrameTagPositions(), this.metadataReader.getKeyFrameTimesUs(), var3));
               this.outputSeekMap = true;
               var5 = var9;
            }
         }

         var9 = true;
      }

      if (!this.outputFirstSample && var5) {
         this.outputFirstSample = true;
         long var8;
         if (this.metadataReader.getDurationUs() == -9223372036854775807L) {
            var8 = -this.tagTimestampUs;
         } else {
            var8 = 0L;
         }

         this.mediaTagTimestampOffsetUs = var8;
      }

      this.bytesToNextTagHeader = 4;
      this.state = 2;
      return var9;
   }

   private boolean readTagHeader(ExtractorInput var1) throws IOException {
      if (!var1.readFully(this.tagHeaderBuffer.getData(), 0, 11, true)) {
         return false;
      } else {
         this.tagHeaderBuffer.setPosition(0);
         this.tagType = this.tagHeaderBuffer.readUnsignedByte();
         this.tagDataSize = this.tagHeaderBuffer.readUnsignedInt24();
         this.tagTimestampUs = (long)this.tagHeaderBuffer.readUnsignedInt24();
         this.tagTimestampUs = ((long)(this.tagHeaderBuffer.readUnsignedByte() << 24) | this.tagTimestampUs) * 1000L;
         this.tagHeaderBuffer.skipBytes(3);
         this.state = 4;
         return true;
      }
   }

   private void skipToTagHeader(ExtractorInput var1) throws IOException {
      var1.skipFully(this.bytesToNextTagHeader);
      this.bytesToNextTagHeader = 0;
      this.state = 3;
   }

   @Override
   public void init(ExtractorOutput var1) {
      this.extractorOutput = var1;
   }

   @Override
   public int read(ExtractorInput var1, PositionHolder var2) throws IOException {
      Assertions.checkStateNotNull(this.extractorOutput);

      while (true) {
         int var3 = this.state;
         if (var3 != 1) {
            if (var3 != 2) {
               if (var3 != 3) {
                  if (var3 != 4) {
                     throw new IllegalStateException();
                  }

                  if (this.readTagData(var1)) {
                     return 0;
                  }
               } else if (!this.readTagHeader(var1)) {
                  return -1;
               }
            } else {
               this.skipToTagHeader(var1);
            }
         } else if (!this.readFlvHeader(var1)) {
            return -1;
         }
      }
   }

   @Override
   public void release() {
   }

   @Override
   public void seek(long var1, long var3) {
      if (var1 == 0L) {
         this.state = 1;
         this.outputFirstSample = false;
      } else {
         this.state = 3;
      }

      this.bytesToNextTagHeader = 0;
   }

   @Override
   public boolean sniff(ExtractorInput var1) throws IOException {
      byte[] var4 = this.scratch.getData();
      boolean var3 = false;
      var1.peekFully(var4, 0, 3);
      this.scratch.setPosition(0);
      if (this.scratch.readUnsignedInt24() != 4607062) {
         return false;
      } else {
         var1.peekFully(this.scratch.getData(), 0, 2);
         this.scratch.setPosition(0);
         if ((this.scratch.readUnsignedShort() & 250) != 0) {
            return false;
         } else {
            var1.peekFully(this.scratch.getData(), 0, 4);
            this.scratch.setPosition(0);
            int var2 = this.scratch.readInt();
            var1.resetPeekPosition();
            var1.advancePeekPosition(var2);
            var1.peekFully(this.scratch.getData(), 0, 4);
            this.scratch.setPosition(0);
            if (this.scratch.readInt() == 0) {
               var3 = true;
            }

            return var3;
         }
      }
   }
}
