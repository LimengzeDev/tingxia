package com.google.android.material.datepicker;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.os.Bundle;
import android.os.Build.VERSION;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.View.OnClickListener;
import android.widget.GridView;
import androidx.core.util.Pair;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.PagerSnapHelper;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.ItemDecoration;
import androidx.recyclerview.widget.RecyclerView.OnScrollListener;
import androidx.recyclerview.widget.RecyclerView.State;
import com.google.android.material.R;
import com.google.android.material.button.MaterialButton;
import java.util.Calendar;
import java.util.Iterator;

public final class MaterialCalendar<S> extends PickerFragment<S> {
   private static final String CALENDAR_CONSTRAINTS_KEY = "CALENDAR_CONSTRAINTS_KEY";
   private static final String CURRENT_MONTH_KEY = "CURRENT_MONTH_KEY";
   private static final String GRID_SELECTOR_KEY = "GRID_SELECTOR_KEY";
   static final Object MONTHS_VIEW_GROUP_TAG = "MONTHS_VIEW_GROUP_TAG";
   static final Object NAVIGATION_NEXT_TAG = "NAVIGATION_NEXT_TAG";
   static final Object NAVIGATION_PREV_TAG = "NAVIGATION_PREV_TAG";
   static final Object SELECTOR_TOGGLE_TAG = "SELECTOR_TOGGLE_TAG";
   private static final int SMOOTH_SCROLL_MAX = 3;
   private static final String THEME_RES_ID_KEY = "THEME_RES_ID_KEY";
   private CalendarConstraints calendarConstraints;
   private MaterialCalendar.CalendarSelector calendarSelector;
   private CalendarStyle calendarStyle;
   private Month current;
   private DateSelector<S> dateSelector;
   private View dayFrame;
   private RecyclerView recyclerView;
   private int themeResId;
   private View yearFrame;
   private RecyclerView yearSelector;

   private void addActionsToMonthNavigation(View var1, MonthsPagerAdapter var2) {
      MaterialButton var5 = (MaterialButton)var1.findViewById(R.id.month_navigation_fragment_toggle);
      var5.setTag(SELECTOR_TOGGLE_TAG);
      ViewCompat.setAccessibilityDelegate(var5, new AccessibilityDelegateCompat(this) {
         final MaterialCalendar this$0;

         {
            this.this$0 = var1;
         }

         public void onInitializeAccessibilityNodeInfo(View var1, AccessibilityNodeInfoCompat var2) {
            super.onInitializeAccessibilityNodeInfo(var1, var2);
            String var3;
            if (this.this$0.dayFrame.getVisibility() == 0) {
               var3 = this.this$0.getString(R.string.mtrl_picker_toggle_to_year_selection);
            } else {
               var3 = this.this$0.getString(R.string.mtrl_picker_toggle_to_day_selection);
            }

            var2.setHintText(var3);
         }
      });
      MaterialButton var3 = (MaterialButton)var1.findViewById(R.id.month_navigation_previous);
      var3.setTag(NAVIGATION_PREV_TAG);
      MaterialButton var4 = (MaterialButton)var1.findViewById(R.id.month_navigation_next);
      var4.setTag(NAVIGATION_NEXT_TAG);
      this.yearFrame = var1.findViewById(R.id.mtrl_calendar_year_selector_frame);
      this.dayFrame = var1.findViewById(R.id.mtrl_calendar_day_selector_frame);
      this.setSelector(MaterialCalendar.CalendarSelector.DAY);
      var5.setText(this.current.getLongName(var1.getContext()));
      this.recyclerView.addOnScrollListener(new OnScrollListener(this, var2, var5) {
         final MaterialCalendar this$0;
         final MaterialButton val$monthDropSelect;
         final MonthsPagerAdapter val$monthsPagerAdapter;

         {
            this.this$0 = var1;
            this.val$monthsPagerAdapter = var2;
            this.val$monthDropSelect = var3;
         }

         public void onScrollStateChanged(RecyclerView var1, int var2) {
            if (var2 == 0) {
               CharSequence var3 = this.val$monthDropSelect.getText();
               if (VERSION.SDK_INT >= 16) {
                  var1.announceForAccessibility(var3);
               } else {
                  var1.sendAccessibilityEvent(2048);
               }
            }
         }

         public void onScrolled(RecyclerView var1, int var2, int var3) {
            if (var2 < 0) {
               var2 = this.this$0.getLayoutManager().findFirstVisibleItemPosition();
            } else {
               var2 = this.this$0.getLayoutManager().findLastVisibleItemPosition();
            }

            this.this$0.current = this.val$monthsPagerAdapter.getPageMonth(var2);
            this.val$monthDropSelect.setText(this.val$monthsPagerAdapter.getPageTitle(var2));
         }
      });
      var5.setOnClickListener(new OnClickListener(this) {
         final MaterialCalendar this$0;

         {
            this.this$0 = var1;
         }

         public void onClick(View var1) {
            this.this$0.toggleVisibleSelector();
         }
      });
      var4.setOnClickListener(new OnClickListener(this, var2) {
         final MaterialCalendar this$0;
         final MonthsPagerAdapter val$monthsPagerAdapter;

         {
            this.this$0 = var1;
            this.val$monthsPagerAdapter = var2;
         }

         public void onClick(View var1) {
            int var2 = this.this$0.getLayoutManager().findFirstVisibleItemPosition() + 1;
            if (var2 < this.this$0.recyclerView.getAdapter().getItemCount()) {
               this.this$0.setCurrentMonth(this.val$monthsPagerAdapter.getPageMonth(var2));
            }
         }
      });
      var3.setOnClickListener(new OnClickListener(this, var2) {
         final MaterialCalendar this$0;
         final MonthsPagerAdapter val$monthsPagerAdapter;

         {
            this.this$0 = var1;
            this.val$monthsPagerAdapter = var2;
         }

         public void onClick(View var1) {
            int var2 = this.this$0.getLayoutManager().findLastVisibleItemPosition() - 1;
            if (var2 >= 0) {
               this.this$0.setCurrentMonth(this.val$monthsPagerAdapter.getPageMonth(var2));
            }
         }
      });
   }

