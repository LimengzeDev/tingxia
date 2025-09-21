package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.View.MeasureSpec;
import android.view.ViewGroup.MarginLayoutParams;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.appcompat.R;
import androidx.core.view.GravityCompat;
import androidx.core.view.ViewCompat;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

public class LinearLayoutCompat extends ViewGroup {
   private static final String ACCESSIBILITY_CLASS_NAME = "androidx.appcompat.widget.LinearLayoutCompat";
   public static final int HORIZONTAL = 0;
   private static final int INDEX_BOTTOM = 2;
   private static final int INDEX_CENTER_VERTICAL = 0;
   private static final int INDEX_FILL = 3;
   private static final int INDEX_TOP = 1;
   public static final int SHOW_DIVIDER_BEGINNING = 1;
   public static final int SHOW_DIVIDER_END = 4;
   public static final int SHOW_DIVIDER_MIDDLE = 2;
   public static final int SHOW_DIVIDER_NONE = 0;
   public static final int VERTICAL = 1;
   private static final int VERTICAL_GRAVITY_COUNT = 4;
   private boolean mBaselineAligned = true;
   private int mBaselineAlignedChildIndex = -1;
   private int mBaselineChildTop = 0;
   private Drawable mDivider;
   private int mDividerHeight;
   private int mDividerPadding;
   private int mDividerWidth;
   private int mGravity = 8388659;
   private int[] mMaxAscent;
   private int[] mMaxDescent;
   private int mOrientation;
   private int mShowDividers;
   private int mTotalLength;
   private boolean mUseLargestChild;
   private float mWeightSum;

   public LinearLayoutCompat(Context var1) {
      this(var1, null);
   }

   public LinearLayoutCompat(Context var1, AttributeSet var2) {
      this(var1, var2, 0);
   }

   public LinearLayoutCompat(Context var1, AttributeSet var2, int var3) {
      super(var1, var2, var3);
      TintTypedArray var5 = TintTypedArray.obtainStyledAttributes(var1, var2, R.styleable.LinearLayoutCompat, var3, 0);
      ViewCompat.saveAttributeDataForStyleable(this, var1, R.styleable.LinearLayoutCompat, var2, var5.getWrappedTypeArray(), var3, 0);
      var3 = var5.getInt(R.styleable.LinearLayoutCompat_android_orientation, -1);
      if (var3 >= 0) {
         this.setOrientation(var3);
      }

      var3 = var5.getInt(R.styleable.LinearLayoutCompat_android_gravity, -1);
      if (var3 >= 0) {
         this.setGravity(var3);
      }

      boolean var4 = var5.getBoolean(R.styleable.LinearLayoutCompat_android_baselineAligned, true);
      if (!var4) {
         this.setBaselineAligned(var4);
      }

      this.mWeightSum = var5.getFloat(R.styleable.LinearLayoutCompat_android_weightSum, -1.0F);
      this.mBaselineAlignedChildIndex = var5.getInt(R.styleable.LinearLayoutCompat_android_baselineAlignedChildIndex, -1);
      this.mUseLargestChild = var5.getBoolean(R.styleable.LinearLayoutCompat_measureWithLargestChild, false);
      this.setDividerDrawable(var5.getDrawable(R.styleable.LinearLayoutCompat_divider));
      this.mShowDividers = var5.getInt(R.styleable.LinearLayoutCompat_showDividers, 0);
      this.mDividerPadding = var5.getDimensionPixelSize(R.styleable.LinearLayoutCompat_dividerPadding, 0);
      var5.recycle();
   }

   private void forceUniformHeight(int var1, int var2) {
      int var4 = MeasureSpec.makeMeasureSpec(this.getMeasuredHeight(), 1073741824);

      for (int var3 = 0; var3 < var1; var3++) {
         View var6 = this.getVirtualChildAt(var3);
         if (var6.getVisibility() != 8) {
            LinearLayoutCompat.LayoutParams var7 = (LinearLayoutCompat.LayoutParams)var6.getLayoutParams();
            if (var7.height == -1) {
               int var5 = var7.width;
               var7.width = var6.getMeasuredWidth();
               this.measureChildWithMargins(var6, var2, 0, var4, 0);
               var7.width = var5;
            }
         }
      }
   }

   private void forceUniformWidth(int var1, int var2) {
      int var4 = MeasureSpec.makeMeasureSpec(this.getMeasuredWidth(), 1073741824);

      for (int var3 = 0; var3 < var1; var3++) {
         View var6 = this.getVirtualChildAt(var3);
         if (var6.getVisibility() != 8) {
            LinearLayoutCompat.LayoutParams var7 = (LinearLayoutCompat.LayoutParams)var6.getLayoutParams();
            if (var7.width == -1) {
               int var5 = var7.height;
               var7.height = var6.getMeasuredHeight();
               this.measureChildWithMargins(var6, var4, 0, var2, 0);
               var7.height = var5;
            }
         }
      }
   }

   private void setChildFrame(View var1, int var2, int var3, int var4, int var5) {
      var1.layout(var2, var3, var4 + var2, var5 + var3);
   }

   protected boolean checkLayoutParams(android.view.ViewGroup.LayoutParams var1) {
      return var1 instanceof LinearLayoutCompat.LayoutParams;
   }

