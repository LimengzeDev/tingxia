package com.luck.picture.lib.loader;

import android.content.Context;
import android.net.Uri;
import android.provider.MediaStore.Files;
import android.text.TextUtils;
import com.luck.picture.lib.config.PictureMimeType;
import com.luck.picture.lib.config.PictureSelectionConfig;
import com.luck.picture.lib.config.SelectMimeType;
import com.luck.picture.lib.entity.LocalMedia;
import com.luck.picture.lib.entity.LocalMediaFolder;
import com.luck.picture.lib.interfaces.OnQueryAlbumListener;
import com.luck.picture.lib.interfaces.OnQueryAllAlbumListener;
import com.luck.picture.lib.interfaces.OnQueryDataResultListener;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;

public abstract class IBridgeMediaLoader {
   protected static final String[] ALL_PROJECTION = new String[]{"_id", "_data", "bucket_id", "bucket_display_name", "mime_type", "COUNT(*) AS count"};
   protected static final String COLUMN_BUCKET_DISPLAY_NAME = "bucket_display_name";
   protected static final String COLUMN_BUCKET_ID = "bucket_id";
   protected static final String COLUMN_COUNT = "count";
   protected static final String COLUMN_DURATION = "duration";
   protected static final String COLUMN_ORIENTATION = "orientation";
   protected static final String GROUP_BY_BUCKET_Id = " GROUP BY (bucket_id";
   protected static final int MAX_SORT_SIZE = 60;
   protected static final String NOT_GIF = " AND (mime_type!='image/gif')";
   protected static final String ORDER_BY = "date_modified DESC";
   protected static final String[] PROJECTION = new String[]{
      "_id", "_data", "mime_type", "width", "height", "duration", "_size", "bucket_display_name", "_display_name", "bucket_id", "date_added", "orientation"
   };
   protected static final Uri QUERY_URI = Files.getContentUri("external");
   protected static final String TAG = "IBridgeMediaLoader";
   private PictureSelectionConfig mConfig;
   private Context mContext;

   public abstract String getAlbumFirstCover(long var1);

   protected PictureSelectionConfig getConfig() {
      return this.mConfig;
   }

   protected Context getContext() {
      return this.mContext;
   }

   protected String getDurationCondition() {
      long var1;
      if (this.getConfig().filterVideoMaxSecond == 0) {
         var1 = Long.MAX_VALUE;
      } else {
         var1 = (long)this.getConfig().filterVideoMaxSecond;
      }

      return String.format(Locale.CHINA, "%d <%s duration and duration <= %d", Math.max(0L, (long)this.getConfig().filterVideoMinSecond), "=", var1);
   }

   protected String getFileSizeCondition() {
      long var1;
      if (this.getConfig().filterMaxFileSize == 0L) {
         var1 = Long.MAX_VALUE;
      } else {
         var1 = this.getConfig().filterMaxFileSize;
      }

      return String.format(Locale.CHINA, "%d <%s _size and _size <= %d", Math.max(0L, this.getConfig().filterMinFileSize), "=", var1);
   }

   protected String getQueryMimeCondition() {
      HashSet var3 = new HashSet<>(this.getConfig().queryOnlyList);
      Iterator var5 = var3.iterator();
      StringBuilder var4 = new StringBuilder();
      int var1 = -1;

      while (var5.hasNext()) {
         String var6 = (String)var5.next();
         if (!TextUtils.isEmpty(var6)
            && (
               this.getConfig().chooseMode == SelectMimeType.ofVideo()
                  ? !var6.startsWith("image") && !var6.startsWith("audio")
                  : (
                     this.getConfig().chooseMode == SelectMimeType.ofImage()
                        ? !var6.startsWith("audio") && !var6.startsWith("video")
                        : this.getConfig().chooseMode != SelectMimeType.ofAudio() || !var6.startsWith("video") && !var6.startsWith("image")
                  )
            )) {
            String var2;
            if (++var1 == 0) {
               var2 = " AND ";
            } else {
               var2 = " OR ";
            }

            var4.append(var2);
            var4.append("mime_type");
            var4.append("='");
            var4.append(var6);
            var4.append("'");
         }
      }

      if (this.getConfig().chooseMode != SelectMimeType.ofVideo() && !this.getConfig().isGif && !var3.contains(PictureMimeType.ofGIF())) {
         var4.append(" AND (mime_type!='image/gif')");
      }

      return var4.toString();
   }

   protected abstract String getSelection();

   protected abstract String[] getSelectionArgs();

   protected abstract String getSortOrder();

   public void initConfig(Context var1, PictureSelectionConfig var2) {
      this.mContext = var1;
      this.mConfig = var2;
   }

   public abstract void loadAllAlbum(OnQueryAllAlbumListener<LocalMediaFolder> var1);

   public abstract void loadOnlyInAppDirAllMedia(OnQueryAlbumListener<LocalMediaFolder> var1);

   public abstract void loadPageMediaData(long var1, int var3, int var4, OnQueryDataResultListener<LocalMedia> var5);
}
