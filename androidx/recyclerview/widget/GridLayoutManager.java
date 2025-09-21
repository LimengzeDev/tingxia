package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import android.view.View;
import android.view.View.MeasureSpec;
import android.view.ViewGroup.MarginLayoutParams;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import java.util.Arrays;

public class GridLayoutManager extends LinearLayoutManager {
   private static final boolean DEBUG = false;
   public static final int DEFAULT_SPAN_COUNT = -1;
   private static final String TAG = "GridLayoutManager";
   int[] mCachedBorders;
   final Rect mDecorInsets;
   boolean mPendingSpanCountChange = false;
   final SparseIntArray mPreLayoutSpanIndexCache;
   final SparseIntArray mPreLayoutSpanSizeCache;
   View[] mSet;
   int mSpanCount = -1;
   GridLayoutManager.SpanSizeLookup mSpanSizeLookup;
   private boolean mUsingSpansToEstimateScrollBarDimensions;

   public GridLayoutManager(Context var1, int var2) {
      super(var1);
      this.mPreLayoutSpanSizeCache = new SparseIntArray();
      this.mPreLayoutSpanIndexCache = new SparseIntArray();
      this.mSpanSizeLookup = new GridLayoutManager.DefaultSpanSizeLookup();
      this.mDecorInsets = new Rect();
      this.setSpanCount(var2);
   }

   public GridLayoutManager(Context var1, int var2, int var3, boolean var4) {
      super(var1, var3, var4);
      this.mPreLayoutSpanSizeCache = new SparseIntArray();
      this.mPreLayoutSpanIndexCache = new SparseIntArray();
      this.mSpanSizeLookup = new GridLayoutManager.DefaultSpanSizeLookup();
      this.mDecorInsets = new Rect();
      this.setSpanCount(var2);
   }

   public GridLayoutManager(Context var1, AttributeSet var2, int var3, int var4) {
      super(var1, var2, var3, var4);
      this.mPreLayoutSpanSizeCache = new SparseIntArray();
      this.mPreLayoutSpanIndexCache = new SparseIntArray();
      this.mSpanSizeLookup = new GridLayoutManager.DefaultSpanSizeLookup();
      this.mDecorInsets = new Rect();
      this.setSpanCount(getProperties(var1, var2, var3, var4).spanCount);
   }

   private void assignSpans(RecyclerView.Recycler var1, RecyclerView.State var2, int var3, boolean var4) {
      int var7 = 0;
      int var5 = -1;
      byte var6;
      if (var4) {
         byte var8 = 0;
         var6 = 1;
         var5 = var3;
         var3 = var8;
      } else {
         var3--;
         var6 = -1;
      }

      while (var3 != var5) {
         View var9 = this.mSet[var3];
         GridLayoutManager.LayoutParams var10 = (GridLayoutManager.LayoutParams)var9.getLayoutParams();
         var10.mSpanSize = this.getSpanSize(var1, var2, this.getPosition(var9));
         var10.mSpanIndex = var7;
         var7 += var10.mSpanSize;
         var3 += var6;
      }
   }

   private void cachePreLayoutSpanMapping() {
      int var2 = this.getChildCount();

      for (int var1 = 0; var1 < var2; var1++) {
         GridLayoutManager.LayoutParams var4 = (GridLayoutManager.LayoutParams)this.getChildAt(var1).getLayoutParams();
         int var3 = var4.getViewLayoutPosition();
         this.mPreLayoutSpanSizeCache.put(var3, var4.getSpanSize());
         this.mPreLayoutSpanIndexCache.put(var3, var4.getSpanIndex());
      }
   }

   private void calculateItemBorders(int var1) {
      this.mCachedBorders = calculateItemBorders(this.mCachedBorders, this.mSpanCount, var1);
   }

   static int[] calculateItemBorders(int[] var0, int var1, int var2) {
      int var4;
      int[] var8;
      label30: {
         var4 = 1;
         if (var0 != null && var0.length == var1 + 1) {
            var8 = var0;
            if (var0[var0.length - 1] == var2) {
               break label30;
            }
         }

         var8 = new int[var1 + 1];
      }

      int var5 = 0;
      var8[0] = 0;
      int var6 = var2 / var1;
      int var7 = var2 % var1;
      int var3 = 0;

      for (int var9 = var5; var4 <= var1; var4++) {
         var9 += var7;
         if (var9 > 0 && var1 - var9 < var7) {
            var5 = var6 + 1;
            var9 -= var1;
         } else {
            var5 = var6;
         }

         var3 += var5;
         var8[var4] = var3;
      }

      return var8;
   }

   private void clearPreLayoutSpanMappingCache() {
      this.mPreLayoutSpanSizeCache.clear();
      this.mPreLayoutSpanIndexCache.clear();
   }

