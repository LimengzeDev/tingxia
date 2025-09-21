package com.listendown.music.service;

import android.content.Context;
import android.media.MediaPlayer;
import android.media.MediaPlayer.OnBufferingUpdateListener;
import android.media.MediaPlayer.OnCompletionListener;
import android.media.MediaPlayer.OnErrorListener;
import android.media.MediaPlayer.OnInfoListener;
import android.media.MediaPlayer.OnPreparedListener;
import com.nmmedit.protect.NativeUtil;
import java.lang.ref.WeakReference;

public class MusicPlayerEngine implements OnErrorListener, OnCompletionListener, OnBufferingUpdateListener, OnPreparedListener, OnInfoListener {
   static final boolean $assertionsDisabled = false;
   public static final int MAX_VOLUME = 100;
   private final String TAG = "MusicPlayerEngine";
   private MediaPlayer mCurrentMediaPlayer = new MediaPlayer();
   private boolean mIsInitialized;
   private boolean mIsPrepared;
   private final WeakReference<MusicService> mService;
   private MusicPlayerEngine.MusicPlayerEnginePlayCallback musicPlayerEnginePlayCallback;
   private int volume = 100;

   static {
      NativeUtil.classes2Init0(397);
   }

   public MusicPlayerEngine(MusicService var1) {
      this.mIsInitialized = false;
      this.mIsPrepared = false;
      WeakReference var2 = new WeakReference<>(var1);
      this.mService = var2;
      this.mCurrentMediaPlayer.setWakeMode((Context)var2.get(), 1);
   }

   public static native String secToTime(int var0);

   private native boolean setDataSourceImpl(MediaPlayer var1, String var2);

   public static native String unitFormat(int var0);

   public native int getAudioSessionId();

   public native int getCurrentPosition();

   public native long getDuration();

   public native int getPosition();

   public native int getVolume();

   public native boolean isInitialized();

   public native boolean isPlaying();

   public native boolean isPrepared();

   public native void onBufferingUpdate(MediaPlayer var1, int var2);

   public native void onCompletion(MediaPlayer var1);

   public native boolean onError(MediaPlayer var1, int var2, int var3);

   public native boolean onInfo(MediaPlayer var1, int var2, int var3);

   public native void onPrepared(MediaPlayer var1);

   public native void pause();

   public native void playMusic(String var1);

   public native void release();

   public native void setLooping(boolean var1);

   public native void setPlayCallback(MusicPlayerEngine.MusicPlayerEnginePlayCallback var1);

   public native void setSeek(long var1);

   public native void setVolume(int var1);

   public native void start();

   public native void stop();

   interface MusicPlayerEnginePlayCallback {
      void onDuration(int var1);

      void onState(int var1);
   }

   private static class TrackErrorInfo {
      private String audioId;
      private String trackName;

      static {
         NativeUtil.classes2Init0(939);
      }

      public TrackErrorInfo(String var1, String var2) {
         this.audioId = var1;
         this.trackName = var2;
      }

      public native String getAudioId();

      public native String getTrackName();

      public native void setAudioId(String var1);

      public native void setTrackName(String var1);
   }
}