   void drawDividersHorizontal(Canvas var1) {
      int var4 = this.getVirtualChildCount();
      boolean var5 = ViewUtils.isLayoutRtl(this);

      for (int var2 = 0; var2 < var4; var2++) {
         View var6 = this.getVirtualChildAt(var2);
         if (var6 != null && var6.getVisibility() != 8 && this.hasDividerBeforeChildAt(var2)) {
            LinearLayoutCompat.LayoutParams var7 = (LinearLayoutCompat.LayoutParams)var6.getLayoutParams();
            int var3;
            if (var5) {
               var3 = var6.getRight() + var7.rightMargin;
            } else {
               var3 = var6.getLeft() - var7.leftMargin - this.mDividerWidth;
            }

            this.drawVerticalDivider(var1, var3);
         }
      }

      if (this.hasDividerBeforeChildAt(var4)) {
         int var9;
         label37: {
            View var12 = this.getVirtualChildAt(var4 - 1);
            int var10;
            if (var12 == null) {
               if (var5) {
                  var9 = this.getPaddingLeft();
                  break label37;
               }

               var10 = this.getWidth() - this.getPaddingRight();
               var9 = this.mDividerWidth;
            } else {
               LinearLayoutCompat.LayoutParams var11 = (LinearLayoutCompat.LayoutParams)var12.getLayoutParams();
               if (!var5) {
                  var9 = var12.getRight() + var11.rightMargin;
                  break label37;
               }

               var10 = var12.getLeft() - var11.leftMargin;
               var9 = this.mDividerWidth;
            }

            var9 = var10 - var9;
         }

         this.drawVerticalDivider(var1, var9);
      }
   }

   void drawDividersVertical(Canvas var1) {
      int var3 = this.getVirtualChildCount();

      for (int var2 = 0; var2 < var3; var2++) {
         View var4 = this.getVirtualChildAt(var2);
         if (var4 != null && var4.getVisibility() != 8 && this.hasDividerBeforeChildAt(var2)) {
            LinearLayoutCompat.LayoutParams var5 = (LinearLayoutCompat.LayoutParams)var4.getLayoutParams();
            this.drawHorizontalDivider(var1, var4.getTop() - var5.topMargin - this.mDividerHeight);
         }
      }

      if (this.hasDividerBeforeChildAt(var3)) {
         View var7 = this.getVirtualChildAt(var3 - 1);
         int var6;
         if (var7 == null) {
            var6 = this.getHeight() - this.getPaddingBottom() - this.mDividerHeight;
         } else {
            LinearLayoutCompat.LayoutParams var8 = (LinearLayoutCompat.LayoutParams)var7.getLayoutParams();
            var6 = var7.getBottom() + var8.bottomMargin;
         }

         this.drawHorizontalDivider(var1, var6);
      }
   }

   void drawHorizontalDivider(Canvas var1, int var2) {
      this.mDivider
         .setBounds(
            this.getPaddingLeft() + this.mDividerPadding, var2, this.getWidth() - this.getPaddingRight() - this.mDividerPadding, this.mDividerHeight + var2
         );
      this.mDivider.draw(var1);
   }

   void drawVerticalDivider(Canvas var1, int var2) {
      this.mDivider
         .setBounds(
            var2, this.getPaddingTop() + this.mDividerPadding, this.mDividerWidth + var2, this.getHeight() - this.getPaddingBottom() - this.mDividerPadding
         );
      this.mDivider.draw(var1);
   }

   protected LinearLayoutCompat.LayoutParams generateDefaultLayoutParams() {
      int var1 = this.mOrientation;
      if (var1 == 0) {
         return new LinearLayoutCompat.LayoutParams(-2, -2);
      } else {
         return var1 == 1 ? new LinearLayoutCompat.LayoutParams(-1, -2) : null;
      }
   }

   public LinearLayoutCompat.LayoutParams generateLayoutParams(AttributeSet var1) {
      return new LinearLayoutCompat.LayoutParams(this.getContext(), var1);
   }

   protected LinearLayoutCompat.LayoutParams generateLayoutParams(android.view.ViewGroup.LayoutParams var1) {
      return new LinearLayoutCompat.LayoutParams(var1);
   }

   public int getBaseline() {
      if (this.mBaselineAlignedChildIndex < 0) {
         return super.getBaseline();
      } else {
         int var1 = this.getChildCount();
         int var2 = this.mBaselineAlignedChildIndex;
         if (var1 > var2) {
            View var5 = this.getChildAt(var2);
            int var3 = var5.getBaseline();
            if (var3 == -1) {
               if (this.mBaselineAlignedChildIndex == 0) {
                  return -1;
               } else {
                  throw new RuntimeException("mBaselineAlignedChildIndex of LinearLayout points to a View that doesn't know how to get its baseline.");
               }
            } else {
               var2 = this.mBaselineChildTop;
               var1 = var2;
               if (this.mOrientation == 1) {
                  int var4 = this.mGravity & 112;
                  var1 = var2;
                  if (var4 != 48) {
                     if (var4 != 16) {
                        if (var4 != 80) {
                           var1 = var2;
                        } else {
                           var1 = this.getBottom() - this.getTop() - this.getPaddingBottom() - this.mTotalLength;
                        }
                     } else {
                        var1 = var2 + (this.getBottom() - this.getTop() - this.getPaddingTop() - this.getPaddingBottom() - this.mTotalLength) / 2;
                     }
                  }
               }

               return var1 + ((LinearLayoutCompat.LayoutParams)var5.getLayoutParams()).topMargin + var3;
            }
         } else {
            throw new RuntimeException("mBaselineAlignedChildIndex of LinearLayout set to an index that is out of bounds.");
         }
      }
   }

   public int getBaselineAlignedChildIndex() {
      return this.mBaselineAlignedChildIndex;
   }

   int getChildrenSkipCount(View var1, int var2) {
      return 0;
   }

