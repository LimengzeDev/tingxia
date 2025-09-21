package com.google.android.exoplayer2.extractor.mp3;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.audio.MpegAudioUtil;
import com.google.android.exoplayer2.extractor.DummyTrackOutput;
import com.google.android.exoplayer2.extractor.Extractor;
import com.google.android.exoplayer2.extractor.ExtractorInput;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.ExtractorsFactory;
import com.google.android.exoplayer2.extractor.GaplessInfoHolder;
import com.google.android.exoplayer2.extractor.Id3Peeker;
import com.google.android.exoplayer2.extractor.PositionHolder;
import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.id3.Id3Decoder;
import com.google.android.exoplayer2.metadata.id3.MlltFrame;
import com.google.android.exoplayer2.metadata.id3.TextInformationFrame;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.Util;
import java.io.EOFException;
import java.io.IOException;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;

public final class Mp3Extractor implements Extractor {
   public static final ExtractorsFactory FACTORY = Mp3Extractor$$ExternalSyntheticLambda0.INSTANCE;
   public static final int FLAG_DISABLE_ID3_METADATA = 8;
   public static final int FLAG_ENABLE_CONSTANT_BITRATE_SEEKING = 1;
   public static final int FLAG_ENABLE_CONSTANT_BITRATE_SEEKING_ALWAYS = 2;
   public static final int FLAG_ENABLE_INDEX_SEEKING = 4;
   private static final int MAX_SNIFF_BYTES = 32768;
   private static final int MAX_SYNC_BYTES = 131072;
   private static final int MPEG_AUDIO_HEADER_MASK = -128000;
   private static final Id3Decoder.FramePredicate REQUIRED_ID3_FRAME_PREDICATE = Mp3Extractor$$ExternalSyntheticLambda1.INSTANCE;
   private static final int SCRATCH_LENGTH = 10;
   private static final int SEEK_HEADER_INFO = 1231971951;
   private static final int SEEK_HEADER_UNSET = 0;
   private static final int SEEK_HEADER_VBRI = 1447187017;
   private static final int SEEK_HEADER_XING = 1483304551;
   private long basisTimeUs;
   private TrackOutput currentTrackOutput;
   private boolean disableSeeking;
   private ExtractorOutput extractorOutput;
   private long firstSamplePosition;
   private final int flags;
   private final long forcedFirstSampleTimestampUs;
   private final GaplessInfoHolder gaplessInfoHolder;
   private final Id3Peeker id3Peeker;
   private boolean isSeekInProgress;
   private Metadata metadata;
   private TrackOutput realTrackOutput;
   private int sampleBytesRemaining;
   private long samplesRead;
   private final ParsableByteArray scratch;
   private long seekTimeUs;
   private Seeker seeker;
   private final TrackOutput skippingTrackOutput;
   private final MpegAudioUtil.Header synchronizedHeader;
   private int synchronizedHeaderData;

   public Mp3Extractor() {
      this(0);
   }

   public Mp3Extractor(int var1) {
      this(var1, -9223372036854775807L);
   }

   public Mp3Extractor(int var1, long var2) {
      int var4 = var1;
      if ((var1 & 2) != 0) {
         var4 = var1 | 1;
      }

      this.flags = var4;
      this.forcedFirstSampleTimestampUs = var2;
      this.scratch = new ParsableByteArray(10);
      this.synchronizedHeader = new MpegAudioUtil.Header();
      this.gaplessInfoHolder = new GaplessInfoHolder();
      this.basisTimeUs = -9223372036854775807L;
      this.id3Peeker = new Id3Peeker();
      DummyTrackOutput var5 = new DummyTrackOutput();
      this.skippingTrackOutput = var5;
      this.currentTrackOutput = var5;
   }

   @EnsuresNonNull({"extractorOutput", "realTrackOutput"})
   private void assertInitialized() {
      Assertions.checkStateNotNull(this.realTrackOutput);
      Util.castNonNull(this.extractorOutput);
   }

