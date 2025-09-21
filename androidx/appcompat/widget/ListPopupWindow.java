package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Build.VERSION;
import android.util.AttributeSet;
import android.util.Log;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.KeyEvent.DispatcherState;
import android.view.View.MeasureSpec;
import android.view.View.OnTouchListener;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import android.widget.AbsListView.OnScrollListener;
import android.widget.AdapterView.OnItemClickListener;
import android.widget.AdapterView.OnItemSelectedListener;
import android.widget.LinearLayout.LayoutParams;
import android.widget.PopupWindow.OnDismissListener;
import androidx.appcompat.R;
import androidx.appcompat.view.menu.ShowableListMenu;
import androidx.core.view.ViewCompat;
import androidx.core.widget.PopupWindowCompat;
import java.lang.reflect.Method;

public class ListPopupWindow implements ShowableListMenu {
   private static final boolean DEBUG = false;
   static final int EXPAND_LIST_TIMEOUT = 250;
   public static final int INPUT_METHOD_FROM_FOCUSABLE = 0;
   public static final int INPUT_METHOD_NEEDED = 1;
   public static final int INPUT_METHOD_NOT_NEEDED = 2;
   public static final int MATCH_PARENT = -1;
   public static final int POSITION_PROMPT_ABOVE = 0;
   public static final int POSITION_PROMPT_BELOW = 1;
   private static final String TAG = "ListPopupWindow";
   public static final int WRAP_CONTENT = -2;
   private static Method sGetMaxAvailableHeightMethod;
   private static Method sSetClipToWindowEnabledMethod;
   private static Method sSetEpicenterBoundsMethod;
   private ListAdapter mAdapter;
   private Context mContext;
   private boolean mDropDownAlwaysVisible;
   private View mDropDownAnchorView;
   private int mDropDownGravity;
   private int mDropDownHeight = -2;
   private int mDropDownHorizontalOffset;
   DropDownListView mDropDownList;
   private Drawable mDropDownListHighlight;
   private int mDropDownVerticalOffset;
   private boolean mDropDownVerticalOffsetSet;
   private int mDropDownWidth = -2;
   private int mDropDownWindowLayoutType = 1002;
   private Rect mEpicenterBounds;
   private boolean mForceIgnoreOutsideTouch;
   final Handler mHandler;
   private final ListPopupWindow.ListSelectorHider mHideSelector;
   private OnItemClickListener mItemClickListener;
   private OnItemSelectedListener mItemSelectedListener;
   int mListItemExpandMaximum;
   private boolean mModal;
   private DataSetObserver mObserver;
   private boolean mOverlapAnchor;
   private boolean mOverlapAnchorSet;
   PopupWindow mPopup;
   private int mPromptPosition;
   private View mPromptView;
   final ListPopupWindow.ResizePopupRunnable mResizePopupRunnable;
   private final ListPopupWindow.PopupScrollListener mScrollListener;
   private Runnable mShowDropDownRunnable;
   private final Rect mTempRect;
   private final ListPopupWindow.PopupTouchInterceptor mTouchInterceptor;

   static {
      if (VERSION.SDK_INT <= 28) {
         try {
            sSetClipToWindowEnabledMethod = PopupWindow.class.getDeclaredMethod("setClipToScreenEnabled", boolean.class);
         } catch (NoSuchMethodException var3) {
            Log.i("ListPopupWindow", "Could not find method setClipToScreenEnabled() on PopupWindow. Oh well.");
         }

         try {
            sSetEpicenterBoundsMethod = PopupWindow.class.getDeclaredMethod("setEpicenterBounds", Rect.class);
         } catch (NoSuchMethodException var2) {
            Log.i("ListPopupWindow", "Could not find method setEpicenterBounds(Rect) on PopupWindow. Oh well.");
         }
      }

      if (VERSION.SDK_INT <= 23) {
         try {
            sGetMaxAvailableHeightMethod = PopupWindow.class.getDeclaredMethod("getMaxAvailableHeight", View.class, int.class, boolean.class);
         } catch (NoSuchMethodException var1) {
            Log.i("ListPopupWindow", "Could not find method getMaxAvailableHeight(View, int, boolean) on PopupWindow. Oh well.");
         }
      }
   }

   public ListPopupWindow(Context var1) {
      this(var1, null, R.attr.listPopupWindowStyle);
   }

