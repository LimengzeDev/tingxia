package com.google.android.exoplayer2.extractor.mp4;

import android.util.Pair;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.audio.Ac4Util;
import com.google.android.exoplayer2.extractor.Extractor;
import com.google.android.exoplayer2.extractor.ExtractorInput;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.ExtractorsFactory;
import com.google.android.exoplayer2.extractor.GaplessInfoHolder;
import com.google.android.exoplayer2.extractor.PositionHolder;
import com.google.android.exoplayer2.extractor.SeekMap;
import com.google.android.exoplayer2.extractor.SeekPoint;
import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.extractor.TrueHdSampleRechunker;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.mp4.MotionPhotoMetadata;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.NalUnitUtil;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.Util;
import java.io.IOException;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;

public final class Mp4Extractor implements Extractor, SeekMap {
   public static final ExtractorsFactory FACTORY = Mp4Extractor$$ExternalSyntheticLambda0.INSTANCE;
   private static final int FILE_TYPE_HEIC = 2;
   private static final int FILE_TYPE_MP4 = 0;
   private static final int FILE_TYPE_QUICKTIME = 1;
   public static final int FLAG_READ_MOTION_PHOTO_METADATA = 2;
   public static final int FLAG_READ_SEF_DATA = 4;
   public static final int FLAG_WORKAROUND_IGNORE_EDIT_LISTS = 1;
   private static final long MAXIMUM_READ_AHEAD_BYTES_STREAM = 10485760L;
   private static final long RELOAD_MINIMUM_SEEK_DISTANCE = 262144L;
   private static final int STATE_READING_ATOM_HEADER = 0;
   private static final int STATE_READING_ATOM_PAYLOAD = 1;
   private static final int STATE_READING_SAMPLE = 2;
   private static final int STATE_READING_SEF = 3;
   private long[][] accumulatedSampleSizes;
   private ParsableByteArray atomData;
   private final ParsableByteArray atomHeader;
   private int atomHeaderBytesRead;
   private long atomSize;
   private int atomType;
   private final ArrayDeque<Atom.ContainerAtom> containerAtoms;
   private long durationUs;
   private ExtractorOutput extractorOutput;
   private int fileType;
   private int firstVideoTrackIndex;
   private final int flags;
   private MotionPhotoMetadata motionPhotoMetadata;
   private final ParsableByteArray nalLength;
   private final ParsableByteArray nalStartCode;
   private int parserState;
   private int sampleBytesRead;
   private int sampleBytesWritten;
   private int sampleCurrentNalBytesRemaining;
   private int sampleTrackIndex;
   private final ParsableByteArray scratch;
   private final SefReader sefReader;
   private final List<Metadata.Entry> slowMotionMetadataEntries;
   private Mp4Extractor.Mp4Track[] tracks;

   public Mp4Extractor() {
      this(0);
   }

   public Mp4Extractor(int var1) {
      this.flags = var1;
      byte var2;
      if ((var1 & 4) != 0) {
         var2 = 3;
      } else {
         var2 = 0;
      }

      this.parserState = var2;
      this.sefReader = new SefReader();
      this.slowMotionMetadataEntries = new ArrayList<>();
      this.atomHeader = new ParsableByteArray(16);
      this.containerAtoms = new ArrayDeque<>();
      this.nalStartCode = new ParsableByteArray(NalUnitUtil.NAL_START_CODE);
      this.nalLength = new ParsableByteArray(4);
      this.scratch = new ParsableByteArray();
      this.sampleTrackIndex = -1;
   }

   private static int brandToFileType(int var0) {
      if (var0 != 1751476579) {
         return var0 != 1903435808 ? 0 : 1;
      } else {
         return 2;
      }
   }

