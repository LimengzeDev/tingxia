package com.google.android.exoplayer2.analytics;

import android.util.Base64;
import com.google.android.exoplayer2.Timeline;
import com.google.android.exoplayer2.source.MediaSource;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import com.google.common.base.Supplier;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Random;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;

public final class DefaultPlaybackSessionManager implements PlaybackSessionManager {
   public static final Supplier<String> DEFAULT_SESSION_ID_GENERATOR = DefaultPlaybackSessionManager$$ExternalSyntheticLambda0.INSTANCE;
   private static final Random RANDOM = new Random();
   private static final int SESSION_ID_LENGTH = 12;
   private String currentSessionId;
   private Timeline currentTimeline;
   private PlaybackSessionManager.Listener listener;
   private final Timeline.Period period;
   private final Supplier<String> sessionIdGenerator;
   private final HashMap<String, DefaultPlaybackSessionManager.SessionDescriptor> sessions;
   private final Timeline.Window window;

   public DefaultPlaybackSessionManager() {
      this(DEFAULT_SESSION_ID_GENERATOR);
   }

   public DefaultPlaybackSessionManager(Supplier<String> var1) {
      this.sessionIdGenerator = var1;
      this.window = new Timeline.Window();
      this.period = new Timeline.Period();
      this.sessions = new HashMap<>();
      this.currentTimeline = Timeline.EMPTY;
   }

   private static String generateDefaultSessionId() {
      byte[] var0 = new byte[12];
      RANDOM.nextBytes(var0);
      return Base64.encodeToString(var0, 10);
   }

   private DefaultPlaybackSessionManager.SessionDescriptor getOrAddSession(int var1, MediaSource.MediaPeriodId var2) {
      Iterator var10 = this.sessions.values().iterator();
      DefaultPlaybackSessionManager.SessionDescriptor var8 = null;
      long var4 = Long.MAX_VALUE;

      while (var10.hasNext()) {
         DefaultPlaybackSessionManager.SessionDescriptor var9 = (DefaultPlaybackSessionManager.SessionDescriptor)var10.next();
         var9.maybeSetWindowSequenceNumber(var1, var2);
         if (var9.belongsToSession(var1, var2)) {
            long var6 = var9.windowSequenceNumber;
            if (var6 != -1L) {
               long var13;
               int var3 = (var13 = var6 - var4) == 0L ? 0 : (var13 < 0L ? -1 : 1);
               if (var3 >= 0) {
                  if (var3 == 0
                     && ((DefaultPlaybackSessionManager.SessionDescriptor)Util.castNonNull(var8)).adMediaPeriodId != null
                     && var9.adMediaPeriodId != null) {
                     var8 = var9;
                  }
                  continue;
               }
            }

            var8 = var9;
            var4 = var6;
         }
      }

      DefaultPlaybackSessionManager.SessionDescriptor var12 = var8;
      if (var8 == null) {
         String var11 = (String)this.sessionIdGenerator.get();
         var12 = new DefaultPlaybackSessionManager.SessionDescriptor(this, var11, var1, var2);
         this.sessions.put(var11, var12);
      }

      return var12;
   }

