package com.chad.library.adapter.base.module

import com.chad.library.adapter.base.BaseQuickAdapter

interface LoadMoreModule {
   public open fun addLoadMoreModule(baseQuickAdapter: BaseQuickAdapter<*, *>): BaseLoadMoreModule {
   }

   // $VF: Class flags could not be determined
   internal class DefaultImpls {
      @JvmStatic
      fun addLoadMoreModule(var0: LoadMoreModule, var1: BaseQuickAdapter<?, ?>): BaseLoadMoreModule {
         return new BaseLoadMoreModule(var1);
      }
   }
}
