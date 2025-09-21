package androidx.recyclerview.widget;

import android.util.Log;
import android.view.ViewGroup;
import androidx.core.util.Preconditions;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;

class ConcatAdapterController implements NestedAdapterWrapper.Callback {
   private List<WeakReference<RecyclerView>> mAttachedRecyclerViews = new ArrayList<>();
   private final IdentityHashMap<RecyclerView.ViewHolder, NestedAdapterWrapper> mBinderLookup = new IdentityHashMap<>();
   private final ConcatAdapter mConcatAdapter;
   private ConcatAdapterController.WrapperAndLocalPosition mReusableHolder;
   private final ConcatAdapter.Config.StableIdMode mStableIdMode;
   private final StableIdStorage mStableIdStorage;
   private final ViewTypeStorage mViewTypeStorage;
   private List<NestedAdapterWrapper> mWrappers = new ArrayList<>();

   ConcatAdapterController(ConcatAdapter var1, ConcatAdapter.Config var2) {
      this.mReusableHolder = new ConcatAdapterController.WrapperAndLocalPosition();
      this.mConcatAdapter = var1;
      if (var2.isolateViewTypes) {
         this.mViewTypeStorage = new ViewTypeStorage.IsolatedViewTypeStorage();
      } else {
         this.mViewTypeStorage = new ViewTypeStorage.SharedIdRangeViewTypeStorage();
      }

      this.mStableIdMode = var2.stableIdMode;
      if (var2.stableIdMode == ConcatAdapter.Config.StableIdMode.NO_STABLE_IDS) {
         this.mStableIdStorage = new StableIdStorage.NoStableIdStorage();
      } else if (var2.stableIdMode == ConcatAdapter.Config.StableIdMode.ISOLATED_STABLE_IDS) {
         this.mStableIdStorage = new StableIdStorage.IsolatedStableIdStorage();
      } else {
         if (var2.stableIdMode != ConcatAdapter.Config.StableIdMode.SHARED_STABLE_IDS) {
            throw new IllegalArgumentException("unknown stable id mode");
         }

         this.mStableIdStorage = new StableIdStorage.SharedPoolStableIdStorage();
      }
   }

   private void calculateAndUpdateStateRestorationPolicy() {
      RecyclerView.Adapter.StateRestorationPolicy var1 = this.computeStateRestorationPolicy();
      if (var1 != this.mConcatAdapter.getStateRestorationPolicy()) {
         this.mConcatAdapter.internalSetStateRestorationPolicy(var1);
      }
   }

   private RecyclerView.Adapter.StateRestorationPolicy computeStateRestorationPolicy() {
      for (NestedAdapterWrapper var2 : this.mWrappers) {
         RecyclerView.Adapter.StateRestorationPolicy var1 = var2.adapter.getStateRestorationPolicy();
         if (var1 == RecyclerView.Adapter.StateRestorationPolicy.PREVENT) {
            return RecyclerView.Adapter.StateRestorationPolicy.PREVENT;
         }

         if (var1 == RecyclerView.Adapter.StateRestorationPolicy.PREVENT_WHEN_EMPTY && var2.getCachedItemCount() == 0) {
            return RecyclerView.Adapter.StateRestorationPolicy.PREVENT;
         }
      }

      return RecyclerView.Adapter.StateRestorationPolicy.ALLOW;
   }

   private int countItemsBefore(NestedAdapterWrapper var1) {
      Iterator var3 = this.mWrappers.iterator();
      int var2 = 0;

      while (var3.hasNext()) {
         NestedAdapterWrapper var4 = (NestedAdapterWrapper)var3.next();
         if (var4 == var1) {
            break;
         }

         var2 += var4.getCachedItemCount();
      }

      return var2;
   }

   private ConcatAdapterController.WrapperAndLocalPosition findWrapperAndLocalPosition(int var1) {
      ConcatAdapterController.WrapperAndLocalPosition var3;
      if (this.mReusableHolder.mInUse) {
         var3 = new ConcatAdapterController.WrapperAndLocalPosition();
      } else {
         this.mReusableHolder.mInUse = true;
         var3 = this.mReusableHolder;
      }

      Iterator var5 = this.mWrappers.iterator();
      int var2 = var1;

      while (var5.hasNext()) {
         NestedAdapterWrapper var4 = (NestedAdapterWrapper)var5.next();
         if (var4.getCachedItemCount() > var2) {
            var3.mWrapper = var4;
            var3.mLocalPosition = var2;
            break;
         }

         var2 -= var4.getCachedItemCount();
      }

      if (var3.mWrapper != null) {
         return var3;
      } else {
         StringBuilder var6 = new StringBuilder();
         var6.append("Cannot find wrapper for ");
         var6.append(var1);
         throw new IllegalArgumentException(var6.toString());
      }
   }

