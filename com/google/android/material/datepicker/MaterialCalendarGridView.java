package com.google.android.material.datepicker;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.view.View.MeasureSpec;
import android.widget.GridView;
import android.widget.ListAdapter;
import androidx.core.util.Pair;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.google.android.material.R;
import com.google.android.material.internal.ViewUtils;
import java.util.Calendar;

final class MaterialCalendarGridView extends GridView {
   private final Calendar dayCompute = UtcDates.getUtcCalendar();
   private final boolean nestedScrollable;

   public MaterialCalendarGridView(Context var1) {
      this(var1, null);
   }

   public MaterialCalendarGridView(Context var1, AttributeSet var2) {
      this(var1, var2, 0);
   }

   public MaterialCalendarGridView(Context var1, AttributeSet var2, int var3) {
      super(var1, var2, var3);
      if (MaterialDatePicker.isFullscreen(this.getContext())) {
         this.setNextFocusLeftId(R.id.cancel_button);
         this.setNextFocusRightId(R.id.confirm_button);
      }

      this.nestedScrollable = MaterialDatePicker.isNestedScrollable(this.getContext());
      ViewCompat.setAccessibilityDelegate(this, new AccessibilityDelegateCompat(this) {
         final MaterialCalendarGridView this$0;

         {
            this.this$0 = var1;
         }

         public void onInitializeAccessibilityNodeInfo(View var1, AccessibilityNodeInfoCompat var2) {
            super.onInitializeAccessibilityNodeInfo(var1, var2);
            var2.setCollectionInfo(null);
         }
      });
   }

   private void gainFocus(int var1, Rect var2) {
      if (var1 == 33) {
         this.setSelection(this.getAdapter().lastPositionInMonth());
      } else if (var1 == 130) {
         this.setSelection(this.getAdapter().firstPositionInMonth());
      } else {
         super.onFocusChanged(true, var1, var2);
      }
   }

   private View getChildAtPosition(int var1) {
      return this.getChildAt(var1 - this.getFirstVisiblePosition());
   }

   private static int horizontalMidPoint(View var0) {
      return var0.getLeft() + var0.getWidth() / 2;
   }

   private static boolean skipMonth(Long var0, Long var1, Long var2, Long var3) {
      boolean var5 = true;
      boolean var4 = var5;
      if (var0 != null) {
         var4 = var5;
         if (var1 != null) {
            var4 = var5;
            if (var2 != null) {
               if (var3 == null) {
                  var4 = var5;
               } else {
                  var4 = var5;
                  if (var2 <= var1) {
                     if (var3 < var0) {
                        var4 = var5;
                     } else {
                        var4 = false;
                     }
                  }
               }
            }
         }
      }

      return var4;
   }

   public MonthAdapter getAdapter() {
      return (MonthAdapter)super.getAdapter();
   }

   protected void onAttachedToWindow() {
      super.onAttachedToWindow();
      this.getAdapter().notifyDataSetChanged();
   }

