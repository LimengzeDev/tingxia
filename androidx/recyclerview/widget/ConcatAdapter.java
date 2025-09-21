package androidx.recyclerview.widget;

import android.view.ViewGroup;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

public final class ConcatAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
   static final String TAG = "ConcatAdapter";
   private final ConcatAdapterController mController;

   public ConcatAdapter(ConcatAdapter.Config var1, List<? extends RecyclerView.Adapter<? extends RecyclerView.ViewHolder>> var2) {
      this.mController = new ConcatAdapterController(this, var1);
      Iterator var3 = var2.iterator();

      while (var3.hasNext()) {
         this.addAdapter((RecyclerView.Adapter<? extends RecyclerView.ViewHolder>)var3.next());
      }

      super.setHasStableIds(this.mController.hasStableIds());
   }

   @SafeVarargs
   public ConcatAdapter(ConcatAdapter.Config var1, RecyclerView.Adapter<? extends RecyclerView.ViewHolder>... var2) {
      this(var1, Arrays.asList(var2));
   }

   public ConcatAdapter(List<? extends RecyclerView.Adapter<? extends RecyclerView.ViewHolder>> var1) {
      this(ConcatAdapter.Config.DEFAULT, var1);
   }

   @SafeVarargs
   public ConcatAdapter(RecyclerView.Adapter<? extends RecyclerView.ViewHolder>... var1) {
      this(ConcatAdapter.Config.DEFAULT, var1);
   }

   public boolean addAdapter(int var1, RecyclerView.Adapter<? extends RecyclerView.ViewHolder> var2) {
      return this.mController.addAdapter(var1, var2);
   }

   public boolean addAdapter(RecyclerView.Adapter<? extends RecyclerView.ViewHolder> var1) {
      return this.mController.addAdapter(var1);
   }

   @Override
   public int findRelativeAdapterPositionIn(RecyclerView.Adapter<? extends RecyclerView.ViewHolder> var1, RecyclerView.ViewHolder var2, int var3) {
      return this.mController.getLocalAdapterPosition(var1, var2, var3);
   }

   public List<? extends RecyclerView.Adapter<? extends RecyclerView.ViewHolder>> getAdapters() {
      return Collections.unmodifiableList(this.mController.getCopyOfAdapters());
   }

   @Override
   public int getItemCount() {
      return this.mController.getTotalCount();
   }

   @Override
   public long getItemId(int var1) {
      return this.mController.getItemId(var1);
   }

   @Override
   public int getItemViewType(int var1) {
      return this.mController.getItemViewType(var1);
   }

   void internalSetStateRestorationPolicy(RecyclerView.Adapter.StateRestorationPolicy var1) {
      super.setStateRestorationPolicy(var1);
   }

   @Override
   public void onAttachedToRecyclerView(RecyclerView var1) {
      this.mController.onAttachedToRecyclerView(var1);
   }

   @Override
   public void onBindViewHolder(RecyclerView.ViewHolder var1, int var2) {
      this.mController.onBindViewHolder(var1, var2);
   }

   @Override
   public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup var1, int var2) {
      return this.mController.onCreateViewHolder(var1, var2);
   }

   @Override
   public void onDetachedFromRecyclerView(RecyclerView var1) {
      this.mController.onDetachedFromRecyclerView(var1);
   }

   @Override
   public boolean onFailedToRecycleView(RecyclerView.ViewHolder var1) {
      return this.mController.onFailedToRecycleView(var1);
   }

   @Override
   public void onViewAttachedToWindow(RecyclerView.ViewHolder var1) {
      this.mController.onViewAttachedToWindow(var1);
   }

   @Override
   public void onViewDetachedFromWindow(RecyclerView.ViewHolder var1) {
      this.mController.onViewDetachedFromWindow(var1);
   }

   @Override
   public void onViewRecycled(RecyclerView.ViewHolder var1) {
      this.mController.onViewRecycled(var1);
   }

   public boolean removeAdapter(RecyclerView.Adapter<? extends RecyclerView.ViewHolder> var1) {
      return this.mController.removeAdapter(var1);
   }

   @Override
   public void setHasStableIds(boolean var1) {
      throw new UnsupportedOperationException(
         "Calling setHasStableIds is not allowed on the ConcatAdapter. Use the Config object passed in the constructor to control this behavior"
      );
   }

   @Override
   public void setStateRestorationPolicy(RecyclerView.Adapter.StateRestorationPolicy var1) {
      throw new UnsupportedOperationException(
         "Calling setStateRestorationPolicy is not allowed on the ConcatAdapter. This value is inferred from added adapters"
      );
   }

   public static final class Config {
      public static final ConcatAdapter.Config DEFAULT = new ConcatAdapter.Config(true, ConcatAdapter.Config.StableIdMode.NO_STABLE_IDS);
      public final boolean isolateViewTypes;
      public final ConcatAdapter.Config.StableIdMode stableIdMode;

      Config(boolean var1, ConcatAdapter.Config.StableIdMode var2) {
         this.isolateViewTypes = var1;
         this.stableIdMode = var2;
      }

      public static final class Builder {
         private boolean mIsolateViewTypes = ConcatAdapter.Config.DEFAULT.isolateViewTypes;
         private ConcatAdapter.Config.StableIdMode mStableIdMode = ConcatAdapter.Config.DEFAULT.stableIdMode;

         public ConcatAdapter.Config build() {
            return new ConcatAdapter.Config(this.mIsolateViewTypes, this.mStableIdMode);
         }

         public ConcatAdapter.Config.Builder setIsolateViewTypes(boolean var1) {
            this.mIsolateViewTypes = var1;
            return this;
         }

         public ConcatAdapter.Config.Builder setStableIdMode(ConcatAdapter.Config.StableIdMode var1) {
            this.mStableIdMode = var1;
            return this;
         }
      }

      public static enum StableIdMode {
         ISOLATED_STABLE_IDS,
         NO_STABLE_IDS,
         SHARED_STABLE_IDS;
         private static final ConcatAdapter.Config.StableIdMode[] $VALUES;

         // $VF: Failed to inline enum fields
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         static {
            ConcatAdapter.Config.StableIdMode var0 = new ConcatAdapter.Config.StableIdMode();
            NO_STABLE_IDS = var0;
            ConcatAdapter.Config.StableIdMode var2 = new ConcatAdapter.Config.StableIdMode();
            ISOLATED_STABLE_IDS = var2;
            ConcatAdapter.Config.StableIdMode var1 = new ConcatAdapter.Config.StableIdMode();
            SHARED_STABLE_IDS = var1;
            $VALUES = new ConcatAdapter.Config.StableIdMode[]{var0, var2, var1};
         }
      }
   }
}