   private static long[][] calculateAccumulatedSampleSizes(Mp4Extractor.Mp4Track[] var0) {
      long[][] var11 = new long[var0.length][];
      int[] var13 = new int[var0.length];
      long[] var14 = new long[var0.length];
      boolean[] var12 = new boolean[var0.length];

      for (int var1 = 0; var1 < var0.length; var1++) {
         var11[var1] = new long[var0[var1].sampleTable.sampleCount];
         var14[var1] = var0[var1].sampleTable.timestampsUs[0];
      }

      long var5 = 0L;
      int var2 = 0;

      while (var2 < var0.length) {
         long var7 = Long.MAX_VALUE;
         int var3 = -1;
         int var15 = 0;

         while (var15 < var0.length) {
            long var9 = var7;
            int var4 = var3;
            if (!var12[var15]) {
               var9 = var7;
               var4 = var3;
               if (var14[var15] <= var7) {
                  var9 = var14[var15];
                  var4 = var15;
               }
            }

            var15++;
            var7 = var9;
            var3 = var4;
         }

         var15 = var13[var3];
         var11[var3][var15] = var5;
         var5 += (long)var0[var3].sampleTable.sizes[var15];
         var13[var3] = ++var15;
         if (var15 < var11[var3].length) {
            var14[var3] = var0[var3].sampleTable.timestampsUs[var15];
         } else {
            var12[var3] = true;
            var2++;
         }
      }

      return var11;
   }

   private void enterReadingAtomHeaderState() {
      this.parserState = 0;
      this.atomHeaderBytesRead = 0;
   }

   private static int getSynchronizationSampleIndex(TrackSampleTable var0, long var1) {
      int var4 = var0.getIndexOfEarlierOrEqualSynchronizationSample(var1);
      int var3 = var4;
      if (var4 == -1) {
         var3 = var0.getIndexOfLaterOrEqualSynchronizationSample(var1);
      }

      return var3;
   }

   private int getTrackIndexOfNextReadSample(long var1) {
      int var7 = -1;
      int var4 = -1;
      int var3 = 0;
      long var21 = Long.MAX_VALUE;
      boolean var10 = true;
      long var17 = Long.MAX_VALUE;
      boolean var6 = true;
      long var11 = Long.MAX_VALUE;

      while (var3 < ((Mp4Extractor.Mp4Track[])Util.castNonNull(this.tracks)).length) {
         Mp4Extractor.Mp4Track var25 = this.tracks[var3];
         int var5 = var25.sampleIndex;
         long var23;
         if (var5 == var25.sampleTable.sampleCount) {
            var23 = var21;
         } else {
            long var13 = var25.sampleTable.offsets[var5];
            long var19 = ((long[][])Util.castNonNull(this.accumulatedSampleSizes))[var3][var5];
            var23 = var13 - var1;
            boolean var26;
            if (var23 >= 0L && var23 < 262144L) {
               var26 = false;
            } else {
               var26 = true;
            }

            boolean var8;
            int var9;
            long var15;
            label61: {
               if (var26 || !var6) {
                  var9 = var4;
                  var15 = var17;
                  var8 = var6;
                  var13 = var11;
                  if (var26 != var6) {
                     break label61;
                  }

                  var9 = var4;
                  var15 = var17;
                  var8 = var6;
                  var13 = var11;
                  if (var23 >= var11) {
                     break label61;
                  }
               }

               var8 = var26;
               var13 = var23;
               var9 = var3;
               var15 = var19;
            }

            var4 = var9;
            var23 = var21;
            var17 = var15;
            var6 = var8;
            var11 = var13;
            if (var19 < var21) {
               var7 = var3;
               var11 = var13;
               var6 = var8;
               var17 = var15;
               var10 = var26;
               var23 = var19;
               var4 = var9;
            }
         }

         var3++;
         var21 = var23;
      }

      if (var21 == Long.MAX_VALUE || !var10 || var17 < var21 + 10485760L) {
         var7 = var4;
      }

      return var7;
   }

   private static long maybeAdjustSeekOffset(TrackSampleTable var0, long var1, long var3) {
      int var5 = getSynchronizationSampleIndex(var0, var1);
      return var5 == -1 ? var3 : Math.min(var0.offsets[var5], var3);
   }

   private void maybeSkipRemainingMetaAtomHeaderBytes(ExtractorInput var1) throws IOException {
      this.scratch.reset(8);
      var1.peekFully(this.scratch.getData(), 0, 8);
      AtomParsers.maybeSkipRemainingMetaAtomHeaderBytes(this.scratch);
      var1.skipFully(this.scratch.getPosition());
      var1.resetPeekPosition();
   }

