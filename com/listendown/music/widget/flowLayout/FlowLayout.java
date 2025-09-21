package com.listendown.music.widget.flowLayout;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.nmmedit.protect.NativeUtil;
import java.util.ArrayList;
import java.util.List;

public class FlowLayout extends ViewGroup {
   private int mHorizontalChildGap;
   private boolean mIsDistributionWhiteSpacing;
   private List<FlowLayout.Row> mRows = new ArrayList<>();
   private int mVerticalChildGap;

   static {
      NativeUtil.classes2Init0(567);
   }

   public FlowLayout(Context var1) {
      this(var1, null);
   }

   public FlowLayout(Context var1, AttributeSet var2) {
      this(var1, var2, 0);
   }

   public FlowLayout(Context var1, AttributeSet var2, int var3) {
      super(var1, var2, var3);
      this.mIsDistributionWhiteSpacing = true;
      this.initDefaultAttrs(var1);
      this.initCustomAttrs(var1, var2);
   }

   public static native int dp2px(Context var0, float var1);

   private native void initCustomAttr(int var1, TypedArray var2);

   private native void initCustomAttrs(Context var1, AttributeSet var2);

   private native void initDefaultAttrs(Context var1);

   public native TextView getLabel(Context var1, String var2, int var3, int var4, int var5, int var6);

   protected native void onLayout(boolean var1, int var2, int var3, int var4, int var5);

   protected native void onMeasure(int var1, int var2);

   private class Row {
      private int mHeight;
      private int mMaxWidth;
      private int mNewWidth;
      private List<View> mViews;
      private int mWidth;
      final FlowLayout this$0;

      static {
         NativeUtil.classes2Init0(98);
      }

      public Row(FlowLayout var1, int var2) {
         this.this$0 = var1;
         this.mViews = new ArrayList<>();
         this.mMaxWidth = var2 - var1.getPaddingLeft() - var1.getPaddingRight();
      }

      private native boolean isOutOfMaxWidth(int var1);

      public native boolean addChild(View var1);

      public native void layout(boolean var1, int var2);
   }
}
