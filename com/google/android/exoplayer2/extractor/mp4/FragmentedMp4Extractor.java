package com.google.android.exoplayer2.extractor.mp4;

import android.util.Pair;
import android.util.SparseArray;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.audio.Ac4Util;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.extractor.CeaUtil;
import com.google.android.exoplayer2.extractor.ChunkIndex;
import com.google.android.exoplayer2.extractor.Extractor;
import com.google.android.exoplayer2.extractor.ExtractorInput;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.ExtractorsFactory;
import com.google.android.exoplayer2.extractor.GaplessInfoHolder;
import com.google.android.exoplayer2.extractor.PositionHolder;
import com.google.android.exoplayer2.extractor.SeekMap;
import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.metadata.emsg.EventMessage;
import com.google.android.exoplayer2.metadata.emsg.EventMessageEncoder;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.NalUnitUtil;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.TimestampAdjuster;
import com.google.android.exoplayer2.util.Util;
import java.io.IOException;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.UUID;

public class FragmentedMp4Extractor implements Extractor {
   private static final Format EMSG_FORMAT = new Format.Builder().setSampleMimeType("application/x-emsg").build();
   private static final int EXTRA_TRACKS_BASE_ID = 100;
   public static final ExtractorsFactory FACTORY = FragmentedMp4Extractor$$ExternalSyntheticLambda0.INSTANCE;
   public static final int FLAG_ENABLE_EMSG_TRACK = 4;
   public static final int FLAG_WORKAROUND_EVERY_VIDEO_FRAME_IS_SYNC_FRAME = 1;
   public static final int FLAG_WORKAROUND_IGNORE_EDIT_LISTS = 16;
   public static final int FLAG_WORKAROUND_IGNORE_TFDT_BOX = 2;
   private static final byte[] PIFF_SAMPLE_ENCRYPTION_BOX_EXTENDED_TYPE = new byte[]{-94, 57, 79, 82, 90, -101, 79, 20, -94, 68, 108, 66, 124, 100, -115, -12};
   private static final int SAMPLE_GROUP_TYPE_seig = 1936025959;
   private static final int STATE_READING_ATOM_HEADER = 0;
   private static final int STATE_READING_ATOM_PAYLOAD = 1;
   private static final int STATE_READING_ENCRYPTION_DATA = 2;
   private static final int STATE_READING_SAMPLE_CONTINUE = 4;
   private static final int STATE_READING_SAMPLE_START = 3;
   private static final String TAG = "FragmentedMp4Extractor";
   private final TrackOutput additionalEmsgTrackOutput;
   private ParsableByteArray atomData;
   private final ParsableByteArray atomHeader;
   private int atomHeaderBytesRead;
   private long atomSize;
   private int atomType;
   private TrackOutput[] ceaTrackOutputs;
   private final List<Format> closedCaptionFormats;
   private final ArrayDeque<Atom.ContainerAtom> containerAtoms;
   private FragmentedMp4Extractor.TrackBundle currentTrackBundle;
   private long durationUs;
   private TrackOutput[] emsgTrackOutputs;
   private long endOfMdatPosition;
   private final EventMessageEncoder eventMessageEncoder;
   private ExtractorOutput extractorOutput;
   private final int flags;
   private boolean haveOutputSeekMap;
   private final ParsableByteArray nalBuffer;
   private final ParsableByteArray nalPrefix;
   private final ParsableByteArray nalStartCode;
   private int parserState;
   private int pendingMetadataSampleBytes;
   private final ArrayDeque<FragmentedMp4Extractor.MetadataSampleInfo> pendingMetadataSampleInfos;
   private long pendingSeekTimeUs;
   private boolean processSeiNalUnitPayload;
   private int sampleBytesWritten;
   private int sampleCurrentNalBytesRemaining;
   private int sampleSize;
   private final ParsableByteArray scratch;
   private final byte[] scratchBytes;
   private long segmentIndexEarliestPresentationTimeUs;
   private final Track sideloadedTrack;
   private final TimestampAdjuster timestampAdjuster;
   private final SparseArray<FragmentedMp4Extractor.TrackBundle> trackBundles;

   public FragmentedMp4Extractor() {
      this(0);
   }

   public FragmentedMp4Extractor(int var1) {
      this(var1, null);
   }

   public FragmentedMp4Extractor(int var1, TimestampAdjuster var2) {
      this(var1, var2, null, Collections.emptyList());
   }

   public FragmentedMp4Extractor(int var1, TimestampAdjuster var2, Track var3) {
      this(var1, var2, var3, Collections.emptyList());
   }

   public FragmentedMp4Extractor(int var1, TimestampAdjuster var2, Track var3, List<Format> var4) {
      this(var1, var2, var3, var4, null);
   }

   public FragmentedMp4Extractor(int var1, TimestampAdjuster var2, Track var3, List<Format> var4, TrackOutput var5) {
      this.flags = var1;
      this.timestampAdjuster = var2;
      this.sideloadedTrack = var3;
      this.closedCaptionFormats = Collections.unmodifiableList(var4);
      this.additionalEmsgTrackOutput = var5;
      this.eventMessageEncoder = new EventMessageEncoder();
      this.atomHeader = new ParsableByteArray(16);
      this.nalStartCode = new ParsableByteArray(NalUnitUtil.NAL_START_CODE);
      this.nalPrefix = new ParsableByteArray(5);
      this.nalBuffer = new ParsableByteArray();
      byte[] var6 = new byte[16];
      this.scratchBytes = var6;
      this.scratch = new ParsableByteArray(var6);
      this.containerAtoms = new ArrayDeque<>();
      this.pendingMetadataSampleInfos = new ArrayDeque<>();
      this.trackBundles = new SparseArray();
      this.durationUs = -9223372036854775807L;
      this.pendingSeekTimeUs = -9223372036854775807L;
      this.segmentIndexEarliestPresentationTimeUs = -9223372036854775807L;
      this.extractorOutput = ExtractorOutput.PLACEHOLDER;
      this.emsgTrackOutputs = new TrackOutput[0];
      this.ceaTrackOutputs = new TrackOutput[0];
   }

   private static int checkNonNegative(int var0) throws ParserException {
      if (var0 >= 0) {
         return var0;
      } else {
         StringBuilder var1 = new StringBuilder(38);
         var1.append("Unexpected negative value: ");
         var1.append(var0);
         throw ParserException.createForMalformedContainer(var1.toString(), null);
      }
   }

   private void enterReadingAtomHeaderState() {
      this.parserState = 0;
      this.atomHeaderBytesRead = 0;
   }

   private DefaultSampleValues getDefaultSampleValues(SparseArray<DefaultSampleValues> var1, int var2) {
      return var1.size() == 1 ? (DefaultSampleValues)var1.valueAt(0) : (DefaultSampleValues)Assertions.checkNotNull((DefaultSampleValues)var1.get(var2));
   }

   private static DrmInitData getDrmInitDataFromAtoms(List<Atom.LeafAtom> var0) {
      int var2 = var0.size();
      Object var5 = null;
      int var1 = 0;
      ArrayList var4 = null;

      while (var1 < var2) {
         Atom.LeafAtom var6 = (Atom.LeafAtom)var0.get(var1);
         ArrayList var3 = var4;
         if (var6.type == 1886614376) {
            var3 = var4;
            if (var4 == null) {
               var3 = new ArrayList();
            }

            byte[] var8 = var6.data.getData();
            UUID var9 = PsshAtomUtil.parseUuid(var8);
            if (var9 == null) {
               Log.w("FragmentedMp4Extractor", "Skipped pssh atom (failed to extract uuid)");
            } else {
               var3.add(new DrmInitData.SchemeData(var9, "video/mp4", var8));
            }
         }

         var1++;
         var4 = var3;
      }

      DrmInitData var7;
      if (var4 == null) {
         var7 = (DrmInitData)var5;
      } else {
         var7 = new DrmInitData(var4);
      }

      return var7;
   }