   public Drawable getDividerDrawable() {
      return this.mDivider;
   }

   public int getDividerPadding() {
      return this.mDividerPadding;
   }

   public int getDividerWidth() {
      return this.mDividerWidth;
   }

   public int getGravity() {
      return this.mGravity;
   }

   int getLocationOffset(View var1) {
      return 0;
   }

   int getNextLocationOffset(View var1) {
      return 0;
   }

   public int getOrientation() {
      return this.mOrientation;
   }

   public int getShowDividers() {
      return this.mShowDividers;
   }

   View getVirtualChildAt(int var1) {
      return this.getChildAt(var1);
   }

   int getVirtualChildCount() {
      return this.getChildCount();
   }

   public float getWeightSum() {
      return this.mWeightSum;
   }

   protected boolean hasDividerBeforeChildAt(int var1) {
      boolean var2 = false;
      boolean var3 = false;
      boolean var4 = false;
      if (var1 == 0) {
         var2 = var4;
         if ((this.mShowDividers & 1) != 0) {
            var2 = true;
         }

         return var2;
      } else if (var1 == this.getChildCount()) {
         if ((this.mShowDividers & 4) != 0) {
            var2 = true;
         }

         return var2;
      } else {
         var2 = var3;
         if ((this.mShowDividers & 2) != 0) {
            var1--;

            while (true) {
               var2 = var3;
               if (var1 < 0) {
                  break;
               }

               if (this.getChildAt(var1).getVisibility() != 8) {
                  var2 = true;
                  break;
               }

               var1--;
            }
         }

         return var2;
      }
   }

   public boolean isBaselineAligned() {
      return this.mBaselineAligned;
   }

   public boolean isMeasureWithLargestChildEnabled() {
      return this.mUseLargestChild;
   }

   void layoutHorizontal(int var1, int var2, int var3, int var4) {
      boolean var18 = ViewUtils.isLayoutRtl(this);
      int var10 = this.getPaddingTop();
      int var12 = var4 - var2;
      int var14 = this.getPaddingBottom();
      int var13 = this.getPaddingBottom();
      int var8 = this.getVirtualChildCount();
      var2 = this.mGravity;
      var4 = var2 & 112;
      boolean var19 = this.mBaselineAligned;
      int[] var20 = this.mMaxAscent;
      int[] var23 = this.mMaxDescent;
      var2 = GravityCompat.getAbsoluteGravity(8388615 & var2, ViewCompat.getLayoutDirection(this));
      if (var2 != 1) {
         if (var2 != 5) {
            var2 = this.getPaddingLeft();
         } else {
            var2 = this.getPaddingLeft() + var3 - var1 - this.mTotalLength;
         }
      } else {
         var2 = this.getPaddingLeft() + (var3 - var1 - this.mTotalLength) / 2;
      }

      byte var6;
      int var7;
      if (var18) {
         var7 = var8 - 1;
         var6 = -1;
      } else {
         var7 = 0;
         var6 = 1;
      }

      int var5 = 0;
      var3 = var4;

      for (int var35 = var10; var5 < var8; var5++) {
         int var16 = var7 + var6 * var5;
         View var21 = this.getVirtualChildAt(var16);
         if (var21 == null) {
            var2 += this.measureNullChild(var16);
         } else if (var21.getVisibility() != 8) {
            int var15 = var21.getMeasuredWidth();
            int var17 = var21.getMeasuredHeight();
            LinearLayoutCompat.LayoutParams var22 = (LinearLayoutCompat.LayoutParams)var21.getLayoutParams();
            int var9;
            if (var19 && var22.height != -1) {
               var9 = var21.getBaseline();
            } else {
               var9 = -1;
            }

            int var11 = var22.gravity;
            var1 = var11;
            if (var11 < 0) {
               var1 = var3;
            }

            var1 &= 112;
            if (var1 != 16) {
               if (var1 != 48) {
                  if (var1 != 80) {
                     var1 = var35;
                  } else {
                     var11 = var12 - var14 - var17 - var22.bottomMargin;
                     var1 = var11;
                     if (var9 != -1) {
                        var1 = var21.getMeasuredHeight();
                        var1 = var11 - (var23[2] - (var1 - var9));
                     }
                  }
               } else {
                  var11 = var22.topMargin + var35;
                  var1 = var11;
                  if (var9 != -1) {
                     var1 = var11 + (var20[1] - var9);
                  }
               }
            } else {
               var1 = (var12 - var10 - var13 - var17) / 2 + var35 + var22.topMargin - var22.bottomMargin;
            }

            var9 = var2;
            if (this.hasDividerBeforeChildAt(var16)) {
               var9 = var2 + this.mDividerWidth;
            }

            var2 = var22.leftMargin + var9;
            this.setChildFrame(var21, var2 + this.getLocationOffset(var21), var1, var15, var17);
            var1 = var22.rightMargin;
            var9 = this.getNextLocationOffset(var21);
            var5 += this.getChildrenSkipCount(var21, var16);
            var2 += var15 + var1 + var9;
         }
      }
   }

