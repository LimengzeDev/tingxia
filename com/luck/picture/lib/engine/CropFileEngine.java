package com.luck.picture.lib.engine;

import android.net.Uri;
import androidx.fragment.app.Fragment;
import java.util.ArrayList;

public interface CropFileEngine {
   void onStartCrop(Fragment var1, Uri var2, Uri var3, ArrayList<String> var4, int var5);
}
