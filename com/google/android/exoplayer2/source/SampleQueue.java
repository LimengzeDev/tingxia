package com.google.android.exoplayer2.source;

import android.os.Looper;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.FormatHolder;
import com.google.android.exoplayer2.analytics.PlayerId;
import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.drm.DrmSession;
import com.google.android.exoplayer2.drm.DrmSessionEventListener;
import com.google.android.exoplayer2.drm.DrmSessionManager;
import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.upstream.Allocator;
import com.google.android.exoplayer2.upstream.DataReader;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.Util;
import java.io.IOException;

public class SampleQueue implements TrackOutput {
   static final int SAMPLE_CAPACITY_INCREMENT = 1000;
   private static final String TAG = "SampleQueue";
   private int absoluteFirstIndex;
   private int capacity;
   private TrackOutput.CryptoData[] cryptoDatas;
   private DrmSession currentDrmSession;
   private Format downstreamFormat;
   private final DrmSessionEventListener.EventDispatcher drmEventDispatcher;
   private final DrmSessionManager drmSessionManager;
   private final SampleQueue.SampleExtrasHolder extrasHolder;
   private int[] flags;
   private boolean isLastSampleQueued;
   private long largestDiscardedTimestampUs;
   private long largestQueuedTimestampUs;
   private int length;
   private boolean loggedUnexpectedNonSyncSample;
   private long[] offsets;
   private boolean pendingSplice;
   private int readPosition;
   private int relativeFirstIndex;
   private final SampleDataQueue sampleDataQueue;
   private long sampleOffsetUs;
   private final SpannedData<SampleQueue.SharedSampleMetadata> sharedSampleMetadata;
   private int[] sizes;
   private int[] sourceIds;
   private long startTimeUs;
   private long[] timesUs;
   private Format unadjustedUpstreamFormat;
   private boolean upstreamAllSamplesAreSyncSamples;
   private Format upstreamFormat;
   private boolean upstreamFormatAdjustmentRequired;
   private SampleQueue.UpstreamFormatChangedListener upstreamFormatChangeListener;
   private boolean upstreamFormatRequired;
   private boolean upstreamKeyframeRequired;
   private int upstreamSourceId;

