package com.listendown.music.dialog;

import android.content.Context;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.listendown.music.entity.music.Music;
import com.listendown.music.ui.adapter.PlayQueueAdapter;
import com.lxj.xpopup.core.BottomPopupView;
import com.nmmedit.protect.NativeUtil;
import java.util.ArrayList;
import java.util.List;

public class PlayQueueDialog extends BottomPopupView {
   private static final String TAG = "PlayQueueDialog";
   private PlayQueueAdapter mAdapter;
   private ImageButton mIvPlayMode;
   private final List<Music> mMusicList;
   PlayQueueDialog.PositionChangeLister mPositionChangeLister;
   private RecyclerView mRecyclerView;
   private TextView mTvPlayMode;

   static {
      NativeUtil.classes2Init0(221);
   }

   public PlayQueueDialog(Context var1) {
      super(var1);
      this.mMusicList = new ArrayList<>();
   }

   public PlayQueueDialog(Context var1, List<Music> var2) {
      super(var1);
      this.mMusicList = var2;
   }

   private native void removeMusic(int var1);

   @Override
   protected native int getImplLayoutId();

   public native void listNotifyDataSetChanged();

   @Override
   protected native void onCreate();

   @Override
   public native void onDestroy();

   @Override
   protected native void onShow();

   public native void playMode();

   public native void scrollToPosition(int var1);

   public native void setPositionChangeLister(PlayQueueDialog.PositionChangeLister var1);

   public native void showDialog();

   public interface PositionChangeLister {
      void onAllPositionChange(ArrayList<Music> var1);

      void onPositionChange(ArrayList<?> var1, int var2, int var3);

      void onRemove(int var1);
   }
}