   private int computeScrollOffsetWithSpanInfo(RecyclerView.State var1) {
      if (this.getChildCount() != 0 && var1.getItemCount() != 0) {
         this.ensureLayoutState();
         boolean var7 = this.isSmoothScrollbarEnabled();
         View var8 = this.findFirstVisibleChildClosestToStart(var7 ^ true, true);
         View var9 = this.findFirstVisibleChildClosestToEnd(var7 ^ true, true);
         if (var8 != null && var9 != null) {
            int var4 = this.mSpanSizeLookup.getCachedSpanGroupIndex(this.getPosition(var8), this.mSpanCount);
            int var5 = this.mSpanSizeLookup.getCachedSpanGroupIndex(this.getPosition(var9), this.mSpanCount);
            int var3 = Math.min(var4, var5);
            var5 = Math.max(var4, var5);
            var4 = this.mSpanSizeLookup.getCachedSpanGroupIndex(var1.getItemCount() - 1, this.mSpanCount);
            if (this.mShouldReverseLayout) {
               var3 = Math.max(0, var4 + 1 - var5 - 1);
            } else {
               var3 = Math.max(0, var3);
            }

            if (!var7) {
               return var3;
            }

            int var6 = Math.abs(this.mOrientationHelper.getDecoratedEnd(var9) - this.mOrientationHelper.getDecoratedStart(var8));
            var5 = this.mSpanSizeLookup.getCachedSpanGroupIndex(this.getPosition(var8), this.mSpanCount);
            var4 = this.mSpanSizeLookup.getCachedSpanGroupIndex(this.getPosition(var9), this.mSpanCount);
            float var2 = (float)var6 / (float)(var4 - var5 + 1);
            return Math.round((float)var3 * var2 + (float)(this.mOrientationHelper.getStartAfterPadding() - this.mOrientationHelper.getDecoratedStart(var8)));
         }
      }

      return 0;
   }

   private int computeScrollRangeWithSpanInfo(RecyclerView.State var1) {
      if (this.getChildCount() != 0 && var1.getItemCount() != 0) {
         this.ensureLayoutState();
         View var8 = this.findFirstVisibleChildClosestToStart(this.isSmoothScrollbarEnabled() ^ true, true);
         View var7 = this.findFirstVisibleChildClosestToEnd(this.isSmoothScrollbarEnabled() ^ true, true);
         if (var8 != null && var7 != null) {
            if (!this.isSmoothScrollbarEnabled()) {
               return this.mSpanSizeLookup.getCachedSpanGroupIndex(var1.getItemCount() - 1, this.mSpanCount) + 1;
            }

            int var4 = this.mOrientationHelper.getDecoratedEnd(var7);
            int var2 = this.mOrientationHelper.getDecoratedStart(var8);
            int var5 = this.mSpanSizeLookup.getCachedSpanGroupIndex(this.getPosition(var8), this.mSpanCount);
            int var6 = this.mSpanSizeLookup.getCachedSpanGroupIndex(this.getPosition(var7), this.mSpanCount);
            int var3 = this.mSpanSizeLookup.getCachedSpanGroupIndex(var1.getItemCount() - 1, this.mSpanCount);
            return (int)((float)(var4 - var2) / (float)(var6 - var5 + 1) * (float)(var3 + 1));
         }
      }

      return 0;
   }

   private void ensureAnchorIsInCorrectSpan(RecyclerView.Recycler var1, RecyclerView.State var2, LinearLayoutManager.AnchorInfo var3, int var4) {
      boolean var9;
      if (var4 == 1) {
         var9 = 1;
      } else {
         var9 = 0;
      }

      int var5 = this.getSpanIndex(var1, var2, var3.mPosition);
      if (var9) {
         while (var5 > 0 && var3.mPosition > 0) {
            var3.mPosition--;
            var5 = this.getSpanIndex(var1, var2, var3.mPosition);
         }
      } else {
         int var8 = var2.getItemCount();
         var9 = var3.mPosition;

         while (var9 < var8 - 1) {
            int var7 = var9 + 1;
            int var6 = this.getSpanIndex(var1, var2, var7);
            if (var6 <= var5) {
               break;
            }

            var9 = var7;
            var5 = var6;
         }

         var3.mPosition = var9;
      }
   }

   private void ensureViewSet() {
      View[] var1 = this.mSet;
      if (var1 == null || var1.length != this.mSpanCount) {
         this.mSet = new View[this.mSpanCount];
      }
   }

   private int getSpanGroupIndex(RecyclerView.Recycler var1, RecyclerView.State var2, int var3) {
      if (!var2.isPreLayout()) {
         return this.mSpanSizeLookup.getCachedSpanGroupIndex(var3, this.mSpanCount);
      } else {
         int var4 = var1.convertPreLayoutPositionToPostLayout(var3);
         if (var4 == -1) {
            StringBuilder var5 = new StringBuilder();
            var5.append("Cannot find span size for pre layout position. ");
            var5.append(var3);
            Log.w("GridLayoutManager", var5.toString());
            return 0;
         } else {
            return this.mSpanSizeLookup.getCachedSpanGroupIndex(var4, this.mSpanCount);
         }
      }
   }

   private int getSpanIndex(RecyclerView.Recycler var1, RecyclerView.State var2, int var3) {
      if (!var2.isPreLayout()) {
         return this.mSpanSizeLookup.getCachedSpanIndex(var3, this.mSpanCount);
      } else {
         int var4 = this.mPreLayoutSpanIndexCache.get(var3, -1);
         if (var4 != -1) {
            return var4;
         } else {
            var4 = var1.convertPreLayoutPositionToPostLayout(var3);
            if (var4 == -1) {
               StringBuilder var5 = new StringBuilder();
               var5.append("Cannot find span size for pre layout position. It is not cached, not in the adapter. Pos:");
               var5.append(var3);
               Log.w("GridLayoutManager", var5.toString());
               return 0;
            } else {
               return this.mSpanSizeLookup.getCachedSpanIndex(var4, this.mSpanCount);
            }
         }
      }
   }

