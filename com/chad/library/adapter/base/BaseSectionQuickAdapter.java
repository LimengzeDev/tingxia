package com.chad.library.adapter.base

import com.chad.library.adapter.base.entity.SectionEntity
import com.chad.library.adapter.base.viewholder.BaseViewHolder

abstract class BaseSectionQuickAdapter<T extends SectionEntity, VH extends BaseViewHolder> : BaseMultiItemQuickAdapter<T, VH> {
   private final val sectionHeadResId: Int

   open fun BaseSectionQuickAdapter(var1: Int) {
      this(var1, null, 2, null);
   }

   open fun BaseSectionQuickAdapter(var1: Int, var2: Int, var3: MutableList<T>) {
      this(var1, var3);
      this.setNormalLayout(var2);
   }

   open fun BaseSectionQuickAdapter(var1: Int, var2: MutableList<T>) {
      super(var2);
      this.sectionHeadResId = var1;
      this.addItemType(-99, var1);
   }

   protected abstract fun convertHeader(helper: Any, item: Any) {
   }

   protected open fun convertHeader(helper: Any, item: Any, payloads: MutableList<Any>) {
   }

   protected override fun isFixedViewType(type: Int): Boolean {
      var var2: Boolean;
      if (!super.isFixedViewType(var1) && var1 != -99) {
         var2 = false;
      } else {
         var2 = true;
      }

      return var2;
   }

   public override fun onBindViewHolder(holder: Any, position: Int) {
      if (var1.getItemViewType() == -99) {
         this.convertHeader((VH)var1, this.getItem(var2 - this.getHeaderLayoutCount()));
      } else {
         super.onBindViewHolder((VH)var1, var2);
      }
   }

   public override fun onBindViewHolder(holder: Any, position: Int, payloads: MutableList<Any>) {
      if (var3.isEmpty()) {
         this.onBindViewHolder((VH)var1, var2);
      } else {
         if (var1.getItemViewType() == -99) {
            this.convertHeader((VH)var1, this.getItem(var2 - this.getHeaderLayoutCount()), var3);
         } else {
            super.onBindViewHolder((VH)var1, var2, var3);
         }
      }
   }

   protected fun setNormalLayout(layoutResId: Int) {
      this.addItemType(-100, var1);
   }
}
