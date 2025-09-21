package com.google.android.exoplayer2.extractor.jpeg;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.extractor.Extractor;
import com.google.android.exoplayer2.extractor.ExtractorInput;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.PositionHolder;
import com.google.android.exoplayer2.extractor.SeekMap;
import com.google.android.exoplayer2.extractor.mp4.Mp4Extractor;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.mp4.MotionPhotoMetadata;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.ParsableByteArray;
import java.io.IOException;

public final class JpegExtractor implements Extractor {
   private static final long EXIF_HEADER = 1165519206L;
   private static final int EXIF_ID_CODE_LENGTH = 6;
   private static final String HEADER_XMP_APP1 = "http://ns.adobe.com/xap/1.0/";
   private static final int IMAGE_TRACK_ID = 1024;
   private static final int MARKER_APP0 = 65504;
   private static final int MARKER_APP1 = 65505;
   private static final int MARKER_SOI = 65496;
   private static final int MARKER_SOS = 65498;
   private static final int STATE_ENDED = 6;
   private static final int STATE_READING_MARKER = 0;
   private static final int STATE_READING_MOTION_PHOTO_VIDEO = 5;
   private static final int STATE_READING_SEGMENT = 2;
   private static final int STATE_READING_SEGMENT_LENGTH = 1;
   private static final int STATE_SNIFFING_MOTION_PHOTO_VIDEO = 4;
   private ExtractorOutput extractorOutput;
   private ExtractorInput lastExtractorInput;
   private int marker;
   private MotionPhotoMetadata motionPhotoMetadata;
   private Mp4Extractor mp4Extractor;
   private StartOffsetExtractorInput mp4ExtractorStartOffsetExtractorInput;
   private long mp4StartPosition;
   private final ParsableByteArray scratch = new ParsableByteArray(6);
   private int segmentLength;
   private int state;

   public JpegExtractor() {
      this.mp4StartPosition = -1L;
   }

   private void advancePeekPositionToNextSegment(ExtractorInput var1) throws IOException {
      this.scratch.reset(2);
      var1.peekFully(this.scratch.getData(), 0, 2);
      var1.advancePeekPosition(this.scratch.readUnsignedShort() - 2);
   }

   private void endReadingWithImageTrack() {
      this.outputImageTrack();
      ((ExtractorOutput)Assertions.checkNotNull(this.extractorOutput)).endTracks();
      this.extractorOutput.seekMap(new SeekMap.Unseekable(-9223372036854775807L));
      this.state = 6;
   }

   private static MotionPhotoMetadata getMotionPhotoMetadata(String var0, long var1) throws IOException {
      if (var1 == -1L) {
         return null;
      } else {
         MotionPhotoDescription var3 = XmpMotionPhotoDescriptionParser.parse(var0);
         return var3 == null ? null : var3.getMotionPhotoMetadata(var1);
      }
   }

   private void outputImageTrack(Metadata.Entry... var1) {
      ((ExtractorOutput)Assertions.checkNotNull(this.extractorOutput))
         .track(1024, 4)
         .format(new Format.Builder().setContainerMimeType("image/jpeg").setMetadata(new Metadata(var1)).build());
   }

   private int peekMarker(ExtractorInput var1) throws IOException {
      this.scratch.reset(2);
      var1.peekFully(this.scratch.getData(), 0, 2);
      return this.scratch.readUnsignedShort();
   }

   private void readMarker(ExtractorInput var1) throws IOException {
      this.scratch.reset(2);
      var1.readFully(this.scratch.getData(), 0, 2);
      int var2 = this.scratch.readUnsignedShort();
      this.marker = var2;
      if (var2 == 65498) {
         if (this.mp4StartPosition != -1L) {
            this.state = 4;
         } else {
            this.endReadingWithImageTrack();
         }
      } else if ((var2 < 65488 || var2 > 65497) && var2 != 65281) {
         this.state = 1;
      }
   }

   private void readSegment(ExtractorInput var1) throws IOException {
      if (this.marker == 65505) {
         ParsableByteArray var2 = new ParsableByteArray(this.segmentLength);
         var1.readFully(var2.getData(), 0, this.segmentLength);
         if (this.motionPhotoMetadata == null && "http://ns.adobe.com/xap/1.0/".equals(var2.readNullTerminatedString())) {
            String var4 = var2.readNullTerminatedString();
            if (var4 != null) {
               MotionPhotoMetadata var3 = getMotionPhotoMetadata(var4, var1.getLength());
               this.motionPhotoMetadata = var3;
               if (var3 != null) {
                  this.mp4StartPosition = var3.videoStartPosition;
               }
            }
         }
      } else {
         var1.skipFully(this.segmentLength);
      }

      this.state = 0;
   }

