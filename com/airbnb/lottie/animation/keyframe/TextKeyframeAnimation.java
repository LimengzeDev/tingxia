package com.airbnb.lottie.animation.keyframe;

import com.airbnb.lottie.model.DocumentData;
import com.airbnb.lottie.value.Keyframe;
import com.airbnb.lottie.value.LottieFrameInfo;
import com.airbnb.lottie.value.LottieValueCallback;
import java.util.List;

public class TextKeyframeAnimation extends KeyframeAnimation<DocumentData> {
   public TextKeyframeAnimation(List<Keyframe<DocumentData>> var1) {
      super(var1);
   }

   DocumentData getValue(Keyframe<DocumentData> var1, float var2) {
      if (this.valueCallback != null) {
         LottieValueCallback var5 = this.valueCallback;
         float var4 = var1.startFrame;
         float var3;
         if (var1.endFrame == null) {
            var3 = Float.MAX_VALUE;
         } else {
            var3 = var1.endFrame;
         }

         DocumentData var6 = (DocumentData)var1.startValue;
         Object var7;
         if (var1.endValue == null) {
            var7 = var1.startValue;
         } else {
            var7 = var1.endValue;
         }

         return var5.getValueInternal(var4, var3, var6, (DocumentData)var7, var2, this.getInterpolatedCurrentKeyframeProgress(), this.getProgress());
      } else {
         return var2 == 1.0F && var1.endValue != null ? (DocumentData)var1.endValue : (DocumentData)var1.startValue;
      }
   }

   public void setStringValueCallback(LottieValueCallback<String> var1) {
      super.setValueCallback(
         new LottieValueCallback<DocumentData>(this, new LottieFrameInfo(), var1, new DocumentData()) {
            final TextKeyframeAnimation this$0;
            final DocumentData val$documentData;
            final LottieFrameInfo val$stringFrameInfo;
            final LottieValueCallback val$valueCallback;

            {
               this.this$0 = var1;
               this.val$stringFrameInfo = var2;
               this.val$valueCallback = var3;
               this.val$documentData = var4;
            }

            public DocumentData getValue(LottieFrameInfo<DocumentData> var1) {
               this.val$stringFrameInfo
                  .set(
                     var1.getStartFrame(),
                     var1.getEndFrame(),
                     ((DocumentData)var1.getStartValue()).text,
                     ((DocumentData)var1.getEndValue()).text,
                     var1.getLinearKeyframeProgress(),
                     var1.getInterpolatedKeyframeProgress(),
                     var1.getOverallProgress()
                  );
               String var2 = (String)this.val$valueCallback.getValue(this.val$stringFrameInfo);
               Object var3;
               if (var1.getInterpolatedKeyframeProgress() == 1.0F) {
                  var3 = var1.getEndValue();
               } else {
                  var3 = var1.getStartValue();
               }

               var3 = (DocumentData)var3;
               this.val$documentData
                  .set(
                     var2,
                     ((DocumentData)var3).fontName,
                     ((DocumentData)var3).size,
                     ((DocumentData)var3).justification,
                     ((DocumentData)var3).tracking,
                     ((DocumentData)var3).lineHeight,
                     ((DocumentData)var3).baselineShift,
                     ((DocumentData)var3).color,
                     ((DocumentData)var3).strokeColor,
                     ((DocumentData)var3).strokeWidth,
                     ((DocumentData)var3).strokeOverFill
                  );
               return this.val$documentData;
            }
         }
      );
   }
}