   private int getSpanSize(RecyclerView.Recycler var1, RecyclerView.State var2, int var3) {
      if (!var2.isPreLayout()) {
         return this.mSpanSizeLookup.getSpanSize(var3);
      } else {
         int var4 = this.mPreLayoutSpanSizeCache.get(var3, -1);
         if (var4 != -1) {
            return var4;
         } else {
            var4 = var1.convertPreLayoutPositionToPostLayout(var3);
            if (var4 == -1) {
               StringBuilder var5 = new StringBuilder();
               var5.append("Cannot find span size for pre layout position. It is not cached, not in the adapter. Pos:");
               var5.append(var3);
               Log.w("GridLayoutManager", var5.toString());
               return 1;
            } else {
               return this.mSpanSizeLookup.getSpanSize(var4);
            }
         }
      }
   }

   private void guessMeasurement(float var1, int var2) {
      this.calculateItemBorders(Math.max(Math.round(var1 * (float)this.mSpanCount), var2));
   }

   private void measureChild(View var1, int var2, boolean var3) {
      GridLayoutManager.LayoutParams var8 = (GridLayoutManager.LayoutParams)var1.getLayoutParams();
      Rect var7 = var8.mDecorInsets;
      int var5 = var7.top + var7.bottom + var8.topMargin + var8.bottomMargin;
      int var4 = var7.left + var7.right + var8.leftMargin + var8.rightMargin;
      int var6 = this.getSpaceForSpanRange(var8.mSpanIndex, var8.mSpanSize);
      if (this.mOrientation == 1) {
         var4 = getChildMeasureSpec(var6, var2, var4, var8.width, false);
         var2 = getChildMeasureSpec(this.mOrientationHelper.getTotalSpace(), this.getHeightMode(), var5, var8.height, true);
      } else {
         var2 = getChildMeasureSpec(var6, var2, var5, var8.height, false);
         var4 = getChildMeasureSpec(this.mOrientationHelper.getTotalSpace(), this.getWidthMode(), var4, var8.width, true);
      }

      this.measureChildWithDecorationsAndMargin(var1, var4, var2, var3);
   }

   private void measureChildWithDecorationsAndMargin(View var1, int var2, int var3, boolean var4) {
      RecyclerView.LayoutParams var5 = (RecyclerView.LayoutParams)var1.getLayoutParams();
      if (var4) {
         var4 = this.shouldReMeasureChild(var1, var2, var3, var5);
      } else {
         var4 = this.shouldMeasureChild(var1, var2, var3, var5);
      }

      if (var4) {
         var1.measure(var2, var3);
      }
   }

   private void updateMeasurements() {
      int var1;
      int var2;
      if (this.getOrientation() == 1) {
         var2 = this.getWidth() - this.getPaddingRight();
         var1 = this.getPaddingLeft();
      } else {
         var2 = this.getHeight() - this.getPaddingBottom();
         var1 = this.getPaddingTop();
      }

      this.calculateItemBorders(var2 - var1);
   }

   @Override
   public boolean checkLayoutParams(RecyclerView.LayoutParams var1) {
      return var1 instanceof GridLayoutManager.LayoutParams;
   }

   @Override
   void collectPrefetchPositionsForLayoutState(
      RecyclerView.State var1, LinearLayoutManager.LayoutState var2, RecyclerView.LayoutManager.LayoutPrefetchRegistry var3
   ) {
      int var5 = this.mSpanCount;

      for (int var4 = 0; var4 < this.mSpanCount && var2.hasMore(var1) && var5 > 0; var4++) {
         int var6 = var2.mCurrentPosition;
         var3.addPosition(var6, Math.max(0, var2.mScrollingOffset));
         var5 -= this.mSpanSizeLookup.getSpanSize(var6);
         var2.mCurrentPosition = var2.mCurrentPosition + var2.mItemDirection;
      }
   }

   @Override
   public int computeHorizontalScrollOffset(RecyclerView.State var1) {
      return this.mUsingSpansToEstimateScrollBarDimensions ? this.computeScrollOffsetWithSpanInfo(var1) : super.computeHorizontalScrollOffset(var1);
   }

   @Override
   public int computeHorizontalScrollRange(RecyclerView.State var1) {
      return this.mUsingSpansToEstimateScrollBarDimensions ? this.computeScrollRangeWithSpanInfo(var1) : super.computeHorizontalScrollRange(var1);
   }

   @Override
   public int computeVerticalScrollOffset(RecyclerView.State var1) {
      return this.mUsingSpansToEstimateScrollBarDimensions ? this.computeScrollOffsetWithSpanInfo(var1) : super.computeVerticalScrollOffset(var1);
   }

   @Override
   public int computeVerticalScrollRange(RecyclerView.State var1) {
      return this.mUsingSpansToEstimateScrollBarDimensions ? this.computeScrollRangeWithSpanInfo(var1) : super.computeVerticalScrollRange(var1);
   }

