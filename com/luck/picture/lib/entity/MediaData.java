package com.luck.picture.lib.entity;

import java.util.ArrayList;

public class MediaData {
   public ArrayList<LocalMedia> data;
   public boolean isHasNextMore;

   public MediaData() {
   }

   public MediaData(boolean var1, ArrayList<LocalMedia> var2) {
      this.isHasNextMore = var1;
      this.data = var2;
   }
}
