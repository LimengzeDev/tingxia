package com.luck.picture.lib.basic;

import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;

public interface IBridgeViewLifecycle {
   void onDestroy(Fragment var1);

   void onViewCreated(Fragment var1, View var2, Bundle var3);
}
