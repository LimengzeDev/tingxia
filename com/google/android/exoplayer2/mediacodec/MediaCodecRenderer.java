package com.google.android.exoplayer2.mediacodec;

import android.media.MediaCrypto;
import android.media.MediaCryptoException;
import android.media.MediaFormat;
import android.media.MediaCodec.BufferInfo;
import android.media.MediaCodec.CodecException;
import android.media.MediaCodec.CryptoException;
import android.media.metrics.LogSessionId;
import android.os.Bundle;
import android.os.SystemClock;
import com.google.android.exoplayer2.BaseRenderer;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.FormatHolder;
import com.google.android.exoplayer2.analytics.PlayerId;
import com.google.android.exoplayer2.decoder.CryptoConfig;
import com.google.android.exoplayer2.decoder.DecoderCounters;
import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import com.google.android.exoplayer2.decoder.DecoderReuseEvaluation;
import com.google.android.exoplayer2.drm.DrmSession;
import com.google.android.exoplayer2.drm.DrmSession$-CC;
import com.google.android.exoplayer2.drm.FrameworkCryptoConfig;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.NalUnitUtil;
import com.google.android.exoplayer2.util.TimedValueQueue;
import com.google.android.exoplayer2.util.TraceUtil;
import com.google.android.exoplayer2.util.Util;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;

public abstract class MediaCodecRenderer extends BaseRenderer {
   private static final byte[] ADAPTATION_WORKAROUND_BUFFER = new byte[]{
      0,
      0,
      1,
      103,
      66,
      -64,
      11,
      -38,
      37,
      -112,
      0,
      0,
      1,
      104,
      -50,
      15,
      19,
      32,
      0,
      0,
      1,
      101,
      -120,
      -124,
      13,
      -50,
      113,
      24,
      -96,
      0,
      47,
      -65,
      28,
      49,
      -61,
      39,
      93,
      120
   };
   private static final int ADAPTATION_WORKAROUND_MODE_ALWAYS = 2;
   private static final int ADAPTATION_WORKAROUND_MODE_NEVER = 0;
   private static final int ADAPTATION_WORKAROUND_MODE_SAME_RESOLUTION = 1;
   private static final int ADAPTATION_WORKAROUND_SLICE_WIDTH_HEIGHT = 32;
   protected static final float CODEC_OPERATING_RATE_UNSET = -1.0F;
   private static final int DRAIN_ACTION_FLUSH = 1;
   private static final int DRAIN_ACTION_FLUSH_AND_UPDATE_DRM_SESSION = 2;
   private static final int DRAIN_ACTION_NONE = 0;
   private static final int DRAIN_ACTION_REINITIALIZE = 3;
   private static final int DRAIN_STATE_NONE = 0;
   private static final int DRAIN_STATE_SIGNAL_END_OF_STREAM = 1;
   private static final int DRAIN_STATE_WAIT_END_OF_STREAM = 2;
   private static final long MAX_CODEC_HOTSWAP_TIME_MS = 1000L;
   private static final int MAX_PENDING_OUTPUT_STREAM_OFFSET_COUNT = 10;
   private static final int RECONFIGURATION_STATE_NONE = 0;
   private static final int RECONFIGURATION_STATE_QUEUE_PENDING = 2;
   private static final int RECONFIGURATION_STATE_WRITE_PENDING = 1;
   private static final String TAG = "MediaCodecRenderer";
   private final float assumedMinimumCodecOperatingRate;
   private ArrayDeque<MediaCodecInfo> availableCodecInfos;
   private final DecoderInputBuffer buffer;
   private final BatchBuffer bypassBatchBuffer;
   private boolean bypassDrainAndReinitialize;
   private boolean bypassEnabled;
   private final DecoderInputBuffer bypassSampleBuffer;
   private boolean bypassSampleBufferPending;
   private C2Mp3TimestampTracker c2Mp3TimestampTracker;
   private MediaCodecAdapter codec;
   private int codecAdaptationWorkaroundMode;
   private final MediaCodecAdapter.Factory codecAdapterFactory;
   private int codecDrainAction;
   private int codecDrainState;
   private DrmSession codecDrmSession;
   private boolean codecHasOutputMediaFormat;
   private long codecHotswapDeadlineMs;
   private MediaCodecInfo codecInfo;
   private Format codecInputFormat;
   private boolean codecNeedsAdaptationWorkaroundBuffer;
   private boolean codecNeedsDiscardToSpsWorkaround;
   private boolean codecNeedsEosBufferTimestampWorkaround;
   private boolean codecNeedsEosFlushWorkaround;
   private boolean codecNeedsEosOutputExceptionWorkaround;
   private boolean codecNeedsEosPropagation;
   private boolean codecNeedsFlushWorkaround;
   private boolean codecNeedsMonoChannelCountWorkaround;
   private boolean codecNeedsSosFlushWorkaround;
   private float codecOperatingRate;
   private MediaFormat codecOutputMediaFormat;
   private boolean codecOutputMediaFormatChanged;
   private boolean codecReceivedBuffers;
   private boolean codecReceivedEos;
   private int codecReconfigurationState;
   private boolean codecReconfigured;
   private float currentPlaybackSpeed;
   private final ArrayList<Long> decodeOnlyPresentationTimestamps;
   protected DecoderCounters decoderCounters;
   private final boolean enableDecoderFallback;
   private final TimedValueQueue<Format> formatQueue;
   private Format inputFormat;
   private int inputIndex;
   private boolean inputStreamEnded;
   private boolean isDecodeOnlyOutputBuffer;
   private boolean isLastOutputBuffer;
   private long largestQueuedPresentationTimeUs;
   private long lastBufferInStreamPresentationTimeUs;
   private final MediaCodecSelector mediaCodecSelector;
   private MediaCrypto mediaCrypto;
   private boolean mediaCryptoRequiresSecureDecoder;
   private final DecoderInputBuffer noDataBuffer;
   private ByteBuffer outputBuffer;
   private final BufferInfo outputBufferInfo;
   private Format outputFormat;
   private int outputIndex;
   private boolean outputStreamEnded;
   private long outputStreamOffsetUs;
   private long outputStreamStartPositionUs;
   private boolean pendingOutputEndOfStream;
   private int pendingOutputStreamOffsetCount;
   private final long[] pendingOutputStreamOffsetsUs;
   private final long[] pendingOutputStreamStartPositionsUs;
   private final long[] pendingOutputStreamSwitchTimesUs;
   private ExoPlaybackException pendingPlaybackException;
   private MediaCodecRenderer.DecoderInitializationException preferredDecoderInitializationException;
   private long renderTimeLimitMs;
   private boolean shouldSkipAdaptationWorkaroundOutputBuffer;
   private DrmSession sourceDrmSession;
   private float targetPlaybackSpeed;
   private boolean waitingForFirstSampleInFormat;

   public MediaCodecRenderer(int var1, MediaCodecAdapter.Factory var2, MediaCodecSelector var3, boolean var4, float var5) {
      super(var1);
      this.codecAdapterFactory = var2;
      this.mediaCodecSelector = (MediaCodecSelector)Assertions.checkNotNull(var3);
      this.enableDecoderFallback = var4;
      this.assumedMinimumCodecOperatingRate = var5;
      this.noDataBuffer = DecoderInputBuffer.newNoDataInstance();
      this.buffer = new DecoderInputBuffer(0);
      this.bypassSampleBuffer = new DecoderInputBuffer(2);
      BatchBuffer var6 = new BatchBuffer();
      this.bypassBatchBuffer = var6;
      this.formatQueue = new TimedValueQueue();
      this.decodeOnlyPresentationTimestamps = new ArrayList<>();
      this.outputBufferInfo = new BufferInfo();
      this.currentPlaybackSpeed = 1.0F;
      this.targetPlaybackSpeed = 1.0F;
      this.renderTimeLimitMs = -9223372036854775807L;
      this.pendingOutputStreamStartPositionsUs = new long[10];
      this.pendingOutputStreamOffsetsUs = new long[10];
      this.pendingOutputStreamSwitchTimesUs = new long[10];
      this.outputStreamStartPositionUs = -9223372036854775807L;
      this.outputStreamOffsetUs = -9223372036854775807L;
      var6.ensureSpaceForWrite(0);
      var6.data.order(ByteOrder.nativeOrder());
      this.codecOperatingRate = -1.0F;
      this.codecAdaptationWorkaroundMode = 0;
      this.codecReconfigurationState = 0;
      this.inputIndex = -1;
      this.outputIndex = -1;
      this.codecHotswapDeadlineMs = -9223372036854775807L;
      this.largestQueuedPresentationTimeUs = -9223372036854775807L;
      this.lastBufferInStreamPresentationTimeUs = -9223372036854775807L;
      this.codecDrainState = 0;
      this.codecDrainAction = 0;
   }

