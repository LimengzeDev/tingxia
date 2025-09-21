package com.google.android.exoplayer2.extractor.mp4;

import com.google.android.exoplayer2.extractor.ExtractorInput;
import com.google.android.exoplayer2.util.ParsableByteArray;
import java.io.IOException;

final class TrackFragment {
   public long atomPosition;
   public long auxiliaryDataPosition;
   public long dataPosition;
   public boolean definesEncryptionData;
   public DefaultSampleValues header;
   public long nextFragmentDecodeTime;
   public boolean nextFragmentDecodeTimeIncludesMoov;
   public int sampleCount;
   public final ParsableByteArray sampleEncryptionData;
   public boolean sampleEncryptionDataNeedsFill;
   public boolean[] sampleHasSubsampleEncryptionTable;
   public boolean[] sampleIsSyncFrameTable;
   public long[] samplePresentationTimesUs;
   public int[] sampleSizeTable;
   public TrackEncryptionBox trackEncryptionBox;
   public int trunCount;
   public long[] trunDataPosition = new long[0];
   public int[] trunLength = new int[0];

   public TrackFragment() {
      this.sampleSizeTable = new int[0];
      this.samplePresentationTimesUs = new long[0];
      this.sampleIsSyncFrameTable = new boolean[0];
      this.sampleHasSubsampleEncryptionTable = new boolean[0];
      this.sampleEncryptionData = new ParsableByteArray();
   }

   public void fillEncryptionData(ExtractorInput var1) throws IOException {
      var1.readFully(this.sampleEncryptionData.getData(), 0, this.sampleEncryptionData.limit());
      this.sampleEncryptionData.setPosition(0);
      this.sampleEncryptionDataNeedsFill = false;
   }

   public void fillEncryptionData(ParsableByteArray var1) {
      var1.readBytes(this.sampleEncryptionData.getData(), 0, this.sampleEncryptionData.limit());
      this.sampleEncryptionData.setPosition(0);
      this.sampleEncryptionDataNeedsFill = false;
   }

   public long getSamplePresentationTimeUs(int var1) {
      return this.samplePresentationTimesUs[var1];
   }

   public void initEncryptionData(int var1) {
      this.sampleEncryptionData.reset(var1);
      this.definesEncryptionData = true;
      this.sampleEncryptionDataNeedsFill = true;
   }

   public void initTables(int var1, int var2) {
      this.trunCount = var1;
      this.sampleCount = var2;
      if (this.trunLength.length < var1) {
         this.trunDataPosition = new long[var1];
         this.trunLength = new int[var1];
      }

      if (this.sampleSizeTable.length < var2) {
         var1 = var2 * 125 / 100;
         this.sampleSizeTable = new int[var1];
         this.samplePresentationTimesUs = new long[var1];
         this.sampleIsSyncFrameTable = new boolean[var1];
         this.sampleHasSubsampleEncryptionTable = new boolean[var1];
      }
   }

   public void reset() {
      this.trunCount = 0;
      this.nextFragmentDecodeTime = 0L;
      this.nextFragmentDecodeTimeIncludesMoov = false;
      this.definesEncryptionData = false;
      this.sampleEncryptionDataNeedsFill = false;
      this.trackEncryptionBox = null;
   }

   public boolean sampleHasSubsampleEncryptionTable(int var1) {
      boolean var2;
      if (this.definesEncryptionData && this.sampleHasSubsampleEncryptionTable[var1]) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }
}