   public ListPopupWindow(Context var1, AttributeSet var2) {
      this(var1, var2, R.attr.listPopupWindowStyle);
   }

   public ListPopupWindow(Context var1, AttributeSet var2, int var3) {
      this(var1, var2, var3, 0);
   }

   public ListPopupWindow(Context var1, AttributeSet var2, int var3, int var4) {
      this.mDropDownGravity = 0;
      this.mDropDownAlwaysVisible = false;
      this.mForceIgnoreOutsideTouch = false;
      this.mListItemExpandMaximum = Integer.MAX_VALUE;
      this.mPromptPosition = 0;
      this.mResizePopupRunnable = new ListPopupWindow.ResizePopupRunnable(this);
      this.mTouchInterceptor = new ListPopupWindow.PopupTouchInterceptor(this);
      this.mScrollListener = new ListPopupWindow.PopupScrollListener(this);
      this.mHideSelector = new ListPopupWindow.ListSelectorHider(this);
      this.mTempRect = new Rect();
      this.mContext = var1;
      this.mHandler = new Handler(var1.getMainLooper());
      TypedArray var6 = var1.obtainStyledAttributes(var2, R.styleable.ListPopupWindow, var3, var4);
      this.mDropDownHorizontalOffset = var6.getDimensionPixelOffset(R.styleable.ListPopupWindow_android_dropDownHorizontalOffset, 0);
      int var5 = var6.getDimensionPixelOffset(R.styleable.ListPopupWindow_android_dropDownVerticalOffset, 0);
      this.mDropDownVerticalOffset = var5;
      if (var5 != 0) {
         this.mDropDownVerticalOffsetSet = true;
      }

      var6.recycle();
      AppCompatPopupWindow var7 = new AppCompatPopupWindow(var1, var2, var3, var4);
      this.mPopup = var7;
      var7.setInputMethodMode(1);
   }

