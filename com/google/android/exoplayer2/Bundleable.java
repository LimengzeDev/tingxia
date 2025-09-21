package com.google.android.exoplayer2;

import android.os.Bundle;

public interface Bundleable {
   Bundle toBundle();

   public interface Creator<T extends Bundleable> {
      T fromBundle(Bundle var1);
   }
}