   private Seeker computeSeeker(ExtractorInput var1) throws IOException {
      Seeker var8 = this.maybeReadSeekFrame(var1);
      Object var7 = maybeHandleSeekMetadata(this.metadata, var1.getPosition());
      if (this.disableSeeking) {
         return new Seeker.UnseekableSeeker();
      } else {
         if ((this.flags & 4) != 0) {
            long var2;
            long var4;
            if (var7 != null) {
               var2 = ((Seeker)var7).getDurationUs();
               var4 = ((Seeker)var7).getDataEndPosition();
            } else if (var8 != null) {
               var2 = var8.getDurationUs();
               var4 = var8.getDataEndPosition();
            } else {
               var2 = getId3TlenUs(this.metadata);
               var4 = -1L;
            }

            var7 = new IndexSeeker(var2, var1.getPosition(), var4);
         } else if (var7 == null) {
            if (var8 != null) {
               var7 = var8;
            } else {
               var7 = null;
            }
         }

         boolean var6 = true;
         if (var7 != null) {
            if (((Seeker)var7).isSeekable()) {
               return (Seeker)var7;
            }

            if ((this.flags & 1) == 0) {
               return (Seeker)var7;
            }
         }

         if ((this.flags & 2) == 0) {
            var6 = false;
         }

         return this.getConstantBitrateSeeker(var1, var6);
      }
   }

   private long computeTimeUs(long var1) {
      return this.basisTimeUs + var1 * 1000000L / (long)this.synchronizedHeader.sampleRate;
   }

   private Seeker getConstantBitrateSeeker(ExtractorInput var1, boolean var2) throws IOException {
      var1.peekFully(this.scratch.getData(), 0, 4);
      this.scratch.setPosition(0);
      this.synchronizedHeader.setForHeaderData(this.scratch.readInt());
      return new ConstantBitrateSeeker(var1.getLength(), var1.getPosition(), this.synchronizedHeader, var2);
   }

   private static long getId3TlenUs(Metadata var0) {
      if (var0 != null) {
         int var2 = var0.length();

         for (int var1 = 0; var1 < var2; var1++) {
            Metadata.Entry var3 = var0.get(var1);
            if (var3 instanceof TextInformationFrame) {
               TextInformationFrame var4 = (TextInformationFrame)var3;
               if (var4.id.equals("TLEN")) {
                  return Util.msToUs(Long.parseLong(var4.value));
               }
            }
         }
      }

      return -9223372036854775807L;
   }

   private static int getSeekFrameHeader(ParsableByteArray var0, int var1) {
      if (var0.limit() >= var1 + 4) {
         var0.setPosition(var1);
         var1 = var0.readInt();
         if (var1 == 1483304551 || var1 == 1231971951) {
            return var1;
         }
      }

      if (var0.limit() >= 40) {
         var0.setPosition(36);
         if (var0.readInt() == 1447187017) {
            return 1447187017;
         }
      }

      return 0;
   }

   private static boolean headersMatch(int var0, long var1) {
      boolean var3;
      if ((long)(var0 & -128000) == (var1 & -128000L)) {
         var3 = true;
      } else {
         var3 = false;
      }

      return var3;
   }

   private static MlltSeeker maybeHandleSeekMetadata(Metadata var0, long var1) {
      if (var0 != null) {
         int var4 = var0.length();

         for (int var3 = 0; var3 < var4; var3++) {
            Metadata.Entry var5 = var0.get(var3);
            if (var5 instanceof MlltFrame) {
               return MlltSeeker.create(var1, (MlltFrame)var5, getId3TlenUs(var0));
            }
         }
      }

      return null;
   }

   private Seeker maybeReadSeekFrame(ExtractorInput var1) throws IOException {
      byte var2;
      ParsableByteArray var4;
      label40: {
         var4 = new ParsableByteArray(this.synchronizedHeader.frameSize);
         var1.peekFully(var4.getData(), 0, this.synchronizedHeader.frameSize);
         if ((this.synchronizedHeader.version & 1) != 0) {
            if (this.synchronizedHeader.channels != 1) {
               var2 = 36;
               break label40;
            }
         } else if (this.synchronizedHeader.channels == 1) {
            var2 = 13;
            break label40;
         }

         var2 = 21;
      }

      int var3 = getSeekFrameHeader(var4, var2);
      Object var6;
      if (var3 == 1483304551 || var3 == 1231971951) {
         XingSeeker var5 = XingSeeker.create(var1.getLength(), var1.getPosition(), this.synchronizedHeader, var4);
         if (var5 != null && !this.gaplessInfoHolder.hasGaplessInfo()) {
            var1.resetPeekPosition();
            var1.advancePeekPosition(var2 + 141);
            var1.peekFully(this.scratch.getData(), 0, 3);
            this.scratch.setPosition(0);
            this.gaplessInfoHolder.setFromXingHeaderValue(this.scratch.readUnsignedInt24());
         }

         var1.skipFully(this.synchronizedHeader.frameSize);
         var6 = var5;
         if (var5 != null) {
            var6 = var5;
            if (!var5.isSeekable()) {
               var6 = var5;
               if (var3 == 1231971951) {
                  return this.getConstantBitrateSeeker(var1, false);
               }
            }
         }
      } else if (var3 == 1447187017) {
         var6 = VbriSeeker.create(var1.getLength(), var1.getPosition(), this.synchronizedHeader, var4);
         var1.skipFully(this.synchronizedHeader.frameSize);
      } else {
         var6 = null;
         var1.resetPeekPosition();
      }

      return (Seeker)var6;
   }