   private static FragmentedMp4Extractor.TrackBundle getNextTrackBundle(SparseArray<FragmentedMp4Extractor.TrackBundle> var0) {
      int var2 = var0.size();
      FragmentedMp4Extractor.TrackBundle var9 = null;
      long var5 = Long.MAX_VALUE;
      int var1 = 0;

      while (var1 < var2) {
         long var3;
         FragmentedMp4Extractor.TrackBundle var10;
         label31: {
            FragmentedMp4Extractor.TrackBundle var11 = (FragmentedMp4Extractor.TrackBundle)var0.valueAt(var1);
            if (!var11.currentlyInFragment) {
               var10 = var9;
               var3 = var5;
               if (var11.currentSampleIndex == var11.moovSampleTable.sampleCount) {
                  break label31;
               }
            }

            if (var11.currentlyInFragment && var11.currentTrackRunIndex == var11.fragment.trunCount) {
               var10 = var9;
               var3 = var5;
            } else {
               long var7 = var11.getCurrentSampleOffset();
               var10 = var9;
               var3 = var5;
               if (var7 < var5) {
                  var10 = var11;
                  var3 = var7;
               }
            }
         }

         var1++;
         var9 = var10;
         var5 = var3;
      }

      return var9;
   }

   private void initExtraTracks() {
      TrackOutput[] var7 = new TrackOutput[2];
      this.emsgTrackOutputs = var7;
      TrackOutput var6 = this.additionalEmsgTrackOutput;
      byte var4 = 0;
      byte var2;
      if (var6 != null) {
         var7[0] = var6;
         var2 = 1;
      } else {
         var2 = 0;
      }

      int var5 = this.flags;
      int var1 = 100;
      int var3 = var2;
      if ((var5 & 4) != 0) {
         var7[var2] = this.extractorOutput.track(100, 5);
         var3 = var2 + 1;
         var1 = 101;
      }

      TrackOutput[] var11 = (TrackOutput[])Util.nullSafeArrayCopy(this.emsgTrackOutputs, var3);
      this.emsgTrackOutputs = var11;
      var3 = var11.length;

      for (int var8 = 0; var8 < var3; var8++) {
         var11[var8].format(EMSG_FORMAT);
      }

      this.ceaTrackOutputs = new TrackOutput[this.closedCaptionFormats.size()];

      for (int var9 = var4; var9 < this.ceaTrackOutputs.length; var1++) {
         var6 = this.extractorOutput.track(var1, 3);
         var6.format(this.closedCaptionFormats.get(var9));
         this.ceaTrackOutputs[var9] = var6;
         var9++;
      }
   }

   private void onContainerAtomRead(Atom.ContainerAtom var1) throws ParserException {
      if (var1.type == 1836019574) {
         this.onMoovContainerAtomRead(var1);
      } else if (var1.type == 1836019558) {
         this.onMoofContainerAtomRead(var1);
      } else if (!this.containerAtoms.isEmpty()) {
         this.containerAtoms.peek().add(var1);
      }
   }

   private void onEmsgLeafAtomRead(ParsableByteArray var1) {
      if (this.emsgTrackOutputs.length != 0) {
         var1.setPosition(8);
         int var2 = Atom.parseFullAtomVersion(var1.readInt());
         long var6;
         long var10;
         long var12;
         String var14;
         String var15;
         long var27;
         if (var2 != 0) {
            if (var2 != 1) {
               StringBuilder var17 = new StringBuilder(46);
               var17.append("Skipping unsupported emsg version: ");
               var17.append(var2);
               Log.w("FragmentedMp4Extractor", var17.toString());
               return;
            }

            var27 = var1.readUnsignedInt();
            var6 = Util.scaleLargeTimestamp(var1.readUnsignedLongToLong(), 1000000L, var27);
            var10 = Util.scaleLargeTimestamp(var1.readUnsignedInt(), 1000L, var27);
            var27 = var1.readUnsignedInt();
            var15 = (String)Assertions.checkNotNull(var1.readNullTerminatedString());
            var14 = (String)Assertions.checkNotNull(var1.readNullTerminatedString());
            var12 = -9223372036854775807L;
         } else {
            var15 = (String)Assertions.checkNotNull(var1.readNullTerminatedString());
            var14 = (String)Assertions.checkNotNull(var1.readNullTerminatedString());
            var27 = var1.readUnsignedInt();
            var12 = Util.scaleLargeTimestamp(var1.readUnsignedInt(), 1000000L, var27);
            var6 = this.segmentIndexEarliestPresentationTimeUs;
            if (var6 != -9223372036854775807L) {
               var6 += var12;
            } else {
               var6 = -9223372036854775807L;
            }

            var10 = Util.scaleLargeTimestamp(var1.readUnsignedInt(), 1000L, var27);
            var27 = var1.readUnsignedInt();
         }

         byte[] var16 = new byte[var1.bytesLeft()];
         var2 = var1.bytesLeft();
         byte var3 = 0;
         var1.readBytes(var16, 0, var2);
         EventMessage var18 = new EventMessage(var15, var14, var10, var27, var16);
         ParsableByteArray var31 = new ParsableByteArray(this.eventMessageEncoder.encode(var18));
         int var4 = var31.bytesLeft();

         for (TrackOutput var30 : this.emsgTrackOutputs) {
            var31.setPosition(0);
            var30.sampleData(var31, var4);
         }

         if (var6 == -9223372036854775807L) {
            this.pendingMetadataSampleInfos.addLast(new FragmentedMp4Extractor.MetadataSampleInfo(var12, true, var4));
            this.pendingMetadataSampleBytes += var4;
         } else if (!this.pendingMetadataSampleInfos.isEmpty()) {
            this.pendingMetadataSampleInfos.addLast(new FragmentedMp4Extractor.MetadataSampleInfo(var6, false, var4));
            this.pendingMetadataSampleBytes += var4;
         } else {
            TimestampAdjuster var20 = this.timestampAdjuster;
            var27 = var6;
            if (var20 != null) {
               var27 = var20.adjustSampleTimestamp(var6);
            }

            TrackOutput[] var21 = this.emsgTrackOutputs;
            int var25 = var21.length;

            for (int var24 = var3; var24 < var25; var24++) {
               var21[var24].sampleMetadata(var27, 1, var4, 0, null);
            }
         }
      }
   }

   private void onLeafAtomRead(Atom.LeafAtom var1, long var2) throws ParserException {
      if (!this.containerAtoms.isEmpty()) {
         this.containerAtoms.peek().add(var1);
      } else if (var1.type == 1936286840) {
         Pair var4 = parseSidx(var1.data, var2);
         this.segmentIndexEarliestPresentationTimeUs = (Long)var4.first;
         this.extractorOutput.seekMap((SeekMap)var4.second);
         this.haveOutputSeekMap = true;
      } else if (var1.type == 1701671783) {
         this.onEmsgLeafAtomRead(var1.data);
      }
   }

   private void onMoofContainerAtomRead(Atom.ContainerAtom var1) throws ParserException {
      SparseArray var6 = this.trackBundles;
      Track var7 = this.sideloadedTrack;
      byte var3 = 0;
      boolean var5;
      if (var7 != null) {
         var5 = true;
      } else {
         var5 = false;
      }

      parseMoof(var1, var6, var5, this.flags, this.scratchBytes);
      DrmInitData var8 = getDrmInitDataFromAtoms(var1.leafChildren);
      if (var8 != null) {
         int var4 = this.trackBundles.size();

         for (int var2 = 0; var2 < var4; var2++) {
            ((FragmentedMp4Extractor.TrackBundle)this.trackBundles.valueAt(var2)).updateDrmInitData(var8);
         }
      }

      if (this.pendingSeekTimeUs != -9223372036854775807L) {
         int var10 = this.trackBundles.size();

         for (int var9 = var3; var9 < var10; var9++) {
            ((FragmentedMp4Extractor.TrackBundle)this.trackBundles.valueAt(var9)).seek(this.pendingSeekTimeUs);
         }

         this.pendingSeekTimeUs = -9223372036854775807L;
      }
   }

