package com.chad.library.adapter.base

import android.util.SparseArray
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import com.chad.library.adapter.base.binder.BaseItemBinder
import com.chad.library.adapter.base.viewholder.BaseViewHolder
import java.util.HashMap

open class BaseBinderAdapter(list: MutableList<Any>?) : BaseQuickAdapter(0, var1) {
   private final val classDiffMap: HashMap<Class<*>, DiffUtil.ItemCallback<Any>?> = new HashMap()
   private final val mBinderArray: SparseArray<BaseItemBinder<Any, *>>
   private final val mTypeMap: HashMap<Class<*>, Int> = new HashMap()

   open fun BaseBinderAdapter() {
      this(null, 1, null);
   }

   init {
      this.mBinderArray = new SparseArray();
      this.setDiffCallback(new BaseBinderAdapter.ItemCallback(this));
   }

   @JvmStatic
   fun `bindChildClick$lambda-11$lambda-10$lambda-9`(var0: BaseViewHolder, var1: BaseBinderAdapter, var2: BaseItemBinder, var3: View): Boolean {
      var var4: Int = var0.getBindingAdapterPosition();
      if (var4 == -1) {
         return false;
      } else {
         var4 = var4 - var1.getHeaderLayoutCount();
         return var2.onChildLongClick(var0, var3, var1.getData().get(var4), var4);
      }
   }

   @JvmStatic
   fun `bindChildClick$lambda-8$lambda-7$lambda-6`(var0: BaseViewHolder, var1: BaseBinderAdapter, var2: BaseItemBinder, var3: View) {
      var var4: Int = var0.getBindingAdapterPosition();
      if (var4 != -1) {
         var4 = var4 - var1.getHeaderLayoutCount();
         var2.onChildClick(var0, var3, var1.getData().get(var4), var4);
      }
   }

   @JvmStatic
   fun `bindClick$lambda-4`(var0: BaseViewHolder, var1: BaseBinderAdapter, var2: View) {
      var var3: Int = var0.getBindingAdapterPosition();
      if (var3 != -1) {
         var3 = var3 - var1.getHeaderLayoutCount();
         var var4: BaseItemBinder = var1.getItemBinder(var0.getItemViewType());
         var4.onClick(var0, var2, var1.getData().get(var3), var3);
      }
   }

   @JvmStatic
   fun `bindClick$lambda-5`(var0: BaseViewHolder, var1: BaseBinderAdapter, var2: View): Boolean {
      var var3: Int = var0.getBindingAdapterPosition();
      if (var3 == -1) {
         return false;
      } else {
         var3 = var3 - var1.getHeaderLayoutCount();
         var var4: BaseItemBinder = var1.getItemBinder(var0.getItemViewType());
         return var4.onLongClick(var0, var2, var1.getData().get(var3), var3);
      }
   }

   fun <T> addItemBinder(var1: Class<? extends T>, var2: BaseItemBinder<T, ?>): BaseBinderAdapter {
      return addItemBinder$default(this, var1, var2, null, 4, null);
   }

   public fun <T : Any> addItemBinder(clazz: Class<out T>, baseItemBinder: BaseItemBinder<T, *>, callback: DiffUtil.ItemCallback<T>?): BaseBinderAdapter {
      var var4: Int = this.mTypeMap.size() + 1;
      this.mTypeMap.put(var1, var4);
      this.mBinderArray.append(var4, var2);
      var2.set_adapter$com_github_CymChad_brvah(this);
      if (var3 != null) {
         this.classDiffMap.put(var1, var3);
      }

      return this;
   }

   protected open fun bindChildClick(viewHolder: BaseViewHolder, viewType: Int) {
      if (this.getOnItemChildClickListener() == null) {
         var var4: BaseItemBinder = this.getItemBinder(var2);
         var var6: java.util.Iterator = var4.getChildClickViewIds().iterator();

         while (var6.hasNext()) {
            var var5: View = var1.itemView.findViewById((var6.next() as java.lang.Number).intValue());
            if (var5 != null) {
               if (!var5.isClickable()) {
                  var5.setClickable(true);
               }

               var5.setOnClickListener(new BaseBinderAdapter$$ExternalSyntheticLambda1(var1, this, var4));
            }
         }
      }

      if (this.getOnItemChildLongClickListener() == null) {
         var var9: BaseItemBinder = this.getItemBinder(var2);
         var var10: java.util.Iterator = var9.getChildLongClickViewIds().iterator();

         while (var10.hasNext()) {
            var var8: View = var1.itemView.findViewById((var10.next() as java.lang.Number).intValue());
            if (var8 != null) {
               if (!var8.isLongClickable()) {
                  var8.setLongClickable(true);
               }

               var8.setOnLongClickListener(new BaseBinderAdapter$$ExternalSyntheticLambda3(var1, this, var9));
            }
         }
      }
   }

   protected open fun bindClick(viewHolder: BaseViewHolder) {
      if (this.getOnItemClickListener() == null) {
         var1.itemView.setOnClickListener(new BaseBinderAdapter$$ExternalSyntheticLambda0(var1, this));
      }

      if (this.getOnItemLongClickListener() == null) {
         var1.itemView.setOnLongClickListener(new BaseBinderAdapter$$ExternalSyntheticLambda2(var1, this));
      }
   }

