package com.google.android.exoplayer2.video;

import android.content.Context;
import android.graphics.Point;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import android.os.Handler.Callback;
import android.util.Pair;
import android.view.Surface;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.FormatHolder;
import com.google.android.exoplayer2.RendererCapabilities.-CC;
import com.google.android.exoplayer2.decoder.DecoderCounters;
import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import com.google.android.exoplayer2.decoder.DecoderReuseEvaluation;
import com.google.android.exoplayer2.mediacodec.MediaCodecAdapter;
import com.google.android.exoplayer2.mediacodec.MediaCodecDecoderException;
import com.google.android.exoplayer2.mediacodec.MediaCodecInfo;
import com.google.android.exoplayer2.mediacodec.MediaCodecRenderer;
import com.google.android.exoplayer2.mediacodec.MediaCodecSelector;
import com.google.android.exoplayer2.mediacodec.MediaCodecUtil;
import com.google.android.exoplayer2.mediacodec.MediaCodecAdapter.Configuration;
import com.google.android.exoplayer2.mediacodec.MediaCodecAdapter.Factory;
import com.google.android.exoplayer2.mediacodec.MediaCodecAdapter.OnFrameRenderedListener;
import com.google.android.exoplayer2.mediacodec.MediaCodecUtil.DecoderQueryException;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.MediaFormatUtil;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.android.exoplayer2.util.TraceUtil;
import com.google.android.exoplayer2.util.Util;
import com.google.common.collect.ImmutableList;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.util.List;

public class MediaCodecVideoRenderer extends MediaCodecRenderer {
   private static final float INITIAL_FORMAT_MAX_INPUT_SIZE_SCALE_FACTOR = 1.5F;
   private static final String KEY_CROP_BOTTOM = "crop-bottom";
   private static final String KEY_CROP_LEFT = "crop-left";
   private static final String KEY_CROP_RIGHT = "crop-right";
   private static final String KEY_CROP_TOP = "crop-top";
   private static final int[] STANDARD_LONG_EDGE_VIDEO_PX = new int[]{1920, 1600, 1440, 1280, 960, 854, 640, 540, 480};
   private static final String TAG = "MediaCodecVideoRenderer";
   private static final long TUNNELING_EOS_PRESENTATION_TIME_US = Long.MAX_VALUE;
   private static boolean deviceNeedsSetOutputSurfaceWorkaround;
   private static boolean evaluatedDeviceNeedsSetOutputSurfaceWorkaround;
   private final long allowedJoiningTimeMs;
   private int buffersInCodecCount;
   private boolean codecHandlesHdr10PlusOutOfBandMetadata;
   private MediaCodecVideoRenderer.CodecMaxValues codecMaxValues;
   private boolean codecNeedsSetOutputSurfaceWorkaround;
   private int consecutiveDroppedFrameCount;
   private final Context context;
   private int currentHeight;
   private float currentPixelWidthHeightRatio;
   private int currentUnappliedRotationDegrees;
   private int currentWidth;
   private final boolean deviceNeedsNoPostProcessWorkaround;
   private long droppedFrameAccumulationStartTimeMs;
   private int droppedFrames;
   private DummySurface dummySurface;
   private final VideoRendererEventListener$EventDispatcher eventDispatcher;
   private VideoFrameMetadataListener frameMetadataListener;
   private final VideoFrameReleaseHelper frameReleaseHelper;
   private boolean haveReportedFirstFrameRenderedForCurrentSurface;
   private long initialPositionUs;
   private long joiningDeadlineMs;
   private long lastBufferPresentationTimeUs;
   private long lastRenderRealtimeUs;
   private final int maxDroppedFramesToNotify;
   private boolean mayRenderFirstFrameAfterEnableIfNotStarted;
   private boolean renderedFirstFrameAfterEnable;
   private boolean renderedFirstFrameAfterReset;
   private VideoSize reportedVideoSize;
   private int scalingMode;
   private Surface surface;
   private long totalVideoFrameProcessingOffsetUs;
   private boolean tunneling;
   private int tunnelingAudioSessionId;
   MediaCodecVideoRenderer.OnFrameRenderedListenerV23 tunnelingOnFrameRenderedListener;
   private int videoFrameProcessingOffsetCount;

   public MediaCodecVideoRenderer(
      Context var1, Factory var2, MediaCodecSelector var3, long var4, boolean var6, Handler var7, VideoRendererEventListener var8, int var9
   ) {
      this(var1, var2, var3, var4, var6, var7, var8, var9, 30.0F);
   }

   public MediaCodecVideoRenderer(
      Context var1, Factory var2, MediaCodecSelector var3, long var4, boolean var6, Handler var7, VideoRendererEventListener var8, int var9, float var10
   ) {
      super(2, var2, var3, var6, var10);
      this.allowedJoiningTimeMs = var4;
      this.maxDroppedFramesToNotify = var9;
      var1 = var1.getApplicationContext();
      this.context = var1;
      this.frameReleaseHelper = new VideoFrameReleaseHelper(var1);
      this.eventDispatcher = new VideoRendererEventListener$EventDispatcher(var7, var8);
      this.deviceNeedsNoPostProcessWorkaround = deviceNeedsNoPostProcessWorkaround();
      this.joiningDeadlineMs = -9223372036854775807L;
      this.currentWidth = -1;
      this.currentHeight = -1;
      this.currentPixelWidthHeightRatio = -1.0F;
      this.scalingMode = 1;
      this.tunnelingAudioSessionId = 0;
      this.clearReportedVideoSize();
   }

   public MediaCodecVideoRenderer(Context var1, MediaCodecSelector var2) {
      this(var1, var2, 0L);
   }

   public MediaCodecVideoRenderer(Context var1, MediaCodecSelector var2, long var3) {
      this(var1, var2, var3, null, null, 0);
   }

   public MediaCodecVideoRenderer(Context var1, MediaCodecSelector var2, long var3, Handler var5, VideoRendererEventListener var6, int var7) {
      this(var1, Factory.DEFAULT, var2, var3, false, var5, var6, var7, 30.0F);
   }

   public MediaCodecVideoRenderer(Context var1, MediaCodecSelector var2, long var3, boolean var5, Handler var6, VideoRendererEventListener var7, int var8) {
      this(var1, Factory.DEFAULT, var2, var3, var5, var6, var7, var8, 30.0F);
   }

   private void clearRenderedFirstFrame() {
      this.renderedFirstFrameAfterReset = false;
      if (Util.SDK_INT >= 23 && this.tunneling) {
         MediaCodecAdapter var1 = this.getCodec();
         if (var1 != null) {
            this.tunnelingOnFrameRenderedListener = new MediaCodecVideoRenderer.OnFrameRenderedListenerV23(this, var1);
         }
      }
   }

   private void clearReportedVideoSize() {
      this.reportedVideoSize = null;
   }

   private static void configureTunnelingV21(MediaFormat var0, int var1) {
      var0.setFeatureEnabled("tunneled-playback", true);
      var0.setInteger("audio-session-id", var1);
   }

   private static boolean deviceNeedsNoPostProcessWorkaround() {
      return "NVIDIA".equals(Util.MANUFACTURER);
   }