   @Override
   View findReferenceChild(RecyclerView.Recycler var1, RecyclerView.State var2, boolean var3, boolean var4) {
      int var5 = this.getChildCount();
      int var6 = -1;
      byte var7 = 1;
      if (var4) {
         var5 = this.getChildCount() - 1;
         var7 = -1;
      } else {
         var6 = var5;
         var5 = 0;
      }

      int var10 = var2.getItemCount();
      this.ensureLayoutState();
      int var9 = this.mOrientationHelper.getStartAfterPadding();
      int var8 = this.mOrientationHelper.getEndAfterPadding();
      View var13 = null;
      View var12 = null;

      while (var5 != var6) {
         View var16 = this.getChildAt(var5);
         int var11 = this.getPosition(var16);
         View var15 = var13;
         View var14 = var12;
         if (var11 >= 0) {
            var15 = var13;
            var14 = var12;
            if (var11 < var10) {
               if (this.getSpanIndex(var1, var2, var11) != 0) {
                  var15 = var13;
                  var14 = var12;
               } else if (((RecyclerView.LayoutParams)var16.getLayoutParams()).isItemRemoved()) {
                  var15 = var13;
                  var14 = var12;
                  if (var12 == null) {
                     var14 = var16;
                     var15 = var13;
                  }
               } else {
                  if (this.mOrientationHelper.getDecoratedStart(var16) < var8 && this.mOrientationHelper.getDecoratedEnd(var16) >= var9) {
                     return var16;
                  }

                  var15 = var13;
                  var14 = var12;
                  if (var13 == null) {
                     var15 = var16;
                     var14 = var12;
                  }
               }
            }
         }

         var5 += var7;
         var13 = var15;
         var12 = var14;
      }

      if (var13 == null) {
         var13 = var12;
      }

      return var13;
   }

   @Override
   public RecyclerView.LayoutParams generateDefaultLayoutParams() {
      return this.mOrientation == 0 ? new GridLayoutManager.LayoutParams(-2, -1) : new GridLayoutManager.LayoutParams(-1, -2);
   }

   @Override
   public RecyclerView.LayoutParams generateLayoutParams(Context var1, AttributeSet var2) {
      return new GridLayoutManager.LayoutParams(var1, var2);
   }

   @Override
   public RecyclerView.LayoutParams generateLayoutParams(android.view.ViewGroup.LayoutParams var1) {
      return var1 instanceof MarginLayoutParams ? new GridLayoutManager.LayoutParams((MarginLayoutParams)var1) : new GridLayoutManager.LayoutParams(var1);
   }

   @Override
   public int getColumnCountForAccessibility(RecyclerView.Recycler var1, RecyclerView.State var2) {
      if (this.mOrientation == 1) {
         return this.mSpanCount;
      } else {
         return var2.getItemCount() < 1 ? 0 : this.getSpanGroupIndex(var1, var2, var2.getItemCount() - 1) + 1;
      }
   }

   @Override
   public int getRowCountForAccessibility(RecyclerView.Recycler var1, RecyclerView.State var2) {
      if (this.mOrientation == 0) {
         return this.mSpanCount;
      } else {
         return var2.getItemCount() < 1 ? 0 : this.getSpanGroupIndex(var1, var2, var2.getItemCount() - 1) + 1;
      }
   }

   int getSpaceForSpanRange(int var1, int var2) {
      if (this.mOrientation == 1 && this.isLayoutRTL()) {
         int[] var5 = this.mCachedBorders;
         int var3 = this.mSpanCount;
         return var5[var3 - var1] - var5[var3 - var1 - var2];
      } else {
         int[] var4 = this.mCachedBorders;
         return var4[var2 + var1] - var4[var1];
      }
   }

   public int getSpanCount() {
      return this.mSpanCount;
   }

   public GridLayoutManager.SpanSizeLookup getSpanSizeLookup() {
      return this.mSpanSizeLookup;
   }

   public boolean isUsingSpansToEstimateScrollbarDimensions() {
      return this.mUsingSpansToEstimateScrollBarDimensions;
   }