   void layoutVertical(int var1, int var2, int var3, int var4) {
      int var5 = this.getPaddingLeft();
      int var10 = var3 - var1;
      int var6 = this.getPaddingRight();
      int var9 = this.getPaddingRight();
      int var7 = this.getVirtualChildCount();
      int var8 = this.mGravity;
      var1 = var8 & 112;
      if (var1 != 16) {
         if (var1 != 80) {
            var1 = this.getPaddingTop();
         } else {
            var1 = this.getPaddingTop() + var4 - var2 - this.mTotalLength;
         }
      } else {
         var1 = this.getPaddingTop() + (var4 - var2 - this.mTotalLength) / 2;
      }

      var2 = 0;

      while (var2 < var7) {
         View var13 = this.getVirtualChildAt(var2);
         if (var13 == null) {
            var3 = var1 + this.measureNullChild(var2);
            var4 = var2;
         } else {
            var3 = var1;
            var4 = var2;
            if (var13.getVisibility() != 8) {
               int var12 = var13.getMeasuredWidth();
               int var11 = var13.getMeasuredHeight();
               LinearLayoutCompat.LayoutParams var14 = (LinearLayoutCompat.LayoutParams)var13.getLayoutParams();
               var4 = var14.gravity;
               var3 = var4;
               if (var4 < 0) {
                  var3 = var8 & 8388615;
               }

               label39: {
                  var3 = GravityCompat.getAbsoluteGravity(var3, ViewCompat.getLayoutDirection(this)) & 7;
                  if (var3 != 1) {
                     if (var3 != 5) {
                        var3 = var14.leftMargin + var5;
                        break label39;
                     }

                     var4 = var10 - var6 - var12;
                     var3 = var14.rightMargin;
                  } else {
                     var4 = (var10 - var5 - var9 - var12) / 2 + var5 + var14.leftMargin;
                     var3 = var14.rightMargin;
                  }

                  var3 = var4 - var3;
               }

               var4 = var1;
               if (this.hasDividerBeforeChildAt(var2)) {
                  var4 = var1 + this.mDividerHeight;
               }

               var1 = var4 + var14.topMargin;
               this.setChildFrame(var13, var3, var1 + this.getLocationOffset(var13), var12, var11);
               var12 = var14.bottomMargin;
               var3 = this.getNextLocationOffset(var13);
               var4 = var2 + this.getChildrenSkipCount(var13, var2);
               var3 = var1 + var11 + var12 + var3;
            }
         }

         var2 = var4 + 1;
         var1 = var3;
      }
   }

   void measureChildBeforeLayout(View var1, int var2, int var3, int var4, int var5, int var6) {
      this.measureChildWithMargins(var1, var3, var4, var5, var6);
   }

