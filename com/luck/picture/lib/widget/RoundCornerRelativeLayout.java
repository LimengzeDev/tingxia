package com.luck.picture.lib.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Path.Direction;
import android.util.AttributeSet;
import android.widget.RelativeLayout;
import com.luck.picture.lib.R;

public class RoundCornerRelativeLayout extends RelativeLayout {
   private final float cornerSize;
   private final boolean isBottomNormal;
   private final boolean isTopNormal;
   private final RectF mRect = new RectF();
   private final Path path;

   public RoundCornerRelativeLayout(Context var1) {
      this(var1, null);
   }

   public RoundCornerRelativeLayout(Context var1, AttributeSet var2) {
      this(var1, var2, 0);
   }

   public RoundCornerRelativeLayout(Context var1, AttributeSet var2, int var3) {
      super(var1, var2, var3);
      TypedArray var4 = var1.getTheme().obtainStyledAttributes(var2, R.styleable.PictureRoundCornerRelativeLayout, var3, 0);
      this.cornerSize = var4.getDimension(R.styleable.PictureRoundCornerRelativeLayout_corners, 0.0F);
      this.isTopNormal = var4.getBoolean(R.styleable.PictureRoundCornerRelativeLayout_topNormal, false);
      this.isBottomNormal = var4.getBoolean(R.styleable.PictureRoundCornerRelativeLayout_bottomNormal, false);
      var4.recycle();
      this.path = new Path();
   }

   protected void dispatchDraw(Canvas var1) {
      var1.save();
      var1.clipPath(this.path);
      super.dispatchDraw(var1);
      var1.restore();
   }

   protected void onSizeChanged(int var1, int var2, int var3, int var4) {
      super.onSizeChanged(var1, var2, var3, var4);
      this.path.reset();
      this.mRect.right = (float)var1;
      this.mRect.bottom = (float)var2;
      boolean var6 = this.isTopNormal;
      if (!var6 && !this.isBottomNormal) {
         Path var15 = this.path;
         RectF var13 = this.mRect;
         float var11 = this.cornerSize;
         var15.addRoundRect(var13, var11, var11, Direction.CW);
      } else {
         if (var6) {
            float var5 = this.cornerSize;
            Path var8 = this.path;
            RectF var9 = this.mRect;
            Direction var7 = Direction.CW;
            var8.addRoundRect(var9, new float[]{0.0F, 0.0F, 0.0F, 0.0F, var5, var5, var5, var5}, var7);
         }

         if (this.isBottomNormal) {
            float var10 = this.cornerSize;
            Path var12 = this.path;
            RectF var16 = this.mRect;
            Direction var14 = Direction.CW;
            var12.addRoundRect(var16, new float[]{var10, var10, var10, var10, 0.0F, 0.0F, 0.0F, 0.0F}, var14);
         }
      }
   }
}