   private ItemDecoration createItemDecoration() {
      return new ItemDecoration(this) {
         private final Calendar endItem;
         private final Calendar startItem;
         final MaterialCalendar this$0;

         {
            this.this$0 = var1;
            this.startItem = UtcDates.getUtcCalendar();
            this.endItem = UtcDates.getUtcCalendar();
         }

         public void onDraw(Canvas var1, RecyclerView var2, State var3) {
            if (var2.getAdapter() instanceof YearGridAdapter && var2.getLayoutManager() instanceof GridLayoutManager) {
               YearGridAdapter var13 = (YearGridAdapter)var2.getAdapter();
               GridLayoutManager var14 = (GridLayoutManager)var2.getLayoutManager();

               for (Pair var15 : this.this$0.dateSelector.getSelectedRanges()) {
                  if (var15.first != null && var15.second != null) {
                     this.startItem.setTimeInMillis((Long)var15.first);
                     this.endItem.setTimeInMillis((Long)var15.second);
                     int var5 = var13.getPositionForYear(this.startItem.get(1));
                     int var4 = var13.getPositionForYear(this.endItem.get(1));
                     View var16 = var14.findViewByPosition(var5);
                     View var21 = var14.findViewByPosition(var4);
                     int var7 = var5 / var14.getSpanCount();
                     int var8 = var4 / var14.getSpanCount();

                     for (int var19 = var7; var19 <= var8; var19++) {
                        View var17 = var14.findViewByPosition(var14.getSpanCount() * var19);
                        if (var17 != null) {
                           int var11 = var17.getTop();
                           int var10 = this.this$0.calendarStyle.year.getTopInset();
                           int var9 = var17.getBottom();
                           int var12 = this.this$0.calendarStyle.year.getBottomInset();
                           if (var19 == var7) {
                              var5 = var16.getLeft() + var16.getWidth() / 2;
                           } else {
                              var5 = 0;
                           }

                           int var6;
                           if (var19 == var8) {
                              var6 = var21.getLeft() + var21.getWidth() / 2;
                           } else {
                              var6 = var2.getWidth();
                           }

                           var1.drawRect((float)var5, (float)(var11 + var10), (float)var6, (float)(var9 - var12), this.this$0.calendarStyle.rangeFill);
                        }
                     }
                  }
               }
            }
         }
      };
   }

   static int getDayHeight(Context var0) {
      return var0.getResources().getDimensionPixelSize(R.dimen.mtrl_calendar_day_height);
   }

   private static int getDialogPickerHeight(Context var0) {
      Resources var1 = var0.getResources();
      return var1.getDimensionPixelSize(R.dimen.mtrl_calendar_navigation_height)
         + var1.getDimensionPixelOffset(R.dimen.mtrl_calendar_navigation_top_padding)
         + var1.getDimensionPixelOffset(R.dimen.mtrl_calendar_navigation_bottom_padding)
         + var1.getDimensionPixelSize(R.dimen.mtrl_calendar_days_of_week_height)
         + MonthAdapter.MAXIMUM_WEEKS * var1.getDimensionPixelSize(R.dimen.mtrl_calendar_day_height)
         + (MonthAdapter.MAXIMUM_WEEKS - 1) * var1.getDimensionPixelOffset(R.dimen.mtrl_calendar_month_vertical_padding)
         + var1.getDimensionPixelOffset(R.dimen.mtrl_calendar_bottom_padding);
   }

