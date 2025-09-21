package com.google.android.exoplayer2.ui;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.View.OnClickListener;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.PopupWindow;
import android.widget.TextView;
import android.widget.PopupWindow.OnDismissListener;
import androidx.core.content.res.ResourcesCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.Adapter;
import androidx.recyclerview.widget.RecyclerView.ViewHolder;
import com.google.android.exoplayer2.ExoPlayerLibraryInfo;
import com.google.android.exoplayer2.ForwardingPlayer;
import com.google.android.exoplayer2.Player;
import com.google.android.exoplayer2.Timeline;
import com.google.android.exoplayer2.TracksInfo;
import com.google.android.exoplayer2.Player.Events;
import com.google.android.exoplayer2.Player.Listener;
import com.google.android.exoplayer2.Timeline.Period;
import com.google.android.exoplayer2.Timeline.Window;
import com.google.android.exoplayer2.TracksInfo.TrackGroupInfo;
import com.google.android.exoplayer2.source.TrackGroup;
import com.google.android.exoplayer2.trackselection.TrackSelectionOverrides;
import com.google.android.exoplayer2.trackselection.TrackSelectionParameters;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.RepeatModeUtil;
import com.google.android.exoplayer2.util.Util;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Formatter;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CopyOnWriteArrayList;

public class StyledPlayerControlView extends FrameLayout {
   public static final int DEFAULT_REPEAT_TOGGLE_MODES = 0;
   public static final int DEFAULT_SHOW_TIMEOUT_MS = 5000;
   public static final int DEFAULT_TIME_BAR_MIN_UPDATE_INTERVAL_MS = 200;
   private static final int MAX_UPDATE_INTERVAL_MS = 1000;
   public static final int MAX_WINDOWS_FOR_MULTI_WINDOW_TIME_BAR = 100;
   private static final float[] PLAYBACK_SPEEDS = new float[]{0.25F, 0.5F, 0.75F, 1.0F, 1.25F, 1.5F, 2.0F};
   private static final int SETTINGS_AUDIO_TRACK_SELECTION_POSITION = 1;
   private static final int SETTINGS_PLAYBACK_SPEED_POSITION = 0;
   private long[] adGroupTimesMs;
   private View audioTrackButton;
   private StyledPlayerControlView.AudioTrackSelectionAdapter audioTrackSelectionAdapter;
   private final float buttonAlphaDisabled;
   private final float buttonAlphaEnabled;
   private final StyledPlayerControlView.ComponentListener componentListener;
   private StyledPlayerControlViewLayoutManager controlViewLayoutManager;
   private long currentWindowOffset;
   private final TextView durationView;
   private long[] extraAdGroupTimesMs;
   private boolean[] extraPlayedAdGroups;
   private final View fastForwardButton;
   private final TextView fastForwardButtonTextView;
   private final StringBuilder formatBuilder;
   private final Formatter formatter;
   private ImageView fullScreenButton;
   private final String fullScreenEnterContentDescription;
   private final Drawable fullScreenEnterDrawable;
   private final String fullScreenExitContentDescription;
   private final Drawable fullScreenExitDrawable;
   private boolean isAttachedToWindow;
   private boolean isFullScreen;
   private ImageView minimalFullScreenButton;
   private boolean multiWindowTimeBar;
   private boolean needToHideBars;
   private final View nextButton;
   private StyledPlayerControlView.OnFullScreenModeChangedListener onFullScreenModeChangedListener;
   private final Period period;
   private final View playPauseButton;
   private StyledPlayerControlView.PlaybackSpeedAdapter playbackSpeedAdapter;
   private View playbackSpeedButton;
   private boolean[] playedAdGroups;
   private Player player;
   private final TextView positionView;
   private final View previousButton;
   private StyledPlayerControlView.ProgressUpdateListener progressUpdateListener;
   private final String repeatAllButtonContentDescription;
   private final Drawable repeatAllButtonDrawable;
   private final String repeatOffButtonContentDescription;
   private final Drawable repeatOffButtonDrawable;
   private final String repeatOneButtonContentDescription;
   private final Drawable repeatOneButtonDrawable;
   private final ImageView repeatToggleButton;
   private int repeatToggleModes;
   private Resources resources;
   private final View rewindButton;
   private final TextView rewindButtonTextView;
   private boolean scrubbing;
   private StyledPlayerControlView.SettingsAdapter settingsAdapter;
   private View settingsButton;
   private RecyclerView settingsView;
   private PopupWindow settingsWindow;
   private int settingsWindowMargin;
   private boolean showMultiWindowTimeBar;
   private int showTimeoutMs;
   private final ImageView shuffleButton;
   private final Drawable shuffleOffButtonDrawable;
   private final String shuffleOffContentDescription;
   private final Drawable shuffleOnButtonDrawable;
   private final String shuffleOnContentDescription;
   private ImageView subtitleButton;
   private final Drawable subtitleOffButtonDrawable;
   private final String subtitleOffContentDescription;
   private final Drawable subtitleOnButtonDrawable;
   private final String subtitleOnContentDescription;
   private StyledPlayerControlView.TextTrackSelectionAdapter textTrackSelectionAdapter;
   private final TimeBar timeBar;
   private int timeBarMinUpdateIntervalMs;
   private TrackNameProvider trackNameProvider;
   private final Runnable updateProgressAction;
   private final CopyOnWriteArrayList<StyledPlayerControlView.VisibilityListener> visibilityListeners;
   private final View vrButton;
   private final Window window;

   static {
      ExoPlayerLibraryInfo.registerModule("goog.exo.ui");
   }

   public StyledPlayerControlView(Context var1) {
      this(var1, null);
   }

   public StyledPlayerControlView(Context var1, AttributeSet var2) {
      this(var1, var2, 0);
   }

   public StyledPlayerControlView(Context var1, AttributeSet var2, int var3) {
      this(var1, var2, var3, var2);
   }

