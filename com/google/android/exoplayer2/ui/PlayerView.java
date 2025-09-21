package com.google.android.exoplayer2.ui;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.opengl.GLSurfaceView;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.SurfaceView;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.view.View.OnClickListener;
import android.view.View.OnLayoutChangeListener;
import android.view.ViewGroup.LayoutParams;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.google.android.exoplayer2.MediaMetadata;
import com.google.android.exoplayer2.PlaybackException;
import com.google.android.exoplayer2.Player;
import com.google.android.exoplayer2.Timeline;
import com.google.android.exoplayer2.TracksInfo;
import com.google.android.exoplayer2.Player.Listener;
import com.google.android.exoplayer2.Player.PositionInfo;
import com.google.android.exoplayer2.Timeline.Period;
import com.google.android.exoplayer2.text.Cue;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.ErrorMessageProvider;
import com.google.android.exoplayer2.util.Util;
import com.google.android.exoplayer2.video.VideoSize;
import com.google.common.collect.ImmutableList;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.ArrayList;
import java.util.List;
import org.checkerframework.checker.nullness.qual.EnsuresNonNullIf;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;

@Deprecated
public class PlayerView extends FrameLayout implements AdViewProvider {
   private static final int PICTURE_TYPE_FRONT_COVER = 3;
   private static final int PICTURE_TYPE_NOT_SET = -1;
   public static final int SHOW_BUFFERING_ALWAYS = 2;
   public static final int SHOW_BUFFERING_NEVER = 0;
   public static final int SHOW_BUFFERING_WHEN_PLAYING = 1;
   private static final int SURFACE_TYPE_NONE = 0;
   private static final int SURFACE_TYPE_SPHERICAL_GL_SURFACE_VIEW = 3;
   private static final int SURFACE_TYPE_SURFACE_VIEW = 1;
   private static final int SURFACE_TYPE_TEXTURE_VIEW = 2;
   private static final int SURFACE_TYPE_VIDEO_DECODER_GL_SURFACE_VIEW = 4;
   private final FrameLayout adOverlayFrameLayout;
   private final ImageView artworkView;
   private final View bufferingView;
   private final PlayerView.ComponentListener componentListener;
   private final AspectRatioFrameLayout contentFrame;
   private final PlayerControlView controller;
   private boolean controllerAutoShow;
   private boolean controllerHideDuringAds;
   private boolean controllerHideOnTouch;
   private int controllerShowTimeoutMs;
   private PlayerControlView.VisibilityListener controllerVisibilityListener;
   private CharSequence customErrorMessage;
   private Drawable defaultArtwork;
   private ErrorMessageProvider<? super PlaybackException> errorMessageProvider;
   private final TextView errorMessageView;
   private boolean isTouching;
   private boolean keepContentOnPlayerReset;
   private final FrameLayout overlayFrameLayout;
   private Player player;
   private int showBuffering;
   private final View shutterView;
   private final SubtitleView subtitleView;
   private final View surfaceView;
   private final boolean surfaceViewIgnoresVideoAspectRatio;
   private int textureViewRotation;
   private boolean useArtwork;
   private boolean useController;

   public PlayerView(Context var1) {
      this(var1, null);
   }

   public PlayerView(Context var1, AttributeSet var2) {
      this(var1, var2, 0);
   }