   private void bypassRead() throws ExoPlaybackException {
      Assertions.checkState(this.inputStreamEnded ^ true);
      FormatHolder var3 = this.getFormatHolder();
      this.bypassSampleBuffer.clear();

      do {
         this.bypassSampleBuffer.clear();
         int var1 = this.readSource(var3, this.bypassSampleBuffer, 0);
         if (var1 == -5) {
            this.onInputFormatChanged(var3);
            return;
         }

         if (var1 != -4) {
            if (var1 == -3) {
               return;
            }

            throw new IllegalStateException();
         }

         if (this.bypassSampleBuffer.isEndOfStream()) {
            this.inputStreamEnded = true;
            return;
         }

         if (this.waitingForFirstSampleInFormat) {
            Format var2 = (Format)Assertions.checkNotNull(this.inputFormat);
            this.outputFormat = var2;
            this.onOutputFormatChanged(var2, null);
            this.waitingForFirstSampleInFormat = false;
         }

         this.bypassSampleBuffer.flip();
      } while (this.bypassBatchBuffer.append(this.bypassSampleBuffer));

      this.bypassSampleBufferPending = true;
   }

   private boolean bypassRender(long var1, long var3) throws ExoPlaybackException {
      Assertions.checkState(this.outputStreamEnded ^ true);
      if (this.bypassBatchBuffer.hasSamples()) {
         if (!this.processOutputBuffer(
            var1,
            var3,
            null,
            this.bypassBatchBuffer.data,
            this.outputIndex,
            0,
            this.bypassBatchBuffer.getSampleCount(),
            this.bypassBatchBuffer.getFirstSampleTimeUs(),
            this.bypassBatchBuffer.isDecodeOnly(),
            this.bypassBatchBuffer.isEndOfStream(),
            this.outputFormat
         )) {
            return false;
         }

         this.onProcessedOutputBuffer(this.bypassBatchBuffer.getLastSampleTimeUs());
         this.bypassBatchBuffer.clear();
      }

      if (this.inputStreamEnded) {
         this.outputStreamEnded = true;
         return false;
      } else {
         if (this.bypassSampleBufferPending) {
            Assertions.checkState(this.bypassBatchBuffer.append(this.bypassSampleBuffer));
            this.bypassSampleBufferPending = false;
         }

         if (this.bypassDrainAndReinitialize) {
            if (this.bypassBatchBuffer.hasSamples()) {
               return true;
            }

            this.disableBypass();
            this.bypassDrainAndReinitialize = false;
            this.maybeInitCodecOrBypass();
            if (!this.bypassEnabled) {
               return false;
            }
         }

         this.bypassRead();
         if (this.bypassBatchBuffer.hasSamples()) {
            this.bypassBatchBuffer.flip();
         }

         boolean var5;
         if (!this.bypassBatchBuffer.hasSamples() && !this.inputStreamEnded && !this.bypassDrainAndReinitialize) {
            var5 = false;
         } else {
            var5 = true;
         }

         return var5;
      }
   }

   private int codecAdaptationWorkaroundMode(String var1) {
      if (Util.SDK_INT > 25
         || !"OMX.Exynos.avc.dec.secure".equals(var1)
         || !Util.MODEL.startsWith("SM-T585") && !Util.MODEL.startsWith("SM-A510") && !Util.MODEL.startsWith("SM-A520") && !Util.MODEL.startsWith("SM-J700")) {
         return Util.SDK_INT >= 24
               || !"OMX.Nvidia.h264.decode".equals(var1) && !"OMX.Nvidia.h264.decode.secure".equals(var1)
               || !"flounder".equals(Util.DEVICE) && !"flounder_lte".equals(Util.DEVICE) && !"grouper".equals(Util.DEVICE) && !"tilapia".equals(Util.DEVICE)
            ? 0
            : 1;
      } else {
         return 2;
      }
   }