   @Override
   void layoutChunk(RecyclerView.Recycler var1, RecyclerView.State var2, LinearLayoutManager.LayoutState var3, LinearLayoutManager.LayoutChunkResult var4) {
      int var15 = this.mOrientationHelper.getModeInOther();
      boolean var10;
      if (var15 != 1073741824) {
         var10 = 1;
      } else {
         var10 = 0;
      }

      int var11;
      if (this.getChildCount() > 0) {
         var11 = this.mCachedBorders[this.mSpanCount];
      } else {
         var11 = 0;
      }

      if (var10) {
         this.updateMeasurements();
      }

      boolean var16;
      if (var3.mItemDirection == 1) {
         var16 = true;
      } else {
         var16 = false;
      }

      int var8 = this.mSpanCount;
      if (!var16) {
         var8 = this.getSpanIndex(var1, var2, var3.mCurrentPosition) + this.getSpanSize(var1, var2, var3.mCurrentPosition);
      }

      int var13;
      for (var13 = 0; var13 < this.mSpanCount && var3.hasMore(var2) && var8 > 0; var13++) {
         int var9 = var3.mCurrentPosition;
         int var12 = this.getSpanSize(var1, var2, var9);
         if (var12 > this.mSpanCount) {
            StringBuilder var18 = new StringBuilder();
            var18.append("Item at position ");
            var18.append(var9);
            var18.append(" requires ");
            var18.append(var12);
            var18.append(" spans but GridLayoutManager has only ");
            var18.append(this.mSpanCount);
            var18.append(" spans.");
            throw new IllegalArgumentException(var18.toString());
         }

         var8 -= var12;
         if (var8 < 0) {
            break;
         }

         View var17 = var3.next(var1);
         if (var17 == null) {
            break;
         }

         this.mSet[var13] = var17;
      }

      if (var13 == 0) {
         var4.mFinished = true;
      } else {
         float var6 = 0.0F;
         this.assignSpans(var1, var2, var13, var16);
         int var51 = 0;
         var8 = 0;

         while (var51 < var13) {
            View var23 = this.mSet[var51];
            if (var3.mScrapList == null) {
               if (var16) {
                  this.addView(var23);
               } else {
                  this.addView(var23, 0);
               }
            } else if (var16) {
               this.addDisappearingView(var23);
            } else {
               this.addDisappearingView(var23, 0);
            }

            this.calculateItemDecorationsForChild(var23, this.mDecorInsets);
            this.measureChild(var23, var15, false);
            int var14 = this.mOrientationHelper.getDecoratedMeasurement(var23);
            int var32 = var8;
            if (var14 > var8) {
               var32 = var14;
            }

            GridLayoutManager.LayoutParams var19 = (GridLayoutManager.LayoutParams)var23.getLayoutParams();
            float var7 = (float)this.mOrientationHelper.getDecoratedMeasurementInOther(var23) * 1.0F / (float)var19.mSpanSize;
            float var5 = var6;
            if (var7 > var6) {
               var5 = var7;
            }

            var51++;
            var8 = var32;
            var6 = var5;
         }

         int var33 = var8;
         if (var10) {
            this.guessMeasurement(var6, var11);
            var10 = 0;
            var8 = 0;

            while (true) {
               var33 = var8;
               if (var10 >= var13) {
                  break;
               }

               View var20 = this.mSet[var10];
               this.measureChild(var20, 1073741824, true);
               var11 = this.mOrientationHelper.getDecoratedMeasurement(var20);
               var33 = var8;
               if (var11 > var8) {
                  var33 = var11;
               }

               var10++;
               var8 = var33;
            }
         }

         for (int var28 = 0; var28 < var13; var28++) {
            View var59 = this.mSet[var28];
            if (this.mOrientationHelper.getDecoratedMeasurement(var59) != var33) {
               GridLayoutManager.LayoutParams var21 = (GridLayoutManager.LayoutParams)var59.getLayoutParams();
               Rect var24 = var21.mDecorInsets;
               var11 = var24.top + var24.bottom + var21.topMargin + var21.bottomMargin;
               var10 = var24.left + var24.right + var21.leftMargin + var21.rightMargin;
               var51 = this.getSpaceForSpanRange(var21.mSpanIndex, var21.mSpanSize);
               if (this.mOrientation == 1) {
                  var10 = getChildMeasureSpec(var51, 1073741824, var10, var21.width, false);
                  var11 = MeasureSpec.makeMeasureSpec(var33 - var11, 1073741824);
               } else {
                  var10 = MeasureSpec.makeMeasureSpec(var33 - var10, 1073741824);
                  var11 = getChildMeasureSpec(var51, 1073741824, var11, var21.height, false);
               }

               this.measureChildWithDecorationsAndMargin(var59, var10, var11, true);
            }
         }

         int var57 = 0;
         var4.mConsumed = var33;
         if (this.mOrientation == 1) {
            if (var3.mLayoutDirection == -1) {
               var8 = var3.mOffset;
               var33 = var8 - var33;
            } else {
               var10 = var3.mOffset;
               int var41 = var33 + var10;
               var33 = var10;
               var8 = var41;
            }

            var10 = 0;
            var11 = 0;
         } else if (var3.mLayoutDirection == -1) {
            var10 = var3.mOffset;
            var11 = var10 - var33;
            var33 = 0;
            var8 = 0;
         } else {
            var11 = var3.mOffset;
            var10 = var33 + var11;
            var8 = 0;
            var33 = 0;
         }

         while (var57 < var13) {
            View var22 = this.mSet[var57];
            GridLayoutManager.LayoutParams var25 = (GridLayoutManager.LayoutParams)var22.getLayoutParams();
            if (this.mOrientation == 1) {
               if (this.isLayoutRTL()) {
                  var10 = this.getPaddingLeft() + this.mCachedBorders[this.mSpanCount - var25.mSpanIndex];
                  var51 = this.mOrientationHelper.getDecoratedMeasurementInOther(var22);
                  var11 = var10;
                  var10 -= var51;
               } else {
                  var11 = this.getPaddingLeft() + this.mCachedBorders[var25.mSpanIndex];
                  var51 = this.mOrientationHelper.getDecoratedMeasurementInOther(var22);
                  var10 = var11;
                  var11 = var51 + var11;
               }

               var51 = var8;
               var8 = var33;
               var33 = var10;
            } else {
               var51 = this.getPaddingTop() + this.mCachedBorders[var25.mSpanIndex];
               var15 = this.mOrientationHelper.getDecoratedMeasurementInOther(var22);
               var8 = var51;
               var33 = var11;
               var51 = var15 + var51;
               var11 = var10;
            }

            this.layoutDecoratedWithMargins(var22, var33, var8, var11, var51);
            if (var25.isItemRemoved() || var25.isItemChanged()) {
               var4.mIgnoreConsumed = true;
            }

            var4.mFocusable = var4.mFocusable | var22.hasFocusable();
            var57++;
            var10 = var11;
            var11 = var33;
            var33 = var8;
            var8 = var51;
         }

         Arrays.fill(this.mSet, null);
      }
   }

