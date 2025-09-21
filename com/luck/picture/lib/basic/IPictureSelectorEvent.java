package com.luck.picture.lib.basic;

public interface IPictureSelectorEvent {
   void loadAllAlbumData();

   void loadFirstPageMediaData(long var1);

   void loadMoreMediaData();

   void loadOnlyInAppDirectoryAllMediaData();
}