   private void onMoovContainerAtomRead(Atom.ContainerAtom var1) throws ParserException {
      Track var10 = this.sideloadedTrack;
      boolean var7 = true;
      byte var3 = 0;
      byte var4 = 0;
      boolean var6;
      if (var10 == null) {
         var6 = true;
      } else {
         var6 = false;
      }

      Assertions.checkState(var6, "Unexpected moov box.");
      DrmInitData var11 = getDrmInitDataFromAtoms(var1.leafChildren);
      Atom.ContainerAtom var12 = (Atom.ContainerAtom)Assertions.checkNotNull(var1.getContainerAtomOfType(1836475768));
      SparseArray var20 = new SparseArray();
      int var5 = var12.leafChildren.size();
      long var8 = -9223372036854775807L;

      for (int var2 = 0; var2 < var5; var2++) {
         Atom.LeafAtom var13 = var12.leafChildren.get(var2);
         if (var13.type == 1953654136) {
            Pair var27 = parseTrex(var13.data);
            var20.put((Integer)var27.first, (DefaultSampleValues)var27.second);
         } else if (var13.type == 1835362404) {
            var8 = parseMehd(var13.data);
         }
      }

      GaplessInfoHolder var23 = new GaplessInfoHolder();
      if ((this.flags & 16) != 0) {
         var6 = true;
      } else {
         var6 = false;
      }

      List var14 = AtomParsers.parseTraks(var1, var23, var8, var11, var6, false, new FragmentedMp4Extractor$$ExternalSyntheticLambda1(this));
      var5 = var14.size();
      if (this.trackBundles.size() == 0) {
         for (int var15 = var4; var15 < var5; var15++) {
            TrackSampleTable var24 = (TrackSampleTable)var14.get(var15);
            Track var21 = var24.track;
            FragmentedMp4Extractor.TrackBundle var25 = new FragmentedMp4Extractor.TrackBundle(
               this.extractorOutput.track(var15, var21.type), var24, this.getDefaultSampleValues(var20, var21.id)
            );
            this.trackBundles.put(var21.id, var25);
            this.durationUs = Math.max(this.durationUs, var21.durationUs);
         }

         this.extractorOutput.endTracks();
      } else {
         if (this.trackBundles.size() == var5) {
            var6 = var7;
         } else {
            var6 = false;
         }

         Assertions.checkState(var6);

         for (int var16 = var3; var16 < var5; var16++) {
            TrackSampleTable var22 = (TrackSampleTable)var14.get(var16);
            Track var26 = var22.track;
            ((FragmentedMp4Extractor.TrackBundle)this.trackBundles.get(var26.id)).reset(var22, this.getDefaultSampleValues(var20, var26.id));
         }
      }
   }

   private void outputPendingMetadataSamples(long var1) {
      while (!this.pendingMetadataSampleInfos.isEmpty()) {
         FragmentedMp4Extractor.MetadataSampleInfo var9 = this.pendingMetadataSampleInfos.removeFirst();
         this.pendingMetadataSampleBytes = this.pendingMetadataSampleBytes - var9.size;
         long var7 = var9.sampleTimeUs;
         long var5 = var7;
         if (var9.sampleTimeIsRelative) {
            var5 = var7 + var1;
         }

         TimestampAdjuster var10 = this.timestampAdjuster;
         var7 = var5;
         if (var10 != null) {
            var7 = var10.adjustSampleTimestamp(var5);
         }

         TrackOutput[] var12 = this.emsgTrackOutputs;
         int var4 = var12.length;

         for (int var3 = 0; var3 < var4; var3++) {
            var12[var3].sampleMetadata(var7, 1, var9.size, this.pendingMetadataSampleBytes, null);
         }
      }
   }

   private static long parseMehd(ParsableByteArray var0) {
      var0.setPosition(8);
      long var1;
      if (Atom.parseFullAtomVersion(var0.readInt()) == 0) {
         var1 = var0.readUnsignedInt();
      } else {
         var1 = var0.readUnsignedLongToLong();
      }

      return var1;
   }

   private static void parseMoof(Atom.ContainerAtom var0, SparseArray<FragmentedMp4Extractor.TrackBundle> var1, boolean var2, int var3, byte[] var4) throws ParserException {
      int var6 = var0.containerChildren.size();

      for (int var5 = 0; var5 < var6; var5++) {
         Atom.ContainerAtom var7 = var0.containerChildren.get(var5);
         if (var7.type == 1953653094) {
            parseTraf(var7, var1, var2, var3, var4);
         }
      }
   }

   private static void parseSaio(ParsableByteArray var0, TrackFragment var1) throws ParserException {
      var0.setPosition(8);
      int var3 = var0.readInt();
      if ((Atom.parseFullAtomFlags(var3) & 1) == 1) {
         var0.skipBytes(8);
      }

      int var2 = var0.readUnsignedIntToInt();
      if (var2 == 1) {
         var2 = Atom.parseFullAtomVersion(var3);
         long var6 = var1.auxiliaryDataPosition;
         long var4;
         if (var2 == 0) {
            var4 = var0.readUnsignedInt();
         } else {
            var4 = var0.readUnsignedLongToLong();
         }

         var1.auxiliaryDataPosition = var6 + var4;
      } else {
         StringBuilder var8 = new StringBuilder(40);
         var8.append("Unexpected saio entry count: ");
         var8.append(var2);
         throw ParserException.createForMalformedContainer(var8.toString(), null);
      }
   }

   private static void parseSaiz(TrackEncryptionBox var0, ParsableByteArray var1, TrackFragment var2) throws ParserException {
      int var7 = var0.perSampleIvSize;
      var1.setPosition(8);
      int var3 = Atom.parseFullAtomFlags(var1.readInt());
      boolean var8 = true;
      if ((var3 & 1) == 1) {
         var1.skipBytes(8);
      }

      var3 = var1.readUnsignedByte();
      int var6 = var1.readUnsignedIntToInt();
      if (var6 > var2.sampleCount) {
         var3 = var2.sampleCount;
         StringBuilder var10 = new StringBuilder(78);
         var10.append("Saiz sample count ");
         var10.append(var6);
         var10.append(" is greater than fragment sample count");
         var10.append(var3);
         throw ParserException.createForMalformedContainer(var10.toString(), null);
      } else {
         int var5;
         if (var3 == 0) {
            boolean[] var9 = var2.sampleHasSubsampleEncryptionTable;
            int var4 = 0;
            var3 = 0;

            while (true) {
               var5 = var3;
               if (var4 >= var6) {
                  break;
               }

               var5 = var1.readUnsignedByte();
               var3 += var5;
               if (var5 > var7) {
                  var8 = true;
               } else {
                  var8 = false;
               }

               var9[var4] = var8;
               var4++;
            }
         } else {
            if (var3 <= var7) {
               var8 = false;
            }

            var5 = var3 * var6 + 0;
            Arrays.fill(var2.sampleHasSubsampleEncryptionTable, 0, var6, var8);
         }

         Arrays.fill(var2.sampleHasSubsampleEncryptionTable, var6, var2.sampleCount, false);
         if (var5 > 0) {
            var2.initEncryptionData(var5);
         }
      }
   }