   private void processAtomEnded(long var1) throws ParserException {
      while (!this.containerAtoms.isEmpty() && this.containerAtoms.peek().endPosition == var1) {
         Atom.ContainerAtom var3 = this.containerAtoms.pop();
         if (var3.type == 1836019574) {
            this.processMoovAtom(var3);
            this.containerAtoms.clear();
            this.parserState = 2;
         } else if (!this.containerAtoms.isEmpty()) {
            this.containerAtoms.peek().add(var3);
         }
      }

      if (this.parserState != 2) {
         this.enterReadingAtomHeaderState();
      }
   }

   private void processEndOfStreamReadingAtomHeader() {
      if (this.fileType == 2 && (this.flags & 2) != 0) {
         ExtractorOutput var2 = (ExtractorOutput)Assertions.checkNotNull(this.extractorOutput);
         TrackOutput var3 = var2.track(0, 4);
         Metadata var1;
         if (this.motionPhotoMetadata == null) {
            var1 = null;
         } else {
            var1 = new Metadata(this.motionPhotoMetadata);
         }

         var3.format(new Format.Builder().setMetadata(var1).build());
         var2.endTracks();
         var2.seekMap(new SeekMap.Unseekable(-9223372036854775807L));
      }
   }

   private static int processFtypAtom(ParsableByteArray var0) {
      var0.setPosition(8);
      int var1 = brandToFileType(var0.readInt());
      if (var1 != 0) {
         return var1;
      } else {
         var0.skipBytes(4);

         while (var0.bytesLeft() > 0) {
            var1 = brandToFileType(var0.readInt());
            if (var1 != 0) {
               return var1;
            }
         }

         return 0;
      }
   }

   private void processMoovAtom(Atom.ContainerAtom var1) throws ParserException {
      ArrayList var15 = new ArrayList();
      boolean var6;
      if (this.fileType == 1) {
         var6 = true;
      } else {
         var6 = false;
      }

      GaplessInfoHolder var17 = new GaplessInfoHolder();
      Atom.LeafAtom var12 = var1.getLeafAtomOfType(1969517665);
      Metadata var25;
      Metadata var26;
      if (var12 != null) {
         Pair var13 = AtomParsers.parseUdta(var12);
         var25 = (Metadata)var13.first;
         var26 = (Metadata)var13.second;
         if (var25 != null) {
            var17.setFromMetadata(var25);
         }
      } else {
         var26 = null;
         var25 = null;
      }

      Atom.ContainerAtom var14 = var1.getContainerAtomOfType(1835365473);
      Metadata var27;
      if (var14 != null) {
         var27 = AtomParsers.parseMdtaFromMeta(var14);
      } else {
         var27 = null;
      }

      boolean var7;
      if ((this.flags & 1) != 0) {
         var7 = true;
      } else {
         var7 = false;
      }

      List var22 = AtomParsers.parseTraks(var1, var17, -9223372036854775807L, null, var7, var6, Mp4Extractor$$ExternalSyntheticLambda1.INSTANCE);
      ExtractorOutput var18 = (ExtractorOutput)Assertions.checkNotNull(this.extractorOutput);
      int var4 = var22.size();
      int var3 = 0;
      int var2 = -1;

      long var8;
      for (var8 = -9223372036854775807L; var3 < var4; var3++) {
         TrackSampleTable var16 = (TrackSampleTable)var22.get(var3);
         if (var16.sampleCount != 0) {
            Track var21 = var16.track;
            long var10;
            if (var21.durationUs != -9223372036854775807L) {
               var10 = var21.durationUs;
            } else {
               var10 = var16.durationUs;
            }

            var8 = Math.max(var8, var10);
            Mp4Extractor.Mp4Track var20 = new Mp4Extractor.Mp4Track(var21, var16, var18.track(var3, var21.type));
            int var5;
            if ("audio/true-hd".equals(var21.format.sampleMimeType)) {
               var5 = var16.maximumSize * 16;
            } else {
               var5 = var16.maximumSize + 30;
            }

            Format.Builder var19 = var21.format.buildUpon();
            var19.setMaxInputSize(var5);
            if (var21.type == 2 && var10 > 0L && var16.sampleCount > 1) {
               var19.setFrameRate((float)var16.sampleCount / ((float)var10 / 1000000.0F));
            }

            MetadataUtil.setFormatGaplessInfo(var21.type, var17, var19);
            var5 = var21.type;
            Metadata var28;
            if (this.slowMotionMetadataEntries.isEmpty()) {
               var28 = null;
            } else {
               var28 = new Metadata(this.slowMotionMetadataEntries);
            }

            MetadataUtil.setFormatMetadata(var5, var25, var27, var19, var26, var28);
            var20.trackOutput.format(var19.build());
            if (var21.type == 2 && var2 == -1) {
               var2 = var15.size();
            }

            var15.add(var20);
         }
      }

      this.firstVideoTrackIndex = var2;
      this.durationUs = var8;
      Mp4Extractor.Mp4Track[] var23 = var15.toArray(new Mp4Extractor.Mp4Track[0]);
      this.tracks = var23;
      this.accumulatedSampleSizes = calculateAccumulatedSampleSizes(var23);
      var18.endTracks();
      var18.seekMap(this);
   }

