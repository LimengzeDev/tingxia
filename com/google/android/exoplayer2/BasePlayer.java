package com.google.android.exoplayer2;

import com.google.android.exoplayer2.util.Util;
import java.util.Collections;
import java.util.List;

public abstract class BasePlayer implements Player {
   protected final Timeline.Window window = new Timeline.Window();

   protected BasePlayer() {
   }

   private int getRepeatModeForNavigation() {
      int var2 = this.getRepeatMode();
      int var1 = var2;
      if (var2 == 1) {
         var1 = 0;
      }

      return var1;
   }

   private void seekToOffset(long var1) {
      long var3 = this.getCurrentPosition() + var1;
      long var5 = this.getDuration();
      var1 = var3;
      if (var5 != -9223372036854775807L) {
         var1 = Math.min(var3, var5);
      }

      this.seekTo(Math.max(var1, 0L));
   }

   @Override
   public final void addMediaItem(int var1, MediaItem var2) {
      this.addMediaItems(var1, Collections.singletonList(var2));
   }

   @Override
   public final void addMediaItem(MediaItem var1) {
      this.addMediaItems(Collections.singletonList(var1));
   }

   @Override
   public final void addMediaItems(List<MediaItem> var1) {
      this.addMediaItems(Integer.MAX_VALUE, var1);
   }

   @Override
   public final boolean canAdvertiseSession() {
      return true;
   }

   @Override
   public final void clearMediaItems() {
      this.removeMediaItems(0, Integer.MAX_VALUE);
   }

   @Override
   public final int getBufferedPercentage() {
      long var2 = this.getBufferedPosition();
      long var4 = this.getDuration();
      int var1 = 100;
      if (var2 == -9223372036854775807L || var4 == -9223372036854775807L) {
         var1 = 0;
      } else if (var4 != 0L) {
         var1 = Util.constrainValue((int)(var2 * 100L / var4), 0, 100);
      }

      return var1;
   }

   @Override
   public final long getContentDuration() {
      Timeline var3 = this.getCurrentTimeline();
      long var1;
      if (var3.isEmpty()) {
         var1 = -9223372036854775807L;
      } else {
         var1 = var3.getWindow(this.getCurrentMediaItemIndex(), this.window).getDurationMs();
      }

      return var1;
   }

   @Override
   public final long getCurrentLiveOffset() {
      Timeline var1 = this.getCurrentTimeline();
      if (var1.isEmpty()) {
         return -9223372036854775807L;
      } else {
         return var1.getWindow(this.getCurrentMediaItemIndex(), this.window).windowStartTimeMs == -9223372036854775807L
            ? -9223372036854775807L
            : this.window.getCurrentUnixTimeMs() - this.window.windowStartTimeMs - this.getContentPosition();
      }
   }

   @Override
   public final Object getCurrentManifest() {
      Timeline var1 = this.getCurrentTimeline();
      if (var1.isEmpty()) {
         var1 = null;
      } else {
         var1 = (Timeline)var1.getWindow(this.getCurrentMediaItemIndex(), this.window).manifest;
      }

      return var1;
   }

   @Override
   public final MediaItem getCurrentMediaItem() {
      Timeline var1 = this.getCurrentTimeline();
      MediaItem var2;
      if (var1.isEmpty()) {
         var2 = null;
      } else {
         var2 = var1.getWindow(this.getCurrentMediaItemIndex(), this.window).mediaItem;
      }

      return var2;
   }

   @Deprecated
   @Override
   public final int getCurrentWindowIndex() {
      return this.getCurrentMediaItemIndex();
   }

   @Override
   public final MediaItem getMediaItemAt(int var1) {
      return this.getCurrentTimeline().getWindow(var1, this.window).mediaItem;
   }

   @Override
   public final int getMediaItemCount() {
      return this.getCurrentTimeline().getWindowCount();
   }

   @Override
   public final int getNextMediaItemIndex() {
      Timeline var2 = this.getCurrentTimeline();
      int var1;
      if (var2.isEmpty()) {
         var1 = -1;
      } else {
         var1 = var2.getNextWindowIndex(this.getCurrentMediaItemIndex(), this.getRepeatModeForNavigation(), this.getShuffleModeEnabled());
      }

      return var1;
   }

   @Deprecated
   @Override
   public final int getNextWindowIndex() {
      return this.getNextMediaItemIndex();
   }

   @Override
   public final int getPreviousMediaItemIndex() {
      Timeline var2 = this.getCurrentTimeline();
      int var1;
      if (var2.isEmpty()) {
         var1 = -1;
      } else {
         var1 = var2.getPreviousWindowIndex(this.getCurrentMediaItemIndex(), this.getRepeatModeForNavigation(), this.getShuffleModeEnabled());
      }

      return var1;
   }

   @Deprecated
   @Override
   public final int getPreviousWindowIndex() {
      return this.getPreviousMediaItemIndex();
   }

   @Deprecated
   @Override
   public final boolean hasNext() {
      return this.hasNextMediaItem();
   }