   protected override fun bindViewClickListener(viewHolder: BaseViewHolder, viewType: Int) {
      super.bindViewClickListener(var1, var2);
      this.bindClick(var1);
      this.bindChildClick(var1, var2);
   }

   protected override fun convert(holder: BaseViewHolder, item: Any) {
      this.getItemBinder(var1.getItemViewType()).convert(var1, var2);
   }

   protected override fun convert(holder: BaseViewHolder, item: Any, payloads: List<Any>) {
      this.getItemBinder(var1.getItemViewType()).convert(var1, var2, var3);
   }

   protected fun findViewType(clazz: Class<*>): Int {
      var var2: Int = this.mTypeMap.get(var1);
      if (var2 != null) {
         return var2;
      } else {
         var var3: StringBuilder = new StringBuilder();
         var3.append("findViewType: ViewType: ");
         var3.append(var1);
         var3.append(" Not Find!");
         throw (new IllegalStateException(var3.toString().toString())) as java.lang.Throwable;
      }
   }

   protected override fun getDefItemViewType(position: Int): Int {
      return this.findViewType(this.getData().get(var1).getClass());
   }

   public open fun getItemBinder(viewType: Int): BaseItemBinder<Any, BaseViewHolder> {
      var var2: BaseItemBinder = this.mBinderArray.get(var1) as BaseItemBinder;
      if (var2 != null) {
         return var2;
      } else {
         var var3: StringBuilder = new StringBuilder();
         var3.append("getItemBinder: viewType '");
         var3.append(var1);
         var3.append("' no such Binder found，please use addItemBinder() first!");
         throw (new IllegalStateException(var3.toString().toString())) as java.lang.Throwable;
      }
   }

   public open fun getItemBinderOrNull(viewType: Int): BaseItemBinder<Any, BaseViewHolder>? {
      var var2: BaseItemBinder = this.mBinderArray.get(var1) as BaseItemBinder;
      if (var2 == null) {
         var2 = null;
      }

      return var2;
   }

   protected override fun onCreateDefViewHolder(parent: ViewGroup, viewType: Int): BaseViewHolder {
      var var3: BaseItemBinder = this.getItemBinder(var2);
      var3.set_context$com_github_CymChad_brvah(this.getContext());
      return var3.onCreateViewHolder(var1, var2);
   }

   public open fun onFailedToRecycleView(holder: BaseViewHolder): Boolean {
      var var3: BaseItemBinder = this.getItemBinderOrNull(var1.getItemViewType());
      var var2: Boolean;
      if (var3 == null) {
         var2 = false;
      } else {
         var2 = var3.onFailedToRecycleView(var1);
      }

      return var2;
   }

   public override fun onViewAttachedToWindow(holder: BaseViewHolder) {
      super.onViewAttachedToWindow(var1);
      var var2: BaseItemBinder = this.getItemBinderOrNull(var1.getItemViewType());
      if (var2 != null) {
         var2.onViewAttachedToWindow(var1);
      }
   }

   public open fun onViewDetachedFromWindow(holder: BaseViewHolder) {
      super.onViewDetachedFromWindow(var1);
      var var2: BaseItemBinder = this.getItemBinderOrNull(var1.getItemViewType());
      if (var2 != null) {
         var2.onViewDetachedFromWindow(var1);
      }
   }

   private inner class ItemCallback : DiffUtil.ItemCallback<Object> {
      BaseBinderAdapter this$0;

      init {
         this.this$0 = var1;
      }

      public override fun areContentsTheSame(oldItem: Any, newItem: Any): Boolean {
         if (var1.getClass() == var2.getClass()) {
            var var3: DiffUtil.ItemCallback = BaseBinderAdapter.access$getClassDiffMap$p(this.this$0).get(var1.getClass()) as DiffUtil.ItemCallback;
            if (var3 != null) {
               return var3.areContentsTheSame(var1, var2);
            }
         }

         return true;
      }

      public override fun areItemsTheSame(oldItem: Any, newItem: Any): Boolean {
         if (var1.getClass() == var2.getClass()) {
            var var3: DiffUtil.ItemCallback = BaseBinderAdapter.access$getClassDiffMap$p(this.this$0).get(var1.getClass()) as DiffUtil.ItemCallback;
            if (var3 != null) {
               return var3.areItemsTheSame(var1, var2);
            }
         }

         return var1 == var2;
      }

      public override fun getChangePayload(oldItem: Any, newItem: Any): Any? {
         var var3: Boolean = var1.getClass() == var2.getClass();
         var var4: DiffUtil.ItemCallback = null;
         if (var3) {
            var4 = BaseBinderAdapter.access$getClassDiffMap$p(this.this$0).get(var1.getClass()) as DiffUtil.ItemCallback;
            if (var4 == null) {
               var4 = null;
            } else {
               var4 = (DiffUtil.ItemCallback)var4.getChangePayload(var1, var2);
            }
         }

         return var4;
      }
   }
}
