package com.airbnb.lottie;

import android.animation.ValueAnimator;
import android.animation.Animator.AnimatorListener;
import android.animation.Animator.AnimatorPauseListener;
import android.animation.ValueAnimator.AnimatorUpdateListener;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.Bitmap.Config;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Drawable.Callback;
import android.os.Build.VERSION;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView;
import com.airbnb.lottie.animation.LPaint;
import com.airbnb.lottie.manager.FontAssetManager;
import com.airbnb.lottie.manager.ImageAssetManager;
import com.airbnb.lottie.model.KeyPath;
import com.airbnb.lottie.model.Marker;
import com.airbnb.lottie.model.layer.CompositionLayer;
import com.airbnb.lottie.parser.LayerParser;
import com.airbnb.lottie.utils.Logger;
import com.airbnb.lottie.utils.LottieValueAnimator;
import com.airbnb.lottie.utils.MiscUtils;
import com.airbnb.lottie.value.LottieFrameInfo;
import com.airbnb.lottie.value.LottieValueCallback;
import com.airbnb.lottie.value.SimpleLottieValueCallback;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

public class LottieDrawable extends Drawable implements Callback, Animatable {
   public static final int INFINITE = -1;
   public static final int RESTART = 1;
   public static final int REVERSE = 2;
   private int alpha;
   private final LottieValueAnimator animator;
   private Rect canvasClipBounds;
   private RectF canvasClipBoundsRectF;
   private boolean clipToCompositionBounds;
   private LottieComposition composition;
   private CompositionLayer compositionLayer;
   private boolean enableMergePaths;
   FontAssetDelegate fontAssetDelegate;
   private FontAssetManager fontAssetManager;
   private boolean ignoreSystemAnimationsDisabled;
   private ImageAssetDelegate imageAssetDelegate;
   private ImageAssetManager imageAssetManager;
   private String imageAssetsFolder;
   private boolean isApplyingOpacityToLayersEnabled;
   private boolean isDirty;
   private final ArrayList<LottieDrawable.LazyCompositionTask> lazyCompositionTasks;
   private boolean maintainOriginalImageBounds;
   private LottieDrawable.OnVisibleAction onVisibleAction;
   private boolean outlineMasksAndMattes;
   private boolean performanceTrackingEnabled;
   private final AnimatorUpdateListener progressUpdateListener;
   private RenderMode renderMode;
   private final Matrix renderingMatrix;
   private boolean safeMode;
   private Bitmap softwareRenderingBitmap;
   private Canvas softwareRenderingCanvas;
   private Rect softwareRenderingDstBoundsRect;
   private RectF softwareRenderingDstBoundsRectF;
   private Matrix softwareRenderingOriginalCanvasMatrix;
   private Matrix softwareRenderingOriginalCanvasMatrixInverse;
   private Paint softwareRenderingPaint;
   private Rect softwareRenderingSrcBoundsRect;
   private RectF softwareRenderingTransformedBounds;
   private boolean systemAnimationsEnabled;
   TextDelegate textDelegate;
   private boolean useSoftwareRendering;

   public LottieDrawable() {
      LottieValueAnimator var2 = new LottieValueAnimator();
      this.animator = var2;
      this.systemAnimationsEnabled = true;
      this.ignoreSystemAnimationsDisabled = false;
      this.safeMode = false;
      this.onVisibleAction = LottieDrawable.OnVisibleAction.NONE;
      this.lazyCompositionTasks = new ArrayList<>();
      AnimatorUpdateListener var1 = new AnimatorUpdateListener(this) {
         final LottieDrawable this$0;

         {
            this.this$0 = var1;
         }

         public void onAnimationUpdate(ValueAnimator var1) {
            if (this.this$0.compositionLayer != null) {
               this.this$0.compositionLayer.setProgress(this.this$0.animator.getAnimatedValueAbsolute());
            }
         }
      };
      this.progressUpdateListener = var1;
      this.maintainOriginalImageBounds = false;
      this.clipToCompositionBounds = true;
      this.alpha = 255;
      this.renderMode = RenderMode.AUTOMATIC;
      this.useSoftwareRendering = false;
      this.renderingMatrix = new Matrix();
      this.isDirty = false;
      var2.addUpdateListener(var1);
   }