   private static boolean evaluateDeviceNeedsSetOutputSurfaceWorkaround() {
      int var0 = Util.SDK_INT;
      byte var2 = 7;
      byte var1 = 2;
      if (var0 <= 28) {
         label658: {
            String var3 = Util.DEVICE;
            var3.hashCode();
            switch (var3.hashCode()) {
               case -1339091551:
                  if (var3.equals("dangal")) {
                     var4 = 0;
                     break label658;
                  }
                  break;
               case -1220081023:
                  if (var3.equals("dangalFHD")) {
                     var4 = 1;
                     break label658;
                  }
                  break;
               case -1220066608:
                  if (var3.equals("dangalUHD")) {
                     var4 = 2;
                     break label658;
                  }
                  break;
               case -1012436106:
                  if (var3.equals("oneday")) {
                     var4 = 3;
                     break label658;
                  }
                  break;
               case -760312546:
                  if (var3.equals("aquaman")) {
                     var4 = 4;
                     break label658;
                  }
                  break;
               case -64886864:
                  if (var3.equals("magnolia")) {
                     var4 = 5;
                     break label658;
                  }
                  break;
               case 3415681:
                  if (var3.equals("once")) {
                     var4 = 6;
                     break label658;
                  }
                  break;
               case 825323514:
                  if (var3.equals("machuca")) {
                     var4 = 7;
                     break label658;
                  }
            }

            var4 = -1;
         }

         switch (var4) {
            case 0:
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
               return true;
         }
      }

      if (Util.SDK_INT <= 27 && "HWEML".equals(Util.DEVICE)) {
         return true;
      } else {
         if (Util.SDK_INT <= 26) {
            label641: {
               String var7 = Util.DEVICE;
               var7.hashCode();
               switch (var7.hashCode()) {
                  case -2144781245:
                     if (var7.equals("GIONEE_SWW1609")) {
                        var5 = 0;
                        break label641;
                     }
                     break;
                  case -2144781185:
                     if (var7.equals("GIONEE_SWW1627")) {
                        var5 = 1;
                        break label641;
                     }
                     break;
                  case -2144781160:
                     if (var7.equals("GIONEE_SWW1631")) {
                        var5 = 2;
                        break label641;
                     }
                     break;
                  case -2097309513:
                     if (var7.equals("K50a40")) {
                        var5 = 3;
                        break label641;
                     }
                     break;
                  case -2022874474:
                     if (var7.equals("CP8676_I02")) {
                        var5 = 4;
                        break label641;
                     }
                     break;
                  case -1978993182:
                     if (var7.equals("NX541J")) {
                        var5 = 5;
                        break label641;
                     }
                     break;
                  case -1978990237:
                     if (var7.equals("NX573J")) {
                        var5 = 6;
                        break label641;
                     }
                     break;
                  case -1936688988:
                     var5 = var2;
                     if (var7.equals("PGN528")) {
                        break label641;
                     }
                     break;
                  case -1936688066:
                     if (var7.equals("PGN610")) {
                        var5 = 8;
                        break label641;
                     }
                     break;
                  case -1936688065:
                     if (var7.equals("PGN611")) {
                        var5 = 9;
                        break label641;
                     }
                     break;
                  case -1931988508:
                     if (var7.equals("AquaPowerM")) {
                        var5 = 10;
                        break label641;
                     }
                     break;
                  case -1885099851:
                     if (var7.equals("RAIJIN")) {
                        var5 = 11;
                        break label641;
                     }
                     break;
                  case -1696512866:
                     if (var7.equals("XT1663")) {
                        var5 = 12;
                        break label641;
                     }
                     break;
                  case -1680025915:
                     if (var7.equals("ComioS1")) {
                        var5 = 13;
                        break label641;
                     }
                     break;
                  case -1615810839:
                     if (var7.equals("Phantom6")) {
                        var5 = 14;
                        break label641;
                     }
                     break;
                  case -1600724499:
                     if (var7.equals("pacificrim")) {
                        var5 = 15;
                        break label641;
                     }
                     break;
                  case -1554255044:
                     if (var7.equals("vernee_M5")) {
                        var5 = 16;
                        break label641;
                     }
                     break;
                  case -1481772737:
                     if (var7.equals("panell_dl")) {
                        var5 = 17;
                        break label641;
                     }
                     break;
                  case -1481772730:
                     if (var7.equals("panell_ds")) {
                        var5 = 18;
                        break label641;
                     }
                     break;
                  case -1481772729:
                     if (var7.equals("panell_dt")) {
                        var5 = 19;
                        break label641;
                     }
                     break;
                  case -1320080169:
                     if (var7.equals("GiONEE_GBL7319")) {
                        var5 = 20;
                        break label641;
                     }
                     break;
                  case -1217592143:
                     if (var7.equals("BRAVIA_ATV2")) {
                        var5 = 21;
                        break label641;
                     }
                     break;
                  case -1180384755:
                     if (var7.equals("iris60")) {
                        var5 = 22;
                        break label641;
                     }
                     break;
                  case -1139198265:
                     if (var7.equals("Slate_Pro")) {
                        var5 = 23;
                        break label641;
                     }
                     break;
                  case -1052835013:
                     if (var7.equals("namath")) {
                        var5 = 24;
                        break label641;
                     }
                     break;
                  case -993250464:
                     if (var7.equals("A10-70F")) {
                        var5 = 25;
                        break label641;
                     }
                     break;
                  case -993250458:
                     if (var7.equals("A10-70L")) {
                        var5 = 26;
                        break label641;
                     }
                     break;
                  case -965403638:
                     if (var7.equals("s905x018")) {
                        var5 = 27;
                        break label641;
                     }
                     break;
                  case -958336948:
                     if (var7.equals("ELUGA_Ray_X")) {
                        var5 = 28;
                        break label641;
                     }
                     break;
                  case -879245230:
                     if (var7.equals("tcl_eu")) {
                        var5 = 29;
                        break label641;
                     }
                     break;
                  case -842500323:
                     if (var7.equals("nicklaus_f")) {
                        var5 = 30;
                        break label641;
                     }
                     break;
                  case -821392978:
                     if (var7.equals("A7000-a")) {
                        var5 = 31;
                        break label641;
                     }
                     break;
                  case -797483286:
                     if (var7.equals("SVP-DTV15")) {
                        var5 = 32;
                        break label641;
                     }
                     break;
                  case -794946968:
                     if (var7.equals("watson")) {
                        var5 = 33;
                        break label641;
                     }
                     break;
                  case -788334647:
                     if (var7.equals("whyred")) {
                        var5 = 34;
                        break label641;
                     }
                     break;
                  case -782144577:
                     if (var7.equals("OnePlus5T")) {
                        var5 = 35;
                        break label641;
                     }
                     break;
                  case -575125681:
                     if (var7.equals("GiONEE_CBL7513")) {
                        var5 = 36;
                        break label641;
                     }
                     break;
                  case -521118391:
                     if (var7.equals("GIONEE_GBL7360")) {
                        var5 = 37;
                        break label641;
                     }
                     break;
                  case -430914369:
                     if (var7.equals("Pixi4-7_3G")) {
                        var5 = 38;
                        break label641;
                     }
                     break;
                  case -290434366:
                     if (var7.equals("taido_row")) {
                        var5 = 39;
                        break label641;
                     }
                     break;
                  case -282781963:
                     if (var7.equals("BLACK-1X")) {
                        var5 = 40;
                        break label641;
                     }
                     break;
                  case -277133239:
                     if (var7.equals("Z12_PRO")) {
                        var5 = 41;
                        break label641;
                     }
                     break;
                  case -173639913:
                     if (var7.equals("ELUGA_A3_Pro")) {
                        var5 = 42;
                        break label641;
                     }
                     break;
                  case -56598463:
                     if (var7.equals("woods_fn")) {
                        var5 = 43;
                        break label641;
                     }
                     break;
                  case 2126:
                     if (var7.equals("C1")) {
                        var5 = 44;
                        break label641;
                     }
                     break;
                  case 2564:
                     if (var7.equals("Q5")) {
                        var5 = 45;
                        break label641;
                     }
                     break;
                  case 2715:
                     if (var7.equals("V1")) {
                        var5 = 46;
                        break label641;
                     }
                     break;
                  case 2719:
                     if (var7.equals("V5")) {
                        var5 = 47;
                        break label641;
                     }
                     break;
                  case 3091:
                     if (var7.equals("b5")) {
                        var5 = 48;
                        break label641;
                     }
                     break;
                  case 3483:
                     if (var7.equals("mh")) {
                        var5 = 49;
                        break label641;
                     }
                     break;
                  case 73405:
                     if (var7.equals("JGZ")) {
                        var5 = 50;
                        break label641;
                     }
                     break;
                  case 75537:
                     if (var7.equals("M04")) {
                        var5 = 51;
                        break label641;
                     }
                     break;
                  case 75739:
                     if (var7.equals("M5c")) {
                        var5 = 52;
                        break label641;
                     }
                     break;
                  case 76779:
                     if (var7.equals("MX6")) {
                        var5 = 53;
                        break label641;
                     }
                     break;
                  case 78669:
                     if (var7.equals("P85")) {
                        var5 = 54;
                        break label641;
                     }
                     break;
                  case 79305:
                     if (var7.equals("PLE")) {
                        var5 = 55;
                        break label641;
                     }
                     break;
                  case 80618:
                     if (var7.equals("QX1")) {
                        var5 = 56;
                        break label641;
                     }
                     break;
                  case 88274:
                     if (var7.equals("Z80")) {
                        var5 = 57;
                        break label641;
                     }
                     break;
                  case 98846:
                     if (var7.equals("cv1")) {
                        var5 = 58;
                        break label641;
                     }
                     break;
                  case 98848:
                     if (var7.equals("cv3")) {
                        var5 = 59;
                        break label641;
                     }
                     break;
                  case 99329:
                     if (var7.equals("deb")) {
                        var5 = 60;
                        break label641;
                     }
                     break;
                  case 101481:
                     if (var7.equals("flo")) {
                        var5 = 61;
                        break label641;
                     }
                     break;
                  case 1513190:
                     if (var7.equals("1601")) {
                        var5 = 62;
                        break label641;
                     }
                     break;
                  case 1514184:
                     if (var7.equals("1713")) {
                        var5 = 63;
                        break label641;
                     }
                     break;
                  case 1514185:
                     if (var7.equals("1714")) {
                        var5 = 64;
                        break label641;
                     }
                     break;
                  case 2133089:
                     if (var7.equals("F01H")) {
                        var5 = 65;
                        break label641;
                     }
                     break;
                  case 2133091:
                     if (var7.equals("F01J")) {
                        var5 = 66;
                        break label641;
                     }
                     break;
                  case 2133120:
                     if (var7.equals("F02H")) {
                        var5 = 67;
                        break label641;
                     }
                     break;
                  case 2133151:
                     if (var7.equals("F03H")) {
                        var5 = 68;
                        break label641;
                     }
                     break;
                  case 2133182:
                     if (var7.equals("F04H")) {
                        var5 = 69;
                        break label641;
                     }
                     break;
                  case 2133184:
                     if (var7.equals("F04J")) {
                        var5 = 70;
                        break label641;
                     }
                     break;
                  case 2436959:
                     if (var7.equals("P681")) {
                        var5 = 71;
                        break label641;
                     }
                     break;
                  case 2463773:
                     if (var7.equals("Q350")) {
                        var5 = 72;
                        break label641;
                     }
                     break;
                  case 2464648:
                     if (var7.equals("Q427")) {
                        var5 = 73;
                        break label641;
                     }
                     break;
                  case 2689555:
                     if (var7.equals("XE2X")) {
                        var5 = 74;
                        break label641;
                     }
                     break;
                  case 3154429:
                     if (var7.equals("fugu")) {
                        var5 = 75;
                        break label641;
                     }
                     break;
                  case 3284551:
                     if (var7.equals("kate")) {
                        var5 = 76;
                        break label641;
                     }
                     break;
                  case 3351335:
                     if (var7.equals("mido")) {
                        var5 = 77;
                        break label641;
                     }
                     break;
                  case 3386211:
                     if (var7.equals("p212")) {
                        var5 = 78;
                        break label641;
                     }
                     break;
                  case 41325051:
                     if (var7.equals("MEIZU_M5")) {
                        var5 = 79;
                        break label641;
                     }
                     break;
                  case 51349633:
                     if (var7.equals("601LV")) {
                        var5 = 80;
                        break label641;
                     }
                     break;
                  case 51350594:
                     if (var7.equals("602LV")) {
                        var5 = 81;
                        break label641;
                     }
                     break;
                  case 55178625:
                     if (var7.equals("Aura_Note_2")) {
                        var5 = 82;
                        break label641;
                     }
                     break;
                  case 61542055:
                     if (var7.equals("A1601")) {
                        var5 = 83;
                        break label641;
                     }
                     break;
                  case 65355429:
                     if (var7.equals("E5643")) {
                        var5 = 84;
                        break label641;
                     }
                     break;
                  case 66214468:
                     if (var7.equals("F3111")) {
                        var5 = 85;
                        break label641;
                     }
                     break;
                  case 66214470:
                     if (var7.equals("F3113")) {
                        var5 = 86;
                        break label641;
                     }
                     break;
                  case 66214473:
                     if (var7.equals("F3116")) {
                        var5 = 87;
                        break label641;
                     }
                     break;
                  case 66215429:
                     if (var7.equals("F3211")) {
                        var5 = 88;
                        break label641;
                     }
                     break;
                  case 66215431:
                     if (var7.equals("F3213")) {
                        var5 = 89;
                        break label641;
                     }
                     break;
                  case 66215433:
                     if (var7.equals("F3215")) {
                        var5 = 90;
                        break label641;
                     }
                     break;
                  case 66216390:
                     if (var7.equals("F3311")) {
                        var5 = 91;
                        break label641;
                     }
                     break;
                  case 76402249:
                     if (var7.equals("PRO7S")) {
                        var5 = 92;
                        break label641;
                     }
                     break;
                  case 76404105:
                     if (var7.equals("Q4260")) {
                        var5 = 93;
                        break label641;
                     }
                     break;
                  case 76404911:
                     if (var7.equals("Q4310")) {
                        var5 = 94;
                        break label641;
                     }
                     break;
                  case 80963634:
                     if (var7.equals("V23GB")) {
                        var5 = 95;
                        break label641;
                     }
                     break;
                  case 82882791:
                     if (var7.equals("X3_HK")) {
                        var5 = 96;
                        break label641;
                     }
                     break;
                  case 98715550:
                     if (var7.equals("i9031")) {
                        var5 = 97;
                        break label641;
                     }
                     break;
                  case 101370885:
                     if (var7.equals("l5460")) {
                        var5 = 98;
                        break label641;
                     }
                     break;
                  case 102844228:
                     if (var7.equals("le_x6")) {
                        var5 = 99;
                        break label641;
                     }
                     break;
                  case 165221241:
                     if (var7.equals("A2016a40")) {
                        var5 = 100;
                        break label641;
                     }
                     break;
                  case 182191441:
                     if (var7.equals("CPY83_I00")) {
                        var5 = 101;
                        break label641;
                     }
                     break;
                  case 245388979:
                     if (var7.equals("marino_f")) {
                        var5 = 102;
                        break label641;
                     }
                     break;
                  case 287431619:
                     if (var7.equals("griffin")) {
                        var5 = 103;
                        break label641;
                     }
                     break;
                  case 307593612:
                     if (var7.equals("A7010a48")) {
                        var5 = 104;
                        break label641;
                     }
                     break;
                  case 308517133:
                     if (var7.equals("A7020a48")) {
                        var5 = 105;
                        break label641;
                     }
                     break;
                  case 316215098:
                     if (var7.equals("TB3-730F")) {
                        var5 = 106;
                        break label641;
                     }
                     break;
                  case 316215116:
                     if (var7.equals("TB3-730X")) {
                        var5 = 107;
                        break label641;
                     }
                     break;
                  case 316246811:
                     if (var7.equals("TB3-850F")) {
                        var5 = 108;
                        break label641;
                     }
                     break;
                  case 316246818:
                     if (var7.equals("TB3-850M")) {
                        var5 = 109;
                        break label641;
                     }
                     break;
                  case 407160593:
                     if (var7.equals("Pixi5-10_4G")) {
                        var5 = 110;
                        break label641;
                     }
                     break;
                  case 507412548:
                     if (var7.equals("QM16XE_U")) {
                        var5 = 111;
                        break label641;
                     }
                     break;
                  case 793982701:
                     if (var7.equals("GIONEE_WBL5708")) {
                        var5 = 112;
                        break label641;
                     }
                     break;
                  case 794038622:
                     if (var7.equals("GIONEE_WBL7365")) {
                        var5 = 113;
                        break label641;
                     }
                     break;
                  case 794040393:
                     if (var7.equals("GIONEE_WBL7519")) {
                        var5 = 114;
                        break label641;
                     }
                     break;
                  case 835649806:
                     if (var7.equals("manning")) {
                        var5 = 115;
                        break label641;
                     }
                     break;
                  case 917340916:
                     if (var7.equals("A7000plus")) {
                        var5 = 116;
                        break label641;
                     }
                     break;
                  case 958008161:
                     if (var7.equals("j2xlteins")) {
                        var5 = 117;
                        break label641;
                     }
                     break;
                  case 1060579533:
                     if (var7.equals("panell_d")) {
                        var5 = 118;
                        break label641;
                     }
                     break;
                  case 1150207623:
                     if (var7.equals("LS-5017")) {
                        var5 = 119;
                        break label641;
                     }
                     break;
                  case 1176899427:
                     if (var7.equals("itel_S41")) {
                        var5 = 120;
                        break label641;
                     }
                     break;
                  case 1280332038:
                     if (var7.equals("hwALE-H")) {
                        var5 = 121;
                        break label641;
                     }
                     break;
                  case 1306947716:
                     if (var7.equals("EverStar_S")) {
                        var5 = 122;
                        break label641;
                     }
                     break;
                  case 1349174697:
                     if (var7.equals("htc_e56ml_dtul")) {
                        var5 = 123;
                        break label641;
                     }
                     break;
                  case 1522194893:
                     if (var7.equals("woods_f")) {
                        var5 = 124;
                        break label641;
                     }
                     break;
                  case 1691543273:
                     if (var7.equals("CPH1609")) {
                        var5 = 125;
                        break label641;
                     }
                     break;
                  case 1691544261:
                     if (var7.equals("CPH1715")) {
                        var5 = 126;
                        break label641;
                     }
                     break;
                  case 1709443163:
                     if (var7.equals("iball8735_9806")) {
                        var5 = 127;
                        break label641;
                     }
                     break;
                  case 1865889110:
                     if (var7.equals("santoni")) {
                        var5 = 128;
                        break label641;
                     }
                     break;
                  case 1906253259:
                     if (var7.equals("PB2-670M")) {
                        var5 = 129;
                        break label641;
                     }
                     break;
                  case 1977196784:
                     if (var7.equals("Infinix-X572")) {
                        var5 = 130;
                        break label641;
                     }
                     break;
                  case 2006372676:
                     if (var7.equals("BRAVIA_ATV3_4K")) {
                        var5 = 131;
                        break label641;
                     }
                     break;
                  case 2019281702:
                     if (var7.equals("DM-01K")) {
                        var5 = 132;
                        break label641;
                     }
                     break;
                  case 2029784656:
                     if (var7.equals("HWBLN-H")) {
                        var5 = 133;
                        break label641;
                     }
                     break;
                  case 2030379515:
                     if (var7.equals("HWCAM-H")) {
                        var5 = 134;
                        break label641;
                     }
                     break;
                  case 2033393791:
                     if (var7.equals("ASUS_X00AD_2")) {
                        var5 = 135;
                        break label641;
                     }
                     break;
                  case 2047190025:
                     if (var7.equals("ELUGA_Note")) {
                        var5 = 136;
                        break label641;
                     }
                     break;
                  case 2047252157:
                     if (var7.equals("ELUGA_Prim")) {
                        var5 = 137;
                        break label641;
                     }
                     break;
                  case 2048319463:
                     if (var7.equals("HWVNS-H")) {
                        var5 = 138;
                        break label641;
                     }
                     break;
                  case 2048855701:
                     if (var7.equals("HWWAS-H")) {
                        var5 = 139;
                        break label641;
                     }
               }

               var5 = -1;
            }

            switch (var5) {
               case 0:
               case 1:
               case 2:
               case 3:
               case 4:
               case 5:
               case 6:
               case 7:
               case 8:
               case 9:
               case 10:
               case 11:
               case 12:
               case 13:
               case 14:
               case 15:
               case 16:
               case 17:
               case 18:
               case 19:
               case 20:
               case 21:
               case 22:
               case 23:
               case 24:
               case 25:
               case 26:
               case 27:
               case 28:
               case 29:
               case 30:
               case 31:
               case 32:
               case 33:
               case 34:
               case 35:
               case 36:
               case 37:
               case 38:
               case 39:
               case 40:
               case 41:
               case 42:
               case 43:
               case 44:
               case 45:
               case 46:
               case 47:
               case 48:
               case 49:
               case 50:
               case 51:
               case 52:
               case 53:
               case 54:
               case 55:
               case 56:
               case 57:
               case 58:
               case 59:
               case 60:
               case 61:
               case 62:
               case 63:
               case 64:
               case 65:
               case 66:
               case 67:
               case 68:
               case 69:
               case 70:
               case 71:
               case 72:
               case 73:
               case 74:
               case 75:
               case 76:
               case 77:
               case 78:
               case 79:
               case 80:
               case 81:
               case 82:
               case 83:
               case 84:
               case 85:
               case 86:
               case 87:
               case 88:
               case 89:
               case 90:
               case 91:
               case 92:
               case 93:
               case 94:
               case 95:
               case 96:
               case 97:
               case 98:
               case 99:
               case 100:
               case 101:
               case 102:
               case 103:
               case 104:
               case 105:
               case 106:
               case 107:
               case 108:
               case 109:
               case 110:
               case 111:
               case 112:
               case 113:
               case 114:
               case 115:
               case 116:
               case 117:
               case 118:
               case 119:
               case 120:
               case 121:
               case 122:
               case 123:
               case 124:
               case 125:
               case 126:
               case 127:
               case 128:
               case 129:
               case 130:
               case 131:
               case 132:
               case 133:
               case 134:
               case 135:
               case 136:
               case 137:
               case 138:
               case 139:
                  return true;
            }

            label495: {
               String var8 = Util.MODEL;
               var8.hashCode();
               switch (var8.hashCode()) {
                  case -594534941:
                     if (var8.equals("JSN-L21")) {
                        var6 = 0;
                        break label495;
                     }
                     break;
                  case 2006354:
                     if (var8.equals("AFTA")) {
                        var6 = 1;
                        break label495;
                     }
                     break;
                  case 2006367:
                     var6 = var1;
                     if (var8.equals("AFTN")) {
                        break label495;
                     }
               }

               var6 = -1;
            }

            switch (var6) {
               case 0:
               case 1:
               case 2:
                  return true;
            }
         }

         return false;
      }
   }

