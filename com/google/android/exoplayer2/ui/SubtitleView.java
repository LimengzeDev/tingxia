package com.google.android.exoplayer2.ui;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.view.accessibility.CaptioningManager;
import android.widget.FrameLayout;
import com.google.android.exoplayer2.Player.Listener;
import com.google.android.exoplayer2.text.Cue;
import com.google.android.exoplayer2.text.Cue.Builder;
import com.google.android.exoplayer2.util.Util;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class SubtitleView extends FrameLayout implements Listener {
   public static final float DEFAULT_BOTTOM_PADDING_FRACTION = 0.08F;
   public static final float DEFAULT_TEXT_SIZE_FRACTION = 0.0533F;
   public static final int VIEW_TYPE_CANVAS = 1;
   public static final int VIEW_TYPE_WEB = 2;
   private boolean applyEmbeddedFontSizes;
   private boolean applyEmbeddedStyles;
   private float bottomPaddingFraction;
   private List<Cue> cues = Collections.emptyList();
   private float defaultTextSize;
   private int defaultTextSizeType;
   private View innerSubtitleView;
   private SubtitleView.Output output;
   private CaptionStyleCompat style = CaptionStyleCompat.DEFAULT;
   private int viewType;

   public SubtitleView(Context var1) {
      this(var1, null);
   }

   public SubtitleView(Context var1, AttributeSet var2) {
      super(var1, var2);
      this.defaultTextSizeType = 0;
      this.defaultTextSize = 0.0533F;
      this.bottomPaddingFraction = 0.08F;
      this.applyEmbeddedStyles = true;
      this.applyEmbeddedFontSizes = true;
      CanvasSubtitleOutput var3 = new CanvasSubtitleOutput(var1);
      this.output = var3;
      this.innerSubtitleView = var3;
      this.addView(var3);
      this.viewType = 1;
   }

   private List<Cue> getCuesWithStylingPreferencesApplied() {
      if (this.applyEmbeddedStyles && this.applyEmbeddedFontSizes) {
         return this.cues;
      } else {
         ArrayList var2 = new ArrayList(this.cues.size());

         for (int var1 = 0; var1 < this.cues.size(); var1++) {
            var2.add(this.removeEmbeddedStyling(this.cues.get(var1)));
         }

         return var2;
      }
   }

   private float getUserCaptionFontScale() {
      int var3 = Util.SDK_INT;
      float var2 = 1.0F;
      float var1 = var2;
      if (var3 >= 19) {
         if (this.isInEditMode()) {
            var1 = var2;
         } else {
            CaptioningManager var4 = (CaptioningManager)this.getContext().getSystemService("captioning");
            var1 = var2;
            if (var4 != null) {
               var1 = var2;
               if (var4.isEnabled()) {
                  var1 = var4.getFontScale();
               }
            }
         }
      }

      return var1;
   }

   private CaptionStyleCompat getUserCaptionStyle() {
      if (Util.SDK_INT >= 19 && !this.isInEditMode()) {
         CaptioningManager var1 = (CaptioningManager)this.getContext().getSystemService("captioning");
         CaptionStyleCompat var2;
         if (var1 != null && var1.isEnabled()) {
            var2 = CaptionStyleCompat.createFromCaptionStyle(var1.getUserStyle());
         } else {
            var2 = CaptionStyleCompat.DEFAULT;
         }

         return var2;
      } else {
         return CaptionStyleCompat.DEFAULT;
      }
   }

   private Cue removeEmbeddedStyling(Cue var1) {
      Builder var2 = var1.buildUpon();
      if (!this.applyEmbeddedStyles) {
         SubtitleViewUtils.removeAllEmbeddedStyling(var2);
      } else if (!this.applyEmbeddedFontSizes) {
         SubtitleViewUtils.removeEmbeddedFontSizes(var2);
      }

      return var2.build();
   }

   private void setTextSize(int var1, float var2) {
      this.defaultTextSizeType = var1;
      this.defaultTextSize = var2;
      this.updateOutput();
   }

   private <T extends View & SubtitleView.Output> void setView(T var1) {
      this.removeView(this.innerSubtitleView);
      View var2 = this.innerSubtitleView;
      if (var2 instanceof WebViewSubtitleOutput) {
         ((WebViewSubtitleOutput)var2).destroy();
      }

      this.innerSubtitleView = var1;
      this.output = (SubtitleView.Output)var1;
      this.addView(var1);
   }

   private void updateOutput() {
      this.output.update(this.getCuesWithStylingPreferencesApplied(), this.style, this.defaultTextSize, this.defaultTextSizeType, this.bottomPaddingFraction);
   }

   public void onCues(List<Cue> var1) {
      this.setCues(var1);
   }

   public void setApplyEmbeddedFontSizes(boolean var1) {
      this.applyEmbeddedFontSizes = var1;
      this.updateOutput();
   }

   public void setApplyEmbeddedStyles(boolean var1) {
      this.applyEmbeddedStyles = var1;
      this.updateOutput();
   }

   public void setBottomPaddingFraction(float var1) {
      this.bottomPaddingFraction = var1;
      this.updateOutput();
   }

   public void setCues(List<Cue> var1) {
      if (var1 == null) {
         var1 = Collections.emptyList();
      }

      this.cues = var1;
      this.updateOutput();
   }

   public void setFixedTextSize(int var1, float var2) {
      Context var3 = this.getContext();
      Resources var4;
      if (var3 == null) {
         var4 = Resources.getSystem();
      } else {
         var4 = var3.getResources();
      }

      this.setTextSize(2, TypedValue.applyDimension(var1, var2, var4.getDisplayMetrics()));
   }

   public void setFractionalTextSize(float var1) {
      this.setFractionalTextSize(var1, false);
   }

   public void setFractionalTextSize(float var1, boolean var2) {
      this.setTextSize(var2, var1);
   }

   public void setStyle(CaptionStyleCompat var1) {
      this.style = var1;
      this.updateOutput();
   }

   public void setUserDefaultStyle() {
      this.setStyle(this.getUserCaptionStyle());
   }

   public void setUserDefaultTextSize() {
      this.setFractionalTextSize(this.getUserCaptionFontScale() * 0.0533F);
   }

   public void setViewType(int var1) {
      if (this.viewType != var1) {
         if (var1 != 1) {
            if (var1 != 2) {
               throw new IllegalArgumentException();
            }

            this.setView(new WebViewSubtitleOutput(this.getContext()));
         } else {
            this.setView(new CanvasSubtitleOutput(this.getContext()));
         }

         this.viewType = var1;
      }
   }

   interface Output {
      void update(List<Cue> var1, CaptionStyleCompat var2, float var3, int var4, float var5);
   }

   @Documented
   @Retention(RetentionPolicy.SOURCE)
   @Target({ElementType.TYPE_USE})
   public @interface ViewType {
   }
}
