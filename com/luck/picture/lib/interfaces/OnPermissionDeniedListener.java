package com.luck.picture.lib.interfaces;

import androidx.fragment.app.Fragment;

public interface OnPermissionDeniedListener {
   void onDenied(Fragment var1, String[] var2, int var3, OnCallbackListener<Boolean> var4);
}
