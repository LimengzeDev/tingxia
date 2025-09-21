package com.google.android.exoplayer2.extractor.flac;

import com.google.android.exoplayer2.extractor.Extractor;
import com.google.android.exoplayer2.extractor.ExtractorInput;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.ExtractorsFactory;
import com.google.android.exoplayer2.extractor.FlacFrameReader;
import com.google.android.exoplayer2.extractor.FlacMetadataReader;
import com.google.android.exoplayer2.extractor.FlacSeekTableSeekMap;
import com.google.android.exoplayer2.extractor.FlacStreamMetadata;
import com.google.android.exoplayer2.extractor.PositionHolder;
import com.google.android.exoplayer2.extractor.SeekMap;
import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.Util;
import java.io.IOException;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

public final class FlacExtractor implements Extractor {
   private static final int BUFFER_LENGTH = 32768;
   public static final ExtractorsFactory FACTORY = FlacExtractor$$ExternalSyntheticLambda0.INSTANCE;
   public static final int FLAG_DISABLE_ID3_METADATA = 1;
   private static final int SAMPLE_NUMBER_UNKNOWN = -1;
   private static final int STATE_GET_FRAME_START_MARKER = 4;
   private static final int STATE_GET_STREAM_MARKER_AND_INFO_BLOCK_BYTES = 1;
   private static final int STATE_READ_FRAMES = 5;
   private static final int STATE_READ_ID3_METADATA = 0;
   private static final int STATE_READ_METADATA_BLOCKS = 3;
   private static final int STATE_READ_STREAM_MARKER = 2;
   private FlacBinarySearchSeeker binarySearchSeeker;
   private final ParsableByteArray buffer;
   private int currentFrameBytesWritten;
   private long currentFrameFirstSampleNumber;
   private ExtractorOutput extractorOutput;
   private FlacStreamMetadata flacStreamMetadata;
   private int frameStartMarker;
   private Metadata id3Metadata;
   private final boolean id3MetadataDisabled;
   private int minFrameSize;
   private final FlacFrameReader.SampleNumberHolder sampleNumberHolder;
   private int state;
   private final byte[] streamMarkerAndInfoBlock = new byte[42];
   private TrackOutput trackOutput;

   public FlacExtractor() {
      this(0);
   }

   public FlacExtractor(int var1) {
      this.buffer = new ParsableByteArray(new byte[32768], 0);
      boolean var2 = true;
      if ((var1 & 1) == 0) {
         var2 = false;
      }

      this.id3MetadataDisabled = var2;
      this.sampleNumberHolder = new FlacFrameReader.SampleNumberHolder();
      this.state = 0;
   }

   private long findFrame(ParsableByteArray var1, boolean var2) {
      Assertions.checkNotNull(this.flacStreamMetadata);

      int var3;
      for (var3 = var1.getPosition(); var3 <= var1.limit() - 16; var3++) {
         var1.setPosition(var3);
         if (FlacFrameReader.checkAndReadFrameHeader(var1, this.flacStreamMetadata, this.frameStartMarker, this.sampleNumberHolder)) {
            var1.setPosition(var3);
            return this.sampleNumberHolder.sampleNumber;
         }
      }

      if (!var2) {
         var1.setPosition(var3);
      } else {
         while (var3 <= var1.limit() - this.minFrameSize) {
            var1.setPosition(var3);
            boolean var4 = false;

            try {
               var2 = FlacFrameReader.checkAndReadFrameHeader(var1, this.flacStreamMetadata, this.frameStartMarker, this.sampleNumberHolder);
            } catch (IndexOutOfBoundsException var6) {
               var2 = false;
            }

            if (var1.getPosition() > var1.limit()) {
               var2 = var4;
            }

            if (var2) {
               var1.setPosition(var3);
               return this.sampleNumberHolder.sampleNumber;
            }

            var3++;
         }

         var1.setPosition(var1.limit());
      }

      return -1L;
   }

   private void getFrameStartMarker(ExtractorInput var1) throws IOException {
      this.frameStartMarker = FlacMetadataReader.getFrameStartMarker(var1);
      ((ExtractorOutput)Util.castNonNull(this.extractorOutput)).seekMap(this.getSeekMap(var1.getPosition(), var1.getLength()));
      this.state = 5;
   }

   private SeekMap getSeekMap(long var1, long var3) {
      Assertions.checkNotNull(this.flacStreamMetadata);
      if (this.flacStreamMetadata.seekTable != null) {
         return new FlacSeekTableSeekMap(this.flacStreamMetadata, var1);
      } else if (var3 != -1L && this.flacStreamMetadata.totalSamples > 0L) {
         FlacBinarySearchSeeker var5 = new FlacBinarySearchSeeker(this.flacStreamMetadata, this.frameStartMarker, var1, var3);
         this.binarySearchSeeker = var5;
         return var5.getSeekMap();
      } else {
         return new SeekMap.Unseekable(this.flacStreamMetadata.getDurationUs());
      }
   }

   private void getStreamMarkerAndInfoBlockBytes(ExtractorInput var1) throws IOException {
      byte[] var2 = this.streamMarkerAndInfoBlock;
      var1.peekFully(var2, 0, var2.length);
      var1.resetPeekPosition();
      this.state = 2;
   }

   private void outputSampleMetadata() {
      long var1 = this.currentFrameFirstSampleNumber * 1000000L / (long)((FlacStreamMetadata)Util.castNonNull(this.flacStreamMetadata)).sampleRate;
      ((TrackOutput)Util.castNonNull(this.trackOutput)).sampleMetadata(var1, 1, this.currentFrameBytesWritten, 0, null);
   }

