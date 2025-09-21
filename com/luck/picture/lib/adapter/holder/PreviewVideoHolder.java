package com.luck.picture.lib.adapter.holder;

import android.net.Uri;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.FrameLayout.LayoutParams;
import com.google.android.exoplayer2.ExoPlayer;
import com.google.android.exoplayer2.MediaItem;
import com.google.android.exoplayer2.PlaybackException;
import com.google.android.exoplayer2.Player;
import com.google.android.exoplayer2.ExoPlayer.Builder;
import com.google.android.exoplayer2.Player.Listener;
import com.google.android.exoplayer2.ui.StyledPlayerView;
import com.luck.picture.lib.R;
import com.luck.picture.lib.config.PictureMimeType;
import com.luck.picture.lib.config.PictureSelectionConfig;
import com.luck.picture.lib.entity.LocalMedia;
import java.io.File;

public class PreviewVideoHolder extends BasePreviewHolder {
   public ImageView ivPlayButton;
   private final Listener mPlayerListener = new Listener(this) {
      final PreviewVideoHolder this$0;

      {
         this.this$0 = var1;
      }

      public void onPlaybackStateChanged(int var1) {
         if (var1 == 3) {
            this.this$0.playerIngUI();
         } else if (var1 == 2) {
            this.this$0.progress.setVisibility(0);
         } else if (var1 == 4) {
            this.this$0.playerDefaultUI();
         }
      }

      public void onPlayerError(PlaybackException var1) {
         this.this$0.playerDefaultUI();
      }
   };
   public StyledPlayerView mPlayerView;
   public ProgressBar progress;

   public PreviewVideoHolder(View var1) {
      super(var1);
      this.ivPlayButton = (ImageView)var1.findViewById(R.id.iv_play_video);
      this.mPlayerView = (StyledPlayerView)var1.findViewById(R.id.playerView);
      this.progress = (ProgressBar)var1.findViewById(R.id.progress);
      StyledPlayerView var4 = this.mPlayerView;
      byte var2 = 0;
      var4.setUseController(false);
      PictureSelectionConfig var5 = PictureSelectionConfig.getInstance();
      ImageView var3 = this.ivPlayButton;
      if (var5.isPreviewZoomEffect) {
         var2 = 8;
      }

      var3.setVisibility(var2);
   }

   private void playerDefaultUI() {
      this.ivPlayButton.setVisibility(0);
      this.progress.setVisibility(8);
      this.coverImageView.setVisibility(0);
      this.mPlayerView.setVisibility(8);
      if (this.mPreviewEventListener != null) {
         this.mPreviewEventListener.onPreviewVideoTitle(null);
      }
   }

   private void playerIngUI() {
      if (this.progress.getVisibility() == 0) {
         this.progress.setVisibility(8);
      }

      if (this.ivPlayButton.getVisibility() == 0) {
         this.ivPlayButton.setVisibility(8);
      }

      if (this.coverImageView.getVisibility() == 0) {
         this.coverImageView.setVisibility(8);
      }

      if (this.mPlayerView.getVisibility() == 8) {
         this.mPlayerView.setVisibility(0);
      }
   }

   @Override
   public void bindData(LocalMedia var1, int var2) {
      super.bindData(var1, var2);
      this.setScaleDisplaySize(var1);
      this.ivPlayButton.setOnClickListener(new OnClickListener(this) {
         final PreviewVideoHolder this$0;

         {
            this.this$0 = var1;
         }

         public void onClick(View var1) {
            this.this$0.startPlay();
         }
      });
      this.itemView.setOnClickListener(new OnClickListener(this) {
         final PreviewVideoHolder this$0;

         {
            this.this$0 = var1;
         }

         public void onClick(View var1) {
            if (this.this$0.mPreviewEventListener != null) {
               this.this$0.mPreviewEventListener.onBackPressed();
            }
         }
      });
   }

   @Override
   public void onViewAttachedToWindow() {
      ExoPlayer var1 = new Builder(this.itemView.getContext()).build();
      this.mPlayerView.setPlayer(var1);
      var1.addListener(this.mPlayerListener);
   }

   @Override
   public void onViewDetachedFromWindow() {
      Player var1 = this.mPlayerView.getPlayer();
      if (var1 != null) {
         var1.removeListener(this.mPlayerListener);
         var1.release();
         this.mPlayerView.setPlayer(null);
         this.playerDefaultUI();
      }
   }

   public void releaseVideo() {
      Player var1 = this.mPlayerView.getPlayer();
      if (var1 != null) {
         var1.removeListener(this.mPlayerListener);
         var1.release();
      }
   }

   @Override
   protected void setScaleDisplaySize(LocalMedia var1) {
      if (!this.config.isPreviewZoomEffect && this.screenWidth < this.screenHeight) {
         float var2;
         int var3;
         if (var1.getWidth() > var1.getHeight()) {
            var2 = (float)var1.getHeight();
            var3 = var1.getWidth();
         } else {
            var2 = (float)var1.getWidth();
            var3 = var1.getHeight();
         }

         var2 /= (float)var3;
         int var4 = (int)((float)this.screenWidth / var2);
         LayoutParams var5 = (LayoutParams)this.mPlayerView.getLayoutParams();
         var5.width = this.screenWidth;
         if (var4 > this.screenHeight) {
            var3 = this.screenAppInHeight;
         } else {
            var3 = this.screenHeight;
         }

         var5.height = var3;
         var5.gravity = 17;
         LayoutParams var6 = (LayoutParams)this.coverImageView.getLayoutParams();
         var6.width = this.screenWidth;
         if (var4 > this.screenHeight) {
            var3 = this.screenAppInHeight;
         } else {
            var3 = this.screenHeight;
         }

         var6.height = var3;
         var6.gravity = 17;
      }
   }

   public void startPlay() {
      Player var3 = this.mPlayerView.getPlayer();
      if (var3 != null) {
         String var2 = this.media.getAvailablePath();
         ProgressBar var4 = this.progress;
         byte var1 = 0;
         var4.setVisibility(0);
         this.ivPlayButton.setVisibility(8);
         this.mPreviewEventListener.onPreviewVideoTitle(this.media.getFileName());
         MediaItem var5;
         if (PictureMimeType.isContent(var2)) {
            var5 = MediaItem.fromUri(Uri.parse(var2));
         } else if (PictureMimeType.isHasHttp(var2)) {
            var5 = MediaItem.fromUri(var2);
         } else {
            var5 = MediaItem.fromUri(Uri.fromFile(new File(var2)));
         }

         if (this.config.isLoopAutoPlay) {
            var1 = 2;
         }

         var3.setRepeatMode(var1);
         var3.setMediaItem(var5);
         var3.prepare();
         var3.play();
      }
   }
}