   private boolean peekEndOfStreamOrHeader(ExtractorInput var1) throws IOException {
      Seeker var5 = this.seeker;
      if (var5 != null) {
         long var2 = var5.getDataEndPosition();
         if (var2 != -1L && var1.getPeekPosition() > var2 - 4L) {
            return true;
         }
      }

      boolean var4;
      try {
         var4 = var1.peekFully(this.scratch.getData(), 0, 4, true);
      } catch (EOFException var6) {
         return true;
      }

      return var4 ^ true;
   }

   @RequiresNonNull({"extractorOutput", "realTrackOutput"})
   private int readInternal(ExtractorInput var1) throws IOException {
      if (this.synchronizedHeaderData == 0) {
         try {
            this.synchronize(var1, false);
         } catch (EOFException var9) {
            return -1;
         }
      }

      if (this.seeker == null) {
         Seeker var6 = this.computeSeeker(var1);
         this.seeker = var6;
         this.extractorOutput.seekMap(var6);
         TrackOutput var7 = this.currentTrackOutput;
         Format.Builder var8 = new Format.Builder()
            .setSampleMimeType(this.synchronizedHeader.mimeType)
            .setMaxInputSize(4096)
            .setChannelCount(this.synchronizedHeader.channels)
            .setSampleRate(this.synchronizedHeader.sampleRate)
            .setEncoderDelay(this.gaplessInfoHolder.encoderDelay)
            .setEncoderPadding(this.gaplessInfoHolder.encoderPadding);
         Metadata var10;
         if ((this.flags & 8) != 0) {
            var10 = null;
         } else {
            var10 = this.metadata;
         }

         var7.format(var8.setMetadata(var10).build());
         this.firstSamplePosition = var1.getPosition();
      } else if (this.firstSamplePosition != 0L) {
         long var4 = var1.getPosition();
         long var2 = this.firstSamplePosition;
         if (var4 < var2) {
            var1.skipFully((int)(var2 - var4));
         }
      }

      return this.readSample(var1);
   }

   @RequiresNonNull({"realTrackOutput", "seeker"})
   private int readSample(ExtractorInput var1) throws IOException {
      if (this.sampleBytesRemaining == 0) {
         var1.resetPeekPosition();
         if (this.peekEndOfStreamOrHeader(var1)) {
            return -1;
         }

         this.scratch.setPosition(0);
         int var2 = this.scratch.readInt();
         if (!headersMatch(var2, (long)this.synchronizedHeaderData) || MpegAudioUtil.getFrameSize(var2) == -1) {
            var1.skipFully(1);
            this.synchronizedHeaderData = 0;
            return 0;
         }

         this.synchronizedHeader.setForHeaderData(var2);
         if (this.basisTimeUs == -9223372036854775807L) {
            this.basisTimeUs = this.seeker.getTimeUs(var1.getPosition());
            if (this.forcedFirstSampleTimestampUs != -9223372036854775807L) {
               long var3 = this.seeker.getTimeUs(0L);
               this.basisTimeUs = this.basisTimeUs + (this.forcedFirstSampleTimestampUs - var3);
            }
         }

         this.sampleBytesRemaining = this.synchronizedHeader.frameSize;
         Seeker var5 = this.seeker;
         if (var5 instanceof IndexSeeker) {
            IndexSeeker var8 = (IndexSeeker)var5;
            var8.maybeAddSeekPoint(
               this.computeTimeUs(this.samplesRead + (long)this.synchronizedHeader.samplesPerFrame),
               var1.getPosition() + (long)this.synchronizedHeader.frameSize
            );
            if (this.isSeekInProgress && var8.isTimeUsInIndex(this.seekTimeUs)) {
               this.isSeekInProgress = false;
               this.currentTrackOutput = this.realTrackOutput;
            }
         }
      }

      int var6 = this.currentTrackOutput.sampleData(var1, this.sampleBytesRemaining, true);
      if (var6 == -1) {
         return -1;
      } else {
         var6 = this.sampleBytesRemaining - var6;
         this.sampleBytesRemaining = var6;
         if (var6 > 0) {
            return 0;
         } else {
            this.currentTrackOutput.sampleMetadata(this.computeTimeUs(this.samplesRead), 1, this.synchronizedHeader.frameSize, 0, null);
            this.samplesRead = this.samplesRead + (long)this.synchronizedHeader.samplesPerFrame;
            this.sampleBytesRemaining = 0;
            return 0;
         }
      }
   }

