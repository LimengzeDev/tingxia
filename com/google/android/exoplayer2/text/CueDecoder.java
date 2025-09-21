package com.google.android.exoplayer2.text;

import android.os.Bundle;
import android.os.Parcel;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.BundleableUtil;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;

public final class CueDecoder {
   static final String BUNDLED_CUES = "c";

   public ImmutableList<Cue> decode(byte[] var1) {
      Parcel var2 = Parcel.obtain();
      var2.unmarshall(var1, 0, var1.length);
      var2.setDataPosition(0);
      Bundle var3 = var2.readBundle(Bundle.class.getClassLoader());
      var2.recycle();
      ArrayList var4 = (ArrayList)Assertions.checkNotNull(var3.getParcelableArrayList("c"));
      return BundleableUtil.fromBundleList(Cue.CREATOR, var4);
   }
}
