package com.airbnb.lottie;

import android.animation.Animator.AnimatorListener;
import android.animation.Animator.AnimatorPauseListener;
import android.animation.ValueAnimator.AnimatorUpdateListener;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.Parcelable.Creator;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View.BaseSavedState;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.appcompat.widget.AppCompatImageView;
import com.airbnb.lottie.model.KeyPath;
import com.airbnb.lottie.utils.Utils;
import com.airbnb.lottie.value.LottieFrameInfo;
import com.airbnb.lottie.value.LottieValueCallback;
import com.airbnb.lottie.value.SimpleLottieValueCallback;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

public class LottieAnimationView extends AppCompatImageView {
   private static final LottieListener<Throwable> DEFAULT_FAILURE_LISTENER = LottieAnimationView$$ExternalSyntheticLambda1.INSTANCE;
   private static final String TAG = "LottieAnimationView";
   private String animationName;
   private int animationResId;
   private boolean autoPlay;
   private boolean cacheComposition;
   private LottieComposition composition;
   private LottieTask<LottieComposition> compositionTask;
   private LottieListener<Throwable> failureListener;
   private int fallbackResource;
   private boolean ignoreUnschedule;
   private final LottieListener<LottieComposition> loadedListener = new LottieAnimationView$$ExternalSyntheticLambda0(this);
   private final LottieDrawable lottieDrawable;
   private final Set<LottieOnCompositionLoadedListener> lottieOnCompositionLoadedListeners;
   private final Set<LottieAnimationView.UserActionTaken> userActionsTaken;
   private final LottieListener<Throwable> wrappedFailureListener = new LottieListener<Throwable>(this) {
      final LottieAnimationView this$0;

      {
         this.this$0 = var1;
      }

      public void onResult(Throwable var1) {
         if (this.this$0.fallbackResource != 0) {
            LottieAnimationView var2 = this.this$0;
            var2.setImageResource(var2.fallbackResource);
         }

         LottieListener var3;
         if (this.this$0.failureListener == null) {
            var3 = LottieAnimationView.DEFAULT_FAILURE_LISTENER;
         } else {
            var3 = this.this$0.failureListener;
         }

         var3.onResult(var1);
      }
   };

   public LottieAnimationView(Context var1) {
      super(var1);
      this.fallbackResource = 0;
      this.lottieDrawable = new LottieDrawable();
      this.ignoreUnschedule = false;
      this.autoPlay = false;
      this.cacheComposition = true;
      this.userActionsTaken = new HashSet<>();
      this.lottieOnCompositionLoadedListeners = new HashSet<>();
      this.init(null, R.attr.lottieAnimationViewStyle);
   }

   public LottieAnimationView(Context var1, AttributeSet var2) {
      super(var1, var2);
      this.fallbackResource = 0;
      this.lottieDrawable = new LottieDrawable();
      this.ignoreUnschedule = false;
      this.autoPlay = false;
      this.cacheComposition = true;
      this.userActionsTaken = new HashSet<>();
      this.lottieOnCompositionLoadedListeners = new HashSet<>();
      this.init(var2, R.attr.lottieAnimationViewStyle);
   }

   public LottieAnimationView(Context var1, AttributeSet var2, int var3) {
      super(var1, var2, var3);
      this.fallbackResource = 0;
      this.lottieDrawable = new LottieDrawable();
      this.ignoreUnschedule = false;
      this.autoPlay = false;
      this.cacheComposition = true;
      this.userActionsTaken = new HashSet<>();
      this.lottieOnCompositionLoadedListeners = new HashSet<>();
      this.init(var2, var3);
   }

   private void cancelLoaderTask() {
      LottieTask var1 = this.compositionTask;
      if (var1 != null) {
         var1.removeListener(this.loadedListener);
         this.compositionTask.removeFailureListener(this.wrappedFailureListener);
      }
   }

   private void clearComposition() {
      this.composition = null;
      this.lottieDrawable.clearComposition();
   }

   private LottieTask<LottieComposition> fromAssets(String var1) {
      if (this.isInEditMode()) {
         return new LottieTask<>(new LottieAnimationView$$ExternalSyntheticLambda3(this, var1), true);
      } else {
         LottieTask var2;
         if (this.cacheComposition) {
            var2 = LottieCompositionFactory.fromAsset(this.getContext(), var1);
         } else {
            var2 = LottieCompositionFactory.fromAsset(this.getContext(), var1, null);
         }

         return var2;
      }
   }

