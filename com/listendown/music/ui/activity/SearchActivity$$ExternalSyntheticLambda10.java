package com.listendown.music.ui.activity;

import com.listendown.music.api.callback.MusicArrayListCallback;
import com.listendown.music.ui.adapter.SearchListAdapter;
import com.nmmedit.protect.NativeUtil;
import com.scwang.smart.refresh.layout.api.RefreshLayout;
import java.util.ArrayList;

// $VF: synthetic class
public final class SearchActivity$$ExternalSyntheticLambda10 implements MusicArrayListCallback {
   public final SearchActivity f$0;
   public final SearchListAdapter f$1;
   public final RefreshLayout f$2;

   static {
      NativeUtil.classes2Init0(1002);
   }

   @Override
   public final native void onMusicList(ArrayList var1);
}