   private int readFrames(ExtractorInput var1, PositionHolder var2) throws IOException {
      Assertions.checkNotNull(this.trackOutput);
      Assertions.checkNotNull(this.flacStreamMetadata);
      FlacBinarySearchSeeker var9 = this.binarySearchSeeker;
      if (var9 != null && var9.isSeeking()) {
         return this.binarySearchSeeker.handlePendingSeek(var1, var2);
      } else if (this.currentFrameFirstSampleNumber == -1L) {
         this.currentFrameFirstSampleNumber = FlacFrameReader.getFirstSampleNumber(var1, this.flacStreamMetadata);
         return 0;
      } else {
         int var3 = this.buffer.limit();
         boolean var8;
         if (var3 < 32768) {
            int var4 = var1.read(this.buffer.getData(), var3, 32768 - var3);
            if (var4 == -1) {
               var8 = true;
            } else {
               var8 = false;
            }

            if (!var8) {
               this.buffer.setLimit(var3 + var4);
            } else if (this.buffer.bytesLeft() == 0) {
               this.outputSampleMetadata();
               return -1;
            }
         } else {
            var8 = false;
         }

         var3 = this.buffer.getPosition();
         int var5 = this.currentFrameBytesWritten;
         int var13 = this.minFrameSize;
         if (var5 < var13) {
            ParsableByteArray var10 = this.buffer;
            var10.skipBytes(Math.min(var13 - var5, var10.bytesLeft()));
         }

         long var6 = this.findFrame(this.buffer, var8);
         var13 = this.buffer.getPosition() - var3;
         this.buffer.setPosition(var3);
         this.trackOutput.sampleData(this.buffer, var13);
         this.currentFrameBytesWritten += var13;
         if (var6 != -1L) {
            this.outputSampleMetadata();
            this.currentFrameBytesWritten = 0;
            this.currentFrameFirstSampleNumber = var6;
         }

         if (this.buffer.bytesLeft() < 16) {
            var3 = this.buffer.bytesLeft();
            System.arraycopy(this.buffer.getData(), this.buffer.getPosition(), this.buffer.getData(), 0, var3);
            this.buffer.setPosition(0);
            this.buffer.setLimit(var3);
         }

         return 0;
      }
   }

   private void readId3Metadata(ExtractorInput var1) throws IOException {
      this.id3Metadata = FlacMetadataReader.readId3Metadata(var1, this.id3MetadataDisabled ^ true);
      this.state = 1;
   }

   private void readMetadataBlocks(ExtractorInput var1) throws IOException {
      FlacMetadataReader.FlacStreamMetadataHolder var3 = new FlacMetadataReader.FlacStreamMetadataHolder(this.flacStreamMetadata);

      for (boolean var2 = false; !var2; this.flacStreamMetadata = (FlacStreamMetadata)Util.castNonNull(var3.flacStreamMetadata)) {
         var2 = FlacMetadataReader.readMetadataBlock(var1, var3);
      }

      Assertions.checkNotNull(this.flacStreamMetadata);
      this.minFrameSize = Math.max(this.flacStreamMetadata.minFrameSize, 6);
      ((TrackOutput)Util.castNonNull(this.trackOutput)).format(this.flacStreamMetadata.getFormat(this.streamMarkerAndInfoBlock, this.id3Metadata));
      this.state = 4;
   }

   private void readStreamMarker(ExtractorInput var1) throws IOException {
      FlacMetadataReader.readStreamMarker(var1);
      this.state = 3;
   }

   @Override
   public void init(ExtractorOutput var1) {
      this.extractorOutput = var1;
      this.trackOutput = var1.track(0, 1);
      var1.endTracks();
   }

   @Override
   public int read(ExtractorInput var1, PositionHolder var2) throws IOException {
      int var3 = this.state;
      if (var3 != 0) {
         if (var3 != 1) {
            if (var3 != 2) {
               if (var3 != 3) {
                  if (var3 != 4) {
                     if (var3 == 5) {
                        return this.readFrames(var1, var2);
                     } else {
                        throw new IllegalStateException();
                     }
                  } else {
                     this.getFrameStartMarker(var1);
                     return 0;
                  }
               } else {
                  this.readMetadataBlocks(var1);
                  return 0;
               }
            } else {
               this.readStreamMarker(var1);
               return 0;
            }
         } else {
            this.getStreamMarkerAndInfoBlockBytes(var1);
            return 0;
         }
      } else {
         this.readId3Metadata(var1);
         return 0;
      }
   }

   @Override
   public void release() {
   }

   @Override
   public void seek(long var1, long var3) {
      long var5 = 0L;
      if (var1 == 0L) {
         this.state = 0;
      } else {
         FlacBinarySearchSeeker var7 = this.binarySearchSeeker;
         if (var7 != null) {
            var7.setSeekTargetUs(var3);
         }
      }

      if (var3 == 0L) {
         var1 = var5;
      } else {
         var1 = -1L;
      }

      this.currentFrameFirstSampleNumber = var1;
      this.currentFrameBytesWritten = 0;
      this.buffer.reset(0);
   }

   @Override
   public boolean sniff(ExtractorInput var1) throws IOException {
      FlacMetadataReader.peekId3Metadata(var1, false);
      return FlacMetadataReader.checkAndPeekStreamMarker(var1);
   }

   @Documented
   @Retention(RetentionPolicy.SOURCE)
   @Target({ElementType.TYPE_USE})
   public @interface Flags {
   }
}