   private int buildDropDown() {
      DropDownListView var6 = this.mDropDownList;
      boolean var5 = true;
      int var11;
      if (var6 == null) {
         Context var17 = this.mContext;
         this.mShowDropDownRunnable = new Runnable(this) {
            final ListPopupWindow this$0;

            {
               this.this$0 = var1;
            }

            @Override
            public void run() {
               View var1 = this.this$0.getAnchorView();
               if (var1 != null && var1.getWindowToken() != null) {
                  this.this$0.show();
               }
            }
         };
         DropDownListView var7 = this.createDropDownListView(var17, this.mModal ^ true);
         this.mDropDownList = var7;
         Drawable var8 = this.mDropDownListHighlight;
         if (var8 != null) {
            var7.setSelector(var8);
         }

         this.mDropDownList.setAdapter(this.mAdapter);
         this.mDropDownList.setOnItemClickListener(this.mItemClickListener);
         this.mDropDownList.setFocusable(true);
         this.mDropDownList.setFocusableInTouchMode(true);
         this.mDropDownList.setOnItemSelectedListener(new OnItemSelectedListener(this) {
            final ListPopupWindow this$0;

            {
               this.this$0 = var1;
            }

            public void onItemSelected(AdapterView<?> var1, View var2, int var3, long var4) {
               if (var3 != -1) {
                  DropDownListView var6 = this.this$0.mDropDownList;
                  if (var6 != null) {
                     var6.setListSelectionHidden(false);
                  }
               }
            }

            public void onNothingSelected(AdapterView<?> var1) {
            }
         });
         this.mDropDownList.setOnScrollListener(this.mScrollListener);
         OnItemSelectedListener var22 = this.mItemSelectedListener;
         if (var22 != null) {
            this.mDropDownList.setOnItemSelectedListener(var22);
         }

         var7 = this.mDropDownList;
         View var27 = this.mPromptView;
         Object var18;
         if (var27 != null) {
            var18 = new LinearLayout(var17);
            var18.setOrientation(1);
            LayoutParams var9 = new LayoutParams(-1, 0, 1.0F);
            var11 = this.mPromptPosition;
            if (var11 != 0) {
               if (var11 != 1) {
                  StringBuilder var24 = new StringBuilder();
                  var24.append("Invalid hint position ");
                  var24.append(this.mPromptPosition);
                  Log.e("ListPopupWindow", var24.toString());
               } else {
                  var18.addView(var7, var9);
                  var18.addView(var27);
               }
            } else {
               var18.addView(var27);
               var18.addView(var7, var9);
            }

            int var2 = this.mDropDownWidth;
            if (var2 >= 0) {
               var11 = Integer.MIN_VALUE;
            } else {
               var2 = 0;
               var11 = 0;
            }

            var27.measure(MeasureSpec.makeMeasureSpec(var2, var11), 0);
            LayoutParams var25 = (LayoutParams)var27.getLayoutParams();
            var11 = var27.getMeasuredHeight() + var25.topMargin + var25.bottomMargin;
         } else {
            var11 = 0;
            var18 = var7;
         }

         this.mPopup.setContentView((View)var18);
      } else {
         ViewGroup var19 = (ViewGroup)this.mPopup.getContentView();
         View var20 = this.mPromptView;
         if (var20 != null) {
            LayoutParams var26 = (LayoutParams)var20.getLayoutParams();
            var11 = var20.getMeasuredHeight() + var26.topMargin + var26.bottomMargin;
         } else {
            var11 = 0;
         }
      }

      Drawable var21 = this.mPopup.getBackground();
      int var3;
      if (var21 != null) {
         var21.getPadding(this.mTempRect);
         int var12 = this.mTempRect.top + this.mTempRect.bottom;
         var3 = var12;
         if (!this.mDropDownVerticalOffsetSet) {
            this.mDropDownVerticalOffset = -this.mTempRect.top;
            var3 = var12;
         }
      } else {
         this.mTempRect.setEmpty();
         var3 = 0;
      }

      if (this.mPopup.getInputMethodMode() != 2) {
         var5 = false;
      }

      int var4 = this.getMaxAvailableHeight(this.getAnchorView(), this.mDropDownVerticalOffset, var5);
      if (!this.mDropDownAlwaysVisible && this.mDropDownHeight != -1) {
         int var13 = this.mDropDownWidth;
         if (var13 != -2) {
            if (var13 != -1) {
               var13 = MeasureSpec.makeMeasureSpec(var13, 1073741824);
            } else {
               var13 = MeasureSpec.makeMeasureSpec(
                  this.mContext.getResources().getDisplayMetrics().widthPixels - (this.mTempRect.left + this.mTempRect.right), 1073741824
               );
            }
         } else {
            var13 = MeasureSpec.makeMeasureSpec(
               this.mContext.getResources().getDisplayMetrics().widthPixels - (this.mTempRect.left + this.mTempRect.right), Integer.MIN_VALUE
            );
         }

         var4 = this.mDropDownList.measureHeightOfChildrenCompat(var13, 0, -1, var4 - var11, -1);
         var13 = var11;
         if (var4 > 0) {
            var13 = var11 + var3 + this.mDropDownList.getPaddingTop() + this.mDropDownList.getPaddingBottom();
         }

         return var4 + var13;
      } else {
         return var4 + var3;
      }
   }

   private int getMaxAvailableHeight(View var1, int var2, boolean var3) {
      if (VERSION.SDK_INT > 23) {
         return this.mPopup.getMaxAvailableHeight(var1, var2, var3);
      } else {
         Method var5 = sGetMaxAvailableHeightMethod;
         if (var5 != null) {
            try {
               return (Integer)var5.invoke(this.mPopup, var1, var2, var3);
            } catch (Exception var6) {
               Log.i("ListPopupWindow", "Could not call getMaxAvailableHeightMethod(View, int, boolean) on PopupWindow. Using the public version.");
            }
         }

         return this.mPopup.getMaxAvailableHeight(var1, var2);
      }
   }

