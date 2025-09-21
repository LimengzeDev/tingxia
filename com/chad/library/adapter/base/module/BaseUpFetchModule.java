package com.chad.library.adapter.base.module

import com.chad.library.adapter.base.BaseQuickAdapter
import com.chad.library.adapter.base.listener.OnUpFetchListener
import com.chad.library.adapter.base.listener.UpFetchListenerImp

open class BaseUpFetchModule(baseQuickAdapter: BaseQuickAdapter<*, *>) : UpFetchListenerImp {
   private final val baseQuickAdapter: BaseQuickAdapter<*, *>
   public final var isUpFetchEnable: Boolean
      internal set
   public final var isUpFetching: Boolean
      internal set
   private final var mUpFetchListener: OnUpFetchListener?
   public final var startUpFetchPosition: Int
      internal set

   init {
      this.baseQuickAdapter = var1;
      this.startUpFetchPosition = 1;
   }

   internal fun autoUpFetch(position: Int) {
      if (this.isUpFetchEnable && !this.isUpFetching && var1 <= this.startUpFetchPosition && this.mUpFetchListener != null) {
         this.mUpFetchListener.onUpFetch();
      }
   }

   public override fun setOnUpFetchListener(listener: OnUpFetchListener?) {
      this.mUpFetchListener = var1;
   }
}
