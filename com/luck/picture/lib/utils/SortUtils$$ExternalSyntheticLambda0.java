package com.luck.picture.lib.utils;

import com.luck.picture.lib.entity.LocalMedia;
import java.util.Comparator;

// $VF: synthetic class
public final class SortUtils$$ExternalSyntheticLambda0 implements Comparator {
   public static final SortUtils$$ExternalSyntheticLambda0 INSTANCE = new SortUtils$$ExternalSyntheticLambda0();

   @Override
   public final int compare(Object var1, Object var2) {
      return SortUtils.lambda$sortLocalMediaAddedTime$1((LocalMedia)var1, (LocalMedia)var2);
   }
}