   public PlayerView(Context var1, AttributeSet var2, int var3) {
      super(var1, var2, var3);
      PlayerView.ComponentListener var17 = new PlayerView.ComponentListener(this);
      this.componentListener = var17;
      if (this.isInEditMode()) {
         this.contentFrame = null;
         this.shutterView = null;
         this.surfaceView = null;
         this.surfaceViewIgnoresVideoAspectRatio = false;
         this.artworkView = null;
         this.subtitleView = null;
         this.bufferingView = null;
         this.errorMessageView = null;
         this.controller = null;
         this.adOverlayFrameLayout = null;
         this.overlayFrameLayout = null;
         ImageView var29 = new ImageView(var1);
         if (Util.SDK_INT >= 23) {
            configureEditModeLogoV23(this.getResources(), var29);
         } else {
            configureEditModeLogo(this.getResources(), var29);
         }

         this.addView(var29);
      } else {
         int var9 = R.layout.exo_player_view;
         int var8;
         int var10;
         boolean var11;
         boolean var12;
         boolean var13;
         boolean var14;
         boolean var15;
         boolean var16;
         int var33;
         int var35;
         int var36;
         if (var2 != null) {
            TypedArray var18 = var1.getTheme().obtainStyledAttributes(var2, R.styleable.PlayerView, var3, 0);

            int var6;
            try {
               var11 = var18.hasValue(R.styleable.PlayerView_shutter_background_color);
               var33 = var18.getColor(R.styleable.PlayerView_shutter_background_color, 0);
               var9 = var18.getResourceId(R.styleable.PlayerView_player_layout_id, var9);
               var16 = var18.getBoolean(R.styleable.PlayerView_use_artwork, true);
               var3 = var18.getResourceId(R.styleable.PlayerView_default_artwork, 0);
               var12 = var18.getBoolean(R.styleable.PlayerView_use_controller, true);
               var8 = var18.getInt(R.styleable.PlayerView_surface_type, 1);
               var35 = var18.getInt(R.styleable.PlayerView_resize_mode, 0);
               var6 = var18.getInt(R.styleable.PlayerView_show_timeout, 5000);
               var13 = var18.getBoolean(R.styleable.PlayerView_hide_on_touch, true);
               var15 = var18.getBoolean(R.styleable.PlayerView_auto_show, true);
               var36 = var18.getInteger(R.styleable.PlayerView_show_buffering, 0);
               this.keepContentOnPlayerReset = var18.getBoolean(R.styleable.PlayerView_keep_content_on_player_reset, this.keepContentOnPlayerReset);
               var14 = var18.getBoolean(R.styleable.PlayerView_hide_during_ads, true);
            } finally {
               var18.recycle();
            }

            var10 = var35;
            var35 = var36;
            var36 = var33;
            var33 = var3;
            var3 = var6;
         } else {
            var3 = 5000;
            var15 = true;
            var10 = 0;
            var14 = true;
            var35 = 0;
            var13 = true;
            var8 = 1;
            var11 = false;
            var36 = 0;
            var16 = true;
            var33 = 0;
            var12 = true;
         }

         LayoutInflater.from(var1).inflate(var9, this);
         this.setDescendantFocusability(262144);
         AspectRatioFrameLayout var40 = (AspectRatioFrameLayout)this.findViewById(R.id.exo_content_frame);
         this.contentFrame = var40;
         if (var40 != null) {
            setResizeModeRaw(var40, var10);
         }

         View var19 = this.findViewById(R.id.exo_shutter);
         this.shutterView = var19;
         if (var19 != null && var11) {
            var19.setBackgroundColor(var36);
         }

         if (var40 != null && var8 != 0) {
            label168: {
               var46 = new LayoutParams(-1, -1);
               if (var8 != 2) {
                  if (var8 == 3) {
                     try {
                        this.surfaceView = (View)Class.forName("com.google.android.exoplayer2.video.spherical.SphericalGLSurfaceView")
                           .getConstructor(Context.class)
                           .newInstance(var1);
                     } catch (Exception var24) {
                        throw new IllegalStateException("spherical_gl_surface_view requires an ExoPlayer dependency", var24);
                     }

                     var11 = true;
                     break label168;
                  }

                  if (var8 != 4) {
                     this.surfaceView = new SurfaceView(var1);
                  } else {
                     try {
                        this.surfaceView = (View)Class.forName("com.google.android.exoplayer2.video.VideoDecoderGLSurfaceView")
                           .getConstructor(Context.class)
                           .newInstance(var1);
                     } catch (Exception var23) {
                        throw new IllegalStateException("video_decoder_gl_surface_view requires an ExoPlayer dependency", var23);
                     }
                  }
               } else {
                  this.surfaceView = new TextureView(var1);
               }

               var11 = false;
            }

            this.surfaceView.setLayoutParams(var46);
            this.surfaceView.setOnClickListener(var17);
            this.surfaceView.setClickable(false);
            var40.addView(this.surfaceView, 0);
         } else {
            this.surfaceView = null;
            var11 = false;
         }

         this.surfaceViewIgnoresVideoAspectRatio = var11;
         this.adOverlayFrameLayout = (FrameLayout)this.findViewById(R.id.exo_ad_overlay);
         this.overlayFrameLayout = (FrameLayout)this.findViewById(R.id.exo_overlay);
         ImageView var41 = (ImageView)this.findViewById(R.id.exo_artwork);
         this.artworkView = var41;
         if (var16 && var41 != null) {
            var11 = true;
         } else {
            var11 = false;
         }

         this.useArtwork = var11;
         if (var33 != 0) {
            this.defaultArtwork = ContextCompat.getDrawable(this.getContext(), var33);
         }

         SubtitleView var42 = (SubtitleView)this.findViewById(R.id.exo_subtitles);
         this.subtitleView = var42;
         if (var42 != null) {
            var42.setUserDefaultStyle();
            var42.setUserDefaultTextSize();
         }

         View var43 = this.findViewById(R.id.exo_buffering);
         this.bufferingView = var43;
         if (var43 != null) {
            var43.setVisibility(8);
         }

         this.showBuffering = var35;
         TextView var44 = (TextView)this.findViewById(R.id.exo_error_message);
         this.errorMessageView = var44;
         if (var44 != null) {
            var44.setVisibility(8);
         }

         PlayerControlView var47 = (PlayerControlView)this.findViewById(R.id.exo_controller);
         View var45 = this.findViewById(R.id.exo_controller_placeholder);
         if (var47 != null) {
            this.controller = var47;
         } else if (var45 != null) {
            PlayerControlView var26 = new PlayerControlView(var1, null, 0, var2);
            this.controller = var26;
            var26.setId(R.id.exo_controller);
            var26.setLayoutParams(var45.getLayoutParams());
            ViewGroup var30 = (ViewGroup)var45.getParent();
            var33 = var30.indexOfChild(var45);
            var30.removeView(var45);
            var30.addView(var26, var33);
         } else {
            this.controller = null;
         }

         PlayerControlView var27 = this.controller;
         if (var27 == null) {
            var3 = 0;
         }

         this.controllerShowTimeoutMs = var3;
         this.controllerHideOnTouch = var13;
         this.controllerAutoShow = var15;
         this.controllerHideDuringAds = var14;
         if (var12 && var27 != null) {
            var11 = true;
         } else {
            var11 = false;
         }

         this.useController = var11;
         this.hideController();
         this.updateContentDescription();
         PlayerControlView var28 = this.controller;
         if (var28 != null) {
            var28.addVisibilityListener(var17);
         }
      }
   }

