package com.scwang.smart.refresh.layout.simple;

import com.scwang.smart.refresh.layout.api.RefreshFooter;
import com.scwang.smart.refresh.layout.api.RefreshHeader;
import com.scwang.smart.refresh.layout.api.RefreshLayout;
import com.scwang.smart.refresh.layout.constant.RefreshState;
import com.scwang.smart.refresh.layout.listener.OnMultiListener;

public class SimpleMultiListener implements OnMultiListener {
   @Override
   public void onFooterFinish(RefreshFooter var1, boolean var2) {
   }

   @Override
   public void onFooterMoving(RefreshFooter var1, boolean var2, float var3, int var4, int var5, int var6) {
   }

   @Override
   public void onFooterReleased(RefreshFooter var1, int var2, int var3) {
   }

   @Override
   public void onFooterStartAnimator(RefreshFooter var1, int var2, int var3) {
   }

   @Override
   public void onHeaderFinish(RefreshHeader var1, boolean var2) {
   }

   @Override
   public void onHeaderMoving(RefreshHeader var1, boolean var2, float var3, int var4, int var5, int var6) {
   }

   @Override
   public void onHeaderReleased(RefreshHeader var1, int var2, int var3) {
   }

   @Override
   public void onHeaderStartAnimator(RefreshHeader var1, int var2, int var3) {
   }

   public void onLoadMore(RefreshLayout var1) {
   }

   public void onRefresh(RefreshLayout var1) {
   }

   @Override
   public void onStateChanged(RefreshLayout var1, RefreshState var2, RefreshState var3) {
   }
}
