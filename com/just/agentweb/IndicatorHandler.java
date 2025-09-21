package com.just.agentweb;

import android.webkit.WebView;

public class IndicatorHandler implements IndicatorController {
   private BaseIndicatorSpec mBaseIndicatorSpec;

   static IndicatorHandler getInstance() {
      return new IndicatorHandler();
   }

   @Override
   public void finish() {
      BaseIndicatorSpec var1 = this.mBaseIndicatorSpec;
      if (var1 != null) {
         var1.hide();
      }
   }

   IndicatorHandler inJectIndicator(BaseIndicatorSpec var1) {
      this.mBaseIndicatorSpec = var1;
      return this;
   }

   @Override
   public BaseIndicatorSpec offerIndicator() {
      return this.mBaseIndicatorSpec;
   }

   @Override
   public void progress(WebView var1, int var2) {
      if (var2 == 0) {
         this.reset();
      } else if (var2 > 0 && var2 <= 10) {
         this.showIndicator();
      } else if (var2 > 10 && var2 < 95) {
         this.setProgress(var2);
      } else {
         this.setProgress(var2);
         this.finish();
      }
   }

   public void reset() {
      BaseIndicatorSpec var1 = this.mBaseIndicatorSpec;
      if (var1 != null) {
         var1.reset();
      }
   }

   @Override
   public void setProgress(int var1) {
      BaseIndicatorSpec var2 = this.mBaseIndicatorSpec;
      if (var2 != null) {
         var2.setProgress(var1);
      }
   }

   @Override
   public void showIndicator() {
      BaseIndicatorSpec var1 = this.mBaseIndicatorSpec;
      if (var1 != null) {
         var1.show();
      }
   }
}
