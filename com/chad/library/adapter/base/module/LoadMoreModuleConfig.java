package com.chad.library.adapter.base.module

import com.chad.library.adapter.base.loadmore.BaseLoadMoreView
import com.chad.library.adapter.base.loadmore.SimpleLoadMoreView

object LoadMoreModuleConfig private constructor() {
   @JvmStatic
   public LoadMoreModuleConfig INSTANCE = new LoadMoreModuleConfig();

   public final var defLoadMoreView: BaseLoadMoreView = (new SimpleLoadMoreView()) as BaseLoadMoreView

}