   private LottieTask<LottieComposition> fromRawRes(int var1) {
      if (this.isInEditMode()) {
         return new LottieTask<>(new LottieAnimationView$$ExternalSyntheticLambda2(this, var1), true);
      } else {
         LottieTask var2;
         if (this.cacheComposition) {
            var2 = LottieCompositionFactory.fromRawRes(this.getContext(), var1);
         } else {
            var2 = LottieCompositionFactory.fromRawRes(this.getContext(), var1, null);
         }

         return var2;
      }
   }

   private void init(AttributeSet var1, int var2) {
      Context var8 = this.getContext();
      int[] var9 = R.styleable.LottieAnimationView;
      boolean var4 = false;
      TypedArray var10 = var8.obtainStyledAttributes(var1, var9, var2, 0);
      this.cacheComposition = var10.getBoolean(R.styleable.LottieAnimationView_lottie_cacheComposition, true);
      boolean var5 = var10.hasValue(R.styleable.LottieAnimationView_lottie_rawRes);
      boolean var6 = var10.hasValue(R.styleable.LottieAnimationView_lottie_fileName);
      boolean var7 = var10.hasValue(R.styleable.LottieAnimationView_lottie_url);
      if (var5 && var6) {
         throw new IllegalArgumentException("lottie_rawRes and lottie_fileName cannot be used at the same time. Please use only one at once.");
      } else {
         if (var5) {
            var2 = var10.getResourceId(R.styleable.LottieAnimationView_lottie_rawRes, 0);
            if (var2 != 0) {
               this.setAnimation(var2);
            }
         } else if (var6) {
            String var15 = var10.getString(R.styleable.LottieAnimationView_lottie_fileName);
            if (var15 != null) {
               this.setAnimation(var15);
            }
         } else if (var7) {
            String var16 = var10.getString(R.styleable.LottieAnimationView_lottie_url);
            if (var16 != null) {
               this.setAnimationFromUrl(var16);
            }
         }

         this.setFallbackResource(var10.getResourceId(R.styleable.LottieAnimationView_lottie_fallbackRes, 0));
         if (var10.getBoolean(R.styleable.LottieAnimationView_lottie_autoPlay, false)) {
            this.autoPlay = true;
         }

         if (var10.getBoolean(R.styleable.LottieAnimationView_lottie_loop, false)) {
            this.lottieDrawable.setRepeatCount(-1);
         }

         if (var10.hasValue(R.styleable.LottieAnimationView_lottie_repeatMode)) {
            this.setRepeatMode(var10.getInt(R.styleable.LottieAnimationView_lottie_repeatMode, 1));
         }

         if (var10.hasValue(R.styleable.LottieAnimationView_lottie_repeatCount)) {
            this.setRepeatCount(var10.getInt(R.styleable.LottieAnimationView_lottie_repeatCount, -1));
         }

         if (var10.hasValue(R.styleable.LottieAnimationView_lottie_speed)) {
            this.setSpeed(var10.getFloat(R.styleable.LottieAnimationView_lottie_speed, 1.0F));
         }

         if (var10.hasValue(R.styleable.LottieAnimationView_lottie_clipToCompositionBounds)) {
            this.setClipToCompositionBounds(var10.getBoolean(R.styleable.LottieAnimationView_lottie_clipToCompositionBounds, true));
         }

         this.setImageAssetsFolder(var10.getString(R.styleable.LottieAnimationView_lottie_imageAssetsFolder));
         this.setProgress(var10.getFloat(R.styleable.LottieAnimationView_lottie_progress, 0.0F));
         this.enableMergePathsForKitKatAndAbove(var10.getBoolean(R.styleable.LottieAnimationView_lottie_enableMergePathsForKitKatAndAbove, false));
         if (var10.hasValue(R.styleable.LottieAnimationView_lottie_colorFilter)) {
            var2 = var10.getResourceId(R.styleable.LottieAnimationView_lottie_colorFilter, -1);
            SimpleColorFilter var18 = new SimpleColorFilter(AppCompatResources.getColorStateList(this.getContext(), var2).getDefaultColor());
            KeyPath var17 = new KeyPath("**");
            LottieValueCallback var19 = new LottieValueCallback<>(var18);
            this.addValueCallback(var17, LottieProperty.COLOR_FILTER, var19);
         }

         if (var10.hasValue(R.styleable.LottieAnimationView_lottie_renderMode)) {
            int var3 = var10.getInt(R.styleable.LottieAnimationView_lottie_renderMode, RenderMode.AUTOMATIC.ordinal());
            var2 = var3;
            if (var3 >= RenderMode.values().length) {
               var2 = RenderMode.AUTOMATIC.ordinal();
            }

            this.setRenderMode(RenderMode.values()[var2]);
         }

         this.setIgnoreDisabledSystemAnimations(var10.getBoolean(R.styleable.LottieAnimationView_lottie_ignoreDisabledSystemAnimations, false));
         var10.recycle();
         LottieDrawable var11 = this.lottieDrawable;
         if (Utils.getAnimationScale(this.getContext()) != 0.0F) {
            var4 = true;
         }

         var11.setSystemAnimationsAreEnabled(var4);
      }
   }