   @Override
   void onAnchorReady(RecyclerView.Recycler var1, RecyclerView.State var2, LinearLayoutManager.AnchorInfo var3, int var4) {
      super.onAnchorReady(var1, var2, var3, var4);
      this.updateMeasurements();
      if (var2.getItemCount() > 0 && !var2.isPreLayout()) {
         this.ensureAnchorIsInCorrectSpan(var1, var2, var3, var4);
      }

      this.ensureViewSet();
   }

   @Override
   public View onFocusSearchFailed(View var1, int var2, RecyclerView.Recycler var3, RecyclerView.State var4) {
      View var22 = this.findContainingItemView(var1);
      View var21 = null;
      if (var22 == null) {
         return null;
      } else {
         GridLayoutManager.LayoutParams var23 = (GridLayoutManager.LayoutParams)var22.getLayoutParams();
         int var14 = var23.mSpanIndex;
         int var15 = var23.mSpanIndex + var23.mSpanSize;
         if (super.onFocusSearchFailed(var1, var2, var3, var4) == null) {
            return null;
         } else {
            boolean var20;
            if (this.convertFocusDirectionToLayoutDirection(var2) == 1) {
               var20 = true;
            } else {
               var20 = false;
            }

            boolean var26;
            if (var20 != this.mShouldReverseLayout) {
               var26 = 1;
            } else {
               var26 = 0;
            }

            int var6;
            byte var8;
            if (var26) {
               var26 = this.getChildCount() - 1;
               var6 = -1;
               var8 = -1;
            } else {
               var6 = this.getChildCount();
               var26 = 0;
               var8 = 1;
            }

            boolean var9;
            if (this.mOrientation == 1 && this.isLayoutRTL()) {
               var9 = true;
            } else {
               var9 = false;
            }

            int var16 = this.getSpanGroupIndex(var3, var4, var26);
            int var11 = var26;
            int var7 = 0;
            int var12 = -1;
            var26 = -1;
            int var5 = 0;
            var1 = null;
            int var10 = var6;

            for (int var29 = var7; var11 != var10; var11 += var8) {
               var7 = this.getSpanGroupIndex(var3, var4, var11);
               View var35 = this.getChildAt(var11);
               if (var35 == var22) {
                  break;
               }

               if (var35.hasFocusable() && var7 != var16) {
                  if (var21 != null) {
                     break;
                  }
               } else {
                  GridLayoutManager.LayoutParams var24 = (GridLayoutManager.LayoutParams)var35.getLayoutParams();
                  int var18 = var24.mSpanIndex;
                  int var17 = var24.mSpanIndex + var24.mSpanSize;
                  if (var35.hasFocusable() && var18 == var14 && var17 == var15) {
                     return var35;
                  }

                  label142: {
                     label108:
                     if ((!var35.hasFocusable() || var21 != null) && (var35.hasFocusable() || var1 != null)) {
                        var7 = Math.max(var18, var14);
                        int var19 = Math.min(var17, var15) - var7;
                        if (var35.hasFocusable()) {
                           if (var19 > var29) {
                              break label108;
                           }

                           if (var19 == var29) {
                              boolean var32;
                              if (var18 > var12) {
                                 var32 = true;
                              } else {
                                 var32 = false;
                              }

                              if (var9 == var32) {
                                 break label108;
                              }
                           }
                        } else if (var21 == null) {
                           var33 = true;
                           boolean var13 = true;
                           if (this.isViewPartiallyVisible(var35, false, true)) {
                              if (var19 > var5) {
                                 break label142;
                              }

                              if (var19 == var5) {
                                 boolean var34;
                                 if (var18 > var26) {
                                    var34 = var13;
                                 } else {
                                    var34 = false;
                                 }

                                 if (var9 == var34) {
                                    break label108;
                                 }
                              }
                           }
                        }

                        var33 = false;
                        break label142;
                     }

                     var33 = true;
                  }

                  if (var33) {
                     if (var35.hasFocusable()) {
                        var12 = var24.mSpanIndex;
                        var29 = Math.min(var17, var15) - Math.max(var18, var14);
                        var21 = var35;
                     } else {
                        var26 = var24.mSpanIndex;
                        var5 = Math.min(var17, var15) - Math.max(var18, var14);
                        var1 = var35;
                     }
                  }
               }
            }

            if (var21 != null) {
               var1 = var21;
            }

            return var1;
         }
      }
   }

   @Override
   public void onInitializeAccessibilityNodeInfoForItem(RecyclerView.Recycler var1, RecyclerView.State var2, View var3, AccessibilityNodeInfoCompat var4) {
      android.view.ViewGroup.LayoutParams var6 = var3.getLayoutParams();
      if (!(var6 instanceof GridLayoutManager.LayoutParams)) {
         super.onInitializeAccessibilityNodeInfoForItem(var3, var4);
      } else {
         GridLayoutManager.LayoutParams var7 = (GridLayoutManager.LayoutParams)var6;
         int var5 = this.getSpanGroupIndex(var1, var2, var7.getViewLayoutPosition());
         if (this.mOrientation == 0) {
            var4.setCollectionItemInfo(
               AccessibilityNodeInfoCompat.CollectionItemInfoCompat.obtain(var7.getSpanIndex(), var7.getSpanSize(), var5, 1, false, false)
            );
         } else {
            var4.setCollectionItemInfo(
               AccessibilityNodeInfoCompat.CollectionItemInfoCompat.obtain(var5, 1, var7.getSpanIndex(), var7.getSpanSize(), false, false)
            );
         }
      }
   }

