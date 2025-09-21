package com.google.android.exoplayer2.ui;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Looper;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.View.OnClickListener;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.google.android.exoplayer2.ExoPlayerLibraryInfo;
import com.google.android.exoplayer2.Player;
import com.google.android.exoplayer2.Timeline;
import com.google.android.exoplayer2.Player.Events;
import com.google.android.exoplayer2.Player.Listener;
import com.google.android.exoplayer2.Timeline.Period;
import com.google.android.exoplayer2.Timeline.Window;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.RepeatModeUtil;
import com.google.android.exoplayer2.util.Util;
import java.util.Arrays;
import java.util.Formatter;
import java.util.Iterator;
import java.util.Locale;
import java.util.concurrent.CopyOnWriteArrayList;

public class PlayerControlView extends FrameLayout {
   public static final int DEFAULT_REPEAT_TOGGLE_MODES = 0;
   public static final int DEFAULT_SHOW_TIMEOUT_MS = 5000;
   public static final int DEFAULT_TIME_BAR_MIN_UPDATE_INTERVAL_MS = 200;
   private static final int MAX_UPDATE_INTERVAL_MS = 1000;
   public static final int MAX_WINDOWS_FOR_MULTI_WINDOW_TIME_BAR = 100;
   private long[] adGroupTimesMs;
   private final float buttonAlphaDisabled;
   private final float buttonAlphaEnabled;
   private final PlayerControlView.ComponentListener componentListener;
   private long currentBufferedPosition;
   private long currentPosition;
   private long currentWindowOffset;
   private final TextView durationView;
   private long[] extraAdGroupTimesMs;
   private boolean[] extraPlayedAdGroups;
   private final View fastForwardButton;
   private final StringBuilder formatBuilder;
   private final Formatter formatter;
   private final Runnable hideAction;
   private long hideAtMs;
   private boolean isAttachedToWindow;
   private boolean multiWindowTimeBar;
   private final View nextButton;
   private final View pauseButton;
   private final Period period;
   private final View playButton;
   private boolean[] playedAdGroups;
   private Player player;
   private final TextView positionView;
   private final View previousButton;
   private PlayerControlView.ProgressUpdateListener progressUpdateListener;
   private final String repeatAllButtonContentDescription;
   private final Drawable repeatAllButtonDrawable;
   private final String repeatOffButtonContentDescription;
   private final Drawable repeatOffButtonDrawable;
   private final String repeatOneButtonContentDescription;
   private final Drawable repeatOneButtonDrawable;
   private final ImageView repeatToggleButton;
   private int repeatToggleModes;
   private final View rewindButton;
   private boolean scrubbing;
   private boolean showFastForwardButton;
   private boolean showMultiWindowTimeBar;
   private boolean showNextButton;
   private boolean showPreviousButton;
   private boolean showRewindButton;
   private boolean showShuffleButton;
   private int showTimeoutMs;
   private final ImageView shuffleButton;
   private final Drawable shuffleOffButtonDrawable;
   private final String shuffleOffContentDescription;
   private final Drawable shuffleOnButtonDrawable;
   private final String shuffleOnContentDescription;
   private final TimeBar timeBar;
   private int timeBarMinUpdateIntervalMs;
   private final Runnable updateProgressAction;
   private final CopyOnWriteArrayList<PlayerControlView.VisibilityListener> visibilityListeners;
   private final View vrButton;
   private final Window window;

   static {
      ExoPlayerLibraryInfo.registerModule("goog.exo.ui");
   }

   public PlayerControlView(Context var1) {
      this(var1, null);
   }

   public PlayerControlView(Context var1, AttributeSet var2) {
      this(var1, var2, 0);
   }

   public PlayerControlView(Context var1, AttributeSet var2, int var3) {
      this(var1, var2, var3, var2);
   }