   private NestedAdapterWrapper findWrapperFor(RecyclerView.Adapter<RecyclerView.ViewHolder> var1) {
      int var2 = this.indexOfWrapper(var1);
      return var2 == -1 ? null : this.mWrappers.get(var2);
   }

   private NestedAdapterWrapper getWrapper(RecyclerView.ViewHolder var1) {
      NestedAdapterWrapper var2 = this.mBinderLookup.get(var1);
      if (var2 != null) {
         return var2;
      } else {
         StringBuilder var3 = new StringBuilder();
         var3.append("Cannot find wrapper for ");
         var3.append(var1);
         var3.append(", seems like it is not bound by this adapter: ");
         var3.append(this);
         throw new IllegalStateException(var3.toString());
      }
   }

   private int indexOfWrapper(RecyclerView.Adapter<RecyclerView.ViewHolder> var1) {
      int var3 = this.mWrappers.size();

      for (int var2 = 0; var2 < var3; var2++) {
         if (this.mWrappers.get(var2).adapter == var1) {
            return var2;
         }
      }

      return -1;
   }

   private boolean isAttachedTo(RecyclerView var1) {
      Iterator var2 = this.mAttachedRecyclerViews.iterator();

      while (var2.hasNext()) {
         if (((WeakReference)var2.next()).get() == var1) {
            return true;
         }
      }

      return false;
   }

   private void releaseWrapperAndLocalPosition(ConcatAdapterController.WrapperAndLocalPosition var1) {
      var1.mInUse = false;
      var1.mWrapper = null;
      var1.mLocalPosition = -1;
      this.mReusableHolder = var1;
   }

   boolean addAdapter(int var1, RecyclerView.Adapter<RecyclerView.ViewHolder> var2) {
      if (var1 >= 0 && var1 <= this.mWrappers.size()) {
         if (this.hasStableIds()) {
            Preconditions.checkArgument(
               var2.hasStableIds(), "All sub adapters must have stable ids when stable id mode is ISOLATED_STABLE_IDS or SHARED_STABLE_IDS"
            );
         } else if (var2.hasStableIds()) {
            Log.w("ConcatAdapter", "Stable ids in the adapter will be ignored as the ConcatAdapter is configured not to have stable ids");
         }

         if (this.findWrapperFor(var2) != null) {
            return false;
         } else {
            NestedAdapterWrapper var4 = new NestedAdapterWrapper(var2, this, this.mViewTypeStorage, this.mStableIdStorage.createStableIdLookup());
            this.mWrappers.add(var1, var4);
            Iterator var3 = this.mAttachedRecyclerViews.iterator();

            while (var3.hasNext()) {
               RecyclerView var5 = (RecyclerView)((WeakReference)var3.next()).get();
               if (var5 != null) {
                  var2.onAttachedToRecyclerView(var5);
               }
            }

            if (var4.getCachedItemCount() > 0) {
               this.mConcatAdapter.notifyItemRangeInserted(this.countItemsBefore(var4), var4.getCachedItemCount());
            }

            this.calculateAndUpdateStateRestorationPolicy();
            return true;
         }
      } else {
         StringBuilder var6 = new StringBuilder();
         var6.append("Index must be between 0 and ");
         var6.append(this.mWrappers.size());
         var6.append(". Given:");
         var6.append(var1);
         throw new IndexOutOfBoundsException(var6.toString());
      }
   }

   boolean addAdapter(RecyclerView.Adapter<RecyclerView.ViewHolder> var1) {
      return this.addAdapter(this.mWrappers.size(), var1);
   }

   public boolean canRestoreState() {
      Iterator var1 = this.mWrappers.iterator();

      while (var1.hasNext()) {
         if (!((NestedAdapterWrapper)var1.next()).adapter.canRestoreState()) {
            return false;
         }
      }

      return true;
   }