   private void processUnparsedAtom(long var1) {
      if (this.atomType == 1836086884) {
         int var3 = this.atomHeaderBytesRead;
         this.motionPhotoMetadata = new MotionPhotoMetadata(0L, var1, -9223372036854775807L, var1 + (long)var3, this.atomSize - (long)var3);
      }
   }

   private boolean readAtomHeader(ExtractorInput var1) throws IOException {
      if (this.atomHeaderBytesRead == 0) {
         if (!var1.readFully(this.atomHeader.getData(), 0, 8, true)) {
            this.processEndOfStreamReadingAtomHeader();
            return false;
         }

         this.atomHeaderBytesRead = 8;
         this.atomHeader.setPosition(0);
         this.atomSize = this.atomHeader.readUnsignedInt();
         this.atomType = this.atomHeader.readInt();
      }

      long var4 = this.atomSize;
      if (var4 == 1L) {
         var1.readFully(this.atomHeader.getData(), 8, 8);
         this.atomHeaderBytesRead += 8;
         this.atomSize = this.atomHeader.readUnsignedLongToLong();
      } else if (var4 == 0L) {
         long var6 = var1.getLength();
         var4 = var6;
         if (var6 == -1L) {
            Atom.ContainerAtom var8 = this.containerAtoms.peek();
            var4 = var6;
            if (var8 != null) {
               var4 = var8.endPosition;
            }
         }

         if (var4 != -1L) {
            this.atomSize = var4 - var1.getPosition() + (long)this.atomHeaderBytesRead;
         }
      }

      if (this.atomSize >= (long)this.atomHeaderBytesRead) {
         if (shouldParseContainerAtom(this.atomType)) {
            long var13 = var1.getPosition();
            var4 = this.atomSize;
            int var2 = this.atomHeaderBytesRead;
            var13 = var13 + var4 - (long)var2;
            if (var4 != (long)var2 && this.atomType == 1835365473) {
               this.maybeSkipRemainingMetaAtomHeaderBytes(var1);
            }

            this.containerAtoms.push(new Atom.ContainerAtom(this.atomType, var13));
            if (this.atomSize == (long)this.atomHeaderBytesRead) {
               this.processAtomEnded(var13);
            } else {
               this.enterReadingAtomHeaderState();
            }
         } else if (shouldParseLeafAtom(this.atomType)) {
            boolean var3;
            if (this.atomHeaderBytesRead == 8) {
               var3 = true;
            } else {
               var3 = false;
            }

            Assertions.checkState(var3);
            if (this.atomSize <= 2147483647L) {
               var3 = true;
            } else {
               var3 = false;
            }

            Assertions.checkState(var3);
            ParsableByteArray var9 = new ParsableByteArray((int)this.atomSize);
            System.arraycopy(this.atomHeader.getData(), 0, var9.getData(), 0, 8);
            this.atomData = var9;
            this.parserState = 1;
         } else {
            this.processUnparsedAtom(var1.getPosition() - (long)this.atomHeaderBytesRead);
            this.atomData = null;
            this.parserState = 1;
         }

         return true;
      } else {
         throw ParserException.createForUnsupportedContainerFeature("Atom size less than header length (unsupported).");
      }
   }