   public PlayerControlView(Context var1, AttributeSet var2, int var3, AttributeSet var4) {
      super(var1, var2, var3);
      int var6 = R.layout.exo_player_control_view;
      this.showTimeoutMs = 5000;
      this.repeatToggleModes = 0;
      this.timeBarMinUpdateIntervalMs = 200;
      this.hideAtMs = -9223372036854775807L;
      this.showRewindButton = true;
      this.showFastForwardButton = true;
      this.showPreviousButton = true;
      this.showNextButton = true;
      this.showShuffleButton = false;
      int var5 = var6;
      if (var4 != null) {
         TypedArray var12 = var1.getTheme().obtainStyledAttributes(var4, R.styleable.PlayerControlView, var3, 0);

         try {
            this.showTimeoutMs = var12.getInt(R.styleable.PlayerControlView_show_timeout, this.showTimeoutMs);
            var5 = var12.getResourceId(R.styleable.PlayerControlView_controller_layout_id, var6);
            this.repeatToggleModes = getRepeatToggleModes(var12, this.repeatToggleModes);
            this.showRewindButton = var12.getBoolean(R.styleable.PlayerControlView_show_rewind_button, this.showRewindButton);
            this.showFastForwardButton = var12.getBoolean(R.styleable.PlayerControlView_show_fastforward_button, this.showFastForwardButton);
            this.showPreviousButton = var12.getBoolean(R.styleable.PlayerControlView_show_previous_button, this.showPreviousButton);
            this.showNextButton = var12.getBoolean(R.styleable.PlayerControlView_show_next_button, this.showNextButton);
            this.showShuffleButton = var12.getBoolean(R.styleable.PlayerControlView_show_shuffle_button, this.showShuffleButton);
            this.setTimeBarMinUpdateInterval(var12.getInt(R.styleable.PlayerControlView_time_bar_min_update_interval, this.timeBarMinUpdateIntervalMs));
         } finally {
            var12.recycle();
         }
      }

      this.visibilityListeners = new CopyOnWriteArrayList<>();
      this.period = new Period();
      this.window = new Window();
      StringBuilder var13 = new StringBuilder();
      this.formatBuilder = var13;
      this.formatter = new Formatter(var13, Locale.getDefault());
      this.adGroupTimesMs = new long[0];
      this.playedAdGroups = new boolean[0];
      this.extraAdGroupTimesMs = new long[0];
      this.extraPlayedAdGroups = new boolean[0];
      PlayerControlView.ComponentListener var14 = new PlayerControlView.ComponentListener(this);
      this.componentListener = var14;
      this.updateProgressAction = new PlayerControlView$$ExternalSyntheticLambda1(this);
      this.hideAction = new PlayerControlView$$ExternalSyntheticLambda0(this);
      LayoutInflater.from(var1).inflate(var5, this);
      this.setDescendantFocusability(262144);
      TimeBar var8 = (TimeBar)this.findViewById(R.id.exo_progress);
      View var7 = this.findViewById(R.id.exo_progress_placeholder);
      if (var8 != null) {
         this.timeBar = var8;
      } else if (var7 != null) {
         DefaultTimeBar var27 = new DefaultTimeBar(var1, null, 0, var4);
         var27.setId(R.id.exo_progress);
         var27.setLayoutParams(var7.getLayoutParams());
         ViewGroup var17 = (ViewGroup)var7.getParent();
         var3 = var17.indexOfChild(var7);
         var17.removeView(var7);
         var17.addView(var27, var3);
         this.timeBar = var27;
      } else {
         this.timeBar = null;
      }

      this.durationView = (TextView)this.findViewById(R.id.exo_duration);
      this.positionView = (TextView)this.findViewById(R.id.exo_position);
      TimeBar var18 = this.timeBar;
      if (var18 != null) {
         var18.addListener(var14);
      }

      View var19 = this.findViewById(R.id.exo_play);
      this.playButton = var19;
      if (var19 != null) {
         var19.setOnClickListener(var14);
      }

      View var20 = this.findViewById(R.id.exo_pause);
      this.pauseButton = var20;
      if (var20 != null) {
         var20.setOnClickListener(var14);
      }

      View var21 = this.findViewById(R.id.exo_prev);
      this.previousButton = var21;
      if (var21 != null) {
         var21.setOnClickListener(var14);
      }

      View var22 = this.findViewById(R.id.exo_next);
      this.nextButton = var22;
      if (var22 != null) {
         var22.setOnClickListener(var14);
      }

      View var23 = this.findViewById(R.id.exo_rew);
      this.rewindButton = var23;
      if (var23 != null) {
         var23.setOnClickListener(var14);
      }

      View var24 = this.findViewById(R.id.exo_ffwd);
      this.fastForwardButton = var24;
      if (var24 != null) {
         var24.setOnClickListener(var14);
      }

      ImageView var25 = (ImageView)this.findViewById(R.id.exo_repeat_toggle);
      this.repeatToggleButton = var25;
      if (var25 != null) {
         var25.setOnClickListener(var14);
      }

      ImageView var26 = (ImageView)this.findViewById(R.id.exo_shuffle);
      this.shuffleButton = var26;
      if (var26 != null) {
         var26.setOnClickListener(var14);
      }

      View var15 = this.findViewById(R.id.exo_vr);
      this.vrButton = var15;
      this.setShowVrButton(false);
      this.updateButton(false, false, var15);
      Resources var11 = var1.getResources();
      this.buttonAlphaEnabled = (float)var11.getInteger(R.integer.exo_media_button_opacity_percentage_enabled) / 100.0F;
      this.buttonAlphaDisabled = (float)var11.getInteger(R.integer.exo_media_button_opacity_percentage_disabled) / 100.0F;
      this.repeatOffButtonDrawable = var11.getDrawable(R.drawable.exo_controls_repeat_off);
      this.repeatOneButtonDrawable = var11.getDrawable(R.drawable.exo_controls_repeat_one);
      this.repeatAllButtonDrawable = var11.getDrawable(R.drawable.exo_controls_repeat_all);
      this.shuffleOnButtonDrawable = var11.getDrawable(R.drawable.exo_controls_shuffle_on);
      this.shuffleOffButtonDrawable = var11.getDrawable(R.drawable.exo_controls_shuffle_off);
      this.repeatOffButtonContentDescription = var11.getString(R.string.exo_controls_repeat_off_description);
      this.repeatOneButtonContentDescription = var11.getString(R.string.exo_controls_repeat_one_description);
      this.repeatAllButtonContentDescription = var11.getString(R.string.exo_controls_repeat_all_description);
      this.shuffleOnContentDescription = var11.getString(R.string.exo_controls_shuffle_on_description);
      this.shuffleOffContentDescription = var11.getString(R.string.exo_controls_shuffle_off_description);
      this.currentPosition = -9223372036854775807L;
      this.currentBufferedPosition = -9223372036854775807L;
   }