   public static <T> MaterialCalendar<T> newInstance(DateSelector<T> var0, int var1, CalendarConstraints var2) {
      MaterialCalendar var3 = new MaterialCalendar();
      Bundle var4 = new Bundle();
      var4.putInt("THEME_RES_ID_KEY", var1);
      var4.putParcelable("GRID_SELECTOR_KEY", var0);
      var4.putParcelable("CALENDAR_CONSTRAINTS_KEY", var2);
      var4.putParcelable("CURRENT_MONTH_KEY", var2.getOpenAt());
      var3.setArguments(var4);
      return var3;
   }

   private void postSmoothRecyclerViewScroll(int var1) {
      this.recyclerView.post(new Runnable(this, var1) {
         final MaterialCalendar this$0;
         final int val$position;

         {
            this.this$0 = var1;
            this.val$position = var2;
         }

         @Override
         public void run() {
            this.this$0.recyclerView.smoothScrollToPosition(this.val$position);
         }
      });
   }

   @Override
   public boolean addOnSelectionChangedListener(OnSelectionChangedListener<S> var1) {
      return super.addOnSelectionChangedListener(var1);
   }

   CalendarConstraints getCalendarConstraints() {
      return this.calendarConstraints;
   }

   CalendarStyle getCalendarStyle() {
      return this.calendarStyle;
   }

   Month getCurrentMonth() {
      return this.current;
   }

   @Override
   public DateSelector<S> getDateSelector() {
      return this.dateSelector;
   }

   LinearLayoutManager getLayoutManager() {
      return (LinearLayoutManager)this.recyclerView.getLayoutManager();
   }

   public void onCreate(Bundle var1) {
      super.onCreate(var1);
      Bundle var2 = var1;
      if (var1 == null) {
         var2 = this.getArguments();
      }

      this.themeResId = var2.getInt("THEME_RES_ID_KEY");
      this.dateSelector = (DateSelector<S>)var2.getParcelable("GRID_SELECTOR_KEY");
      this.calendarConstraints = (CalendarConstraints)var2.getParcelable("CALENDAR_CONSTRAINTS_KEY");
      this.current = (Month)var2.getParcelable("CURRENT_MONTH_KEY");
   }

   public View onCreateView(LayoutInflater var1, ViewGroup var2, Bundle var3) {
      ContextThemeWrapper var12 = new ContextThemeWrapper(this.getContext(), this.themeResId);
      this.calendarStyle = new CalendarStyle(var12);
      var1 = var1.cloneInContext(var12);
      Month var6 = this.calendarConstraints.getStart();
      int var4;
      byte var5;
      if (MaterialDatePicker.isFullscreen(var12)) {
         var4 = R.layout.mtrl_calendar_vertical;
         var5 = 1;
      } else {
         var4 = R.layout.mtrl_calendar_horizontal;
         var5 = 0;
      }

      View var8 = var1.inflate(var4, var2, false);
      var8.setMinimumHeight(getDialogPickerHeight(this.requireContext()));
      GridView var9 = (GridView)var8.findViewById(R.id.mtrl_calendar_days_of_week);
      ViewCompat.setAccessibilityDelegate(var9, new AccessibilityDelegateCompat(this) {
         final MaterialCalendar this$0;

         {
            this.this$0 = var1;
         }

         public void onInitializeAccessibilityNodeInfo(View var1, AccessibilityNodeInfoCompat var2) {
            super.onInitializeAccessibilityNodeInfo(var1, var2);
            var2.setCollectionInfo(null);
         }
      });
      var9.setAdapter(new DaysOfWeekAdapter());
      var9.setNumColumns(var6.daysInWeek);
      var9.setEnabled(false);
      this.recyclerView = (RecyclerView)var8.findViewById(R.id.mtrl_calendar_months);
      SmoothCalendarLayoutManager var10 = new SmoothCalendarLayoutManager(this, this.getContext(), var5, false, var5) {
         final MaterialCalendar this$0;
         final int val$orientation;

         {
            this.this$0 = var1;
            this.val$orientation = var5;
         }

         protected void calculateExtraLayoutSpace(State var1, int[] var2) {
            if (this.val$orientation == 0) {
               var2[0] = this.this$0.recyclerView.getWidth();
               var2[1] = this.this$0.recyclerView.getWidth();
            } else {
               var2[0] = this.this$0.recyclerView.getHeight();
               var2[1] = this.this$0.recyclerView.getHeight();
            }
         }
      };
      this.recyclerView.setLayoutManager(var10);
      this.recyclerView.setTag(MONTHS_VIEW_GROUP_TAG);
      MonthsPagerAdapter var14 = new MonthsPagerAdapter(var12, this.dateSelector, this.calendarConstraints, new MaterialCalendar.OnDayClickListener(this) {
         final MaterialCalendar this$0;

         {
            this.this$0 = var1;
         }

         @Override
         public void onDayClick(long var1) {
            if (this.this$0.calendarConstraints.getDateValidator().isValid(var1)) {
               this.this$0.dateSelector.select(var1);
               Iterator var3 = this.this$0.onSelectionChangedListeners.iterator();

               while (var3.hasNext()) {
                  ((OnSelectionChangedListener)var3.next()).onSelectionChanged(this.this$0.dateSelector.getSelection());
               }

               this.this$0.recyclerView.getAdapter().notifyDataSetChanged();
               if (this.this$0.yearSelector != null) {
                  this.this$0.yearSelector.getAdapter().notifyDataSetChanged();
               }
            }
         }
      });
      this.recyclerView.setAdapter(var14);
      var4 = var12.getResources().getInteger(R.integer.mtrl_calendar_year_selector_span);
      RecyclerView var11 = (RecyclerView)var8.findViewById(R.id.mtrl_calendar_year_selector_frame);
      this.yearSelector = var11;
      if (var11 != null) {
         var11.setHasFixedSize(true);
         this.yearSelector.setLayoutManager(new GridLayoutManager(var12, var4, 1, false));
         this.yearSelector.setAdapter(new YearGridAdapter(this));
         this.yearSelector.addItemDecoration(this.createItemDecoration());
      }

      if (var8.findViewById(R.id.month_navigation_fragment_toggle) != null) {
         this.addActionsToMonthNavigation(var8, var14);
      }

      if (!MaterialDatePicker.isFullscreen(var12)) {
         new PagerSnapHelper().attachToRecyclerView(this.recyclerView);
      }

      this.recyclerView.scrollToPosition(var14.getPosition(this.current));
      return var8;
   }

