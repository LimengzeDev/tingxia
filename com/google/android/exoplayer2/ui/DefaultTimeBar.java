package com.google.android.exoplayer2.ui;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import android.view.View.MeasureSpec;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityNodeInfo.AccessibilityAction;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import java.util.Collections;
import java.util.Formatter;
import java.util.Iterator;
import java.util.Locale;
import java.util.concurrent.CopyOnWriteArraySet;

public class DefaultTimeBar extends View implements TimeBar {
   private static final String ACCESSIBILITY_CLASS_NAME = "android.widget.SeekBar";
   public static final int BAR_GRAVITY_BOTTOM = 1;
   public static final int BAR_GRAVITY_CENTER = 0;
   public static final int DEFAULT_AD_MARKER_COLOR = -1291845888;
   public static final int DEFAULT_AD_MARKER_WIDTH_DP = 4;
   public static final int DEFAULT_BAR_HEIGHT_DP = 4;
   public static final int DEFAULT_BUFFERED_COLOR = -855638017;
   private static final int DEFAULT_INCREMENT_COUNT = 20;
   public static final int DEFAULT_PLAYED_AD_MARKER_COLOR = 872414976;
   public static final int DEFAULT_PLAYED_COLOR = -1;
   public static final int DEFAULT_SCRUBBER_COLOR = -1;
   public static final int DEFAULT_SCRUBBER_DISABLED_SIZE_DP = 0;
   public static final int DEFAULT_SCRUBBER_DRAGGED_SIZE_DP = 16;
   public static final int DEFAULT_SCRUBBER_ENABLED_SIZE_DP = 12;
   public static final int DEFAULT_TOUCH_TARGET_HEIGHT_DP = 26;
   public static final int DEFAULT_UNPLAYED_COLOR = 872415231;
   private static final int FINE_SCRUB_RATIO = 3;
   private static final int FINE_SCRUB_Y_THRESHOLD_DP = -50;
   private static final float HIDDEN_SCRUBBER_SCALE = 0.0F;
   private static final float SHOWN_SCRUBBER_SCALE = 1.0F;
   private static final long STOP_SCRUBBING_TIMEOUT_MS = 1000L;
   private int adGroupCount;
   private long[] adGroupTimesMs;
   private final Paint adMarkerPaint;
   private final int adMarkerWidth;
   private final int barGravity;
   private final int barHeight;
   private final Rect bufferedBar;
   private final Paint bufferedPaint;
   private long bufferedPosition;
   private final float density;
   private long duration;
   private final int fineScrubYThreshold;
   private final StringBuilder formatBuilder;
   private final Formatter formatter;
   private int keyCountIncrement;
   private long keyTimeIncrement;
   private int lastCoarseScrubXPosition;
   private Rect lastExclusionRectangle;
   private final CopyOnWriteArraySet<TimeBar.OnScrubListener> listeners;
   private boolean[] playedAdGroups;
   private final Paint playedAdMarkerPaint;
   private final Paint playedPaint;
   private long position;
   private final Rect progressBar;
   private long scrubPosition;
   private final Rect scrubberBar;
   private final int scrubberDisabledSize;
   private final int scrubberDraggedSize;
   private final Drawable scrubberDrawable;
   private final int scrubberEnabledSize;
   private final int scrubberPadding;
   private boolean scrubberPaddingDisabled;
   private final Paint scrubberPaint;
   private float scrubberScale;
   private ValueAnimator scrubberScalingAnimator;
   private boolean scrubbing;
   private final Rect seekBounds = new Rect();
   private final Runnable stopScrubbingRunnable;
   private final Point touchPosition;
   private final int touchTargetHeight;
   private final Paint unplayedPaint;

   public DefaultTimeBar(Context var1) {
      this(var1, null);
   }

   public DefaultTimeBar(Context var1, AttributeSet var2) {
      this(var1, var2, 0);
   }

   public DefaultTimeBar(Context var1, AttributeSet var2, int var3) {
      this(var1, var2, var3, var2);
   }