   @Override
   public final boolean hasNextMediaItem() {
      boolean var1;
      if (this.getNextMediaItemIndex() != -1) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   @Deprecated
   @Override
   public final boolean hasNextWindow() {
      return this.hasNextMediaItem();
   }

   @Deprecated
   @Override
   public final boolean hasPrevious() {
      return this.hasPreviousMediaItem();
   }

   @Override
   public final boolean hasPreviousMediaItem() {
      boolean var1;
      if (this.getPreviousMediaItemIndex() != -1) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   @Deprecated
   @Override
   public final boolean hasPreviousWindow() {
      return this.hasPreviousMediaItem();
   }

   @Override
   public final boolean isCommandAvailable(int var1) {
      return this.getAvailableCommands().contains(var1);
   }

   @Override
   public final boolean isCurrentMediaItemDynamic() {
      Timeline var2 = this.getCurrentTimeline();
      boolean var1;
      if (!var2.isEmpty() && var2.getWindow(this.getCurrentMediaItemIndex(), this.window).isDynamic) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   @Override
   public final boolean isCurrentMediaItemLive() {
      Timeline var2 = this.getCurrentTimeline();
      boolean var1;
      if (!var2.isEmpty() && var2.getWindow(this.getCurrentMediaItemIndex(), this.window).isLive()) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   @Override
   public final boolean isCurrentMediaItemSeekable() {
      Timeline var2 = this.getCurrentTimeline();
      boolean var1;
      if (!var2.isEmpty() && var2.getWindow(this.getCurrentMediaItemIndex(), this.window).isSeekable) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   @Deprecated
   @Override
   public final boolean isCurrentWindowDynamic() {
      return this.isCurrentMediaItemDynamic();
   }

   @Deprecated
   @Override
   public final boolean isCurrentWindowLive() {
      return this.isCurrentMediaItemLive();
   }

   @Deprecated
   @Override
   public final boolean isCurrentWindowSeekable() {
      return this.isCurrentMediaItemSeekable();
   }

   @Override
   public final boolean isPlaying() {
      boolean var1;
      if (this.getPlaybackState() == 3 && this.getPlayWhenReady() && this.getPlaybackSuppressionReason() == 0) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   @Override
   public final void moveMediaItem(int var1, int var2) {
      if (var1 != var2) {
         this.moveMediaItems(var1, var1 + 1, var2);
      }
   }

   @Deprecated
   @Override
   public final void next() {
      this.seekToNextMediaItem();
   }

   @Override
   public final void pause() {
      this.setPlayWhenReady(false);
   }

   @Override
   public final void play() {
      this.setPlayWhenReady(true);
   }

   @Deprecated
   @Override
   public final void previous() {
      this.seekToPreviousMediaItem();
   }

   @Override
   public final void removeMediaItem(int var1) {
      this.removeMediaItems(var1, var1 + 1);
   }

   @Override
   public final void seekBack() {
      this.seekToOffset(-this.getSeekBackIncrement());
   }

   @Override
   public final void seekForward() {
      this.seekToOffset(this.getSeekForwardIncrement());
   }

   @Override
   public final void seekTo(long var1) {
      this.seekTo(this.getCurrentMediaItemIndex(), var1);
   }

   @Override
   public final void seekToDefaultPosition() {
      this.seekToDefaultPosition(this.getCurrentMediaItemIndex());
   }

   @Override
   public final void seekToDefaultPosition(int var1) {
      this.seekTo(var1, -9223372036854775807L);
   }

   @Override
   public final void seekToNext() {
      if (!this.getCurrentTimeline().isEmpty() && !this.isPlayingAd()) {
         if (this.hasNextMediaItem()) {
            this.seekToNextMediaItem();
         } else if (this.isCurrentMediaItemLive() && this.isCurrentMediaItemDynamic()) {
            this.seekToDefaultPosition();
         }
      }
   }

   @Override
   public final void seekToNextMediaItem() {
      int var1 = this.getNextMediaItemIndex();
      if (var1 != -1) {
         this.seekToDefaultPosition(var1);
      }
   }

   @Deprecated
   @Override
   public final void seekToNextWindow() {
      this.seekToNextMediaItem();
   }

   @Override
   public final void seekToPrevious() {
      if (!this.getCurrentTimeline().isEmpty() && !this.isPlayingAd()) {
         boolean var1 = this.hasPreviousMediaItem();
         if (this.isCurrentMediaItemLive() && !this.isCurrentMediaItemSeekable()) {
            if (var1) {
               this.seekToPreviousMediaItem();
            }
         } else if (var1 && this.getCurrentPosition() <= this.getMaxSeekToPreviousPosition()) {
            this.seekToPreviousMediaItem();
         } else {
            this.seekTo(0L);
         }
      }
   }

   @Override
   public final void seekToPreviousMediaItem() {
      int var1 = this.getPreviousMediaItemIndex();
      if (var1 != -1) {
         this.seekToDefaultPosition(var1);
      }
   }

   @Deprecated
   @Override
   public final void seekToPreviousWindow() {
      this.seekToPreviousMediaItem();
   }

   @Override
   public final void setMediaItem(MediaItem var1) {
      this.setMediaItems(Collections.singletonList(var1));
   }

   @Override
   public final void setMediaItem(MediaItem var1, long var2) {
      this.setMediaItems(Collections.singletonList(var1), 0, var2);
   }

   @Override
   public final void setMediaItem(MediaItem var1, boolean var2) {
      this.setMediaItems(Collections.singletonList(var1), var2);
   }

   @Override
   public final void setMediaItems(List<MediaItem> var1) {
      this.setMediaItems(var1, true);
   }

   @Override
   public final void setPlaybackSpeed(float var1) {
      this.setPlaybackParameters(this.getPlaybackParameters().withSpeed(var1));
   }
}
