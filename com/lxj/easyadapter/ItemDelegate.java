package com.lxj.easyadapter

interface ItemDelegate<T> {
   public abstract fun bind(holder: ViewHolder, t: Any, position: Int) {
   }

   public abstract fun getLayoutId(): Int {
   }

   public abstract fun isThisType(item: Any, position: Int): Boolean {
   }
}
