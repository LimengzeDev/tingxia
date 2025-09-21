package com.chad.library.adapter.base.module

import com.chad.library.adapter.base.BaseQuickAdapter

interface UpFetchModule {
   public open fun addUpFetchModule(baseQuickAdapter: BaseQuickAdapter<*, *>): BaseUpFetchModule {
   }

   // $VF: Class flags could not be determined
   internal class DefaultImpls {
      @JvmStatic
      fun addUpFetchModule(var0: UpFetchModule, var1: BaseQuickAdapter<?, ?>): BaseUpFetchModule {
         return new BaseUpFetchModule(var1);
      }
   }
}
