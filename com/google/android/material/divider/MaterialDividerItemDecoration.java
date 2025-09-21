package com.google.android.material.divider;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.util.AttributeSet;
import android.view.View;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.ItemDecoration;
import androidx.recyclerview.widget.RecyclerView.State;
import com.google.android.material.R;
import com.google.android.material.internal.ThemeEnforcement;
import com.google.android.material.resources.MaterialResources;

public class MaterialDividerItemDecoration extends ItemDecoration {
   private static final int DEF_STYLE_RES = R.style.Widget_MaterialComponents_MaterialDivider;
   public static final int HORIZONTAL = 0;
   public static final int VERTICAL = 1;
   private int color;
   private Drawable dividerDrawable;
   private int insetEnd;
   private int insetStart;
   private int orientation;
   private final Rect tempRect = new Rect();
   private int thickness;

   public MaterialDividerItemDecoration(Context var1, int var2) {
      this(var1, null, var2);
   }

   public MaterialDividerItemDecoration(Context var1, AttributeSet var2, int var3) {
      this(var1, var2, R.attr.materialDividerStyle, var3);
   }

   public MaterialDividerItemDecoration(Context var1, AttributeSet var2, int var3, int var4) {
      TypedArray var5 = ThemeEnforcement.obtainStyledAttributes(var1, var2, R.styleable.MaterialDivider, var3, DEF_STYLE_RES);
      this.color = MaterialResources.getColorStateList(var1, var5, R.styleable.MaterialDivider_dividerColor).getDefaultColor();
      this.thickness = var5.getDimensionPixelSize(
         R.styleable.MaterialDivider_dividerThickness, var1.getResources().getDimensionPixelSize(R.dimen.material_divider_thickness)
      );
      this.insetStart = var5.getDimensionPixelOffset(R.styleable.MaterialDivider_dividerInsetStart, 0);
      this.insetEnd = var5.getDimensionPixelOffset(R.styleable.MaterialDivider_dividerInsetEnd, 0);
      var5.recycle();
      this.dividerDrawable = new ShapeDrawable();
      this.setDividerColor(this.color);
      this.setOrientation(var4);
   }

   private void drawForHorizontalOrientation(Canvas var1, RecyclerView var2) {
      var1.save();
      boolean var12 = var2.getClipToPadding();
      int var5 = 0;
      int var3;
      int var4;
      if (var12) {
         var4 = var2.getPaddingTop();
         var3 = var2.getHeight() - var2.getPaddingBottom();
         var1.clipRect(var2.getPaddingLeft(), var4, var2.getWidth() - var2.getPaddingRight(), var3);
      } else {
         var3 = var2.getHeight();
         var4 = 0;
      }

      int var6 = this.insetStart;
      int var7 = this.insetEnd;

      for (int var8 = var2.getChildCount(); var5 < var8; var5++) {
         View var13 = var2.getChildAt(var5);
         var2.getLayoutManager().getDecoratedBoundsWithMargins(var13, this.tempRect);
         int var9 = this.tempRect.right + Math.round(var13.getTranslationX());
         int var11 = this.dividerDrawable.getIntrinsicWidth();
         int var10 = this.thickness;
         this.dividerDrawable.setBounds(var9 - var11 - var10, var4 + var6, var9, var3 - var7);
         this.dividerDrawable.draw(var1);
      }

      var1.restore();
   }

   private void drawForVerticalOrientation(Canvas var1, RecyclerView var2) {
      var1.save();
      boolean var12 = var2.getClipToPadding();
      int var7 = 0;
      int var3;
      int var4;
      if (var12) {
         var4 = var2.getPaddingLeft();
         var3 = var2.getWidth() - var2.getPaddingRight();
         var1.clipRect(var4, var2.getPaddingTop(), var3, var2.getHeight() - var2.getPaddingBottom());
      } else {
         var3 = var2.getWidth();
         var4 = 0;
      }

      int var5 = ViewCompat.getLayoutDirection(var2);
      int var6 = 1;
      if (var5 != 1) {
         var6 = 0;
      }

      if (var6) {
         var5 = this.insetEnd;
      } else {
         var5 = this.insetStart;
      }

      if (var6) {
         var6 = this.insetStart;
      } else {
         var6 = this.insetEnd;
      }

      for (int var8 = var2.getChildCount(); var7 < var8; var7++) {
         View var13 = var2.getChildAt(var7);
         var2.getDecoratedBoundsWithMargins(var13, this.tempRect);
         int var9 = this.tempRect.bottom + Math.round(var13.getTranslationY());
         int var10 = this.dividerDrawable.getIntrinsicHeight();
         int var11 = this.thickness;
         this.dividerDrawable.setBounds(var4 + var5, var9 - var10 - var11, var3 - var6, var9);
         this.dividerDrawable.draw(var1);
      }

      var1.restore();
   }

   public int getDividerColor() {
      return this.color;
   }

   public int getDividerInsetEnd() {
      return this.insetEnd;
   }

   public int getDividerInsetStart() {
      return this.insetStart;
   }

   public int getDividerThickness() {
      return this.thickness;
   }

   public void getItemOffsets(Rect var1, View var2, RecyclerView var3, State var4) {
      var1.set(0, 0, 0, 0);
      if (this.orientation == 1) {
         var1.bottom = this.dividerDrawable.getIntrinsicHeight() + this.thickness;
      } else {
         var1.right = this.dividerDrawable.getIntrinsicWidth() + this.thickness;
      }
   }

   public int getOrientation() {
      return this.orientation;
   }

   public void onDraw(Canvas var1, RecyclerView var2, State var3) {
      if (var2.getLayoutManager() != null) {
         if (this.orientation == 1) {
            this.drawForVerticalOrientation(var1, var2);
         } else {
            this.drawForHorizontalOrientation(var1, var2);
         }
      }
   }

   public void setDividerColor(int var1) {
      this.color = var1;
      Drawable var2 = DrawableCompat.wrap(this.dividerDrawable);
      this.dividerDrawable = var2;
      DrawableCompat.setTint(var2, var1);
   }

   public void setDividerColorResource(Context var1, int var2) {
      this.setDividerColor(ContextCompat.getColor(var1, var2));
   }

   public void setDividerInsetEnd(int var1) {
      this.insetEnd = var1;
   }

   public void setDividerInsetEndResource(Context var1, int var2) {
      this.setDividerInsetEnd(var1.getResources().getDimensionPixelOffset(var2));
   }

   public void setDividerInsetStart(int var1) {
      this.insetStart = var1;
   }

   public void setDividerInsetStartResource(Context var1, int var2) {
      this.setDividerInsetStart(var1.getResources().getDimensionPixelOffset(var2));
   }

   public void setDividerThickness(int var1) {
      this.thickness = var1;
   }

   public void setDividerThicknessResource(Context var1, int var2) {
      this.setDividerThickness(var1.getResources().getDimensionPixelSize(var2));
   }

   public void setOrientation(int var1) {
      if (var1 != 0 && var1 != 1) {
         StringBuilder var2 = new StringBuilder();
         var2.append("Invalid orientation: ");
         var2.append(var1);
         var2.append(". It should be either HORIZONTAL or VERTICAL");
         throw new IllegalArgumentException(var2.toString());
      } else {
         this.orientation = var1;
      }
   }
}