   private static void applyTextureViewRotation(TextureView var0, int var1) {
      Matrix var8 = new Matrix();
      float var5 = (float)var0.getWidth();
      float var3 = (float)var0.getHeight();
      if (var5 != 0.0F && var3 != 0.0F && var1 != 0) {
         float var4 = var5 / 2.0F;
         float var2 = var3 / 2.0F;
         var8.postRotate((float)var1, var4, var2);
         RectF var6 = new RectF(0.0F, 0.0F, var5, var3);
         RectF var7 = new RectF();
         var8.mapRect(var7, var6);
         var8.postScale(var5 / var7.width(), var3 / var7.height(), var4, var2);
      }

      var0.setTransform(var8);
   }

   private void closeShutter() {
      View var1 = this.shutterView;
      if (var1 != null) {
         var1.setVisibility(0);
      }
   }

   private static void configureEditModeLogo(Resources var0, ImageView var1) {
      var1.setImageDrawable(var0.getDrawable(R.drawable.exo_edit_mode_logo));
      var1.setBackgroundColor(var0.getColor(R.color.exo_edit_mode_background_color));
   }

   private static void configureEditModeLogoV23(Resources var0, ImageView var1) {
      var1.setImageDrawable(var0.getDrawable(R.drawable.exo_edit_mode_logo, null));
      var1.setBackgroundColor(var0.getColor(R.color.exo_edit_mode_background_color, null));
   }

   private void hideArtwork() {
      ImageView var1 = this.artworkView;
      if (var1 != null) {
         var1.setImageResource(17170445);
         this.artworkView.setVisibility(4);
      }
   }

   private boolean isDpadKey(int var1) {
      boolean var2;
      if (var1 != 19 && var1 != 270 && var1 != 22 && var1 != 271 && var1 != 20 && var1 != 269 && var1 != 21 && var1 != 268 && var1 != 23) {
         var2 = false;
      } else {
         var2 = true;
      }

      return var2;
   }