   private void setCompositionTask(LottieTask<LottieComposition> var1) {
      this.userActionsTaken.add(LottieAnimationView.UserActionTaken.SET_ANIMATION);
      this.clearComposition();
      this.cancelLoaderTask();
      this.compositionTask = var1.addListener(this.loadedListener).addFailureListener(this.wrappedFailureListener);
   }

   private void setLottieDrawable() {
      boolean var1 = this.isAnimating();
      this.setImageDrawable(null);
      this.setImageDrawable(this.lottieDrawable);
      if (var1) {
         this.lottieDrawable.resumeAnimation();
      }
   }

   public void addAnimatorListener(AnimatorListener var1) {
      this.lottieDrawable.addAnimatorListener(var1);
   }

   public void addAnimatorPauseListener(AnimatorPauseListener var1) {
      this.lottieDrawable.addAnimatorPauseListener(var1);
   }

   public void addAnimatorUpdateListener(AnimatorUpdateListener var1) {
      this.lottieDrawable.addAnimatorUpdateListener(var1);
   }

   public boolean addLottieOnCompositionLoadedListener(LottieOnCompositionLoadedListener var1) {
      LottieComposition var2 = this.composition;
      if (var2 != null) {
         var1.onCompositionLoaded(var2);
      }

      return this.lottieOnCompositionLoadedListeners.add(var1);
   }

   public <T> void addValueCallback(KeyPath var1, T var2, LottieValueCallback<T> var3) {
      this.lottieDrawable.addValueCallback(var1, var2, var3);
   }

   public <T> void addValueCallback(KeyPath var1, T var2, SimpleLottieValueCallback<T> var3) {
      this.lottieDrawable.addValueCallback(var1, var2, new LottieValueCallback<T>(this, var3) {
         final LottieAnimationView this$0;
         final SimpleLottieValueCallback val$callback;

         {
            this.this$0 = var1;
            this.val$callback = var2;
         }

         @Override
         public T getValue(LottieFrameInfo<T> var1) {
            return (T)this.val$callback.getValue(var1);
         }
      });
   }

   public void cancelAnimation() {
      this.userActionsTaken.add(LottieAnimationView.UserActionTaken.PLAY_OPTION);
      this.lottieDrawable.cancelAnimation();
   }

   @Deprecated
   public void disableExtraScaleModeInFitXY() {
      this.lottieDrawable.disableExtraScaleModeInFitXY();
   }

   public void enableMergePathsForKitKatAndAbove(boolean var1) {
      this.lottieDrawable.enableMergePathsForKitKatAndAbove(var1);
   }

   public boolean getClipToCompositionBounds() {
      return this.lottieDrawable.getClipToCompositionBounds();
   }

   public LottieComposition getComposition() {
      return this.composition;
   }

   public long getDuration() {
      LottieComposition var3 = this.composition;
      long var1;
      if (var3 != null) {
         var1 = (long)var3.getDuration();
      } else {
         var1 = 0L;
      }

      return var1;
   }

