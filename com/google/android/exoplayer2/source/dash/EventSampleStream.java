package com.google.android.exoplayer2.source.dash;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.FormatHolder;
import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import com.google.android.exoplayer2.metadata.emsg.EventMessageEncoder;
import com.google.android.exoplayer2.source.SampleStream;
import com.google.android.exoplayer2.source.dash.manifest.EventStream;
import com.google.android.exoplayer2.util.Util;
import java.io.IOException;

final class EventSampleStream implements SampleStream {
   private int currentIndex;
   private final EventMessageEncoder eventMessageEncoder;
   private EventStream eventStream;
   private boolean eventStreamAppendable;
   private long[] eventTimesUs;
   private boolean isFormatSentDownstream;
   private long pendingSeekPositionUs;
   private final Format upstreamFormat;

   public EventSampleStream(EventStream var1, Format var2, boolean var3) {
      this.upstreamFormat = var2;
      this.eventStream = var1;
      this.eventMessageEncoder = new EventMessageEncoder();
      this.pendingSeekPositionUs = -9223372036854775807L;
      this.eventTimesUs = var1.presentationTimesUs;
      this.updateEventStream(var1, var3);
   }

   public String eventStreamId() {
      return this.eventStream.id();
   }

   @Override
   public boolean isReady() {
      return true;
   }

   @Override
   public void maybeThrowError() throws IOException {
   }

   @Override
   public int readData(FormatHolder var1, DecoderInputBuffer var2, int var3) {
      int var5 = this.currentIndex;
      boolean var4;
      if (var5 == this.eventTimesUs.length) {
         var4 = true;
      } else {
         var4 = false;
      }

      if (var4 && !this.eventStreamAppendable) {
         var2.setFlags(4);
         return -4;
      } else if ((var3 & 2) != 0 || !this.isFormatSentDownstream) {
         var1.format = this.upstreamFormat;
         this.isFormatSentDownstream = true;
         return -5;
      } else if (var4) {
         return -3;
      } else {
         if ((var3 & 1) == 0) {
            this.currentIndex = var5 + 1;
         }

         if ((var3 & 4) == 0) {
            byte[] var6 = this.eventMessageEncoder.encode(this.eventStream.events[var5]);
            var2.ensureSpaceForWrite(var6.length);
            var2.data.put(var6);
         }

         var2.timeUs = this.eventTimesUs[var5];
         var2.setFlags(1);
         return -4;
      }
   }

   public void seekToUs(long var1) {
      long[] var5 = this.eventTimesUs;
      boolean var3 = true;
      int var4 = Util.binarySearchCeil(var5, var1, true, false);
      this.currentIndex = var4;
      if (!this.eventStreamAppendable || var4 != this.eventTimesUs.length) {
         var3 = false;
      }

      if (!var3) {
         var1 = -9223372036854775807L;
      }

      this.pendingSeekPositionUs = var1;
   }

   @Override
   public int skipData(long var1) {
      int var3 = Math.max(this.currentIndex, Util.binarySearchCeil(this.eventTimesUs, var1, true, false));
      int var4 = this.currentIndex;
      this.currentIndex = var3;
      return var3 - var4;
   }

   public void updateEventStream(EventStream var1, boolean var2) {
      int var3 = this.currentIndex;
      long var4;
      if (var3 == 0) {
         var4 = -9223372036854775807L;
      } else {
         var4 = this.eventTimesUs[var3 - 1];
      }

      this.eventStreamAppendable = var2;
      this.eventStream = var1;
      long[] var8 = var1.presentationTimesUs;
      this.eventTimesUs = var8;
      long var6 = this.pendingSeekPositionUs;
      if (var6 != -9223372036854775807L) {
         this.seekToUs(var6);
      } else if (var4 != -9223372036854775807L) {
         this.currentIndex = Util.binarySearchCeil(var8, var4, false, false);
      }
   }
}