   private static int getCodecMaxInputSize(MediaCodecInfo var0, Format var1) {
      int var5 = var1.width;
      int var4 = var1.height;
      if (var5 != -1 && var4 != -1) {
         byte var2;
         String var8;
         var8 = var1.sampleMimeType;
         boolean var7 = "video/dolby-vision".equals(var8);
         var2 = 1;
         label87:
         if (var7) {
            Pair var9 = MediaCodecUtil.getCodecProfileAndLevel(var1);
            if (var9 != null) {
               int var3 = (Integer)var9.first;
               if (var3 == 512 || var3 == 1 || var3 == 2) {
                  var8 = "video/avc";
                  break label87;
               }
            }

            var8 = "video/hevc";
         }

         byte var11;
         label75: {
            var8.hashCode();
            int var6 = var8.hashCode();
            var11 = 4;
            switch (var6) {
               case -1664118616:
                  if (var8.equals("video/3gpp")) {
                     var2 = 0;
                     break label75;
                  }
                  break;
               case -1662541442:
                  if (var8.equals("video/hevc")) {
                     break label75;
                  }
                  break;
               case 1187890754:
                  if (var8.equals("video/mp4v-es")) {
                     var2 = 2;
                     break label75;
                  }
                  break;
               case 1331836730:
                  if (var8.equals("video/avc")) {
                     var2 = 3;
                     break label75;
                  }
                  break;
               case 1599127256:
                  if (var8.equals("video/x-vnd.on2.vp8")) {
                     var2 = 4;
                     break label75;
                  }
                  break;
               case 1599127257:
                  if (var8.equals("video/x-vnd.on2.vp9")) {
                     var2 = 5;
                     break label75;
                  }
            }

            var2 = -1;
         }

         switch (var2) {
            case 0:
            case 2:
            case 4:
               var2 = var5 * var4;
               break;
            case 1:
            case 5:
               var2 = var5 * var4;
               return var2 * 3 / (var11 * 2);
            case 3:
               if ("BRAVIA 4K 2015".equals(Util.MODEL)
                  || "Amazon".equals(Util.MANUFACTURER) && ("KFSOWI".equals(Util.MODEL) || "AFTS".equals(Util.MODEL) && var0.secure)) {
                  return -1;
               }

               var2 = Util.ceilDivide(var5, 16) * Util.ceilDivide(var4, 16) * 16 * 16;
               break;
            default:
               return -1;
         }

         var11 = 2;
         return var2 * 3 / (var11 * 2);
      } else {
         return -1;
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   private static Point getCodecMaxSize(MediaCodecInfo var0, Format var1) {
      int var5 = var1.height;
      int var4 = var1.width;
      int var7 = 0;
      boolean var16;
      if (var5 > var4) {
         var16 = true;
      } else {
         var16 = false;
      }

      if (var16) {
         var5 = var1.height;
      } else {
         var5 = var1.width;
      }

      int var6;
      if (var16) {
         var6 = var1.width;
      } else {
         var6 = var1.height;
      }

      float var3 = (float)var6 / (float)var5;
      int[] var12 = STANDARD_LONG_EDGE_VIDEO_PX;

      for (int var11 = var12.length; var7 < var11; var7++) {
         int var9 = var12[var7];
         int var8 = (int)((float)var9 * var3);
         if (var9 > var5 && var8 > var6) {
            if (Util.SDK_INT >= 21) {
               int var10;
               if (var16) {
                  var10 = var8;
               } else {
                  var10 = var9;
               }

               if (var16) {
                  var8 = var9;
               }

               Point var13 = var0.alignVideoSizeV21(var10, var8);
               float var2 = var1.frameRate;
               if (var0.isVideoSizeAndRateSupportedV21(var13.x, var13.y, (double)var2)) {
                  return var13;
               }
               continue;
            } else {
               try {
                  var9 = Util.ceilDivide(var9, 16) * 16;
                  var8 = Util.ceilDivide(var8, 16) * 16;
                  if (var9 * var8 > MediaCodecUtil.maxH264DecodableFrameSize()) {
                     continue;
                  }
               } catch (DecoderQueryException var15) {
                  boolean var10001 = false;
                  return null;
               }

               if (var16) {
                  var5 = var8;
               } else {
                  var5 = var9;
               }

               if (var16) {
                  var8 = var9;
               }

               try {
                  return new Point(var5, var8);
               } catch (DecoderQueryException var14) {
                  boolean var21 = false;
                  return null;
               }
            }
         }
         break;
      }

      return null;
   }

   private static List<MediaCodecInfo> getDecoderInfos(MediaCodecSelector var0, Format var1, boolean var2, boolean var3) throws DecoderQueryException {
      String var4 = var1.sampleMimeType;
      if (var4 == null) {
         return ImmutableList.of();
      } else {
         List var7 = var0.getDecoderInfos(var4, var2, var3);
         String var6 = MediaCodecUtil.getAlternativeCodecMimeType(var1);
         if (var6 == null) {
            return ImmutableList.copyOf(var7);
         } else {
            List var5 = var0.getDecoderInfos(var6, var2, var3);
            return ImmutableList.<MediaCodecInfo>builder().addAll(var7).addAll(var5).build();
         }
      }
   }

   protected static int getMaxInputSize(MediaCodecInfo var0, Format var1) {
      if (var1.maxInputSize == -1) {
         return getCodecMaxInputSize(var0, var1);
      } else {
         int var4 = var1.initializationData.size();
         int var3 = 0;

         int var2;
         for (var2 = 0; var3 < var4; var3++) {
            var2 += ((byte[])var1.initializationData.get(var3)).length;
         }

         return var1.maxInputSize + var2;
      }
   }

   private static boolean isBufferLate(long var0) {
      boolean var2;
      if (var0 < -30000L) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   private static boolean isBufferVeryLate(long var0) {
      boolean var2;
      if (var0 < -500000L) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   private void maybeNotifyDroppedFrames() {
      if (this.droppedFrames > 0) {
         long var1 = SystemClock.elapsedRealtime();
         long var3 = this.droppedFrameAccumulationStartTimeMs;
         this.eventDispatcher.droppedFrames(this.droppedFrames, var1 - var3);
         this.droppedFrames = 0;
         this.droppedFrameAccumulationStartTimeMs = var1;
      }
   }

   private void maybeNotifyVideoFrameProcessingOffset() {
      int var1 = this.videoFrameProcessingOffsetCount;
      if (var1 != 0) {
         this.eventDispatcher.reportVideoFrameProcessingOffset(this.totalVideoFrameProcessingOffsetUs, var1);
         this.totalVideoFrameProcessingOffsetUs = 0L;
         this.videoFrameProcessingOffsetCount = 0;
      }
   }

   private void maybeNotifyVideoSizeChanged() {
      if (this.currentWidth != -1 || this.currentHeight != -1) {
         VideoSize var1 = this.reportedVideoSize;
         if (var1 == null
            || var1.width != this.currentWidth
            || this.reportedVideoSize.height != this.currentHeight
            || this.reportedVideoSize.unappliedRotationDegrees != this.currentUnappliedRotationDegrees
            || this.reportedVideoSize.pixelWidthHeightRatio != this.currentPixelWidthHeightRatio) {
            var1 = new VideoSize(this.currentWidth, this.currentHeight, this.currentUnappliedRotationDegrees, this.currentPixelWidthHeightRatio);
            this.reportedVideoSize = var1;
            this.eventDispatcher.videoSizeChanged(var1);
         }
      }
   }

   private void maybeRenotifyRenderedFirstFrame() {
      if (this.haveReportedFirstFrameRenderedForCurrentSurface) {
         this.eventDispatcher.renderedFirstFrame(this.surface);
      }
   }

   private void maybeRenotifyVideoSizeChanged() {
      VideoSize var1 = this.reportedVideoSize;
      if (var1 != null) {
         this.eventDispatcher.videoSizeChanged(var1);
      }
   }

   private void notifyFrameMetadataListener(long var1, long var3, Format var5) {
      VideoFrameMetadataListener var6 = this.frameMetadataListener;
      if (var6 != null) {
         var6.onVideoFrameAboutToBeRendered(var1, var3, var5, this.getCodecOutputMediaFormat());
      }
   }

   private void onProcessedTunneledEndOfStream() {
      this.setPendingOutputEndOfStream();
   }

   private void releaseDummySurface() {
      Surface var2 = this.surface;
      DummySurface var1 = this.dummySurface;
      if (var2 == var1) {
         this.surface = null;
      }

      var1.release();
      this.dummySurface = null;
   }

   private static void setHdr10PlusInfoV29(MediaCodecAdapter var0, byte[] var1) {
      Bundle var2 = new Bundle();
      var2.putByteArray("hdr10-plus-info", var1);
      var0.setParameters(var2);
   }

   private void setJoiningDeadlineMs() {
      long var1;
      if (this.allowedJoiningTimeMs > 0L) {
         var1 = SystemClock.elapsedRealtime() + this.allowedJoiningTimeMs;
      } else {
         var1 = -9223372036854775807L;
      }

      this.joiningDeadlineMs = var1;
   }

   private void setOutput(Object var1) throws ExoPlaybackException {
      if (var1 instanceof Surface) {
         var1 = var1;
      } else {
         var1 = null;
      }

      Object var3 = var1;
      if (var1 == null) {
         var3 = this.dummySurface;
         if (var3 == null) {
            MediaCodecInfo var4 = this.getCodecInfo();
            var3 = var1;
            if (var4 != null) {
               var3 = var1;
               if (this.shouldUseDummySurface(var4)) {
                  var3 = DummySurface.newInstanceV17(this.context, var4.secure);
                  this.dummySurface = (DummySurface)var3;
               }
            }
         }
      }

      if (this.surface != var3) {
         this.surface = (Surface)var3;
         this.frameReleaseHelper.onSurfaceChanged((Surface)var3);
         this.haveReportedFirstFrameRenderedForCurrentSurface = false;
         int var2 = this.getState();
         MediaCodecAdapter var6 = this.getCodec();
         if (var6 != null) {
            if (Util.SDK_INT >= 23 && var3 != null && !this.codecNeedsSetOutputSurfaceWorkaround) {
               this.setOutputSurfaceV23(var6, (Surface)var3);
            } else {
               this.releaseCodec();
               this.maybeInitCodecOrBypass();
            }
         }

         if (var3 != null && var3 != this.dummySurface) {
            this.maybeRenotifyVideoSizeChanged();
            this.clearRenderedFirstFrame();
            if (var2 == 2) {
               this.setJoiningDeadlineMs();
            }
         } else {
            this.clearReportedVideoSize();
            this.clearRenderedFirstFrame();
         }
      } else if (var3 != null && var3 != this.dummySurface) {
         this.maybeRenotifyVideoSizeChanged();
         this.maybeRenotifyRenderedFirstFrame();
      }
   }

   private boolean shouldUseDummySurface(MediaCodecInfo var1) {
      boolean var2;
      if (Util.SDK_INT < 23
         || this.tunneling
         || this.codecNeedsSetOutputSurfaceWorkaround(var1.name)
         || var1.secure && !DummySurface.isSecureSupported(this.context)) {
         var2 = false;
      } else {
         var2 = true;
      }

      return var2;
   }

   protected DecoderReuseEvaluation canReuseCodec(MediaCodecInfo var1, Format var2, Format var3) {
      int var4;
      DecoderReuseEvaluation var6;
      label20: {
         var6 = var1.canReuseCodec(var2, var3);
         int var5 = var6.discardReasons;
         if (var3.width <= this.codecMaxValues.width) {
            var4 = var5;
            if (var3.height <= this.codecMaxValues.height) {
               break label20;
            }
         }

         var4 = var5 | 256;
      }

      int var9 = var4;
      if (getMaxInputSize(var1, var3) > this.codecMaxValues.inputSize) {
         var9 = var4 | 64;
      }

      String var7 = var1.name;
      if (var9 != 0) {
         var4 = 0;
      } else {
         var4 = var6.result;
      }

      return new DecoderReuseEvaluation(var7, var2, var3, var4, var9);
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   protected boolean codecNeedsSetOutputSurfaceWorkaround(String var1) {
      if (var1.startsWith("OMX.google")) {
         return false;
      } else {
         Class<MediaCodecVideoRenderer> var2 = MediaCodecVideoRenderer.class;
         synchronized (var2){} // $VF: monitorenter 

         Throwable var10000;
         label106: {
            try {
               if (!evaluatedDeviceNeedsSetOutputSurfaceWorkaround) {
                  deviceNeedsSetOutputSurfaceWorkaround = evaluateDeviceNeedsSetOutputSurfaceWorkaround();
                  evaluatedDeviceNeedsSetOutputSurfaceWorkaround = true;
               }
            } catch (Throwable var14) {
               var10000 = var14;
               boolean var10001 = false;
               break label106;
            }

            label103:
            try {
               // $VF: monitorexit
               return deviceNeedsSetOutputSurfaceWorkaround;
            } catch (Throwable var13) {
               var10000 = var13;
               boolean var16 = false;
               break label103;
            }
         }

         while (true) {
            Throwable var15 = var10000;

            try {
               // $VF: monitorexit
               throw var15;
            } catch (Throwable var12) {
               var10000 = var12;
               boolean var17 = false;
               continue;
            }
         }
      }
   }

   protected MediaCodecDecoderException createDecoderException(Throwable var1, MediaCodecInfo var2) {
      return new MediaCodecVideoDecoderException(var1, var2, this.surface);
   }

   protected void dropOutputBuffer(MediaCodecAdapter var1, int var2, long var3) {
      TraceUtil.beginSection("dropVideoBuffer");
      var1.releaseOutputBuffer(var2, false);
      TraceUtil.endSection();
      this.updateDroppedBufferCounters(0, 1);
   }

   protected MediaCodecVideoRenderer.CodecMaxValues getCodecMaxValues(MediaCodecInfo var1, Format var2, Format[] var3) {
      int var6 = var2.width;
      int var9 = var2.height;
      int var4 = getMaxInputSize(var1, var2);
      if (var3.length == 1) {
         int var19 = var4;
         if (var4 != -1) {
            int var20 = getCodecMaxInputSize(var1, var2);
            var19 = var4;
            if (var20 != -1) {
               var19 = Math.min((int)((float)var4 * 1.5F), var20);
            }
         }

         return new MediaCodecVideoRenderer.CodecMaxValues(var6, var9, var19);
      } else {
         int var13 = var3.length;
         int var8 = 0;
         boolean var7 = false;
         int var5 = var9;

         while (var8 < var13) {
            Format var15 = var3[var8];
            Format var14 = var15;
            if (var2.colorInfo != null) {
               var14 = var15;
               if (var15.colorInfo == null) {
                  var14 = var15.buildUpon().setColorInfo(var2.colorInfo).build();
               }
            }

            int var12 = var6;
            int var11 = var5;
            int var10 = var4;
            boolean var22 = var7;
            if (var1.canReuseCodec(var2, var14).result != 0) {
               if (var14.width != -1 && var14.height != -1) {
                  var22 = false;
               } else {
                  var22 = true;
               }

               var22 = var7 | var22;
               var12 = Math.max(var6, var14.width);
               var11 = Math.max(var5, var14.height);
               var10 = Math.max(var4, getMaxInputSize(var1, var14));
            }

            var8++;
            var6 = var12;
            var5 = var11;
            var4 = var10;
            var7 = var22;
         }

         int var25 = var6;
         var9 = var5;
         var8 = var4;
         if (var7) {
            StringBuilder var17 = new StringBuilder(66);
            var17.append("Resolutions unknown. Codec max resolution: ");
            var17.append(var6);
            var17.append("x");
            var17.append(var5);
            Log.w("MediaCodecVideoRenderer", var17.toString());
            Point var18 = getCodecMaxSize(var1, var2);
            var25 = var6;
            var9 = var5;
            var8 = var4;
            if (var18 != null) {
               var25 = Math.max(var6, var18.x);
               var9 = Math.max(var5, var18.y);
               var8 = Math.max(var4, getCodecMaxInputSize(var1, var2.buildUpon().setWidth(var25).setHeight(var9).build()));
               StringBuilder var16 = new StringBuilder(57);
               var16.append("Codec max resolution adjusted to: ");
               var16.append(var25);
               var16.append("x");
               var16.append(var9);
               Log.w("MediaCodecVideoRenderer", var16.toString());
            }
         }

         return new MediaCodecVideoRenderer.CodecMaxValues(var25, var9, var8);
      }
   }

   protected boolean getCodecNeedsEosPropagation() {
      boolean var1;
      if (this.tunneling && Util.SDK_INT < 23) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   protected float getCodecOperatingRateV23(float var1, Format var2, Format[] var3) {
      int var9 = var3.length;
      float var6 = -1.0F;
      int var8 = 0;
      float var5 = -1.0F;

      while (var8 < var9) {
         float var7 = var3[var8].frameRate;
         float var4 = var5;
         if (var7 != -1.0F) {
            var4 = Math.max(var5, var7);
         }

         var8++;
         var5 = var4;
      }

      if (var5 == -1.0F) {
         var1 = var6;
      } else {
         var1 = var5 * var1;
      }

      return var1;
   }

   protected List<MediaCodecInfo> getDecoderInfos(MediaCodecSelector var1, Format var2, boolean var3) throws DecoderQueryException {
      return MediaCodecUtil.getDecoderInfosSortedByFormatSupport(getDecoderInfos(var1, var2, var3, this.tunneling), var2);
   }

   protected Configuration getMediaCodecConfiguration(MediaCodecInfo var1, Format var2, MediaCrypto var3, float var4) {
      DummySurface var7 = this.dummySurface;
      if (var7 != null && var7.secure != var1.secure) {
         this.releaseDummySurface();
      }

      String var8 = var1.codecMimeType;
      MediaCodecVideoRenderer.CodecMaxValues var9 = this.getCodecMaxValues(var1, var2, this.getStreamFormats());
      this.codecMaxValues = var9;
      boolean var6 = this.deviceNeedsNoPostProcessWorkaround;
      int var5;
      if (this.tunneling) {
         var5 = this.tunnelingAudioSessionId;
      } else {
         var5 = 0;
      }

      MediaFormat var10 = this.getMediaFormat(var2, var8, var9, var4, var6, var5);
      if (this.surface == null) {
         if (!this.shouldUseDummySurface(var1)) {
            throw new IllegalStateException();
         }

         if (this.dummySurface == null) {
            this.dummySurface = DummySurface.newInstanceV17(this.context, var1.secure);
         }

         this.surface = this.dummySurface;
      }

      return Configuration.createForVideoDecoding(var1, var10, var2, this.surface, var3);
   }

   protected MediaFormat getMediaFormat(Format var1, String var2, MediaCodecVideoRenderer.CodecMaxValues var3, float var4, boolean var5, int var6) {
      MediaFormat var7 = new MediaFormat();
      var7.setString("mime", var2);
      var7.setInteger("width", var1.width);
      var7.setInteger("height", var1.height);
      MediaFormatUtil.setCsdBuffers(var7, var1.initializationData);
      MediaFormatUtil.maybeSetFloat(var7, "frame-rate", var1.frameRate);
      MediaFormatUtil.maybeSetInteger(var7, "rotation-degrees", var1.rotationDegrees);
      MediaFormatUtil.maybeSetColorInfo(var7, var1.colorInfo);
      if ("video/dolby-vision".equals(var1.sampleMimeType)) {
         Pair var8 = MediaCodecUtil.getCodecProfileAndLevel(var1);
         if (var8 != null) {
            MediaFormatUtil.maybeSetInteger(var7, "profile", (Integer)var8.first);
         }
      }

      var7.setInteger("max-width", var3.width);
      var7.setInteger("max-height", var3.height);
      MediaFormatUtil.maybeSetInteger(var7, "max-input-size", var3.inputSize);
      if (Util.SDK_INT >= 23) {
         var7.setInteger("priority", 0);
         if (var4 != -1.0F) {
            var7.setFloat("operating-rate", var4);
         }
      }

      if (var5) {
         var7.setInteger("no-post-process", 1);
         var7.setInteger("auto-frc", 0);
      }

      if (var6 != 0) {
         configureTunnelingV21(var7, var6);
      }

      return var7;
   }

   public String getName() {
      return "MediaCodecVideoRenderer";
   }

   protected Surface getSurface() {
      return this.surface;
   }

   protected void handleInputBufferSupplementalData(DecoderInputBuffer var1) throws ExoPlaybackException {
      if (this.codecHandlesHdr10PlusOutOfBandMetadata) {
         ByteBuffer var7 = Assertions.checkNotNull(var1.supplementalData);
         if (var7.remaining() >= 7) {
            byte var3 = var7.get();
            short var6 = var7.getShort();
            short var4 = var7.getShort();
            byte var5 = var7.get();
            byte var2 = var7.get();
            ((Buffer)var7).position(0);
            if (var3 == -75 && var6 == 60 && var4 == 1 && var5 == 4 && var2 == 0) {
               byte[] var8 = new byte[var7.remaining()];
               var7.get(var8);
               ((Buffer)var7).position(0);
               setHdr10PlusInfoV29(this.getCodec(), var8);
            }
         }
      }
   }

   public void handleMessage(int var1, Object var2) throws ExoPlaybackException {
      if (var1 != 1) {
         if (var1 != 7) {
            if (var1 != 10) {
               if (var1 != 4) {
                  if (var1 != 5) {
                     super.handleMessage(var1, var2);
                  } else {
                     this.frameReleaseHelper.setChangeFrameRateStrategy((Integer)var2);
                  }
               } else {
                  this.scalingMode = (Integer)var2;
                  var2 = this.getCodec();
                  if (var2 != null) {
                     var2.setVideoScalingMode(this.scalingMode);
                  }
               }
            } else {
               var1 = (Integer)var2;
               if (this.tunnelingAudioSessionId != var1) {
                  this.tunnelingAudioSessionId = var1;
                  if (this.tunneling) {
                     this.releaseCodec();
                  }
               }
            }
         } else {
            this.frameMetadataListener = (VideoFrameMetadataListener)var2;
         }
      } else {
         this.setOutput(var2);
      }
   }

   public boolean isReady() {
      label32: {
         if (super.isReady()) {
            if (this.renderedFirstFrameAfterReset) {
               break label32;
            }

            DummySurface var1 = this.dummySurface;
            if (var1 != null && this.surface == var1 || this.getCodec() == null || this.tunneling) {
               break label32;
            }
         }

         if (this.joiningDeadlineMs == -9223372036854775807L) {
            return false;
         }

         if (SystemClock.elapsedRealtime() < this.joiningDeadlineMs) {
            return true;
         }

         this.joiningDeadlineMs = -9223372036854775807L;
         return false;
      }

      this.joiningDeadlineMs = -9223372036854775807L;
      return true;
   }

   protected boolean maybeDropBuffersToKeyframe(long var1, boolean var3) throws ExoPlaybackException {
      int var4 = this.skipSource(var1);
      if (var4 == 0) {
         return false;
      } else {
         if (var3) {
            DecoderCounters var5 = this.decoderCounters;
            var5.skippedInputBufferCount += var4;
            var5 = this.decoderCounters;
            var5.skippedOutputBufferCount = var5.skippedOutputBufferCount + this.buffersInCodecCount;
         } else {
            DecoderCounters var7 = this.decoderCounters;
            var7.droppedToKeyframeCount++;
            this.updateDroppedBufferCounters(var4, this.buffersInCodecCount);
         }

         this.flushOrReinitializeCodec();
         return true;
      }
   }

   void maybeNotifyRenderedFirstFrame() {
      this.renderedFirstFrameAfterEnable = true;
      if (!this.renderedFirstFrameAfterReset) {
         this.renderedFirstFrameAfterReset = true;
         this.eventDispatcher.renderedFirstFrame(this.surface);
         this.haveReportedFirstFrameRenderedForCurrentSurface = true;
      }
   }

   protected void onCodecError(Exception var1) {
      Log.e("MediaCodecVideoRenderer", "Video codec error", var1);
      this.eventDispatcher.videoCodecError(var1);
   }

   protected void onCodecInitialized(String var1, Configuration var2, long var3, long var5) {
      this.eventDispatcher.decoderInitialized(var1, var3, var5);
      this.codecNeedsSetOutputSurfaceWorkaround = this.codecNeedsSetOutputSurfaceWorkaround(var1);
      this.codecHandlesHdr10PlusOutOfBandMetadata = Assertions.checkNotNull(this.getCodecInfo()).isHdr10PlusOutOfBandMetadataSupported();
      if (Util.SDK_INT >= 23 && this.tunneling) {
         this.tunnelingOnFrameRenderedListener = new MediaCodecVideoRenderer.OnFrameRenderedListenerV23(this, Assertions.checkNotNull(this.getCodec()));
      }
   }

   protected void onCodecReleased(String var1) {
      this.eventDispatcher.decoderReleased(var1);
   }

   protected void onDisabled() {
      this.clearReportedVideoSize();
      this.clearRenderedFirstFrame();
      this.haveReportedFirstFrameRenderedForCurrentSurface = false;
      this.tunnelingOnFrameRenderedListener = null;

      try {
         super.onDisabled();
      } finally {
         this.eventDispatcher.disabled(this.decoderCounters);
      }
   }

   protected void onEnabled(boolean var1, boolean var2) throws ExoPlaybackException {
      super.onEnabled(var1, var2);
      boolean var3 = this.getConfiguration().tunneling;
      if (var3 && this.tunnelingAudioSessionId == 0) {
         var1 = false;
      } else {
         var1 = true;
      }

      Assertions.checkState(var1);
      if (this.tunneling != var3) {
         this.tunneling = var3;
         this.releaseCodec();
      }

      this.eventDispatcher.enabled(this.decoderCounters);
      this.mayRenderFirstFrameAfterEnableIfNotStarted = var2;
      this.renderedFirstFrameAfterEnable = false;
   }

   protected DecoderReuseEvaluation onInputFormatChanged(FormatHolder var1) throws ExoPlaybackException {
      DecoderReuseEvaluation var2 = super.onInputFormatChanged(var1);
      this.eventDispatcher.inputFormatChanged(var1.format, var2);
      return var2;
   }

   protected void onOutputFormatChanged(Format var1, MediaFormat var2) {
      MediaCodecAdapter var5 = this.getCodec();
      if (var5 != null) {
         var5.setVideoScalingMode(this.scalingMode);
      }

      if (this.tunneling) {
         this.currentWidth = var1.width;
         this.currentHeight = var1.height;
      } else {
         Assertions.checkNotNull(var2);
         boolean var3;
         if (var2.containsKey("crop-right") && var2.containsKey("crop-left") && var2.containsKey("crop-bottom") && var2.containsKey("crop-top")) {
            var3 = 1;
         } else {
            var3 = 0;
         }

         int var4;
         if (var3) {
            var4 = var2.getInteger("crop-right") - var2.getInteger("crop-left") + 1;
         } else {
            var4 = var2.getInteger("width");
         }

         this.currentWidth = var4;
         if (var3) {
            var3 = var2.getInteger("crop-bottom") - var2.getInteger("crop-top") + 1;
         } else {
            var3 = var2.getInteger("height");
         }

         this.currentHeight = var3;
      }

      this.currentPixelWidthHeightRatio = var1.pixelWidthHeightRatio;
      if (Util.SDK_INT >= 21) {
         if (var1.rotationDegrees == 90 || var1.rotationDegrees == 270) {
            int var7 = this.currentWidth;
            this.currentWidth = this.currentHeight;
            this.currentHeight = var7;
            this.currentPixelWidthHeightRatio = 1.0F / this.currentPixelWidthHeightRatio;
         }
      } else {
         this.currentUnappliedRotationDegrees = var1.rotationDegrees;
      }

      this.frameReleaseHelper.onFormatChanged(var1.frameRate);
   }

   protected void onPositionReset(long var1, boolean var3) throws ExoPlaybackException {
      super.onPositionReset(var1, var3);
      this.clearRenderedFirstFrame();
      this.frameReleaseHelper.onPositionReset();
      this.lastBufferPresentationTimeUs = -9223372036854775807L;
      this.initialPositionUs = -9223372036854775807L;
      this.consecutiveDroppedFrameCount = 0;
      if (var3) {
         this.setJoiningDeadlineMs();
      } else {
         this.joiningDeadlineMs = -9223372036854775807L;
      }
   }

   protected void onProcessedOutputBuffer(long var1) {
      super.onProcessedOutputBuffer(var1);
      if (!this.tunneling) {
         this.buffersInCodecCount--;
      }
   }

   protected void onProcessedStreamChange() {
      super.onProcessedStreamChange();
      this.clearRenderedFirstFrame();
   }

   protected void onProcessedTunneledBuffer(long var1) throws ExoPlaybackException {
      this.updateOutputFormatForTime(var1);
      this.maybeNotifyVideoSizeChanged();
      DecoderCounters var3 = this.decoderCounters;
      var3.renderedOutputBufferCount++;
      this.maybeNotifyRenderedFirstFrame();
      this.onProcessedOutputBuffer(var1);
   }

   protected void onQueueInputBuffer(DecoderInputBuffer var1) throws ExoPlaybackException {
      if (!this.tunneling) {
         this.buffersInCodecCount++;
      }

      if (Util.SDK_INT < 23 && this.tunneling) {
         this.onProcessedTunneledBuffer(var1.timeUs);
      }
   }

   protected void onReset() {
      try {
         super.onReset();
      } finally {
         if (this.dummySurface != null) {
            this.releaseDummySurface();
         }
      }
   }

   protected void onStarted() {
      super.onStarted();
      this.droppedFrames = 0;
      this.droppedFrameAccumulationStartTimeMs = SystemClock.elapsedRealtime();
      this.lastRenderRealtimeUs = SystemClock.elapsedRealtime() * 1000L;
      this.totalVideoFrameProcessingOffsetUs = 0L;
      this.videoFrameProcessingOffsetCount = 0;
      this.frameReleaseHelper.onStarted();
   }

   protected void onStopped() {
      this.joiningDeadlineMs = -9223372036854775807L;
      this.maybeNotifyDroppedFrames();
      this.maybeNotifyVideoFrameProcessingOffset();
      this.frameReleaseHelper.onStopped();
      super.onStopped();
   }

   protected boolean processOutputBuffer(
      long var1, long var3, MediaCodecAdapter var5, ByteBuffer var6, int var7, int var8, int var9, long var10, boolean var12, boolean var13, Format var14
   ) throws ExoPlaybackException {
      Assertions.checkNotNull(var5);
      if (this.initialPositionUs == -9223372036854775807L) {
         this.initialPositionUs = var1;
      }

      if (var10 != this.lastBufferPresentationTimeUs) {
         this.frameReleaseHelper.onNextFrame(var10);
         this.lastBufferPresentationTimeUs = var10;
      }

      long var21 = this.getOutputStreamOffsetUs();
      long var19 = var10 - var21;
      if (var12 && !var13) {
         this.skipOutputBuffer(var5, var7, var19);
         return true;
      } else {
         double var15 = (double)this.getPlaybackSpeed();
         boolean var27;
         if (this.getState() == 2) {
            var27 = true;
         } else {
            var27 = false;
         }

         long var23 = SystemClock.elapsedRealtime() * 1000L;
         long var17 = (long)((double)(var10 - var1) / var15);
         var10 = var17;
         if (var27) {
            var10 = var17 - (var23 - var3);
         }

         if (this.surface == this.dummySurface) {
            if (isBufferLate(var10)) {
               this.skipOutputBuffer(var5, var7, var19);
               this.updateVideoFrameProcessingOffsetCounters(var10);
               return true;
            } else {
               return false;
            }
         } else {
            var17 = var23 - this.lastRenderRealtimeUs;
            boolean var28;
            if (!this.renderedFirstFrameAfterEnable ? !var27 && !this.mayRenderFirstFrameAfterEnableIfNotStarted : this.renderedFirstFrameAfterReset) {
               var28 = false;
            } else {
               var28 = true;
            }

            if (this.joiningDeadlineMs != -9223372036854775807L || var1 < var21 || !var28 && (!var27 || !this.shouldForceRenderOutputBuffer(var10, var17))) {
               var28 = false;
            } else {
               var28 = true;
            }

            if (var28) {
               var1 = System.nanoTime();
               this.notifyFrameMetadataListener(var19, var1, var14);
               if (Util.SDK_INT >= 21) {
                  this.renderOutputBufferV21(var5, var7, var19, var1);
               } else {
                  this.renderOutputBuffer(var5, var7, var19);
               }

               this.updateVideoFrameProcessingOffsetCounters(var10);
               return true;
            } else {
               if (var27 && var1 != this.initialPositionUs) {
                  var17 = System.nanoTime();
                  var10 = this.frameReleaseHelper.adjustReleaseTime(var10 * 1000L + var17);
                  var17 = (var10 - var17) / 1000L;
                  if (this.joiningDeadlineMs != -9223372036854775807L) {
                     var12 = true;
                  } else {
                     var12 = false;
                  }

                  if (this.shouldDropBuffersToKeyframe(var17, var3, var13) && this.maybeDropBuffersToKeyframe(var1, var12)) {
                     return false;
                  }

                  if (this.shouldDropOutputBuffer(var17, var3, var13)) {
                     if (var12) {
                        this.skipOutputBuffer(var5, var7, var19);
                     } else {
                        this.dropOutputBuffer(var5, var7, var19);
                     }

                     this.updateVideoFrameProcessingOffsetCounters(var17);
                     return true;
                  }

                  if (Util.SDK_INT >= 21) {
                     if (var17 < 50000L) {
                        this.notifyFrameMetadataListener(var19, var10, var14);
                        this.renderOutputBufferV21(var5, var7, var19, var10);
                        this.updateVideoFrameProcessingOffsetCounters(var17);
                        return true;
                     }
                  } else if (var17 < 30000L) {
                     if (var17 > 11000L) {
                        try {
                           Thread.sleep((var17 - 10000L) / 1000L);
                        } catch (InterruptedException var25) {
                           Thread.currentThread().interrupt();
                           return false;
                        }
                     }

                     this.notifyFrameMetadataListener(var19, var10, var14);
                     this.renderOutputBuffer(var5, var7, var19);
                     this.updateVideoFrameProcessingOffsetCounters(var17);
                     return true;
                  }
               }

               return false;
            }
         }
      }
   }

   protected void renderOutputBuffer(MediaCodecAdapter var1, int var2, long var3) {
      this.maybeNotifyVideoSizeChanged();
      TraceUtil.beginSection("releaseOutputBuffer");
      var1.releaseOutputBuffer(var2, true);
      TraceUtil.endSection();
      this.lastRenderRealtimeUs = SystemClock.elapsedRealtime() * 1000L;
      DecoderCounters var5 = this.decoderCounters;
      var5.renderedOutputBufferCount++;
      this.consecutiveDroppedFrameCount = 0;
      this.maybeNotifyRenderedFirstFrame();
   }

   protected void renderOutputBufferV21(MediaCodecAdapter var1, int var2, long var3, long var5) {
      this.maybeNotifyVideoSizeChanged();
      TraceUtil.beginSection("releaseOutputBuffer");
      var1.releaseOutputBuffer(var2, var5);
      TraceUtil.endSection();
      this.lastRenderRealtimeUs = SystemClock.elapsedRealtime() * 1000L;
      DecoderCounters var7 = this.decoderCounters;
      var7.renderedOutputBufferCount++;
      this.consecutiveDroppedFrameCount = 0;
      this.maybeNotifyRenderedFirstFrame();
   }

   protected void resetCodecStateForFlush() {
      super.resetCodecStateForFlush();
      this.buffersInCodecCount = 0;
   }

   protected void setOutputSurfaceV23(MediaCodecAdapter var1, Surface var2) {
      var1.setOutputSurface(var2);
   }

   public void setPlaybackSpeed(float var1, float var2) throws ExoPlaybackException {
      super.setPlaybackSpeed(var1, var2);
      this.frameReleaseHelper.onPlaybackSpeed(var1);
   }

   protected boolean shouldDropBuffersToKeyframe(long var1, long var3, boolean var5) {
      if (isBufferVeryLate(var1) && !var5) {
         var5 = true;
      } else {
         var5 = false;
      }

      return var5;
   }

   protected boolean shouldDropOutputBuffer(long var1, long var3, boolean var5) {
      if (isBufferLate(var1) && !var5) {
         var5 = true;
      } else {
         var5 = false;
      }

      return var5;
   }

   protected boolean shouldForceRenderOutputBuffer(long var1, long var3) {
      boolean var5;
      if (isBufferLate(var1) && var3 > 100000L) {
         var5 = true;
      } else {
         var5 = false;
      }

      return var5;
   }

   protected boolean shouldInitCodec(MediaCodecInfo var1) {
      boolean var2;
      if (this.surface == null && !this.shouldUseDummySurface(var1)) {
         var2 = false;
      } else {
         var2 = true;
      }

      return var2;
   }

   protected void skipOutputBuffer(MediaCodecAdapter var1, int var2, long var3) {
      TraceUtil.beginSection("skipVideoBuffer");
      var1.releaseOutputBuffer(var2, false);
      TraceUtil.endSection();
      DecoderCounters var5 = this.decoderCounters;
      var5.skippedOutputBufferCount++;
   }

   protected int supportsFormat(MediaCodecSelector var1, Format var2) throws DecoderQueryException {
      boolean var9 = MimeTypes.isVideo(var2.sampleMimeType);
      byte var8 = 0;
      if (!var9) {
         return -CC.create(0);
      } else {
         if (var2.drmInitData != null) {
            var9 = true;
         } else {
            var9 = false;
         }

         List var12 = getDecoderInfos(var1, var2, var9, false);
         List var11 = var12;
         if (var9) {
            var11 = var12;
            if (var12.isEmpty()) {
               var11 = getDecoderInfos(var1, var2, false, false);
            }
         }

         if (var11.isEmpty()) {
            return -CC.create(1);
         } else if (!supportsFormatDrm(var2)) {
            return -CC.create(2);
         } else {
            boolean var5;
            boolean var10;
            label68: {
               MediaCodecInfo var20 = (MediaCodecInfo)var11.get(0);
               var10 = var20.isFormatSupported(var2);
               if (!var10) {
                  for (int var3 = 1; var3 < var11.size(); var3++) {
                     MediaCodecInfo var13 = (MediaCodecInfo)var11.get(var3);
                     if (var13.isFormatSupported(var2)) {
                        var19 = var13;
                        var5 = 0;
                        var10 = true;
                        break label68;
                     }
                  }
               }

               var5 = 1;
               var19 = var20;
            }

            byte var16;
            if (var10) {
               var16 = 4;
            } else {
               var16 = 3;
            }

            byte var4;
            if (var19.isSeamlessAdaptationSupported(var2)) {
               var4 = 16;
            } else {
               var4 = 8;
            }

            byte var6;
            if (var19.hardwareAccelerated) {
               var6 = 64;
            } else {
               var6 = 0;
            }

            if (var5) {
               var5 = 128;
            } else {
               var5 = 0;
            }

            byte var7 = var8;
            if (var10) {
               List var14 = getDecoderInfos(var1, var2, var9, true);
               var7 = var8;
               if (!var14.isEmpty()) {
                  MediaCodecInfo var15 = (MediaCodecInfo)MediaCodecUtil.getDecoderInfosSortedByFormatSupport(var14, var2).get(0);
                  var7 = var8;
                  if (var15.isFormatSupported(var2)) {
                     var7 = var8;
                     if (var15.isSeamlessAdaptationSupported(var2)) {
                        var7 = 32;
                     }
                  }
               }
            }

            return -CC.create(var16, var4, var7, var6, var5);
         }
      }
   }

   protected void updateDroppedBufferCounters(int var1, int var2) {
      DecoderCounters var3 = this.decoderCounters;
      var3.droppedInputBufferCount += var1;
      var1 += var2;
      var3 = this.decoderCounters;
      var3.droppedBufferCount += var1;
      this.droppedFrames += var1;
      this.consecutiveDroppedFrameCount += var1;
      this.decoderCounters.maxConsecutiveDroppedBufferCount = Math.max(this.consecutiveDroppedFrameCount, this.decoderCounters.maxConsecutiveDroppedBufferCount);
      var1 = this.maxDroppedFramesToNotify;
      if (var1 > 0 && this.droppedFrames >= var1) {
         this.maybeNotifyDroppedFrames();
      }
   }

   protected void updateVideoFrameProcessingOffsetCounters(long var1) {
      this.decoderCounters.addVideoFrameProcessingOffset(var1);
      this.totalVideoFrameProcessingOffsetUs += var1;
      this.videoFrameProcessingOffsetCount++;
   }

   protected static final class CodecMaxValues {
      public final int height;
      public final int inputSize;
      public final int width;

      public CodecMaxValues(int var1, int var2, int var3) {
         this.width = var1;
         this.height = var2;
         this.inputSize = var3;
      }
   }

   private final class OnFrameRenderedListenerV23 implements OnFrameRenderedListener, Callback {
      private static final int HANDLE_FRAME_RENDERED = 0;
      private final Handler handler;
      final MediaCodecVideoRenderer this$0;

      public OnFrameRenderedListenerV23(MediaCodecVideoRenderer var1, MediaCodecAdapter var2) {
         this.this$0 = var1;
         Handler var3 = Util.createHandlerForCurrentLooper(this);
         this.handler = var3;
         var2.setOnFrameRenderedListener(this, var3);
      }

      private void handleFrameRendered(long var1) {
         if (this == this.this$0.tunnelingOnFrameRenderedListener) {
            if (var1 == Long.MAX_VALUE) {
               this.this$0.onProcessedTunneledEndOfStream();
            } else {
               try {
                  this.this$0.onProcessedTunneledBuffer(var1);
               } catch (ExoPlaybackException var4) {
                  this.this$0.setPendingPlaybackException(var4);
               }
            }
         }
      }

      public boolean handleMessage(Message var1) {
         if (var1.what != 0) {
            return false;
         } else {
            this.handleFrameRendered(Util.toLong(var1.arg1, var1.arg2));
            return true;
         }
      }

      public void onFrameRendered(MediaCodecAdapter var1, long var2, long var4) {
         if (Util.SDK_INT < 30) {
            Message var6 = Message.obtain(this.handler, 0, (int)(var2 >> 32), (int)var2);
            this.handler.sendMessageAtFrontOfQueue(var6);
         } else {
            this.handleFrameRendered(var2);
         }
      }
   }
}