   @Override
   public void onItemsAdded(RecyclerView var1, int var2, int var3) {
      this.mSpanSizeLookup.invalidateSpanIndexCache();
      this.mSpanSizeLookup.invalidateSpanGroupIndexCache();
   }

   @Override
   public void onItemsChanged(RecyclerView var1) {
      this.mSpanSizeLookup.invalidateSpanIndexCache();
      this.mSpanSizeLookup.invalidateSpanGroupIndexCache();
   }

   @Override
   public void onItemsMoved(RecyclerView var1, int var2, int var3, int var4) {
      this.mSpanSizeLookup.invalidateSpanIndexCache();
      this.mSpanSizeLookup.invalidateSpanGroupIndexCache();
   }

   @Override
   public void onItemsRemoved(RecyclerView var1, int var2, int var3) {
      this.mSpanSizeLookup.invalidateSpanIndexCache();
      this.mSpanSizeLookup.invalidateSpanGroupIndexCache();
   }

   @Override
   public void onItemsUpdated(RecyclerView var1, int var2, int var3, Object var4) {
      this.mSpanSizeLookup.invalidateSpanIndexCache();
      this.mSpanSizeLookup.invalidateSpanGroupIndexCache();
   }

   @Override
   public void onLayoutChildren(RecyclerView.Recycler var1, RecyclerView.State var2) {
      if (var2.isPreLayout()) {
         this.cachePreLayoutSpanMapping();
      }

      super.onLayoutChildren(var1, var2);
      this.clearPreLayoutSpanMappingCache();
   }

   @Override
   public void onLayoutCompleted(RecyclerView.State var1) {
      super.onLayoutCompleted(var1);
      this.mPendingSpanCountChange = false;
   }

   @Override
   public int scrollHorizontallyBy(int var1, RecyclerView.Recycler var2, RecyclerView.State var3) {
      this.updateMeasurements();
      this.ensureViewSet();
      return super.scrollHorizontallyBy(var1, var2, var3);
   }

   @Override
   public int scrollVerticallyBy(int var1, RecyclerView.Recycler var2, RecyclerView.State var3) {
      this.updateMeasurements();
      this.ensureViewSet();
      return super.scrollVerticallyBy(var1, var2, var3);
   }

   @Override
   public void setMeasuredDimension(Rect var1, int var2, int var3) {
      if (this.mCachedBorders == null) {
         super.setMeasuredDimension(var1, var2, var3);
      }

      int var4 = this.getPaddingLeft() + this.getPaddingRight();
      int var5 = this.getPaddingTop() + this.getPaddingBottom();
      if (this.mOrientation == 1) {
         var3 = chooseSize(var3, var1.height() + var5, this.getMinimumHeight());
         int[] var6 = this.mCachedBorders;
         var4 = chooseSize(var2, var6[var6.length - 1] + var4, this.getMinimumWidth());
         var2 = var3;
         var3 = var4;
      } else {
         var2 = chooseSize(var2, var1.width() + var4, this.getMinimumWidth());
         int[] var7 = this.mCachedBorders;
         var4 = chooseSize(var3, var7[var7.length - 1] + var5, this.getMinimumHeight());
         var3 = var2;
         var2 = var4;
      }

      this.setMeasuredDimension(var3, var2);
   }

   public void setSpanCount(int var1) {
      if (var1 != this.mSpanCount) {
         this.mPendingSpanCountChange = true;
         if (var1 >= 1) {
            this.mSpanCount = var1;
            this.mSpanSizeLookup.invalidateSpanIndexCache();
            this.requestLayout();
         } else {
            StringBuilder var2 = new StringBuilder();
            var2.append("Span count should be at least 1. Provided ");
            var2.append(var1);
            throw new IllegalArgumentException(var2.toString());
         }
      }
   }

   public void setSpanSizeLookup(GridLayoutManager.SpanSizeLookup var1) {
      this.mSpanSizeLookup = var1;
   }

   @Override
   public void setStackFromEnd(boolean var1) {
      if (!var1) {
         super.setStackFromEnd(false);
      } else {
         throw new UnsupportedOperationException("GridLayoutManager does not support stack from end. Consider using reverse layout");
      }
   }

   public void setUsingSpansToEstimateScrollbarDimensions(boolean var1) {
      this.mUsingSpansToEstimateScrollBarDimensions = var1;
   }