   private void readSegmentLength(ExtractorInput var1) throws IOException {
      this.scratch.reset(2);
      var1.readFully(this.scratch.getData(), 0, 2);
      this.segmentLength = this.scratch.readUnsignedShort() - 2;
      this.state = 2;
   }

   private void sniffMotionPhotoVideo(ExtractorInput var1) throws IOException {
      if (!var1.peekFully(this.scratch.getData(), 0, 1, true)) {
         this.endReadingWithImageTrack();
      } else {
         var1.resetPeekPosition();
         if (this.mp4Extractor == null) {
            this.mp4Extractor = new Mp4Extractor();
         }

         StartOffsetExtractorInput var2 = new StartOffsetExtractorInput(var1, this.mp4StartPosition);
         this.mp4ExtractorStartOffsetExtractorInput = var2;
         if (this.mp4Extractor.sniff(var2)) {
            this.mp4Extractor.init(new StartOffsetExtractorOutput(this.mp4StartPosition, (ExtractorOutput)Assertions.checkNotNull(this.extractorOutput)));
            this.startReadingMotionPhoto();
         } else {
            this.endReadingWithImageTrack();
         }
      }
   }

   private void startReadingMotionPhoto() {
      this.outputImageTrack((Metadata.Entry)Assertions.checkNotNull(this.motionPhotoMetadata));
      this.state = 5;
   }

   @Override
   public void init(ExtractorOutput var1) {
      this.extractorOutput = var1;
   }

   @Override
   public int read(ExtractorInput var1, PositionHolder var2) throws IOException {
      int var3 = this.state;
      if (var3 == 0) {
         this.readMarker(var1);
         return 0;
      } else if (var3 != 1) {
         if (var3 == 2) {
            this.readSegment(var1);
            return 0;
         } else if (var3 != 4) {
            if (var3 != 5) {
               if (var3 == 6) {
                  return -1;
               } else {
                  throw new IllegalStateException();
               }
            } else {
               if (this.mp4ExtractorStartOffsetExtractorInput == null || var1 != this.lastExtractorInput) {
                  this.lastExtractorInput = var1;
                  this.mp4ExtractorStartOffsetExtractorInput = new StartOffsetExtractorInput(var1, this.mp4StartPosition);
               }

               var3 = ((Mp4Extractor)Assertions.checkNotNull(this.mp4Extractor)).read(this.mp4ExtractorStartOffsetExtractorInput, var2);
               if (var3 == 1) {
                  var2.position = var2.position + this.mp4StartPosition;
               }

               return var3;
            }
         } else {
            long var6 = var1.getPosition();
            long var4 = this.mp4StartPosition;
            if (var6 != var4) {
               var2.position = var4;
               return 1;
            } else {
               this.sniffMotionPhotoVideo(var1);
               return 0;
            }
         }
      } else {
         this.readSegmentLength(var1);
         return 0;
      }
   }

   @Override
   public void release() {
      Mp4Extractor var1 = this.mp4Extractor;
      if (var1 != null) {
         var1.release();
      }
   }

   @Override
   public void seek(long var1, long var3) {
      if (var1 == 0L) {
         this.state = 0;
         this.mp4Extractor = null;
      } else if (this.state == 5) {
         ((Mp4Extractor)Assertions.checkNotNull(this.mp4Extractor)).seek(var1, var3);
      }
   }

   @Override
   public boolean sniff(ExtractorInput var1) throws IOException {
      int var2 = this.peekMarker(var1);
      boolean var4 = false;
      if (var2 != 65496) {
         return false;
      } else {
         var2 = this.peekMarker(var1);
         this.marker = var2;
         if (var2 == 65504) {
            this.advancePeekPositionToNextSegment(var1);
            this.marker = this.peekMarker(var1);
         }

         if (this.marker != 65505) {
            return false;
         } else {
            var1.advancePeekPosition(2);
            this.scratch.reset(6);
            var1.peekFully(this.scratch.getData(), 0, 6);
            boolean var3 = var4;
            if (this.scratch.readUnsignedInt() == 1165519206L) {
               var3 = var4;
               if (this.scratch.readUnsignedShort() == 0) {
                  var3 = true;
               }
            }

            return var3;
         }
      }
   }
}