   private boolean readAtomPayload(ExtractorInput var1, PositionHolder var2) throws IOException {
      boolean var3;
      boolean var4;
      long var5;
      long var7;
      label29: {
         var5 = this.atomSize - (long)this.atomHeaderBytesRead;
         var7 = var1.getPosition();
         ParsableByteArray var9 = this.atomData;
         var4 = true;
         if (var9 != null) {
            var1.readFully(var9.getData(), this.atomHeaderBytesRead, (int)var5);
            if (this.atomType == 1718909296) {
               this.fileType = processFtypAtom(var9);
            } else if (!this.containerAtoms.isEmpty()) {
               this.containerAtoms.peek().add(new Atom.LeafAtom(this.atomType, var9));
            }
         } else {
            if (var5 >= 262144L) {
               var2.position = var1.getPosition() + var5;
               var3 = true;
               break label29;
            }

            var1.skipFully((int)var5);
         }

         var3 = false;
      }

      this.processAtomEnded(var7 + var5);
      if (!var3 || this.parserState == 2) {
         var4 = false;
      }

      return var4;
   }

   private int readSample(ExtractorInput var1, PositionHolder var2) throws IOException {
      long var10 = var1.getPosition();
      if (this.sampleTrackIndex == -1) {
         int var3 = this.getTrackIndexOfNextReadSample(var10);
         this.sampleTrackIndex = var3;
         if (var3 == -1) {
            return -1;
         }
      }

      Mp4Extractor.Mp4Track var12 = ((Mp4Extractor.Mp4Track[])Util.castNonNull(this.tracks))[this.sampleTrackIndex];
      TrackOutput var13 = var12.trackOutput;
      int var6 = var12.sampleIndex;
      long var8 = var12.sampleTable.offsets[var6];
      int var4 = var12.sampleTable.sizes[var6];
      TrueHdSampleRechunker var14 = var12.trueHdSampleRechunker;
      var10 = var8 - var10 + (long)this.sampleBytesRead;
      if (var10 >= 0L && var10 < 262144L) {
         var8 = var10;
         int var16 = var4;
         if (var12.track.sampleTransformation == 1) {
            var8 = var10 + 8L;
            var16 = var4 - 8;
         }

         var1.skipFully((int)var8);
         int var5;
         if (var12.track.nalUnitLengthFieldLength != 0) {
            byte[] var15 = this.nalLength.getData();
            var15[0] = 0;
            var15[1] = 0;
            var15[2] = 0;
            var4 = var12.track.nalUnitLengthFieldLength;
            int var7 = 4 - var12.track.nalUnitLengthFieldLength;

            while (true) {
               var5 = var16;
               if (this.sampleBytesWritten >= var16) {
                  break;
               }

               var5 = this.sampleCurrentNalBytesRemaining;
               if (var5 == 0) {
                  var1.readFully(var15, var7, var4);
                  this.sampleBytesRead += var4;
                  this.nalLength.setPosition(0);
                  var5 = this.nalLength.readInt();
                  if (var5 < 0) {
                     throw ParserException.createForMalformedContainer("Invalid NAL length", null);
                  }

                  this.sampleCurrentNalBytesRemaining = var5;
                  this.nalStartCode.setPosition(0);
                  var13.sampleData(this.nalStartCode, 4);
                  this.sampleBytesWritten += 4;
                  var16 += var7;
               } else {
                  var5 = var13.sampleData(var1, var5, false);
                  this.sampleBytesRead += var5;
                  this.sampleBytesWritten += var5;
                  this.sampleCurrentNalBytesRemaining -= var5;
               }
            }
         } else {
            if ("audio/ac4".equals(var12.track.format.sampleMimeType)) {
               if (this.sampleBytesWritten == 0) {
                  Ac4Util.getAc4SampleHeader(var16, this.scratch);
                  var13.sampleData(this.scratch, 7);
                  this.sampleBytesWritten += 7;
               }

               var4 = var16 + 7;
            } else {
               var4 = var16;
               if (var14 != null) {
                  var14.startSample(var1);
                  var4 = var16;
               }
            }

            while (true) {
               var16 = this.sampleBytesWritten;
               var5 = var4;
               if (var16 >= var4) {
                  break;
               }

               var16 = var13.sampleData(var1, var4 - var16, false);
               this.sampleBytesRead += var16;
               this.sampleBytesWritten += var16;
               this.sampleCurrentNalBytesRemaining -= var16;
            }
         }

         var8 = var12.sampleTable.timestampsUs[var6];
         var16 = var12.sampleTable.flags[var6];
         if (var14 != null) {
            var14.sampleMetadata(var13, var8, var16, var5, 0, null);
            if (var6 + 1 == var12.sampleTable.sampleCount) {
               var14.outputPendingSampleMetadata(var13, null);
            }
         } else {
            var13.sampleMetadata(var8, var16, var5, 0, null);
         }

         var12.sampleIndex++;
         this.sampleTrackIndex = -1;
         this.sampleBytesRead = 0;
         this.sampleBytesWritten = 0;
         this.sampleCurrentNalBytesRemaining = 0;
         return 0;
      } else {
         var2.position = var8;
         return 1;
      }
   }

