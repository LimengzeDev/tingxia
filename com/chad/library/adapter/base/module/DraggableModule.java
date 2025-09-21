package com.chad.library.adapter.base.module

import com.chad.library.adapter.base.BaseQuickAdapter

interface DraggableModule {
   public open fun addDraggableModule(baseQuickAdapter: BaseQuickAdapter<*, *>): BaseDraggableModule {
   }

   // $VF: Class flags could not be determined
   internal class DefaultImpls {
      @JvmStatic
      fun addDraggableModule(var0: DraggableModule, var1: BaseQuickAdapter<?, ?>): BaseDraggableModule {
         return new BaseDraggableModule(var1);
      }
   }
}