   void measureHorizontal(int var1, int var2) {
      this.mTotalLength = 0;
      int var16 = this.getVirtualChildCount();
      int var21 = MeasureSpec.getMode(var1);
      int var20 = MeasureSpec.getMode(var2);
      if (this.mMaxAscent == null || this.mMaxDescent == null) {
         this.mMaxAscent = new int[4];
         this.mMaxDescent = new int[4];
      }

      int[] var26 = this.mMaxAscent;
      int[] var25 = this.mMaxDescent;
      var26[3] = -1;
      var26[2] = -1;
      var26[1] = -1;
      var26[0] = -1;
      var25[3] = -1;
      var25[2] = -1;
      var25[1] = -1;
      var25[0] = -1;
      boolean var23 = this.mBaselineAligned;
      boolean var24 = this.mUseLargestChild;
      boolean var15;
      if (var21 == 1073741824) {
         var15 = true;
      } else {
         var15 = false;
      }

      float var3 = 0.0F;
      int var8 = 0;
      int var7 = 0;
      int var13 = 0;
      int var6 = 0;
      int var11 = 0;
      int var12 = 0;
      int var9 = 0;
      int var5 = 1;
      boolean var10 = false;

      while (var8 < var16) {
         int var14;
         label324: {
            View var28 = this.getVirtualChildAt(var8);
            if (var28 == null) {
               this.mTotalLength = this.mTotalLength + this.measureNullChild(var8);
            } else {
               if (var28.getVisibility() != 8) {
                  if (this.hasDividerBeforeChildAt(var8)) {
                     this.mTotalLength = this.mTotalLength + this.mDividerWidth;
                  }

                  LinearLayoutCompat.LayoutParams var27;
                  label365: {
                     var27 = (LinearLayoutCompat.LayoutParams)var28.getLayoutParams();
                     var3 += var27.weight;
                     if (var21 == 1073741824 && var27.width == 0 && var27.weight > 0.0F) {
                        if (var15) {
                           this.mTotalLength = this.mTotalLength + var27.leftMargin + var27.rightMargin;
                        } else {
                           var14 = this.mTotalLength;
                           this.mTotalLength = Math.max(var14, var27.leftMargin + var14 + var27.rightMargin);
                        }

                        if (!var23) {
                           var12 = 1;
                           break label365;
                        }

                        var14 = MeasureSpec.makeMeasureSpec(0, 0);
                        var28.measure(var14, var14);
                        var14 = var7;
                     } else {
                        if (var27.width == 0 && var27.weight > 0.0F) {
                           var27.width = -2;
                           var14 = 0;
                        } else {
                           var14 = Integer.MIN_VALUE;
                        }

                        int var17;
                        if (var3 == 0.0F) {
                           var17 = this.mTotalLength;
                        } else {
                           var17 = 0;
                        }

                        this.measureChildBeforeLayout(var28, var8, var1, var17, var2, 0);
                        if (var14 != Integer.MIN_VALUE) {
                           var27.width = var14;
                        }

                        var17 = var28.getMeasuredWidth();
                        if (var15) {
                           this.mTotalLength = this.mTotalLength + var27.leftMargin + var17 + var27.rightMargin + this.getNextLocationOffset(var28);
                        } else {
                           var14 = this.mTotalLength;
                           this.mTotalLength = Math.max(var14, var14 + var17 + var27.leftMargin + var27.rightMargin + this.getNextLocationOffset(var28));
                        }

                        var14 = var7;
                        if (var24) {
                           var14 = Math.max(var17, var7);
                        }
                     }

                     var7 = var14;
                  }

                  boolean var65;
                  if (var20 != 1073741824 && var27.height == -1) {
                     var65 = true;
                     var10 = true;
                  } else {
                     var65 = false;
                  }

                  int var73 = var27.topMargin + var27.bottomMargin;
                  int var18 = var28.getMeasuredHeight() + var73;
                  int var19 = View.combineMeasuredStates(var9, var28.getMeasuredState());
                  if (var23) {
                     int var22 = var28.getBaseline();
                     if (var22 != -1) {
                        if (var27.gravity < 0) {
                           var9 = this.mGravity;
                        } else {
                           var9 = var27.gravity;
                        }

                        var9 = ((var9 & 112) >> 4 & -2) >> 1;
                        var26[var9] = Math.max(var26[var9], var22);
                        var25[var9] = Math.max(var25[var9], var18 - var22);
                     }
                  }

                  var13 = Math.max(var13, var18);
                  if (var5 && var27.height == -1) {
                     var5 = 1;
                  } else {
                     var5 = 0;
                  }

                  if (var27.weight > 0.0F) {
                     if (!var65) {
                        var73 = var18;
                     }

                     var9 = Math.max(var11, var73);
                  } else {
                     if (!var65) {
                        var73 = var18;
                     }

                     var6 = Math.max(var6, var73);
                     var9 = var11;
                  }

                  var8 += this.getChildrenSkipCount(var28, var8);
                  var14 = var19;
                  var11 = var9;
                  break label324;
               }

               var8 += this.getChildrenSkipCount(var28, var8);
            }

            var14 = var9;
         }

         var8++;
         var9 = var14;
      }

      if (this.mTotalLength > 0 && this.hasDividerBeforeChildAt(var16)) {
         this.mTotalLength = this.mTotalLength + this.mDividerWidth;
      }

      if (var26[1] == -1 && var26[0] == -1 && var26[2] == -1 && var26[3] == -1) {
         var8 = var13;
      } else {
         var8 = Math.max(
            var13, Math.max(var26[3], Math.max(var26[0], Math.max(var26[1], var26[2]))) + Math.max(var25[3], Math.max(var25[0], Math.max(var25[1], var25[2])))
         );
      }

      int var66;
      var13 = var9;
      var66 = var8;
      label280:
      if (var24) {
         if (var21 != Integer.MIN_VALUE) {
            var66 = var8;
            if (var21 != 0) {
               break label280;
            }
         }

         this.mTotalLength = 0;
         var9 = 0;

         while (true) {
            var66 = var8;
            if (var9 >= var16) {
               break;
            }

            View var81 = this.getVirtualChildAt(var9);
            if (var81 == null) {
               this.mTotalLength = this.mTotalLength + this.measureNullChild(var9);
            } else if (var81.getVisibility() == 8) {
               var9 += this.getChildrenSkipCount(var81, var9);
            } else {
               LinearLayoutCompat.LayoutParams var79 = (LinearLayoutCompat.LayoutParams)var81.getLayoutParams();
               if (var15) {
                  this.mTotalLength = this.mTotalLength + var79.leftMargin + var7 + var79.rightMargin + this.getNextLocationOffset(var81);
               } else {
                  var66 = this.mTotalLength;
                  this.mTotalLength = Math.max(var66, var66 + var7 + var79.leftMargin + var79.rightMargin + this.getNextLocationOffset(var81));
               }
            }

            var9++;
         }
      }

      var8 = this.mTotalLength + this.getPaddingLeft() + this.getPaddingRight();
      this.mTotalLength = var8;
      int var77 = View.resolveSizeAndState(Math.max(var8, this.getSuggestedMinimumWidth()), var1, 0);
      int var74 = (16777215 & var77) - this.mTotalLength;
      if (!var12 && (var74 == 0 || !(var3 > 0.0F))) {
         var9 = Math.max(var6, var11);
         if (var24 && var21 != 1073741824) {
            for (int var34 = 0; var34 < var16; var34++) {
               View var78 = this.getVirtualChildAt(var34);
               if (var78 != null && var78.getVisibility() != 8 && ((LinearLayoutCompat.LayoutParams)var78.getLayoutParams()).weight > 0.0F) {
                  var78.measure(MeasureSpec.makeMeasureSpec(var7, 1073741824), MeasureSpec.makeMeasureSpec(var78.getMeasuredHeight(), 1073741824));
               }
            }
         }

         var8 = var16;
         var7 = var66;
         var6 = var9;
      } else {
         float var4 = this.mWeightSum;
         if (var4 > 0.0F) {
            var3 = var4;
         }

         var26[3] = -1;
         var26[2] = -1;
         var26[1] = -1;
         var26[0] = -1;
         var25[3] = -1;
         var25[2] = -1;
         var25[1] = -1;
         var25[0] = -1;
         this.mTotalLength = 0;
         var11 = -1;
         var13 = 0;
         boolean var39 = (boolean)var5;
         var7 = var16;
         var5 = var9;
         var9 = var6;

         for (int var31 = var74; var13 < var7; var13++) {
            View var82 = this.getVirtualChildAt(var13);
            if (var82 != null && var82.getVisibility() != 8) {
               LinearLayoutCompat.LayoutParams var80 = (LinearLayoutCompat.LayoutParams)var82.getLayoutParams();
               var4 = var80.weight;
               if (var4 > 0.0F) {
                  var66 = (int)((float)var31 * var4 / var3);
                  var74 = getChildMeasureSpec(var2, this.getPaddingTop() + this.getPaddingBottom() + var80.topMargin + var80.bottomMargin, var80.height);
                  if (var80.width == 0 && var21 == 1073741824) {
                     if (var66 > 0) {
                        var12 = var66;
                     } else {
                        var12 = 0;
                     }

                     var82.measure(MeasureSpec.makeMeasureSpec(var12, 1073741824), var74);
                  } else {
                     var16 = var82.getMeasuredWidth() + var66;
                     var12 = var16;
                     if (var16 < 0) {
                        var12 = 0;
                     }

                     var82.measure(MeasureSpec.makeMeasureSpec(var12, 1073741824), var74);
                  }

                  var5 = View.combineMeasuredStates(var5, var82.getMeasuredState() & 0xFF000000);
                  var3 -= var4;
                  var31 -= var66;
               }

               if (var15) {
                  this.mTotalLength = this.mTotalLength + var82.getMeasuredWidth() + var80.leftMargin + var80.rightMargin + this.getNextLocationOffset(var82);
               } else {
                  var12 = this.mTotalLength;
                  this.mTotalLength = Math.max(
                     var12, var82.getMeasuredWidth() + var12 + var80.leftMargin + var80.rightMargin + this.getNextLocationOffset(var82)
                  );
               }

               boolean var56;
               if (var20 != 1073741824 && var80.height == -1) {
                  var56 = 1;
               } else {
                  var56 = 0;
               }

               var74 = var80.topMargin + var80.bottomMargin;
               var16 = var82.getMeasuredHeight() + var74;
               var66 = Math.max(var11, var16);
               if (var56) {
                  var11 = var74;
               } else {
                  var11 = var16;
               }

               var11 = Math.max(var9, var11);
               if (var39 && var80.height == -1) {
                  var39 = true;
               } else {
                  var39 = false;
               }

               if (var23) {
                  var56 = var82.getBaseline();
                  if (var56 != -1) {
                     if (var80.gravity < 0) {
                        var9 = this.mGravity;
                     } else {
                        var9 = var80.gravity;
                     }

                     var9 = ((var9 & 112) >> 4 & -2) >> 1;
                     var26[var9] = Math.max(var26[var9], var56);
                     var25[var9] = Math.max(var25[var9], var16 - var56);
                  }
               }

               var9 = var11;
               var11 = var66;
            }
         }

         this.mTotalLength = this.mTotalLength + this.getPaddingLeft() + this.getPaddingRight();
         if (var26[1] == -1 && var26[0] == -1 && var26[2] == -1 && var26[3] == -1) {
            var6 = var11;
         } else {
            var6 = Math.max(
               var11,
               Math.max(var26[3], Math.max(var26[0], Math.max(var26[1], var26[2]))) + Math.max(var25[3], Math.max(var25[0], Math.max(var25[1], var25[2])))
            );
         }

         var13 = var5;
         var5 = var39;
         var8 = var7;
         var7 = var6;
         var6 = var9;
      }

      if (var5 || var20 == 1073741824) {
         var6 = var7;
      }

      this.setMeasuredDimension(
         var77 | var13 & 0xFF000000,
         View.resolveSizeAndState(Math.max(var6 + this.getPaddingTop() + this.getPaddingBottom(), this.getSuggestedMinimumHeight()), var2, var13 << 16)
      );
      if (var10) {
         this.forceUniformHeight(var8, var1);
      }
   }