   private boolean animationsEnabled() {
      boolean var1;
      if (!this.systemAnimationsEnabled && !this.ignoreSystemAnimationsDisabled) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   private void buildCompositionLayer() {
      LottieComposition var1 = this.composition;
      if (var1 != null) {
         CompositionLayer var2 = new CompositionLayer(this, LayerParser.parse(var1), var1.getLayers(), var1);
         this.compositionLayer = var2;
         if (this.outlineMasksAndMattes) {
            var2.setOutlineMasksAndMattes(true);
         }

         this.compositionLayer.setClipToCompositionBounds(this.clipToCompositionBounds);
      }
   }

   private void computeRenderMode() {
      LottieComposition var1 = this.composition;
      if (var1 != null) {
         this.useSoftwareRendering = this.renderMode.useSoftwareRendering(VERSION.SDK_INT, var1.hasDashPattern(), var1.getMaskAndMatteCount());
      }
   }

   private void convertRect(Rect var1, RectF var2) {
      var2.set((float)var1.left, (float)var1.top, (float)var1.right, (float)var1.bottom);
   }

   private void convertRect(RectF var1, Rect var2) {
      var2.set((int)Math.floor((double)var1.left), (int)Math.floor((double)var1.top), (int)Math.ceil((double)var1.right), (int)Math.ceil((double)var1.bottom));
   }

   private void drawDirectlyToCanvas(Canvas var1) {
      CompositionLayer var6 = this.compositionLayer;
      LottieComposition var4 = this.composition;
      if (var6 != null && var4 != null) {
         this.renderingMatrix.reset();
         Rect var5 = this.getBounds();
         if (!var5.isEmpty()) {
            float var2 = (float)var5.width() / (float)var4.getBounds().width();
            float var3 = (float)var5.height() / (float)var4.getBounds().height();
            this.renderingMatrix.preScale(var2, var3);
         }

         var6.draw(var1, this.renderingMatrix, this.alpha);
      }
   }

   private void ensureSoftwareRenderingBitmap(int var1, int var2) {
      Bitmap var3 = this.softwareRenderingBitmap;
      if (var3 == null || var3.getWidth() < var1 || this.softwareRenderingBitmap.getHeight() < var2) {
         var3 = Bitmap.createBitmap(var1, var2, Config.ARGB_8888);
         this.softwareRenderingBitmap = var3;
         this.softwareRenderingCanvas.setBitmap(var3);
         this.isDirty = true;
      } else if (this.softwareRenderingBitmap.getWidth() > var1 || this.softwareRenderingBitmap.getHeight() > var2) {
         var3 = Bitmap.createBitmap(this.softwareRenderingBitmap, 0, 0, var1, var2);
         this.softwareRenderingBitmap = var3;
         this.softwareRenderingCanvas.setBitmap(var3);
         this.isDirty = true;
      }
   }

   private void ensureSoftwareRenderingObjectsInitialized() {
      if (this.softwareRenderingCanvas == null) {
         this.softwareRenderingCanvas = new Canvas();
         this.softwareRenderingTransformedBounds = new RectF();
         this.softwareRenderingOriginalCanvasMatrix = new Matrix();
         this.softwareRenderingOriginalCanvasMatrixInverse = new Matrix();
         this.canvasClipBounds = new Rect();
         this.canvasClipBoundsRectF = new RectF();
         this.softwareRenderingPaint = new LPaint();
         this.softwareRenderingSrcBoundsRect = new Rect();
         this.softwareRenderingDstBoundsRect = new Rect();
         this.softwareRenderingDstBoundsRectF = new RectF();
      }
   }

   private Context getContext() {
      Callback var1 = this.getCallback();
      if (var1 == null) {
         return null;
      } else {
         return var1 instanceof View ? ((View)var1).getContext() : null;
      }
   }

   private FontAssetManager getFontAssetManager() {
      if (this.getCallback() == null) {
         return null;
      } else {
         if (this.fontAssetManager == null) {
            this.fontAssetManager = new FontAssetManager(this.getCallback(), this.fontAssetDelegate);
         }

         return this.fontAssetManager;
      }
   }

   private ImageAssetManager getImageAssetManager() {
      if (this.getCallback() == null) {
         return null;
      } else {
         ImageAssetManager var1 = this.imageAssetManager;
         if (var1 != null && !var1.hasSameContext(this.getContext())) {
            this.imageAssetManager = null;
         }

         if (this.imageAssetManager == null) {
            this.imageAssetManager = new ImageAssetManager(this.getCallback(), this.imageAssetsFolder, this.imageAssetDelegate, this.composition.getImages());
         }

         return this.imageAssetManager;
      }
   }

   private boolean ignoreCanvasClipBounds() {
      Callback var1 = this.getCallback();
      if (!(var1 instanceof View)) {
         return false;
      } else {
         ViewParent var2 = ((View)var1).getParent();
         return VERSION.SDK_INT >= 18 && var2 instanceof ViewGroup ? ((ViewGroup)var2).getClipChildren() ^ true : false;
      }
   }

   private void renderAndDrawAsBitmap(Canvas var1, CompositionLayer var2) {
      if (this.composition != null && var2 != null) {
         this.ensureSoftwareRenderingObjectsInitialized();
         var1.getMatrix(this.softwareRenderingOriginalCanvasMatrix);
         var1.getClipBounds(this.canvasClipBounds);
         this.convertRect(this.canvasClipBounds, this.canvasClipBoundsRectF);
         this.softwareRenderingOriginalCanvasMatrix.mapRect(this.canvasClipBoundsRectF);
         this.convertRect(this.canvasClipBoundsRectF, this.canvasClipBounds);
         if (this.clipToCompositionBounds) {
            this.softwareRenderingTransformedBounds.set(0.0F, 0.0F, (float)this.getIntrinsicWidth(), (float)this.getIntrinsicHeight());
         } else {
            var2.getBounds(this.softwareRenderingTransformedBounds, null, false);
         }

         this.softwareRenderingOriginalCanvasMatrix.mapRect(this.softwareRenderingTransformedBounds);
         Rect var7 = this.getBounds();
         float var4 = (float)var7.width() / (float)this.getIntrinsicWidth();
         float var3 = (float)var7.height() / (float)this.getIntrinsicHeight();
         this.scaleRect(this.softwareRenderingTransformedBounds, var4, var3);
         if (!this.ignoreCanvasClipBounds()) {
            this.softwareRenderingTransformedBounds
               .intersect(
                  (float)this.canvasClipBounds.left, (float)this.canvasClipBounds.top, (float)this.canvasClipBounds.right, (float)this.canvasClipBounds.bottom
               );
         }

         int var6 = (int)Math.ceil((double)this.softwareRenderingTransformedBounds.width());
         int var5 = (int)Math.ceil((double)this.softwareRenderingTransformedBounds.height());
         if (var6 != 0 && var5 != 0) {
            this.ensureSoftwareRenderingBitmap(var6, var5);
            if (this.isDirty) {
               this.renderingMatrix.set(this.softwareRenderingOriginalCanvasMatrix);
               this.renderingMatrix.preScale(var4, var3);
               this.renderingMatrix.postTranslate(-this.softwareRenderingTransformedBounds.left, -this.softwareRenderingTransformedBounds.top);
               this.softwareRenderingBitmap.eraseColor(0);
               var2.draw(this.softwareRenderingCanvas, this.renderingMatrix, this.alpha);
               this.softwareRenderingOriginalCanvasMatrix.invert(this.softwareRenderingOriginalCanvasMatrixInverse);
               this.softwareRenderingOriginalCanvasMatrixInverse.mapRect(this.softwareRenderingDstBoundsRectF, this.softwareRenderingTransformedBounds);
               this.convertRect(this.softwareRenderingDstBoundsRectF, this.softwareRenderingDstBoundsRect);
            }

            this.softwareRenderingSrcBoundsRect.set(0, 0, var6, var5);
            var1.drawBitmap(this.softwareRenderingBitmap, this.softwareRenderingSrcBoundsRect, this.softwareRenderingDstBoundsRect, this.softwareRenderingPaint);
         }
      }
   }

   private void scaleRect(RectF var1, float var2, float var3) {
      var1.set(var1.left * var2, var1.top * var3, var1.right * var2, var1.bottom * var3);
   }

   public void addAnimatorListener(AnimatorListener var1) {
      this.animator.addListener(var1);
   }

   public void addAnimatorPauseListener(AnimatorPauseListener var1) {
      this.animator.addPauseListener(var1);
   }

   public void addAnimatorUpdateListener(AnimatorUpdateListener var1) {
      this.animator.addUpdateListener(var1);
   }

   public <T> void addValueCallback(KeyPath var1, T var2, LottieValueCallback<T> var3) {
      if (this.compositionLayer == null) {
         this.lazyCompositionTasks.add(new LottieDrawable$$ExternalSyntheticLambda1(this, var1, var2, var3));
      } else {
         KeyPath var5 = KeyPath.COMPOSITION;
         boolean var4 = true;
         if (var1 == var5) {
            this.compositionLayer.addValueCallback(var2, var3);
         } else if (var1.getResolvedElement() != null) {
            var1.getResolvedElement().addValueCallback(var2, var3);
         } else {
            List var6 = this.resolveKeyPath(var1);

            for (int var7 = 0; var7 < var6.size(); var7++) {
               ((KeyPath)var6.get(var7)).getResolvedElement().addValueCallback(var2, var3);
            }

            var4 = true ^ var6.isEmpty();
         }

         if (var4) {
            this.invalidateSelf();
            if (var2 == LottieProperty.TIME_REMAP) {
               this.setProgress(this.getProgress());
            }
         }
      }
   }

   public <T> void addValueCallback(KeyPath var1, T var2, SimpleLottieValueCallback<T> var3) {
      this.addValueCallback(var1, var2, new LottieValueCallback<T>(this, var3) {
         final LottieDrawable this$0;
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
      this.lazyCompositionTasks.clear();
      this.animator.cancel();
      if (!this.isVisible()) {
         this.onVisibleAction = LottieDrawable.OnVisibleAction.NONE;
      }
   }

   public void clearComposition() {
      if (this.animator.isRunning()) {
         this.animator.cancel();
         if (!this.isVisible()) {
            this.onVisibleAction = LottieDrawable.OnVisibleAction.NONE;
         }
      }

      this.composition = null;
      this.compositionLayer = null;
      this.imageAssetManager = null;
      this.animator.clearComposition();
      this.invalidateSelf();
   }

   @Deprecated
   public void disableExtraScaleModeInFitXY() {
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void draw(Canvas var1) {
      L.beginSection("Drawable#draw");
      if (this.safeMode) {
         label30:
         try {
            if (this.useSoftwareRendering) {
               this.renderAndDrawAsBitmap(var1, this.compositionLayer);
            } else {
               this.drawDirectlyToCanvas(var1);
            }
         } catch (Throwable var3) {
            Logger.error("Lottie crashed in draw!", var3);
            break label30;
         }
      } else if (this.useSoftwareRendering) {
         this.renderAndDrawAsBitmap(var1, this.compositionLayer);
      } else {
         this.drawDirectlyToCanvas(var1);
      }

      this.isDirty = false;
      L.endSection("Drawable#draw");
   }

   public void draw(Canvas var1, Matrix var2) {
      CompositionLayer var4 = this.compositionLayer;
      LottieComposition var3 = this.composition;
      if (var4 != null && var3 != null) {
         if (this.useSoftwareRendering) {
            var1.save();
            var1.concat(var2);
            this.renderAndDrawAsBitmap(var1, var4);
            var1.restore();
         } else {
            var4.draw(var1, var2, this.alpha);
         }

         this.isDirty = false;
      }
   }

   public void enableMergePathsForKitKatAndAbove(boolean var1) {
      if (this.enableMergePaths != var1) {
         if (VERSION.SDK_INT < 19) {
            Logger.warning("Merge paths are not supported pre-Kit Kat.");
         } else {
            this.enableMergePaths = var1;
            if (this.composition != null) {
               this.buildCompositionLayer();
            }
         }
      }
   }

   public boolean enableMergePathsForKitKatAndAbove() {
      return this.enableMergePaths;
   }

   public void endAnimation() {
      this.lazyCompositionTasks.clear();
      this.animator.endAnimation();
      if (!this.isVisible()) {
         this.onVisibleAction = LottieDrawable.OnVisibleAction.NONE;
      }
   }

   public int getAlpha() {
      return this.alpha;
   }

   public Bitmap getBitmapForId(String var1) {
      ImageAssetManager var2 = this.getImageAssetManager();
      return var2 != null ? var2.bitmapForId(var1) : null;
   }

   public boolean getClipToCompositionBounds() {
      return this.clipToCompositionBounds;
   }

   public LottieComposition getComposition() {
      return this.composition;
   }

   public int getFrame() {
      return (int)this.animator.getFrame();
   }

   @Deprecated
   public Bitmap getImageAsset(String var1) {
      ImageAssetManager var2 = this.getImageAssetManager();
      if (var2 != null) {
         return var2.bitmapForId(var1);
      } else {
         LottieComposition var4 = this.composition;
         LottieImageAsset var3;
         if (var4 == null) {
            var3 = null;
         } else {
            var3 = var4.getImages().get(var1);
         }

         return var3 != null ? var3.getBitmap() : null;
      }
   }

   public String getImageAssetsFolder() {
      return this.imageAssetsFolder;
   }

   public int getIntrinsicHeight() {
      LottieComposition var2 = this.composition;
      int var1;
      if (var2 == null) {
         var1 = -1;
      } else {
         var1 = var2.getBounds().height();
      }

      return var1;
   }

   public int getIntrinsicWidth() {
      LottieComposition var2 = this.composition;
      int var1;
      if (var2 == null) {
         var1 = -1;
      } else {
         var1 = var2.getBounds().width();
      }

      return var1;
   }

   public LottieImageAsset getLottieImageAssetForId(String var1) {
      LottieComposition var2 = this.composition;
      return var2 == null ? null : var2.getImages().get(var1);
   }

   public boolean getMaintainOriginalImageBounds() {
      return this.maintainOriginalImageBounds;
   }

   public float getMaxFrame() {
      return this.animator.getMaxFrame();
   }

   public float getMinFrame() {
      return this.animator.getMinFrame();
   }

   public int getOpacity() {
      return -3;
   }

   public PerformanceTracker getPerformanceTracker() {
      LottieComposition var1 = this.composition;
      return var1 != null ? var1.getPerformanceTracker() : null;
   }

   public float getProgress() {
      return this.animator.getAnimatedValueAbsolute();
   }

   public RenderMode getRenderMode() {
      RenderMode var1;
      if (this.useSoftwareRendering) {
         var1 = RenderMode.SOFTWARE;
      } else {
         var1 = RenderMode.HARDWARE;
      }

      return var1;
   }

   public int getRepeatCount() {
      return this.animator.getRepeatCount();
   }

   public int getRepeatMode() {
      return this.animator.getRepeatMode();
   }

   public float getSpeed() {
      return this.animator.getSpeed();
   }

   public TextDelegate getTextDelegate() {
      return this.textDelegate;
   }

   public Typeface getTypeface(String var1, String var2) {
      FontAssetManager var3 = this.getFontAssetManager();
      return var3 != null ? var3.getTypeface(var1, var2) : null;
   }

   public boolean hasMasks() {
      CompositionLayer var2 = this.compositionLayer;
      boolean var1;
      if (var2 != null && var2.hasMasks()) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public boolean hasMatte() {
      CompositionLayer var2 = this.compositionLayer;
      boolean var1;
      if (var2 != null && var2.hasMatte()) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public void invalidateDrawable(Drawable var1) {
      Callback var2 = this.getCallback();
      if (var2 != null) {
         var2.invalidateDrawable(this);
      }
   }

   public void invalidateSelf() {
      if (!this.isDirty) {
         this.isDirty = true;
         Callback var1 = this.getCallback();
         if (var1 != null) {
            var1.invalidateDrawable(this);
         }
      }
   }

   public boolean isAnimating() {
      LottieValueAnimator var1 = this.animator;
      return var1 == null ? false : var1.isRunning();
   }

   boolean isAnimatingOrWillAnimateOnVisible() {
      if (this.isVisible()) {
         return this.animator.isRunning();
      } else {
         boolean var1;
         if (this.onVisibleAction != LottieDrawable.OnVisibleAction.PLAY && this.onVisibleAction != LottieDrawable.OnVisibleAction.RESUME) {
            var1 = false;
         } else {
            var1 = true;
         }

         return var1;
      }
   }

   public boolean isApplyingOpacityToLayersEnabled() {
      return this.isApplyingOpacityToLayersEnabled;
   }

   public boolean isLooping() {
      boolean var1;
      if (this.animator.getRepeatCount() == -1) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public boolean isMergePathsEnabledForKitKatAndAbove() {
      return this.enableMergePaths;
   }

   public boolean isRunning() {
      return this.isAnimating();
   }

   @Deprecated
   public void loop(boolean var1) {
      LottieValueAnimator var3 = this.animator;
      byte var2;
      if (var1) {
         var2 = -1;
      } else {
         var2 = 0;
      }

      var3.setRepeatCount(var2);
   }

   public void pauseAnimation() {
      this.lazyCompositionTasks.clear();
      this.animator.pauseAnimation();
      if (!this.isVisible()) {
         this.onVisibleAction = LottieDrawable.OnVisibleAction.NONE;
      }
   }

   public void playAnimation() {
      if (this.compositionLayer == null) {
         this.lazyCompositionTasks.add(new LottieDrawable$$ExternalSyntheticLambda0(this));
      } else {
         this.computeRenderMode();
         if (this.animationsEnabled() || this.getRepeatCount() == 0) {
            if (this.isVisible()) {
               this.animator.playAnimation();
            } else {
               this.onVisibleAction = LottieDrawable.OnVisibleAction.PLAY;
            }
         }

         if (!this.animationsEnabled()) {
            float var1;
            if (this.getSpeed() < 0.0F) {
               var1 = this.getMinFrame();
            } else {
               var1 = this.getMaxFrame();
            }

            this.setFrame((int)var1);
            this.animator.endAnimation();
            if (!this.isVisible()) {
               this.onVisibleAction = LottieDrawable.OnVisibleAction.NONE;
            }
         }
      }
   }

   public void removeAllAnimatorListeners() {
      this.animator.removeAllListeners();
   }

   public void removeAllUpdateListeners() {
      this.animator.removeAllUpdateListeners();
      this.animator.addUpdateListener(this.progressUpdateListener);
   }

   public void removeAnimatorListener(AnimatorListener var1) {
      this.animator.removeListener(var1);
   }

   public void removeAnimatorPauseListener(AnimatorPauseListener var1) {
      this.animator.removePauseListener(var1);
   }

   public void removeAnimatorUpdateListener(AnimatorUpdateListener var1) {
      this.animator.removeUpdateListener(var1);
   }

   public List<KeyPath> resolveKeyPath(KeyPath var1) {
      if (this.compositionLayer == null) {
         Logger.warning("Cannot resolve KeyPath. Composition is not set yet.");
         return Collections.emptyList();
      } else {
         ArrayList var2 = new ArrayList();
         this.compositionLayer.resolveKeyPath(var1, 0, var2, new KeyPath());
         return var2;
      }
   }

   public void resumeAnimation() {
      if (this.compositionLayer == null) {
         this.lazyCompositionTasks.add(new LottieDrawable$$ExternalSyntheticLambda6(this));
      } else {
         this.computeRenderMode();
         if (this.animationsEnabled() || this.getRepeatCount() == 0) {
            if (this.isVisible()) {
               this.animator.resumeAnimation();
            } else {
               this.onVisibleAction = LottieDrawable.OnVisibleAction.RESUME;
            }
         }

         if (!this.animationsEnabled()) {
            float var1;
            if (this.getSpeed() < 0.0F) {
               var1 = this.getMinFrame();
            } else {
               var1 = this.getMaxFrame();
            }

            this.setFrame((int)var1);
            this.animator.endAnimation();
            if (!this.isVisible()) {
               this.onVisibleAction = LottieDrawable.OnVisibleAction.NONE;
            }
         }
      }
   }

   public void reverseAnimationSpeed() {
      this.animator.reverseAnimationSpeed();
   }

   public void scheduleDrawable(Drawable var1, Runnable var2, long var3) {
      Callback var5 = this.getCallback();
      if (var5 != null) {
         var5.scheduleDrawable(this, var2, var3);
      }
   }

   public void setAlpha(int var1) {
      this.alpha = var1;
      this.invalidateSelf();
   }

   public void setApplyingOpacityToLayersEnabled(boolean var1) {
      this.isApplyingOpacityToLayersEnabled = var1;
   }

   public void setClipToCompositionBounds(boolean var1) {
      if (var1 != this.clipToCompositionBounds) {
         this.clipToCompositionBounds = var1;
         CompositionLayer var2 = this.compositionLayer;
         if (var2 != null) {
            var2.setClipToCompositionBounds(var1);
         }

         this.invalidateSelf();
      }
   }

   public void setColorFilter(ColorFilter var1) {
      Logger.warning("Use addColorFilter instead.");
   }

   public boolean setComposition(LottieComposition var1) {
      if (this.composition == var1) {
         return false;
      } else {
         this.isDirty = true;
         this.clearComposition();
         this.composition = var1;
         this.buildCompositionLayer();
         this.animator.setComposition(var1);
         this.setProgress(this.animator.getAnimatedFraction());

         for (Iterator var2 = new ArrayList<>(this.lazyCompositionTasks).iterator(); var2.hasNext(); var2.remove()) {
            LottieDrawable.LazyCompositionTask var3 = (LottieDrawable.LazyCompositionTask)var2.next();
            if (var3 != null) {
               var3.run(var1);
            }
         }

         this.lazyCompositionTasks.clear();
         var1.setPerformanceTrackingEnabled(this.performanceTrackingEnabled);
         this.computeRenderMode();
         Callback var4 = this.getCallback();
         if (var4 instanceof ImageView) {
            ImageView var5 = (ImageView)var4;
            var5.setImageDrawable(null);
            var5.setImageDrawable(this);
         }

         return true;
      }
   }

   public void setFontAssetDelegate(FontAssetDelegate var1) {
      this.fontAssetDelegate = var1;
      FontAssetManager var2 = this.fontAssetManager;
      if (var2 != null) {
         var2.setDelegate(var1);
      }
   }

   public void setFrame(int var1) {
      if (this.composition == null) {
         this.lazyCompositionTasks.add(new LottieDrawable$$ExternalSyntheticLambda11(this, var1));
      } else {
         this.animator.setFrame((float)var1);
      }
   }

   public void setIgnoreDisabledSystemAnimations(boolean var1) {
      this.ignoreSystemAnimationsDisabled = var1;
   }

   public void setImageAssetDelegate(ImageAssetDelegate var1) {
      this.imageAssetDelegate = var1;
      ImageAssetManager var2 = this.imageAssetManager;
      if (var2 != null) {
         var2.setDelegate(var1);
      }
   }

   public void setImagesAssetsFolder(String var1) {
      this.imageAssetsFolder = var1;
   }

   public void setMaintainOriginalImageBounds(boolean var1) {
      this.maintainOriginalImageBounds = var1;
   }

   public void setMaxFrame(int var1) {
      if (this.composition == null) {
         this.lazyCompositionTasks.add(new LottieDrawable$$ExternalSyntheticLambda12(this, var1));
      } else {
         this.animator.setMaxFrame((float)var1 + 0.99F);
      }
   }

   public void setMaxFrame(String var1) {
      LottieComposition var2 = this.composition;
      if (var2 == null) {
         this.lazyCompositionTasks.add(new LottieDrawable$$ExternalSyntheticLambda2(this, var1));
      } else {
         Marker var3 = var2.getMarker(var1);
         if (var3 != null) {
            this.setMaxFrame((int)(var3.startFrame + var3.durationFrames));
         } else {
            StringBuilder var4 = new StringBuilder();
            var4.append("Cannot find marker with name ");
            var4.append(var1);
            var4.append(".");
            throw new IllegalArgumentException(var4.toString());
         }
      }
   }

   public void setMaxProgress(float var1) {
      LottieComposition var2 = this.composition;
      if (var2 == null) {
         this.lazyCompositionTasks.add(new LottieDrawable$$ExternalSyntheticLambda7(this, var1));
      } else {
         this.setMaxFrame((int)MiscUtils.lerp(var2.getStartFrame(), this.composition.getEndFrame(), var1));
      }
   }

   public void setMinAndMaxFrame(int var1, int var2) {
      if (this.composition == null) {
         this.lazyCompositionTasks.add(new LottieDrawable$$ExternalSyntheticLambda14(this, var1, var2));
      } else {
         this.animator.setMinAndMaxFrames((float)var1, (float)var2 + 0.99F);
      }
   }

   public void setMinAndMaxFrame(String var1) {
      LottieComposition var3 = this.composition;
      if (var3 == null) {
         this.lazyCompositionTasks.add(new LottieDrawable$$ExternalSyntheticLambda3(this, var1));
      } else {
         Marker var4 = var3.getMarker(var1);
         if (var4 != null) {
            int var2 = (int)var4.startFrame;
            this.setMinAndMaxFrame(var2, (int)var4.durationFrames + var2);
         } else {
            StringBuilder var5 = new StringBuilder();
            var5.append("Cannot find marker with name ");
            var5.append(var1);
            var5.append(".");
            throw new IllegalArgumentException(var5.toString());
         }
      }
   }

   public void setMinAndMaxFrame(String var1, String var2, boolean var3) {
      LottieComposition var7 = this.composition;
      if (var7 == null) {
         this.lazyCompositionTasks.add(new LottieDrawable$$ExternalSyntheticLambda5(this, var1, var2, var3));
      } else {
         Marker var11 = var7.getMarker(var1);
         if (var11 != null) {
            int var6 = (int)var11.startFrame;
            Marker var8 = this.composition.getMarker(var2);
            if (var8 != null) {
               float var5 = var8.startFrame;
               float var4;
               if (var3) {
                  var4 = 1.0F;
               } else {
                  var4 = 0.0F;
               }

               this.setMinAndMaxFrame(var6, (int)(var5 + var4));
            } else {
               StringBuilder var9 = new StringBuilder();
               var9.append("Cannot find marker with name ");
               var9.append(var2);
               var9.append(".");
               throw new IllegalArgumentException(var9.toString());
            }
         } else {
            StringBuilder var10 = new StringBuilder();
            var10.append("Cannot find marker with name ");
            var10.append(var1);
            var10.append(".");
            throw new IllegalArgumentException(var10.toString());
         }
      }
   }

   public void setMinAndMaxProgress(float var1, float var2) {
      LottieComposition var3 = this.composition;
      if (var3 == null) {
         this.lazyCompositionTasks.add(new LottieDrawable$$ExternalSyntheticLambda10(this, var1, var2));
      } else {
         this.setMinAndMaxFrame(
            (int)MiscUtils.lerp(var3.getStartFrame(), this.composition.getEndFrame(), var1),
            (int)MiscUtils.lerp(this.composition.getStartFrame(), this.composition.getEndFrame(), var2)
         );
      }
   }

   public void setMinFrame(int var1) {
      if (this.composition == null) {
         this.lazyCompositionTasks.add(new LottieDrawable$$ExternalSyntheticLambda13(this, var1));
      } else {
         this.animator.setMinFrame(var1);
      }
   }

   public void setMinFrame(String var1) {
      LottieComposition var2 = this.composition;
      if (var2 == null) {
         this.lazyCompositionTasks.add(new LottieDrawable$$ExternalSyntheticLambda4(this, var1));
      } else {
         Marker var3 = var2.getMarker(var1);
         if (var3 != null) {
            this.setMinFrame((int)var3.startFrame);
         } else {
            StringBuilder var4 = new StringBuilder();
            var4.append("Cannot find marker with name ");
            var4.append(var1);
            var4.append(".");
            throw new IllegalArgumentException(var4.toString());
         }
      }
   }

   public void setMinProgress(float var1) {
      LottieComposition var2 = this.composition;
      if (var2 == null) {
         this.lazyCompositionTasks.add(new LottieDrawable$$ExternalSyntheticLambda8(this, var1));
      } else {
         this.setMinFrame((int)MiscUtils.lerp(var2.getStartFrame(), this.composition.getEndFrame(), var1));
      }
   }

   public void setOutlineMasksAndMattes(boolean var1) {
      if (this.outlineMasksAndMattes != var1) {
         this.outlineMasksAndMattes = var1;
         CompositionLayer var2 = this.compositionLayer;
         if (var2 != null) {
            var2.setOutlineMasksAndMattes(var1);
         }
      }
   }

   public void setPerformanceTrackingEnabled(boolean var1) {
      this.performanceTrackingEnabled = var1;
      LottieComposition var2 = this.composition;
      if (var2 != null) {
         var2.setPerformanceTrackingEnabled(var1);
      }
   }

   public void setProgress(float var1) {
      if (this.composition == null) {
         this.lazyCompositionTasks.add(new LottieDrawable$$ExternalSyntheticLambda9(this, var1));
      } else {
         L.beginSection("Drawable#setProgress");
         this.animator.setFrame(this.composition.getFrameForProgress(var1));
         L.endSection("Drawable#setProgress");
      }
   }

   public void setRenderMode(RenderMode var1) {
      this.renderMode = var1;
      this.computeRenderMode();
   }

   public void setRepeatCount(int var1) {
      this.animator.setRepeatCount(var1);
   }

   public void setRepeatMode(int var1) {
      this.animator.setRepeatMode(var1);
   }

   public void setSafeMode(boolean var1) {
      this.safeMode = var1;
   }

   public void setSpeed(float var1) {
      this.animator.setSpeed(var1);
   }

   void setSystemAnimationsAreEnabled(Boolean var1) {
      this.systemAnimationsEnabled = var1;
   }

   public void setTextDelegate(TextDelegate var1) {
      this.textDelegate = var1;
   }

   public boolean setVisible(boolean var1, boolean var2) {
      boolean var3 = this.isVisible();
      var2 = super.setVisible(var1, var2);
      if (var1) {
         if (this.onVisibleAction == LottieDrawable.OnVisibleAction.PLAY) {
            this.playAnimation();
         } else if (this.onVisibleAction == LottieDrawable.OnVisibleAction.RESUME) {
            this.resumeAnimation();
         }
      } else if (this.animator.isRunning()) {
         this.pauseAnimation();
         this.onVisibleAction = LottieDrawable.OnVisibleAction.RESUME;
      } else if (!(var3 ^ true)) {
         this.onVisibleAction = LottieDrawable.OnVisibleAction.NONE;
      }

      return var2;
   }

   public void start() {
      Callback var1 = this.getCallback();
      if (var1 instanceof View && !((View)var1).isInEditMode()) {
         this.playAnimation();
      }
   }

   public void stop() {
      this.endAnimation();
   }

   public void unscheduleDrawable(Drawable var1, Runnable var2) {
      Callback var3 = this.getCallback();
      if (var3 != null) {
         var3.unscheduleDrawable(this, var2);
      }
   }

   public Bitmap updateBitmap(String var1, Bitmap var2) {
      ImageAssetManager var3 = this.getImageAssetManager();
      if (var3 == null) {
         Logger.warning("Cannot update bitmap. Most likely the drawable is not added to a View which prevents Lottie from getting a Context.");
         return null;
      } else {
         Bitmap var4 = var3.updateBitmap(var1, var2);
         this.invalidateSelf();
         return var4;
      }
   }

   public boolean useTextGlyphs() {
      boolean var1;
      if (this.textDelegate == null && this.composition.getCharacters().size() > 0) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   private interface LazyCompositionTask {
      void run(LottieComposition var1);
   }

   private static enum OnVisibleAction {
      NONE,
      PLAY,
      RESUME;
      private static final LottieDrawable.OnVisibleAction[] $VALUES;

      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         LottieDrawable.OnVisibleAction var2 = new LottieDrawable.OnVisibleAction();
         NONE = var2;
         LottieDrawable.OnVisibleAction var1 = new LottieDrawable.OnVisibleAction();
         PLAY = var1;
         LottieDrawable.OnVisibleAction var0 = new LottieDrawable.OnVisibleAction();
         RESUME = var0;
         $VALUES = new LottieDrawable.OnVisibleAction[]{var2, var1, var0};
      }
   }

   @Retention(RetentionPolicy.SOURCE)
   public @interface RepeatMode {
   }
}