   protected final void onDraw(Canvas var1) {
      super.onDraw(var1);
      MonthAdapter var23 = this.getAdapter();
      DateSelector var22 = var23.dateSelector;
      CalendarStyle var26 = var23.calendarStyle;
      int var5 = Math.max(var23.firstPositionInMonth(), this.getFirstVisiblePosition());
      int var4 = Math.min(var23.lastPositionInMonth(), this.getLastVisiblePosition());
      Long var25 = var23.getItem(var5);
      Long var24 = var23.getItem(var4);

      for (Pair var27 : var22.getSelectedRanges()) {
         if (var27.first != null && var27.second != null) {
            long var19 = (Long)var27.first;
            long var17 = (Long)var27.second;
            if (!skipMonth(var25, var24, var19, var17)) {
               boolean var21 = ViewUtils.isLayoutRtl(this);
               int var2;
               int var8;
               if (var19 < var25) {
                  if (var23.isFirstInRow(var5)) {
                     var2 = 0;
                  } else if (!var21) {
                     var2 = this.getChildAtPosition(var5 - 1).getRight();
                  } else {
                     var2 = this.getChildAtPosition(var5 - 1).getLeft();
                  }

                  var8 = var5;
               } else {
                  this.dayCompute.setTimeInMillis(var19);
                  var8 = var23.dayToPosition(this.dayCompute.get(5));
                  var2 = horizontalMidPoint(this.getChildAtPosition(var8));
               }

               int var3;
               int var9;
               if (var17 > var24) {
                  if (var23.isLastInRow(var4)) {
                     var3 = this.getWidth();
                  } else if (!var21) {
                     var3 = this.getChildAtPosition(var4).getRight();
                  } else {
                     var3 = this.getChildAtPosition(var4).getLeft();
                  }

                  var9 = var4;
               } else {
                  this.dayCompute.setTimeInMillis(var17);
                  var9 = var23.dayToPosition(this.dayCompute.get(5));
                  var3 = horizontalMidPoint(this.getChildAtPosition(var9));
               }

               int var11 = (int)var23.getItemId(var8);

               for (int var10 = (int)var23.getItemId(var9); var11 <= var10; var11++) {
                  int var16 = this.getNumColumns() * var11;
                  int var7 = var16 + this.getNumColumns() - 1;
                  View var30 = this.getChildAtPosition(var16);
                  int var14 = var30.getTop();
                  int var13 = var26.day.getTopInset();
                  int var12 = var30.getBottom();
                  int var15 = var26.day.getBottomInset();
                  int var6;
                  if (!var21) {
                     if (var16 > var8) {
                        var6 = 0;
                     } else {
                        var6 = var2;
                     }

                     if (var9 > var7) {
                        var7 = this.getWidth();
                     } else {
                        var7 = var3;
                     }
                  } else {
                     if (var9 > var7) {
                        var6 = 0;
                     } else {
                        var6 = var3;
                     }

                     if (var16 > var8) {
                        var7 = this.getWidth();
                     } else {
                        var7 = var2;
                     }
                  }

                  var1.drawRect((float)var6, (float)(var14 + var13), (float)var7, (float)(var12 - var15), var26.rangeFill);
               }
            }
         }
      }
   }

   protected void onFocusChanged(boolean var1, int var2, Rect var3) {
      if (var1) {
         this.gainFocus(var2, var3);
      } else {
         super.onFocusChanged(false, var2, var3);
      }
   }

   public boolean onKeyDown(int var1, KeyEvent var2) {
      if (!super.onKeyDown(var1, var2)) {
         return false;
      } else if (this.getSelectedItemPosition() == -1 || this.getSelectedItemPosition() >= this.getAdapter().firstPositionInMonth()) {
         return true;
      } else if (19 == var1) {
         this.setSelection(this.getAdapter().firstPositionInMonth());
         return true;
      } else {
         return false;
      }
   }

   public void onMeasure(int var1, int var2) {
      if (this.nestedScrollable) {
         super.onMeasure(var1, MeasureSpec.makeMeasureSpec(16777215, Integer.MIN_VALUE));
         this.getLayoutParams().height = this.getMeasuredHeight();
      } else {
         super.onMeasure(var1, var2);
      }
   }

   public final void setAdapter(ListAdapter var1) {
      if (var1 instanceof MonthAdapter) {
         super.setAdapter(var1);
      } else {
         throw new IllegalArgumentException(
            String.format("%1$s must have its Adapter set to a %2$s", MaterialCalendarGridView.class.getCanonicalName(), MonthAdapter.class.getCanonicalName())
         );
      }
   }

   public void setSelection(int var1) {
      if (var1 < this.getAdapter().firstPositionInMonth()) {
         super.setSelection(this.getAdapter().firstPositionInMonth());
      } else {
         super.setSelection(var1);
      }
   }
}