   private static void parseSampleGroups(Atom.ContainerAtom var0, String var1, TrackFragment var2) throws ParserException {
      Object var12 = null;
      ParsableByteArray var8 = null;
      ParsableByteArray var7 = null;
      int var3 = 0;

      while (var3 < var0.leafChildren.size()) {
         Atom.LeafAtom var13 = var0.leafChildren.get(var3);
         ParsableByteArray var9 = var13.data;
         ParsableByteArray var10;
         ParsableByteArray var11;
         if (var13.type == 1935828848) {
            var9.setPosition(12);
            var10 = var8;
            var11 = var7;
            if (var9.readInt() == 1936025959) {
               var10 = var9;
               var11 = var7;
            }
         } else {
            var10 = var8;
            var11 = var7;
            if (var13.type == 1936158820) {
               var9.setPosition(12);
               var10 = var8;
               var11 = var7;
               if (var9.readInt() == 1936025959) {
                  var11 = var9;
                  var10 = var8;
               }
            }
         }

         var3++;
         var8 = var10;
         var7 = var11;
      }

      if (var8 != null && var7 != null) {
         var8.setPosition(8);
         var3 = Atom.parseFullAtomVersion(var8.readInt());
         var8.skipBytes(4);
         if (var3 == 1) {
            var8.skipBytes(4);
         }

         if (var8.readInt() == 1) {
            var7.setPosition(8);
            var3 = Atom.parseFullAtomVersion(var7.readInt());
            var7.skipBytes(4);
            if (var3 == 1) {
               if (var7.readUnsignedInt() == 0L) {
                  throw ParserException.createForUnsupportedContainerFeature("Variable length description in sgpd found (unsupported)");
               }
            } else if (var3 >= 2) {
               var7.skipBytes(4);
            }

            if (var7.readUnsignedInt() == 1L) {
               var7.skipBytes(1);
               int var4 = var7.readUnsignedByte();
               boolean var6;
               if (var7.readUnsignedByte() == 1) {
                  var6 = true;
               } else {
                  var6 = false;
               }

               if (var6) {
                  int var5 = var7.readUnsignedByte();
                  byte[] var18 = new byte[16];
                  var7.readBytes(var18, 0, 16);
                  byte[] var14 = (byte[])var12;
                  if (var5 == 0) {
                     var3 = var7.readUnsignedByte();
                     var14 = new byte[var3];
                     var7.readBytes(var14, 0, var3);
                  }

                  var2.definesEncryptionData = true;
                  var2.trackEncryptionBox = new TrackEncryptionBox(var6, var1, var5, var18, (var4 & 240) >> 4, var4 & 15, var14);
               }
            } else {
               throw ParserException.createForUnsupportedContainerFeature("Entry count in sgpd != 1 (unsupported).");
            }
         } else {
            throw ParserException.createForUnsupportedContainerFeature("Entry count in sbgp != 1 (unsupported).");
         }
      }
   }

   private static void parseSenc(ParsableByteArray var0, int var1, TrackFragment var2) throws ParserException {
      var0.setPosition(var1 + 8);
      var1 = Atom.parseFullAtomFlags(var0.readInt());
      if ((var1 & 1) == 0) {
         boolean var4;
         if ((var1 & 2) != 0) {
            var4 = true;
         } else {
            var4 = false;
         }

         int var3 = var0.readUnsignedIntToInt();
         if (var3 == 0) {
            Arrays.fill(var2.sampleHasSubsampleEncryptionTable, 0, var2.sampleCount, false);
         } else if (var3 == var2.sampleCount) {
            Arrays.fill(var2.sampleHasSubsampleEncryptionTable, 0, var3, var4);
            var2.initEncryptionData(var0.bytesLeft());
            var2.fillEncryptionData(var0);
         } else {
            var1 = var2.sampleCount;
            StringBuilder var5 = new StringBuilder(80);
            var5.append("Senc sample count ");
            var5.append(var3);
            var5.append(" is different from fragment sample count");
            var5.append(var1);
            throw ParserException.createForMalformedContainer(var5.toString(), null);
         }
      } else {
         throw ParserException.createForUnsupportedContainerFeature("Overriding TrackEncryptionBox parameters is unsupported.");
      }
   }

   private static void parseSenc(ParsableByteArray var0, TrackFragment var1) throws ParserException {
      parseSenc(var0, 0, var1);
   }

   private static Pair<Long, ChunkIndex> parseSidx(ParsableByteArray var0, long var1) throws ParserException {
      var0.setPosition(8);
      int var3 = Atom.parseFullAtomVersion(var0.readInt());
      var0.skipBytes(4);
      long var12 = var0.readUnsignedInt();
      long var6;
      long var8;
      if (var3 == 0) {
         var6 = var0.readUnsignedInt();
         var8 = var0.readUnsignedInt();
      } else {
         var6 = var0.readUnsignedLongToLong();
         var8 = var0.readUnsignedLongToLong();
      }

      var1 += var8;
      long var10 = Util.scaleLargeTimestamp(var6, 1000000L, var12);
      var0.skipBytes(2);
      var3 = var0.readUnsignedShort();
      int[] var17 = new int[var3];
      long[] var16 = new long[var3];
      long[] var19 = new long[var3];
      long[] var18 = new long[var3];
      var8 = var10;

      for (int var4 = 0; var4 < var3; var4++) {
         int var5 = var0.readInt();
         if ((var5 & -2147483648) != 0) {
            throw ParserException.createForMalformedContainer("Unhandled indirect reference", null);
         }

         long var14 = var0.readUnsignedInt();
         var17[var4] = var5 & 2147483647;
         var16[var4] = var1;
         var18[var4] = var8;
         var6 += var14;
         var8 = Util.scaleLargeTimestamp(var6, 1000000L, var12);
         var19[var4] = var8 - var18[var4];
         var0.skipBytes(4);
         var1 += (long)var17[var4];
      }

      return Pair.create(var10, new ChunkIndex(var17, var16, var19, var18));
   }

   private static long parseTfdt(ParsableByteArray var0) {
      var0.setPosition(8);
      long var1;
      if (Atom.parseFullAtomVersion(var0.readInt()) == 1) {
         var1 = var0.readUnsignedLongToLong();
      } else {
         var1 = var0.readUnsignedInt();
      }

      return var1;
   }

   private static FragmentedMp4Extractor.TrackBundle parseTfhd(ParsableByteArray var0, SparseArray<FragmentedMp4Extractor.TrackBundle> var1, boolean var2) {
      var0.setPosition(8);
      int var6 = Atom.parseFullAtomFlags(var0.readInt());
      int var3 = var0.readInt();
      Object var10;
      if (var2) {
         var10 = (FragmentedMp4Extractor.TrackBundle)var1.valueAt(0);
      } else {
         var10 = (FragmentedMp4Extractor.TrackBundle)var1.get(var3);
      }

      var10 = var10;
      if (var10 == null) {
         return null;
      } else {
         if ((var6 & 1) != 0) {
            long var7 = var0.readUnsignedLongToLong();
            var10.fragment.dataPosition = var7;
            var10.fragment.auxiliaryDataPosition = var7;
         }

         DefaultSampleValues var9 = var10.defaultSampleValues;
         if ((var6 & 2) != 0) {
            var3 = var0.readInt() - 1;
         } else {
            var3 = var9.sampleDescriptionIndex;
         }

         int var4;
         if ((var6 & 8) != 0) {
            var4 = var0.readInt();
         } else {
            var4 = var9.duration;
         }

         int var5;
         if ((var6 & 16) != 0) {
            var5 = var0.readInt();
         } else {
            var5 = var9.size;
         }

         if ((var6 & 32) != 0) {
            var6 = var0.readInt();
         } else {
            var6 = var9.flags;
         }

         var10.fragment.header = new DefaultSampleValues(var3, var4, var5, var6);
         return var10;
      }
   }

