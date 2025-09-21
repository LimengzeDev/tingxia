package com.luck.picture.lib.engine;

import androidx.fragment.app.Fragment;
import com.luck.picture.lib.entity.LocalMedia;
import java.util.ArrayList;

public interface CropEngine {
   void onStartCrop(Fragment var1, LocalMedia var2, ArrayList<LocalMedia> var3, int var4);
}