   public RecyclerView.Adapter<? extends RecyclerView.ViewHolder> getBoundAdapter(RecyclerView.ViewHolder var1) {
      NestedAdapterWrapper var2 = this.mBinderLookup.get(var1);
      return var2 == null ? null : var2.adapter;
   }

   public List<RecyclerView.Adapter<? extends RecyclerView.ViewHolder>> getCopyOfAdapters() {
      if (this.mWrappers.isEmpty()) {
         return Collections.emptyList();
      } else {
         ArrayList var1 = new ArrayList(this.mWrappers.size());
         Iterator var2 = this.mWrappers.iterator();

         while (var2.hasNext()) {
            var1.add(((NestedAdapterWrapper)var2.next()).adapter);
         }

         return var1;
      }
   }

   public long getItemId(int var1) {
      ConcatAdapterController.WrapperAndLocalPosition var4 = this.findWrapperAndLocalPosition(var1);
      long var2 = var4.mWrapper.getItemId(var4.mLocalPosition);
      this.releaseWrapperAndLocalPosition(var4);
      return var2;
   }

   public int getItemViewType(int var1) {
      ConcatAdapterController.WrapperAndLocalPosition var2 = this.findWrapperAndLocalPosition(var1);
      var1 = var2.mWrapper.getItemViewType(var2.mLocalPosition);
      this.releaseWrapperAndLocalPosition(var2);
      return var1;
   }

   public int getLocalAdapterPosition(RecyclerView.Adapter<? extends RecyclerView.ViewHolder> var1, RecyclerView.ViewHolder var2, int var3) {
      NestedAdapterWrapper var5 = this.mBinderLookup.get(var2);
      if (var5 == null) {
         return -1;
      } else {
         int var4 = var3 - this.countItemsBefore(var5);
         var3 = var5.adapter.getItemCount();
         if (var4 >= 0 && var4 < var3) {
            return var5.adapter.findRelativeAdapterPositionIn(var1, var2, var4);
         } else {
            StringBuilder var7 = new StringBuilder();
            var7.append("Detected inconsistent adapter updates. The local position of the view holder maps to ");
            var7.append(var4);
            var7.append(" which is out of bounds for the adapter with size ");
            var7.append(var3);
            var7.append(".Make sure to immediately call notify methods in your adapter when you change the backing dataviewHolder:");
            var7.append(var2);
            var7.append("adapter:");
            var7.append(var1);
            throw new IllegalStateException(var7.toString());
         }
      }
   }

   public int getTotalCount() {
      Iterator var2 = this.mWrappers.iterator();
      int var1 = 0;

      while (var2.hasNext()) {
         var1 += ((NestedAdapterWrapper)var2.next()).getCachedItemCount();
      }

      return var1;
   }

   public boolean hasStableIds() {
      boolean var1;
      if (this.mStableIdMode != ConcatAdapter.Config.StableIdMode.NO_STABLE_IDS) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public void onAttachedToRecyclerView(RecyclerView var1) {
      if (!this.isAttachedTo(var1)) {
         this.mAttachedRecyclerViews.add(new WeakReference<>(var1));
         Iterator var2 = this.mWrappers.iterator();

         while (var2.hasNext()) {
            ((NestedAdapterWrapper)var2.next()).adapter.onAttachedToRecyclerView(var1);
         }
      }
   }

   public void onBindViewHolder(RecyclerView.ViewHolder var1, int var2) {
      ConcatAdapterController.WrapperAndLocalPosition var3 = this.findWrapperAndLocalPosition(var2);
      this.mBinderLookup.put(var1, var3.mWrapper);
      var3.mWrapper.onBindViewHolder(var1, var3.mLocalPosition);
      this.releaseWrapperAndLocalPosition(var3);
   }

   @Override
   public void onChanged(NestedAdapterWrapper var1) {
      this.mConcatAdapter.notifyDataSetChanged();
      this.calculateAndUpdateStateRestorationPolicy();
   }

   public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup var1, int var2) {
      return this.mViewTypeStorage.getWrapperForGlobalType(var2).onCreateViewHolder(var1, var2);
   }

   public void onDetachedFromRecyclerView(RecyclerView var1) {
      for (int var2 = this.mAttachedRecyclerViews.size() - 1; var2 >= 0; var2--) {
         WeakReference var3 = this.mAttachedRecyclerViews.get(var2);
         if (var3.get() == null) {
            this.mAttachedRecyclerViews.remove(var2);
         } else if (var3.get() == var1) {
            this.mAttachedRecyclerViews.remove(var2);
            break;
         }
      }

      Iterator var4 = this.mWrappers.iterator();

      while (var4.hasNext()) {
         ((NestedAdapterWrapper)var4.next()).adapter.onDetachedFromRecyclerView(var1);
      }
   }

