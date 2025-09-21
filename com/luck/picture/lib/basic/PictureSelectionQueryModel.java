package com.luck.picture.lib.basic;

import android.app.Activity;
import android.text.TextUtils;
import com.luck.picture.lib.config.PictureSelectionConfig;
import com.luck.picture.lib.entity.LocalMedia;
import com.luck.picture.lib.entity.LocalMediaFolder;
import com.luck.picture.lib.interfaces.OnQueryAllAlbumListener;
import com.luck.picture.lib.interfaces.OnQueryDataResultListener;
import com.luck.picture.lib.interfaces.OnQueryDataSourceListener;
import com.luck.picture.lib.loader.IBridgeMediaLoader;
import com.luck.picture.lib.loader.LocalMediaLoader;
import com.luck.picture.lib.loader.LocalMediaPageLoader;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class PictureSelectionQueryModel {
   private final PictureSelectionConfig selectionConfig;
   private final PictureSelector selector;

   public PictureSelectionQueryModel(PictureSelector var1, int var2) {
      this.selector = var1;
      PictureSelectionConfig var3 = PictureSelectionConfig.getCleanInstance();
      this.selectionConfig = var3;
      var3.chooseMode = var2;
   }

   public IBridgeMediaLoader buildMediaLoader() {
      Activity var2 = this.selector.getActivity();
      Objects.requireNonNull(var2, "Activity cannot be null");
      Object var1;
      if (this.selectionConfig.isPageStrategy) {
         var1 = new LocalMediaPageLoader();
      } else {
         var1 = new LocalMediaLoader();
      }

      ((IBridgeMediaLoader)var1).initConfig(var2, this.selectionConfig);
      return (IBridgeMediaLoader)var1;
   }

   public PictureSelectionQueryModel isBmp(boolean var1) {
      this.selectionConfig.isBmp = var1;
      return this;
   }

   public PictureSelectionQueryModel isGif(boolean var1) {
      this.selectionConfig.isGif = var1;
      return this;
   }

   public PictureSelectionQueryModel isPageStrategy(boolean var1) {
      this.selectionConfig.isPageStrategy = var1;
      return this;
   }

   public PictureSelectionQueryModel isPageStrategy(boolean var1, int var2) {
      this.selectionConfig.isPageStrategy = var1;
      PictureSelectionConfig var4 = this.selectionConfig;
      int var3 = var2;
      if (var2 < 10) {
         var3 = 60;
      }

      var4.pageSize = var3;
      return this;
   }

   public PictureSelectionQueryModel isPageStrategy(boolean var1, int var2, boolean var3) {
      this.selectionConfig.isPageStrategy = var1;
      PictureSelectionConfig var5 = this.selectionConfig;
      int var4 = var2;
      if (var2 < 10) {
         var4 = 60;
      }

      var5.pageSize = var4;
      this.selectionConfig.isFilterInvalidFile = var3;
      return this;
   }

   public PictureSelectionQueryModel isWebp(boolean var1) {
      this.selectionConfig.isWebp = var1;
      return this;
   }

   public void obtainAlbumData(OnQueryDataSourceListener<LocalMediaFolder> var1) {
      Activity var3 = this.selector.getActivity();
      Objects.requireNonNull(var3, "Activity cannot be null");
      Objects.requireNonNull(var1, "OnQueryDataSourceListener cannot be null");
      Object var2;
      if (this.selectionConfig.isPageStrategy) {
         var2 = new LocalMediaPageLoader();
      } else {
         var2 = new LocalMediaLoader();
      }

      ((IBridgeMediaLoader)var2).initConfig(var3, this.selectionConfig);
      ((IBridgeMediaLoader)var2).loadAllAlbum(new OnQueryAllAlbumListener<LocalMediaFolder>(this, var1) {
         final PictureSelectionQueryModel this$0;
         final OnQueryDataSourceListener val$call;

         {
            this.this$0 = var1;
            this.val$call = var2;
         }

         @Override
         public void onComplete(List<LocalMediaFolder> var1) {
            this.val$call.onComplete(var1);
         }
      });
   }

   public void obtainMediaData(OnQueryDataSourceListener<LocalMedia> var1) {
      Activity var3 = this.selector.getActivity();
      Objects.requireNonNull(var3, "Activity cannot be null");
      Objects.requireNonNull(var1, "OnQueryDataSourceListener cannot be null");
      Object var2;
      if (this.selectionConfig.isPageStrategy) {
         var2 = new LocalMediaPageLoader();
      } else {
         var2 = new LocalMediaLoader();
      }

      ((IBridgeMediaLoader)var2).initConfig(var3, this.selectionConfig);
      ((IBridgeMediaLoader)var2).loadAllAlbum(
         new OnQueryAllAlbumListener<LocalMediaFolder>(this, (IBridgeMediaLoader)var2, var1) {
            final PictureSelectionQueryModel this$0;
            final OnQueryDataSourceListener val$call;
            final IBridgeMediaLoader val$loader;

            {
               this.this$0 = var1;
               this.val$loader = var2;
               this.val$call = var3;
            }

            @Override
            public void onComplete(List<LocalMediaFolder> var1) {
               if (var1 != null && var1.size() > 0) {
                  LocalMediaFolder var2 = (LocalMediaFolder)var1.get(0);
                  if (this.this$0.selectionConfig.isPageStrategy) {
                     this.val$loader
                        .loadPageMediaData(var2.getBucketId(), 1, this.this$0.selectionConfig.pageSize, new OnQueryDataResultListener<LocalMedia>(this) {
                           final <unrepresentable> this$1;

                           {
                              this.this$1 = var1;
                           }

                           @Override
                           public void onComplete(ArrayList<LocalMedia> var1, boolean var2) {
                              this.this$1.val$call.onComplete(var1);
                           }
                        });
                  } else {
                     ArrayList var3 = var2.getData();
                     this.val$call.onComplete(var3);
                  }
               }
            }
         }
      );
   }

   public PictureSelectionQueryModel setFilterMaxFileSize(long var1) {
      if (var1 >= 1048576L) {
         this.selectionConfig.filterMaxFileSize = var1;
      } else {
         this.selectionConfig.filterMaxFileSize = var1 * 1024L;
      }

      return this;
   }

   public PictureSelectionQueryModel setFilterMinFileSize(long var1) {
      if (var1 >= 1048576L) {
         this.selectionConfig.filterMinFileSize = var1;
      } else {
         this.selectionConfig.filterMinFileSize = var1 * 1024L;
      }

      return this;
   }

   public PictureSelectionQueryModel setFilterVideoMaxSecond(int var1) {
      this.selectionConfig.filterVideoMaxSecond = var1 * 1000;
      return this;
   }

   public PictureSelectionQueryModel setFilterVideoMinSecond(int var1) {
      this.selectionConfig.filterVideoMinSecond = var1 * 1000;
      return this;
   }

   public PictureSelectionQueryModel setQuerySortOrder(String var1) {
      if (!TextUtils.isEmpty(var1)) {
         this.selectionConfig.sortOrder = var1;
      }

      return this;
   }
}
