package com.listendown.music.ui.activity;

import android.content.Context;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemChildClickListener;
import com.chad.library.adapter.base.listener.OnItemClickListener;
import com.listendown.music.entity.music.Music;
import com.listendown.music.ui.adapter.SearchHintListAdapter;
import com.listendown.music.ui.adapter.SearchListAdapter;
import com.listendown.music.ui.base.MusicBaseActivity;
import com.nmmedit.protect.NativeUtil;
import com.scwang.smart.refresh.layout.api.RefreshLayout;
import com.scwang.smart.refresh.layout.listener.OnLoadMoreListener;
import com.scwang.smart.refresh.layout.listener.OnRefreshListener;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class SearchActivity
   extends MusicBaseActivity
   implements OnItemChildClickListener,
   OnItemClickListener,
   OnLoadMoreListener,
   OnRefreshListener,
   OnClickListener {
   static final boolean $assertionsDisabled = false;
   private final Map<Integer, ImageView> EmptyViewMap;
   private final List<View> LayoutList;
   private final Map<Integer, SearchListAdapter> adapterMap;
   int easePage;
   int erMengPage;
   private boolean etIsFocus;
   private EditText et_search;
   private boolean isOneRoll;
   Map<String, Integer> isSearchMap;
   private String keyword;
   int kuGouPage;
   int kuWoPage;
   private Context mContext;
   private SearchHintListAdapter mLsAdapter;
   private String[] mTitles = null;
   int maoErPage;
   int miGuPage;
   private final List<Integer> musicTypes = new ArrayList<>();
   int netPage;
   int qingMoPage;
   int qqPage = 1;
   private final Map<Integer, RefreshLayout> refreshLayoutMap;
   private SearchHintListAdapter searchHintListAdapter;
   private LinearLayout search_hint;
   private LinearLayout search_ls;
   private RelativeLayout tab_and_list_view;
   int viewPageIndex;

   static {
      NativeUtil.classes2Init0(88);
   }

   public SearchActivity() {
      this.netPage = 0;
      this.kuWoPage = 1;
      this.miGuPage = 1;
      this.kuGouPage = 0;
      this.erMengPage = 1;
      this.maoErPage = 1;
      this.easePage = 1;
      this.qingMoPage = 1;
      this.viewPageIndex = 0;
      this.isSearchMap = new HashMap<>();
      this.refreshLayoutMap = new HashMap<>();
      this.adapterMap = new HashMap<>();
      this.EmptyViewMap = new HashMap<>();
      this.LayoutList = new ArrayList<>();
      this.keyword = "";
      this.etIsFocus = false;
   }

   private native void addSearchHistory(String var1);

   private native void initListView(RelativeLayout var1, int var2);

   private native void initSearch();

   private native void initSearchHint();

   private native void initSearchHistory();

   private native void initSearchMode();

   private native void initTabAndViewPage();

   private native void initView();

   private native void intentSearch();

   private native void like(Music var1);

   private native void loadMore();

   private native void pagingSearch(int var1);

   private native void playAll();

   private native void playMv(Music var1);

   private native void refresh();

   private native void search(String var1);

   private native void searchEase(String var1);

   private native void searchErMeng(String var1);

   private native void searchHint(String var1);

   private native void searchKuGou(String var1);

   private native void searchKuwo(String var1);

   private native void searchMaoEr(String var1);

   private native void searchMiGu(String var1);

   private native void searchNetEase(String var1);

   private native void searchQQ(String var1);

   private native void searchQingMo(String var1);

   private native void setAdapter(RecyclerView var1, RefreshLayout var2, RelativeLayout var3, int var4);

   private native void setLoadSate(RefreshLayout var1, boolean var2, int var3);

   public native void onClick(View var1);

   @Override
   protected native void onCreate(Bundle var1);

   public native void onItemChildClick(BaseQuickAdapter<?, ?> var1, View var2, int var3);

   public native void onItemClick(BaseQuickAdapter<?, ?> var1, View var2, int var3);

   public native boolean onKeyDown(int var1, KeyEvent var2);

   @Override
   public native void onLoadMore(RefreshLayout var1);

   public native boolean onMenuItemClick(MenuItem var1);

   @Override
   public native void onRefresh(RefreshLayout var1);
}