   int measureNullChild(int var1) {
      return 0;
   }

   void measureVertical(int var1, int var2) {
      this.mTotalLength = 0;
      int var14 = this.getVirtualChildCount();
      int var20 = MeasureSpec.getMode(var1);
      int var15 = MeasureSpec.getMode(var2);
      int var21 = this.mBaselineAlignedChildIndex;
      boolean var23 = this.mUseLargestChild;
      float var3 = 0.0F;
      int var6 = 0;
      int var13 = 0;
      int var9 = 0;
      int var5 = 0;
      int var8 = 0;
      int var11 = 0;
      int var12 = 0;
      int var7 = 1;

      boolean var10;
      for (var10 = false; var11 < var14; var11++) {
         View var25 = this.getVirtualChildAt(var11);
         if (var25 == null) {
            this.mTotalLength = this.mTotalLength + this.measureNullChild(var11);
         } else if (var25.getVisibility() == 8) {
            var11 += this.getChildrenSkipCount(var25, var11);
         } else {
            if (this.hasDividerBeforeChildAt(var11)) {
               this.mTotalLength = this.mTotalLength + this.mDividerHeight;
            }

            LinearLayoutCompat.LayoutParams var24 = (LinearLayoutCompat.LayoutParams)var25.getLayoutParams();
            var3 += var24.weight;
            if (var15 == 1073741824 && var24.height == 0 && var24.weight > 0.0F) {
               var12 = this.mTotalLength;
               this.mTotalLength = Math.max(var12, var24.topMargin + var12 + var24.bottomMargin);
               var12 = 1;
            } else {
               int var16;
               if (var24.height == 0 && var24.weight > 0.0F) {
                  var24.height = -2;
                  var16 = 0;
               } else {
                  var16 = Integer.MIN_VALUE;
               }

               int var17;
               if (var3 == 0.0F) {
                  var17 = this.mTotalLength;
               } else {
                  var17 = 0;
               }

               this.measureChildBeforeLayout(var25, var11, var1, 0, var2, var17);
               if (var16 != Integer.MIN_VALUE) {
                  var24.height = var16;
               }

               var16 = var25.getMeasuredHeight();
               var17 = this.mTotalLength;
               this.mTotalLength = Math.max(var17, var17 + var16 + var24.topMargin + var24.bottomMargin + this.getNextLocationOffset(var25));
               if (var23) {
                  var9 = Math.max(var16, var9);
               }
            }

            if (var21 >= 0 && var21 == var11 + 1) {
               this.mBaselineChildTop = this.mTotalLength;
            }

            if (var11 < var21 && var24.weight > 0.0F) {
               throw new RuntimeException(
                  "A child of LinearLayout with index less than mBaselineAlignedChildIndex has weight > 0, which won't work.  Either remove the weight, or don't set mBaselineAlignedChildIndex."
               );
            }

            boolean var52;
            if (var20 != 1073741824 && var24.width == -1) {
               var52 = true;
               var10 = true;
            } else {
               var52 = false;
            }

            int var58 = var24.leftMargin + var24.rightMargin;
            int var18 = var25.getMeasuredWidth() + var58;
            var13 = Math.max(var13, var18);
            int var19 = View.combineMeasuredStates(var6, var25.getMeasuredState());
            boolean var30;
            if (var7 && var24.width == -1) {
               var30 = true;
            } else {
               var30 = false;
            }

            if (var24.weight > 0.0F) {
               if (!var52) {
                  var58 = var18;
               }

               var5 = Math.max(var5, var58);
               var7 = var8;
            } else {
               if (!var52) {
                  var58 = var18;
               }

               var7 = Math.max(var8, var58);
            }

            var58 = this.getChildrenSkipCount(var25, var11);
            var8 = var7;
            var11 += var58;
            var7 = var30;
            var6 = var19;
         }
      }

      if (this.mTotalLength > 0 && this.hasDividerBeforeChildAt(var14)) {
         this.mTotalLength = this.mTotalLength + this.mDividerHeight;
      }

      if (var23 && (var15 == Integer.MIN_VALUE || var15 == 0)) {
         this.mTotalLength = 0;

         for (int var41 = 0; var41 < var14; var41++) {
            View var64 = this.getVirtualChildAt(var41);
            if (var64 == null) {
               this.mTotalLength = this.mTotalLength + this.measureNullChild(var41);
            } else if (var64.getVisibility() == 8) {
               var41 += this.getChildrenSkipCount(var64, var41);
            } else {
               LinearLayoutCompat.LayoutParams var67 = (LinearLayoutCompat.LayoutParams)var64.getLayoutParams();
               int var53 = this.mTotalLength;
               this.mTotalLength = Math.max(var53, var53 + var9 + var67.topMargin + var67.bottomMargin + this.getNextLocationOffset(var64));
            }
         }
      }

      var11 = this.mTotalLength + this.getPaddingTop() + this.getPaddingBottom();
      this.mTotalLength = var11;
      int var60 = View.resolveSizeAndState(Math.max(var11, this.getSuggestedMinimumHeight()), var2, 0);
      var11 = (16777215 & var60) - this.mTotalLength;
      if (!var12 && (var11 == 0 || !(var3 > 0.0F))) {
         var8 = Math.max(var8, var5);
         if (var23 && var15 != 1073741824) {
            for (int var29 = 0; var29 < var14; var29++) {
               View var66 = this.getVirtualChildAt(var29);
               if (var66 != null && var66.getVisibility() != 8 && ((LinearLayoutCompat.LayoutParams)var66.getLayoutParams()).weight > 0.0F) {
                  var66.measure(MeasureSpec.makeMeasureSpec(var66.getMeasuredWidth(), 1073741824), MeasureSpec.makeMeasureSpec(var9, 1073741824));
               }
            }
         }

         var5 = var8;
         var9 = var13;
      } else {
         float var4 = this.mWeightSum;
         if (var4 > 0.0F) {
            var3 = var4;
         }

         this.mTotalLength = 0;
         var5 = var6;
         int var44 = 0;
         var6 = var11;

         for (var9 = var13; var44 < var14; var44++) {
            View var65 = this.getVirtualChildAt(var44);
            if (var65.getVisibility() != 8) {
               LinearLayoutCompat.LayoutParams var68 = (LinearLayoutCompat.LayoutParams)var65.getLayoutParams();
               var4 = var68.weight;
               if (var4 > 0.0F) {
                  var13 = (int)((float)var6 * var4 / var3);
                  int var54 = this.getPaddingLeft();
                  int var62 = this.getPaddingRight();
                  int var61 = var68.leftMargin;
                  var21 = var68.rightMargin;
                  int var22 = var68.width;
                  var12 = var6 - var13;
                  var54 = getChildMeasureSpec(var1, var54 + var62 + var61 + var21, var22);
                  if (var68.height == 0 && var15 == 1073741824) {
                     if (var13 > 0) {
                        var6 = var13;
                     } else {
                        var6 = 0;
                     }

                     var65.measure(var54, MeasureSpec.makeMeasureSpec(var6, 1073741824));
                  } else {
                     var13 = var65.getMeasuredHeight() + var13;
                     var6 = var13;
                     if (var13 < 0) {
                        var6 = 0;
                     }

                     var65.measure(var54, MeasureSpec.makeMeasureSpec(var6, 1073741824));
                  }

                  var5 = View.combineMeasuredStates(var5, var65.getMeasuredState() & -256);
                  var3 -= var4;
                  var6 = var12;
               }

               var13 = var68.leftMargin + var68.rightMargin;
               int var56 = var65.getMeasuredWidth() + var13;
               var12 = Math.max(var9, var56);
               boolean var38;
               if (var20 != 1073741824 && var68.width == -1) {
                  var38 = 1;
               } else {
                  var38 = 0;
               }

               if (var38) {
                  var38 = var13;
               } else {
                  var38 = var56;
               }

               var8 = Math.max(var8, var38);
               if (var7 && var68.width == -1) {
                  var7 = 1;
               } else {
                  var7 = 0;
               }

               var38 = this.mTotalLength;
               this.mTotalLength = Math.max(var38, var65.getMeasuredHeight() + var38 + var68.topMargin + var68.bottomMargin + this.getNextLocationOffset(var65));
               var9 = var12;
            }
         }

         this.mTotalLength = this.mTotalLength + this.getPaddingTop() + this.getPaddingBottom();
         var6 = var5;
         var5 = var8;
      }

      if (var7 || var20 == 1073741824) {
         var5 = var9;
      }

      this.setMeasuredDimension(
         View.resolveSizeAndState(Math.max(var5 + this.getPaddingLeft() + this.getPaddingRight(), this.getSuggestedMinimumWidth()), var1, var6), var60
      );
      if (var10) {
         this.forceUniformWidth(var14, var2);
      }
   }