   @Override
   public boolean supportsPredictiveItemAnimations() {
      boolean var1;
      if (this.mPendingSavedState == null && !this.mPendingSpanCountChange) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public static final class DefaultSpanSizeLookup extends GridLayoutManager.SpanSizeLookup {
      @Override
      public int getSpanIndex(int var1, int var2) {
         return var1 % var2;
      }

      @Override
      public int getSpanSize(int var1) {
         return 1;
      }
   }

   public static class LayoutParams extends RecyclerView.LayoutParams {
      public static final int INVALID_SPAN_ID = -1;
      int mSpanIndex = -1;
      int mSpanSize = 0;

      public LayoutParams(int var1, int var2) {
         super(var1, var2);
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

      public LayoutParams(RecyclerView.LayoutParams var1) {
         super(var1);
      }

      public int getSpanIndex() {
         return this.mSpanIndex;
      }

      public int getSpanSize() {
         return this.mSpanSize;
      }
   }

   public abstract static class SpanSizeLookup {
      private boolean mCacheSpanGroupIndices;
      private boolean mCacheSpanIndices;
      final SparseIntArray mSpanGroupIndexCache;
      final SparseIntArray mSpanIndexCache = new SparseIntArray();

      public SpanSizeLookup() {
         this.mSpanGroupIndexCache = new SparseIntArray();
         this.mCacheSpanIndices = false;
         this.mCacheSpanGroupIndices = false;
      }

      static int findFirstKeyLessThan(SparseIntArray var0, int var1) {
         int var3 = var0.size() - 1;
         int var2 = 0;

         while (var2 <= var3) {
            int var4 = var2 + var3 >>> 1;
            if (var0.keyAt(var4) < var1) {
               var2 = var4 + 1;
            } else {
               var3 = var4 - 1;
            }
         }

         var1 = var2 - 1;
         return var1 >= 0 && var1 < var0.size() ? var0.keyAt(var1) : -1;
      }

      int getCachedSpanGroupIndex(int var1, int var2) {
         if (!this.mCacheSpanGroupIndices) {
            return this.getSpanGroupIndex(var1, var2);
         } else {
            int var3 = this.mSpanGroupIndexCache.get(var1, -1);
            if (var3 != -1) {
               return var3;
            } else {
               var2 = this.getSpanGroupIndex(var1, var2);
               this.mSpanGroupIndexCache.put(var1, var2);
               return var2;
            }
         }
      }

      int getCachedSpanIndex(int var1, int var2) {
         if (!this.mCacheSpanIndices) {
            return this.getSpanIndex(var1, var2);
         } else {
            int var3 = this.mSpanIndexCache.get(var1, -1);
            if (var3 != -1) {
               return var3;
            } else {
               var2 = this.getSpanIndex(var1, var2);
               this.mSpanIndexCache.put(var1, var2);
               return var2;
            }
         }
      }

      public int getSpanGroupIndex(int var1, int var2) {
         int var4;
         int var5;
         int var11;
         label36: {
            label35: {
               if (this.mCacheSpanGroupIndices) {
                  var11 = findFirstKeyLessThan(this.mSpanGroupIndexCache, var1);
                  if (var11 != -1) {
                     int var7 = this.mSpanGroupIndexCache.get(var11);
                     int var6 = var11 + 1;
                     int var8 = this.getCachedSpanIndex(var11, var2) + this.getSpanSize(var11);
                     var4 = var7;
                     var5 = var6;
                     var11 = var8;
                     if (var8 != var2) {
                        break label36;
                     }

                     var4 = var7 + 1;
                     var5 = var6;
                     break label35;
                  }
               }

               var4 = 0;
               var5 = 0;
            }

            var11 = 0;
         }

         int var9 = this.getSpanSize(var1);
         int var13 = var5;

         while (var13 < var1) {
            int var14 = this.getSpanSize(var13);
            int var15 = var11 + var14;
            if (var15 == var2) {
               var5 = var4 + 1;
               var11 = 0;
            } else {
               var5 = var4;
               var11 = var15;
               if (var15 > var2) {
                  var5 = var4 + 1;
                  var11 = var14;
               }
            }

            var13++;
            var4 = var5;
         }

         var1 = var4;
         if (var11 + var9 > var2) {
            var1 = var4 + 1;
         }

         return var1;
      }

      // $VF: Irreducible bytecode was duplicated to produce valid code
      public int getSpanIndex(int var1, int var2) {
         int var8 = this.getSpanSize(var1);
         if (var8 == var2) {
            return 0;
         } else {
            int var3;
            int var4;
            if (this.mCacheSpanIndices) {
               int var5 = findFirstKeyLessThan(this.mSpanIndexCache, var1);
               if (var5 >= 0) {
                  var3 = this.mSpanIndexCache.get(var5) + this.getSpanSize(var5);
                  var4 = var5 + 1;
               } else {
                  var4 = 0;
                  var3 = 0;
               }
            } else {
               var4 = 0;
               var3 = 0;
            }

            while (var4 < var1) {
               int var6 = this.getSpanSize(var4);
               int var7 = var3 + var6;
               int var9;
               if (var7 == var2) {
                  var3 = 0;
                  var9 = var4;
               } else {
                  var9 = var4;
                  var3 = var7;
                  if (var7 > var2) {
                     var3 = var6;
                     var9 = var4;
                  }
               }

               var4 = var9 + 1;
            }

            return var8 + var3 <= var2 ? var3 : 0;
         }
      }

      public abstract int getSpanSize(int var1);

      public void invalidateSpanGroupIndexCache() {
         this.mSpanGroupIndexCache.clear();
      }

      public void invalidateSpanIndexCache() {
         this.mSpanIndexCache.clear();
      }

      public boolean isSpanGroupIndexCacheEnabled() {
         return this.mCacheSpanGroupIndices;
      }

      public boolean isSpanIndexCacheEnabled() {
         return this.mCacheSpanIndices;
      }

      public void setSpanGroupIndexCacheEnabled(boolean var1) {
         if (!var1) {
            this.mSpanGroupIndexCache.clear();
         }

         this.mCacheSpanGroupIndices = var1;
      }

      public void setSpanIndexCacheEnabled(boolean var1) {
         if (!var1) {
            this.mSpanGroupIndexCache.clear();
         }

         this.mCacheSpanIndices = var1;
      }
   }
}
