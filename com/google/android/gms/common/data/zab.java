package com.google.android.gms.common.data;

import android.content.ContentValues;
import java.util.HashMap;

final class zab extends DataHolder.Builder {
   zab(String[] var1, String var2) {
      super(var1, null, null);
   }

   @Override
   public final DataHolder.Builder withRow(ContentValues var1) {
      throw new UnsupportedOperationException("Cannot add data to empty builder");
   }

   @Override
   public final DataHolder.Builder zaa(HashMap<String, Object> var1) {
      throw new UnsupportedOperationException("Cannot add data to empty builder");
   }
}
