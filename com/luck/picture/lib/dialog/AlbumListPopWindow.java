package com.luck.picture.lib.dialog;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.View.OnClickListener;
import android.view.ViewGroup.LayoutParams;
import android.widget.PopupWindow;
import androidx.recyclerview.widget.RecyclerView;
import com.luck.picture.lib.R;
import com.luck.picture.lib.adapter.PictureAlbumAdapter;
import com.luck.picture.lib.decoration.WrapContentLinearLayoutManager;
import com.luck.picture.lib.entity.LocalMedia;
import com.luck.picture.lib.entity.LocalMediaFolder;
import com.luck.picture.lib.interfaces.OnAlbumItemClickListener;
import com.luck.picture.lib.manager.SelectedManager;
import com.luck.picture.lib.utils.DensityUtil;
import com.luck.picture.lib.utils.SdkVersionUtils;
import java.util.List;

public class AlbumListPopWindow extends PopupWindow {
   private static final int ALBUM_MAX_COUNT = 8;
   private boolean isDismiss = false;
   private PictureAlbumAdapter mAdapter;
   private final Context mContext;
   private RecyclerView mRecyclerView;
   private View windMask;
   private int windowMaxHeight;
   private AlbumListPopWindow.OnPopupWindowStatusListener windowStatusListener;

   public AlbumListPopWindow(Context var1) {
      this.mContext = var1;
      this.setContentView(LayoutInflater.from(var1).inflate(R.layout.ps_window_folder, null));
      this.setWidth(-1);
      this.setHeight(-2);
      this.setAnimationStyle(R.style.PictureThemeWindowStyle);
      this.setFocusable(true);
      this.setOutsideTouchable(true);
      this.update();
      this.initViews();
   }

   public static AlbumListPopWindow buildPopWindow(Context var0) {
      return new AlbumListPopWindow(var0);
   }

   private void initViews() {
      this.windowMaxHeight = (int)((double)DensityUtil.getScreenHeight(this.mContext) * 0.6);
      this.mRecyclerView = (RecyclerView)this.getContentView().findViewById(R.id.folder_list);
      this.windMask = this.getContentView().findViewById(R.id.rootViewBg);
      this.mRecyclerView.setLayoutManager(new WrapContentLinearLayoutManager(this.mContext));
      PictureAlbumAdapter var1 = new PictureAlbumAdapter();
      this.mAdapter = var1;
      this.mRecyclerView.setAdapter(var1);
      this.windMask.setOnClickListener(new OnClickListener(this) {
         final AlbumListPopWindow this$0;

         {
            this.this$0 = var1;
         }

         public void onClick(View var1) {
            this.this$0.dismiss();
         }
      });
      this.getContentView().findViewById(R.id.rootView).setOnClickListener(new OnClickListener(this) {
         final AlbumListPopWindow this$0;

         {
            this.this$0 = var1;
         }

         public void onClick(View var1) {
            if (SdkVersionUtils.isMinM()) {
               this.this$0.dismiss();
            }
         }
      });
   }

   public void bindAlbumData(List<LocalMediaFolder> var1) {
      this.mAdapter.bindAlbumData(var1);
      this.mAdapter.notifyDataSetChanged();
      LayoutParams var3 = this.mRecyclerView.getLayoutParams();
      int var2;
      if (var1.size() > 8) {
         var2 = this.windowMaxHeight;
      } else {
         var2 = -2;
      }

      var3.height = var2;
   }

   public void changeSelectedAlbumStyle() {
      List var4 = this.mAdapter.getAlbumList();

      for (int var1 = 0; var1 < var4.size(); var1++) {
         LocalMediaFolder var3 = (LocalMediaFolder)var4.get(var1);
         var3.setSelectTag(false);
         this.mAdapter.notifyItemChanged(var1);

         for (int var2 = 0; var2 < SelectedManager.getSelectCount(); var2++) {
            LocalMedia var5 = SelectedManager.getSelectedResult().get(var2);
            if (TextUtils.equals(var3.getFolderName(), var5.getParentFolderName()) || var3.getBucketId() == -1L) {
               var3.setSelectTag(true);
               this.mAdapter.notifyItemChanged(var1);
               break;
            }
         }
      }
   }

   public void dismiss() {
      if (!this.isDismiss) {
         this.windMask.setAlpha(0.0F);
         AlbumListPopWindow.OnPopupWindowStatusListener var1 = this.windowStatusListener;
         if (var1 != null) {
            var1.onDismissPopupWindow();
         }

         this.isDismiss = true;
         this.windMask.post(new Runnable(this) {
            final AlbumListPopWindow this$0;

            {
               this.this$0 = var1;
            }

            @Override
            public void run() {
               this.this$0.dismiss();
               this.this$0.isDismiss = false;
            }
         });
      }
   }

   public List<LocalMediaFolder> getAlbumList() {
      return this.mAdapter.getAlbumList();
   }

   public int getFirstAlbumImageCount() {
      int var2 = this.getFolderCount();
      int var1 = 0;
      if (var2 > 0) {
         var1 = this.getFolder(0).getFolderTotalNum();
      }

      return var1;
   }

   public LocalMediaFolder getFolder(int var1) {
      LocalMediaFolder var2;
      if (this.mAdapter.getAlbumList().size() > 0 && var1 < this.mAdapter.getAlbumList().size()) {
         var2 = this.mAdapter.getAlbumList().get(var1);
      } else {
         var2 = null;
      }

      return var2;
   }

   public int getFolderCount() {
      return this.mAdapter.getAlbumList().size();
   }

   public void setOnIBridgeAlbumWidget(OnAlbumItemClickListener var1) {
      this.mAdapter.setOnIBridgeAlbumWidget(var1);
   }

   public void setOnPopupWindowStatusListener(AlbumListPopWindow.OnPopupWindowStatusListener var1) {
      this.windowStatusListener = var1;
   }

   public void showAsDropDown(View var1) {
      if (this.getAlbumList() != null && this.getAlbumList().size() != 0) {
         if (SdkVersionUtils.isN()) {
            int[] var2 = new int[2];
            var1.getLocationInWindow(var2);
            this.showAtLocation(var1, 0, 0, var2[1] + var1.getHeight());
         } else {
            super.showAsDropDown(var1);
         }

         this.isDismiss = false;
         AlbumListPopWindow.OnPopupWindowStatusListener var3 = this.windowStatusListener;
         if (var3 != null) {
            var3.onShowPopupWindow();
         }

         this.windMask.animate().alpha(1.0F).setDuration(250L).setStartDelay(250L).start();
         this.changeSelectedAlbumStyle();
      }
   }

   public interface OnPopupWindowStatusListener {
      void onDismissPopupWindow();

      void onShowPopupWindow();
   }
}
