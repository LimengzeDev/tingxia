package com.chad.library.adapter.base

import android.content.Context
import android.util.SparseArray
import android.view.View
import android.view.ViewGroup
import com.chad.library.adapter.base.provider.BaseItemProvider
import com.chad.library.adapter.base.viewholder.BaseViewHolder

abstract class BaseProviderMultiAdapter<T> : BaseQuickAdapter<T, BaseViewHolder> {
   private final val mItemProviders: SparseArray<BaseItemProvider<Any>> by LazyKt.lazy(LazyThreadSafetyMode.NONE, <unrepresentable>.INSTANCE)
      private final get() {
         return this.mItemProviders$delegate.getValue() as SparseArray<BaseItemProvider<T>>;
      }


   open fun BaseProviderMultiAdapter() {
      this(null, 1, null);
   }

   open fun BaseProviderMultiAdapter(var1: MutableList<T>) {
      super(0, var1);
   }

   @JvmStatic
   fun `bindChildClick$lambda-6$lambda-5$lambda-4`(var0: BaseViewHolder, var1: BaseProviderMultiAdapter, var2: BaseItemProvider, var3: View) {
      var var4: Int = var0.getBindingAdapterPosition();
      if (var4 != -1) {
         var4 = var4 - var1.getHeaderLayoutCount();
         var2.onChildClick(var0, var3, var1.getData().get(var4), var4);
      }
   }

   @JvmStatic
   fun `bindChildClick$lambda-9$lambda-8$lambda-7`(var0: BaseViewHolder, var1: BaseProviderMultiAdapter, var2: BaseItemProvider, var3: View): Boolean {
      var var4: Int = var0.getBindingAdapterPosition();
      if (var4 == -1) {
         return false;
      } else {
         var4 = var4 - var1.getHeaderLayoutCount();
         return var2.onChildLongClick(var0, var3, var1.getData().get(var4), var4);
      }
   }

   @JvmStatic
   fun `bindClick$lambda-2`(var0: BaseViewHolder, var1: BaseProviderMultiAdapter, var2: View) {
      var var3: Int = var0.getBindingAdapterPosition();
      if (var3 != -1) {
         var var4: Int = var3 - var1.getHeaderLayoutCount();
         var var5: BaseItemProvider = var1.getMItemProviders().get(var0.getItemViewType()) as BaseItemProvider;
         var5.onClick(var0, var2, var1.getData().get(var4), var4);
      }
   }

   @JvmStatic
   fun `bindClick$lambda-3`(var0: BaseViewHolder, var1: BaseProviderMultiAdapter, var2: View): Boolean {
      var var3: Int = var0.getBindingAdapterPosition();
      if (var3 == -1) {
         return false;
      } else {
         var3 = var3 - var1.getHeaderLayoutCount();
         var var5: BaseItemProvider = var1.getMItemProviders().get(var0.getItemViewType()) as BaseItemProvider;
         return var5.onLongClick(var0, var2, var1.getData().get(var3), var3);
      }
   }

   public open fun addItemProvider(provider: BaseItemProvider<Any>) {
      var1.setAdapter$com_github_CymChad_brvah(this);
      this.getMItemProviders().put(var1.getItemViewType(), var1);
   }

   protected open fun bindChildClick(viewHolder: BaseViewHolder, viewType: Int) {
      if (this.getOnItemChildClickListener() == null) {
         var var5: BaseItemProvider = this.getItemProvider(var2);
         if (var5 == null) {
            return;
         }

         var var4: java.util.Iterator = var5.getChildClickViewIds().iterator();

         while (var4.hasNext()) {
            var var6: View = var1.itemView.findViewById((var4.next() as java.lang.Number).intValue());
            if (var6 != null) {
               if (!var6.isClickable()) {
                  var6.setClickable(true);
               }

               var6.setOnClickListener(new BaseProviderMultiAdapter$$ExternalSyntheticLambda1(var1, this, var5));
            }
         }
      }

      if (this.getOnItemChildLongClickListener() == null) {
         var var8: BaseItemProvider = this.getItemProvider(var2);
         if (var8 == null) {
            return;
         }

         var var9: java.util.Iterator = var8.getChildLongClickViewIds().iterator();

         while (var9.hasNext()) {
            var var10: View = var1.itemView.findViewById((var9.next() as java.lang.Number).intValue());
            if (var10 != null) {
               if (!var10.isLongClickable()) {
                  var10.setLongClickable(true);
               }

               var10.setOnLongClickListener(new BaseProviderMultiAdapter$$ExternalSyntheticLambda3(var1, this, var8));
            }
         }
      }
   }

   protected open fun bindClick(viewHolder: BaseViewHolder) {
      if (this.getOnItemClickListener() == null) {
         var1.itemView.setOnClickListener(new BaseProviderMultiAdapter$$ExternalSyntheticLambda0(var1, this));
      }

      if (this.getOnItemLongClickListener() == null) {
         var1.itemView.setOnLongClickListener(new BaseProviderMultiAdapter$$ExternalSyntheticLambda2(var1, this));
      }
   }

   protected override fun bindViewClickListener(viewHolder: BaseViewHolder, viewType: Int) {
      super.bindViewClickListener(var1, var2);
      this.bindClick(var1);
      this.bindChildClick(var1, var2);
   }

   protected override fun convert(holder: BaseViewHolder, item: Any) {
      var var3: BaseItemProvider = this.getItemProvider(var1.getItemViewType());
      var3.convert(var1, var2);
   }

   protected override fun convert(holder: BaseViewHolder, item: Any, payloads: List<Any>) {
      var var4: BaseItemProvider = this.getItemProvider(var1.getItemViewType());
      var4.convert(var1, var2, var3);
   }

   protected override fun getDefItemViewType(position: Int): Int {
      return this.getItemType(this.getData(), var1);
   }

   protected open fun getItemProvider(viewType: Int): BaseItemProvider<Any>? {
      return this.getMItemProviders().get(var1) as BaseItemProvider<T>;
   }

   protected abstract fun getItemType(data: List<Any>, position: Int): Int {
   }

   protected override fun onCreateDefViewHolder(parent: ViewGroup, viewType: Int): BaseViewHolder {
      var var3: BaseItemProvider = this.getItemProvider(var2);
      if (var3 != null) {
         var var4: Context = var1.getContext();
         var3.setContext(var4);
         var var6: BaseViewHolder = var3.onCreateViewHolder(var1, var2);
         var3.onViewHolderCreated(var6, var2);
         return var6;
      } else {
         var var5: StringBuilder = new StringBuilder();
         var5.append("ViewType: ");
         var5.append(var2);
         var5.append(" no such provider found，please use addItemProvider() first!");
         throw (new IllegalStateException(var5.toString().toString())) as java.lang.Throwable;
      }
   }

   public override fun onViewAttachedToWindow(holder: BaseViewHolder) {
      super.onViewAttachedToWindow(var1);
      var var2: BaseItemProvider = this.getItemProvider(var1.getItemViewType());
      if (var2 != null) {
         var2.onViewAttachedToWindow(var1);
      }
   }

   public open fun onViewDetachedFromWindow(holder: BaseViewHolder) {
      super.onViewDetachedFromWindow(var1);
      var var2: BaseItemProvider = this.getItemProvider(var1.getItemViewType());
      if (var2 != null) {
         var2.onViewDetachedFromWindow(var1);
      }
   }
}
