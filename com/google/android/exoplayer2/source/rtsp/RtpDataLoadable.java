package com.google.android.exoplayer2.source.rtsp;

import android.os.Handler;
import com.google.android.exoplayer2.extractor.DefaultExtractorInput;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.PositionHolder;
import com.google.android.exoplayer2.upstream.DataReader;
import com.google.android.exoplayer2.upstream.DataSourceUtil;
import com.google.android.exoplayer2.upstream.Loader$Loadable;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import java.io.IOException;

final class RtpDataLoadable implements Loader$Loadable {
   private final RtpDataLoadable.EventListener eventListener;
   private RtpExtractor extractor;
   private volatile boolean loadCancelled;
   private volatile long nextRtpTimestamp;
   private final ExtractorOutput output;
   private volatile long pendingSeekPositionUs;
   private final Handler playbackThreadHandler;
   private final RtpDataChannel.Factory rtpDataChannelFactory;
   public final RtspMediaTrack rtspMediaTrack;
   public final int trackId;

   public RtpDataLoadable(int var1, RtspMediaTrack var2, RtpDataLoadable.EventListener var3, ExtractorOutput var4, RtpDataChannel.Factory var5) {
      this.trackId = var1;
      this.rtspMediaTrack = var2;
      this.eventListener = var3;
      this.output = var4;
      this.playbackThreadHandler = Util.createHandlerForCurrentLooper();
      this.rtpDataChannelFactory = var5;
      this.pendingSeekPositionUs = -9223372036854775807L;
   }

   @Override
   public void cancelLoad() {
      this.loadCancelled = true;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public void load() throws IOException {
      RtpDataChannel var2 = null;

      RtpDataChannel var3;
      label1926: {
         Throwable var10000;
         label1930: {
            try {
               var3 = this.rtpDataChannelFactory.createAndOpenDataChannel(this.trackId);
            } catch (Throwable var426) {
               var10000 = var426;
               boolean var10001 = false;
               break label1930;
            }

            var2 = var3;

            String var4;
            try {
               var4 = var3.getTransport();
            } catch (Throwable var425) {
               var10000 = var425;
               boolean var432 = false;
               break label1930;
            }

            var2 = var3;

            Handler var5;
            try {
               var5 = this.playbackThreadHandler;
            } catch (Throwable var424) {
               var10000 = var424;
               boolean var433 = false;
               break label1930;
            }

            var2 = var3;

            RtpDataLoadable$$ExternalSyntheticLambda0 var6;
            try {
               var6 = new RtpDataLoadable$$ExternalSyntheticLambda0;
            } catch (Throwable var423) {
               var10000 = var423;
               boolean var434 = false;
               break label1930;
            }

            var2 = var3;

            try {
               var6./* $VF: Unable to resugar constructor */<init>(this, var4, var3);
            } catch (Throwable var422) {
               var10000 = var422;
               boolean var435 = false;
               break label1930;
            }

            var2 = var3;

            try {
               var5.post(var6);
            } catch (Throwable var421) {
               var10000 = var421;
               boolean var436 = false;
               break label1930;
            }

            var2 = var3;

            try {
               var428 = new DefaultExtractorInput;
            } catch (Throwable var420) {
               var10000 = var420;
               boolean var437 = false;
               break label1930;
            }

            var2 = var3;

            try {
               var428./* $VF: Unable to resugar constructor */<init>((DataReader)Assertions.checkNotNull(var3), 0L, -1L);
            } catch (Throwable var419) {
               var10000 = var419;
               boolean var438 = false;
               break label1930;
            }

            var2 = var3;

            try {
               var429 = new RtpExtractor;
            } catch (Throwable var418) {
               var10000 = var418;
               boolean var439 = false;
               break label1930;
            }

            var2 = var3;

            try {
               var429./* $VF: Unable to resugar constructor */<init>(this.rtspMediaTrack.payloadFormat, this.trackId);
            } catch (Throwable var417) {
               var10000 = var417;
               boolean var440 = false;
               break label1930;
            }

            var2 = var3;

            try {
               this.extractor = var429;
            } catch (Throwable var416) {
               var10000 = var416;
               boolean var441 = false;
               break label1930;
            }

            var2 = var3;

            try {
               var429.init(this.output);
            } catch (Throwable var415) {
               var10000 = var415;
               boolean var442 = false;
               break label1930;
            }

            while (true) {
               var2 = var3;

               try {
                  if (this.loadCancelled) {
                     break label1926;
                  }
               } catch (Throwable var413) {
                  var10000 = var413;
                  boolean var443 = false;
                  break;
               }

               var2 = var3;

               label1932: {
                  try {
                     if (this.pendingSeekPositionUs == -9223372036854775807L) {
                        break label1932;
                     }
                  } catch (Throwable var414) {
                     var10000 = var414;
                     boolean var444 = false;
                     break;
                  }

                  var2 = var3;

                  try {
                     this.extractor.seek(this.nextRtpTimestamp, this.pendingSeekPositionUs);
                  } catch (Throwable var412) {
                     var10000 = var412;
                     boolean var445 = false;
                     break;
                  }

                  var2 = var3;

                  try {
                     this.pendingSeekPositionUs = -9223372036854775807L;
                  } catch (Throwable var411) {
                     var10000 = var411;
                     boolean var446 = false;
                     break;
                  }
               }

               var2 = var3;

               try {
                  var430 = this.extractor;
               } catch (Throwable var410) {
                  var10000 = var410;
                  boolean var447 = false;
                  break;
               }

               var2 = var3;

               try {
                  var431 = new PositionHolder;
               } catch (Throwable var409) {
                  var10000 = var409;
                  boolean var448 = false;
                  break;
               }

               var2 = var3;

               try {
                  var431./* $VF: Unable to resugar constructor */<init>();
               } catch (Throwable var408) {
                  var10000 = var408;
                  boolean var449 = false;
                  break;
               }

               var2 = var3;

               int var1;
               try {
                  var1 = var430.read(var428, var431);
               } catch (Throwable var407) {
                  var10000 = var407;
                  boolean var450 = false;
                  break;
               }

               if (var1 == -1) {
                  break label1926;
               }
            }
         }

         Throwable var427 = var10000;
         DataSourceUtil.closeQuietly(var2);
         throw var427;
      }

      DataSourceUtil.closeQuietly(var3);
   }

   public void resetForSeek() {
      ((RtpExtractor)Assertions.checkNotNull(this.extractor)).preSeek();
   }

   public void seekToUs(long var1, long var3) {
      this.pendingSeekPositionUs = var1;
      this.nextRtpTimestamp = var3;
   }

   public void setSequenceNumber(int var1) {
      if (!((RtpExtractor)Assertions.checkNotNull(this.extractor)).hasReadFirstRtpPacket()) {
         this.extractor.setFirstSequenceNumber(var1);
      }
   }

   public void setTimestamp(long var1) {
      if (var1 != -9223372036854775807L && !((RtpExtractor)Assertions.checkNotNull(this.extractor)).hasReadFirstRtpPacket()) {
         this.extractor.setFirstTimestamp(var1);
      }
   }

   public interface EventListener {
      void onTransportReady(String var1, RtpDataChannel var2);
   }
}