   private static boolean isConfirmKey(int var0) {
      boolean var1;
      if (var0 != 66 && var0 != 23) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   private void removePromptView() {
      View var1 = this.mPromptView;
      if (var1 != null) {
         ViewParent var2 = var1.getParent();
         if (var2 instanceof ViewGroup) {
            ((ViewGroup)var2).removeView(this.mPromptView);
         }
      }
   }

   private void setPopupClipToScreenEnabled(boolean var1) {
      if (VERSION.SDK_INT <= 28) {
         Method var2 = sSetClipToWindowEnabledMethod;
         if (var2 != null) {
            try {
               var2.invoke(this.mPopup, var1);
            } catch (Exception var3) {
               Log.i("ListPopupWindow", "Could not call setClipToScreenEnabled() on PopupWindow. Oh well.");
            }
         }
      } else {
         this.mPopup.setIsClippedToScreen(var1);
      }
   }

   public void clearListSelection() {
      DropDownListView var1 = this.mDropDownList;
      if (var1 != null) {
         var1.setListSelectionHidden(true);
         var1.requestLayout();
      }
   }

   public OnTouchListener createDragToOpenListener(View var1) {
      return new ForwardingListener(this, var1) {
         final ListPopupWindow this$0;

         {
            this.this$0 = var1;
         }

         public ListPopupWindow getPopup() {
            return this.this$0;
         }
      };
   }

   DropDownListView createDropDownListView(Context var1, boolean var2) {
      return new DropDownListView(var1, var2);
   }

   @Override
   public void dismiss() {
      this.mPopup.dismiss();
      this.removePromptView();
      this.mPopup.setContentView(null);
      this.mDropDownList = null;
      this.mHandler.removeCallbacks(this.mResizePopupRunnable);
   }

   public View getAnchorView() {
      return this.mDropDownAnchorView;
   }

   public int getAnimationStyle() {
      return this.mPopup.getAnimationStyle();
   }

   public Drawable getBackground() {
      return this.mPopup.getBackground();
   }

   public Rect getEpicenterBounds() {
      Rect var1;
      if (this.mEpicenterBounds != null) {
         var1 = new Rect(this.mEpicenterBounds);
      } else {
         var1 = null;
      }

      return var1;
   }

   public int getHeight() {
      return this.mDropDownHeight;
   }

   public int getHorizontalOffset() {
      return this.mDropDownHorizontalOffset;
   }

   public int getInputMethodMode() {
      return this.mPopup.getInputMethodMode();
   }

   @Override
   public ListView getListView() {
      return this.mDropDownList;
   }

   public int getPromptPosition() {
      return this.mPromptPosition;
   }

   public Object getSelectedItem() {
      return !this.isShowing() ? null : this.mDropDownList.getSelectedItem();
   }

   public long getSelectedItemId() {
      return !this.isShowing() ? Long.MIN_VALUE : this.mDropDownList.getSelectedItemId();
   }

   public int getSelectedItemPosition() {
      return !this.isShowing() ? -1 : this.mDropDownList.getSelectedItemPosition();
   }

   public View getSelectedView() {
      return !this.isShowing() ? null : this.mDropDownList.getSelectedView();
   }

   public int getSoftInputMode() {
      return this.mPopup.getSoftInputMode();
   }

   public int getVerticalOffset() {
      return !this.mDropDownVerticalOffsetSet ? 0 : this.mDropDownVerticalOffset;
   }

   public int getWidth() {
      return this.mDropDownWidth;
   }

   public boolean isDropDownAlwaysVisible() {
      return this.mDropDownAlwaysVisible;
   }

   public boolean isInputMethodNotNeeded() {
      boolean var1;
      if (this.mPopup.getInputMethodMode() == 2) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public boolean isModal() {
      return this.mModal;
   }

   @Override
   public boolean isShowing() {
      return this.mPopup.isShowing();
   }

   public boolean onKeyDown(int var1, KeyEvent var2) {
      if (this.isShowing() && var1 != 62 && (this.mDropDownList.getSelectedItemPosition() >= 0 || !isConfirmKey(var1))) {
         int var5 = this.mDropDownList.getSelectedItemPosition();
         boolean var6 = this.mPopup.isAboveAnchor() ^ true;
         ListAdapter var8 = this.mAdapter;
         int var3 = Integer.MAX_VALUE;
         int var4 = Integer.MIN_VALUE;
         if (var8 != null) {
            boolean var7 = var8.areAllItemsEnabled();
            if (var7) {
               var3 = 0;
            } else {
               var3 = this.mDropDownList.lookForSelectablePosition(0, true);
            }

            if (var7) {
               var4 = var8.getCount() - 1;
            } else {
               var4 = this.mDropDownList.lookForSelectablePosition(var8.getCount() - 1, false);
            }
         }

         if (var6 && var1 == 19 && var5 <= var3 || !var6 && var1 == 20 && var5 >= var4) {
            this.clearListSelection();
            this.mPopup.setInputMethodMode(1);
            this.show();
            return true;
         }

         this.mDropDownList.setListSelectionHidden(false);
         if (this.mDropDownList.onKeyDown(var1, var2)) {
            this.mPopup.setInputMethodMode(2);
            this.mDropDownList.requestFocusFromTouch();
            this.show();
            if (var1 == 19 || var1 == 20 || var1 == 23 || var1 == 66) {
               return true;
            }
         } else if (var6 && var1 == 20) {
            if (var5 == var4) {
               return true;
            }
         } else if (!var6 && var1 == 19 && var5 == var3) {
            return true;
         }
      }

      return false;
   }

   public boolean onKeyPreIme(int var1, KeyEvent var2) {
      if (var1 == 4 && this.isShowing()) {
         View var3 = this.mDropDownAnchorView;
         if (var2.getAction() == 0 && var2.getRepeatCount() == 0) {
            DispatcherState var5 = var3.getKeyDispatcherState();
            if (var5 != null) {
               var5.startTracking(var2, this);
            }

            return true;
         }

         if (var2.getAction() == 1) {
            DispatcherState var4 = var3.getKeyDispatcherState();
            if (var4 != null) {
               var4.handleUpEvent(var2);
            }

            if (var2.isTracking() && !var2.isCanceled()) {
               this.dismiss();
               return true;
            }
         }
      }

      return false;
   }

   public boolean onKeyUp(int var1, KeyEvent var2) {
      if (this.isShowing() && this.mDropDownList.getSelectedItemPosition() >= 0) {
         boolean var3 = this.mDropDownList.onKeyUp(var1, var2);
         if (var3 && isConfirmKey(var1)) {
            this.dismiss();
         }

         return var3;
      } else {
         return false;
      }
   }

   public boolean performItemClick(int var1) {
      if (this.isShowing()) {
         if (this.mItemClickListener != null) {
            DropDownListView var2 = this.mDropDownList;
            View var3 = var2.getChildAt(var1 - var2.getFirstVisiblePosition());
            ListAdapter var4 = var2.getAdapter();
            this.mItemClickListener.onItemClick(var2, var3, var1, var4.getItemId(var1));
         }

         return true;
      } else {
         return false;
      }
   }

   public void postShow() {
      this.mHandler.post(this.mShowDropDownRunnable);
   }

   public void setAdapter(ListAdapter var1) {
      DataSetObserver var2 = this.mObserver;
      if (var2 == null) {
         this.mObserver = new ListPopupWindow.PopupDataSetObserver(this);
      } else {
         ListAdapter var3 = this.mAdapter;
         if (var3 != null) {
            var3.unregisterDataSetObserver(var2);
         }
      }

      this.mAdapter = var1;
      if (var1 != null) {
         var1.registerDataSetObserver(this.mObserver);
      }

      DropDownListView var4 = this.mDropDownList;
      if (var4 != null) {
         var4.setAdapter(this.mAdapter);
      }
   }

   public void setAnchorView(View var1) {
      this.mDropDownAnchorView = var1;
   }

   public void setAnimationStyle(int var1) {
      this.mPopup.setAnimationStyle(var1);
   }

   public void setBackgroundDrawable(Drawable var1) {
      this.mPopup.setBackgroundDrawable(var1);
   }

   public void setContentWidth(int var1) {
      Drawable var2 = this.mPopup.getBackground();
      if (var2 != null) {
         var2.getPadding(this.mTempRect);
         this.mDropDownWidth = this.mTempRect.left + this.mTempRect.right + var1;
      } else {
         this.setWidth(var1);
      }
   }

   public void setDropDownAlwaysVisible(boolean var1) {
      this.mDropDownAlwaysVisible = var1;
   }

   public void setDropDownGravity(int var1) {
      this.mDropDownGravity = var1;
   }

   public void setEpicenterBounds(Rect var1) {
      if (var1 != null) {
         var1 = new Rect(var1);
      } else {
         var1 = null;
      }

      this.mEpicenterBounds = var1;
   }

   public void setForceIgnoreOutsideTouch(boolean var1) {
      this.mForceIgnoreOutsideTouch = var1;
   }

   public void setHeight(int var1) {
      if (var1 < 0 && -2 != var1 && -1 != var1) {
         throw new IllegalArgumentException("Invalid height. Must be a positive value, MATCH_PARENT, or WRAP_CONTENT.");
      } else {
         this.mDropDownHeight = var1;
      }
   }

   public void setHorizontalOffset(int var1) {
      this.mDropDownHorizontalOffset = var1;
   }

   public void setInputMethodMode(int var1) {
      this.mPopup.setInputMethodMode(var1);
   }

   void setListItemExpandMax(int var1) {
      this.mListItemExpandMaximum = var1;
   }

   public void setListSelector(Drawable var1) {
      this.mDropDownListHighlight = var1;
   }

   public void setModal(boolean var1) {
      this.mModal = var1;
      this.mPopup.setFocusable(var1);
   }

   public void setOnDismissListener(OnDismissListener var1) {
      this.mPopup.setOnDismissListener(var1);
   }

   public void setOnItemClickListener(OnItemClickListener var1) {
      this.mItemClickListener = var1;
   }

   public void setOnItemSelectedListener(OnItemSelectedListener var1) {
      this.mItemSelectedListener = var1;
   }

   public void setOverlapAnchor(boolean var1) {
      this.mOverlapAnchorSet = true;
      this.mOverlapAnchor = var1;
   }

   public void setPromptPosition(int var1) {
      this.mPromptPosition = var1;
   }

   public void setPromptView(View var1) {
      boolean var2 = this.isShowing();
      if (var2) {
         this.removePromptView();
      }

      this.mPromptView = var1;
      if (var2) {
         this.show();
      }
   }

   public void setSelection(int var1) {
      DropDownListView var2 = this.mDropDownList;
      if (this.isShowing() && var2 != null) {
         var2.setListSelectionHidden(false);
         var2.setSelection(var1);
         if (var2.getChoiceMode() != 0) {
            var2.setItemChecked(var1, true);
         }
      }
   }

   public void setSoftInputMode(int var1) {
      this.mPopup.setSoftInputMode(var1);
   }

   public void setVerticalOffset(int var1) {
      this.mDropDownVerticalOffset = var1;
      this.mDropDownVerticalOffsetSet = true;
   }

   public void setWidth(int var1) {
      this.mDropDownWidth = var1;
   }

   public void setWindowLayoutType(int var1) {
      this.mDropDownWindowLayoutType = var1;
   }

   @Override
   public void show() {
      int var2 = this.buildDropDown();
      boolean var6 = this.isInputMethodNotNeeded();
      PopupWindowCompat.setWindowLayoutType(this.mPopup, this.mDropDownWindowLayoutType);
      boolean var7 = this.mPopup.isShowing();
      boolean var5 = true;
      if (var7) {
         if (!ViewCompat.isAttachedToWindow(this.getAnchorView())) {
            return;
         }

         int var3 = this.mDropDownWidth;
         int var1;
         if (var3 == -1) {
            var1 = -1;
         } else {
            var1 = var3;
            if (var3 == -2) {
               var1 = this.getAnchorView().getWidth();
            }
         }

         var3 = this.mDropDownHeight;
         if (var3 == -1) {
            if (!var6) {
               var2 = -1;
            }

            if (var6) {
               PopupWindow var8 = this.mPopup;
               byte var13;
               if (this.mDropDownWidth == -1) {
                  var13 = -1;
               } else {
                  var13 = 0;
               }

               var8.setWidth(var13);
               this.mPopup.setHeight(0);
            } else {
               PopupWindow var19 = this.mPopup;
               byte var14;
               if (this.mDropDownWidth == -1) {
                  var14 = -1;
               } else {
                  var14 = 0;
               }

               var19.setWidth(var14);
               this.mPopup.setHeight(-1);
            }
         } else if (var3 != -2) {
            var2 = var3;
         }

         PopupWindow var20 = this.mPopup;
         if (this.mForceIgnoreOutsideTouch || this.mDropDownAlwaysVisible) {
            var5 = false;
         }

         var20.setOutsideTouchable(var5);
         PopupWindow var9 = this.mPopup;
         View var21 = this.getAnchorView();
         int var4 = this.mDropDownHorizontalOffset;
         var3 = this.mDropDownVerticalOffset;
         if (var1 < 0) {
            var1 = -1;
         }

         if (var2 < 0) {
            var2 = -1;
         }

         var9.update(var21, var4, var3, var1, var2);
      } else {
         int var16 = this.mDropDownWidth;
         int var11;
         if (var16 == -1) {
            var11 = -1;
         } else {
            var11 = var16;
            if (var16 == -2) {
               var11 = this.getAnchorView().getWidth();
            }
         }

         var16 = this.mDropDownHeight;
         if (var16 == -1) {
            var2 = -1;
         } else if (var16 != -2) {
            var2 = var16;
         }

         this.mPopup.setWidth(var11);
         this.mPopup.setHeight(var2);
         this.setPopupClipToScreenEnabled(true);
         PopupWindow var22 = this.mPopup;
         if (!this.mForceIgnoreOutsideTouch && !this.mDropDownAlwaysVisible) {
            var5 = true;
         } else {
            var5 = false;
         }

         var22.setOutsideTouchable(var5);
         this.mPopup.setTouchInterceptor(this.mTouchInterceptor);
         if (this.mOverlapAnchorSet) {
            PopupWindowCompat.setOverlapAnchor(this.mPopup, this.mOverlapAnchor);
         }

         if (VERSION.SDK_INT <= 28) {
            Method var23 = sSetEpicenterBoundsMethod;
            if (var23 != null) {
               try {
                  var23.invoke(this.mPopup, this.mEpicenterBounds);
               } catch (Exception var10) {
                  Log.e("ListPopupWindow", "Could not invoke setEpicenterBounds on PopupWindow", var10);
               }
            }
         } else {
            this.mPopup.setEpicenterBounds(this.mEpicenterBounds);
         }

         PopupWindowCompat.showAsDropDown(
            this.mPopup, this.getAnchorView(), this.mDropDownHorizontalOffset, this.mDropDownVerticalOffset, this.mDropDownGravity
         );
         this.mDropDownList.setSelection(-1);
         if (!this.mModal || this.mDropDownList.isInTouchMode()) {
            this.clearListSelection();
         }

         if (!this.mModal) {
            this.mHandler.post(this.mHideSelector);
         }
      }
   }

   private class ListSelectorHider implements Runnable {
      final ListPopupWindow this$0;

      ListSelectorHider(ListPopupWindow var1) {
         this.this$0 = var1;
      }

      @Override
      public void run() {
         this.this$0.clearListSelection();
      }
   }

   private class PopupDataSetObserver extends DataSetObserver {
      final ListPopupWindow this$0;

      PopupDataSetObserver(ListPopupWindow var1) {
         this.this$0 = var1;
      }

      public void onChanged() {
         if (this.this$0.isShowing()) {
            this.this$0.show();
         }
      }

      public void onInvalidated() {
         this.this$0.dismiss();
      }
   }

   private class PopupScrollListener implements OnScrollListener {
      final ListPopupWindow this$0;

      PopupScrollListener(ListPopupWindow var1) {
         this.this$0 = var1;
      }

      public void onScroll(AbsListView var1, int var2, int var3, int var4) {
      }

      public void onScrollStateChanged(AbsListView var1, int var2) {
         if (var2 == 1 && !this.this$0.isInputMethodNotNeeded() && this.this$0.mPopup.getContentView() != null) {
            this.this$0.mHandler.removeCallbacks(this.this$0.mResizePopupRunnable);
            this.this$0.mResizePopupRunnable.run();
         }
      }
   }

   private class PopupTouchInterceptor implements OnTouchListener {
      final ListPopupWindow this$0;

      PopupTouchInterceptor(ListPopupWindow var1) {
         this.this$0 = var1;
      }

      public boolean onTouch(View var1, MotionEvent var2) {
         int var5 = var2.getAction();
         int var3 = (int)var2.getX();
         int var4 = (int)var2.getY();
         if (var5 == 0
            && this.this$0.mPopup != null
            && this.this$0.mPopup.isShowing()
            && var3 >= 0
            && var3 < this.this$0.mPopup.getWidth()
            && var4 >= 0
            && var4 < this.this$0.mPopup.getHeight()) {
            this.this$0.mHandler.postDelayed(this.this$0.mResizePopupRunnable, 250L);
         } else if (var5 == 1) {
            this.this$0.mHandler.removeCallbacks(this.this$0.mResizePopupRunnable);
         }

         return false;
      }
   }

   private class ResizePopupRunnable implements Runnable {
      final ListPopupWindow this$0;

      ResizePopupRunnable(ListPopupWindow var1) {
         this.this$0 = var1;
      }

      @Override
      public void run() {
         if (this.this$0.mDropDownList != null
            && ViewCompat.isAttachedToWindow(this.this$0.mDropDownList)
            && this.this$0.mDropDownList.getCount() > this.this$0.mDropDownList.getChildCount()
            && this.this$0.mDropDownList.getChildCount() <= this.this$0.mListItemExpandMaximum) {
            this.this$0.mPopup.setInputMethodMode(2);
            this.this$0.show();
         }
      }
   }
}