   private static void parseTraf(Atom.ContainerAtom var0, SparseArray<FragmentedMp4Extractor.TrackBundle> var1, boolean var2, int var3, byte[] var4) throws ParserException {
      FragmentedMp4Extractor.TrackBundle var9 = parseTfhd(((Atom.LeafAtom)Assertions.checkNotNull(var0.getLeafAtomOfType(1952868452))).data, var1, var2);
      if (var9 != null) {
         TrackFragment var8 = var9.fragment;
         long var6 = var8.nextFragmentDecodeTime;
         var2 = var8.nextFragmentDecodeTimeIncludesMoov;
         var9.resetFragmentInfo();
         var9.currentlyInFragment = true;
         Atom.LeafAtom var10 = var0.getLeafAtomOfType(1952867444);
         if (var10 != null && (var3 & 2) == 0) {
            var8.nextFragmentDecodeTime = parseTfdt(var10.data);
            var8.nextFragmentDecodeTimeIncludesMoov = true;
         } else {
            var8.nextFragmentDecodeTime = var6;
            var8.nextFragmentDecodeTimeIncludesMoov = var2;
         }

         parseTruns(var0, var9, var3);
         TrackEncryptionBox var11 = var9.moovSampleTable
            .track
            .getSampleDescriptionEncryptionBox(((DefaultSampleValues)Assertions.checkNotNull(var8.header)).sampleDescriptionIndex);
         Atom.LeafAtom var16 = var0.getLeafAtomOfType(1935763834);
         if (var16 != null) {
            parseSaiz((TrackEncryptionBox)Assertions.checkNotNull(var11), var16.data, var8);
         }

         Atom.LeafAtom var17 = var0.getLeafAtomOfType(1935763823);
         if (var17 != null) {
            parseSaio(var17.data, var8);
         }

         Atom.LeafAtom var18 = var0.getLeafAtomOfType(1936027235);
         if (var18 != null) {
            parseSenc(var18.data, var8);
         }

         String var12;
         if (var11 != null) {
            var12 = var11.schemeType;
         } else {
            var12 = null;
         }

         parseSampleGroups(var0, var12, var8);
         int var5 = var0.leafChildren.size();

         for (int var15 = 0; var15 < var5; var15++) {
            Atom.LeafAtom var13 = var0.leafChildren.get(var15);
            if (var13.type == 1970628964) {
               parseUuid(var13.data, var8, var4);
            }
         }
      }
   }

   private static Pair<Integer, DefaultSampleValues> parseTrex(ParsableByteArray var0) {
      var0.setPosition(12);
      return Pair.create(var0.readInt(), new DefaultSampleValues(var0.readInt() - 1, var0.readInt(), var0.readInt(), var0.readInt()));
   }

   private static int parseTrun(FragmentedMp4Extractor.TrackBundle var0, int var1, int var2, ParsableByteArray var3, int var4) throws ParserException {
      var3.setPosition(8);
      int var9 = Atom.parseFullAtomFlags(var3.readInt());
      Track var23 = var0.moovSampleTable.track;
      TrackFragment var22 = var0.fragment;
      DefaultSampleValues var24 = (DefaultSampleValues)Util.castNonNull(var22.header);
      var22.trunLength[var1] = var3.readUnsignedIntToInt();
      var22.trunDataPosition[var1] = var22.dataPosition;
      if ((var9 & 1) != 0) {
         long[] var25 = var22.trunDataPosition;
         var25[var1] += (long)var3.readInt();
      }

      boolean var6;
      if ((var9 & 4) != 0) {
         var6 = true;
      } else {
         var6 = false;
      }

      int var5 = var24.flags;
      if (var6) {
         var5 = var3.readInt();
      }

      boolean var7;
      if ((var9 & 256) != 0) {
         var7 = true;
      } else {
         var7 = false;
      }

      boolean var8;
      if ((var9 & 512) != 0) {
         var8 = true;
      } else {
         var8 = false;
      }

      boolean var10;
      if ((var9 & 1024) != 0) {
         var10 = true;
      } else {
         var10 = false;
      }

      boolean var32;
      if ((var9 & 2048) != 0) {
         var32 = true;
      } else {
         var32 = false;
      }

      long[] var34 = var23.editListDurations;
      long var18 = 0L;
      long var16 = var18;
      if (var34 != null) {
         var16 = var18;
         if (var23.editListDurations.length == 1) {
            var16 = var18;
            if (var23.editListDurations[0] == 0L) {
               var16 = ((long[])Util.castNonNull(var23.editListMediaTimes))[0];
            }
         }
      }

      int[] var35 = var22.sampleSizeTable;
      long[] var27 = var22.samplePresentationTimesUs;
      boolean[] var26 = var22.sampleIsSyncFrameTable;
      boolean var31;
      if (var23.type == 2 && (var2 & 1) != 0) {
         var31 = true;
      } else {
         var31 = false;
      }

      int var12 = var4 + var22.trunLength[var1];
      long var20 = var23.timescale;

      for (var18 = var22.nextFragmentDecodeTime; var4 < var12; var4++) {
         if (var7) {
            var1 = var3.readInt();
         } else {
            var1 = var24.duration;
         }

         int var13 = checkNonNegative(var1);
         if (var8) {
            var1 = var3.readInt();
         } else {
            var1 = var24.size;
         }

         int var14 = checkNonNegative(var1);
         if (var10) {
            var1 = var3.readInt();
         } else if (var4 == 0 && var6) {
            var1 = var5;
         } else {
            var1 = var24.flags;
         }

         int var11;
         if (var32) {
            var11 = var3.readInt();
         } else {
            var11 = 0;
         }

         var27[var4] = Util.scaleLargeTimestamp((long)var11 + var18 - var16, 1000000L, var20);
         if (!var22.nextFragmentDecodeTimeIncludesMoov) {
            var27[var4] += var0.moovSampleTable.durationUs;
         }

         var35[var4] = var14;
         boolean var15;
         if ((var1 >> 16 & 1) != 0 || var31 && var4 != 0) {
            var15 = false;
         } else {
            var15 = true;
         }

         var26[var4] = var15;
         var18 += (long)var13;
      }

      var22.nextFragmentDecodeTime = var18;
      return var12;
   }

   private static void parseTruns(Atom.ContainerAtom var0, FragmentedMp4Extractor.TrackBundle var1, int var2) throws ParserException {
      List var12 = var0.leafChildren;
      int var9 = var12.size();
      byte var8 = 0;
      int var3 = 0;
      int var6 = 0;
      int var5 = 0;

      while (var3 < var9) {
         Atom.LeafAtom var11 = (Atom.LeafAtom)var12.get(var3);
         int var7 = var6;
         int var4 = var5;
         if (var11.type == 1953658222) {
            ParsableByteArray var18 = var11.data;
            var18.setPosition(12);
            int var10 = var18.readUnsignedIntToInt();
            var7 = var6;
            var4 = var5;
            if (var10 > 0) {
               var4 = var5 + var10;
               var7 = var6 + 1;
            }
         }

         var3++;
         var6 = var7;
         var5 = var4;
      }

      var1.currentTrackRunIndex = 0;
      var1.currentSampleInTrackRun = 0;
      var1.currentSampleIndex = 0;
      var1.fragment.initTables(var6, var5);
      var5 = 0;
      var3 = 0;
      var6 = var8;

      while (var6 < var9) {
         Atom.LeafAtom var19 = (Atom.LeafAtom)var12.get(var6);
         int var17 = var5;
         int var14 = var3;
         if (var19.type == 1953658222) {
            var14 = parseTrun(var1, var5, var2, var19.data, var3);
            var17 = var5 + 1;
         }

         var6++;
         var5 = var17;
         var3 = var14;
      }
   }

