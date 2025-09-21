package com.google.android.exoplayer2.source.hls.playlist;

import android.net.Uri;
import com.google.android.exoplayer2.source.MediaSourceEventListener;
import com.google.android.exoplayer2.source.hls.HlsDataSourceFactory;
import com.google.android.exoplayer2.upstream.LoadErrorHandlingPolicy;
import com.google.android.exoplayer2.upstream.LoadErrorHandlingPolicy.LoadErrorInfo;
import java.io.IOException;

public interface HlsPlaylistTracker {
   void addListener(HlsPlaylistTracker.PlaylistEventListener var1);

   boolean excludeMediaPlaylist(Uri var1, long var2);

   long getInitialStartTimeUs();

   HlsMultivariantPlaylist getMultivariantPlaylist();

   HlsMediaPlaylist getPlaylistSnapshot(Uri var1, boolean var2);

   boolean isLive();

   boolean isSnapshotValid(Uri var1);

   void maybeThrowPlaylistRefreshError(Uri var1) throws IOException;

   void maybeThrowPrimaryPlaylistRefreshError() throws IOException;

   void refreshPlaylist(Uri var1);

   void removeListener(HlsPlaylistTracker.PlaylistEventListener var1);

   void start(Uri var1, MediaSourceEventListener.EventDispatcher var2, HlsPlaylistTracker.PrimaryPlaylistListener var3);

   void stop();

   public interface Factory {
      HlsPlaylistTracker createTracker(HlsDataSourceFactory var1, LoadErrorHandlingPolicy var2, HlsPlaylistParserFactory var3);
   }

   public interface PlaylistEventListener {
      void onPlaylistChanged();

      boolean onPlaylistError(Uri var1, LoadErrorInfo var2, boolean var3);
   }

   public static final class PlaylistResetException extends IOException {
      public final Uri url;

      public PlaylistResetException(Uri var1) {
         this.url = var1;
      }
   }

   public static final class PlaylistStuckException extends IOException {
      public final Uri url;

      public PlaylistStuckException(Uri var1) {
         this.url = var1;
      }
   }

   public interface PrimaryPlaylistListener {
      void onPrimaryPlaylistRefreshed(HlsMediaPlaylist var1);
   }
}
