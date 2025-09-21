package com.lxj.easyadapter

import android.content.Context
import android.util.SparseArray
import android.view.View
import android.view.ViewGroup
import android.view.View.OnClickListener
import android.view.View.OnLongClickListener
import androidx.recyclerview.widget.RecyclerView
import androidx.recyclerview.widget.RecyclerView.Adapter
import com.lxj.easyadapter.MultiItemTypeAdapter.Companion
import com.lxj.easyadapter.MultiItemTypeAdapter.OnItemClickListener
import com.lxj.easyadapter.MultiItemTypeAdapter.onAttachedToRecyclerView.1
import com.lxj.easyadapter.MultiItemTypeAdapter.setListener.2
import kotlin.jvm.functions.Function3
import kotlin.jvm.internal.Intrinsics

open class MultiItemTypeAdapter<T>(data: List<Any>) : Adapter<ViewHolder> {
   @JvmStatic
   private int BASE_ITEM_TYPE_FOOTER = 200000;
   @JvmStatic
   private int BASE_ITEM_TYPE_HEADER = 100000;
   @JvmStatic
   public Companion Companion = new Companion(null);

   public final var data: List<Any>
      internal set
   public final val footersCount: Int
      public final get() {
         return this.mFootViews.size();
      }

   public final val headersCount: Int
      public final get() {
         return this.mHeaderViews.size();
      }

   private final val mFootViews: SparseArray<View>
   private final val mHeaderViews: SparseArray<View>
   protected final var mItemDelegateManager: ItemDelegateManager<Any>
      internal set
   protected final var mOnItemClickListener: OnItemClickListener?
      internal set
   private final val realItemCount: Int
      private final get() {
         return this.getItemCount() - this.getHeadersCount() - this.getFootersCount();
      }


   init {
      Intrinsics.checkParameterIsNotNull(var1, "data");
      super();
      this.data = var1;
      this.mHeaderViews = new SparseArray();
      this.mFootViews = new SparseArray();
      this.mItemDelegateManager = new ItemDelegateManager();
   }