   public int getFrame() {
      return this.lottieDrawable.getFrame();
   }

   public String getImageAssetsFolder() {
      return this.lottieDrawable.getImageAssetsFolder();
   }

   public boolean getMaintainOriginalImageBounds() {
      return this.lottieDrawable.getMaintainOriginalImageBounds();
   }

   public float getMaxFrame() {
      return this.lottieDrawable.getMaxFrame();
   }

   public float getMinFrame() {
      return this.lottieDrawable.getMinFrame();
   }

   public PerformanceTracker getPerformanceTracker() {
      return this.lottieDrawable.getPerformanceTracker();
   }

   public float getProgress() {
      return this.lottieDrawable.getProgress();
   }

   public RenderMode getRenderMode() {
      return this.lottieDrawable.getRenderMode();
   }

   public int getRepeatCount() {
      return this.lottieDrawable.getRepeatCount();
   }

   public int getRepeatMode() {
      return this.lottieDrawable.getRepeatMode();
   }

   public float getSpeed() {
      return this.lottieDrawable.getSpeed();
   }

   public boolean hasMasks() {
      return this.lottieDrawable.hasMasks();
   }

   public boolean hasMatte() {
      return this.lottieDrawable.hasMatte();
   }

   public void invalidate() {
      super.invalidate();
      Drawable var1 = this.getDrawable();
      if (var1 instanceof LottieDrawable && ((LottieDrawable)var1).getRenderMode() == RenderMode.SOFTWARE) {
         this.lottieDrawable.invalidateSelf();
      }
   }

   public void invalidateDrawable(Drawable var1) {
      Drawable var2 = this.getDrawable();
      LottieDrawable var3 = this.lottieDrawable;
      if (var2 == var3) {
         super.invalidateDrawable(var3);
      } else {
         super.invalidateDrawable(var1);
      }
   }

   public boolean isAnimating() {
      return this.lottieDrawable.isAnimating();
   }

   public boolean isMergePathsEnabledForKitKatAndAbove() {
      return this.lottieDrawable.isMergePathsEnabledForKitKatAndAbove();
   }

   @Deprecated
   public void loop(boolean var1) {
      LottieDrawable var3 = this.lottieDrawable;
      byte var2;
      if (var1) {
         var2 = -1;
      } else {
         var2 = 0;
      }

      var3.setRepeatCount(var2);
   }

   protected void onAttachedToWindow() {
      super.onAttachedToWindow();
      if (!this.isInEditMode() && this.autoPlay) {
         this.lottieDrawable.playAnimation();
      }
   }

   protected void onRestoreInstanceState(Parcelable var1) {
      if (!(var1 instanceof LottieAnimationView.SavedState)) {
         super.onRestoreInstanceState(var1);
      } else {
         LottieAnimationView.SavedState var3 = (LottieAnimationView.SavedState)var1;
         super.onRestoreInstanceState(var3.getSuperState());
         this.animationName = var3.animationName;
         if (!this.userActionsTaken.contains(LottieAnimationView.UserActionTaken.SET_ANIMATION) && !TextUtils.isEmpty(this.animationName)) {
            this.setAnimation(this.animationName);
         }

         this.animationResId = var3.animationResId;
         if (!this.userActionsTaken.contains(LottieAnimationView.UserActionTaken.SET_ANIMATION)) {
            int var2 = this.animationResId;
            if (var2 != 0) {
               this.setAnimation(var2);
            }
         }

         if (!this.userActionsTaken.contains(LottieAnimationView.UserActionTaken.SET_PROGRESS)) {
            this.setProgress(var3.progress);
         }

         if (!this.userActionsTaken.contains(LottieAnimationView.UserActionTaken.PLAY_OPTION) && var3.isAnimating) {
            this.playAnimation();
         }

         if (!this.userActionsTaken.contains(LottieAnimationView.UserActionTaken.SET_IMAGE_ASSETS)) {
            this.setImageAssetsFolder(var3.imageAssetsFolder);
         }

         if (!this.userActionsTaken.contains(LottieAnimationView.UserActionTaken.SET_REPEAT_MODE)) {
            this.setRepeatMode(var3.repeatMode);
         }

         if (!this.userActionsTaken.contains(LottieAnimationView.UserActionTaken.SET_REPEAT_COUNT)) {
            this.setRepeatCount(var3.repeatCount);
         }
      }
   }

