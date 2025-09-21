package com.luck.picture.lib.engine;

import android.content.Context;
import com.luck.picture.lib.entity.LocalMedia;
import com.luck.picture.lib.entity.LocalMediaFolder;
import com.luck.picture.lib.interfaces.OnQueryAlbumListener;
import com.luck.picture.lib.interfaces.OnQueryAllAlbumListener;
import com.luck.picture.lib.interfaces.OnQueryDataResultListener;

@Deprecated
public interface ExtendLoaderEngine {
   void loadAllAlbumData(Context var1, OnQueryAllAlbumListener<LocalMediaFolder> var2);

   void loadFirstPageMediaData(Context var1, long var2, int var4, int var5, OnQueryDataResultListener<LocalMedia> var6);

   void loadMoreMediaData(Context var1, long var2, int var4, int var5, int var6, OnQueryDataResultListener<LocalMedia> var7);

   void loadOnlyInAppDirAllMediaData(Context var1, OnQueryAlbumListener<LocalMediaFolder> var2);
}