   protected void onDraw(Canvas var1) {
      if (this.mDivider != null) {
         if (this.mOrientation == 1) {
            this.drawDividersVertical(var1);
         } else {
            this.drawDividersHorizontal(var1);
         }
      }
   }

   public void onInitializeAccessibilityEvent(AccessibilityEvent var1) {
      super.onInitializeAccessibilityEvent(var1);
      var1.setClassName("androidx.appcompat.widget.LinearLayoutCompat");
   }

   public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo var1) {
      super.onInitializeAccessibilityNodeInfo(var1);
      var1.setClassName("androidx.appcompat.widget.LinearLayoutCompat");
   }

   protected void onLayout(boolean var1, int var2, int var3, int var4, int var5) {
      if (this.mOrientation == 1) {
         this.layoutVertical(var2, var3, var4, var5);
      } else {
         this.layoutHorizontal(var2, var3, var4, var5);
      }
   }

   protected void onMeasure(int var1, int var2) {
      if (this.mOrientation == 1) {
         this.measureVertical(var1, var2);
      } else {
         this.measureHorizontal(var1, var2);
      }
   }

   public void setBaselineAligned(boolean var1) {
      this.mBaselineAligned = var1;
   }

   public void setBaselineAlignedChildIndex(int var1) {
      if (var1 >= 0 && var1 < this.getChildCount()) {
         this.mBaselineAlignedChildIndex = var1;
      } else {
         StringBuilder var2 = new StringBuilder();
         var2.append("base aligned child index out of range (0, ");
         var2.append(this.getChildCount());
         var2.append(")");
         throw new IllegalArgumentException(var2.toString());
      }
   }

   public void setDividerDrawable(Drawable var1) {
      if (var1 != this.mDivider) {
         this.mDivider = var1;
         boolean var2 = false;
         if (var1 != null) {
            this.mDividerWidth = var1.getIntrinsicWidth();
            this.mDividerHeight = var1.getIntrinsicHeight();
         } else {
            this.mDividerWidth = 0;
            this.mDividerHeight = 0;
         }

         if (var1 == null) {
            var2 = true;
         }

         this.setWillNotDraw(var2);
         this.requestLayout();
      }
   }

   public void setDividerPadding(int var1) {
      this.mDividerPadding = var1;
   }

   public void setGravity(int var1) {
      if (this.mGravity != var1) {
         int var2 = var1;
         if ((8388615 & var1) == 0) {
            var2 = var1 | 8388611;
         }

         var1 = var2;
         if ((var2 & 112) == 0) {
            var1 = var2 | 48;
         }

         this.mGravity = var1;
         this.requestLayout();
      }
   }

   public void setHorizontalGravity(int var1) {
      var1 &= 8388615;
      int var2 = this.mGravity;
      if ((8388615 & var2) != var1) {
         this.mGravity = var1 | -8388616 & var2;
         this.requestLayout();
      }
   }

   public void setMeasureWithLargestChildEnabled(boolean var1) {
      this.mUseLargestChild = var1;
   }

   public void setOrientation(int var1) {
      if (this.mOrientation != var1) {
         this.mOrientation = var1;
         this.requestLayout();
      }
   }

   public void setShowDividers(int var1) {
      if (var1 != this.mShowDividers) {
         this.requestLayout();
      }

      this.mShowDividers = var1;
   }

   public void setVerticalGravity(int var1) {
      int var2 = var1 & 112;
      var1 = this.mGravity;
      if ((var1 & 112) != var2) {
         this.mGravity = var2 | var1 & -113;
         this.requestLayout();
      }
   }

   public void setWeightSum(float var1) {
      this.mWeightSum = Math.max(0.0F, var1);
   }

   public boolean shouldDelayChildPressedState() {
      return false;
   }

   @Retention(RetentionPolicy.SOURCE)
   public @interface DividerMode {
   }

   public static class LayoutParams extends android.widget.LinearLayout.LayoutParams {
      public LayoutParams(int var1, int var2) {
         super(var1, var2);
      }

      public LayoutParams(int var1, int var2, float var3) {
         super(var1, var2, var3);
      }

      public LayoutParams(Context var1, AttributeSet var2) {
         super(var1, var2);
      }

      public LayoutParams(android.view.ViewGroup.LayoutParams var1) {
         super(var1);
      }

      public LayoutParams(MarginLayoutParams var1) {
         super(var1);
      }
   }

   @Retention(RetentionPolicy.SOURCE)
   public @interface OrientationMode {
   }
}