   protected Parcelable onSaveInstanceState() {
      LottieAnimationView.SavedState var1 = new LottieAnimationView.SavedState(super.onSaveInstanceState());
      var1.animationName = this.animationName;
      var1.animationResId = this.animationResId;
      var1.progress = this.lottieDrawable.getProgress();
      var1.isAnimating = this.lottieDrawable.isAnimatingOrWillAnimateOnVisible();
      var1.imageAssetsFolder = this.lottieDrawable.getImageAssetsFolder();
      var1.repeatMode = this.lottieDrawable.getRepeatMode();
      var1.repeatCount = this.lottieDrawable.getRepeatCount();
      return var1;
   }

   public void pauseAnimation() {
      this.autoPlay = false;
      this.lottieDrawable.pauseAnimation();
   }

   public void playAnimation() {
      this.userActionsTaken.add(LottieAnimationView.UserActionTaken.PLAY_OPTION);
      this.lottieDrawable.playAnimation();
   }

   public void removeAllAnimatorListeners() {
      this.lottieDrawable.removeAllAnimatorListeners();
   }

   public void removeAllLottieOnCompositionLoadedListener() {
      this.lottieOnCompositionLoadedListeners.clear();
   }

   public void removeAllUpdateListeners() {
      this.lottieDrawable.removeAllUpdateListeners();
   }

   public void removeAnimatorListener(AnimatorListener var1) {
      this.lottieDrawable.removeAnimatorListener(var1);
   }

   public void removeAnimatorPauseListener(AnimatorPauseListener var1) {
      this.lottieDrawable.removeAnimatorPauseListener(var1);
   }

   public boolean removeLottieOnCompositionLoadedListener(LottieOnCompositionLoadedListener var1) {
      return this.lottieOnCompositionLoadedListeners.remove(var1);
   }

   public void removeUpdateListener(AnimatorUpdateListener var1) {
      this.lottieDrawable.removeAnimatorUpdateListener(var1);
   }

   public List<KeyPath> resolveKeyPath(KeyPath var1) {
      return this.lottieDrawable.resolveKeyPath(var1);
   }

   public void resumeAnimation() {
      this.userActionsTaken.add(LottieAnimationView.UserActionTaken.PLAY_OPTION);
      this.lottieDrawable.resumeAnimation();
   }

   public void reverseAnimationSpeed() {
      this.lottieDrawable.reverseAnimationSpeed();
   }

   public void setAnimation(int var1) {
      this.animationResId = var1;
      this.animationName = null;
      this.setCompositionTask(this.fromRawRes(var1));
   }

   public void setAnimation(InputStream var1, String var2) {
      this.setCompositionTask(LottieCompositionFactory.fromJsonInputStream(var1, var2));
   }

   public void setAnimation(String var1) {
      this.animationName = var1;
      this.animationResId = 0;
      this.setCompositionTask(this.fromAssets(var1));
   }

   @Deprecated
   public void setAnimationFromJson(String var1) {
      this.setAnimationFromJson(var1, null);
   }

   public void setAnimationFromJson(String var1, String var2) {
      this.setAnimation(new ByteArrayInputStream(var1.getBytes()), var2);
   }

   public void setAnimationFromUrl(String var1) {
      LottieTask var2;
      if (this.cacheComposition) {
         var2 = LottieCompositionFactory.fromUrl(this.getContext(), var1);
      } else {
         var2 = LottieCompositionFactory.fromUrl(this.getContext(), var1, null);
      }

      this.setCompositionTask(var2);
   }

   public void setAnimationFromUrl(String var1, String var2) {
      this.setCompositionTask(LottieCompositionFactory.fromUrl(this.getContext(), var1, var2));
   }

   public void setApplyingOpacityToLayersEnabled(boolean var1) {
      this.lottieDrawable.setApplyingOpacityToLayersEnabled(var1);
   }

   public void setCacheComposition(boolean var1) {
      this.cacheComposition = var1;
   }

   public void setClipToCompositionBounds(boolean var1) {
      this.lottieDrawable.setClipToCompositionBounds(var1);
   }

