package com.luck.picture.lib.interfaces;

import com.luck.picture.lib.entity.LocalMedia;

public interface OnExternalPreviewEventListener {
   boolean onLongPressDownload(LocalMedia var1);

   void onPreviewDelete(int var1);
}