   protected SampleQueue(Allocator var1, DrmSessionManager var2, DrmSessionEventListener.EventDispatcher var3) {
      this.drmSessionManager = var2;
      this.drmEventDispatcher = var3;
      this.sampleDataQueue = new SampleDataQueue(var1);
      this.extrasHolder = new SampleQueue.SampleExtrasHolder();
      this.capacity = 1000;
      this.sourceIds = new int[1000];
      this.offsets = new long[1000];
      this.timesUs = new long[1000];
      this.flags = new int[1000];
      this.sizes = new int[1000];
      this.cryptoDatas = new TrackOutput.CryptoData[1000];
      this.sharedSampleMetadata = new SpannedData<>(SampleQueue$$ExternalSyntheticLambda0.INSTANCE);
      this.startTimeUs = Long.MIN_VALUE;
      this.largestDiscardedTimestampUs = Long.MIN_VALUE;
      this.largestQueuedTimestampUs = Long.MIN_VALUE;
      this.upstreamFormatRequired = true;
      this.upstreamKeyframeRequired = true;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private boolean attemptSplice(long var1) {
      synchronized (this){} // $VF: monitorenter 

      Throwable var10000;
      label148: {
         int var3;
         try {
            var3 = this.length;
         } catch (Throwable var27) {
            var10000 = var27;
            boolean var10001 = false;
            break label148;
         }

         boolean var6 = true;
         label145:
         if (var3 == 0) {
            long var4;
            try {
               var4 = this.largestDiscardedTimestampUs;
            } catch (Throwable var24) {
               var10000 = var24;
               boolean var30 = false;
               break label145;
            }

            if (var1 <= var4) {
               var6 = false;
            }

            // $VF: monitorexit
            return var6;
         } else {
            label153: {
               long var29;
               try {
                  var29 = this.getLargestReadTimestampUs();
               } catch (Throwable var26) {
                  var10000 = var26;
                  boolean var31 = false;
                  break label153;
               }

               if (var29 >= var1) {
                  // $VF: monitorexit
                  return false;
               }

               try {
                  var3 = this.countUnreadSamplesBefore(var1);
                  this.discardUpstreamSampleMetadata(this.absoluteFirstIndex + var3);
               } catch (Throwable var25) {
                  var10000 = var25;
                  boolean var32 = false;
                  break label153;
               }

               // $VF: monitorexit
               return true;
            }
         }
      }

      Throwable var7 = var10000;
      // $VF: monitorexit
      throw var7;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private void commitSample(long var1, int var3, long var4, int var6, TrackOutput.CryptoData var7) {
      synchronized (this){} // $VF: monitorenter 

      label704: {
         Throwable var10000;
         label708: {
            int var8;
            try {
               var8 = this.length;
            } catch (Throwable var146) {
               var10000 = var146;
               boolean var10001 = false;
               break label708;
            }

            if (var8 > 0) {
               boolean var9;
               label697: {
                  label696: {
                     try {
                        var8 = this.getRelativeIndex(var8 - 1);
                        if (this.offsets[var8] + (long)this.sizes[var8] <= var4) {
                           break label696;
                        }
                     } catch (Throwable var145) {
                        var10000 = var145;
                        boolean var163 = false;
                        break label708;
                     }

                     var9 = false;
                     break label697;
                  }

                  var9 = true;
               }

               try {
                  Assertions.checkArgument(var9);
               } catch (Throwable var144) {
                  var10000 = var144;
                  boolean var164 = false;
                  break label708;
               }
            }

            boolean var160;
            if ((536870912 & var3) != 0) {
               var160 = true;
            } else {
               var160 = false;
            }

            label709: {
               try {
                  this.isLastSampleQueued = var160;
                  this.largestQueuedTimestampUs = Math.max(this.largestQueuedTimestampUs, var1);
                  var8 = this.getRelativeIndex(this.length);
                  this.timesUs[var8] = var1;
                  this.offsets[var8] = var4;
                  this.sizes[var8] = var6;
                  this.flags[var8] = var3;
                  this.cryptoDatas[var8] = var7;
                  this.sourceIds[var8] = this.upstreamSourceId;
                  if (!this.sharedSampleMetadata.isEmpty() && this.sharedSampleMetadata.getEndValue().format.equals(this.upstreamFormat)) {
                     break label709;
                  }
               } catch (Throwable var143) {
                  var10000 = var143;
                  boolean var165 = false;
                  break label708;
               }

               try {
                  var152 = this.drmSessionManager;
               } catch (Throwable var142) {
                  var10000 = var142;
                  boolean var166 = false;
                  break label708;
               }

               DrmSessionManager.DrmSessionReference var153;
               if (var152 != null) {
                  try {
                     var153 = var152.preacquireSession(this.drmEventDispatcher, this.upstreamFormat);
                  } catch (Throwable var141) {
                     var10000 = var141;
                     boolean var167 = false;
                     break label708;
                  }
               } else {
                  try {
                     var153 = DrmSessionManager.DrmSessionReference.EMPTY;
                  } catch (Throwable var140) {
                     var10000 = var140;
                     boolean var168 = false;
                     break label708;
                  }
               }

               try {
                  SpannedData var11 = this.sharedSampleMetadata;
                  var3 = this.getWriteIndex();
                  SampleQueue.SharedSampleMetadata var10 = new SampleQueue.SharedSampleMetadata((Format)Assertions.checkNotNull(this.upstreamFormat), var153);
                  var11.appendSpan(var3, var10);
               } catch (Throwable var139) {
                  var10000 = var139;
                  boolean var169 = false;
                  break label708;
               }
            }

            try {
               var3 = this.length + 1;
               this.length = var3;
               var8 = this.capacity;
            } catch (Throwable var138) {
               var10000 = var138;
               boolean var170 = false;
               break label708;
            }

            if (var3 != var8) {
               break label704;
            }

            var3 = var8 + 1000;

            int[] var12;
            long[] var13;
            TrackOutput.CryptoData[] var14;
            int[] var161;
            long[] var162;
            try {
               var12 = new int[var3];
               var162 = new long[var3];
               var13 = new long[var3];
               var161 = new int[var3];
               var154 = new int[var3];
               var14 = new TrackOutput.CryptoData[var3];
               var6 = this.relativeFirstIndex;
            } catch (Throwable var137) {
               var10000 = var137;
               boolean var171 = false;
               break label708;
            }

            var8 -= var6;

            label663:
            try {
               System.arraycopy(this.offsets, var6, var162, 0, var8);
               System.arraycopy(this.timesUs, this.relativeFirstIndex, var13, 0, var8);
               System.arraycopy(this.flags, this.relativeFirstIndex, var161, 0, var8);
               System.arraycopy(this.sizes, this.relativeFirstIndex, var154, 0, var8);
               System.arraycopy(this.cryptoDatas, this.relativeFirstIndex, var14, 0, var8);
               System.arraycopy(this.sourceIds, this.relativeFirstIndex, var12, 0, var8);
               var6 = this.relativeFirstIndex;
               System.arraycopy(this.offsets, 0, var162, var8, var6);
               System.arraycopy(this.timesUs, 0, var13, var8, var6);
               System.arraycopy(this.flags, 0, var161, var8, var6);
               System.arraycopy(this.sizes, 0, var154, var8, var6);
               System.arraycopy(this.cryptoDatas, 0, var14, var8, var6);
               System.arraycopy(this.sourceIds, 0, var12, var8, var6);
               this.offsets = var162;
               this.timesUs = var13;
               this.flags = var161;
               this.sizes = var154;
               this.cryptoDatas = var14;
               this.sourceIds = var12;
               this.relativeFirstIndex = 0;
               this.capacity = var3;
               break label704;
            } catch (Throwable var136) {
               var10000 = var136;
               boolean var172 = false;
               break label663;
            }
         }

         Throwable var155 = var10000;
         // $VF: monitorexit
         throw var155;
      }

      // $VF: monitorexit
   }

   private int countUnreadSamplesBefore(long var1) {
      int var4 = this.length;
      int var3 = this.getRelativeIndex(var4 - 1);

      while (var4 > this.readPosition && this.timesUs[var3] >= var1) {
         int var5 = var4 - 1;
         int var6 = var3 - 1;
         var4 = var5;
         var3 = var6;
         if (var6 == -1) {
            var3 = this.capacity - 1;
            var4 = var5;
         }
      }

      return var4;
   }

   @Deprecated
   public static SampleQueue createWithDrm(Allocator var0, Looper var1, DrmSessionManager var2, DrmSessionEventListener.EventDispatcher var3) {
      var2.setPlayer(var1, PlayerId.UNSET);
      return new SampleQueue(var0, (DrmSessionManager)Assertions.checkNotNull(var2), (DrmSessionEventListener.EventDispatcher)Assertions.checkNotNull(var3));
   }

   public static SampleQueue createWithDrm(Allocator var0, DrmSessionManager var1, DrmSessionEventListener.EventDispatcher var2) {
      return new SampleQueue(var0, (DrmSessionManager)Assertions.checkNotNull(var1), (DrmSessionEventListener.EventDispatcher)Assertions.checkNotNull(var2));
   }

   public static SampleQueue createWithoutDrm(Allocator var0) {
      return new SampleQueue(var0, null, null);
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private long discardSampleMetadataTo(long var1, boolean var3, boolean var4) {
      synchronized (this){} // $VF: monitorenter 

      label228: {
         Throwable var10000;
         label232: {
            int var6;
            try {
               var6 = this.length;
            } catch (Throwable var39) {
               var10000 = var39;
               boolean var10001 = false;
               break label232;
            }

            if (var6 == 0) {
               break label228;
            }

            int var7;
            long[] var9;
            try {
               var9 = this.timesUs;
               var7 = this.relativeFirstIndex;
            } catch (Throwable var38) {
               var10000 = var38;
               boolean var43 = false;
               break label232;
            }

            if (var1 < var9[var7]) {
               break label228;
            }

            int var5 = var6;
            if (var4) {
               int var8;
               try {
                  var8 = this.readPosition;
               } catch (Throwable var37) {
                  var10000 = var37;
                  boolean var44 = false;
                  break label232;
               }

               var5 = var6;
               if (var8 != var6) {
                  var5 = var8 + 1;
               }
            }

            try {
               var5 = this.findSampleBefore(var7, var5, var1, var3);
            } catch (Throwable var36) {
               var10000 = var36;
               boolean var45 = false;
               break label232;
            }

            if (var5 == -1) {
               // $VF: monitorexit
               return -1L;
            }

            try {
               var1 = this.discardSamples(var5);
            } catch (Throwable var35) {
               var10000 = var35;
               boolean var46 = false;
               break label232;
            }

            // $VF: monitorexit
            return var1;
         }

         Throwable var42 = var10000;
         // $VF: monitorexit
         throw var42;
      }

      // $VF: monitorexit
      return -1L;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private long discardSampleMetadataToEnd() {
      synchronized (this){} // $VF: monitorenter 

      Throwable var10000;
      label60: {
         int var1;
         try {
            var1 = this.length;
         } catch (Throwable var10) {
            var10000 = var10;
            boolean var10001 = false;
            break label60;
         }

         if (var1 == 0) {
            // $VF: monitorexit
            return -1L;
         }

         long var2;
         try {
            var2 = this.discardSamples(var1);
         } catch (Throwable var9) {
            var10000 = var9;
            boolean var11 = false;
            break label60;
         }

         // $VF: monitorexit
         return var2;
      }

      Throwable var4 = var10000;
      // $VF: monitorexit
      throw var4;
   }

   private long discardSamples(int var1) {
      this.largestDiscardedTimestampUs = Math.max(this.largestDiscardedTimestampUs, this.getLargestTimestamp(var1));
      this.length -= var1;
      int var2 = this.absoluteFirstIndex + var1;
      this.absoluteFirstIndex = var2;
      int var4 = this.relativeFirstIndex + var1;
      this.relativeFirstIndex = var4;
      int var3 = this.capacity;
      if (var4 >= var3) {
         this.relativeFirstIndex = var4 - var3;
      }

      var1 = this.readPosition - var1;
      this.readPosition = var1;
      if (var1 < 0) {
         this.readPosition = 0;
      }

      this.sharedSampleMetadata.discardTo(var2);
      if (this.length == 0) {
         var2 = this.relativeFirstIndex;
         var1 = var2;
         if (var2 == 0) {
            var1 = this.capacity;
         }

         return this.offsets[--var1] + (long)this.sizes[var1];
      } else {
         return this.offsets[this.relativeFirstIndex];
      }
   }

   private long discardUpstreamSampleMetadata(int var1) {
      int var2 = this.getWriteIndex() - var1;
      boolean var5 = false;
      boolean var4;
      if (var2 >= 0 && var2 <= this.length - this.readPosition) {
         var4 = true;
      } else {
         var4 = false;
      }

      Assertions.checkArgument(var4);
      int var3 = this.length - var2;
      this.length = var3;
      this.largestQueuedTimestampUs = Math.max(this.largestDiscardedTimestampUs, this.getLargestTimestamp(var3));
      var4 = var5;
      if (var2 == 0) {
         var4 = var5;
         if (this.isLastSampleQueued) {
            var4 = true;
         }
      }

      this.isLastSampleQueued = var4;
      this.sharedSampleMetadata.discardFrom(var1);
      var1 = this.length;
      if (var1 != 0) {
         var1 = this.getRelativeIndex(var1 - 1);
         return this.offsets[var1] + (long)this.sizes[var1];
      } else {
         return 0L;
      }
   }

   private int findSampleBefore(int var1, int var2, long var3, boolean var5) {
      int var7 = -1;
      int var8 = 0;
      int var6 = var1;
      var1 = var8;

      while (true) {
         var8 = var7;
         if (var1 >= var2) {
            break;
         }

         long[] var9 = this.timesUs;
         var8 = var7;
         if (var9[var6] > var3) {
            break;
         }

         if (!var5 || (this.flags[var6] & 1) != 0) {
            if (var9[var6] == var3) {
               var8 = var1;
               break;
            }

            var7 = var1;
         }

         var8 = var6 + 1;
         var6 = var8;
         if (var8 == this.capacity) {
            var6 = 0;
         }

         var1++;
      }

      return var8;
   }

   private long getLargestTimestamp(int var1) {
      long var5 = Long.MIN_VALUE;
      if (var1 == 0) {
         return Long.MIN_VALUE;
      } else {
         int var2 = this.getRelativeIndex(var1 - 1);
         int var3 = 0;

         long var7;
         while (true) {
            var7 = var5;
            if (var3 >= var1) {
               break;
            }

            var5 = Math.max(var5, this.timesUs[var2]);
            if ((this.flags[var2] & 1) != 0) {
               var7 = var5;
               break;
            }

            int var4 = var2 - 1;
            var2 = var4;
            if (var4 == -1) {
               var2 = this.capacity - 1;
            }

            var3++;
         }

         return var7;
      }
   }

   private int getRelativeIndex(int var1) {
      var1 = this.relativeFirstIndex + var1;
      int var2 = this.capacity;
      if (var1 >= var2) {
         var1 -= var2;
      }

      return var1;
   }

   private boolean hasNextSample() {
      boolean var1;
      if (this.readPosition != this.length) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   private boolean mayReadSample(int var1) {
      DrmSession var3 = this.currentDrmSession;
      boolean var2;
      if (var3 == null || var3.getState() == 4 || (this.flags[var1] & 1073741824) == 0 && this.currentDrmSession.playClearSamplesWithoutKeys()) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   private void onFormatResult(Format var1, FormatHolder var2) {
      Format var4 = this.downstreamFormat;
      boolean var3;
      if (var4 == null) {
         var3 = true;
      } else {
         var3 = false;
      }

      DrmInitData var8;
      if (var3) {
         var8 = null;
      } else {
         var8 = var4.drmInitData;
      }

      this.downstreamFormat = var1;
      DrmInitData var6 = var1.drmInitData;
      DrmSessionManager var5 = this.drmSessionManager;
      Format var10;
      if (var5 != null) {
         var10 = var1.copyWithCryptoType(var5.getCryptoType(var1));
      } else {
         var10 = var1;
      }

      var2.format = var10;
      var2.drmSession = this.currentDrmSession;
      if (this.drmSessionManager != null) {
         if (var3 || !Util.areEqual(var8, var6)) {
            DrmSession var9 = this.currentDrmSession;
            DrmSession var7 = this.drmSessionManager.acquireSession(this.drmEventDispatcher, var1);
            this.currentDrmSession = var7;
            var2.drmSession = var7;
            if (var9 != null) {
               var9.release(this.drmEventDispatcher);
            }
         }
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private int peekSampleMetadata(FormatHolder var1, DecoderInputBuffer var2, boolean var3, boolean var4, SampleQueue.SampleExtrasHolder var5) {
      synchronized (this){} // $VF: monitorenter 

      label1071: {
         label1070: {
            Throwable var10000;
            label1085: {
               label1086: {
                  try {
                     var2.waitingForKeys = false;
                     if (!this.hasNextSample()) {
                        break label1086;
                     }
                  } catch (Throwable var163) {
                     var10000 = var163;
                     boolean var10001 = false;
                     break label1085;
                  }

                  Format var7;
                  try {
                     var7 = this.sharedSampleMetadata.get(this.getReadIndex()).format;
                  } catch (Throwable var159) {
                     var10000 = var159;
                     boolean var166 = false;
                     break label1085;
                  }

                  label1055:
                  if (!var3) {
                     try {
                        if (var7 != this.downstreamFormat) {
                           break label1055;
                        }
                     } catch (Throwable var162) {
                        var10000 = var162;
                        boolean var167 = false;
                        break label1085;
                     }

                     int var6;
                     try {
                        var6 = this.getRelativeIndex(this.readPosition);
                        if (!this.mayReadSample(var6)) {
                           var2.waitingForKeys = true;
                           break label1070;
                        }
                     } catch (Throwable var161) {
                        var10000 = var161;
                        boolean var168 = false;
                        break label1085;
                     }

                     try {
                        var2.setFlags(this.flags[var6]);
                        var2.timeUs = this.timesUs[var6];
                        if (var2.timeUs < this.startTimeUs) {
                           var2.addFlag(Integer.MIN_VALUE);
                        }
                     } catch (Throwable var155) {
                        var10000 = var155;
                        boolean var169 = false;
                        break label1085;
                     }

                     try {
                        var5.size = this.sizes[var6];
                        var5.offset = this.offsets[var6];
                        var5.cryptoData = this.cryptoDatas[var6];
                     } catch (Throwable var154) {
                        var10000 = var154;
                        boolean var170 = false;
                        break label1085;
                     }

                     // $VF: monitorexit
                     return -4;
                  }

                  try {
                     this.onFormatResult(var7, var1);
                  } catch (Throwable var156) {
                     var10000 = var156;
                     boolean var171 = false;
                     break label1085;
                  }

                  // $VF: monitorexit
                  return -5;
               }

               label1038:
               if (!var4) {
                  try {
                     if (this.isLastSampleQueued) {
                        break label1038;
                     }
                  } catch (Throwable var160) {
                     var10000 = var160;
                     boolean var172 = false;
                     break label1085;
                  }

                  try {
                     var165 = this.upstreamFormat;
                  } catch (Throwable var158) {
                     var10000 = var158;
                     boolean var173 = false;
                     break label1085;
                  }

                  if (var165 == null) {
                     break label1071;
                  }

                  if (!var3) {
                     try {
                        if (var165 == this.downstreamFormat) {
                           break label1071;
                        }
                     } catch (Throwable var157) {
                        var10000 = var157;
                        boolean var174 = false;
                        break label1085;
                     }
                  }

                  try {
                     this.onFormatResult((Format)Assertions.checkNotNull(var165), var1);
                  } catch (Throwable var152) {
                     var10000 = var152;
                     boolean var175 = false;
                     break label1085;
                  }

                  // $VF: monitorexit
                  return -5;
               }

               try {
                  var2.setFlags(4);
               } catch (Throwable var153) {
                  var10000 = var153;
                  boolean var176 = false;
                  break label1085;
               }

               // $VF: monitorexit
               return -4;
            }

            Throwable var164 = var10000;
            // $VF: monitorexit
            throw var164;
         }

         // $VF: monitorexit
         return -3;
      }

      // $VF: monitorexit
      return -3;
   }

   private void releaseDrmSessionReferences() {
      DrmSession var1 = this.currentDrmSession;
      if (var1 != null) {
         var1.release(this.drmEventDispatcher);
         this.currentDrmSession = null;
         this.downstreamFormat = null;
      }
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private void rewind() {
      synchronized (this){} // $VF: monitorenter 

      try {
         this.readPosition = 0;
         this.sampleDataQueue.rewind();
      } finally {
         // $VF: monitorexit
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private boolean setUpstreamFormat(Format var1) {
      synchronized (this){} // $VF: monitorenter 

      label157: {
         Throwable var10000;
         label162: {
            boolean var2;
            try {
               this.upstreamFormatRequired = false;
               var2 = Util.areEqual(var1, this.upstreamFormat);
            } catch (Throwable var22) {
               var10000 = var22;
               boolean var10001 = false;
               break label162;
            }

            if (var2) {
               // $VF: monitorexit
               return false;
            }

            label150: {
               try {
                  if (!this.sharedSampleMetadata.isEmpty() && this.sharedSampleMetadata.getEndValue().format.equals(var1)) {
                     this.upstreamFormat = this.sharedSampleMetadata.getEndValue().format;
                     break label150;
                  }
               } catch (Throwable var21) {
                  var10000 = var21;
                  boolean var24 = false;
                  break label162;
               }

               try {
                  this.upstreamFormat = var1;
               } catch (Throwable var20) {
                  var10000 = var20;
                  boolean var25 = false;
                  break label162;
               }
            }

            label140:
            try {
               this.upstreamAllSamplesAreSyncSamples = MimeTypes.allSamplesAreSyncSamples(this.upstreamFormat.sampleMimeType, this.upstreamFormat.codecs);
               this.loggedUnexpectedNonSyncSample = false;
               break label157;
            } catch (Throwable var19) {
               var10000 = var19;
               boolean var26 = false;
               break label140;
            }
         }

         Throwable var23 = var10000;
         // $VF: monitorexit
         throw var23;
      }

      // $VF: monitorexit
      return true;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public long discardSampleMetadataToRead() {
      synchronized (this){} // $VF: monitorenter 

      Throwable var10000;
      label60: {
         int var1;
         try {
            var1 = this.readPosition;
         } catch (Throwable var10) {
            var10000 = var10;
            boolean var10001 = false;
            break label60;
         }

         if (var1 == 0) {
            // $VF: monitorexit
            return -1L;
         }

         long var2;
         try {
            var2 = this.discardSamples(var1);
         } catch (Throwable var9) {
            var10000 = var9;
            boolean var11 = false;
            break label60;
         }

         // $VF: monitorexit
         return var2;
      }

      Throwable var4 = var10000;
      // $VF: monitorexit
      throw var4;
   }

   public final void discardTo(long var1, boolean var3, boolean var4) {
      this.sampleDataQueue.discardDownstreamTo(this.discardSampleMetadataTo(var1, var3, var4));
   }

   public final void discardToEnd() {
      this.sampleDataQueue.discardDownstreamTo(this.discardSampleMetadataToEnd());
   }

   public final void discardToRead() {
      this.sampleDataQueue.discardDownstreamTo(this.discardSampleMetadataToRead());
   }

   public final void discardUpstreamFrom(long var1) {
      if (this.length != 0) {
         boolean var4;
         if (var1 > this.getLargestReadTimestampUs()) {
            var4 = true;
         } else {
            var4 = false;
         }

         Assertions.checkArgument(var4);
         int var3 = this.countUnreadSamplesBefore(var1);
         this.discardUpstreamSamples(this.absoluteFirstIndex + var3);
      }
   }

   public final void discardUpstreamSamples(int var1) {
      this.sampleDataQueue.discardUpstreamSampleBytes(this.discardUpstreamSampleMetadata(var1));
   }

   @Override
   public final void format(Format var1) {
      Format var3 = this.getAdjustedUpstreamFormat(var1);
      this.upstreamFormatAdjustmentRequired = false;
      this.unadjustedUpstreamFormat = var1;
      boolean var2 = this.setUpstreamFormat(var3);
      SampleQueue.UpstreamFormatChangedListener var4 = this.upstreamFormatChangeListener;
      if (var4 != null && var2) {
         var4.onUpstreamFormatChanged(var3);
      }
   }

   protected Format getAdjustedUpstreamFormat(Format var1) {
      Format var2 = var1;
      if (this.sampleOffsetUs != 0L) {
         var2 = var1;
         if (var1.subsampleOffsetUs != Long.MAX_VALUE) {
            var2 = var1.buildUpon().setSubsampleOffsetUs(var1.subsampleOffsetUs + this.sampleOffsetUs).build();
         }
      }

      return var2;
   }

   public final int getFirstIndex() {
      return this.absoluteFirstIndex;
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public final long getFirstTimestampUs() {
      synchronized (this){} // $VF: monitorenter 
      boolean var5 = false /* VF: Semaphore variable */;

      long var1;
      label30: {
         try {
            var5 = true;
            if (this.length != 0) {
               var1 = this.timesUs[this.relativeFirstIndex];
               var5 = false;
               break label30;
            }

            var5 = false;
         } finally {
            if (var5) {
               // $VF: monitorexit
            }
         }

         var1 = Long.MIN_VALUE;
      }

      // $VF: monitorexit
      return var1;
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public final long getLargestQueuedTimestampUs() {
      synchronized (this){} // $VF: monitorenter 

      long var1;
      try {
         var1 = this.largestQueuedTimestampUs;
      } finally {
         // $VF: monitorexit
      }

      return var1;
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public final long getLargestReadTimestampUs() {
      synchronized (this){} // $VF: monitorenter 

      long var1;
      try {
         var1 = Math.max(this.largestDiscardedTimestampUs, this.getLargestTimestamp(this.readPosition));
      } finally {
         // $VF: monitorexit
      }

      return var1;
   }

   public final int getReadIndex() {
      return this.absoluteFirstIndex + this.readPosition;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public final int getSkipCount(long var1, boolean var3) {
      synchronized (this){} // $VF: monitorenter 

      label174: {
         Throwable var10000;
         label178: {
            int var4;
            try {
               var4 = this.getRelativeIndex(this.readPosition);
               if (!this.hasNextSample() || var1 < this.timesUs[var4]) {
                  break label174;
               }
            } catch (Throwable var26) {
               var10000 = var26;
               boolean var10001 = false;
               break label178;
            }

            label165: {
               try {
                  if (var1 <= this.largestQueuedTimestampUs) {
                     break label165;
                  }
               } catch (Throwable var25) {
                  var10000 = var25;
                  boolean var29 = false;
                  break label178;
               }

               if (var3) {
                  int var5;
                  try {
                     var4 = this.length;
                     var5 = this.readPosition;
                  } catch (Throwable var23) {
                     var10000 = var23;
                     boolean var30 = false;
                     break label178;
                  }

                  // $VF: monitorexit
                  return var4 - var5;
               }
            }

            try {
               var4 = this.findSampleBefore(var4, this.length - this.readPosition, var1, true);
            } catch (Throwable var24) {
               var10000 = var24;
               boolean var31 = false;
               break label178;
            }

            if (var4 == -1) {
               // $VF: monitorexit
               return 0;
            }

            // $VF: monitorexit
            return var4;
         }

         Throwable var6 = var10000;
         // $VF: monitorexit
         throw var6;
      }

      // $VF: monitorexit
      return 0;
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public final Format getUpstreamFormat() {
      synchronized (this){} // $VF: monitorenter 
      boolean var3 = false /* VF: Semaphore variable */;

      Format var1;
      label30: {
         try {
            var3 = true;
            if (!this.upstreamFormatRequired) {
               var1 = this.upstreamFormat;
               var3 = false;
               break label30;
            }

            var3 = false;
         } finally {
            if (var3) {
               // $VF: monitorexit
            }
         }

         var1 = null;
      }

      // $VF: monitorexit
      return var1;
   }

   public final int getWriteIndex() {
      return this.absoluteFirstIndex + this.length;
   }

   protected final void invalidateUpstreamFormatAdjustment() {
      this.upstreamFormatAdjustmentRequired = true;
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public final boolean isLastSampleQueued() {
      synchronized (this){} // $VF: monitorenter 

      boolean var1;
      try {
         var1 = this.isLastSampleQueued;
      } finally {
         // $VF: monitorexit
      }

      return var1;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public boolean isReady(boolean var1) {
      synchronized (this){} // $VF: monitorenter 

      Throwable var10000;
      label241: {
         boolean var2;
         try {
            var2 = this.hasNextSample();
         } catch (Throwable var35) {
            var10000 = var35;
            boolean var10001 = false;
            break label241;
         }

         boolean var3 = true;
         label238:
         if (!var2) {
            var2 = var3;
            label228:
            if (!var1) {
               var2 = var3;

               Format var4;
               try {
                  if (this.isLastSampleQueued) {
                     break label228;
                  }

                  var4 = this.upstreamFormat;
               } catch (Throwable var32) {
                  var10000 = var32;
                  boolean var41 = false;
                  break label238;
               }

               if (var4 != null) {
                  Format var5;
                  try {
                     var5 = this.downstreamFormat;
                  } catch (Throwable var31) {
                     var10000 = var31;
                     boolean var42 = false;
                     break label238;
                  }

                  if (var4 != var5) {
                     var2 = var3;
                     break label228;
                  }
               }

               var2 = false;
            }

            // $VF: monitorexit
            return var2;
         } else {
            label246: {
               Format var38;
               Format var40;
               try {
                  var40 = this.sharedSampleMetadata.get(this.getReadIndex()).format;
                  var38 = this.downstreamFormat;
               } catch (Throwable var34) {
                  var10000 = var34;
                  boolean var43 = false;
                  break label246;
               }

               if (var40 != var38) {
                  // $VF: monitorexit
                  return true;
               }

               try {
                  var1 = this.mayReadSample(this.getRelativeIndex(this.readPosition));
               } catch (Throwable var33) {
                  var10000 = var33;
                  boolean var44 = false;
                  break label246;
               }

               // $VF: monitorexit
               return var1;
            }
         }
      }

      Throwable var39 = var10000;
      // $VF: monitorexit
      throw var39;
   }

   public void maybeThrowError() throws IOException {
      DrmSession var1 = this.currentDrmSession;
      if (var1 != null && var1.getState() == 1) {
         throw (DrmSession.DrmSessionException)Assertions.checkNotNull(this.currentDrmSession.getError());
      }
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public final int peekSourceId() {
      synchronized (this){} // $VF: monitorenter 

      int var5;
      try {
         var5 = this.getRelativeIndex(this.readPosition);
         if (this.hasNextSample()) {
            var5 = this.sourceIds[var5];
         } else {
            var5 = this.upstreamSourceId;
         }
      } finally {
         // $VF: monitorexit
      }

      return var5;
   }

   public void preRelease() {
      this.discardToEnd();
      this.releaseDrmSessionReferences();
   }

   public int read(FormatHolder var1, DecoderInputBuffer var2, int var3, boolean var4) {
      boolean var5 = false;
      boolean var7;
      if ((var3 & 2) != 0) {
         var7 = true;
      } else {
         var7 = false;
      }

      int var6 = this.peekSampleMetadata(var1, var2, var7, var4, this.extrasHolder);
      if (var6 == -4 && !var2.isEndOfStream()) {
         if ((var3 & 1) != 0) {
            var5 = true;
         }

         if ((var3 & 4) == 0) {
            if (var5) {
               this.sampleDataQueue.peekToBuffer(var2, this.extrasHolder);
            } else {
               this.sampleDataQueue.readToBuffer(var2, this.extrasHolder);
            }
         }

         if (!var5) {
            this.readPosition++;
         }
      }

      return var6;
   }

   public void release() {
      this.reset(true);
      this.releaseDrmSessionReferences();
   }

   public final void reset() {
      this.reset(false);
   }

   public void reset(boolean var1) {
      this.sampleDataQueue.reset();
      this.length = 0;
      this.absoluteFirstIndex = 0;
      this.relativeFirstIndex = 0;
      this.readPosition = 0;
      this.upstreamKeyframeRequired = true;
      this.startTimeUs = Long.MIN_VALUE;
      this.largestDiscardedTimestampUs = Long.MIN_VALUE;
      this.largestQueuedTimestampUs = Long.MIN_VALUE;
      this.isLastSampleQueued = false;
      this.sharedSampleMetadata.clear();
      if (var1) {
         this.unadjustedUpstreamFormat = null;
         this.upstreamFormat = null;
         this.upstreamFormatRequired = true;
      }
   }

   @Override
   public final int sampleData(DataReader var1, int var2, boolean var3, int var4) throws IOException {
      return this.sampleDataQueue.sampleData(var1, var2, var3);
   }

   @Override
   public final void sampleData(ParsableByteArray var1, int var2, int var3) {
      this.sampleDataQueue.sampleData(var1, var2);
   }

   @Override
   public void sampleMetadata(long var1, int var3, int var4, int var5, TrackOutput.CryptoData var6) {
      if (this.upstreamFormatAdjustmentRequired) {
         this.format((Format)Assertions.checkStateNotNull(this.unadjustedUpstreamFormat));
      }

      int var8 = var3 & 1;
      boolean var7;
      if (var8 != 0) {
         var7 = true;
      } else {
         var7 = false;
      }

      if (this.upstreamKeyframeRequired) {
         if (!var7) {
            return;
         }

         this.upstreamKeyframeRequired = false;
      }

      var1 = this.sampleOffsetUs + var1;
      if (this.upstreamAllSamplesAreSyncSamples) {
         if (var1 < this.startTimeUs) {
            return;
         }

         if (var8 == 0) {
            if (!this.loggedUnexpectedNonSyncSample) {
               String var9 = String.valueOf(this.upstreamFormat);
               StringBuilder var10 = new StringBuilder(String.valueOf(var9).length() + 50);
               var10.append("Overriding unexpected non-sync sample for format: ");
               var10.append(var9);
               Log.w("SampleQueue", var10.toString());
               this.loggedUnexpectedNonSyncSample = true;
            }

            var3 |= 1;
         }
      }

      if (this.pendingSplice) {
         if (!var7 || !this.attemptSplice(var1)) {
            return;
         }

         this.pendingSplice = false;
      }

      this.commitSample(var1, var3, this.sampleDataQueue.getTotalBytesWritten() - (long)var4 - (long)var5, var4, var6);
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public final boolean seekTo(int var1) {
      synchronized (this){} // $VF: monitorenter 

      label100: {
         Throwable var10000;
         label104: {
            int var2;
            try {
               this.rewind();
               var2 = this.absoluteFirstIndex;
            } catch (Throwable var15) {
               var10000 = var15;
               boolean var10001 = false;
               break label104;
            }

            if (var1 < var2) {
               break label100;
            }

            try {
               if (var1 > this.length + var2) {
                  break label100;
               }
            } catch (Throwable var14) {
               var10000 = var14;
               boolean var16 = false;
               break label104;
            }

            try {
               this.startTimeUs = Long.MIN_VALUE;
               this.readPosition = var1 - var2;
            } catch (Throwable var13) {
               var10000 = var13;
               boolean var17 = false;
               break label104;
            }

            // $VF: monitorexit
            return true;
         }

         Throwable var3 = var10000;
         // $VF: monitorexit
         throw var3;
      }

      // $VF: monitorexit
      return false;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public final boolean seekTo(long var1, boolean var3) {
      synchronized (this){} // $VF: monitorenter 

      label135: {
         Throwable var10000;
         label139: {
            int var4;
            label133: {
               try {
                  this.rewind();
                  var4 = this.getRelativeIndex(this.readPosition);
                  if (!this.hasNextSample() || var1 < this.timesUs[var4]) {
                     break label135;
                  }

                  if (var1 <= this.largestQueuedTimestampUs) {
                     break label133;
                  }
               } catch (Throwable var17) {
                  var10000 = var17;
                  boolean var10001 = false;
                  break label139;
               }

               if (!var3) {
                  break label135;
               }
            }

            try {
               var4 = this.findSampleBefore(var4, this.length - this.readPosition, var1, true);
            } catch (Throwable var16) {
               var10000 = var16;
               boolean var19 = false;
               break label139;
            }

            if (var4 == -1) {
               // $VF: monitorexit
               return false;
            }

            try {
               this.startTimeUs = var1;
               this.readPosition += var4;
            } catch (Throwable var15) {
               var10000 = var15;
               boolean var20 = false;
               break label139;
            }

            // $VF: monitorexit
            return true;
         }

         Throwable var5 = var10000;
         // $VF: monitorexit
         throw var5;
      }

      // $VF: monitorexit
      return false;
   }

   public final void setSampleOffsetUs(long var1) {
      if (this.sampleOffsetUs != var1) {
         this.sampleOffsetUs = var1;
         this.invalidateUpstreamFormatAdjustment();
      }
   }

   public final void setStartTimeUs(long var1) {
      this.startTimeUs = var1;
   }

   public final void setUpstreamFormatChangeListener(SampleQueue.UpstreamFormatChangedListener var1) {
      this.upstreamFormatChangeListener = var1;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public final void skip(int var1) {
      label63: {
         Throwable var10000;
         label62: {
            boolean var2;
            label61: {
               label60: {
                  synchronized (this){} // $VF: monitorenter 
                  if (var1 >= 0) {
                     try {
                        if (this.readPosition + var1 <= this.length) {
                           break label60;
                        }
                     } catch (Throwable var9) {
                        var10000 = var9;
                        boolean var10001 = false;
                        break label62;
                     }
                  }

                  var2 = false;
                  break label61;
               }

               var2 = true;
            }

            label53:
            try {
               Assertions.checkArgument(var2);
               this.readPosition += var1;
               break label63;
            } catch (Throwable var8) {
               var10000 = var8;
               boolean var10 = false;
               break label53;
            }
         }

         Throwable var3 = var10000;
         // $VF: monitorexit
         throw var3;
      }

      // $VF: monitorexit
   }

   public final void sourceId(int var1) {
      this.upstreamSourceId = var1;
   }

   public final void splice() {
      this.pendingSplice = true;
   }

   static final class SampleExtrasHolder {
      public TrackOutput.CryptoData cryptoData;
      public long offset;
      public int size;
   }

   private static final class SharedSampleMetadata {
      public final DrmSessionManager.DrmSessionReference drmSessionReference;
      public final Format format;

      private SharedSampleMetadata(Format var1, DrmSessionManager.DrmSessionReference var2) {
         this.format = var1;
         this.drmSessionReference = var2;
      }
   }

   public interface UpstreamFormatChangedListener {
      void onUpstreamFormatChanged(Format var1);
   }
}