   private boolean isPlayingAd() {
      Player var2 = this.player;
      boolean var1;
      if (var2 != null && var2.isPlayingAd() && this.player.getPlayWhenReady()) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   private void maybeShowController(boolean var1) {
      if (!this.isPlayingAd() || !this.controllerHideDuringAds) {
         if (this.useController()) {
            boolean var2;
            if (this.controller.isVisible() && this.controller.getShowTimeoutMs() <= 0) {
               var2 = true;
            } else {
               var2 = false;
            }

            boolean var3 = this.shouldShowControllerIndefinitely();
            if (var1 || var2 || var3) {
               this.showController(var3);
            }
         }
      }
   }

   @RequiresNonNull({"artworkView"})
   private boolean setArtworkFromMediaMetadata(MediaMetadata var1) {
      if (var1.artworkData == null) {
         return false;
      } else {
         Bitmap var2 = BitmapFactory.decodeByteArray(var1.artworkData, 0, var1.artworkData.length);
         return this.setDrawableArtwork(new BitmapDrawable(this.getResources(), var2));
      }
   }

   @RequiresNonNull({"artworkView"})
   private boolean setDrawableArtwork(Drawable var1) {
      if (var1 != null) {
         int var4 = var1.getIntrinsicWidth();
         int var3 = var1.getIntrinsicHeight();
         if (var4 > 0 && var3 > 0) {
            float var2 = (float)var4 / (float)var3;
            this.onContentAspectRatioChanged(this.contentFrame, var2);
            this.artworkView.setImageDrawable(var1);
            this.artworkView.setVisibility(0);
            return true;
         }
      }

      return false;
   }

   private static void setResizeModeRaw(AspectRatioFrameLayout var0, int var1) {
      var0.setResizeMode(var1);
   }

   private boolean shouldShowControllerIndefinitely() {
      Player var4 = this.player;
      boolean var3 = true;
      if (var4 == null) {
         return true;
      } else {
         int var1 = var4.getPlaybackState();
         if (this.controllerAutoShow) {
            if (var1 == 1) {
               return var3;
            }

            if (var1 == 4) {
               return var3;
            }

            if (!this.player.getPlayWhenReady()) {
               return var3;
            }
         }

         return false;
      }
   }

   private void showController(boolean var1) {
      if (this.useController()) {
         PlayerControlView var3 = this.controller;
         int var2;
         if (var1) {
            var2 = 0;
         } else {
            var2 = this.controllerShowTimeoutMs;
         }

         var3.setShowTimeoutMs(var2);
         this.controller.show();
      }
   }

   public static void switchTargetView(Player var0, PlayerView var1, PlayerView var2) {
      if (var1 != var2) {
         if (var2 != null) {
            var2.setPlayer(var0);
         }

         if (var1 != null) {
            var1.setPlayer(null);
         }
      }
   }

   private boolean toggleControllerVisibility() {
      if (this.useController() && this.player != null) {
         if (!this.controller.isVisible()) {
            this.maybeShowController(true);
         } else if (this.controllerHideOnTouch) {
            this.controller.hide();
         }

         return true;
      } else {
         return false;
      }
   }

   private void updateAspectRatio() {
      Player var7 = this.player;
      VideoSize var8;
      if (var7 != null) {
         var8 = var7.getVideoSize();
      } else {
         var8 = VideoSize.UNKNOWN;
      }

      int var6 = var8.width;
      int var5 = var8.height;
      int var4 = var8.unappliedRotationDegrees;
      float var3 = 0.0F;
      float var1;
      if (var5 != 0 && var6 != 0) {
         var1 = (float)var6 * var8.pixelWidthHeightRatio / (float)var5;
      } else {
         var1 = 0.0F;
      }

      View var9 = this.surfaceView;
      float var2 = var1;
      if (var9 instanceof TextureView) {
         var2 = var1;
         label36:
         if (var1 > 0.0F) {
            if (var4 != 90) {
               var2 = var1;
               if (var4 != 270) {
                  break label36;
               }
            }

            var2 = 1.0F / var1;
         }

         if (this.textureViewRotation != 0) {
            var9.removeOnLayoutChangeListener(this.componentListener);
         }

         this.textureViewRotation = var4;
         if (var4 != 0) {
            this.surfaceView.addOnLayoutChangeListener(this.componentListener);
         }

         applyTextureViewRotation((TextureView)this.surfaceView, this.textureViewRotation);
      }

      AspectRatioFrameLayout var10 = this.contentFrame;
      if (this.surfaceViewIgnoresVideoAspectRatio) {
         var2 = var3;
      }

      this.onContentAspectRatioChanged(var10, var2);
   }

   private void updateBuffering() {
      if (this.bufferingView != null) {
         boolean var1;
         byte var2;
         label26: {
            Player var5 = this.player;
            boolean var3 = true;
            var2 = 0;
            if (var5 != null && var5.getPlaybackState() == 2) {
               int var4 = this.showBuffering;
               var1 = var3;
               if (var4 == 2) {
                  break label26;
               }

               if (var4 == 1 && this.player.getPlayWhenReady()) {
                  var1 = var3;
                  break label26;
               }
            }

            var1 = 0;
         }

         View var7 = this.bufferingView;
         if (var1) {
            var1 = var2;
         } else {
            var1 = 8;
         }

         var7.setVisibility(var1);
      }
   }

   private void updateContentDescription() {
      PlayerControlView var2 = this.controller;
      String var1 = null;
      if (var2 == null || !this.useController) {
         this.setContentDescription(null);
      } else if (var2.getVisibility() == 0) {
         if (this.controllerHideOnTouch) {
            var1 = this.getResources().getString(R.string.exo_controls_hide);
         }

         this.setContentDescription(var1);
      } else {
         this.setContentDescription(this.getResources().getString(R.string.exo_controls_show));
      }
   }

   private void updateControllerVisibility() {
      if (this.isPlayingAd() && this.controllerHideDuringAds) {
         this.hideController();
      } else {
         this.maybeShowController(false);
      }
   }

   private void updateErrorMessage() {
      TextView var1 = this.errorMessageView;
      if (var1 != null) {
         CharSequence var2 = this.customErrorMessage;
         if (var2 != null) {
            var1.setText(var2);
            this.errorMessageView.setVisibility(0);
            return;
         }

         Player var3 = this.player;
         PlaybackException var4;
         if (var3 != null) {
            var4 = var3.getPlayerError();
         } else {
            var4 = null;
         }

         if (var4 != null) {
            ErrorMessageProvider var6 = this.errorMessageProvider;
            if (var6 != null) {
               CharSequence var5 = (CharSequence)var6.getErrorMessage(var4).second;
               this.errorMessageView.setText(var5);
               this.errorMessageView.setVisibility(0);
               return;
            }
         }

         this.errorMessageView.setVisibility(8);
      }
   }

   private void updateForCurrentTrackSelections(boolean var1) {
      Player var2 = this.player;
      if (var2 != null && var2.isCommandAvailable(30) && !var2.getCurrentTracksInfo().getTrackGroupInfos().isEmpty()) {
         if (var1 && !this.keepContentOnPlayerReset) {
            this.closeShutter();
         }

         if (var2.getCurrentTracksInfo().isTypeSelected(2)) {
            this.hideArtwork();
         } else {
            this.closeShutter();
            if (this.useArtwork()) {
               if (this.setArtworkFromMediaMetadata(var2.getMediaMetadata())) {
                  return;
               }

               if (this.setDrawableArtwork(this.defaultArtwork)) {
                  return;
               }
            }

            this.hideArtwork();
         }
      } else {
         if (!this.keepContentOnPlayerReset) {
            this.hideArtwork();
            this.closeShutter();
         }
      }
   }

   @EnsuresNonNullIf(
      expression = {"artworkView"},
      result = true
   )
   private boolean useArtwork() {
      if (this.useArtwork) {
         Assertions.checkStateNotNull(this.artworkView);
         return true;
      } else {
         return false;
      }
   }

   @EnsuresNonNullIf(
      expression = {"controller"},
      result = true
   )
   private boolean useController() {
      if (this.useController) {
         Assertions.checkStateNotNull(this.controller);
         return true;
      } else {
         return false;
      }
   }

   public boolean dispatchKeyEvent(KeyEvent var1) {
      Player var5 = this.player;
      if (var5 != null && var5.isPlayingAd()) {
         return super.dispatchKeyEvent(var1);
      } else {
         boolean var4 = this.isDpadKey(var1.getKeyCode());
         boolean var3 = false;
         if (var4 && this.useController() && !this.controller.isVisible()) {
            this.maybeShowController(true);
         } else {
            if (!this.dispatchMediaKeyEvent(var1) && !super.dispatchKeyEvent(var1)) {
               boolean var2 = var3;
               if (var4) {
                  var2 = var3;
                  if (this.useController()) {
                     this.maybeShowController(true);
                     return var3;
                  }
               }

               return var2;
            }

            this.maybeShowController(true);
         }

         return true;
      }
   }

   public boolean dispatchMediaKeyEvent(KeyEvent var1) {
      boolean var2;
      if (this.useController() && this.controller.dispatchMediaKeyEvent(var1)) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   @Override
   public List<AdOverlayInfo> getAdOverlayInfos() {
      ArrayList var1 = new ArrayList();
      if (this.overlayFrameLayout != null) {
         var1.add(new AdOverlayInfo(this.overlayFrameLayout, 4, "Transparent overlay does not impact viewability"));
      }

      if (this.controller != null) {
         var1.add(new AdOverlayInfo(this.controller, 1));
      }

      return ImmutableList.copyOf(var1);
   }

   @Override
   public ViewGroup getAdViewGroup() {
      return Assertions.checkStateNotNull(this.adOverlayFrameLayout, "exo_ad_overlay must be present for ad playback");
   }

   public boolean getControllerAutoShow() {
      return this.controllerAutoShow;
   }

   public boolean getControllerHideOnTouch() {
      return this.controllerHideOnTouch;
   }

   public int getControllerShowTimeoutMs() {
      return this.controllerShowTimeoutMs;
   }

   public Drawable getDefaultArtwork() {
      return this.defaultArtwork;
   }

   public FrameLayout getOverlayFrameLayout() {
      return this.overlayFrameLayout;
   }

   public Player getPlayer() {
      return this.player;
   }

   public int getResizeMode() {
      Assertions.checkStateNotNull(this.contentFrame);
      return this.contentFrame.getResizeMode();
   }

   public SubtitleView getSubtitleView() {
      return this.subtitleView;
   }

   public boolean getUseArtwork() {
      return this.useArtwork;
   }

   public boolean getUseController() {
      return this.useController;
   }

   public View getVideoSurfaceView() {
      return this.surfaceView;
   }

   public void hideController() {
      PlayerControlView var1 = this.controller;
      if (var1 != null) {
         var1.hide();
      }
   }

   public boolean isControllerVisible() {
      PlayerControlView var2 = this.controller;
      boolean var1;
      if (var2 != null && var2.isVisible()) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   protected void onContentAspectRatioChanged(AspectRatioFrameLayout var1, float var2) {
      if (var1 != null) {
         var1.setAspectRatio(var2);
      }
   }

   public void onPause() {
      View var1 = this.surfaceView;
      if (var1 instanceof GLSurfaceView) {
         ((GLSurfaceView)var1).onPause();
      }
   }

   public void onResume() {
      View var1 = this.surfaceView;
      if (var1 instanceof GLSurfaceView) {
         ((GLSurfaceView)var1).onResume();
      }
   }

   public boolean onTouchEvent(MotionEvent var1) {
      if (this.useController() && this.player != null) {
         int var2 = var1.getAction();
         if (var2 == 0) {
            this.isTouching = true;
            return true;
         } else if (var2 != 1) {
            return false;
         } else if (this.isTouching) {
            this.isTouching = false;
            this.performClick();
            return true;
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   public boolean onTrackballEvent(MotionEvent var1) {
      if (this.useController() && this.player != null) {
         this.maybeShowController(true);
         return true;
      } else {
         return false;
      }
   }

   public boolean performClick() {
      super.performClick();
      return this.toggleControllerVisibility();
   }

   public void setAspectRatioListener(AspectRatioFrameLayout.AspectRatioListener var1) {
      Assertions.checkStateNotNull(this.contentFrame);
      this.contentFrame.setAspectRatioListener(var1);
   }

   public void setControllerAutoShow(boolean var1) {
      this.controllerAutoShow = var1;
   }

   public void setControllerHideDuringAds(boolean var1) {
      this.controllerHideDuringAds = var1;
   }

   public void setControllerHideOnTouch(boolean var1) {
      Assertions.checkStateNotNull(this.controller);
      this.controllerHideOnTouch = var1;
      this.updateContentDescription();
   }

   public void setControllerShowTimeoutMs(int var1) {
      Assertions.checkStateNotNull(this.controller);
      this.controllerShowTimeoutMs = var1;
      if (this.controller.isVisible()) {
         this.showController();
      }
   }

   public void setControllerVisibilityListener(PlayerControlView.VisibilityListener var1) {
      Assertions.checkStateNotNull(this.controller);
      PlayerControlView.VisibilityListener var2 = this.controllerVisibilityListener;
      if (var2 != var1) {
         if (var2 != null) {
            this.controller.removeVisibilityListener(var2);
         }

         this.controllerVisibilityListener = var1;
         if (var1 != null) {
            this.controller.addVisibilityListener(var1);
         }
      }
   }

   public void setCustomErrorMessage(CharSequence var1) {
      boolean var2;
      if (this.errorMessageView != null) {
         var2 = true;
      } else {
         var2 = false;
      }

      Assertions.checkState(var2);
      this.customErrorMessage = var1;
      this.updateErrorMessage();
   }

   public void setDefaultArtwork(Drawable var1) {
      if (this.defaultArtwork != var1) {
         this.defaultArtwork = var1;
         this.updateForCurrentTrackSelections(false);
      }
   }

   public void setErrorMessageProvider(ErrorMessageProvider<? super PlaybackException> var1) {
      if (this.errorMessageProvider != var1) {
         this.errorMessageProvider = var1;
         this.updateErrorMessage();
      }
   }

   public void setExtraAdGroupMarkers(long[] var1, boolean[] var2) {
      Assertions.checkStateNotNull(this.controller);
      this.controller.setExtraAdGroupMarkers(var1, var2);
   }

   public void setKeepContentOnPlayerReset(boolean var1) {
      if (this.keepContentOnPlayerReset != var1) {
         this.keepContentOnPlayerReset = var1;
         this.updateForCurrentTrackSelections(false);
      }
   }

   public void setPlayer(Player var1) {
      boolean var2;
      if (Looper.myLooper() == Looper.getMainLooper()) {
         var2 = true;
      } else {
         var2 = false;
      }

      Assertions.checkState(var2);
      if (var1 != null && var1.getApplicationLooper() != Looper.getMainLooper()) {
         var2 = false;
      } else {
         var2 = true;
      }

      Assertions.checkArgument(var2);
      Player var3 = this.player;
      if (var3 != var1) {
         if (var3 != null) {
            var3.removeListener(this.componentListener);
            if (var3.isCommandAvailable(27)) {
               View var4 = this.surfaceView;
               if (var4 instanceof TextureView) {
                  var3.clearVideoTextureView((TextureView)var4);
               } else if (var4 instanceof SurfaceView) {
                  var3.clearVideoSurfaceView((SurfaceView)var4);
               }
            }
         }

         SubtitleView var6 = this.subtitleView;
         if (var6 != null) {
            var6.setCues(null);
         }

         this.player = var1;
         if (this.useController()) {
            this.controller.setPlayer(var1);
         }

         this.updateBuffering();
         this.updateErrorMessage();
         this.updateForCurrentTrackSelections(true);
         if (var1 != null) {
            if (var1.isCommandAvailable(27)) {
               View var7 = this.surfaceView;
               if (var7 instanceof TextureView) {
                  var1.setVideoTextureView((TextureView)var7);
               } else if (var7 instanceof SurfaceView) {
                  var1.setVideoSurfaceView((SurfaceView)var7);
               }

               this.updateAspectRatio();
            }

            if (this.subtitleView != null && var1.isCommandAvailable(28)) {
               this.subtitleView.setCues(var1.getCurrentCues());
            }

            var1.addListener(this.componentListener);
            this.maybeShowController(false);
         } else {
            this.hideController();
         }
      }
   }

   public void setRepeatToggleModes(int var1) {
      Assertions.checkStateNotNull(this.controller);
      this.controller.setRepeatToggleModes(var1);
   }

   public void setResizeMode(int var1) {
      Assertions.checkStateNotNull(this.contentFrame);
      this.contentFrame.setResizeMode(var1);
   }

   public void setShowBuffering(int var1) {
      if (this.showBuffering != var1) {
         this.showBuffering = var1;
         this.updateBuffering();
      }
   }

   public void setShowFastForwardButton(boolean var1) {
      Assertions.checkStateNotNull(this.controller);
      this.controller.setShowFastForwardButton(var1);
   }

   public void setShowMultiWindowTimeBar(boolean var1) {
      Assertions.checkStateNotNull(this.controller);
      this.controller.setShowMultiWindowTimeBar(var1);
   }

   public void setShowNextButton(boolean var1) {
      Assertions.checkStateNotNull(this.controller);
      this.controller.setShowNextButton(var1);
   }

   public void setShowPreviousButton(boolean var1) {
      Assertions.checkStateNotNull(this.controller);
      this.controller.setShowPreviousButton(var1);
   }

   public void setShowRewindButton(boolean var1) {
      Assertions.checkStateNotNull(this.controller);
      this.controller.setShowRewindButton(var1);
   }

   public void setShowShuffleButton(boolean var1) {
      Assertions.checkStateNotNull(this.controller);
      this.controller.setShowShuffleButton(var1);
   }

   public void setShutterBackgroundColor(int var1) {
      View var2 = this.shutterView;
      if (var2 != null) {
         var2.setBackgroundColor(var1);
      }
   }

   public void setUseArtwork(boolean var1) {
      boolean var2;
      if (var1 && this.artworkView == null) {
         var2 = false;
      } else {
         var2 = true;
      }

      Assertions.checkState(var2);
      if (this.useArtwork != var1) {
         this.useArtwork = var1;
         this.updateForCurrentTrackSelections(false);
      }
   }

   public void setUseController(boolean var1) {
      boolean var2;
      if (var1 && this.controller == null) {
         var2 = false;
      } else {
         var2 = true;
      }

      Assertions.checkState(var2);
      if (this.useController != var1) {
         this.useController = var1;
         if (this.useController()) {
            this.controller.setPlayer(this.player);
         } else {
            PlayerControlView var3 = this.controller;
            if (var3 != null) {
               var3.hide();
               this.controller.setPlayer(null);
            }
         }

         this.updateContentDescription();
      }
   }

   public void setVisibility(int var1) {
      super.setVisibility(var1);
      View var2 = this.surfaceView;
      if (var2 instanceof SurfaceView) {
         var2.setVisibility(var1);
      }
   }

   public void showController() {
      this.showController(this.shouldShowControllerIndefinitely());
   }

   private final class ComponentListener implements Listener, OnLayoutChangeListener, OnClickListener, PlayerControlView.VisibilityListener {
      private Object lastPeriodUidWithTracks;
      private final Period period;
      final PlayerView this$0;

      public ComponentListener(PlayerView var1) {
         this.this$0 = var1;
         this.period = new Period();
      }

      public void onClick(View var1) {
         this.this$0.toggleControllerVisibility();
      }

      public void onCues(List<Cue> var1) {
         if (this.this$0.subtitleView != null) {
            this.this$0.subtitleView.setCues(var1);
         }
      }

      public void onLayoutChange(View var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8, int var9) {
         PlayerView.applyTextureViewRotation((TextureView)var1, this.this$0.textureViewRotation);
      }

      public void onPlayWhenReadyChanged(boolean var1, int var2) {
         this.this$0.updateBuffering();
         this.this$0.updateControllerVisibility();
      }

      public void onPlaybackStateChanged(int var1) {
         this.this$0.updateBuffering();
         this.this$0.updateErrorMessage();
         this.this$0.updateControllerVisibility();
      }

      public void onPositionDiscontinuity(PositionInfo var1, PositionInfo var2, int var3) {
         if (this.this$0.isPlayingAd() && this.this$0.controllerHideDuringAds) {
            this.this$0.hideController();
         }
      }

      public void onRenderedFirstFrame() {
         if (this.this$0.shutterView != null) {
            this.this$0.shutterView.setVisibility(4);
         }
      }

      public void onTracksInfoChanged(TracksInfo var1) {
         Player var5 = Assertions.checkNotNull(this.this$0.player);
         Timeline var3 = var5.getCurrentTimeline();
         if (var3.isEmpty()) {
            this.lastPeriodUidWithTracks = null;
         } else if (!var5.getCurrentTracksInfo().getTrackGroupInfos().isEmpty()) {
            this.lastPeriodUidWithTracks = var3.getPeriod(var5.getCurrentPeriodIndex(), this.period, true).uid;
         } else {
            Object var4 = this.lastPeriodUidWithTracks;
            if (var4 != null) {
               int var2 = var3.getIndexOfPeriod(var4);
               if (var2 != -1) {
                  var2 = var3.getPeriod(var2, this.period).windowIndex;
                  if (var5.getCurrentMediaItemIndex() == var2) {
                     return;
                  }
               }

               this.lastPeriodUidWithTracks = null;
            }
         }

         this.this$0.updateForCurrentTrackSelections(false);
      }

      public void onVideoSizeChanged(VideoSize var1) {
         this.this$0.updateAspectRatio();
      }

      @Override
      public void onVisibilityChange(int var1) {
         this.this$0.updateContentDescription();
      }
   }

   @Documented
   @Retention(RetentionPolicy.SOURCE)
   @Target({ElementType.TYPE_USE})
   public @interface ShowBuffering {
   }
}
