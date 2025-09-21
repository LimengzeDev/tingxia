package com.google.android.exoplayer2.analytics;

import com.google.android.exoplayer2.Timeline;
import com.google.android.exoplayer2.source.MediaSource;

public interface PlaybackSessionManager {
   boolean belongsToSession(AnalyticsListener.EventTime var1, String var2);

   void finishAllSessions(AnalyticsListener.EventTime var1);

   String getActiveSessionId();

   String getSessionForMediaPeriodId(Timeline var1, MediaSource.MediaPeriodId var2);

   void setListener(PlaybackSessionManager.Listener var1);

   void updateSessions(AnalyticsListener.EventTime var1);

   void updateSessionsWithDiscontinuity(AnalyticsListener.EventTime var1, int var2);

   void updateSessionsWithTimelineChange(AnalyticsListener.EventTime var1);

   public interface Listener {
      void onAdPlaybackStarted(AnalyticsListener.EventTime var1, String var2, String var3);

      void onSessionActive(AnalyticsListener.EventTime var1, String var2);

      void onSessionCreated(AnalyticsListener.EventTime var1, String var2);

      void onSessionFinished(AnalyticsListener.EventTime var1, String var2, boolean var3);
   }
}
