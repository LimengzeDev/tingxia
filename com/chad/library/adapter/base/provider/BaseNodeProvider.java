package com.chad.library.adapter.base.provider

import com.chad.library.adapter.base.BaseNodeAdapter
import com.chad.library.adapter.base.BaseProviderMultiAdapter
import com.chad.library.adapter.base.entity.node.BaseNode

abstract class BaseNodeProvider : BaseItemProvider<BaseNode> {
   public open fun getAdapter(): BaseNodeAdapter? {
      var var1: BaseProviderMultiAdapter = super.getAdapter();
      var var2: BaseNodeAdapter;
      if (var1 is BaseNodeAdapter) {
         var2 = var1 as BaseNodeAdapter;
      } else {
         var2 = null;
      }

      return var2;
   }
}