   private static void parseUuid(ParsableByteArray var0, TrackFragment var1, byte[] var2) throws ParserException {
      var0.setPosition(8);
      var0.readBytes(var2, 0, 16);
      if (Arrays.equals(var2, PIFF_SAMPLE_ENCRYPTION_BOX_EXTENDED_TYPE)) {
         parseSenc(var0, 16, var1);
      }
   }

   private void processAtomEnded(long var1) throws ParserException {
      while (!this.containerAtoms.isEmpty() && this.containerAtoms.peek().endPosition == var1) {
         this.onContainerAtomRead(this.containerAtoms.pop());
      }

      this.enterReadingAtomHeaderState();
   }

   private boolean readAtomHeader(ExtractorInput var1) throws IOException {
      if (this.atomHeaderBytesRead == 0) {
         if (!var1.readFully(this.atomHeader.getData(), 0, 8, true)) {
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
            var4 = var6;
            if (!this.containerAtoms.isEmpty()) {
               var4 = this.containerAtoms.peek().endPosition;
            }
         }

         if (var4 != -1L) {
            this.atomSize = var4 - var1.getPosition() + (long)this.atomHeaderBytesRead;
         }
      }

      if (this.atomSize < (long)this.atomHeaderBytesRead) {
         throw ParserException.createForUnsupportedContainerFeature("Atom size less than header length (unsupported).");
      } else {
         var4 = var1.getPosition() - (long)this.atomHeaderBytesRead;
         int var2 = this.atomType;
         if ((var2 == 1836019558 || var2 == 1835295092) && !this.haveOutputSeekMap) {
            this.extractorOutput.seekMap(new SeekMap.Unseekable(this.durationUs, var4));
            this.haveOutputSeekMap = true;
         }

         if (this.atomType == 1836019558) {
            int var3 = this.trackBundles.size();

            for (int var10 = 0; var10 < var3; var10++) {
               TrackFragment var8 = ((FragmentedMp4Extractor.TrackBundle)this.trackBundles.valueAt(var10)).fragment;
               var8.atomPosition = var4;
               var8.auxiliaryDataPosition = var4;
               var8.dataPosition = var4;
            }
         }

         var2 = this.atomType;
         if (var2 == 1835295092) {
            this.currentTrackBundle = null;
            this.endOfMdatPosition = var4 + this.atomSize;
            this.parserState = 2;
            return true;
         } else {
            if (shouldParseContainerAtom(var2)) {
               var4 = var1.getPosition() + this.atomSize - 8L;
               this.containerAtoms.push(new Atom.ContainerAtom(this.atomType, var4));
               if (this.atomSize == (long)this.atomHeaderBytesRead) {
                  this.processAtomEnded(var4);
               } else {
                  this.enterReadingAtomHeaderState();
               }
            } else if (shouldParseLeafAtom(this.atomType)) {
               if (this.atomHeaderBytesRead != 8) {
                  throw ParserException.createForUnsupportedContainerFeature("Leaf atom defines extended atom size (unsupported).");
               }

               if (this.atomSize > 2147483647L) {
                  throw ParserException.createForUnsupportedContainerFeature("Leaf atom with length > 2147483647 (unsupported).");
               }

               ParsableByteArray var9 = new ParsableByteArray((int)this.atomSize);
               System.arraycopy(this.atomHeader.getData(), 0, var9.getData(), 0, 8);
               this.atomData = var9;
               this.parserState = 1;
            } else {
               if (this.atomSize > 2147483647L) {
                  throw ParserException.createForUnsupportedContainerFeature("Skipping atom with length > 2147483647 (unsupported).");
               }

               this.atomData = null;
               this.parserState = 1;
            }

            return true;
         }
      }
   }

   private void readAtomPayload(ExtractorInput var1) throws IOException {
      int var2 = (int)this.atomSize - this.atomHeaderBytesRead;
      ParsableByteArray var3 = this.atomData;
      if (var3 != null) {
         var1.readFully(var3.getData(), 8, var2);
         this.onLeafAtomRead(new Atom.LeafAtom(this.atomType, var3), var1.getPosition());
      } else {
         var1.skipFully(var2);
      }

      this.processAtomEnded(var1.getPosition());
   }

   private void readEncryptionData(ExtractorInput var1) throws IOException {
      int var3 = this.trackBundles.size();
      long var4 = Long.MAX_VALUE;
      int var2 = 0;
      FragmentedMp4Extractor.TrackBundle var8 = null;

      while (var2 < var3) {
         TrackFragment var10 = ((FragmentedMp4Extractor.TrackBundle)this.trackBundles.valueAt(var2)).fragment;
         long var6 = var4;
         FragmentedMp4Extractor.TrackBundle var9 = var8;
         if (var10.sampleEncryptionDataNeedsFill) {
            var6 = var4;
            var9 = var8;
            if (var10.auxiliaryDataPosition < var4) {
               var6 = var10.auxiliaryDataPosition;
               var9 = (FragmentedMp4Extractor.TrackBundle)this.trackBundles.valueAt(var2);
            }
         }

         var2++;
         var4 = var6;
         var8 = var9;
      }

      if (var8 == null) {
         this.parserState = 3;
      } else {
         var2 = (int)(var4 - var1.getPosition());
         if (var2 >= 0) {
            var1.skipFully(var2);
            var8.fragment.fillEncryptionData(var1);
         } else {
            throw ParserException.createForMalformedContainer("Offset to encryption data was negative.", null);
         }
      }
   }

