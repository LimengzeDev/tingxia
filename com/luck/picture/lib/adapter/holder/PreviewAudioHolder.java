package com.luck.picture.lib.adapter.holder;

import android.media.MediaPlayer;
import android.media.MediaPlayer.OnCompletionListener;
import android.media.MediaPlayer.OnErrorListener;
import android.media.MediaPlayer.OnPreparedListener;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.view.View.OnClickListener;
import android.view.View.OnLongClickListener;
import android.widget.ImageView;
import android.widget.SeekBar;
import android.widget.TextView;
import android.widget.SeekBar.OnSeekBarChangeListener;
import com.luck.picture.lib.R;
import com.luck.picture.lib.config.PictureMimeType;
import com.luck.picture.lib.entity.LocalMedia;
import com.luck.picture.lib.utils.DateUtils;
import com.luck.picture.lib.utils.DensityUtil;
import com.luck.picture.lib.utils.DoubleUtils;
import com.luck.picture.lib.utils.PictureFileUtils;
import java.io.IOException;

public class PreviewAudioHolder extends BasePreviewHolder {
   private static final long MAX_BACK_FAST_MS = 3000L;
   private static final long MAX_UPDATE_INTERVAL_MS = 1000L;
   private static final long MIN_CURRENT_POSITION = 1000L;
   private boolean isPausePlayer;
   public ImageView ivPlayBack;
   public ImageView ivPlayButton;
   public ImageView ivPlayFast;
   private final Handler mHandler = new Handler(Looper.getMainLooper());
   private final OnCompletionListener mPlayCompletionListener;
   private final OnErrorListener mPlayErrorListener;
   private final OnPreparedListener mPlayPreparedListener;
   private MediaPlayer mPlayer = new MediaPlayer();
   public Runnable mTickerRunnable;
   public SeekBar seekBar;
   public TextView tvAudioName;
   public TextView tvCurrentTime;
   public TextView tvTotalDuration;

   public PreviewAudioHolder(View var1) {
      super(var1);
      this.isPausePlayer = false;
      this.mTickerRunnable = new Runnable(this) {
         final PreviewAudioHolder this$0;

         {
            this.this$0 = var1;
         }

         @Override
         public void run() {
            long var1 = (long)this.this$0.mPlayer.getCurrentPosition();
            String var3 = DateUtils.formatDurationTime(var1);
            if (!TextUtils.equals(var3, this.this$0.tvCurrentTime.getText())) {
               this.this$0.tvCurrentTime.setText(var3);
               if ((long)this.this$0.mPlayer.getDuration() - var1 > 1000L) {
                  this.this$0.seekBar.setProgress((int)var1);
               } else {
                  this.this$0.seekBar.setProgress(this.this$0.mPlayer.getDuration());
               }
            }

            this.this$0.mHandler.postDelayed(this, 1000L - var1 % 1000L);
         }
      };
      this.mPlayCompletionListener = new OnCompletionListener(this) {
         final PreviewAudioHolder this$0;

         {
            this.this$0 = var1;
         }

         public void onCompletion(MediaPlayer var1) {
            this.this$0.stopUpdateProgress();
            this.this$0.resetMediaPlayer();
            this.this$0.playerDefaultUI(true);
         }
      };
      this.mPlayErrorListener = new OnErrorListener(this) {
         final PreviewAudioHolder this$0;

         {
            this.this$0 = var1;
         }

         public boolean onError(MediaPlayer var1, int var2, int var3) {
            this.this$0.resetMediaPlayer();
            this.this$0.playerDefaultUI(true);
            return false;
         }
      };
      this.mPlayPreparedListener = new OnPreparedListener(this) {
         final PreviewAudioHolder this$0;

         {
            this.this$0 = var1;
         }

         public void onPrepared(MediaPlayer var1) {
            if (var1.isPlaying()) {
               this.this$0.seekBar.setMax(var1.getDuration());
               this.this$0.startUpdateProgress();
               this.this$0.playerIngUI();
            } else {
               this.this$0.stopUpdateProgress();
               this.this$0.resetMediaPlayer();
               this.this$0.playerDefaultUI(true);
            }
         }
      };
      this.ivPlayButton = (ImageView)var1.findViewById(R.id.iv_play_video);
      this.tvAudioName = (TextView)var1.findViewById(R.id.tv_audio_name);
      this.tvCurrentTime = (TextView)var1.findViewById(R.id.tv_current_time);
      this.tvTotalDuration = (TextView)var1.findViewById(R.id.tv_total_duration);
      this.seekBar = (SeekBar)var1.findViewById(R.id.music_seek_bar);
      this.ivPlayBack = (ImageView)var1.findViewById(R.id.iv_play_back);
      this.ivPlayFast = (ImageView)var1.findViewById(R.id.iv_play_fast);
   }