   @RequiresNonNull({"listener"})
   private void updateCurrentSession(AnalyticsListener.EventTime var1) {
      if (var1.timeline.isEmpty()) {
         this.currentSessionId = null;
      } else {
         DefaultPlaybackSessionManager.SessionDescriptor var3 = this.sessions.get(this.currentSessionId);
         DefaultPlaybackSessionManager.SessionDescriptor var2 = this.getOrAddSession(var1.windowIndex, var1.mediaPeriodId);
         this.currentSessionId = var2.sessionId;
         this.updateSessions(var1);
         if (var1.mediaPeriodId != null
            && var1.mediaPeriodId.isAd()
            && (
               var3 == null
                  || var3.windowSequenceNumber != var1.mediaPeriodId.windowSequenceNumber
                  || var3.adMediaPeriodId == null
                  || var3.adMediaPeriodId.adGroupIndex != var1.mediaPeriodId.adGroupIndex
                  || var3.adMediaPeriodId.adIndexInAdGroup != var1.mediaPeriodId.adIndexInAdGroup
            )) {
            MediaSource.MediaPeriodId var4 = new MediaSource.MediaPeriodId(var1.mediaPeriodId.periodUid, var1.mediaPeriodId.windowSequenceNumber);
            var3 = this.getOrAddSession(var1.windowIndex, var4);
            this.listener.onAdPlaybackStarted(var1, var3.sessionId, var2.sessionId);
         }
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public boolean belongsToSession(AnalyticsListener.EventTime var1, String var2) {
      synchronized (this){} // $VF: monitorenter 

      Throwable var10000;
      label60: {
         try {
            var11 = this.sessions.get(var2);
         } catch (Throwable var9) {
            var10000 = var9;
            boolean var10001 = false;
            break label60;
         }

         if (var11 == null) {
            // $VF: monitorexit
            return false;
         }

         boolean var3;
         try {
            var11.maybeSetWindowSequenceNumber(var1.windowIndex, var1.mediaPeriodId);
            var3 = var11.belongsToSession(var1.windowIndex, var1.mediaPeriodId);
         } catch (Throwable var8) {
            var10000 = var8;
            boolean var12 = false;
            break label60;
         }

         // $VF: monitorexit
         return var3;
      }

      Throwable var10 = var10000;
      // $VF: monitorexit
      throw var10;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public void finishAllSessions(AnalyticsListener.EventTime var1) {
      synchronized (this){} // $VF: monitorenter 

      label117: {
         Throwable var10000;
         label116: {
            Iterator var4;
            try {
               this.currentSessionId = null;
               var4 = this.sessions.values().iterator();
            } catch (Throwable var16) {
               var10000 = var16;
               boolean var10001 = false;
               break label116;
            }

            while (true) {
               PlaybackSessionManager.Listener var2;
               DefaultPlaybackSessionManager.SessionDescriptor var3;
               try {
                  while (true) {
                     if (!var4.hasNext()) {
                        break label117;
                     }

                     var3 = (DefaultPlaybackSessionManager.SessionDescriptor)var4.next();
                     var4.remove();
                     if (var3.isCreated) {
                        var2 = this.listener;
                        break;
                     }
                  }
               } catch (Throwable var15) {
                  var10000 = var15;
                  boolean var18 = false;
                  break;
               }

               if (var2 != null) {
                  try {
                     var2.onSessionFinished(var1, var3.sessionId, false);
                  } catch (Throwable var14) {
                     var10000 = var14;
                     boolean var19 = false;
                     break;
                  }
               }
            }
         }

         Throwable var17 = var10000;
         // $VF: monitorexit
         throw var17;
      }

      // $VF: monitorexit
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public String getActiveSessionId() {
      synchronized (this){} // $VF: monitorenter 

      String var1;
      try {
         var1 = this.currentSessionId;
      } finally {
         // $VF: monitorexit
      }

      return var1;
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public String getSessionForMediaPeriodId(Timeline var1, MediaSource.MediaPeriodId var2) {
      synchronized (this){} // $VF: monitorenter 

      try {
         var5 = this.getOrAddSession(var1.getPeriodByUid(var2.periodUid, this.period).windowIndex, var2).sessionId;
      } finally {
         // $VF: monitorexit
      }

      return var5;
   }

   @Override
   public void setListener(PlaybackSessionManager.Listener var1) {
      this.listener = var1;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public void updateSessions(AnalyticsListener.EventTime var1) {
      synchronized (this){} // $VF: monitorenter 

      label673: {
         Throwable var10000;
         label680: {
            boolean var7;
            try {
               Assertions.checkNotNull(this.listener);
               var7 = var1.timeline.isEmpty();
            } catch (Throwable var101) {
               var10000 = var101;
               boolean var10001 = false;
               break label680;
            }

            if (var7) {
               // $VF: monitorexit
               return;
            }

            label667: {
               DefaultPlaybackSessionManager.SessionDescriptor var8;
               try {
                  var8 = this.sessions.get(this.currentSessionId);
                  if (var1.mediaPeriodId == null) {
                     break label667;
                  }
               } catch (Throwable var100) {
                  var10000 = var100;
                  boolean var106 = false;
                  break label680;
               }

               if (var8 != null) {
                  long var3;
                  try {
                     var3 = var8.windowSequenceNumber;
                  } catch (Throwable var98) {
                     var10000 = var98;
                     boolean var107 = false;
                     break label680;
                  }

                  boolean var2;
                  label660: {
                     var2 = false;
                     if (var3 == -1L) {
                        try {
                           if (var8.windowIndex == var1.windowIndex) {
                              break label660;
                           }
                        } catch (Throwable var99) {
                           var10000 = var99;
                           boolean var108 = false;
                           break label680;
                        }
                     } else {
                        long var5;
                        try {
                           var3 = var1.mediaPeriodId.windowSequenceNumber;
                           var5 = var8.windowSequenceNumber;
                        } catch (Throwable var97) {
                           var10000 = var97;
                           boolean var109 = false;
                           break label680;
                        }

                        if (var3 >= var5) {
                           break label660;
                        }
                     }

                     var2 = true;
                  }

                  if (var2) {
                     // $VF: monitorexit
                     return;
                  }
               }
            }

            DefaultPlaybackSessionManager.SessionDescriptor var10;
            try {
               var10 = this.getOrAddSession(var1.windowIndex, var1.mediaPeriodId);
               if (this.currentSessionId == null) {
                  this.currentSessionId = var10.sessionId;
               }
            } catch (Throwable var96) {
               var10000 = var96;
               boolean var110 = false;
               break label680;
            }

            try {
               if (var1.mediaPeriodId != null && var1.mediaPeriodId.isAd()) {
                  MediaSource.MediaPeriodId var9 = new MediaSource.MediaPeriodId(
                     var1.mediaPeriodId.periodUid, var1.mediaPeriodId.windowSequenceNumber, var1.mediaPeriodId.adGroupIndex
                  );
                  DefaultPlaybackSessionManager.SessionDescriptor var11 = this.getOrAddSession(var1.windowIndex, var9);
                  if (!var11.isCreated) {
                     var11.isCreated = true;
                     var1.timeline.getPeriodByUid(var1.mediaPeriodId.periodUid, this.period);
                     long var104 = Math.max(
                        0L, Util.usToMs(this.period.getAdGroupTimeUs(var1.mediaPeriodId.adGroupIndex)) + this.period.getPositionInWindowMs()
                     );
                     AnalyticsListener.EventTime var105 = new AnalyticsListener.EventTime(
                        var1.realtimeMs,
                        var1.timeline,
                        var1.windowIndex,
                        var9,
                        var104,
                        var1.currentTimeline,
                        var1.currentWindowIndex,
                        var1.currentMediaPeriodId,
                        var1.currentPlaybackPositionMs,
                        var1.totalBufferedDurationMs
                     );
                     this.listener.onSessionCreated(var105, var11.sessionId);
                  }
               }
            } catch (Throwable var95) {
               var10000 = var95;
               boolean var111 = false;
               break label680;
            }

            try {
               if (!var10.isCreated) {
                  var10.isCreated = true;
                  this.listener.onSessionCreated(var1, var10.sessionId);
               }
            } catch (Throwable var94) {
               var10000 = var94;
               boolean var112 = false;
               break label680;
            }

            label629:
            try {
               if (var10.sessionId.equals(this.currentSessionId) && !var10.isActive) {
                  var10.isActive = true;
                  this.listener.onSessionActive(var1, var10.sessionId);
               }
               break label673;
            } catch (Throwable var93) {
               var10000 = var93;
               boolean var113 = false;
               break label629;
            }
         }

         Throwable var102 = var10000;
         // $VF: monitorexit
         throw var102;
      }

      // $VF: monitorexit
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public void updateSessionsWithDiscontinuity(AnalyticsListener.EventTime var1, int var2) {
      synchronized (this){} // $VF: monitorenter 

      label415: {
         Throwable var10000;
         label419: {
            try {
               Assertions.checkNotNull(this.listener);
            } catch (Throwable var62) {
               var10000 = var62;
               boolean var10001 = false;
               break label419;
            }

            boolean var64;
            if (var2 == 0) {
               var64 = true;
            } else {
               var64 = false;
            }

            Iterator var5;
            try {
               var5 = this.sessions.values().iterator();
            } catch (Throwable var59) {
               var10000 = var59;
               boolean var65 = false;
               break label419;
            }

            label408:
            while (true) {
               boolean var4;
               DefaultPlaybackSessionManager.SessionDescriptor var6;
               try {
                  while (true) {
                     if (!var5.hasNext()) {
                        break label408;
                     }

                     var6 = (DefaultPlaybackSessionManager.SessionDescriptor)var5.next();
                     if (var6.isFinishedAtEventTime(var1)) {
                        var5.remove();
                        if (var6.isCreated) {
                           var4 = var6.sessionId.equals(this.currentSessionId);
                           break;
                        }
                     }
                  }
               } catch (Throwable var61) {
                  var10000 = var61;
                  boolean var66 = false;
                  break label419;
               }

               boolean var3;
               label402: {
                  label401: {
                     if (var64 && var4) {
                        try {
                           if (var6.isActive) {
                              break label401;
                           }
                        } catch (Throwable var60) {
                           var10000 = var60;
                           boolean var67 = false;
                           break label419;
                        }
                     }

                     var3 = false;
                     break label402;
                  }

                  var3 = true;
               }

               if (var4) {
                  try {
                     this.currentSessionId = null;
                  } catch (Throwable var58) {
                     var10000 = var58;
                     boolean var68 = false;
                     break label419;
                  }
               }

               try {
                  this.listener.onSessionFinished(var1, var6.sessionId, var3);
               } catch (Throwable var57) {
                  var10000 = var57;
                  boolean var69 = false;
                  break label419;
               }
            }

            label380:
            try {
               this.updateCurrentSession(var1);
               break label415;
            } catch (Throwable var56) {
               var10000 = var56;
               boolean var70 = false;
               break label380;
            }
         }

         Throwable var63 = var10000;
         // $VF: monitorexit
         throw var63;
      }

      // $VF: monitorexit
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public void updateSessionsWithTimelineChange(AnalyticsListener.EventTime var1) {
      synchronized (this){} // $VF: monitorenter 

      label257: {
         Throwable var10000;
         label261: {
            Iterator var2;
            Timeline var4;
            try {
               Assertions.checkNotNull(this.listener);
               var4 = this.currentTimeline;
               this.currentTimeline = var1.timeline;
               var2 = this.sessions.values().iterator();
            } catch (Throwable var32) {
               var10000 = var32;
               boolean var10001 = false;
               break label261;
            }

            label254:
            while (true) {
               DefaultPlaybackSessionManager.SessionDescriptor var3;
               try {
                  do {
                     if (!var2.hasNext()) {
                        break label254;
                     }

                     var3 = (DefaultPlaybackSessionManager.SessionDescriptor)var2.next();
                  } while (var3.tryResolvingToNewTimeline(var4, this.currentTimeline) && !var3.isFinishedAtEventTime(var1));
               } catch (Throwable var34) {
                  var10000 = var34;
                  boolean var36 = false;
                  break label261;
               }

               try {
                  var2.remove();
                  if (!var3.isCreated) {
                     continue;
                  }

                  if (var3.sessionId.equals(this.currentSessionId)) {
                     this.currentSessionId = null;
                  }
               } catch (Throwable var33) {
                  var10000 = var33;
                  boolean var37 = false;
                  break label261;
               }

               try {
                  this.listener.onSessionFinished(var1, var3.sessionId, false);
               } catch (Throwable var31) {
                  var10000 = var31;
                  boolean var38 = false;
                  break label261;
               }
            }

            label230:
            try {
               this.updateCurrentSession(var1);
               break label257;
            } catch (Throwable var30) {
               var10000 = var30;
               boolean var39 = false;
               break label230;
            }
         }

         Throwable var35 = var10000;
         // $VF: monitorexit
         throw var35;
      }

      // $VF: monitorexit
   }

   private final class SessionDescriptor {
      private MediaSource.MediaPeriodId adMediaPeriodId;
      private boolean isActive;
      private boolean isCreated;
      private final String sessionId;
      final DefaultPlaybackSessionManager this$0;
      private int windowIndex;
      private long windowSequenceNumber;

      public SessionDescriptor(DefaultPlaybackSessionManager var1, String var2, int var3, MediaSource.MediaPeriodId var4) {
         this.this$0 = var1;
         this.sessionId = var2;
         this.windowIndex = var3;
         long var5;
         if (var4 == null) {
            var5 = -1L;
         } else {
            var5 = var4.windowSequenceNumber;
         }

         this.windowSequenceNumber = var5;
         if (var4 != null && var4.isAd()) {
            this.adMediaPeriodId = var4;
         }
      }

      private int resolveWindowIndexToNewTimeline(Timeline var1, Timeline var2, int var3) {
         if (var3 >= var1.getWindowCount()) {
            if (var3 >= var2.getWindowCount()) {
               var3 = -1;
            }

            return var3;
         } else {
            var1.getWindow(var3, this.this$0.window);

            for (int var5 = this.this$0.window.firstPeriodIndex; var5 <= this.this$0.window.lastPeriodIndex; var5++) {
               int var4 = var2.getIndexOfPeriod(var1.getUidOfPeriod(var5));
               if (var4 != -1) {
                  return var2.getPeriod(var4, this.this$0.period).windowIndex;
               }
            }

            return -1;
         }
      }

      public boolean belongsToSession(int var1, MediaSource.MediaPeriodId var2) {
         boolean var4 = true;
         boolean var5 = true;
         boolean var3 = true;
         if (var2 == null) {
            if (var1 != this.windowIndex) {
               var3 = false;
            }

            return var3;
         } else if (this.adMediaPeriodId == null) {
            if (!var2.isAd() && var2.windowSequenceNumber == this.windowSequenceNumber) {
               var3 = var4;
            } else {
               var3 = false;
            }

            return var3;
         } else {
            if (var2.windowSequenceNumber == this.adMediaPeriodId.windowSequenceNumber
               && var2.adGroupIndex == this.adMediaPeriodId.adGroupIndex
               && var2.adIndexInAdGroup == this.adMediaPeriodId.adIndexInAdGroup) {
               var3 = var5;
            } else {
               var3 = false;
            }

            return var3;
         }
      }

      public boolean isFinishedAtEventTime(AnalyticsListener.EventTime var1) {
         long var7 = this.windowSequenceNumber;
         boolean var5 = false;
         boolean var6 = false;
         boolean var4 = false;
         if (var7 == -1L) {
            return false;
         } else if (var1.mediaPeriodId == null) {
            if (this.windowIndex != var1.windowIndex) {
               var4 = true;
            }

            return var4;
         } else if (var1.mediaPeriodId.windowSequenceNumber > this.windowSequenceNumber) {
            return true;
         } else if (this.adMediaPeriodId == null) {
            return false;
         } else {
            int var3 = var1.timeline.getIndexOfPeriod(var1.mediaPeriodId.periodUid);
            int var2 = var1.timeline.getIndexOfPeriod(this.adMediaPeriodId.periodUid);
            var4 = var6;
            if (var1.mediaPeriodId.windowSequenceNumber >= this.adMediaPeriodId.windowSequenceNumber) {
               if (var3 < var2) {
                  var4 = var6;
               } else {
                  if (var3 > var2) {
                     return true;
                  }

                  if (var1.mediaPeriodId.isAd()) {
                     var2 = var1.mediaPeriodId.adGroupIndex;
                     var3 = var1.mediaPeriodId.adIndexInAdGroup;
                     if (var2 <= this.adMediaPeriodId.adGroupIndex) {
                        if (var2 != this.adMediaPeriodId.adGroupIndex) {
                           return var5;
                        }

                        if (var3 <= this.adMediaPeriodId.adIndexInAdGroup) {
                           return var5;
                        }
                     }

                     return true;
                  }

                  if (var1.mediaPeriodId.nextAdGroupIndex != -1 && var1.mediaPeriodId.nextAdGroupIndex <= this.adMediaPeriodId.adGroupIndex) {
                     return var6;
                  }

                  var4 = true;
               }
            }

            return var4;
         }
      }

      public void maybeSetWindowSequenceNumber(int var1, MediaSource.MediaPeriodId var2) {
         if (this.windowSequenceNumber == -1L && var1 == this.windowIndex && var2 != null) {
            this.windowSequenceNumber = var2.windowSequenceNumber;
         }
      }

      public boolean tryResolvingToNewTimeline(Timeline var1, Timeline var2) {
         int var3 = this.resolveWindowIndexToNewTimeline(var1, var2, this.windowIndex);
         this.windowIndex = var3;
         boolean var4 = false;
         if (var3 == -1) {
            return false;
         } else {
            MediaSource.MediaPeriodId var5 = this.adMediaPeriodId;
            if (var5 == null) {
               return true;
            } else {
               if (var2.getIndexOfPeriod(var5.periodUid) != -1) {
                  var4 = true;
               }

               return var4;
            }
         }
      }
   }
}
