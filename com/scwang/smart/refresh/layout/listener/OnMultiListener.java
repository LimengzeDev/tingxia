package com.scwang.smart.refresh.layout.listener;

import com.scwang.smart.refresh.layout.api.RefreshFooter;
import com.scwang.smart.refresh.layout.api.RefreshHeader;

public interface OnMultiListener extends OnRefreshLoadMoreListener, OnStateChangedListener {
   void onFooterFinish(RefreshFooter var1, boolean var2);

   void onFooterMoving(RefreshFooter var1, boolean var2, float var3, int var4, int var5, int var6);

   void onFooterReleased(RefreshFooter var1, int var2, int var3);

   void onFooterStartAnimator(RefreshFooter var1, int var2, int var3);

   void onHeaderFinish(RefreshHeader var1, boolean var2);

   void onHeaderMoving(RefreshHeader var1, boolean var2, float var3, int var4, int var5, int var6);

   void onHeaderReleased(RefreshHeader var1, int var2, int var3);

   void onHeaderStartAnimator(RefreshHeader var1, int var2, int var3);
}
