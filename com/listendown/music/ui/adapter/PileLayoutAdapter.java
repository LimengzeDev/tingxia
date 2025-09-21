package com.listendown.music.ui.adapter;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import com.nmmedit.protect.NativeUtil;
import com.stone.pile.libs.PileLayout$Adapter;
import java.util.List;

public class PileLayoutAdapter extends PileLayout$Adapter {
   private final Context context;
   private final List<PileLayoutAdapter.ItemData> itemDatas;

   static {
      NativeUtil.classes2Init0(771);
   }

   public PileLayoutAdapter(Context var1, List<PileLayoutAdapter.ItemData> var2) {
      this.context = var1;
      this.itemDatas = var2;
   }

   @Override
   public native void bindView(View var1, int var2);

   @Override
   public native int getItemCount();

   @Override
   public native int getLayoutId();

   public static class ItemData {
      public String id = "";
      public String img;
      public int listennum;
      public String title = "";

      public ItemData() {
         this.img = "";
         this.listennum = 0;
      }
   }

   static class ViewHolder {
      public ImageView imageView;
   }
}