   private static boolean canShowMultiWindowTimeBar(Timeline var0, Window var1) {
      if (var0.getWindowCount() > 100) {
         return false;
      } else {
         int var3 = var0.getWindowCount();

         for (int var2 = 0; var2 < var3; var2++) {
            if (var0.getWindow(var2, var1).durationUs == -9223372036854775807L) {
               return false;
            }
         }

         return true;
      }
   }

   private void dispatchPause(Player var1) {
      var1.pause();
   }

   private void dispatchPlay(Player var1) {
      int var2 = var1.getPlaybackState();
      if (var2 == 1) {
         var1.prepare();
      } else if (var2 == 4) {
         this.seekTo(var1, var1.getCurrentMediaItemIndex(), -9223372036854775807L);
      }

      var1.play();
   }

   private void dispatchPlayPause(Player var1) {
      int var2 = var1.getPlaybackState();
      if (var2 != 1 && var2 != 4 && var1.getPlayWhenReady()) {
         this.dispatchPause(var1);
      } else {
         this.dispatchPlay(var1);
      }
   }

   private static int getRepeatToggleModes(TypedArray var0, int var1) {
      return var0.getInt(R.styleable.PlayerControlView_repeat_toggle_modes, var1);
   }

   private void hideAfterTimeout() {
      this.removeCallbacks(this.hideAction);
      if (this.showTimeoutMs > 0) {
         long var2 = SystemClock.uptimeMillis();
         int var1 = this.showTimeoutMs;
         this.hideAtMs = var2 + (long)var1;
         if (this.isAttachedToWindow) {
            this.postDelayed(this.hideAction, (long)var1);
         }
      } else {
         this.hideAtMs = -9223372036854775807L;
      }
   }

