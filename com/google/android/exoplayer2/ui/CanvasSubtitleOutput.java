package com.google.android.exoplayer2.ui;

import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.View;
import com.google.android.exoplayer2.text.Cue;
import com.google.android.exoplayer2.text.Cue.Builder;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

final class CanvasSubtitleOutput extends View implements SubtitleView.Output {
   private float bottomPaddingFraction;
   private List<Cue> cues;
   private final List<SubtitlePainter> painters = new ArrayList<>();
   private CaptionStyleCompat style;
   private float textSize;
   private int textSizeType;

   public CanvasSubtitleOutput(Context var1) {
      this(var1, null);
   }

   public CanvasSubtitleOutput(Context var1, AttributeSet var2) {
      super(var1, var2);
      this.cues = Collections.emptyList();
      this.textSizeType = 0;
      this.textSize = 0.0533F;
      this.style = CaptionStyleCompat.DEFAULT;
      this.bottomPaddingFraction = 0.08F;
   }

   private static Cue repositionVerticalCue(Cue var0) {
      Builder var2 = var0.buildUpon().setPosition(-Float.MAX_VALUE).setPositionAnchor(Integer.MIN_VALUE).setTextAlignment(null);
      if (var0.lineType == 0) {
         var2.setLine(1.0F - var0.line, 0);
      } else {
         var2.setLine(-var0.line - 1.0F, 1);
      }

      int var1 = var0.lineAnchor;
      if (var1 != 0) {
         if (var1 == 2) {
            var2.setLineAnchor(0);
         }
      } else {
         var2.setLineAnchor(2);
      }

      return var2.build();
   }

   public void dispatchDraw(Canvas var1) {
      List var14 = this.cues;
      if (!var14.isEmpty()) {
         int var10 = this.getHeight();
         int var11 = this.getPaddingLeft();
         int var9 = this.getPaddingTop();
         int var4 = this.getWidth() - this.getPaddingRight();
         int var5 = var10 - this.getPaddingBottom();
         if (var5 > var9 && var4 > var11) {
            int var6 = var5 - var9;
            float var3 = SubtitleViewUtils.resolveTextSize(this.textSizeType, this.textSize, var10, var6);
            if (var3 <= 0.0F) {
               return;
            }

            int var7 = var14.size();

            for (int var8 = 0; var8 < var7; var8++) {
               Cue var13 = (Cue)var14.get(var8);
               Cue var12 = var13;
               if (var13.verticalType != Integer.MIN_VALUE) {
                  var12 = repositionVerticalCue(var13);
               }

               float var2 = SubtitleViewUtils.resolveTextSize(var12.textSizeType, var12.textSize, var10, var6);
               this.painters.get(var8).draw(var12, this.style, var3, var2, this.bottomPaddingFraction, var1, var11, var9, var4, var5);
            }
         }
      }
   }

   @Override
   public void update(List<Cue> var1, CaptionStyleCompat var2, float var3, int var4, float var5) {
      this.cues = var1;
      this.style = var2;
      this.textSize = var3;
      this.textSizeType = var4;
      this.bottomPaddingFraction = var5;

      while (this.painters.size() < var1.size()) {
         this.painters.add(new SubtitlePainter(this.getContext()));
      }

      this.invalidate();
   }
}
