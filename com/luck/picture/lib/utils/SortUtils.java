package com.luck.picture.lib.utils;

import com.luck.picture.lib.entity.LocalMedia;
import com.luck.picture.lib.entity.LocalMediaFolder;
import java.util.Collections;
import java.util.List;

public class SortUtils {
   public static void sortFolder(List<LocalMediaFolder> var0) {
      Collections.sort(var0, SortUtils$$ExternalSyntheticLambda1.INSTANCE);
   }

   public static void sortLocalMediaAddedTime(List<LocalMedia> var0) {
      Collections.sort(var0, SortUtils$$ExternalSyntheticLambda0.INSTANCE);
   }
}