   public StyledPlayerControlView(Context var1, AttributeSet var2, int var3, AttributeSet var4) {
      super(var1, var2, var3);
      int var5 = R.layout.exo_styled_player_control_view;
      this.showTimeoutMs = 5000;
      this.repeatToggleModes = 0;
      this.timeBarMinUpdateIntervalMs = 200;
      boolean var6;
      boolean var7;
      boolean var9;
      boolean var10;
      boolean var11;
      boolean var13;
      boolean var49;
      boolean var50;
      if (var4 != null) {
         TypedArray var30 = var1.getTheme().obtainStyledAttributes(var4, R.styleable.StyledPlayerControlView, var3, 0);

         boolean var14;
         try {
            var3 = var30.getResourceId(R.styleable.StyledPlayerControlView_controller_layout_id, var5);
            this.showTimeoutMs = var30.getInt(R.styleable.StyledPlayerControlView_show_timeout, this.showTimeoutMs);
            this.repeatToggleModes = getRepeatToggleModes(var30, this.repeatToggleModes);
            var9 = var30.getBoolean(R.styleable.StyledPlayerControlView_show_rewind_button, true);
            var49 = var30.getBoolean(R.styleable.StyledPlayerControlView_show_fastforward_button, true);
            var50 = var30.getBoolean(R.styleable.StyledPlayerControlView_show_previous_button, true);
            var14 = var30.getBoolean(R.styleable.StyledPlayerControlView_show_next_button, true);
            var6 = var30.getBoolean(R.styleable.StyledPlayerControlView_show_shuffle_button, false);
            var7 = var30.getBoolean(R.styleable.StyledPlayerControlView_show_subtitle_button, false);
            var10 = var30.getBoolean(R.styleable.StyledPlayerControlView_show_vr_button, false);
            this.setTimeBarMinUpdateInterval(var30.getInt(R.styleable.StyledPlayerControlView_time_bar_min_update_interval, this.timeBarMinUpdateIntervalMs));
            var13 = var30.getBoolean(R.styleable.StyledPlayerControlView_animation_enabled, true);
         } finally {
            var30.recycle();
         }

         var11 = var49;
         var49 = var50;
         var50 = var14;
      } else {
         var13 = true;
         var10 = false;
         var9 = true;
         var11 = true;
         var49 = true;
         var50 = true;
         var6 = false;
         var7 = false;
         var3 = var5;
      }

      LayoutInflater.from(var1).inflate(var3, this);
      this.setDescendantFocusability(262144);
      StyledPlayerControlView.ComponentListener var17 = new StyledPlayerControlView.ComponentListener(this);
      this.componentListener = var17;
      this.visibilityListeners = new CopyOnWriteArrayList<>();
      this.period = new Period();
      this.window = new Window();
      StringBuilder var31 = new StringBuilder();
      this.formatBuilder = var31;
      this.formatter = new Formatter(var31, Locale.getDefault());
      this.adGroupTimesMs = new long[0];
      this.playedAdGroups = new boolean[0];
      this.extraAdGroupTimesMs = new long[0];
      this.extraPlayedAdGroups = new boolean[0];
      this.updateProgressAction = new StyledPlayerControlView$$ExternalSyntheticLambda2(this);
      this.durationView = (TextView)this.findViewById(R.id.exo_duration);
      this.positionView = (TextView)this.findViewById(R.id.exo_position);
      ImageView var32 = (ImageView)this.findViewById(R.id.exo_subtitle);
      this.subtitleButton = var32;
      if (var32 != null) {
         var32.setOnClickListener(var17);
      }

      ImageView var33 = (ImageView)this.findViewById(R.id.exo_fullscreen);
      this.fullScreenButton = var33;
      initializeFullScreenButton(var33, new StyledPlayerControlView$$ExternalSyntheticLambda0(this));
      ImageView var34 = (ImageView)this.findViewById(R.id.exo_minimal_fullscreen);
      this.minimalFullScreenButton = var34;
      initializeFullScreenButton(var34, new StyledPlayerControlView$$ExternalSyntheticLambda0(this));
      View var35 = this.findViewById(R.id.exo_settings);
      this.settingsButton = var35;
      if (var35 != null) {
         var35.setOnClickListener(var17);
      }

      View var36 = this.findViewById(R.id.exo_playback_speed);
      this.playbackSpeedButton = var36;
      if (var36 != null) {
         var36.setOnClickListener(var17);
      }

      View var37 = this.findViewById(R.id.exo_audio_track);
      this.audioTrackButton = var37;
      if (var37 != null) {
         var37.setOnClickListener(var17);
      }

      TimeBar var15 = (TimeBar)this.findViewById(R.id.exo_progress);
      View var38 = this.findViewById(R.id.exo_progress_placeholder);
      if (var15 != null) {
         this.timeBar = var15;
      } else if (var38 != null) {
         DefaultTimeBar var46 = new DefaultTimeBar(var1, null, 0, var4, R.style.ExoStyledControls_TimeBar);
         var46.setId(R.id.exo_progress);
         var46.setLayoutParams(var38.getLayoutParams());
         ViewGroup var51 = (ViewGroup)var38.getParent();
         var3 = var51.indexOfChild(var38);
         var51.removeView(var38);
         var51.addView(var46, var3);
         this.timeBar = var46;
      } else {
         this.timeBar = null;
      }

      TimeBar var39 = this.timeBar;
      if (var39 != null) {
         var39.addListener(var17);
      }

      View var40 = this.findViewById(R.id.exo_play_pause);
      this.playPauseButton = var40;
      if (var40 != null) {
         var40.setOnClickListener(var17);
      }

      View var19 = this.findViewById(R.id.exo_prev);
      this.previousButton = var19;
      if (var19 != null) {
         var19.setOnClickListener(var17);
      }

      View var18 = this.findViewById(R.id.exo_next);
      this.nextButton = var18;
      if (var18 != null) {
         var18.setOnClickListener(var17);
      }

      Typeface var20 = ResourcesCompat.getFont(var1, R.font.roboto_medium_numbers);
      View var52 = this.findViewById(R.id.exo_rew);
      TextView var41;
      if (var52 == null) {
         var41 = (TextView)this.findViewById(R.id.exo_rew_with_amount);
      } else {
         var41 = null;
      }

      this.rewindButtonTextView = var41;
      if (var41 != null) {
         var41.setTypeface(var20);
      }

      Object var47 = var52;
      if (var52 == null) {
         var47 = var41;
      }

      this.rewindButton = (View)var47;
      if (var47 != null) {
         var47.setOnClickListener(var17);
      }

      View var16 = this.findViewById(R.id.exo_ffwd);
      TextView var42;
      if (var16 == null) {
         var42 = (TextView)this.findViewById(R.id.exo_ffwd_with_amount);
      } else {
         var42 = null;
      }

      this.fastForwardButtonTextView = var42;
      if (var42 != null) {
         var42.setTypeface(var20);
      }

      Object var53 = var16;
      if (var16 == null) {
         var53 = var42;
      }

      this.fastForwardButton = (View)var53;
      if (var53 != null) {
         var53.setOnClickListener(var17);
      }

      ImageView var43 = (ImageView)this.findViewById(R.id.exo_repeat_toggle);
      this.repeatToggleButton = var43;
      if (var43 != null) {
         var43.setOnClickListener(var17);
      }

      ImageView var54 = (ImageView)this.findViewById(R.id.exo_shuffle);
      this.shuffleButton = var54;
      if (var54 != null) {
         var54.setOnClickListener(var17);
      }

      Resources var55 = var1.getResources();
      this.resources = var55;
      this.buttonAlphaEnabled = (float)var55.getInteger(R.integer.exo_media_button_opacity_percentage_enabled) / 100.0F;
      this.buttonAlphaDisabled = (float)this.resources.getInteger(R.integer.exo_media_button_opacity_percentage_disabled) / 100.0F;
      View var56 = this.findViewById(R.id.exo_vr);
      this.vrButton = var56;
      if (var56 != null) {
         this.updateButton(false, var56);
      }

      StyledPlayerControlViewLayoutManager var21 = new StyledPlayerControlViewLayoutManager(this);
      this.controlViewLayoutManager = var21;
      var21.setAnimationEnabled(var13);
      String var24 = this.resources.getString(R.string.exo_controls_playback_speed);
      Drawable var22 = this.resources.getDrawable(R.drawable.exo_styled_controls_speed);
      String var57 = this.resources.getString(R.string.exo_track_selection_title_audio);
      Drawable var23 = this.resources.getDrawable(R.drawable.exo_styled_controls_audiotrack);
      this.settingsAdapter = new StyledPlayerControlView.SettingsAdapter(this, new String[]{var24, var57}, new Drawable[]{var22, var23});
      this.settingsWindowMargin = this.resources.getDimensionPixelSize(R.dimen.exo_settings_offset);
      RecyclerView var27 = (RecyclerView)LayoutInflater.from(var1).inflate(R.layout.exo_styled_settings_list, null);
      this.settingsView = var27;
      var27.setAdapter(this.settingsAdapter);
      this.settingsView.setLayoutManager(new LinearLayoutManager(this.getContext()));
      this.settingsWindow = new PopupWindow(this.settingsView, -2, -2, true);
      if (Util.SDK_INT < 23) {
         this.settingsWindow.setBackgroundDrawable(new ColorDrawable(0));
      }

      this.settingsWindow.setOnDismissListener(var17);
      this.needToHideBars = true;
      this.trackNameProvider = new DefaultTrackNameProvider(this.getResources());
      this.subtitleOnButtonDrawable = this.resources.getDrawable(R.drawable.exo_styled_controls_subtitle_on);
      this.subtitleOffButtonDrawable = this.resources.getDrawable(R.drawable.exo_styled_controls_subtitle_off);
      this.subtitleOnContentDescription = this.resources.getString(R.string.exo_controls_cc_enabled_description);
      this.subtitleOffContentDescription = this.resources.getString(R.string.exo_controls_cc_disabled_description);
      this.textTrackSelectionAdapter = new StyledPlayerControlView.TextTrackSelectionAdapter(this);
      this.audioTrackSelectionAdapter = new StyledPlayerControlView.AudioTrackSelectionAdapter(this);
      this.playbackSpeedAdapter = new StyledPlayerControlView.PlaybackSpeedAdapter(
         this, this.resources.getStringArray(R.array.exo_controls_playback_speeds), PLAYBACK_SPEEDS
      );
      this.fullScreenExitDrawable = this.resources.getDrawable(R.drawable.exo_styled_controls_fullscreen_exit);
      this.fullScreenEnterDrawable = this.resources.getDrawable(R.drawable.exo_styled_controls_fullscreen_enter);
      this.repeatOffButtonDrawable = this.resources.getDrawable(R.drawable.exo_styled_controls_repeat_off);
      this.repeatOneButtonDrawable = this.resources.getDrawable(R.drawable.exo_styled_controls_repeat_one);
      this.repeatAllButtonDrawable = this.resources.getDrawable(R.drawable.exo_styled_controls_repeat_all);
      this.shuffleOnButtonDrawable = this.resources.getDrawable(R.drawable.exo_styled_controls_shuffle_on);
      this.shuffleOffButtonDrawable = this.resources.getDrawable(R.drawable.exo_styled_controls_shuffle_off);
      this.fullScreenExitContentDescription = this.resources.getString(R.string.exo_controls_fullscreen_exit_description);
      this.fullScreenEnterContentDescription = this.resources.getString(R.string.exo_controls_fullscreen_enter_description);
      this.repeatOffButtonContentDescription = this.resources.getString(R.string.exo_controls_repeat_off_description);
      this.repeatOneButtonContentDescription = this.resources.getString(R.string.exo_controls_repeat_one_description);
      this.repeatAllButtonContentDescription = this.resources.getString(R.string.exo_controls_repeat_all_description);
      this.shuffleOnContentDescription = this.resources.getString(R.string.exo_controls_shuffle_on_description);
      this.shuffleOffContentDescription = this.resources.getString(R.string.exo_controls_shuffle_off_description);
      ViewGroup var28 = (ViewGroup)this.findViewById(R.id.exo_bottom_bar);
      this.controlViewLayoutManager.setShowButton(var28, true);
      this.controlViewLayoutManager.setShowButton((View)var53, var11);
      this.controlViewLayoutManager.setShowButton((View)var47, var9);
      this.controlViewLayoutManager.setShowButton(var19, var49);
      this.controlViewLayoutManager.setShowButton(var18, var50);
      this.controlViewLayoutManager.setShowButton(var54, var6);
      this.controlViewLayoutManager.setShowButton(this.subtitleButton, var7);
      this.controlViewLayoutManager.setShowButton(var56, var10);
      StyledPlayerControlViewLayoutManager var29 = this.controlViewLayoutManager;
      if (this.repeatToggleModes != 0) {
         var6 = true;
      } else {
         var6 = false;
      }

      var29.setShowButton(var43, var6);
      this.addOnLayoutChangeListener(new StyledPlayerControlView$$ExternalSyntheticLambda1(this));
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

   private void displaySettingsWindow(Adapter<?> var1) {
      this.settingsView.setAdapter(var1);
      this.updateSettingsWindowSize();
      this.needToHideBars = false;
      this.settingsWindow.dismiss();
      this.needToHideBars = true;
      int var3 = this.getWidth();
      int var2 = this.settingsWindow.getWidth();
      int var6 = this.settingsWindowMargin;
      int var5 = -this.settingsWindow.getHeight();
      int var4 = this.settingsWindowMargin;
      this.settingsWindow.showAsDropDown(this, var3 - var2 - var6, var5 - var4);
   }

   private ImmutableList<StyledPlayerControlView.TrackInformation> gatherSupportedTrackInfosOfType(TracksInfo var1, int var2) {
      ImmutableList.Builder var8 = new ImmutableList.Builder();
      ImmutableList var7 = var1.getTrackGroupInfos();

      for (int var3 = 0; var3 < var7.size(); var3++) {
         TrackGroupInfo var6 = (TrackGroupInfo)var7.get(var3);
         if (var6.getTrackType() == var2) {
            TrackGroup var5 = var6.getTrackGroup();

            for (int var4 = 0; var4 < var5.length; var4++) {
               if (var6.isTrackSupported(var4)) {
                  var8.add(new StyledPlayerControlView.TrackInformation(var1, var3, var4, this.trackNameProvider.getTrackName(var5.getFormat(var4))));
               }
            }
         }
      }

      return var8.build();
   }

   private static int getRepeatToggleModes(TypedArray var0, int var1) {
      return var0.getInt(R.styleable.StyledPlayerControlView_repeat_toggle_modes, var1);
   }

   private void initTrackSelectionAdapter() {
      this.textTrackSelectionAdapter.clear();
      this.audioTrackSelectionAdapter.clear();
      Player var1 = this.player;
      if (var1 != null && var1.isCommandAvailable(30) && this.player.isCommandAvailable(29)) {
         TracksInfo var2 = this.player.getCurrentTracksInfo();
         this.audioTrackSelectionAdapter.init(this.gatherSupportedTrackInfosOfType(var2, 1));
         if (this.controlViewLayoutManager.getShowButton(this.subtitleButton)) {
            this.textTrackSelectionAdapter.init(this.gatherSupportedTrackInfosOfType(var2, 3));
         } else {
            this.textTrackSelectionAdapter.init(ImmutableList.of());
         }
      }
   }

   private static void initializeFullScreenButton(View var0, OnClickListener var1) {
      if (var0 != null) {
         var0.setVisibility(8);
         var0.setOnClickListener(var1);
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

   private void onFullScreenButtonClicked(View var1) {
      if (this.onFullScreenModeChangedListener != null) {
         boolean var2 = this.isFullScreen ^ true;
         this.isFullScreen = var2;
         this.updateFullScreenButtonForState(this.fullScreenButton, var2);
         this.updateFullScreenButtonForState(this.minimalFullScreenButton, this.isFullScreen);
         StyledPlayerControlView.OnFullScreenModeChangedListener var3 = this.onFullScreenModeChangedListener;
         if (var3 != null) {
            var3.onFullScreenModeChanged(this.isFullScreen);
         }
      }
   }

   private void onLayoutChange(View var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8, int var9) {
      if ((var4 - var2 != var8 - var6 || var5 - var3 != var9 - var7) && this.settingsWindow.isShowing()) {
         this.updateSettingsWindowSize();
         var2 = this.getWidth();
         var6 = this.settingsWindow.getWidth();
         var4 = this.settingsWindowMargin;
         var5 = -this.settingsWindow.getHeight();
         var3 = this.settingsWindowMargin;
         this.settingsWindow.update(var1, var2 - var6 - var4, var5 - var3, -1, -1);
      }
   }

   private void onSettingViewClicked(int var1) {
      if (var1 == 0) {
         this.displaySettingsWindow(this.playbackSpeedAdapter);
      } else if (var1 == 1) {
         this.displaySettingsWindow(this.audioTrackSelectionAdapter);
      } else {
         this.settingsWindow.dismiss();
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

   private void setPlaybackSpeed(float var1) {
      Player var2 = this.player;
      if (var2 != null) {
         var2.setPlaybackParameters(var2.getPlaybackParameters().withSpeed(var1));
      }
   }

   private boolean shouldShowPauseButton() {
      Player var2 = this.player;
      boolean var1 = true;
      if (var2 == null || var2.getPlaybackState() == 4 || this.player.getPlaybackState() == 1 || !this.player.getPlayWhenReady()) {
         var1 = false;
      }

      return var1;
   }

   private void updateButton(boolean var1, View var2) {
      if (var2 != null) {
         var2.setEnabled(var1);
         float var3;
         if (var1) {
            var3 = this.buttonAlphaEnabled;
         } else {
            var3 = this.buttonAlphaDisabled;
         }

         var2.setAlpha(var3);
      }
   }

   private void updateFastForwardButton() {
      Player var4 = this.player;
      long var2;
      if (var4 != null) {
         var2 = var4.getSeekForwardIncrement();
      } else {
         var2 = 15000L;
      }

      int var1 = (int)(var2 / 1000L);
      TextView var5 = this.fastForwardButtonTextView;
      if (var5 != null) {
         var5.setText(String.valueOf(var1));
      }

      View var6 = this.fastForwardButton;
      if (var6 != null) {
         var6.setContentDescription(this.resources.getQuantityString(R.plurals.exo_controls_fastforward_by_amount_description, var1, new Object[]{var1}));
      }
   }

   private void updateFullScreenButtonForState(ImageView var1, boolean var2) {
      if (var1 != null) {
         if (var2) {
            var1.setImageDrawable(this.fullScreenExitDrawable);
            var1.setContentDescription(this.fullScreenExitContentDescription);
         } else {
            var1.setImageDrawable(this.fullScreenEnterDrawable);
            var1.setContentDescription(this.fullScreenEnterContentDescription);
         }
      }
   }

   private static void updateFullScreenButtonVisibility(View var0, boolean var1) {
      if (var0 != null) {
         if (var1) {
            var0.setVisibility(0);
         } else {
            var0.setVisibility(8);
         }
      }
   }

   private void updateNavigation() {
      if (this.isVisible() && this.isAttachedToWindow) {
         Player var7 = this.player;
         boolean var2 = false;
         boolean var3;
         boolean var4;
         boolean var5;
         boolean var8;
         if (var7 != null) {
            var8 = var7.isCommandAvailable(5);
            var3 = var7.isCommandAvailable(7);
            var2 = var7.isCommandAvailable(11);
            boolean var6 = var7.isCommandAvailable(12);
            var5 = var7.isCommandAvailable(9);
            var4 = var8;
            var8 = var6;
         } else {
            var5 = false;
            var3 = false;
            var4 = false;
            var8 = false;
         }

         if (var2) {
            this.updateRewindButton();
         }

         if (var8) {
            this.updateFastForwardButton();
         }

         this.updateButton(var3, this.previousButton);
         this.updateButton(var2, this.rewindButton);
         this.updateButton(var8, this.fastForwardButton);
         this.updateButton(var5, this.nextButton);
         TimeBar var9 = this.timeBar;
         if (var9 != null) {
            var9.setEnabled(var4);
         }
      }
   }

   private void updatePlayPauseButton() {
      if (this.isVisible() && this.isAttachedToWindow && this.playPauseButton != null) {
         if (this.shouldShowPauseButton()) {
            ((ImageView)this.playPauseButton).setImageDrawable(this.resources.getDrawable(R.drawable.exo_styled_controls_pause));
            this.playPauseButton.setContentDescription(this.resources.getString(R.string.exo_controls_pause_description));
         } else {
            ((ImageView)this.playPauseButton).setImageDrawable(this.resources.getDrawable(R.drawable.exo_styled_controls_play));
            this.playPauseButton.setContentDescription(this.resources.getString(R.string.exo_controls_play_description));
         }
      }
   }

   private void updatePlaybackSpeedList() {
      Player var1 = this.player;
      if (var1 != null) {
         this.playbackSpeedAdapter.updateSelectedIndex(var1.getPlaybackParameters().speed);
         this.settingsAdapter.setSubTextAtPosition(0, this.playbackSpeedAdapter.getSelectedText());
      }
   }

   private void updateProgress() {
      if (this.isVisible() && this.isAttachedToWindow) {
         Player var9 = this.player;
         long var3 = 0L;
         long var5;
         if (var9 != null) {
            var3 = this.currentWindowOffset + var9.getContentPosition();
            var5 = this.currentWindowOffset + var9.getContentBufferedPosition();
         } else {
            var5 = 0L;
         }

         TextView var10 = this.positionView;
         if (var10 != null && !this.scrubbing) {
            var10.setText(Util.getStringForTime(this.formatBuilder, this.formatter, var3));
         }

         TimeBar var15 = this.timeBar;
         if (var15 != null) {
            var15.setPosition(var3);
            this.timeBar.setBufferedPosition(var5);
         }

         StyledPlayerControlView.ProgressUpdateListener var16 = this.progressUpdateListener;
         if (var16 != null) {
            var16.onProgressUpdate(var3, var5);
         }

         this.removeCallbacks(this.updateProgressAction);
         int var2;
         if (var9 == null) {
            var2 = 1;
         } else {
            var2 = var9.getPlaybackState();
         }

         long var7 = 1000L;
         if (var9 != null && var9.isPlaying()) {
            TimeBar var17 = this.timeBar;
            if (var17 != null) {
               var5 = var17.getPreferredUpdateDelay();
            } else {
               var5 = 1000L;
            }

            var5 = Math.min(var5, 1000L - var3 % 1000L);
            float var1 = var9.getPlaybackParameters().speed;
            var3 = var7;
            if (var1 > 0.0F) {
               var3 = (long)((float)var5 / var1);
            }

            var3 = Util.constrainValue(var3, (long)this.timeBarMinUpdateIntervalMs, 1000L);
            this.postDelayed(this.updateProgressAction, var3);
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
               this.updateButton(false, var3);
               return;
            }

            Player var2 = this.player;
            if (var2 == null) {
               this.updateButton(false, var3);
               this.repeatToggleButton.setImageDrawable(this.repeatOffButtonDrawable);
               this.repeatToggleButton.setContentDescription(this.repeatOffButtonContentDescription);
               return;
            }

            this.updateButton(true, var3);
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
         }
      }
   }

   private void updateRewindButton() {
      Player var4 = this.player;
      long var2;
      if (var4 != null) {
         var2 = var4.getSeekBackIncrement();
      } else {
         var2 = 5000L;
      }

      int var1 = (int)(var2 / 1000L);
      TextView var5 = this.rewindButtonTextView;
      if (var5 != null) {
         var5.setText(String.valueOf(var1));
      }

      View var6 = this.rewindButton;
      if (var6 != null) {
         var6.setContentDescription(this.resources.getQuantityString(R.plurals.exo_controls_rewind_by_amount_description, var1, new Object[]{var1}));
      }
   }

   private void updateSettingsWindowSize() {
      this.settingsView.measure(0, 0);
      int var1 = this.getWidth();
      int var2 = this.settingsWindowMargin;
      var1 = Math.min(this.settingsView.getMeasuredWidth(), var1 - var2 * 2);
      this.settingsWindow.setWidth(var1);
      var1 = Math.min(this.getHeight() - this.settingsWindowMargin * 2, this.settingsView.getMeasuredHeight());
      this.settingsWindow.setHeight(var1);
   }

   private void updateShuffleButton() {
      if (this.isVisible() && this.isAttachedToWindow) {
         ImageView var1 = this.shuffleButton;
         if (var1 != null) {
            Player var2 = this.player;
            if (!this.controlViewLayoutManager.getShowButton(var1)) {
               this.updateButton(false, this.shuffleButton);
            } else if (var2 == null) {
               this.updateButton(false, this.shuffleButton);
               this.shuffleButton.setImageDrawable(this.shuffleOffButtonDrawable);
               this.shuffleButton.setContentDescription(this.shuffleOffContentDescription);
            } else {
               this.updateButton(true, this.shuffleButton);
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
         boolean var9;
         if (this.showMultiWindowTimeBar && canShowMultiWindowTimeBar(var17.getCurrentTimeline(), this.window)) {
            var9 = true;
         } else {
            var9 = false;
         }

         this.multiWindowTimeBar = var9;
         this.currentWindowOffset = 0L;
         Timeline var16 = var17.getCurrentTimeline();
         int var1;
         long var10;
         if (!var16.isEmpty()) {
            int var3 = var17.getCurrentMediaItemIndex();
            var9 = this.multiWindowTimeBar;
            int var2;
            if (var9) {
               var2 = 0;
            } else {
               var2 = var3;
            }

            int var4;
            if (var9) {
               var4 = var16.getWindowCount() - 1;
            } else {
               var4 = var3;
            }

            var10 = 0L;

            for (var1 = 0; var2 <= var4; var2++) {
               if (var2 == var3) {
                  this.currentWindowOffset = Util.usToMs(var10);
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
                        long var14 = this.period.getAdGroupTimeUs(var6);
                        long var12 = var14;
                        if (var14 == Long.MIN_VALUE) {
                           if (this.period.durationUs == -9223372036854775807L) {
                              var7 = var1;
                              break label83;
                           }

                           var12 = this.period.durationUs;
                        }

                        var12 += this.period.getPositionInWindowUs();
                        var7 = var1;
                        if (var12 >= 0L) {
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

                           this.adGroupTimesMs[var1] = Util.usToMs(var10 + var12);
                           this.playedAdGroups[var1] = this.period.hasPlayedAdGroup(var6);
                           var7 = var1 + 1;
                        }
                     }

                     var6++;
                     var1 = var7;
                  }
               }

               var10 += this.window.durationUs;
            }
         } else {
            var10 = 0L;
            var1 = 0;
         }

         var10 = Util.usToMs(var10);
         TextView var24 = this.durationView;
         if (var24 != null) {
            var24.setText(Util.getStringForTime(this.formatBuilder, this.formatter, var10));
         }

         TimeBar var25 = this.timeBar;
         if (var25 != null) {
            var25.setDuration(var10);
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

   private void updateTrackLists() {
      this.initTrackSelectionAdapter();
      boolean var1;
      if (this.textTrackSelectionAdapter.getItemCount() > 0) {
         var1 = true;
      } else {
         var1 = false;
      }

      this.updateButton(var1, this.subtitleButton);
   }

   public void addVisibilityListener(StyledPlayerControlView.VisibilityListener var1) {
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

   public Player getPlayer() {
      return this.player;
   }

   public int getRepeatToggleModes() {
      return this.repeatToggleModes;
   }

   public boolean getShowShuffleButton() {
      return this.controlViewLayoutManager.getShowButton(this.shuffleButton);
   }

   public boolean getShowSubtitleButton() {
      return this.controlViewLayoutManager.getShowButton(this.subtitleButton);
   }

   public int getShowTimeoutMs() {
      return this.showTimeoutMs;
   }

   public boolean getShowVrButton() {
      return this.controlViewLayoutManager.getShowButton(this.vrButton);
   }

   public void hide() {
      this.controlViewLayoutManager.hide();
   }

   public void hideImmediately() {
      this.controlViewLayoutManager.hideImmediately();
   }

   public boolean isAnimationEnabled() {
      return this.controlViewLayoutManager.isAnimationEnabled();
   }

   public boolean isFullyVisible() {
      return this.controlViewLayoutManager.isFullyVisible();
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

   void notifyOnVisibilityChange() {
      Iterator var1 = this.visibilityListeners.iterator();

      while (var1.hasNext()) {
         ((StyledPlayerControlView.VisibilityListener)var1.next()).onVisibilityChange(this.getVisibility());
      }
   }

   public void onAttachedToWindow() {
      super.onAttachedToWindow();
      this.controlViewLayoutManager.onAttachedToWindow();
      this.isAttachedToWindow = true;
      if (this.isFullyVisible()) {
         this.controlViewLayoutManager.resetHideCallbacks();
      }

      this.updateAll();
   }

   public void onDetachedFromWindow() {
      super.onDetachedFromWindow();
      this.controlViewLayoutManager.onDetachedFromWindow();
      this.isAttachedToWindow = false;
      this.removeCallbacks(this.updateProgressAction);
      this.controlViewLayoutManager.removeHideCallbacks();
   }

   protected void onLayout(boolean var1, int var2, int var3, int var4, int var5) {
      super.onLayout(var1, var2, var3, var4, var5);
      this.controlViewLayoutManager.onLayout(var1, var2, var3, var4, var5);
   }

   public void removeVisibilityListener(StyledPlayerControlView.VisibilityListener var1) {
      this.visibilityListeners.remove(var1);
   }

   void requestPlayPauseFocus() {
      View var1 = this.playPauseButton;
      if (var1 != null) {
         var1.requestFocus();
      }
   }

   public void setAnimationEnabled(boolean var1) {
      this.controlViewLayoutManager.setAnimationEnabled(var1);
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

   public void setOnFullScreenModeChangedListener(StyledPlayerControlView.OnFullScreenModeChangedListener var1) {
      this.onFullScreenModeChangedListener = var1;
      ImageView var4 = this.fullScreenButton;
      boolean var3 = true;
      boolean var2;
      if (var1 != null) {
         var2 = true;
      } else {
         var2 = false;
      }

      updateFullScreenButtonVisibility(var4, var2);
      var4 = this.minimalFullScreenButton;
      if (var1 != null) {
         var2 = var3;
      } else {
         var2 = false;
      }

      updateFullScreenButtonVisibility(var4, var2);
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

         if (var1 instanceof ForwardingPlayer) {
            ((ForwardingPlayer)var1).getWrappedPlayer();
         }

         this.updateAll();
      }
   }

   public void setProgressUpdateListener(StyledPlayerControlView.ProgressUpdateListener var1) {
      this.progressUpdateListener = var1;
   }

   public void setRepeatToggleModes(int var1) {
      this.repeatToggleModes = var1;
      Player var4 = this.player;
      boolean var3 = false;
      if (var4 != null) {
         int var2 = var4.getRepeatMode();
         if (var1 == 0 && var2 != 0) {
            this.player.setRepeatMode(0);
         } else if (var1 == 1 && var2 == 2) {
            this.player.setRepeatMode(1);
         } else if (var1 == 2 && var2 == 1) {
            this.player.setRepeatMode(2);
         }
      }

      StyledPlayerControlViewLayoutManager var5 = this.controlViewLayoutManager;
      ImageView var6 = this.repeatToggleButton;
      if (var1 != 0) {
         var3 = true;
      }

      var5.setShowButton(var6, var3);
      this.updateRepeatModeButton();
   }

   public void setShowFastForwardButton(boolean var1) {
      this.controlViewLayoutManager.setShowButton(this.fastForwardButton, var1);
      this.updateNavigation();
   }

   public void setShowMultiWindowTimeBar(boolean var1) {
      this.showMultiWindowTimeBar = var1;
      this.updateTimeline();
   }

   public void setShowNextButton(boolean var1) {
      this.controlViewLayoutManager.setShowButton(this.nextButton, var1);
      this.updateNavigation();
   }

   public void setShowPreviousButton(boolean var1) {
      this.controlViewLayoutManager.setShowButton(this.previousButton, var1);
      this.updateNavigation();
   }

   public void setShowRewindButton(boolean var1) {
      this.controlViewLayoutManager.setShowButton(this.rewindButton, var1);
      this.updateNavigation();
   }

   public void setShowShuffleButton(boolean var1) {
      this.controlViewLayoutManager.setShowButton(this.shuffleButton, var1);
      this.updateShuffleButton();
   }

   public void setShowSubtitleButton(boolean var1) {
      this.controlViewLayoutManager.setShowButton(this.subtitleButton, var1);
   }

   public void setShowTimeoutMs(int var1) {
      this.showTimeoutMs = var1;
      if (this.isFullyVisible()) {
         this.controlViewLayoutManager.resetHideCallbacks();
      }
   }

   public void setShowVrButton(boolean var1) {
      this.controlViewLayoutManager.setShowButton(this.vrButton, var1);
   }

   public void setTimeBarMinUpdateInterval(int var1) {
      this.timeBarMinUpdateIntervalMs = Util.constrainValue(var1, 16, 1000);
   }

   public void setVrButtonListener(OnClickListener var1) {
      View var3 = this.vrButton;
      if (var3 != null) {
         var3.setOnClickListener(var1);
         boolean var2;
         if (var1 != null) {
            var2 = true;
         } else {
            var2 = false;
         }

         this.updateButton(var2, this.vrButton);
      }
   }

   public void show() {
      this.controlViewLayoutManager.show();
   }

   void updateAll() {
      this.updatePlayPauseButton();
      this.updateNavigation();
      this.updateRepeatModeButton();
      this.updateShuffleButton();
      this.updateTrackLists();
      this.updatePlaybackSpeedList();
      this.updateTimeline();
   }

   private final class AudioTrackSelectionAdapter extends StyledPlayerControlView.TrackSelectionAdapter {
      final StyledPlayerControlView this$0;

      private AudioTrackSelectionAdapter(StyledPlayerControlView var1) {
         super(var1);
         this.this$0 = var1;
      }

      private boolean hasSelectionOverride(TrackSelectionOverrides var1) {
         for (int var2 = 0; var2 < this.tracks.size(); var2++) {
            if (var1.getOverride(this.tracks.get(var2).trackGroupInfo.getTrackGroup()) != null) {
               return true;
            }
         }

         return false;
      }

      @Override
      public void init(List<StyledPlayerControlView.TrackInformation> var1) {
         this.tracks = var1;
         TrackSelectionParameters var3 = Assertions.checkNotNull(this.this$0.player).getTrackSelectionParameters();
         if (var1.isEmpty()) {
            this.this$0.settingsAdapter.setSubTextAtPosition(1, this.this$0.getResources().getString(R.string.exo_track_selection_none));
         } else if (!this.hasSelectionOverride(var3.trackSelectionOverrides)) {
            this.this$0.settingsAdapter.setSubTextAtPosition(1, this.this$0.getResources().getString(R.string.exo_track_selection_auto));
         } else {
            for (int var2 = 0; var2 < var1.size(); var2++) {
               StyledPlayerControlView.TrackInformation var4 = (StyledPlayerControlView.TrackInformation)var1.get(var2);
               if (var4.isSelected()) {
                  this.this$0.settingsAdapter.setSubTextAtPosition(1, var4.trackName);
                  break;
               }
            }
         }
      }

      @Override
      public void onBindViewHolderAtZeroPosition(StyledPlayerControlView.SubSettingViewHolder var1) {
         var1.textView.setText(R.string.exo_track_selection_auto);
         boolean var3 = this.hasSelectionOverride(Assertions.checkNotNull(this.this$0.player).getTrackSelectionParameters().trackSelectionOverrides);
         View var4 = var1.checkView;
         byte var2;
         if (var3) {
            var2 = 4;
         } else {
            var2 = 0;
         }

         var4.setVisibility(var2);
         var1.itemView.setOnClickListener(new StyledPlayerControlView$AudioTrackSelectionAdapter$$ExternalSyntheticLambda0(this));
      }

      @Override
      public void onTrackSelection(String var1) {
         this.this$0.settingsAdapter.setSubTextAtPosition(1, var1);
      }
   }

   private final class ComponentListener implements Listener, TimeBar.OnScrubListener, OnClickListener, OnDismissListener {
      final StyledPlayerControlView this$0;

      private ComponentListener(StyledPlayerControlView var1) {
         this.this$0 = var1;
      }

      public void onClick(View var1) {
         Player var2 = this.this$0.player;
         if (var2 != null) {
            this.this$0.controlViewLayoutManager.resetHideCallbacks();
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
            } else if (this.this$0.playPauseButton == var1) {
               this.this$0.dispatchPlayPause(var2);
            } else if (this.this$0.repeatToggleButton == var1) {
               var2.setRepeatMode(RepeatModeUtil.getNextRepeatMode(var2.getRepeatMode(), this.this$0.repeatToggleModes));
            } else if (this.this$0.shuffleButton == var1) {
               var2.setShuffleModeEnabled(var2.getShuffleModeEnabled() ^ true);
            } else if (this.this$0.settingsButton == var1) {
               this.this$0.controlViewLayoutManager.removeHideCallbacks();
               StyledPlayerControlView var3 = this.this$0;
               var3.displaySettingsWindow(var3.settingsAdapter);
            } else if (this.this$0.playbackSpeedButton == var1) {
               this.this$0.controlViewLayoutManager.removeHideCallbacks();
               StyledPlayerControlView var4 = this.this$0;
               var4.displaySettingsWindow(var4.playbackSpeedAdapter);
            } else if (this.this$0.audioTrackButton == var1) {
               this.this$0.controlViewLayoutManager.removeHideCallbacks();
               StyledPlayerControlView var5 = this.this$0;
               var5.displaySettingsWindow(var5.audioTrackSelectionAdapter);
            } else if (this.this$0.subtitleButton == var1) {
               this.this$0.controlViewLayoutManager.removeHideCallbacks();
               StyledPlayerControlView var6 = this.this$0;
               var6.displaySettingsWindow(var6.textTrackSelectionAdapter);
            }
         }
      }

      public void onDismiss() {
         if (this.this$0.needToHideBars) {
            this.this$0.controlViewLayoutManager.resetHideCallbacks();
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

         if (var2.containsAny(new int[]{8, 9, 11, 0, 16, 17, 13})) {
            this.this$0.updateNavigation();
         }

         if (var2.containsAny(new int[]{11, 0})) {
            this.this$0.updateTimeline();
         }

         if (var2.contains(12)) {
            this.this$0.updatePlaybackSpeedList();
         }

         if (var2.contains(2)) {
            this.this$0.updateTrackLists();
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

         this.this$0.controlViewLayoutManager.removeHideCallbacks();
      }

      @Override
      public void onScrubStop(TimeBar var1, long var2, boolean var4) {
         this.this$0.scrubbing = false;
         if (!var4 && this.this$0.player != null) {
            StyledPlayerControlView var5 = this.this$0;
            var5.seekToTimeBarPosition(var5.player, var2);
         }

         this.this$0.controlViewLayoutManager.resetHideCallbacks();
      }
   }

   public interface OnFullScreenModeChangedListener {
      void onFullScreenModeChanged(boolean var1);
   }

   private final class PlaybackSpeedAdapter extends Adapter<StyledPlayerControlView.SubSettingViewHolder> {
      private final String[] playbackSpeedTexts;
      private final float[] playbackSpeeds;
      private int selectedIndex;
      final StyledPlayerControlView this$0;

      public PlaybackSpeedAdapter(StyledPlayerControlView var1, String[] var2, float[] var3) {
         this.this$0 = var1;
         this.playbackSpeedTexts = var2;
         this.playbackSpeeds = var3;
      }

      public int getItemCount() {
         return this.playbackSpeedTexts.length;
      }

      public String getSelectedText() {
         return this.playbackSpeedTexts[this.selectedIndex];
      }

      public void onBindViewHolder(StyledPlayerControlView.SubSettingViewHolder var1, int var2) {
         if (var2 < this.playbackSpeedTexts.length) {
            var1.textView.setText(this.playbackSpeedTexts[var2]);
         }

         View var4 = var1.checkView;
         byte var3;
         if (var2 == this.selectedIndex) {
            var3 = 0;
         } else {
            var3 = 4;
         }

         var4.setVisibility(var3);
         var1.itemView.setOnClickListener(new StyledPlayerControlView$PlaybackSpeedAdapter$$ExternalSyntheticLambda0(this, var2));
      }

      public StyledPlayerControlView.SubSettingViewHolder onCreateViewHolder(ViewGroup var1, int var2) {
         return new StyledPlayerControlView.SubSettingViewHolder(
            LayoutInflater.from(this.this$0.getContext()).inflate(R.layout.exo_styled_sub_settings_list_item, var1, false)
         );
      }

      public void updateSelectedIndex(float var1) {
         int var5 = 0;
         int var6 = 0;
         float var3 = Float.MAX_VALUE;

         while (true) {
            float[] var7 = this.playbackSpeeds;
            if (var5 >= var7.length) {
               this.selectedIndex = var6;
               return;
            }

            float var4 = Math.abs(var1 - var7[var5]);
            float var2 = var3;
            if (var4 < var3) {
               var6 = var5;
               var2 = var4;
            }

            var5++;
            var3 = var2;
         }
      }
   }

   public interface ProgressUpdateListener {
      void onProgressUpdate(long var1, long var3);
   }

   private final class SettingViewHolder extends ViewHolder {
      private final ImageView iconView;
      private final TextView mainTextView;
      private final TextView subTextView;
      final StyledPlayerControlView this$0;

      public SettingViewHolder(StyledPlayerControlView var1, View var2) {
         super(var2);
         this.this$0 = var1;
         if (Util.SDK_INT < 26) {
            var2.setFocusable(true);
         }

         this.mainTextView = (TextView)var2.findViewById(R.id.exo_main_text);
         this.subTextView = (TextView)var2.findViewById(R.id.exo_sub_text);
         this.iconView = (ImageView)var2.findViewById(R.id.exo_icon);
         var2.setOnClickListener(new StyledPlayerControlView$SettingViewHolder$$ExternalSyntheticLambda0(this));
      }
   }

   private class SettingsAdapter extends Adapter<StyledPlayerControlView.SettingViewHolder> {
      private final Drawable[] iconIds;
      private final String[] mainTexts;
      private final String[] subTexts;
      final StyledPlayerControlView this$0;

      public SettingsAdapter(StyledPlayerControlView var1, String[] var2, Drawable[] var3) {
         this.this$0 = var1;
         this.mainTexts = var2;
         this.subTexts = new String[var2.length];
         this.iconIds = var3;
      }

      public int getItemCount() {
         return this.mainTexts.length;
      }

      public long getItemId(int var1) {
         return (long)var1;
      }

      public void onBindViewHolder(StyledPlayerControlView.SettingViewHolder var1, int var2) {
         var1.mainTextView.setText(this.mainTexts[var2]);
         if (this.subTexts[var2] == null) {
            var1.subTextView.setVisibility(8);
         } else {
            var1.subTextView.setText(this.subTexts[var2]);
         }

         if (this.iconIds[var2] == null) {
            var1.iconView.setVisibility(8);
         } else {
            var1.iconView.setImageDrawable(this.iconIds[var2]);
         }
      }

      public StyledPlayerControlView.SettingViewHolder onCreateViewHolder(ViewGroup var1, int var2) {
         View var3 = LayoutInflater.from(this.this$0.getContext()).inflate(R.layout.exo_styled_settings_list_item, var1, false);
         return this.this$0.new SettingViewHolder(this.this$0, var3);
      }

      public void setSubTextAtPosition(int var1, String var2) {
         this.subTexts[var1] = var2;
      }
   }

   private static class SubSettingViewHolder extends ViewHolder {
      public final View checkView;
      public final TextView textView;

      public SubSettingViewHolder(View var1) {
         super(var1);
         if (Util.SDK_INT < 26) {
            var1.setFocusable(true);
         }

         this.textView = (TextView)var1.findViewById(R.id.exo_text);
         this.checkView = var1.findViewById(R.id.exo_check);
      }
   }

   private final class TextTrackSelectionAdapter extends StyledPlayerControlView.TrackSelectionAdapter {
      final StyledPlayerControlView this$0;

      private TextTrackSelectionAdapter(StyledPlayerControlView var1) {
         super(var1);
         this.this$0 = var1;
      }

      @Override
      public void init(List<StyledPlayerControlView.TrackInformation> var1) {
         boolean var4 = false;
         int var2 = 0;

         boolean var3;
         while (true) {
            var3 = var4;
            if (var2 >= var1.size()) {
               break;
            }

            if (((StyledPlayerControlView.TrackInformation)var1.get(var2)).isSelected()) {
               var3 = true;
               break;
            }

            var2++;
         }

         if (this.this$0.subtitleButton != null) {
            ImageView var6 = this.this$0.subtitleButton;
            StyledPlayerControlView var5 = this.this$0;
            Drawable var7;
            if (var3) {
               var7 = var5.subtitleOnButtonDrawable;
            } else {
               var7 = var5.subtitleOffButtonDrawable;
            }

            var6.setImageDrawable(var7);
            var6 = this.this$0.subtitleButton;
            String var8;
            if (var3) {
               var8 = this.this$0.subtitleOnContentDescription;
            } else {
               var8 = this.this$0.subtitleOffContentDescription;
            }

            var6.setContentDescription(var8);
         }

         this.tracks = var1;
      }

      @Override
      public void onBindViewHolder(StyledPlayerControlView.SubSettingViewHolder var1, int var2) {
         super.onBindViewHolder(var1, var2);
         if (var2 > 0) {
            StyledPlayerControlView.TrackInformation var3 = this.tracks.get(var2 - 1);
            View var4 = var1.checkView;
            byte var5;
            if (var3.isSelected()) {
               var5 = 0;
            } else {
               var5 = 4;
            }

            var4.setVisibility(var5);
         }
      }

      @Override
      public void onBindViewHolderAtZeroPosition(StyledPlayerControlView.SubSettingViewHolder var1) {
         var1.textView.setText(R.string.exo_track_selection_none);
         byte var3 = 0;
         int var2 = 0;

         while (true) {
            if (var2 >= this.tracks.size()) {
               var5 = true;
               break;
            }

            if (this.tracks.get(var2).isSelected()) {
               var5 = false;
               break;
            }

            var2++;
         }

         View var4 = var1.checkView;
         byte var6;
         if (var5) {
            var6 = var3;
         } else {
            var6 = 4;
         }

         var4.setVisibility(var6);
         var1.itemView.setOnClickListener(new StyledPlayerControlView$TextTrackSelectionAdapter$$ExternalSyntheticLambda0(this));
      }

      @Override
      public void onTrackSelection(String var1) {
      }
   }

   private static final class TrackInformation {
      public final TrackGroupInfo trackGroupInfo;
      public final int trackIndex;
      public final String trackName;

      public TrackInformation(TracksInfo var1, int var2, int var3, String var4) {
         this.trackGroupInfo = (TrackGroupInfo)var1.getTrackGroupInfos().get(var2);
         this.trackIndex = var3;
         this.trackName = var4;
      }

      public boolean isSelected() {
         return this.trackGroupInfo.isTrackSelected(this.trackIndex);
      }
   }

   private abstract class TrackSelectionAdapter extends Adapter<StyledPlayerControlView.SubSettingViewHolder> {
      final StyledPlayerControlView this$0;
      protected List<StyledPlayerControlView.TrackInformation> tracks;

      protected TrackSelectionAdapter(StyledPlayerControlView var1) {
         this.this$0 = var1;
         this.tracks = new ArrayList<>();
      }

      protected void clear() {
         this.tracks = Collections.emptyList();
      }

      public int getItemCount() {
         int var1;
         if (this.tracks.isEmpty()) {
            var1 = 0;
         } else {
            var1 = this.tracks.size() + 1;
         }

         return var1;
      }

      public abstract void init(List<StyledPlayerControlView.TrackInformation> var1);

      public void onBindViewHolder(StyledPlayerControlView.SubSettingViewHolder var1, int var2) {
         if (this.this$0.player != null) {
            if (var2 == 0) {
               this.onBindViewHolderAtZeroPosition(var1);
            } else {
               List var5 = this.tracks;
               boolean var4 = true;
               StyledPlayerControlView.TrackInformation var6 = (StyledPlayerControlView.TrackInformation)var5.get(var2 - 1);
               TrackGroup var10 = var6.trackGroupInfo.getTrackGroup();
               TrackSelectionOverrides.TrackSelectionOverride var7 = Assertions.checkNotNull(this.this$0.player)
                  .getTrackSelectionParameters()
                  .trackSelectionOverrides
                  .getOverride(var10);
               byte var3 = 0;
               boolean var8;
               if (var7 != null && var6.isSelected()) {
                  var8 = var4;
               } else {
                  var8 = 0;
               }

               var1.textView.setText(var6.trackName);
               View var11 = var1.checkView;
               if (var8) {
                  var8 = var3;
               } else {
                  var8 = 4;
               }

               var11.setVisibility(var8);
               var1.itemView.setOnClickListener(new StyledPlayerControlView$TrackSelectionAdapter$$ExternalSyntheticLambda0(this, var10, var6));
            }
         }
      }

      protected abstract void onBindViewHolderAtZeroPosition(StyledPlayerControlView.SubSettingViewHolder var1);

      public StyledPlayerControlView.SubSettingViewHolder onCreateViewHolder(ViewGroup var1, int var2) {
         return new StyledPlayerControlView.SubSettingViewHolder(
            LayoutInflater.from(this.this$0.getContext()).inflate(R.layout.exo_styled_sub_settings_list_item, var1, false)
         );
      }

      protected abstract void onTrackSelection(String var1);
   }

   public interface VisibilityListener {
      void onVisibilityChange(int var1);
   }
}