   private boolean readSample(ExtractorInput var1) throws IOException {
      FragmentedMp4Extractor.TrackBundle var12 = this.currentTrackBundle;
      FragmentedMp4Extractor.TrackBundle var11 = var12;
      if (var12 == null) {
         var11 = getNextTrackBundle(this.trackBundles);
         if (var11 == null) {
            int var23 = (int)(this.endOfMdatPosition - var1.getPosition());
            if (var23 >= 0) {
               var1.skipFully(var23);
               this.enterReadingAtomHeaderState();
               return false;
            }

            throw ParserException.createForMalformedContainer("Offset to end of mdat was negative.", null);
         }

         int var3 = (int)(var11.getCurrentSampleOffset() - var1.getPosition());
         int var2 = var3;
         if (var3 < 0) {
            Log.w("FragmentedMp4Extractor", "Ignoring negative offset to sample data.");
            var2 = 0;
         }

         var1.skipFully(var2);
         this.currentTrackBundle = var11;
      }

      if (this.parserState == 3) {
         this.sampleSize = var11.getCurrentSampleSize();
         if (var11.currentSampleIndex < var11.firstSampleToOutputIndex) {
            var1.skipFully(this.sampleSize);
            var11.skipSampleEncryptionData();
            if (!var11.next()) {
               this.currentTrackBundle = null;
            }

            this.parserState = 3;
            return true;
         }

         if (var11.moovSampleTable.track.sampleTransformation == 1) {
            this.sampleSize -= 8;
            var1.skipFully(8);
         }

         if ("audio/ac4".equals(var11.moovSampleTable.track.format.sampleMimeType)) {
            this.sampleBytesWritten = var11.outputSampleEncryptionData(this.sampleSize, 7);
            Ac4Util.getAc4SampleHeader(this.sampleSize, this.scratch);
            var11.output.sampleData(this.scratch, 7);
            this.sampleBytesWritten += 7;
         } else {
            this.sampleBytesWritten = var11.outputSampleEncryptionData(this.sampleSize, 0);
         }

         this.sampleSize = this.sampleSize + this.sampleBytesWritten;
         this.parserState = 4;
         this.sampleCurrentNalBytesRemaining = 0;
      }

      Track var13 = var11.moovSampleTable.track;
      TrackOutput var26 = var11.output;
      long var8 = var11.getCurrentSamplePresentationTimeUs();
      TimestampAdjuster var14 = this.timestampAdjuster;
      long var6 = var8;
      if (var14 != null) {
         var6 = var14.adjustSampleTimestamp(var8);
      }

      if (var13.nalUnitLengthFieldLength != 0) {
         byte[] var27 = this.nalPrefix.getData();
         var27[0] = 0;
         var27[1] = 0;
         var27[2] = 0;
         int var25 = var13.nalUnitLengthFieldLength;
         int var4 = 4 - var13.nalUnitLengthFieldLength;

         while (this.sampleBytesWritten < this.sampleSize) {
            int var19 = this.sampleCurrentNalBytesRemaining;
            if (var19 == 0) {
               var1.readFully(var27, var4, var25 + 1);
               this.nalPrefix.setPosition(0);
               var19 = this.nalPrefix.readInt();
               if (var19 < 1) {
                  throw ParserException.createForMalformedContainer("Invalid NAL length", null);
               }

               this.sampleCurrentNalBytesRemaining = var19 - 1;
               this.nalStartCode.setPosition(0);
               var26.sampleData(this.nalStartCode, 4);
               var26.sampleData(this.nalPrefix, 1);
               boolean var10;
               if (this.ceaTrackOutputs.length > 0 && NalUnitUtil.isNalUnitSei(var13.format.sampleMimeType, var27[4])) {
                  var10 = true;
               } else {
                  var10 = false;
               }

               this.processSeiNalUnitPayload = var10;
               this.sampleBytesWritten += 5;
               this.sampleSize += var4;
            } else {
               if (this.processSeiNalUnitPayload) {
                  this.nalBuffer.reset(var19);
                  var1.readFully(this.nalBuffer.getData(), 0, this.sampleCurrentNalBytesRemaining);
                  var26.sampleData(this.nalBuffer, this.sampleCurrentNalBytesRemaining);
                  var19 = this.sampleCurrentNalBytesRemaining;
                  int var5 = NalUnitUtil.unescapeStream(this.nalBuffer.getData(), this.nalBuffer.limit());
                  this.nalBuffer.setPosition("video/hevc".equals(var13.format.sampleMimeType));
                  this.nalBuffer.setLimit(var5);
                  CeaUtil.consume(var6, this.nalBuffer, this.ceaTrackOutputs);
               } else {
                  var19 = var26.sampleData(var1, var19, false);
               }

               this.sampleBytesWritten += var19;
               this.sampleCurrentNalBytesRemaining -= var19;
            }
         }
      } else {
         while (true) {
            int var24 = this.sampleBytesWritten;
            int var17 = this.sampleSize;
            if (var24 >= var17) {
               break;
            }

            var17 = var26.sampleData(var1, var17 - var24, false);
            this.sampleBytesWritten += var17;
         }
      }

      int var22 = var11.getCurrentSampleFlags();
      TrackEncryptionBox var15 = var11.getEncryptionBoxIfEncrypted();
      TrackOutput.CryptoData var16;
      if (var15 != null) {
         var16 = var15.cryptoData;
      } else {
         var16 = null;
      }

      var26.sampleMetadata(var6, var22, this.sampleSize, 0, var16);
      this.outputPendingMetadataSamples(var6);
      if (!var11.next()) {
         this.currentTrackBundle = null;
      }

      this.parserState = 3;
      return true;
   }