   private boolean synchronize(ExtractorInput var1, boolean var2) throws IOException {
      int var5;
      if (var2) {
         var5 = 32768;
      } else {
         var5 = 131072;
      }

      var1.resetPeekPosition();
      int var6;
      if (var1.getPosition() == 0L) {
         boolean var3;
         if ((this.flags & 8) == 0) {
            var3 = true;
         } else {
            var3 = false;
         }

         Id3Decoder.FramePredicate var11;
         if (var3) {
            var11 = null;
         } else {
            var11 = REQUIRED_ID3_FRAME_PREDICATE;
         }

         Metadata var15 = this.id3Peeker.peekId3Data(var1, var11);
         this.metadata = var15;
         if (var15 != null) {
            this.gaplessInfoHolder.setFromMetadata(var15);
         }

         var6 = (int)var1.getPeekPosition();
         if (!var2) {
            var1.skipFully(var6);
         }
      } else {
         var6 = 0;
      }

      int var12 = 0;
      int var4 = 0;
      int var7 = 0;

      while (true) {
         if (this.peekEndOfStreamOrHeader(var1)) {
            if (var4 <= 0) {
               throw new EOFException();
            }
            break;
         }

         this.scratch.setPosition(0);
         int var9 = this.scratch.readInt();
         if (var12 == 0 || headersMatch(var9, (long)var12)) {
            int var10 = MpegAudioUtil.getFrameSize(var9);
            if (var10 != -1) {
               int var8 = var4 + 1;
               if (var8 == 1) {
                  this.synchronizedHeader.setForHeaderData(var9);
                  var4 = var9;
               } else {
                  var4 = var12;
                  if (var8 == 4) {
                     break;
                  }
               }

               var1.advancePeekPosition(var10 - 4);
               var12 = var4;
               var4 = var8;
               continue;
            }
         }

         var12 = var7 + 1;
         if (var7 == var5) {
            if (var2) {
               return false;
            }

            throw ParserException.createForMalformedContainer("Searched too many bytes.", null);
         }

         if (var2) {
            var1.resetPeekPosition();
            var1.advancePeekPosition(var6 + var12);
         } else {
            var1.skipFully(1);
         }

         var7 = var12;
         var12 = 0;
         var4 = 0;
      }

      if (var2) {
         var1.skipFully(var6 + var7);
      } else {
         var1.resetPeekPosition();
      }

      this.synchronizedHeaderData = var12;
      return true;
   }

   public void disableSeeking() {
      this.disableSeeking = true;
   }

   @Override
   public void init(ExtractorOutput var1) {
      this.extractorOutput = var1;
      TrackOutput var2 = var1.track(0, 1);
      this.realTrackOutput = var2;
      this.currentTrackOutput = var2;
      this.extractorOutput.endTracks();
   }

   @Override
   public int read(ExtractorInput var1, PositionHolder var2) throws IOException {
      this.assertInitialized();
      int var3 = this.readInternal(var1);
      if (var3 == -1 && this.seeker instanceof IndexSeeker) {
         long var4 = this.computeTimeUs(this.samplesRead);
         if (this.seeker.getDurationUs() != var4) {
            ((IndexSeeker)this.seeker).setDurationUs(var4);
            this.extractorOutput.seekMap(this.seeker);
         }
      }

      return var3;
   }

   @Override
   public void release() {
   }

   @Override
   public void seek(long var1, long var3) {
      this.synchronizedHeaderData = 0;
      this.basisTimeUs = -9223372036854775807L;
      this.samplesRead = 0L;
      this.sampleBytesRemaining = 0;
      this.seekTimeUs = var3;
      Seeker var5 = this.seeker;
      if (var5 instanceof IndexSeeker && !((IndexSeeker)var5).isTimeUsInIndex(var3)) {
         this.isSeekInProgress = true;
         this.currentTrackOutput = this.skippingTrackOutput;
      }
   }

   @Override
   public boolean sniff(ExtractorInput var1) throws IOException {
      return this.synchronize(var1, true);
   }

   @Documented
   @Retention(RetentionPolicy.SOURCE)
   @Target({ElementType.TYPE_USE})
   public @interface Flags {
   }
}