   private int readSefData(ExtractorInput var1, PositionHolder var2) throws IOException {
      int var3 = this.sefReader.read(var1, var2, this.slowMotionMetadataEntries);
      if (var3 == 1 && var2.position == 0L) {
         this.enterReadingAtomHeaderState();
      }

      return var3;
   }

   private static boolean shouldParseContainerAtom(int var0) {
      boolean var1;
      if (var0 != 1836019574
         && var0 != 1953653099
         && var0 != 1835297121
         && var0 != 1835626086
         && var0 != 1937007212
         && var0 != 1701082227
         && var0 != 1835365473) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   private static boolean shouldParseLeafAtom(int var0) {
      boolean var1;
      if (var0 != 1835296868
         && var0 != 1836476516
         && var0 != 1751411826
         && var0 != 1937011556
         && var0 != 1937011827
         && var0 != 1937011571
         && var0 != 1668576371
         && var0 != 1701606260
         && var0 != 1937011555
         && var0 != 1937011578
         && var0 != 1937013298
         && var0 != 1937007471
         && var0 != 1668232756
         && var0 != 1953196132
         && var0 != 1718909296
         && var0 != 1969517665
         && var0 != 1801812339
         && var0 != 1768715124) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   private void updateSampleIndex(Mp4Extractor.Mp4Track var1, long var2) {
      TrackSampleTable var6 = var1.sampleTable;
      int var5 = var6.getIndexOfEarlierOrEqualSynchronizationSample(var2);
      int var4 = var5;
      if (var5 == -1) {
         var4 = var6.getIndexOfLaterOrEqualSynchronizationSample(var2);
      }

      var1.sampleIndex = var4;
   }

   @Override
   public long getDurationUs() {
      return this.durationUs;
   }

   @Override
   public SeekMap.SeekPoints getSeekPoints(long var1) {
      if (((Mp4Extractor.Mp4Track[])Assertions.checkNotNull(this.tracks)).length == 0) {
         return new SeekMap.SeekPoints(SeekPoint.START);
      } else {
         int var3 = this.firstVideoTrackIndex;
         long var7;
         long var9;
         long var20;
         if (var3 != -1) {
            TrackSampleTable var15 = this.tracks[var3].sampleTable;
            var3 = getSynchronizationSampleIndex(var15, var1);
            if (var3 == -1) {
               return new SeekMap.SeekPoints(SeekPoint.START);
            }

            long var11;
            label44: {
               var7 = var15.timestampsUs[var3];
               var11 = var15.offsets[var3];
               if (var7 < var1 && var3 < var15.sampleCount - 1) {
                  int var4 = var15.getIndexOfLaterOrEqualSynchronizationSample(var1);
                  if (var4 != -1 && var4 != var3) {
                     var1 = var15.timestampsUs[var4];
                     var20 = var15.offsets[var4];
                     break label44;
                  }
               }

               var20 = -1L;
               var1 = -9223372036854775807L;
            }

            var9 = var1;
            var1 = var20;
            var20 = var11;
         } else {
            var20 = Long.MAX_VALUE;
            long var22 = -1L;
            var9 = -9223372036854775807L;
            var7 = var1;
            var1 = var22;
         }

         var3 = 0;

         while (true) {
            Mp4Extractor.Mp4Track[] var24 = this.tracks;
            if (var3 >= var24.length) {
               SeekPoint var26 = new SeekPoint(var7, var20);
               if (var9 == -9223372036854775807L) {
                  return new SeekMap.SeekPoints(var26);
               }

               return new SeekMap.SeekPoints(var26, new SeekPoint(var9, var1));
            }

            long var13 = var1;
            long var23 = var20;
            if (var3 != this.firstVideoTrackIndex) {
               TrackSampleTable var25 = var24[var3].sampleTable;
               var23 = maybeAdjustSeekOffset(var25, var7, var20);
               var20 = var1;
               if (var9 != -9223372036854775807L) {
                  var20 = maybeAdjustSeekOffset(var25, var9, var1);
               }

               var13 = var20;
            }

            var3++;
            var1 = var13;
            var20 = var23;
         }
      }
   }

   @Override
   public void init(ExtractorOutput var1) {
      this.extractorOutput = var1;
   }

   @Override
   public boolean isSeekable() {
      return true;
   }

   @Override
   public int read(ExtractorInput var1, PositionHolder var2) throws IOException {
      while (true) {
         int var3 = this.parserState;
         if (var3 != 0) {
            if (var3 != 1) {
               if (var3 != 2) {
                  if (var3 == 3) {
                     return this.readSefData(var1, var2);
                  }

                  throw new IllegalStateException();
               }

               return this.readSample(var1, var2);
            }

            if (this.readAtomPayload(var1, var2)) {
               return 1;
            }
         } else if (!this.readAtomHeader(var1)) {
            return -1;
         }
      }
   }

   @Override
   public void release() {
   }

   @Override
   public void seek(long var1, long var3) {
      this.containerAtoms.clear();
      int var5 = 0;
      this.atomHeaderBytesRead = 0;
      this.sampleTrackIndex = -1;
      this.sampleBytesRead = 0;
      this.sampleBytesWritten = 0;
      this.sampleCurrentNalBytesRemaining = 0;
      if (var1 == 0L) {
         if (this.parserState != 3) {
            this.enterReadingAtomHeaderState();
         } else {
            this.sefReader.reset();
            this.slowMotionMetadataEntries.clear();
         }
      } else {
         Mp4Extractor.Mp4Track[] var8 = this.tracks;
         if (var8 != null) {
            for (int var6 = var8.length; var5 < var6; var5++) {
               Mp4Extractor.Mp4Track var7 = var8[var5];
               this.updateSampleIndex(var7, var3);
               if (var7.trueHdSampleRechunker != null) {
                  var7.trueHdSampleRechunker.reset();
               }
            }
         }
      }
   }

   @Override
   public boolean sniff(ExtractorInput var1) throws IOException {
      boolean var2;
      if ((this.flags & 2) != 0) {
         var2 = true;
      } else {
         var2 = false;
      }

      return Sniffer.sniffUnfragmented(var1, var2);
   }

   @Documented
   @Retention(RetentionPolicy.SOURCE)
   @Target({ElementType.TYPE_USE})
   public @interface Flags {
   }

   private static final class Mp4Track {
      public int sampleIndex;
      public final TrackSampleTable sampleTable;
      public final Track track;
      public final TrackOutput trackOutput;
      public final TrueHdSampleRechunker trueHdSampleRechunker;

      public Mp4Track(Track var1, TrackSampleTable var2, TrackOutput var3) {
         this.track = var1;
         this.sampleTable = var2;
         this.trackOutput = var3;
         TrueHdSampleRechunker var4;
         if ("audio/true-hd".equals(var1.format.sampleMimeType)) {
            var4 = new TrueHdSampleRechunker();
         } else {
            var4 = null;
         }

         this.trueHdSampleRechunker = var4;
      }
   }
}