   private void fastAudioPlay() {
      if ((long)this.seekBar.getProgress() > 3000L) {
         SeekBar var1 = this.seekBar;
         var1.setProgress(var1.getMax());
      } else {
         SeekBar var2 = this.seekBar;
         var2.setProgress((int)((long)var2.getProgress() + 3000L));
      }

      this.setCurrentPlayTime(this.seekBar.getProgress());
      this.mPlayer.seekTo(this.seekBar.getProgress());
   }

   private void pausePlayer() {
      this.mPlayer.pause();
      this.isPausePlayer = true;
      this.playerDefaultUI(false);
      this.stopUpdateProgress();
   }

   private void playerDefaultUI(boolean var1) {
      this.stopUpdateProgress();
      if (var1) {
         this.seekBar.setProgress(0);
         this.tvCurrentTime.setText("00:00");
      }

      this.setBackFastUI(false);
      this.ivPlayButton.setImageResource(R.drawable.ps_ic_audio_play);
      if (this.mPreviewEventListener != null) {
         this.mPreviewEventListener.onPreviewVideoTitle(null);
      }
   }

   private void playerIngUI() {
      this.startUpdateProgress();
      this.setBackFastUI(true);
      this.ivPlayButton.setImageResource(R.drawable.ps_ic_audio_stop);
   }

   private void resetMediaPlayer() {
      this.isPausePlayer = false;
      this.mPlayer.stop();
      this.mPlayer.reset();
   }

   private void resumePlayer() {
      this.mPlayer.seekTo(this.seekBar.getProgress());
      this.mPlayer.start();
      this.startUpdateProgress();
      this.playerIngUI();
   }

   private void setBackFastUI(boolean var1) {
      this.ivPlayBack.setEnabled(var1);
      this.ivPlayFast.setEnabled(var1);
      if (var1) {
         this.ivPlayBack.setAlpha(1.0F);
         this.ivPlayFast.setAlpha(1.0F);
      } else {
         this.ivPlayBack.setAlpha(0.5F);
         this.ivPlayFast.setAlpha(0.5F);
      }
   }

   private void setCurrentPlayTime(int var1) {
      String var2 = DateUtils.formatDurationTime((long)var1);
      this.tvCurrentTime.setText(var2);
   }

   private void setMediaPlayerListener() {
      this.mPlayer.setOnCompletionListener(this.mPlayCompletionListener);
      this.mPlayer.setOnErrorListener(this.mPlayErrorListener);
      this.mPlayer.setOnPreparedListener(this.mPlayPreparedListener);
   }

   private void setNullMediaPlayerListener() {
      this.mPlayer.setOnCompletionListener(null);
      this.mPlayer.setOnErrorListener(null);
      this.mPlayer.setOnPreparedListener(null);
   }

