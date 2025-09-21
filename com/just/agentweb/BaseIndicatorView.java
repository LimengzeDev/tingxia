package com.just.agentweb;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.FrameLayout;

public abstract class BaseIndicatorView extends FrameLayout implements BaseIndicatorSpec, LayoutParamsOffer {
   public BaseIndicatorView(Context var1) {
      super(var1);
   }

   public BaseIndicatorView(Context var1, AttributeSet var2) {
      super(var1, var2);
   }

   public BaseIndicatorView(Context var1, AttributeSet var2, int var3) {
      super(var1, var2, var3);
   }

   @Override
   public void hide() {
   }

   @Override
   public void reset() {
   }

   @Override
   public void setProgress(int var1) {
   }

   @Override
   public void show() {
   }
}