   public void setComposition(LottieComposition var1) {
      if (L.DBG) {
         String var4 = TAG;
         StringBuilder var3 = new StringBuilder();
         var3.append("Set Composition \n");
         var3.append(var1);
         Log.v(var4, var3.toString());
      }

      this.lottieDrawable.setCallback(this);
      this.composition = var1;
      this.ignoreUnschedule = true;
      boolean var2 = this.lottieDrawable.setComposition(var1);
      this.ignoreUnschedule = false;
      if (this.getDrawable() != this.lottieDrawable || var2) {
         if (!var2) {
            this.setLottieDrawable();
         }

         this.onVisibilityChanged(this, this.getVisibility());
         this.requestLayout();
         Iterator var5 = this.lottieOnCompositionLoadedListeners.iterator();

         while (var5.hasNext()) {
            ((LottieOnCompositionLoadedListener)var5.next()).onCompositionLoaded(var1);
         }
      }
   }

   public void setFailureListener(LottieListener<Throwable> var1) {
      this.failureListener = var1;
   }

   public void setFallbackResource(int var1) {
      this.fallbackResource = var1;
   }

   public void setFontAssetDelegate(FontAssetDelegate var1) {
      this.lottieDrawable.setFontAssetDelegate(var1);
   }

   public void setFrame(int var1) {
      this.lottieDrawable.setFrame(var1);
   }

   public void setIgnoreDisabledSystemAnimations(boolean var1) {
      this.lottieDrawable.setIgnoreDisabledSystemAnimations(var1);
   }

   public void setImageAssetDelegate(ImageAssetDelegate var1) {
      this.lottieDrawable.setImageAssetDelegate(var1);
   }

   public void setImageAssetsFolder(String var1) {
      this.lottieDrawable.setImagesAssetsFolder(var1);
   }

   @Override
   public void setImageBitmap(Bitmap var1) {
      this.cancelLoaderTask();
      super.setImageBitmap(var1);
   }

   @Override
   public void setImageDrawable(Drawable var1) {
      this.cancelLoaderTask();
      super.setImageDrawable(var1);
   }

   @Override
   public void setImageResource(int var1) {
      this.cancelLoaderTask();
      super.setImageResource(var1);
   }

   public void setMaintainOriginalImageBounds(boolean var1) {
      this.lottieDrawable.setMaintainOriginalImageBounds(var1);
   }

   public void setMaxFrame(int var1) {
      this.lottieDrawable.setMaxFrame(var1);
   }

   public void setMaxFrame(String var1) {
      this.lottieDrawable.setMaxFrame(var1);
   }

   public void setMaxProgress(float var1) {
      this.lottieDrawable.setMaxProgress(var1);
   }

   public void setMinAndMaxFrame(int var1, int var2) {
      this.lottieDrawable.setMinAndMaxFrame(var1, var2);
   }

   public void setMinAndMaxFrame(String var1) {
      this.lottieDrawable.setMinAndMaxFrame(var1);
   }

   public void setMinAndMaxFrame(String var1, String var2, boolean var3) {
      this.lottieDrawable.setMinAndMaxFrame(var1, var2, var3);
   }

   public void setMinAndMaxProgress(float var1, float var2) {
      this.lottieDrawable.setMinAndMaxProgress(var1, var2);
   }

   public void setMinFrame(int var1) {
      this.lottieDrawable.setMinFrame(var1);
   }

   public void setMinFrame(String var1) {
      this.lottieDrawable.setMinFrame(var1);
   }

   public void setMinProgress(float var1) {
      this.lottieDrawable.setMinProgress(var1);
   }

   public void setOutlineMasksAndMattes(boolean var1) {
      this.lottieDrawable.setOutlineMasksAndMattes(var1);
   }

   public void setPerformanceTrackingEnabled(boolean var1) {
      this.lottieDrawable.setPerformanceTrackingEnabled(var1);
   }

   public void setProgress(float var1) {
      this.userActionsTaken.add(LottieAnimationView.UserActionTaken.SET_PROGRESS);
      this.lottieDrawable.setProgress(var1);
   }

   public void setRenderMode(RenderMode var1) {
      this.lottieDrawable.setRenderMode(var1);
   }