   private void slowAudioPlay() {
      if ((long)this.seekBar.getProgress() < 3000L) {
         this.seekBar.setProgress(0);
      } else {
         SeekBar var1 = this.seekBar;
         var1.setProgress((int)((long)var1.getProgress() - 3000L));
      }

      this.setCurrentPlayTime(this.seekBar.getProgress());
      this.mPlayer.seekTo(this.seekBar.getProgress());
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   private void startPlayer(String var1) {
      IOException var10000;
      label35: {
         label30: {
            try {
               if (PictureMimeType.isContent(var1)) {
                  this.mPlayer.setDataSource(this.itemView.getContext(), Uri.parse(var1));
                  break label30;
               }
            } catch (IOException var4) {
               var10000 = var4;
               boolean var10001 = false;
               break label35;
            }

            try {
               this.mPlayer.setDataSource(var1);
            } catch (IOException var3) {
               var10000 = var3;
               boolean var6 = false;
               break label35;
            }
         }

         try {
            this.mPlayer.prepare();
            this.mPlayer.seekTo(this.seekBar.getProgress());
            this.mPlayer.start();
            this.isPausePlayer = false;
            return;
         } catch (IOException var2) {
            var10000 = var2;
            boolean var7 = false;
         }
      }

      IOException var5 = var10000;
      var5.printStackTrace();
   }

   private void startUpdateProgress() {
      this.mHandler.post(this.mTickerRunnable);
   }

   private void stopUpdateProgress() {
      this.mHandler.removeCallbacks(this.mTickerRunnable);
   }

   @Override
   public void bindData(LocalMedia var1, int var2) {
      String var6 = var1.getAvailablePath();
      String var8 = DateUtils.getYearDataFormat(var1.getDateAddedTime());
      String var7 = PictureFileUtils.formatAccurateUnitFileSize(var1.getSize());
      StringBuilder var4 = new StringBuilder();
      var4.append(var1.getFileName());
      var4.append("\n");
      var4.append(var8);
      var4.append(" - ");
      var4.append(var7);
      SpannableStringBuilder var5 = new SpannableStringBuilder(var4.toString());
      StringBuilder var9 = new StringBuilder();
      var9.append(var8);
      var9.append(" - ");
      var9.append(var7);
      var7 = var9.toString();
      var2 = var4.indexOf(var7);
      int var3 = var7.length() + var2;
      var5.setSpan(new AbsoluteSizeSpan(DensityUtil.dip2px(this.itemView.getContext(), 12.0F)), var2, var3, 17);
      var5.setSpan(new ForegroundColorSpan(-10132123), var2, var3, 17);
      this.tvAudioName.setText(var5);
      this.tvTotalDuration.setText(DateUtils.formatDurationTime(var1.getDuration()));
      this.seekBar.setMax((int)var1.getDuration());
      this.setBackFastUI(false);
      this.ivPlayBack.setOnClickListener(new OnClickListener(this) {
         final PreviewAudioHolder this$0;

         {
            this.this$0 = var1;
         }

         public void onClick(View var1) {
            this.this$0.slowAudioPlay();
         }
      });
      this.ivPlayFast.setOnClickListener(new OnClickListener(this) {
         final PreviewAudioHolder this$0;

         {
            this.this$0 = var1;
         }

         public void onClick(View var1) {
            this.this$0.fastAudioPlay();
         }
      });
      this.seekBar.setOnSeekBarChangeListener(new OnSeekBarChangeListener(this) {
         final PreviewAudioHolder this$0;

         {
            this.this$0 = var1;
         }

         public void onProgressChanged(SeekBar var1, int var2, boolean var3) {
            if (var3) {
               var1.setProgress(var2);
               this.this$0.setCurrentPlayTime(var2);
               if (this.this$0.mPlayer.isPlaying()) {
                  this.this$0.mPlayer.seekTo(var1.getProgress());
               }
            }
         }

         public void onStartTrackingTouch(SeekBar var1) {
         }

         public void onStopTrackingTouch(SeekBar var1) {
         }
      });
      this.itemView.setOnClickListener(new OnClickListener(this) {
         final PreviewAudioHolder this$0;

         {
            this.this$0 = var1;
         }

         public void onClick(View var1) {
            if (this.this$0.mPreviewEventListener != null) {
               this.this$0.mPreviewEventListener.onBackPressed();
            }
         }
      });
      this.ivPlayButton.setOnClickListener(new OnClickListener(this, var1, var6) {
         final PreviewAudioHolder this$0;
         final LocalMedia val$media;
         final String val$path;

         {
            this.this$0 = var1;
            this.val$media = var2;
            this.val$path = var3;
         }

         public void onClick(View var1) {
            try {
               if (DoubleUtils.isFastDoubleClick()) {
                  return;
               }

               this.this$0.mPreviewEventListener.onPreviewVideoTitle(this.val$media.getFileName());
               if (this.this$0.mPlayer.isPlaying()) {
                  this.this$0.pausePlayer();
               } else if (this.this$0.isPausePlayer) {
                  this.this$0.resumePlayer();
               } else {
                  this.this$0.startPlayer(this.val$path);
               }
            } catch (Exception var2) {
               var2.printStackTrace();
            }
         }
      });
      this.itemView.setOnLongClickListener(new OnLongClickListener(this, var1) {
         final PreviewAudioHolder this$0;
         final LocalMedia val$media;

         {
            this.this$0 = var1;
            this.val$media = var2;
         }

         public boolean onLongClick(View var1) {
            if (this.this$0.mPreviewEventListener != null) {
               this.this$0.mPreviewEventListener.onLongPressDownload(this.val$media);
            }

            return false;
         }
      });
   }

   @Override
   public void onViewAttachedToWindow() {
      this.isPausePlayer = false;
      this.setMediaPlayerListener();
      this.playerDefaultUI(true);
   }

   @Override
   public void onViewDetachedFromWindow() {
      this.isPausePlayer = false;
      this.mHandler.removeCallbacks(this.mTickerRunnable);
      this.setNullMediaPlayerListener();
      this.resetMediaPlayer();
      this.playerDefaultUI(true);
   }

   public void releaseAudio() {
      this.mHandler.removeCallbacks(this.mTickerRunnable);
      if (this.mPlayer != null) {
         this.setNullMediaPlayerListener();
         this.mPlayer.release();
         this.mPlayer = null;
      }
   }
}