   private static boolean codecNeedsDiscardToSpsWorkaround(String var0, Format var1) {
      boolean var2;
      if (Util.SDK_INT < 21 && var1.initializationData.isEmpty() && "OMX.MTK.VIDEO.DECODER.AVC".equals(var0)) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   private static boolean codecNeedsEosBufferTimestampWorkaround(String var0) {
      boolean var1;
      if (Util.SDK_INT >= 21
         || !"OMX.SEC.mp3.dec".equals(var0)
         || !"samsung".equals(Util.MANUFACTURER)
         || !Util.DEVICE.startsWith("baffin")
            && !Util.DEVICE.startsWith("grand")
            && !Util.DEVICE.startsWith("fortuna")
            && !Util.DEVICE.startsWith("gprimelte")
            && !Util.DEVICE.startsWith("j2y18lte")
            && !Util.DEVICE.startsWith("ms01")) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   private static boolean codecNeedsEosFlushWorkaround(String var0) {
      boolean var1;
      if ((Util.SDK_INT > 23 || !"OMX.google.vorbis.decoder".equals(var0))
         && (
            Util.SDK_INT > 19
               || !"hb2000".equals(Util.DEVICE) && !"stvm8".equals(Util.DEVICE)
               || !"OMX.amlogic.avc.decoder.awesome".equals(var0) && !"OMX.amlogic.avc.decoder.awesome.secure".equals(var0)
         )) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   private static boolean codecNeedsEosOutputExceptionWorkaround(String var0) {
      boolean var1;
      if (Util.SDK_INT == 21 && "OMX.google.aac.decoder".equals(var0)) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   private static boolean codecNeedsEosPropagationWorkaround(MediaCodecInfo var0) {
      String var2 = var0.name;
      boolean var1;
      if ((Util.SDK_INT > 25 || !"OMX.rk.video_decoder.avc".equals(var2))
         && (Util.SDK_INT > 17 || !"OMX.allwinner.video.decoder.avc".equals(var2))
         && (Util.SDK_INT > 29 || !"OMX.broadcom.video_decoder.tunnel".equals(var2) && !"OMX.broadcom.video_decoder.tunnel.secure".equals(var2))
         && (!"Amazon".equals(Util.MANUFACTURER) || !"AFTS".equals(Util.MODEL) || !var0.secure)) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   private static boolean codecNeedsFlushWorkaround(String var0) {
      boolean var1;
      if (Util.SDK_INT < 18
         || Util.SDK_INT == 18 && ("OMX.SEC.avc.dec".equals(var0) || "OMX.SEC.avc.dec.secure".equals(var0))
         || Util.SDK_INT == 19 && Util.MODEL.startsWith("SM-G800") && ("OMX.Exynos.avc.dec".equals(var0) || "OMX.Exynos.avc.dec.secure".equals(var0))) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   private static boolean codecNeedsMonoChannelCountWorkaround(String var0, Format var1) {
      int var2 = Util.SDK_INT;
      boolean var3 = true;
      if (var2 > 18 || var1.channelCount != 1 || !"OMX.MTK.AUDIO.DECODER.MP3".equals(var0)) {
         var3 = false;
      }

      return var3;
   }

   private static boolean codecNeedsSosFlushWorkaround(String var0) {
      boolean var1;
      if (Util.SDK_INT == 29 && "c2.android.aac.decoder".equals(var0)) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   private void disableBypass() {
      this.bypassDrainAndReinitialize = false;
      this.bypassBatchBuffer.clear();
      this.bypassSampleBuffer.clear();
      this.bypassSampleBufferPending = false;
      this.bypassEnabled = false;
   }

   private boolean drainAndFlushCodec() {
      if (this.codecReceivedBuffers) {
         this.codecDrainState = 1;
         if (this.codecNeedsFlushWorkaround || this.codecNeedsEosFlushWorkaround) {
            this.codecDrainAction = 3;
            return false;
         }

         this.codecDrainAction = 1;
      }

      return true;
   }

   private void drainAndReinitializeCodec() throws ExoPlaybackException {
      if (this.codecReceivedBuffers) {
         this.codecDrainState = 1;
         this.codecDrainAction = 3;
      } else {
         this.reinitializeCodec();
      }
   }

   private boolean drainAndUpdateCodecDrmSessionV23() throws ExoPlaybackException {
      if (this.codecReceivedBuffers) {
         this.codecDrainState = 1;
         if (this.codecNeedsFlushWorkaround || this.codecNeedsEosFlushWorkaround) {
            this.codecDrainAction = 3;
            return false;
         }

         this.codecDrainAction = 2;
      } else {
         this.updateDrmSessionV23();
      }

      return true;
   }

   private boolean drainOutputBuffer(long var1, long var3) throws ExoPlaybackException {
      if (!this.hasOutputBuffer()) {
         int var5;
         if (this.codecNeedsEosOutputExceptionWorkaround && this.codecReceivedEos) {
            try {
               var5 = this.codec.dequeueOutputBufferIndex(this.outputBufferInfo);
            } catch (IllegalStateException var14) {
               this.processEndOfStream();
               if (this.outputStreamEnded) {
                  this.releaseCodec();
               }

               return false;
            }
         } else {
            var5 = this.codec.dequeueOutputBufferIndex(this.outputBufferInfo);
         }

         if (var5 < 0) {
            if (var5 == -2) {
               this.processOutputMediaFormatChanged();
               return true;
            }

            if (this.codecNeedsEosPropagation && (this.inputStreamEnded || this.codecDrainState == 2)) {
               this.processEndOfStream();
            }

            return false;
         }

         if (this.shouldSkipAdaptationWorkaroundOutputBuffer) {
            this.shouldSkipAdaptationWorkaroundOutputBuffer = false;
            this.codec.releaseOutputBuffer(var5, false);
            return true;
         }

         if (this.outputBufferInfo.size == 0 && (this.outputBufferInfo.flags & 4) != 0) {
            this.processEndOfStream();
            return false;
         }

         this.outputIndex = var5;
         ByteBuffer var11 = this.codec.getOutputBuffer(var5);
         this.outputBuffer = var11;
         if (var11 != null) {
            ((Buffer)var11).position(this.outputBufferInfo.offset);
            ((Buffer)this.outputBuffer).limit(this.outputBufferInfo.offset + this.outputBufferInfo.size);
         }

         if (this.codecNeedsEosBufferTimestampWorkaround && this.outputBufferInfo.presentationTimeUs == 0L && (this.outputBufferInfo.flags & 4) != 0) {
            long var9 = this.largestQueuedPresentationTimeUs;
            if (var9 != -9223372036854775807L) {
               this.outputBufferInfo.presentationTimeUs = var9;
            }
         }

         this.isDecodeOnlyOutputBuffer = this.isDecodeOnlyBuffer(this.outputBufferInfo.presentationTimeUs);
         boolean var7;
         if (this.lastBufferInStreamPresentationTimeUs == this.outputBufferInfo.presentationTimeUs) {
            var7 = true;
         } else {
            var7 = false;
         }

         this.isLastOutputBuffer = var7;
         this.updateOutputFormatForTime(this.outputBufferInfo.presentationTimeUs);
      }

      boolean var19;
      label106:
      if (this.codecNeedsEosOutputExceptionWorkaround && this.codecReceivedEos) {
         label103: {
            int var6;
            boolean var8;
            ByteBuffer var12;
            Format var13;
            int var17;
            long var21;
            MediaCodecAdapter var22;
            try {
               var22 = this.codec;
               var12 = this.outputBuffer;
               var6 = this.outputIndex;
               var17 = this.outputBufferInfo.flags;
               var21 = this.outputBufferInfo.presentationTimeUs;
               var8 = this.isDecodeOnlyOutputBuffer;
               var19 = this.isLastOutputBuffer;
               var13 = this.outputFormat;
            } catch (IllegalStateException var16) {
               break label103;
            }

            try {
               var19 = this.processOutputBuffer(var1, var3, var22, var12, var6, var17, 1, var21, var8, var19, var13);
               break label106;
            } catch (IllegalStateException var15) {
            }
         }

         this.processEndOfStream();
         if (this.outputStreamEnded) {
            this.releaseCodec();
         }

         return false;
      } else {
         var19 = this.processOutputBuffer(
            var1,
            var3,
            this.codec,
            this.outputBuffer,
            this.outputIndex,
            this.outputBufferInfo.flags,
            1,
            this.outputBufferInfo.presentationTimeUs,
            this.isDecodeOnlyOutputBuffer,
            this.isLastOutputBuffer,
            this.outputFormat
         );
      }

      if (var19) {
         this.onProcessedOutputBuffer(this.outputBufferInfo.presentationTimeUs);
         boolean var18;
         if ((this.outputBufferInfo.flags & 4) != 0) {
            var18 = true;
         } else {
            var18 = false;
         }

         this.resetOutputBuffer();
         if (!var18) {
            return true;
         }

         this.processEndOfStream();
      }

      return false;
   }

   private boolean drmNeedsCodecReinitialization(MediaCodecInfo var1, Format var2, DrmSession var3, DrmSession var4) throws ExoPlaybackException {
      if (var3 == var4) {
         return false;
      } else {
         if (var4 != null && var3 != null) {
            if (Util.SDK_INT < 23) {
               return true;
            }

            if (!C.PLAYREADY_UUID.equals(var3.getSchemeUuid()) && !C.PLAYREADY_UUID.equals(var4.getSchemeUuid())) {
               FrameworkCryptoConfig var6 = this.getFrameworkCryptoConfig(var4);
               if (var6 == null) {
                  return true;
               }

               boolean var5;
               if (var6.forceAllowInsecureDecoderComponents) {
                  var5 = false;
               } else {
                  var5 = var4.requiresSecureDecoder(var2.sampleMimeType);
               }

               if (!var1.secure && var5) {
                  return true;
               }

               return false;
            }
         }

         return true;
      }
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   private boolean feedInputBuffer() throws ExoPlaybackException {
      if (this.codec != null) {
         int var1 = this.codecDrainState;
         if (var1 != 2 && !this.inputStreamEnded) {
            if (var1 == 0 && this.shouldReinitCodec()) {
               this.drainAndReinitializeCodec();
            }

            if (this.inputIndex < 0) {
               var1 = this.codec.dequeueInputBufferIndex();
               this.inputIndex = var1;
               if (var1 < 0) {
                  return false;
               }

               this.buffer.data = this.codec.getInputBuffer(var1);
               this.buffer.clear();
            }

            if (this.codecDrainState == 1) {
               if (!this.codecNeedsEosPropagation) {
                  this.codecReceivedEos = true;
                  this.codec.queueInputBuffer(this.inputIndex, 0, 0, 0L, 4);
                  this.resetInputBuffer();
               }

               this.codecDrainState = 2;
               return false;
            }

            if (this.codecNeedsAdaptationWorkaroundBuffer) {
               this.codecNeedsAdaptationWorkaroundBuffer = false;
               ByteBuffer var7 = this.buffer.data;
               byte[] var22 = ADAPTATION_WORKAROUND_BUFFER;
               var7.put(var22);
               this.codec.queueInputBuffer(this.inputIndex, 0, var22.length, 0L, 0);
               this.resetInputBuffer();
               this.codecReceivedBuffers = true;
               return true;
            }

            if (this.codecReconfigurationState == 1) {
               for (int var15 = 0; var15 < this.codecInputFormat.initializationData.size(); var15++) {
                  byte[] var6 = this.codecInputFormat.initializationData.get(var15);
                  this.buffer.data.put(var6);
               }

               this.codecReconfigurationState = 2;
            }

            int var2 = this.buffer.data.position();
            FormatHolder var17 = this.getFormatHolder();

            try {
               var1 = this.readSource(var17, this.buffer, 0);
            } catch (DecoderInputBuffer.InsufficientCapacityException var8) {
               this.onCodecError(var8);
               this.readSourceOmittingSampleData(0);
               this.flushCodec();
               return true;
            }

            if (this.hasReadStreamToEnd()) {
               this.lastBufferInStreamPresentationTimeUs = this.largestQueuedPresentationTimeUs;
            }

            if (var1 == -3) {
               return false;
            }

            if (var1 == -5) {
               if (this.codecReconfigurationState == 2) {
                  this.buffer.clear();
                  this.codecReconfigurationState = 1;
               }

               this.onInputFormatChanged(var17);
               return true;
            }

            if (this.buffer.isEndOfStream()) {
               if (this.codecReconfigurationState == 2) {
                  this.buffer.clear();
                  this.codecReconfigurationState = 1;
               }

               this.inputStreamEnded = true;
               if (!this.codecReceivedBuffers) {
                  this.processEndOfStream();
                  return false;
               }

               CryptoException var23;
               label120: {
                  label119: {
                     try {
                        if (this.codecNeedsEosPropagation) {
                           break label119;
                        }
                     } catch (CryptoException var11) {
                        var23 = var11;
                        boolean var25 = false;
                        break label120;
                     }

                     try {
                        this.codecReceivedEos = true;
                        this.codec.queueInputBuffer(this.inputIndex, 0, 0, 0L, 4);
                        this.resetInputBuffer();
                     } catch (CryptoException var10) {
                        var23 = var10;
                        boolean var26 = false;
                        break label120;
                     }
                  }

                  try {
                     return false;
                  } catch (CryptoException var9) {
                     var23 = var9;
                     boolean var27 = false;
                  }
               }

               CryptoException var21 = var23;
               throw this.createRendererException(var21, this.inputFormat, Util.getErrorCodeForMediaDrmErrorCode(var21.getErrorCode()));
            }

            if (!this.codecReceivedBuffers && !this.buffer.isKeyFrame()) {
               this.buffer.clear();
               if (this.codecReconfigurationState == 2) {
                  this.codecReconfigurationState = 1;
               }

               return true;
            }

            boolean var5 = this.buffer.isEncrypted();
            if (var5) {
               this.buffer.cryptoInfo.increaseClearDataFirstSubSampleBy(var2);
            }

            if (this.codecNeedsDiscardToSpsWorkaround && !var5) {
               NalUnitUtil.discardToSps(this.buffer.data);
               if (this.buffer.data.position() == 0) {
                  return true;
               }

               this.codecNeedsDiscardToSpsWorkaround = false;
            }

            long var3 = this.buffer.timeUs;
            C2Mp3TimestampTracker var18 = this.c2Mp3TimestampTracker;
            if (var18 != null) {
               var3 = var18.updateAndGetPresentationTimeUs(this.inputFormat, this.buffer);
               this.largestQueuedPresentationTimeUs = Math.max(
                  this.largestQueuedPresentationTimeUs, this.c2Mp3TimestampTracker.getLastOutputBufferPresentationTimeUs(this.inputFormat)
               );
            }

            if (this.buffer.isDecodeOnly()) {
               this.decodeOnlyPresentationTimestamps.add(var3);
            }

            if (this.waitingForFirstSampleInFormat) {
               this.formatQueue.add(var3, this.inputFormat);
               this.waitingForFirstSampleInFormat = false;
            }

            this.largestQueuedPresentationTimeUs = Math.max(this.largestQueuedPresentationTimeUs, var3);
            this.buffer.flip();
            if (this.buffer.hasSupplementalData()) {
               this.handleInputBufferSupplementalData(this.buffer);
            }

            label131: {
               this.onQueueInputBuffer(this.buffer);
               CryptoException var10000;
               if (var5) {
                  try {
                     this.codec.queueSecureInputBuffer(this.inputIndex, 0, this.buffer.cryptoInfo, var3, 0);
                     break label131;
                  } catch (CryptoException var12) {
                     var10000 = var12;
                     boolean var10001 = false;
                  }
               } else {
                  try {
                     this.codec.queueInputBuffer(this.inputIndex, 0, this.buffer.data.limit(), var3, 0);
                     break label131;
                  } catch (CryptoException var13) {
                     var10000 = var13;
                     boolean var24 = false;
                  }
               }

               CryptoException var19 = var10000;
               throw this.createRendererException(var19, this.inputFormat, Util.getErrorCodeForMediaDrmErrorCode(var19.getErrorCode()));
            }

            this.resetInputBuffer();
            this.codecReceivedBuffers = true;
            this.codecReconfigurationState = 0;
            DecoderCounters var20 = this.decoderCounters;
            var20.queuedInputBufferCount++;
            return true;
         }
      }

      return false;
   }

   private void flushCodec() {
      try {
         this.codec.flush();
      } finally {
         this.resetCodecStateForFlush();
      }
   }

   private List<MediaCodecInfo> getAvailableCodecInfos(boolean var1) throws MediaCodecUtil.DecoderQueryException {
      List var3 = this.getDecoderInfos(this.mediaCodecSelector, this.inputFormat, var1);
      List var2 = var3;
      if (var3.isEmpty()) {
         var2 = var3;
         if (var1) {
            var3 = this.getDecoderInfos(this.mediaCodecSelector, this.inputFormat, false);
            var2 = var3;
            if (!var3.isEmpty()) {
               String var5 = this.inputFormat.sampleMimeType;
               String var4 = String.valueOf(var3);
               StringBuilder var6 = new StringBuilder(String.valueOf(var5).length() + 99 + String.valueOf(var4).length());
               var6.append("Drm session requires secure decoder for ");
               var6.append(var5);
               var6.append(", but no secure decoder available. Trying to proceed with ");
               var6.append(var4);
               var6.append(".");
               Log.w("MediaCodecRenderer", var6.toString());
               var2 = var3;
            }
         }
      }

      return var2;
   }

   private FrameworkCryptoConfig getFrameworkCryptoConfig(DrmSession var1) throws ExoPlaybackException {
      CryptoConfig var3 = var1.getCryptoConfig();
      if (var3 != null && !(var3 instanceof FrameworkCryptoConfig)) {
         String var4 = String.valueOf(var3);
         StringBuilder var2 = new StringBuilder(String.valueOf(var4).length() + 43);
         var2.append("Expecting FrameworkCryptoConfig but found: ");
         var2.append(var4);
         throw this.createRendererException(new IllegalArgumentException(var2.toString()), this.inputFormat, 6001);
      } else {
         return (FrameworkCryptoConfig)var3;
      }
   }

   private boolean hasOutputBuffer() {
      boolean var1;
      if (this.outputIndex >= 0) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   private void initBypass(Format var1) {
      this.disableBypass();
      String var2 = var1.sampleMimeType;
      if (!"audio/mp4a-latm".equals(var2) && !"audio/mpeg".equals(var2) && !"audio/opus".equals(var2)) {
         this.bypassBatchBuffer.setMaxSampleCount(1);
      } else {
         this.bypassBatchBuffer.setMaxSampleCount(32);
      }

      this.bypassEnabled = true;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private void initCodec(MediaCodecInfo var1, MediaCrypto var2) throws Exception {
      String var12 = var1.name;
      int var5 = Util.SDK_INT;
      float var4 = -1.0F;
      float var3;
      if (var5 < 23) {
         var3 = -1.0F;
      } else {
         var3 = this.getCodecOperatingRateV23(this.targetPlaybackSpeed, this.inputFormat, this.getStreamFormats());
      }

      if (var3 <= this.assumedMinimumCodecOperatingRate) {
         var3 = var4;
      }

      long var8 = SystemClock.elapsedRealtime();
      MediaCodecAdapter.Configuration var13 = this.getMediaCodecConfiguration(var1, this.inputFormat, var2, var3);
      if (Util.SDK_INT >= 31) {
         MediaCodecRenderer.Api31.setLogSessionIdToMediaCodecFormat(var13, this.getPlayerId());
      }

      label184: {
         Throwable var10000;
         label191: {
            label181: {
               try {
                  String var28 = String.valueOf(var12);
                  if (var28.length() != 0) {
                     var29 = "createCodec:".concat(var28);
                     break label181;
                  }
               } catch (Throwable var25) {
                  var10000 = var25;
                  boolean var10001 = false;
                  break label191;
               }

               try {
                  var29 = new String("createCodec:");
               } catch (Throwable var24) {
                  var10000 = var24;
                  boolean var32 = false;
                  break label191;
               }
            }

            label172:
            try {
               TraceUtil.beginSection(var29);
               this.codec = this.codecAdapterFactory.createAdapter(var13);
               break label184;
            } catch (Throwable var23) {
               var10000 = var23;
               boolean var33 = false;
               break label172;
            }
         }

         Throwable var26 = var10000;
         TraceUtil.endSection();
         throw var26;
      }

      TraceUtil.endSection();
      long var6 = SystemClock.elapsedRealtime();
      this.codecInfo = var1;
      this.codecOperatingRate = var3;
      this.codecInputFormat = this.inputFormat;
      this.codecAdaptationWorkaroundMode = this.codecAdaptationWorkaroundMode(var12);
      this.codecNeedsDiscardToSpsWorkaround = codecNeedsDiscardToSpsWorkaround(var12, this.codecInputFormat);
      this.codecNeedsFlushWorkaround = codecNeedsFlushWorkaround(var12);
      this.codecNeedsSosFlushWorkaround = codecNeedsSosFlushWorkaround(var12);
      this.codecNeedsEosFlushWorkaround = codecNeedsEosFlushWorkaround(var12);
      this.codecNeedsEosOutputExceptionWorkaround = codecNeedsEosOutputExceptionWorkaround(var12);
      this.codecNeedsEosBufferTimestampWorkaround = codecNeedsEosBufferTimestampWorkaround(var12);
      this.codecNeedsMonoChannelCountWorkaround = codecNeedsMonoChannelCountWorkaround(var12, this.codecInputFormat);
      boolean var10 = codecNeedsEosPropagationWorkaround(var1);
      boolean var11 = false;
      if (!var10 && !this.getCodecNeedsEosPropagation()) {
         var10 = false;
      } else {
         var10 = true;
      }

      this.codecNeedsEosPropagation = var10;
      if (this.codec.needsReconfiguration()) {
         this.codecReconfigured = true;
         this.codecReconfigurationState = 1;
         var10 = var11;
         if (this.codecAdaptationWorkaroundMode != 0) {
            var10 = true;
         }

         this.codecNeedsAdaptationWorkaroundBuffer = var10;
      }

      if ("c2.android.mp3.decoder".equals(var1.name)) {
         this.c2Mp3TimestampTracker = new C2Mp3TimestampTracker();
      }

      if (this.getState() == 2) {
         this.codecHotswapDeadlineMs = SystemClock.elapsedRealtime() + 1000L;
      }

      DecoderCounters var27 = this.decoderCounters;
      var27.decoderInitCount++;
      this.onCodecInitialized(var12, var13, var6, var6 - var8);
   }

   private boolean isDecodeOnlyBuffer(long var1) {
      int var4 = this.decodeOnlyPresentationTimestamps.size();

      for (int var3 = 0; var3 < var4; var3++) {
         if (this.decodeOnlyPresentationTimestamps.get(var3) == var1) {
            this.decodeOnlyPresentationTimestamps.remove(var3);
            return true;
         }
      }

      return false;
   }

   private static boolean isMediaCodecException(IllegalStateException var0) {
      int var1 = Util.SDK_INT;
      boolean var2 = true;
      if (var1 >= 21 && isMediaCodecExceptionV21(var0)) {
         return true;
      } else {
         StackTraceElement[] var3 = var0.getStackTrace();
         if (var3.length <= 0 || !var3[0].getClassName().equals("android.media.MediaCodec")) {
            var2 = false;
         }

         return var2;
      }
   }

   private static boolean isMediaCodecExceptionV21(IllegalStateException var0) {
      return var0 instanceof CodecException;
   }

   private static boolean isRecoverableMediaCodecExceptionV21(IllegalStateException var0) {
      return var0 instanceof CodecException ? ((CodecException)var0).isRecoverable() : false;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   private void maybeInitCodecWithFallback(MediaCrypto var1, boolean var2) throws MediaCodecRenderer.DecoderInitializationException {
      label67:
      if (this.availableCodecInfos == null) {
         MediaCodecUtil.DecoderQueryException var10000;
         label89: {
            label79: {
               List var3;
               try {
                  var3 = this.getAvailableCodecInfos(var2);
                  ArrayDeque var4 = new ArrayDeque();
                  this.availableCodecInfos = var4;
                  if (this.enableDecoderFallback) {
                     var4.addAll(var3);
                     break label79;
                  }
               } catch (MediaCodecUtil.DecoderQueryException var13) {
                  var10000 = var13;
                  boolean var10001 = false;
                  break label89;
               }

               try {
                  if (!var3.isEmpty()) {
                     this.availableCodecInfos.add((MediaCodecInfo)var3.get(0));
                  }
               } catch (MediaCodecUtil.DecoderQueryException var12) {
                  var10000 = var12;
                  boolean var21 = false;
                  break label89;
               }
            }

            try {
               this.preferredDecoderInitializationException = null;
               break label67;
            } catch (MediaCodecUtil.DecoderQueryException var11) {
               var10000 = var11;
               boolean var22 = false;
            }
         }

         MediaCodecUtil.DecoderQueryException var14 = var10000;
         throw new MediaCodecRenderer.DecoderInitializationException(this.inputFormat, var14, var2, -49998);
      }

      if (this.availableCodecInfos.isEmpty()) {
         throw new MediaCodecRenderer.DecoderInitializationException(this.inputFormat, null, var2, -49999);
      } else {
         MediaCodecInfo var15 = this.availableCodecInfos.peekFirst();

         while (this.codec == null) {
            MediaCodecInfo var16 = this.availableCodecInfos.peekFirst();
            if (!this.shouldInitCodec(var16)) {
               return;
            }

            try {
               this.initCodec(var16, var1);
            } catch (Exception var10) {
               Exception var5 = var10;
               Exception var20;
               if (var16 == var15) {
                  try {
                     Log.w("MediaCodecRenderer", "Preferred decoder instantiation failed. Sleeping for 50ms then retrying.");
                     Thread.sleep(50L);
                     this.initCodec(var16, var1);
                     continue;
                  } catch (Exception var8) {
                     var20 = var8;
                     boolean var23 = false;
                  }
               } else {
                  try {
                     throw var5;
                  } catch (Exception var9) {
                     var20 = var9;
                     boolean var24 = false;
                  }
               }

               Exception var6 = var20;
               String var18 = String.valueOf(var16);
               StringBuilder var7 = new StringBuilder(String.valueOf(var18).length() + 30);
               var7.append("Failed to initialize decoder: ");
               var7.append(var18);
               Log.w("MediaCodecRenderer", var7.toString(), var6);
               this.availableCodecInfos.removeFirst();
               MediaCodecRenderer.DecoderInitializationException var19 = new MediaCodecRenderer.DecoderInitializationException(
                  this.inputFormat, var6, var2, var16
               );
               this.onCodecError(var19);
               MediaCodecRenderer.DecoderInitializationException var17 = this.preferredDecoderInitializationException;
               if (var17 == null) {
                  this.preferredDecoderInitializationException = var19;
               } else {
                  this.preferredDecoderInitializationException = var17.copyWithFallbackException(var19);
               }

               if (this.availableCodecInfos.isEmpty()) {
                  throw this.preferredDecoderInitializationException;
               }
            }
         }

         this.availableCodecInfos = null;
      }
   }

   private void processEndOfStream() throws ExoPlaybackException {
      int var1 = this.codecDrainAction;
      if (var1 != 1) {
         if (var1 != 2) {
            if (var1 != 3) {
               this.outputStreamEnded = true;
               this.renderToEndOfStream();
            } else {
               this.reinitializeCodec();
            }
         } else {
            this.flushCodec();
            this.updateDrmSessionV23();
         }
      } else {
         this.flushCodec();
      }
   }

   private void processOutputMediaFormatChanged() {
      this.codecHasOutputMediaFormat = true;
      MediaFormat var1 = this.codec.getOutputFormat();
      if (this.codecAdaptationWorkaroundMode != 0 && var1.getInteger("width") == 32 && var1.getInteger("height") == 32) {
         this.shouldSkipAdaptationWorkaroundOutputBuffer = true;
      } else {
         if (this.codecNeedsMonoChannelCountWorkaround) {
            var1.setInteger("channel-count", 1);
         }

         this.codecOutputMediaFormat = var1;
         this.codecOutputMediaFormatChanged = true;
      }
   }

   private boolean readSourceOmittingSampleData(int var1) throws ExoPlaybackException {
      FormatHolder var2 = this.getFormatHolder();
      this.noDataBuffer.clear();
      var1 = this.readSource(var2, this.noDataBuffer, var1 | 4);
      if (var1 == -5) {
         this.onInputFormatChanged(var2);
         return true;
      } else {
         if (var1 == -4 && this.noDataBuffer.isEndOfStream()) {
            this.inputStreamEnded = true;
            this.processEndOfStream();
         }

         return false;
      }
   }

   private void reinitializeCodec() throws ExoPlaybackException {
      this.releaseCodec();
      this.maybeInitCodecOrBypass();
   }

   private void resetInputBuffer() {
      this.inputIndex = -1;
      this.buffer.data = null;
   }

   private void resetOutputBuffer() {
      this.outputIndex = -1;
      this.outputBuffer = null;
   }

   private void setCodecDrmSession(DrmSession var1) {
      DrmSession$-CC.replaceSession(this.codecDrmSession, var1);
      this.codecDrmSession = var1;
   }

   private void setSourceDrmSession(DrmSession var1) {
      DrmSession$-CC.replaceSession(this.sourceDrmSession, var1);
      this.sourceDrmSession = var1;
   }

   private boolean shouldContinueRendering(long var1) {
      boolean var3;
      if (this.renderTimeLimitMs != -9223372036854775807L && SystemClock.elapsedRealtime() - var1 >= this.renderTimeLimitMs) {
         var3 = false;
      } else {
         var3 = true;
      }

      return var3;
   }

   protected static boolean supportsFormatDrm(Format var0) {
      boolean var1;
      if (var0.cryptoType != 0 && var0.cryptoType != 2) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   private boolean updateCodecOperatingRate(Format var1) throws ExoPlaybackException {
      if (Util.SDK_INT < 23) {
         return true;
      } else {
         if (this.codec != null && this.codecDrainAction != 3 && this.getState() != 0) {
            float var3 = this.getCodecOperatingRateV23(this.targetPlaybackSpeed, var1, this.getStreamFormats());
            float var2 = this.codecOperatingRate;
            if (var2 == var3) {
               return true;
            }

            if (var3 == -1.0F) {
               this.drainAndReinitializeCodec();
               return false;
            }

            if (var2 == -1.0F && !(var3 > this.assumedMinimumCodecOperatingRate)) {
               return true;
            }

            Bundle var4 = new Bundle();
            var4.putFloat("operating-rate", var3);
            this.codec.setParameters(var4);
            this.codecOperatingRate = var3;
         }

         return true;
      }
   }

   private void updateDrmSessionV23() throws ExoPlaybackException {
      try {
         this.mediaCrypto.setMediaDrmSession(this.getFrameworkCryptoConfig(this.sourceDrmSession).sessionId);
      } catch (MediaCryptoException var2) {
         throw this.createRendererException(var2, this.inputFormat, 6006);
      }

      this.setCodecDrmSession(this.sourceDrmSession);
      this.codecDrainState = 0;
      this.codecDrainAction = 0;
   }

   protected DecoderReuseEvaluation canReuseCodec(MediaCodecInfo var1, Format var2, Format var3) {
      return new DecoderReuseEvaluation(var1.name, var2, var3, 0, 1);
   }

   protected MediaCodecDecoderException createDecoderException(Throwable var1, MediaCodecInfo var2) {
      return new MediaCodecDecoderException(var1, var2);
   }

   protected final boolean flushOrReinitializeCodec() throws ExoPlaybackException {
      boolean var1 = this.flushOrReleaseCodec();
      if (var1) {
         this.maybeInitCodecOrBypass();
      }

      return var1;
   }

   protected boolean flushOrReleaseCodec() {
      if (this.codec == null) {
         return false;
      } else if (this.codecDrainAction == 3
         || this.codecNeedsFlushWorkaround
         || this.codecNeedsSosFlushWorkaround && !this.codecHasOutputMediaFormat
         || this.codecNeedsEosFlushWorkaround && this.codecReceivedEos) {
         this.releaseCodec();
         return true;
      } else {
         this.flushCodec();
         return false;
      }
   }

   protected final MediaCodecAdapter getCodec() {
      return this.codec;
   }

   protected final MediaCodecInfo getCodecInfo() {
      return this.codecInfo;
   }

   protected boolean getCodecNeedsEosPropagation() {
      return false;
   }

   protected float getCodecOperatingRate() {
      return this.codecOperatingRate;
   }

   protected float getCodecOperatingRateV23(float var1, Format var2, Format[] var3) {
      return -1.0F;
   }

   protected final MediaFormat getCodecOutputMediaFormat() {
      return this.codecOutputMediaFormat;
   }

   protected abstract List<MediaCodecInfo> getDecoderInfos(MediaCodecSelector var1, Format var2, boolean var3) throws MediaCodecUtil.DecoderQueryException;

   protected abstract MediaCodecAdapter.Configuration getMediaCodecConfiguration(MediaCodecInfo var1, Format var2, MediaCrypto var3, float var4);

   protected final long getOutputStreamOffsetUs() {
      return this.outputStreamOffsetUs;
   }

   protected float getPlaybackSpeed() {
      return this.currentPlaybackSpeed;
   }

   protected void handleInputBufferSupplementalData(DecoderInputBuffer var1) throws ExoPlaybackException {
   }

   @Override
   public boolean isEnded() {
      return this.outputStreamEnded;
   }

   @Override
   public boolean isReady() {
      boolean var1;
      if (this.inputFormat == null
         || !this.isSourceReady()
            && !this.hasOutputBuffer()
            && (this.codecHotswapDeadlineMs == -9223372036854775807L || SystemClock.elapsedRealtime() >= this.codecHotswapDeadlineMs)) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   protected final void maybeInitCodecOrBypass() throws ExoPlaybackException {
      if (this.codec == null && !this.bypassEnabled) {
         Format var3 = this.inputFormat;
         if (var3 != null) {
            if (this.sourceDrmSession == null && this.shouldUseBypass(var3)) {
               this.initBypass(this.inputFormat);
               return;
            }

            this.setCodecDrmSession(this.sourceDrmSession);
            String var8 = this.inputFormat.sampleMimeType;
            DrmSession var4 = this.codecDrmSession;
            if (var4 != null) {
               if (this.mediaCrypto == null) {
                  FrameworkCryptoConfig var10 = this.getFrameworkCryptoConfig(var4);
                  if (var10 == null) {
                     if (this.codecDrmSession.getError() == null) {
                        return;
                     }
                  } else {
                     try {
                        MediaCrypto var5 = new MediaCrypto(var10.uuid, var10.sessionId);
                        this.mediaCrypto = var5;
                     } catch (MediaCryptoException var7) {
                        throw this.createRendererException(var7, this.inputFormat, 6006);
                     }

                     boolean var2;
                     if (!var10.forceAllowInsecureDecoderComponents && this.mediaCrypto.requiresSecureDecoderComponent(var8)) {
                        var2 = true;
                     } else {
                        var2 = false;
                     }

                     this.mediaCryptoRequiresSecureDecoder = var2;
                  }
               }

               if (FrameworkCryptoConfig.WORKAROUND_DEVICE_NEEDS_KEYS_TO_CONFIGURE_CODEC) {
                  int var1 = this.codecDrmSession.getState();
                  if (var1 == 1) {
                     DrmSession.DrmSessionException var9 = (DrmSession.DrmSessionException)Assertions.checkNotNull(this.codecDrmSession.getError());
                     throw this.createRendererException(var9, this.inputFormat, var9.errorCode);
                  }

                  if (var1 != 4) {
                     return;
                  }
               }
            }

            try {
               this.maybeInitCodecWithFallback(this.mediaCrypto, this.mediaCryptoRequiresSecureDecoder);
               return;
            } catch (MediaCodecRenderer.DecoderInitializationException var6) {
               throw this.createRendererException(var6, this.inputFormat, 4001);
            }
         }
      }
   }

   protected void onCodecError(Exception var1) {
   }

   protected void onCodecInitialized(String var1, MediaCodecAdapter.Configuration var2, long var3, long var5) {
   }

   protected void onCodecReleased(String var1) {
   }

   @Override
   protected void onDisabled() {
      this.inputFormat = null;
      this.outputStreamStartPositionUs = -9223372036854775807L;
      this.outputStreamOffsetUs = -9223372036854775807L;
      this.pendingOutputStreamOffsetCount = 0;
      this.flushOrReleaseCodec();
   }

   @Override
   protected void onEnabled(boolean var1, boolean var2) throws ExoPlaybackException {
      this.decoderCounters = new DecoderCounters();
   }

   protected DecoderReuseEvaluation onInputFormatChanged(FormatHolder var1) throws ExoPlaybackException {
      boolean var5 = true;
      this.waitingForFirstSampleInFormat = true;
      Format var6 = (Format)Assertions.checkNotNull(var1.format);
      if (var6.sampleMimeType == null) {
         throw this.createRendererException(new IllegalArgumentException(), var6, 4005);
      } else {
         this.setSourceDrmSession(var1.drmSession);
         this.inputFormat = var6;
         if (this.bypassEnabled) {
            this.bypassDrainAndReinitialize = true;
            return null;
         } else {
            MediaCodecAdapter var10 = this.codec;
            if (var10 == null) {
               this.availableCodecInfos = null;
               this.maybeInitCodecOrBypass();
               return null;
            } else {
               MediaCodecInfo var8 = this.codecInfo;
               Format var7 = this.codecInputFormat;
               if (this.drmNeedsCodecReinitialization(var8, var6, this.codecDrmSession, this.sourceDrmSession)) {
                  this.drainAndReinitializeCodec();
                  return new DecoderReuseEvaluation(var8.name, var7, var6, 0, 128);
               } else {
                  boolean var2;
                  if (this.sourceDrmSession != this.codecDrmSession) {
                     var2 = 1;
                  } else {
                     var2 = 0;
                  }

                  boolean var4;
                  if (var2 && Util.SDK_INT < 23) {
                     var4 = false;
                  } else {
                     var4 = true;
                  }

                  DecoderReuseEvaluation var9;
                  label133: {
                     label134: {
                        Assertions.checkState(var4);
                        var9 = this.canReuseCodec(var8, var7, var6);
                        int var3 = var9.result;
                        if (var3 != 0) {
                           if (var3 == 1) {
                              if (!this.updateCodecOperatingRate(var6)) {
                                 break label133;
                              }

                              this.codecInputFormat = var6;
                              if (var2 ? !this.drainAndUpdateCodecDrmSessionV23() : !this.drainAndFlushCodec()) {
                                 break label134;
                              }
                           } else if (var3 != 2) {
                              if (var3 != 3) {
                                 throw new IllegalStateException();
                              }

                              if (!this.updateCodecOperatingRate(var6)) {
                                 break label133;
                              }

                              this.codecInputFormat = var6;
                              if (var2 && !this.drainAndUpdateCodecDrmSessionV23()) {
                                 break label134;
                              }
                           } else {
                              if (!this.updateCodecOperatingRate(var6)) {
                                 break label133;
                              }

                              this.codecReconfigured = true;
                              this.codecReconfigurationState = 1;
                              var3 = this.codecAdaptationWorkaroundMode;
                              var4 = var5;
                              if (var3 != 2) {
                                 if (var3 == 1 && var6.width == var7.width && var6.height == var7.height) {
                                    var4 = var5;
                                 } else {
                                    var4 = false;
                                 }
                              }

                              this.codecNeedsAdaptationWorkaroundBuffer = var4;
                              this.codecInputFormat = var6;
                              if (var2 && !this.drainAndUpdateCodecDrmSessionV23()) {
                                 break label134;
                              }
                           }
                        } else {
                           this.drainAndReinitializeCodec();
                        }

                        var2 = 0;
                        return var9.result == 0 || this.codec == var10 && this.codecDrainAction != 3
                           ? var9
                           : new DecoderReuseEvaluation(var8.name, var7, var6, 0, var2);
                     }

                     var2 = 2;
                     return var9.result == 0 || this.codec == var10 && this.codecDrainAction != 3
                        ? var9
                        : new DecoderReuseEvaluation(var8.name, var7, var6, 0, var2);
                  }

                  var2 = 16;
                  return var9.result == 0 || this.codec == var10 && this.codecDrainAction != 3
                     ? var9
                     : new DecoderReuseEvaluation(var8.name, var7, var6, 0, var2);
               }
            }
         }
      }
   }

   protected void onOutputFormatChanged(Format var1, MediaFormat var2) throws ExoPlaybackException {
   }

   @Override
   protected void onPositionReset(long var1, boolean var3) throws ExoPlaybackException {
      this.inputStreamEnded = false;
      this.outputStreamEnded = false;
      this.pendingOutputEndOfStream = false;
      if (this.bypassEnabled) {
         this.bypassBatchBuffer.clear();
         this.bypassSampleBuffer.clear();
         this.bypassSampleBufferPending = false;
      } else {
         this.flushOrReinitializeCodec();
      }

      if (this.formatQueue.size() > 0) {
         this.waitingForFirstSampleInFormat = true;
      }

      this.formatQueue.clear();
      int var4 = this.pendingOutputStreamOffsetCount;
      if (var4 != 0) {
         this.outputStreamOffsetUs = this.pendingOutputStreamOffsetsUs[var4 - 1];
         this.outputStreamStartPositionUs = this.pendingOutputStreamStartPositionsUs[var4 - 1];
         this.pendingOutputStreamOffsetCount = 0;
      }
   }

   protected void onProcessedOutputBuffer(long var1) {
      while (true) {
         int var3 = this.pendingOutputStreamOffsetCount;
         if (var3 == 0 || var1 < this.pendingOutputStreamSwitchTimesUs[0]) {
            return;
         }

         long[] var4 = this.pendingOutputStreamStartPositionsUs;
         this.outputStreamStartPositionUs = var4[0];
         this.outputStreamOffsetUs = this.pendingOutputStreamOffsetsUs[0];
         this.pendingOutputStreamOffsetCount = --var3;
         System.arraycopy(var4, 1, var4, 0, var3);
         var4 = this.pendingOutputStreamOffsetsUs;
         System.arraycopy(var4, 1, var4, 0, this.pendingOutputStreamOffsetCount);
         var4 = this.pendingOutputStreamSwitchTimesUs;
         System.arraycopy(var4, 1, var4, 0, this.pendingOutputStreamOffsetCount);
         this.onProcessedStreamChange();
      }
   }

   protected void onProcessedStreamChange() {
   }

   protected void onQueueInputBuffer(DecoderInputBuffer var1) throws ExoPlaybackException {
   }

   @Override
   protected void onReset() {
      try {
         this.disableBypass();
         this.releaseCodec();
      } finally {
         this.setSourceDrmSession(null);
      }
   }

   @Override
   protected void onStarted() {
   }

   @Override
   protected void onStopped() {
   }

   @Override
   protected void onStreamChanged(Format[] var1, long var2, long var4) throws ExoPlaybackException {
      long var7 = this.outputStreamOffsetUs;
      boolean var9 = true;
      if (var7 == -9223372036854775807L) {
         if (this.outputStreamStartPositionUs != -9223372036854775807L) {
            var9 = false;
         }

         Assertions.checkState(var9);
         this.outputStreamStartPositionUs = var2;
         this.outputStreamOffsetUs = var4;
      } else {
         int var6 = this.pendingOutputStreamOffsetCount;
         long[] var10 = this.pendingOutputStreamOffsetsUs;
         if (var6 == var10.length) {
            var7 = var10[var6 - 1];
            StringBuilder var11 = new StringBuilder(65);
            var11.append("Too many stream changes, so dropping offset: ");
            var11.append(var7);
            Log.w("MediaCodecRenderer", var11.toString());
         } else {
            this.pendingOutputStreamOffsetCount = var6 + 1;
         }

         long[] var12 = this.pendingOutputStreamStartPositionsUs;
         var6 = this.pendingOutputStreamOffsetCount;
         var12[var6 - 1] = var2;
         this.pendingOutputStreamOffsetsUs[var6 - 1] = var4;
         this.pendingOutputStreamSwitchTimesUs[var6 - 1] = this.largestQueuedPresentationTimeUs;
      }
   }

   protected abstract boolean processOutputBuffer(
      long var1, long var3, MediaCodecAdapter var5, ByteBuffer var6, int var7, int var8, int var9, long var10, boolean var12, boolean var13, Format var14
   ) throws ExoPlaybackException;

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   protected void releaseCodec() {
      label305: {
         Throwable var10000;
         label306: {
            MediaCodecAdapter var1;
            try {
               var1 = this.codec;
            } catch (Throwable var44) {
               var10000 = var44;
               boolean var10001 = false;
               break label306;
            }

            if (var1 == null) {
               break label305;
            }

            label297:
            try {
               var1.release();
               DecoderCounters var47 = this.decoderCounters;
               var47.decoderReleaseCount++;
               this.onCodecReleased(this.codecInfo.name);
               break label305;
            } catch (Throwable var43) {
               var10000 = var43;
               boolean var52 = false;
               break label297;
            }
         }

         Throwable var45 = var10000;
         this.codec = null;

         label280: {
            label307: {
               MediaCrypto var2;
               try {
                  var2 = this.mediaCrypto;
               } catch (Throwable var40) {
                  var10000 = var40;
                  boolean var53 = false;
                  break label307;
               }

               if (var2 == null) {
                  break label280;
               }

               label275:
               try {
                  var2.release();
                  break label280;
               } catch (Throwable var39) {
                  var10000 = var39;
                  boolean var54 = false;
                  break label275;
               }
            }

            var45 = var10000;
            this.mediaCrypto = null;
            this.setCodecDrmSession(null);
            this.resetCodecStateForRelease();
            throw var45;
         }

         this.mediaCrypto = null;
         this.setCodecDrmSession(null);
         this.resetCodecStateForRelease();
         throw var45;
      }

      this.codec = null;

      label291: {
         Throwable var51;
         label308: {
            MediaCrypto var48;
            try {
               var48 = this.mediaCrypto;
            } catch (Throwable var42) {
               var51 = var42;
               boolean var55 = false;
               break label308;
            }

            if (var48 == null) {
               break label291;
            }

            label286:
            try {
               var48.release();
               break label291;
            } catch (Throwable var41) {
               var51 = var41;
               boolean var56 = false;
               break label286;
            }
         }

         Throwable var49 = var51;
         this.mediaCrypto = null;
         this.setCodecDrmSession(null);
         this.resetCodecStateForRelease();
         throw var49;
      }

      this.mediaCrypto = null;
      this.setCodecDrmSession(null);
      this.resetCodecStateForRelease();
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   @Override
   public void render(long var1, long var3) throws ExoPlaybackException {
      boolean var7 = this.pendingOutputEndOfStream;
      boolean var8 = false;
      if (var7) {
         this.pendingOutputEndOfStream = false;
         this.processEndOfStream();
      }

      ExoPlaybackException var9 = this.pendingPlaybackException;
      if (var9 != null) {
         this.pendingPlaybackException = null;
         throw var9;
      } else {
         IllegalStateException var10000;
         label135: {
            try {
               if (this.outputStreamEnded) {
                  this.renderToEndOfStream();
                  return;
               }
            } catch (IllegalStateException var20) {
               var10000 = var20;
               boolean var10001 = false;
               break label135;
            }

            try {
               if (this.inputFormat == null && !this.readSourceOmittingSampleData(2)) {
                  return;
               }
            } catch (IllegalStateException var19) {
               var10000 = var19;
               boolean var24 = false;
               break label135;
            }

            label136: {
               label118: {
                  try {
                     this.maybeInitCodecOrBypass();
                     if (!this.bypassEnabled) {
                        break label118;
                     }

                     TraceUtil.beginSection("bypassRender");
                  } catch (IllegalStateException var18) {
                     var10000 = var18;
                     boolean var25 = false;
                     break label135;
                  }

                  while (true) {
                     try {
                        if (this.bypassRender(var1, var3)) {
                           continue;
                        }
                     } catch (IllegalStateException var17) {
                        var10000 = var17;
                        boolean var26 = false;
                        break label135;
                     }

                     try {
                        TraceUtil.endSection();
                        break label136;
                     } catch (IllegalStateException var13) {
                        var10000 = var13;
                        boolean var27 = false;
                        break label135;
                     }
                  }
               }

               label138: {
                  long var5;
                  try {
                     if (this.codec == null) {
                        break label138;
                     }

                     var5 = SystemClock.elapsedRealtime();
                     TraceUtil.beginSection("drainAndFeed");
                  } catch (IllegalStateException var16) {
                     var10000 = var16;
                     boolean var28 = false;
                     break label135;
                  }

                  while (true) {
                     try {
                        if (!this.drainOutputBuffer(var1, var3) || !this.shouldContinueRendering(var5)) {
                           break;
                        }
                     } catch (IllegalStateException var15) {
                        var10000 = var15;
                        boolean var29 = false;
                        break label135;
                     }
                  }

                  while (true) {
                     try {
                        if (!this.feedInputBuffer() || !this.shouldContinueRendering(var5)) {
                           break;
                        }
                     } catch (IllegalStateException var14) {
                        var10000 = var14;
                        boolean var30 = false;
                        break label135;
                     }
                  }

                  try {
                     TraceUtil.endSection();
                     break label136;
                  } catch (IllegalStateException var12) {
                     var10000 = var12;
                     boolean var31 = false;
                     break label135;
                  }
               }

               try {
                  DecoderCounters var22 = this.decoderCounters;
                  var22.skippedInputBufferCount = var22.skippedInputBufferCount + this.skipSource(var1);
                  this.readSourceOmittingSampleData(1);
               } catch (IllegalStateException var11) {
                  var10000 = var11;
                  boolean var32 = false;
                  break label135;
               }
            }

            try {
               this.decoderCounters.ensureUpdated();
               return;
            } catch (IllegalStateException var10) {
               var10000 = var10;
               boolean var33 = false;
            }
         }

         IllegalStateException var23 = var10000;
         if (isMediaCodecException(var23)) {
            this.onCodecError(var23);
            var7 = var8;
            if (Util.SDK_INT >= 21) {
               var7 = var8;
               if (isRecoverableMediaCodecExceptionV21(var23)) {
                  var7 = true;
               }
            }

            if (var7) {
               this.releaseCodec();
            }

            throw this.createRendererException(this.createDecoderException(var23, this.getCodecInfo()), this.inputFormat, var7, 4003);
         } else {
            throw var23;
         }
      }
   }

   protected void renderToEndOfStream() throws ExoPlaybackException {
   }

   protected void resetCodecStateForFlush() {
      this.resetInputBuffer();
      this.resetOutputBuffer();
      this.codecHotswapDeadlineMs = -9223372036854775807L;
      this.codecReceivedEos = false;
      this.codecReceivedBuffers = false;
      this.codecNeedsAdaptationWorkaroundBuffer = false;
      this.shouldSkipAdaptationWorkaroundOutputBuffer = false;
      this.isDecodeOnlyOutputBuffer = false;
      this.isLastOutputBuffer = false;
      this.decodeOnlyPresentationTimestamps.clear();
      this.largestQueuedPresentationTimeUs = -9223372036854775807L;
      this.lastBufferInStreamPresentationTimeUs = -9223372036854775807L;
      C2Mp3TimestampTracker var1 = this.c2Mp3TimestampTracker;
      if (var1 != null) {
         var1.reset();
      }

      this.codecDrainState = 0;
      this.codecDrainAction = 0;
      this.codecReconfigurationState = this.codecReconfigured;
   }

   protected void resetCodecStateForRelease() {
      this.resetCodecStateForFlush();
      this.pendingPlaybackException = null;
      this.c2Mp3TimestampTracker = null;
      this.availableCodecInfos = null;
      this.codecInfo = null;
      this.codecInputFormat = null;
      this.codecOutputMediaFormat = null;
      this.codecOutputMediaFormatChanged = false;
      this.codecHasOutputMediaFormat = false;
      this.codecOperatingRate = -1.0F;
      this.codecAdaptationWorkaroundMode = 0;
      this.codecNeedsDiscardToSpsWorkaround = false;
      this.codecNeedsFlushWorkaround = false;
      this.codecNeedsSosFlushWorkaround = false;
      this.codecNeedsEosFlushWorkaround = false;
      this.codecNeedsEosOutputExceptionWorkaround = false;
      this.codecNeedsEosBufferTimestampWorkaround = false;
      this.codecNeedsMonoChannelCountWorkaround = false;
      this.codecNeedsEosPropagation = false;
      this.codecReconfigured = false;
      this.codecReconfigurationState = 0;
      this.mediaCryptoRequiresSecureDecoder = false;
   }

   protected final void setPendingOutputEndOfStream() {
      this.pendingOutputEndOfStream = true;
   }

   protected final void setPendingPlaybackException(ExoPlaybackException var1) {
      this.pendingPlaybackException = var1;
   }

   @Override
   public void setPlaybackSpeed(float var1, float var2) throws ExoPlaybackException {
      this.currentPlaybackSpeed = var1;
      this.targetPlaybackSpeed = var2;
      this.updateCodecOperatingRate(this.codecInputFormat);
   }

   public void setRenderTimeLimitMs(long var1) {
      this.renderTimeLimitMs = var1;
   }

   protected boolean shouldInitCodec(MediaCodecInfo var1) {
      return true;
   }

   protected boolean shouldReinitCodec() {
      return false;
   }

   protected boolean shouldUseBypass(Format var1) {
      return false;
   }

   @Override
   public final int supportsFormat(Format var1) throws ExoPlaybackException {
      try {
         return this.supportsFormat(this.mediaCodecSelector, var1);
      } catch (MediaCodecUtil.DecoderQueryException var4) {
         throw this.createRendererException(var4, var1, 4002);
      }
   }

   protected abstract int supportsFormat(MediaCodecSelector var1, Format var2) throws MediaCodecUtil.DecoderQueryException;

   @Override
   public final int supportsMixedMimeTypeAdaptation() {
      return 8;
   }

   protected final boolean updateCodecOperatingRate() throws ExoPlaybackException {
      return this.updateCodecOperatingRate(this.codecInputFormat);
   }

   protected final void updateOutputFormatForTime(long var1) throws ExoPlaybackException {
      Format var5 = (Format)this.formatQueue.pollFloor(var1);
      Format var4 = var5;
      if (var5 == null) {
         var4 = var5;
         if (this.codecOutputMediaFormatChanged) {
            var4 = (Format)this.formatQueue.pollFirst();
         }
      }

      boolean var3;
      if (var4 != null) {
         this.outputFormat = var4;
         var3 = true;
      } else {
         var3 = false;
      }

      if (var3 || this.codecOutputMediaFormatChanged && this.outputFormat != null) {
         this.onOutputFormatChanged(this.outputFormat, this.codecOutputMediaFormat);
         this.codecOutputMediaFormatChanged = false;
      }
   }

   private static final class Api31 {
      public static void setLogSessionIdToMediaCodecFormat(MediaCodecAdapter.Configuration var0, PlayerId var1) {
         LogSessionId var2 = var1.getLogSessionId();
         if (!var2.equals(LogSessionId.LOG_SESSION_ID_NONE)) {
            var0.mediaFormat.setString("log-session-id", var2.getStringId());
         }
      }
   }

   public static class DecoderInitializationException extends Exception {
      private static final int CUSTOM_ERROR_CODE_BASE = -50000;
      private static final int DECODER_QUERY_ERROR = -49998;
      private static final int NO_SUITABLE_DECODER_ERROR = -49999;
      public final MediaCodecInfo codecInfo;
      public final String diagnosticInfo;
      public final MediaCodecRenderer.DecoderInitializationException fallbackDecoderInitializationException;
      public final String mimeType;
      public final boolean secureDecoderRequired;

      public DecoderInitializationException(Format var1, Throwable var2, boolean var3, int var4) {
         String var5 = String.valueOf(var1);
         StringBuilder var6 = new StringBuilder(String.valueOf(var5).length() + 36);
         var6.append("Decoder init failed: [");
         var6.append(var4);
         var6.append("], ");
         var6.append(var5);
         this(var6.toString(), var2, var1.sampleMimeType, var3, null, buildCustomDiagnosticInfo(var4), null);
      }

      public DecoderInitializationException(Format var1, Throwable var2, boolean var3, MediaCodecInfo var4) {
         String var7 = var4.name;
         String var5 = String.valueOf(var1);
         StringBuilder var6 = new StringBuilder(String.valueOf(var7).length() + 23 + String.valueOf(var5).length());
         var6.append("Decoder init failed: ");
         var6.append(var7);
         var6.append(", ");
         var6.append(var5);
         var5 = var6.toString();
         String var10 = var1.sampleMimeType;
         String var8;
         if (Util.SDK_INT >= 21) {
            var8 = getDiagnosticInfoV21(var2);
         } else {
            var8 = null;
         }

         this(var5, var2, var10, var3, var4, var8, null);
      }

      private DecoderInitializationException(
         String var1, Throwable var2, String var3, boolean var4, MediaCodecInfo var5, String var6, MediaCodecRenderer.DecoderInitializationException var7
      ) {
         super(var1, var2);
         this.mimeType = var3;
         this.secureDecoderRequired = var4;
         this.codecInfo = var5;
         this.diagnosticInfo = var6;
         this.fallbackDecoderInitializationException = var7;
      }

      private static String buildCustomDiagnosticInfo(int var0) {
         String var1;
         if (var0 < 0) {
            var1 = "neg_";
         } else {
            var1 = "";
         }

         var0 = Math.abs(var0);
         StringBuilder var2 = new StringBuilder(var1.length() + 71);
         var2.append("com.google.android.exoplayer2.mediacodec.MediaCodecRenderer_");
         var2.append(var1);
         var2.append(var0);
         return var2.toString();
      }

      private MediaCodecRenderer.DecoderInitializationException copyWithFallbackException(MediaCodecRenderer.DecoderInitializationException var1) {
         return new MediaCodecRenderer.DecoderInitializationException(
            this.getMessage(), this.getCause(), this.mimeType, this.secureDecoderRequired, this.codecInfo, this.diagnosticInfo, var1
         );
      }

      private static String getDiagnosticInfoV21(Throwable var0) {
         return var0 instanceof CodecException ? ((CodecException)var0).getDiagnosticInfo() : null;
      }
   }
}