   private fun isFooterViewPos(position: Int): Boolean {
      var var2: Boolean;
      if (var1 >= this.getHeadersCount() + this.getRealItemCount()) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   private fun isHeaderViewPos(position: Int): Boolean {
      var var2: Boolean;
      if (var1 < this.getHeadersCount()) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   public fun addFootView(view: View) {
      Intrinsics.checkParameterIsNotNull(var1, "view");
      this.mFootViews.put(this.mFootViews.size() + 200000, var1);
   }

   public fun addHeaderView(view: View) {
      Intrinsics.checkParameterIsNotNull(var1, "view");
      this.mHeaderViews.put(this.mHeaderViews.size() + 100000, var1);
   }

   public fun addItemDelegate(viewType: Int, itemViewDelegate: ItemDelegate<Any>): MultiItemTypeAdapter<Any> {
      Intrinsics.checkParameterIsNotNull(var2, "itemViewDelegate");
      this.mItemDelegateManager.addDelegate(var1, var2);
      return this;
   }

   public fun addItemDelegate(itemViewDelegate: ItemDelegate<Any>): MultiItemTypeAdapter<Any> {
      Intrinsics.checkParameterIsNotNull(var1, "itemViewDelegate");
      this.mItemDelegateManager.addDelegate(var1);
      return this;
   }

   public fun convert(holder: ViewHolder, t: Any) {
      Intrinsics.checkParameterIsNotNull(var1, "holder");
      this.mItemDelegateManager.convert(var1, var2, var1.getAdapterPosition() - this.getHeadersCount());
   }

   public open fun getItemCount(): Int {
      return this.getHeadersCount() + this.getFootersCount() + this.data.size();
   }

   public open fun getItemViewType(position: Int): Int {
      if (this.isHeaderViewPos(var1)) {
         return this.mHeaderViews.keyAt(var1);
      } else if (this.isFooterViewPos(var1)) {
         return this.mFootViews.keyAt(var1 - this.getHeadersCount() - this.getRealItemCount());
      } else {
         if (!this.useItemDelegateManager()) {
            var1 = super.getItemViewType(var1);
         } else {
            var1 = this.mItemDelegateManager.getItemViewType(this.data.get(var1 - this.getHeadersCount()), var1 - this.getHeadersCount());
         }

         return var1;
      }
   }

   protected fun isEnabled(viewType: Int): Boolean {
      return true;
   }

   public open fun onAttachedToRecyclerView(recyclerView: RecyclerView) {
      Intrinsics.checkParameterIsNotNull(var1, "recyclerView");
      super.onAttachedToRecyclerView(var1);
      WrapperUtils.INSTANCE.onAttachedToRecyclerView(var1, (new 1(this)) as Function3);
   }

   public open fun onBindViewHolder(holder: ViewHolder, position: Int) {
      Intrinsics.checkParameterIsNotNull(var1, "holder");
      if (!this.isHeaderViewPos(var2)) {
         if (!this.isFooterViewPos(var2)) {
            this.convert(var1, (T)this.data.get(var2 - this.getHeadersCount()));
         }
      }
   }

   public open fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
      Intrinsics.checkParameterIsNotNull(var1, "parent");
      if (this.mHeaderViews.get(var2) != null) {
         var var7: com.lxj.easyadapter.ViewHolder.Companion = ViewHolder.Companion;
         var var10: Any = this.mHeaderViews.get(var2);
         if (var10 == null) {
            Intrinsics.throwNpe();
         }

         return var7.createViewHolder(var10 as View);
      } else if (this.mFootViews.get(var2) != null) {
         var var6: com.lxj.easyadapter.ViewHolder.Companion = ViewHolder.Companion;
         var var9: Any = this.mFootViews.get(var2);
         if (var9 == null) {
            Intrinsics.throwNpe();
         }

         return var6.createViewHolder(var9 as View);
      } else {
         var var3: Int = this.mItemDelegateManager.getItemViewDelegate(var2).getLayoutId();
         var var5: com.lxj.easyadapter.ViewHolder.Companion = ViewHolder.Companion;
         var var4: Context = var1.getContext();
         Intrinsics.checkExpressionValueIsNotNull(var4, "parent.context");
         var var8: ViewHolder = var5.createViewHolder(var4, var1, var3);
         this.onViewHolderCreated(var8, var8.getConvertView());
         this.setListener(var1, var8, var2);
         return var8;
      }
   }

   public open fun onViewAttachedToWindow(holder: ViewHolder) {
      Intrinsics.checkParameterIsNotNull(var1, "holder");
      var var3: androidx.recyclerview.widget.RecyclerView.ViewHolder = var1 as androidx.recyclerview.widget.RecyclerView.ViewHolder;
      super.onViewAttachedToWindow(var1 as androidx.recyclerview.widget.RecyclerView.ViewHolder);
      var var2: Int = var1.getLayoutPosition();
      if (this.isHeaderViewPos(var2) || this.isFooterViewPos(var2)) {
         WrapperUtils.INSTANCE.setFullSpan(var3);
      }
   }

   public fun onViewHolderCreated(holder: ViewHolder, itemView: View) {
      Intrinsics.checkParameterIsNotNull(var1, "holder");
      Intrinsics.checkParameterIsNotNull(var2, "itemView");
   }

   protected fun setListener(parent: ViewGroup, viewHolder: ViewHolder, viewType: Int) {
      Intrinsics.checkParameterIsNotNull(var1, "parent");
      Intrinsics.checkParameterIsNotNull(var2, "viewHolder");
      if (this.isEnabled(var3)) {
         var2.getConvertView().setOnClickListener((new com.lxj.easyadapter.MultiItemTypeAdapter.setListener.1(this, var2)) as OnClickListener);
         var2.getConvertView().setOnLongClickListener((new 2(this, var2)) as OnLongClickListener);
      }
   }

   public fun setOnItemClickListener(onItemClickListener: OnItemClickListener) {
      Intrinsics.checkParameterIsNotNull(var1, "onItemClickListener");
      this.mOnItemClickListener = var1;
   }

   protected fun useItemDelegateManager(): Boolean {
      var var1: Boolean;
      if (this.mItemDelegateManager.getItemViewDelegateCount() > 0) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }
}