   public void onSaveInstanceState(Bundle var1) {
      super.onSaveInstanceState(var1);
      var1.putInt("THEME_RES_ID_KEY", this.themeResId);
      var1.putParcelable("GRID_SELECTOR_KEY", this.dateSelector);
      var1.putParcelable("CALENDAR_CONSTRAINTS_KEY", this.calendarConstraints);
      var1.putParcelable("CURRENT_MONTH_KEY", this.current);
   }

   void setCurrentMonth(Month var1) {
      MonthsPagerAdapter var6 = (MonthsPagerAdapter)this.recyclerView.getAdapter();
      int var4 = var6.getPosition(var1);
      int var5 = var4 - var6.getPosition(this.current);
      int var2 = Math.abs(var5);
      boolean var3 = true;
      boolean var7;
      if (var2 > 3) {
         var7 = true;
      } else {
         var7 = false;
      }

      if (var5 <= 0) {
         var3 = false;
      }

      this.current = var1;
      if (var7 && var3) {
         this.recyclerView.scrollToPosition(var4 - 3);
         this.postSmoothRecyclerViewScroll(var4);
      } else if (var7) {
         this.recyclerView.scrollToPosition(var4 + 3);
         this.postSmoothRecyclerViewScroll(var4);
      } else {
         this.postSmoothRecyclerViewScroll(var4);
      }
   }

   void setSelector(MaterialCalendar.CalendarSelector var1) {
      this.calendarSelector = var1;
      if (var1 == MaterialCalendar.CalendarSelector.YEAR) {
         this.yearSelector.getLayoutManager().scrollToPosition(((YearGridAdapter)this.yearSelector.getAdapter()).getPositionForYear(this.current.year));
         this.yearFrame.setVisibility(0);
         this.dayFrame.setVisibility(8);
      } else if (var1 == MaterialCalendar.CalendarSelector.DAY) {
         this.yearFrame.setVisibility(8);
         this.dayFrame.setVisibility(0);
         this.setCurrentMonth(this.current);
      }
   }

   void toggleVisibleSelector() {
      if (this.calendarSelector == MaterialCalendar.CalendarSelector.YEAR) {
         this.setSelector(MaterialCalendar.CalendarSelector.DAY);
      } else if (this.calendarSelector == MaterialCalendar.CalendarSelector.DAY) {
         this.setSelector(MaterialCalendar.CalendarSelector.YEAR);
      }
   }

   static enum CalendarSelector {
      DAY,
      YEAR;
      private static final MaterialCalendar.CalendarSelector[] $VALUES;

      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         MaterialCalendar.CalendarSelector var1 = new MaterialCalendar.CalendarSelector();
         DAY = var1;
         MaterialCalendar.CalendarSelector var0 = new MaterialCalendar.CalendarSelector();
         YEAR = var0;
         $VALUES = new MaterialCalendar.CalendarSelector[]{var1, var0};
      }
   }

   interface OnDayClickListener {
      void onDayClick(long var1);
   }
}