   private static boolean isHandledMediaKey(int var0) {
      boolean var1;
      if (var0 != 90 && var0 != 89 && var0 != 85 && var0 != 79 && var0 != 126 && var0 != 127 && var0 != 87 && var0 != 88) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   private void requestPlayPauseAccessibilityFocus() {
      boolean var1 = this.shouldShowPauseButton();
      if (!var1) {
         View var2 = this.playButton;
         if (var2 != null) {
            var2.sendAccessibilityEvent(8);
            return;
         }
      }

      if (var1) {
         View var3 = this.pauseButton;
         if (var3 != null) {
            var3.sendAccessibilityEvent(8);
         }
      }
   }

   private void requestPlayPauseFocus() {
      boolean var1 = this.shouldShowPauseButton();
      if (!var1) {
         View var2 = this.playButton;
         if (var2 != null) {
            var2.requestFocus();
            return;
         }
      }

      if (var1) {
         View var3 = this.pauseButton;
         if (var3 != null) {
            var3.requestFocus();
         }
      }
   }

   private void seekTo(Player var1, int var2, long var3) {
      var1.seekTo(var2, var3);
   }

   private void seekToTimeBarPosition(Player var1, long var2) {
      Timeline var8 = var1.getCurrentTimeline();
      int var4;
      if (this.multiWindowTimeBar && !var8.isEmpty()) {
         int var5 = var8.getWindowCount();
         var4 = 0;

         while (true) {
            long var6 = var8.getWindow(var4, this.window).getDurationMs();
            if (var2 < var6) {
               break;
            }

            if (var4 == var5 - 1) {
               var2 = var6;
               break;
            }

            var2 -= var6;
            var4++;
         }
      } else {
         var4 = var1.getCurrentMediaItemIndex();
      }

      this.seekTo(var1, var4, var2);
      this.updateProgress();
   }

   private boolean shouldShowPauseButton() {
      Player var2 = this.player;
      boolean var1 = true;
      if (var2 == null || var2.getPlaybackState() == 4 || this.player.getPlaybackState() == 1 || !this.player.getPlayWhenReady()) {
         var1 = false;
      }

      return var1;
   }

   private void updateAll() {
      this.updatePlayPauseButton();
      this.updateNavigation();
      this.updateRepeatModeButton();
      this.updateShuffleButton();
      this.updateTimeline();
   }

   private void updateButton(boolean var1, boolean var2, View var3) {
      if (var3 != null) {
         var3.setEnabled(var2);
         float var4;
         if (var2) {
            var4 = this.buttonAlphaEnabled;
         } else {
            var4 = this.buttonAlphaDisabled;
         }

         var3.setAlpha(var4);
         byte var5;
         if (var1) {
            var5 = 0;
         } else {
            var5 = 8;
         }

         var3.setVisibility(var5);
      }
   }

   private void updateNavigation() {
      if (this.isVisible() && this.isAttachedToWindow) {
         Player var6 = this.player;
         boolean var5 = false;
         boolean var1;
         boolean var2;
         boolean var3;
         boolean var4;
         if (var6 != null) {
            var3 = var6.isCommandAvailable(5);
            var5 = var6.isCommandAvailable(7);
            var1 = var6.isCommandAvailable(11);
            var2 = var6.isCommandAvailable(12);
            var4 = var6.isCommandAvailable(9);
         } else {
            var4 = false;
            var3 = false;
            var1 = false;
            var2 = false;
         }

         this.updateButton(this.showPreviousButton, var5, this.previousButton);
         this.updateButton(this.showRewindButton, var1, this.rewindButton);
         this.updateButton(this.showFastForwardButton, var2, this.fastForwardButton);
         this.updateButton(this.showNextButton, var4, this.nextButton);
         TimeBar var7 = this.timeBar;
         if (var7 != null) {
            var7.setEnabled(var3);
         }
      }
   }

   private void updatePlayPauseButton() {
      if (this.isVisible() && this.isAttachedToWindow) {
         boolean var7 = this.shouldShowPauseButton();
         View var8 = this.playButton;
         byte var5 = 8;
         boolean var6 = true;
         boolean var2;
         boolean var11;
         if (var8 == null) {
            var2 = false;
            var11 = 0;
         } else {
            if (var7 && var8.isFocused()) {
               var11 = (boolean)1;
            } else {
               var11 = (boolean)0;
            }

            var2 = var11 | false;
            if (Util.SDK_INT < 21) {
               var11 = var2;
            } else if (var7 && PlayerControlView.Api21.isAccessibilityFocused(this.playButton)) {
               var11 = (boolean)1;
            } else {
               var11 = (boolean)0;
            }

            boolean var3 = var11 | false;
            var8 = this.playButton;
            if (var7) {
               var11 = 8;
            } else {
               var11 = 0;
            }

            var8.setVisibility(var11);
            var11 = var3;
         }

         var8 = this.pauseButton;
         boolean var14 = var2;
         boolean var4 = (boolean)var11;
         if (var8 != null) {
            if (!var7 && var8.isFocused()) {
               var14 = true;
            } else {
               var14 = false;
            }

            var14 = var2 | var14;
            if (Util.SDK_INT < 21) {
               var2 = var14;
            } else if (!var7 && PlayerControlView.Api21.isAccessibilityFocused(this.pauseButton)) {
               var2 = var6;
            } else {
               var2 = false;
            }

            var4 = (boolean)(var11 | var2);
            var8 = this.pauseButton;
            var11 = var5;
            if (var7) {
               var11 = 0;
            }

            var8.setVisibility(var11);
         }

         if (var14) {
            this.requestPlayPauseFocus();
         }

         if (var4) {
            this.requestPlayPauseAccessibilityFocus();
         }
      }
   }

   private void updateProgress() {
      if (this.isVisible() && this.isAttachedToWindow) {
         Player var10 = this.player;
         long var4 = 0L;
         long var6;
         if (var10 != null) {
            var4 = this.currentWindowOffset + var10.getContentPosition();
            var6 = this.currentWindowOffset + var10.getContentBufferedPosition();
         } else {
            var6 = 0L;
         }

         long var8 = this.currentPosition;
         boolean var3 = false;
         boolean var2;
         if (var4 != var8) {
            var2 = 1;
         } else {
            var2 = 0;
         }

         if (var6 != this.currentBufferedPosition) {
            var3 = true;
         }

         this.currentPosition = var4;
         this.currentBufferedPosition = var6;
         TextView var11 = this.positionView;
         if (var11 != null && !this.scrubbing && var2) {
            var11.setText(Util.getStringForTime(this.formatBuilder, this.formatter, var4));
         }

         TimeBar var18 = this.timeBar;
         if (var18 != null) {
            var18.setPosition(var4);
            this.timeBar.setBufferedPosition(var6);
         }

         PlayerControlView.ProgressUpdateListener var19 = this.progressUpdateListener;
         if (var19 != null && (var2 || var3)) {
            var19.onProgressUpdate(var4, var6);
         }

         this.removeCallbacks(this.updateProgressAction);
         if (var10 == null) {
            var2 = 1;
         } else {
            var2 = var10.getPlaybackState();
         }

         var8 = 1000L;
         if (var10 != null && var10.isPlaying()) {
            TimeBar var20 = this.timeBar;
            if (var20 != null) {
               var6 = var20.getPreferredUpdateDelay();
            } else {
               var6 = 1000L;
            }

            var6 = Math.min(var6, 1000L - var4 % 1000L);
            float var1 = var10.getPlaybackParameters().speed;
            var4 = var8;
            if (var1 > 0.0F) {
               var4 = (long)((float)var6 / var1);
            }

            var4 = Util.constrainValue(var4, (long)this.timeBarMinUpdateIntervalMs, 1000L);
            this.postDelayed(this.updateProgressAction, var4);
         } else if (var2 != 4 && var2 != 1) {
            this.postDelayed(this.updateProgressAction, 1000L);
         }
      }
   }

   private void updateRepeatModeButton() {
      if (this.isVisible() && this.isAttachedToWindow) {
         ImageView var3 = this.repeatToggleButton;
         if (var3 != null) {
            if (this.repeatToggleModes == 0) {
               this.updateButton(false, false, var3);
               return;
            }

            Player var2 = this.player;
            if (var2 == null) {
               this.updateButton(true, false, var3);
               this.repeatToggleButton.setImageDrawable(this.repeatOffButtonDrawable);
               this.repeatToggleButton.setContentDescription(this.repeatOffButtonContentDescription);
               return;
            }

            this.updateButton(true, true, var3);
            int var1 = var2.getRepeatMode();
            if (var1 != 0) {
               if (var1 != 1) {
                  if (var1 == 2) {
                     this.repeatToggleButton.setImageDrawable(this.repeatAllButtonDrawable);
                     this.repeatToggleButton.setContentDescription(this.repeatAllButtonContentDescription);
                  }
               } else {
                  this.repeatToggleButton.setImageDrawable(this.repeatOneButtonDrawable);
                  this.repeatToggleButton.setContentDescription(this.repeatOneButtonContentDescription);
               }
            } else {
               this.repeatToggleButton.setImageDrawable(this.repeatOffButtonDrawable);
               this.repeatToggleButton.setContentDescription(this.repeatOffButtonContentDescription);
            }

            this.repeatToggleButton.setVisibility(0);
         }
      }
   }

   private void updateShuffleButton() {
      if (this.isVisible() && this.isAttachedToWindow) {
         ImageView var1 = this.shuffleButton;
         if (var1 != null) {
            Player var2 = this.player;
            if (!this.showShuffleButton) {
               this.updateButton(false, false, var1);
            } else if (var2 == null) {
               this.updateButton(true, false, var1);
               this.shuffleButton.setImageDrawable(this.shuffleOffButtonDrawable);
               this.shuffleButton.setContentDescription(this.shuffleOffContentDescription);
            } else {
               this.updateButton(true, true, var1);
               ImageView var3 = this.shuffleButton;
               Drawable var4;
               if (var2.getShuffleModeEnabled()) {
                  var4 = this.shuffleOnButtonDrawable;
               } else {
                  var4 = this.shuffleOffButtonDrawable;
               }

               var3.setImageDrawable(var4);
               var3 = this.shuffleButton;
               String var5;
               if (var2.getShuffleModeEnabled()) {
                  var5 = this.shuffleOnContentDescription;
               } else {
                  var5 = this.shuffleOffContentDescription;
               }

               var3.setContentDescription(var5);
            }
         }
      }
   }

   private void updateTimeline() {
      Player var17 = this.player;
      if (var17 != null) {
         boolean var15;
         if (this.showMultiWindowTimeBar && canShowMultiWindowTimeBar(var17.getCurrentTimeline(), this.window)) {
            var15 = true;
         } else {
            var15 = false;
         }

         this.multiWindowTimeBar = var15;
         this.currentWindowOffset = 0L;
         Timeline var16 = var17.getCurrentTimeline();
         int var1;
         long var9;
         if (!var16.isEmpty()) {
            int var3 = var17.getCurrentMediaItemIndex();
            var15 = this.multiWindowTimeBar;
            int var2;
            if (var15) {
               var2 = 0;
            } else {
               var2 = var3;
            }

            int var4;
            if (var15) {
               var4 = var16.getWindowCount() - 1;
            } else {
               var4 = var3;
            }

            var9 = 0L;

            for (var1 = 0; var2 <= var4; var2++) {
               if (var2 == var3) {
                  this.currentWindowOffset = Util.usToMs(var9);
               }

               var16.getWindow(var2, this.window);
               if (this.window.durationUs == -9223372036854775807L) {
                  Assertions.checkState(this.multiWindowTimeBar ^ true);
                  break;
               }

               for (int var5 = this.window.firstPeriodIndex; var5 <= this.window.lastPeriodIndex; var5++) {
                  var16.getPeriod(var5, this.period);
                  int var6 = this.period.getRemovedAdGroupCount();
                  int var8 = this.period.getAdGroupCount();

                  while (var6 < var8) {
                     int var7;
                     label83: {
                        long var13 = this.period.getAdGroupTimeUs(var6);
                        long var11 = var13;
                        if (var13 == Long.MIN_VALUE) {
                           if (this.period.durationUs == -9223372036854775807L) {
                              var7 = var1;
                              break label83;
                           }

                           var11 = this.period.durationUs;
                        }

                        var11 += this.period.getPositionInWindowUs();
                        var7 = var1;
                        if (var11 >= 0L) {
                           long[] var27 = this.adGroupTimesMs;
                           if (var1 == var27.length) {
                              if (var27.length == 0) {
                                 var7 = 1;
                              } else {
                                 var7 = var27.length * 2;
                              }

                              this.adGroupTimesMs = Arrays.copyOf(var27, var7);
                              this.playedAdGroups = Arrays.copyOf(this.playedAdGroups, var7);
                           }

                           this.adGroupTimesMs[var1] = Util.usToMs(var9 + var11);
                           this.playedAdGroups[var1] = this.period.hasPlayedAdGroup(var6);
                           var7 = var1 + 1;
                        }
                     }

                     var6++;
                     var1 = var7;
                  }
               }

               var9 += this.window.durationUs;
            }
         } else {
            var9 = 0L;
            var1 = 0;
         }

         var9 = Util.usToMs(var9);
         TextView var24 = this.durationView;
         if (var24 != null) {
            var24.setText(Util.getStringForTime(this.formatBuilder, this.formatter, var9));
         }

         TimeBar var25 = this.timeBar;
         if (var25 != null) {
            var25.setDuration(var9);
            int var19 = this.extraAdGroupTimesMs.length;
            int var18 = var1 + var19;
            long[] var26 = this.adGroupTimesMs;
            if (var18 > var26.length) {
               this.adGroupTimesMs = Arrays.copyOf(var26, var18);
               this.playedAdGroups = Arrays.copyOf(this.playedAdGroups, var18);
            }

            System.arraycopy(this.extraAdGroupTimesMs, 0, this.adGroupTimesMs, var1, var19);
            System.arraycopy(this.extraPlayedAdGroups, 0, this.playedAdGroups, var1, var19);
            this.timeBar.setAdGroupTimesMs(this.adGroupTimesMs, this.playedAdGroups, var18);
         }

         this.updateProgress();
      }
   }

   public void addVisibilityListener(PlayerControlView.VisibilityListener var1) {
      Assertions.checkNotNull(var1);
      this.visibilityListeners.add(var1);
   }

   public boolean dispatchKeyEvent(KeyEvent var1) {
      boolean var2;
      if (!this.dispatchMediaKeyEvent(var1) && !super.dispatchKeyEvent(var1)) {
         var2 = false;
      } else {
         var2 = true;
      }

      return var2;
   }

   public boolean dispatchMediaKeyEvent(KeyEvent var1) {
      int var2 = var1.getKeyCode();
      Player var3 = this.player;
      if (var3 != null && isHandledMediaKey(var2)) {
         if (var1.getAction() == 0) {
            if (var2 == 90) {
               if (var3.getPlaybackState() != 4) {
                  var3.seekForward();
               }
            } else if (var2 == 89) {
               var3.seekBack();
            } else if (var1.getRepeatCount() == 0) {
               if (var2 == 79 || var2 == 85) {
                  this.dispatchPlayPause(var3);
               } else if (var2 != 87) {
                  if (var2 != 88) {
                     if (var2 != 126) {
                        if (var2 == 127) {
                           this.dispatchPause(var3);
                        }
                     } else {
                        this.dispatchPlay(var3);
                     }
                  } else {
                     var3.seekToPrevious();
                  }
               } else {
                  var3.seekToNext();
               }
            }
         }

         return true;
      } else {
         return false;
      }
   }

   public final boolean dispatchTouchEvent(MotionEvent var1) {
      if (var1.getAction() == 0) {
         this.removeCallbacks(this.hideAction);
      } else if (var1.getAction() == 1) {
         this.hideAfterTimeout();
      }

      return super.dispatchTouchEvent(var1);
   }

   public Player getPlayer() {
      return this.player;
   }

   public int getRepeatToggleModes() {
      return this.repeatToggleModes;
   }

   public boolean getShowShuffleButton() {
      return this.showShuffleButton;
   }

   public int getShowTimeoutMs() {
      return this.showTimeoutMs;
   }

   public boolean getShowVrButton() {
      View var2 = this.vrButton;
      boolean var1;
      if (var2 != null && var2.getVisibility() == 0) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public void hide() {
      if (this.isVisible()) {
         this.setVisibility(8);
         Iterator var1 = this.visibilityListeners.iterator();

         while (var1.hasNext()) {
            ((PlayerControlView.VisibilityListener)var1.next()).onVisibilityChange(this.getVisibility());
         }

         this.removeCallbacks(this.updateProgressAction);
         this.removeCallbacks(this.hideAction);
         this.hideAtMs = -9223372036854775807L;
      }
   }

   public boolean isVisible() {
      boolean var1;
      if (this.getVisibility() == 0) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public void onAttachedToWindow() {
      super.onAttachedToWindow();
      this.isAttachedToWindow = true;
      long var1 = this.hideAtMs;
      if (var1 != -9223372036854775807L) {
         var1 -= SystemClock.uptimeMillis();
         if (var1 <= 0L) {
            this.hide();
         } else {
            this.postDelayed(this.hideAction, var1);
         }
      } else if (this.isVisible()) {
         this.hideAfterTimeout();
      }

      this.updateAll();
   }

   public void onDetachedFromWindow() {
      super.onDetachedFromWindow();
      this.isAttachedToWindow = false;
      this.removeCallbacks(this.updateProgressAction);
      this.removeCallbacks(this.hideAction);
   }

   public void removeVisibilityListener(PlayerControlView.VisibilityListener var1) {
      this.visibilityListeners.remove(var1);
   }

   public void setExtraAdGroupMarkers(long[] var1, boolean[] var2) {
      boolean var3 = false;
      if (var1 == null) {
         this.extraAdGroupTimesMs = new long[0];
         this.extraPlayedAdGroups = new boolean[0];
      } else {
         var2 = Assertions.checkNotNull(var2);
         if (var1.length == var2.length) {
            var3 = true;
         }

         Assertions.checkArgument(var3);
         this.extraAdGroupTimesMs = var1;
         this.extraPlayedAdGroups = var2;
      }

      this.updateTimeline();
   }

   public void setPlayer(Player var1) {
      Looper var4 = Looper.myLooper();
      Looper var5 = Looper.getMainLooper();
      boolean var3 = true;
      boolean var2;
      if (var4 == var5) {
         var2 = true;
      } else {
         var2 = false;
      }

      Assertions.checkState(var2);
      var2 = var3;
      if (var1 != null) {
         if (var1.getApplicationLooper() == Looper.getMainLooper()) {
            var2 = var3;
         } else {
            var2 = false;
         }
      }

      Assertions.checkArgument(var2);
      Player var7 = this.player;
      if (var7 != var1) {
         if (var7 != null) {
            var7.removeListener(this.componentListener);
         }

         this.player = var1;
         if (var1 != null) {
            var1.addListener(this.componentListener);
         }

         this.updateAll();
      }
   }

   public void setProgressUpdateListener(PlayerControlView.ProgressUpdateListener var1) {
      this.progressUpdateListener = var1;
   }

   public void setRepeatToggleModes(int var1) {
      this.repeatToggleModes = var1;
      Player var3 = this.player;
      if (var3 != null) {
         int var2 = var3.getRepeatMode();
         if (var1 == 0 && var2 != 0) {
            this.player.setRepeatMode(0);
         } else if (var1 == 1 && var2 == 2) {
            this.player.setRepeatMode(1);
         } else if (var1 == 2 && var2 == 1) {
            this.player.setRepeatMode(2);
         }
      }

      this.updateRepeatModeButton();
   }

   public void setShowFastForwardButton(boolean var1) {
      this.showFastForwardButton = var1;
      this.updateNavigation();
   }

   public void setShowMultiWindowTimeBar(boolean var1) {
      this.showMultiWindowTimeBar = var1;
      this.updateTimeline();
   }

   public void setShowNextButton(boolean var1) {
      this.showNextButton = var1;
      this.updateNavigation();
   }

   public void setShowPreviousButton(boolean var1) {
      this.showPreviousButton = var1;
      this.updateNavigation();
   }

   public void setShowRewindButton(boolean var1) {
      this.showRewindButton = var1;
      this.updateNavigation();
   }

   public void setShowShuffleButton(boolean var1) {
      this.showShuffleButton = var1;
      this.updateShuffleButton();
   }

   public void setShowTimeoutMs(int var1) {
      this.showTimeoutMs = var1;
      if (this.isVisible()) {
         this.hideAfterTimeout();
      }
   }

   public void setShowVrButton(boolean var1) {
      View var3 = this.vrButton;
      if (var3 != null) {
         byte var2;
         if (var1) {
            var2 = 0;
         } else {
            var2 = 8;
         }

         var3.setVisibility(var2);
      }
   }

   public void setTimeBarMinUpdateInterval(int var1) {
      this.timeBarMinUpdateIntervalMs = Util.constrainValue(var1, 16, 1000);
   }

   public void setVrButtonListener(OnClickListener var1) {
      View var4 = this.vrButton;
      if (var4 != null) {
         var4.setOnClickListener(var1);
         boolean var3 = this.getShowVrButton();
         boolean var2;
         if (var1 != null) {
            var2 = true;
         } else {
            var2 = false;
         }

         this.updateButton(var3, var2, this.vrButton);
      }
   }

   public void show() {
      if (!this.isVisible()) {
         this.setVisibility(0);
         Iterator var1 = this.visibilityListeners.iterator();

         while (var1.hasNext()) {
            ((PlayerControlView.VisibilityListener)var1.next()).onVisibilityChange(this.getVisibility());
         }

         this.updateAll();
         this.requestPlayPauseFocus();
         this.requestPlayPauseAccessibilityFocus();
      }

      this.hideAfterTimeout();
   }

   private static final class Api21 {
      public static boolean isAccessibilityFocused(View var0) {
         return var0.isAccessibilityFocused();
      }
   }

   private final class ComponentListener implements Listener, TimeBar.OnScrubListener, OnClickListener {
      final PlayerControlView this$0;

      private ComponentListener(PlayerControlView var1) {
         this.this$0 = var1;
      }

      public void onClick(View var1) {
         Player var2 = this.this$0.player;
         if (var2 != null) {
            if (this.this$0.nextButton == var1) {
               var2.seekToNext();
            } else if (this.this$0.previousButton == var1) {
               var2.seekToPrevious();
            } else if (this.this$0.fastForwardButton == var1) {
               if (var2.getPlaybackState() != 4) {
                  var2.seekForward();
               }
            } else if (this.this$0.rewindButton == var1) {
               var2.seekBack();
            } else if (this.this$0.playButton == var1) {
               this.this$0.dispatchPlay(var2);
            } else if (this.this$0.pauseButton == var1) {
               this.this$0.dispatchPause(var2);
            } else if (this.this$0.repeatToggleButton == var1) {
               var2.setRepeatMode(RepeatModeUtil.getNextRepeatMode(var2.getRepeatMode(), this.this$0.repeatToggleModes));
            } else if (this.this$0.shuffleButton == var1) {
               var2.setShuffleModeEnabled(var2.getShuffleModeEnabled() ^ true);
            }
         }
      }

      public void onEvents(Player var1, Events var2) {
         if (var2.containsAny(new int[]{4, 5})) {
            this.this$0.updatePlayPauseButton();
         }

         if (var2.containsAny(new int[]{4, 5, 7})) {
            this.this$0.updateProgress();
         }

         if (var2.contains(8)) {
            this.this$0.updateRepeatModeButton();
         }

         if (var2.contains(9)) {
            this.this$0.updateShuffleButton();
         }

         if (var2.containsAny(new int[]{8, 9, 11, 0, 13})) {
            this.this$0.updateNavigation();
         }

         if (var2.containsAny(new int[]{11, 0})) {
            this.this$0.updateTimeline();
         }
      }

      @Override
      public void onScrubMove(TimeBar var1, long var2) {
         if (this.this$0.positionView != null) {
            this.this$0.positionView.setText(Util.getStringForTime(this.this$0.formatBuilder, this.this$0.formatter, var2));
         }
      }

      @Override
      public void onScrubStart(TimeBar var1, long var2) {
         this.this$0.scrubbing = true;
         if (this.this$0.positionView != null) {
            this.this$0.positionView.setText(Util.getStringForTime(this.this$0.formatBuilder, this.this$0.formatter, var2));
         }
      }

      @Override
      public void onScrubStop(TimeBar var1, long var2, boolean var4) {
         this.this$0.scrubbing = false;
         if (!var4 && this.this$0.player != null) {
            PlayerControlView var5 = this.this$0;
            var5.seekToTimeBarPosition(var5.player, var2);
         }
      }
   }

   public interface ProgressUpdateListener {
      void onProgressUpdate(long var1, long var3);
   }

   public interface VisibilityListener {
      void onVisibilityChange(int var1);
   }
}