   public boolean onFailedToRecycleView(RecyclerView.ViewHolder var1) {
      NestedAdapterWrapper var3 = this.mBinderLookup.get(var1);
      if (var3 != null) {
         boolean var2 = var3.adapter.onFailedToRecycleView(var1);
         this.mBinderLookup.remove(var1);
         return var2;
      } else {
         StringBuilder var4 = new StringBuilder();
         var4.append("Cannot find wrapper for ");
         var4.append(var1);
         var4.append(", seems like it is not bound by this adapter: ");
         var4.append(this);
         throw new IllegalStateException(var4.toString());
      }
   }

   @Override
   public void onItemRangeChanged(NestedAdapterWrapper var1, int var2, int var3) {
      int var4 = this.countItemsBefore(var1);
      this.mConcatAdapter.notifyItemRangeChanged(var2 + var4, var3);
   }

   @Override
   public void onItemRangeChanged(NestedAdapterWrapper var1, int var2, int var3, Object var4) {
      int var5 = this.countItemsBefore(var1);
      this.mConcatAdapter.notifyItemRangeChanged(var2 + var5, var3, var4);
   }

   @Override
   public void onItemRangeInserted(NestedAdapterWrapper var1, int var2, int var3) {
      int var4 = this.countItemsBefore(var1);
      this.mConcatAdapter.notifyItemRangeInserted(var2 + var4, var3);
   }

   @Override
   public void onItemRangeMoved(NestedAdapterWrapper var1, int var2, int var3) {
      int var4 = this.countItemsBefore(var1);
      this.mConcatAdapter.notifyItemMoved(var2 + var4, var3 + var4);
   }

   @Override
   public void onItemRangeRemoved(NestedAdapterWrapper var1, int var2, int var3) {
      int var4 = this.countItemsBefore(var1);
      this.mConcatAdapter.notifyItemRangeRemoved(var2 + var4, var3);
   }

   @Override
   public void onStateRestorationPolicyChanged(NestedAdapterWrapper var1) {
      this.calculateAndUpdateStateRestorationPolicy();
   }

   public void onViewAttachedToWindow(RecyclerView.ViewHolder var1) {
      this.getWrapper(var1).adapter.onViewAttachedToWindow(var1);
   }

   public void onViewDetachedFromWindow(RecyclerView.ViewHolder var1) {
      this.getWrapper(var1).adapter.onViewDetachedFromWindow(var1);
   }

   public void onViewRecycled(RecyclerView.ViewHolder var1) {
      NestedAdapterWrapper var2 = this.mBinderLookup.get(var1);
      if (var2 != null) {
         var2.adapter.onViewRecycled(var1);
         this.mBinderLookup.remove(var1);
      } else {
         StringBuilder var3 = new StringBuilder();
         var3.append("Cannot find wrapper for ");
         var3.append(var1);
         var3.append(", seems like it is not bound by this adapter: ");
         var3.append(this);
         throw new IllegalStateException(var3.toString());
      }
   }

   boolean removeAdapter(RecyclerView.Adapter<RecyclerView.ViewHolder> var1) {
      int var2 = this.indexOfWrapper(var1);
      if (var2 == -1) {
         return false;
      } else {
         NestedAdapterWrapper var4 = this.mWrappers.get(var2);
         int var3 = this.countItemsBefore(var4);
         this.mWrappers.remove(var2);
         this.mConcatAdapter.notifyItemRangeRemoved(var3, var4.getCachedItemCount());
         Iterator var6 = this.mAttachedRecyclerViews.iterator();

         while (var6.hasNext()) {
            RecyclerView var5 = (RecyclerView)((WeakReference)var6.next()).get();
            if (var5 != null) {
               var1.onDetachedFromRecyclerView(var5);
            }
         }

         var4.dispose();
         this.calculateAndUpdateStateRestorationPolicy();
         return true;
      }
   }

   static class WrapperAndLocalPosition {
      boolean mInUse;
      int mLocalPosition;
      NestedAdapterWrapper mWrapper;
   }
}
