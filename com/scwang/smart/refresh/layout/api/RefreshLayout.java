package com.scwang.smart.refresh.layout.api;

import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import com.scwang.smart.refresh.layout.constant.RefreshState;
import com.scwang.smart.refresh.layout.listener.OnLoadMoreListener;
import com.scwang.smart.refresh.layout.listener.OnMultiListener;
import com.scwang.smart.refresh.layout.listener.OnRefreshListener;
import com.scwang.smart.refresh.layout.listener.OnRefreshLoadMoreListener;
import com.scwang.smart.refresh.layout.listener.ScrollBoundaryDecider;

public interface RefreshLayout {
   boolean autoLoadMore();

   boolean autoLoadMore(int var1);

   boolean autoLoadMore(int var1, int var2, float var3, boolean var4);

   boolean autoLoadMoreAnimationOnly();

   boolean autoRefresh();

   boolean autoRefresh(int var1);

   boolean autoRefresh(int var1, int var2, float var3, boolean var4);

   boolean autoRefreshAnimationOnly();

   RefreshLayout closeHeaderOrFooter();

   RefreshLayout finishLoadMore();

   RefreshLayout finishLoadMore(int var1);

   RefreshLayout finishLoadMore(int var1, boolean var2, boolean var3);

   RefreshLayout finishLoadMore(boolean var1);

   RefreshLayout finishLoadMoreWithNoMoreData();

   RefreshLayout finishRefresh();

   RefreshLayout finishRefresh(int var1);

   RefreshLayout finishRefresh(int var1, boolean var2, Boolean var3);

   RefreshLayout finishRefresh(boolean var1);

   RefreshLayout finishRefreshWithNoMoreData();

   ViewGroup getLayout();

   RefreshFooter getRefreshFooter();

   RefreshHeader getRefreshHeader();

   RefreshState getState();

   boolean isLoading();

   boolean isRefreshing();

   RefreshLayout resetNoMoreData();

   RefreshLayout setDisableContentWhenLoading(boolean var1);

   RefreshLayout setDisableContentWhenRefresh(boolean var1);

   RefreshLayout setDragRate(float var1);

   RefreshLayout setEnableAutoLoadMore(boolean var1);

   RefreshLayout setEnableClipFooterWhenFixedBehind(boolean var1);

   RefreshLayout setEnableClipHeaderWhenFixedBehind(boolean var1);

   RefreshLayout setEnableFooterFollowWhenNoMoreData(boolean var1);

   RefreshLayout setEnableFooterTranslationContent(boolean var1);

   RefreshLayout setEnableHeaderTranslationContent(boolean var1);

   RefreshLayout setEnableLoadMore(boolean var1);

   RefreshLayout setEnableLoadMoreWhenContentNotFull(boolean var1);

   RefreshLayout setEnableNestedScroll(boolean var1);

   RefreshLayout setEnableOverScrollBounce(boolean var1);

   RefreshLayout setEnableOverScrollDrag(boolean var1);

   RefreshLayout setEnablePureScrollMode(boolean var1);

   RefreshLayout setEnableRefresh(boolean var1);

   RefreshLayout setEnableScrollContentWhenLoaded(boolean var1);

   RefreshLayout setEnableScrollContentWhenRefreshed(boolean var1);

   RefreshLayout setFixedFooterViewId(int var1);

   RefreshLayout setFixedHeaderViewId(int var1);

   RefreshLayout setFooterHeight(float var1);

   RefreshLayout setFooterHeightPx(int var1);

   RefreshLayout setFooterInsetStart(float var1);

   RefreshLayout setFooterInsetStartPx(int var1);

   RefreshLayout setFooterMaxDragRate(float var1);

   RefreshLayout setFooterTranslationViewId(int var1);

   RefreshLayout setFooterTriggerRate(float var1);

   RefreshLayout setHeaderHeight(float var1);

   RefreshLayout setHeaderHeightPx(int var1);

   RefreshLayout setHeaderInsetStart(float var1);

   RefreshLayout setHeaderInsetStartPx(int var1);

   RefreshLayout setHeaderMaxDragRate(float var1);

   RefreshLayout setHeaderTranslationViewId(int var1);

   RefreshLayout setHeaderTriggerRate(float var1);

   RefreshLayout setNoMoreData(boolean var1);

   RefreshLayout setOnLoadMoreListener(OnLoadMoreListener var1);

   RefreshLayout setOnMultiListener(OnMultiListener var1);

   RefreshLayout setOnRefreshListener(OnRefreshListener var1);

   RefreshLayout setOnRefreshLoadMoreListener(OnRefreshLoadMoreListener var1);

   RefreshLayout setPrimaryColors(int... var1);

   RefreshLayout setPrimaryColorsId(int... var1);

   RefreshLayout setReboundDuration(int var1);

   RefreshLayout setReboundInterpolator(Interpolator var1);

   RefreshLayout setRefreshContent(View var1);

   RefreshLayout setRefreshContent(View var1, int var2, int var3);

   RefreshLayout setRefreshFooter(RefreshFooter var1);

   RefreshLayout setRefreshFooter(RefreshFooter var1, int var2, int var3);

   RefreshLayout setRefreshHeader(RefreshHeader var1);

   RefreshLayout setRefreshHeader(RefreshHeader var1, int var2, int var3);

   RefreshLayout setScrollBoundaryDecider(ScrollBoundaryDecider var1);
}