   public void setRepeatCount(int var1) {
      this.userActionsTaken.add(LottieAnimationView.UserActionTaken.SET_REPEAT_COUNT);
      this.lottieDrawable.setRepeatCount(var1);
   }

   public void setRepeatMode(int var1) {
      this.userActionsTaken.add(LottieAnimationView.UserActionTaken.SET_REPEAT_MODE);
      this.lottieDrawable.setRepeatMode(var1);
   }

   public void setSafeMode(boolean var1) {
      this.lottieDrawable.setSafeMode(var1);
   }

   public void setSpeed(float var1) {
      this.lottieDrawable.setSpeed(var1);
   }

   public void setTextDelegate(TextDelegate var1) {
      this.lottieDrawable.setTextDelegate(var1);
   }

   public void unscheduleDrawable(Drawable var1) {
      label20: {
         if (!this.ignoreUnschedule) {
            LottieDrawable var2 = this.lottieDrawable;
            if (var1 == var2 && var2.isAnimating()) {
               this.pauseAnimation();
               break label20;
            }
         }

         if (!this.ignoreUnschedule && var1 instanceof LottieDrawable) {
            LottieDrawable var3 = (LottieDrawable)var1;
            if (var3.isAnimating()) {
               var3.pauseAnimation();
            }
         }
      }

      super.unscheduleDrawable(var1);
   }

   public Bitmap updateBitmap(String var1, Bitmap var2) {
      return this.lottieDrawable.updateBitmap(var1, var2);
   }

   private static class SavedState extends BaseSavedState {
      public static final Creator<LottieAnimationView.SavedState> CREATOR = new Creator<LottieAnimationView.SavedState>() {
         public LottieAnimationView.SavedState createFromParcel(Parcel var1) {
            return new LottieAnimationView.SavedState(var1);
         }

         public LottieAnimationView.SavedState[] newArray(int var1) {
            return new LottieAnimationView.SavedState[var1];
         }
      };
      String animationName;
      int animationResId;
      String imageAssetsFolder;
      boolean isAnimating;
      float progress;
      int repeatCount;
      int repeatMode;

      private SavedState(Parcel var1) {
         super(var1);
         this.animationName = var1.readString();
         this.progress = var1.readFloat();
         int var2 = var1.readInt();
         boolean var3 = true;
         if (var2 != 1) {
            var3 = false;
         }

         this.isAnimating = var3;
         this.imageAssetsFolder = var1.readString();
         this.repeatMode = var1.readInt();
         this.repeatCount = var1.readInt();
      }

      SavedState(Parcelable var1) {
         super(var1);
      }

      public void writeToParcel(Parcel var1, int var2) {
         super.writeToParcel(var1, var2);
         var1.writeString(this.animationName);
         var1.writeFloat(this.progress);
         var1.writeInt(this.isAnimating);
         var1.writeString(this.imageAssetsFolder);
         var1.writeInt(this.repeatMode);
         var1.writeInt(this.repeatCount);
      }
   }

   private static enum UserActionTaken {
      PLAY_OPTION,
      SET_ANIMATION,
      SET_IMAGE_ASSETS,
      SET_PROGRESS,
      SET_REPEAT_COUNT,
      SET_REPEAT_MODE;
      private static final LottieAnimationView.UserActionTaken[] $VALUES;

      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         LottieAnimationView.UserActionTaken var3 = new LottieAnimationView.UserActionTaken();
         SET_ANIMATION = var3;
         LottieAnimationView.UserActionTaken var0 = new LottieAnimationView.UserActionTaken();
         SET_PROGRESS = var0;
         LottieAnimationView.UserActionTaken var5 = new LottieAnimationView.UserActionTaken();
         SET_REPEAT_MODE = var5;
         LottieAnimationView.UserActionTaken var1 = new LottieAnimationView.UserActionTaken();
         SET_REPEAT_COUNT = var1;
         LottieAnimationView.UserActionTaken var2 = new LottieAnimationView.UserActionTaken();
         SET_IMAGE_ASSETS = var2;
         LottieAnimationView.UserActionTaken var4 = new LottieAnimationView.UserActionTaken();
         PLAY_OPTION = var4;
         $VALUES = new LottieAnimationView.UserActionTaken[]{var3, var0, var5, var1, var2, var4};
      }
   }
}