   private static boolean shouldParseContainerAtom(int var0) {
      boolean var1;
      if (var0 != 1836019574
         && var0 != 1953653099
         && var0 != 1835297121
         && var0 != 1835626086
         && var0 != 1937007212
         && var0 != 1836019558
         && var0 != 1953653094
         && var0 != 1836475768
         && var0 != 1701082227) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   private static boolean shouldParseLeafAtom(int var0) {
      boolean var1;
      if (var0 != 1751411826
         && var0 != 1835296868
         && var0 != 1836476516
         && var0 != 1936286840
         && var0 != 1937011556
         && var0 != 1937011827
         && var0 != 1668576371
         && var0 != 1937011555
         && var0 != 1937011578
         && var0 != 1937013298
         && var0 != 1937007471
         && var0 != 1668232756
         && var0 != 1937011571
         && var0 != 1952867444
         && var0 != 1952868452
         && var0 != 1953196132
         && var0 != 1953654136
         && var0 != 1953658222
         && var0 != 1886614376
         && var0 != 1935763834
         && var0 != 1935763823
         && var0 != 1936027235
         && var0 != 1970628964
         && var0 != 1935828848
         && var0 != 1936158820
         && var0 != 1701606260
         && var0 != 1835362404
         && var0 != 1701671783) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   @Override
   public void init(ExtractorOutput var1) {
      this.extractorOutput = var1;
      this.enterReadingAtomHeaderState();
      this.initExtraTracks();
      Track var2 = this.sideloadedTrack;
      if (var2 != null) {
         FragmentedMp4Extractor.TrackBundle var3 = new FragmentedMp4Extractor.TrackBundle(
            var1.track(0, var2.type),
            new TrackSampleTable(this.sideloadedTrack, new long[0], new int[0], 0, new long[0], new int[0], 0L),
            new DefaultSampleValues(0, 0, 0, 0)
         );
         this.trackBundles.put(0, var3);
         this.extractorOutput.endTracks();
      }
   }

   protected Track modifyTrack(Track var1) {
      return var1;
   }

   @Override
   public int read(ExtractorInput var1, PositionHolder var2) throws IOException {
      while (true) {
         int var3 = this.parserState;
         if (var3 != 0) {
            if (var3 != 1) {
               if (var3 != 2) {
                  if (this.readSample(var1)) {
                     return 0;
                  }
               } else {
                  this.readEncryptionData(var1);
               }
            } else {
               this.readAtomPayload(var1);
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
      int var6 = this.trackBundles.size();

      for (int var5 = 0; var5 < var6; var5++) {
         ((FragmentedMp4Extractor.TrackBundle)this.trackBundles.valueAt(var5)).resetFragmentInfo();
      }

      this.pendingMetadataSampleInfos.clear();
      this.pendingMetadataSampleBytes = 0;
      this.pendingSeekTimeUs = var3;
      this.containerAtoms.clear();
      this.enterReadingAtomHeaderState();
   }

   @Override
   public boolean sniff(ExtractorInput var1) throws IOException {
      return Sniffer.sniffFragmented(var1);
   }

   @Documented
   @Retention(RetentionPolicy.SOURCE)
   @Target({ElementType.TYPE_USE})
   public @interface Flags {
   }

   private static final class MetadataSampleInfo {
      public final boolean sampleTimeIsRelative;
      public final long sampleTimeUs;
      public final int size;

      public MetadataSampleInfo(long var1, boolean var3, int var4) {
         this.sampleTimeUs = var1;
         this.sampleTimeIsRelative = var3;
         this.size = var4;
      }
   }

   private static final class TrackBundle {
      private static final int SINGLE_SUBSAMPLE_ENCRYPTION_DATA_LENGTH = 8;
      public int currentSampleInTrackRun;
      public int currentSampleIndex;
      public int currentTrackRunIndex;
      private boolean currentlyInFragment;
      private final ParsableByteArray defaultInitializationVector;
      public DefaultSampleValues defaultSampleValues;
      private final ParsableByteArray encryptionSignalByte;
      public int firstSampleToOutputIndex;
      public final TrackFragment fragment;
      public TrackSampleTable moovSampleTable;
      public final TrackOutput output;
      public final ParsableByteArray scratch;

      public TrackBundle(TrackOutput var1, TrackSampleTable var2, DefaultSampleValues var3) {
         this.output = var1;
         this.moovSampleTable = var2;
         this.defaultSampleValues = var3;
         this.fragment = new TrackFragment();
         this.scratch = new ParsableByteArray();
         this.encryptionSignalByte = new ParsableByteArray(1);
         this.defaultInitializationVector = new ParsableByteArray();
         this.reset(var2, var3);
      }

      public int getCurrentSampleFlags() {
         int var1;
         if (!this.currentlyInFragment) {
            var1 = this.moovSampleTable.flags[this.currentSampleIndex];
         } else if (this.fragment.sampleIsSyncFrameTable[this.currentSampleIndex]) {
            var1 = 1;
         } else {
            var1 = 0;
         }

         int var2 = var1;
         if (this.getEncryptionBoxIfEncrypted() != null) {
            var2 = var1 | 1073741824;
         }

         return var2;
      }

      public long getCurrentSampleOffset() {
         long var1;
         if (!this.currentlyInFragment) {
            var1 = this.moovSampleTable.offsets[this.currentSampleIndex];
         } else {
            var1 = this.fragment.trunDataPosition[this.currentTrackRunIndex];
         }

         return var1;
      }

      public long getCurrentSamplePresentationTimeUs() {
         long var1;
         if (!this.currentlyInFragment) {
            var1 = this.moovSampleTable.timestampsUs[this.currentSampleIndex];
         } else {
            var1 = this.fragment.getSamplePresentationTimeUs(this.currentSampleIndex);
         }

         return var1;
      }

      public int getCurrentSampleSize() {
         int var1;
         if (!this.currentlyInFragment) {
            var1 = this.moovSampleTable.sizes[this.currentSampleIndex];
         } else {
            var1 = this.fragment.sampleSizeTable[this.currentSampleIndex];
         }

         return var1;
      }

      public TrackEncryptionBox getEncryptionBoxIfEncrypted() {
         boolean var2 = this.currentlyInFragment;
         Object var5 = null;
         if (!var2) {
            return null;
         } else {
            int var1 = ((DefaultSampleValues)Util.castNonNull(this.fragment.header)).sampleDescriptionIndex;
            TrackEncryptionBox var3;
            if (this.fragment.trackEncryptionBox != null) {
               var3 = this.fragment.trackEncryptionBox;
            } else {
               var3 = this.moovSampleTable.track.getSampleDescriptionEncryptionBox(var1);
            }

            TrackEncryptionBox var4 = (TrackEncryptionBox)var5;
            if (var3 != null) {
               var4 = (TrackEncryptionBox)var5;
               if (var3.isEncrypted) {
                  var4 = var3;
               }
            }

            return var4;
         }
      }

      public boolean next() {
         this.currentSampleIndex++;
         if (!this.currentlyInFragment) {
            return false;
         } else {
            int var1 = this.currentSampleInTrackRun + 1;
            this.currentSampleInTrackRun = var1;
            int[] var3 = this.fragment.trunLength;
            int var2 = this.currentTrackRunIndex;
            if (var1 == var3[var2]) {
               this.currentTrackRunIndex = var2 + 1;
               this.currentSampleInTrackRun = 0;
               return false;
            } else {
               return true;
            }
         }
      }

      public int outputSampleEncryptionData(int var1, int var2) {
         TrackEncryptionBox var8 = this.getEncryptionBoxIfEncrypted();
         if (var8 == null) {
            return 0;
         } else {
            int var3;
            ParsableByteArray var7;
            if (var8.perSampleIvSize != 0) {
               var7 = this.fragment.sampleEncryptionData;
               var3 = var8.perSampleIvSize;
            } else {
               byte[] var15 = (byte[])Util.castNonNull(var8.defaultInitializationVector);
               this.defaultInitializationVector.reset(var15, var15.length);
               var7 = this.defaultInitializationVector;
               var3 = var15.length;
            }

            boolean var6 = this.fragment.sampleHasSubsampleEncryptionTable(this.currentSampleIndex);
            boolean var4;
            if (!var6 && var2 == 0) {
               var4 = false;
            } else {
               var4 = true;
            }

            byte[] var16 = this.encryptionSignalByte.getData();
            short var5;
            if (var4) {
               var5 = 128;
            } else {
               var5 = 0;
            }

            var16[0] = (byte)(var5 | var3);
            this.encryptionSignalByte.setPosition(0);
            this.output.sampleData(this.encryptionSignalByte, 1, 1);
            this.output.sampleData(var7, var3, 1);
            if (!var4) {
               return var3 + 1;
            } else if (!var6) {
               this.scratch.reset(8);
               byte[] var14 = this.scratch.getData();
               var14[0] = 0;
               var14[1] = 1;
               var14[2] = (byte)(var2 >> 8 & 0xFF);
               var14[3] = (byte)(var2 & 0xFF);
               var14[4] = (byte)(var1 >> 24 & 0xFF);
               var14[5] = (byte)(var1 >> 16 & 0xFF);
               var14[6] = (byte)(var1 >> 8 & 0xFF);
               var14[7] = (byte)(var1 & 0xFF);
               this.output.sampleData(this.scratch, 8, 1);
               return var3 + 1 + 8;
            } else {
               ParsableByteArray var17 = this.fragment.sampleEncryptionData;
               var1 = var17.readUnsignedShort();
               var17.skipBytes(-2);
               var1 = var1 * 6 + 2;
               var7 = var17;
               if (var2 != 0) {
                  this.scratch.reset(var1);
                  byte[] var13 = this.scratch.getData();
                  var17.readBytes(var13, 0, var1);
                  var2 = ((var13[2] & 255) << 8 | var13[3] & 255) + var2;
                  var13[2] = (byte)(var2 >> 8 & 0xFF);
                  var13[3] = (byte)(var2 & 0xFF);
                  var7 = this.scratch;
               }

               this.output.sampleData(var7, var1, 1);
               return var3 + 1 + var1;
            }
         }
      }

      public void reset(TrackSampleTable var1, DefaultSampleValues var2) {
         this.moovSampleTable = var1;
         this.defaultSampleValues = var2;
         this.output.format(var1.track.format);
         this.resetFragmentInfo();
      }

      public void resetFragmentInfo() {
         this.fragment.reset();
         this.currentSampleIndex = 0;
         this.currentTrackRunIndex = 0;
         this.currentSampleInTrackRun = 0;
         this.firstSampleToOutputIndex = 0;
         this.currentlyInFragment = false;
      }

      public void seek(long var1) {
         for (int var3 = this.currentSampleIndex; var3 < this.fragment.sampleCount && this.fragment.getSamplePresentationTimeUs(var3) < var1; var3++) {
            if (this.fragment.sampleIsSyncFrameTable[var3]) {
               this.firstSampleToOutputIndex = var3;
            }
         }
      }

      public void skipSampleEncryptionData() {
         TrackEncryptionBox var1 = this.getEncryptionBoxIfEncrypted();
         if (var1 != null) {
            ParsableByteArray var2 = this.fragment.sampleEncryptionData;
            if (var1.perSampleIvSize != 0) {
               var2.skipBytes(var1.perSampleIvSize);
            }

            if (this.fragment.sampleHasSubsampleEncryptionTable(this.currentSampleIndex)) {
               var2.skipBytes(var2.readUnsignedShort() * 6);
            }
         }
      }

      public void updateDrmInitData(DrmInitData var1) {
         TrackEncryptionBox var2 = this.moovSampleTable
            .track
            .getSampleDescriptionEncryptionBox(((DefaultSampleValues)Util.castNonNull(this.fragment.header)).sampleDescriptionIndex);
         String var5;
         if (var2 != null) {
            var5 = var2.schemeType;
         } else {
            var5 = null;
         }

         var1 = var1.copyWithSchemeType(var5);
         Format var4 = this.moovSampleTable.track.format.buildUpon().setDrmInitData(var1).build();
         this.output.format(var4);
      }
   }
}
