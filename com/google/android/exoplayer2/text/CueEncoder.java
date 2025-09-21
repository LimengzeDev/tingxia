package com.google.android.exoplayer2.text;

import android.os.Bundle;
import android.os.Parcel;
import com.google.android.exoplayer2.util.BundleableUtil;
import java.util.ArrayList;
import java.util.List;

public final class CueEncoder {
   public byte[] encode(List<Cue> var1) {
      ArrayList var2 = BundleableUtil.toBundleArrayList(var1);
      Bundle var3 = new Bundle();
      var3.putParcelableArrayList("c", var2);
      Parcel var5 = Parcel.obtain();
      var5.writeBundle(var3);
      byte[] var4 = var5.marshall();
      var5.recycle();
      return var4;
   }
}