   public DefaultTimeBar(Context var1, AttributeSet var2, int var3, AttributeSet var4) {
      this(var1, var2, var3, var4, 0);
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public DefaultTimeBar(Context var1, AttributeSet var2, int var3, AttributeSet var4, int var5) {
      super(var1, var2, var3);
      this.progressBar = new Rect();
      this.bufferedBar = new Rect();
      this.scrubberBar = new Rect();
      Paint var17 = new Paint();
      this.playedPaint = var17;
      Paint var16 = new Paint();
      this.bufferedPaint = var16;
      Paint var34 = new Paint();
      this.unplayedPaint = var34;
      Paint var14 = new Paint();
      this.adMarkerPaint = var14;
      Paint var15 = new Paint();
      this.playedAdMarkerPaint = var15;
      Paint var13 = new Paint();
      this.scrubberPaint = var13;
      var13.setAntiAlias(true);
      this.listeners = new CopyOnWriteArraySet<>();
      this.touchPosition = new Point();
      float var6 = var1.getResources().getDisplayMetrics().density;
      this.density = var6;
      this.fineScrubYThreshold = dpToPx(var6, -50);
      int var8 = dpToPx(var6, 4);
      int var7 = dpToPx(var6, 26);
      int var12 = dpToPx(var6, 4);
      int var9 = dpToPx(var6, 12);
      int var11 = dpToPx(var6, 0);
      int var10 = dpToPx(var6, 16);
      if (var4 != null) {
         TypedArray var30 = var1.getTheme().obtainStyledAttributes(var4, R.styleable.DefaultTimeBar, var3, var5);

         label126: {
            Throwable var10000;
            label134: {
               try {
                  var38 = var30.getDrawable(R.styleable.DefaultTimeBar_scrubber_drawable);
                  this.scrubberDrawable = var38;
               } catch (Throwable var29) {
                  var10000 = var29;
                  boolean var10001 = false;
                  break label134;
               }

               var3 = var7;
               if (var38 != null) {
                  try {
                     this.setDrawableLayoutDirection(var38);
                     var3 = Math.max(var38.getMinimumHeight(), var7);
                  } catch (Throwable var28) {
                     var10000 = var28;
                     boolean var44 = false;
                     break label134;
                  }
               }

               label118:
               try {
                  this.barHeight = var30.getDimensionPixelSize(R.styleable.DefaultTimeBar_bar_height, var8);
                  this.touchTargetHeight = var30.getDimensionPixelSize(R.styleable.DefaultTimeBar_touch_target_height, var3);
                  this.barGravity = var30.getInt(R.styleable.DefaultTimeBar_bar_gravity, 0);
                  this.adMarkerWidth = var30.getDimensionPixelSize(R.styleable.DefaultTimeBar_ad_marker_width, var12);
                  this.scrubberEnabledSize = var30.getDimensionPixelSize(R.styleable.DefaultTimeBar_scrubber_enabled_size, var9);
                  this.scrubberDisabledSize = var30.getDimensionPixelSize(R.styleable.DefaultTimeBar_scrubber_disabled_size, var11);
                  this.scrubberDraggedSize = var30.getDimensionPixelSize(R.styleable.DefaultTimeBar_scrubber_dragged_size, var10);
                  var8 = var30.getInt(R.styleable.DefaultTimeBar_played_color, -1);
                  var9 = var30.getInt(R.styleable.DefaultTimeBar_scrubber_color, -1);
                  var3 = var30.getInt(R.styleable.DefaultTimeBar_buffered_color, -855638017);
                  var10 = var30.getInt(R.styleable.DefaultTimeBar_unplayed_color, 872415231);
                  var7 = var30.getInt(R.styleable.DefaultTimeBar_ad_marker_color, -1291845888);
                  var5 = var30.getInt(R.styleable.DefaultTimeBar_played_ad_marker_color, 872414976);
                  var17.setColor(var8);
                  var13.setColor(var9);
                  var16.setColor(var3);
                  var34.setColor(var10);
                  var14.setColor(var7);
                  var15.setColor(var5);
                  break label126;
               } catch (Throwable var27) {
                  var10000 = var27;
                  boolean var45 = false;
                  break label118;
               }
            }

            Throwable var35 = var10000;
            var30.recycle();
            throw var35;
         }

         var30.recycle();
      } else {
         this.barHeight = var8;
         this.touchTargetHeight = var7;
         this.barGravity = 0;
         this.adMarkerWidth = var12;
         this.scrubberEnabledSize = var9;
         this.scrubberDisabledSize = var11;
         this.scrubberDraggedSize = var10;
         var17.setColor(-1);
         var13.setColor(-1);
         var16.setColor(-855638017);
         var34.setColor(872415231);
         var14.setColor(-1291845888);
         var15.setColor(872414976);
         this.scrubberDrawable = null;
      }

      StringBuilder var31 = new StringBuilder();
      this.formatBuilder = var31;
      this.formatter = new Formatter(var31, Locale.getDefault());
      this.stopScrubbingRunnable = new DefaultTimeBar$$ExternalSyntheticLambda1(this);
      Drawable var32 = this.scrubberDrawable;
      if (var32 != null) {
         this.scrubberPadding = (var32.getMinimumWidth() + 1) / 2;
      } else {
         this.scrubberPadding = (Math.max(this.scrubberDisabledSize, Math.max(this.scrubberEnabledSize, this.scrubberDraggedSize)) + 1) / 2;
      }

      this.scrubberScale = 1.0F;
      ValueAnimator var33 = new ValueAnimator();
      this.scrubberScalingAnimator = var33;
      var33.addUpdateListener(new DefaultTimeBar$$ExternalSyntheticLambda0(this));
      this.duration = -9223372036854775807L;
      this.keyTimeIncrement = -9223372036854775807L;
      this.keyCountIncrement = 20;
      this.setFocusable(true);
      if (this.getImportantForAccessibility() == 0) {
         this.setImportantForAccessibility(1);
      }
   }

   private static int dpToPx(float var0, int var1) {
      return (int)((float)var1 * var0 + 0.5F);
   }

   private void drawPlayhead(Canvas var1) {
      if (this.duration > 0L) {
         int var4 = Util.constrainValue(this.scrubberBar.right, this.scrubberBar.left, this.progressBar.right);
         int var3 = this.scrubberBar.centerY();
         Drawable var6 = this.scrubberDrawable;
         if (var6 == null) {
            int var2;
            if (this.scrubbing || this.isFocused()) {
               var2 = this.scrubberDraggedSize;
            } else if (this.isEnabled()) {
               var2 = this.scrubberEnabledSize;
            } else {
               var2 = this.scrubberDisabledSize;
            }

            var2 = (int)((float)var2 * this.scrubberScale / 2.0F);
            var1.drawCircle((float)var4, (float)var3, (float)var2, this.scrubberPaint);
         } else {
            int var8 = (int)((float)var6.getIntrinsicWidth() * this.scrubberScale);
            int var5 = (int)((float)this.scrubberDrawable.getIntrinsicHeight() * this.scrubberScale);
            var6 = this.scrubberDrawable;
            var8 /= 2;
            var5 /= 2;
            var6.setBounds(var4 - var8, var3 - var5, var4 + var8, var3 + var5);
            this.scrubberDrawable.draw(var1);
         }
      }
   }

   private void drawTimeBar(Canvas var1) {
      int var2 = this.progressBar.height();
      int var3 = this.progressBar.centerY() - var2 / 2;
      int var4 = var2 + var3;
      if (this.duration <= 0L) {
         var1.drawRect((float)this.progressBar.left, (float)var3, (float)this.progressBar.right, (float)var4, this.unplayedPaint);
      } else {
         int var6 = this.bufferedBar.left;
         var2 = this.bufferedBar.right;
         int var5 = Math.max(Math.max(this.progressBar.left, var2), this.scrubberBar.right);
         if (var5 < this.progressBar.right) {
            var1.drawRect((float)var5, (float)var3, (float)this.progressBar.right, (float)var4, this.unplayedPaint);
         }

         var5 = Math.max(var6, this.scrubberBar.right);
         if (var2 > var5) {
            var1.drawRect((float)var5, (float)var3, (float)var2, (float)var4, this.bufferedPaint);
         }

         if (this.scrubberBar.width() > 0) {
            var1.drawRect((float)this.scrubberBar.left, (float)var3, (float)this.scrubberBar.right, (float)var4, this.playedPaint);
         }

         if (this.adGroupCount != 0) {
            long[] var10 = Assertions.checkNotNull(this.adGroupTimesMs);
            boolean[] var11 = Assertions.checkNotNull(this.playedAdGroups);
            var5 = this.adMarkerWidth / 2;

            for (int var13 = 0; var13 < this.adGroupCount; var13++) {
               long var7 = Util.constrainValue(var10[var13], 0L, this.duration);
               var6 = (int)((long)this.progressBar.width() * var7 / this.duration);
               var6 = this.progressBar.left + Math.min(this.progressBar.width() - this.adMarkerWidth, Math.max(0, var6 - var5));
               Paint var9;
               if (var11[var13]) {
                  var9 = this.playedAdMarkerPaint;
               } else {
                  var9 = this.adMarkerPaint;
               }

               var1.drawRect((float)var6, (float)var3, (float)(var6 + this.adMarkerWidth), (float)var4, var9);
            }
         }
      }
   }

   private long getPositionIncrement() {
      long var3 = this.keyTimeIncrement;
      long var1 = var3;
      if (var3 == -9223372036854775807L) {
         var1 = this.duration;
         if (var1 == -9223372036854775807L) {
            var1 = 0L;
         } else {
            var1 /= (long)this.keyCountIncrement;
         }
      }

      return var1;
   }

   private String getProgressText() {
      return Util.getStringForTime(this.formatBuilder, this.formatter, this.position);
   }

   private long getScrubberPosition() {
      return this.progressBar.width() > 0 && this.duration != -9223372036854775807L
         ? (long)this.scrubberBar.width() * this.duration / (long)this.progressBar.width()
         : 0L;
   }

   private boolean isInSeekBar(float var1, float var2) {
      return this.seekBounds.contains((int)var1, (int)var2);
   }

   private void positionScrubber(float var1) {
      this.scrubberBar.right = Util.constrainValue((int)var1, this.progressBar.left, this.progressBar.right);
   }

   private static int pxToDp(float var0, int var1) {
      return (int)((float)var1 / var0);
   }

   private Point resolveRelativeTouchPosition(MotionEvent var1) {
      this.touchPosition.set((int)var1.getX(), (int)var1.getY());
      return this.touchPosition;
   }

   private boolean scrubIncrementally(long var1) {
      long var5 = this.duration;
      if (var5 <= 0L) {
         return false;
      } else {
         long var3;
         if (this.scrubbing) {
            var3 = this.scrubPosition;
         } else {
            var3 = this.position;
         }

         var1 = Util.constrainValue(var3 + var1, 0L, var5);
         if (var1 == var3) {
            return false;
         } else {
            if (!this.scrubbing) {
               this.startScrubbing(var1);
            } else {
               this.updateScrubbing(var1);
            }

            this.update();
            return true;
         }
      }
   }

   private boolean setDrawableLayoutDirection(Drawable var1) {
      boolean var2;
      if (Util.SDK_INT >= 23 && setDrawableLayoutDirection(var1, this.getLayoutDirection())) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   private static boolean setDrawableLayoutDirection(Drawable var0, int var1) {
      boolean var2;
      if (Util.SDK_INT >= 23 && var0.setLayoutDirection(var1)) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   private void setSystemGestureExclusionRectsV29(int var1, int var2) {
      Rect var3 = this.lastExclusionRectangle;
      if (var3 == null || var3.width() != var1 || this.lastExclusionRectangle.height() != var2) {
         var3 = new Rect(0, 0, var1, var2);
         this.lastExclusionRectangle = var3;
         this.setSystemGestureExclusionRects(Collections.singletonList(var3));
      }
   }

   private void startScrubbing(long var1) {
      this.scrubPosition = var1;
      this.scrubbing = true;
      this.setPressed(true);
      ViewParent var3 = this.getParent();
      if (var3 != null) {
         var3.requestDisallowInterceptTouchEvent(true);
      }

      Iterator var4 = this.listeners.iterator();

      while (var4.hasNext()) {
         ((TimeBar.OnScrubListener)var4.next()).onScrubStart(this, var1);
      }
   }

   private void stopScrubbing(boolean var1) {
      this.removeCallbacks(this.stopScrubbingRunnable);
      this.scrubbing = false;
      this.setPressed(false);
      ViewParent var2 = this.getParent();
      if (var2 != null) {
         var2.requestDisallowInterceptTouchEvent(false);
      }

      this.invalidate();
      Iterator var3 = this.listeners.iterator();

      while (var3.hasNext()) {
         ((TimeBar.OnScrubListener)var3.next()).onScrubStop(this, this.scrubPosition, var1);
      }
   }

   private void update() {
      this.bufferedBar.set(this.progressBar);
      this.scrubberBar.set(this.progressBar);
      long var2;
      if (this.scrubbing) {
         var2 = this.scrubPosition;
      } else {
         var2 = this.position;
      }

      if (this.duration > 0L) {
         int var1 = (int)((long)this.progressBar.width() * this.bufferedPosition / this.duration);
         this.bufferedBar.right = Math.min(this.progressBar.left + var1, this.progressBar.right);
         var1 = (int)((long)this.progressBar.width() * var2 / this.duration);
         this.scrubberBar.right = Math.min(this.progressBar.left + var1, this.progressBar.right);
      } else {
         this.bufferedBar.right = this.progressBar.left;
         this.scrubberBar.right = this.progressBar.left;
      }

      this.invalidate(this.seekBounds);
   }

   private void updateDrawableState() {
      Drawable var1 = this.scrubberDrawable;
      if (var1 != null && var1.isStateful() && this.scrubberDrawable.setState(this.getDrawableState())) {
         this.invalidate();
      }
   }

   private void updateScrubbing(long var1) {
      if (this.scrubPosition != var1) {
         this.scrubPosition = var1;
         Iterator var3 = this.listeners.iterator();

         while (var3.hasNext()) {
            ((TimeBar.OnScrubListener)var3.next()).onScrubMove(this, var1);
         }
      }
   }

   @Override
   public void addListener(TimeBar.OnScrubListener var1) {
      Assertions.checkNotNull(var1);
      this.listeners.add(var1);
   }

   protected void drawableStateChanged() {
      super.drawableStateChanged();
      this.updateDrawableState();
   }

   @Override
   public long getPreferredUpdateDelay() {
      int var1 = pxToDp(this.density, this.progressBar.width());
      if (var1 != 0) {
         long var2 = this.duration;
         if (var2 != 0L && var2 != -9223372036854775807L) {
            return var2 / (long)var1;
         }
      }

      return Long.MAX_VALUE;
   }

   public void hideScrubber(long var1) {
      if (this.scrubberScalingAnimator.isStarted()) {
         this.scrubberScalingAnimator.cancel();
      }

      this.scrubberScalingAnimator.setFloatValues(new float[]{this.scrubberScale, 0.0F});
      this.scrubberScalingAnimator.setDuration(var1);
      this.scrubberScalingAnimator.start();
   }

   public void hideScrubber(boolean var1) {
      if (this.scrubberScalingAnimator.isStarted()) {
         this.scrubberScalingAnimator.cancel();
      }

      this.scrubberPaddingDisabled = var1;
      this.scrubberScale = 0.0F;
      this.invalidate(this.seekBounds);
   }

   public void jumpDrawablesToCurrentState() {
      super.jumpDrawablesToCurrentState();
      Drawable var1 = this.scrubberDrawable;
      if (var1 != null) {
         var1.jumpToCurrentState();
      }
   }

   public void onDraw(Canvas var1) {
      var1.save();
      this.drawTimeBar(var1);
      this.drawPlayhead(var1);
      var1.restore();
   }

   protected void onFocusChanged(boolean var1, int var2, Rect var3) {
      super.onFocusChanged(var1, var2, var3);
      if (this.scrubbing && !var1) {
         this.stopScrubbing(false);
      }
   }

   public void onInitializeAccessibilityEvent(AccessibilityEvent var1) {
      super.onInitializeAccessibilityEvent(var1);
      if (var1.getEventType() == 4) {
         var1.getText().add(this.getProgressText());
      }

      var1.setClassName("android.widget.SeekBar");
   }

   public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo var1) {
      super.onInitializeAccessibilityNodeInfo(var1);
      var1.setClassName("android.widget.SeekBar");
      var1.setContentDescription(this.getProgressText());
      if (this.duration > 0L) {
         if (Util.SDK_INT >= 21) {
            var1.addAction(AccessibilityAction.ACTION_SCROLL_FORWARD);
            var1.addAction(AccessibilityAction.ACTION_SCROLL_BACKWARD);
         } else {
            var1.addAction(4096);
            var1.addAction(8192);
         }
      }
   }

   public boolean onKeyDown(int var1, KeyEvent var2) {
      if (this.isEnabled()) {
         long var5 = this.getPositionIncrement();
         if (var1 != 66) {
            long var3 = var5;
            switch (var1) {
               case 21:
                  var3 = -var5;
               case 22:
                  if (this.scrubIncrementally(var3)) {
                     this.removeCallbacks(this.stopScrubbingRunnable);
                     this.postDelayed(this.stopScrubbingRunnable, 1000L);
                     return true;
                  }

                  return super.onKeyDown(var1, var2);
               case 23:
                  break;
               default:
                  return super.onKeyDown(var1, var2);
            }
         }

         if (this.scrubbing) {
            this.stopScrubbing(false);
            return true;
         }
      }

      return super.onKeyDown(var1, var2);
   }

   protected void onLayout(boolean var1, int var2, int var3, int var4, int var5) {
      int var6 = var4 - var2;
      int var8 = var5 - var3;
      var5 = this.getPaddingLeft();
      int var7 = this.getPaddingRight();
      if (this.scrubberPaddingDisabled) {
         var2 = 0;
      } else {
         var2 = this.scrubberPadding;
      }

      if (this.barGravity == 1) {
         var4 = var8 - this.getPaddingBottom() - this.touchTargetHeight;
         int var9 = this.getPaddingBottom();
         var3 = this.barHeight;
         var3 = var8 - var9 - var3 - Math.max(var2 - var3 / 2, 0);
      } else {
         var4 = (var8 - this.touchTargetHeight) / 2;
         var3 = (var8 - this.barHeight) / 2;
      }

      this.seekBounds.set(var5, var4, var6 - var7, this.touchTargetHeight + var4);
      this.progressBar.set(this.seekBounds.left + var2, var3, this.seekBounds.right - var2, this.barHeight + var3);
      if (Util.SDK_INT >= 29) {
         this.setSystemGestureExclusionRectsV29(var6, var8);
      }

      this.update();
   }

   protected void onMeasure(int var1, int var2) {
      int var3 = MeasureSpec.getMode(var2);
      var2 = MeasureSpec.getSize(var2);
      if (var3 == 0) {
         var2 = this.touchTargetHeight;
      } else if (var3 != 1073741824) {
         var2 = Math.min(this.touchTargetHeight, var2);
      }

      this.setMeasuredDimension(MeasureSpec.getSize(var1), var2);
      this.updateDrawableState();
   }

   public void onRtlPropertiesChanged(int var1) {
      Drawable var2 = this.scrubberDrawable;
      if (var2 != null && setDrawableLayoutDirection(var2, var1)) {
         this.invalidate();
      }
   }

   public boolean onTouchEvent(MotionEvent var1) {
      boolean var7 = this.isEnabled();
      boolean var6 = false;
      if (var7 && this.duration > 0L) {
         Point var8 = this.resolveRelativeTouchPosition(var1);
         int var3 = var8.x;
         int var5 = var8.y;
         int var4 = var1.getAction();
         if (var4 != 0) {
            if (var4 != 1) {
               if (var4 == 2) {
                  if (this.scrubbing) {
                     if (var5 < this.fineScrubYThreshold) {
                        var4 = this.lastCoarseScrubXPosition;
                        this.positionScrubber((float)(var4 + (var3 - var4) / 3));
                     } else {
                        this.lastCoarseScrubXPosition = var3;
                        this.positionScrubber((float)var3);
                     }

                     this.updateScrubbing(this.getScrubberPosition());
                     this.update();
                     this.invalidate();
                     return true;
                  }

                  return false;
               }

               if (var4 != 3) {
                  return false;
               }
            }

            if (this.scrubbing) {
               if (var1.getAction() == 3) {
                  var6 = true;
               }

               this.stopScrubbing(var6);
               return true;
            }
         } else {
            float var2 = (float)var3;
            if (this.isInSeekBar(var2, (float)var5)) {
               this.positionScrubber(var2);
               this.startScrubbing(this.getScrubberPosition());
               this.update();
               this.invalidate();
               return true;
            }
         }
      }

      return false;
   }

   public boolean performAccessibilityAction(int var1, Bundle var2) {
      if (super.performAccessibilityAction(var1, var2)) {
         return true;
      } else if (this.duration <= 0L) {
         return false;
      } else {
         if (var1 == 8192) {
            if (this.scrubIncrementally(-this.getPositionIncrement())) {
               this.stopScrubbing(false);
            }
         } else {
            if (var1 != 4096) {
               return false;
            }

            if (this.scrubIncrementally(this.getPositionIncrement())) {
               this.stopScrubbing(false);
            }
         }

         this.sendAccessibilityEvent(4);
         return true;
      }
   }

   @Override
   public void removeListener(TimeBar.OnScrubListener var1) {
      this.listeners.remove(var1);
   }

   @Override
   public void setAdGroupTimesMs(long[] var1, boolean[] var2, int var3) {
      boolean var4;
      if (var3 == 0 || var1 != null && var2 != null) {
         var4 = true;
      } else {
         var4 = false;
      }

      Assertions.checkArgument(var4);
      this.adGroupCount = var3;
      this.adGroupTimesMs = var1;
      this.playedAdGroups = var2;
      this.update();
   }

   public void setAdMarkerColor(int var1) {
      this.adMarkerPaint.setColor(var1);
      this.invalidate(this.seekBounds);
   }

   public void setBufferedColor(int var1) {
      this.bufferedPaint.setColor(var1);
      this.invalidate(this.seekBounds);
   }

   @Override
   public void setBufferedPosition(long var1) {
      if (this.bufferedPosition != var1) {
         this.bufferedPosition = var1;
         this.update();
      }
   }

   @Override
   public void setDuration(long var1) {
      if (this.duration != var1) {
         this.duration = var1;
         if (this.scrubbing && var1 == -9223372036854775807L) {
            this.stopScrubbing(true);
         }

         this.update();
      }
   }

   @Override
   public void setEnabled(boolean var1) {
      super.setEnabled(var1);
      if (this.scrubbing && !var1) {
         this.stopScrubbing(true);
      }
   }

   @Override
   public void setKeyCountIncrement(int var1) {
      boolean var2;
      if (var1 > 0) {
         var2 = true;
      } else {
         var2 = false;
      }

      Assertions.checkArgument(var2);
      this.keyCountIncrement = var1;
      this.keyTimeIncrement = -9223372036854775807L;
   }

   @Override
   public void setKeyTimeIncrement(long var1) {
      boolean var3;
      if (var1 > 0L) {
         var3 = true;
      } else {
         var3 = false;
      }

      Assertions.checkArgument(var3);
      this.keyCountIncrement = -1;
      this.keyTimeIncrement = var1;
   }

   public void setPlayedAdMarkerColor(int var1) {
      this.playedAdMarkerPaint.setColor(var1);
      this.invalidate(this.seekBounds);
   }

   public void setPlayedColor(int var1) {
      this.playedPaint.setColor(var1);
      this.invalidate(this.seekBounds);
   }

   @Override
   public void setPosition(long var1) {
      if (this.position != var1) {
         this.position = var1;
         this.setContentDescription(this.getProgressText());
         this.update();
      }
   }

   public void setScrubberColor(int var1) {
      this.scrubberPaint.setColor(var1);
      this.invalidate(this.seekBounds);
   }

   public void setUnplayedColor(int var1) {
      this.unplayedPaint.setColor(var1);
      this.invalidate(this.seekBounds);
   }

   public void showScrubber() {
      if (this.scrubberScalingAnimator.isStarted()) {
         this.scrubberScalingAnimator.cancel();
      }

      this.scrubberPaddingDisabled = false;
      this.scrubberScale = 1.0F;
      this.invalidate(this.seekBounds);
   }

   public void showScrubber(long var1) {
      if (this.scrubberScalingAnimator.isStarted()) {
         this.scrubberScalingAnimator.cancel();
      }

      this.scrubberPaddingDisabled = false;
      this.scrubberScalingAnimator.setFloatValues(new float[]{this.scrubberScale, 1.0F});
      this.scrubberScalingAnimator.setDuration(var1);
      this.scrubberScalingAnimator.start();
   }
}
